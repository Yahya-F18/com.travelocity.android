package com.expedia.bookings.storefront.common;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DestinationRecsPlacementIdByBrand.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/storefront/common/DestinationRecsPlacementIdByBrand;", "", "placementId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPlacementId", "()Ljava/lang/String;", "EXPEDIA", "CHEAPTICKETS", "EBOOKERS", "ORBITZ", "TRAVELOCITY", "WOTIF", "HCOM", OneKeyLoyaltyFragment.DEFAULT, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DestinationRecsPlacementIdByBrand {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DestinationRecsPlacementIdByBrand[] $VALUES;

    @NotNull
    private final String placementId;
    public static final DestinationRecsPlacementIdByBrand EXPEDIA = new DestinationRecsPlacementIdByBrand("EXPEDIA", 0, "145");
    public static final DestinationRecsPlacementIdByBrand CHEAPTICKETS = new DestinationRecsPlacementIdByBrand("CHEAPTICKETS", 1, "146");
    public static final DestinationRecsPlacementIdByBrand EBOOKERS = new DestinationRecsPlacementIdByBrand("EBOOKERS", 2, "146");
    public static final DestinationRecsPlacementIdByBrand ORBITZ = new DestinationRecsPlacementIdByBrand("ORBITZ", 3, "146");
    public static final DestinationRecsPlacementIdByBrand TRAVELOCITY = new DestinationRecsPlacementIdByBrand("TRAVELOCITY", 4, "146");
    public static final DestinationRecsPlacementIdByBrand WOTIF = new DestinationRecsPlacementIdByBrand("WOTIF", 5, "146");
    public static final DestinationRecsPlacementIdByBrand HCOM = new DestinationRecsPlacementIdByBrand("HCOM", 6, "147");
    public static final DestinationRecsPlacementIdByBrand DEFAULT = new DestinationRecsPlacementIdByBrand(OneKeyLoyaltyFragment.DEFAULT, 7, "0");

    private static final /* synthetic */ DestinationRecsPlacementIdByBrand[] $values() {
        return new DestinationRecsPlacementIdByBrand[]{EXPEDIA, CHEAPTICKETS, EBOOKERS, ORBITZ, TRAVELOCITY, WOTIF, HCOM, DEFAULT};
    }

    static {
        DestinationRecsPlacementIdByBrand[] destinationRecsPlacementIdByBrandArr$values = $values();
        $VALUES = destinationRecsPlacementIdByBrandArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(destinationRecsPlacementIdByBrandArr$values);
    }

    private DestinationRecsPlacementIdByBrand(String str, int i14, String str2) {
        this.placementId = str2;
    }

    @NotNull
    public static EnumEntries<DestinationRecsPlacementIdByBrand> getEntries() {
        return $ENTRIES;
    }

    public static DestinationRecsPlacementIdByBrand valueOf(String str) {
        return (DestinationRecsPlacementIdByBrand) Enum.valueOf(DestinationRecsPlacementIdByBrand.class, str);
    }

    public static DestinationRecsPlacementIdByBrand[] values() {
        return (DestinationRecsPlacementIdByBrand[]) $VALUES.clone();
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }
}
