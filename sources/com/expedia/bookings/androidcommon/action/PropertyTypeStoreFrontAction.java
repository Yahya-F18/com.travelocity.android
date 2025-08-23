package com.expedia.bookings.androidcommon.action;

import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.q33;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyTypeStoreFrontAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J<\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0011¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/PropertyTypeStoreFrontAction;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "", "url", "Lke/l;", "analytics", "type", "Lmd0/q33;", "view", "<init>", "(Ljava/lang/String;Lke/l;Ljava/lang/String;Lmd0/q33;)V", "component1", "()Ljava/lang/String;", "component2", "()Lke/l;", "component3", "component4", "()Lmd0/q33;", "copy", "(Ljava/lang/String;Lke/l;Ljava/lang/String;Lmd0/q33;)Lcom/expedia/bookings/androidcommon/action/PropertyTypeStoreFrontAction;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "Lke/l;", "getAnalytics", "getType", "Lmd0/q33;", "getView", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PropertyTypeStoreFrontAction implements StorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final ClientSideAnalytics analytics;
    private final String type;

    @NotNull
    private final String url;
    private final q33 view;

    public PropertyTypeStoreFrontAction(@NotNull String url, @NotNull ClientSideAnalytics analytics, String str, q33 q33Var) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.url = url;
        this.analytics = analytics;
        this.type = str;
        this.view = q33Var;
    }

    public static /* synthetic */ PropertyTypeStoreFrontAction copy$default(PropertyTypeStoreFrontAction propertyTypeStoreFrontAction, String str, ClientSideAnalytics clientSideAnalytics, String str2, q33 q33Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = propertyTypeStoreFrontAction.url;
        }
        if ((i14 & 2) != 0) {
            clientSideAnalytics = propertyTypeStoreFrontAction.analytics;
        }
        if ((i14 & 4) != 0) {
            str2 = propertyTypeStoreFrontAction.type;
        }
        if ((i14 & 8) != 0) {
            q33Var = propertyTypeStoreFrontAction.view;
        }
        return propertyTypeStoreFrontAction.copy(str, clientSideAnalytics, str2, q33Var);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final q33 getView() {
        return this.view;
    }

    @NotNull
    public final PropertyTypeStoreFrontAction copy(@NotNull String url, @NotNull ClientSideAnalytics analytics, String type, q33 view) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new PropertyTypeStoreFrontAction(url, analytics, type, view);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyTypeStoreFrontAction)) {
            return false;
        }
        PropertyTypeStoreFrontAction propertyTypeStoreFrontAction = (PropertyTypeStoreFrontAction) other;
        return Intrinsics.m123810e(this.url, propertyTypeStoreFrontAction.url) && Intrinsics.m123810e(this.analytics, propertyTypeStoreFrontAction.analytics) && Intrinsics.m123810e(this.type, propertyTypeStoreFrontAction.type) && this.view == propertyTypeStoreFrontAction.view;
    }

    @NotNull
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final q33 getView() {
        return this.view;
    }

    public int hashCode() {
        int iHashCode = ((this.url.hashCode() * 31) + this.analytics.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        q33 q33Var = this.view;
        return iHashCode2 + (q33Var != null ? q33Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyTypeStoreFrontAction(url=" + this.url + ", analytics=" + this.analytics + ", type=" + this.type + ", view=" + this.view + ")";
    }

    public /* synthetic */ PropertyTypeStoreFrontAction(String str, ClientSideAnalytics clientSideAnalytics, String str2, q33 q33Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, clientSideAnalytics, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : q33Var);
    }
}
