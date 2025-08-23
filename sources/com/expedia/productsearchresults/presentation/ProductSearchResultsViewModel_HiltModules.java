package com.expedia.productsearchresults.presentation;

import androidx.view.AbstractC4086d1;

/* loaded from: classes6.dex */
public final class ProductSearchResultsViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(ProductSearchResultsViewModel productSearchResultsViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private ProductSearchResultsViewModel_HiltModules() {
    }
}
