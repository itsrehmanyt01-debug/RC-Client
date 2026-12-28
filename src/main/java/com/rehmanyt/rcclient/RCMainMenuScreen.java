package com.rehmanyt.rcclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class RCMainMenuScreen extends Screen {
    private long openedAt;
    public RCMainMenuScreen(){ super(Text.literal("RC Client")); }

    @Override protected void init(){
        openedAt=System.currentTimeMillis();
        int bw=Math.min(300,Math.max(190,width/3));
        int x=(width-bw)/2;
        int top=Math.max(104,height/2-12);
        int h=27, gap=7;
        addDrawableChild(ButtonWidget.builder(Text.literal("▶   Singleplayer"),b->MinecraftClient.getInstance().setScreen(new SelectWorldScreen(this)))
                .dimensions(x,top,bw,h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("♟   Multiplayer"),b->MinecraftClient.getInstance().setScreen(new MultiplayerScreen(this)))
                .dimensions(x,top+(h+gap),bw,h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("◈   RC Client  /  Mods & HUD"),b->MinecraftClient.getInstance().setScreen(new RCMenuScreen()))
                .dimensions(x,top+2*(h+gap),bw,h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("⚙   Settings"),b->MinecraftClient.getInstance().setScreen(new OptionsScreen(this,MinecraftClient.getInstance().options)))
                .dimensions(x,top+3*(h+gap),bw,h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("✕   Quit Game"),b->MinecraftClient.getInstance().scheduleStop())
                .dimensions(x,top+4*(h+gap)+8,bw,h).build());
    }

    @Override public void render(DrawContext c,int mx,int my,float delta){
        drawScene(c);
        int cx=width/2;
        c.drawCenteredTextWithShadow(textRenderer,Text.literal("♛"),cx,22,0xFFFF3048);
        c.drawCenteredTextWithShadow(textRenderer,Text.literal("RC"),cx,35,0xFFFFFFFF);
        c.drawCenteredTextWithShadow(textRenderer,Text.literal("CLIENT"),cx,59,0xFFFF3048);
        c.drawCenteredTextWithShadow(textRenderer,Text.literal("PLAY SMOOTHER  •  PVP BETTER"),cx,78,0xFFFF5264);
        c.fill(14,14,Math.min(width-14,230),42,0xA9000000);
        c.fill(14,14,Math.min(width-14,230),16,0xFFFF2038);
        c.drawTextWithShadow(textRenderer,Text.literal("FPS  "+MinecraftClient.getInstance().getCurrentFps()),24,25,0xFFFFFFFF);
        c.fill(width-174,14,width-14,42,0xA9000000);
        c.fill(width-174,14,width-14,16,0xFFFF2038);
        c.drawTextWithShadow(textRenderer,Text.literal("RC CLIENT  •  v1.0.0"),width-164,25,0xFFFFFFFF);
        c.fill(0,height-17,width,height,0xCC050509);
        c.fill(0,height-17,width,height-15,0xFFFF2038);
        c.drawTextWithShadow(textRenderer,Text.literal("RC CLIENT  |  FABRIC 1.21.4"),12,height-12,0xFFDADAE0);
        super.render(c,mx,my,delta);
    }

    private void drawScene(DrawContext c){
        c.fill(0,0,width,height,0xFF09050B);
        // Crimson night sky and atmospheric horizon
        for(int i=0;i<14;i++){
            int y=i*height/14;
            int red=Math.max(8,34-i*2);
            c.fill(0,y,width,y+height/14+1,0xFF000000 | (red<<16) | 3<<8 | 9);
        }
        // Large blood moon, softly layered
        int moonX=(int)(width*0.73), moonY=(int)(height*0.29), radius=Math.min(width,height)/7;
        for(int r=radius;r>0;r-=3){
            int shade=110+(radius-r)*100/radius;
            int col=0xFF000000 | (Math.min(255,shade)<<16) | (Math.min(65,shade/4)<<8) | 20;
            c.fill(moonX-r,moonY-r,moonX+r,moonY+r,col);
        }
        c.fill(moonX-radius/3,moonY-radius/2,moonX+radius/3,moonY+radius/2,0x22FFB0B0);
        // Distant floating islands / block silhouettes
        int ground=(int)(height*.72);
        for(int i=0;i<width;i+=Math.max(18,width/48)){
            int bh=(i*37%Math.max(30,height/5))+height/14;
            c.fill(i,ground-bh,i+Math.max(18,width/48),ground,0xFF160B17);
            c.fill(i,ground-bh,i+Math.max(18,width/48),ground-bh+3,0xFF6D101E);
        }
        // Castle silhouette at right
        int castleX=(int)(width*.72), castleW=(int)(width*.25);
        c.fill(castleX,ground-height/3,castleX+castleW,ground,0xFF100B16);
        for(int t=0;t<4;t++){
            int tx=castleX+t*castleW/3;
            int tw=castleW/5;
            c.fill(tx,ground-height/2,tx+tw,ground,0xFF100B16);
            c.fill(tx-4,ground-height/2-12,tx+tw+4,ground-height/2,0xFF250D19);
            c.fill(tx+tw/2-3,ground-height/2-24,tx+tw/2+3,ground-height/2-12,0xFFB51B30);
        }
        for(int wx=castleX+8;wx<castleX+castleW-8;wx+=Math.max(14,width/65))
            for(int wy=ground-height/3+12;wy<ground-10;wy+=24)
                c.fill(wx,wy,wx+5,wy+10,0xFFFF3045);
        // Foreground block terrain
        c.fill(0,ground,width, height,0xFF09070D);
        for(int i=0;i<width;i+=Math.max(20,width/42)){
            int h=(i*19%Math.max(25,height/7));
            c.fill(i,ground-h,i+Math.max(20,width/42),ground+height/9,0xFF100D16);
            c.fill(i,ground-h,i+Math.max(20,width/42),ground-h+3,0xFF5C1020);
        }
        // RC red accent shards
        for(int i=0;i<12;i++){
            int sx=(i*97+width/9)%width, sy=(i*53+height/8)%(ground);
            c.fill(sx,sy,sx+2,sy+8,0xFFFF2038);
        }
        c.fill(0,0,width,3,0xFFFF2038);
    }
    @Override public boolean shouldPause(){return false;}
}
