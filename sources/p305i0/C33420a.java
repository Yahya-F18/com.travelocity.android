package p305i0;

import android.view.ViewGroup;
import androidx.compose.material.ripple.RippleContainer;
import androidx.compose.material.ripple.RippleHostView;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.C53513x2;
import kotlin.Deprecated;
import kotlin.InterfaceC53425d2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0018n;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import xv3.InterfaceC84103o0;

/* compiled from: Ripple.android.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B;\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0011*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010\u0013J\u000f\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\u0013J\u000f\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010'R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010-R/\u00107\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010;\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u00102\u001a\u0004\b1\u00108\"\u0004\b9\u0010:R\u001c\u0010>\u001a\u00020<8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b3\u0010=R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00110B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010C\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006E"}, m122960d2 = {"Li0/a;", "Li0/m;", "Ln0/d2;", "Li0/j;", "", "bounded", "Ll2/h;", "radius", "Ln0/d3;", "Landroidx/compose/ui/graphics/Color;", "color", "Li0/g;", "rippleAlpha", "Landroid/view/ViewGroup;", "view", "<init>", "(ZFLn0/d3;Ln0/d3;Landroid/view/ViewGroup;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "k", "()V", "Landroidx/compose/material/ripple/RippleContainer;", "m", "()Landroidx/compose/material/ripple/RippleContainer;", "Lf1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V", "La0/n$b;", "interaction", "Lxv3/o0;", "scope", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La0/n$b;Lxv3/o0;)V", "g", "(La0/n$b;)V", "b", PhoneLaunchActivity.TAG, "e", "o1", "Z", "F", "h", "Ln0/d3;", "i", "j", "Landroid/view/ViewGroup;", "Landroidx/compose/material/ripple/RippleContainer;", "rippleContainer", "Landroidx/compose/material/ripple/RippleHostView;", "<set-?>", "l", "Ln0/i1;", "n", "()Landroidx/compose/material/ripple/RippleHostView;", "p", "(Landroidx/compose/material/ripple/RippleHostView;)V", "rippleHostView", "()Z", "o", "(Z)V", "invalidateTick", "Ld1/m;", "J", "rippleSize", "", "I", "rippleRadius", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "onInvalidateRipple", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.a */
/* loaded from: classes.dex */
public final class C33420a extends AbstractC33432m implements InterfaceC53425d2, InterfaceC33429j {

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean bounded;

    /* renamed from: g, reason: from kotlin metadata */
    public final float radius;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Color> color;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<RippleAlpha> rippleAlpha;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup view;

    /* renamed from: k, reason: from kotlin metadata */
    public RippleContainer rippleContainer;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 rippleHostView;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 invalidateTick;

    /* renamed from: n, reason: from kotlin metadata */
    public long rippleSize;

    /* renamed from: o, reason: from kotlin metadata */
    public int rippleRadius;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onInvalidateRipple;

    /* compiled from: Ripple.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i0.a$a */
    public static final class a extends Lambda implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C33420a.this.m99039o(!r1.m99037l());
        }
    }

    public /* synthetic */ C33420a(boolean z14, float f14, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, f14, interfaceC53426d3, interfaceC53426d32, viewGroup);
    }

    /* renamed from: k */
    private final void m99032k() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            rippleContainer.m11155a(this);
        }
    }

    /* renamed from: m */
    private final RippleContainer m99033m() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            Intrinsics.m123812g(rippleContainer);
            return rippleContainer;
        }
        RippleContainer rippleContainerM99101c = C33437r.m99101c(this.view);
        this.rippleContainer = rippleContainerM99101c;
        Intrinsics.m123812g(rippleContainerM99101c);
        return rippleContainerM99101c;
    }

    /* renamed from: p */
    private final void m99034p(RippleHostView rippleHostView) {
        this.rippleHostView.setValue(rippleHostView);
    }

    @Override // androidx.compose.foundation.InterfaceC2256m0
    /* renamed from: a */
    public void mo8461a(@NotNull InterfaceC26241c interfaceC26241c) {
        this.rippleSize = interfaceC26241c.mo77893d();
        this.rippleRadius = Float.isNaN(this.radius) ? C38171b.m114355d(C33428i.m99065a(interfaceC26241c, this.bounded, interfaceC26241c.mo77893d())) : interfaceC26241c.mo6757S0(this.radius);
        long value = this.color.getValue().getValue();
        float pressedAlpha = this.rippleAlpha.getValue().getPressedAlpha();
        interfaceC26241c.mo77875z0();
        m99071d(interfaceC26241c, this.radius, value);
        InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26241c.getDrawContext().mo77857b();
        m99037l();
        RippleHostView rippleHostViewM99038n = m99038n();
        if (rippleHostViewM99038n != null) {
            rippleHostViewM99038n.m11162f(interfaceC26241c.mo77893d(), value, pressedAlpha);
            rippleHostViewM99038n.draw(C3157c.m13233d(interfaceC3162d0Mo77857b));
        }
    }

    @Override // p305i0.AbstractC33432m
    /* renamed from: c */
    public void mo99035c(@NotNull InterfaceC0018n.b interaction, @NotNull InterfaceC84103o0 scope) {
        RippleHostView rippleHostViewM11156b = m99033m().m11156b(this);
        rippleHostViewM11156b.m11158b(interaction, this.bounded, this.rippleSize, this.rippleRadius, this.color.getValue().getValue(), this.rippleAlpha.getValue().getPressedAlpha(), this.onInvalidateRipple);
        m99034p(rippleHostViewM11156b);
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: e */
    public void mo6436e() {
        m99032k();
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: f */
    public void mo6437f() {
        m99032k();
    }

    @Override // p305i0.AbstractC33432m
    /* renamed from: g */
    public void mo99036g(@NotNull InterfaceC0018n.b interaction) {
        RippleHostView rippleHostViewM99038n = m99038n();
        if (rippleHostViewM99038n != null) {
            rippleHostViewM99038n.m11161e();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final boolean m99037l() {
        return ((Boolean) this.invalidateTick.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final RippleHostView m99038n() {
        return (RippleHostView) this.rippleHostView.getValue();
    }

    /* renamed from: o */
    public final void m99039o(boolean z14) {
        this.invalidateTick.setValue(Boolean.valueOf(z14));
    }

    @Override // p305i0.InterfaceC33429j
    /* renamed from: o1 */
    public void mo99040o1() {
        m99034p(null);
    }

    public C33420a(boolean z14, float f14, InterfaceC53426d3<Color> interfaceC53426d3, InterfaceC53426d3<RippleAlpha> interfaceC53426d32, ViewGroup viewGroup) {
        super(z14, interfaceC53426d32);
        this.bounded = z14;
        this.radius = f14;
        this.color = interfaceC53426d3;
        this.rippleAlpha = interfaceC53426d32;
        this.view = viewGroup;
        this.rippleHostView = C53513x2.m167685f(null, null, 2, null);
        this.invalidateTick = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        this.rippleSize = C21067m.INSTANCE.m61975b();
        this.rippleRadius = -1;
        this.onInvalidateRipple = new a();
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: b */
    public void mo6433b() {
    }
}
