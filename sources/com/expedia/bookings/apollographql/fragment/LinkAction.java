package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.UILinkTarget;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LinkAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002#$B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/LinkAction;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/fragment/LinkAction$Resource;", "resource", "Lcom/expedia/bookings/apollographql/type/UILinkTarget;", "target", "Lcom/expedia/bookings/apollographql/fragment/LinkAction$Analytics;", "analytics", "<init>", "(Lcom/expedia/bookings/apollographql/fragment/LinkAction$Resource;Lcom/expedia/bookings/apollographql/type/UILinkTarget;Lcom/expedia/bookings/apollographql/fragment/LinkAction$Analytics;)V", "component1", "()Lcom/expedia/bookings/apollographql/fragment/LinkAction$Resource;", "component2", "()Lcom/expedia/bookings/apollographql/type/UILinkTarget;", "component3", "()Lcom/expedia/bookings/apollographql/fragment/LinkAction$Analytics;", "copy", "(Lcom/expedia/bookings/apollographql/fragment/LinkAction$Resource;Lcom/expedia/bookings/apollographql/type/UILinkTarget;Lcom/expedia/bookings/apollographql/fragment/LinkAction$Analytics;)Lcom/expedia/bookings/apollographql/fragment/LinkAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/fragment/LinkAction$Resource;", "getResource", "Lcom/expedia/bookings/apollographql/type/UILinkTarget;", "getTarget", "Lcom/expedia/bookings/apollographql/fragment/LinkAction$Analytics;", "getAnalytics", "Resource", "Analytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LinkAction implements InterfaceC46486m0 {

    @NotNull
    private final Analytics analytics;

    @NotNull
    private final Resource resource;

    @NotNull
    private final UILinkTarget target;

    /* compiled from: LinkAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/LinkAction$Analytics;", "", "__typename", "", "clientAnalytics", "Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;)V", "get__typename", "()Ljava/lang/String;", "getClientAnalytics", "()Lcom/expedia/bookings/apollographql/fragment/ClientAnalytics;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Analytics {

        @NotNull
        private final String __typename;

        @NotNull
        private final ClientAnalytics clientAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientAnalytics clientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
            this.__typename = __typename;
            this.clientAnalytics = clientAnalytics;
        }

        public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, ClientAnalytics clientAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = analytics.__typename;
            }
            if ((i14 & 2) != 0) {
                clientAnalytics = analytics.clientAnalytics;
            }
            return analytics.copy(str, clientAnalytics);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ClientAnalytics getClientAnalytics() {
            return this.clientAnalytics;
        }

        @NotNull
        public final Analytics copy(@NotNull String __typename, @NotNull ClientAnalytics clientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientAnalytics, "clientAnalytics");
            return new Analytics(__typename, clientAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientAnalytics, analytics.clientAnalytics);
        }

        @NotNull
        public final ClientAnalytics getClientAnalytics() {
            return this.clientAnalytics;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientAnalytics=" + this.clientAnalytics + ")";
        }
    }

    /* compiled from: LinkAction.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/LinkAction$Resource;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Resource {

        @NotNull
        private final String value;

        public Resource(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ Resource copy$default(Resource resource, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = resource.value;
            }
            return resource.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Resource copy(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Resource(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Resource) && Intrinsics.m123810e(this.value, ((Resource) other).value);
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Resource(value=" + this.value + ")";
        }
    }

    public LinkAction(@NotNull Resource resource, @NotNull UILinkTarget target, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.resource = resource;
        this.target = target;
        this.analytics = analytics;
    }

    public static /* synthetic */ LinkAction copy$default(LinkAction linkAction, Resource resource, UILinkTarget uILinkTarget, Analytics analytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            resource = linkAction.resource;
        }
        if ((i14 & 2) != 0) {
            uILinkTarget = linkAction.target;
        }
        if ((i14 & 4) != 0) {
            analytics = linkAction.analytics;
        }
        return linkAction.copy(resource, uILinkTarget, analytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Resource getResource() {
        return this.resource;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final UILinkTarget getTarget() {
        return this.target;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final LinkAction copy(@NotNull Resource resource, @NotNull UILinkTarget target, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new LinkAction(resource, target, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkAction)) {
            return false;
        }
        LinkAction linkAction = (LinkAction) other;
        return Intrinsics.m123810e(this.resource, linkAction.resource) && this.target == linkAction.target && Intrinsics.m123810e(this.analytics, linkAction.analytics);
    }

    @NotNull
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final Resource getResource() {
        return this.resource;
    }

    @NotNull
    public final UILinkTarget getTarget() {
        return this.target;
    }

    public int hashCode() {
        return (((this.resource.hashCode() * 31) + this.target.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "LinkAction(resource=" + this.resource + ", target=" + this.target + ", analytics=" + this.analytics + ")";
    }
}
