package kw;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsParagraph;
import ge.EgdsTextIconListItem;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC46996bm;
import md0.qq0;
import md0.uq4;
import org.jetbrains.annotations.NotNull;
import s30.TripsSaveItem;
import sy.PropertyPrice;

/* compiled from: OfferRecommendationCards.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001:\u00186$&@0*A4BCDE,F\"GH=IJ.9K;B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010(R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b&\u00102R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b.\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b,\u00108R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b0\u0010?¨\u0006L"}, m122960d2 = {"Lkw/a;", "Lma/m0;", "Lkw/a$j;", "media", "Lkw/a$f;", "heading", "", "Lkw/a$e;", "details", "Lkw/a$x;", "tripSaveItem", "Lkw/a$h;", "impression", "Lkw/a$c;", "cardAction", "Lkw/a$t;", AppsFlyerConstants.PRICE, "Lkw/a$b;", "badges", "Lkw/a$u;", "render", "<init>", "(Lkw/a$j;Lkw/a$f;Ljava/util/List;Lkw/a$x;Lkw/a$h;Lkw/a$c;Lkw/a$t;Lkw/a$b;Lkw/a$u;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkw/a$j;", PhoneLaunchActivity.TAG, "()Lkw/a$j;", "e", "Lkw/a$f;", "()Lkw/a$f;", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "Lkw/a$x;", "i", "()Lkw/a$x;", "h", "Lkw/a$h;", "()Lkw/a$h;", "Lkw/a$c;", "b", "()Lkw/a$c;", "j", "Lkw/a$t;", "()Lkw/a$t;", "k", "Lkw/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkw/a$b;", "l", "Lkw/a$u;", "()Lkw/a$u;", "x", "t", "u", "o", "s", "r", "n", "q", "w", "p", "m", Defaults.ABLY_VERSION_PARAM, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kw.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class OfferRecommendationCards implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Media media;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Detail> details;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripSaveItem tripSaveItem;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Impression impression;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final CardAction cardAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Price price;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Badges badges;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Render render;

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$a;", "", "", "__typename", "Lkw/o0;", "offersRecommendationClientSideAnalytics", "<init>", "(Ljava/lang/String;Lkw/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/o0;", "()Lkw/o0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationClientSideAnalytics offersRecommendationClientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull OffersRecommendationClientSideAnalytics offersRecommendationClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationClientSideAnalytics, "offersRecommendationClientSideAnalytics");
            this.__typename = __typename;
            this.offersRecommendationClientSideAnalytics = offersRecommendationClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationClientSideAnalytics getOffersRecommendationClientSideAnalytics() {
            return this.offersRecommendationClientSideAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.offersRecommendationClientSideAnalytics, analytics.offersRecommendationClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", offersRecommendationClientSideAnalytics=" + this.offersRecommendationClientSideAnalytics + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$b;", "", "", "__typename", "Lkw/a0;", "offersRecommendationBadges", "<init>", "(Ljava/lang/String;Lkw/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/a0;", "()Lkw/a0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$b, reason: from toString */
    public static final /* data */ class Badges {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationBadges offersRecommendationBadges;

        public Badges(@NotNull String __typename, @NotNull OffersRecommendationBadges offersRecommendationBadges) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationBadges, "offersRecommendationBadges");
            this.__typename = __typename;
            this.offersRecommendationBadges = offersRecommendationBadges;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationBadges getOffersRecommendationBadges() {
            return this.offersRecommendationBadges;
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
            if (!(other instanceof Badges)) {
                return false;
            }
            Badges badges = (Badges) other;
            return Intrinsics.m123810e(this.__typename, badges.__typename) && Intrinsics.m123810e(this.offersRecommendationBadges, badges.offersRecommendationBadges);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationBadges.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badges(__typename=" + this.__typename + ", offersRecommendationBadges=" + this.offersRecommendationBadges + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006 "}, m122960d2 = {"Lkw/a$c;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lkw/a$v;", "resource", "Lmd0/uq4;", "target", "Lkw/a$a;", "analytics", "<init>", "(Ljava/lang/String;Lkw/a$v;Lmd0/uq4;Lkw/a$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/a$v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkw/a$v;", "Lmd0/uq4;", "d", "()Lmd0/uq4;", "Lkw/a$a;", "()Lkw/a$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$c, reason: from toString */
    public static final /* data */ class CardAction {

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

        public CardAction(String str, @NotNull Resource resource, @NotNull uq4 target, @NotNull Analytics analytics) {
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
            if (!(other instanceof CardAction)) {
                return false;
            }
            CardAction cardAction = (CardAction) other;
            return Intrinsics.m123810e(this.accessibility, cardAction.accessibility) && Intrinsics.m123810e(this.resource, cardAction.resource) && this.target == cardAction.target && Intrinsics.m123810e(this.analytics, cardAction.analytics);
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.resource.hashCode()) * 31) + this.target.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardAction(accessibility=" + this.accessibility + ", resource=" + this.resource + ", target=" + this.target + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lkw/a$d;", "", "", "__typename", "Lkw/a$q;", "onProductRatingSummary", "Lkw/a$m;", "onEGDSTextIconList", "Lkw/a$k;", "onEGDSParagraph", "<init>", "(Ljava/lang/String;Lkw/a$q;Lkw/a$m;Lkw/a$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lkw/a$q;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkw/a$q;", "Lkw/a$m;", "()Lkw/a$m;", "Lkw/a$k;", "()Lkw/a$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$d, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnProductRatingSummary onProductRatingSummary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnEGDSTextIconList onEGDSTextIconList;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnEGDSParagraph onEGDSParagraph;

        public Content(@NotNull String __typename, OnProductRatingSummary onProductRatingSummary, OnEGDSTextIconList onEGDSTextIconList, OnEGDSParagraph onEGDSParagraph) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onProductRatingSummary = onProductRatingSummary;
            this.onEGDSTextIconList = onEGDSTextIconList;
            this.onEGDSParagraph = onEGDSParagraph;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSParagraph getOnEGDSParagraph() {
            return this.onEGDSParagraph;
        }

        /* renamed from: b, reason: from getter */
        public final OnEGDSTextIconList getOnEGDSTextIconList() {
            return this.onEGDSTextIconList;
        }

        /* renamed from: c, reason: from getter */
        public final OnProductRatingSummary getOnProductRatingSummary() {
            return this.onProductRatingSummary;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.onProductRatingSummary, content.onProductRatingSummary) && Intrinsics.m123810e(this.onEGDSTextIconList, content.onEGDSTextIconList) && Intrinsics.m123810e(this.onEGDSParagraph, content.onEGDSParagraph);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnProductRatingSummary onProductRatingSummary = this.onProductRatingSummary;
            int iHashCode2 = (iHashCode + (onProductRatingSummary == null ? 0 : onProductRatingSummary.hashCode())) * 31;
            OnEGDSTextIconList onEGDSTextIconList = this.onEGDSTextIconList;
            int iHashCode3 = (iHashCode2 + (onEGDSTextIconList == null ? 0 : onEGDSTextIconList.hashCode())) * 31;
            OnEGDSParagraph onEGDSParagraph = this.onEGDSParagraph;
            return iHashCode3 + (onEGDSParagraph != null ? onEGDSParagraph.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", onProductRatingSummary=" + this.onProductRatingSummary + ", onEGDSTextIconList=" + this.onEGDSTextIconList + ", onEGDSParagraph=" + this.onEGDSParagraph + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$e;", "", "", "heading", "Lkw/a$d;", "content", "<init>", "(Ljava/lang/String;Lkw/a$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/a$d;", "()Lkw/a$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$e, reason: from toString */
    public static final /* data */ class Detail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        public Detail(String str, @NotNull Content content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.heading = str;
            this.content = content;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        /* renamed from: b, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Detail)) {
                return false;
            }
            Detail detail = (Detail) other;
            return Intrinsics.m123810e(this.heading, detail.heading) && Intrinsics.m123810e(this.content, detail.content);
        }

        public int hashCode() {
            String str = this.heading;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "Detail(heading=" + this.heading + ", content=" + this.content + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lkw/a$f;", "", "", "title", "subTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$f, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String subTitle;

        public Heading(@NotNull String title, String str) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.subTitle = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.title, heading.title) && Intrinsics.m123810e(this.subTitle, heading.subTitle);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.subTitle;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Heading(title=" + this.title + ", subTitle=" + this.subTitle + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$g;", "", "", "__typename", "Lkw/a$n;", "onImage", "<init>", "(Ljava/lang/String;Lkw/a$n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/a$n;", "()Lkw/a$n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$g, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnImage1 onImage;

        public Image(@NotNull String __typename, @NotNull OnImage1 onImage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onImage, "onImage");
            this.__typename = __typename;
            this.onImage = onImage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnImage1 getOnImage() {
            return this.onImage;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.onImage, image.onImage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", onImage=" + this.onImage + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$h;", "", "", "__typename", "Lkw/o0;", "offersRecommendationClientSideAnalytics", "<init>", "(Ljava/lang/String;Lkw/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/o0;", "()Lkw/o0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$h, reason: from toString */
    public static final /* data */ class Impression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationClientSideAnalytics offersRecommendationClientSideAnalytics;

        public Impression(@NotNull String __typename, @NotNull OffersRecommendationClientSideAnalytics offersRecommendationClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationClientSideAnalytics, "offersRecommendationClientSideAnalytics");
            this.__typename = __typename;
            this.offersRecommendationClientSideAnalytics = offersRecommendationClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationClientSideAnalytics getOffersRecommendationClientSideAnalytics() {
            return this.offersRecommendationClientSideAnalytics;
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
            if (!(other instanceof Impression)) {
                return false;
            }
            Impression impression = (Impression) other;
            return Intrinsics.m123810e(this.__typename, impression.__typename) && Intrinsics.m123810e(this.offersRecommendationClientSideAnalytics, impression.offersRecommendationClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Impression(__typename=" + this.__typename + ", offersRecommendationClientSideAnalytics=" + this.offersRecommendationClientSideAnalytics + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$i;", "", "", "__typename", "Lge/u9;", "egdsTextIconListItem", "<init>", "(Ljava/lang/String;Lge/u9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/u9;", "()Lge/u9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$i, reason: from toString */
    public static final /* data */ class ListItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextIconListItem egdsTextIconListItem;

        public ListItem(@NotNull String __typename, @NotNull EgdsTextIconListItem egdsTextIconListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextIconListItem, "egdsTextIconListItem");
            this.__typename = __typename;
            this.egdsTextIconListItem = egdsTextIconListItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextIconListItem getEgdsTextIconListItem() {
            return this.egdsTextIconListItem;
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
            if (!(other instanceof ListItem)) {
                return false;
            }
            ListItem listItem = (ListItem) other;
            return Intrinsics.m123810e(this.__typename, listItem.__typename) && Intrinsics.m123810e(this.egdsTextIconListItem, listItem.egdsTextIconListItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextIconListItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "ListItem(__typename=" + this.__typename + ", egdsTextIconListItem=" + this.egdsTextIconListItem + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Lkw/a$j;", "", "", "__typename", "Lkw/a$o;", "onImage", "Lkw/a$s;", "onRecommendationMediaItem", "Lkw/a$r;", "onRecommendationImageGallery", "<init>", "(Ljava/lang/String;Lkw/a$o;Lkw/a$s;Lkw/a$r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lkw/a$o;", "()Lkw/a$o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkw/a$s;", "()Lkw/a$s;", "Lkw/a$r;", "()Lkw/a$r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$j, reason: from toString */
    public static final /* data */ class Media {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnImage onImage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnRecommendationMediaItem onRecommendationMediaItem;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnRecommendationImageGallery onRecommendationImageGallery;

        public Media(@NotNull String __typename, OnImage onImage, OnRecommendationMediaItem onRecommendationMediaItem, OnRecommendationImageGallery onRecommendationImageGallery) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onImage = onImage;
            this.onRecommendationMediaItem = onRecommendationMediaItem;
            this.onRecommendationImageGallery = onRecommendationImageGallery;
        }

        /* renamed from: a, reason: from getter */
        public final OnImage getOnImage() {
            return this.onImage;
        }

        /* renamed from: b, reason: from getter */
        public final OnRecommendationImageGallery getOnRecommendationImageGallery() {
            return this.onRecommendationImageGallery;
        }

        /* renamed from: c, reason: from getter */
        public final OnRecommendationMediaItem getOnRecommendationMediaItem() {
            return this.onRecommendationMediaItem;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return Intrinsics.m123810e(this.__typename, media.__typename) && Intrinsics.m123810e(this.onImage, media.onImage) && Intrinsics.m123810e(this.onRecommendationMediaItem, media.onRecommendationMediaItem) && Intrinsics.m123810e(this.onRecommendationImageGallery, media.onRecommendationImageGallery);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnImage onImage = this.onImage;
            int iHashCode2 = (iHashCode + (onImage == null ? 0 : onImage.hashCode())) * 31;
            OnRecommendationMediaItem onRecommendationMediaItem = this.onRecommendationMediaItem;
            int iHashCode3 = (iHashCode2 + (onRecommendationMediaItem == null ? 0 : onRecommendationMediaItem.hashCode())) * 31;
            OnRecommendationImageGallery onRecommendationImageGallery = this.onRecommendationImageGallery;
            return iHashCode3 + (onRecommendationImageGallery != null ? onRecommendationImageGallery.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Media(__typename=" + this.__typename + ", onImage=" + this.onImage + ", onRecommendationMediaItem=" + this.onRecommendationMediaItem + ", onRecommendationImageGallery=" + this.onRecommendationImageGallery + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$k;", "", "", "__typename", "Lge/i6;", "egdsParagraph", "<init>", "(Ljava/lang/String;Lge/i6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/i6;", "()Lge/i6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$k, reason: from toString */
    public static final /* data */ class OnEGDSParagraph {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsParagraph egdsParagraph;

        public OnEGDSParagraph(@NotNull String __typename, @NotNull EgdsParagraph egdsParagraph) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsParagraph, "egdsParagraph");
            this.__typename = __typename;
            this.egdsParagraph = egdsParagraph;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsParagraph getEgdsParagraph() {
            return this.egdsParagraph;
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
            if (!(other instanceof OnEGDSParagraph)) {
                return false;
            }
            OnEGDSParagraph onEGDSParagraph = (OnEGDSParagraph) other;
            return Intrinsics.m123810e(this.__typename, onEGDSParagraph.__typename) && Intrinsics.m123810e(this.egdsParagraph, onEGDSParagraph.egdsParagraph);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsParagraph.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSParagraph(__typename=" + this.__typename + ", egdsParagraph=" + this.egdsParagraph + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lkw/a$l;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$l, reason: from toString */
    public static final /* data */ class OnEGDSPlainText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnEGDSPlainText(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEGDSPlainText) && Intrinsics.m123810e(this.text, ((OnEGDSPlainText) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSPlainText(text=" + this.text + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lkw/a$m;", "", "", "egdsElementId", "", "Lkw/a$i;", "listItems", "Lmd0/qq0;", "size", "<init>", "(Ljava/lang/String;Ljava/util/List;Lmd0/qq0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/qq0;", "()Lmd0/qq0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$m, reason: from toString */
    public static final /* data */ class OnEGDSTextIconList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ListItem> listItems;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final qq0 size;

        public OnEGDSTextIconList(String str, @NotNull List<ListItem> listItems, qq0 qq0Var) {
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            this.egdsElementId = str;
            this.listItems = listItems;
            this.size = qq0Var;
        }

        /* renamed from: a, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        @NotNull
        /* renamed from: b */
        public final List<ListItem> m133005b() {
            return this.listItems;
        }

        /* renamed from: c, reason: from getter */
        public final qq0 getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSTextIconList)) {
                return false;
            }
            OnEGDSTextIconList onEGDSTextIconList = (OnEGDSTextIconList) other;
            return Intrinsics.m123810e(this.egdsElementId, onEGDSTextIconList.egdsElementId) && Intrinsics.m123810e(this.listItems, onEGDSTextIconList.listItems) && this.size == onEGDSTextIconList.size;
        }

        public int hashCode() {
            String str = this.egdsElementId;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.listItems.hashCode()) * 31;
            qq0 qq0Var = this.size;
            return iHashCode + (qq0Var != null ? qq0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnEGDSTextIconList(egdsElementId=" + this.egdsElementId + ", listItems=" + this.listItems + ", size=" + this.size + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$n;", "", "", "__typename", "Lkw/y0;", "offersRecommendationImage", "<init>", "(Ljava/lang/String;Lkw/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/y0;", "()Lkw/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$n, reason: from toString */
    public static final /* data */ class OnImage1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationImage offersRecommendationImage;

        public OnImage1(@NotNull String __typename, @NotNull OffersRecommendationImage offersRecommendationImage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationImage, "offersRecommendationImage");
            this.__typename = __typename;
            this.offersRecommendationImage = offersRecommendationImage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationImage getOffersRecommendationImage() {
            return this.offersRecommendationImage;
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
            if (!(other instanceof OnImage1)) {
                return false;
            }
            OnImage1 onImage1 = (OnImage1) other;
            return Intrinsics.m123810e(this.__typename, onImage1.__typename) && Intrinsics.m123810e(this.offersRecommendationImage, onImage1.offersRecommendationImage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnImage1(__typename=" + this.__typename + ", offersRecommendationImage=" + this.offersRecommendationImage + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$o;", "", "", "__typename", "Lkw/y0;", "offersRecommendationImage", "<init>", "(Ljava/lang/String;Lkw/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/y0;", "()Lkw/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$o, reason: from toString */
    public static final /* data */ class OnImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationImage offersRecommendationImage;

        public OnImage(@NotNull String __typename, @NotNull OffersRecommendationImage offersRecommendationImage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationImage, "offersRecommendationImage");
            this.__typename = __typename;
            this.offersRecommendationImage = offersRecommendationImage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationImage getOffersRecommendationImage() {
            return this.offersRecommendationImage;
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
            if (!(other instanceof OnImage)) {
                return false;
            }
            OnImage onImage = (OnImage) other;
            return Intrinsics.m123810e(this.__typename, onImage.__typename) && Intrinsics.m123810e(this.offersRecommendationImage, onImage.offersRecommendationImage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnImage(__typename=" + this.__typename + ", offersRecommendationImage=" + this.offersRecommendationImage + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$p;", "", "", "__typename", "Lkw/h1;", "productRatingLink", "<init>", "(Ljava/lang/String;Lkw/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/h1;", "()Lkw/h1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$p, reason: from toString */
    public static final /* data */ class OnProductRatingLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductRatingLink productRatingLink;

        public OnProductRatingLink(@NotNull String __typename, @NotNull ProductRatingLink productRatingLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productRatingLink, "productRatingLink");
            this.__typename = __typename;
            this.productRatingLink = productRatingLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductRatingLink getProductRatingLink() {
            return this.productRatingLink;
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
            if (!(other instanceof OnProductRatingLink)) {
                return false;
            }
            OnProductRatingLink onProductRatingLink = (OnProductRatingLink) other;
            return Intrinsics.m123810e(this.__typename, onProductRatingLink.__typename) && Intrinsics.m123810e(this.productRatingLink, onProductRatingLink.productRatingLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productRatingLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnProductRatingLink(__typename=" + this.__typename + ", productRatingLink=" + this.productRatingLink + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lkw/a$q;", "", "", "theme", "primary", "secondary", "", "Lkw/a$w;", "supportingMessages", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$q, reason: from toString */
    public static final /* data */ class OnProductRatingSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String theme;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String secondary;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SupportingMessage> supportingMessages;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        public OnProductRatingSummary(String str, String str2, String str3, @NotNull List<SupportingMessage> supportingMessages, String str4) {
            Intrinsics.checkNotNullParameter(supportingMessages, "supportingMessages");
            this.theme = str;
            this.primary = str2;
            this.secondary = str3;
            this.supportingMessages = supportingMessages;
            this.accessibilityLabel = str4;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        /* renamed from: b, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        /* renamed from: c, reason: from getter */
        public final String getSecondary() {
            return this.secondary;
        }

        @NotNull
        /* renamed from: d */
        public final List<SupportingMessage> m133016d() {
            return this.supportingMessages;
        }

        /* renamed from: e, reason: from getter */
        public final String getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnProductRatingSummary)) {
                return false;
            }
            OnProductRatingSummary onProductRatingSummary = (OnProductRatingSummary) other;
            return Intrinsics.m123810e(this.theme, onProductRatingSummary.theme) && Intrinsics.m123810e(this.primary, onProductRatingSummary.primary) && Intrinsics.m123810e(this.secondary, onProductRatingSummary.secondary) && Intrinsics.m123810e(this.supportingMessages, onProductRatingSummary.supportingMessages) && Intrinsics.m123810e(this.accessibilityLabel, onProductRatingSummary.accessibilityLabel);
        }

        public int hashCode() {
            String str = this.theme;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.primary;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.secondary;
            int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.supportingMessages.hashCode()) * 31;
            String str4 = this.accessibilityLabel;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnProductRatingSummary(theme=" + this.theme + ", primary=" + this.primary + ", secondary=" + this.secondary + ", supportingMessages=" + this.supportingMessages + ", accessibilityLabel=" + this.accessibilityLabel + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lkw/a$r;", "", "", "accessibilityText", "Lmd0/bm;", "galleryAspectRatio", "", "Lkw/a$g;", "images", "<init>", "(Ljava/lang/String;Lmd0/bm;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/bm;", "()Lmd0/bm;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$r, reason: from toString */
    public static final /* data */ class OnRecommendationImageGallery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC46996bm galleryAspectRatio;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Image> images;

        public OnRecommendationImageGallery(@NotNull String accessibilityText, @NotNull EnumC46996bm galleryAspectRatio, @NotNull List<Image> images) {
            Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
            Intrinsics.checkNotNullParameter(galleryAspectRatio, "galleryAspectRatio");
            Intrinsics.checkNotNullParameter(images, "images");
            this.accessibilityText = accessibilityText;
            this.galleryAspectRatio = galleryAspectRatio;
            this.images = images;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibilityText() {
            return this.accessibilityText;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC46996bm getGalleryAspectRatio() {
            return this.galleryAspectRatio;
        }

        @NotNull
        /* renamed from: c */
        public final List<Image> m133020c() {
            return this.images;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnRecommendationImageGallery)) {
                return false;
            }
            OnRecommendationImageGallery onRecommendationImageGallery = (OnRecommendationImageGallery) other;
            return Intrinsics.m123810e(this.accessibilityText, onRecommendationImageGallery.accessibilityText) && this.galleryAspectRatio == onRecommendationImageGallery.galleryAspectRatio && Intrinsics.m123810e(this.images, onRecommendationImageGallery.images);
        }

        public int hashCode() {
            return (((this.accessibilityText.hashCode() * 31) + this.galleryAspectRatio.hashCode()) * 31) + this.images.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnRecommendationImageGallery(accessibilityText=" + this.accessibilityText + ", galleryAspectRatio=" + this.galleryAspectRatio + ", images=" + this.images + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$s;", "", "", "__typename", "Lkw/q1;", "recommendationMediaItem", "<init>", "(Ljava/lang/String;Lkw/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/q1;", "()Lkw/q1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$s, reason: from toString */
    public static final /* data */ class OnRecommendationMediaItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RecommendationMediaItem recommendationMediaItem;

        public OnRecommendationMediaItem(@NotNull String __typename, @NotNull RecommendationMediaItem recommendationMediaItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(recommendationMediaItem, "recommendationMediaItem");
            this.__typename = __typename;
            this.recommendationMediaItem = recommendationMediaItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RecommendationMediaItem getRecommendationMediaItem() {
            return this.recommendationMediaItem;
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
            if (!(other instanceof OnRecommendationMediaItem)) {
                return false;
            }
            OnRecommendationMediaItem onRecommendationMediaItem = (OnRecommendationMediaItem) other;
            return Intrinsics.m123810e(this.__typename, onRecommendationMediaItem.__typename) && Intrinsics.m123810e(this.recommendationMediaItem, onRecommendationMediaItem.recommendationMediaItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.recommendationMediaItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnRecommendationMediaItem(__typename=" + this.__typename + ", recommendationMediaItem=" + this.recommendationMediaItem + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$t;", "", "", "__typename", "Lsy/nm;", "propertyPrice", "<init>", "(Ljava/lang/String;Lsy/nm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/nm;", "()Lsy/nm;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$t, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyPrice propertyPrice;

        public Price(@NotNull String __typename, @NotNull PropertyPrice propertyPrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPrice, "propertyPrice");
            this.__typename = __typename;
            this.propertyPrice = propertyPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyPrice getPropertyPrice() {
            return this.propertyPrice;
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
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.__typename, price.__typename) && Intrinsics.m123810e(this.propertyPrice, price.propertyPrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(__typename=" + this.__typename + ", propertyPrice=" + this.propertyPrice + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$u;", "", "", "__typename", "Lkw/o0;", "offersRecommendationClientSideAnalytics", "<init>", "(Ljava/lang/String;Lkw/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/o0;", "()Lkw/o0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$u, reason: from toString */
    public static final /* data */ class Render {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationClientSideAnalytics offersRecommendationClientSideAnalytics;

        public Render(@NotNull String __typename, @NotNull OffersRecommendationClientSideAnalytics offersRecommendationClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationClientSideAnalytics, "offersRecommendationClientSideAnalytics");
            this.__typename = __typename;
            this.offersRecommendationClientSideAnalytics = offersRecommendationClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationClientSideAnalytics getOffersRecommendationClientSideAnalytics() {
            return this.offersRecommendationClientSideAnalytics;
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
            if (!(other instanceof Render)) {
                return false;
            }
            Render render = (Render) other;
            return Intrinsics.m123810e(this.__typename, render.__typename) && Intrinsics.m123810e(this.offersRecommendationClientSideAnalytics, render.offersRecommendationClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Render(__typename=" + this.__typename + ", offersRecommendationClientSideAnalytics=" + this.offersRecommendationClientSideAnalytics + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$v;", "", "", "__typename", "Lke/p4;", "uri", "<init>", "(Ljava/lang/String;Lke/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/p4;", "()Lke/p4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$v, reason: from toString */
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

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lkw/a$w;", "", "", "__typename", "Lkw/a$l;", "onEGDSPlainText", "Lkw/a$p;", "onProductRatingLink", "<init>", "(Ljava/lang/String;Lkw/a$l;Lkw/a$p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkw/a$l;", "()Lkw/a$l;", "Lkw/a$p;", "()Lkw/a$p;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$w, reason: from toString */
    public static final /* data */ class SupportingMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSPlainText onEGDSPlainText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnProductRatingLink onProductRatingLink;

        public SupportingMessage(@NotNull String __typename, OnEGDSPlainText onEGDSPlainText, OnProductRatingLink onProductRatingLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSPlainText = onEGDSPlainText;
            this.onProductRatingLink = onProductRatingLink;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSPlainText getOnEGDSPlainText() {
            return this.onEGDSPlainText;
        }

        /* renamed from: b, reason: from getter */
        public final OnProductRatingLink getOnProductRatingLink() {
            return this.onProductRatingLink;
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
            if (!(other instanceof SupportingMessage)) {
                return false;
            }
            SupportingMessage supportingMessage = (SupportingMessage) other;
            return Intrinsics.m123810e(this.__typename, supportingMessage.__typename) && Intrinsics.m123810e(this.onEGDSPlainText, supportingMessage.onEGDSPlainText) && Intrinsics.m123810e(this.onProductRatingLink, supportingMessage.onProductRatingLink);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSPlainText onEGDSPlainText = this.onEGDSPlainText;
            int iHashCode2 = (iHashCode + (onEGDSPlainText == null ? 0 : onEGDSPlainText.hashCode())) * 31;
            OnProductRatingLink onProductRatingLink = this.onProductRatingLink;
            return iHashCode2 + (onProductRatingLink != null ? onProductRatingLink.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SupportingMessage(__typename=" + this.__typename + ", onEGDSPlainText=" + this.onEGDSPlainText + ", onProductRatingLink=" + this.onProductRatingLink + ")";
        }
    }

    /* compiled from: OfferRecommendationCards.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/a$x;", "", "", "__typename", "Ls30/zj;", "tripsSaveItem", "<init>", "(Ljava/lang/String;Ls30/zj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/zj;", "()Ls30/zj;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.a$x, reason: from toString */
    public static final /* data */ class TripSaveItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsSaveItem tripsSaveItem;

        public TripSaveItem(@NotNull String __typename, @NotNull TripsSaveItem tripsSaveItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
            this.__typename = __typename;
            this.tripsSaveItem = tripsSaveItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsSaveItem getTripsSaveItem() {
            return this.tripsSaveItem;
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
            if (!(other instanceof TripSaveItem)) {
                return false;
            }
            TripSaveItem tripSaveItem = (TripSaveItem) other;
            return Intrinsics.m123810e(this.__typename, tripSaveItem.__typename) && Intrinsics.m123810e(this.tripsSaveItem, tripSaveItem.tripsSaveItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsSaveItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripSaveItem(__typename=" + this.__typename + ", tripsSaveItem=" + this.tripsSaveItem + ")";
        }
    }

    public OfferRecommendationCards(@NotNull Media media, @NotNull Heading heading, @NotNull List<Detail> details, TripSaveItem tripSaveItem, @NotNull Impression impression, @NotNull CardAction cardAction, @NotNull Price price, Badges badges, Render render) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(cardAction, "cardAction");
        Intrinsics.checkNotNullParameter(price, "price");
        this.media = media;
        this.heading = heading;
        this.details = details;
        this.tripSaveItem = tripSaveItem;
        this.impression = impression;
        this.cardAction = cardAction;
        this.price = price;
        this.badges = badges;
        this.render = render;
    }

    /* renamed from: a, reason: from getter */
    public final Badges getBadges() {
        return this.badges;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CardAction getCardAction() {
        return this.cardAction;
    }

    @NotNull
    /* renamed from: c */
    public final List<Detail> m132968c() {
        return this.details;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Impression getImpression() {
        return this.impression;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferRecommendationCards)) {
            return false;
        }
        OfferRecommendationCards offerRecommendationCards = (OfferRecommendationCards) other;
        return Intrinsics.m123810e(this.media, offerRecommendationCards.media) && Intrinsics.m123810e(this.heading, offerRecommendationCards.heading) && Intrinsics.m123810e(this.details, offerRecommendationCards.details) && Intrinsics.m123810e(this.tripSaveItem, offerRecommendationCards.tripSaveItem) && Intrinsics.m123810e(this.impression, offerRecommendationCards.impression) && Intrinsics.m123810e(this.cardAction, offerRecommendationCards.cardAction) && Intrinsics.m123810e(this.price, offerRecommendationCards.price) && Intrinsics.m123810e(this.badges, offerRecommendationCards.badges) && Intrinsics.m123810e(this.render, offerRecommendationCards.render);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* renamed from: h, reason: from getter */
    public final Render getRender() {
        return this.render;
    }

    public int hashCode() {
        int iHashCode = ((((this.media.hashCode() * 31) + this.heading.hashCode()) * 31) + this.details.hashCode()) * 31;
        TripSaveItem tripSaveItem = this.tripSaveItem;
        int iHashCode2 = (((((((iHashCode + (tripSaveItem == null ? 0 : tripSaveItem.hashCode())) * 31) + this.impression.hashCode()) * 31) + this.cardAction.hashCode()) * 31) + this.price.hashCode()) * 31;
        Badges badges = this.badges;
        int iHashCode3 = (iHashCode2 + (badges == null ? 0 : badges.hashCode())) * 31;
        Render render = this.render;
        return iHashCode3 + (render != null ? render.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final TripSaveItem getTripSaveItem() {
        return this.tripSaveItem;
    }

    @NotNull
    public String toString() {
        return "OfferRecommendationCards(media=" + this.media + ", heading=" + this.heading + ", details=" + this.details + ", tripSaveItem=" + this.tripSaveItem + ", impression=" + this.impression + ", cardAction=" + this.cardAction + ", price=" + this.price + ", badges=" + this.badges + ", render=" + this.render + ")";
    }
}
