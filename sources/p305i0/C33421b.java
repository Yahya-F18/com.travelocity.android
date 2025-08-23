package p305i0;

import android.view.View;
import androidx.compose.material.ripple.RippleContainer;
import androidx.compose.material.ripple.RippleHostView;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0018n;
import p226f1.InterfaceC26244f;
import p501p1.C59263f;
import p501p1.C59292p;

/* compiled from: Ripple.android.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010-\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b)\u0010*\"\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, m122960d2 = {"Li0/b;", "Li0/o;", "Li0/j;", "La0/j;", "interactionSource", "", "bounded", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/n0;", "color", "Lkotlin/Function0;", "Li0/g;", "rippleAlpha", "<init>", "(La0/j;ZFLandroidx/compose/ui/graphics/n0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf1/f;", "", "N1", "(Lf1/f;)V", "La0/n$b;", "interaction", "Ld1/m;", "size", "", "targetRadius", "M1", "(La0/n$b;JF)V", "T1", "(La0/n$b;)V", "onDetach", "()V", "o1", "Landroidx/compose/material/ripple/RippleContainer;", "V1", "()Landroidx/compose/material/ripple/RippleContainer;", "o", "Landroidx/compose/material/ripple/RippleContainer;", "rippleContainer", "Landroidx/compose/material/ripple/RippleHostView;", "value", "p", "Landroidx/compose/material/ripple/RippleHostView;", "W1", "(Landroidx/compose/material/ripple/RippleHostView;)V", "rippleHostView", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.b */
/* loaded from: classes.dex */
public final class C33421b extends AbstractC33434o implements InterfaceC33429j {

    /* renamed from: o, reason: from kotlin metadata */
    public RippleContainer rippleContainer;

    /* renamed from: p, reason: from kotlin metadata */
    public RippleHostView rippleHostView;

    /* compiled from: Ripple.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i0.b$a */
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
            C59292p.m185386a(C33421b.this);
        }
    }

    public /* synthetic */ C33421b(InterfaceC0014j interfaceC0014j, boolean z14, float f14, InterfaceC3202n0 interfaceC3202n0, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0014j, z14, f14, interfaceC3202n0, function0);
    }

    @Override // p305i0.AbstractC33434o
    /* renamed from: M1 */
    public void mo99041M1(@NotNull InterfaceC0018n.b interaction, long size, float targetRadius) {
        RippleHostView rippleHostViewM11156b = m99044V1().m11156b(this);
        rippleHostViewM11156b.m11158b(interaction, getBounded(), size, C38171b.m114355d(targetRadius), m99087Q1(), m99086P1().invoke().getPressedAlpha(), new a());
        m99045W1(rippleHostViewM11156b);
    }

    @Override // p305i0.AbstractC33434o
    /* renamed from: N1 */
    public void mo99042N1(@NotNull InterfaceC26244f interfaceC26244f) {
        InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26244f.getDrawContext().mo77857b();
        RippleHostView rippleHostView = this.rippleHostView;
        if (rippleHostView != null) {
            rippleHostView.m11162f(getRippleSize(), m99087Q1(), m99086P1().invoke().getPressedAlpha());
            rippleHostView.draw(C3157c.m13233d(interfaceC3162d0Mo77857b));
        }
    }

    @Override // p305i0.AbstractC33434o
    /* renamed from: T1 */
    public void mo99043T1(@NotNull InterfaceC0018n.b interaction) {
        RippleHostView rippleHostView = this.rippleHostView;
        if (rippleHostView != null) {
            rippleHostView.m11161e();
        }
    }

    /* renamed from: V1 */
    public final RippleContainer m99044V1() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            Intrinsics.m123812g(rippleContainer);
            return rippleContainer;
        }
        RippleContainer rippleContainerM99101c = C33437r.m99101c(C33437r.m99103e((View) C59263f.m185257a(this, AndroidCompositionLocals_androidKt.m14824k())));
        this.rippleContainer = rippleContainerM99101c;
        Intrinsics.m123812g(rippleContainerM99101c);
        return rippleContainerM99101c;
    }

    /* renamed from: W1 */
    public final void m99045W1(RippleHostView rippleHostView) {
        this.rippleHostView = rippleHostView;
        C59292p.m185386a(this);
    }

    @Override // p305i0.InterfaceC33429j
    /* renamed from: o1 */
    public void mo99040o1() {
        m99045W1(null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            rippleContainer.m11155a(this);
        }
    }

    public C33421b(InterfaceC0014j interfaceC0014j, boolean z14, float f14, InterfaceC3202n0 interfaceC3202n0, Function0<RippleAlpha> function0) {
        super(interfaceC0014j, z14, f14, interfaceC3202n0, function0, null);
    }
}
