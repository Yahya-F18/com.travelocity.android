package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3115g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p421m1.C45868m;
import p421m1.C45869m0;
import p421m1.EnumC45872o;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.InterfaceC45873o0;
import p501p1.AbstractC59275j;
import p501p1.InterfaceC59256c1;

/* compiled from: StylusHandwriting.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0017R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\bR\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m122960d2 = {"Landroidx/compose/foundation/text/handwriting/d;", "Lp1/j;", "Lp1/c1;", "Landroidx/compose/ui/focus/g;", "Lkotlin/Function0;", "", "onHandwritingSlopExceeded", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/focus/f0;", "focusState", "", "onFocusEvent", "(Landroidx/compose/ui/focus/f0;)V", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "()V", "Y0", "d", "Lkotlin/jvm/functions/Function0;", "I1", "()Lkotlin/jvm/functions/Function0;", "J1", "e", "Z", "focused", "Lm1/o0;", PhoneLaunchActivity.TAG, "Lm1/o0;", "suspendingPointerInputModifierNode", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.handwriting.d */
/* loaded from: classes.dex */
public class C2391d extends AbstractC59275j implements InterfaceC59256c1, InterfaceC3115g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function0<Boolean> onHandwritingSlopExceeded;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean focused;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC45873o0 suspendingPointerInputModifierNode = (InterfaceC45873o0) delegate(C45869m0.m144482a(new a(null)));

    /* compiled from: StylusHandwriting.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1", m123675f = "StylusHandwriting.kt", m123676l = {132}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.handwriting.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12417d;

        /* renamed from: e */
        public /* synthetic */ Object f12418e;

        /* compiled from: StylusHandwriting.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", m123675f = "StylusHandwriting.kt", m123676l = {134, 158, 186}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.handwriting.d$a$a, reason: collision with other inner class name */
        public static final class C89113a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f12420d;

            /* renamed from: e */
            public Object f12421e;

            /* renamed from: f */
            public int f12422f;

            /* renamed from: g */
            public /* synthetic */ Object f12423g;

            /* renamed from: h */
            public final /* synthetic */ C2391d f12424h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89113a(C2391d c2391d, Continuation<? super C89113a> continuation) {
                super(2, continuation);
                this.f12424h = c2391d;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                C89113a c89113a = new C89113a(this.f12424h, continuation);
                c89113a.f12423g = obj;
                return c89113a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
            
                if (r8 == r1) goto L68;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00e8, code lost:
            
                if (r9 != r1) goto L42;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x0180, code lost:
            
                if (r5 != r1) goto L69;
             */
            /* JADX WARN: Code restructure failed: missing block: B:68:0x0182, code lost:
            
                return r1;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00e8 -> B:42:0x00ec). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0180 -> B:69:0x0183). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
                /*
                    Method dump skipped, instructions count: 455
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.handwriting.C2391d.a.C89113a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((C89113a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = C2391d.this.new a(continuation);
            aVar.f12418e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12417d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f12418e;
                C89113a c89113a = new C89113a(C2391d.this, null);
                this.f12417d = 1;
                if (C1900a0.m6816d(interfaceC45853e0, c89113a, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C2391d(@NotNull Function0<Boolean> function0) {
        this.onHandwritingSlopExceeded = function0;
    }

    @NotNull
    /* renamed from: I1 */
    public final Function0<Boolean> m9027I1() {
        return this.onHandwritingSlopExceeded;
    }

    /* renamed from: J1 */
    public final void m9028J1(@NotNull Function0<Boolean> function0) {
        this.onHandwritingSlopExceeded = function0;
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        this.suspendingPointerInputModifierNode.mo6698R0(pointerEvent, pass, bounds);
    }

    /* renamed from: Y0 */
    public final void m9029Y0() {
        this.suspendingPointerInputModifierNode.mo144500Y0();
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public void mo6710m0() {
        this.suspendingPointerInputModifierNode.mo6710m0();
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3115g
    public void onFocusEvent(@NotNull InterfaceC3114f0 focusState) {
        this.focused = focusState.mo12972a();
    }
}
