package com.expedia.bookings.androidcommon.mojo.adapters.bottom.sheet;

import androidx.compose.material.C2738f2;
import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContext;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Action;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateUpdateAction;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import xv3.InterfaceC84103o0;

/* compiled from: MJBottomSheetView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.mojo.adapters.bottom.sheet.MJBottomSheetViewKt$MJBottomSheetView$3$1", m123675f = "MJBottomSheetView.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class MJBottomSheetViewKt$MJBottomSheetView$3$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ILocalStateContext $localState;
    final /* synthetic */ BottomSheetElement $model;
    final /* synthetic */ boolean $shouldDisplay;
    final /* synthetic */ C2738f2 $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MJBottomSheetViewKt$MJBottomSheetView$3$1(BottomSheetElement bottomSheetElement, C2738f2 c2738f2, boolean z14, ILocalStateContext iLocalStateContext, Continuation<? super MJBottomSheetViewKt$MJBottomSheetView$3$1> continuation) {
        super(2, continuation);
        this.$model = bottomSheetElement;
        this.$state = c2738f2;
        this.$shouldDisplay = z14;
        this.$localState = iLocalStateContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MJBottomSheetViewKt$MJBottomSheetView$3$1(this.$model, this.$state, this.$shouldDisplay, this.$localState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocalStatePropertyMutation localStatePropertyMutation;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (this.$model.getDismissAction() != null && Intrinsics.m123810e(this.$state.m10805e().name(), "Hidden") && this.$shouldDisplay) {
            Function1<List<? extends LocalStatePropertyMutation>, Unit> update = this.$localState.getUpdate();
            Action dismissAction = this.$model.getDismissAction();
            Intrinsics.m123813h(dismissAction, "null cannot be cast to non-null type com.expediagroup.ui.platform.mojo.protocol.model.LocalStateUpdateAction");
            List<LocalStatePropertyMutation> properties = ((LocalStateUpdateAction) dismissAction).getProperties();
            if (properties == null || (localStatePropertyMutation = properties.get(0)) == null) {
                localStatePropertyMutation = new LocalStatePropertyMutation();
            }
            update.invoke(C41062e.m123518e(localStatePropertyMutation));
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((MJBottomSheetViewKt$MJBottomSheetView$3$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
