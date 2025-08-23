package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsNavigateToDetailsAction;

/* compiled from: ClientActionFragment.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010\u001fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b3\u00105\u001a\u0004\b1\u00106R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b<\u0010>\u001a\u0004\b7\u0010?R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b-\u0010BR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b*\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b(\u0010HR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b+\u0010KR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b@\u0010N¨\u0006O"}, m122960d2 = {"Llq/j;", "Lma/m0;", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Llq/j$a;", "analyticsList", "Llq/oe;", "flightsResourceLinkActionFragment", "Llq/ke;", "flightsRedirectOrDialogFragment", "Llq/lf;", "flightsSelectionActionFragment", "Llq/bg;", "insuranceCriteriaFragment", "Llq/hf;", "flightsSearchCriteriaChangeAction", "Lwr/ua;", "flightsNavigateToDetailsAction", "Lwr/h4;", "flightsBoundNavigationAction", "Llq/f4;", "flightsClickActionFragment", "Llq/x4;", "flightsDialogCloseActionFragment", "Llq/eg;", "multiItemSelectProducts", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Llq/oe;Llq/ke;Llq/lf;Llq/bg;Llq/hf;Lwr/ua;Lwr/h4;Llq/f4;Llq/x4;Llq/eg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "m", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "g", "Llq/oe;", "h", "()Llq/oe;", "Llq/ke;", "()Llq/ke;", "i", "Llq/lf;", "j", "()Llq/lf;", "Llq/bg;", "k", "()Llq/bg;", "Llq/hf;", "()Llq/hf;", "l", "Lwr/ua;", "()Lwr/ua;", "Lwr/h4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/h4;", "n", "Llq/f4;", "()Llq/f4;", "o", "Llq/x4;", "()Llq/x4;", "p", "Llq/eg;", "()Llq/eg;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.j, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ClientActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AnalyticsList> analyticsList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsResourceLinkActionFragment flightsResourceLinkActionFragment;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsRedirectOrDialogFragment flightsRedirectOrDialogFragment;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final FlightsSelectionActionFragment flightsSelectionActionFragment;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final InsuranceCriteriaFragment insuranceCriteriaFragment;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final FlightsSearchCriteriaChangeAction flightsSearchCriteriaChangeAction;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final FlightsNavigateToDetailsAction flightsNavigateToDetailsAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final FlightsBoundNavigationAction flightsBoundNavigationAction;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final FlightsClickActionFragment flightsClickActionFragment;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final FlightsDialogCloseActionFragment flightsDialogCloseActionFragment;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final MultiItemSelectProducts multiItemSelectProducts;

    /* compiled from: ClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/j$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.j$a, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public AnalyticsList(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof AnalyticsList)) {
                return false;
            }
            AnalyticsList analyticsList = (AnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analyticsList.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public ClientActionFragment(@NotNull String __typename, String str, @NotNull List<AnalyticsList> analyticsList, FlightsResourceLinkActionFragment c44842oe, FlightsRedirectOrDialogFragment c44763ke, FlightsSelectionActionFragment flightsSelectionActionFragment, InsuranceCriteriaFragment insuranceCriteriaFragment, FlightsSearchCriteriaChangeAction c44705hf, FlightsNavigateToDetailsAction flightsNavigateToDetailsAction, FlightsBoundNavigationAction flightsBoundNavigationAction, FlightsClickActionFragment flightsClickActionFragment, FlightsDialogCloseActionFragment flightsDialogCloseActionFragment, MultiItemSelectProducts c44646eg) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        this.__typename = __typename;
        this.accessibility = str;
        this.analyticsList = analyticsList;
        this.flightsResourceLinkActionFragment = c44842oe;
        this.flightsRedirectOrDialogFragment = c44763ke;
        this.flightsSelectionActionFragment = flightsSelectionActionFragment;
        this.insuranceCriteriaFragment = insuranceCriteriaFragment;
        this.flightsSearchCriteriaChangeAction = c44705hf;
        this.flightsNavigateToDetailsAction = flightsNavigateToDetailsAction;
        this.flightsBoundNavigationAction = flightsBoundNavigationAction;
        this.flightsClickActionFragment = flightsClickActionFragment;
        this.flightsDialogCloseActionFragment = flightsDialogCloseActionFragment;
        this.multiItemSelectProducts = c44646eg;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<AnalyticsList> m140951b() {
        return this.analyticsList;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsBoundNavigationAction getFlightsBoundNavigationAction() {
        return this.flightsBoundNavigationAction;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsClickActionFragment getFlightsClickActionFragment() {
        return this.flightsClickActionFragment;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsDialogCloseActionFragment getFlightsDialogCloseActionFragment() {
        return this.flightsDialogCloseActionFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientActionFragment)) {
            return false;
        }
        ClientActionFragment clientActionFragment = (ClientActionFragment) other;
        return Intrinsics.m123810e(this.__typename, clientActionFragment.__typename) && Intrinsics.m123810e(this.accessibility, clientActionFragment.accessibility) && Intrinsics.m123810e(this.analyticsList, clientActionFragment.analyticsList) && Intrinsics.m123810e(this.flightsResourceLinkActionFragment, clientActionFragment.flightsResourceLinkActionFragment) && Intrinsics.m123810e(this.flightsRedirectOrDialogFragment, clientActionFragment.flightsRedirectOrDialogFragment) && Intrinsics.m123810e(this.flightsSelectionActionFragment, clientActionFragment.flightsSelectionActionFragment) && Intrinsics.m123810e(this.insuranceCriteriaFragment, clientActionFragment.insuranceCriteriaFragment) && Intrinsics.m123810e(this.flightsSearchCriteriaChangeAction, clientActionFragment.flightsSearchCriteriaChangeAction) && Intrinsics.m123810e(this.flightsNavigateToDetailsAction, clientActionFragment.flightsNavigateToDetailsAction) && Intrinsics.m123810e(this.flightsBoundNavigationAction, clientActionFragment.flightsBoundNavigationAction) && Intrinsics.m123810e(this.flightsClickActionFragment, clientActionFragment.flightsClickActionFragment) && Intrinsics.m123810e(this.flightsDialogCloseActionFragment, clientActionFragment.flightsDialogCloseActionFragment) && Intrinsics.m123810e(this.multiItemSelectProducts, clientActionFragment.multiItemSelectProducts);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsNavigateToDetailsAction getFlightsNavigateToDetailsAction() {
        return this.flightsNavigateToDetailsAction;
    }

    /* renamed from: g, reason: from getter */
    public final FlightsRedirectOrDialogFragment getFlightsRedirectOrDialogFragment() {
        return this.flightsRedirectOrDialogFragment;
    }

    /* renamed from: h, reason: from getter */
    public final FlightsResourceLinkActionFragment getFlightsResourceLinkActionFragment() {
        return this.flightsResourceLinkActionFragment;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analyticsList.hashCode()) * 31;
        FlightsResourceLinkActionFragment c44842oe = this.flightsResourceLinkActionFragment;
        int iHashCode3 = (iHashCode2 + (c44842oe == null ? 0 : c44842oe.hashCode())) * 31;
        FlightsRedirectOrDialogFragment c44763ke = this.flightsRedirectOrDialogFragment;
        int iHashCode4 = (iHashCode3 + (c44763ke == null ? 0 : c44763ke.hashCode())) * 31;
        FlightsSelectionActionFragment flightsSelectionActionFragment = this.flightsSelectionActionFragment;
        int iHashCode5 = (iHashCode4 + (flightsSelectionActionFragment == null ? 0 : flightsSelectionActionFragment.hashCode())) * 31;
        InsuranceCriteriaFragment insuranceCriteriaFragment = this.insuranceCriteriaFragment;
        int iHashCode6 = (iHashCode5 + (insuranceCriteriaFragment == null ? 0 : insuranceCriteriaFragment.hashCode())) * 31;
        FlightsSearchCriteriaChangeAction c44705hf = this.flightsSearchCriteriaChangeAction;
        int iHashCode7 = (iHashCode6 + (c44705hf == null ? 0 : c44705hf.hashCode())) * 31;
        FlightsNavigateToDetailsAction flightsNavigateToDetailsAction = this.flightsNavigateToDetailsAction;
        int iHashCode8 = (iHashCode7 + (flightsNavigateToDetailsAction == null ? 0 : flightsNavigateToDetailsAction.hashCode())) * 31;
        FlightsBoundNavigationAction flightsBoundNavigationAction = this.flightsBoundNavigationAction;
        int iHashCode9 = (iHashCode8 + (flightsBoundNavigationAction == null ? 0 : flightsBoundNavigationAction.hashCode())) * 31;
        FlightsClickActionFragment flightsClickActionFragment = this.flightsClickActionFragment;
        int iHashCode10 = (iHashCode9 + (flightsClickActionFragment == null ? 0 : flightsClickActionFragment.hashCode())) * 31;
        FlightsDialogCloseActionFragment flightsDialogCloseActionFragment = this.flightsDialogCloseActionFragment;
        int iHashCode11 = (iHashCode10 + (flightsDialogCloseActionFragment == null ? 0 : flightsDialogCloseActionFragment.hashCode())) * 31;
        MultiItemSelectProducts c44646eg = this.multiItemSelectProducts;
        return iHashCode11 + (c44646eg != null ? c44646eg.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final FlightsSearchCriteriaChangeAction getFlightsSearchCriteriaChangeAction() {
        return this.flightsSearchCriteriaChangeAction;
    }

    /* renamed from: j, reason: from getter */
    public final FlightsSelectionActionFragment getFlightsSelectionActionFragment() {
        return this.flightsSelectionActionFragment;
    }

    /* renamed from: k, reason: from getter */
    public final InsuranceCriteriaFragment getInsuranceCriteriaFragment() {
        return this.insuranceCriteriaFragment;
    }

    /* renamed from: l, reason: from getter */
    public final MultiItemSelectProducts getMultiItemSelectProducts() {
        return this.multiItemSelectProducts;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "ClientActionFragment(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", analyticsList=" + this.analyticsList + ", flightsResourceLinkActionFragment=" + this.flightsResourceLinkActionFragment + ", flightsRedirectOrDialogFragment=" + this.flightsRedirectOrDialogFragment + ", flightsSelectionActionFragment=" + this.flightsSelectionActionFragment + ", insuranceCriteriaFragment=" + this.insuranceCriteriaFragment + ", flightsSearchCriteriaChangeAction=" + this.flightsSearchCriteriaChangeAction + ", flightsNavigateToDetailsAction=" + this.flightsNavigateToDetailsAction + ", flightsBoundNavigationAction=" + this.flightsBoundNavigationAction + ", flightsClickActionFragment=" + this.flightsClickActionFragment + ", flightsDialogCloseActionFragment=" + this.flightsDialogCloseActionFragment + ", multiItemSelectProducts=" + this.multiItemSelectProducts + ")";
    }
}
