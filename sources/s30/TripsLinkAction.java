package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cx3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsLinkAction.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001c B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(¨\u0006)"}, m122960d2 = {"Ls30/td;", "Lma/m0;", "", "__typename", "Ls30/td$a;", "clickstreamAnalytics", "Ls30/td$b;", "resource", "Lmd0/cx3;", "target", "Ls30/g2;", "tripsActionFields", "<init>", "(Ljava/lang/String;Ls30/td$a;Ls30/td$b;Lmd0/cx3;Ls30/g2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ls30/td$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/td$a;", PhoneLaunchActivity.TAG, "Ls30/td$b;", "b", "()Ls30/td$b;", "g", "Lmd0/cx3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/cx3;", "h", "Ls30/g2;", "()Ls30/g2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.td, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsLinkAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClickstreamAnalytics clickstreamAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Resource resource;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final cx3 target;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsActionFields tripsActionFields;

    /* compiled from: TripsLinkAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/td$a;", "", "", "__typename", "Lke/c;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Lke/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c;", "()Lke/c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.td$a, reason: from toString */
    public static final /* data */ class ClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClickstreamAnalytics clickstreamAnalytics;

        public ClickstreamAnalytics(@NotNull String __typename, @NotNull ke.ClickstreamAnalytics clickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickstreamAnalytics, "clickstreamAnalytics");
            this.__typename = __typename;
            this.clickstreamAnalytics = clickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClickstreamAnalytics getClickstreamAnalytics() {
            return this.clickstreamAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickstreamAnalytics)) {
                return false;
            }
            ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickstreamAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalytics, clickstreamAnalytics.clickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytics(__typename=" + this.__typename + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
        }
    }

    /* compiled from: TripsLinkAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/td$b;", "", "", "__typename", "Lke/p4;", "uri", "<init>", "(Ljava/lang/String;Lke/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/p4;", "()Lke/p4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.td$b, reason: from toString */
    public static final /* data */ class Resource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        public Resource(@NotNull String __typename, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.__typename = __typename;
            this.uri = uri;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) other;
            return Intrinsics.m123810e(this.__typename, resource.__typename) && Intrinsics.m123810e(this.uri, resource.uri);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "Resource(__typename=" + this.__typename + ", uri=" + this.uri + ")";
        }
    }

    public TripsLinkAction(@NotNull String __typename, ClickstreamAnalytics clickstreamAnalytics, @NotNull Resource resource, @NotNull cx3 target, @NotNull TripsActionFields tripsActionFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(tripsActionFields, "tripsActionFields");
        this.__typename = __typename;
        this.clickstreamAnalytics = clickstreamAnalytics;
        this.resource = resource;
        this.target = target;
        this.tripsActionFields = tripsActionFields;
    }

    /* renamed from: a, reason: from getter */
    public final ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Resource getResource() {
        return this.resource;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final cx3 getTarget() {
        return this.target;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TripsActionFields getTripsActionFields() {
        return this.tripsActionFields;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsLinkAction)) {
            return false;
        }
        TripsLinkAction tripsLinkAction = (TripsLinkAction) other;
        return Intrinsics.m123810e(this.__typename, tripsLinkAction.__typename) && Intrinsics.m123810e(this.clickstreamAnalytics, tripsLinkAction.clickstreamAnalytics) && Intrinsics.m123810e(this.resource, tripsLinkAction.resource) && this.target == tripsLinkAction.target && Intrinsics.m123810e(this.tripsActionFields, tripsLinkAction.tripsActionFields);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        ClickstreamAnalytics clickstreamAnalytics = this.clickstreamAnalytics;
        return ((((((iHashCode + (clickstreamAnalytics == null ? 0 : clickstreamAnalytics.hashCode())) * 31) + this.resource.hashCode()) * 31) + this.target.hashCode()) * 31) + this.tripsActionFields.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsLinkAction(__typename=" + this.__typename + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ", resource=" + this.resource + ", target=" + this.target + ", tripsActionFields=" + this.tripsActionFields + ")";
    }
}
