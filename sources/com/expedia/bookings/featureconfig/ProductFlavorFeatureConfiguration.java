package com.expedia.bookings.featureconfig;

/* loaded from: classes4.dex */
public class ProductFlavorFeatureConfiguration {

    public static class ProductFlavorFeatureConfigurationHolder {
        private static final BaseFeatureConfiguration INSTANCE = ProductFlavorFeatureConfiguration.getProductFlavorFeatureConfiguration();

        private ProductFlavorFeatureConfigurationHolder() {
        }
    }

    public static BaseFeatureConfiguration getInstance() {
        return ProductFlavorFeatureConfigurationHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BaseFeatureConfiguration getProductFlavorFeatureConfiguration() {
        return new FeatureConfiguration();
    }
}
