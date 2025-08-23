package com.expedia.data;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class ShoppingStore_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(ShoppingStore shoppingStore);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private ShoppingStore_HiltModules() {
    }
}
