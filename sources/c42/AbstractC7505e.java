package c42;

import as.EGDSLocalizedTextFragment;
import as.FlightsSeatAncillaryLegendDetailsFooterFragment;
import as.FlightsSeatConfirmedDetailsFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import h42.FlightsInfoSiteErrorModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightsPillFragment;
import org.jetbrains.annotations.NotNull;
import p516pp.FlightsSeatAncillaryDetailsLoadedQuery;
import p582rp.FlightsSeatSelectionFooterFragment;
import p582rp.FlightsTravelerTabsFragment;
import y22.LegendFloatingButton;

/* compiled from: SeatDetailsModel.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lc42/e;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc42/e$a;", "Lc42/e$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c42.e */
/* loaded from: classes19.dex */
public abstract class AbstractC7505e {

    /* compiled from: SeatDetailsModel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lc42/e$a;", "Lc42/e;", "Lh42/c;", "errorMessaging", "<init>", "(Lh42/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh42/c;", "()Lh42/c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c42.e$a, reason: from toString */
    public static final /* data */ class SeatDetailFailure extends AbstractC7505e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsInfoSiteErrorModel errorMessaging;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SeatDetailFailure(@NotNull FlightsInfoSiteErrorModel errorMessaging) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMessaging, "errorMessaging");
            this.errorMessaging = errorMessaging;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsInfoSiteErrorModel getErrorMessaging() {
            return this.errorMessaging;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SeatDetailFailure) && Intrinsics.m123810e(this.errorMessaging, ((SeatDetailFailure) other).errorMessaging);
        }

        public int hashCode() {
            return this.errorMessaging.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatDetailFailure(errorMessaging=" + this.errorMessaging + ")";
        }
    }

    /* compiled from: SeatDetailsModel.kt */
    @Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00020\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002\u0012\u001a\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00020\u0016\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010)\u001a\u0004\b(\u0010+R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0006¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b1\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b0\u00107\u001a\u0004\b/\u00108R#\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010)\u001a\u0004\b:\u0010+R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b5\u0010\u001fR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028\u0006¢\u0006\f\n\u0004\b<\u0010)\u001a\u0004\b9\u0010+R+\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00020\u00168\u0006¢\u0006\f\n\u0004\b3\u0010=\u001a\u0004\b<\u0010>R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b-\u0010?\u001a\u0004\b6\u0010@¨\u0006A"}, m122960d2 = {"Lc42/e$b;", "Lc42/e;", "", "Lmp/y5;", "journeyPills", "Lrp/j0;", "travelerTabs", "Lc42/b;", "seatCellDetail", "Lrp/c0;", "seatSelectionFooterData", "Lpp/a$d;", "egcsAnalytics", "Las/j2;", "legendFooter", "Ly22/o;", "legendButton", "Las/r3;", "seatConfirmedDetails", "", "offerToken", "seatCellTravelerLabel", "", "Lc42/j;", "Las/f;", "seatMapToast", "Lc42/a;", "seatAccessibilityMessages", "<init>", "(Ljava/util/List;Lrp/j0;Ljava/util/List;Lrp/c0;Ljava/util/List;Ljava/util/List;Ly22/o;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lc42/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lrp/j0;", "l", "()Lrp/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "Lrp/c0;", "k", "()Lrp/c0;", "e", PhoneLaunchActivity.TAG, "Ly22/o;", "()Ly22/o;", "h", "i", "Ljava/lang/String;", "j", "Ljava/util/Map;", "()Ljava/util/Map;", "Lc42/a;", "()Lc42/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c42.e$b, reason: from toString */
    public static final /* data */ class SeatDetailsModel extends AbstractC7505e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightsPillFragment> journeyPills;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsTravelerTabsFragment travelerTabs;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC7502b> seatCellDetail;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsSeatSelectionFooterFragment seatSelectionFooterData;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<FlightsSeatAncillaryDetailsLoadedQuery.EgcsDisplayAnalytic> egcsAnalytics;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightsSeatAncillaryLegendDetailsFooterFragment> legendFooter;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final LegendFloatingButton legendButton;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<List<FlightsSeatConfirmedDetailsFragment>> seatConfirmedDetails;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final String offerToken;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> seatCellTravelerLabel;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<EnumC7510j, List<EGDSLocalizedTextFragment>> seatMapToast;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final SeatAutoProgressionAccessibilityMessages seatAccessibilityMessages;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SeatDetailsModel(@NotNull List<FlightsPillFragment> journeyPills, FlightsTravelerTabsFragment flightsTravelerTabsFragment, @NotNull List<? extends AbstractC7502b> seatCellDetail, FlightsSeatSelectionFooterFragment flightsSeatSelectionFooterFragment, List<FlightsSeatAncillaryDetailsLoadedQuery.EgcsDisplayAnalytic> list, @NotNull List<FlightsSeatAncillaryLegendDetailsFooterFragment> legendFooter, LegendFloatingButton legendFloatingButton, @NotNull List<? extends List<FlightsSeatConfirmedDetailsFragment>> seatConfirmedDetails, String str, @NotNull List<String> seatCellTravelerLabel, @NotNull Map<EnumC7510j, ? extends List<EGDSLocalizedTextFragment>> seatMapToast, SeatAutoProgressionAccessibilityMessages seatAutoProgressionAccessibilityMessages) {
            super(null);
            Intrinsics.checkNotNullParameter(journeyPills, "journeyPills");
            Intrinsics.checkNotNullParameter(seatCellDetail, "seatCellDetail");
            Intrinsics.checkNotNullParameter(legendFooter, "legendFooter");
            Intrinsics.checkNotNullParameter(seatConfirmedDetails, "seatConfirmedDetails");
            Intrinsics.checkNotNullParameter(seatCellTravelerLabel, "seatCellTravelerLabel");
            Intrinsics.checkNotNullParameter(seatMapToast, "seatMapToast");
            this.journeyPills = journeyPills;
            this.travelerTabs = flightsTravelerTabsFragment;
            this.seatCellDetail = seatCellDetail;
            this.seatSelectionFooterData = flightsSeatSelectionFooterFragment;
            this.egcsAnalytics = list;
            this.legendFooter = legendFooter;
            this.legendButton = legendFloatingButton;
            this.seatConfirmedDetails = seatConfirmedDetails;
            this.offerToken = str;
            this.seatCellTravelerLabel = seatCellTravelerLabel;
            this.seatMapToast = seatMapToast;
            this.seatAccessibilityMessages = seatAutoProgressionAccessibilityMessages;
        }

        /* renamed from: a */
        public final List<FlightsSeatAncillaryDetailsLoadedQuery.EgcsDisplayAnalytic> m31425a() {
            return this.egcsAnalytics;
        }

        @NotNull
        /* renamed from: b */
        public final List<FlightsPillFragment> m31426b() {
            return this.journeyPills;
        }

        /* renamed from: c, reason: from getter */
        public final LegendFloatingButton getLegendButton() {
            return this.legendButton;
        }

        @NotNull
        /* renamed from: d */
        public final List<FlightsSeatAncillaryLegendDetailsFooterFragment> m31428d() {
            return this.legendFooter;
        }

        /* renamed from: e, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeatDetailsModel)) {
                return false;
            }
            SeatDetailsModel seatDetailsModel = (SeatDetailsModel) other;
            return Intrinsics.m123810e(this.journeyPills, seatDetailsModel.journeyPills) && Intrinsics.m123810e(this.travelerTabs, seatDetailsModel.travelerTabs) && Intrinsics.m123810e(this.seatCellDetail, seatDetailsModel.seatCellDetail) && Intrinsics.m123810e(this.seatSelectionFooterData, seatDetailsModel.seatSelectionFooterData) && Intrinsics.m123810e(this.egcsAnalytics, seatDetailsModel.egcsAnalytics) && Intrinsics.m123810e(this.legendFooter, seatDetailsModel.legendFooter) && Intrinsics.m123810e(this.legendButton, seatDetailsModel.legendButton) && Intrinsics.m123810e(this.seatConfirmedDetails, seatDetailsModel.seatConfirmedDetails) && Intrinsics.m123810e(this.offerToken, seatDetailsModel.offerToken) && Intrinsics.m123810e(this.seatCellTravelerLabel, seatDetailsModel.seatCellTravelerLabel) && Intrinsics.m123810e(this.seatMapToast, seatDetailsModel.seatMapToast) && Intrinsics.m123810e(this.seatAccessibilityMessages, seatDetailsModel.seatAccessibilityMessages);
        }

        /* renamed from: f, reason: from getter */
        public final SeatAutoProgressionAccessibilityMessages getSeatAccessibilityMessages() {
            return this.seatAccessibilityMessages;
        }

        @NotNull
        /* renamed from: g */
        public final List<AbstractC7502b> m31431g() {
            return this.seatCellDetail;
        }

        @NotNull
        /* renamed from: h */
        public final List<String> m31432h() {
            return this.seatCellTravelerLabel;
        }

        public int hashCode() {
            int iHashCode = this.journeyPills.hashCode() * 31;
            FlightsTravelerTabsFragment flightsTravelerTabsFragment = this.travelerTabs;
            int iHashCode2 = (((iHashCode + (flightsTravelerTabsFragment == null ? 0 : flightsTravelerTabsFragment.hashCode())) * 31) + this.seatCellDetail.hashCode()) * 31;
            FlightsSeatSelectionFooterFragment flightsSeatSelectionFooterFragment = this.seatSelectionFooterData;
            int iHashCode3 = (iHashCode2 + (flightsSeatSelectionFooterFragment == null ? 0 : flightsSeatSelectionFooterFragment.hashCode())) * 31;
            List<FlightsSeatAncillaryDetailsLoadedQuery.EgcsDisplayAnalytic> list = this.egcsAnalytics;
            int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.legendFooter.hashCode()) * 31;
            LegendFloatingButton legendFloatingButton = this.legendButton;
            int iHashCode5 = (((iHashCode4 + (legendFloatingButton == null ? 0 : legendFloatingButton.hashCode())) * 31) + this.seatConfirmedDetails.hashCode()) * 31;
            String str = this.offerToken;
            int iHashCode6 = (((((iHashCode5 + (str == null ? 0 : str.hashCode())) * 31) + this.seatCellTravelerLabel.hashCode()) * 31) + this.seatMapToast.hashCode()) * 31;
            SeatAutoProgressionAccessibilityMessages seatAutoProgressionAccessibilityMessages = this.seatAccessibilityMessages;
            return iHashCode6 + (seatAutoProgressionAccessibilityMessages != null ? seatAutoProgressionAccessibilityMessages.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i */
        public final List<List<FlightsSeatConfirmedDetailsFragment>> m31433i() {
            return this.seatConfirmedDetails;
        }

        @NotNull
        /* renamed from: j */
        public final Map<EnumC7510j, List<EGDSLocalizedTextFragment>> m31434j() {
            return this.seatMapToast;
        }

        /* renamed from: k, reason: from getter */
        public final FlightsSeatSelectionFooterFragment getSeatSelectionFooterData() {
            return this.seatSelectionFooterData;
        }

        /* renamed from: l, reason: from getter */
        public final FlightsTravelerTabsFragment getTravelerTabs() {
            return this.travelerTabs;
        }

        @NotNull
        public String toString() {
            return "SeatDetailsModel(journeyPills=" + this.journeyPills + ", travelerTabs=" + this.travelerTabs + ", seatCellDetail=" + this.seatCellDetail + ", seatSelectionFooterData=" + this.seatSelectionFooterData + ", egcsAnalytics=" + this.egcsAnalytics + ", legendFooter=" + this.legendFooter + ", legendButton=" + this.legendButton + ", seatConfirmedDetails=" + this.seatConfirmedDetails + ", offerToken=" + this.offerToken + ", seatCellTravelerLabel=" + this.seatCellTravelerLabel + ", seatMapToast=" + this.seatMapToast + ", seatAccessibilityMessages=" + this.seatAccessibilityMessages + ")";
        }
    }

    public /* synthetic */ AbstractC7505e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC7505e() {
    }
}
