package com.expedia.productdetails.template;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductDetailsComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/productdetails/template/ProductDetailLayoutSection;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "MAIN_LAYOUT_SECTION", "TOOLBAR_LAYOUT_SECTION", "OVERLAY_LAYOUT_SECTION", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProductDetailLayoutSection {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProductDetailLayoutSection[] $VALUES;

    @NotNull
    private final String identifier;
    public static final ProductDetailLayoutSection MAIN_LAYOUT_SECTION = new ProductDetailLayoutSection("MAIN_LAYOUT_SECTION", 0, "product_details_page_default_layout");
    public static final ProductDetailLayoutSection TOOLBAR_LAYOUT_SECTION = new ProductDetailLayoutSection("TOOLBAR_LAYOUT_SECTION", 1, "toolbar_section");
    public static final ProductDetailLayoutSection OVERLAY_LAYOUT_SECTION = new ProductDetailLayoutSection("OVERLAY_LAYOUT_SECTION", 2, "product_details_floating_bottom_layout");

    private static final /* synthetic */ ProductDetailLayoutSection[] $values() {
        return new ProductDetailLayoutSection[]{MAIN_LAYOUT_SECTION, TOOLBAR_LAYOUT_SECTION, OVERLAY_LAYOUT_SECTION};
    }

    static {
        ProductDetailLayoutSection[] productDetailLayoutSectionArr$values = $values();
        $VALUES = productDetailLayoutSectionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(productDetailLayoutSectionArr$values);
    }

    private ProductDetailLayoutSection(String str, int i14, String str2) {
        this.identifier = str2;
    }

    @NotNull
    public static EnumEntries<ProductDetailLayoutSection> getEntries() {
        return $ENTRIES;
    }

    public static ProductDetailLayoutSection valueOf(String str) {
        return (ProductDetailLayoutSection) Enum.valueOf(ProductDetailLayoutSection.class, str);
    }

    public static ProductDetailLayoutSection[] values() {
        return (ProductDetailLayoutSection[]) $VALUES.clone();
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }
}
