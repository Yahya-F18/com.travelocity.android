package ac;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.EgdsBasicMap;
import ke.Image;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC50053qc;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesBadge;
import p378kc.AffiliatesDialog;
import p378kc.AffiliatesIconText;
import p378kc.AffiliatesOutwardLinkAction;
import p378kc.AffiliatesSpannableText;
import re.EgdsButtonFragment;

/* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b4\b\u0087\b\u0018\u00002\u00020\u0001:\u001aB=S9TUV7@WXYZA15-FJ3.MP[+;B\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b5\u0010?R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006¢\u0006\f\n\u0004\b@\u00102\u001a\u0004\bA\u00104R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0006¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\bB\u00104R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bA\u0010C\u001a\u0004\b+\u0010DR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bB\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b-\u0010H\u001a\u0004\b@\u0010IR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\b1\u0010LR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\b9\u0010OR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\b=\u0010R¨\u0006\\"}, m122960d2 = {"Lac/o2;", "Lma/m0;", "", "__typename", "Lac/o2$m;", "map", "", "Lac/o2$i;", "impressionAnalytics", "Lac/o2$x;", OTUXParamsKeys.OT_UX_SUMMARY, "Lac/o2$h;", "heroCarousel", "Lac/o2$s;", "navigationBar", "Lac/o2$y;", C20314k.a.f69535g, "Lac/o2$z;", "title", "Lac/o2$k;", "location", "Lac/o2$j;", "itinerary", "Lac/o2$w;", "shopDetails", "Lac/o2$r;", "moreTripsCarousel", "Lac/o2$u;", "saveItineraryButton", "Lac/o2$v;", "saveItineraryDialog", "<init>", "(Ljava/lang/String;Lac/o2$m;Ljava/util/List;Lac/o2$x;Lac/o2$h;Lac/o2$s;Ljava/util/List;Ljava/util/List;Lac/o2$k;Lac/o2$j;Lac/o2$w;Lac/o2$r;Lac/o2$u;Lac/o2$v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "n", "e", "Lac/o2$m;", "()Lac/o2$m;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "g", "Lac/o2$x;", "k", "()Lac/o2$x;", "h", "Lac/o2$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lac/o2$h;", "i", "Lac/o2$s;", "()Lac/o2$s;", "j", "l", "m", "Lac/o2$k;", "()Lac/o2$k;", "Lac/o2$j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lac/o2$j;", "Lac/o2$w;", "()Lac/o2$w;", "o", "Lac/o2$r;", "()Lac/o2$r;", "p", "Lac/o2$u;", "()Lac/o2$u;", "q", "Lac/o2$v;", "()Lac/o2$v;", "x", "s", "y", "z", "w", "r", "u", Defaults.ABLY_VERSION_PARAM, "t", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.o2, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesCuratedTripSuccessResponseFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map map;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Summary summary;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final HeroCarousel heroCarousel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final NavigationBar navigationBar;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Tag> tags;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Title> title;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final Location location;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final Itinerary itinerary;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShopDetails shopDetails;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final MoreTripsCarousel moreTripsCarousel;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final SaveItineraryButton saveItineraryButton;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final SaveItineraryDialog saveItineraryDialog;

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lac/o2$a;", "", "", "__typename", "Lkc/lk;", "affiliatesOutwardLinkAction", "Lac/m5;", "affiliatesShowDialogActionFragment", "<init>", "(Ljava/lang/String;Lkc/lk;Lac/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkc/lk;", "()Lkc/lk;", "Lac/m5;", "()Lac/m5;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesShowDialogActionFragment affiliatesShowDialogActionFragment;

        public Action1(@NotNull String __typename, AffiliatesOutwardLinkAction affiliatesOutwardLinkAction, AffiliatesShowDialogActionFragment affiliatesShowDialogActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesOutwardLinkAction = affiliatesOutwardLinkAction;
            this.affiliatesShowDialogActionFragment = affiliatesShowDialogActionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesOutwardLinkAction getAffiliatesOutwardLinkAction() {
            return this.affiliatesOutwardLinkAction;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesShowDialogActionFragment getAffiliatesShowDialogActionFragment() {
            return this.affiliatesShowDialogActionFragment;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.affiliatesOutwardLinkAction, action1.affiliatesOutwardLinkAction) && Intrinsics.m123810e(this.affiliatesShowDialogActionFragment, action1.affiliatesShowDialogActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = this.affiliatesOutwardLinkAction;
            int iHashCode2 = (iHashCode + (affiliatesOutwardLinkAction == null ? 0 : affiliatesOutwardLinkAction.hashCode())) * 31;
            AffiliatesShowDialogActionFragment affiliatesShowDialogActionFragment = this.affiliatesShowDialogActionFragment;
            return iHashCode2 + (affiliatesShowDialogActionFragment != null ? affiliatesShowDialogActionFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", affiliatesOutwardLinkAction=" + this.affiliatesOutwardLinkAction + ", affiliatesShowDialogActionFragment=" + this.affiliatesShowDialogActionFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$b;", "", "", "__typename", "Lac/e6;", "curatedAffiliatesButtonAction", "<init>", "(Ljava/lang/String;Lac/e6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/e6;", "()Lac/e6;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CuratedAffiliatesButtonAction curatedAffiliatesButtonAction;

        public Action(@NotNull String __typename, @NotNull CuratedAffiliatesButtonAction curatedAffiliatesButtonAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(curatedAffiliatesButtonAction, "curatedAffiliatesButtonAction");
            this.__typename = __typename;
            this.curatedAffiliatesButtonAction = curatedAffiliatesButtonAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CuratedAffiliatesButtonAction getCuratedAffiliatesButtonAction() {
            return this.curatedAffiliatesButtonAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.curatedAffiliatesButtonAction, action.curatedAffiliatesButtonAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.curatedAffiliatesButtonAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", curatedAffiliatesButtonAction=" + this.curatedAffiliatesButtonAction + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lac/o2$c;", "", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$c, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public Analytic(@NotNull String eventName, @NotNull String eventVersion, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventName = eventName;
            this.eventVersion = eventVersion;
            this.payload = payload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.eventName, analytic.eventName) && Intrinsics.m123810e(this.eventVersion, analytic.eventVersion) && Intrinsics.m123810e(this.payload, analytic.payload);
        }

        public int hashCode() {
            return (((this.eventName.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$d;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;Lke/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/w3;", "()Lke/w3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$d, reason: from toString */
    public static final /* data */ class Button1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UiPrimaryButton uiPrimaryButton;

        public Button1(@NotNull String __typename, UiPrimaryButton uiPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uiPrimaryButton = uiPrimaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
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
            if (!(other instanceof Button1)) {
                return false;
            }
            Button1 button1 = (Button1) other;
            return Intrinsics.m123810e(this.__typename, button1.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, button1.uiPrimaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UiPrimaryButton uiPrimaryButton = this.uiPrimaryButton;
            return iHashCode + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "Button1(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$e;", "", "", "__typename", "Lre/os;", "egdsButtonFragment", "<init>", "(Ljava/lang/String;Lre/os;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/os;", "()Lre/os;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$e, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButtonFragment egdsButtonFragment;

        public Button(@NotNull String __typename, @NotNull EgdsButtonFragment egdsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButtonFragment, "egdsButtonFragment");
            this.__typename = __typename;
            this.egdsButtonFragment = egdsButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButtonFragment getEgdsButtonFragment() {
            return this.egdsButtonFragment;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.egdsButtonFragment, button.egdsButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", egdsButtonFragment=" + this.egdsButtonFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$f;", "", "", "__typename", "Lkc/to;", "affiliatesSpannableText", "<init>", "(Ljava/lang/String;Lkc/to;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/to;", "()Lkc/to;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$f, reason: from toString */
    public static final /* data */ class Description {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSpannableText affiliatesSpannableText;

        public Description(@NotNull String __typename, @NotNull AffiliatesSpannableText affiliatesSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSpannableText, "affiliatesSpannableText");
            this.__typename = __typename;
            this.affiliatesSpannableText = affiliatesSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSpannableText getAffiliatesSpannableText() {
            return this.affiliatesSpannableText;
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
            if (!(other instanceof Description)) {
                return false;
            }
            Description description = (Description) other;
            return Intrinsics.m123810e(this.__typename, description.__typename) && Intrinsics.m123810e(this.affiliatesSpannableText, description.affiliatesSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Description(__typename=" + this.__typename + ", affiliatesSpannableText=" + this.affiliatesSpannableText + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$g;", "", "", "__typename", "Lkc/to;", "affiliatesSpannableText", "<init>", "(Ljava/lang/String;Lkc/to;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/to;", "()Lkc/to;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$g, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSpannableText affiliatesSpannableText;

        public Heading(@NotNull String __typename, @NotNull AffiliatesSpannableText affiliatesSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSpannableText, "affiliatesSpannableText");
            this.__typename = __typename;
            this.affiliatesSpannableText = affiliatesSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSpannableText getAffiliatesSpannableText() {
            return this.affiliatesSpannableText;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.affiliatesSpannableText, heading.affiliatesSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", affiliatesSpannableText=" + this.affiliatesSpannableText + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$h;", "", "", "__typename", "Lac/y3;", "affiliatesHeroCarouselFragment", "<init>", "(Ljava/lang/String;Lac/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/y3;", "()Lac/y3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$h, reason: from toString */
    public static final /* data */ class HeroCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesHeroCarouselFragment affiliatesHeroCarouselFragment;

        public HeroCarousel(@NotNull String __typename, @NotNull AffiliatesHeroCarouselFragment affiliatesHeroCarouselFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesHeroCarouselFragment, "affiliatesHeroCarouselFragment");
            this.__typename = __typename;
            this.affiliatesHeroCarouselFragment = affiliatesHeroCarouselFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesHeroCarouselFragment getAffiliatesHeroCarouselFragment() {
            return this.affiliatesHeroCarouselFragment;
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
            if (!(other instanceof HeroCarousel)) {
                return false;
            }
            HeroCarousel heroCarousel = (HeroCarousel) other;
            return Intrinsics.m123810e(this.__typename, heroCarousel.__typename) && Intrinsics.m123810e(this.affiliatesHeroCarouselFragment, heroCarousel.affiliatesHeroCarouselFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesHeroCarouselFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeroCarousel(__typename=" + this.__typename + ", affiliatesHeroCarouselFragment=" + this.affiliatesHeroCarouselFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lac/o2$i;", "", "", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "__typename", "eventName", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$i, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public ImpressionAnalytic(@NotNull String eventVersion, @NotNull String __typename, @NotNull String eventName, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventVersion = eventVersion;
            this.__typename = __typename;
            this.eventName = eventName;
            this.payload = payload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.eventVersion, impressionAnalytic.eventVersion) && Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.eventName, impressionAnalytic.eventName) && Intrinsics.m123810e(this.payload, impressionAnalytic.payload);
        }

        public int hashCode() {
            return (((((this.eventVersion.hashCode() * 31) + this.__typename.hashCode()) * 31) + this.eventName.hashCode()) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(eventVersion=" + this.eventVersion + ", __typename=" + this.__typename + ", eventName=" + this.eventName + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$j;", "", "", "__typename", "Lac/t0;", "affiliatesCuratedTripItineraryFragment", "<init>", "(Ljava/lang/String;Lac/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/t0;", "()Lac/t0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$j, reason: from toString */
    public static final /* data */ class Itinerary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCuratedTripItineraryFragment affiliatesCuratedTripItineraryFragment;

        public Itinerary(@NotNull String __typename, @NotNull AffiliatesCuratedTripItineraryFragment affiliatesCuratedTripItineraryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCuratedTripItineraryFragment, "affiliatesCuratedTripItineraryFragment");
            this.__typename = __typename;
            this.affiliatesCuratedTripItineraryFragment = affiliatesCuratedTripItineraryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCuratedTripItineraryFragment getAffiliatesCuratedTripItineraryFragment() {
            return this.affiliatesCuratedTripItineraryFragment;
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
            if (!(other instanceof Itinerary)) {
                return false;
            }
            Itinerary itinerary = (Itinerary) other;
            return Intrinsics.m123810e(this.__typename, itinerary.__typename) && Intrinsics.m123810e(this.affiliatesCuratedTripItineraryFragment, itinerary.affiliatesCuratedTripItineraryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCuratedTripItineraryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Itinerary(__typename=" + this.__typename + ", affiliatesCuratedTripItineraryFragment=" + this.affiliatesCuratedTripItineraryFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$k;", "", "", "__typename", "Lkc/ce;", "affiliatesIconText", "<init>", "(Ljava/lang/String;Lkc/ce;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ce;", "()Lkc/ce;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$k, reason: from toString */
    public static final /* data */ class Location {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesIconText affiliatesIconText;

        public Location(@NotNull String __typename, @NotNull AffiliatesIconText affiliatesIconText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesIconText, "affiliatesIconText");
            this.__typename = __typename;
            this.affiliatesIconText = affiliatesIconText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesIconText getAffiliatesIconText() {
            return this.affiliatesIconText;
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
            if (!(other instanceof Location)) {
                return false;
            }
            Location location = (Location) other;
            return Intrinsics.m123810e(this.__typename, location.__typename) && Intrinsics.m123810e(this.affiliatesIconText, location.affiliatesIconText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesIconText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Location(__typename=" + this.__typename + ", affiliatesIconText=" + this.affiliatesIconText + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$l;", "", "", "__typename", "Lke/n0;", "egdsBasicMap", "<init>", "(Ljava/lang/String;Lke/n0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n0;", "()Lke/n0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$l, reason: from toString */
    public static final /* data */ class Map1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicMap egdsBasicMap;

        public Map1(@NotNull String __typename, @NotNull EgdsBasicMap egdsBasicMap) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicMap, "egdsBasicMap");
            this.__typename = __typename;
            this.egdsBasicMap = egdsBasicMap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicMap getEgdsBasicMap() {
            return this.egdsBasicMap;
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
            if (!(other instanceof Map1)) {
                return false;
            }
            Map1 map1 = (Map1) other;
            return Intrinsics.m123810e(this.__typename, map1.__typename) && Intrinsics.m123810e(this.egdsBasicMap, map1.egdsBasicMap);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Map1(__typename=" + this.__typename + ", egdsBasicMap=" + this.egdsBasicMap + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$m;", "", "", "__typename", "Lac/g2;", "affiliatesCuratedTripMapFragment", "<init>", "(Ljava/lang/String;Lac/g2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/g2;", "()Lac/g2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$m, reason: from toString */
    public static final /* data */ class Map {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment;

        public Map(@NotNull String __typename, @NotNull AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCuratedTripMapFragment, "affiliatesCuratedTripMapFragment");
            this.__typename = __typename;
            this.affiliatesCuratedTripMapFragment = affiliatesCuratedTripMapFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCuratedTripMapFragment getAffiliatesCuratedTripMapFragment() {
            return this.affiliatesCuratedTripMapFragment;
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
            if (!(other instanceof Map)) {
                return false;
            }
            Map map = (Map) other;
            return Intrinsics.m123810e(this.__typename, map.__typename) && Intrinsics.m123810e(this.affiliatesCuratedTripMapFragment, map.affiliatesCuratedTripMapFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCuratedTripMapFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Map(__typename=" + this.__typename + ", affiliatesCuratedTripMapFragment=" + this.affiliatesCuratedTripMapFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lac/o2$n;", "", "", "__typename", "", "Lac/o2$c;", "analytics", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$n, reason: from toString */
    public static final /* data */ class MapAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic> analytics;

        public MapAction(@NotNull String __typename, @NotNull List<Analytic> analytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.__typename = __typename;
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic> m1690a() {
            return this.analytics;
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
            if (!(other instanceof MapAction)) {
                return false;
            }
            MapAction mapAction = (MapAction) other;
            return Intrinsics.m123810e(this.__typename, mapAction.__typename) && Intrinsics.m123810e(this.analytics, mapAction.analytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapAction(__typename=" + this.__typename + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lac/o2$o;", "", "Lac/o2$b;", "action", "Lac/o2$e;", "button", "Lmd0/qc;", "iconPlacement", "", "showActionProgress", "<init>", "(Lac/o2$b;Lac/o2$e;Lmd0/qc;Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lac/o2$b;", "()Lac/o2$b;", "b", "Lac/o2$e;", "()Lac/o2$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/qc;", "()Lmd0/qc;", "d", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$o, reason: from toString */
    public static final /* data */ class MapButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EnumC50053qc iconPlacement;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Boolean showActionProgress;

        public MapButton(@NotNull Action action, @NotNull Button button, EnumC50053qc enumC50053qc, Boolean bool) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(button, "button");
            this.action = action;
            this.button = button;
            this.iconPlacement = enumC50053qc;
            this.showActionProgress = bool;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        /* renamed from: c, reason: from getter */
        public final EnumC50053qc getIconPlacement() {
            return this.iconPlacement;
        }

        /* renamed from: d, reason: from getter */
        public final Boolean getShowActionProgress() {
            return this.showActionProgress;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapButton)) {
                return false;
            }
            MapButton mapButton = (MapButton) other;
            return Intrinsics.m123810e(this.action, mapButton.action) && Intrinsics.m123810e(this.button, mapButton.button) && this.iconPlacement == mapButton.iconPlacement && Intrinsics.m123810e(this.showActionProgress, mapButton.showActionProgress);
        }

        public int hashCode() {
            int iHashCode = ((this.action.hashCode() * 31) + this.button.hashCode()) * 31;
            EnumC50053qc enumC50053qc = this.iconPlacement;
            int iHashCode2 = (iHashCode + (enumC50053qc == null ? 0 : enumC50053qc.hashCode())) * 31;
            Boolean bool = this.showActionProgress;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MapButton(action=" + this.action + ", button=" + this.button + ", iconPlacement=" + this.iconPlacement + ", showActionProgress=" + this.showActionProgress + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$p;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$p, reason: from toString */
    public static final /* data */ class MapDarkModeImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public MapDarkModeImage(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof MapDarkModeImage)) {
                return false;
            }
            MapDarkModeImage mapDarkModeImage = (MapDarkModeImage) other;
            return Intrinsics.m123810e(this.__typename, mapDarkModeImage.__typename) && Intrinsics.m123810e(this.image, mapDarkModeImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapDarkModeImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$q;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$q, reason: from toString */
    public static final /* data */ class MapLightModeImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public MapLightModeImage(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof MapLightModeImage)) {
                return false;
            }
            MapLightModeImage mapLightModeImage = (MapLightModeImage) other;
            return Intrinsics.m123810e(this.__typename, mapLightModeImage.__typename) && Intrinsics.m123810e(this.image, mapLightModeImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapLightModeImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$r;", "", "", "__typename", "Lac/a;", "affiliateCarouselFragment", "<init>", "(Ljava/lang/String;Lac/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/a;", "()Lac/a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$r, reason: from toString */
    public static final /* data */ class MoreTripsCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateCarouselFragment affiliateCarouselFragment;

        public MoreTripsCarousel(@NotNull String __typename, @NotNull AffiliateCarouselFragment affiliateCarouselFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateCarouselFragment, "affiliateCarouselFragment");
            this.__typename = __typename;
            this.affiliateCarouselFragment = affiliateCarouselFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateCarouselFragment getAffiliateCarouselFragment() {
            return this.affiliateCarouselFragment;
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
            if (!(other instanceof MoreTripsCarousel)) {
                return false;
            }
            MoreTripsCarousel moreTripsCarousel = (MoreTripsCarousel) other;
            return Intrinsics.m123810e(this.__typename, moreTripsCarousel.__typename) && Intrinsics.m123810e(this.affiliateCarouselFragment, moreTripsCarousel.affiliateCarouselFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateCarouselFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "MoreTripsCarousel(__typename=" + this.__typename + ", affiliateCarouselFragment=" + this.affiliateCarouselFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$s;", "", "", "__typename", "Lac/s4;", "affiliatesNavigationBarFragments", "<init>", "(Ljava/lang/String;Lac/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/s4;", "()Lac/s4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$s, reason: from toString */
    public static final /* data */ class NavigationBar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesNavigationBarFragments affiliatesNavigationBarFragments;

        public NavigationBar(@NotNull String __typename, @NotNull AffiliatesNavigationBarFragments affiliatesNavigationBarFragments) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesNavigationBarFragments, "affiliatesNavigationBarFragments");
            this.__typename = __typename;
            this.affiliatesNavigationBarFragments = affiliatesNavigationBarFragments;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesNavigationBarFragments getAffiliatesNavigationBarFragments() {
            return this.affiliatesNavigationBarFragments;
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
            if (!(other instanceof NavigationBar)) {
                return false;
            }
            NavigationBar navigationBar = (NavigationBar) other;
            return Intrinsics.m123810e(this.__typename, navigationBar.__typename) && Intrinsics.m123810e(this.affiliatesNavigationBarFragments, navigationBar.affiliatesNavigationBarFragments);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesNavigationBarFragments.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigationBar(__typename=" + this.__typename + ", affiliatesNavigationBarFragments=" + this.affiliatesNavigationBarFragments + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lac/o2$t;", "", "Lac/o2$d;", "button", "", "showActionProgress", "Lac/o2$a;", "action", "<init>", "(Lac/o2$d;Ljava/lang/Boolean;Lac/o2$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lac/o2$d;", "b", "()Lac/o2$d;", "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Boolean;", "Lac/o2$a;", "()Lac/o2$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$t, reason: from toString */
    public static final /* data */ class OnAffiliatesButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button1 button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean showActionProgress;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action1 action;

        public OnAffiliatesButton(@NotNull Button1 button, Boolean bool, @NotNull Action1 action) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            this.button = button;
            this.showActionProgress = bool;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action1 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Button1 getButton() {
            return this.button;
        }

        /* renamed from: c, reason: from getter */
        public final Boolean getShowActionProgress() {
            return this.showActionProgress;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffiliatesButton)) {
                return false;
            }
            OnAffiliatesButton onAffiliatesButton = (OnAffiliatesButton) other;
            return Intrinsics.m123810e(this.button, onAffiliatesButton.button) && Intrinsics.m123810e(this.showActionProgress, onAffiliatesButton.showActionProgress) && Intrinsics.m123810e(this.action, onAffiliatesButton.action);
        }

        public int hashCode() {
            int iHashCode = this.button.hashCode() * 31;
            Boolean bool = this.showActionProgress;
            return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesButton(button=" + this.button + ", showActionProgress=" + this.showActionProgress + ", action=" + this.action + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$u;", "", "", "__typename", "Lac/o2$t;", "onAffiliatesButton", "<init>", "(Ljava/lang/String;Lac/o2$t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/o2$t;", "()Lac/o2$t;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$u, reason: from toString */
    public static final /* data */ class SaveItineraryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnAffiliatesButton onAffiliatesButton;

        public SaveItineraryButton(@NotNull String __typename, @NotNull OnAffiliatesButton onAffiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onAffiliatesButton, "onAffiliatesButton");
            this.__typename = __typename;
            this.onAffiliatesButton = onAffiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnAffiliatesButton getOnAffiliatesButton() {
            return this.onAffiliatesButton;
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
            if (!(other instanceof SaveItineraryButton)) {
                return false;
            }
            SaveItineraryButton saveItineraryButton = (SaveItineraryButton) other;
            return Intrinsics.m123810e(this.__typename, saveItineraryButton.__typename) && Intrinsics.m123810e(this.onAffiliatesButton, saveItineraryButton.onAffiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onAffiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveItineraryButton(__typename=" + this.__typename + ", onAffiliatesButton=" + this.onAffiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$v;", "", "", "__typename", "Lkc/ra;", "affiliatesDialog", "<init>", "(Ljava/lang/String;Lkc/ra;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ra;", "()Lkc/ra;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$v, reason: from toString */
    public static final /* data */ class SaveItineraryDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesDialog affiliatesDialog;

        public SaveItineraryDialog(@NotNull String __typename, @NotNull AffiliatesDialog affiliatesDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesDialog, "affiliatesDialog");
            this.__typename = __typename;
            this.affiliatesDialog = affiliatesDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesDialog getAffiliatesDialog() {
            return this.affiliatesDialog;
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
            if (!(other instanceof SaveItineraryDialog)) {
                return false;
            }
            SaveItineraryDialog saveItineraryDialog = (SaveItineraryDialog) other;
            return Intrinsics.m123810e(this.__typename, saveItineraryDialog.__typename) && Intrinsics.m123810e(this.affiliatesDialog, saveItineraryDialog.affiliatesDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveItineraryDialog(__typename=" + this.__typename + ", affiliatesDialog=" + this.affiliatesDialog + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$w;", "", "", "__typename", "Lac/k;", "affiliateCreatorShopFragment", "<init>", "(Ljava/lang/String;Lac/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/k;", "()Lac/k;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$w, reason: from toString */
    public static final /* data */ class ShopDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateCreatorShopFragment affiliateCreatorShopFragment;

        public ShopDetails(@NotNull String __typename, @NotNull AffiliateCreatorShopFragment affiliateCreatorShopFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateCreatorShopFragment, "affiliateCreatorShopFragment");
            this.__typename = __typename;
            this.affiliateCreatorShopFragment = affiliateCreatorShopFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateCreatorShopFragment getAffiliateCreatorShopFragment() {
            return this.affiliateCreatorShopFragment;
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
            if (!(other instanceof ShopDetails)) {
                return false;
            }
            ShopDetails shopDetails = (ShopDetails) other;
            return Intrinsics.m123810e(this.__typename, shopDetails.__typename) && Intrinsics.m123810e(this.affiliateCreatorShopFragment, shopDetails.affiliateCreatorShopFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateCreatorShopFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShopDetails(__typename=" + this.__typename + ", affiliateCreatorShopFragment=" + this.affiliateCreatorShopFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b'\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b5\u0010\u0018R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b \u00107¨\u00068"}, m122960d2 = {"Lac/o2$x;", "", "Lac/o2$l;", "map", "", "Lac/o2$f;", "description", "Lac/o2$g;", "heading", "Lac/o2$n;", "mapAction", "Lac/o2$o;", "mapButton", "Lac/o2$p;", "mapDarkModeImage", "Lac/o2$q;", "mapLightModeImage", "", "__typename", "Lac/q3;", "affiliatesCuratedTripSummaryFragment", "<init>", "(Lac/o2$l;Ljava/util/List;Ljava/util/List;Lac/o2$n;Lac/o2$o;Lac/o2$p;Lac/o2$q;Ljava/lang/String;Lac/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lac/o2$l;", "d", "()Lac/o2$l;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lac/o2$n;", "e", "()Lac/o2$n;", "Lac/o2$o;", PhoneLaunchActivity.TAG, "()Lac/o2$o;", "Lac/o2$p;", "g", "()Lac/o2$p;", "Lac/o2$q;", "h", "()Lac/o2$q;", "Ljava/lang/String;", "i", "Lac/q3;", "()Lac/q3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$x, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Map1 map;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Description> description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Heading> heading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final MapAction mapAction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final MapButton mapButton;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final MapDarkModeImage mapDarkModeImage;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final MapLightModeImage mapLightModeImage;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCuratedTripSummaryFragment affiliatesCuratedTripSummaryFragment;

        public Summary(Map1 map1, @NotNull List<Description> description, @NotNull List<Heading> heading, MapAction mapAction, MapButton mapButton, MapDarkModeImage mapDarkModeImage, MapLightModeImage mapLightModeImage, @NotNull String __typename, @NotNull AffiliatesCuratedTripSummaryFragment affiliatesCuratedTripSummaryFragment) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCuratedTripSummaryFragment, "affiliatesCuratedTripSummaryFragment");
            this.map = map1;
            this.description = description;
            this.heading = heading;
            this.mapAction = mapAction;
            this.mapButton = mapButton;
            this.mapDarkModeImage = mapDarkModeImage;
            this.mapLightModeImage = mapLightModeImage;
            this.__typename = __typename;
            this.affiliatesCuratedTripSummaryFragment = affiliatesCuratedTripSummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCuratedTripSummaryFragment getAffiliatesCuratedTripSummaryFragment() {
            return this.affiliatesCuratedTripSummaryFragment;
        }

        @NotNull
        /* renamed from: b */
        public final List<Description> m1714b() {
            return this.description;
        }

        @NotNull
        /* renamed from: c */
        public final List<Heading> m1715c() {
            return this.heading;
        }

        /* renamed from: d, reason: from getter */
        public final Map1 getMap() {
            return this.map;
        }

        /* renamed from: e, reason: from getter */
        public final MapAction getMapAction() {
            return this.mapAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.m123810e(this.map, summary.map) && Intrinsics.m123810e(this.description, summary.description) && Intrinsics.m123810e(this.heading, summary.heading) && Intrinsics.m123810e(this.mapAction, summary.mapAction) && Intrinsics.m123810e(this.mapButton, summary.mapButton) && Intrinsics.m123810e(this.mapDarkModeImage, summary.mapDarkModeImage) && Intrinsics.m123810e(this.mapLightModeImage, summary.mapLightModeImage) && Intrinsics.m123810e(this.__typename, summary.__typename) && Intrinsics.m123810e(this.affiliatesCuratedTripSummaryFragment, summary.affiliatesCuratedTripSummaryFragment);
        }

        /* renamed from: f, reason: from getter */
        public final MapButton getMapButton() {
            return this.mapButton;
        }

        /* renamed from: g, reason: from getter */
        public final MapDarkModeImage getMapDarkModeImage() {
            return this.mapDarkModeImage;
        }

        /* renamed from: h, reason: from getter */
        public final MapLightModeImage getMapLightModeImage() {
            return this.mapLightModeImage;
        }

        public int hashCode() {
            Map1 map1 = this.map;
            int iHashCode = (((((map1 == null ? 0 : map1.hashCode()) * 31) + this.description.hashCode()) * 31) + this.heading.hashCode()) * 31;
            MapAction mapAction = this.mapAction;
            int iHashCode2 = (iHashCode + (mapAction == null ? 0 : mapAction.hashCode())) * 31;
            MapButton mapButton = this.mapButton;
            int iHashCode3 = (iHashCode2 + (mapButton == null ? 0 : mapButton.hashCode())) * 31;
            MapDarkModeImage mapDarkModeImage = this.mapDarkModeImage;
            int iHashCode4 = (iHashCode3 + (mapDarkModeImage == null ? 0 : mapDarkModeImage.hashCode())) * 31;
            MapLightModeImage mapLightModeImage = this.mapLightModeImage;
            return ((((iHashCode4 + (mapLightModeImage != null ? mapLightModeImage.hashCode() : 0)) * 31) + this.__typename.hashCode()) * 31) + this.affiliatesCuratedTripSummaryFragment.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "Summary(map=" + this.map + ", description=" + this.description + ", heading=" + this.heading + ", mapAction=" + this.mapAction + ", mapButton=" + this.mapButton + ", mapDarkModeImage=" + this.mapDarkModeImage + ", mapLightModeImage=" + this.mapLightModeImage + ", __typename=" + this.__typename + ", affiliatesCuratedTripSummaryFragment=" + this.affiliatesCuratedTripSummaryFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$y;", "", "", "__typename", "Lkc/z2;", "affiliatesBadge", "<init>", "(Ljava/lang/String;Lkc/z2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/z2;", "()Lkc/z2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$y, reason: from toString */
    public static final /* data */ class Tag {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesBadge affiliatesBadge;

        public Tag(@NotNull String __typename, @NotNull AffiliatesBadge affiliatesBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesBadge, "affiliatesBadge");
            this.__typename = __typename;
            this.affiliatesBadge = affiliatesBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesBadge getAffiliatesBadge() {
            return this.affiliatesBadge;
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
            if (!(other instanceof Tag)) {
                return false;
            }
            Tag tag = (Tag) other;
            return Intrinsics.m123810e(this.__typename, tag.__typename) && Intrinsics.m123810e(this.affiliatesBadge, tag.affiliatesBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Tag(__typename=" + this.__typename + ", affiliatesBadge=" + this.affiliatesBadge + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/o2$z;", "", "", "__typename", "Lkc/to;", "affiliatesSpannableText", "<init>", "(Ljava/lang/String;Lkc/to;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/to;", "()Lkc/to;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.o2$z, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSpannableText affiliatesSpannableText;

        public Title(@NotNull String __typename, @NotNull AffiliatesSpannableText affiliatesSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSpannableText, "affiliatesSpannableText");
            this.__typename = __typename;
            this.affiliatesSpannableText = affiliatesSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSpannableText getAffiliatesSpannableText() {
            return this.affiliatesSpannableText;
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
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.affiliatesSpannableText, title.affiliatesSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", affiliatesSpannableText=" + this.affiliatesSpannableText + ")";
        }
    }

    public AffiliatesCuratedTripSuccessResponseFragment(@NotNull String __typename, @NotNull Map map, @NotNull List<ImpressionAnalytic> impressionAnalytics, @NotNull Summary summary, @NotNull HeroCarousel heroCarousel, @NotNull NavigationBar navigationBar, @NotNull List<Tag> tags, @NotNull List<Title> title, @NotNull Location location, @NotNull Itinerary itinerary, @NotNull ShopDetails shopDetails, MoreTripsCarousel moreTripsCarousel, SaveItineraryButton saveItineraryButton, SaveItineraryDialog saveItineraryDialog) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(heroCarousel, "heroCarousel");
        Intrinsics.checkNotNullParameter(navigationBar, "navigationBar");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        Intrinsics.checkNotNullParameter(shopDetails, "shopDetails");
        this.__typename = __typename;
        this.map = map;
        this.impressionAnalytics = impressionAnalytics;
        this.summary = summary;
        this.heroCarousel = heroCarousel;
        this.navigationBar = navigationBar;
        this.tags = tags;
        this.title = title;
        this.location = location;
        this.itinerary = itinerary;
        this.shopDetails = shopDetails;
        this.moreTripsCarousel = moreTripsCarousel;
        this.saveItineraryButton = saveItineraryButton;
        this.saveItineraryDialog = saveItineraryDialog;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final HeroCarousel getHeroCarousel() {
        return this.heroCarousel;
    }

    @NotNull
    /* renamed from: b */
    public final List<ImpressionAnalytic> m1647b() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Itinerary getItinerary() {
        return this.itinerary;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Map getMap() {
        return this.map;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCuratedTripSuccessResponseFragment)) {
            return false;
        }
        AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment = (AffiliatesCuratedTripSuccessResponseFragment) other;
        return Intrinsics.m123810e(this.__typename, affiliatesCuratedTripSuccessResponseFragment.__typename) && Intrinsics.m123810e(this.map, affiliatesCuratedTripSuccessResponseFragment.map) && Intrinsics.m123810e(this.impressionAnalytics, affiliatesCuratedTripSuccessResponseFragment.impressionAnalytics) && Intrinsics.m123810e(this.summary, affiliatesCuratedTripSuccessResponseFragment.summary) && Intrinsics.m123810e(this.heroCarousel, affiliatesCuratedTripSuccessResponseFragment.heroCarousel) && Intrinsics.m123810e(this.navigationBar, affiliatesCuratedTripSuccessResponseFragment.navigationBar) && Intrinsics.m123810e(this.tags, affiliatesCuratedTripSuccessResponseFragment.tags) && Intrinsics.m123810e(this.title, affiliatesCuratedTripSuccessResponseFragment.title) && Intrinsics.m123810e(this.location, affiliatesCuratedTripSuccessResponseFragment.location) && Intrinsics.m123810e(this.itinerary, affiliatesCuratedTripSuccessResponseFragment.itinerary) && Intrinsics.m123810e(this.shopDetails, affiliatesCuratedTripSuccessResponseFragment.shopDetails) && Intrinsics.m123810e(this.moreTripsCarousel, affiliatesCuratedTripSuccessResponseFragment.moreTripsCarousel) && Intrinsics.m123810e(this.saveItineraryButton, affiliatesCuratedTripSuccessResponseFragment.saveItineraryButton) && Intrinsics.m123810e(this.saveItineraryDialog, affiliatesCuratedTripSuccessResponseFragment.saveItineraryDialog);
    }

    /* renamed from: f, reason: from getter */
    public final MoreTripsCarousel getMoreTripsCarousel() {
        return this.moreTripsCarousel;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final NavigationBar getNavigationBar() {
        return this.navigationBar;
    }

    /* renamed from: h, reason: from getter */
    public final SaveItineraryButton getSaveItineraryButton() {
        return this.saveItineraryButton;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.__typename.hashCode() * 31) + this.map.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.heroCarousel.hashCode()) * 31) + this.navigationBar.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.title.hashCode()) * 31) + this.location.hashCode()) * 31) + this.itinerary.hashCode()) * 31) + this.shopDetails.hashCode()) * 31;
        MoreTripsCarousel moreTripsCarousel = this.moreTripsCarousel;
        int iHashCode2 = (iHashCode + (moreTripsCarousel == null ? 0 : moreTripsCarousel.hashCode())) * 31;
        SaveItineraryButton saveItineraryButton = this.saveItineraryButton;
        int iHashCode3 = (iHashCode2 + (saveItineraryButton == null ? 0 : saveItineraryButton.hashCode())) * 31;
        SaveItineraryDialog saveItineraryDialog = this.saveItineraryDialog;
        return iHashCode3 + (saveItineraryDialog != null ? saveItineraryDialog.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final SaveItineraryDialog getSaveItineraryDialog() {
        return this.saveItineraryDialog;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final ShopDetails getShopDetails() {
        return this.shopDetails;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final Summary getSummary() {
        return this.summary;
    }

    @NotNull
    /* renamed from: l */
    public final List<Tag> m1657l() {
        return this.tags;
    }

    @NotNull
    /* renamed from: m */
    public final List<Title> m1658m() {
        return this.title;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "AffiliatesCuratedTripSuccessResponseFragment(__typename=" + this.__typename + ", map=" + this.map + ", impressionAnalytics=" + this.impressionAnalytics + ", summary=" + this.summary + ", heroCarousel=" + this.heroCarousel + ", navigationBar=" + this.navigationBar + ", tags=" + this.tags + ", title=" + this.title + ", location=" + this.location + ", itinerary=" + this.itinerary + ", shopDetails=" + this.shopDetails + ", moreTripsCarousel=" + this.moreTripsCarousel + ", saveItineraryButton=" + this.saveItineraryButton + ", saveItineraryDialog=" + this.saveItineraryDialog + ")";
    }
}
