package com.expedia.productdetails.template;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductDetailsComponentId.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/productdetails/template/ProductDetailTemplates;", "", "<init>", "(Ljava/lang/String;I)V", OneKeyLoyaltyFragment.DEFAULT, "DEFAULT_VR_BRAND", "SINGLE_UNIT_VR", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProductDetailTemplates {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProductDetailTemplates[] $VALUES;
    public static final ProductDetailTemplates DEFAULT = new ProductDetailTemplates(OneKeyLoyaltyFragment.DEFAULT, 0);
    public static final ProductDetailTemplates DEFAULT_VR_BRAND = new ProductDetailTemplates("DEFAULT_VR_BRAND", 1);
    public static final ProductDetailTemplates SINGLE_UNIT_VR = new ProductDetailTemplates("SINGLE_UNIT_VR", 2);

    private static final /* synthetic */ ProductDetailTemplates[] $values() {
        return new ProductDetailTemplates[]{DEFAULT, DEFAULT_VR_BRAND, SINGLE_UNIT_VR};
    }

    static {
        ProductDetailTemplates[] productDetailTemplatesArr$values = $values();
        $VALUES = productDetailTemplatesArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(productDetailTemplatesArr$values);
    }

    private ProductDetailTemplates(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ProductDetailTemplates> getEntries() {
        return $ENTRIES;
    }

    public static ProductDetailTemplates valueOf(String str) {
        return (ProductDetailTemplates) Enum.valueOf(ProductDetailTemplates.class, str);
    }

    public static ProductDetailTemplates[] values() {
        return (ProductDetailTemplates[]) $VALUES.clone();
    }
}
