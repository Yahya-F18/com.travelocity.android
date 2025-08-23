package com.expedia.bookings.sdui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n23.InterfaceC53632e;
import org.jetbrains.annotations.NotNull;
import x23.BadgeInfo;

/* compiled from: TripsBadgeViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsBadgeViewModel;", "Ln23/e;", "Lx23/a;", "badgeInfo", "<init>", "(Lx23/a;)V", "component1", "()Lx23/a;", "copy", "(Lx23/a;)Lcom/expedia/bookings/sdui/TripsBadgeViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lx23/a;", "getBadgeInfo", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsBadgeViewModel implements InterfaceC53632e {
    public static final int $stable = BadgeInfo.f336871f;

    @NotNull
    private final BadgeInfo badgeInfo;

    public TripsBadgeViewModel(@NotNull BadgeInfo badgeInfo) {
        Intrinsics.checkNotNullParameter(badgeInfo, "badgeInfo");
        this.badgeInfo = badgeInfo;
    }

    public static /* synthetic */ TripsBadgeViewModel copy$default(TripsBadgeViewModel tripsBadgeViewModel, BadgeInfo badgeInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            badgeInfo = tripsBadgeViewModel.badgeInfo;
        }
        return tripsBadgeViewModel.copy(badgeInfo);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final BadgeInfo getBadgeInfo() {
        return this.badgeInfo;
    }

    @NotNull
    public final TripsBadgeViewModel copy(@NotNull BadgeInfo badgeInfo) {
        Intrinsics.checkNotNullParameter(badgeInfo, "badgeInfo");
        return new TripsBadgeViewModel(badgeInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsBadgeViewModel) && Intrinsics.m123810e(this.badgeInfo, ((TripsBadgeViewModel) other).badgeInfo);
    }

    @Override // n23.InterfaceC53632e
    @NotNull
    public BadgeInfo getBadgeInfo() {
        return this.badgeInfo;
    }

    public int hashCode() {
        return this.badgeInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsBadgeViewModel(badgeInfo=" + this.badgeInfo + ")";
    }
}
