package hy2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import vx2.ParticipantData;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: AiAgentToolBar.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aM\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "enableBackHandler", "Ln0/i1;", "isWebViewOpen", "", "Lvx2/c0;", "chatParticipants", "Lkotlin/Function0;", "", "onCloseClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;ZLn0/i1;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hy2.r0 */
/* loaded from: classes2.dex */
public final class C33357r0 {

    /* compiled from: AiAgentToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.r0$a */
    public static final class a implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f125713d;

        public a(C3662g c3662g) {
            this.f125713d = c3662g;
        }

        /* renamed from: a */
        public final void m98731a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f125713d.getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98731a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiAgentToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.r0$b */
    public static final class b implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final b f125714d = new b();

        /* renamed from: a */
        public final void m98732a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98732a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiAgentToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.r0$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final c f125715d = new c();

        /* renamed from: a */
        public final void m98733a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m98733a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiAgentToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.r0$d */
    public static final class d implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final d f125716d = new d();

        /* renamed from: a */
        public final void m98734a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "Romie legal disclaimer button");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m98734a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiAgentToolBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.r0$e */
    public static final class e implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f125717d;

        public e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f125717d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m98735a() {
            this.f125717d.setValue(Boolean.TRUE);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m98735a();
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hy2.r0$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f125718d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C3673l0 c3673l0) {
            super(1);
            this.f125718d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f125718d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.r0$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f125719d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f125720e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f125721f;

        /* renamed from: g */
        public final /* synthetic */ Function0 f125722g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1 f125723h;

        /* renamed from: i */
        public final /* synthetic */ ParticipantData f125724i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f125725j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Function0 function02, InterfaceC53449i1 interfaceC53449i1, ParticipantData participantData, Modifier modifier) {
            super(2);
            this.f125720e = constraintLayoutScope;
            this.f125721f = function0;
            this.f125722g = function02;
            this.f125723h = interfaceC53449i1;
            this.f125724i = participantData;
            this.f125725j = modifier;
            this.f125719d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker, xb3.c] */
        /* JADX WARN: Type inference failed for: r2v31 */
        /* JADX WARN: Type inference failed for: r2v9 */
        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            EnumC82438h enumC82438h;
            boolean z14;
            ?? r24;
            String string;
            Character chM130425D1;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            int helpersHashCode = this.f125720e.getHelpersHashCode();
            this.f125720e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f125720e;
            interfaceC3048a2.mo12271u(691990092);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            EnumC82438h enumC82438h2 = EnumC82438h.f340257k;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h2, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__arrow_back, null, 2, null), null, false, false, false, "Close AI Agent Chat", 60, null);
            Function0 function0 = this.f125722g;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a2.mo12271u(-2055873901);
            boolean zMo12268t = interfaceC3048a2.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c3662gM15584b);
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), null, interfaceC3048a2, 0, 8);
            interfaceC3048a2.mo12271u(-2055862930);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = b.f125714d;
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O2);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            Modifier modifierM7563G = C2043r1.m7563G(modifierM15580o, companion3.m12802e(), false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7563G);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion3.m12806i(), interfaceC3048a2, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (this.f125724i != null) {
                interfaceC3048a2.mo12271u(-483261337);
                String preferredName = this.f125724i.getPreferredName();
                if (preferredName == null || (chM130425D1 = C41407m.m130425D1(preferredName, 0)) == null || (string = chM130425D1.toString()) == null) {
                    string = "L";
                }
                C18407a.m45697b(new AbstractC75423c.c(string), EnumC75422b.f305394j, this.f125725j, false, interfaceC3048a2, 48, 8);
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                String preferredName2 = this.f125724i.getPreferredName();
                if (preferredName2 == null) {
                    preferredName2 = "";
                }
                z14 = false;
                C18465v0.m46468a(preferredName2, new AbstractC52073a.d(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99528d(), null, 10, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 60);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12262r();
                enumC82438h = enumC82438h2;
                r24 = 0;
            } else {
                enumC82438h = enumC82438h2;
                z14 = false;
                interfaceC3048a2.mo12271u(-482439062);
                r24 = 0;
                C33380x.m98857C(null, interfaceC3048a2, 0, 1);
                C33380x.m98859E(null, null, interfaceC3048a2, 0, 3);
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, r24, 2, r24), new AbstractC82436f.IconOnly(C18515R.drawable.icon__info_outline, r24, 2, r24), null, false, false, false, null, 124, null);
            interfaceC3048a2.mo12271u(-2055803237);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = c.f125715d;
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15586d, (Function1) objMo12199O3);
            interfaceC3048a2.mo12271u(-2055796845);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = d.f125716d;
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15580o2, z14, (Function1) objMo12199O4, 1, null);
            interfaceC3048a2.mo12271u(-2055792845);
            boolean zMo12268t2 = interfaceC3048a2.mo12268t(this.f125723h);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12268t2 || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new e(this.f125723h);
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O5, modifierM241498f, null, interfaceC3048a2, 0, 8);
            interfaceC3048a.mo12262r();
            if (this.f125720e.getHelpersHashCode() != helpersHashCode) {
                this.f125721f.invoke();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0196  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98728c(androidx.compose.p019ui.Modifier r29, boolean r30, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r31, @org.jetbrains.annotations.NotNull final java.util.List<vx2.ParticipantData> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33357r0.m98728c(androidx.compose.ui.Modifier, boolean, n0.i1, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m98729d(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m98730e(Modifier modifier, boolean z14, InterfaceC53449i1 interfaceC53449i1, List list, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98728c(modifier, z14, interfaceC53449i1, list, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
