package com.expedia.packages.udp;

import com.expedia.packages.common.udp.handler.flight.FlightCardCallbackEvents;
import com.expedia.packages.udp.data.FlightCardInput;
import du3.C23268a;
import e52.AbstractC24049c;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.FlightNaturalKeyInput;
import md0.FlightsDetailComponentsCriteriaInput;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesUDPFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragment$FlightCardSharedUIComponent$1$1$3$1$1$1", m123675f = "PackagesUDPFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackagesUDPFragment$FlightCardSharedUIComponent$1$1$3$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53426d3<FlightCardInput> $data;
    final /* synthetic */ FlightCardCallbackEvents $event;
    int label;
    final /* synthetic */ PackagesUDPFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesUDPFragment$FlightCardSharedUIComponent$1$1$3$1$1$1(FlightCardCallbackEvents flightCardCallbackEvents, PackagesUDPFragment packagesUDPFragment, InterfaceC53426d3<FlightCardInput> interfaceC53426d3, Continuation<? super PackagesUDPFragment$FlightCardSharedUIComponent$1$1$3$1$1$1> continuation) {
        super(2, continuation);
        this.$event = flightCardCallbackEvents;
        this.this$0 = packagesUDPFragment;
        this.$data = interfaceC53426d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesUDPFragment$FlightCardSharedUIComponent$1$1$3$1$1$1(this.$event, this.this$0, this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        FlightCardCallbackEvents flightCardCallbackEvents = this.$event;
        if (flightCardCallbackEvents instanceof FlightCardCallbackEvents.ChangeFlightButtonClick) {
            this.this$0.getViewModel().handleChangeFlightClick(((FlightCardCallbackEvents.ChangeFlightButtonClick) this.$event).getFlightAction(), ((FlightCardCallbackEvents.ChangeFlightButtonClick) this.$event).getIsInbound());
        } else {
            if (flightCardCallbackEvents instanceof FlightCardCallbackEvents.ChangeFareSheetAction) {
                PackagesUDPFragmentViewModel viewModel = this.this$0.getViewModel();
                AbstractC24049c.FlightsSelectionAction flightsAction = ((FlightCardCallbackEvents.ChangeFareSheetAction) this.$event).getFlightsAction();
                FlightCardInput value = this.$data.getValue();
                FlightNaturalKeyInput fightNaturalKeyInput = value != null ? value.getFightNaturalKeyInput() : null;
                FlightCardInput value2 = this.$data.getValue();
                viewModel.handleChangeFareClick(flightsAction, fightNaturalKeyInput, value2 != null ? value2.getSessionID() : null);
            } else {
                if (!(flightCardCallbackEvents instanceof FlightCardCallbackEvents.FlightDetailClick)) {
                    throw new NoWhenBranchMatchedException();
                }
                PackagesUDPFragmentViewModel viewModel2 = this.this$0.getViewModel();
                FlightCardInput value3 = this.$data.getValue();
                FlightsDetailComponentsCriteriaInput flightsDetailCriteriaInput = value3 != null ? value3.getFlightsDetailCriteriaInput() : null;
                FlightCardInput value4 = this.$data.getValue();
                viewModel2.handleFlightDetailsLinkClick(flightsDetailCriteriaInput, value4 != null ? value4.getShoppingContext() : null, ((FlightCardCallbackEvents.FlightDetailClick) this.$event).getFlightDetailsSheetData());
            }
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((PackagesUDPFragment$FlightCardSharedUIComponent$1$1$3$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
