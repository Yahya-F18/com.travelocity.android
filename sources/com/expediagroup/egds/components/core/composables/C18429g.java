package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.selection.C2320b;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2811s2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.C3684r0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tb3.EnumC72083a;

/* compiled from: EGDSActionListItem.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ak\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001ac\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aC\u0010\u0017\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001d\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a<\u0010\"\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a+\u0010%\u001a\u00020\t*\u00020\u00192\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u0004H\u0003¢\u0006\u0004\b%\u0010&\u001a\u000f\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b(\u0010)\u001a\u000f\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b*\u0010)\u001a\u0017\u0010,\u001a\u00020'2\u0006\u0010+\u001a\u00020\u0004H\u0001¢\u0006\u0004\b,\u0010-\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, m122960d2 = {"Ltb3/a;", "spacing", "Landroidx/compose/ui/Modifier;", "modifier", "", "selected", "bottomSeparator", "enabled", "Lkotlin/Function0;", "", "onClick", "La0/l;", "interactionSource", "content", "d", "(Ltb3/a;Landroidx/compose/ui/Modifier;Ljava/lang/Boolean;ZZLkotlin/jvm/functions/Function0;La0/l;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "l", "(Ltb3/a;Landroidx/compose/runtime/a;I)F", "relaxedSpacing", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/Boolean;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "source", "m", "(Landroidx/compose/ui/Modifier;ZLa0/l;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/g;", "borderRef", "containerRef", "b", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)V", "contentRef", "selectedRef", SpacingElement.JSON_PROPERTY_PADDING, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "isSelected", "e", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;ZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "k", "(Landroidx/compose/runtime/a;I)J", "j", "pressed", "i", "(ZLandroidx/compose/runtime/a;I)J", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.g */
/* loaded from: classes7.dex */
public final class C18429g {

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.g$a */
    public static final class a extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f56779d;

