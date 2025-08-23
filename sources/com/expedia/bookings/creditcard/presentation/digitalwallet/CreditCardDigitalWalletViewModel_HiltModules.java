package com.expedia.bookings.creditcard.presentation.digitalwallet;

import androidx.view.AbstractC4086d1;

/* loaded from: classes4.dex */
public final class CreditCardDigitalWalletViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(CreditCardDigitalWalletViewModel creditCardDigitalWalletViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private CreditCardDigitalWalletViewModel_HiltModules() {
    }
}
