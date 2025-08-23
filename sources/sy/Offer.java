package sy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.el3;
import md0.j43;
import md0.oz2;
import md0.sv2;
import md0.v13;
import org.jetbrains.annotations.NotNull;
import p497oy.PropertyPriceOption;
import p813zj.Money;

/* compiled from: Offer.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\bJ\b\u0086\b\u0018\u00002\u00020\u0001:\u0016BF<HJMTWceh]`kmQ@DpZP>B\u009b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010!\u001a\u0004\u0018\u00010\b\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\f\u0012\b\u0010*\u001a\u0004\u0018\u00010\b\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\u0010.\u001a\u0004\u0018\u00010\b\u0012\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00106\u001a\u000205HÖ\u0001¢\u0006\u0004\b6\u00107J\u001a\u0010:\u001a\u00020\u00152\b\u00109\u001a\u0004\u0018\u000108HÖ\u0003¢\u0006\u0004\b:\u0010;R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b<\u00104R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\b@\u0010LR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bD\u0010OR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bP\u0010N\u001a\u0004\bJ\u0010OR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bH\u0010SR&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010N\u0012\u0004\bU\u0010V\u001a\u0004\bM\u0010OR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bQ\u0010YR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bT\u0010\\R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\bW\u0010_R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bZ\u0010bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\be\u0010g\u001a\u0004\bh\u0010iR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bh\u0010j\u001a\u0004\bk\u0010lR\u0019\u0010!\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bk\u0010I\u001a\u0004\b]\u00104R\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\b`\u0010oR\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\bc\u0010rR\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bm\u0010uR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\f8\u0006¢\u0006\f\n\u0004\bv\u0010N\u001a\u0004\bp\u0010OR\u0019\u0010*\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bw\u0010I\u001a\u0004\bs\u00104R\u0019\u0010+\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bv\u0010zR\u0019\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\bw\u0010}R\u0019\u0010.\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b~\u0010I\u001a\u0004\bx\u00104R\u001b\u00100\u001a\u0004\u0018\u00010/8\u0006¢\u0006\u000e\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0005\bP\u0010\u0081\u0001¨\u0006\u0082\u0001"}, m122960d2 = {"Lsy/ca;", "Lma/m0;", "Lsy/ca$b;", "action", "Lsy/ca$c;", "availability", "Lsy/ca$d;", "cancellationPolicy", "", "dealMarker", "Lsy/ca$g;", "deposit", "", "depositPolicies", "etpModalPolicies", "Lsy/ca$h;", "dynamicRateRule", "Lsy/ca$i;", "fees", "Lsy/ca$l;", "mandatoryFees", "", "noCreditCard", "Lsy/ca$m;", "offerBookButton", "Lmd0/v13;", "paymentModel", "Lsy/ca$q;", "priceBreakDownSummary", "Lsy/ca$r;", "pricePresentation", "Lsy/ca$s;", "pricePresentationDialog", "pointsApplied", "Lsy/ca$o;", AppsFlyerConstants.PRICE, "Lsy/ca$p;", "priceAfterLoyaltyPointsApplied", "Lsy/ca$t;", "pricingScheme", "Lsy/ca$u;", "propertyNaturalKeys", "roomTypeId", "showTotalPrice", "Lmd0/el3;", "sourceType", "totalPriceMessage", "Lsy/ca$k;", "lodgingPrepareCheckout", "<init>", "(Lsy/ca$b;Lsy/ca$c;Lsy/ca$d;Ljava/lang/String;Lsy/ca$g;Ljava/util/List;Ljava/util/List;Lsy/ca$h;Ljava/util/List;Lsy/ca$l;ZLsy/ca$m;Lmd0/v13;Lsy/ca$q;Lsy/ca$r;Lsy/ca$s;Ljava/lang/String;Lsy/ca$o;Lsy/ca$p;Lsy/ca$t;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Lmd0/el3;Ljava/lang/String;Lsy/ca$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lsy/ca$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/ca$b;", "e", "Lsy/ca$c;", "b", "()Lsy/ca$c;", PhoneLaunchActivity.TAG, "Lsy/ca$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/ca$d;", "g", "Ljava/lang/String;", "h", "Lsy/ca$g;", "()Lsy/ca$g;", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "k", "Lsy/ca$h;", "()Lsy/ca$h;", "l", "getFees$annotations", "()V", "m", "Lsy/ca$l;", "()Lsy/ca$l;", "n", "Z", "()Z", "o", "Lsy/ca$m;", "()Lsy/ca$m;", "p", "Lmd0/v13;", "()Lmd0/v13;", "q", "Lsy/ca$q;", "r", "()Lsy/ca$q;", "Lsy/ca$r;", "s", "()Lsy/ca$r;", "Lsy/ca$s;", "t", "()Lsy/ca$s;", "u", "Lsy/ca$o;", "()Lsy/ca$o;", Defaults.ABLY_VERSION_PARAM, "Lsy/ca$p;", "()Lsy/ca$p;", "w", "Lsy/ca$t;", "()Lsy/ca$t;", "x", "y", "z", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "A", "Lmd0/el3;", "()Lmd0/el3;", "B", "C", "Lsy/ca$k;", "()Lsy/ca$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.ca, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class Offer implements InterfaceC46486m0 {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final el3 sourceType;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final String totalPriceMessage;

    /* renamed from: C, reason: from kotlin metadata and from toString */
    public final LodgingPrepareCheckout lodgingPrepareCheckout;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Availability availability;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final CancellationPolicy cancellationPolicy;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String dealMarker;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Deposit deposit;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> depositPolicies;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<String> etpModalPolicies;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final DynamicRateRule dynamicRateRule;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Fee> fees;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final MandatoryFees mandatoryFees;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean noCreditCard;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final OfferBookButton offerBookButton;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final v13 paymentModel;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final PriceBreakDownSummary priceBreakDownSummary;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final PricePresentation pricePresentation;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final PricePresentationDialog pricePresentationDialog;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final String pointsApplied;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final Price price;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final PricingScheme pricingScheme;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PropertyNaturalKey> propertyNaturalKeys;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final String roomTypeId;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final Boolean showTotalPrice;

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$a;", "", "", "__typename", "Lsy/b8;", "lodgingPrepareCheckoutAction", "<init>", "(Ljava/lang/String;Lsy/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/b8;", "()Lsy/b8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction;

        public Action1(@NotNull String __typename, @NotNull LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingPrepareCheckoutAction, "lodgingPrepareCheckoutAction");
            this.__typename = __typename;
            this.lodgingPrepareCheckoutAction = lodgingPrepareCheckoutAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingPrepareCheckoutAction getLodgingPrepareCheckoutAction() {
            return this.lodgingPrepareCheckoutAction;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.lodgingPrepareCheckoutAction, action1.lodgingPrepareCheckoutAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingPrepareCheckoutAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", lodgingPrepareCheckoutAction=" + this.lodgingPrepareCheckoutAction + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$b;", "", "", "__typename", "Lsy/tw;", "selectPackageActionInput", "<init>", "(Ljava/lang/String;Lsy/tw;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/tw;", "()Lsy/tw;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SelectPackageActionInput selectPackageActionInput;

        public Action(@NotNull String __typename, SelectPackageActionInput selectPackageActionInput) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.selectPackageActionInput = selectPackageActionInput;
        }

        /* renamed from: a, reason: from getter */
        public final SelectPackageActionInput getSelectPackageActionInput() {
            return this.selectPackageActionInput;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.selectPackageActionInput, action.selectPackageActionInput);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SelectPackageActionInput selectPackageActionInput = this.selectPackageActionInput;
            return iHashCode + (selectPackageActionInput == null ? 0 : selectPackageActionInput.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", selectPackageActionInput=" + this.selectPackageActionInput + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lsy/ca$c;", "", "", "available", "", "minRoomsLeft", "", "scarcityMessage", "<init>", "(ZLjava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$c, reason: from toString */
    public static final /* data */ class Availability {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean available;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Integer minRoomsLeft;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String scarcityMessage;

        public Availability(boolean z14, Integer num, String str) {
            this.available = z14;
            this.minRoomsLeft = num;
            this.scarcityMessage = str;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getAvailable() {
            return this.available;
        }

        /* renamed from: b, reason: from getter */
        public final Integer getMinRoomsLeft() {
            return this.minRoomsLeft;
        }

        /* renamed from: c, reason: from getter */
        public final String getScarcityMessage() {
            return this.scarcityMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Availability)) {
                return false;
            }
            Availability availability = (Availability) other;
            return this.available == availability.available && Intrinsics.m123810e(this.minRoomsLeft, availability.minRoomsLeft) && Intrinsics.m123810e(this.scarcityMessage, availability.scarcityMessage);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.available) * 31;
            Integer num = this.minRoomsLeft;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.scarcityMessage;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Availability(available=" + this.available + ", minRoomsLeft=" + this.minRoomsLeft + ", scarcityMessage=" + this.scarcityMessage + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsy/ca$d;", "", "Lsy/ca$e;", "cancellationWindow", "Lmd0/oz2;", "type", "<init>", "(Lsy/ca$e;Lmd0/oz2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/ca$e;", "()Lsy/ca$e;", "b", "Lmd0/oz2;", "()Lmd0/oz2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$d, reason: from toString */
    public static final /* data */ class CancellationPolicy {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final CancellationWindow cancellationWindow;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final oz2 type;

        public CancellationPolicy(CancellationWindow cancellationWindow, @NotNull oz2 type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.cancellationWindow = cancellationWindow;
            this.type = type;
        }

        /* renamed from: a, reason: from getter */
        public final CancellationWindow getCancellationWindow() {
            return this.cancellationWindow;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final oz2 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CancellationPolicy)) {
                return false;
            }
            CancellationPolicy cancellationPolicy = (CancellationPolicy) other;
            return Intrinsics.m123810e(this.cancellationWindow, cancellationPolicy.cancellationWindow) && this.type == cancellationPolicy.type;
        }

        public int hashCode() {
            CancellationWindow cancellationWindow = this.cancellationWindow;
            return ((cancellationWindow == null ? 0 : cancellationWindow.hashCode()) * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "CancellationPolicy(cancellationWindow=" + this.cancellationWindow + ", type=" + this.type + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000fR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lsy/ca$e;", "", "", "day", "hour", "minute", "month", "year", "", "fullDateFormat", "<init>", "(IIIIILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "getFullDateFormat$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$e, reason: from toString */
    public static final /* data */ class CancellationWindow {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int day;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int hour;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int minute;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int month;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int year;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String fullDateFormat;

        public CancellationWindow(int i14, int i15, int i16, int i17, int i18, String str) {
            this.day = i14;
            this.hour = i15;
            this.minute = i16;
            this.month = i17;
            this.year = i18;
            this.fullDateFormat = str;
        }

        /* renamed from: a, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* renamed from: b, reason: from getter */
        public final String getFullDateFormat() {
            return this.fullDateFormat;
        }

        /* renamed from: c, reason: from getter */
        public final int getHour() {
            return this.hour;
        }

        /* renamed from: d, reason: from getter */
        public final int getMinute() {
            return this.minute;
        }

        /* renamed from: e, reason: from getter */
        public final int getMonth() {
            return this.month;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CancellationWindow)) {
                return false;
            }
            CancellationWindow cancellationWindow = (CancellationWindow) other;
            return this.day == cancellationWindow.day && this.hour == cancellationWindow.hour && this.minute == cancellationWindow.minute && this.month == cancellationWindow.month && this.year == cancellationWindow.year && Intrinsics.m123810e(this.fullDateFormat, cancellationWindow.fullDateFormat);
        }

        /* renamed from: f, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        public int hashCode() {
            int iHashCode = ((((((((Integer.hashCode(this.day) * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.minute)) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.year)) * 31;
            String str = this.fullDateFormat;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "CancellationWindow(day=" + this.day + ", hour=" + this.hour + ", minute=" + this.minute + ", month=" + this.month + ", year=" + this.year + ", fullDateFormat=" + this.fullDateFormat + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$f;", "", "", "__typename", "Lzj/m3;", "money", "<init>", "(Ljava/lang/String;Lzj/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/m3;", "()Lzj/m3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$f, reason: from toString */
    public static final /* data */ class DailyFees {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Money money;

        public DailyFees(@NotNull String __typename, @NotNull Money money) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(money, "money");
            this.__typename = __typename;
            this.money = money;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Money getMoney() {
            return this.money;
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
            if (!(other instanceof DailyFees)) {
                return false;
            }
            DailyFees dailyFees = (DailyFees) other;
            return Intrinsics.m123810e(this.__typename, dailyFees.__typename) && Intrinsics.m123810e(this.money, dailyFees.money);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.money.hashCode();
        }

        @NotNull
        public String toString() {
            return "DailyFees(__typename=" + this.__typename + ", money=" + this.money + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/ca$g;", "", "", "amount", "<init>", "(D)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "()D", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$g, reason: from toString */
    public static final /* data */ class Deposit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final double amount;

        public Deposit(double d14) {
            this.amount = d14;
        }

        /* renamed from: a, reason: from getter */
        public final double getAmount() {
            return this.amount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Deposit) && Double.compare(this.amount, ((Deposit) other).amount) == 0;
        }

        public int hashCode() {
            return Double.hashCode(this.amount);
        }

        @NotNull
        public String toString() {
            return "Deposit(amount=" + this.amount + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lsy/ca$h;", "", "", "description", "", "discountPercent", "Lmd0/j43;", "discountType", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lmd0/j43;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/j43;", "()Lmd0/j43;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$h, reason: from toString */
    public static final /* data */ class DynamicRateRule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Integer discountPercent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final j43 discountType;

        public DynamicRateRule(String str, Integer num, j43 j43Var) {
            this.description = str;
            this.discountPercent = num;
            this.discountType = j43Var;
        }

        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: b, reason: from getter */
        public final Integer getDiscountPercent() {
            return this.discountPercent;
        }

        /* renamed from: c, reason: from getter */
        public final j43 getDiscountType() {
            return this.discountType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DynamicRateRule)) {
                return false;
            }
            DynamicRateRule dynamicRateRule = (DynamicRateRule) other;
            return Intrinsics.m123810e(this.description, dynamicRateRule.description) && Intrinsics.m123810e(this.discountPercent, dynamicRateRule.discountPercent) && this.discountType == dynamicRateRule.discountType;
        }

        public int hashCode() {
            String str = this.description;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.discountPercent;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            j43 j43Var = this.discountType;
            return iHashCode2 + (j43Var != null ? j43Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DynamicRateRule(description=" + this.description + ", discountPercent=" + this.discountPercent + ", discountType=" + this.discountType + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lsy/ca$i;", "", "", "included", "", "description", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$i, reason: from toString */
    public static final /* data */ class Fee {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Boolean included;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String description;

        public Fee(Boolean bool, String str) {
            this.included = bool;
            this.description = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: b, reason: from getter */
        public final Boolean getIncluded() {
            return this.included;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fee)) {
                return false;
            }
            Fee fee = (Fee) other;
            return Intrinsics.m123810e(this.included, fee.included) && Intrinsics.m123810e(this.description, fee.description);
        }

        public int hashCode() {
            Boolean bool = this.included;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            String str = this.description;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Fee(included=" + this.included + ", description=" + this.description + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$j;", "", "", "__typename", "Lzj/m3;", "money", "<init>", "(Ljava/lang/String;Lzj/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/m3;", "()Lzj/m3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$j, reason: from toString */
    public static final /* data */ class Lead {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Money money;

        public Lead(@NotNull String __typename, @NotNull Money money) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(money, "money");
            this.__typename = __typename;
            this.money = money;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Money getMoney() {
            return this.money;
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
            if (!(other instanceof Lead)) {
                return false;
            }
            Lead lead = (Lead) other;
            return Intrinsics.m123810e(this.__typename, lead.__typename) && Intrinsics.m123810e(this.money, lead.money);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.money.hashCode();
        }

        @NotNull
        public String toString() {
            return "Lead(__typename=" + this.__typename + ", money=" + this.money + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/ca$k;", "", "Lsy/ca$a;", "action", "<init>", "(Lsy/ca$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/ca$a;", "()Lsy/ca$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$k, reason: from toString */
    public static final /* data */ class LodgingPrepareCheckout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action1 action;

        public LodgingPrepareCheckout(@NotNull Action1 action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action1 getAction() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LodgingPrepareCheckout) && Intrinsics.m123810e(this.action, ((LodgingPrepareCheckout) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingPrepareCheckout(action=" + this.action + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsy/ca$l;", "", "Lsy/ca$f;", "dailyFees", "Lsy/ca$v;", "totalFees", "<init>", "(Lsy/ca$f;Lsy/ca$v;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/ca$f;", "()Lsy/ca$f;", "b", "Lsy/ca$v;", "()Lsy/ca$v;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$l, reason: from toString */
    public static final /* data */ class MandatoryFees {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DailyFees dailyFees;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TotalFees totalFees;

        public MandatoryFees(@NotNull DailyFees dailyFees, @NotNull TotalFees totalFees) {
            Intrinsics.checkNotNullParameter(dailyFees, "dailyFees");
            Intrinsics.checkNotNullParameter(totalFees, "totalFees");
            this.dailyFees = dailyFees;
            this.totalFees = totalFees;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DailyFees getDailyFees() {
            return this.dailyFees;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TotalFees getTotalFees() {
            return this.totalFees;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MandatoryFees)) {
                return false;
            }
            MandatoryFees mandatoryFees = (MandatoryFees) other;
            return Intrinsics.m123810e(this.dailyFees, mandatoryFees.dailyFees) && Intrinsics.m123810e(this.totalFees, mandatoryFees.totalFees);
        }

        public int hashCode() {
            return (this.dailyFees.hashCode() * 31) + this.totalFees.hashCode();
        }

        @NotNull
        public String toString() {
            return "MandatoryFees(dailyFees=" + this.dailyFees + ", totalFees=" + this.totalFees + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$m;", "", "", "__typename", "Lsy/o6;", "lodgingForm", "<init>", "(Ljava/lang/String;Lsy/o6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/o6;", "()Lsy/o6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$m, reason: from toString */
    public static final /* data */ class OfferBookButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingForm lodgingForm;

        public OfferBookButton(@NotNull String __typename, @NotNull LodgingForm lodgingForm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingForm, "lodgingForm");
            this.__typename = __typename;
            this.lodgingForm = lodgingForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingForm getLodgingForm() {
            return this.lodgingForm;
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
            if (!(other instanceof OfferBookButton)) {
                return false;
            }
            OfferBookButton offerBookButton = (OfferBookButton) other;
            return Intrinsics.m123810e(this.__typename, offerBookButton.__typename) && Intrinsics.m123810e(this.lodgingForm, offerBookButton.lodgingForm);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferBookButton(__typename=" + this.__typename + ", lodgingForm=" + this.lodgingForm + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$n;", "", "", "__typename", "Loy/ad;", "propertyPriceOption", "<init>", "(Ljava/lang/String;Loy/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/ad;", "()Loy/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$n, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyPriceOption propertyPriceOption;

        public Option(@NotNull String __typename, @NotNull PropertyPriceOption propertyPriceOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPriceOption, "propertyPriceOption");
            this.__typename = __typename;
            this.propertyPriceOption = propertyPriceOption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyPriceOption getPropertyPriceOption() {
            return this.propertyPriceOption;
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
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.propertyPriceOption, option.propertyPriceOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPriceOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", propertyPriceOption=" + this.propertyPriceOption + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$o;", "", "", "__typename", "Lsy/nm;", "propertyPrice", "<init>", "(Ljava/lang/String;Lsy/nm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/nm;", "()Lsy/nm;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$o, reason: from toString */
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

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lsy/ca$p;", "", "", "Lsy/ca$n;", UrlParamsAndKeys.optionsParam, "Lsy/ca$j;", "lead", "<init>", "(Ljava/util/List;Lsy/ca$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lsy/ca$j;", "()Lsy/ca$j;", "getLead$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$p, reason: from toString */
    public static final /* data */ class PriceAfterLoyaltyPointsApplied {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Option> options;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Lead lead;

        public PriceAfterLoyaltyPointsApplied(List<Option> list, Lead lead) {
            this.options = list;
            this.lead = lead;
        }

        /* renamed from: a, reason: from getter */
        public final Lead getLead() {
            return this.lead;
        }

        /* renamed from: b */
        public final List<Option> m219476b() {
            return this.options;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceAfterLoyaltyPointsApplied)) {
                return false;
            }
            PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied = (PriceAfterLoyaltyPointsApplied) other;
            return Intrinsics.m123810e(this.options, priceAfterLoyaltyPointsApplied.options) && Intrinsics.m123810e(this.lead, priceAfterLoyaltyPointsApplied.lead);
        }

        public int hashCode() {
            List<Option> list = this.options;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Lead lead = this.lead;
            return iHashCode + (lead != null ? lead.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PriceAfterLoyaltyPointsApplied(options=" + this.options + ", lead=" + this.lead + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$q;", "", "", "__typename", "Lsy/pd;", "priceSummary", "<init>", "(Ljava/lang/String;Lsy/pd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/pd;", "()Lsy/pd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$q, reason: from toString */
    public static final /* data */ class PriceBreakDownSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceSummary priceSummary;

        public PriceBreakDownSummary(@NotNull String __typename, @NotNull PriceSummary priceSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
            this.__typename = __typename;
            this.priceSummary = priceSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceSummary getPriceSummary() {
            return this.priceSummary;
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
            if (!(other instanceof PriceBreakDownSummary)) {
                return false;
            }
            PriceBreakDownSummary priceBreakDownSummary = (PriceBreakDownSummary) other;
            return Intrinsics.m123810e(this.__typename, priceBreakDownSummary.__typename) && Intrinsics.m123810e(this.priceSummary, priceBreakDownSummary.priceSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceBreakDownSummary(__typename=" + this.__typename + ", priceSummary=" + this.priceSummary + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$r;", "", "", "__typename", "Lrx/sc;", "pricePresentation", "<init>", "(Ljava/lang/String;Lrx/sc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/sc;", "()Lrx/sc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$r, reason: from toString */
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

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$s;", "", "", "__typename", "Lrx/hd;", "pricePresentationDialog", "<init>", "(Ljava/lang/String;Lrx/hd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/hd;", "()Lrx/hd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$s, reason: from toString */
    public static final /* data */ class PricePresentationDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p587rx.PricePresentationDialog pricePresentationDialog;

        public PricePresentationDialog(@NotNull String __typename, @NotNull p587rx.PricePresentationDialog pricePresentationDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationDialog, "pricePresentationDialog");
            this.__typename = __typename;
            this.pricePresentationDialog = pricePresentationDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p587rx.PricePresentationDialog getPricePresentationDialog() {
            return this.pricePresentationDialog;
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
            if (!(other instanceof PricePresentationDialog)) {
                return false;
            }
            PricePresentationDialog pricePresentationDialog = (PricePresentationDialog) other;
            return Intrinsics.m123810e(this.__typename, pricePresentationDialog.__typename) && Intrinsics.m123810e(this.pricePresentationDialog, pricePresentationDialog.pricePresentationDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pricePresentationDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePresentationDialog(__typename=" + this.__typename + ", pricePresentationDialog=" + this.pricePresentationDialog + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/ca$t;", "", "Lmd0/sv2;", "type", "<init>", "(Lmd0/sv2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/sv2;", "()Lmd0/sv2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$t, reason: from toString */
    public static final /* data */ class PricingScheme {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final sv2 type;

        public PricingScheme(@NotNull sv2 type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sv2 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PricingScheme) && this.type == ((PricingScheme) other).type;
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricingScheme(type=" + this.type + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$u;", "", "", "__typename", "Lsy/p3;", "hotelOfferNaturalKey", "<init>", "(Ljava/lang/String;Lsy/p3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/p3;", "()Lsy/p3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$u, reason: from toString */
    public static final /* data */ class PropertyNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HotelOfferNaturalKey hotelOfferNaturalKey;

        public PropertyNaturalKey(@NotNull String __typename, @NotNull HotelOfferNaturalKey hotelOfferNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(hotelOfferNaturalKey, "hotelOfferNaturalKey");
            this.__typename = __typename;
            this.hotelOfferNaturalKey = hotelOfferNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HotelOfferNaturalKey getHotelOfferNaturalKey() {
            return this.hotelOfferNaturalKey;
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
            if (!(other instanceof PropertyNaturalKey)) {
                return false;
            }
            PropertyNaturalKey propertyNaturalKey = (PropertyNaturalKey) other;
            return Intrinsics.m123810e(this.__typename, propertyNaturalKey.__typename) && Intrinsics.m123810e(this.hotelOfferNaturalKey, propertyNaturalKey.hotelOfferNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.hotelOfferNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyNaturalKey(__typename=" + this.__typename + ", hotelOfferNaturalKey=" + this.hotelOfferNaturalKey + ")";
        }
    }

    /* compiled from: Offer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ca$v;", "", "", "__typename", "Lzj/m3;", "money", "<init>", "(Ljava/lang/String;Lzj/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/m3;", "()Lzj/m3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ca$v, reason: from toString */
    public static final /* data */ class TotalFees {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Money money;

        public TotalFees(@NotNull String __typename, @NotNull Money money) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(money, "money");
            this.__typename = __typename;
            this.money = money;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Money getMoney() {
            return this.money;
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
            if (!(other instanceof TotalFees)) {
                return false;
            }
            TotalFees totalFees = (TotalFees) other;
            return Intrinsics.m123810e(this.__typename, totalFees.__typename) && Intrinsics.m123810e(this.money, totalFees.money);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.money.hashCode();
        }

        @NotNull
        public String toString() {
            return "TotalFees(__typename=" + this.__typename + ", money=" + this.money + ")";
        }
    }

    public Offer(Action action, Availability availability, CancellationPolicy cancellationPolicy, String str, Deposit deposit, @NotNull List<String> depositPolicies, List<String> list, DynamicRateRule dynamicRateRule, @NotNull List<Fee> fees, MandatoryFees mandatoryFees, boolean z14, OfferBookButton offerBookButton, v13 v13Var, PriceBreakDownSummary priceBreakDownSummary, PricePresentation pricePresentation, PricePresentationDialog pricePresentationDialog, String str2, Price price, PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied, PricingScheme pricingScheme, @NotNull List<PropertyNaturalKey> propertyNaturalKeys, String str3, Boolean bool, el3 el3Var, String str4, LodgingPrepareCheckout lodgingPrepareCheckout) {
        Intrinsics.checkNotNullParameter(depositPolicies, "depositPolicies");
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(propertyNaturalKeys, "propertyNaturalKeys");
        this.action = action;
        this.availability = availability;
        this.cancellationPolicy = cancellationPolicy;
        this.dealMarker = str;
        this.deposit = deposit;
        this.depositPolicies = depositPolicies;
        this.etpModalPolicies = list;
        this.dynamicRateRule = dynamicRateRule;
        this.fees = fees;
        this.mandatoryFees = mandatoryFees;
        this.noCreditCard = z14;
        this.offerBookButton = offerBookButton;
        this.paymentModel = v13Var;
        this.priceBreakDownSummary = priceBreakDownSummary;
        this.pricePresentation = pricePresentation;
        this.pricePresentationDialog = pricePresentationDialog;
        this.pointsApplied = str2;
        this.price = price;
        this.priceAfterLoyaltyPointsApplied = priceAfterLoyaltyPointsApplied;
        this.pricingScheme = pricingScheme;
        this.propertyNaturalKeys = propertyNaturalKeys;
        this.roomTypeId = str3;
        this.showTotalPrice = bool;
        this.sourceType = el3Var;
        this.totalPriceMessage = str4;
        this.lodgingPrepareCheckout = lodgingPrepareCheckout;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final Availability getAvailability() {
        return this.availability;
    }

    /* renamed from: c, reason: from getter */
    public final CancellationPolicy getCancellationPolicy() {
        return this.cancellationPolicy;
    }

    /* renamed from: d, reason: from getter */
    public final String getDealMarker() {
        return this.dealMarker;
    }

    /* renamed from: e, reason: from getter */
    public final Deposit getDeposit() {
        return this.deposit;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) other;
        return Intrinsics.m123810e(this.action, offer.action) && Intrinsics.m123810e(this.availability, offer.availability) && Intrinsics.m123810e(this.cancellationPolicy, offer.cancellationPolicy) && Intrinsics.m123810e(this.dealMarker, offer.dealMarker) && Intrinsics.m123810e(this.deposit, offer.deposit) && Intrinsics.m123810e(this.depositPolicies, offer.depositPolicies) && Intrinsics.m123810e(this.etpModalPolicies, offer.etpModalPolicies) && Intrinsics.m123810e(this.dynamicRateRule, offer.dynamicRateRule) && Intrinsics.m123810e(this.fees, offer.fees) && Intrinsics.m123810e(this.mandatoryFees, offer.mandatoryFees) && this.noCreditCard == offer.noCreditCard && Intrinsics.m123810e(this.offerBookButton, offer.offerBookButton) && this.paymentModel == offer.paymentModel && Intrinsics.m123810e(this.priceBreakDownSummary, offer.priceBreakDownSummary) && Intrinsics.m123810e(this.pricePresentation, offer.pricePresentation) && Intrinsics.m123810e(this.pricePresentationDialog, offer.pricePresentationDialog) && Intrinsics.m123810e(this.pointsApplied, offer.pointsApplied) && Intrinsics.m123810e(this.price, offer.price) && Intrinsics.m123810e(this.priceAfterLoyaltyPointsApplied, offer.priceAfterLoyaltyPointsApplied) && Intrinsics.m123810e(this.pricingScheme, offer.pricingScheme) && Intrinsics.m123810e(this.propertyNaturalKeys, offer.propertyNaturalKeys) && Intrinsics.m123810e(this.roomTypeId, offer.roomTypeId) && Intrinsics.m123810e(this.showTotalPrice, offer.showTotalPrice) && this.sourceType == offer.sourceType && Intrinsics.m123810e(this.totalPriceMessage, offer.totalPriceMessage) && Intrinsics.m123810e(this.lodgingPrepareCheckout, offer.lodgingPrepareCheckout);
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m219420f() {
        return this.depositPolicies;
    }

    /* renamed from: g, reason: from getter */
    public final DynamicRateRule getDynamicRateRule() {
        return this.dynamicRateRule;
    }

    /* renamed from: h */
    public final List<String> m219422h() {
        return this.etpModalPolicies;
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        Availability availability = this.availability;
        int iHashCode2 = (iHashCode + (availability == null ? 0 : availability.hashCode())) * 31;
        CancellationPolicy cancellationPolicy = this.cancellationPolicy;
        int iHashCode3 = (iHashCode2 + (cancellationPolicy == null ? 0 : cancellationPolicy.hashCode())) * 31;
        String str = this.dealMarker;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Deposit deposit = this.deposit;
        int iHashCode5 = (((iHashCode4 + (deposit == null ? 0 : deposit.hashCode())) * 31) + this.depositPolicies.hashCode()) * 31;
        List<String> list = this.etpModalPolicies;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        DynamicRateRule dynamicRateRule = this.dynamicRateRule;
        int iHashCode7 = (((iHashCode6 + (dynamicRateRule == null ? 0 : dynamicRateRule.hashCode())) * 31) + this.fees.hashCode()) * 31;
        MandatoryFees mandatoryFees = this.mandatoryFees;
        int iHashCode8 = (((iHashCode7 + (mandatoryFees == null ? 0 : mandatoryFees.hashCode())) * 31) + Boolean.hashCode(this.noCreditCard)) * 31;
        OfferBookButton offerBookButton = this.offerBookButton;
        int iHashCode9 = (iHashCode8 + (offerBookButton == null ? 0 : offerBookButton.hashCode())) * 31;
        v13 v13Var = this.paymentModel;
        int iHashCode10 = (iHashCode9 + (v13Var == null ? 0 : v13Var.hashCode())) * 31;
        PriceBreakDownSummary priceBreakDownSummary = this.priceBreakDownSummary;
        int iHashCode11 = (iHashCode10 + (priceBreakDownSummary == null ? 0 : priceBreakDownSummary.hashCode())) * 31;
        PricePresentation pricePresentation = this.pricePresentation;
        int iHashCode12 = (iHashCode11 + (pricePresentation == null ? 0 : pricePresentation.hashCode())) * 31;
        PricePresentationDialog pricePresentationDialog = this.pricePresentationDialog;
        int iHashCode13 = (iHashCode12 + (pricePresentationDialog == null ? 0 : pricePresentationDialog.hashCode())) * 31;
        String str2 = this.pointsApplied;
        int iHashCode14 = (iHashCode13 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Price price = this.price;
        int iHashCode15 = (iHashCode14 + (price == null ? 0 : price.hashCode())) * 31;
        PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied = this.priceAfterLoyaltyPointsApplied;
        int iHashCode16 = (iHashCode15 + (priceAfterLoyaltyPointsApplied == null ? 0 : priceAfterLoyaltyPointsApplied.hashCode())) * 31;
        PricingScheme pricingScheme = this.pricingScheme;
        int iHashCode17 = (((iHashCode16 + (pricingScheme == null ? 0 : pricingScheme.hashCode())) * 31) + this.propertyNaturalKeys.hashCode()) * 31;
        String str3 = this.roomTypeId;
        int iHashCode18 = (iHashCode17 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.showTotalPrice;
        int iHashCode19 = (iHashCode18 + (bool == null ? 0 : bool.hashCode())) * 31;
        el3 el3Var = this.sourceType;
        int iHashCode20 = (iHashCode19 + (el3Var == null ? 0 : el3Var.hashCode())) * 31;
        String str4 = this.totalPriceMessage;
        int iHashCode21 = (iHashCode20 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LodgingPrepareCheckout lodgingPrepareCheckout = this.lodgingPrepareCheckout;
        return iHashCode21 + (lodgingPrepareCheckout != null ? lodgingPrepareCheckout.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final List<Fee> m219423i() {
        return this.fees;
    }

    /* renamed from: j, reason: from getter */
    public final LodgingPrepareCheckout getLodgingPrepareCheckout() {
        return this.lodgingPrepareCheckout;
    }

    /* renamed from: k, reason: from getter */
    public final MandatoryFees getMandatoryFees() {
        return this.mandatoryFees;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getNoCreditCard() {
        return this.noCreditCard;
    }

    /* renamed from: m, reason: from getter */
    public final OfferBookButton getOfferBookButton() {
        return this.offerBookButton;
    }

    /* renamed from: n, reason: from getter */
    public final v13 getPaymentModel() {
        return this.paymentModel;
    }

    /* renamed from: o, reason: from getter */
    public final String getPointsApplied() {
        return this.pointsApplied;
    }

    /* renamed from: p, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* renamed from: q, reason: from getter */
    public final PriceAfterLoyaltyPointsApplied getPriceAfterLoyaltyPointsApplied() {
        return this.priceAfterLoyaltyPointsApplied;
    }

    /* renamed from: r, reason: from getter */
    public final PriceBreakDownSummary getPriceBreakDownSummary() {
        return this.priceBreakDownSummary;
    }

    /* renamed from: s, reason: from getter */
    public final PricePresentation getPricePresentation() {
        return this.pricePresentation;
    }

    /* renamed from: t, reason: from getter */
    public final PricePresentationDialog getPricePresentationDialog() {
        return this.pricePresentationDialog;
    }

    @NotNull
    public String toString() {
        return "Offer(action=" + this.action + ", availability=" + this.availability + ", cancellationPolicy=" + this.cancellationPolicy + ", dealMarker=" + this.dealMarker + ", deposit=" + this.deposit + ", depositPolicies=" + this.depositPolicies + ", etpModalPolicies=" + this.etpModalPolicies + ", dynamicRateRule=" + this.dynamicRateRule + ", fees=" + this.fees + ", mandatoryFees=" + this.mandatoryFees + ", noCreditCard=" + this.noCreditCard + ", offerBookButton=" + this.offerBookButton + ", paymentModel=" + this.paymentModel + ", priceBreakDownSummary=" + this.priceBreakDownSummary + ", pricePresentation=" + this.pricePresentation + ", pricePresentationDialog=" + this.pricePresentationDialog + ", pointsApplied=" + this.pointsApplied + ", price=" + this.price + ", priceAfterLoyaltyPointsApplied=" + this.priceAfterLoyaltyPointsApplied + ", pricingScheme=" + this.pricingScheme + ", propertyNaturalKeys=" + this.propertyNaturalKeys + ", roomTypeId=" + this.roomTypeId + ", showTotalPrice=" + this.showTotalPrice + ", sourceType=" + this.sourceType + ", totalPriceMessage=" + this.totalPriceMessage + ", lodgingPrepareCheckout=" + this.lodgingPrepareCheckout + ")";
    }

    /* renamed from: u, reason: from getter */
    public final PricingScheme getPricingScheme() {
        return this.pricingScheme;
    }

    @NotNull
    /* renamed from: v */
    public final List<PropertyNaturalKey> m219436v() {
        return this.propertyNaturalKeys;
    }

    /* renamed from: w, reason: from getter */
    public final String getRoomTypeId() {
        return this.roomTypeId;
    }

    /* renamed from: x, reason: from getter */
    public final Boolean getShowTotalPrice() {
        return this.showTotalPrice;
    }

    /* renamed from: y, reason: from getter */
    public final el3 getSourceType() {
        return this.sourceType;
    }

    /* renamed from: z, reason: from getter */
    public final String getTotalPriceMessage() {
        return this.totalPriceMessage;
    }
}
