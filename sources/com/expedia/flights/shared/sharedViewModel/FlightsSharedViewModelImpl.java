package com.expedia.flights.shared.sharedViewModel;

import androidx.view.C4089e1;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.shared.dagger.FlightsSharedScope;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import du3.C23268a;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.InsuranceCriteriaInput;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsBoundNavigationAction;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsSharedViewModelImpl.kt */
@FlightsSharedScope
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\"\u0010'\u001a\u00020&8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020&8\u0016X\u0096D¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b4\u0010*¨\u00065"}, m122960d2 = {"Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModelImpl;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "flightsDetailsFragmentDataHandler", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "flightsRateDetailsFragmentDataHandler", "Lcom/expedia/flights/search/FlightsSearchHandler;", "searchHandler", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "pageIdentityProvider", "<init>", "(Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;Lcom/expedia/flights/search/FlightsSearchHandler;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "Lmd0/ak2;", "getPackageType", "()Lmd0/ak2;", "", "onCleared", "()V", "initFlightSearch", "Lwr/h4;", "flightsAction", "", "currentLegNumber", "triggerGreedySearchForNextLeg", "(Lwr/h4;I)V", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "getFlightsDetailsFragmentDataHandler", "()Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "getFlightsRateDetailsFragmentDataHandler", "()Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "getSearchHandler", "()Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "", "alreadyShownChangeFlightPopUp", "Z", "getAlreadyShownChangeFlightPopUp", "()Z", "setAlreadyShownChangeFlightPopUp", "(Z)V", "", "tripId", "Ljava/lang/String;", "getTripId", "()Ljava/lang/String;", "setTripId", "(Ljava/lang/String;)V", "isPackageUDPBackButtonEnabled", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class FlightsSharedViewModelImpl extends FlightsSharedViewModel {
    public static final int $stable = 8;
    private boolean alreadyShownChangeFlightPopUp;

    @NotNull
    private final FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler;

    @NotNull
    private final FlightsRateDetailsDataHandler flightsRateDetailsFragmentDataHandler;
    private final boolean isPackageUDPBackButtonEnabled;

    @NotNull
    private final FlightsPageIdentityProvider pageIdentityProvider;

    @NotNull
    private final FlightsSearchHandler searchHandler;
    private String tripId;

    /* compiled from: FlightsSharedViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModelImpl$1", m123675f = "FlightsSharedViewModelImpl.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModelImpl$1 */
    public static final class C151701 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C151701(Continuation<? super C151701> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsSharedViewModelImpl.this.new C151701(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<FlightSearchParams> searchParamsStateFlow = FlightsSharedViewModelImpl.this.getSearchHandler().getSearchParamsStateFlow();
                if (searchParamsStateFlow == null) {
                    return Unit.f159932a;
                }
                final FlightsSharedViewModelImpl flightsSharedViewModelImpl = FlightsSharedViewModelImpl.this;
                InterfaceC5606j<? super FlightSearchParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModelImpl.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FlightSearchParams) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(FlightSearchParams flightSearchParams, Continuation<? super Unit> continuation) {
                        FlightSearchParams.TripType tripType;
                        if (flightSearchParams != null && (tripType = flightSearchParams.getTripType()) != null) {
                            flightsSharedViewModelImpl.pageIdentityProvider.setTripType(tripType);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (searchParamsStateFlow.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C151701) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsSharedViewModelImpl(@NotNull FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, @NotNull FlightsRateDetailsDataHandler flightsRateDetailsFragmentDataHandler, @NotNull FlightsSearchHandler searchHandler, @NotNull FlightsPageIdentityProvider pageIdentityProvider) {
        Intrinsics.checkNotNullParameter(flightsDetailsFragmentDataHandler, "flightsDetailsFragmentDataHandler");
        Intrinsics.checkNotNullParameter(flightsRateDetailsFragmentDataHandler, "flightsRateDetailsFragmentDataHandler");
        Intrinsics.checkNotNullParameter(searchHandler, "searchHandler");
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        this.flightsDetailsFragmentDataHandler = flightsDetailsFragmentDataHandler;
        this.flightsRateDetailsFragmentDataHandler = flightsRateDetailsFragmentDataHandler;
        this.searchHandler = searchHandler;
        this.pageIdentityProvider = pageIdentityProvider;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C151701(null), 3, null);
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public boolean getAlreadyShownChangeFlightPopUp() {
        return this.alreadyShownChangeFlightPopUp;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public FlightsDetailsFragmentDataHandler getFlightsDetailsFragmentDataHandler() {
        return this.flightsDetailsFragmentDataHandler;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public FlightsRateDetailsDataHandler getFlightsRateDetailsFragmentDataHandler() {
        return this.flightsRateDetailsFragmentDataHandler;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public ak2 getPackageType() {
        return ak2.f187883l;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public FlightsSearchHandler getSearchHandler() {
        return this.searchHandler;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public FlightSearchParams getSearchParams() {
        return getSearchHandler().getSearchParams();
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public String getTripId() {
        return this.tripId;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    /* renamed from: isPackageUDPBackButtonEnabled, reason: from getter */
    public boolean getIsPackageUDPBackButtonEnabled() {
        return this.isPackageUDPBackButtonEnabled;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        getSearchHandler().dispose();
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public void setAlreadyShownChangeFlightPopUp(boolean z14) {
        this.alreadyShownChangeFlightPopUp = z14;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public void setTripId(String str) {
        this.tripId = str;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public void triggerGreedySearchForNextLeg(@NotNull FlightsBoundNavigationAction flightsAction, int currentLegNumber) throws Throwable {
        Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
        FlightsSearchHandler.doFlightSearch$default(getSearchHandler(), currentLegNumber + 1, flightsAction.getFlightsBoundNavigationJcid(), flightsAction.getStepIndicatorJcid(), (List) null, FlightSearchTriggerSource.INITIAL_SEARCH, flightsAction.getMipt(), (InsuranceCriteriaInput) null, getSearchHandler().getObid(), 64, (Object) null);
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public void initFlightSearch() {
    }
}
