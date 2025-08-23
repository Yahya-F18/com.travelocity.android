package androidx.compose.foundation;

import androidx.compose.foundation.relocation.C2316l;
import androidx.compose.p019ui.focus.C3106b0;
import androidx.compose.p019ui.focus.C3120i0;
import androidx.compose.p019ui.focus.InterfaceC3104a0;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3115g;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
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
import p002a0.InterfaceC0016l;
import p501p1.AbstractC59275j;
import p501p1.C59271h1;
import p501p1.InterfaceC59268g1;
import p501p1.InterfaceC59294q;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Focusable.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\n*\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00178\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Landroidx/compose/foundation/d0;", "Lp1/j;", "Landroidx/compose/ui/focus/g;", "Lp1/g1;", "Lp1/q;", "Landroidx/compose/ui/focus/a0;", "La0/l;", "interactionSource", "<init>", "(La0/l;)V", "", "H1", "Landroidx/compose/ui/focus/f0;", "focusState", "onFocusEvent", "(Landroidx/compose/ui/focus/f0;)V", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "", "d", "Z", "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", "e", "Landroidx/compose/ui/focus/f0;", "Landroidx/compose/foundation/c0;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/c0;", "focusableInteractionNode", "Landroidx/compose/foundation/e0;", "g", "Landroidx/compose/foundation/e0;", "focusablePinnableContainer", "Landroidx/compose/foundation/g0;", "h", "Landroidx/compose/foundation/g0;", "focusedBoundsNode", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.d0 */
/* loaded from: classes.dex */
public final class C1875d0 extends AbstractC59275j implements InterfaceC3115g, InterfaceC59268g1, InterfaceC59294q, InterfaceC3104a0 {

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC3114f0 focusState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C1872c0 focusableInteractionNode;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C1883e0 focusablePinnableContainer = (C1883e0) delegate(new C1883e0());

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C1889g0 focusedBoundsNode = (C1889g0) delegate(new C1889g0());

    /* compiled from: Focusable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.d0$a */
    public static final class a extends Lambda implements Function0<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(C3106b0.m12932c(C1875d0.this));
        }
    }

    /* compiled from: Focusable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.FocusableNode$onFocusEvent$1", m123675f = "Focusable.kt", m123676l = {224}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.d0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9148d;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C1875d0.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9148d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C1875d0 c1875d0 = C1875d0.this;
                this.f9148d = 1;
                if (C2316l.m8671b(c1875d0, null, this, 1, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C1875d0(InterfaceC0016l interfaceC0016l) {
        this.focusableInteractionNode = (C1872c0) delegate(new C1872c0(interfaceC0016l));
        delegate(C3120i0.m12979a());
    }

    /* renamed from: H1 */
    public final void m6743H1(InterfaceC0016l interactionSource) {
        this.focusableInteractionNode.m6738K1(interactionSource);
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        InterfaceC3114f0 interfaceC3114f0 = this.focusState;
        boolean z14 = false;
        if (interfaceC3114f0 != null && interfaceC3114f0.mo12972a()) {
            z14 = true;
        }
        C77035t.m241640h0(interfaceC77038w, z14);
        C77035t.m241618T(interfaceC77038w, null, new a(), 1, null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3115g
    public void onFocusEvent(@NotNull InterfaceC3114f0 focusState) {
        if (Intrinsics.m123810e(this.focusState, focusState)) {
            return;
        }
        boolean zMo12972a = focusState.mo12972a();
        if (zMo12972a) {
            C84086k.m264625d(getCoroutineScope(), null, null, new b(null), 3, null);
        }
        if (getIsAttached()) {
            C59271h1.m185274b(this);
        }
        this.focusableInteractionNode.m6737J1(zMo12972a);
        this.focusedBoundsNode.m6800J1(zMo12972a);
        this.focusablePinnableContainer.m6780I1(zMo12972a);
        this.focusState = focusState;
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        this.focusedBoundsNode.onGloballyPositioned(coordinates);
    }
}
