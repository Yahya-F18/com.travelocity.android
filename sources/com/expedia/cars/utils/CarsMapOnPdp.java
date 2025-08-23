package com.expedia.cars.utils;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/utils/CarsMapOnPdp;", "", "<init>", "(Ljava/lang/String;I)V", OneKeyLoyaltyFragment.DEFAULT, "MAP_LINK_ONLY", "MAP_LINK_WITH_IMAGE", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsMapOnPdp {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CarsMapOnPdp[] $VALUES;
    public static final CarsMapOnPdp DEFAULT = new CarsMapOnPdp(OneKeyLoyaltyFragment.DEFAULT, 0);
    public static final CarsMapOnPdp MAP_LINK_ONLY = new CarsMapOnPdp("MAP_LINK_ONLY", 1);
    public static final CarsMapOnPdp MAP_LINK_WITH_IMAGE = new CarsMapOnPdp("MAP_LINK_WITH_IMAGE", 2);

    private static final /* synthetic */ CarsMapOnPdp[] $values() {
        return new CarsMapOnPdp[]{DEFAULT, MAP_LINK_ONLY, MAP_LINK_WITH_IMAGE};
    }

    static {
        CarsMapOnPdp[] carsMapOnPdpArr$values = $values();
        $VALUES = carsMapOnPdpArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(carsMapOnPdpArr$values);
    }

    private CarsMapOnPdp(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CarsMapOnPdp> getEntries() {
        return $ENTRIES;
    }

    public static CarsMapOnPdp valueOf(String str) {
        return (CarsMapOnPdp) Enum.valueOf(CarsMapOnPdp.class, str);
    }

    public static CarsMapOnPdp[] values() {
        return (CarsMapOnPdp[]) $VALUES.clone();
    }
}
