package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.input.internal.AbstractC2485o2;
import androidx.compose.foundation.text.selection.C2625q0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3459e2;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.p019ui.platform.InterfaceC3454d2;
import androidx.compose.p019ui.platform.InterfaceC3464f2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.quantummetric.instrument.BuildConfig;
import du3.C23268a;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p501p1.C59263f;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59294q;
import xv3.C84086k;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010 \u001a\u0004\u0018\u00010\u001f2'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0018¢\u0006\u0002\b\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R/\u00106\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\u00148V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0017R\u0016\u0010:\u001a\u0004\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/k2;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/platform/d2;", "Lp1/e;", "Lp1/q;", "Landroidx/compose/foundation/text/input/internal/o2$a;", "Landroidx/compose/foundation/text/input/internal/o2;", "serviceAdapter", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/q0;", "textFieldSelectionManager", "<init>", "(Landroidx/compose/foundation/text/input/internal/o2;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/q0;)V", "", "J1", "(Landroidx/compose/foundation/text/input/internal/o2;)V", "onAttach", "()V", "onDetach", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/f2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lxv3/b2;", "f1", "(Lkotlin/jvm/functions/Function2;)Lxv3/b2;", "d", "Landroidx/compose/foundation/text/input/internal/o2;", "e", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "y0", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "I1", "(Landroidx/compose/foundation/text/LegacyTextFieldState;)V", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/text/selection/q0;", "l0", "()Landroidx/compose/foundation/text/selection/q0;", "K1", "(Landroidx/compose/foundation/text/selection/q0;)V", "<set-?>", "g", "Ln0/i1;", "r", "()Landroidx/compose/ui/layout/w;", "H1", "layoutCoordinates", "Landroidx/compose/ui/platform/p2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/p2;", "softwareKeyboardController", "Landroidx/compose/ui/platform/c3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/c3;", "viewConfiguration", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.k2 */
/* loaded from: classes.dex */
public final class C2465k2 extends Modifier.AbstractC3066a implements InterfaceC3454d2, InterfaceC59260e, InterfaceC59294q, AbstractC2485o2.a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public AbstractC2485o2 serviceAdapter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public LegacyTextFieldState legacyTextFieldState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public C2625q0 textFieldSelectionManager;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 layoutCoordinates = C53513x2.m167685f(null, null, 2, null);

    /* compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", m123675f = "LegacyAdaptingPlatformTextInputModifierNode.kt", m123676l = {BuildConfig.VERSION_CODE}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.k2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12789d;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3464f2, Continuation<?>, Object> f12791f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3464f2, ? super Continuation<?>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12791f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2465k2.this.new a(this.f12791f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12789d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2465k2 c2465k2 = C2465k2.this;
                Function2<InterfaceC3464f2, Continuation<?>, Object> function2 = this.f12791f;
                this.f12789d = 1;
                if (C3459e2.m14997b(c2465k2, function2, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C2465k2(@NotNull AbstractC2485o2 abstractC2485o2, @NotNull LegacyTextFieldState legacyTextFieldState, @NotNull C2625q0 c2625q0) {
        this.serviceAdapter = abstractC2485o2;
        this.legacyTextFieldState = legacyTextFieldState;
        this.textFieldSelectionManager = c2625q0;
    }

    /* renamed from: H1 */
    private void m9522H1(InterfaceC3348w interfaceC3348w) {
        this.layoutCoordinates.setValue(interfaceC3348w);
    }

    /* renamed from: I1 */
    public void m9523I1(@NotNull LegacyTextFieldState legacyTextFieldState) {
        this.legacyTextFieldState = legacyTextFieldState;
    }

    /* renamed from: J1 */
    public final void m9524J1(@NotNull AbstractC2485o2 serviceAdapter) {
        if (getIsAttached()) {
            this.serviceAdapter.mo9170a();
            this.serviceAdapter.m9574l(this);
        }
        this.serviceAdapter = serviceAdapter;
        if (getIsAttached()) {
            this.serviceAdapter.m9573j(this);
        }
    }

    /* renamed from: K1 */
    public void m9525K1(@NotNull C2625q0 c2625q0) {
        this.textFieldSelectionManager = c2625q0;
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2485o2.a
    /* renamed from: f1 */
    public InterfaceC84046b2 mo9526f1(@NotNull Function2<? super InterfaceC3464f2, ? super Continuation<?>, ? extends Object> block) {
        if (getIsAttached()) {
            return C84086k.m264625d(getCoroutineScope(), null, EnumC84111q0.f346806g, new a(block, null), 1, null);
        }
        return null;
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2485o2.a
    public InterfaceC3514p2 getSoftwareKeyboardController() {
        return (InterfaceC3514p2) C59263f.m185257a(this, C3448c1.m14936q());
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2485o2.a
    @NotNull
    public InterfaceC3450c3 getViewConfiguration() {
        return (InterfaceC3450c3) C59263f.m185257a(this, C3448c1.m14939t());
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2485o2.a
    @NotNull
    /* renamed from: l0, reason: from getter */
    public C2625q0 getTextFieldSelectionManager() {
        return this.textFieldSelectionManager;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        this.serviceAdapter.m9573j(this);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        this.serviceAdapter.m9574l(this);
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        m9522H1(coordinates);
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2485o2.a
    /* renamed from: r */
    public InterfaceC3348w mo9528r() {
        return (InterfaceC3348w) this.layoutCoordinates.getValue();
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2485o2.a
    @NotNull
    /* renamed from: y0, reason: from getter */
    public LegacyTextFieldState getLegacyTextFieldState() {
        return this.legacyTextFieldState;
    }
}
