package w32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import h42.FlightsInfoSiteErrorModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightsBagSelectionToastMessagesFragment;
import mp.FlightsBaggageDetailsLoadedFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: BagDetailsResult.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lw32/a;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lw32/a$a;", "Lw32/a$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.a */
/* loaded from: classes19.dex */
public abstract class AbstractC78809a {

    /* compiled from: BagDetailsResult.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lw32/a$a;", "Lw32/a;", "Lh42/c;", "errorMessaging", "<init>", "(Lh42/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh42/c;", "()Lh42/c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w32.a$a, reason: from toString */
    public static final /* data */ class BagDetailFailure extends AbstractC78809a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsInfoSiteErrorModel errorMessaging;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BagDetailFailure(@NotNull FlightsInfoSiteErrorModel errorMessaging) {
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
            return (other instanceof BagDetailFailure) && Intrinsics.m123810e(this.errorMessaging, ((BagDetailFailure) other).errorMessaging);
        }

        public int hashCode() {
            return this.errorMessaging.hashCode();
        }

        @NotNull
        public String toString() {
            return "BagDetailFailure(errorMessaging=" + this.errorMessaging + ")";
        }
    }

    /* compiled from: BagDetailsResult.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJV\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010%R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b#\u0010 ¨\u0006&"}, m122960d2 = {"Lw32/a$b;", "Lw32/a;", "", "selectedOfferToken", "", "Lw32/n;", "flightsJourneyPills", "Lw32/m;", "journeyAncillaryDetails", "Lmp/i1;", "bagSelectionToastMessage", "Lmp/f3$b;", "egcsDisplayAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lmp/i1;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lmp/i1;Ljava/util/List;)Lw32/a$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "b", "Ljava/util/List;", "e", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "Lmp/i1;", "()Lmp/i1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w32.a$b, reason: from toString */
    public static final /* data */ class BagDetailsModel extends AbstractC78809a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String selectedOfferToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<JourneyPill> flightsJourneyPills;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<JourneyAncillaryDetails> journeyAncillaryDetails;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBagSelectionToastMessagesFragment bagSelectionToastMessage;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<FlightsBaggageDetailsLoadedFragment.EgcsDisplayAnalytic> egcsDisplayAnalytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BagDetailsModel(@NotNull String selectedOfferToken, @NotNull List<JourneyPill> flightsJourneyPills, @NotNull List<JourneyAncillaryDetails> journeyAncillaryDetails, @NotNull FlightsBagSelectionToastMessagesFragment bagSelectionToastMessage, List<FlightsBaggageDetailsLoadedFragment.EgcsDisplayAnalytic> list) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedOfferToken, "selectedOfferToken");
            Intrinsics.checkNotNullParameter(flightsJourneyPills, "flightsJourneyPills");
            Intrinsics.checkNotNullParameter(journeyAncillaryDetails, "journeyAncillaryDetails");
            Intrinsics.checkNotNullParameter(bagSelectionToastMessage, "bagSelectionToastMessage");
            this.selectedOfferToken = selectedOfferToken;
            this.flightsJourneyPills = flightsJourneyPills;
            this.journeyAncillaryDetails = journeyAncillaryDetails;
            this.bagSelectionToastMessage = bagSelectionToastMessage;
            this.egcsDisplayAnalytics = list;
        }

        /* renamed from: b */
        public static /* synthetic */ BagDetailsModel m247467b(BagDetailsModel bagDetailsModel, String str, List list, List list2, FlightsBagSelectionToastMessagesFragment flightsBagSelectionToastMessagesFragment, List list3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = bagDetailsModel.selectedOfferToken;
            }
            if ((i14 & 2) != 0) {
                list = bagDetailsModel.flightsJourneyPills;
            }
            if ((i14 & 4) != 0) {
                list2 = bagDetailsModel.journeyAncillaryDetails;
            }
            if ((i14 & 8) != 0) {
                flightsBagSelectionToastMessagesFragment = bagDetailsModel.bagSelectionToastMessage;
            }
            if ((i14 & 16) != 0) {
                list3 = bagDetailsModel.egcsDisplayAnalytics;
            }
            List list4 = list3;
            List list5 = list2;
            return bagDetailsModel.m247468a(str, list, list5, flightsBagSelectionToastMessagesFragment, list4);
        }

        @NotNull
        /* renamed from: a */
        public final BagDetailsModel m247468a(@NotNull String selectedOfferToken, @NotNull List<JourneyPill> flightsJourneyPills, @NotNull List<JourneyAncillaryDetails> journeyAncillaryDetails, @NotNull FlightsBagSelectionToastMessagesFragment bagSelectionToastMessage, List<FlightsBaggageDetailsLoadedFragment.EgcsDisplayAnalytic> egcsDisplayAnalytics) {
            Intrinsics.checkNotNullParameter(selectedOfferToken, "selectedOfferToken");
            Intrinsics.checkNotNullParameter(flightsJourneyPills, "flightsJourneyPills");
            Intrinsics.checkNotNullParameter(journeyAncillaryDetails, "journeyAncillaryDetails");
            Intrinsics.checkNotNullParameter(bagSelectionToastMessage, "bagSelectionToastMessage");
            return new BagDetailsModel(selectedOfferToken, flightsJourneyPills, journeyAncillaryDetails, bagSelectionToastMessage, egcsDisplayAnalytics);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final FlightsBagSelectionToastMessagesFragment getBagSelectionToastMessage() {
            return this.bagSelectionToastMessage;
        }

        /* renamed from: d */
        public final List<FlightsBaggageDetailsLoadedFragment.EgcsDisplayAnalytic> m247470d() {
            return this.egcsDisplayAnalytics;
        }

        @NotNull
        /* renamed from: e */
        public final List<JourneyPill> m247471e() {
            return this.flightsJourneyPills;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BagDetailsModel)) {
                return false;
            }
            BagDetailsModel bagDetailsModel = (BagDetailsModel) other;
            return Intrinsics.m123810e(this.selectedOfferToken, bagDetailsModel.selectedOfferToken) && Intrinsics.m123810e(this.flightsJourneyPills, bagDetailsModel.flightsJourneyPills) && Intrinsics.m123810e(this.journeyAncillaryDetails, bagDetailsModel.journeyAncillaryDetails) && Intrinsics.m123810e(this.bagSelectionToastMessage, bagDetailsModel.bagSelectionToastMessage) && Intrinsics.m123810e(this.egcsDisplayAnalytics, bagDetailsModel.egcsDisplayAnalytics);
        }

        @NotNull
        /* renamed from: f */
        public final List<JourneyAncillaryDetails> m247472f() {
            return this.journeyAncillaryDetails;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getSelectedOfferToken() {
            return this.selectedOfferToken;
        }

        public int hashCode() {
            int iHashCode = ((((((this.selectedOfferToken.hashCode() * 31) + this.flightsJourneyPills.hashCode()) * 31) + this.journeyAncillaryDetails.hashCode()) * 31) + this.bagSelectionToastMessage.hashCode()) * 31;
            List<FlightsBaggageDetailsLoadedFragment.EgcsDisplayAnalytic> list = this.egcsDisplayAnalytics;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "BagDetailsModel(selectedOfferToken=" + this.selectedOfferToken + ", flightsJourneyPills=" + this.flightsJourneyPills + ", journeyAncillaryDetails=" + this.journeyAncillaryDetails + ", bagSelectionToastMessage=" + this.bagSelectionToastMessage + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ")";
        }
    }

    public /* synthetic */ AbstractC78809a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC78809a() {
    }
}
