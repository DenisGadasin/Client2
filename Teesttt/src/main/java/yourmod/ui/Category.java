package yourmod.ui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum Category {
    COMBAT("Combat", "⚔", Arrays.asList(
        "AutoAim", "KillAura", "Criticals", "AntiKnock", "AutoKnock", 
        "FastBow", "Trigger", "AntiBoss", "Velocity", "HitName", 
        "AntiBots", "Tracking", "NoSwing", "VelocityReduction", "AntiBotKill"
    )),
    MOVEMENT("Movement", "➤", Arrays.asList(
        "FreeCam", "AutoSwim", "Fly", "Speed", "Sprint", 
        "HiJump", "PvPGuide", "AutoDodge", "NoSlow", "Jesus",
        "LongJump", "SafeWalk", "Step", "Strafe", "WallClimb"
    )),
    RENDER("Render", "👁", Arrays.asList(
        "Crosshair", "Waypoint", "Trails", "StatusPreview", "ESP",
        "Tracers", "NameTags", "Radar", "HUD", "NoRender",
        "ShopWorld", "HiTimer", "ChatAttack", "Prologue", "Arcads"
    )),
    PLAYER("Player", "👤", Arrays.asList(
        "HydraManager", "NoCombo", "AutoSkill", "SendCombos", "ArmorSwap",
        "LockSlot", "AutoSwag", "NoMob", "AoRiot", "SatchMove",
        "ChestStealer", "FastPlace", "InvMove", "AutoTool", "NoFall"
    )),
    MISC("Misc", "✖", Arrays.asList(
        "NoPlugs", "XRay", "Savety", "ServerHelper", "FriendSwap",
        "AutoCraft", "WorldDelete", "OttoMobs", "AutoFarm", "AntiAFK",
        "ChatMode", "Timer", "Disabler", "Blink", "Phase"
    ));

    private final String displayName;
    private final String icon;
    private final List<Module> modules;

    Category(String displayName, String icon, List<String> moduleNames) {
        this.displayName = displayName;
        this.icon = icon;
        this.modules = new ArrayList<>();
        for (String name : moduleNames) {
            this.modules.add(new Module(name));
        }
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getIcon() {
        return icon;
    }

    public List<Module> getModules() {
        return modules;
    }
}
