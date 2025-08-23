package com.expedia.flights.rateDetails.detailsAndFares;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.flights.detailsAndFares.data.FareInsuranceCriteriaStatus;
import com.expedia.flights.detailsAndFares.data.UpgradedSelectedFareData;
import com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import du3.C23268a;
import e52.AbstractC24049c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import ma.AbstractC46506w0;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsSelectionActionFragment;
import p415lq.InsuranceCriteriaFragment;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DetailsAndFaresRateDetailsVM.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR)\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/detailsAndFares/DetailsAndFaresRateDetailsVM;", "Lcom/expedia/flights/detailsAndFares/vm/DetailsAndFaresViewModel;", "<init>", "()V", "Le52/c$o;", "action", "", "onFlightsSelectionAction", "(Le52/c$o;)V", "Le52/c;", "onSelectedFare", "(Le52/c;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "Law3/d0;", "Lkotlin/Pair;", "", "Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;", "upgradeFareSelectedFlow", "Law3/d0;", "getUpgradeFareSelectedFlow", "()Law3/d0;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DetailsAndFaresRateDetailsVM extends DetailsAndFaresViewModel {
    public static final int $stable = 8;
    private FlightsNavigationSource navigationSource;

    @NotNull
    private final InterfaceC5595d0<Pair<Integer, UpgradedSelectedFareData>> upgradeFareSelectedFlow = C5609k0.m25715b(0, 0, null, 6, null);

    /* compiled from: DetailsAndFaresRateDetailsVM.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.rateDetails.detailsAndFares.DetailsAndFaresRateDetailsVM$onFlightsSelectionAction$1", m123675f = "DetailsAndFaresRateDetailsVM.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.rateDetails.detailsAndFares.DetailsAndFaresRateDetailsVM$onFlightsSelectionAction$1 */
    public static final class C147371 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $upsellToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C147371(String str, Continuation<? super C147371> continuation) {
            super(2, continuation);
            this.$upsellToken = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DetailsAndFaresRateDetailsVM.this.new C147371(this.$upsellToken, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v3, types: [T, md0.hq1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                FareInsuranceCriteriaStatus fareInsuranceCriteriaStatus = DetailsAndFaresRateDetailsVM.this.getMapOfUserUpdatedInsuranceCriteria$flights_release().get(this.$upsellToken);
                if (fareInsuranceCriteriaStatus != null) {
                    if (fareInsuranceCriteriaStatus.getEnabled()) {
                        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                        InsuranceCriteriaFragment.InsuranceCriteria criteria = fareInsuranceCriteriaStatus.getCriteria();
                        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(criteria != null ? criteria.getFreePmpCustomerPlacement() : null);
                        InsuranceCriteriaFragment.InsuranceCriteria criteria2 = fareInsuranceCriteriaStatus.getCriteria();
                        objectRef.f160328d = new InsuranceCriteriaInput(abstractC46506w0M146519c, null, null, companion.m146519c(criteria2 != null ? criteria2.getSelectedProductId() : null), 6, null);
                    } else {
                        objectRef2.f160328d = fareInsuranceCriteriaStatus.getJcidWithoutInsurance();
                    }
                }
                InterfaceC5595d0<Pair<Integer, UpgradedSelectedFareData>> upgradeFareSelectedFlow = DetailsAndFaresRateDetailsVM.this.getUpgradeFareSelectedFlow();
                Pair<Integer, UpgradedSelectedFareData> pair = new Pair<>(Boxing.m123672d(DetailsAndFaresRateDetailsVM.this.getCurrentLegNumber()), new UpgradedSelectedFareData(this.$upsellToken, (InsuranceCriteriaInput) objectRef.f160328d, (String) objectRef2.f160328d, DetailsAndFaresRateDetailsVM.this.getSelectedTokensInput()));
                this.label = 1;
                if (upgradeFareSelectedFlow.emit(pair, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C147371) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    private final void onFlightsSelectionAction(AbstractC24049c.FlightsSelectionAction action) {
        FlightsSelectionActionFragment flightsSelectionAction = action.getFlightsSelectionAction();
        String value = flightsSelectionAction != null ? flightsSelectionAction.getValue() : null;
        if (value == null) {
            value = "";
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C147371(value, null), 3, null);
        resetUserUpdatedInsuranceCriteria();
    }

    @NotNull
    public final InterfaceC5595d0<Pair<Integer, UpgradedSelectedFareData>> getUpgradeFareSelectedFlow() {
        return this.upgradeFareSelectedFlow;
    }

    @Override // com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel
    public void onSelectedFare(@NotNull AbstractC24049c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC24049c.FlightsSelectionAction) {
            onFlightsSelectionAction((AbstractC24049c.FlightsSelectionAction) action);
            return;
        }
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateToSearch();
    }

    @Override // com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel
    public void setNavigationSource(@NotNull FlightsNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = navigationSource;
    }
}
