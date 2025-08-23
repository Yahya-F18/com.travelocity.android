package com.expedia.legacy.search.p123vm;

import com.expedia.bookings.data.TravelerCounts;
import kotlin.Metadata;

/* compiled from: TravelerInfantSelectionManager.kt */
@Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001b\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\b\u001a\n \u0004*\u0004\u0018\u00010\t0\t¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\b\u0010\n¨\u0006\f"}, m122960d2 = {"com/expedia/legacy/search/vm/TravelerInfantSelectionManager$1$1", "", "travelers", "Lcom/expedia/bookings/data/TravelerCounts;", "kotlin.jvm.PlatformType", "getTravelers", "()Lcom/expedia/bookings/data/TravelerCounts;", "Lcom/expedia/bookings/data/TravelerCounts;", "isInfantInLap", "", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelerInfantSelectionManager$1$1 {
    private final Boolean isInfantInLap;
    private final TravelerCounts travelers;

    public TravelerInfantSelectionManager$1$1(TravelerCounts travelerCounts, Boolean bool) {
        this.travelers = travelerCounts;
        this.isInfantInLap = bool;
    }

    public final TravelerCounts getTravelers() {
        return this.travelers;
    }

    /* renamed from: isInfantInLap, reason: from getter */
    public final Boolean getIsInfantInLap() {
        return this.isInfantInLap;
    }
}
