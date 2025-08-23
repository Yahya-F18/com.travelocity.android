package com.expedia.packages.psr.detailsPage.compose;

import androidx.compose.material.C2770l;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEffect;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: PackageDetailsPageScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt$PackageDetailsPageScreen$3$1", m123675f = "PackageDetailsPageScreen.kt", m123676l = {128}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackageDetailsPageScreenKt$PackageDetailsPageScreen$3$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC84103o0 $coroutineScope;
    final /* synthetic */ InterfaceC5604i<PackageDetailsPageEffect> $effect;
    final /* synthetic */ Function0<Unit> $onBackPressed;
    final /* synthetic */ C2770l $scaffoldState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PackageDetailsPageScreenKt$PackageDetailsPageScreen$3$1(InterfaceC5604i<? extends PackageDetailsPageEffect> interfaceC5604i, C2770l c2770l, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, Continuation<? super PackageDetailsPageScreenKt$PackageDetailsPageScreen$3$1> continuation) {
        super(2, continuation);
        this.$effect = interfaceC5604i;
        this.$scaffoldState = c2770l;
        this.$coroutineScope = interfaceC84103o0;
        this.$onBackPressed = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackageDetailsPageScreenKt$PackageDetailsPageScreen$3$1(this.$effect, this.$scaffoldState, this.$coroutineScope, this.$onBackPressed, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i<PackageDetailsPageEffect> interfaceC5604i = this.$effect;
            final C2770l c2770l = this.$scaffoldState;
            final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
            final Function0<Unit> function0 = this.$onBackPressed;
            InterfaceC5606j<? super PackageDetailsPageEffect> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.packages.psr.detailsPage.compose.PackageDetailsPageScreenKt$PackageDetailsPageScreen$3$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((PackageDetailsPageEffect) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(PackageDetailsPageEffect packageDetailsPageEffect, Continuation<? super Unit> continuation) {
                    PackageDetailsPageScreenKt.observeEffect(packageDetailsPageEffect, c2770l.getSnackbarHostState(), interfaceC84103o0, function0);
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
        return ((PackageDetailsPageScreenKt$PackageDetailsPageScreen$3$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
