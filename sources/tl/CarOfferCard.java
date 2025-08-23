package tl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.r04;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarOfferCard.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001:\u00110.35I=>BO@1;7C/9,B£\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0006¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b5\u0010<R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t8\u0006¢\u0006\f\n\u0004\bB\u0010:\u001a\u0004\b=\u0010<R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b>\u0010ER\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b@\u0010F\u001a\u0004\bB\u0010GR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b7\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bI\u0010K\u001a\u0004\bC\u0010LR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b.\u0010M\u001a\u0004\b/\u0010NR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\b,\u0010QR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bR\u0010-\u001a\u0004\b9\u0010#R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bS\u0010-\u001a\u0004\b1\u0010#¨\u0006T"}, m122960d2 = {"Ltl/c3;", "Lma/m0;", "", "__typename", "accessibilityString", "Ltl/c3$a;", "action", "Ltl/c3$p;", "vehicle", "", "Ltl/c3$b;", "actionableConfidenceMessages", "Ltl/c3$g;", "offerBadges", "Ltl/c3$o;", "tripsSaveItemWrapper", "Ltl/c3$i;", "priceBadges", "Ltl/c3$j;", "priceSummary", "Ltl/c3$k;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "Ltl/c3$q;", OTUXParamsKeys.OT_UX_VENDOR, "Ltl/c3$m;", "tripLocations", "Ltl/c3$f;", "infositeURL", "Ltl/c3$c;", "detailsContext", "offerHeading", "multiItemPriceToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ltl/c3$a;Ltl/c3$p;Ljava/util/List;Ljava/util/List;Ltl/c3$o;Ljava/util/List;Ltl/c3$j;Ltl/c3$k;Ltl/c3$q;Ltl/c3$m;Ltl/c3$f;Ltl/c3$c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "p", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Ltl/c3$a;", "b", "()Ltl/c3$a;", "g", "Ltl/c3$p;", "n", "()Ltl/c3$p;", "h", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "i", "j", "Ltl/c3$o;", "m", "()Ltl/c3$o;", "k", "l", "Ltl/c3$j;", "()Ltl/c3$j;", "Ltl/c3$k;", "()Ltl/c3$k;", "Ltl/c3$q;", "o", "()Ltl/c3$q;", "Ltl/c3$m;", "()Ltl/c3$m;", "Ltl/c3$f;", "()Ltl/c3$f;", "q", "Ltl/c3$c;", "()Ltl/c3$c;", "r", "s", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.c3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CarOfferCard implements InterfaceC46486m0 {

    /* renamed from: t */
    public static final int f294343t = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibilityString;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Vehicle vehicle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ActionableConfidenceMessage> actionableConfidenceMessages;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<OfferBadge> offerBadges;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TripsSaveItemWrapper tripsSaveItemWrapper;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PriceBadge> priceBadges;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceSummary priceSummary;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Review review;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final Vendor vendor;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripLocations tripLocations;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final InfositeURL infositeURL;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final DetailsContext detailsContext;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final String offerHeading;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final String multiItemPriceToken;

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$a;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public Action(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.carAction, action.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$b;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$b, reason: from toString */
    public static final /* data */ class ActionableConfidenceMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public ActionableConfidenceMessage(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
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
            if (!(other instanceof ActionableConfidenceMessage)) {
                return false;
            }
            ActionableConfidenceMessage actionableConfidenceMessage = (ActionableConfidenceMessage) other;
            return Intrinsics.m123810e(this.__typename, actionableConfidenceMessage.__typename) && Intrinsics.m123810e(this.carPhrase, actionableConfidenceMessage.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionableConfidenceMessage(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ltl/c3$c;", "", "", CarConstants.CAR_OFFER_TOKEN, "principalToken", "continuationContextualId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$c, reason: from toString */
    public static final /* data */ class DetailsContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String carOfferToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String principalToken;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String continuationContextualId;

        public DetailsContext(@NotNull String carOfferToken, String str, String str2) {
            Intrinsics.checkNotNullParameter(carOfferToken, "carOfferToken");
            this.carOfferToken = carOfferToken;
            this.principalToken = str;
            this.continuationContextualId = str2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCarOfferToken() {
            return this.carOfferToken;
        }

        /* renamed from: b, reason: from getter */
        public final String getContinuationContextualId() {
            return this.continuationContextualId;
        }

        /* renamed from: c, reason: from getter */
        public final String getPrincipalToken() {
            return this.principalToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailsContext)) {
                return false;
            }
            DetailsContext detailsContext = (DetailsContext) other;
            return Intrinsics.m123810e(this.carOfferToken, detailsContext.carOfferToken) && Intrinsics.m123810e(this.principalToken, detailsContext.principalToken) && Intrinsics.m123810e(this.continuationContextualId, detailsContext.continuationContextualId);
        }

        public int hashCode() {
            int iHashCode = this.carOfferToken.hashCode() * 31;
            String str = this.principalToken;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.continuationContextualId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DetailsContext(carOfferToken=" + this.carOfferToken + ", principalToken=" + this.principalToken + ", continuationContextualId=" + this.continuationContextualId + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$d;", "", "", "__typename", "Ltl/v3;", "carOfferVendorLocationInfo", "<init>", "(Ljava/lang/String;Ltl/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/v3;", "()Ltl/v3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$d, reason: from toString */
    public static final /* data */ class DropOffLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferVendorLocationInfo carOfferVendorLocationInfo;

        public DropOffLocation(@NotNull String __typename, @NotNull CarOfferVendorLocationInfo carOfferVendorLocationInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferVendorLocationInfo, "carOfferVendorLocationInfo");
            this.__typename = __typename;
            this.carOfferVendorLocationInfo = carOfferVendorLocationInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferVendorLocationInfo getCarOfferVendorLocationInfo() {
            return this.carOfferVendorLocationInfo;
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
            if (!(other instanceof DropOffLocation)) {
                return false;
            }
            DropOffLocation dropOffLocation = (DropOffLocation) other;
            return Intrinsics.m123810e(this.__typename, dropOffLocation.__typename) && Intrinsics.m123810e(this.carOfferVendorLocationInfo, dropOffLocation.carOfferVendorLocationInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferVendorLocationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "DropOffLocation(__typename=" + this.__typename + ", carOfferVendorLocationInfo=" + this.carOfferVendorLocationInfo + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$e;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$e, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ltl/c3$f;", "", "", "relativePath", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$f, reason: from toString */
    public static final /* data */ class InfositeURL {

        /* renamed from: c */
        public static final int f294371c = 0;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativePath;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public InfositeURL(@NotNull String relativePath, @NotNull String value) {
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            Intrinsics.checkNotNullParameter(value, "value");
            this.relativePath = relativePath;
            this.value = value;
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
            if (!(other instanceof InfositeURL)) {
                return false;
            }
            InfositeURL infositeURL = (InfositeURL) other;
            return Intrinsics.m123810e(this.relativePath, infositeURL.relativePath) && Intrinsics.m123810e(this.value, infositeURL.value);
        }

        public int hashCode() {
            return (this.relativePath.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "InfositeURL(relativePath=" + this.relativePath + ", value=" + this.value + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$g;", "", "", "__typename", "Ltl/x2;", "carOfferBadge", "<init>", "(Ljava/lang/String;Ltl/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/x2;", "()Ltl/x2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$g, reason: from toString */
    public static final /* data */ class OfferBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferBadge carOfferBadge;

        public OfferBadge(@NotNull String __typename, @NotNull CarOfferBadge carOfferBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferBadge, "carOfferBadge");
            this.__typename = __typename;
            this.carOfferBadge = carOfferBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferBadge getCarOfferBadge() {
            return this.carOfferBadge;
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
            if (!(other instanceof OfferBadge)) {
                return false;
            }
            OfferBadge offerBadge = (OfferBadge) other;
            return Intrinsics.m123810e(this.__typename, offerBadge.__typename) && Intrinsics.m123810e(this.carOfferBadge, offerBadge.carOfferBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferBadge(__typename=" + this.__typename + ", carOfferBadge=" + this.carOfferBadge + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$h;", "", "", "__typename", "Ltl/v3;", "carOfferVendorLocationInfo", "<init>", "(Ljava/lang/String;Ltl/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/v3;", "()Ltl/v3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$h, reason: from toString */
    public static final /* data */ class PickUpLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferVendorLocationInfo carOfferVendorLocationInfo;

        public PickUpLocation(@NotNull String __typename, @NotNull CarOfferVendorLocationInfo carOfferVendorLocationInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferVendorLocationInfo, "carOfferVendorLocationInfo");
            this.__typename = __typename;
            this.carOfferVendorLocationInfo = carOfferVendorLocationInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferVendorLocationInfo getCarOfferVendorLocationInfo() {
            return this.carOfferVendorLocationInfo;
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
            if (!(other instanceof PickUpLocation)) {
                return false;
            }
            PickUpLocation pickUpLocation = (PickUpLocation) other;
            return Intrinsics.m123810e(this.__typename, pickUpLocation.__typename) && Intrinsics.m123810e(this.carOfferVendorLocationInfo, pickUpLocation.carOfferVendorLocationInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferVendorLocationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickUpLocation(__typename=" + this.__typename + ", carOfferVendorLocationInfo=" + this.carOfferVendorLocationInfo + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$i;", "", "", "__typename", "Ltl/x2;", "carOfferBadge", "<init>", "(Ljava/lang/String;Ltl/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/x2;", "()Ltl/x2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$i, reason: from toString */
    public static final /* data */ class PriceBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferBadge carOfferBadge;

        public PriceBadge(@NotNull String __typename, @NotNull CarOfferBadge carOfferBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferBadge, "carOfferBadge");
            this.__typename = __typename;
            this.carOfferBadge = carOfferBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferBadge getCarOfferBadge() {
            return this.carOfferBadge;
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
            if (!(other instanceof PriceBadge)) {
                return false;
            }
            PriceBadge priceBadge = (PriceBadge) other;
            return Intrinsics.m123810e(this.__typename, priceBadge.__typename) && Intrinsics.m123810e(this.carOfferBadge, priceBadge.carOfferBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceBadge(__typename=" + this.__typename + ", carOfferBadge=" + this.carOfferBadge + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$j;", "", "", "__typename", "Ltl/c9;", "offerPriceSummary", "<init>", "(Ljava/lang/String;Ltl/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/c9;", "()Ltl/c9;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$j, reason: from toString */
    public static final /* data */ class PriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OfferPriceSummary offerPriceSummary;

        public PriceSummary(@NotNull String __typename, @NotNull OfferPriceSummary offerPriceSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerPriceSummary, "offerPriceSummary");
            this.__typename = __typename;
            this.offerPriceSummary = offerPriceSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OfferPriceSummary getOfferPriceSummary() {
            return this.offerPriceSummary;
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
            if (!(other instanceof PriceSummary)) {
                return false;
            }
            PriceSummary priceSummary = (PriceSummary) other;
            return Intrinsics.m123810e(this.__typename, priceSummary.__typename) && Intrinsics.m123810e(this.offerPriceSummary, priceSummary.offerPriceSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerPriceSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceSummary(__typename=" + this.__typename + ", offerPriceSummary=" + this.offerPriceSummary + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ltl/c3$k;", "", "", "rating", "superlative", "totalCount", "Ltl/c3$l;", "richRatingText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltl/c3$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ltl/c3$l;", "()Ltl/c3$l;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$k, reason: from toString */
    public static final /* data */ class Review {

        /* renamed from: e */
        public static final int f294382e = 0;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String rating;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String superlative;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String totalCount;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final RichRatingText richRatingText;

        public Review(@NotNull String rating, @NotNull String superlative, String str, RichRatingText richRatingText) {
            Intrinsics.checkNotNullParameter(rating, "rating");
            Intrinsics.checkNotNullParameter(superlative, "superlative");
            this.rating = rating;
            this.superlative = superlative;
            this.totalCount = str;
            this.richRatingText = richRatingText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getRating() {
            return this.rating;
        }

        /* renamed from: b, reason: from getter */
        public final RichRatingText getRichRatingText() {
            return this.richRatingText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSuperlative() {
            return this.superlative;
        }

        /* renamed from: d, reason: from getter */
        public final String getTotalCount() {
            return this.totalCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return Intrinsics.m123810e(this.rating, review.rating) && Intrinsics.m123810e(this.superlative, review.superlative) && Intrinsics.m123810e(this.totalCount, review.totalCount) && Intrinsics.m123810e(this.richRatingText, review.richRatingText);
        }

        public int hashCode() {
            int iHashCode = ((this.rating.hashCode() * 31) + this.superlative.hashCode()) * 31;
            String str = this.totalCount;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            RichRatingText richRatingText = this.richRatingText;
            return iHashCode2 + (richRatingText != null ? richRatingText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Review(rating=" + this.rating + ", superlative=" + this.superlative + ", totalCount=" + this.totalCount + ", richRatingText=" + this.richRatingText + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$l;", "", "", "__typename", "Ltl/b8;", "carsRichText", "<init>", "(Ljava/lang/String;Ltl/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/b8;", "()Ltl/b8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$l, reason: from toString */
    public static final /* data */ class RichRatingText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarsRichText carsRichText;

        public RichRatingText(@NotNull String __typename, @NotNull CarsRichText carsRichText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carsRichText, "carsRichText");
            this.__typename = __typename;
            this.carsRichText = carsRichText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarsRichText getCarsRichText() {
            return this.carsRichText;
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
            if (!(other instanceof RichRatingText)) {
                return false;
            }
            RichRatingText richRatingText = (RichRatingText) other;
            return Intrinsics.m123810e(this.__typename, richRatingText.__typename) && Intrinsics.m123810e(this.carsRichText, richRatingText.carsRichText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carsRichText.hashCode();
        }

        @NotNull
        public String toString() {
            return "RichRatingText(__typename=" + this.__typename + ", carsRichText=" + this.carsRichText + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ltl/c3$m;", "", "Ltl/c3$h;", "pickUpLocation", "Ltl/c3$d;", "dropOffLocation", "<init>", "(Ltl/c3$h;Ltl/c3$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/c3$h;", "b", "()Ltl/c3$h;", "Ltl/c3$d;", "()Ltl/c3$d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$m, reason: from toString */
    public static final /* data */ class TripLocations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PickUpLocation pickUpLocation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DropOffLocation dropOffLocation;

        public TripLocations(@NotNull PickUpLocation pickUpLocation, DropOffLocation dropOffLocation) {
            Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
            this.pickUpLocation = pickUpLocation;
            this.dropOffLocation = dropOffLocation;
        }

        /* renamed from: a, reason: from getter */
        public final DropOffLocation getDropOffLocation() {
            return this.dropOffLocation;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PickUpLocation getPickUpLocation() {
            return this.pickUpLocation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripLocations)) {
                return false;
            }
            TripLocations tripLocations = (TripLocations) other;
            return Intrinsics.m123810e(this.pickUpLocation, tripLocations.pickUpLocation) && Intrinsics.m123810e(this.dropOffLocation, tripLocations.dropOffLocation);
        }

        public int hashCode() {
            int iHashCode = this.pickUpLocation.hashCode() * 31;
            DropOffLocation dropOffLocation = this.dropOffLocation;
            return iHashCode + (dropOffLocation == null ? 0 : dropOffLocation.hashCode());
        }

        @NotNull
        public String toString() {
            return "TripLocations(pickUpLocation=" + this.pickUpLocation + ", dropOffLocation=" + this.dropOffLocation + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$n;", "", "", "__typename", "Ls30/zj;", "tripsSaveItem", "<init>", "(Ljava/lang/String;Ls30/zj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/zj;", "()Ls30/zj;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$n, reason: from toString */
    public static final /* data */ class TripsSaveItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final s30.TripsSaveItem tripsSaveItem;

        public TripsSaveItem(@NotNull String __typename, @NotNull s30.TripsSaveItem tripsSaveItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
            this.__typename = __typename;
            this.tripsSaveItem = tripsSaveItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final s30.TripsSaveItem getTripsSaveItem() {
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
            if (!(other instanceof TripsSaveItem)) {
                return false;
            }
            TripsSaveItem tripsSaveItem = (TripsSaveItem) other;
            return Intrinsics.m123810e(this.__typename, tripsSaveItem.__typename) && Intrinsics.m123810e(this.tripsSaveItem, tripsSaveItem.tripsSaveItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsSaveItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsSaveItem(__typename=" + this.__typename + ", tripsSaveItem=" + this.tripsSaveItem + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ltl/c3$o;", "", "Ltl/c3$n;", "tripsSaveItem", "Lmd0/r04;", "variant", "<init>", "(Ltl/c3$n;Lmd0/r04;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/c3$n;", "()Ltl/c3$n;", "b", "Lmd0/r04;", "()Lmd0/r04;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$o, reason: from toString */
    public static final /* data */ class TripsSaveItemWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsSaveItem tripsSaveItem;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final r04 variant;

        public TripsSaveItemWrapper(@NotNull TripsSaveItem tripsSaveItem, r04 r04Var) {
            Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
            this.tripsSaveItem = tripsSaveItem;
            this.variant = r04Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsSaveItem getTripsSaveItem() {
            return this.tripsSaveItem;
        }

        /* renamed from: b, reason: from getter */
        public final r04 getVariant() {
            return this.variant;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsSaveItemWrapper)) {
                return false;
            }
            TripsSaveItemWrapper tripsSaveItemWrapper = (TripsSaveItemWrapper) other;
            return Intrinsics.m123810e(this.tripsSaveItem, tripsSaveItemWrapper.tripsSaveItem) && this.variant == tripsSaveItemWrapper.variant;
        }

        public int hashCode() {
            int iHashCode = this.tripsSaveItem.hashCode() * 31;
            r04 r04Var = this.variant;
            return iHashCode + (r04Var == null ? 0 : r04Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "TripsSaveItemWrapper(tripsSaveItem=" + this.tripsSaveItem + ", variant=" + this.variant + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c3$p;", "", "", "__typename", "Ltl/ma;", "vehicleDetails", "<init>", "(Ljava/lang/String;Ltl/ma;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/ma;", "()Ltl/ma;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$p, reason: from toString */
    public static final /* data */ class Vehicle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VehicleDetails vehicleDetails;

        public Vehicle(@NotNull String __typename, @NotNull VehicleDetails vehicleDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vehicleDetails, "vehicleDetails");
            this.__typename = __typename;
            this.vehicleDetails = vehicleDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VehicleDetails getVehicleDetails() {
            return this.vehicleDetails;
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
            if (!(other instanceof Vehicle)) {
                return false;
            }
            Vehicle vehicle = (Vehicle) other;
            return Intrinsics.m123810e(this.__typename, vehicle.__typename) && Intrinsics.m123810e(this.vehicleDetails, vehicle.vehicleDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vehicleDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "Vehicle(__typename=" + this.__typename + ", vehicleDetails=" + this.vehicleDetails + ")";
        }
    }

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ltl/c3$q;", "", "Ltl/c3$e;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ltl/c3$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/c3$e;", "()Ltl/c3$e;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c3$q, reason: from toString */
    public static final /* data */ class Vendor {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Image image;

        public Vendor(Image image) {
            this.image = image;
        }

        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Vendor) && Intrinsics.m123810e(this.image, ((Vendor) other).image);
        }

        public int hashCode() {
            Image image = this.image;
            if (image == null) {
                return 0;
            }
            return image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Vendor(image=" + this.image + ")";
        }
    }

    public CarOfferCard(@NotNull String __typename, String str, @NotNull Action action, @NotNull Vehicle vehicle, @NotNull List<ActionableConfidenceMessage> actionableConfidenceMessages, @NotNull List<OfferBadge> offerBadges, TripsSaveItemWrapper tripsSaveItemWrapper, @NotNull List<PriceBadge> priceBadges, @NotNull PriceSummary priceSummary, Review review, @NotNull Vendor vendor, @NotNull TripLocations tripLocations, @NotNull InfositeURL infositeURL, @NotNull DetailsContext detailsContext, String str2, String str3) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(actionableConfidenceMessages, "actionableConfidenceMessages");
        Intrinsics.checkNotNullParameter(offerBadges, "offerBadges");
        Intrinsics.checkNotNullParameter(priceBadges, "priceBadges");
        Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(tripLocations, "tripLocations");
        Intrinsics.checkNotNullParameter(infositeURL, "infositeURL");
        Intrinsics.checkNotNullParameter(detailsContext, "detailsContext");
        this.__typename = __typename;
        this.accessibilityString = str;
        this.action = action;
        this.vehicle = vehicle;
        this.actionableConfidenceMessages = actionableConfidenceMessages;
        this.offerBadges = offerBadges;
        this.tripsSaveItemWrapper = tripsSaveItemWrapper;
        this.priceBadges = priceBadges;
        this.priceSummary = priceSummary;
        this.review = review;
        this.vendor = vendor;
        this.tripLocations = tripLocations;
        this.infositeURL = infositeURL;
        this.detailsContext = detailsContext;
        this.offerHeading = str2;
        this.multiItemPriceToken = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityString() {
        return this.accessibilityString;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: c */
    public final List<ActionableConfidenceMessage> m229646c() {
        return this.actionableConfidenceMessages;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DetailsContext getDetailsContext() {
        return this.detailsContext;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final InfositeURL getInfositeURL() {
        return this.infositeURL;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarOfferCard)) {
            return false;
        }
        CarOfferCard carOfferCard = (CarOfferCard) other;
        return Intrinsics.m123810e(this.__typename, carOfferCard.__typename) && Intrinsics.m123810e(this.accessibilityString, carOfferCard.accessibilityString) && Intrinsics.m123810e(this.action, carOfferCard.action) && Intrinsics.m123810e(this.vehicle, carOfferCard.vehicle) && Intrinsics.m123810e(this.actionableConfidenceMessages, carOfferCard.actionableConfidenceMessages) && Intrinsics.m123810e(this.offerBadges, carOfferCard.offerBadges) && Intrinsics.m123810e(this.tripsSaveItemWrapper, carOfferCard.tripsSaveItemWrapper) && Intrinsics.m123810e(this.priceBadges, carOfferCard.priceBadges) && Intrinsics.m123810e(this.priceSummary, carOfferCard.priceSummary) && Intrinsics.m123810e(this.review, carOfferCard.review) && Intrinsics.m123810e(this.vendor, carOfferCard.vendor) && Intrinsics.m123810e(this.tripLocations, carOfferCard.tripLocations) && Intrinsics.m123810e(this.infositeURL, carOfferCard.infositeURL) && Intrinsics.m123810e(this.detailsContext, carOfferCard.detailsContext) && Intrinsics.m123810e(this.offerHeading, carOfferCard.offerHeading) && Intrinsics.m123810e(this.multiItemPriceToken, carOfferCard.multiItemPriceToken);
    }

    /* renamed from: f, reason: from getter */
    public final String getMultiItemPriceToken() {
        return this.multiItemPriceToken;
    }

    @NotNull
    /* renamed from: g */
    public final List<OfferBadge> m229650g() {
        return this.offerBadges;
    }

    /* renamed from: h, reason: from getter */
    public final String getOfferHeading() {
        return this.offerHeading;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.accessibilityString;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.action.hashCode()) * 31) + this.vehicle.hashCode()) * 31) + this.actionableConfidenceMessages.hashCode()) * 31) + this.offerBadges.hashCode()) * 31;
        TripsSaveItemWrapper tripsSaveItemWrapper = this.tripsSaveItemWrapper;
        int iHashCode3 = (((((iHashCode2 + (tripsSaveItemWrapper == null ? 0 : tripsSaveItemWrapper.hashCode())) * 31) + this.priceBadges.hashCode()) * 31) + this.priceSummary.hashCode()) * 31;
        Review review = this.review;
        int iHashCode4 = (((((((((iHashCode3 + (review == null ? 0 : review.hashCode())) * 31) + this.vendor.hashCode()) * 31) + this.tripLocations.hashCode()) * 31) + this.infositeURL.hashCode()) * 31) + this.detailsContext.hashCode()) * 31;
        String str2 = this.offerHeading;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.multiItemPriceToken;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final List<PriceBadge> m229652i() {
        return this.priceBadges;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    /* renamed from: k, reason: from getter */
    public final Review getReview() {
        return this.review;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final TripLocations getTripLocations() {
        return this.tripLocations;
    }

    /* renamed from: m, reason: from getter */
    public final TripsSaveItemWrapper getTripsSaveItemWrapper() {
        return this.tripsSaveItemWrapper;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final Vendor getVendor() {
        return this.vendor;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "CarOfferCard(__typename=" + this.__typename + ", accessibilityString=" + this.accessibilityString + ", action=" + this.action + ", vehicle=" + this.vehicle + ", actionableConfidenceMessages=" + this.actionableConfidenceMessages + ", offerBadges=" + this.offerBadges + ", tripsSaveItemWrapper=" + this.tripsSaveItemWrapper + ", priceBadges=" + this.priceBadges + ", priceSummary=" + this.priceSummary + ", review=" + this.review + ", vendor=" + this.vendor + ", tripLocations=" + this.tripLocations + ", infositeURL=" + this.infositeURL + ", detailsContext=" + this.detailsContext + ", offerHeading=" + this.offerHeading + ", multiItemPriceToken=" + this.multiItemPriceToken + ")";
    }
}
