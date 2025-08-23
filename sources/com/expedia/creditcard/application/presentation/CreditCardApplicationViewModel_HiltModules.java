package com.expedia.creditcard.application.presentation;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class CreditCardApplicationViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(CreditCardApplicationViewModel creditCardApplicationViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private CreditCardApplicationViewModel_HiltModules() {
    }
}
