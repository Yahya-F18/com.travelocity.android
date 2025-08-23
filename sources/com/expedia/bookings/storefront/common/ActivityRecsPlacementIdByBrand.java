package com.expedia.bookings.storefront.common;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActivityRecsPlacementIdByBrand.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/common/ActivityRecsPlacementIdByBrand;", "", "placementId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPlacementId", "()Ljava/lang/String;", "EXPEDIA", "CHEAPTICKETS", "EBOOKERS", "ORBITZ", "TRAVELOCITY", "WOTIF", OneKeyLoyaltyFragment.DEFAULT, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ActivityRecsPlacementIdByBrand {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActivityRecsPlacementIdByBrand[] $VALUES;

    @NotNull
    private final String placementId;
    public static final ActivityRecsPlacementIdByBrand EXPEDIA = new ActivityRecsPlacementIdByBrand("EXPEDIA", 0, "174");
    public static final ActivityRecsPlacementIdByBrand CHEAPTICKETS = new ActivityRecsPlacementIdByBrand("CHEAPTICKETS", 1, "174");
    public static final ActivityRecsPlacementIdByBrand EBOOKERS = new ActivityRecsPlacementIdByBrand("EBOOKERS", 2, "174");
    public static final ActivityRecsPlacementIdByBrand ORBITZ = new ActivityRecsPlacementIdByBrand("ORBITZ", 3, "174");
    public static final ActivityRecsPlacementIdByBrand TRAVELOCITY = new ActivityRecsPlacementIdByBrand("TRAVELOCITY", 4, "174");
    public static final ActivityRecsPlacementIdByBrand WOTIF = new ActivityRecsPlacementIdByBrand("WOTIF", 5, "174");
    public static final ActivityRecsPlacementIdByBrand DEFAULT = new ActivityRecsPlacementIdByBrand(OneKeyLoyaltyFragment.DEFAULT, 6, "0");

    private static final /* synthetic */ ActivityRecsPlacementIdByBrand[] $values() {
        return new ActivityRecsPlacementIdByBrand[]{EXPEDIA, CHEAPTICKETS, EBOOKERS, ORBITZ, TRAVELOCITY, WOTIF, DEFAULT};
    }

    static {
        ActivityRecsPlacementIdByBrand[] activityRecsPlacementIdByBrandArr$values = $values();
        $VALUES = activityRecsPlacementIdByBrandArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(activityRecsPlacementIdByBrandArr$values);
    }

    private ActivityRecsPlacementIdByBrand(String str, int i14, String str2) {
        this.placementId = str2;
    }

    @NotNull
    public static EnumEntries<ActivityRecsPlacementIdByBrand> getEntries() {
        return $ENTRIES;
    }

    public static ActivityRecsPlacementIdByBrand valueOf(String str) {
        return (ActivityRecsPlacementIdByBrand) Enum.valueOf(ActivityRecsPlacementIdByBrand.class, str);
    }

    public static ActivityRecsPlacementIdByBrand[] values() {
        return (ActivityRecsPlacementIdByBrand[]) $VALUES.clone();
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }
}