        /* renamed from: e */
        public final /* synthetic */ float f56780e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3662g c3662g, float f14) {
            super(1);
            this.f56779d = c3662g;
            this.f56780e = f14;
        }

        /* renamed from: a */
        public final void m45927a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            C3660f.m15635e(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f56779d.getStart(), this.f56780e, 0.0f, 4, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15787c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m45927a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.g$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f56781d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f56782e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f56783f;

        /* renamed from: g */
        public final /* synthetic */ float f56784g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f56785h;

        /* renamed from: i */
        public final /* synthetic */ int f56786i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f56781d = constraintLayoutScope;
            this.f56782e = c3662g;
            this.f56783f = c3662g2;
            this.f56784g = f14;
            this.f56785h = function2;
            this.f56786i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18429g.m45914a(this.f56781d, this.f56782e, this.f56783f, this.f56784g, this.f56785h, interfaceC3048a, C53512x1.m167679a(this.f56786i | 1));
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.g$c */
    public static final class c extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f56787d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3662g c3662g) {
            super(1);
            this.f56787d = c3662g;
        }

        /* renamed from: a */
        public final void m45928a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f56787d.getBottom(), 0.0f, 0.0f, 6, null);
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m45928a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.g$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f56788d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f56789e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f56790f;

        /* renamed from: g */
        public final /* synthetic */ int f56791g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, int i14) {
            super(2);
            this.f56788d = constraintLayoutScope;
            this.f56789e = c3662g;
            this.f56790f = c3662g2;
            this.f56791g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18429g.m45915b(this.f56788d, this.f56789e, this.f56790f, interfaceC3048a, C53512x1.m167679a(this.f56791g | 1));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.g$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f56792d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C3673l0 c3673l0) {
            super(1);
            this.f56792d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f56792d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.g$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f56793d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f56794e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f56795f;

        /* renamed from: g */
        public final /* synthetic */ EnumC72083a f56796g;

        /* renamed from: h */
        public final /* synthetic */ int f56797h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56798i;

        /* renamed from: j */
        public final /* synthetic */ Function2 f56799j;

        /* renamed from: k */
        public final /* synthetic */ Boolean f56800k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, EnumC72083a enumC72083a, int i15, boolean z14, Function2 function2, Boolean bool) {
            super(2);
            this.f56794e = constraintLayoutScope;
            this.f56795f = function0;
            this.f56796g = enumC72083a;
            this.f56797h = i15;
            this.f56798i = z14;
            this.f56799j = function2;
            this.f56800k = bool;
            this.f56793d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f56794e.getHelpersHashCode();
            this.f56794e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f56794e;
            interfaceC3048a.mo12271u(1510927643);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            float fM45925l = C18429g.m45925l(this.f56796g, interfaceC3048a, this.f56797h & 14);
            Modifier modifierM7349l = C1998d1.m7349l(constraintLayoutScope.m15580o(Modifier.INSTANCE, c3662gM15583a, h.f56802d), fM45925l, C18518c.f60317a.m48335d(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope2 = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope2, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7349l, false, new k(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new l(constraintLayoutScope2, 0, pairM15574j.m122968b(), fM45925l, this.f56799j, this.f56797h, this.f56800k)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12271u(-1336707246);
            if (this.f56798i) {
                C18429g.m45915b(constraintLayoutScope, c3662gM15584b, c3662gM15583a, interfaceC3048a, ConstraintLayoutScope.f20191i | 8);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f56794e.getHelpersHashCode() != helpersHashCode) {
                this.f56795f.invoke();
            }
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.g$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f56801d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14) {
            super(1);
            this.f56801d = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f56801d) {
                return;
            }
            C77035t.m241647l(semantics);
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.g$h */
    public static final class h extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final h f56802d = new h();

        public h() {
            super(1);
        }

        /* renamed from: a */
        public final void m45929a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m45929a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.g$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC72083a f56803d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56804e;

        /* renamed from: f */
        public final /* synthetic */ Boolean f56805f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56806g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56807h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f56808i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f56809j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f56810k;

        /* renamed from: l */
        public final /* synthetic */ int f56811l;

        /* renamed from: m */
        public final /* synthetic */ int f56812m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(EnumC72083a enumC72083a, Modifier modifier, Boolean bool, boolean z14, boolean z15, Function0<Unit> function0, InterfaceC0016l interfaceC0016l, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f56803d = enumC72083a;
            this.f56804e = modifier;
            this.f56805f = bool;
            this.f56806g = z14;
            this.f56807h = z15;
            this.f56808i = function0;
            this.f56809j = interfaceC0016l;
            this.f56810k = function2;
            this.f56811l = i14;
            this.f56812m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18429g.m45917d(this.f56803d, this.f56804e, this.f56805f, this.f56806g, this.f56807h, this.f56808i, this.f56809j, this.f56810k, interfaceC3048a, C53512x1.m167679a(this.f56811l | 1), this.f56812m);
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.g$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56813d;

        /* renamed from: e */
        public final /* synthetic */ Boolean f56814e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56815f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56816g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56817h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f56818i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f56819j;

        /* renamed from: k */
        public final /* synthetic */ int f56820k;

        /* renamed from: l */
        public final /* synthetic */ int f56821l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Modifier modifier, Boolean bool, boolean z14, boolean z15, boolean z16, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f56813d = modifier;
            this.f56814e = bool;
            this.f56815f = z14;
            this.f56816g = z15;
            this.f56817h = z16;
            this.f56818i = function0;
            this.f56819j = function2;
            this.f56820k = i14;
            this.f56821l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18429g.m45916c(this.f56813d, this.f56814e, this.f56815f, this.f56816g, this.f56817h, this.f56818i, this.f56819j, interfaceC3048a, C53512x1.m167679a(this.f56820k | 1), this.f56821l);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.g$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f56822d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C3673l0 c3673l0) {
            super(1);
            this.f56822d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f56822d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.g$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f56823d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f56824e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f56825f;

        /* renamed from: g */
        public final /* synthetic */ float f56826g;

        /* renamed from: h */
        public final /* synthetic */ Function2 f56827h;

        /* renamed from: i */
        public final /* synthetic */ int f56828i;

        /* renamed from: j */
        public final /* synthetic */ Boolean f56829j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, float f14, Function2 function2, int i15, Boolean bool) {
            super(2);
            this.f56824e = constraintLayoutScope;
            this.f56825f = function0;
            this.f56826g = f14;
            this.f56827h = function2;
            this.f56828i = i15;
            this.f56829j = bool;
            this.f56823d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f56824e.getHelpersHashCode();
            this.f56824e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f56824e;
            interfaceC3048a.mo12271u(-630620377);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            float f14 = this.f56826g;
            Function2 function2 = this.f56827h;
            int i15 = ConstraintLayoutScope.f20191i;
            C18429g.m45914a(constraintLayoutScope, c3662gM15583a, c3662gM15584b, f14, function2, interfaceC3048a, ((this.f56828i >> 9) & 57344) | i15 | 8);
            interfaceC3048a.mo12271u(949496947);
            Boolean bool = this.f56829j;
            if (bool != null) {
                bool.getClass();
                C18429g.m45918e(constraintLayoutScope, c3662gM15584b, c3662gM15583a, this.f56829j.booleanValue(), interfaceC3048a, i15 | 8 | ((this.f56828i << 3) & 7168));
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f56824e.getHelpersHashCode() != helpersHashCode) {
                this.f56825f.invoke();
            }
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.g$m */
    public static final class m extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f56830d;

        /* renamed from: e */
        public final /* synthetic */ float f56831e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56832f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C3662g c3662g, float f14, boolean z14) {
            super(1);
            this.f56830d = c3662g;
            this.f56831e = f14;
            this.f56832f = z14;
        }

        /* renamed from: a */
        public final void m45930a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f56830d.getEnd(), this.f56831e, 0.0f, 4, null);
            C3660f.m15635e(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
            constrainAs.m15654u(this.f56832f ? C3684r0.INSTANCE.m15776c() : C3684r0.INSTANCE.m15775b());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m45930a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.g$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f56833d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f56834e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f56835f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56836g;

        /* renamed from: h */
        public final /* synthetic */ int f56837h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, boolean z14, int i14) {
            super(2);
            this.f56833d = constraintLayoutScope;
            this.f56834e = c3662g;
            this.f56835f = c3662g2;
            this.f56836g = z14;
            this.f56837h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18429g.m45918e(this.f56833d, this.f56834e, this.f56835f, this.f56836g, interfaceC3048a, C53512x1.m167679a(this.f56837h | 1));
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.g$o */
    public /* synthetic */ class o {

        /* renamed from: a */
        public static final /* synthetic */ int[] f56838a;

        static {
            int[] iArr = new int[EnumC72083a.values().length];
            try {
                iArr[EnumC72083a.f288976e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC72083a.f288977f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC72083a.f288975d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f56838a = iArr;
        }
    }

    /* compiled from: EGDSActionListItem.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.g$p */
    public static final class p extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f56839d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f56840e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56841f;

        /* renamed from: g */
        public final /* synthetic */ Boolean f56842g;

        /* compiled from: EGDSActionListItem.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.g$p$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public static final a f56843d = new a();

            public a() {
                super(0);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Function0<Unit> function0, InterfaceC0016l interfaceC0016l, boolean z14, Boolean bool) {
            super(3);
            this.f56839d = function0;
            this.f56840e = interfaceC0016l;
            this.f56841f = z14;
            this.f56842g = bool;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m45931a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM8688c;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1031441623);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1031441623, i14, -1, "com.expediagroup.egds.components.core.composables.listItemModifier.<anonymous> (EGDSActionListItem.kt:190)");
            }
            Modifier modifierThen = composed.then(this.f56839d != null ? C2258n.m8469b(Modifier.INSTANCE, this.f56840e, C2811s2.m11179f(false, 0.0f, 0L, 7, null), this.f56841f, null, C77024i.m241438h(C77024i.INSTANCE.m241445a()), this.f56839d, 8, null) : Modifier.INSTANCE);
            Boolean bool = this.f56842g;
            if (bool != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean zBooleanValue = bool.booleanValue();
                boolean z14 = this.f56841f;
                Function0 function0 = this.f56839d;
                if (function0 == null) {
                    function0 = a.f56843d;
                }
                modifierM8688c = C2320b.m8688c(companion, zBooleanValue, z14, null, function0, 4, null);
            } else {
                modifierM8688c = Modifier.INSTANCE;
            }
            Modifier modifierThen2 = modifierThen.then(modifierM8688c);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m45931a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final void m45914a(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(258198658);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g2) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(258198658, i15, -1, "com.expediagroup.egds.components.core.composables.ActionListContent (EGDSActionListItem.kt:239)");
            }
            Modifier modifierM7565I = C2043r1.m7565I(Modifier.INSTANCE, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(53941234);
            boolean z14 = ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c3662g2, f14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM7565I, c3662g, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15580o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 12) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(constraintLayoutScope, c3662g, c3662g2, f14, function2, i14));
        }
    }

    /* renamed from: b */
    public static final void m45915b(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1479918759);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g2) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1479918759, i15, -1, "com.expediagroup.egds.components.core.composables.BottomSeparator (EGDSActionListItem.kt:219)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "actionListItemBorder");
            interfaceC3048aMo12172C.mo12271u(-633812012);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c3662g2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(C2043r1.m7574i(C1882e.m6778d(constraintLayoutScope.m15580o(modifierM15206a, c3662g, (Function1) objMo12199O), m45924k(interfaceC3048aMo12172C, 0), null, 2, null), C18518c.f60317a.m48351f(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(constraintLayoutScope, c3662g, c3662g2, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0119  */
    @kotlin.Deprecated
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45916c(androidx.compose.p019ui.Modifier r19, java.lang.Boolean r20, boolean r21, boolean r22, boolean r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18429g.m45916c(androidx.compose.ui.Modifier, java.lang.Boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45917d(@org.jetbrains.annotations.NotNull tb3.EnumC72083a r22, androidx.compose.p019ui.Modifier r23, java.lang.Boolean r24, boolean r25, boolean r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, p002a0.InterfaceC0016l r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18429g.m45917d(tb3.a, androidx.compose.ui.Modifier, java.lang.Boolean, boolean, boolean, kotlin.jvm.functions.Function0, a0.l, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m45918e(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-592038149);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g2) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-592038149, i15, -1, "com.expediagroup.egds.components.core.composables.SelectedIcon (EGDSActionListItem.kt:259)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48319b = c18518c.m48319b(interfaceC3048aMo12172C, i16);
            AbstractC31158c abstractC31158cM48565m = C18522g.f60324a.m48565m(interfaceC3048aMo12172C, C18522g.f60325b);
            long jM45923j = m45923j(interfaceC3048aMo12172C, 0);
            Modifier modifierM7587v = C2043r1.m7587v(Modifier.INSTANCE, c18518c.m48311a(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(1605192147);
            boolean zMo12277w = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12277w(fM48319b) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new m(c3662g2, fM48319b, z14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2801r1.m11139a(abstractC31158cM48565m, null, C3519q2.m15206a(constraintLayoutScope.m15580o(modifierM7587v, c3662g, (Function1) objMo12199O), "actionListItemSelectedIcon"), jM45923j, interfaceC3048aMo12172C, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(constraintLayoutScope, c3662g, c3662g2, z14, i14));
        }
    }

    /* renamed from: i */
    public static final long m45922i(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        long jM13137g;
        interfaceC3048a.mo12271u(258200907);
        if (C3049b.m12463J()) {
            C3049b.m12472S(258200907, i14, -1, "com.expediagroup.egds.components.core.composables.actionListItemBackgroundColor (EGDSActionListItem.kt:290)");
        }
        if (z14) {
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondaryContainer()) : null;
            jM13137g = colorM13116j == null ? C18516a.f60310a.m47862r(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        } else {
            jM13137g = Color.INSTANCE.m13137g();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13137g;
    }

    /* renamed from: j */
    public static final long m45923j(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1874146499);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1874146499, i14, -1, "com.expediagroup.egds.components.core.composables.actionListItemSelectedIconColor (EGDSActionListItem.kt:284)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47888s = colorM13116j == null ? C18516a.f60310a.m47888s(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47888s;
    }

    /* renamed from: k */
    public static final long m45924k(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1799312118);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1799312118, i14, -1, "com.expediagroup.egds.components.core.composables.actionListItemSeparatorColor (EGDSActionListItem.kt:279)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineVariant()) : null;
        long jM47914t = colorM13116j == null ? C18516a.f60310a.m47914t(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47914t;
    }

    /* renamed from: l */
    public static final float m45925l(@NotNull EnumC72083a spacing, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48343e;
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        interfaceC3048a.mo12271u(553019922);
        if (C3049b.m12463J()) {
            C3049b.m12472S(553019922, i14, -1, "com.expediagroup.egds.components.core.composables.getActionListItemInnerContentPadding (EGDSActionListItem.kt:120)");
        }
        int i15 = o.f56838a[spacing.ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(2146033093);
            fM48343e = C18518c.f60317a.m48343e(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(2146036388);
            fM48343e = C18518c.f60317a.m48327c(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 3) {
                interfaceC3048a.mo12271u(2145845367);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(2146039225);
            interfaceC3048a.mo12262r();
            fM48343e = C42759h.m134762p(0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48343e;
    }

    /* renamed from: m */
    public static final Modifier m45926m(Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, Boolean bool, Function0<Unit> function0) {
        return C3093f.m12880c(modifier, null, new p(function0, interfaceC0016l, z14, bool), 1, null);
    }
}
