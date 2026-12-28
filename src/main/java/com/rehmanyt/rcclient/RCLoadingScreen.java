package com.rehmanyt.rcclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public final class RCLoadingScreen {
    private static long start=System.currentTimeMillis();
    private RCLoadingScreen(){}
    public static void render(DrawContext c){
        MinecraftClient client=MinecraftClient.getInstance();
        int w=client.getWindow().getScaledWidth(),h=client.getWindow().getScaledHeight();
        c.fill(0,0,w,h,0xFF08040A);
        for(int i=0;i<10;i++){
            int y=i*h/10;
            c.fill(0,y,w,y+h/10+1,0xFF100000 | ((25-i)<<16) | 0x000008);
        }
        int cx=w/2,cy=h/2;
        c.drawCenteredTextWithShadow(client.textRenderer,Text.literal("♛"),cx,cy-82,0xFFFF263F);
        c.drawCenteredTextWithShadow(client.textRenderer,Text.literal("RC"),cx,cy-60,0xFFFFFFFF);
        c.drawCenteredTextWithShadow(client.textRenderer,Text.literal("CLIENT"),cx,cy-38,0xFFFF263F);
        c.drawCenteredTextWithShadow(client.textRenderer,Text.literal("INITIALIZING CLIENT"),cx,cy+5,0xFFE6E0E5);
        int barW=Math.min(360,w-40),left=(w-barW)/2,top=cy+31;
        c.fill(left,top,left+barW,top+7,0xFF40101B);
        long elapsed=System.currentTimeMillis()-start;
        int moving=(int)((elapsed/8)%(barW+90))-90;
        int a=Math.max(left,left+moving),b=Math.min(left+barW,left+moving+90);
        if(b>a)c.fill(a,top,b,top+7,0xFFFF263F);
        c.drawCenteredTextWithShadow(client.textRenderer,Text.literal("PLAY SMOOTHER  •  PVP BETTER"),cx,top+18,0xFFB9AAB0);
        c.fill(0,0,w,2,0xFFFF263F);
    }
}
