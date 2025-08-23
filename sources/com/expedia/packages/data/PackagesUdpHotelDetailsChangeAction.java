package com.expedia.packages.data;

import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesUdpHotelDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/packages/data/PackagesUdpHotelDetailsChangeAction;", "", PillElement.JSON_PROPERTY_LABEL, "", "sessionInfo", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "analytics", "Lcom/expedia/packages/data/ClickAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Lcom/expedia/packages/data/ClickAnalytics;)V", "getLabel", "()Ljava/lang/String;", "getSessionInfo", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getAnalytics", "()Lcom/expedia/packages/data/ClickAnalytics;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackagesUdpHotelDetailsChangeAction {
    public static final int $stable = 8;

    @NotNull
    private final ClickAnalytics analytics;

    @NotNull
    private final String label;

    @NotNull
    private final MultiItemSessionInfo sessionInfo;

    public PackagesUdpHotelDetailsChangeAction(@NotNull String label, @NotNull MultiItemSessionInfo sessionInfo, @NotNull ClickAnalytics analytics) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.label = label;
        this.sessionInfo = sessionInfo;
        this.analytics = analytics;
    }

    public static /* synthetic */ PackagesUdpHotelDetailsChangeAction copy$default(PackagesUdpHotelDetailsChangeAction packagesUdpHotelDetailsChangeAction, String str, MultiItemSessionInfo multiItemSessionInfo, ClickAnalytics clickAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packagesUdpHotelDetailsChangeAction.label;
        }
        if ((i14 & 2) != 0) {
            multiItemSessionInfo = packagesUdpHotelDetailsChangeAction.sessionInfo;
        }
        if ((i14 & 4) != 0) {
            clickAnalytics = packagesUdpHotelDetailsChangeAction.analytics;
        }
        return packagesUdpHotelDetailsChangeAction.copy(str, multiItemSessionInfo, clickAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final MultiItemSessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ClickAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final PackagesUdpHotelDetailsChangeAction copy(@NotNull String label, @NotNull MultiItemSessionInfo sessionInfo, @NotNull ClickAnalytics analytics) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new PackagesUdpHotelDetailsChangeAction(label, sessionInfo, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesUdpHotelDetailsChangeAction)) {
            return false;
        }
        PackagesUdpHotelDetailsChangeAction packagesUdpHotelDetailsChangeAction = (PackagesUdpHotelDetailsChangeAction) other;
        return Intrinsics.m123810e(this.label, packagesUdpHotelDetailsChangeAction.label) && Intrinsics.m123810e(this.sessionInfo, packagesUdpHotelDetailsChangeAction.sessionInfo) && Intrinsics.m123810e(this.analytics, packagesUdpHotelDetailsChangeAction.analytics);
    }

    @NotNull
    public final ClickAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final MultiItemSessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.sessionInfo.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackagesUdpHotelDetailsChangeAction(label=" + this.label + ", sessionInfo=" + this.sessionInfo + ", analytics=" + this.analytics + ")";
    }
}
