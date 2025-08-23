package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iw3.InterfaceC35699a;
import ju3.C38171b;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84098n;

/* compiled from: Transition.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0015\u000eJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0010¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\u0005R+\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0017\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\"\u0010\u001b\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010&R+\u0010/\u001a\u00020(2\u0006\u0010\r\u001a\u00020(8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00106\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b)\u00103\"\u0004\b4\u00105R\u001a\u0010:\u001a\u0002078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u00108\u001a\u0004\b1\u00109¨\u0006;"}, m122960d2 = {"Lv/j1;", "S", "Lv/x1;", "", "m", "()V", "Lv/v1;", "transition", PhoneLaunchActivity.TAG, "(Lv/v1;)V", "g", "k", "l", "<set-?>", "b", "Ln0/i1;", "()Ljava/lang/Object;", "setTargetState$animation_core_release", "(Ljava/lang/Object;)V", "targetState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "currentState", "Ljava/lang/Object;", "getComposedTargetState$animation_core_release", "n", "composedTargetState", "e", "Lv/v1;", "", "J", "getTotalDurationNanos$animation_core_release", "()J", "setTotalDurationNanos$animation_core_release", "(J)V", "totalDurationNanos", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "recalculateTotalDurationNanos", "", "h", "Ln0/e1;", "j", "()F", "setFraction", "(F)V", "fraction", "Lxv3/n;", "i", "Lxv3/n;", "()Lxv3/n;", "o", "(Lxv3/n;)V", "compositionContinuation", "Liw3/a;", "Liw3/a;", "()Liw3/a;", "compositionContinuationMutex", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.j1 */
/* loaded from: classes.dex */
public final class C76916j1<S> extends AbstractC76966x1<S> {

    /* renamed from: l */
    public static final int f312183l = 8;

    /* renamed from: m */
    @NotNull
    public static final C76926m f312184m = new C76926m(0.0f);

    /* renamed from: n */
    @NotNull
    public static final C76926m f312185n = new C76926m(1.0f);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 targetState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentState;

    /* renamed from: d, reason: from kotlin metadata */
    public S composedTargetState;

    /* renamed from: e, reason: from kotlin metadata */
    public C76960v1<S> transition;

    /* renamed from: f, reason: from kotlin metadata */
    public long totalDurationNanos;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> recalculateTotalDurationNanos;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 fraction;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC84098n<? super S> compositionContinuation;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a compositionContinuationMutex;

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"Lv/j1$b;", "", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.j1$b */
    public static final class b {
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: a */
    public S mo240897a() {
        return (S) this.currentState.getValue();
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: b */
    public S mo240898b() {
        return (S) this.targetState.getValue();
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: d */
    public void mo240899d(S s14) {
        this.currentState.setValue(s14);
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: f */
    public void mo240900f(@NotNull C76960v1<S> transition) {
        C76960v1<S> c76960v1 = this.transition;
        if (!(c76960v1 == null || Intrinsics.m123810e(transition, c76960v1))) {
            C76904g1.m240945b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.transition + ", new instance: " + transition);
        }
        this.transition = transition;
    }

    @Override // kotlin.AbstractC76966x1
    /* renamed from: g */
    public void mo240901g() {
        this.transition = null;
        C76963w1.m241260e().m265936k(this);
    }

    /* renamed from: h */
    public final InterfaceC84098n<S> m240975h() {
        return this.compositionContinuation;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final InterfaceC35699a getCompositionContinuationMutex() {
        return this.compositionContinuationMutex;
    }

    /* renamed from: j */
    public final float m240977j() {
        return this.fraction.mo12771a();
    }

    /* renamed from: k */
    public final void m240978k() {
        C76963w1.m241260e().m265940o(this, C76963w1.f312482a, this.recalculateTotalDurationNanos);
    }

    /* renamed from: l */
    public final void m240979l() {
        long j14 = this.totalDurationNanos;
        m240978k();
        long j15 = this.totalDurationNanos;
        if (j14 == j15 || j15 == 0) {
            return;
        }
        m240980m();
    }

    /* renamed from: m */
    public final void m240980m() {
        C76960v1<S> c76960v1 = this.transition;
        if (c76960v1 == null) {
            return;
        }
        c76960v1.m241184F(C38171b.m114356e(m240977j() * c76960v1.m241206p()));
    }

    /* renamed from: n */
    public final void m240981n(S s14) {
        this.composedTargetState = s14;
    }

    /* renamed from: o */
    public final void m240982o(InterfaceC84098n<? super S> interfaceC84098n) {
        this.compositionContinuation = interfaceC84098n;
    }
}
