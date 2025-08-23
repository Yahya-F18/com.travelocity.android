package w22;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l22.FlightAncillaryToolbarData;
import md0.EnumC51946zk;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import n22.MessagingCardUiModel;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import p786yr.FlightsAncillarySeatsUpdateMutation;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;

/* compiled from: FlightSeatSelectionPage.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ¦\u0001\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0004\u0012\u00020\u000b0\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010-\u001a\u0004\b.\u0010/R+\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R!\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u00108\u001a\u0004\b9\u0010:R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b6\u0010>\u001a\u0004\b4\u0010?R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b(\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b<\u0010C\u001a\u0004\bD\u0010E¨\u0006F"}, m122960d2 = {"Lw22/b;", "", "", "journeyContinuationId", "Ll22/s;", "toolbarData", "Ln22/e;", "errorCard", "Lkotlin/Function1;", "Luz2/d;", "Lyr/c$b;", "", "bookingResult", "Lmd0/v21;", "flightsDetailComponentsCriteriaInput", "Lyr/b$c;", "prefetchedData", "Lkotlin/Function0;", "onCloseActionInvoked", "Lmd0/zk;", "ancillaryShoppingPath", "Lro/b$s;", "seatCellDetails", "Lmd0/db3;", "shoppingContextInput", "<init>", "(Ljava/lang/String;Ll22/s;Ln22/e;Lkotlin/jvm/functions/Function1;Lmd0/v21;Luz2/d;Lkotlin/jvm/functions/Function0;Lmd0/zk;Lro/b$s;Lmd0/db3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ll22/s;Ln22/e;Lkotlin/jvm/functions/Function1;Lmd0/v21;Luz2/d;Lkotlin/jvm/functions/Function0;Lmd0/zk;Lro/b$s;Lmd0/db3;)Lw22/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "i", "b", "Ll22/s;", "n", "()Ll22/s;", "Ln22/e;", "g", "()Ln22/e;", "d", "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function1;", "e", "Lmd0/v21;", "h", "()Lmd0/v21;", "Luz2/d;", "k", "()Luz2/d;", "Lkotlin/jvm/functions/Function0;", "j", "()Lkotlin/jvm/functions/Function0;", "Lmd0/zk;", "()Lmd0/zk;", "Lro/b$s;", "l", "()Lro/b$s;", "Lmd0/db3;", "m", "()Lmd0/db3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AncillarySeatSelectionDataModel {

    /* renamed from: k */
    public static final int f322827k = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String journeyContinuationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightAncillaryToolbarData toolbarData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final MessagingCardUiModel errorCard;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<AbstractC76863d<FlightsAncillarySeatsUpdateMutation.Data>, Unit> bookingResult;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> prefetchedData;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Function0<Unit> onCloseActionInvoked;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EnumC51946zk ancillaryShoppingPath;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ShoppingContextInput shoppingContextInput;

    /* JADX WARN: Multi-variable type inference failed */
    public AncillarySeatSelectionDataModel(String str, @NotNull FlightAncillaryToolbarData toolbarData, MessagingCardUiModel messagingCardUiModel, @NotNull Function1<? super AbstractC76863d<FlightsAncillarySeatsUpdateMutation.Data>, Unit> bookingResult, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> abstractC76863d, Function0<Unit> function0, EnumC51946zk enumC51946zk, AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails, ShoppingContextInput shoppingContextInput) {
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        Intrinsics.checkNotNullParameter(bookingResult, "bookingResult");
        this.journeyContinuationId = str;
        this.toolbarData = toolbarData;
        this.errorCard = messagingCardUiModel;
        this.bookingResult = bookingResult;
        this.flightsDetailComponentsCriteriaInput = flightsDetailComponentsCriteriaInput;
        this.prefetchedData = abstractC76863d;
        this.onCloseActionInvoked = function0;
        this.ancillaryShoppingPath = enumC51946zk;
        this.seatCellDetails = seatCellDetails;
        this.shoppingContextInput = shoppingContextInput;
    }

    /* renamed from: b */
    public static final Unit m247175b(AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static /* synthetic */ AncillarySeatSelectionDataModel m247176d(AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, String str, FlightAncillaryToolbarData flightAncillaryToolbarData, MessagingCardUiModel messagingCardUiModel, Function1 function1, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, AbstractC76863d abstractC76863d, Function0 function0, EnumC51946zk enumC51946zk, AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails, ShoppingContextInput shoppingContextInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = ancillarySeatSelectionDataModel.journeyContinuationId;
        }
        if ((i14 & 2) != 0) {
            flightAncillaryToolbarData = ancillarySeatSelectionDataModel.toolbarData;
        }
        if ((i14 & 4) != 0) {
            messagingCardUiModel = ancillarySeatSelectionDataModel.errorCard;
        }
        if ((i14 & 8) != 0) {
            function1 = ancillarySeatSelectionDataModel.bookingResult;
        }
        if ((i14 & 16) != 0) {
            flightsDetailComponentsCriteriaInput = ancillarySeatSelectionDataModel.flightsDetailComponentsCriteriaInput;
        }
        if ((i14 & 32) != 0) {
            abstractC76863d = ancillarySeatSelectionDataModel.prefetchedData;
        }
        if ((i14 & 64) != 0) {
            function0 = ancillarySeatSelectionDataModel.onCloseActionInvoked;
        }
        if ((i14 & 128) != 0) {
            enumC51946zk = ancillarySeatSelectionDataModel.ancillaryShoppingPath;
        }
        if ((i14 & 256) != 0) {
            seatCellDetails = ancillarySeatSelectionDataModel.seatCellDetails;
        }
        if ((i14 & 512) != 0) {
            shoppingContextInput = ancillarySeatSelectionDataModel.shoppingContextInput;
        }
        AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails2 = seatCellDetails;
        ShoppingContextInput shoppingContextInput2 = shoppingContextInput;
        Function0 function02 = function0;
        EnumC51946zk enumC51946zk2 = enumC51946zk;
        FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput2 = flightsDetailComponentsCriteriaInput;
        AbstractC76863d abstractC76863d2 = abstractC76863d;
        return ancillarySeatSelectionDataModel.m247177c(str, flightAncillaryToolbarData, messagingCardUiModel, function1, flightsDetailComponentsCriteriaInput2, abstractC76863d2, function02, enumC51946zk2, seatCellDetails2, shoppingContextInput2);
    }

    @NotNull
    /* renamed from: c */
    public final AncillarySeatSelectionDataModel m247177c(String journeyContinuationId, @NotNull FlightAncillaryToolbarData toolbarData, MessagingCardUiModel errorCard, @NotNull Function1<? super AbstractC76863d<FlightsAncillarySeatsUpdateMutation.Data>, Unit> bookingResult, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> prefetchedData, Function0<Unit> onCloseActionInvoked, EnumC51946zk ancillaryShoppingPath, AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails, ShoppingContextInput shoppingContextInput) {
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        Intrinsics.checkNotNullParameter(bookingResult, "bookingResult");
        return new AncillarySeatSelectionDataModel(journeyContinuationId, toolbarData, errorCard, bookingResult, flightsDetailComponentsCriteriaInput, prefetchedData, onCloseActionInvoked, ancillaryShoppingPath, seatCellDetails, shoppingContextInput);
    }

    /* renamed from: e, reason: from getter */
    public final EnumC51946zk getAncillaryShoppingPath() {
        return this.ancillaryShoppingPath;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillarySeatSelectionDataModel)) {
            return false;
        }
        AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel = (AncillarySeatSelectionDataModel) other;
        return Intrinsics.m123810e(this.journeyContinuationId, ancillarySeatSelectionDataModel.journeyContinuationId) && Intrinsics.m123810e(this.toolbarData, ancillarySeatSelectionDataModel.toolbarData) && Intrinsics.m123810e(this.errorCard, ancillarySeatSelectionDataModel.errorCard) && Intrinsics.m123810e(this.bookingResult, ancillarySeatSelectionDataModel.bookingResult) && Intrinsics.m123810e(this.flightsDetailComponentsCriteriaInput, ancillarySeatSelectionDataModel.flightsDetailComponentsCriteriaInput) && Intrinsics.m123810e(this.prefetchedData, ancillarySeatSelectionDataModel.prefetchedData) && Intrinsics.m123810e(this.onCloseActionInvoked, ancillarySeatSelectionDataModel.onCloseActionInvoked) && this.ancillaryShoppingPath == ancillarySeatSelectionDataModel.ancillaryShoppingPath && Intrinsics.m123810e(this.seatCellDetails, ancillarySeatSelectionDataModel.seatCellDetails) && Intrinsics.m123810e(this.shoppingContextInput, ancillarySeatSelectionDataModel.shoppingContextInput);
    }

    @NotNull
    /* renamed from: f */
    public final Function1<AbstractC76863d<FlightsAncillarySeatsUpdateMutation.Data>, Unit> m247179f() {
        return this.bookingResult;
    }

    /* renamed from: g, reason: from getter */
    public final MessagingCardUiModel getErrorCard() {
        return this.errorCard;
    }

    /* renamed from: h, reason: from getter */
    public final FlightsDetailComponentsCriteriaInput getFlightsDetailComponentsCriteriaInput() {
        return this.flightsDetailComponentsCriteriaInput;
    }

    public int hashCode() {
        String str = this.journeyContinuationId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.toolbarData.hashCode()) * 31;
        MessagingCardUiModel messagingCardUiModel = this.errorCard;
        int iHashCode2 = (((iHashCode + (messagingCardUiModel == null ? 0 : messagingCardUiModel.hashCode())) * 31) + this.bookingResult.hashCode()) * 31;
        FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput = this.flightsDetailComponentsCriteriaInput;
        int iHashCode3 = (iHashCode2 + (flightsDetailComponentsCriteriaInput == null ? 0 : flightsDetailComponentsCriteriaInput.hashCode())) * 31;
        AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> abstractC76863d = this.prefetchedData;
        int iHashCode4 = (iHashCode3 + (abstractC76863d == null ? 0 : abstractC76863d.hashCode())) * 31;
        Function0<Unit> function0 = this.onCloseActionInvoked;
        int iHashCode5 = (iHashCode4 + (function0 == null ? 0 : function0.hashCode())) * 31;
        EnumC51946zk enumC51946zk = this.ancillaryShoppingPath;
        int iHashCode6 = (iHashCode5 + (enumC51946zk == null ? 0 : enumC51946zk.hashCode())) * 31;
        AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails = this.seatCellDetails;
        int iHashCode7 = (iHashCode6 + (seatCellDetails == null ? 0 : seatCellDetails.hashCode())) * 31;
        ShoppingContextInput shoppingContextInput = this.shoppingContextInput;
        return iHashCode7 + (shoppingContextInput != null ? shoppingContextInput.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    /* renamed from: j */
    public final Function0<Unit> m247183j() {
        return this.onCloseActionInvoked;
    }

    /* renamed from: k */
    public final AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> m247184k() {
        return this.prefetchedData;
    }

    /* renamed from: l, reason: from getter */
    public final AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails getSeatCellDetails() {
        return this.seatCellDetails;
    }

    /* renamed from: m, reason: from getter */
    public final ShoppingContextInput getShoppingContextInput() {
        return this.shoppingContextInput;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final FlightAncillaryToolbarData getToolbarData() {
        return this.toolbarData;
    }

    @NotNull
    public String toString() {
        return "AncillarySeatSelectionDataModel(journeyContinuationId=" + this.journeyContinuationId + ", toolbarData=" + this.toolbarData + ", errorCard=" + this.errorCard + ", bookingResult=" + this.bookingResult + ", flightsDetailComponentsCriteriaInput=" + this.flightsDetailComponentsCriteriaInput + ", prefetchedData=" + this.prefetchedData + ", onCloseActionInvoked=" + this.onCloseActionInvoked + ", ancillaryShoppingPath=" + this.ancillaryShoppingPath + ", seatCellDetails=" + this.seatCellDetails + ", shoppingContextInput=" + this.shoppingContextInput + ")";
    }

    public /* synthetic */ AncillarySeatSelectionDataModel(String str, FlightAncillaryToolbarData flightAncillaryToolbarData, MessagingCardUiModel messagingCardUiModel, Function1 function1, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, AbstractC76863d abstractC76863d, Function0 function0, EnumC51946zk enumC51946zk, AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails, ShoppingContextInput shoppingContextInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, flightAncillaryToolbarData, messagingCardUiModel, (i14 & 8) != 0 ? new Function1() { // from class: w22.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AncillarySeatSelectionDataModel.m247175b((AbstractC76863d) obj);
            }
        } : function1, flightsDetailComponentsCriteriaInput, abstractC76863d, (i14 & 64) != 0 ? null : function0, (i14 & 128) != 0 ? null : enumC51946zk, seatCellDetails, (i14 & 512) != 0 ? null : shoppingContextInput);
    }
}
