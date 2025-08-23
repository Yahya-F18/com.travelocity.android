package p714wr;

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
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneyAmenities;

/* compiled from: JourneyConnectionFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\t\u0011\u0015\u0016\u0017\u0018\u0019\u0013\u001a\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, m122960d2 = {"Lwr/gh;", "Lma/m0;", "Lwr/gh$d;", "flightsConnection", "<init>", "(Lwr/gh$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/gh$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/gh$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "b", PhoneLaunchActivity.TAG, "i", "e", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.gh, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class JourneyConnectionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsConnection flightsConnection;

    /* compiled from: JourneyConnectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lwr/gh$a;", "", "Lwr/gh$e;", IconElement.JSON_PROPERTY_ICON, "", "overnightMessage", "Lwr/gh$h;", "titleAndAccessibilityMessage", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(Lwr/gh$e;Ljava/lang/String;Lwr/gh$h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/gh$e;", "()Lwr/gh$e;", "b", "Ljava/lang/String;", "getOvernightMessage$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwr/gh$h;", "d", "()Lwr/gh$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gh$a, reason: from toString */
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

    /* compiled from: JourneyConnectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lwr/gh$b;", "", "Lwr/gh$f;", IconElement.JSON_PROPERTY_ICON, "", "overnightMessage", "Lwr/gh$i;", "titleAndAccessibilityMessage", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(Lwr/gh$f;Ljava/lang/String;Lwr/gh$i;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/gh$f;", "()Lwr/gh$f;", "b", "Ljava/lang/String;", "getOvernightMessage$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwr/gh$i;", "d", "()Lwr/gh$i;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gh$b, reason: from toString */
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

    /* compiled from: JourneyConnectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/gh$c;", "", "", "__typename", "Lwr/ga;", "flightsLabelAndLinkFragment", "<init>", "(Ljava/lang/String;Lwr/ga;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/ga;", "()Lwr/ga;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gh$c, reason: from toString */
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

    /* compiled from: JourneyConnectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u0013R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b!\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b\u001f\u0010+¨\u0006,"}, m122960d2 = {"Lwr/gh$d;", "", "", "airlineInfo", "aircraftModel", "cabinClassAndBookingCode", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "Lwr/gh$c;", "flightInfoLinks", "Lwr/gh$g;", "journeyAmenities", "Lwr/gh$b;", "connectionDeparture", "Lwr/gh$a;", "connectionArrival", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lwr/gh$g;Lwr/gh$b;Lwr/gh$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "e", "Ljava/util/List;", "g", "()Ljava/util/List;", "Lwr/gh$g;", "h", "()Lwr/gh$g;", "Lwr/gh$b;", "()Lwr/gh$b;", "Lwr/gh$a;", "()Lwr/gh$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gh$d, reason: from toString */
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
        public final List<FlightInfoLink> m254263g() {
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

    /* compiled from: JourneyConnectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/gh$e;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gh$e, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon1(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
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
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.__typename, icon1.__typename) && Intrinsics.m123810e(this.icon, icon1.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: JourneyConnectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/gh$f;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gh$f, reason: from toString */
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

    /* compiled from: JourneyConnectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/gh$g;", "", "", "__typename", "Llq/k8;", "flightsJourneyAmenities", "<init>", "(Ljava/lang/String;Llq/k8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/k8;", "()Llq/k8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gh$g, reason: from toString */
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

    /* compiled from: JourneyConnectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwr/gh$h;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "accessibilityMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gh$h, reason: from toString */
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

    /* compiled from: JourneyConnectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwr/gh$i;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "accessibilityMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.gh$i, reason: from toString */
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

    public JourneyConnectionFragment(@NotNull FlightsConnection flightsConnection) {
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
        return (other instanceof JourneyConnectionFragment) && Intrinsics.m123810e(this.flightsConnection, ((JourneyConnectionFragment) other).flightsConnection);
    }

    public int hashCode() {
        return this.flightsConnection.hashCode();
    }

    @NotNull
    public String toString() {
        return "JourneyConnectionFragment(flightsConnection=" + this.flightsConnection + ")";
    }
}
