package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackageDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/PackageSearchProduct;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AIR", "HOTEL", "CAR", "DETAILS", "UNKNOWN", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageSearchProduct {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackageSearchProduct[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String value;
    public static final PackageSearchProduct AIR = new PackageSearchProduct("AIR", 0, "AIR");
    public static final PackageSearchProduct HOTEL = new PackageSearchProduct("HOTEL", 1, "HOTEL");
    public static final PackageSearchProduct CAR = new PackageSearchProduct("CAR", 2, "CAR");
    public static final PackageSearchProduct DETAILS = new PackageSearchProduct("DETAILS", 3, "DETAILS");
    public static final PackageSearchProduct UNKNOWN = new PackageSearchProduct("UNKNOWN", 4, "UNKNOWN");

    /* compiled from: PackageDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/PackageSearchProduct$Companion;", "", "<init>", "()V", "fromValue", "Lcom/expedia/bookings/deeplink/PackageSearchProduct;", "value", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PackageSearchProduct fromValue(@NotNull String value) {
            PackageSearchProduct packageSearchProduct;
            Intrinsics.checkNotNullParameter(value, "value");
            PackageSearchProduct[] packageSearchProductArrValues = PackageSearchProduct.values();
            int length = packageSearchProductArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    packageSearchProduct = null;
                    break;
                }
                packageSearchProduct = packageSearchProductArrValues[i14];
                if (C41405k.m130398A(packageSearchProduct.getValue(), value, true)) {
                    break;
                }
                i14++;
            }
            return packageSearchProduct == null ? PackageSearchProduct.UNKNOWN : packageSearchProduct;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PackageSearchProduct[] $values() {
        return new PackageSearchProduct[]{AIR, HOTEL, CAR, DETAILS, UNKNOWN};
    }

    static {
        PackageSearchProduct[] packageSearchProductArr$values = $values();
        $VALUES = packageSearchProductArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(packageSearchProductArr$values);
        INSTANCE = new Companion(null);
    }

    private PackageSearchProduct(String str, int i14, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<PackageSearchProduct> getEntries() {
        return $ENTRIES;
    }

    public static PackageSearchProduct valueOf(String str) {
        return (PackageSearchProduct) Enum.valueOf(PackageSearchProduct.class, str);
    }

    public static PackageSearchProduct[] values() {
        return (PackageSearchProduct[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
