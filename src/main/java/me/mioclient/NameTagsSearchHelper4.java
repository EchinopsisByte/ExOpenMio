package me.mioclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import me.mioclient.MixinMessageIndicatorHelper;
import me.mioclient.module.client.IRC;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

/* compiled from: 0.java */
/* loaded from: mio-yarn.jar:me/mioclient/NameTagsSearchHelper4.class */
public class NameTagsSearchHelper4 implements SearchHelper_4, PresetHelper_7 {
    public String[] stringArr;
    public final Set<String> set = new HashSet();
    public final Map<String, String> map = new ConcurrentHashMap();
    public final List<SpawnTimeHelper> list = new ArrayList();

    @Override // me.mioclient.PresetHelper_7
    public JsonElement toJson() {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        Iterator<String> it = this.set.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next());
        }
        jsonObject.add("ignore", (JsonElement) jsonArray);
        return jsonObject;
    }

    @Override // me.mioclient.PresetHelper_7
    public void fromJson(JsonElement jsonElement) {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (asJsonObject.has("ignore")) {
            Iterator it = asJsonObject.getAsJsonArray("ignore").iterator();
            while (it.hasNext()) {
                JsonElement jsonElement2 = (JsonElement) it.next();
                this.set.add(jsonElement2.getAsString());
            }
        }
    }

    @Override // me.mioclient.PresetHelper_7
    public String getConfigName() {
        return "irc.json";
    }

    // Keep the interfaces used by chat commands and render hooks, without a transport.
    public void do639() {}

    public void do2298(String str) {
        do2306();
    }

    public void do2299(String str) {
        do2306();
    }

    public void do2300(String str) {
        do2306();
    }

    public void do2301() {
        do2306();
    }

    public void do1201(String str) {
        do2306();
    }

    public void do2302() {
        do2306();
    }

    public void do2303(String str, String str2, BlockPos blockPos) {
        do2306();
    }

    public void do2304(String str) {
        do2306();
    }

    public boolean is2305() {
        return false;
    }

    public void do2306() {
        try {
            MixinMessageIndicatorHelper.do345(Text.literal(new ArgumentTypeHelper().getArgumentTypeHelper2919(String.valueOf(Formatting.RED)).getString2921("\u0001Legacy Mio IRC is disabled")), MixinMessageIndicatorHelper.getMessageSignatureData337(12482345), MixinMessageIndicatorHelper.MixinClientConnectionMode.mixinClientConnectionMode2);
        } catch (Exception e) {
        }
    }

    public List<SpawnTimeHelper> getList2307() {
        return this.list;
    }

    public Map<String, String> getMap2308() {
        return this.map;
    }

    public Identifier getIdentifier2309(String str) {
        for (IRC.Mode mode : IRC.Mode.values()) {
            if (mode.getName().equalsIgnoreCase(this.map.get(str))) {
                return mode.getIdentifier2642();
            }
        }
        return null;
    }

    public String[] getStringArray2310() {
        return this.stringArr;
    }

    public void do2311(String[] strArr) {
        this.stringArr = strArr;
    }

    public Set<String> getSet2312() {
        return this.set;
    }

    public void do2313(boolean ignored) {
        // Legacy packet handlers cannot reconnect.
    }
}
