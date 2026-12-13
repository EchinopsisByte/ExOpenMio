package me.mioclient;

import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;

/* compiled from: 0.java */
/* loaded from: mio-yarn.jar:me/mioclient/Feature_4.class */
public class Feature_4 extends Feature {
    public Feature_4() {
        super("webhook");
    }

    @Override // me.mioclient.Feature
    public void exec(com.mojang.brigadier.builder.LiteralArgumentBuilder<CommandSource> literalArgumentBuilder) {
        literalArgumentBuilder.then(Feature.literal("get").executes(context -> {
            String status = BaritoneHelper_3.discordNotifsHelper.configured()
                    ? "Webhook configured for this session."
                    : "Webhook disabled. Set EXOPENMIO_DISCORD_WEBHOOK before launch.";
            MixinMessageIndicatorHelper.do344(Text.literal(status), MixinMessageIndicatorHelper.getMessageSignatureData337(-1035361));
            return 1;
        }));
    }
}
