package p356jr;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.oz0;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p415lq.FlightsDialogFragment;
import p415lq.StandardMessagingCard;
import p587rx.PricePresentationLineItem;

/* compiled from: FlightsPostPriceSummary.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001:\u0019J=K+LFM)0N3HOPC7D,;AEQ.R4B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0006\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b,\u00102R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b4\u00102R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b3\u00106R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b)\u00109R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b+\u0010:\u001a\u0004\b;\u0010<R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b=\u00101\u001a\u0004\b0\u00102R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b;\u0010>\u001a\u0004\b7\u0010?R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b.\u0010@\u001a\u0004\bA\u0010BR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068\u0006¢\u0006\f\n\u0004\bC\u00101\u001a\u0004\bD\u00102R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bE\u00101\u001a\u0004\b=\u00102R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I¨\u0006S"}, m122960d2 = {"Ljr/h1;", "Lma/m0;", "", "title", "Ljr/h1$y;", "viewPriceSummary", "", "Ljr/h1$k;", "displayAnalytics", "Lmd0/p01;", "selectedAncillaries", "Ljr/h1$q;", "pricePresentation", "Ljr/h1$j;", "dismiss", "Ljr/h1$x;", "tripTotalDetails", "Ljr/h1$p;", "flightsAncillaryAlertDialogList", "Ljr/h1$s;", "signInMessagingCard", "Ljr/h1$d;", "bannerMessage", "Ljr/h1$f;", "breakdown", "Ljr/h1$v;", "totals", "Ljr/h1$g;", "buttonAction", "<init>", "(Ljava/lang/String;Ljr/h1$y;Ljava/util/List;Ljava/util/List;Ljr/h1$q;Ljr/h1$j;Ljr/h1$x;Ljava/util/List;Ljr/h1$s;Ljr/h1$d;Ljava/util/List;Ljava/util/List;Ljr/h1$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "j", "e", "Ljr/h1$y;", "m", "()Ljr/h1$y;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "g", "h", "Ljr/h1$q;", "()Ljr/h1$q;", "i", "Ljr/h1$j;", "()Ljr/h1$j;", "Ljr/h1$x;", "l", "()Ljr/h1$x;", "k", "Ljr/h1$s;", "()Ljr/h1$s;", "Ljr/h1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljr/h1$d;", "n", "b", "o", "p", "Ljr/h1$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljr/h1$g;", "y", "q", "x", "s", Defaults.ABLY_VERSION_PARAM, "w", "u", "t", "r", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jr.h1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsPostPriceSummary implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ViewPriceSummary viewPriceSummary;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalytic> displayAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<p01> selectedAncillaries;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final PricePresentation pricePresentation;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Dismiss dismiss;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripTotalDetails tripTotalDetails;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<FlightsAncillaryAlertDialogList> flightsAncillaryAlertDialogList;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final SignInMessagingCard signInMessagingCard;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final BannerMessage bannerMessage;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Breakdown> breakdown;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final List<Total> totals;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final ButtonAction buttonAction;

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ljr/h1$a;", "", "", "displayAction", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String displayAction;

        public Action1(@NotNull String displayAction) {
            Intrinsics.checkNotNullParameter(displayAction, "displayAction");
            this.displayAction = displayAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDisplayAction() {
            return this.displayAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Action1) && Intrinsics.m123810e(this.displayAction, ((Action1) other).displayAction);
        }

        public int hashCode() {
            return this.displayAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action1(displayAction=" + this.displayAction + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ljr/h1$b;", "", "", "displayText", "accessibilityMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String displayText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibilityMessage;

        public Action(String str, String str2) {
            this.displayText = str;
            this.accessibilityMessage = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        /* renamed from: b, reason: from getter */
        public final String getDisplayText() {
            return this.displayText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.displayText, action.displayText) && Intrinsics.m123810e(this.accessibilityMessage, action.accessibilityMessage);
        }

        public int hashCode() {
            String str = this.displayText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibilityMessage;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(displayText=" + this.displayText + ", accessibilityMessage=" + this.accessibilityMessage + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljr/h1$c;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$c, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public Analytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, analytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljr/h1$d;", "", "", "__typename", "Lrx/td;", "pricePresentationLineItem", "<init>", "(Ljava/lang/String;Lrx/td;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/td;", "()Lrx/td;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$d, reason: from toString */
    public static final /* data */ class BannerMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PricePresentationLineItem pricePresentationLineItem;

        public BannerMessage(@NotNull String __typename, @NotNull PricePresentationLineItem pricePresentationLineItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationLineItem, "pricePresentationLineItem");
            this.__typename = __typename;
            this.pricePresentationLineItem = pricePresentationLineItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PricePresentationLineItem getPricePresentationLineItem() {
            return this.pricePresentationLineItem;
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
            if (!(other instanceof BannerMessage)) {
                return false;
            }
            BannerMessage bannerMessage = (BannerMessage) other;
            return Intrinsics.m123810e(this.__typename, bannerMessage.__typename) && Intrinsics.m123810e(this.pricePresentationLineItem, bannerMessage.pricePresentationLineItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pricePresentationLineItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "BannerMessage(__typename=" + this.__typename + ", pricePresentationLineItem=" + this.pricePresentationLineItem + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, m122960d2 = {"Ljr/h1$e;", "", "", "title", "", "Ljr/h1$l;", "entries", "Ljr/h1$a;", "action", "Ljr/h1$o;", "error", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljr/h1$a;Ljr/h1$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljr/h1$a;", "()Ljr/h1$a;", "Ljr/h1$o;", "()Ljr/h1$o;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$e, reason: from toString */
    public static final /* data */ class Breakdown1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Entry1> entries;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action1 action;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Error error;

        public Breakdown1(@NotNull String title, @NotNull List<Entry1> entries, @NotNull Action1 action, Error error) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(entries, "entries");
            Intrinsics.checkNotNullParameter(action, "action");
            this.title = title;
            this.entries = entries;
            this.action = action;
            this.error = error;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action1 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b */
        public final List<Entry1> m113362b() {
            return this.entries;
        }

        /* renamed from: c, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Breakdown1)) {
                return false;
            }
            Breakdown1 breakdown1 = (Breakdown1) other;
            return Intrinsics.m123810e(this.title, breakdown1.title) && Intrinsics.m123810e(this.entries, breakdown1.entries) && Intrinsics.m123810e(this.action, breakdown1.action) && Intrinsics.m123810e(this.error, breakdown1.error);
        }

        public int hashCode() {
            int iHashCode = ((((this.title.hashCode() * 31) + this.entries.hashCode()) * 31) + this.action.hashCode()) * 31;
            Error error = this.error;
            return iHashCode + (error == null ? 0 : error.hashCode());
        }

        @NotNull
        public String toString() {
            return "Breakdown1(title=" + this.title + ", entries=" + this.entries + ", action=" + this.action + ", error=" + this.error + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ljr/h1$f;", "", "Ljr/h1$u;", "title", "", "Ljr/h1$n;", "entries", "<init>", "(Ljr/h1$u;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljr/h1$u;", "b", "()Ljr/h1$u;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$f, reason: from toString */
    public static final /* data */ class Breakdown {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Title title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Entry> entries;

        public Breakdown(Title title, @NotNull List<Entry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.title = title;
            this.entries = entries;
        }

        @NotNull
        /* renamed from: a */
        public final List<Entry> m113365a() {
            return this.entries;
        }

        /* renamed from: b, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Breakdown)) {
                return false;
            }
            Breakdown breakdown = (Breakdown) other;
            return Intrinsics.m123810e(this.title, breakdown.title) && Intrinsics.m123810e(this.entries, breakdown.entries);
        }

        public int hashCode() {
            Title title = this.title;
            return ((title == null ? 0 : title.hashCode()) * 31) + this.entries.hashCode();
        }

        @NotNull
        public String toString() {
            return "Breakdown(title=" + this.title + ", entries=" + this.entries + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u0016\u0010 ¨\u0006!"}, m122960d2 = {"Ljr/h1$g;", "", "Lmd0/oz0;", "displayType", "", "displayAction", "Ljr/h1$r;", "relativeURI", "", "Ljr/h1$h;", "clientSideAnalyticsList", "<init>", "(Lmd0/oz0;Ljava/lang/String;Ljr/h1$r;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/oz0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/oz0;", "b", "Ljava/lang/String;", "Ljr/h1$r;", "d", "()Ljr/h1$r;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$g, reason: from toString */
    public static final /* data */ class ButtonAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final oz0 displayType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String displayAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final RelativeURI relativeURI;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<ClientSideAnalyticsList> clientSideAnalyticsList;

        public ButtonAction(@NotNull oz0 displayType, @NotNull String displayAction, RelativeURI relativeURI, List<ClientSideAnalyticsList> list) {
            Intrinsics.checkNotNullParameter(displayType, "displayType");
            Intrinsics.checkNotNullParameter(displayAction, "displayAction");
            this.displayType = displayType;
            this.displayAction = displayAction;
            this.relativeURI = relativeURI;
            this.clientSideAnalyticsList = list;
        }

        /* renamed from: a */
        public final List<ClientSideAnalyticsList> m113367a() {
            return this.clientSideAnalyticsList;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDisplayAction() {
            return this.displayAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final oz0 getDisplayType() {
            return this.displayType;
        }

        /* renamed from: d, reason: from getter */
        public final RelativeURI getRelativeURI() {
            return this.relativeURI;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ButtonAction)) {
                return false;
            }
            ButtonAction buttonAction = (ButtonAction) other;
            return this.displayType == buttonAction.displayType && Intrinsics.m123810e(this.displayAction, buttonAction.displayAction) && Intrinsics.m123810e(this.relativeURI, buttonAction.relativeURI) && Intrinsics.m123810e(this.clientSideAnalyticsList, buttonAction.clientSideAnalyticsList);
        }

        public int hashCode() {
            int iHashCode = ((this.displayType.hashCode() * 31) + this.displayAction.hashCode()) * 31;
            RelativeURI relativeURI = this.relativeURI;
            int iHashCode2 = (iHashCode + (relativeURI == null ? 0 : relativeURI.hashCode())) * 31;
            List<ClientSideAnalyticsList> list = this.clientSideAnalyticsList;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ButtonAction(displayType=" + this.displayType + ", displayAction=" + this.displayAction + ", relativeURI=" + this.relativeURI + ", clientSideAnalyticsList=" + this.clientSideAnalyticsList + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljr/h1$h;", "", "", "__typename", "Ljr/a;", "clientSideMerchAnalyticsList", "<init>", "(Ljava/lang/String;Ljr/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljr/a;", "()Ljr/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$h, reason: from toString */
    public static final /* data */ class ClientSideAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideMerchAnalyticsList clientSideMerchAnalyticsList;

        public ClientSideAnalyticsList(@NotNull String __typename, @NotNull ClientSideMerchAnalyticsList clientSideMerchAnalyticsList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideMerchAnalyticsList, "clientSideMerchAnalyticsList");
            this.__typename = __typename;
            this.clientSideMerchAnalyticsList = clientSideMerchAnalyticsList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideMerchAnalyticsList getClientSideMerchAnalyticsList() {
            return this.clientSideMerchAnalyticsList;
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
            if (!(other instanceof ClientSideAnalyticsList)) {
                return false;
            }
            ClientSideAnalyticsList clientSideAnalyticsList = (ClientSideAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalyticsList.__typename) && Intrinsics.m123810e(this.clientSideMerchAnalyticsList, clientSideAnalyticsList.clientSideMerchAnalyticsList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideMerchAnalyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalyticsList(__typename=" + this.__typename + ", clientSideMerchAnalyticsList=" + this.clientSideMerchAnalyticsList + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljr/h1$i;", "", "Ljr/h1$b;", "action", "Ljr/h1$e;", "breakdown", "<init>", "(Ljr/h1$b;Ljr/h1$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljr/h1$b;", "()Ljr/h1$b;", "b", "Ljr/h1$e;", "()Ljr/h1$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$i, reason: from toString */
    public static final /* data */ class Details {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Breakdown1 breakdown;

        public Details(@NotNull Action action, @NotNull Breakdown1 breakdown) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(breakdown, "breakdown");
            this.action = action;
            this.breakdown = breakdown;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Breakdown1 getBreakdown() {
            return this.breakdown;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return Intrinsics.m123810e(this.action, details.action) && Intrinsics.m123810e(this.breakdown, details.breakdown);
        }

        public int hashCode() {
            return (this.action.hashCode() * 31) + this.breakdown.hashCode();
        }

        @NotNull
        public String toString() {
            return "Details(action=" + this.action + ", breakdown=" + this.breakdown + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljr/h1$j;", "", "Ljr/h1$c;", "analytics", "<init>", "(Ljr/h1$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljr/h1$c;", "()Ljr/h1$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$j, reason: from toString */
    public static final /* data */ class Dismiss {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        public Dismiss(@NotNull Analytics analytics) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Dismiss) && Intrinsics.m123810e(this.analytics, ((Dismiss) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dismiss(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljr/h1$k;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$k, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, displayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ljr/h1$l;", "", "", PillElement.JSON_PROPERTY_LABEL, AppsFlyerConstants.PRICE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$l, reason: from toString */
    public static final /* data */ class Entry1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String price;

        public Entry1(@NotNull String label, @NotNull String price) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(price, "price");
            this.label = label;
            this.price = price;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry1)) {
                return false;
            }
            Entry1 entry1 = (Entry1) other;
            return Intrinsics.m123810e(this.label, entry1.label) && Intrinsics.m123810e(this.price, entry1.price);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.price.hashCode();
        }

        @NotNull
        public String toString() {
            return "Entry1(label=" + this.label + ", price=" + this.price + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ljr/h1$m;", "", "", PillElement.JSON_PROPERTY_LABEL, AppsFlyerConstants.PRICE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$m, reason: from toString */
    public static final /* data */ class Entry2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String price;

        public Entry2(@NotNull String label, @NotNull String price) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(price, "price");
            this.label = label;
            this.price = price;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry2)) {
                return false;
            }
            Entry2 entry2 = (Entry2) other;
            return Intrinsics.m123810e(this.label, entry2.label) && Intrinsics.m123810e(this.price, entry2.price);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.price.hashCode();
        }

        @NotNull
        public String toString() {
            return "Entry2(label=" + this.label + ", price=" + this.price + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljr/h1$n;", "", "", PillElement.JSON_PROPERTY_LABEL, AppsFlyerConstants.PRICE, "Ljr/h1$i;", "details", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljr/h1$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljr/h1$i;", "()Ljr/h1$i;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$n, reason: from toString */
    public static final /* data */ class Entry {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String price;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Details details;

        public Entry(@NotNull String label, @NotNull String price, Details details) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(price, "price");
            this.label = label;
            this.price = price;
            this.details = details;
        }

        /* renamed from: a, reason: from getter */
        public final Details getDetails() {
            return this.details;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.m123810e(this.label, entry.label) && Intrinsics.m123810e(this.price, entry.price) && Intrinsics.m123810e(this.details, entry.details);
        }

        public int hashCode() {
            int iHashCode = ((this.label.hashCode() * 31) + this.price.hashCode()) * 31;
            Details details = this.details;
            return iHashCode + (details == null ? 0 : details.hashCode());
        }

        @NotNull
        public String toString() {
            return "Entry(label=" + this.label + ", price=" + this.price + ", details=" + this.details + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ljr/h1$o;", "", "", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$o, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String message;

        public Error(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.m123810e(this.message, ((Error) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(message=" + this.message + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljr/h1$p;", "", "", "__typename", "Llq/a5;", "flightsDialogFragment", "<init>", "(Ljava/lang/String;Llq/a5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/a5;", "()Llq/a5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$p, reason: from toString */
    public static final /* data */ class FlightsAncillaryAlertDialogList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDialogFragment flightsDialogFragment;

        public FlightsAncillaryAlertDialogList(@NotNull String __typename, @NotNull FlightsDialogFragment flightsDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDialogFragment, "flightsDialogFragment");
            this.__typename = __typename;
            this.flightsDialogFragment = flightsDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDialogFragment getFlightsDialogFragment() {
            return this.flightsDialogFragment;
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
            if (!(other instanceof FlightsAncillaryAlertDialogList)) {
                return false;
            }
            FlightsAncillaryAlertDialogList flightsAncillaryAlertDialogList = (FlightsAncillaryAlertDialogList) other;
            return Intrinsics.m123810e(this.__typename, flightsAncillaryAlertDialogList.__typename) && Intrinsics.m123810e(this.flightsDialogFragment, flightsAncillaryAlertDialogList.flightsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillaryAlertDialogList(__typename=" + this.__typename + ", flightsDialogFragment=" + this.flightsDialogFragment + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljr/h1$q;", "", "", "__typename", "Lrx/sc;", "pricePresentation", "<init>", "(Ljava/lang/String;Lrx/sc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/sc;", "()Lrx/sc;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$q, reason: from toString */
    public static final /* data */ class PricePresentation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p587rx.PricePresentation pricePresentation;

        public PricePresentation(@NotNull String __typename, @NotNull p587rx.PricePresentation pricePresentation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentation, "pricePresentation");
            this.__typename = __typename;
            this.pricePresentation = pricePresentation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p587rx.PricePresentation getPricePresentation() {
            return this.pricePresentation;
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
            if (!(other instanceof PricePresentation)) {
                return false;
            }
            PricePresentation pricePresentation = (PricePresentation) other;
            return Intrinsics.m123810e(this.__typename, pricePresentation.__typename) && Intrinsics.m123810e(this.pricePresentation, pricePresentation.pricePresentation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pricePresentation.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePresentation(__typename=" + this.__typename + ", pricePresentation=" + this.pricePresentation + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ljr/h1$r;", "", "", "value", "relativePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$r, reason: from toString */
    public static final /* data */ class RelativeURI {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativePath;

        public RelativeURI(@NotNull String value, @NotNull String relativePath) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            this.value = value;
            this.relativePath = relativePath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getRelativePath() {
            return this.relativePath;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RelativeURI)) {
                return false;
            }
            RelativeURI relativeURI = (RelativeURI) other;
            return Intrinsics.m123810e(this.value, relativeURI.value) && Intrinsics.m123810e(this.relativePath, relativeURI.relativePath);
        }

        public int hashCode() {
            return (this.value.hashCode() * 31) + this.relativePath.hashCode();
        }

        @NotNull
        public String toString() {
            return "RelativeURI(value=" + this.value + ", relativePath=" + this.relativePath + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljr/h1$s;", "", "", "__typename", "Llq/sh;", "standardMessagingCard", "<init>", "(Ljava/lang/String;Llq/sh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/sh;", "()Llq/sh;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$s, reason: from toString */
    public static final /* data */ class SignInMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final StandardMessagingCard standardMessagingCard;

        public SignInMessagingCard(@NotNull String __typename, @NotNull StandardMessagingCard standardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(standardMessagingCard, "standardMessagingCard");
            this.__typename = __typename;
            this.standardMessagingCard = standardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final StandardMessagingCard getStandardMessagingCard() {
            return this.standardMessagingCard;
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
            if (!(other instanceof SignInMessagingCard)) {
                return false;
            }
            SignInMessagingCard signInMessagingCard = (SignInMessagingCard) other;
            return Intrinsics.m123810e(this.__typename, signInMessagingCard.__typename) && Intrinsics.m123810e(this.standardMessagingCard, signInMessagingCard.standardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.standardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignInMessagingCard(__typename=" + this.__typename + ", standardMessagingCard=" + this.standardMessagingCard + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ljr/h1$t;", "", "", PillElement.JSON_PROPERTY_LABEL, AppsFlyerConstants.PRICE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$t, reason: from toString */
    public static final /* data */ class Title1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String price;

        public Title1(@NotNull String label, @NotNull String price) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(price, "price");
            this.label = label;
            this.price = price;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title1)) {
                return false;
            }
            Title1 title1 = (Title1) other;
            return Intrinsics.m123810e(this.label, title1.label) && Intrinsics.m123810e(this.price, title1.price);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.price.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title1(label=" + this.label + ", price=" + this.price + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ljr/h1$u;", "", "", PillElement.JSON_PROPERTY_LABEL, AppsFlyerConstants.PRICE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$u, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String price;

        public Title(@NotNull String label, @NotNull String price) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(price, "price");
            this.label = label;
            this.price = price;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.label, title.label) && Intrinsics.m123810e(this.price, title.price);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.price.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(label=" + this.label + ", price=" + this.price + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ljr/h1$v;", "", "Ljr/h1$t;", "title", "", "Ljr/h1$m;", "entries", "<init>", "(Ljr/h1$t;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljr/h1$t;", "b", "()Ljr/h1$t;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$v, reason: from toString */
    public static final /* data */ class Total {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Title1 title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Entry2> entries;

        public Total(Title1 title1, @NotNull List<Entry2> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.title = title1;
            this.entries = entries;
        }

        @NotNull
        /* renamed from: a */
        public final List<Entry2> m113398a() {
            return this.entries;
        }

        /* renamed from: b, reason: from getter */
        public final Title1 getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Total)) {
                return false;
            }
            Total total = (Total) other;
            return Intrinsics.m123810e(this.title, total.title) && Intrinsics.m123810e(this.entries, total.entries);
        }

        public int hashCode() {
            Title1 title1 = this.title;
            return ((title1 == null ? 0 : title1.hashCode()) * 31) + this.entries.hashCode();
        }

        @NotNull
        public String toString() {
            return "Total(title=" + this.title + ", entries=" + this.entries + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ljr/h1$w;", "", "", PillElement.JSON_PROPERTY_LABEL, AppsFlyerConstants.PRICE, "roundedPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$w, reason: from toString */
    public static final /* data */ class TripTotal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String price;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String roundedPrice;

        public TripTotal(@NotNull String label, @NotNull String price, String str) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(price, "price");
            this.label = label;
            this.price = price;
            this.roundedPrice = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        /* renamed from: c, reason: from getter */
        public final String getRoundedPrice() {
            return this.roundedPrice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripTotal)) {
                return false;
            }
            TripTotal tripTotal = (TripTotal) other;
            return Intrinsics.m123810e(this.label, tripTotal.label) && Intrinsics.m123810e(this.price, tripTotal.price) && Intrinsics.m123810e(this.roundedPrice, tripTotal.roundedPrice);
        }

        public int hashCode() {
            int iHashCode = ((this.label.hashCode() * 31) + this.price.hashCode()) * 31;
            String str = this.roundedPrice;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "TripTotal(label=" + this.label + ", price=" + this.price + ", roundedPrice=" + this.roundedPrice + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0011\u0010\t¨\u0006\u0018"}, m122960d2 = {"Ljr/h1$x;", "", "Ljr/h1$w;", "tripTotal", "", "ratesCurrencyMessage", "<init>", "(Ljr/h1$w;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljr/h1$w;", "b", "()Ljr/h1$w;", "Ljava/lang/String;", "getRatesCurrencyMessage$annotations", "()V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$x, reason: from toString */
    public static final /* data */ class TripTotalDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripTotal tripTotal;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String ratesCurrencyMessage;

        public TripTotalDetails(@NotNull TripTotal tripTotal, @NotNull String ratesCurrencyMessage) {
            Intrinsics.checkNotNullParameter(tripTotal, "tripTotal");
            Intrinsics.checkNotNullParameter(ratesCurrencyMessage, "ratesCurrencyMessage");
            this.tripTotal = tripTotal;
            this.ratesCurrencyMessage = ratesCurrencyMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getRatesCurrencyMessage() {
            return this.ratesCurrencyMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TripTotal getTripTotal() {
            return this.tripTotal;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripTotalDetails)) {
                return false;
            }
            TripTotalDetails tripTotalDetails = (TripTotalDetails) other;
            return Intrinsics.m123810e(this.tripTotal, tripTotalDetails.tripTotal) && Intrinsics.m123810e(this.ratesCurrencyMessage, tripTotalDetails.ratesCurrencyMessage);
        }

        public int hashCode() {
            return (this.tripTotal.hashCode() * 31) + this.ratesCurrencyMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripTotalDetails(tripTotal=" + this.tripTotal + ", ratesCurrencyMessage=" + this.ratesCurrencyMessage + ")";
        }
    }

    /* compiled from: FlightsPostPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljr/h1$y;", "", "", "__typename", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p1;", "()Llq/p1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr.h1$y, reason: from toString */
    public static final /* data */ class ViewPriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction flightsAction;

        public ViewPriceSummary(@NotNull String __typename, @NotNull FlightsAction flightsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.__typename = __typename;
            this.flightsAction = flightsAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAction getFlightsAction() {
            return this.flightsAction;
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
            if (!(other instanceof ViewPriceSummary)) {
                return false;
            }
            ViewPriceSummary viewPriceSummary = (ViewPriceSummary) other;
            return Intrinsics.m123810e(this.__typename, viewPriceSummary.__typename) && Intrinsics.m123810e(this.flightsAction, viewPriceSummary.flightsAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewPriceSummary(__typename=" + this.__typename + ", flightsAction=" + this.flightsAction + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsPostPriceSummary(@NotNull String title, @NotNull ViewPriceSummary viewPriceSummary, List<DisplayAnalytic> list, List<? extends p01> list2, PricePresentation pricePresentation, @NotNull Dismiss dismiss, @NotNull TripTotalDetails tripTotalDetails, List<FlightsAncillaryAlertDialogList> list3, SignInMessagingCard signInMessagingCard, BannerMessage bannerMessage, @NotNull List<Breakdown> breakdown, List<Total> list4, @NotNull ButtonAction buttonAction) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewPriceSummary, "viewPriceSummary");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(tripTotalDetails, "tripTotalDetails");
        Intrinsics.checkNotNullParameter(breakdown, "breakdown");
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        this.title = title;
        this.viewPriceSummary = viewPriceSummary;
        this.displayAnalytics = list;
        this.selectedAncillaries = list2;
        this.pricePresentation = pricePresentation;
        this.dismiss = dismiss;
        this.tripTotalDetails = tripTotalDetails;
        this.flightsAncillaryAlertDialogList = list3;
        this.signInMessagingCard = signInMessagingCard;
        this.bannerMessage = bannerMessage;
        this.breakdown = breakdown;
        this.totals = list4;
        this.buttonAction = buttonAction;
    }

    /* renamed from: a, reason: from getter */
    public final BannerMessage getBannerMessage() {
        return this.bannerMessage;
    }

    @NotNull
    /* renamed from: b */
    public final List<Breakdown> m113342b() {
        return this.breakdown;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ButtonAction getButtonAction() {
        return this.buttonAction;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Dismiss getDismiss() {
        return this.dismiss;
    }

    /* renamed from: e */
    public final List<DisplayAnalytic> m113345e() {
        return this.displayAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsPostPriceSummary)) {
            return false;
        }
        FlightsPostPriceSummary flightsPostPriceSummary = (FlightsPostPriceSummary) other;
        return Intrinsics.m123810e(this.title, flightsPostPriceSummary.title) && Intrinsics.m123810e(this.viewPriceSummary, flightsPostPriceSummary.viewPriceSummary) && Intrinsics.m123810e(this.displayAnalytics, flightsPostPriceSummary.displayAnalytics) && Intrinsics.m123810e(this.selectedAncillaries, flightsPostPriceSummary.selectedAncillaries) && Intrinsics.m123810e(this.pricePresentation, flightsPostPriceSummary.pricePresentation) && Intrinsics.m123810e(this.dismiss, flightsPostPriceSummary.dismiss) && Intrinsics.m123810e(this.tripTotalDetails, flightsPostPriceSummary.tripTotalDetails) && Intrinsics.m123810e(this.flightsAncillaryAlertDialogList, flightsPostPriceSummary.flightsAncillaryAlertDialogList) && Intrinsics.m123810e(this.signInMessagingCard, flightsPostPriceSummary.signInMessagingCard) && Intrinsics.m123810e(this.bannerMessage, flightsPostPriceSummary.bannerMessage) && Intrinsics.m123810e(this.breakdown, flightsPostPriceSummary.breakdown) && Intrinsics.m123810e(this.totals, flightsPostPriceSummary.totals) && Intrinsics.m123810e(this.buttonAction, flightsPostPriceSummary.buttonAction);
    }

    /* renamed from: f */
    public final List<FlightsAncillaryAlertDialogList> m113346f() {
        return this.flightsAncillaryAlertDialogList;
    }

    /* renamed from: g, reason: from getter */
    public final PricePresentation getPricePresentation() {
        return this.pricePresentation;
    }

    /* renamed from: h */
    public final List<p01> m113348h() {
        return this.selectedAncillaries;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.viewPriceSummary.hashCode()) * 31;
        List<DisplayAnalytic> list = this.displayAnalytics;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<p01> list2 = this.selectedAncillaries;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PricePresentation pricePresentation = this.pricePresentation;
        int iHashCode4 = (((((iHashCode3 + (pricePresentation == null ? 0 : pricePresentation.hashCode())) * 31) + this.dismiss.hashCode()) * 31) + this.tripTotalDetails.hashCode()) * 31;
        List<FlightsAncillaryAlertDialogList> list3 = this.flightsAncillaryAlertDialogList;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        SignInMessagingCard signInMessagingCard = this.signInMessagingCard;
        int iHashCode6 = (iHashCode5 + (signInMessagingCard == null ? 0 : signInMessagingCard.hashCode())) * 31;
        BannerMessage bannerMessage = this.bannerMessage;
        int iHashCode7 = (((iHashCode6 + (bannerMessage == null ? 0 : bannerMessage.hashCode())) * 31) + this.breakdown.hashCode()) * 31;
        List<Total> list4 = this.totals;
        return ((iHashCode7 + (list4 != null ? list4.hashCode() : 0)) * 31) + this.buttonAction.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final SignInMessagingCard getSignInMessagingCard() {
        return this.signInMessagingCard;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: k */
    public final List<Total> m113351k() {
        return this.totals;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final TripTotalDetails getTripTotalDetails() {
        return this.tripTotalDetails;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final ViewPriceSummary getViewPriceSummary() {
        return this.viewPriceSummary;
    }

    @NotNull
    public String toString() {
        return "FlightsPostPriceSummary(title=" + this.title + ", viewPriceSummary=" + this.viewPriceSummary + ", displayAnalytics=" + this.displayAnalytics + ", selectedAncillaries=" + this.selectedAncillaries + ", pricePresentation=" + this.pricePresentation + ", dismiss=" + this.dismiss + ", tripTotalDetails=" + this.tripTotalDetails + ", flightsAncillaryAlertDialogList=" + this.flightsAncillaryAlertDialogList + ", signInMessagingCard=" + this.signInMessagingCard + ", bannerMessage=" + this.bannerMessage + ", breakdown=" + this.breakdown + ", totals=" + this.totals + ", buttonAction=" + this.buttonAction + ")";
    }
}
