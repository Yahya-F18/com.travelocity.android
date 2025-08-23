package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;
import p305i0.C33433n;
import p305i0.RippleAlpha;
import p501p1.AbstractC59275j;
import p501p1.C59263f;
import p501p1.C59301t0;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59266g;
import p501p1.InterfaceC59299s0;

/* compiled from: Ripple.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m122960d2 = {"Landroidx/compose/material/r0;", "Lp1/j;", "Lp1/e;", "Lp1/s0;", "La0/j;", "interactionSource", "", "bounded", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/n0;", "color", "<init>", "(La0/j;ZFLandroidx/compose/ui/graphics/n0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "onAttach", "()V", "P0", "N1", "L1", "M1", "d", "La0/j;", "e", "Z", PhoneLaunchActivity.TAG, "F", "g", "Landroidx/compose/ui/graphics/n0;", "Lp1/g;", "h", "Lp1/g;", "rippleNode", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.r0 */
/* loaded from: classes.dex */
public final class C2800r0 extends AbstractC59275j implements InterfaceC59260e, InterfaceC59299s0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0014j interactionSource;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean bounded;

    /* renamed from: f, reason: from kotlin metadata */
    public final float radius;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3202n0 color;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC59266g rippleNode;

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.r0$a */
    public static final class a implements InterfaceC3202n0 {
        public a() {
        }

        @Override // androidx.compose.p019ui.graphics.InterfaceC3202n0
        /* renamed from: a */
        public final long mo10608a() {
            long jMo10608a = C2800r0.this.color.mo10608a();
            if (jMo10608a != 16) {
                return jMo10608a;
            }
            RippleConfiguration rippleConfiguration = (RippleConfiguration) C59263f.m185257a(C2800r0.this, C2811s2.m11177d());
            return (rippleConfiguration == null || rippleConfiguration.getColor() == 16) ? C2802r2.f15357a.m11144b(((Color) C59263f.m185257a(C2800r0.this, C2746h0.m10846a())).getValue(), ((Colors) C59263f.m185257a(C2800r0.this, C2838y.m11333c())).m11289o()) : rippleConfiguration.getColor();
        }
    }

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Li0/g;", "g", "()Li0/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.r0$b */
    public static final class b extends Lambda implements Function0<RippleAlpha> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final RippleAlpha invoke() {
            RippleAlpha rippleAlpha;
            RippleConfiguration rippleConfiguration = (RippleConfiguration) C59263f.m185257a(C2800r0.this, C2811s2.m11177d());
            return (rippleConfiguration == null || (rippleAlpha = rippleConfiguration.getRippleAlpha()) == null) ? C2802r2.f15357a.m11143a(((Color) C59263f.m185257a(C2800r0.this, C2746h0.m10846a())).getValue(), ((Colors) C59263f.m185257a(C2800r0.this, C2838y.m11333c())).m11289o()) : rippleAlpha;
        }
    }

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.r0$c */
    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (((RippleConfiguration) C59263f.m185257a(C2800r0.this, C2811s2.m11177d())) == null) {
                C2800r0.this.m11136M1();
            } else if (C2800r0.this.rippleNode == null) {
                C2800r0.this.m11135L1();
            }
        }
    }

    public /* synthetic */ C2800r0(InterfaceC0014j interfaceC0014j, boolean z14, float f14, InterfaceC3202n0 interfaceC3202n0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0014j, z14, f14, interfaceC3202n0);
    }

    /* renamed from: L1 */
    public final void m11135L1() {
        this.rippleNode = delegate(C33433n.m99076c(this.interactionSource, this.bounded, this.radius, new a(), new b()));
    }

    /* renamed from: M1 */
    public final void m11136M1() {
        InterfaceC59266g interfaceC59266g = this.rippleNode;
        if (interfaceC59266g != null) {
            undelegate(interfaceC59266g);
        }
    }

    /* renamed from: N1 */
    public final void m11137N1() {
        C59301t0.m185447a(this, new c());
    }

    @Override // p501p1.InterfaceC59299s0
    /* renamed from: P0 */
    public void mo6781P0() {
        m11137N1();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        m11137N1();
    }

    public C2800r0(InterfaceC0014j interfaceC0014j, boolean z14, float f14, InterfaceC3202n0 interfaceC3202n0) {
        this.interactionSource = interfaceC0014j;
        this.bounded = z14;
        this.radius = f14;
        this.color = interfaceC3202n0;
    }
}
