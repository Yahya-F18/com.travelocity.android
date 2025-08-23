package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.uh1;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsLabelAndLinkFragment;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\f\u0018\u0014\u0019\u001a\u0012\u001b\u001c\u001d\u001e\u001f !B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m122960d2 = {"Llq/r8;", "Lma/m0;", "", "Llq/r8$j;", "journeyParts", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "getJourneyParts$annotations", "()V", "j", PhoneLaunchActivity.TAG, "e", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "l", "b", "g", "k", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.r8, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsJourneyDetails implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyPart> journeyParts;

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0012\u0010\b¨\u0006\u0015"}, m122960d2 = {"Llq/r8$a;", "", "", "durationAndStop", "nextFlightOriginAirport", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getNextFlightOriginAirport$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$a, reason: from toString */
    public static final /* data */ class ConnectionAdditionalInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String durationAndStop;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String nextFlightOriginAirport;

        public ConnectionAdditionalInformation(@NotNull String durationAndStop, String str) {
            Intrinsics.checkNotNullParameter(durationAndStop, "durationAndStop");
            this.durationAndStop = durationAndStop;
            this.nextFlightOriginAirport = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDurationAndStop() {
            return this.durationAndStop;
        }

        /* renamed from: b, reason: from getter */
        public final String getNextFlightOriginAirport() {
            return this.nextFlightOriginAirport;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConnectionAdditionalInformation)) {
                return false;
            }
            ConnectionAdditionalInformation connectionAdditionalInformation = (ConnectionAdditionalInformation) other;
            return Intrinsics.m123810e(this.durationAndStop, connectionAdditionalInformation.durationAndStop) && Intrinsics.m123810e(this.nextFlightOriginAirport, connectionAdditionalInformation.nextFlightOriginAirport);
        }

        public int hashCode() {
            int iHashCode = this.durationAndStop.hashCode() * 31;
            String str = this.nextFlightOriginAirport;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ConnectionAdditionalInformation(durationAndStop=" + this.durationAndStop + ", nextFlightOriginAirport=" + this.nextFlightOriginAirport + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\f¨\u0006\u001f"}, m122960d2 = {"Llq/r8$b;", "", "Llq/r8$g;", IconElement.JSON_PROPERTY_ICON, "", "overnightMessage", "Llq/r8$k;", "titleAndAccessibilityMessage", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(Llq/r8$g;Ljava/lang/String;Llq/r8$k;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/r8$g;", "()Llq/r8$g;", "b", "Ljava/lang/String;", "getOvernightMessage$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llq/r8$k;", "d", "()Llq/r8$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$b, reason: from toString */
    public static final /* data */ class ConnectionArrival {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon1 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String overnightMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TitleAndAccessibilityMessage1 titleAndAccessibilityMessage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subtitle;

        public ConnectionArrival(@NotNull Icon1 icon, String str, @NotNull TitleAndAccessibilityMessage1 titleAndAccessibilityMessage, @NotNull String subtitle) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(titleAndAccessibilityMessage, "titleAndAccessibilityMessage");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.icon = icon;
            this.overnightMessage = str;
            this.titleAndAccessibilityMessage = titleAndAccessibilityMessage;
            this.subtitle = subtitle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final String getOvernightMessage() {
            return this.overnightMessage;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final TitleAndAccessibilityMessage1 getTitleAndAccessibilityMessage() {
            return this.titleAndAccessibilityMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConnectionArrival)) {
                return false;
            }
            ConnectionArrival connectionArrival = (ConnectionArrival) other;
            return Intrinsics.m123810e(this.icon, connectionArrival.icon) && Intrinsics.m123810e(this.overnightMessage, connectionArrival.overnightMessage) && Intrinsics.m123810e(this.titleAndAccessibilityMessage, connectionArrival.titleAndAccessibilityMessage) && Intrinsics.m123810e(this.subtitle, connectionArrival.subtitle);
        }

        public int hashCode() {
            int iHashCode = this.icon.hashCode() * 31;
            String str = this.overnightMessage;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.titleAndAccessibilityMessage.hashCode()) * 31) + this.subtitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConnectionArrival(icon=" + this.icon + ", overnightMessage=" + this.overnightMessage + ", titleAndAccessibilityMessage=" + this.titleAndAccessibilityMessage + ", subtitle=" + this.subtitle + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\f¨\u0006\u001f"}, m122960d2 = {"Llq/r8$c;", "", "Llq/r8$h;", IconElement.JSON_PROPERTY_ICON, "", "overnightMessage", "Llq/r8$l;", "titleAndAccessibilityMessage", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(Llq/r8$h;Ljava/lang/String;Llq/r8$l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/r8$h;", "()Llq/r8$h;", "b", "Ljava/lang/String;", "getOvernightMessage$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llq/r8$l;", "d", "()Llq/r8$l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$c, reason: from toString */
    public static final /* data */ class ConnectionDeparture {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String overnightMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TitleAndAccessibilityMessage titleAndAccessibilityMessage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subtitle;

        public ConnectionDeparture(@NotNull Icon icon, String str, @NotNull TitleAndAccessibilityMessage titleAndAccessibilityMessage, @NotNull String subtitle) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(titleAndAccessibilityMessage, "titleAndAccessibilityMessage");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.icon = icon;
            this.overnightMessage = str;
            this.titleAndAccessibilityMessage = titleAndAccessibilityMessage;
            this.subtitle = subtitle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final String getOvernightMessage() {
            return this.overnightMessage;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final TitleAndAccessibilityMessage getTitleAndAccessibilityMessage() {
            return this.titleAndAccessibilityMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConnectionDeparture)) {
                return false;
            }
            ConnectionDeparture connectionDeparture = (ConnectionDeparture) other;
            return Intrinsics.m123810e(this.icon, connectionDeparture.icon) && Intrinsics.m123810e(this.overnightMessage, connectionDeparture.overnightMessage) && Intrinsics.m123810e(this.titleAndAccessibilityMessage, connectionDeparture.titleAndAccessibilityMessage) && Intrinsics.m123810e(this.subtitle, connectionDeparture.subtitle);
        }

        public int hashCode() {
            int iHashCode = this.icon.hashCode() * 31;
            String str = this.overnightMessage;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.titleAndAccessibilityMessage.hashCode()) * 31) + this.subtitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConnectionDeparture(icon=" + this.icon + ", overnightMessage=" + this.overnightMessage + ", titleAndAccessibilityMessage=" + this.titleAndAccessibilityMessage + ", subtitle=" + this.subtitle + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/r8$d;", "", "", "__typename", "Lwr/ga;", "flightsLabelAndLinkFragment", "<init>", "(Ljava/lang/String;Lwr/ga;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/ga;", "()Lwr/ga;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$d, reason: from toString */
    public static final /* data */ class FlightInfoLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsLabelAndLinkFragment flightsLabelAndLinkFragment;

        public FlightInfoLink(@NotNull String __typename, @NotNull FlightsLabelAndLinkFragment flightsLabelAndLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsLabelAndLinkFragment, "flightsLabelAndLinkFragment");
            this.__typename = __typename;
            this.flightsLabelAndLinkFragment = flightsLabelAndLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsLabelAndLinkFragment getFlightsLabelAndLinkFragment() {
            return this.flightsLabelAndLinkFragment;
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
            if (!(other instanceof FlightInfoLink)) {
                return false;
            }
            FlightInfoLink flightInfoLink = (FlightInfoLink) other;
            return Intrinsics.m123810e(this.__typename, flightInfoLink.__typename) && Intrinsics.m123810e(this.flightsLabelAndLinkFragment, flightInfoLink.flightsLabelAndLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsLabelAndLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightInfoLink(__typename=" + this.__typename + ", flightsLabelAndLinkFragment=" + this.flightsLabelAndLinkFragment + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u0013R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b!\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b\u001f\u0010+¨\u0006,"}, m122960d2 = {"Llq/r8$e;", "", "", "airlineInfo", "aircraftModel", "cabinClassAndBookingCode", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "Llq/r8$d;", "flightInfoLinks", "Llq/r8$i;", "journeyAmenities", "Llq/r8$c;", "connectionDeparture", "Llq/r8$b;", "connectionArrival", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Llq/r8$i;Llq/r8$c;Llq/r8$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "e", "Ljava/util/List;", "g", "()Ljava/util/List;", "Llq/r8$i;", "h", "()Llq/r8$i;", "Llq/r8$c;", "()Llq/r8$c;", "Llq/r8$b;", "()Llq/r8$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$e, reason: from toString */
    public static final /* data */ class FlightsConnection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String airlineInfo;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String aircraftModel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String cabinClassAndBookingCode;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String duration;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightInfoLink> flightInfoLinks;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final JourneyAmenities journeyAmenities;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final ConnectionDeparture connectionDeparture;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final ConnectionArrival connectionArrival;

        public FlightsConnection(@NotNull String airlineInfo, String str, @NotNull String cabinClassAndBookingCode, @NotNull String duration, @NotNull List<FlightInfoLink> flightInfoLinks, JourneyAmenities journeyAmenities, @NotNull ConnectionDeparture connectionDeparture, @NotNull ConnectionArrival connectionArrival) {
            Intrinsics.checkNotNullParameter(airlineInfo, "airlineInfo");
            Intrinsics.checkNotNullParameter(cabinClassAndBookingCode, "cabinClassAndBookingCode");
            Intrinsics.checkNotNullParameter(duration, "duration");
            Intrinsics.checkNotNullParameter(flightInfoLinks, "flightInfoLinks");
            Intrinsics.checkNotNullParameter(connectionDeparture, "connectionDeparture");
            Intrinsics.checkNotNullParameter(connectionArrival, "connectionArrival");
            this.airlineInfo = airlineInfo;
            this.aircraftModel = str;
            this.cabinClassAndBookingCode = cabinClassAndBookingCode;
            this.duration = duration;
            this.flightInfoLinks = flightInfoLinks;
            this.journeyAmenities = journeyAmenities;
            this.connectionDeparture = connectionDeparture;
            this.connectionArrival = connectionArrival;
        }

        /* renamed from: a, reason: from getter */
        public final String getAircraftModel() {
            return this.aircraftModel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getAirlineInfo() {
            return this.airlineInfo;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getCabinClassAndBookingCode() {
            return this.cabinClassAndBookingCode;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ConnectionArrival getConnectionArrival() {
            return this.connectionArrival;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final ConnectionDeparture getConnectionDeparture() {
            return this.connectionDeparture;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsConnection)) {
                return false;
            }
            FlightsConnection flightsConnection = (FlightsConnection) other;
            return Intrinsics.m123810e(this.airlineInfo, flightsConnection.airlineInfo) && Intrinsics.m123810e(this.aircraftModel, flightsConnection.aircraftModel) && Intrinsics.m123810e(this.cabinClassAndBookingCode, flightsConnection.cabinClassAndBookingCode) && Intrinsics.m123810e(this.duration, flightsConnection.duration) && Intrinsics.m123810e(this.flightInfoLinks, flightsConnection.flightInfoLinks) && Intrinsics.m123810e(this.journeyAmenities, flightsConnection.journeyAmenities) && Intrinsics.m123810e(this.connectionDeparture, flightsConnection.connectionDeparture) && Intrinsics.m123810e(this.connectionArrival, flightsConnection.connectionArrival);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        @NotNull
        /* renamed from: g */
        public final List<FlightInfoLink> m141601g() {
            return this.flightInfoLinks;
        }

        /* renamed from: h, reason: from getter */
        public final JourneyAmenities getJourneyAmenities() {
            return this.journeyAmenities;
        }

        public int hashCode() {
            int iHashCode = this.airlineInfo.hashCode() * 31;
            String str = this.aircraftModel;
            int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.cabinClassAndBookingCode.hashCode()) * 31) + this.duration.hashCode()) * 31) + this.flightInfoLinks.hashCode()) * 31;
            JourneyAmenities journeyAmenities = this.journeyAmenities;
            return ((((iHashCode2 + (journeyAmenities != null ? journeyAmenities.hashCode() : 0)) * 31) + this.connectionDeparture.hashCode()) * 31) + this.connectionArrival.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsConnection(airlineInfo=" + this.airlineInfo + ", aircraftModel=" + this.aircraftModel + ", cabinClassAndBookingCode=" + this.cabinClassAndBookingCode + ", duration=" + this.duration + ", flightInfoLinks=" + this.flightInfoLinks + ", journeyAmenities=" + this.journeyAmenities + ", connectionDeparture=" + this.connectionDeparture + ", connectionArrival=" + this.connectionArrival + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llq/r8$f;", "", "Llq/r8$e;", "flightsConnection", "<init>", "(Llq/r8$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/r8$e;", "()Llq/r8$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$f, reason: from toString */
    public static final /* data */ class FlightsConnectionInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsConnection flightsConnection;

        public FlightsConnectionInformation(@NotNull FlightsConnection flightsConnection) {
            Intrinsics.checkNotNullParameter(flightsConnection, "flightsConnection");
            this.flightsConnection = flightsConnection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsConnection getFlightsConnection() {
            return this.flightsConnection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsConnectionInformation) && Intrinsics.m123810e(this.flightsConnection, ((FlightsConnectionInformation) other).flightsConnection);
        }

        public int hashCode() {
            return this.flightsConnection.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsConnectionInformation(flightsConnection=" + this.flightsConnection + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Llq/r8$g;", "", "", "id", "description", "Lmd0/uh1;", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/uh1;", "()Lmd0/uh1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$g, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final uh1 size;

        public Icon1(@NotNull String id4, @NotNull String description, uh1 uh1Var) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id4;
            this.description = description;
            this.size = uh1Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.id, icon1.id) && Intrinsics.m123810e(this.description, icon1.description) && this.size == icon1.size;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.description.hashCode()) * 31;
            uh1 uh1Var = this.size;
            return iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "Icon1(id=" + this.id + ", description=" + this.description + ", size=" + this.size + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Llq/r8$h;", "", "", "id", "description", "Lmd0/uh1;", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/uh1;", "()Lmd0/uh1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$h, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final uh1 size;

        public Icon(@NotNull String id4, @NotNull String description, uh1 uh1Var) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id4;
            this.description = description;
            this.size = uh1Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.id, icon.id) && Intrinsics.m123810e(this.description, icon.description) && this.size == icon.size;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.description.hashCode()) * 31;
            uh1 uh1Var = this.size;
            return iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "Icon(id=" + this.id + ", description=" + this.description + ", size=" + this.size + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/r8$i;", "", "", "__typename", "Llq/k8;", "flightsJourneyAmenities", "<init>", "(Ljava/lang/String;Llq/k8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/k8;", "()Llq/k8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$i, reason: from toString */
    public static final /* data */ class JourneyAmenities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyAmenities flightsJourneyAmenities;

        public JourneyAmenities(@NotNull String __typename, @NotNull FlightsJourneyAmenities flightsJourneyAmenities) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyAmenities, "flightsJourneyAmenities");
            this.__typename = __typename;
            this.flightsJourneyAmenities = flightsJourneyAmenities;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyAmenities getFlightsJourneyAmenities() {
            return this.flightsJourneyAmenities;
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
            if (!(other instanceof JourneyAmenities)) {
                return false;
            }
            JourneyAmenities journeyAmenities = (JourneyAmenities) other;
            return Intrinsics.m123810e(this.__typename, journeyAmenities.__typename) && Intrinsics.m123810e(this.flightsJourneyAmenities, journeyAmenities.flightsJourneyAmenities);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyAmenities.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyAmenities(__typename=" + this.__typename + ", flightsJourneyAmenities=" + this.flightsJourneyAmenities + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Llq/r8$j;", "", "Llq/r8$a;", "connectionAdditionalInformation", "Llq/r8$f;", "flightsConnectionInformation", "<init>", "(Llq/r8$a;Llq/r8$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/r8$a;", "()Llq/r8$a;", "b", "Llq/r8$f;", "()Llq/r8$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$j, reason: from toString */
    public static final /* data */ class JourneyPart {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ConnectionAdditionalInformation connectionAdditionalInformation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsConnectionInformation flightsConnectionInformation;

        public JourneyPart(ConnectionAdditionalInformation connectionAdditionalInformation, @NotNull FlightsConnectionInformation flightsConnectionInformation) {
            Intrinsics.checkNotNullParameter(flightsConnectionInformation, "flightsConnectionInformation");
            this.connectionAdditionalInformation = connectionAdditionalInformation;
            this.flightsConnectionInformation = flightsConnectionInformation;
        }

        /* renamed from: a, reason: from getter */
        public final ConnectionAdditionalInformation getConnectionAdditionalInformation() {
            return this.connectionAdditionalInformation;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final FlightsConnectionInformation getFlightsConnectionInformation() {
            return this.flightsConnectionInformation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JourneyPart)) {
                return false;
            }
            JourneyPart journeyPart = (JourneyPart) other;
            return Intrinsics.m123810e(this.connectionAdditionalInformation, journeyPart.connectionAdditionalInformation) && Intrinsics.m123810e(this.flightsConnectionInformation, journeyPart.flightsConnectionInformation);
        }

        public int hashCode() {
            ConnectionAdditionalInformation connectionAdditionalInformation = this.connectionAdditionalInformation;
            return ((connectionAdditionalInformation == null ? 0 : connectionAdditionalInformation.hashCode()) * 31) + this.flightsConnectionInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyPart(connectionAdditionalInformation=" + this.connectionAdditionalInformation + ", flightsConnectionInformation=" + this.flightsConnectionInformation + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Llq/r8$k;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "accessibilityMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$k, reason: from toString */
    public static final /* data */ class TitleAndAccessibilityMessage1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityMessage;

        public TitleAndAccessibilityMessage1(@NotNull String text, @NotNull String accessibilityMessage) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
            this.text = text;
            this.accessibilityMessage = accessibilityMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TitleAndAccessibilityMessage1)) {
                return false;
            }
            TitleAndAccessibilityMessage1 titleAndAccessibilityMessage1 = (TitleAndAccessibilityMessage1) other;
            return Intrinsics.m123810e(this.text, titleAndAccessibilityMessage1.text) && Intrinsics.m123810e(this.accessibilityMessage, titleAndAccessibilityMessage1.accessibilityMessage);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.accessibilityMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "TitleAndAccessibilityMessage1(text=" + this.text + ", accessibilityMessage=" + this.accessibilityMessage + ")";
        }
    }

    /* compiled from: FlightsJourneyDetails.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Llq/r8$l;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "accessibilityMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.r8$l, reason: from toString */
    public static final /* data */ class TitleAndAccessibilityMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityMessage;

        public TitleAndAccessibilityMessage(@NotNull String text, @NotNull String accessibilityMessage) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
            this.text = text;
            this.accessibilityMessage = accessibilityMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TitleAndAccessibilityMessage)) {
                return false;
            }
            TitleAndAccessibilityMessage titleAndAccessibilityMessage = (TitleAndAccessibilityMessage) other;
            return Intrinsics.m123810e(this.text, titleAndAccessibilityMessage.text) && Intrinsics.m123810e(this.accessibilityMessage, titleAndAccessibilityMessage.accessibilityMessage);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.accessibilityMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "TitleAndAccessibilityMessage(text=" + this.text + ", accessibilityMessage=" + this.accessibilityMessage + ")";
        }
    }

    public FlightsJourneyDetails(@NotNull List<JourneyPart> journeyParts) {
        Intrinsics.checkNotNullParameter(journeyParts, "journeyParts");
        this.journeyParts = journeyParts;
    }

    @NotNull
    /* renamed from: a */
    public final List<JourneyPart> m141582a() {
        return this.journeyParts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightsJourneyDetails) && Intrinsics.m123810e(this.journeyParts, ((FlightsJourneyDetails) other).journeyParts);
    }

    public int hashCode() {
        return this.journeyParts.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsJourneyDetails(journeyParts=" + this.journeyParts + ")";
    }
}
