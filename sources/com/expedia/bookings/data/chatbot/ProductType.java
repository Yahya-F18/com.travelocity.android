package com.expedia.bookings.data.chatbot;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatBotUrlRequestParams.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/chatbot/ProductType;", "", "<init>", "(Ljava/lang/String;I)V", Constants.LODGING_LOB_SURVEY, "ONE_CLICK", "UNKNOWN", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProductType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProductType[] $VALUES;
    public static final ProductType LODGING = new ProductType(Constants.LODGING_LOB_SURVEY, 0);
    public static final ProductType ONE_CLICK = new ProductType("ONE_CLICK", 1);
    public static final ProductType UNKNOWN = new ProductType("UNKNOWN", 2);

    private static final /* synthetic */ ProductType[] $values() {
        return new ProductType[]{LODGING, ONE_CLICK, UNKNOWN};
    }

    static {
        ProductType[] productTypeArr$values = $values();
        $VALUES = productTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(productTypeArr$values);
    }

    private ProductType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ProductType> getEntries() {
        return $ENTRIES;
    }

    public static ProductType valueOf(String str) {
        return (ProductType) Enum.valueOf(ProductType.class, str);
    }

    public static ProductType[] values() {
        return (ProductType[]) $VALUES.clone();
    }
}
