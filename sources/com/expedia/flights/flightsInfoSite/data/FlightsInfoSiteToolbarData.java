package com.expedia.flights.flightsInfoSite.data;

import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.mc1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteToolbarData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;", "", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lmd0/mc1;", "step", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/mc1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lmd0/mc1;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lmd0/mc1;)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "setSubtitle", "(Ljava/lang/String;)V", "Lmd0/mc1;", "getStep", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsInfoSiteToolbarData {
    public static final int $stable = 8;

    @NotNull
    private final mc1 step;

    @NotNull
    private String subtitle;

    @NotNull
    private final String title;

    public FlightsInfoSiteToolbarData(@NotNull String title, @NotNull String subtitle, @NotNull mc1 step) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(step, "step");
        this.title = title;
        this.subtitle = subtitle;
        this.step = step;
    }

    public static /* synthetic */ FlightsInfoSiteToolbarData copy$default(FlightsInfoSiteToolbarData flightsInfoSiteToolbarData, String str, String str2, mc1 mc1Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsInfoSiteToolbarData.title;
        }
        if ((i14 & 2) != 0) {
            str2 = flightsInfoSiteToolbarData.subtitle;
        }
        if ((i14 & 4) != 0) {
            mc1Var = flightsInfoSiteToolbarData.step;
        }
        return flightsInfoSiteToolbarData.copy(str, str2, mc1Var);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final mc1 getStep() {
        return this.step;
    }

    @NotNull
    public final FlightsInfoSiteToolbarData copy(@NotNull String title, @NotNull String subtitle, @NotNull mc1 step) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(step, "step");
        return new FlightsInfoSiteToolbarData(title, subtitle, step);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsInfoSiteToolbarData)) {
            return false;
        }
        FlightsInfoSiteToolbarData flightsInfoSiteToolbarData = (FlightsInfoSiteToolbarData) other;
        return Intrinsics.m123810e(this.title, flightsInfoSiteToolbarData.title) && Intrinsics.m123810e(this.subtitle, flightsInfoSiteToolbarData.subtitle) && this.step == flightsInfoSiteToolbarData.step;
    }

    @NotNull
    public final mc1 getStep() {
        return this.step;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.step.hashCode();
    }

    public final void setSubtitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subtitle = str;
    }

    @NotNull
    public String toString() {
        return "FlightsInfoSiteToolbarData(title=" + this.title + ", subtitle=" + this.subtitle + ", step=" + this.step + ")";
    }
}
