package com.expedia.productdetails.data;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42769r;
import p501p1.C59263f;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59294q;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ComponentPositionProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/productdetails/data/CompositionPositionTracker;", "Landroidx/compose/ui/Modifier$a;", "Lp1/q;", "Lp1/e;", "", "componentIdentifier", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/layout/w;", "coordinates", "", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "Ljava/lang/String;", "getComponentIdentifier", "()Ljava/lang/String;", "setComponentIdentifier", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CompositionPositionTracker extends Modifier.AbstractC3066a implements InterfaceC59294q, InterfaceC59260e {
    public static final int $stable = 8;

    @NotNull
    private String componentIdentifier;

    /* compiled from: ComponentPositionProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.productdetails.data.CompositionPositionTracker$onGloballyPositioned$1", m123675f = "ComponentPositionProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.productdetails.data.CompositionPositionTracker$onGloballyPositioned$1 */
    public static final class C171961 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ComponentPositionProvider $componentProvider;
        final /* synthetic */ InterfaceC3348w $coordinates;
        int label;
        final /* synthetic */ CompositionPositionTracker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C171961(ComponentPositionProvider componentPositionProvider, CompositionPositionTracker compositionPositionTracker, InterfaceC3348w interfaceC3348w, Continuation<? super C171961> continuation) {
            super(2, continuation);
            this.$componentProvider = componentPositionProvider;
            this.this$0 = compositionPositionTracker;
            this.$coordinates = interfaceC3348w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C171961(this.$componentProvider, this.this$0, this.$coordinates, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.$componentProvider.updateComponentPosition(this.this$0.getComponentIdentifier(), new ComponentLayoutPos(C21061g.m61897n(C3350x.m14162g(this.$coordinates)), C42769r.m134845f(this.$coordinates.mo14052b())));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C171961) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CompositionPositionTracker(@NotNull String componentIdentifier) {
        Intrinsics.checkNotNullParameter(componentIdentifier, "componentIdentifier");
        this.componentIdentifier = componentIdentifier;
    }

    @NotNull
    public final String getComponentIdentifier() {
        return this.componentIdentifier;
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        ComponentPositionProvider componentPositionProvider = (ComponentPositionProvider) C59263f.m185257a(this, ComponentPositionProviderKt.getLocalComponentPositionProvider());
        if (componentPositionProvider.getTrackedComponentIdentifiers().isEmpty() || componentPositionProvider.getTrackedComponentIdentifiers().contains(this.componentIdentifier)) {
            C84086k.m264625d(getCoroutineScope(), null, null, new C171961(componentPositionProvider, this, coordinates, null), 3, null);
        }
    }

    public final void setComponentIdentifier(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.componentIdentifier = str;
    }
}
