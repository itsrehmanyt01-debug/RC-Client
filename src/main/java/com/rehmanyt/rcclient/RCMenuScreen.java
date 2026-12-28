package com.rehmanyt.rcclient;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.VideoOptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class RCMenuScreen extends Screen {
    private String category = "HUD";
    public RCMenuScreen() { super(Text.literal("RC Client")); }

    @Override protected void init() {
        int panelX=(width-470)/2, panelY=(height-330)/2, sideX=panelX+14, contentX=panelX+166, y=panelY+72;
        String[] categories={"HUD","Performance","Cosmetics","Waypoints","Accounts","Multiplayer","Video","Integrations"};
        for(int i=0;i<categories.length;i++) addCategory(sideX,panelY+66+i*28,categories[i]);
        if(category.equals("HUD")) {
            addToggle(contentX,y,"Master HUD",RCClient.isHudEnabled(),()->RCClient.setHudEnabled(!RCClient.isHudEnabled()));
            addToggle(contentX,y+28,"FPS counter",RCClient.isFpsEnabled(),()->RCClient.setFpsEnabled(!RCClient.isFpsEnabled()));
            addToggle(contentX,y+56,"CPS counter",RCClient.isCpsEnabled(),()->RCClient.setCpsEnabled(!RCClient.isCpsEnabled()));
            addToggle(contentX,y+84,"Ping display",RCClient.isPingEnabled(),()->RCClient.setPingEnabled(!RCClient.isPingEnabled()));
            addToggle(contentX,y+112,"Memory usage",RCClient.isMemoryEnabled(),()->RCClient.setMemoryEnabled(!RCClient.isMemoryEnabled()));
            addToggle(contentX,y+140,"Coordinates",RCClient.isCoordsEnabled(),()->RCClient.setCoordsEnabled(!RCClient.isCoordsEnabled()));
            addToggle(contentX,y+168,"Direction",RCClient.isDirectionEnabled(),()->RCClient.setDirectionEnabled(!RCClient.isDirectionEnabled()));
            addToggle(contentX,y+196,"Keystrokes",RCClient.isKeystrokesEnabled(),()->RCClient.setKeystrokesEnabled(!RCClient.isKeystrokesEnabled()));
        } else if(category.equals("Performance")) {
            addButton(contentX,y,"Apply Max FPS preset",()->RCClient.applyMaxFpsPreset());
            addButton(contentX,y+34,"Open Video Settings",()->MinecraftClient.getInstance().setScreen(new VideoOptionsScreen(this,MinecraftClient.getInstance(),MinecraftClient.getInstance().options)));
        } else if(category.equals("Cosmetics")) {
            addCosmetic(contentX,y,"CROWN",RCClient.getCrownStyle(),RCClient::nextCrownStyle);
            addCosmetic(contentX,y+38,"CAPE",RCClient.getCapeStyle(),RCClient::nextCapeStyle);
            addCosmetic(contentX,y+76,"PET",RCClient.getPetStyle(),RCClient::nextPetStyle);
        } else if(category.equals("Waypoints")) {
            addButton(contentX,y,"Save current location",()->{RCClient.saveCurrentWaypoint();clearAndInit();});
            addToggle(contentX,y+36,"Show waypoint",RCClient.isWaypointEnabled(),()->RCClient.setWaypointEnabled(!RCClient.isWaypointEnabled()));
            addButton(contentX,y+72,"Clear waypoint",()->{RCClient.clearWaypoint();clearAndInit();});
        } else if(category.equals("Accounts")) {
            addInfo(contentX,y,"Account switcher","Not implemented yet");
        } else if(category.equals("Multiplayer")) {
            addButton(contentX,y,"Open Multiplayer",()->MinecraftClient.getInstance().setScreen(new net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen(this)));
            addInfo(contentX,y+38,"Replay Mod",FabricLoader.getInstance().isModLoaded("replaymod")?"Detected":"Install Replay Mod separately");
        } else if(category.equals("Video")) {
            addButton(contentX,y,"Open Video Settings",()->MinecraftClient.getInstance().setScreen(new VideoOptionsScreen(this,MinecraftClient.getInstance(),MinecraftClient.getInstance().options)));
            addButton(contentX,y+34,"Apply Max FPS preset",()->RCClient.applyMaxFpsPreset());
        } else {
            addInfo(contentX,y,"Sodium",FabricLoader.getInstance().isModLoaded("sodium")?"Detected":"Install separately");
            addInfo(contentX,y+36,"Sodium Extra",FabricLoader.getInstance().isModLoaded("sodium-extra")?"Detected":"Install separately");
        }
        addButton(panelX+350,panelY+294,"DONE",this::close);
    }
    private void addCategory(int x,int y,String name) {
        addDrawableChild(ButtonWidget.builder(Text.literal((category.equals(name)?"◆  ":"") + name),b->{category=name;clearAndInit();})
                .dimensions(x,y,136,23).build());
    }
    private void addToggle(int x,int y,String name,boolean on,Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(name+"     "+(on?"ON":"OFF")),b->{action.run();clearAndInit();})
                .dimensions(x,y,264,24).build());
    }
    private void addButton(int x,int y,String name,Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(name),b->action.run()).dimensions(x,y,264,25).build());
    }
    private void addCosmetic(int x,int y,String name,String style,Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(name+"     "+style+"   ›"),b->{action.run();clearAndInit();})
                .dimensions(x,y,264,28).build());
    }
    private void addInfo(int x,int y,String name,String value) {
        addDrawableChild(ButtonWidget.builder(Text.literal(name+"     "+value),b->{}).dimensions(x,y,264,25).build());
    }
    @Override public void render(DrawContext c,int mouseX,int mouseY,float delta) {
        renderBackground(c,mouseX,mouseY,delta);
        int x=(width-470)/2,y=(height-330)/2;
        c.fill(x,y,x+470,y+330,0xF008080D);
        c.fill(x,y,x+470,y+3,0xFFFF2038);
        c.fill(x+10,y+52,x+152,y+282,0xFF121219);
        c.fill(x+160,y+52,x+460,y+282,0xFF121219);
        c.fill(x+160,y+52,x+460,y+54,0xFF7D1725);
        c.drawTextWithShadow(textRenderer,Text.literal("RC CLIENT"),x+16,y+17,0xFFFF334A);
        c.drawTextWithShadow(textRenderer,Text.literal("CLIENT CONTROL CENTER  /  RIGHT SHIFT"),x+116,y+20,0xFFB9B9C2);
        c.drawTextWithShadow(textRenderer,Text.literal(category.toUpperCase(java.util.Locale.ROOT)),x+176,y+63,0xFFFFFFFF);
        if(category.equals("Cosmetics")) {
            c.drawTextWithShadow(textRenderer,Text.literal("Equipped cosmetics render on your player in-world."),x+176,y+190,0xFFFF8792);
            c.drawTextWithShadow(textRenderer,Text.literal("Crown, cape and pet styles can be cycled above."),x+176,y+205,0xFFB8B8C0);
        } else if(category.equals("HUD")) {
            c.drawTextWithShadow(textRenderer,Text.literal("Compact PvP HUD • toggle each widget"),x+176,y+270,0xFFB8B8C0);
        } else if(category.equals("Accounts")) {
            c.drawTextWithShadow(textRenderer,Text.literal("Microsoft authentication integration is not implemented."),x+176,y+132,0xFFFFC45C);
        } else if(category.equals("Waypoints")) {
            c.drawTextWithShadow(textRenderer,Text.literal(RCClient.getSavedWaypoint().isEmpty()?"No waypoint saved":"Saved: "+RCClient.getSavedWaypoint()),x+176,y+170,0xFFFFC45C);
        } else if(category.equals("Integrations")) {
            c.drawTextWithShadow(textRenderer,Text.literal("Performance mods remain separate Fabric installations."),x+176,y+150,0xFFB8B8C0);
        }
        super.render(c,mouseX,mouseY,delta);
    }
    @Override public boolean shouldPause(){return false;}
}
