package com.expedia.bookings.storefront.common;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p197e2.C23846d;
import p724x1.C81407g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Brand.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/storefront/common/Brand;", "", "<init>", "(Ljava/lang/String;I)V", "EXPEDIA", "HCOM", "CHEAPTICKETS", "EBOOKERS", "ORBITZ", "TRAVELOCITY", "WOTIF", "VRBO", "HOMEAWAYBRANDS", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class Brand {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Brand[] $VALUES;
    public static final Brand CHEAPTICKETS;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final Brand EBOOKERS;
    public static final Brand EXPEDIA = new Brand("EXPEDIA", 0);
    public static final Brand HCOM = new Brand("HCOM", 1);
    public static final Brand HOMEAWAYBRANDS;
    public static final Brand ORBITZ;
    public static final Brand TRAVELOCITY;
    public static final Brand VRBO;
    public static final Brand WOTIF;

    @NotNull
    private static final Set<Brand> comet;

    /* compiled from: Brand.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/common/Brand$Companion;", "", "<init>", "()V", "comet", "", "Lcom/expedia/bookings/storefront/common/Brand;", "getComet", "()Ljava/util/Set;", "getCurrentBrandFromName", "name", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Set<Brand> getComet() {
            return Brand.comet;
        }

        public final Brand getCurrentBrandFromName(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (Brand brand : Brand.values()) {
                C23846d.Companion companion = C23846d.INSTANCE;
                if (Intrinsics.m123810e(C81407g0.m257590a(name, companion.m70119a()), C81407g0.m257590a(brand.name(), companion.m70119a()))) {
                    return brand;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ Brand[] $values() {
        return new Brand[]{EXPEDIA, HCOM, CHEAPTICKETS, EBOOKERS, ORBITZ, TRAVELOCITY, WOTIF, VRBO, HOMEAWAYBRANDS};
    }

    static {
        Brand brand = new Brand("CHEAPTICKETS", 2);
        CHEAPTICKETS = brand;
        Brand brand2 = new Brand("EBOOKERS", 3);
        EBOOKERS = brand2;
        Brand brand3 = new Brand("ORBITZ", 4);
        ORBITZ = brand3;
        Brand brand4 = new Brand("TRAVELOCITY", 5);
        TRAVELOCITY = brand4;
        Brand brand5 = new Brand("WOTIF", 6);
        WOTIF = brand5;
        VRBO = new Brand("VRBO", 7);
        HOMEAWAYBRANDS = new Brand("HOMEAWAYBRANDS", 8);
        Brand[] brandArr$values = $values();
        $VALUES = brandArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(brandArr$values);
        INSTANCE = new Companion(null);
        comet = C41081x.m123634j(brand, brand2, brand3, brand4, brand5);
    }

    private Brand(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<Brand> getEntries() {
        return $ENTRIES;
    }

    public static Brand valueOf(String str) {
        return (Brand) Enum.valueOf(Brand.class, str);
    }

    public static Brand[] values() {
        return (Brand[]) $VALUES.clone();
    }
}
