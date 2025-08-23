package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import er.FlightSelectableBaggageAncillaryOptionFragment;
import ge.EgdsSpannableText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBaggageRadioButtonFragment.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001e\u001c% #/B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b \u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b#\u0010,R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lmp/q3;", "Lma/m0;", "Lmp/q3$b;", PillElement.JSON_PROPERTY_LABEL, "Lmp/q3$d;", "subLabel", "Lmp/q3$c;", "radioButton", "Lmp/q3$e;", "weightLabel", "Lmp/q3$f;", "weightSubLabel", "", "Lmp/q3$a;", "egcsOnClickAnalytics", "<init>", "(Lmp/q3$b;Lmp/q3$d;Lmp/q3$c;Lmp/q3$e;Lmp/q3$f;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmp/q3$b;", "b", "()Lmp/q3$b;", "e", "Lmp/q3$d;", "()Lmp/q3$d;", PhoneLaunchActivity.TAG, "Lmp/q3$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmp/q3$c;", "g", "Lmp/q3$e;", "()Lmp/q3$e;", "h", "Lmp/q3$f;", "()Lmp/q3$f;", "i", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.q3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBaggageRadioButtonFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Label label;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SubLabel subLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final RadioButton radioButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final WeightLabel weightLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final WeightSubLabel weightSubLabel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsOnClickAnalytic> egcsOnClickAnalytics;

    /* compiled from: FlightsBaggageRadioButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/q3$a;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.q3$a, reason: from toString */
    public static final /* data */ class EgcsOnClickAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment;

        public EgcsOnClickAnalytic(@NotNull String __typename, @NotNull FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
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
            if (!(other instanceof EgcsOnClickAnalytic)) {
                return false;
            }
            EgcsOnClickAnalytic egcsOnClickAnalytic = (EgcsOnClickAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egcsOnClickAnalytic.__typename) && Intrinsics.m123810e(this.flightsClickStreamAnalyticsFragment, egcsOnClickAnalytic.flightsClickStreamAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClickStreamAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgcsOnClickAnalytic(__typename=" + this.__typename + ", flightsClickStreamAnalyticsFragment=" + this.flightsClickStreamAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageRadioButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/q3$b;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.q3$b, reason: from toString */
    public static final /* data */ class Label {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public Label(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            return Intrinsics.m123810e(this.__typename, label.__typename) && Intrinsics.m123810e(this.egdsSpannableText, label.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Label(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: FlightsBaggageRadioButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/q3$c;", "", "", "__typename", "Ler/d;", "flightSelectableBaggageAncillaryOptionFragment", "<init>", "(Ljava/lang/String;Ler/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/d;", "()Ler/d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.q3$c, reason: from toString */
    public static final /* data */ class RadioButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment;

        public RadioButton(@NotNull String __typename, FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightSelectableBaggageAncillaryOptionFragment = flightSelectableBaggageAncillaryOptionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightSelectableBaggageAncillaryOptionFragment getFlightSelectableBaggageAncillaryOptionFragment() {
            return this.flightSelectableBaggageAncillaryOptionFragment;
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
            if (!(other instanceof RadioButton)) {
                return false;
            }
            RadioButton radioButton = (RadioButton) other;
            return Intrinsics.m123810e(this.__typename, radioButton.__typename) && Intrinsics.m123810e(this.flightSelectableBaggageAncillaryOptionFragment, radioButton.flightSelectableBaggageAncillaryOptionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment = this.flightSelectableBaggageAncillaryOptionFragment;
            return iHashCode + (flightSelectableBaggageAncillaryOptionFragment == null ? 0 : flightSelectableBaggageAncillaryOptionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "RadioButton(__typename=" + this.__typename + ", flightSelectableBaggageAncillaryOptionFragment=" + this.flightSelectableBaggageAncillaryOptionFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageRadioButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/q3$d;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.q3$d, reason: from toString */
    public static final /* data */ class SubLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public SubLabel(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            return Intrinsics.m123810e(this.__typename, subLabel.__typename) && Intrinsics.m123810e(this.egdsSpannableText, subLabel.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubLabel(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: FlightsBaggageRadioButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/q3$e;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.q3$e, reason: from toString */
    public static final /* data */ class WeightLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public WeightLabel(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof WeightLabel)) {
                return false;
            }
            WeightLabel weightLabel = (WeightLabel) other;
            return Intrinsics.m123810e(this.__typename, weightLabel.__typename) && Intrinsics.m123810e(this.egdsSpannableText, weightLabel.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "WeightLabel(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: FlightsBaggageRadioButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/q3$f;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.q3$f, reason: from toString */
    public static final /* data */ class WeightSubLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public WeightSubLabel(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof WeightSubLabel)) {
                return false;
            }
            WeightSubLabel weightSubLabel = (WeightSubLabel) other;
            return Intrinsics.m123810e(this.__typename, weightSubLabel.__typename) && Intrinsics.m123810e(this.egdsSpannableText, weightSubLabel.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "WeightSubLabel(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    public FlightsBaggageRadioButtonFragment(@NotNull Label label, @NotNull SubLabel subLabel, @NotNull RadioButton radioButton, @NotNull WeightLabel weightLabel, WeightSubLabel weightSubLabel, @NotNull List<EgcsOnClickAnalytic> egcsOnClickAnalytics) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(subLabel, "subLabel");
        Intrinsics.checkNotNullParameter(radioButton, "radioButton");
        Intrinsics.checkNotNullParameter(weightLabel, "weightLabel");
        Intrinsics.checkNotNullParameter(egcsOnClickAnalytics, "egcsOnClickAnalytics");
        this.label = label;
        this.subLabel = subLabel;
        this.radioButton = radioButton;
        this.weightLabel = weightLabel;
        this.weightSubLabel = weightSubLabel;
        this.egcsOnClickAnalytics = egcsOnClickAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<EgcsOnClickAnalytic> m166057a() {
        return this.egcsOnClickAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Label getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final RadioButton getRadioButton() {
        return this.radioButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SubLabel getSubLabel() {
        return this.subLabel;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final WeightLabel getWeightLabel() {
        return this.weightLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageRadioButtonFragment)) {
            return false;
        }
        FlightsBaggageRadioButtonFragment flightsBaggageRadioButtonFragment = (FlightsBaggageRadioButtonFragment) other;
        return Intrinsics.m123810e(this.label, flightsBaggageRadioButtonFragment.label) && Intrinsics.m123810e(this.subLabel, flightsBaggageRadioButtonFragment.subLabel) && Intrinsics.m123810e(this.radioButton, flightsBaggageRadioButtonFragment.radioButton) && Intrinsics.m123810e(this.weightLabel, flightsBaggageRadioButtonFragment.weightLabel) && Intrinsics.m123810e(this.weightSubLabel, flightsBaggageRadioButtonFragment.weightSubLabel) && Intrinsics.m123810e(this.egcsOnClickAnalytics, flightsBaggageRadioButtonFragment.egcsOnClickAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final WeightSubLabel getWeightSubLabel() {
        return this.weightSubLabel;
    }

    public int hashCode() {
        int iHashCode = ((((((this.label.hashCode() * 31) + this.subLabel.hashCode()) * 31) + this.radioButton.hashCode()) * 31) + this.weightLabel.hashCode()) * 31;
        WeightSubLabel weightSubLabel = this.weightSubLabel;
        return ((iHashCode + (weightSubLabel == null ? 0 : weightSubLabel.hashCode())) * 31) + this.egcsOnClickAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageRadioButtonFragment(label=" + this.label + ", subLabel=" + this.subLabel + ", radioButton=" + this.radioButton + ", weightLabel=" + this.weightLabel + ", weightSubLabel=" + this.weightSubLabel + ", egcsOnClickAnalytics=" + this.egcsOnClickAnalytics + ")";
    }
}
