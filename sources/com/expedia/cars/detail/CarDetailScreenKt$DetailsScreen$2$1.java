package com.expedia.cars.detail;

import androidx.compose.material.C2770l;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import xv3.InterfaceC84103o0;

/* compiled from: CarDetailScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.detail.CarDetailScreenKt$DetailsScreen$2$1", m123675f = "CarDetailScreen.kt", m123676l = {193}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class CarDetailScreenKt$DetailsScreen$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<CarDetailEvents, Unit> $action;
    final /* synthetic */ InterfaceC84103o0 $coroutineScope;
    final /* synthetic */ InterfaceC5604i<CarDetailViewEffect> $effect;
    final /* synthetic */ Function1<String, Unit> $onNavigate;
    final /* synthetic */ Function3<String, Boolean, Boolean, Unit> $openWeb;
    final /* synthetic */ C2770l $scaffoldState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CarDetailScreenKt$DetailsScreen$2$1(InterfaceC5604i<? extends CarDetailViewEffect> interfaceC5604i, Function1<? super String, Unit> function1, C2770l c2770l, InterfaceC84103o0 interfaceC84103o0, Function1<? super CarDetailEvents, Unit> function12, Function3<? super String, ? super Boolean, ? super Boolean, Unit> function3, Continuation<? super CarDetailScreenKt$DetailsScreen$2$1> continuation) {
        super(2, continuation);
        this.$effect = interfaceC5604i;
        this.$onNavigate = function1;
        this.$scaffoldState = c2770l;
        this.$coroutineScope = interfaceC84103o0;
        this.$action = function12;
        this.$openWeb = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CarDetailScreenKt$DetailsScreen$2$1(this.$effect, this.$onNavigate, this.$scaffoldState, this.$coroutineScope, this.$action, this.$openWeb, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i<CarDetailViewEffect> interfaceC5604i = this.$effect;
            final Function1<String, Unit> function1 = this.$onNavigate;
            final C2770l c2770l = this.$scaffoldState;
            final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
            final Function1<CarDetailEvents, Unit> function12 = this.$action;
            final Function3<String, Boolean, Boolean, Unit> function3 = this.$openWeb;
            InterfaceC5606j<? super CarDetailViewEffect> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.detail.CarDetailScreenKt$DetailsScreen$2$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((CarDetailViewEffect) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(CarDetailViewEffect carDetailViewEffect, Continuation<? super Unit> continuation) {
                    CarDetailScreenKt.observeDetailEffect(carDetailViewEffect, function1, c2770l.getSnackbarHostState(), interfaceC84103o0, function12, function3);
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
        return ((CarDetailScreenKt$DetailsScreen$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
