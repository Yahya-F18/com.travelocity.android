package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/DeepLinkAction;", "Lcom/expedia/bookings/androidcommon/action/TrackableAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Lcom/expedia/bookings/androidcommon/action/EGAction;", "uri", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getUri", "()Ljava/lang/String;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "actionTypeId", "getActionTypeId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DeepLinkAction implements TrackableAction, NavigateFromStorefrontAction, EGAction {
    public static final int $stable = 8;

    @NotNull
    private final String actionTypeId;

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final String uri;

    public DeepLinkAction(@NotNull String uri, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.uri = uri;
        this.analytics = analytics;
        this.actionTypeId = "deep_link";
    }

    public static /* synthetic */ DeepLinkAction copy$default(DeepLinkAction deepLinkAction, String str, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = deepLinkAction.uri;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = deepLinkAction.analytics;
        }
        return deepLinkAction.copy(str, sDUIAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final DeepLinkAction copy(@NotNull String uri, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new DeepLinkAction(uri, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeepLinkAction)) {
            return false;
        }
        DeepLinkAction deepLinkAction = (DeepLinkAction) other;
        return Intrinsics.m123810e(this.uri, deepLinkAction.uri) && Intrinsics.m123810e(this.analytics, deepLinkAction.analytics);
    }

    @Override // com.expedia.bookings.androidcommon.action.EGAction
    @NotNull
    public String getActionTypeId() {
        return this.actionTypeId;
    }

    @Override // com.expedia.bookings.androidcommon.action.TrackableAction
    @NotNull
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return (this.uri.hashCode() * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeepLinkAction(uri=" + this.uri + ", analytics=" + this.analytics + ")";
    }
}
