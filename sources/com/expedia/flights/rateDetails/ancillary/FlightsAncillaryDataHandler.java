package com.expedia.flights.rateDetails.ancillary;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5606j;
import com.expedia.flights.detailsAndFares.data.UpgradedSelectedFareData;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.google.android.gms.maps.model.PinConfig;
import cr.BaggageAncillaryDetailsLoadedQuery;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsAncillaryDataHandler.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\u00068F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010\b\"\u0004\b2\u00103R$\u00104\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00100\u001a\u0004\b5\u0010\b\"\u0004\b6\u00103R$\u00107\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00100\u001a\u0004\b8\u0010\b\"\u0004\b9\u00103R,\u0010<\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR,\u0010C\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010B\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010A¨\u0006F"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "<init>", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)V", "", "getJourneyContinuationId", "()Ljava/lang/String;", "getTripId", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryData;", "getAncillaryData", "()Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryData;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Law3/d0;", "Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;", "upgradedSelectedFareDataFlow", "Law3/d0;", "getUpgradedSelectedFareDataFlow", "()Law3/d0;", "", "isPackageAncillaryPath", "Z", "()Z", "setPackageAncillaryPath", "(Z)V", "Lmd0/v21;", "flightsDetailComponentCriteria", "Lmd0/v21;", "getFlightsDetailComponentCriteria", "()Lmd0/v21;", "setFlightsDetailComponentCriteria", "(Lmd0/v21;)V", "Lmd0/db3;", "shoppingContextInput", "Lmd0/db3;", "getShoppingContextInput", "()Lmd0/db3;", "setShoppingContextInput", "(Lmd0/db3;)V", "Lro/b$e;", "ancillaryDetails", "Lro/b$e;", "getAncillaryDetails", "()Lro/b$e;", "setAncillaryDetails", "(Lro/b$e;)V", "inlineErrorMessage", "Ljava/lang/String;", "getInlineErrorMessage", "setInlineErrorMessage", "(Ljava/lang/String;)V", "ancillaryId", "getAncillaryId", "setAncillaryId", "selectedOfferToken", "getSelectedOfferToken", "setSelectedOfferToken", "Luz2/d;", "Lcr/b$e;", "baggageDetailsLoadedQueryData", "Luz2/d;", "getBaggageDetailsLoadedQueryData", "()Luz2/d;", "setBaggageDetailsLoadedQueryData", "(Luz2/d;)V", "Lyr/b$c;", "seatMapDetailsLoadedQueryData", "getSeatMapDetailsLoadedQueryData", "setSeatMapDetailsLoadedQueryData", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsAncillaryDataHandler {
    public static final int $stable = 8;
    private AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails;
    private String ancillaryId;
    private AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> baggageDetailsLoadedQueryData;
    private FlightsDetailComponentsCriteriaInput flightsDetailComponentCriteria;

    @NotNull
    private final FlightsSharedViewModel flightsSharedViewModel;
    private String inlineErrorMessage;
    private boolean isPackageAncillaryPath;
    private AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> seatMapDetailsLoadedQueryData;
    private String selectedOfferToken;
    private ShoppingContextInput shoppingContextInput;

    @NotNull
    private final InterfaceC5595d0<UpgradedSelectedFareData> upgradedSelectedFareDataFlow;

    /* compiled from: FlightsAncillaryDataHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler$1", m123675f = "FlightsAncillaryDataHandler.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler$1 */
    public static final class C146751 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C146751(Continuation<? super C146751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsAncillaryDataHandler.this.new C146751(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<UpgradedSelectedFareData> upgradedSelectedFareDataFlow = FlightsAncillaryDataHandler.this.getUpgradedSelectedFareDataFlow();
                final FlightsAncillaryDataHandler flightsAncillaryDataHandler = FlightsAncillaryDataHandler.this;
                InterfaceC5606j<? super UpgradedSelectedFareData> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((UpgradedSelectedFareData) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(UpgradedSelectedFareData upgradedSelectedFareData, Continuation<? super Unit> continuation) {
                        flightsAncillaryDataHandler.setSelectedOfferToken(upgradedSelectedFareData.getUpsellToken());
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (upgradedSelectedFareDataFlow.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C146751) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsAncillaryDataHandler(@NotNull FlightsSharedViewModel flightsSharedViewModel) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        this.flightsSharedViewModel = flightsSharedViewModel;
        this.upgradedSelectedFareDataFlow = C5609k0.m25715b(1, 0, null, 6, null);
        C84086k.m264625d(C4089e1.m18680a(flightsSharedViewModel), null, null, new C146751(null), 3, null);
    }

    @NotNull
    public final FlightsAncillaryData getAncillaryData() {
        return new FlightsAncillaryData(getJourneyContinuationId(), this.selectedOfferToken, this.ancillaryId);
    }

    public final AndroidFlightsAncillarySummaryLoadingQuery.Data getAncillaryDetails() {
        return this.ancillaryDetails;
    }

    public final String getAncillaryId() {
        return this.ancillaryId;
    }

    public final AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> getBaggageDetailsLoadedQueryData() {
        return this.baggageDetailsLoadedQueryData;
    }

    public final FlightsDetailComponentsCriteriaInput getFlightsDetailComponentCriteria() {
        return this.flightsDetailComponentCriteria;
    }

    public final String getInlineErrorMessage() {
        String str = this.inlineErrorMessage;
        this.inlineErrorMessage = null;
        return str;
    }

    @NotNull
    public final String getJourneyContinuationId() {
        String tripId = getTripId();
        if (tripId == null) {
            tripId = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getDetailsJourneyContinuationId();
            if (StringsKt.m130339n0(tripId)) {
                FlightsRateDetailsMetaParams flightMetaParams = this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightMetaParams();
                return String.valueOf(flightMetaParams != null ? flightMetaParams.getJourneyIdentifier() : null);
            }
        }
        return tripId;
    }

    public final AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> getSeatMapDetailsLoadedQueryData() {
        return this.seatMapDetailsLoadedQueryData;
    }

    public final String getSelectedOfferToken() {
        return this.selectedOfferToken;
    }

    public final ShoppingContextInput getShoppingContextInput() {
        return this.shoppingContextInput;
    }

    public final String getTripId() {
        return this.flightsSharedViewModel.getTripId();
    }

    @NotNull
    public final InterfaceC5595d0<UpgradedSelectedFareData> getUpgradedSelectedFareDataFlow() {
        return this.upgradedSelectedFareDataFlow;
    }

    /* renamed from: isPackageAncillaryPath, reason: from getter */
    public final boolean getIsPackageAncillaryPath() {
        return this.isPackageAncillaryPath;
    }

    public final void setAncillaryDetails(AndroidFlightsAncillarySummaryLoadingQuery.Data eVar) {
        this.ancillaryDetails = eVar;
    }

    public final void setAncillaryId(String str) {
        this.ancillaryId = str;
    }

    public final void setBaggageDetailsLoadedQueryData(AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> abstractC76863d) {
        this.baggageDetailsLoadedQueryData = abstractC76863d;
    }

    public final void setFlightsDetailComponentCriteria(FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput) {
        this.flightsDetailComponentCriteria = flightsDetailComponentsCriteriaInput;
    }

    public final void setInlineErrorMessage(String str) {
        this.inlineErrorMessage = str;
    }

    public final void setPackageAncillaryPath(boolean z14) {
        this.isPackageAncillaryPath = z14;
    }

    public final void setSeatMapDetailsLoadedQueryData(AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> abstractC76863d) {
        this.seatMapDetailsLoadedQueryData = abstractC76863d;
    }

    public final void setSelectedOfferToken(String str) {
        this.selectedOfferToken = str;
    }

    public final void setShoppingContextInput(ShoppingContextInput shoppingContextInput) {
        this.shoppingContextInput = shoppingContextInput;
    }
}
