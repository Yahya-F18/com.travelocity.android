package com.expedia.android.maps.compose;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.android.maps.compose.EGMapEvent;
import com.expedia.android.maps.viewmodel.EGMapViewModel;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import xv3.InterfaceC84103o0;

/* compiled from: EGMap.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.compose.EGMapKt$EGMap$6$1", m123675f = "EGMap.kt", m123676l = {84}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class EGMapKt$EGMap$6$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC5604i<EGMapEvent> $eventFlow;
    final /* synthetic */ EGMapViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EGMapKt$EGMap$6$1(InterfaceC5604i<? extends EGMapEvent> interfaceC5604i, EGMapViewModel eGMapViewModel, Continuation<? super EGMapKt$EGMap$6$1> continuation) {
        super(2, continuation);
        this.$eventFlow = interfaceC5604i;
        this.$viewModel = eGMapViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EGMapKt$EGMap$6$1(this.$eventFlow, this.$viewModel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i<EGMapEvent> interfaceC5604i = this.$eventFlow;
            final EGMapViewModel eGMapViewModel = this.$viewModel;
            InterfaceC5606j<? super EGMapEvent> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.android.maps.compose.EGMapKt$EGMap$6$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((EGMapEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(EGMapEvent eGMapEvent, Continuation<? super Unit> continuation) {
                    if (eGMapEvent instanceof EGMapEvent.FeatureSelect) {
                        eGMapViewModel.updateSelectedMapFeature$com_expedia_android_maps(((EGMapEvent.FeatureSelect) eGMapEvent).getFeature());
                    } else {
                        if (!Intrinsics.m123810e(eGMapEvent, EGMapEvent.FeatureDeselect.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        eGMapViewModel.updateSelectedMapFeature$com_expedia_android_maps(null);
                    }
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604i.collect(interfaceC5606j, this) == objM68194g) {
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
        return ((EGMapKt$EGMap$6$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
