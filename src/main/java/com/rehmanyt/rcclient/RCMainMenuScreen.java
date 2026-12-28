package com.rehmanyt.rcclient;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class RCMainMenuScreen extends Screen {
    public RCMainMenuScreen() { super(Text.literal("RC Client")); }

    @Override protected void init() {
        int gap = Math.max(5, height / 105);
        int bw = Math.min(300, Math.max(118, (width - 44) / 2));
        int full = Math.min(620, width - 32);
        int x = (width - full) / 2;
        int halfGap = 8;
        int half = (full - halfGap) / 2;
        int top = Math.max(104, (int)(height * 0.405));
        int h = Math.max(22, Math.min(31, height / 17));
        addDrawableChild(ButtonWidget.builder(Text.literal("▶   Singleplayer"),
                b -> MinecraftClient.getInstance().setScreen(new SelectWorldScreen(this)))
                .dimensions((width-full)/2, top, full, h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("◎   Multiplayer"),
                b -> MinecraftClient.getInstance().setScreen(new MultiplayerScreen(this)))
                .dimensions((width-full)/2, top+h+gap, full, h).build());

        int row = top + 2*(h+gap) + 2;
        ButtonWidget replay = ButtonWidget.builder(Text.literal("◷   Replay Mod"),
                b -> MinecraftClient.getInstance().setScreen(new MultiplayerScreen(this)))
                .dimensions(x,row,half,h).build();
        replay.active = FabricLoader.getInstance().isModLoaded("replaymod");
        addDrawableChild(replay);
        ButtonWidget accounts = ButtonWidget.builder(Text.literal("♟   Account Switcher"),
                b -> MinecraftClient.getInstance().setScreen(new RCMenuScreen()))
                .dimensions(x+half+halfGap,row,half,h).build();
        accounts.active = false;
        addDrawableChild(accounts);

        row += h+gap;
        addDrawableChild(ButtonWidget.builder(Text.literal("♜   Cape Switcher"),
                b -> MinecraftClient.getInstance().setScreen(new RCMenuScreen()))
                .dimensions(x,row,half,h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("✣   Mods & HUD"),
                b -> MinecraftClient.getInstance().setScreen(new RCMenuScreen()))
                .dimensions(x+half+halfGap,row,half,h).build());

        row += h+gap;
        addDrawableChild(ButtonWidget.builder(Text.literal("⚙   Settings"),
                b -> MinecraftClient.getInstance().setScreen(new OptionsScreen(this, MinecraftClient.getInstance().options)))
                .dimensions(x,row,half,h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("✕   Quit Game"),
                b -> MinecraftClient.getInstance().scheduleStop())
                .dimensions(x+half+halfGap,row,half,h).build());
    }

    @Override public void render(DrawContext c, int mx, int my, float delta) {
        drawScene(c);
        int cx=width/2;
        c.drawCenteredTextWithShadow(textRenderer,Text.literal("♛"),cx,Math.max(12,height/18),0xFFFF263F);
        c.drawCenteredTextWithShadow(textRenderer,Text.literal("RC"),cx,Math.max(31,height/18+22),0xFFFF263F);
        c.drawCenteredTextWithShadow(textRenderer,Text.literal("CLIENT"),cx,Math.max(53,height/18+43),0xFFF2E9EC);
        c.drawCenteredTextWithShadow(textRenderer,Text.literal("Play. Improve. Dominate."),cx,Math.max(73,height/18+64),0xFFE7DCE0);

        panel(c,12,12,Math.min(148,width/3),25);
        c.drawTextWithShadow(textRenderer,Text.literal(MinecraftClient.getInstance().getCurrentFps()+" FPS"),21,20,0xFFFFFFFF);
        panel(c,width-118,12,106,25);
        c.drawTextWithShadow(textRenderer,Text.literal("RC CLIENT"),width-109,20,0xFFFFFFFF);

        int bottom=height-24;
        c.fill(12,bottom-22,Math.min(width-12,180),bottom,0xA9000000);
        c.fill(12,bottom-22,Math.min(width-12,180),bottom-20,0xFFFF263F);
        c.drawTextWithShadow(textRenderer,Text.literal("♛  RC Client  •  Fabric 1.21.4"),18,bottom-13,0xFFE8E2E6);
        super.render(c,mx,my,delta);
    }

    private void panel(DrawContext c,int x,int y,int w,int h) {
        c.fill(x,y,x+w,y+h,0xB9000000);
        c.fill(x,y,x+w,y+2,0xFFFF263F);
        c.fill(x,y+h-1,x+w,y+h,0xFF8D1728);
    }

    private void drawScene(DrawContext c) {
        c.fill(0,0,width,height,0xFF09050B);
        for(int i=0;i<16;i++){
            int y=i*height/16;
            int red=Math.max(9,38-i*2);
            c.fill(0,y,width,y+height/16+1,0xFF000000|(red<<16)|(3<<8)|10);
        }
        int moonX=(int)(width*.73), moonY=(int)(height*.29), radius=Math.max(24,Math.min(width,height)/6);
        for(int r=radius;r>0;r-=2){
            int shade=105+(radius-r)*120/radius;
            c.fill(moonX-r,moonY-r,moonX+r,moonY+r,0xFF000000|(Math.min(255,shade)<<16)|(Math.min(62,shade/4)<<8)|24);
        }
        int ground=(int)(height*.72);
        for(int i=0;i<width;i+=Math.max(14,width/48)){
            int bh=(i*37%Math.max(30,height/5))+height/14;
            c.fill(i,ground-bh,i+Math.max(14,width/48),ground,0xFF160B17);
            c.fill(i,ground-bh,i+Math.max(14,width/48),ground-bh+3,0xFF711322);
        }
        int castleX=(int)(width*.72), castleW=(int)(width*.25);
        c.fill(castleX,ground-height/3,castleX+castleW,ground,0xFF100B16);
        for(int t=0;t<4;t++){
            int tx=castleX+t*castleW/3, tw=Math.max(8,castleW/5);
            c.fill(tx,ground-height/2,tx+tw,ground,0xFF100B16);
            c.fill(tx-4,ground-height/2-12,tx+tw+4,ground-height/2,0xFF260D1A);
            c.fill(tx+tw/2-2,ground-height/2-24,tx+tw/2+2,ground-height/2-12,0xFFFF3045);
        }
        for(int wx=castleX+8;wx<castleX+castleW-8;wx+=Math.max(10,width/65))
            for(int wy=ground-height/3+12;wy<ground-10;wy+=24)
                c.fill(wx,wy,wx+5,wy+10,0xFFFF3045);
        c.fill(0,ground,width,height,0xFF09070D);
        for(int i=0;i<width;i+=Math.max(16,width/42)){
            int h=(i*19%Math.max(25,height/7));
            c.fill(i,ground-h,i+Math.max(16,width/42),ground+height/9,0xFF100D16);
            c.fill(i,ground-h,i+Math.max(16,width/42),ground-h+3,0xFF641020);
        }
        for(int i=0;i<18;i++){
            int sx=(i*97+width/9)%width, sy=(i*53+height/8)%Math.max(1,ground);
            c.fill(sx,sy,sx+2,sy+7,0xFFFF2038);
        }
        c.fill(0,0,width,3,0xFFFF2038);
    }
    @Override public boolean shouldPause(){ return false; }
}
