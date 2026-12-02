
package com.voyager.unlimitedstack;

import net.fabricmc.api.ModInitializer;

public class UnlimitedStack implements ModInitializer {

    public static final String MOD_ID = "unlimitedstack";
    public static final int MAX_STACK_SIZE = 9999;

    @Override
    public void onInitialize() {
        System.out.println("[Unlimited Stack] Initialized!");
    }
}
