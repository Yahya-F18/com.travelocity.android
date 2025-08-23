package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsTextWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC46789an;
import md0.v11;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;

/* compiled from: FlightSelectableBaggageCardFragment.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001:\b%'-4*:2ABu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b2\u00107R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b8\u0010ER\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b%\u0010H¨\u0006I"}, m122960d2 = {"Lmp/k0;", "Lma/m0;", "", "enabled", "Lmp/k0$d;", IconElement.JSON_PROPERTY_ICON, "Lmp/k0$e;", PillElement.JSON_PROPERTY_LABEL, "Lmp/k0$g;", "subLabel", "Lmp/k0$a;", "ancillaryApplicability", "Lmp/k0$f;", "selectableBaggageAncillary", "Lmp/k0$b;", "bagSelectionExpando", "Lmp/k0$h;", "weightSelectionRadioGroup", "Lmd0/an;", "baggageType", "Lmd0/v11;", "theme", "", "Lmp/k0$c;", "egcsDisplayAnalytics", "<init>", "(ZLmp/k0$d;Lmp/k0$e;Lmp/k0$g;Lmp/k0$a;Lmp/k0$f;Lmp/k0$b;Lmp/k0$h;Lmd0/an;Lmd0/v11;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", "e", "()Z", "Lmp/k0$d;", PhoneLaunchActivity.TAG, "()Lmp/k0$d;", "Lmp/k0$e;", "g", "()Lmp/k0$e;", "Lmp/k0$g;", "i", "()Lmp/k0$g;", "h", "Lmp/k0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmp/k0$a;", "Lmp/k0$f;", "()Lmp/k0$f;", "j", "Lmp/k0$b;", "b", "()Lmp/k0$b;", "k", "Lmp/k0$h;", "()Lmp/k0$h;", "l", "Lmd0/an;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/an;", "m", "Lmd0/v11;", "()Lmd0/v11;", "n", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.k0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightSelectableBaggageCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Label label;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SubLabel subLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final AncillaryApplicability ancillaryApplicability;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final SelectableBaggageAncillary selectableBaggageAncillary;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final BagSelectionExpando bagSelectionExpando;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final WeightSelectionRadioGroup weightSelectionRadioGroup;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC46789an baggageType;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final v11 theme;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsDisplayAnalytic> egcsDisplayAnalytics;

    /* compiled from: FlightSelectableBaggageCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/k0$a;", "", "", "__typename", "Lmp/h0;", "flightBagsGraphicTextFragment", "<init>", "(Ljava/lang/String;Lmp/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/h0;", "()Lmp/h0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.k0$a, reason: from toString */
    public static final /* data */ class AncillaryApplicability {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightBagsGraphicTextFragment flightBagsGraphicTextFragment;

        public AncillaryApplicability(@NotNull String __typename, @NotNull FlightBagsGraphicTextFragment flightBagsGraphicTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightBagsGraphicTextFragment, "flightBagsGraphicTextFragment");
            this.__typename = __typename;
            this.flightBagsGraphicTextFragment = flightBagsGraphicTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightBagsGraphicTextFragment getFlightBagsGraphicTextFragment() {
            return this.flightBagsGraphicTextFragment;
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
            if (!(other instanceof AncillaryApplicability)) {
                return false;
            }
            AncillaryApplicability ancillaryApplicability = (AncillaryApplicability) other;
            return Intrinsics.m123810e(this.__typename, ancillaryApplicability.__typename) && Intrinsics.m123810e(this.flightBagsGraphicTextFragment, ancillaryApplicability.flightBagsGraphicTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightBagsGraphicTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AncillaryApplicability(__typename=" + this.__typename + ", flightBagsGraphicTextFragment=" + this.flightBagsGraphicTextFragment + ")";
        }
    }

    /* compiled from: FlightSelectableBaggageCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/k0$b;", "", "", "__typename", "Lmp/c0;", "eGDSExpandoFragment", "<init>", "(Ljava/lang/String;Lmp/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/c0;", "()Lmp/c0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.k0$b, reason: from toString */
    public static final /* data */ class BagSelectionExpando {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSExpandoFragment eGDSExpandoFragment;

        public BagSelectionExpando(@NotNull String __typename, @NotNull EGDSExpandoFragment eGDSExpandoFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSExpandoFragment, "eGDSExpandoFragment");
            this.__typename = __typename;
            this.eGDSExpandoFragment = eGDSExpandoFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSExpandoFragment getEGDSExpandoFragment() {
            return this.eGDSExpandoFragment;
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
            if (!(other instanceof BagSelectionExpando)) {
                return false;
            }
            BagSelectionExpando bagSelectionExpando = (BagSelectionExpando) other;
            return Intrinsics.m123810e(this.__typename, bagSelectionExpando.__typename) && Intrinsics.m123810e(this.eGDSExpandoFragment, bagSelectionExpando.eGDSExpandoFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSExpandoFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BagSelectionExpando(__typename=" + this.__typename + ", eGDSExpandoFragment=" + this.eGDSExpandoFragment + ")";
        }
    }

    /* compiled from: FlightSelectableBaggageCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/k0$c;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.k0$c, reason: from toString */
    public static final /* data */ class EgcsDisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment;

        public EgcsDisplayAnalytic(@NotNull String __typename, @NotNull FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClickStreamAnalyticsFragment, "flightsClickStreamAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClickStreamAnalyticsFragment = flightsClickStreamAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClickStreamAnalyticsFragment getFlightsClickStreamAnalyticsFragment() {
            return this.flightsClickStreamAnalyticsFragment;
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
            if (!(other instanceof EgcsDisplayAnalytic)) {
                return false;
            }
            EgcsDisplayAnalytic egcsDisplayAnalytic = (EgcsDisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egcsDisplayAnalytic.__typename) && Intrinsics.m123810e(this.flightsClickStreamAnalyticsFragment, egcsDisplayAnalytic.flightsClickStreamAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClickStreamAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgcsDisplayAnalytic(__typename=" + this.__typename + ", flightsClickStreamAnalyticsFragment=" + this.flightsClickStreamAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightSelectableBaggageCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/k0$d;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.k0$d, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public Icon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.iconFragment, icon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: FlightSelectableBaggageCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/k0$e;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.k0$e, reason: from toString */
    public static final /* data */ class Label {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public Label(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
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
            if (!(other instanceof Label)) {
                return false;
            }
            Label label = (Label) other;
            return Intrinsics.m123810e(this.__typename, label.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, label.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "Label(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: FlightSelectableBaggageCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/k0$f;", "", "", "__typename", "Lmp/m2;", "flightsBaggageCheckboxFragment", "<init>", "(Ljava/lang/String;Lmp/m2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/m2;", "()Lmp/m2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.k0$f, reason: from toString */
    public static final /* data */ class SelectableBaggageAncillary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBaggageCheckboxFragment flightsBaggageCheckboxFragment;

        public SelectableBaggageAncillary(@NotNull String __typename, @NotNull FlightsBaggageCheckboxFragment flightsBaggageCheckboxFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBaggageCheckboxFragment, "flightsBaggageCheckboxFragment");
            this.__typename = __typename;
            this.flightsBaggageCheckboxFragment = flightsBaggageCheckboxFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBaggageCheckboxFragment getFlightsBaggageCheckboxFragment() {
            return this.flightsBaggageCheckboxFragment;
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
            if (!(other instanceof SelectableBaggageAncillary)) {
                return false;
            }
            SelectableBaggageAncillary selectableBaggageAncillary = (SelectableBaggageAncillary) other;
            return Intrinsics.m123810e(this.__typename, selectableBaggageAncillary.__typename) && Intrinsics.m123810e(this.flightsBaggageCheckboxFragment, selectableBaggageAncillary.flightsBaggageCheckboxFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBaggageCheckboxFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectableBaggageAncillary(__typename=" + this.__typename + ", flightsBaggageCheckboxFragment=" + this.flightsBaggageCheckboxFragment + ")";
        }
    }

    /* compiled from: FlightSelectableBaggageCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/k0$g;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.k0$g, reason: from toString */
    public static final /* data */ class SubLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public SubLabel(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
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
            if (!(other instanceof SubLabel)) {
                return false;
            }
            SubLabel subLabel = (SubLabel) other;
            return Intrinsics.m123810e(this.__typename, subLabel.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, subLabel.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubLabel(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: FlightSelectableBaggageCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/k0$h;", "", "", "__typename", "Lmp/y3;", "flightsBaggageRadioButtonGroupFragment", "<init>", "(Ljava/lang/String;Lmp/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/y3;", "()Lmp/y3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.k0$h, reason: from toString */
    public static final /* data */ class WeightSelectionRadioGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment;

        public WeightSelectionRadioGroup(@NotNull String __typename, @NotNull FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBaggageRadioButtonGroupFragment, "flightsBaggageRadioButtonGroupFragment");
            this.__typename = __typename;
            this.flightsBaggageRadioButtonGroupFragment = flightsBaggageRadioButtonGroupFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBaggageRadioButtonGroupFragment getFlightsBaggageRadioButtonGroupFragment() {
            return this.flightsBaggageRadioButtonGroupFragment;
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
            if (!(other instanceof WeightSelectionRadioGroup)) {
                return false;
            }
            WeightSelectionRadioGroup weightSelectionRadioGroup = (WeightSelectionRadioGroup) other;
            return Intrinsics.m123810e(this.__typename, weightSelectionRadioGroup.__typename) && Intrinsics.m123810e(this.flightsBaggageRadioButtonGroupFragment, weightSelectionRadioGroup.flightsBaggageRadioButtonGroupFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBaggageRadioButtonGroupFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "WeightSelectionRadioGroup(__typename=" + this.__typename + ", flightsBaggageRadioButtonGroupFragment=" + this.flightsBaggageRadioButtonGroupFragment + ")";
        }
    }

    public FlightSelectableBaggageCardFragment(boolean z14, Icon icon, Label label, SubLabel subLabel, AncillaryApplicability ancillaryApplicability, SelectableBaggageAncillary selectableBaggageAncillary, BagSelectionExpando bagSelectionExpando, WeightSelectionRadioGroup weightSelectionRadioGroup, @NotNull EnumC46789an baggageType, v11 v11Var, @NotNull List<EgcsDisplayAnalytic> egcsDisplayAnalytics) {
        Intrinsics.checkNotNullParameter(baggageType, "baggageType");
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytics, "egcsDisplayAnalytics");
        this.enabled = z14;
        this.icon = icon;
        this.label = label;
        this.subLabel = subLabel;
        this.ancillaryApplicability = ancillaryApplicability;
        this.selectableBaggageAncillary = selectableBaggageAncillary;
        this.bagSelectionExpando = bagSelectionExpando;
        this.weightSelectionRadioGroup = weightSelectionRadioGroup;
        this.baggageType = baggageType;
        this.theme = v11Var;
        this.egcsDisplayAnalytics = egcsDisplayAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final AncillaryApplicability getAncillaryApplicability() {
        return this.ancillaryApplicability;
    }

    /* renamed from: b, reason: from getter */
    public final BagSelectionExpando getBagSelectionExpando() {
        return this.bagSelectionExpando;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC46789an getBaggageType() {
        return this.baggageType;
    }

    @NotNull
    /* renamed from: d */
    public final List<EgcsDisplayAnalytic> m165893d() {
        return this.egcsDisplayAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSelectableBaggageCardFragment)) {
            return false;
        }
        FlightSelectableBaggageCardFragment flightSelectableBaggageCardFragment = (FlightSelectableBaggageCardFragment) other;
        return this.enabled == flightSelectableBaggageCardFragment.enabled && Intrinsics.m123810e(this.icon, flightSelectableBaggageCardFragment.icon) && Intrinsics.m123810e(this.label, flightSelectableBaggageCardFragment.label) && Intrinsics.m123810e(this.subLabel, flightSelectableBaggageCardFragment.subLabel) && Intrinsics.m123810e(this.ancillaryApplicability, flightSelectableBaggageCardFragment.ancillaryApplicability) && Intrinsics.m123810e(this.selectableBaggageAncillary, flightSelectableBaggageCardFragment.selectableBaggageAncillary) && Intrinsics.m123810e(this.bagSelectionExpando, flightSelectableBaggageCardFragment.bagSelectionExpando) && Intrinsics.m123810e(this.weightSelectionRadioGroup, flightSelectableBaggageCardFragment.weightSelectionRadioGroup) && this.baggageType == flightSelectableBaggageCardFragment.baggageType && this.theme == flightSelectableBaggageCardFragment.theme && Intrinsics.m123810e(this.egcsDisplayAnalytics, flightSelectableBaggageCardFragment.egcsDisplayAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: g, reason: from getter */
    public final Label getLabel() {
        return this.label;
    }

    /* renamed from: h, reason: from getter */
    public final SelectableBaggageAncillary getSelectableBaggageAncillary() {
        return this.selectableBaggageAncillary;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Label label = this.label;
        int iHashCode3 = (iHashCode2 + (label == null ? 0 : label.hashCode())) * 31;
        SubLabel subLabel = this.subLabel;
        int iHashCode4 = (iHashCode3 + (subLabel == null ? 0 : subLabel.hashCode())) * 31;
        AncillaryApplicability ancillaryApplicability = this.ancillaryApplicability;
        int iHashCode5 = (iHashCode4 + (ancillaryApplicability == null ? 0 : ancillaryApplicability.hashCode())) * 31;
        SelectableBaggageAncillary selectableBaggageAncillary = this.selectableBaggageAncillary;
        int iHashCode6 = (iHashCode5 + (selectableBaggageAncillary == null ? 0 : selectableBaggageAncillary.hashCode())) * 31;
        BagSelectionExpando bagSelectionExpando = this.bagSelectionExpando;
        int iHashCode7 = (iHashCode6 + (bagSelectionExpando == null ? 0 : bagSelectionExpando.hashCode())) * 31;
        WeightSelectionRadioGroup weightSelectionRadioGroup = this.weightSelectionRadioGroup;
        int iHashCode8 = (((iHashCode7 + (weightSelectionRadioGroup == null ? 0 : weightSelectionRadioGroup.hashCode())) * 31) + this.baggageType.hashCode()) * 31;
        v11 v11Var = this.theme;
        return ((iHashCode8 + (v11Var != null ? v11Var.hashCode() : 0)) * 31) + this.egcsDisplayAnalytics.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final SubLabel getSubLabel() {
        return this.subLabel;
    }

    /* renamed from: j, reason: from getter */
    public final v11 getTheme() {
        return this.theme;
    }

    /* renamed from: k, reason: from getter */
    public final WeightSelectionRadioGroup getWeightSelectionRadioGroup() {
        return this.weightSelectionRadioGroup;
    }

    @NotNull
    public String toString() {
        return "FlightSelectableBaggageCardFragment(enabled=" + this.enabled + ", icon=" + this.icon + ", label=" + this.label + ", subLabel=" + this.subLabel + ", ancillaryApplicability=" + this.ancillaryApplicability + ", selectableBaggageAncillary=" + this.selectableBaggageAncillary + ", bagSelectionExpando=" + this.bagSelectionExpando + ", weightSelectionRadioGroup=" + this.weightSelectionRadioGroup + ", baggageType=" + this.baggageType + ", theme=" + this.theme + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ")";
    }
}
