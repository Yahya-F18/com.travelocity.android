package androidx.compose.p019ui.graphics.vector;

import androidx.compose.p019ui.graphics.C3186j0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.C53473n2;
import kotlin.C53513x2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p275h1.AbstractC31158c;
import p396l2.EnumC42771t;

/* compiled from: VectorPainter.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R1\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010!\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R+\u0010.\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R(\u0010<\u001a\u0004\u0018\u00010\u000f2\b\u00107\u001a\u0004\u0018\u00010\u000f8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010?\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00138@@@X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b=\u0010\u0018\"\u0004\b>\u0010\u001aR$\u0010E\u001a\u00020@2\u0006\u00107\u001a\u00020@8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010F\u001a\u00020\u00138VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006G"}, m122960d2 = {"Landroidx/compose/ui/graphics/vector/VectorPainter;", "Lh1/c;", "Landroidx/compose/ui/graphics/vector/a;", "root", "<init>", "(Landroidx/compose/ui/graphics/vector/a;)V", "Lf1/f;", "", "m", "(Lf1/f;)V", "", "alpha", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/j0;)Z", "Ld1/m;", "<set-?>", "j", "Ln0/i1;", "s", "()J", "x", "(J)V", "size", "k", "q", "()Z", "t", "(Z)V", "autoMirror", "Landroidx/compose/ui/graphics/vector/VectorComponent;", "vector", "Landroidx/compose/ui/graphics/vector/VectorComponent;", "getVector$ui_release", "()Landroidx/compose/ui/graphics/vector/VectorComponent;", "", "l", "Ln0/f1;", "r", "()I", Defaults.ABLY_VERSION_PARAM, "(I)V", "invalidateCount", "F", "currentAlpha", "n", "Landroidx/compose/ui/graphics/j0;", "currentColorFilter", "o", "I", "drawCount", "value", "getIntrinsicColorFilter$ui_release", "()Landroidx/compose/ui/graphics/j0;", "u", "(Landroidx/compose/ui/graphics/j0;)V", "intrinsicColorFilter", "getViewportSize-NH-jbRc$ui_release", "y", "viewportSize", "", "getName$ui_release", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "name", "intrinsicSize", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class VectorPainter extends AbstractC31158c {

    /* renamed from: p */
    public static final int f18266p = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 size;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 autoMirror;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 invalidateCount;

    /* renamed from: m, reason: from kotlin metadata */
    public float currentAlpha;

    /* renamed from: n, reason: from kotlin metadata */
    public C3186j0 currentColorFilter;

    /* renamed from: o, reason: from kotlin metadata */
    public int drawCount;

    @NotNull
    private final VectorComponent vector;

    /* compiled from: VectorPainter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.vector.VectorPainter$a */
    public static final class C3233a extends Lambda implements Function0<Unit> {
        public C3233a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (VectorPainter.this.drawCount == VectorPainter.this.m13635r()) {
                VectorPainter vectorPainter = VectorPainter.this;
                vectorPainter.m13639v(vectorPainter.m13635r() + 1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VectorPainter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: a */
    public boolean mo13531a(float alpha) {
        this.currentAlpha = alpha;
        return true;
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: c */
    public boolean mo13532c(C3186j0 colorFilter) {
        this.currentColorFilter = colorFilter;
        return true;
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: k */
    public long getIntrinsicSize() {
        return m13636s();
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: m */
    public void mo13534m(@NotNull InterfaceC26244f interfaceC26244f) {
        VectorComponent vectorComponent = this.vector;
        C3186j0 c3186j0M13623k = this.currentColorFilter;
        if (c3186j0M13623k == null) {
            c3186j0M13623k = vectorComponent.m13623k();
        }
        if (m13634q() && interfaceC26244f.getLayoutDirection() == EnumC42771t.Rtl) {
            long jMo77895v0 = interfaceC26244f.mo77895v0();
            InterfaceC26242d drawContext = interfaceC26244f.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77871e(-1.0f, 1.0f, jMo77895v0);
                vectorComponent.m13621i(interfaceC26244f, this.currentAlpha, c3186j0M13623k);
            } finally {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
            }
        } else {
            vectorComponent.m13621i(interfaceC26244f, this.currentAlpha, c3186j0M13623k);
        }
        this.drawCount = m13635r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public final boolean m13634q() {
        return ((Boolean) this.autoMirror.getValue()).booleanValue();
    }

    /* renamed from: r */
    public final int m13635r() {
        return this.invalidateCount.getIntValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public final long m13636s() {
        return ((C21067m) this.size.getValue()).getPackedValue();
    }

    /* renamed from: t */
    public final void m13637t(boolean z14) {
        this.autoMirror.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public final void m13638u(C3186j0 c3186j0) {
        this.vector.m13626n(c3186j0);
    }

    /* renamed from: v */
    public final void m13639v(int i14) {
        this.invalidateCount.setIntValue(i14);
    }

    /* renamed from: w */
    public final void m13640w(@NotNull String str) {
        this.vector.m13628p(str);
    }

    /* renamed from: x */
    public final void m13641x(long j14) {
        this.size.setValue(C21067m.m61962c(j14));
    }

    /* renamed from: y */
    public final void m13642y(long j14) {
        this.vector.m13629q(j14);
    }

    public VectorPainter(@NotNull C3234a c3234a) {
        this.size = C53513x2.m167685f(C21067m.m61962c(C21067m.INSTANCE.m61975b()), null, 2, null);
        this.autoMirror = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        VectorComponent vectorComponent = new VectorComponent(c3234a);
        vectorComponent.m13627o(new C3233a());
        this.vector = vectorComponent;
        this.invalidateCount = C53473n2.m167575a(0);
        this.currentAlpha = 1.0f;
        this.drawCount = -1;
    }

    public /* synthetic */ VectorPainter(C3234a c3234a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C3234a() : c3234a);
    }
}
