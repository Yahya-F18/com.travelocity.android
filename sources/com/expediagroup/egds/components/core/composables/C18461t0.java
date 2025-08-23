package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.selection.C2322d;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3161d;
import androidx.compose.p019ui.graphics.C3177h;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cb3.C7835a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18523h;
import com.expediagroup.egds.tokens.C18525j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import id3.EnumC34096a;
import jb3.C36373b;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21056b;
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;
import p167d3.C21210b;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71327f;
import p659v1.C77024i;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSSwitch.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a_\u0010\r\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\u0010\u001a?\u0010\u0014\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001d\u0010\u001c\u001a)\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b!\u0010\"\u001a%\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b%\u0010&\u001a%\u0010(\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b(\u0010&\u001a>\u0010-\u001a\u00020\u0004*\u00020)2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020$2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001ad\u00105\u001a\u00020\u0004*\u00020)2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u00100\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u001a2\b\u00102\u001a\u0004\u0018\u00010 2\u0006\u00104\u001a\u000203H\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00106\u001a9\u0010:\u001a\u0002092\u0006\u00107\u001a\u0002032\u0006\u00108\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u00102\u001a\u0004\u0018\u00010 2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b:\u0010;\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006<²\u0006\f\u0010'\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, m122960d2 = {"", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function1;", "", "", "onCheckChanged", "Landroidx/compose/ui/Modifier;", "modifier", "checked", "description", "enabled", "Lid3/a;", "theme", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLjava/lang/String;ZLid3/a;Landroidx/compose/runtime/a;II)V", "d", "(Ljava/lang/String;Lid3/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La0/l;", "interactionSource", "q", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;ZLa0/l;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "Lcom/expediagroup/egds/components/core/composables/u0;", "state", "e", "(Lcom/expediagroup/egds/components/core/composables/u0;Lid3/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "s", "(ZLid3/a;Landroidx/compose/runtime/a;I)J", "t", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "r", "(ZLandroid/content/Context;Lid3/a;Landroidx/compose/runtime/a;I)Landroid/graphics/drawable/Drawable;", "Ln0/d3;", "", "o", "(ZLid3/a;Landroidx/compose/runtime/a;I)Ln0/d3;", "pressed", "p", "Lf1/f;", "trackRadius", "switchContainerBackground", "switchContainerBorderColor", "m", "(Lf1/f;Landroid/content/Context;FLid3/a;JJ)V", "animatePosition", "rippleValue", "rippleColor", "handleIcon", "", "handleColor", "l", "(Lf1/f;Lcom/expediagroup/egds/components/core/composables/u0;Landroid/content/Context;Ln0/d3;Ln0/d3;Lid3/a;JLandroid/graphics/drawable/Drawable;I)V", "handleSize", "handleRadius", "Landroid/graphics/Bitmap;", "n", "(IFLandroid/content/Context;Landroid/graphics/drawable/Drawable;I)Landroid/graphics/Bitmap;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.t0 */
/* loaded from: classes7.dex */
public final class C18461t0 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f58227d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f58227d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f58227d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58228d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f58229e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f58230f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58231g;

        /* renamed from: h */
        public final /* synthetic */ boolean f58232h;

        /* renamed from: i */
        public final /* synthetic */ EnumC34096a f58233i;

        /* renamed from: j */
        public final /* synthetic */ int f58234j;

        /* renamed from: k */
        public final /* synthetic */ String f58235k;

        /* renamed from: l */
        public final /* synthetic */ String f58236l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53426d3 f58237m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, boolean z14, boolean z15, EnumC34096a enumC34096a, int i15, String str, String str2, InterfaceC53426d3 interfaceC53426d3) {
            super(2);
            this.f58229e = constraintLayoutScope;
            this.f58230f = function0;
            this.f58231g = z14;
            this.f58232h = z15;
            this.f58233i = enumC34096a;
            this.f58234j = i15;
            this.f58235k = str;
            this.f58236l = str2;
            this.f58237m = interfaceC53426d3;
            this.f58228d = i14;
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
            int helpersHashCode = this.f58229e.getHelpersHashCode();
            this.f58229e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f58229e;
            interfaceC3048a.mo12271u(39962421);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48143E4 = c18518c.m48143E4(interfaceC3048a, i15);
            EGDSSwitchState eGDSSwitchState = new EGDSSwitchState(this.f58231g, C18461t0.m46411b(this.f58237m), this.f58232h);
            EnumC34096a enumC34096a = this.f58233i;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-275795670);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18461t0.m46414e(eGDSSwitchState, enumC34096a, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), interfaceC3048a, (this.f58234j >> 15) & 112);
            String str = this.f58235k;
            EnumC34096a enumC34096a2 = this.f58233i;
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion, "switchLabel"), 0.0f, c18518c.m48374h6(interfaceC3048a, i15), 0.0f, 0.0f, 13, null);
            interfaceC3048a.mo12271u(-275783496);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12277w(fM48143E4);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new d(c3662gM15583a, fM48143E4);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM7352o, c3662gM15584b, (Function1) objMo12199O2);
            int i16 = this.f58234j;
            C18461t0.m46413d(str, enumC34096a2, modifierM15580o, interfaceC3048a, ((i16 >> 15) & 112) | (i16 & 14));
            interfaceC3048a.mo12271u(-275772725);
            String str2 = this.f58236l;
            if (str2 != null && str2.length() != 0) {
                String str3 = this.f58236l;
                EnumC34096a enumC34096a3 = this.f58233i;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18376R.dimen.switch__description__spacing_outer_top, interfaceC3048a, 0), 0.0f, 0.0f, 13, null), "switchDescription");
                interfaceC3048a.mo12271u(-275760690);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12277w(fM48143E4);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new e(c3662gM15584b, c3662gM15583a, fM48143E4);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM15206a, c3662gM15585c, (Function1) objMo12199O3);
                int i17 = this.f58234j;
                C18461t0.m46412c(str3, enumC34096a3, modifierM15580o2, interfaceC3048a, ((i17 >> 15) & 112) | ((i17 >> 12) & 14));
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f58229e.getHelpersHashCode() != helpersHashCode) {
                this.f58230f.invoke();
            }
        }
    }

    /* compiled from: EGDSSwitch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$c */
    public static final class c extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f58238d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3662g c3662g) {
            super(1);
            this.f58238d = c3662g;
        }

        /* renamed from: a */
        public final void m46430a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f58238d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46430a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSwitch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$d */
    public static final class d extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f58239d;

        /* renamed from: e */
        public final /* synthetic */ float f58240e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3662g c3662g, float f14) {
            super(1);
            this.f58239d = c3662g;
            this.f58240e = f14;
        }

        /* renamed from: a */
        public final void m46431a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            C3660f.m15637p(constrainAs, constrainAs.getParent().getStart(), this.f58239d.getStart(), 0.0f, this.f58240e, 0.0f, 0.0f, 0.0f, 52, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46431a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSwitch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$e */
    public static final class e extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f58241d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f58242e;

        /* renamed from: f */
        public final /* synthetic */ float f58243f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C3662g c3662g, C3662g c3662g2, float f14) {
            super(1);
            this.f58241d = c3662g;
            this.f58242e = c3662g2;
            this.f58243f = f14;
        }

        /* renamed from: a */
        public final void m46432a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f58241d.getBottom(), 0.0f, 0.0f, 6, null);
            C3660f.m15637p(constrainAs, this.f58241d.getStart(), this.f58242e.getStart(), 0.0f, this.f58243f, 0.0f, 0.0f, 0.0f, 52, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m46432a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSwitch.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58244d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f58245e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f58246f;

        /* renamed from: g */
        public final /* synthetic */ boolean f58247g;

        /* renamed from: h */
        public final /* synthetic */ String f58248h;

        /* renamed from: i */
        public final /* synthetic */ boolean f58249i;

        /* renamed from: j */
        public final /* synthetic */ EnumC34096a f58250j;

        /* renamed from: k */
        public final /* synthetic */ int f58251k;

        /* renamed from: l */
        public final /* synthetic */ int f58252l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(String str, Function1<? super Boolean, Unit> function1, Modifier modifier, boolean z14, String str2, boolean z15, EnumC34096a enumC34096a, int i14, int i15) {
            super(2);
            this.f58244d = str;
            this.f58245e = function1;
            this.f58246f = modifier;
            this.f58247g = z14;
            this.f58248h = str2;
            this.f58249i = z15;
            this.f58250j = enumC34096a;
            this.f58251k = i14;
            this.f58252l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18461t0.m46410a(this.f58244d, this.f58245e, this.f58246f, this.f58247g, this.f58248h, this.f58249i, this.f58250j, interfaceC3048a, C53512x1.m167679a(this.f58251k | 1), this.f58252l);
        }
    }

    /* compiled from: EGDSSwitch.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58253d;

        /* renamed from: e */
        public final /* synthetic */ EnumC34096a f58254e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f58255f;

        /* renamed from: g */
        public final /* synthetic */ int f58256g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, EnumC34096a enumC34096a, Modifier modifier, int i14) {
            super(2);
            this.f58253d = str;
            this.f58254e = enumC34096a;
            this.f58255f = modifier;
            this.f58256g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18461t0.m46412c(this.f58253d, this.f58254e, this.f58255f, interfaceC3048a, C53512x1.m167679a(this.f58256g | 1));
        }
    }

    /* compiled from: EGDSSwitch.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58257d;

        /* renamed from: e */
        public final /* synthetic */ EnumC34096a f58258e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f58259f;

        /* renamed from: g */
        public final /* synthetic */ int f58260g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, EnumC34096a enumC34096a, Modifier modifier, int i14) {
            super(2);
            this.f58257d = str;
            this.f58258e = enumC34096a;
            this.f58259f = modifier;
            this.f58260g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18461t0.m46413d(this.f58257d, this.f58258e, this.f58259f, interfaceC3048a, C53512x1.m167679a(this.f58260g | 1));
        }
    }

    /* compiled from: EGDSSwitch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$i */
    public static final class i extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f58261d;

        /* renamed from: e */
        public final /* synthetic */ float f58262e;

        /* renamed from: f */
        public final /* synthetic */ EnumC34096a f58263f;

        /* renamed from: g */
        public final /* synthetic */ long f58264g;

        /* renamed from: h */
        public final /* synthetic */ long f58265h;

        /* renamed from: i */
        public final /* synthetic */ EGDSSwitchState f58266i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Float> f58267j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Float> f58268k;

        /* renamed from: l */
        public final /* synthetic */ long f58269l;

        /* renamed from: m */
        public final /* synthetic */ Drawable f58270m;

        /* renamed from: n */
        public final /* synthetic */ int f58271n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context, float f14, EnumC34096a enumC34096a, long j14, long j15, EGDSSwitchState eGDSSwitchState, InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC53426d3<Float> interfaceC53426d32, long j16, Drawable drawable, int i14) {
            super(1);
            this.f58261d = context;
            this.f58262e = f14;
            this.f58263f = enumC34096a;
            this.f58264g = j14;
            this.f58265h = j15;
            this.f58266i = eGDSSwitchState;
            this.f58267j = interfaceC53426d3;
            this.f58268k = interfaceC53426d32;
            this.f58269l = j16;
            this.f58270m = drawable;
            this.f58271n = i14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) throws Resources.NotFoundException {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f Canvas) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            C18461t0.m46422m(Canvas, this.f58261d, this.f58262e, this.f58263f, this.f58264g, this.f58265h);
            C18461t0.m46421l(Canvas, this.f58266i, this.f58261d, this.f58267j, this.f58268k, this.f58263f, this.f58269l, this.f58270m, this.f58271n);
        }
    }

    /* compiled from: EGDSSwitch.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSSwitchState f58272d;

        /* renamed from: e */
        public final /* synthetic */ EnumC34096a f58273e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f58274f;

        /* renamed from: g */
        public final /* synthetic */ int f58275g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(EGDSSwitchState eGDSSwitchState, EnumC34096a enumC34096a, Modifier modifier, int i14) {
            super(2);
            this.f58272d = eGDSSwitchState;
            this.f58273e = enumC34096a;
            this.f58274f = modifier;
            this.f58275g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18461t0.m46414e(this.f58272d, this.f58273e, this.f58274f, interfaceC3048a, C53512x1.m167679a(this.f58275g | 1));
        }
    }

    /* compiled from: EGDSSwitch.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.t0$k */
    public static final class k extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Boolean, Unit> f58276d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.f58276d = function1;
        }

        /* renamed from: a */
        public final void m46433a(boolean z14) {
            this.f58276d.invoke(Boolean.valueOf(z14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m46433a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46410a(@org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r19, androidx.compose.p019ui.Modifier r20, boolean r21, java.lang.String r22, boolean r23, id3.EnumC34096a r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18461t0.m46410a(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, java.lang.String, boolean, id3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final boolean m46411b(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: c */
    public static final void m46412c(String str, EnumC34096a enumC34096a, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1866946057);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC34096a) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1866946057, i15, -1, "com.expediagroup.egds.components.core.composables.SwitchDescription (EGDSSwitch.kt:161)");
            }
            int i16 = i15 >> 3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier2 = modifier;
            C2711a4.m10603b(str, modifier2, enumC34096a.m101545v(interfaceC3048aMo12172C, i16 & 14), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228453G0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 & 14) | (i16 & 112), 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(str, enumC34096a, modifier2, i14));
        }
    }

    /* renamed from: d */
    public static final void m46413d(String str, EnumC34096a enumC34096a, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(462543215);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC34096a) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(462543215, i15, -1, "com.expediagroup.egds.components.core.composables.SwitchLabel (EGDSSwitch.kt:146)");
            }
            int i16 = i15 >> 3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier2 = modifier;
            C2711a4.m10603b(str, modifier2, enumC34096a.m101549z(interfaceC3048aMo12172C, i16 & 14), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228455H0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 & 14) | (i16 & 112), 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(str, enumC34096a, modifier2, i14));
        }
    }

    /* renamed from: e */
    public static final void m46414e(EGDSSwitchState eGDSSwitchState, EnumC34096a enumC34096a, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jM101540q;
        long jM101541r;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(415452774);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSSwitchState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC34096a) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(415452774, i15, -1, "com.expediagroup.egds.components.core.composables.SwitchLayout (EGDSSwitch.kt:200)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48337d1 = c18518c.m48337d1(interfaceC3048aMo12172C, i16);
            int i17 = i15 & 112;
            InterfaceC53426d3<Float> interfaceC53426d3M46424o = m46424o(eGDSSwitchState.getChecked(), enumC34096a, interfaceC3048aMo12172C, i17);
            InterfaceC53426d3<Float> interfaceC53426d3M46425p = m46425p(eGDSSwitchState.getPressed(), enumC34096a, interfaceC3048aMo12172C, i17);
            long jM46429t = m46429t(eGDSSwitchState.getChecked(), enumC34096a, interfaceC3048aMo12172C, i17);
            int iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(m46428s(eGDSSwitchState.getChecked(), enumC34096a, interfaceC3048aMo12172C, i17));
            Drawable drawableM46427r = m46427r(eGDSSwitchState.getChecked(), context, enumC34096a, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 64);
            if (eGDSSwitchState.getChecked()) {
                interfaceC3048aMo12172C.mo12271u(1659037435);
                jM101540q = enumC34096a.m101530A(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1659038554);
                jM101540q = enumC34096a.m101540q(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (eGDSSwitchState.getChecked()) {
                interfaceC3048aMo12172C.mo12271u(1659040919);
                jM101541r = enumC34096a.m101531B(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1659041910);
                jM101541r = enumC34096a.m101541r(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C1965l.m7193a(C2043r1.m7589x(modifier, enumC34096a.m101536i(interfaceC3048aMo12172C, (i15 >> 3) & 14), c18518c.m48334c6(interfaceC3048aMo12172C, i16)), new i(context, fM48337d1, enumC34096a, jM101540q, jM101541r, eGDSSwitchState, interfaceC53426d3M46424o, interfaceC53426d3M46425p, jM46429t, drawableM46427r, iM279789toArgb8_81llA), interfaceC3048a2, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(eGDSSwitchState, enumC34096a, modifier, i14));
        }
    }

    /* renamed from: l */
    public static final void m46421l(InterfaceC26244f interfaceC26244f, EGDSSwitchState eGDSSwitchState, Context context, InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC53426d3<Float> interfaceC53426d32, EnumC34096a enumC34096a, long j14, Drawable drawable, int i14) throws Resources.NotFoundException {
        int dimension = (int) context.getResources().getDimension(enumC34096a.getHandleSizingRes());
        float dimension2 = context.getResources().getDimension(enumC34096a.getContainerSpacingInnerRes());
        float f14 = dimension / 2.0f;
        Bitmap bitmapM46423n = m46423n(dimension, f14, context, drawable, i14);
        if (eGDSSwitchState.getPressed()) {
            InterfaceC26244f.m77887a1(interfaceC26244f, j14, interfaceC53426d32.getValue().floatValue(), C21062h.m61909a(interfaceC53426d3.getValue().floatValue(), C21067m.m61966g(interfaceC26244f.mo77893d()) / 2), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
        }
        InterfaceC26244f.m77877E0(interfaceC26244f, C3177h.m13343c(bitmapM46423n), C21062h.m61909a(interfaceC53426d3.getValue().floatValue() - f14, dimension2), 0.0f, null, null, 0, 60, null);
    }

    /* renamed from: m */
    public static final void m46422m(InterfaceC26244f interfaceC26244f, Context context, float f14, EnumC34096a enumC34096a, long j14, long j15) throws Resources.NotFoundException {
        float dimension = context.getResources().getDimension(enumC34096a.getContainerSizingWidthRes());
        float dimension2 = context.getResources().getDimension(C18376R.dimen.switch__container__sizing_height);
        float dimension3 = context.getResources().getDimension(enumC34096a.getContainerBorderWidthRes());
        InterfaceC26244f.m77881P(interfaceC26244f, j14, 0L, C21068n.m61976a(dimension, dimension2), C21056b.m61868a(f14, f14), null, 0.0f, null, 0, 242, null);
        long jM61976a = C21068n.m61976a(dimension - dimension3, dimension2 - dimension3);
        long jM61868a = C21056b.m61868a(f14, f14);
        Stroke stroke = new Stroke(dimension3, 0.0f, 0, 0, null, 30, null);
        float f15 = dimension3 / 2;
        InterfaceC26244f.m77881P(interfaceC26244f, j15, C21062h.m61909a(f15, f15), jM61976a, jM61868a, stroke, 0.0f, null, 0, 224, null);
    }

    /* renamed from: n */
    public static final Bitmap m46423n(int i14, float f14, Context context, Drawable drawable, int i15) {
        int dimension = (int) context.getResources().getDimension(C18376R.dimen.sizing__1x);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i14, i14, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i15);
        canvas.drawCircle(f14, f14, f14, paint);
        Intrinsics.m123812g(drawable);
        int i16 = i14 - dimension;
        float f15 = dimension / 2.0f;
        canvas.drawBitmap(C21210b.m62348b(drawable, i16, i16, null, 4, null), f15, f15, (Paint) null);
        return bitmapCreateBitmap;
    }

    /* renamed from: o */
    public static final InterfaceC53426d3<Float> m46424o(boolean z14, EnumC34096a enumC34096a, InterfaceC3048a interfaceC3048a, int i14) {
        float fMo6765w1;
        interfaceC3048a.mo12271u(-873089349);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-873089349, i14, -1, "com.expediagroup.egds.components.core.composables.getHandleAnimationPosition (EGDSSwitch.kt:272)");
        }
        int i15 = (i14 >> 3) & 14;
        float fM101536i = enumC34096a.m101536i(interfaceC3048a, i15);
        float fM134762p = C42759h.m134762p(enumC34096a.m101547x(interfaceC3048a, i15) / 2);
        float fM101538m = enumC34096a.m101538m(interfaceC3048a, i15);
        boolean zM178533f = C57260b.m178533f(interfaceC3048a, 0);
        boolean z15 = z14 && !zM178533f;
        boolean z16 = !z14 && zM178533f;
        if (z15 || z16) {
            interfaceC3048a.mo12271u(1947929061);
            fMo6765w1 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(C42759h.m134762p(fM101536i - fM134762p) - fM101538m));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1948037747);
            fMo6765w1 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(fM134762p + fM101538m));
            interfaceC3048a.mo12262r();
        }
        InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(fMo6765w1, C76914j.m240974n(C18523h.f60326a.m48586h(interfaceC3048a, C18523h.f60327b), 0, C76927m0.m241041c(), 2, null), 0.0f, null, null, interfaceC3048a, 0, 28);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M240890d;
    }

    /* renamed from: p */
    public static final InterfaceC53426d3<Float> m46425p(boolean z14, EnumC34096a enumC34096a, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(207143251);
        if (C3049b.m12463J()) {
            C3049b.m12472S(207143251, i14, -1, "com.expediagroup.egds.components.core.composables.getRippleAnimationValue (EGDSSwitch.kt:292)");
        }
        interfaceC3048a.mo12271u(1657136255);
        float fMo6765w1 = z14 ? ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(C42759h.m134762p(C18518c.f60317a.m48334c6(interfaceC3048a, C18518c.f60318b) / 2) + enumC34096a.m101546w(interfaceC3048a, (i14 >> 3) & 14))) : 0.0f;
        interfaceC3048a.mo12262r();
        InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(fMo6765w1, C76914j.m240972l(0.75f, 200.0f, null, 4, null), 0.0f, null, null, interfaceC3048a, 48, 28);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M240890d;
    }

    /* renamed from: q */
    public static final Modifier m46426q(Modifier modifier, boolean z14, Function1<? super Boolean, Unit> function1, boolean z15, InterfaceC0016l interfaceC0016l, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2129784746);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2129784746, i14, -1, "com.expediagroup.egds.components.core.composables.getSwitchModifier (EGDSSwitch.kt:177)");
        }
        C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241450f());
        interfaceC3048a.mo12271u(1960022797);
        boolean z16 = (((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function1)) || (i14 & 384) == 256;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new k(function1);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(C57260b.m178535h(C2043r1.m7561E(C2043r1.m7573h(C2322d.m8692a(modifier, z14, interfaceC0016l, null, z15, c77024iM241438h, (Function1) objMo12199O), 0.0f, 1, null), null, false, 3, null), z15, C18525j.f60330a.m48606n(interfaceC3048a, C18525j.f60331b), interfaceC3048a, (i14 >> 6) & 112, 0), "EGDSSwitch");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15206a;
    }

    /* renamed from: r */
    public static final Drawable m46427r(boolean z14, Context context, EnumC34096a enumC34096a, InterfaceC3048a interfaceC3048a, int i14) {
        long jM101544u;
        interfaceC3048a.mo12271u(1212027451);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1212027451, i14, -1, "com.expediagroup.egds.components.core.composables.handleIcon (EGDSSwitch.kt:256)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(162257662);
            jM101544u = enumC34096a.m101534E(interfaceC3048a, (i14 >> 6) & 14);
        } else {
            interfaceC3048a.mo12271u(162258781);
            jM101544u = enumC34096a.m101544u(interfaceC3048a, (i14 >> 6) & 14);
        }
        interfaceC3048a.mo12262r();
        ColorFilter colorFilterM13258d = C3161d.m13258d(C3186j0.Companion.m13415c(C3186j0.INSTANCE, jM101544u, 0, 2, null));
        Drawable drawableM108749c = C36373b.f139656a.m108749c(context, z14 ? C18376R.drawable.icon__check : C18376R.drawable.icon__close);
        if (drawableM108749c != null) {
            drawableM108749c.mutate().setColorFilter(colorFilterM13258d);
        } else {
            drawableM108749c = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return drawableM108749c;
    }

    /* renamed from: s */
    public static final long m46428s(boolean z14, EnumC34096a enumC34096a, InterfaceC3048a interfaceC3048a, int i14) {
        long jM101543t;
        interfaceC3048a.mo12271u(-1888947315);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1888947315, i14, -1, "com.expediagroup.egds.components.core.composables.switchHandleColor (EGDSSwitch.kt:236)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-485469484);
            jM101543t = enumC34096a.m101533D(interfaceC3048a, (i14 >> 3) & 14);
        } else {
            interfaceC3048a.mo12271u(-485468493);
            jM101543t = enumC34096a.m101543t(interfaceC3048a, (i14 >> 3) & 14);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM101543t;
    }

    /* renamed from: t */
    public static final long m46429t(boolean z14, EnumC34096a enumC34096a, InterfaceC3048a interfaceC3048a, int i14) {
        long jM101542s;
        interfaceC3048a.mo12271u(1321275285);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1321275285, i14, -1, "com.expediagroup.egds.components.core.composables.switchRippleColor (EGDSSwitch.kt:242)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-807753893);
            jM101542s = enumC34096a.m101532C(interfaceC3048a, (i14 >> 3) & 14);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-807702340);
            jM101542s = enumC34096a.m101542s(interfaceC3048a, (i14 >> 3) & 14);
            interfaceC3048a.mo12262r();
        }
        long jM13120n = Color.m13120n(jM101542s, 0.2f, 0.0f, 0.0f, 0.0f, 14, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13120n;
    }
}
