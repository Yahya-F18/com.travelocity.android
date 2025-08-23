package p275h1;

import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p165d1.C21064j;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p396l2.EnumC42771t;

/* compiled from: Painter.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H$¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0017\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010#R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010+R%\u0010/\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050,¢\u0006\u0002\b-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010.R\u001a\u00102\u001a\u00020\u00158&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b0\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00063"}, m122960d2 = {"Lh1/c;", "", "<init>", "()V", "Lf1/f;", "", "m", "(Lf1/f;)V", "", "alpha", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/j0;)Z", "Ll2/t;", "layoutDirection", "d", "(Ll2/t;)Z", "Ld1/m;", "size", "j", "(Lf1/f;JFLandroidx/compose/ui/graphics/j0;)V", "Landroidx/compose/ui/graphics/j1;", "l", "()Landroidx/compose/ui/graphics/j1;", "h", "(Landroidx/compose/ui/graphics/j0;)V", "g", "(F)V", "rtl", "i", "(Ll2/t;)V", "Landroidx/compose/ui/graphics/j1;", "layerPaint", "e", "Z", "useLayer", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/graphics/j0;", "F", "Ll2/t;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "drawLambda", "k", "()J", "intrinsicSize", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h1.c */
/* loaded from: classes.dex */
public abstract class AbstractC31158c {

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC3187j1 layerPaint;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean useLayer;

    /* renamed from: f, reason: from kotlin metadata */
    public C3186j0 colorFilter;

    /* renamed from: g, reason: from kotlin metadata */
    public float alpha = 1.0f;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layoutDirection = EnumC42771t.Ltr;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC26244f, Unit> drawLambda = new a();

    /* compiled from: Painter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: h1.c$a */
    public static final class a extends Lambda implements Function1<InterfaceC26244f, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            AbstractC31158c.this.mo13534m(interfaceC26244f);
        }
    }

    /* renamed from: a */
    public boolean mo13531a(float alpha) {
        return false;
    }

    /* renamed from: c */
    public boolean mo13532c(C3186j0 colorFilter) {
        return false;
    }

    /* renamed from: d */
    public boolean mo92906d(@NotNull EnumC42771t layoutDirection) {
        return false;
    }

    /* renamed from: g */
    public final void m92907g(float alpha) {
        if (this.alpha == alpha) {
            return;
        }
        if (!mo13531a(alpha)) {
            if (alpha == 1.0f) {
                InterfaceC3187j1 interfaceC3187j1 = this.layerPaint;
                if (interfaceC3187j1 != null) {
                    interfaceC3187j1.mo13399c(alpha);
                }
                this.useLayer = false;
            } else {
                m92911l().mo13399c(alpha);
                this.useLayer = true;
            }
        }
        this.alpha = alpha;
    }

    /* renamed from: h */
    public final void m92908h(C3186j0 colorFilter) {
        if (Intrinsics.m123810e(this.colorFilter, colorFilter)) {
            return;
        }
        if (!mo13532c(colorFilter)) {
            if (colorFilter == null) {
                InterfaceC3187j1 interfaceC3187j1 = this.layerPaint;
                if (interfaceC3187j1 != null) {
                    interfaceC3187j1.mo13395F(null);
                }
                this.useLayer = false;
            } else {
                m92911l().mo13395F(colorFilter);
                this.useLayer = true;
            }
        }
        this.colorFilter = colorFilter;
    }

    /* renamed from: i */
    public final void m92909i(EnumC42771t rtl) {
        if (this.layoutDirection != rtl) {
            mo92906d(rtl);
            this.layoutDirection = rtl;
        }
    }

    /* renamed from: j */
    public final void m92910j(@NotNull InterfaceC26244f interfaceC26244f, long j14, float f14, C3186j0 c3186j0) {
        m92907g(f14);
        m92908h(c3186j0);
        m92909i(interfaceC26244f.getLayoutDirection());
        float fM61968i = C21067m.m61968i(interfaceC26244f.mo77893d()) - C21067m.m61968i(j14);
        float fM61966g = C21067m.m61966g(interfaceC26244f.mo77893d()) - C21067m.m61966g(j14);
        interfaceC26244f.getDrawContext().getTransform().mo77873g(0.0f, 0.0f, fM61968i, fM61966g);
        if (f14 > 0.0f) {
            try {
                if (C21067m.m61968i(j14) > 0.0f && C21067m.m61966g(j14) > 0.0f) {
                    if (this.useLayer) {
                        C21063i c21063iM61944b = C21064j.m61944b(C21061g.INSTANCE.m61908c(), C21068n.m61976a(C21067m.m61968i(j14), C21067m.m61966g(j14)));
                        InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26244f.getDrawContext().mo77857b();
                        try {
                            interfaceC3162d0Mo77857b.mo13202h(c21063iM61944b, m92911l());
                            mo13534m(interfaceC26244f);
                            interfaceC3162d0Mo77857b.mo13207n();
                        } catch (Throwable th4) {
                            interfaceC3162d0Mo77857b.mo13207n();
                            throw th4;
                        }
                    } else {
                        mo13534m(interfaceC26244f);
                    }
                }
            } catch (Throwable th5) {
                interfaceC26244f.getDrawContext().getTransform().mo77873g(-0.0f, -0.0f, -fM61968i, -fM61966g);
                throw th5;
            }
        }
        interfaceC26244f.getDrawContext().getTransform().mo77873g(-0.0f, -0.0f, -fM61968i, -fM61966g);
    }

    /* renamed from: k */
    public abstract long mo13533k();

    /* renamed from: l */
    public final InterfaceC3187j1 m92911l() {
        InterfaceC3187j1 interfaceC3187j1 = this.layerPaint;
        if (interfaceC3187j1 != null) {
            return interfaceC3187j1;
        }
        InterfaceC3187j1 interfaceC3187j1M13418a = C3189k.m13418a();
        this.layerPaint = interfaceC3187j1M13418a;
        return interfaceC3187j1M13418a;
    }

    /* renamed from: m */
    public abstract void mo13534m(@NotNull InterfaceC26244f interfaceC26244f);
}
