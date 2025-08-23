package com.expedia.bookings.featureconfig;

/* loaded from: classes4.dex */
public class ProductFlavorUserConfiguration {

    public static class ProductFlavorFeatureConfigurationHolder {
        private static final BaseProductFlavourUserConfig INSTANCE = ProductFlavorUserConfiguration.getProductFlavorFeatureConfiguration();

        private ProductFlavorFeatureConfigurationHolder() {
        }
    }

    public static BaseProductFlavourUserConfig getInstance() {
        return ProductFlavorFeatureConfigurationHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BaseProductFlavourUserConfig getProductFlavorFeatureConfiguration() {
        return new UserConfiguration(ProductFlavorFeatureConfiguration.getInstance());
    }
}
