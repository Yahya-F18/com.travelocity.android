package p185dq;

import as.FlightsExperienceActionButtonFragment;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.l71;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p415lq.FlightsDialogFragment;
import p415lq.StandardMessagingCard;
import p587rx.PricePresentationLineItem;
import p714wr.EGDSSpannableTextFragment;
import p813zj.FlightsPriceDisplayFragment;

/* compiled from: FlightDetailPriceSummary.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b3\b\u0087\b\u0018\u00002\u00020\u0001:\u0011K8=4GDI@CEY\\1<V3;BÃ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b;\u00109\u001a\u0004\b<\u0010:R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b;\u0010?R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b1\u0010:R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b4\u0010BR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u00102\u001a\u0004\bD\u0010(R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b3\u0010M\u001a\u0004\bI\u0010NR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bG\u0010O\u001a\u0004\b@\u0010PR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bD\u0010Q\u001a\u0004\bC\u0010RR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bK\u0010S\u001a\u0004\bE\u0010TR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b6\u0010U\u001a\u0004\bV\u0010WR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00068\u0006¢\u0006\f\n\u0004\bX\u00109\u001a\u0004\bY\u0010:R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b=\u0010`¨\u0006a"}, m122960d2 = {"Ldq/i;", "Lma/m0;", "", "title", "Ldq/i$q;", "viewPriceSummary", "", "Ldq/i$f;", "displayAnalytics", "Lmd0/p01;", "selectedAncillaries", "Ldq/i$h;", "pricePresentation", "disclaimers", "Ldq/i$e;", "dismiss", "tripTotalLabel", "Ldq/i$o;", "tripTotalDetails", "Ldq/i$p;", "tripTotalPriceDisplay", "Ldq/i$m;", "stepperDialog", "Ldq/i$j;", "signInMessagingCard", "Ldq/i$k;", "stackedFooter", "Ldq/i$l;", "stepperAction", "Ldq/i$b;", "bannerMessage", "Ldq/i$c;", "breakdown", "Ldq/i$d;", "buttonAction", "Ldq/i$i;", "responseMetric", "<init>", "(Ljava/lang/String;Ldq/i$q;Ljava/util/List;Ljava/util/List;Ldq/i$h;Ljava/util/List;Ldq/i$e;Ljava/lang/String;Ldq/i$o;Ldq/i$p;Ldq/i$m;Ldq/i$j;Ldq/i$k;Ldq/i$l;Ldq/i$b;Ljava/util/List;Ldq/i$d;Ldq/i$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "n", "e", "Ldq/i$q;", "r", "()Ldq/i$q;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "g", "i", "h", "Ldq/i$h;", "()Ldq/i$h;", "j", "Ldq/i$e;", "()Ldq/i$e;", "k", "p", "l", "Ldq/i$o;", "o", "()Ldq/i$o;", "m", "Ldq/i$p;", "q", "()Ldq/i$p;", "Ldq/i$m;", "()Ldq/i$m;", "Ldq/i$j;", "()Ldq/i$j;", "Ldq/i$k;", "()Ldq/i$k;", "Ldq/i$l;", "()Ldq/i$l;", "Ldq/i$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldq/i$b;", "s", "b", "t", "Ldq/i$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldq/i$d;", "u", "Ldq/i$i;", "()Ldq/i$i;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dq.i, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightDetailPriceSummary implements InterfaceC46486m0 {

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
    public final List<String> disclaimers;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Dismiss dismiss;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripTotalLabel;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripTotalDetails tripTotalDetails;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TripTotalPriceDisplay tripTotalPriceDisplay;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final StepperDialog stepperDialog;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final SignInMessagingCard signInMessagingCard;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final StackedFooter stackedFooter;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final StepperAction stepperAction;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final BannerMessage bannerMessage;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Breakdown> breakdown;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final ButtonAction buttonAction;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final ResponseMetric responseMetric;

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$a;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$a, reason: from toString */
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

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$b;", "", "", "__typename", "Lrx/td;", "pricePresentationLineItem", "<init>", "(Ljava/lang/String;Lrx/td;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/td;", "()Lrx/td;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$b, reason: from toString */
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

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$c;", "", "", "__typename", "Ldq/g0;", "flightsPriceSummaryGroupFragment", "<init>", "(Ljava/lang/String;Ldq/g0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldq/g0;", "()Ldq/g0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$c, reason: from toString */
    public static final /* data */ class Breakdown {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPriceSummaryGroupFragment flightsPriceSummaryGroupFragment;

        public Breakdown(@NotNull String __typename, @NotNull FlightsPriceSummaryGroupFragment flightsPriceSummaryGroupFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPriceSummaryGroupFragment, "flightsPriceSummaryGroupFragment");
            this.__typename = __typename;
            this.flightsPriceSummaryGroupFragment = flightsPriceSummaryGroupFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPriceSummaryGroupFragment getFlightsPriceSummaryGroupFragment() {
            return this.flightsPriceSummaryGroupFragment;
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
            if (!(other instanceof Breakdown)) {
                return false;
            }
            Breakdown breakdown = (Breakdown) other;
            return Intrinsics.m123810e(this.__typename, breakdown.__typename) && Intrinsics.m123810e(this.flightsPriceSummaryGroupFragment, breakdown.flightsPriceSummaryGroupFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPriceSummaryGroupFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Breakdown(__typename=" + this.__typename + ", flightsPriceSummaryGroupFragment=" + this.flightsPriceSummaryGroupFragment + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$d;", "", "", "__typename", "Ldq/a;", "flightActionFragment", "<init>", "(Ljava/lang/String;Ldq/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldq/a;", "()Ldq/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$d, reason: from toString */
    public static final /* data */ class ButtonAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightActionFragment flightActionFragment;

        public ButtonAction(@NotNull String __typename, @NotNull FlightActionFragment flightActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightActionFragment, "flightActionFragment");
            this.__typename = __typename;
            this.flightActionFragment = flightActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightActionFragment getFlightActionFragment() {
            return this.flightActionFragment;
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
            if (!(other instanceof ButtonAction)) {
                return false;
            }
            ButtonAction buttonAction = (ButtonAction) other;
            return Intrinsics.m123810e(this.__typename, buttonAction.__typename) && Intrinsics.m123810e(this.flightActionFragment, buttonAction.flightActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ButtonAction(__typename=" + this.__typename + ", flightActionFragment=" + this.flightActionFragment + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ldq/i$e;", "", "Ldq/i$a;", "analytics", "<init>", "(Ldq/i$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldq/i$a;", "()Ldq/i$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$e, reason: from toString */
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

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$f;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$f, reason: from toString */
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

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$g;", "", "", "__typename", "Lwr/k0;", "eGDSSpannableTextFragment", "<init>", "(Ljava/lang/String;Lwr/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/k0;", "()Lwr/k0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$g, reason: from toString */
    public static final /* data */ class FormattedPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSpannableTextFragment eGDSSpannableTextFragment;

        public FormattedPrice(@NotNull String __typename, @NotNull EGDSSpannableTextFragment eGDSSpannableTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSpannableTextFragment, "eGDSSpannableTextFragment");
            this.__typename = __typename;
            this.eGDSSpannableTextFragment = eGDSSpannableTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSpannableTextFragment getEGDSSpannableTextFragment() {
            return this.eGDSSpannableTextFragment;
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
            if (!(other instanceof FormattedPrice)) {
                return false;
            }
            FormattedPrice formattedPrice = (FormattedPrice) other;
            return Intrinsics.m123810e(this.__typename, formattedPrice.__typename) && Intrinsics.m123810e(this.eGDSSpannableTextFragment, formattedPrice.eGDSSpannableTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSpannableTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FormattedPrice(__typename=" + this.__typename + ", eGDSSpannableTextFragment=" + this.eGDSSpannableTextFragment + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$h;", "", "", "__typename", "Lrx/sc;", "pricePresentation", "<init>", "(Ljava/lang/String;Lrx/sc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/sc;", "()Lrx/sc;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$h, reason: from toString */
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

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Ldq/i$i;", "", "Lmd0/l71;", "name", "", "value", "<init>", "(Lmd0/l71;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/l71;", "()Lmd0/l71;", "b", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$i, reason: from toString */
    public static final /* data */ class ResponseMetric {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final l71 name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public ResponseMetric(@NotNull l71 name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.name = name;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final l71 getName() {
            return this.name;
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
            if (!(other instanceof ResponseMetric)) {
                return false;
            }
            ResponseMetric responseMetric = (ResponseMetric) other;
            return this.name == responseMetric.name && Intrinsics.m123810e(this.value, responseMetric.value);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResponseMetric(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$j;", "", "", "__typename", "Llq/sh;", "standardMessagingCard", "<init>", "(Ljava/lang/String;Llq/sh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/sh;", "()Llq/sh;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$j, reason: from toString */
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

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$k;", "", "", "__typename", "Ldq/u0;", "flightsStackedFooterFragment", "<init>", "(Ljava/lang/String;Ldq/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldq/u0;", "()Ldq/u0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$k, reason: from toString */
    public static final /* data */ class StackedFooter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsStackedFooterFragment flightsStackedFooterFragment;

        public StackedFooter(@NotNull String __typename, @NotNull FlightsStackedFooterFragment flightsStackedFooterFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsStackedFooterFragment, "flightsStackedFooterFragment");
            this.__typename = __typename;
            this.flightsStackedFooterFragment = flightsStackedFooterFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsStackedFooterFragment getFlightsStackedFooterFragment() {
            return this.flightsStackedFooterFragment;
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
            if (!(other instanceof StackedFooter)) {
                return false;
            }
            StackedFooter stackedFooter = (StackedFooter) other;
            return Intrinsics.m123810e(this.__typename, stackedFooter.__typename) && Intrinsics.m123810e(this.flightsStackedFooterFragment, stackedFooter.flightsStackedFooterFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsStackedFooterFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "StackedFooter(__typename=" + this.__typename + ", flightsStackedFooterFragment=" + this.flightsStackedFooterFragment + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$l;", "", "", "__typename", "Las/x0;", "flightsExperienceActionButtonFragment", "<init>", "(Ljava/lang/String;Las/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x0;", "()Las/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$l, reason: from toString */
    public static final /* data */ class StepperAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment;

        public StepperAction(@NotNull String __typename, @NotNull FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsExperienceActionButtonFragment, "flightsExperienceActionButtonFragment");
            this.__typename = __typename;
            this.flightsExperienceActionButtonFragment = flightsExperienceActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsExperienceActionButtonFragment getFlightsExperienceActionButtonFragment() {
            return this.flightsExperienceActionButtonFragment;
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
            if (!(other instanceof StepperAction)) {
                return false;
            }
            StepperAction stepperAction = (StepperAction) other;
            return Intrinsics.m123810e(this.__typename, stepperAction.__typename) && Intrinsics.m123810e(this.flightsExperienceActionButtonFragment, stepperAction.flightsExperienceActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsExperienceActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "StepperAction(__typename=" + this.__typename + ", flightsExperienceActionButtonFragment=" + this.flightsExperienceActionButtonFragment + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$m;", "", "", "__typename", "Llq/a5;", "flightsDialogFragment", "<init>", "(Ljava/lang/String;Llq/a5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/a5;", "()Llq/a5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$m, reason: from toString */
    public static final /* data */ class StepperDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDialogFragment flightsDialogFragment;

        public StepperDialog(@NotNull String __typename, @NotNull FlightsDialogFragment flightsDialogFragment) {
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
            if (!(other instanceof StepperDialog)) {
                return false;
            }
            StepperDialog stepperDialog = (StepperDialog) other;
            return Intrinsics.m123810e(this.__typename, stepperDialog.__typename) && Intrinsics.m123810e(this.flightsDialogFragment, stepperDialog.flightsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "StepperDialog(__typename=" + this.__typename + ", flightsDialogFragment=" + this.flightsDialogFragment + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ldq/i$n;", "", "", PillElement.JSON_PROPERTY_LABEL, AppsFlyerConstants.PRICE, "roundedPrice", "Ldq/i$g;", "formattedPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldq/i$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ldq/i$g;", "()Ldq/i$g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$n, reason: from toString */
    public static final /* data */ class TripTotal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String price;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String roundedPrice;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FormattedPrice formattedPrice;

        public TripTotal(@NotNull String label, @NotNull String price, String str, FormattedPrice formattedPrice) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(price, "price");
            this.label = label;
            this.price = price;
            this.roundedPrice = str;
            this.formattedPrice = formattedPrice;
        }

        /* renamed from: a, reason: from getter */
        public final FormattedPrice getFormattedPrice() {
            return this.formattedPrice;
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

        /* renamed from: d, reason: from getter */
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
            return Intrinsics.m123810e(this.label, tripTotal.label) && Intrinsics.m123810e(this.price, tripTotal.price) && Intrinsics.m123810e(this.roundedPrice, tripTotal.roundedPrice) && Intrinsics.m123810e(this.formattedPrice, tripTotal.formattedPrice);
        }

        public int hashCode() {
            int iHashCode = ((this.label.hashCode() * 31) + this.price.hashCode()) * 31;
            String str = this.roundedPrice;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            FormattedPrice formattedPrice = this.formattedPrice;
            return iHashCode2 + (formattedPrice != null ? formattedPrice.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripTotal(label=" + this.label + ", price=" + this.price + ", roundedPrice=" + this.roundedPrice + ", formattedPrice=" + this.formattedPrice + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ldq/i$o;", "", "Ldq/i$n;", "tripTotal", "<init>", "(Ldq/i$n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldq/i$n;", "()Ldq/i$n;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$o, reason: from toString */
    public static final /* data */ class TripTotalDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripTotal tripTotal;

        public TripTotalDetails(@NotNull TripTotal tripTotal) {
            Intrinsics.checkNotNullParameter(tripTotal, "tripTotal");
            this.tripTotal = tripTotal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripTotal getTripTotal() {
            return this.tripTotal;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripTotalDetails) && Intrinsics.m123810e(this.tripTotal, ((TripTotalDetails) other).tripTotal);
        }

        public int hashCode() {
            return this.tripTotal.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripTotalDetails(tripTotal=" + this.tripTotal + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$p;", "", "", "__typename", "Lzj/o0;", "flightsPriceDisplayFragment", "<init>", "(Ljava/lang/String;Lzj/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/o0;", "()Lzj/o0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$p, reason: from toString */
    public static final /* data */ class TripTotalPriceDisplay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsPriceDisplayFragment flightsPriceDisplayFragment;

        public TripTotalPriceDisplay(@NotNull String __typename, @NotNull FlightsPriceDisplayFragment flightsPriceDisplayFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsPriceDisplayFragment, "flightsPriceDisplayFragment");
            this.__typename = __typename;
            this.flightsPriceDisplayFragment = flightsPriceDisplayFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsPriceDisplayFragment getFlightsPriceDisplayFragment() {
            return this.flightsPriceDisplayFragment;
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
            if (!(other instanceof TripTotalPriceDisplay)) {
                return false;
            }
            TripTotalPriceDisplay tripTotalPriceDisplay = (TripTotalPriceDisplay) other;
            return Intrinsics.m123810e(this.__typename, tripTotalPriceDisplay.__typename) && Intrinsics.m123810e(this.flightsPriceDisplayFragment, tripTotalPriceDisplay.flightsPriceDisplayFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsPriceDisplayFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripTotalPriceDisplay(__typename=" + this.__typename + ", flightsPriceDisplayFragment=" + this.flightsPriceDisplayFragment + ")";
        }
    }

    /* compiled from: FlightDetailPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldq/i$q;", "", "", "__typename", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p1;", "()Llq/p1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dq.i$q, reason: from toString */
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
    public FlightDetailPriceSummary(@NotNull String title, @NotNull ViewPriceSummary viewPriceSummary, List<DisplayAnalytic> list, List<? extends p01> list2, PricePresentation pricePresentation, @NotNull List<String> disclaimers, @NotNull Dismiss dismiss, @NotNull String tripTotalLabel, @NotNull TripTotalDetails tripTotalDetails, TripTotalPriceDisplay tripTotalPriceDisplay, StepperDialog stepperDialog, SignInMessagingCard signInMessagingCard, StackedFooter stackedFooter, StepperAction stepperAction, BannerMessage bannerMessage, @NotNull List<Breakdown> breakdown, @NotNull ButtonAction buttonAction, ResponseMetric responseMetric) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewPriceSummary, "viewPriceSummary");
        Intrinsics.checkNotNullParameter(disclaimers, "disclaimers");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(tripTotalLabel, "tripTotalLabel");
        Intrinsics.checkNotNullParameter(tripTotalDetails, "tripTotalDetails");
        Intrinsics.checkNotNullParameter(breakdown, "breakdown");
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        this.title = title;
        this.viewPriceSummary = viewPriceSummary;
        this.displayAnalytics = list;
        this.selectedAncillaries = list2;
        this.pricePresentation = pricePresentation;
        this.disclaimers = disclaimers;
        this.dismiss = dismiss;
        this.tripTotalLabel = tripTotalLabel;
        this.tripTotalDetails = tripTotalDetails;
        this.tripTotalPriceDisplay = tripTotalPriceDisplay;
        this.stepperDialog = stepperDialog;
        this.signInMessagingCard = signInMessagingCard;
        this.stackedFooter = stackedFooter;
        this.stepperAction = stepperAction;
        this.bannerMessage = bannerMessage;
        this.breakdown = breakdown;
        this.buttonAction = buttonAction;
        this.responseMetric = responseMetric;
    }

    /* renamed from: a, reason: from getter */
    public final BannerMessage getBannerMessage() {
        return this.bannerMessage;
    }

    @NotNull
    /* renamed from: b */
    public final List<Breakdown> m67144b() {
        return this.breakdown;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ButtonAction getButtonAction() {
        return this.buttonAction;
    }

    @NotNull
    /* renamed from: d */
    public final List<String> m67146d() {
        return this.disclaimers;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Dismiss getDismiss() {
        return this.dismiss;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailPriceSummary)) {
            return false;
        }
        FlightDetailPriceSummary flightDetailPriceSummary = (FlightDetailPriceSummary) other;
        return Intrinsics.m123810e(this.title, flightDetailPriceSummary.title) && Intrinsics.m123810e(this.viewPriceSummary, flightDetailPriceSummary.viewPriceSummary) && Intrinsics.m123810e(this.displayAnalytics, flightDetailPriceSummary.displayAnalytics) && Intrinsics.m123810e(this.selectedAncillaries, flightDetailPriceSummary.selectedAncillaries) && Intrinsics.m123810e(this.pricePresentation, flightDetailPriceSummary.pricePresentation) && Intrinsics.m123810e(this.disclaimers, flightDetailPriceSummary.disclaimers) && Intrinsics.m123810e(this.dismiss, flightDetailPriceSummary.dismiss) && Intrinsics.m123810e(this.tripTotalLabel, flightDetailPriceSummary.tripTotalLabel) && Intrinsics.m123810e(this.tripTotalDetails, flightDetailPriceSummary.tripTotalDetails) && Intrinsics.m123810e(this.tripTotalPriceDisplay, flightDetailPriceSummary.tripTotalPriceDisplay) && Intrinsics.m123810e(this.stepperDialog, flightDetailPriceSummary.stepperDialog) && Intrinsics.m123810e(this.signInMessagingCard, flightDetailPriceSummary.signInMessagingCard) && Intrinsics.m123810e(this.stackedFooter, flightDetailPriceSummary.stackedFooter) && Intrinsics.m123810e(this.stepperAction, flightDetailPriceSummary.stepperAction) && Intrinsics.m123810e(this.bannerMessage, flightDetailPriceSummary.bannerMessage) && Intrinsics.m123810e(this.breakdown, flightDetailPriceSummary.breakdown) && Intrinsics.m123810e(this.buttonAction, flightDetailPriceSummary.buttonAction) && Intrinsics.m123810e(this.responseMetric, flightDetailPriceSummary.responseMetric);
    }

    /* renamed from: f */
    public final List<DisplayAnalytic> m67148f() {
        return this.displayAnalytics;
    }

    /* renamed from: g, reason: from getter */
    public final PricePresentation getPricePresentation() {
        return this.pricePresentation;
    }

    /* renamed from: h, reason: from getter */
    public final ResponseMetric getResponseMetric() {
        return this.responseMetric;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.viewPriceSummary.hashCode()) * 31;
        List<DisplayAnalytic> list = this.displayAnalytics;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<p01> list2 = this.selectedAncillaries;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PricePresentation pricePresentation = this.pricePresentation;
        int iHashCode4 = (((((((((iHashCode3 + (pricePresentation == null ? 0 : pricePresentation.hashCode())) * 31) + this.disclaimers.hashCode()) * 31) + this.dismiss.hashCode()) * 31) + this.tripTotalLabel.hashCode()) * 31) + this.tripTotalDetails.hashCode()) * 31;
        TripTotalPriceDisplay tripTotalPriceDisplay = this.tripTotalPriceDisplay;
        int iHashCode5 = (iHashCode4 + (tripTotalPriceDisplay == null ? 0 : tripTotalPriceDisplay.hashCode())) * 31;
        StepperDialog stepperDialog = this.stepperDialog;
        int iHashCode6 = (iHashCode5 + (stepperDialog == null ? 0 : stepperDialog.hashCode())) * 31;
        SignInMessagingCard signInMessagingCard = this.signInMessagingCard;
        int iHashCode7 = (iHashCode6 + (signInMessagingCard == null ? 0 : signInMessagingCard.hashCode())) * 31;
        StackedFooter stackedFooter = this.stackedFooter;
        int iHashCode8 = (iHashCode7 + (stackedFooter == null ? 0 : stackedFooter.hashCode())) * 31;
        StepperAction stepperAction = this.stepperAction;
        int iHashCode9 = (iHashCode8 + (stepperAction == null ? 0 : stepperAction.hashCode())) * 31;
        BannerMessage bannerMessage = this.bannerMessage;
        int iHashCode10 = (((((iHashCode9 + (bannerMessage == null ? 0 : bannerMessage.hashCode())) * 31) + this.breakdown.hashCode()) * 31) + this.buttonAction.hashCode()) * 31;
        ResponseMetric responseMetric = this.responseMetric;
        return iHashCode10 + (responseMetric != null ? responseMetric.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<p01> m67151i() {
        return this.selectedAncillaries;
    }

    /* renamed from: j, reason: from getter */
    public final SignInMessagingCard getSignInMessagingCard() {
        return this.signInMessagingCard;
    }

    /* renamed from: k, reason: from getter */
    public final StackedFooter getStackedFooter() {
        return this.stackedFooter;
    }

    /* renamed from: l, reason: from getter */
    public final StepperAction getStepperAction() {
        return this.stepperAction;
    }

    /* renamed from: m, reason: from getter */
    public final StepperDialog getStepperDialog() {
        return this.stepperDialog;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final TripTotalDetails getTripTotalDetails() {
        return this.tripTotalDetails;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String getTripTotalLabel() {
        return this.tripTotalLabel;
    }

    /* renamed from: q, reason: from getter */
    public final TripTotalPriceDisplay getTripTotalPriceDisplay() {
        return this.tripTotalPriceDisplay;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final ViewPriceSummary getViewPriceSummary() {
        return this.viewPriceSummary;
    }

    @NotNull
    public String toString() {
        return "FlightDetailPriceSummary(title=" + this.title + ", viewPriceSummary=" + this.viewPriceSummary + ", displayAnalytics=" + this.displayAnalytics + ", selectedAncillaries=" + this.selectedAncillaries + ", pricePresentation=" + this.pricePresentation + ", disclaimers=" + this.disclaimers + ", dismiss=" + this.dismiss + ", tripTotalLabel=" + this.tripTotalLabel + ", tripTotalDetails=" + this.tripTotalDetails + ", tripTotalPriceDisplay=" + this.tripTotalPriceDisplay + ", stepperDialog=" + this.stepperDialog + ", signInMessagingCard=" + this.signInMessagingCard + ", stackedFooter=" + this.stackedFooter + ", stepperAction=" + this.stepperAction + ", bannerMessage=" + this.bannerMessage + ", breakdown=" + this.breakdown + ", buttonAction=" + this.buttonAction + ", responseMetric=" + this.responseMetric + ")";
    }
}
