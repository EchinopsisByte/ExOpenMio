package me.mioclient;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.Vec3d;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/* compiled from: 0.java */
/* loaded from: mio-yarn.jar:me/mioclient/SearchHelper4_11.class */
public final class SearchHelper4_11 implements SearchHelper_4 {
    public final Map<SearchIdentifier, SearchHelper4_4> map = Collections.synchronizedMap(new HashMap());
    public ObjectArrayList<SearchHelper4_4> objectArrayList = new ObjectArrayList<>();
    public ObjectArrayList<SearchHelper4_4> objectArrayList2 = new ObjectArrayList<>();
    public ObjectArrayList<SearchHelper4_4> objectArrayList3 = new ObjectArrayList<>();
    public ObjectArrayList<SearchHelper4_4> objectArrayList4 = new ObjectArrayList<>();
    public ObjectArrayList<SearchHelper4_4> objectArrayList5 = new ObjectArrayList<>();
    public ObjectArrayList<SearchHelper4_4> objectArrayList6 = new ObjectArrayList<>();
    public ObjectArrayList<SearchHelper4_4> objectArrayList7 = new ObjectArrayList<>();
    public static final Logger logger = LogManager.getLogger("Mio Sound System");

    public ObjectArrayList<SearchHelper4_4> getObjectArrayList2967(String str) {
        ObjectArrayList<SearchHelper4_4> objectArrayList = new ObjectArrayList<>();
        File file = PresetHelper.path8.resolve("killstreaks").resolve(str).toFile();
        File[] files = file.listFiles(f -> f.isFile() && f.getName().endsWith(".ogg"));
        if (files == null) return objectArrayList;
        for (File sound : files) {
            try {
                objectArrayList.add(new SearchHelper4_4(PresetHelper_4.getByteArray1569(sound.toPath())));
            } catch (Exception e) {
                logger.warn("Skipping unreadable sound {}", sound.getName(), e);
            }
        }
        return objectArrayList;
    }

    public SearchHelper4_4 getSearchHelper4_42968(int i) {
        var sounds = switch (i) {
            case 2 -> objectArrayList;
            case 3 -> objectArrayList2;
            case 4 -> objectArrayList3;
            case 5 -> objectArrayList4;
            case 6 -> objectArrayList5;
            case 7 -> objectArrayList6;
            default -> i >= 8 && i % 4 == 0 ? objectArrayList7 : null;
        };
        if (sounds == null || sounds.isEmpty()) return null;
        return sounds.get(ThreadLocalRandom.current().nextInt(sounds.size()));
    }

    public Set<SearchIdentifier> getSet2969() {
        return this.map.keySet();
    }

    public SearchHelper4_4 getSearchHelper4_42970(SearchIdentifier searchIdentifier) {
        return (SearchHelper4_4) this.map.entrySet().stream().filter(entry -> {
            return (entry.getKey() == null || ((SearchIdentifier) entry.getKey()).getName() == null || ((SearchIdentifier) entry.getKey()).getString1610() == null || !((SearchIdentifier) entry.getKey()).getName().equals(searchIdentifier.getName()) || !((SearchIdentifier) entry.getKey()).getString1610().equals(searchIdentifier.getString1610())) ? false : true;
        }).map((v0) -> {
            return v0.getValue();
        }).findAny().orElse(SearchHelper4_4.searchHelper4_4);
    }

    public void do2971(SearchIdentifier searchIdentifier, float f) {
        getSearchHelper4_42970(searchIdentifier).do1820(f);
    }

    public void do2972(SearchIdentifier searchIdentifier, Vec3d vec3d, float f) {
        getSearchHelper4_42970(searchIdentifier).do1821(vec3d, f);
    }

    public void do2973() {
        do2975();
        this.map.clear();
        for (Mode_9 mode_9 : Mode_9.values()) {
            try {
                String string2921 = new ArgumentTypeHelper().getArgumentTypeHelper2919(mode_9.getSearchIdentifier1837().getName()).getString2921("/assets/mio/sounds/\u0001.ogg");
                InputStream resourceAsStream = getClass().getResourceAsStream(string2921);
                if (resourceAsStream == null) {
                    throw new FileNotFoundException(string2921);
                }
                this.map.put(mode_9.getSearchIdentifier1837(), new SearchHelper4_4(resourceAsStream.readAllBytes()));
            } catch (Exception e) {
            }
        }
        File[] files = PresetHelper.path8.toFile().listFiles();
        if (files == null) return;
        for (File file : files) {
            if (file.isDirectory() && !file.getName().equalsIgnoreCase("killstreaks")) {
                do2974(file.getName());
            }
        }
    }

    public void do2974(String str) {
        File[] files = PresetHelper.path8.resolve(str).toFile().listFiles();
        if (files == null) return;
        for (File file : files) {
            if (!file.isDirectory() && file.getName().endsWith(".ogg")) {
                try {
                    this.map.put(new SearchIdentifier(str, file.getName().replace(".ogg", "")), new SearchHelper4_4(PresetHelper_4.getByteArray1569(file.toPath())));
                } catch (Exception e) {
                    if (e instanceof InvalidIdentifierException) {
                        logger.warn("Failed to load sound: %s".formatted(e.getMessage()));
                    } else {
                        logger.warn("Failed to load sound %s: %s".formatted(file.getName(), e.toString()));
                    }
                }
            }
        }
    }

    public void do2975() {
        try {
            this.objectArrayList = getObjectArrayList2967("doublekill_2");
            this.objectArrayList2 = getObjectArrayList2967("triplekill_3");
            this.objectArrayList3 = getObjectArrayList2967("dominating_4");
            this.objectArrayList4 = getObjectArrayList2967("megakill_5");
            this.objectArrayList5 = getObjectArrayList2967("unstoppable_6");
            this.objectArrayList6 = getObjectArrayList2967("wickedsick_7");
            this.objectArrayList7 = getObjectArrayList2967("monsterkill_8up");
        } catch (Exception e) {
            logger.warn("Failed to load killstreak sounds");
        }
    }
}
