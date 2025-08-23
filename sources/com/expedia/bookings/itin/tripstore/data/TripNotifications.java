package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripNotifications;", "", "userConsent", "Lcom/expedia/bookings/itin/tripstore/data/UserConsent;", "delay", "Lcom/expedia/bookings/itin/tripstore/data/Delay;", "delayV2", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/UserConsent;Lcom/expedia/bookings/itin/tripstore/data/Delay;Lcom/expedia/bookings/itin/tripstore/data/Delay;)V", "getUserConsent", "()Lcom/expedia/bookings/itin/tripstore/data/UserConsent;", "getDelay", "()Lcom/expedia/bookings/itin/tripstore/data/Delay;", "getDelayV2", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripNotifications {
    private final Delay delay;
    private final Delay delayV2;

    @NotNull
    private final UserConsent userConsent;

    public TripNotifications(@NotNull UserConsent userConsent, Delay delay, Delay delay2) {
        Intrinsics.checkNotNullParameter(userConsent, "userConsent");
        this.userConsent = userConsent;
        this.delay = delay;
        this.delayV2 = delay2;
    }

    public static /* synthetic */ TripNotifications copy$default(TripNotifications tripNotifications, UserConsent userConsent, Delay delay, Delay delay2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            userConsent = tripNotifications.userConsent;
        }
        if ((i14 & 2) != 0) {
            delay = tripNotifications.delay;
        }
        if ((i14 & 4) != 0) {
            delay2 = tripNotifications.delayV2;
        }
        return tripNotifications.copy(userConsent, delay, delay2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserConsent getUserConsent() {
        return this.userConsent;
    }

    /* renamed from: component2, reason: from getter */
    public final Delay getDelay() {
        return this.delay;
    }

    /* renamed from: component3, reason: from getter */
    public final Delay getDelayV2() {
        return this.delayV2;
    }

    @NotNull
    public final TripNotifications copy(@NotNull UserConsent userConsent, Delay delay, Delay delayV2) {
        Intrinsics.checkNotNullParameter(userConsent, "userConsent");
        return new TripNotifications(userConsent, delay, delayV2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripNotifications)) {
            return false;
        }
        TripNotifications tripNotifications = (TripNotifications) other;
        return Intrinsics.m123810e(this.userConsent, tripNotifications.userConsent) && Intrinsics.m123810e(this.delay, tripNotifications.delay) && Intrinsics.m123810e(this.delayV2, tripNotifications.delayV2);
    }

    public final Delay getDelay() {
        return this.delay;
    }

    public final Delay getDelayV2() {
        return this.delayV2;
    }

    @NotNull
    public final UserConsent getUserConsent() {
        return this.userConsent;
    }

    public int hashCode() {
        int iHashCode = this.userConsent.hashCode() * 31;
        Delay delay = this.delay;
        int iHashCode2 = (iHashCode + (delay == null ? 0 : delay.hashCode())) * 31;
        Delay delay2 = this.delayV2;
        return iHashCode2 + (delay2 != null ? delay2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripNotifications(userConsent=" + this.userConsent + ", delay=" + this.delay + ", delayV2=" + this.delayV2 + ")";
    }
}
