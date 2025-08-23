package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.input.internal.C2554x;
import androidx.compose.foundation.text.input.internal.InterfaceC2491q;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p421m1.C45868m;
import p421m1.EnumC45872o;
import p501p1.AbstractC59275j;
import p501p1.C59272i;
import p501p1.InterfaceC59256c1;

/* compiled from: HandwritingDetector.android.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m122960d2 = {"Landroidx/compose/foundation/text/handwriting/a;", "Lp1/j;", "Lp1/c1;", "Lkotlin/Function0;", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "()V", "d", "Lkotlin/jvm/functions/Function0;", "I1", "()Lkotlin/jvm/functions/Function0;", "K1", "Landroidx/compose/foundation/text/input/internal/q;", "e", "Lkotlin/Lazy;", "J1", "()Landroidx/compose/foundation/text/input/internal/q;", "composeImm", "Landroidx/compose/foundation/text/handwriting/e;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/text/handwriting/e;", "getPointerInputNode", "()Landroidx/compose/foundation/text/handwriting/e;", "pointerInputNode", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.handwriting.a */
/* loaded from: classes.dex */
public final class C2388a extends AbstractC59275j implements InterfaceC59256c1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> callback;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy composeImm = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new a());

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C2392e pointerInputNode = (C2392e) delegate(new C2392e(new b()));

    /* compiled from: HandwritingDetector.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/q;", "g", "()Landroidx/compose/foundation/text/input/internal/q;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.handwriting.a$a */
    public static final class a extends Lambda implements Function0<InterfaceC2491q> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2491q invoke() {
            return C2554x.m9779a(C59272i.m185276a(C2388a.this));
        }
    }

    /* compiled from: HandwritingDetector.android.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.handwriting.a$b */
    public static final class b extends Lambda implements Function0<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            C2388a.this.m9017I1().invoke();
            C2388a.this.m9016J1().mo9588f();
            return Boolean.TRUE;
        }
    }

    public C2388a(@NotNull Function0<Unit> function0) {
        this.callback = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J1 */
    public final InterfaceC2491q m9016J1() {
        return (InterfaceC2491q) this.composeImm.getValue();
    }

    @NotNull
    /* renamed from: I1 */
    public final Function0<Unit> m9017I1() {
        return this.callback;
    }

    /* renamed from: K1 */
    public final void m9018K1(@NotNull Function0<Unit> function0) {
        this.callback = function0;
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        this.pointerInputNode.mo6698R0(pointerEvent, pass, bounds);
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public void mo6710m0() {
        this.pointerInputNode.mo6710m0();
    }
}
