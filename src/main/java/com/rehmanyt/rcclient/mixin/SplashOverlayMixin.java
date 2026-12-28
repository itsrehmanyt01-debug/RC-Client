package com.rehmanyt.rcclient.mixin;

import com.rehmanyt.rcclient.RCLoadingScreen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
public class SplashOverlayMixin {
    @Inject(method="render", at=@At("HEAD"), cancellable=true)
    private void rcclient$renderSplash(DrawContext context,int mouseX,int mouseY,float delta,CallbackInfo ci){
        RCLoadingScreen.render(context);
        ci.cancel();
    }
}
