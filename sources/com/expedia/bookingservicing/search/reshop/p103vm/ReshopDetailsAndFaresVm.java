package com.expedia.bookingservicing.search.reshop.p103vm;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import du3.C23268a;
import e52.AbstractC24049c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ReshopDetailsAndFaresVm.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR*\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookingservicing/search/reshop/vm/ReshopDetailsAndFaresVm;", "Lcom/expedia/flights/detailsAndFares/vm/DetailsAndFaresViewModel;", "<init>", "()V", "Le52/c;", "action", "", "onSelectedFare", "(Le52/c;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "Law3/d0;", "_actionFlow", "Law3/d0;", "Law3/i0;", "actionFlow", "Law3/i0;", "getActionFlow", "()Law3/i0;", "setActionFlow", "(Law3/i0;)V", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ReshopDetailsAndFaresVm extends DetailsAndFaresViewModel {
    public static final int $stable = 8;

    @NotNull
    private InterfaceC5595d0<AbstractC24049c> _actionFlow;

    @NotNull
    private InterfaceC5605i0<? extends AbstractC24049c> actionFlow;

    /* compiled from: ReshopDetailsAndFaresVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookingservicing.search.reshop.vm.ReshopDetailsAndFaresVm$onSelectedFare$1", m123675f = "ReshopDetailsAndFaresVm.kt", m123676l = {20}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookingservicing.search.reshop.vm.ReshopDetailsAndFaresVm$onSelectedFare$1 */
    public static final class C131861 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AbstractC24049c $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C131861(AbstractC24049c abstractC24049c, Continuation<? super C131861> continuation) {
            super(2, continuation);
            this.$action = abstractC24049c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReshopDetailsAndFaresVm.this.new C131861(this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = ReshopDetailsAndFaresVm.this._actionFlow;
                AbstractC24049c abstractC24049c = this.$action;
                this.label = 1;
                if (interfaceC5595d0.emit(abstractC24049c, this) == objM68194g) {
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
            return ((C131861) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ReshopDetailsAndFaresVm() {
        InterfaceC5595d0<AbstractC24049c> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._actionFlow = interfaceC5595d0M25715b;
        this.actionFlow = C5608k.m25676a(interfaceC5595d0M25715b);
    }

    @NotNull
    public final InterfaceC5605i0<AbstractC24049c> getActionFlow() {
        return this.actionFlow;
    }

    @Override // com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel
    public void onSelectedFare(@NotNull AbstractC24049c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C131861(action, null), 3, null);
    }

    public final void setActionFlow(@NotNull InterfaceC5605i0<? extends AbstractC24049c> interfaceC5605i0) {
        Intrinsics.checkNotNullParameter(interfaceC5605i0, "<set-?>");
        this.actionFlow = interfaceC5605i0;
    }

    @Override // com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel
    public void setNavigationSource(@NotNull FlightsNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
    }
}
