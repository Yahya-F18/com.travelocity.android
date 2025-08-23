package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.input.internal.C2554x;
import androidx.compose.foundation.text.input.internal.InterfaceC2491q;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3115g;
import du3.C23268a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p501p1.C59272i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: HandwritingHandler.android.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/foundation/text/handwriting/b;", "Landroidx/compose/ui/focus/g;", "Landroidx/compose/ui/Modifier$a;", "<init>", "()V", "Landroidx/compose/ui/focus/f0;", "focusState", "", "onFocusEvent", "(Landroidx/compose/ui/focus/f0;)V", "d", "Landroidx/compose/ui/focus/f0;", "Landroidx/compose/foundation/text/input/internal/q;", "e", "Lkotlin/Lazy;", "I1", "()Landroidx/compose/foundation/text/input/internal/q;", "composeImm", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.handwriting.b */
/* loaded from: classes.dex */
public final class C2389b extends Modifier.AbstractC3066a implements InterfaceC3115g {

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC3114f0 focusState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy composeImm = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new a());

    /* compiled from: HandwritingHandler.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/q;", "g", "()Landroidx/compose/foundation/text/input/internal/q;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.handwriting.b$a */
    public static final class a extends Lambda implements Function0<InterfaceC2491q> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2491q invoke() {
            return C2554x.m9779a(C59272i.m185276a(C2389b.this));
        }
    }

    /* compiled from: HandwritingHandler.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.handwriting.HandwritingHandlerNode$onFocusEvent$1", m123675f = "HandwritingHandler.android.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.handwriting.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12410d;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2389b.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f12410d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C2389b.this.m9021I1().mo9587e();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: I1 */
    public final InterfaceC2491q m9021I1() {
        return (InterfaceC2491q) this.composeImm.getValue();
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3115g
    public void onFocusEvent(@NotNull InterfaceC3114f0 focusState) {
        if (Intrinsics.m123810e(this.focusState, focusState)) {
            return;
        }
        this.focusState = focusState;
        if (focusState.mo12973b()) {
            C84086k.m264625d(getCoroutineScope(), null, null, new b(null), 3, null);
        }
    }
}
