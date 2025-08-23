package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripAssistance;", "", "isEnabled", "", "notifications", "Lcom/expedia/bookings/itin/tripstore/data/TripNotifications;", "<init>", "(ZLcom/expedia/bookings/itin/tripstore/data/TripNotifications;)V", "()Z", "getNotifications", "()Lcom/expedia/bookings/itin/tripstore/data/TripNotifications;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripAssistance {
    private final boolean isEnabled;

    @NotNull
    private final TripNotifications notifications;

    public TripAssistance(boolean z14, @NotNull TripNotifications notifications) {
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        this.isEnabled = z14;
        this.notifications = notifications;
    }

    public static /* synthetic */ TripAssistance copy$default(TripAssistance tripAssistance, boolean z14, TripNotifications tripNotifications, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = tripAssistance.isEnabled;
        }
        if ((i14 & 2) != 0) {
            tripNotifications = tripAssistance.notifications;
        }
        return tripAssistance.copy(z14, tripNotifications);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final TripNotifications getNotifications() {
        return this.notifications;
    }

    @NotNull
    public final TripAssistance copy(boolean isEnabled, @NotNull TripNotifications notifications) {
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        return new TripAssistance(isEnabled, notifications);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripAssistance)) {
            return false;
        }
        TripAssistance tripAssistance = (TripAssistance) other;
        return this.isEnabled == tripAssistance.isEnabled && Intrinsics.m123810e(this.notifications, tripAssistance.notifications);
    }

    @NotNull
    public final TripNotifications getNotifications() {
        return this.notifications;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isEnabled) * 31) + this.notifications.hashCode();
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "TripAssistance(isEnabled=" + this.isEnabled + ", notifications=" + this.notifications + ")";
    }
}
