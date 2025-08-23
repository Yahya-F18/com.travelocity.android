package p579rl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.PrimaryCarCriteriaInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p674vl.C78016c;
import p813zj.InsurtechPrimingCarListingCard;
import p813zj.ShoppingSortAndFilters;
import qa.InterfaceC62145g;
import sl.C69072f5;
import sl.C69126o4;
import tl.CarAnalytics;
import tl.CarDisclaimerDialog;
import tl.CarMap;
import tl.CarMessagingCard;
import tl.CarOfferCard;
import tl.CarPhrase;
import tl.CarSearchLocations;
import tl.CarShareFeedbackAction;
import z20.SponsoredContentPlacement;

/* compiled from: CarsSearchResultsQuery.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b,\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:!;<=>?@A52B7CDEFGH9IJ#0KLMNOPQ.RSTBC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"JR\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b%\u0010\u0012J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u00104\u001a\u0004\b5\u00106R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t8\u0006¢\u0006\f\n\u0004\b2\u00108\u001a\u0004\b7\u0010:¨\u0006U"}, m122960d2 = {"Lrl/g;", "Lma/y0;", "Lrl/g$q;", "Lmd0/u40;", "context", "Lmd0/wv2;", "primaryCarSearchCriteria", "Lmd0/ge3;", "shoppingCarSearchCriteria", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "", "includeSortAndFilterSignals", "<init>", "(Lmd0/u40;Lmd0/wv2;Lmd0/ge3;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Lmd0/wv2;Lmd0/ge3;Lma/w0;Lma/w0;)Lrl/g;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "b", "Lmd0/wv2;", "e", "()Lmd0/wv2;", "Lmd0/ge3;", PhoneLaunchActivity.TAG, "()Lmd0/ge3;", "d", "Lma/w0;", "g", "()Lma/w0;", "q", "k", "h", "l", "b0", "w", "n", "p", Defaults.ABLY_VERSION_PARAM, "y", "d0", "z", "g0", "r", "j", "t", "c0", "u", "i", "f0", "e0", "x", "m", "s", "a0", "o", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rl.g, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CarsSearchResultsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f263435g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryCarCriteriaInput primaryCarSearchCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSearchCriteriaInput shoppingCarSearchCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeSortAndFilterSignals;

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$a;", "", "", "__typename", "Lrl/g$b;", "analytics", "<init>", "(Ljava/lang/String;Lrl/g$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrl/g$b;", "()Lrl/g$b;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Analytics1 analytics;

        public Action(@NotNull String __typename, Analytics1 analytics1) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.analytics = analytics1;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics1 getAnalytics() {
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.analytics, action.analytics);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Analytics1 analytics1 = this.analytics;
            return iHashCode + (analytics1 == null ? 0 : analytics1.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$a0;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;Lke/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/w3;", "()Lke/w3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$a0, reason: from toString */
    public static final /* data */ class ResetButtonAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiPrimaryButton uiPrimaryButton;

        public ResetButtonAction(@NotNull String __typename, @NotNull UiPrimaryButton uiPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiPrimaryButton, "uiPrimaryButton");
            this.__typename = __typename;
            this.uiPrimaryButton = uiPrimaryButton;
        }

        @NotNull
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
            if (!(other instanceof ResetButtonAction)) {
                return false;
            }
            ResetButtonAction resetButtonAction = (ResetButtonAction) other;
            return Intrinsics.m123810e(this.__typename, resetButtonAction.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, resetButtonAction.uiPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResetButtonAction(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$b;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$b, reason: from toString */
    public static final /* data */ class Analytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public Analytics1(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            if (!(other instanceof Analytics1)) {
                return false;
            }
            Analytics1 analytics1 = (Analytics1) other;
            return Intrinsics.m123810e(this.__typename, analytics1.__typename) && Intrinsics.m123810e(this.carAnalytics, analytics1.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics1(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lrl/g$b0;", "", "", "isSaleBannerApplicableForGuestUser", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$b0, reason: from toString */
    public static final /* data */ class SaleBannerInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isSaleBannerApplicableForGuestUser;

        public SaleBannerInfo(boolean z14) {
            this.isSaleBannerApplicableForGuestUser = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsSaleBannerApplicableForGuestUser() {
            return this.isSaleBannerApplicableForGuestUser;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaleBannerInfo) && this.isSaleBannerApplicableForGuestUser == ((SaleBannerInfo) other).isSaleBannerApplicableForGuestUser;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSaleBannerApplicableForGuestUser);
        }

        @NotNull
        public String toString() {
            return "SaleBannerInfo(isSaleBannerApplicableForGuestUser=" + this.isSaleBannerApplicableForGuestUser + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$c;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$c, reason: from toString */
    public static final /* data */ class Analytics2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public Analytics2(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            if (!(other instanceof Analytics2)) {
                return false;
            }
            Analytics2 analytics2 = (Analytics2) other;
            return Intrinsics.m123810e(this.__typename, analytics2.__typename) && Intrinsics.m123810e(this.carAnalytics, analytics2.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics2(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Lrl/g$c0;", "", "", "size", "startingIndex", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$c0, reason: from toString */
    public static final /* data */ class SearchPagination {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int size;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int startingIndex;

        public SearchPagination(int i14, int i15) {
            this.size = i14;
            this.startingIndex = i15;
        }

        /* renamed from: a, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* renamed from: b, reason: from getter */
        public final int getStartingIndex() {
            return this.startingIndex;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchPagination)) {
                return false;
            }
            SearchPagination searchPagination = (SearchPagination) other;
            return this.size == searchPagination.size && this.startingIndex == searchPagination.startingIndex;
        }

        public int hashCode() {
            return (Integer.hashCode(this.size) * 31) + Integer.hashCode(this.startingIndex);
        }

        @NotNull
        public String toString() {
            return "SearchPagination(size=" + this.size + ", startingIndex=" + this.startingIndex + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$d, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$d0;", "", "", "__typename", "Ltl/j7;", "carShareFeedbackAction", "<init>", "(Ljava/lang/String;Ltl/j7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j7;", "()Ltl/j7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$d0, reason: from toString */
    public static final /* data */ class ShareFeedbackAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarShareFeedbackAction carShareFeedbackAction;

        public ShareFeedbackAction(@NotNull String __typename, @NotNull CarShareFeedbackAction carShareFeedbackAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carShareFeedbackAction, "carShareFeedbackAction");
            this.__typename = __typename;
            this.carShareFeedbackAction = carShareFeedbackAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarShareFeedbackAction getCarShareFeedbackAction() {
            return this.carShareFeedbackAction;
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
            if (!(other instanceof ShareFeedbackAction)) {
                return false;
            }
            ShareFeedbackAction shareFeedbackAction = (ShareFeedbackAction) other;
            return Intrinsics.m123810e(this.__typename, shareFeedbackAction.__typename) && Intrinsics.m123810e(this.carShareFeedbackAction, shareFeedbackAction.carShareFeedbackAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carShareFeedbackAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareFeedbackAction(__typename=" + this.__typename + ", carShareFeedbackAction=" + this.carShareFeedbackAction + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lrl/g$e;", "", "Lrl/g$p;", "crossIcon", "Lrl/g$d;", "analytics", "", "id", TextNodeElement.JSON_PROPERTY_TEXT, "value", "<init>", "(Lrl/g$p;Lrl/g$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/g$p;", "b", "()Lrl/g$p;", "Lrl/g$d;", "()Lrl/g$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "e", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$e, reason: from toString */
    public static final /* data */ class AppliedSortAndFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CrossIcon crossIcon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public AppliedSortAndFilter(@NotNull CrossIcon crossIcon, @NotNull Analytics analytics, @NotNull String id4, @NotNull String text, @NotNull String value) {
            Intrinsics.checkNotNullParameter(crossIcon, "crossIcon");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(value, "value");
            this.crossIcon = crossIcon;
            this.analytics = analytics;
            this.id = id4;
            this.text = text;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CrossIcon getCrossIcon() {
            return this.crossIcon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppliedSortAndFilter)) {
                return false;
            }
            AppliedSortAndFilter appliedSortAndFilter = (AppliedSortAndFilter) other;
            return Intrinsics.m123810e(this.crossIcon, appliedSortAndFilter.crossIcon) && Intrinsics.m123810e(this.analytics, appliedSortAndFilter.analytics) && Intrinsics.m123810e(this.id, appliedSortAndFilter.id) && Intrinsics.m123810e(this.text, appliedSortAndFilter.text) && Intrinsics.m123810e(this.value, appliedSortAndFilter.value);
        }

        public int hashCode() {
            return (((((((this.crossIcon.hashCode() * 31) + this.analytics.hashCode()) * 31) + this.id.hashCode()) * 31) + this.text.hashCode()) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "AppliedSortAndFilter(crossIcon=" + this.crossIcon + ", analytics=" + this.analytics + ", id=" + this.id + ", text=" + this.text + ", value=" + this.value + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$e0;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$e0, reason: from toString */
    public static final /* data */ class ShoppingContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext)) {
                return false;
            }
            ShoppingContext shoppingContext = (ShoppingContext) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lrl/g$f;", "", "", "Lrl/g$e;", "appliedSortAndFilters", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$f, reason: from toString */
    public static final /* data */ class CarAppliedSortAndFilters {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AppliedSortAndFilter> appliedSortAndFilters;

        public CarAppliedSortAndFilters(@NotNull List<AppliedSortAndFilter> appliedSortAndFilters) {
            Intrinsics.checkNotNullParameter(appliedSortAndFilters, "appliedSortAndFilters");
            this.appliedSortAndFilters = appliedSortAndFilters;
        }

        @NotNull
        /* renamed from: a */
        public final List<AppliedSortAndFilter> m205779a() {
            return this.appliedSortAndFilters;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CarAppliedSortAndFilters) && Intrinsics.m123810e(this.appliedSortAndFilters, ((CarAppliedSortAndFilters) other).appliedSortAndFilters);
        }

        public int hashCode() {
            return this.appliedSortAndFilters.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarAppliedSortAndFilters(appliedSortAndFilters=" + this.appliedSortAndFilters + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$f0;", "", "", "__typename", "Lzj/cb;", "shoppingSortAndFilters", "<init>", "(Ljava/lang/String;Lzj/cb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/cb;", "()Lzj/cb;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$f0, reason: from toString */
    public static final /* data */ class SortAndFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilters shoppingSortAndFilters;

        public SortAndFilter(@NotNull String __typename, @NotNull ShoppingSortAndFilters shoppingSortAndFilters) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilters, "shoppingSortAndFilters");
            this.__typename = __typename;
            this.shoppingSortAndFilters = shoppingSortAndFilters;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilters getShoppingSortAndFilters() {
            return this.shoppingSortAndFilters;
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
            if (!(other instanceof SortAndFilter)) {
                return false;
            }
            SortAndFilter sortAndFilter = (SortAndFilter) other;
            return Intrinsics.m123810e(this.__typename, sortAndFilter.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilters, sortAndFilter.shoppingSortAndFilters);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSortAndFilters.hashCode();
        }

        @NotNull
        public String toString() {
            return "SortAndFilter(__typename=" + this.__typename + ", shoppingSortAndFilters=" + this.shoppingSortAndFilters + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$g;", "", "", "__typename", "Ltl/v4;", "carRecommendation", "<init>", "(Ljava/lang/String;Ltl/v4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/v4;", "()Ltl/v4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$g, reason: from toString */
    public static final /* data */ class CarRecommendation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.CarRecommendation carRecommendation;

        public CarRecommendation(@NotNull String __typename, @NotNull tl.CarRecommendation carRecommendation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carRecommendation, "carRecommendation");
            this.__typename = __typename;
            this.carRecommendation = carRecommendation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.CarRecommendation getCarRecommendation() {
            return this.carRecommendation;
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
            if (!(other instanceof CarRecommendation)) {
                return false;
            }
            CarRecommendation carRecommendation = (CarRecommendation) other;
            return Intrinsics.m123810e(this.__typename, carRecommendation.__typename) && Intrinsics.m123810e(this.carRecommendation, carRecommendation.carRecommendation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carRecommendation.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarRecommendation(__typename=" + this.__typename + ", carRecommendation=" + this.carRecommendation + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR#\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R!\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lrl/g$g0;", "", "", "pageTitle", "", "Lrl/g$r;", "dynamicTitle", "Lrl/g$g;", "carRecommendations", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$g0, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<List<DynamicTitle>> dynamicTitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<CarRecommendation> carRecommendations;

        /* JADX WARN: Multi-variable type inference failed */
        public Summary(@NotNull String pageTitle, @NotNull List<? extends List<DynamicTitle>> dynamicTitle, List<CarRecommendation> list) {
            Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
            Intrinsics.checkNotNullParameter(dynamicTitle, "dynamicTitle");
            this.pageTitle = pageTitle;
            this.dynamicTitle = dynamicTitle;
            this.carRecommendations = list;
        }

        /* renamed from: a */
        public final List<CarRecommendation> m205784a() {
            return this.carRecommendations;
        }

        @NotNull
        /* renamed from: b */
        public final List<List<DynamicTitle>> m205785b() {
            return this.dynamicTitle;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPageTitle() {
            return this.pageTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.m123810e(this.pageTitle, summary.pageTitle) && Intrinsics.m123810e(this.dynamicTitle, summary.dynamicTitle) && Intrinsics.m123810e(this.carRecommendations, summary.carRecommendations);
        }

        public int hashCode() {
            int iHashCode = ((this.pageTitle.hashCode() * 31) + this.dynamicTitle.hashCode()) * 31;
            List<CarRecommendation> list = this.carRecommendations;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Summary(pageTitle=" + this.pageTitle + ", dynamicTitle=" + this.dynamicTitle + ", carRecommendations=" + this.carRecommendations + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$h;", "", "", "__typename", "Ltl/v4;", "carRecommendation", "<init>", "(Ljava/lang/String;Ltl/v4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/v4;", "()Ltl/v4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$h, reason: from toString */
    public static final /* data */ class CarRecommendationContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.CarRecommendation carRecommendation;

        public CarRecommendationContent(@NotNull String __typename, @NotNull tl.CarRecommendation carRecommendation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carRecommendation, "carRecommendation");
            this.__typename = __typename;
            this.carRecommendation = carRecommendation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.CarRecommendation getCarRecommendation() {
            return this.carRecommendation;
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
            if (!(other instanceof CarRecommendationContent)) {
                return false;
            }
            CarRecommendationContent carRecommendationContent = (CarRecommendationContent) other;
            return Intrinsics.m123810e(this.__typename, carRecommendationContent.__typename) && Intrinsics.m123810e(this.carRecommendation, carRecommendationContent.carRecommendation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carRecommendation.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarRecommendationContent(__typename=" + this.__typename + ", carRecommendation=" + this.carRecommendation + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$i;", "", "", "__typename", "Ltl/f7;", "carSearchLocations", "<init>", "(Ljava/lang/String;Ltl/f7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/f7;", "()Ltl/f7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$i, reason: from toString */
    public static final /* data */ class CarRentalLocations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarSearchLocations carSearchLocations;

        public CarRentalLocations(@NotNull String __typename, @NotNull CarSearchLocations carSearchLocations) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carSearchLocations, "carSearchLocations");
            this.__typename = __typename;
            this.carSearchLocations = carSearchLocations;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarSearchLocations getCarSearchLocations() {
            return this.carSearchLocations;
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
            if (!(other instanceof CarRentalLocations)) {
                return false;
            }
            CarRentalLocations carRentalLocations = (CarRentalLocations) other;
            return Intrinsics.m123810e(this.__typename, carRentalLocations.__typename) && Intrinsics.m123810e(this.carSearchLocations, carRentalLocations.carSearchLocations);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carSearchLocations.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarRentalLocations(__typename=" + this.__typename + ", carSearchLocations=" + this.carSearchLocations + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u001d\u0010$¨\u0006%"}, m122960d2 = {"Lrl/g$j;", "", "", "__typename", "Ltl/m2;", "carMessagingCard", "Ltl/c3;", "carOfferCard", "Lz20/w2;", "sponsoredContentPlacement", "Lzj/f1;", "insurtechPrimingCarListingCard", "<init>", "(Ljava/lang/String;Ltl/m2;Ltl/c3;Lz20/w2;Lzj/f1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ltl/m2;", "()Ltl/m2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltl/c3;", "()Ltl/c3;", "d", "Lz20/w2;", "()Lz20/w2;", "Lzj/f1;", "()Lzj/f1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$j, reason: from toString */
    public static final /* data */ class CarSearchListing {

        /* renamed from: f */
        public static final int f263475f = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CarMessagingCard carMessagingCard;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CarOfferCard carOfferCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SponsoredContentPlacement sponsoredContentPlacement;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final InsurtechPrimingCarListingCard insurtechPrimingCarListingCard;

        public CarSearchListing(@NotNull String __typename, CarMessagingCard c73052m2, CarOfferCard c72933c3, SponsoredContentPlacement sponsoredContentPlacement, InsurtechPrimingCarListingCard c87573f1) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.carMessagingCard = c73052m2;
            this.carOfferCard = c72933c3;
            this.sponsoredContentPlacement = sponsoredContentPlacement;
            this.insurtechPrimingCarListingCard = c87573f1;
        }

        /* renamed from: a, reason: from getter */
        public final CarMessagingCard getCarMessagingCard() {
            return this.carMessagingCard;
        }

        /* renamed from: b, reason: from getter */
        public final CarOfferCard getCarOfferCard() {
            return this.carOfferCard;
        }

        /* renamed from: c, reason: from getter */
        public final InsurtechPrimingCarListingCard getInsurtechPrimingCarListingCard() {
            return this.insurtechPrimingCarListingCard;
        }

        /* renamed from: d, reason: from getter */
        public final SponsoredContentPlacement getSponsoredContentPlacement() {
            return this.sponsoredContentPlacement;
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
            if (!(other instanceof CarSearchListing)) {
                return false;
            }
            CarSearchListing carSearchListing = (CarSearchListing) other;
            return Intrinsics.m123810e(this.__typename, carSearchListing.__typename) && Intrinsics.m123810e(this.carMessagingCard, carSearchListing.carMessagingCard) && Intrinsics.m123810e(this.carOfferCard, carSearchListing.carOfferCard) && Intrinsics.m123810e(this.sponsoredContentPlacement, carSearchListing.sponsoredContentPlacement) && Intrinsics.m123810e(this.insurtechPrimingCarListingCard, carSearchListing.insurtechPrimingCarListingCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CarMessagingCard c73052m2 = this.carMessagingCard;
            int iHashCode2 = (iHashCode + (c73052m2 == null ? 0 : c73052m2.hashCode())) * 31;
            CarOfferCard c72933c3 = this.carOfferCard;
            int iHashCode3 = (iHashCode2 + (c72933c3 == null ? 0 : c72933c3.hashCode())) * 31;
            SponsoredContentPlacement sponsoredContentPlacement = this.sponsoredContentPlacement;
            int iHashCode4 = (iHashCode3 + (sponsoredContentPlacement == null ? 0 : sponsoredContentPlacement.hashCode())) * 31;
            InsurtechPrimingCarListingCard c87573f1 = this.insurtechPrimingCarListingCard;
            return iHashCode4 + (c87573f1 != null ? c87573f1.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CarSearchListing(__typename=" + this.__typename + ", carMessagingCard=" + this.carMessagingCard + ", carOfferCard=" + this.carOfferCard + ", sponsoredContentPlacement=" + this.sponsoredContentPlacement + ", insurtechPrimingCarListingCard=" + this.insurtechPrimingCarListingCard + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lrl/g$k;", "", "", "Lrl/g$h;", "carRecommendationContent", "Lrl/g$l;", "carSearchResults", "Lrl/g$m;", "carsErrorContent", "<init>", "(Ljava/util/List;Lrl/g$l;Lrl/g$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lrl/g$l;", "()Lrl/g$l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/g$m;", "()Lrl/g$m;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$k, reason: from toString */
    public static final /* data */ class CarSearchOrRecommendations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<CarRecommendationContent> carRecommendationContent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CarSearchResults carSearchResults;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CarsErrorContent carsErrorContent;

        public CarSearchOrRecommendations(List<CarRecommendationContent> list, CarSearchResults carSearchResults, CarsErrorContent carsErrorContent) {
            this.carRecommendationContent = list;
            this.carSearchResults = carSearchResults;
            this.carsErrorContent = carsErrorContent;
        }

        /* renamed from: a */
        public final List<CarRecommendationContent> m205796a() {
            return this.carRecommendationContent;
        }

        /* renamed from: b, reason: from getter */
        public final CarSearchResults getCarSearchResults() {
            return this.carSearchResults;
        }

        /* renamed from: c, reason: from getter */
        public final CarsErrorContent getCarsErrorContent() {
            return this.carsErrorContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarSearchOrRecommendations)) {
                return false;
            }
            CarSearchOrRecommendations carSearchOrRecommendations = (CarSearchOrRecommendations) other;
            return Intrinsics.m123810e(this.carRecommendationContent, carSearchOrRecommendations.carRecommendationContent) && Intrinsics.m123810e(this.carSearchResults, carSearchOrRecommendations.carSearchResults) && Intrinsics.m123810e(this.carsErrorContent, carSearchOrRecommendations.carsErrorContent);
        }

        public int hashCode() {
            List<CarRecommendationContent> list = this.carRecommendationContent;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            CarSearchResults carSearchResults = this.carSearchResults;
            int iHashCode2 = (iHashCode + (carSearchResults == null ? 0 : carSearchResults.hashCode())) * 31;
            CarsErrorContent carsErrorContent = this.carsErrorContent;
            return iHashCode2 + (carsErrorContent != null ? carsErrorContent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CarSearchOrRecommendations(carRecommendationContent=" + this.carRecommendationContent + ", carSearchResults=" + this.carSearchResults + ", carsErrorContent=" + this.carsErrorContent + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b9\b\u0087\b\u0018\u00002\u00020\u0001B³\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0018\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b<\u0010BR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b1\u0010ER\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bF\u0010HR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b>\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bJ\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bQ\u0010S\u001a\u0004\bT\u0010UR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b:\u0010V\u001a\u0004\b8\u0010WR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bN\u0010X\u001a\u0004\b@\u0010YR\u001f\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bZ\u0010V\u001a\u0004\bC\u0010WR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b4\u0010]R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bT\u0010^\u001a\u0004\b[\u0010_R\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b3\u0010`\u001a\u0004\bZ\u0010aR\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b6\u0010b\u001a\u0004\bL\u0010c¨\u0006d"}, m122960d2 = {"Lrl/g$l;", "", "", "__typename", "", "isCaliforniaUser", "Lrl/g$b0;", "saleBannerInfo", "Lrl/g$w;", "map", "Lrl/g$n;", "carsShoppingContext", "Lrl/g$f;", "carAppliedSortAndFilters", "Lrl/g$v;", "makeModelDisclaimer", "Lrl/g$y;", "recommendedSortDisclaimer", "Lrl/g$d0;", "shareFeedbackAction", "Lrl/g$z;", "recommendedSortExplanation", "Lrl/g$g0;", OTUXParamsKeys.OT_UX_SUMMARY, "", "Lrl/g$j;", "carSearchListings", "Lrl/g$t;", "loadMoreAction", "Lrl/g$u;", "loyaltyInfo", "Lrl/g$i;", "carRentalLocations", "Lrl/g$f0;", "sortAndFilter", "Lrl/g$e0;", FlightsConstants.SHOPPING_CONTEXT, "Lrl/g$x;", "multiItemPickUpDropOffMessage", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lrl/g$b0;Lrl/g$w;Lrl/g$n;Lrl/g$f;Lrl/g$v;Lrl/g$y;Lrl/g$d0;Lrl/g$z;Lrl/g$g0;Ljava/util/List;Lrl/g$t;Ljava/util/List;Lrl/g$i;Lrl/g$f0;Lrl/g$e0;Lrl/g$x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "q", "b", "Ljava/lang/Boolean;", "r", "()Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/g$b0;", "l", "()Lrl/g$b0;", "d", "Lrl/g$w;", "h", "()Lrl/g$w;", "e", "Lrl/g$n;", "()Lrl/g$n;", PhoneLaunchActivity.TAG, "Lrl/g$f;", "()Lrl/g$f;", "g", "Lrl/g$v;", "()Lrl/g$v;", "Lrl/g$y;", "j", "()Lrl/g$y;", "i", "Lrl/g$d0;", "m", "()Lrl/g$d0;", "Lrl/g$z;", "k", "()Lrl/g$z;", "Lrl/g$g0;", "p", "()Lrl/g$g0;", "Ljava/util/List;", "()Ljava/util/List;", "Lrl/g$t;", "()Lrl/g$t;", "n", "o", "Lrl/g$i;", "()Lrl/g$i;", "Lrl/g$f0;", "()Lrl/g$f0;", "Lrl/g$e0;", "()Lrl/g$e0;", "Lrl/g$x;", "()Lrl/g$x;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$l, reason: from toString */
    public static final /* data */ class CarSearchResults {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean isCaliforniaUser;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SaleBannerInfo saleBannerInfo;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Map map;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarsShoppingContext carsShoppingContext;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAppliedSortAndFilters carAppliedSortAndFilters;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final MakeModelDisclaimer makeModelDisclaimer;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final RecommendedSortDisclaimer recommendedSortDisclaimer;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final ShareFeedbackAction shareFeedbackAction;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final RecommendedSortExplanation recommendedSortExplanation;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final Summary summary;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<CarSearchListing> carSearchListings;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final LoadMoreAction loadMoreAction;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final List<LoyaltyInfo> loyaltyInfo;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarRentalLocations carRentalLocations;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        @NotNull
        public final SortAndFilter sortAndFilter;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        public final ShoppingContext shoppingContext;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public final MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage;

        public CarSearchResults(@NotNull String __typename, Boolean bool, @NotNull SaleBannerInfo saleBannerInfo, Map map, @NotNull CarsShoppingContext carsShoppingContext, @NotNull CarAppliedSortAndFilters carAppliedSortAndFilters, @NotNull MakeModelDisclaimer makeModelDisclaimer, RecommendedSortDisclaimer recommendedSortDisclaimer, ShareFeedbackAction shareFeedbackAction, @NotNull RecommendedSortExplanation recommendedSortExplanation, @NotNull Summary summary, @NotNull List<CarSearchListing> carSearchListings, LoadMoreAction loadMoreAction, List<LoyaltyInfo> list, @NotNull CarRentalLocations carRentalLocations, @NotNull SortAndFilter sortAndFilter, ShoppingContext shoppingContext, MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(saleBannerInfo, "saleBannerInfo");
            Intrinsics.checkNotNullParameter(carsShoppingContext, "carsShoppingContext");
            Intrinsics.checkNotNullParameter(carAppliedSortAndFilters, "carAppliedSortAndFilters");
            Intrinsics.checkNotNullParameter(makeModelDisclaimer, "makeModelDisclaimer");
            Intrinsics.checkNotNullParameter(recommendedSortExplanation, "recommendedSortExplanation");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(carSearchListings, "carSearchListings");
            Intrinsics.checkNotNullParameter(carRentalLocations, "carRentalLocations");
            Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
            this.__typename = __typename;
            this.isCaliforniaUser = bool;
            this.saleBannerInfo = saleBannerInfo;
            this.map = map;
            this.carsShoppingContext = carsShoppingContext;
            this.carAppliedSortAndFilters = carAppliedSortAndFilters;
            this.makeModelDisclaimer = makeModelDisclaimer;
            this.recommendedSortDisclaimer = recommendedSortDisclaimer;
            this.shareFeedbackAction = shareFeedbackAction;
            this.recommendedSortExplanation = recommendedSortExplanation;
            this.summary = summary;
            this.carSearchListings = carSearchListings;
            this.loadMoreAction = loadMoreAction;
            this.loyaltyInfo = list;
            this.carRentalLocations = carRentalLocations;
            this.sortAndFilter = sortAndFilter;
            this.shoppingContext = shoppingContext;
            this.multiItemPickUpDropOffMessage = multiItemPickUpDropOffMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAppliedSortAndFilters getCarAppliedSortAndFilters() {
            return this.carAppliedSortAndFilters;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CarRentalLocations getCarRentalLocations() {
            return this.carRentalLocations;
        }

        @NotNull
        /* renamed from: c */
        public final List<CarSearchListing> m205801c() {
            return this.carSearchListings;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final CarsShoppingContext getCarsShoppingContext() {
            return this.carsShoppingContext;
        }

        /* renamed from: e, reason: from getter */
        public final LoadMoreAction getLoadMoreAction() {
            return this.loadMoreAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarSearchResults)) {
                return false;
            }
            CarSearchResults carSearchResults = (CarSearchResults) other;
            return Intrinsics.m123810e(this.__typename, carSearchResults.__typename) && Intrinsics.m123810e(this.isCaliforniaUser, carSearchResults.isCaliforniaUser) && Intrinsics.m123810e(this.saleBannerInfo, carSearchResults.saleBannerInfo) && Intrinsics.m123810e(this.map, carSearchResults.map) && Intrinsics.m123810e(this.carsShoppingContext, carSearchResults.carsShoppingContext) && Intrinsics.m123810e(this.carAppliedSortAndFilters, carSearchResults.carAppliedSortAndFilters) && Intrinsics.m123810e(this.makeModelDisclaimer, carSearchResults.makeModelDisclaimer) && Intrinsics.m123810e(this.recommendedSortDisclaimer, carSearchResults.recommendedSortDisclaimer) && Intrinsics.m123810e(this.shareFeedbackAction, carSearchResults.shareFeedbackAction) && Intrinsics.m123810e(this.recommendedSortExplanation, carSearchResults.recommendedSortExplanation) && Intrinsics.m123810e(this.summary, carSearchResults.summary) && Intrinsics.m123810e(this.carSearchListings, carSearchResults.carSearchListings) && Intrinsics.m123810e(this.loadMoreAction, carSearchResults.loadMoreAction) && Intrinsics.m123810e(this.loyaltyInfo, carSearchResults.loyaltyInfo) && Intrinsics.m123810e(this.carRentalLocations, carSearchResults.carRentalLocations) && Intrinsics.m123810e(this.sortAndFilter, carSearchResults.sortAndFilter) && Intrinsics.m123810e(this.shoppingContext, carSearchResults.shoppingContext) && Intrinsics.m123810e(this.multiItemPickUpDropOffMessage, carSearchResults.multiItemPickUpDropOffMessage);
        }

        /* renamed from: f */
        public final List<LoyaltyInfo> m205804f() {
            return this.loyaltyInfo;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final MakeModelDisclaimer getMakeModelDisclaimer() {
            return this.makeModelDisclaimer;
        }

        /* renamed from: h, reason: from getter */
        public final Map getMap() {
            return this.map;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Boolean bool = this.isCaliforniaUser;
            int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.saleBannerInfo.hashCode()) * 31;
            Map map = this.map;
            int iHashCode3 = (((((((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + this.carsShoppingContext.hashCode()) * 31) + this.carAppliedSortAndFilters.hashCode()) * 31) + this.makeModelDisclaimer.hashCode()) * 31;
            RecommendedSortDisclaimer recommendedSortDisclaimer = this.recommendedSortDisclaimer;
            int iHashCode4 = (iHashCode3 + (recommendedSortDisclaimer == null ? 0 : recommendedSortDisclaimer.hashCode())) * 31;
            ShareFeedbackAction shareFeedbackAction = this.shareFeedbackAction;
            int iHashCode5 = (((((((iHashCode4 + (shareFeedbackAction == null ? 0 : shareFeedbackAction.hashCode())) * 31) + this.recommendedSortExplanation.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.carSearchListings.hashCode()) * 31;
            LoadMoreAction loadMoreAction = this.loadMoreAction;
            int iHashCode6 = (iHashCode5 + (loadMoreAction == null ? 0 : loadMoreAction.hashCode())) * 31;
            List<LoyaltyInfo> list = this.loyaltyInfo;
            int iHashCode7 = (((((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + this.carRentalLocations.hashCode()) * 31) + this.sortAndFilter.hashCode()) * 31;
            ShoppingContext shoppingContext = this.shoppingContext;
            int iHashCode8 = (iHashCode7 + (shoppingContext == null ? 0 : shoppingContext.hashCode())) * 31;
            MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage = this.multiItemPickUpDropOffMessage;
            return iHashCode8 + (multiItemPickUpDropOffMessage != null ? multiItemPickUpDropOffMessage.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final MultiItemPickUpDropOffMessage getMultiItemPickUpDropOffMessage() {
            return this.multiItemPickUpDropOffMessage;
        }

        /* renamed from: j, reason: from getter */
        public final RecommendedSortDisclaimer getRecommendedSortDisclaimer() {
            return this.recommendedSortDisclaimer;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final RecommendedSortExplanation getRecommendedSortExplanation() {
            return this.recommendedSortExplanation;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final SaleBannerInfo getSaleBannerInfo() {
            return this.saleBannerInfo;
        }

        /* renamed from: m, reason: from getter */
        public final ShareFeedbackAction getShareFeedbackAction() {
            return this.shareFeedbackAction;
        }

        /* renamed from: n, reason: from getter */
        public final ShoppingContext getShoppingContext() {
            return this.shoppingContext;
        }

        @NotNull
        /* renamed from: o, reason: from getter */
        public final SortAndFilter getSortAndFilter() {
            return this.sortAndFilter;
        }

        @NotNull
        /* renamed from: p, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        @NotNull
        /* renamed from: q, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: r, reason: from getter */
        public final Boolean getIsCaliforniaUser() {
            return this.isCaliforniaUser;
        }

        @NotNull
        public String toString() {
            return "CarSearchResults(__typename=" + this.__typename + ", isCaliforniaUser=" + this.isCaliforniaUser + ", saleBannerInfo=" + this.saleBannerInfo + ", map=" + this.map + ", carsShoppingContext=" + this.carsShoppingContext + ", carAppliedSortAndFilters=" + this.carAppliedSortAndFilters + ", makeModelDisclaimer=" + this.makeModelDisclaimer + ", recommendedSortDisclaimer=" + this.recommendedSortDisclaimer + ", shareFeedbackAction=" + this.shareFeedbackAction + ", recommendedSortExplanation=" + this.recommendedSortExplanation + ", summary=" + this.summary + ", carSearchListings=" + this.carSearchListings + ", loadMoreAction=" + this.loadMoreAction + ", loyaltyInfo=" + this.loyaltyInfo + ", carRentalLocations=" + this.carRentalLocations + ", sortAndFilter=" + this.sortAndFilter + ", shoppingContext=" + this.shoppingContext + ", multiItemPickUpDropOffMessage=" + this.multiItemPickUpDropOffMessage + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u001f\u0010#¨\u0006$"}, m122960d2 = {"Lrl/g$m;", "", "Lrl/g$c;", "analytics", "", "errorEventName", "heading", "subText", "Lrl/g$s;", IconElement.JSON_PROPERTY_ICON, "Lrl/g$a0;", "resetButtonAction", "<init>", "(Lrl/g$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrl/g$s;Lrl/g$a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/g$c;", "()Lrl/g$c;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "e", "Lrl/g$s;", "()Lrl/g$s;", "Lrl/g$a0;", "()Lrl/g$a0;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$m, reason: from toString */
    public static final /* data */ class CarsErrorContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics2 analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String errorEventName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ResetButtonAction resetButtonAction;

        public CarsErrorContent(@NotNull Analytics2 analytics, String str, @NotNull String heading, @NotNull String subText, Icon icon, ResetButtonAction resetButtonAction) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(subText, "subText");
            this.analytics = analytics;
            this.errorEventName = str;
            this.heading = heading;
            this.subText = subText;
            this.icon = icon;
            this.resetButtonAction = resetButtonAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics2 getAnalytics() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final String getErrorEventName() {
            return this.errorEventName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* renamed from: d, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: e, reason: from getter */
        public final ResetButtonAction getResetButtonAction() {
            return this.resetButtonAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarsErrorContent)) {
                return false;
            }
            CarsErrorContent carsErrorContent = (CarsErrorContent) other;
            return Intrinsics.m123810e(this.analytics, carsErrorContent.analytics) && Intrinsics.m123810e(this.errorEventName, carsErrorContent.errorEventName) && Intrinsics.m123810e(this.heading, carsErrorContent.heading) && Intrinsics.m123810e(this.subText, carsErrorContent.subText) && Intrinsics.m123810e(this.icon, carsErrorContent.icon) && Intrinsics.m123810e(this.resetButtonAction, carsErrorContent.resetButtonAction);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getSubText() {
            return this.subText;
        }

        public int hashCode() {
            int iHashCode = this.analytics.hashCode() * 31;
            String str = this.errorEventName;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.heading.hashCode()) * 31) + this.subText.hashCode()) * 31;
            Icon icon = this.icon;
            int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
            ResetButtonAction resetButtonAction = this.resetButtonAction;
            return iHashCode3 + (resetButtonAction != null ? resetButtonAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CarsErrorContent(analytics=" + this.analytics + ", errorEventName=" + this.errorEventName + ", heading=" + this.heading + ", subText=" + this.subText + ", icon=" + this.icon + ", resetButtonAction=" + this.resetButtonAction + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrl/g$n;", "", "", "searchId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$n, reason: from toString */
    public static final /* data */ class CarsShoppingContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String searchId;

        public CarsShoppingContext(String str) {
            this.searchId = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getSearchId() {
            return this.searchId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CarsShoppingContext) && Intrinsics.m123810e(this.searchId, ((CarsShoppingContext) other).searchId);
        }

        public int hashCode() {
            String str = this.searchId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarsShoppingContext(searchId=" + this.searchId + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrl/g$o;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$o, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m205824a() {
            return "query carsSearchResults($context: ContextInput!, $primaryCarSearchCriteria: PrimaryCarCriteriaInput!, $shoppingCarSearchCriteria: ShoppingSearchCriteriaInput!, $shoppingContext: ShoppingContextInput, $includeSortAndFilterSignals: Boolean = false ) { carSearchOrRecommendations(context: $context, primaryCarSearchCriteria: $primaryCarSearchCriteria, secondaryCriteria: $shoppingCarSearchCriteria, shoppingContext: $shoppingContext) { carRecommendationContent { __typename ...carRecommendation } carSearchResults { __typename isCaliforniaUser saleBannerInfo { isSaleBannerApplicableForGuestUser } map { __typename ...CarMap } carsShoppingContext { searchId } carAppliedSortAndFilters { appliedSortAndFilters { crossIcon { __typename ...icon } analytics { __typename ...clientSideAnalytics } id text value } } makeModelDisclaimer { __typename ...carPhrase } recommendedSortDisclaimer { __typename ...carPhrase } shareFeedbackAction { __typename ...carShareFeedbackAction } recommendedSortExplanation { __typename ...carDisclaimerDialog } summary { pageTitle dynamicTitle { __typename ...carPhrase } carRecommendations { __typename ...carRecommendation } } carSearchListings { __typename ...carMessagingCard ...carOfferCard ...sponsoredContentPlacement ...InsurtechPrimingCarListingCard } loadMoreAction { action { __typename analytics { __typename ...carAnalytics } } searchPagination { size startingIndex } } loyaltyInfo { __typename ...carPhrase } carRentalLocations { __typename ...carSearchLocations } sortAndFilter { __typename ...shoppingSortAndFilters } shoppingContext { __typename ...shoppingContext } multiItemPickUpDropOffMessage { __typename ...multiItemPickUpDropOffMessage } } carsErrorContent { analytics { __typename ...carAnalytics } errorEventName heading subText icon { __typename ...icon } resetButtonAction { __typename ...uiPrimaryButton } } } }  fragment carAnalytics on CarAnalytics { __typename linkName referrerId }  fragment icon on Icon { id description size token theme title spotLight }  fragment carAction on CarAction { actionType accessibility analytics { __typename ...carAnalytics } }  fragment carsRichText on CarsRichText { value theme style }  fragment carActionableItem on CarActionableItem { url { value relativePath } action { __typename ...carAction } text icon { __typename ...icon } tel { phoneNumber value } }  fragment carOfferBadge on CarOfferBadge { __typename icon { __typename ...icon } mark { id url { value } } text theme }  fragment dialogContentCarPhrase on CarPhrase { __typename ... on CarPhraseText { text } ... on CarsRichText { value style } ... on CarActionableItem { __typename ...carActionableItem } ... on CarOfferBadge { __typename ...carOfferBadge } }  fragment carsDialog on CarsDialog { title text buttonText content { header { __typename ...dialogContentCarPhrase } body { __typename title { __typename ...dialogContentCarPhrase } body { __typename ...dialogContentCarPhrase } } footer { __typename ...dialogContentCarPhrase } } type }  fragment carDialogConfidenceMessage on CarDialogConfidenceMessage { text icon { __typename ...icon } openDialogAction { __typename ...carAction } dialogContent { __typename ...carsDialog } iconMobileRender theme }  fragment carPhrase on CarPhrase { __typename ... on CarPhraseText { text } ... on CarPhrasePairText { richText { __typename ...carsRichText } richSubText { __typename ...carsRichText } } ... on CarPhraseIconText { text theme icon { __typename ...icon } } ... on CarActionableItem { __typename ...carActionableItem } ... on CarDialogConfidenceMessage { __typename ...carDialogConfidenceMessage } ... on CarsRichText { __typename ...carsRichText } ... on CarPhraseMark { description name text } }  fragment carSearchLocation on CarSearchLocation { fullName regionId shortName }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment carRecommendationCard on CarRecommendationCard { __typename icon { __typename ...icon } action { __typename ...carAction } ... on DateTimeRecommendationCard { icon { __typename ...icon } text { __typename ...carsRichText } subText { __typename ...carPhrase } action { __typename ...carAction } } ... on LocationRecommendationCard { icon { __typename ...icon } location { __typename ...carsRichText } city { __typename ...carPhrase } distanceText { __typename ...carPhrase } action { __typename ...carAction } pickUpLocation { __typename ...carSearchLocation } } ... on PartnerRecommendationCard { icon { __typename ...icon } action { __typename ...carAction } analytics { __typename ...carAnalytics } image { __typename ...image } title { __typename ...carPhrase } subText { __typename ...carPhrase } button { __typename ...carActionableItem } dialog { __typename ... on PartnerRecommendationDialog { title { __typename ...carPhrase } subTitle { __typename ...carPhrase } text { __typename ...carPhrase } button { __typename ...carActionableItem } closeDialog { __typename ...carAction } content { __typename ... on PartnerRecommendationDialogContent { title { __typename ...dialogContentCarPhrase } body { __typename ...dialogContentCarPhrase } confidenceMessage { __typename ...dialogContentCarPhrase } } } image { __typename ...image } } } } ... on AlternateRecommendationCard { icon { __typename ...icon } action { __typename ...carAction } analytics { __typename ...carAnalytics } image { __typename ...image } title { __typename ...carPhrase } subText { __typename ...carPhrase } button { __typename ...carActionableItem } } ... on LimitedResultMessageOnRecommendationCard { icon { __typename ...icon } action { __typename ...carAction } recommendationDialog { __typename ...carsDialog } } }  fragment carRecommendation on CarRecommendations { __typename heading analytics { __typename ...carAnalytics } carRecommendationsCards { __typename ...carRecommendationCard } }  fragment CoordinateObject on Coordinates { __typename latitude longitude }  fragment carPriceInfo on CarPriceInfo { accessibility qualifier formattedValue }  fragment carPriceAdditionalInfo on CarPriceAdditionalInfo { accessibilityIdentifier { accessibilityLabel objectIdentifier } priceAdditionalInfo }  fragment offerPriceSummary on CarPriceSummary { discountBadge { __typename ...carOfferBadge } lead { __typename ...carPriceInfo } total { __typename ...carPriceInfo } strikeThroughFirst loyaltyPointsOption { formattedPoints leadingCaption pointsFirst } accessibility paymentInfo { icon { __typename ...icon } text additionalPaymentInfo } carPriceAdditionalInfo { __typename ...carPriceAdditionalInfo } priceAdditionalInfo reference { price { formatted } } }  fragment carPriceDetail on CarPriceDetail { priceSubInfo priceTitle }  fragment carDetailContext on CarDetailContext { carOfferToken continuationContextualId optionToken principalToken selectedAccessories optionAction rewardPointsSelection }  fragment CarMapItemCard on CarMapItemCard { __typename ... on CarMapPickupLocationCard { __typename action { __typename ...carAction } address distance seeCarsButtonText superlative vendorImage { __typename ...image } vendorLocationId priceSummary { __typename ...offerPriceSummary } } ... on CarMapSearchLocationCard { __typename text title } ... on CarMapDropOffLocationCard { address carPriceDetail { __typename ...carPriceDetail } detailsContext { __typename ...carDetailContext } distance selectButton { __typename ...carActionableItem } superlative vendorImage { __typename ...image } vendorLocationId } }  fragment CarMapMarker on CarMapMarker { __typename ... on CarItemCardMapMarker { __typename action { __typename ...carAction } coordinates { __typename ...CoordinateObject } type itemCard { __typename ...CarMapItemCard } } }  fragment CarMap on CarMap { __typename center { __typename ...CoordinateObject } closeIcon { __typename ...icon } closeAction { __typename ...carAction } mapButton { __typename ...carActionableItem } text title zoomLevel markers { __typename ...CarMapMarker } }  fragment carShareFeedbackAction on CarShareFeedbackAction { __typename button { __typename ...carActionableItem } text }  fragment userFeedbackOption on UserFeedbackOption { __typename inputHeading inputTextPlaceholder option { __typename ...carActionableItem } }  fragment userFeedback on UserFeedback { __typename options { __typename ...userFeedbackOption } submit { __typename ...carActionableItem } submitConfirmation userSurveyTitle }  fragment carDisclaimerDialog on CarDisclaimerDialog { __typename closeAnalytics { __typename ...carAnalytics } feedback { __typename ...userFeedback } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment carMessagingCard on CarMessagingCard { __typename carRecommendations { __typename ...carRecommendation } cardTitle { __typename ...carsRichText } cardDescriptions { __typename ...carPhrase } links { __typename ...carActionableItem } mark illustrationURL { __typename value } icon { __typename ...iconFragment } image { __typename ...image } dialog { __typename ...carsDialog } analytics { __typename ...carAnalytics } }  fragment vehicleDetails on VehicleDetails { __typename category description image { __typename ...image } attributes { icon { __typename ...icon } text } ecoFriendlyFuel { __typename ...carsRichText } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment carOfferVendorLocationInfo on CarOfferVendorLocationInfo { icon { __typename ...icon } text locationSubInfo }  fragment carOfferCard on CarOfferCard { __typename accessibilityString action { __typename ...carAction } vehicle { __typename ...vehicleDetails } actionableConfidenceMessages { __typename ...carPhrase } offerBadges { __typename ...carOfferBadge } tripsSaveItemWrapper { tripsSaveItem { __typename ...tripsSaveItem } variant } priceBadges { __typename ...carOfferBadge } priceSummary { __typename ...offerPriceSummary } review { rating superlative totalCount richRatingText { __typename ...carsRichText } } vendor { image { __typename ...image } } tripLocations { pickUpLocation { __typename ...carOfferVendorLocationInfo } dropOffLocation { __typename ...carOfferVendorLocationInfo } } infositeURL { relativePath value } detailsContext { carOfferToken principalToken continuationContextualId } offerHeading multiItemPriceToken }  fragment sponsoredContentDate on Date { day month year }  fragment sponsoredContentPlacement on SponsoredContentPlacement { productType sponsoredContentContext { sponsoredContentId variant pageName targeting { locationResolver adults kids destination origin dateStart { __typename ...sponsoredContentDate } dateEnd { __typename ...sponsoredContentDate } } } }  fragment InsurtechPrimingCarListingCard on InsurtechPrimingCarListingCard { __typename placement { __typename placementContext { __typename lob packageType path placement } } }  fragment carSearchLocations on CarSearchLocations { dropOffLocation { __typename ...carSearchLocation } pickUpLocation { __typename ...carSearchLocation } routeType }  fragment uisPrimeMessages on ClientSideAnalytics { uisPrimeMessages { messageContent schemaName } }  fragment shoppingSortAndFilterAction on ShoppingSortAndFilterAction { actionType accessibility analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } }  fragment uiToolbar on UIToolbar { primary actions { primary { primary accessibility action { __typename ...shoppingSortAndFilterAction } analytics { __typename ...clientSideAnalytics } } secondaries { primary disabled action { __typename ...shoppingSortAndFilterAction } } } }  fragment uiFloatingActionButton on UIFloatingActionButton { primary action { __typename ...shoppingSortAndFilterAction } accessibility badge disabled icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } }  fragment shoppingSortAndFilterCommonFields on ShoppingSortAndFilterField { primary secondary }  fragment shoppingSortAndFilterOptionFields on ShoppingSortAndFilterOption { id primary secondary icon { __typename ...icon } analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } }  fragment sortAndFilterSignalReceiver on SortAndFilterSignalReceiver { signalId }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment egdsPillCommonFields on EGDSPill { accessibility icon { __typename ...icon } primary selected id disabled }  fragment egdsBasicPill on EGDSBasicPill { __typename ...egdsPillCommonFields value selectAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicRemovablePill on EGDSBasicRemovablePill { __typename ...egdsPillCommonFields removeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicTriggerPill on EGDSBasicTriggerPill { __typename ...egdsPillCommonFields selectAnalytics { __typename ...clientSideAnalytics } }  fragment egdsPill on EGDSPill { __typename ...egdsBasicPill ...egdsBasicRemovablePill ...egdsBasicTriggerPill }  fragment sortAndFilterSignalEmitter on SortAndFilterSignalEmitter { signalId condition payload { __typename ... on SortAndFilterSelectedFilterPillPayload { filterName { __typename ... on EGDSPlainText { __typename ...egdsPlainText } ... on EGDSLocalizedText { __typename ...egdsBasicLocalizedText } } deselectionSignalId filter { __typename ...egdsPill id } } ... on SortAndFilterBasicFilterPayload { type filterId } } }  fragment shoppingSelectableFilterOption on ShoppingSelectableFilterOption { __typename ...shoppingSortAndFilterOptionFields value description accessibility selected disabled default selectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } deselectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingDropdownField on ShoppingDropdownField { __typename ...shoppingSortAndFilterCommonFields dropdownFilterOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment shoppingSelectionExpando on ShoppingSelectionExpando { threshold collapseLabel expandLabel collapseAccessibilityLabel expandAccessibilityLabel collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } }  fragment shoppingSelectionField on ShoppingSelectionField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } options { __typename ...shoppingSelectableFilterOption } }  fragment shoppingMultiSelectionField on ShoppingMultiSelectionField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } multiSelectionOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment rangeValue on RangeValue { id min max }  fragment shoppingRangeCharacteristics on ShoppingRangeCharacteristics { min max step labels { label value } }  fragment shoppingRangeFilterOption on ShoppingRangeFilterOption { __typename ...shoppingSortAndFilterOptionFields analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } selected { __typename ...rangeValue } characteristics { __typename ...shoppingRangeCharacteristics } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } maxAccessibility minAccessibility sliderType }  fragment shoppingRangeField on ShoppingRangeField { __typename ...shoppingSortAndFilterCommonFields range { __typename ...shoppingRangeFilterOption } }  fragment shoppingMultiSelectionTileField on ShoppingMultiSelectionTileField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } tileMultiSelectionOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment shoppingMultiSelectionStackedTileField on ShoppingMultiSelectionStackedTileField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } tileMultiSelectionOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment typeaheadMultiSelect on EGDSTypeaheadMultiSelect { selectedItemHeading isMultiLocation showPills clearAllText }  fragment typeaheadInfo on TypeaheadInfo { allowExactMatch client domain isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType typeaheadFeatures regionId emptyResultsPlaceholder typeaheadMultiSelect { __typename ...typeaheadMultiSelect } }  fragment autoSuggestKeyValuePair on AutoSuggestKeyValuePair { key value }  fragment httpURI on HttpURI { value relativePath }  fragment autoSuggestInfo on AutoSuggestInfo { autoSuggestKeyValuePair { __typename ...autoSuggestKeyValuePair } header payload uri { __typename ...httpURI } }  fragment shoppingTextInputField on ShoppingTextInputField { __typename ...shoppingSortAndFilterCommonFields action { __typename ...shoppingSortAndFilterAction } id label placeholder primary secondary selected typeaheadInfo { __typename ...typeaheadInfo } icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } multiSelections { text value } autoSuggest { __typename ...autoSuggestInfo } textInputReceivers: receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } textInputEmitters: emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingStepInputField on ShoppingStepInputField { __typename ...shoppingSortAndFilterCommonFields accessibility stepInputId: id stepInput { decreaseAnalytics { __typename ...clientSideAnalytics } decreaseText increaseAnalytics { __typename ...clientSideAnalytics } increaseText label max min subLabel value } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingSelectedFilter on ShoppingSelectedFilter { filter { __typename ...egdsPill } nextSearchCriteria { booleans { id value } counts { id value } dates { id value { __typename ...date } } ranges { __typename ...rangeValue } selections { id value } } emitters { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingSelectedFiltersField on ShoppingSelectedFiltersField { __typename ...shoppingSortAndFilterCommonFields selectedFiltersOrdering receivers { __typename ...sortAndFilterSignalReceiver } shoppingSelectedFilters { __typename ...shoppingSelectedFilter } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment shoppingRangeTextCharacteristics on ShoppingRangeCharacteristics { labels { label value } max maxLabel min minLabel step }  fragment shoppingRangeTextFilterOption on ShoppingRangeFilterOption { id analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } selected { __typename ...rangeValue } characteristics { __typename ...shoppingRangeTextCharacteristics } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } maxAccessibility minAccessibility }  fragment shoppingRangeTextInputField on ShoppingRangeTextInputField { __typename ...shoppingSortAndFilterCommonFields numberFormat minValueInput { label validations { __typename ...egdsInputValidation } value readOnly } maxValueInput { label validations { __typename ...egdsInputValidation } value readOnly } minValueAnalytics { __typename ...clientSideAnalytics } maxValueAnalytics { __typename ...clientSideAnalytics } shoppingTextInputRange: range { __typename ...shoppingRangeTextFilterOption } minValueAccessibility { __typename ...egdsBasicLocalizedText } maxValueAccessibility { __typename ...egdsBasicLocalizedText } lowerBoundAccessibility upperBoundAccessibility }  fragment shoppingSortAndFilterField on ShoppingSortAndFilterField { __typename ...shoppingDropdownField ...shoppingSelectionField ...shoppingMultiSelectionField ...shoppingRangeField ...shoppingMultiSelectionTileField ...shoppingMultiSelectionStackedTileField ...shoppingTextInputField ...shoppingStepInputField ...shoppingSelectedFiltersField ...shoppingRangeTextInputField }  fragment shoppingMutexFieldOption on ShoppingMutexFieldOption { mutexOption: option { __typename ...shoppingSortAndFilterField } mutexValue: value { __typename ...shoppingSelectableFilterOption } }  fragment shoppingMutexField on ShoppingMutexField { __typename ...shoppingSortAndFilterCommonFields mutexId: id options { __typename ...shoppingMutexFieldOption } }  fragment shoppingSortAndFilterSection on ShoppingSortAndFilterSection { title fields { __typename ...shoppingSortAndFilterField ...shoppingMutexField } }  fragment shoppingQuickAccessFilterFields on ShoppingQuickAccessFilter { filterPill { __typename ...egdsPill } }  fragment shoppingSortAndFilterQuickFilter on ShoppingSortAndFilterQuickFilter { __typename ...shoppingQuickAccessFilterFields fields { __typename ...shoppingSortAndFilterField ...shoppingMutexField } toolbar { __typename ...uiToolbar } }  fragment shoppingSortAndFilterToggleFilter on ShoppingSortAndFilterToggleFilter { filterPill { __typename ...egdsBasicPill ...egdsBasicRemovablePill } option { __typename ... on ShoppingSelectableFilterOption { id value analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } selectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } deselectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } } ... on ShoppingRangeFilterOption { id selected { __typename ...rangeValue } } } }  fragment shoppingSortAndFilterButtonTrigger on ShoppingSortAndFilterButtonTrigger { container { __typename ... on ShoppingSortAndFilterDialogContainer { revealAction { __typename ...uiFloatingActionButton analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } } view } ... on ShoppingSortAndFilterCenteredSheetAIContainer { toolbar { __typename ...uiToolbar } applyAction { __typename ...uiFloatingActionButton } revealAction { __typename ...uiSecondaryButton } view suggestions { accessibilityLabel egdsElementId icon { __typename ...icon } style text impressionAnalytics { event referrerId linkName } } textInput { errorMessage label leftIcon { __typename ...icon } value } suggestionTitle { __typename ... on EGDSPlainText { text accessibility } } } } }  fragment sortAndFilterModalFooter on ShoppingSortAndFilters { footerLabel containers { __typename ... on ShoppingSortAndFilterDialogContainer { applyAction { __typename ...uiFloatingActionButton } view } } fallbackApplyAction: applyAction { __typename ...uiFloatingActionButton } }  fragment quickAccessButtons on EGDSButton { __typename ...uiPrimaryButton disabled }  fragment quickAccessFooter on ShoppingSortAndFilters { quickAccessFilters { __typename ... on ShoppingSortAndFilterQuickFilter { filterPill { id } applyAction { __typename ...quickAccessButtons } resultCountLabel } } }  fragment shoppingSortAndFilterFooter on ShoppingSortAndFilters { __typename ...sortAndFilterModalFooter ...quickAccessFooter }  fragment quickAccessFiltersOnShoppingSortAndFilters on ShoppingSortAndFilters { __typename quickAccessFilters { __typename ...shoppingSortAndFilterQuickFilter ...shoppingSortAndFilterToggleFilter ...shoppingSortAndFilterButtonTrigger } containers { __typename ... on ShoppingSortAndFilterDialogContainer { revealAction { __typename ...uiFloatingActionButton analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } } view } } ...shoppingSortAndFilterFooter }  fragment shoppingSortAndFilters on ShoppingSortAndFilters { __typename toolbar { __typename ...uiToolbar } revealAction { __typename ...uiFloatingActionButton } applyAction { __typename ...uiFloatingActionButton } filterSections { __typename ...shoppingSortAndFilterSection } sortSections { __typename ...shoppingSortAndFilterSection } containers { __typename ... on ShoppingSortAndFilterDialogContainer { toolbar { __typename ...uiToolbar } revealAction { __typename ...uiFloatingActionButton } applyAction { __typename ...uiFloatingActionButton } view } } tnlFields { key value } footerLabel ...quickAccessFiltersOnShoppingSortAndFilters }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment multiItemPickUpDropOffMessage on MultiItemPickUpDropOffMessage { message { __typename ...carPhrase } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$p;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$p, reason: from toString */
    public static final /* data */ class CrossIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public CrossIcon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof CrossIcon)) {
                return false;
            }
            CrossIcon crossIcon = (CrossIcon) other;
            return Intrinsics.m123810e(this.__typename, crossIcon.__typename) && Intrinsics.m123810e(this.icon, crossIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "CrossIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrl/g$q;", "Lma/y0$a;", "Lrl/g$k;", "carSearchOrRecommendations", "<init>", "(Lrl/g$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrl/g$k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrl/g$k;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$q, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarSearchOrRecommendations carSearchOrRecommendations;

        public Data(@NotNull CarSearchOrRecommendations carSearchOrRecommendations) {
            Intrinsics.checkNotNullParameter(carSearchOrRecommendations, "carSearchOrRecommendations");
            this.carSearchOrRecommendations = carSearchOrRecommendations;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarSearchOrRecommendations getCarSearchOrRecommendations() {
            return this.carSearchOrRecommendations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.carSearchOrRecommendations, ((Data) other).carSearchOrRecommendations);
        }

        public int hashCode() {
            return this.carSearchOrRecommendations.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(carSearchOrRecommendations=" + this.carSearchOrRecommendations + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$r;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$r, reason: from toString */
    public static final /* data */ class DynamicTitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public DynamicTitle(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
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
            if (!(other instanceof DynamicTitle)) {
                return false;
            }
            DynamicTitle dynamicTitle = (DynamicTitle) other;
            return Intrinsics.m123810e(this.__typename, dynamicTitle.__typename) && Intrinsics.m123810e(this.carPhrase, dynamicTitle.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "DynamicTitle(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$s;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$s, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrl/g$t;", "", "Lrl/g$a;", "action", "Lrl/g$c0;", "searchPagination", "<init>", "(Lrl/g$a;Lrl/g$c0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/g$a;", "()Lrl/g$a;", "b", "Lrl/g$c0;", "()Lrl/g$c0;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$t, reason: from toString */
    public static final /* data */ class LoadMoreAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchPagination searchPagination;

        public LoadMoreAction(@NotNull Action action, @NotNull SearchPagination searchPagination) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
            this.action = action;
            this.searchPagination = searchPagination;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final SearchPagination getSearchPagination() {
            return this.searchPagination;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadMoreAction)) {
                return false;
            }
            LoadMoreAction loadMoreAction = (LoadMoreAction) other;
            return Intrinsics.m123810e(this.action, loadMoreAction.action) && Intrinsics.m123810e(this.searchPagination, loadMoreAction.searchPagination);
        }

        public int hashCode() {
            return (this.action.hashCode() * 31) + this.searchPagination.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadMoreAction(action=" + this.action + ", searchPagination=" + this.searchPagination + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$u;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$u, reason: from toString */
    public static final /* data */ class LoyaltyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public LoyaltyInfo(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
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
            if (!(other instanceof LoyaltyInfo)) {
                return false;
            }
            LoyaltyInfo loyaltyInfo = (LoyaltyInfo) other;
            return Intrinsics.m123810e(this.__typename, loyaltyInfo.__typename) && Intrinsics.m123810e(this.carPhrase, loyaltyInfo.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyInfo(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$v;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$v, reason: from toString */
    public static final /* data */ class MakeModelDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public MakeModelDisclaimer(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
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
            if (!(other instanceof MakeModelDisclaimer)) {
                return false;
            }
            MakeModelDisclaimer makeModelDisclaimer = (MakeModelDisclaimer) other;
            return Intrinsics.m123810e(this.__typename, makeModelDisclaimer.__typename) && Intrinsics.m123810e(this.carPhrase, makeModelDisclaimer.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "MakeModelDisclaimer(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$w;", "", "", "__typename", "Ltl/n1;", "carMap", "<init>", "(Ljava/lang/String;Ltl/n1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/n1;", "()Ltl/n1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$w, reason: from toString */
    public static final /* data */ class Map {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarMap carMap;

        public Map(@NotNull String __typename, @NotNull CarMap carMap) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carMap, "carMap");
            this.__typename = __typename;
            this.carMap = carMap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarMap getCarMap() {
            return this.carMap;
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
            return Intrinsics.m123810e(this.__typename, map.__typename) && Intrinsics.m123810e(this.carMap, map.carMap);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Map(__typename=" + this.__typename + ", carMap=" + this.carMap + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$x;", "", "", "__typename", "Ltl/z8;", "multiItemPickUpDropOffMessage", "<init>", "(Ljava/lang/String;Ltl/z8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/z8;", "()Ltl/z8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$x, reason: from toString */
    public static final /* data */ class MultiItemPickUpDropOffMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage;

        public MultiItemPickUpDropOffMessage(@NotNull String __typename, @NotNull tl.MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(multiItemPickUpDropOffMessage, "multiItemPickUpDropOffMessage");
            this.__typename = __typename;
            this.multiItemPickUpDropOffMessage = multiItemPickUpDropOffMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.MultiItemPickUpDropOffMessage getMultiItemPickUpDropOffMessage() {
            return this.multiItemPickUpDropOffMessage;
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
            if (!(other instanceof MultiItemPickUpDropOffMessage)) {
                return false;
            }
            MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage = (MultiItemPickUpDropOffMessage) other;
            return Intrinsics.m123810e(this.__typename, multiItemPickUpDropOffMessage.__typename) && Intrinsics.m123810e(this.multiItemPickUpDropOffMessage, multiItemPickUpDropOffMessage.multiItemPickUpDropOffMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.multiItemPickUpDropOffMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItemPickUpDropOffMessage(__typename=" + this.__typename + ", multiItemPickUpDropOffMessage=" + this.multiItemPickUpDropOffMessage + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$y;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$y, reason: from toString */
    public static final /* data */ class RecommendedSortDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public RecommendedSortDisclaimer(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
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
            if (!(other instanceof RecommendedSortDisclaimer)) {
                return false;
            }
            RecommendedSortDisclaimer recommendedSortDisclaimer = (RecommendedSortDisclaimer) other;
            return Intrinsics.m123810e(this.__typename, recommendedSortDisclaimer.__typename) && Intrinsics.m123810e(this.carPhrase, recommendedSortDisclaimer.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommendedSortDisclaimer(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarsSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/g$z;", "", "", "__typename", "Ltl/j1;", "carDisclaimerDialog", "<init>", "(Ljava/lang/String;Ltl/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j1;", "()Ltl/j1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.g$z, reason: from toString */
    public static final /* data */ class RecommendedSortExplanation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDisclaimerDialog carDisclaimerDialog;

        public RecommendedSortExplanation(@NotNull String __typename, @NotNull CarDisclaimerDialog carDisclaimerDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carDisclaimerDialog, "carDisclaimerDialog");
            this.__typename = __typename;
            this.carDisclaimerDialog = carDisclaimerDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDisclaimerDialog getCarDisclaimerDialog() {
            return this.carDisclaimerDialog;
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
            if (!(other instanceof RecommendedSortExplanation)) {
                return false;
            }
            RecommendedSortExplanation recommendedSortExplanation = (RecommendedSortExplanation) other;
            return Intrinsics.m123810e(this.__typename, recommendedSortExplanation.__typename) && Intrinsics.m123810e(this.carDisclaimerDialog, recommendedSortExplanation.carDisclaimerDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carDisclaimerDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommendedSortExplanation(__typename=" + this.__typename + ", carDisclaimerDialog=" + this.carDisclaimerDialog + ")";
        }
    }

    public CarsSearchResultsQuery(@NotNull ContextInput context, @NotNull PrimaryCarCriteriaInput primaryCarSearchCriteria, @NotNull ShoppingSearchCriteriaInput shoppingCarSearchCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<Boolean> includeSortAndFilterSignals) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryCarSearchCriteria, "primaryCarSearchCriteria");
        Intrinsics.checkNotNullParameter(shoppingCarSearchCriteria, "shoppingCarSearchCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(includeSortAndFilterSignals, "includeSortAndFilterSignals");
        this.context = context;
        this.primaryCarSearchCriteria = primaryCarSearchCriteria;
        this.shoppingCarSearchCriteria = shoppingCarSearchCriteria;
        this.shoppingContext = shoppingContext;
        this.includeSortAndFilterSignals = includeSortAndFilterSignals;
    }

    /* renamed from: b */
    public static /* synthetic */ CarsSearchResultsQuery m205750b(CarsSearchResultsQuery carsSearchResultsQuery, ContextInput contextInput, PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = carsSearchResultsQuery.context;
        }
        if ((i14 & 2) != 0) {
            primaryCarCriteriaInput = carsSearchResultsQuery.primaryCarSearchCriteria;
        }
        if ((i14 & 4) != 0) {
            shoppingSearchCriteriaInput = carsSearchResultsQuery.shoppingCarSearchCriteria;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w0 = carsSearchResultsQuery.shoppingContext;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w02 = carsSearchResultsQuery.includeSortAndFilterSignals;
        }
        AbstractC46506w0 abstractC46506w03 = abstractC46506w02;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput;
        return carsSearchResultsQuery.m205751a(contextInput, primaryCarCriteriaInput, shoppingSearchCriteriaInput2, abstractC46506w0, abstractC46506w03);
    }

    @NotNull
    /* renamed from: a */
    public final CarsSearchResultsQuery m205751a(@NotNull ContextInput context, @NotNull PrimaryCarCriteriaInput primaryCarSearchCriteria, @NotNull ShoppingSearchCriteriaInput shoppingCarSearchCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<Boolean> includeSortAndFilterSignals) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryCarSearchCriteria, "primaryCarSearchCriteria");
        Intrinsics.checkNotNullParameter(shoppingCarSearchCriteria, "shoppingCarSearchCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(includeSortAndFilterSignals, "includeSortAndFilterSignals");
        return new CarsSearchResultsQuery(context, primaryCarSearchCriteria, shoppingCarSearchCriteria, shoppingContext, includeSortAndFilterSignals);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C69126o4.f277178a, false, 1, null);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<Boolean> m205753d() {
        return this.includeSortAndFilterSignals;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m205824a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final PrimaryCarCriteriaInput getPrimaryCarSearchCriteria() {
        return this.primaryCarSearchCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarsSearchResultsQuery)) {
            return false;
        }
        CarsSearchResultsQuery carsSearchResultsQuery = (CarsSearchResultsQuery) other;
        return Intrinsics.m123810e(this.context, carsSearchResultsQuery.context) && Intrinsics.m123810e(this.primaryCarSearchCriteria, carsSearchResultsQuery.primaryCarSearchCriteria) && Intrinsics.m123810e(this.shoppingCarSearchCriteria, carsSearchResultsQuery.shoppingCarSearchCriteria) && Intrinsics.m123810e(this.shoppingContext, carsSearchResultsQuery.shoppingContext) && Intrinsics.m123810e(this.includeSortAndFilterSignals, carsSearchResultsQuery.includeSortAndFilterSignals);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ShoppingSearchCriteriaInput getShoppingCarSearchCriteria() {
        return this.shoppingCarSearchCriteria;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<ShoppingContextInput> m205756g() {
        return this.shoppingContext;
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.primaryCarSearchCriteria.hashCode()) * 31) + this.shoppingCarSearchCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.includeSortAndFilterSignals.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1d60159aee331617ea643ab8b3d81f9e282d3ea847e74d253f2ebf242a195f52";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "carsSearchResults";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C78016c.f319574a.m245171a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C69072f5.f277018a.m216037a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CarsSearchResultsQuery(context=" + this.context + ", primaryCarSearchCriteria=" + this.primaryCarSearchCriteria + ", shoppingCarSearchCriteria=" + this.shoppingCarSearchCriteria + ", shoppingContext=" + this.shoppingContext + ", includeSortAndFilterSignals=" + this.includeSortAndFilterSignals + ")";
    }

    public /* synthetic */ CarsSearchResultsQuery(ContextInput contextInput, PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, primaryCarCriteriaInput, shoppingSearchCriteriaInput, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
