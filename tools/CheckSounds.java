import java.io.*;
import java.nio.*;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.zip.*;

/** Offline check. Only --install writes files, into a fresh dev sound directory. */
class CheckSounds {
    private static final String PIN = "0ea93d3381a9879665f0a99c16d803f18bc09b74e5af32805bf255452119e6a1";
    private static final Set<String> FOLDERS = Set.of("doublekill_2", "triplekill_3", "dominating_4",
            "megakill_5", "unstoppable_6", "wickedsick_7", "monsterkill_8up");

    static void require(boolean ok) throws IOException {
        if (!ok) throw new IOException("Unexpected archive or Ogg Vorbis structure");
    }

    static void verify(byte[] data) throws IOException {
        ByteBuffer b = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
        int sequence = 0, rate = 0, serial = 0;
        boolean end = false;
        while (b.hasRemaining()) {
            int start = b.position();
            require(!end && b.remaining() >= 27 && b.getInt() == 0x5367674f && b.get() == 0);
            int flags = b.get();
            end = (flags & 4) != 0;
            long samples = b.getLong();
            int stream = b.getInt();
            if (sequence == 0) serial = stream;
            require(stream == serial && b.getInt() == sequence);
            int checksum = b.getInt();
            int segments = Byte.toUnsignedInt(b.get()), bytes = 0;
            for (int i = 0; i < segments; i++) bytes += Byte.toUnsignedInt(b.get());
            int next = b.position() + bytes;
            require(next <= data.length);
            if (sequence++ == 0) {
                require(flags == 2 && bytes == 30 && b.get() == 1);
                for (byte c : "vorbis".getBytes(java.nio.charset.StandardCharsets.US_ASCII)) require(b.get() == c);
                require(b.getInt() == 0);
                int channels = b.get();
                rate = b.getInt();
                require(channels >= 1 && channels <= 2 && rate >= 8000 && rate <= 96000);
            }
            int crc = 0;
            for (int i = start; i < next; i++) {
                if (i < start + 22 || i >= start + 26) crc ^= data[i] << 24;
                for (int bit = 0; bit < 8; bit++) crc = (crc << 1) ^ (crc < 0 ? 0x04c11db7 : 0);
            }
            require(crc == checksum);
            if (end) require(samples > 0 && samples <= 30L * rate);
            b.position(next);
        }
        require(end);
    }

    public static void main(String[] args) throws Exception {
        try (var files = Files.newDirectoryStream(Path.of("src/main/resources/assets/mio/sounds"), "*.ogg")) {
            for (Path path : files) verify(Files.readAllBytes(path));
        }
        System.out.println("Bundled sound checks passed");
        if (args.length == 0) return;
        byte[] archive;
        try (var in = Files.newInputStream(Path.of(args[0]))) {
            archive = in.readNBytes(1024 * 1024 + 1);
        }
        require(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(archive)).equals(PIN));
        Map<String, byte[]> clips = new TreeMap<>();
        Set<String> folders = new HashSet<>();
        try (var zip = new ZipInputStream(new ByteArrayInputStream(archive))) {
            for (ZipEntry e; (e = zip.getNextEntry()) != null;) {
                String[] parts = e.getName().split("/", -1);
                require(parts.length == 2 && FOLDERS.contains(parts[0]));
                if (e.isDirectory()) {
                    require(zip.read() == -1);
                    continue;
                }
                require(parts[1].matches("[a-z]{1,40}\\.ogg") && clips.size() < 17);
                byte[] bytes = zip.readNBytes(65537);
                require(bytes.length <= 65536 && clips.putIfAbsent(e.getName(), bytes) == null);
                verify(bytes);
                folders.add(parts[0]);
            }
        }
        require(clips.size() == 17 && folders.equals(FOLDERS));
        System.out.println("Archive pin, paths, sizes and Ogg checks passed for 17 clips");
        if (args.length == 2 && args[1].equals("--install")) {
            Path root = Path.of("run/mio-fabric/sounds/killstreaks");
            Files.createDirectories(root.getParent());
            require(root.getParent().toRealPath().equals(root.getParent().toAbsolutePath()));
            Files.createDirectory(root);
            for (String folder : folders) Files.createDirectory(root.resolve(folder));
            for (var clip : clips.entrySet()) {
                Files.write(root.resolve(clip.getKey()), clip.getValue(), StandardOpenOption.CREATE_NEW);
            }
            System.out.println("Installed in " + root);
        }
    }
}
