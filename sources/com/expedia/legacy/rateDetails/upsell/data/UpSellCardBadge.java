package com.expedia.legacy.rateDetails.upsell.data;

import com.expedia.flights.C14424R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UpSellCardData.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/data/UpSellCardBadge;", "", "resId", "", "<init>", "(Ljava/lang/String;II)V", "getResId", "()I", "NO_BADGE", "CHEAPEST", "RECOMMENDED", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UpSellCardBadge {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UpSellCardBadge[] $VALUES;
    private final int resId;
    public static final UpSellCardBadge NO_BADGE = new UpSellCardBadge("NO_BADGE", 0, C14424R.string.not_offered_amenity_heading);
    public static final UpSellCardBadge CHEAPEST = new UpSellCardBadge("CHEAPEST", 1, C14424R.string.cheapest_amenity);
    public static final UpSellCardBadge RECOMMENDED = new UpSellCardBadge("RECOMMENDED", 2, C14424R.string.recommended_amenity);

    private static final /* synthetic */ UpSellCardBadge[] $values() {
        return new UpSellCardBadge[]{NO_BADGE, CHEAPEST, RECOMMENDED};
    }

    static {
        UpSellCardBadge[] upSellCardBadgeArr$values = $values();
        $VALUES = upSellCardBadgeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(upSellCardBadgeArr$values);
    }

    private UpSellCardBadge(String str, int i14, int i15) {
        this.resId = i15;
    }

    @NotNull
    public static EnumEntries<UpSellCardBadge> getEntries() {
        return $ENTRIES;
    }

    public static UpSellCardBadge valueOf(String str) {
        return (UpSellCardBadge) Enum.valueOf(UpSellCardBadge.class, str);
    }

    public static UpSellCardBadge[] values() {
        return (UpSellCardBadge[]) $VALUES.clone();
    }

    public final int getResId() {
        return this.resId;
    }
}
