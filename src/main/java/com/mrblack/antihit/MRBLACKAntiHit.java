package com.mrblack.antihit;

import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Categories;

public class MRBLACKAntiHit extends MeteorAddon {
    @Override
    public void onInitialize() {
        Modules.get().add(new AntiHit());
    }

    @Override
    public String getPackage() {
        return "com.mrblack.antihit";
    }
}
