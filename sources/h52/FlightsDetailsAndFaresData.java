package h52;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsStandardOffer;

/* compiled from: FlightsDetailsAndFaresPresentationExtensions.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J|\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u00101\u001a\u0004\b2\u00103R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b'\u00104\u001a\u0004\b-\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b+\u00106\u001a\u0004\b7\u00108R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b2\u00109\u001a\u0004\b)\u0010:R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b;\u0010\u001d¨\u0006="}, m122960d2 = {"Lh52/h;", "", "Lwr/k6$b;", "flightsDetailsAndFares", "Lwr/k6$c;", "flightsFaresWrapper", "Lwr/k6$d;", "footer", "Lwr/k6$i;", "trigger", "Lwr/k6$f;", "preloadedInfo", "Lwr/k6$a;", "airlineTabs", "Lwr/k6$g;", "sideSheetInformationText", "", "Lwr/cf$b;", "airline", "", "selectedTab", "<init>", "(Lwr/k6$b;Lwr/k6$c;Lwr/k6$d;Lwr/k6$i;Lwr/k6$f;Lwr/k6$a;Lwr/k6$g;Ljava/util/List;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwr/k6$b;Lwr/k6$c;Lwr/k6$d;Lwr/k6$i;Lwr/k6$f;Lwr/k6$a;Lwr/k6$g;Ljava/util/List;I)Lh52/h;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwr/k6$b;", "e", "()Lwr/k6$b;", "b", "Lwr/k6$c;", PhoneLaunchActivity.TAG, "()Lwr/k6$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwr/k6$d;", "g", "()Lwr/k6$d;", "d", "Lwr/k6$i;", "k", "()Lwr/k6$i;", "Lwr/k6$f;", "h", "()Lwr/k6$f;", "Lwr/k6$a;", "()Lwr/k6$a;", "Lwr/k6$g;", "j", "()Lwr/k6$g;", "Ljava/util/List;", "()Ljava/util/List;", "i", "I", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h52.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsDetailsAndFaresData {

    /* renamed from: j */
    public static final int f117565j = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsDetailsAndFaresPresentation.FlightsFaresWrapper flightsFaresWrapper;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsDetailsAndFaresPresentation.Footer footer;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsDetailsAndFaresPresentation.Trigger trigger;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsDetailsAndFaresPresentation.PreloadedInfo preloadedInfo;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsDetailsAndFaresPresentation.SideSheetInformationText sideSheetInformationText;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<FlightsStandardOffer.Airline> airline;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int selectedTab;

    public FlightsDetailsAndFaresData(FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares, @NotNull FlightsDetailsAndFaresPresentation.FlightsFaresWrapper flightsFaresWrapper, FlightsDetailsAndFaresPresentation.Footer footer, @NotNull FlightsDetailsAndFaresPresentation.Trigger trigger, FlightsDetailsAndFaresPresentation.PreloadedInfo preloadedInfo, FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs, FlightsDetailsAndFaresPresentation.SideSheetInformationText sideSheetInformationText, List<FlightsStandardOffer.Airline> list, int i14) {
        Intrinsics.checkNotNullParameter(flightsFaresWrapper, "flightsFaresWrapper");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.flightsDetailsAndFares = flightsDetailsAndFares;
        this.flightsFaresWrapper = flightsFaresWrapper;
        this.footer = footer;
        this.trigger = trigger;
        this.preloadedInfo = preloadedInfo;
        this.airlineTabs = airlineTabs;
        this.sideSheetInformationText = sideSheetInformationText;
        this.airline = list;
        this.selectedTab = i14;
    }

    /* renamed from: b */
    public static /* synthetic */ FlightsDetailsAndFaresData m93481b(FlightsDetailsAndFaresData flightsDetailsAndFaresData, FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares, FlightsDetailsAndFaresPresentation.FlightsFaresWrapper flightsFaresWrapper, FlightsDetailsAndFaresPresentation.Footer footer, FlightsDetailsAndFaresPresentation.Trigger trigger, FlightsDetailsAndFaresPresentation.PreloadedInfo preloadedInfo, FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs, FlightsDetailsAndFaresPresentation.SideSheetInformationText sideSheetInformationText, List list, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            flightsDetailsAndFares = flightsDetailsAndFaresData.flightsDetailsAndFares;
        }
        if ((i15 & 2) != 0) {
            flightsFaresWrapper = flightsDetailsAndFaresData.flightsFaresWrapper;
        }
        if ((i15 & 4) != 0) {
            footer = flightsDetailsAndFaresData.footer;
        }
        if ((i15 & 8) != 0) {
            trigger = flightsDetailsAndFaresData.trigger;
        }
        if ((i15 & 16) != 0) {
            preloadedInfo = flightsDetailsAndFaresData.preloadedInfo;
        }
        if ((i15 & 32) != 0) {
            airlineTabs = flightsDetailsAndFaresData.airlineTabs;
        }
        if ((i15 & 64) != 0) {
            sideSheetInformationText = flightsDetailsAndFaresData.sideSheetInformationText;
        }
        if ((i15 & 128) != 0) {
            list = flightsDetailsAndFaresData.airline;
        }
        if ((i15 & 256) != 0) {
            i14 = flightsDetailsAndFaresData.selectedTab;
        }
        List list2 = list;
        int i16 = i14;
        FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs2 = airlineTabs;
        FlightsDetailsAndFaresPresentation.SideSheetInformationText sideSheetInformationText2 = sideSheetInformationText;
        FlightsDetailsAndFaresPresentation.PreloadedInfo preloadedInfo2 = preloadedInfo;
        FlightsDetailsAndFaresPresentation.Footer footer2 = footer;
        return flightsDetailsAndFaresData.m93482a(flightsDetailsAndFares, flightsFaresWrapper, footer2, trigger, preloadedInfo2, airlineTabs2, sideSheetInformationText2, list2, i16);
    }

    @NotNull
    /* renamed from: a */
    public final FlightsDetailsAndFaresData m93482a(FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares, @NotNull FlightsDetailsAndFaresPresentation.FlightsFaresWrapper flightsFaresWrapper, FlightsDetailsAndFaresPresentation.Footer footer, @NotNull FlightsDetailsAndFaresPresentation.Trigger trigger, FlightsDetailsAndFaresPresentation.PreloadedInfo preloadedInfo, FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs, FlightsDetailsAndFaresPresentation.SideSheetInformationText sideSheetInformationText, List<FlightsStandardOffer.Airline> airline, int selectedTab) {
        Intrinsics.checkNotNullParameter(flightsFaresWrapper, "flightsFaresWrapper");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return new FlightsDetailsAndFaresData(flightsDetailsAndFares, flightsFaresWrapper, footer, trigger, preloadedInfo, airlineTabs, sideSheetInformationText, airline, selectedTab);
    }

    /* renamed from: c */
    public final List<FlightsStandardOffer.Airline> m93483c() {
        return this.airline;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsDetailsAndFaresPresentation.AirlineTabs getAirlineTabs() {
        return this.airlineTabs;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares getFlightsDetailsAndFares() {
        return this.flightsDetailsAndFares;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailsAndFaresData)) {
            return false;
        }
        FlightsDetailsAndFaresData flightsDetailsAndFaresData = (FlightsDetailsAndFaresData) other;
        return Intrinsics.m123810e(this.flightsDetailsAndFares, flightsDetailsAndFaresData.flightsDetailsAndFares) && Intrinsics.m123810e(this.flightsFaresWrapper, flightsDetailsAndFaresData.flightsFaresWrapper) && Intrinsics.m123810e(this.footer, flightsDetailsAndFaresData.footer) && Intrinsics.m123810e(this.trigger, flightsDetailsAndFaresData.trigger) && Intrinsics.m123810e(this.preloadedInfo, flightsDetailsAndFaresData.preloadedInfo) && Intrinsics.m123810e(this.airlineTabs, flightsDetailsAndFaresData.airlineTabs) && Intrinsics.m123810e(this.sideSheetInformationText, flightsDetailsAndFaresData.sideSheetInformationText) && Intrinsics.m123810e(this.airline, flightsDetailsAndFaresData.airline) && this.selectedTab == flightsDetailsAndFaresData.selectedTab;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final FlightsDetailsAndFaresPresentation.FlightsFaresWrapper getFlightsFaresWrapper() {
        return this.flightsFaresWrapper;
    }

    /* renamed from: g, reason: from getter */
    public final FlightsDetailsAndFaresPresentation.Footer getFooter() {
        return this.footer;
    }

    /* renamed from: h, reason: from getter */
    public final FlightsDetailsAndFaresPresentation.PreloadedInfo getPreloadedInfo() {
        return this.preloadedInfo;
    }

    public int hashCode() {
        FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares = this.flightsDetailsAndFares;
        int iHashCode = (((flightsDetailsAndFares == null ? 0 : flightsDetailsAndFares.hashCode()) * 31) + this.flightsFaresWrapper.hashCode()) * 31;
        FlightsDetailsAndFaresPresentation.Footer footer = this.footer;
        int iHashCode2 = (((iHashCode + (footer == null ? 0 : footer.hashCode())) * 31) + this.trigger.hashCode()) * 31;
        FlightsDetailsAndFaresPresentation.PreloadedInfo preloadedInfo = this.preloadedInfo;
        int iHashCode3 = (iHashCode2 + (preloadedInfo == null ? 0 : preloadedInfo.hashCode())) * 31;
        FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs = this.airlineTabs;
        int iHashCode4 = (iHashCode3 + (airlineTabs == null ? 0 : airlineTabs.hashCode())) * 31;
        FlightsDetailsAndFaresPresentation.SideSheetInformationText sideSheetInformationText = this.sideSheetInformationText;
        int iHashCode5 = (iHashCode4 + (sideSheetInformationText == null ? 0 : sideSheetInformationText.hashCode())) * 31;
        List<FlightsStandardOffer.Airline> list = this.airline;
        return ((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + Integer.hashCode(this.selectedTab);
    }

    /* renamed from: i, reason: from getter */
    public final int getSelectedTab() {
        return this.selectedTab;
    }

    /* renamed from: j, reason: from getter */
    public final FlightsDetailsAndFaresPresentation.SideSheetInformationText getSideSheetInformationText() {
        return this.sideSheetInformationText;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final FlightsDetailsAndFaresPresentation.Trigger getTrigger() {
        return this.trigger;
    }

    @NotNull
    public String toString() {
        return "FlightsDetailsAndFaresData(flightsDetailsAndFares=" + this.flightsDetailsAndFares + ", flightsFaresWrapper=" + this.flightsFaresWrapper + ", footer=" + this.footer + ", trigger=" + this.trigger + ", preloadedInfo=" + this.preloadedInfo + ", airlineTabs=" + this.airlineTabs + ", sideSheetInformationText=" + this.sideSheetInformationText + ", airline=" + this.airline + ", selectedTab=" + this.selectedTab + ")";
    }
}
