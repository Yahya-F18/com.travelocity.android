package p296hp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.tn3;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsIconAndLabelFragment;

/* compiled from: FlightsDetailCoordinateInformationSearch.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001c\u001a ,BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001e\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001a\u0010)R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lhp/b0;", "Lma/m0;", "Lhp/b0$a;", "flightDetailsWarningInfo", "", NotificationMessage.NOTIF_KEY_SUB_TITLE, "", "isLayoverAirport", "Lhp/b0$d;", "titleAndAccessibilityMessage", "Lhp/b0$c;", "terminal", "", "Lhp/b0$b;", "journeyDateTime", "<init>", "(Lhp/b0$a;Ljava/lang/String;ZLhp/b0$d;Lhp/b0$c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lhp/b0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhp/b0$a;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Z", "()Z", "g", "Lhp/b0$d;", "()Lhp/b0$d;", "h", "Lhp/b0$c;", "()Lhp/b0$c;", "i", "Ljava/util/List;", "b", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.b0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsDetailCoordinateInformationSearch implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightDetailsWarningInfo flightDetailsWarningInfo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subtitle;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isLayoverAirport;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TitleAndAccessibilityMessage titleAndAccessibilityMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Terminal terminal;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyDateTime> journeyDateTime;

    /* compiled from: FlightsDetailCoordinateInformationSearch.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/b0$a;", "", "", "__typename", "Lwr/v8;", "flightsIconAndLabelFragment", "<init>", "(Ljava/lang/String;Lwr/v8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/v8;", "()Lwr/v8;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.b0$a, reason: from toString */
    public static final /* data */ class FlightDetailsWarningInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsIconAndLabelFragment flightsIconAndLabelFragment;

        public FlightDetailsWarningInfo(@NotNull String __typename, @NotNull FlightsIconAndLabelFragment flightsIconAndLabelFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsIconAndLabelFragment, "flightsIconAndLabelFragment");
            this.__typename = __typename;
            this.flightsIconAndLabelFragment = flightsIconAndLabelFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsIconAndLabelFragment getFlightsIconAndLabelFragment() {
            return this.flightsIconAndLabelFragment;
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
            if (!(other instanceof FlightDetailsWarningInfo)) {
                return false;
            }
            FlightDetailsWarningInfo flightDetailsWarningInfo = (FlightDetailsWarningInfo) other;
            return Intrinsics.m123810e(this.__typename, flightDetailsWarningInfo.__typename) && Intrinsics.m123810e(this.flightsIconAndLabelFragment, flightDetailsWarningInfo.flightsIconAndLabelFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsIconAndLabelFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightDetailsWarningInfo(__typename=" + this.__typename + ", flightsIconAndLabelFragment=" + this.flightsIconAndLabelFragment + ")";
        }
    }

    /* compiled from: FlightsDetailCoordinateInformationSearch.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/b0$b;", "", "", "__typename", "Lhp/a;", "flightDetailEGDSStylizedText", "<init>", "(Ljava/lang/String;Lhp/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhp/a;", "()Lhp/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.b0$b, reason: from toString */
    public static final /* data */ class JourneyDateTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightDetailEGDSStylizedText flightDetailEGDSStylizedText;

        public JourneyDateTime(@NotNull String __typename, @NotNull FlightDetailEGDSStylizedText flightDetailEGDSStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightDetailEGDSStylizedText, "flightDetailEGDSStylizedText");
            this.__typename = __typename;
            this.flightDetailEGDSStylizedText = flightDetailEGDSStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightDetailEGDSStylizedText getFlightDetailEGDSStylizedText() {
            return this.flightDetailEGDSStylizedText;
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
            if (!(other instanceof JourneyDateTime)) {
                return false;
            }
            JourneyDateTime journeyDateTime = (JourneyDateTime) other;
            return Intrinsics.m123810e(this.__typename, journeyDateTime.__typename) && Intrinsics.m123810e(this.flightDetailEGDSStylizedText, journeyDateTime.flightDetailEGDSStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightDetailEGDSStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyDateTime(__typename=" + this.__typename + ", flightDetailEGDSStylizedText=" + this.flightDetailEGDSStylizedText + ")";
        }
    }

    /* compiled from: FlightsDetailCoordinateInformationSearch.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhp/b0$c;", "", "", "__typename", "Lhp/d1;", "flightsDetailEGDSPlainText", "<init>", "(Ljava/lang/String;Lhp/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhp/d1;", "()Lhp/d1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.b0$c, reason: from toString */
    public static final /* data */ class Terminal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailEGDSPlainText flightsDetailEGDSPlainText;

        public Terminal(@NotNull String __typename, @NotNull FlightsDetailEGDSPlainText flightsDetailEGDSPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailEGDSPlainText, "flightsDetailEGDSPlainText");
            this.__typename = __typename;
            this.flightsDetailEGDSPlainText = flightsDetailEGDSPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailEGDSPlainText getFlightsDetailEGDSPlainText() {
            return this.flightsDetailEGDSPlainText;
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
            if (!(other instanceof Terminal)) {
                return false;
            }
            Terminal terminal = (Terminal) other;
            return Intrinsics.m123810e(this.__typename, terminal.__typename) && Intrinsics.m123810e(this.flightsDetailEGDSPlainText, terminal.flightsDetailEGDSPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailEGDSPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Terminal(__typename=" + this.__typename + ", flightsDetailEGDSPlainText=" + this.flightsDetailEGDSPlainText + ")";
        }
    }

    /* compiled from: FlightsDetailCoordinateInformationSearch.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lhp/b0$d;", "", "", "flightsMessageAndAccessibilityA11yMessage", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/tn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/tn3;", "()Lmd0/tn3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp.b0$d, reason: from toString */
    public static final /* data */ class TitleAndAccessibilityMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String flightsMessageAndAccessibilityA11yMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final tn3 weight;

        public TitleAndAccessibilityMessage(@NotNull String flightsMessageAndAccessibilityA11yMessage, @NotNull String text, tn3 tn3Var) {
            Intrinsics.checkNotNullParameter(flightsMessageAndAccessibilityA11yMessage, "flightsMessageAndAccessibilityA11yMessage");
            Intrinsics.checkNotNullParameter(text, "text");
            this.flightsMessageAndAccessibilityA11yMessage = flightsMessageAndAccessibilityA11yMessage;
            this.text = text;
            this.weight = tn3Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getFlightsMessageAndAccessibilityA11yMessage() {
            return this.flightsMessageAndAccessibilityA11yMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: c, reason: from getter */
        public final tn3 getWeight() {
            return this.weight;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TitleAndAccessibilityMessage)) {
                return false;
            }
            TitleAndAccessibilityMessage titleAndAccessibilityMessage = (TitleAndAccessibilityMessage) other;
            return Intrinsics.m123810e(this.flightsMessageAndAccessibilityA11yMessage, titleAndAccessibilityMessage.flightsMessageAndAccessibilityA11yMessage) && Intrinsics.m123810e(this.text, titleAndAccessibilityMessage.text) && this.weight == titleAndAccessibilityMessage.weight;
        }

        public int hashCode() {
            int iHashCode = ((this.flightsMessageAndAccessibilityA11yMessage.hashCode() * 31) + this.text.hashCode()) * 31;
            tn3 tn3Var = this.weight;
            return iHashCode + (tn3Var == null ? 0 : tn3Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "TitleAndAccessibilityMessage(flightsMessageAndAccessibilityA11yMessage=" + this.flightsMessageAndAccessibilityA11yMessage + ", text=" + this.text + ", weight=" + this.weight + ")";
        }
    }

    public FlightsDetailCoordinateInformationSearch(FlightDetailsWarningInfo flightDetailsWarningInfo, @NotNull String subtitle, boolean z14, @NotNull TitleAndAccessibilityMessage titleAndAccessibilityMessage, Terminal terminal, @NotNull List<JourneyDateTime> journeyDateTime) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(titleAndAccessibilityMessage, "titleAndAccessibilityMessage");
        Intrinsics.checkNotNullParameter(journeyDateTime, "journeyDateTime");
        this.flightDetailsWarningInfo = flightDetailsWarningInfo;
        this.subtitle = subtitle;
        this.isLayoverAirport = z14;
        this.titleAndAccessibilityMessage = titleAndAccessibilityMessage;
        this.terminal = terminal;
        this.journeyDateTime = journeyDateTime;
    }

    /* renamed from: a, reason: from getter */
    public final FlightDetailsWarningInfo getFlightDetailsWarningInfo() {
        return this.flightDetailsWarningInfo;
    }

    @NotNull
    /* renamed from: b */
    public final List<JourneyDateTime> m96439b() {
        return this.journeyDateTime;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: d, reason: from getter */
    public final Terminal getTerminal() {
        return this.terminal;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TitleAndAccessibilityMessage getTitleAndAccessibilityMessage() {
        return this.titleAndAccessibilityMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailCoordinateInformationSearch)) {
            return false;
        }
        FlightsDetailCoordinateInformationSearch flightsDetailCoordinateInformationSearch = (FlightsDetailCoordinateInformationSearch) other;
        return Intrinsics.m123810e(this.flightDetailsWarningInfo, flightsDetailCoordinateInformationSearch.flightDetailsWarningInfo) && Intrinsics.m123810e(this.subtitle, flightsDetailCoordinateInformationSearch.subtitle) && this.isLayoverAirport == flightsDetailCoordinateInformationSearch.isLayoverAirport && Intrinsics.m123810e(this.titleAndAccessibilityMessage, flightsDetailCoordinateInformationSearch.titleAndAccessibilityMessage) && Intrinsics.m123810e(this.terminal, flightsDetailCoordinateInformationSearch.terminal) && Intrinsics.m123810e(this.journeyDateTime, flightsDetailCoordinateInformationSearch.journeyDateTime);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsLayoverAirport() {
        return this.isLayoverAirport;
    }

    public int hashCode() {
        FlightDetailsWarningInfo flightDetailsWarningInfo = this.flightDetailsWarningInfo;
        int iHashCode = (((((((flightDetailsWarningInfo == null ? 0 : flightDetailsWarningInfo.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.isLayoverAirport)) * 31) + this.titleAndAccessibilityMessage.hashCode()) * 31;
        Terminal terminal = this.terminal;
        return ((iHashCode + (terminal != null ? terminal.hashCode() : 0)) * 31) + this.journeyDateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsDetailCoordinateInformationSearch(flightDetailsWarningInfo=" + this.flightDetailsWarningInfo + ", subtitle=" + this.subtitle + ", isLayoverAirport=" + this.isLayoverAirport + ", titleAndAccessibilityMessage=" + this.titleAndAccessibilityMessage + ", terminal=" + this.terminal + ", journeyDateTime=" + this.journeyDateTime + ")";
    }
}
