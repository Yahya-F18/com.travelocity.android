package z20;

import a30.SponsoredContentClickAction;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ke.ClientSideIncludeURLsAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.uq4;
import org.jetbrains.annotations.NotNull;

/* compiled from: BrandResultsListingCarsAdFragment.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001:\u000b\"/)-.+%'?$;Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b)\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b/\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u00100\u001a\u0004\b\"\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b/\u00102\u001a\u0004\b%\u00103R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b$\u00104\u001a\u0004\b-\u00105R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b.\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lz20/x;", "Lma/m0;", "", "__typename", "Lz20/x$d;", "badge", "Lz20/x$j;", "logo", "heading", "paragraph", "Lz20/x$f;", "callToAction", "Lz20/x$g;", "clickAction", "Lz20/x$h;", "impressionAnalytics", "Lz20/x$i;", "link", "Lz20/x$e;", "beacons", "Lz20/x$b;", "adTransparencyTrigger", "<init>", "(Ljava/lang/String;Lz20/x$d;Lz20/x$j;Ljava/lang/String;Ljava/lang/String;Lz20/x$f;Lz20/x$g;Lz20/x$h;Lz20/x$i;Lz20/x$e;Lz20/x$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "k", "e", "Lz20/x$d;", "b", "()Lz20/x$d;", PhoneLaunchActivity.TAG, "Lz20/x$j;", "i", "()Lz20/x$j;", "g", "h", "j", "Lz20/x$f;", "()Lz20/x$f;", "Lz20/x$g;", "()Lz20/x$g;", "Lz20/x$h;", "()Lz20/x$h;", "l", "Lz20/x$i;", "()Lz20/x$i;", "m", "Lz20/x$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lz20/x$e;", "n", "Lz20/x$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lz20/x$b;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z20.x, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class BrandResultsListingCarsAdFragment implements InterfaceC46486m0 {

    /* renamed from: o */
    public static final int f357456o = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Badge badge;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Logo logo;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paragraph;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final CallToAction callToAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ClickAction clickAction;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final Link link;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Beacons beacons;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final AdTransparencyTrigger adTransparencyTrigger;

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006 "}, m122960d2 = {"Lz20/x$a;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lz20/x$k;", "resource", "Lmd0/uq4;", "target", "Lz20/x$c;", "analytics", "<init>", "(Ljava/lang/String;Lz20/x$k;Lmd0/uq4;Lz20/x$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/x$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lz20/x$k;", "Lmd0/uq4;", "d", "()Lmd0/uq4;", "Lz20/x$c;", "()Lz20/x$c;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Resource resource;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final uq4 target;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        public Action(String str, @NotNull Resource resource, @NotNull uq4 target, @NotNull Analytics analytics) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.accessibility = str;
            this.resource = resource;
            this.target = target;
            this.analytics = analytics;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Resource getResource() {
            return this.resource;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final uq4 getTarget() {
            return this.target;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.accessibility, action.accessibility) && Intrinsics.m123810e(this.resource, action.resource) && this.target == action.target && Intrinsics.m123810e(this.analytics, action.analytics);
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.resource.hashCode()) * 31) + this.target.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(accessibility=" + this.accessibility + ", resource=" + this.resource + ", target=" + this.target + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz20/x$b;", "", "", "__typename", "Lz20/d;", "adTransparencyTrigger", "<init>", "(Ljava/lang/String;Lz20/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/d;", "()Lz20/d;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$b, reason: from toString */
    public static final /* data */ class AdTransparencyTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final z20.AdTransparencyTrigger adTransparencyTrigger;

        public AdTransparencyTrigger(@NotNull String __typename, @NotNull z20.AdTransparencyTrigger adTransparencyTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(adTransparencyTrigger, "adTransparencyTrigger");
            this.__typename = __typename;
            this.adTransparencyTrigger = adTransparencyTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final z20.AdTransparencyTrigger getAdTransparencyTrigger() {
            return this.adTransparencyTrigger;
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
            if (!(other instanceof AdTransparencyTrigger)) {
                return false;
            }
            AdTransparencyTrigger adTransparencyTrigger = (AdTransparencyTrigger) other;
            return Intrinsics.m123810e(this.__typename, adTransparencyTrigger.__typename) && Intrinsics.m123810e(this.adTransparencyTrigger, adTransparencyTrigger.adTransparencyTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.adTransparencyTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdTransparencyTrigger(__typename=" + this.__typename + ", adTransparencyTrigger=" + this.adTransparencyTrigger + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz20/x$c;", "", "", "__typename", "Lke/s;", "clientSideIncludeURLsAnalytics", "<init>", "(Ljava/lang/String;Lke/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s;", "()Lke/s;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$c, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideIncludeURLsAnalytics, "clientSideIncludeURLsAnalytics");
            this.__typename = __typename;
            this.clientSideIncludeURLsAnalytics = clientSideIncludeURLsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideIncludeURLsAnalytics getClientSideIncludeURLsAnalytics() {
            return this.clientSideIncludeURLsAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideIncludeURLsAnalytics, analytics.clientSideIncludeURLsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideIncludeURLsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideIncludeURLsAnalytics=" + this.clientSideIncludeURLsAnalytics + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz20/x$d;", "", "", "__typename", "Lz20/x1;", "sponsoredContentAdBadge", "<init>", "(Ljava/lang/String;Lz20/x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/x1;", "()Lz20/x1;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$d, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SponsoredContentAdBadge sponsoredContentAdBadge;

        public Badge(@NotNull String __typename, @NotNull SponsoredContentAdBadge sponsoredContentAdBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sponsoredContentAdBadge, "sponsoredContentAdBadge");
            this.__typename = __typename;
            this.sponsoredContentAdBadge = sponsoredContentAdBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContentAdBadge getSponsoredContentAdBadge() {
            return this.sponsoredContentAdBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.sponsoredContentAdBadge, badge.sponsoredContentAdBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sponsoredContentAdBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", sponsoredContentAdBadge=" + this.sponsoredContentAdBadge + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz20/x$e;", "", "", "__typename", "Lz20/z1;", "sponsoredContentBeacon", "<init>", "(Ljava/lang/String;Lz20/z1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/z1;", "()Lz20/z1;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$e, reason: from toString */
    public static final /* data */ class Beacons {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SponsoredContentBeacon sponsoredContentBeacon;

        public Beacons(@NotNull String __typename, @NotNull SponsoredContentBeacon sponsoredContentBeacon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sponsoredContentBeacon, "sponsoredContentBeacon");
            this.__typename = __typename;
            this.sponsoredContentBeacon = sponsoredContentBeacon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContentBeacon getSponsoredContentBeacon() {
            return this.sponsoredContentBeacon;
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
            if (!(other instanceof Beacons)) {
                return false;
            }
            Beacons beacons = (Beacons) other;
            return Intrinsics.m123810e(this.__typename, beacons.__typename) && Intrinsics.m123810e(this.sponsoredContentBeacon, beacons.sponsoredContentBeacon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sponsoredContentBeacon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Beacons(__typename=" + this.__typename + ", sponsoredContentBeacon=" + this.sponsoredContentBeacon + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lz20/x$f;", "", "", "__typename", TextNodeElement.JSON_PROPERTY_TEXT, "Lz20/x$a;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lz20/x$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lz20/x$a;", "()Lz20/x$a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$f, reason: from toString */
    public static final /* data */ class CallToAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        public CallToAction(@NotNull String __typename, @NotNull String text, @NotNull Action action) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(action, "action");
            this.__typename = __typename;
            this.text = text;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallToAction)) {
                return false;
            }
            CallToAction callToAction = (CallToAction) other;
            return Intrinsics.m123810e(this.__typename, callToAction.__typename) && Intrinsics.m123810e(this.text, callToAction.text) && Intrinsics.m123810e(this.action, callToAction.action);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.text.hashCode()) * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallToAction(__typename=" + this.__typename + ", text=" + this.text + ", action=" + this.action + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz20/x$g;", "", "", "__typename", "La30/d;", "sponsoredContentClickAction", "<init>", "(Ljava/lang/String;La30/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La30/d;", "()La30/d;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$g, reason: from toString */
    public static final /* data */ class ClickAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SponsoredContentClickAction sponsoredContentClickAction;

        public ClickAction(@NotNull String __typename, @NotNull SponsoredContentClickAction sponsoredContentClickAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sponsoredContentClickAction, "sponsoredContentClickAction");
            this.__typename = __typename;
            this.sponsoredContentClickAction = sponsoredContentClickAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContentClickAction getSponsoredContentClickAction() {
            return this.sponsoredContentClickAction;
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
            if (!(other instanceof ClickAction)) {
                return false;
            }
            ClickAction clickAction = (ClickAction) other;
            return Intrinsics.m123810e(this.__typename, clickAction.__typename) && Intrinsics.m123810e(this.sponsoredContentClickAction, clickAction.sponsoredContentClickAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sponsoredContentClickAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAction(__typename=" + this.__typename + ", sponsoredContentClickAction=" + this.sponsoredContentClickAction + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz20/x$h;", "", "", "__typename", "Lke/s;", "clientSideIncludeURLsAnalytics", "<init>", "(Ljava/lang/String;Lke/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s;", "()Lke/s;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$h, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideIncludeURLsAnalytics, "clientSideIncludeURLsAnalytics");
            this.__typename = __typename;
            this.clientSideIncludeURLsAnalytics = clientSideIncludeURLsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideIncludeURLsAnalytics getClientSideIncludeURLsAnalytics() {
            return this.clientSideIncludeURLsAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideIncludeURLsAnalytics, impressionAnalytics.clientSideIncludeURLsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideIncludeURLsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideIncludeURLsAnalytics=" + this.clientSideIncludeURLsAnalytics + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz20/x$i;", "", "", "__typename", "Lke/s3;", "uiLinkAction", "<init>", "(Ljava/lang/String;Lke/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s3;", "()Lke/s3;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$i, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiLinkAction uiLinkAction;

        public Link(@NotNull String __typename, @NotNull UiLinkAction uiLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
            this.__typename = __typename;
            this.uiLinkAction = uiLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiLinkAction getUiLinkAction() {
            return this.uiLinkAction;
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
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.__typename, link.__typename) && Intrinsics.m123810e(this.uiLinkAction, link.uiLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(__typename=" + this.__typename + ", uiLinkAction=" + this.uiLinkAction + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz20/x$j;", "", "", "__typename", "Lz20/q2;", "sponsoredContentLogo", "<init>", "(Ljava/lang/String;Lz20/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz20/q2;", "()Lz20/q2;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$j, reason: from toString */
    public static final /* data */ class Logo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SponsoredContentLogo sponsoredContentLogo;

        public Logo(@NotNull String __typename, @NotNull SponsoredContentLogo sponsoredContentLogo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sponsoredContentLogo, "sponsoredContentLogo");
            this.__typename = __typename;
            this.sponsoredContentLogo = sponsoredContentLogo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContentLogo getSponsoredContentLogo() {
            return this.sponsoredContentLogo;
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
            if (!(other instanceof Logo)) {
                return false;
            }
            Logo logo = (Logo) other;
            return Intrinsics.m123810e(this.__typename, logo.__typename) && Intrinsics.m123810e(this.sponsoredContentLogo, logo.sponsoredContentLogo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sponsoredContentLogo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Logo(__typename=" + this.__typename + ", sponsoredContentLogo=" + this.sponsoredContentLogo + ")";
        }
    }

    /* compiled from: BrandResultsListingCarsAdFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz20/x$k;", "", "", "__typename", "Lke/p4;", "uri", "<init>", "(Ljava/lang/String;Lke/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/p4;", "()Lke/p4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z20.x$k, reason: from toString */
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

    public BrandResultsListingCarsAdFragment(@NotNull String __typename, @NotNull Badge badge, Logo logo, @NotNull String heading, @NotNull String paragraph, CallToAction callToAction, ClickAction clickAction, @NotNull ImpressionAnalytics impressionAnalytics, @NotNull Link link, Beacons beacons, AdTransparencyTrigger adTransparencyTrigger) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(link, "link");
        this.__typename = __typename;
        this.badge = badge;
        this.logo = logo;
        this.heading = heading;
        this.paragraph = paragraph;
        this.callToAction = callToAction;
        this.clickAction = clickAction;
        this.impressionAnalytics = impressionAnalytics;
        this.link = link;
        this.beacons = beacons;
        this.adTransparencyTrigger = adTransparencyTrigger;
    }

    /* renamed from: a, reason: from getter */
    public final AdTransparencyTrigger getAdTransparencyTrigger() {
        return this.adTransparencyTrigger;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* renamed from: c, reason: from getter */
    public final Beacons getBeacons() {
        return this.beacons;
    }

    /* renamed from: d, reason: from getter */
    public final CallToAction getCallToAction() {
        return this.callToAction;
    }

    /* renamed from: e, reason: from getter */
    public final ClickAction getClickAction() {
        return this.clickAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrandResultsListingCarsAdFragment)) {
            return false;
        }
        BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment = (BrandResultsListingCarsAdFragment) other;
        return Intrinsics.m123810e(this.__typename, brandResultsListingCarsAdFragment.__typename) && Intrinsics.m123810e(this.badge, brandResultsListingCarsAdFragment.badge) && Intrinsics.m123810e(this.logo, brandResultsListingCarsAdFragment.logo) && Intrinsics.m123810e(this.heading, brandResultsListingCarsAdFragment.heading) && Intrinsics.m123810e(this.paragraph, brandResultsListingCarsAdFragment.paragraph) && Intrinsics.m123810e(this.callToAction, brandResultsListingCarsAdFragment.callToAction) && Intrinsics.m123810e(this.clickAction, brandResultsListingCarsAdFragment.clickAction) && Intrinsics.m123810e(this.impressionAnalytics, brandResultsListingCarsAdFragment.impressionAnalytics) && Intrinsics.m123810e(this.link, brandResultsListingCarsAdFragment.link) && Intrinsics.m123810e(this.beacons, brandResultsListingCarsAdFragment.beacons) && Intrinsics.m123810e(this.adTransparencyTrigger, brandResultsListingCarsAdFragment.adTransparencyTrigger);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.badge.hashCode()) * 31;
        Logo logo = this.logo;
        int iHashCode2 = (((((iHashCode + (logo == null ? 0 : logo.hashCode())) * 31) + this.heading.hashCode()) * 31) + this.paragraph.hashCode()) * 31;
        CallToAction callToAction = this.callToAction;
        int iHashCode3 = (iHashCode2 + (callToAction == null ? 0 : callToAction.hashCode())) * 31;
        ClickAction clickAction = this.clickAction;
        int iHashCode4 = (((((iHashCode3 + (clickAction == null ? 0 : clickAction.hashCode())) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.link.hashCode()) * 31;
        Beacons beacons = this.beacons;
        int iHashCode5 = (iHashCode4 + (beacons == null ? 0 : beacons.hashCode())) * 31;
        AdTransparencyTrigger adTransparencyTrigger = this.adTransparencyTrigger;
        return iHashCode5 + (adTransparencyTrigger != null ? adTransparencyTrigger.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final Logo getLogo() {
        return this.logo;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getParagraph() {
        return this.paragraph;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "BrandResultsListingCarsAdFragment(__typename=" + this.__typename + ", badge=" + this.badge + ", logo=" + this.logo + ", heading=" + this.heading + ", paragraph=" + this.paragraph + ", callToAction=" + this.callToAction + ", clickAction=" + this.clickAction + ", impressionAnalytics=" + this.impressionAnalytics + ", link=" + this.link + ", beacons=" + this.beacons + ", adTransparencyTrigger=" + this.adTransparencyTrigger + ")";
    }
}
