package com.expedia.bookings.launch.widget;

import aw3.C5608k;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.p080vm.LaunchCommunicationCenterTabViewModel;
import com.expedia.bookings.launch.p080vm.LaunchTabViewModel;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: LaunchCommunicationCenterTabView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.widget.LaunchCommunicationCenterTabView$viewModel$2$1$1", m123675f = "LaunchCommunicationCenterTabView.kt", m123676l = {27}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class LaunchCommunicationCenterTabView$viewModel$2$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ LaunchTabViewModel $vm;
    int label;
    final /* synthetic */ LaunchCommunicationCenterTabView this$0;

    /* compiled from: LaunchCommunicationCenterTabView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "unseen", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.widget.LaunchCommunicationCenterTabView$viewModel$2$1$1$1", m123675f = "LaunchCommunicationCenterTabView.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.widget.LaunchCommunicationCenterTabView$viewModel$2$1$1$1 */
    public static final class C119031 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ LaunchCommunicationCenterTabView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C119031(LaunchCommunicationCenterTabView launchCommunicationCenterTabView, Continuation<? super C119031> continuation) {
            super(2, continuation);
            this.this$0 = launchCommunicationCenterTabView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C119031 c119031 = new C119031(this.this$0, continuation);
            c119031.Z$0 = ((Boolean) obj).booleanValue();
            return c119031;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.this$0.getTabBadge().setVisibility(this.Z$0 ? 0 : 8);
            return Unit.f159932a;
        }

        public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
            return ((C119031) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchCommunicationCenterTabView$viewModel$2$1$1(LaunchTabViewModel launchTabViewModel, LaunchCommunicationCenterTabView launchCommunicationCenterTabView, Continuation<? super LaunchCommunicationCenterTabView$viewModel$2$1$1> continuation) {
        super(2, continuation);
        this.$vm = launchTabViewModel;
        this.this$0 = launchCommunicationCenterTabView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LaunchCommunicationCenterTabView$viewModel$2$1$1(this.$vm, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5625s0<Boolean> newActivity = ((LaunchCommunicationCenterTabViewModel) this.$vm).getCommunicationCenterRepo().getNewActivity();
            C119031 c119031 = new C119031(this.this$0, null);
            this.label = 1;
            if (C5608k.m25696k(newActivity, c119031, this) == objM68194g) {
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
        return ((LaunchCommunicationCenterTabView$viewModel$2$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
