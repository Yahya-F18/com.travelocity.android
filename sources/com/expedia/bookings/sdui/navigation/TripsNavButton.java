package com.expedia.bookings.sdui.navigation;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsNavButton.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sdui/navigation/TripsNavButton;", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsNavButton {
    public static final int $stable = 8;
    private final SDUIAnalytics analytics;

    @NotNull
    private final DrawableResource.ResIdHolder icon;

    public TripsNavButton(@NotNull DrawableResource.ResIdHolder icon, SDUIAnalytics sDUIAnalytics) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.icon = icon;
        this.analytics = sDUIAnalytics;
    }

    public static /* synthetic */ TripsNavButton copy$default(TripsNavButton tripsNavButton, DrawableResource.ResIdHolder resIdHolder, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            resIdHolder = tripsNavButton.icon;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = tripsNavButton.analytics;
        }
        return tripsNavButton.copy(resIdHolder, sDUIAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final TripsNavButton copy(@NotNull DrawableResource.ResIdHolder icon, SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new TripsNavButton(icon, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsNavButton)) {
            return false;
        }
        TripsNavButton tripsNavButton = (TripsNavButton) other;
        return Intrinsics.m123810e(this.icon, tripsNavButton.icon) && Intrinsics.m123810e(this.analytics, tripsNavButton.analytics);
    }

    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    public int hashCode() {
        int iHashCode = this.icon.hashCode() * 31;
        SDUIAnalytics sDUIAnalytics = this.analytics;
        return iHashCode + (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsNavButton(icon=" + this.icon + ", analytics=" + this.analytics + ")";
    }
}
