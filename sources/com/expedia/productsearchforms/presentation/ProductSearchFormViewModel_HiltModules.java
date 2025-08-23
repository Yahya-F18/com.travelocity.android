package com.expedia.productsearchforms.presentation;

import androidx.view.AbstractC4086d1;

/* loaded from: classes6.dex */
public final class ProductSearchFormViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(ProductSearchFormViewModel productSearchFormViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private ProductSearchFormViewModel_HiltModules() {
    }
}
