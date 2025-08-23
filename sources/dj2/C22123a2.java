package dj2;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import dj2.C22123a2;
import hb2.C31739k2;
import jj2.C37004c;
import kb2.C39129y1;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.mt0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p447nh.SaveSocialInteractionElement;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import rz2.C66903q;
import sb3.AbstractC68185j;
import tz2.C74592x;
import tz2.InterfaceC74591w;

/* compiled from: SaveTripSocialInteraction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a<\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001aJ\u0010\u000e\u001a\u00020\u00072#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lnh/r;", "saveSocialInteractionElement", "Lkotlin/Function1;", "Lkb2/k2;", "Lkotlin/ParameterName;", "name", "tripsViewData", "", "onSaveTrip", "g", "(Lnh/r;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "", "showLoading", "j", "(Lkotlin/jvm/functions/Function1;Ln0/i1;Lnh/r;Landroidx/compose/runtime/a;II)V", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj2.a2 */
/* loaded from: classes2.dex */
public final class C22123a2 {

    /* compiled from: SaveTripSocialInteraction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dj2.a2$a */
    public static final class a implements Function4<Function0<? extends Unit>, Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f76416d;

        /* renamed from: e */
        public final /* synthetic */ C37004c f76417e;

        /* renamed from: f */
        public final /* synthetic */ SaveSocialInteractionElement f76418f;

        /* renamed from: g */
        public final /* synthetic */ String f76419g;

        public a(boolean z14, C37004c c37004c, SaveSocialInteractionElement saveSocialInteractionElement, String str) {
            this.f76416d = z14;
            this.f76417e = c37004c;
            this.f76418f = saveSocialInteractionElement;
            this.f76419g = str;
        }

        /* renamed from: k */
        public static final Unit m64807k(Function0 function0, boolean z14, C37004c c37004c, SaveSocialInteractionElement saveSocialInteractionElement) {
            function0.invoke();
            if (z14) {
                c37004c.m110556h("Travel Video", saveSocialInteractionElement.getSocialInteractionTripsSaveItem().getRemoveTripActionAnalytic().getSocialInteractionElementAnalyticEvent().getPayload());
            } else {
                c37004c.m110557i("Travel Video", saveSocialInteractionElement.getSocialInteractionTripsSaveItem().getSaveTripActionAnalytic().getSocialInteractionElementAnalyticEvent().getPayload());
            }
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m64808m(SaveSocialInteractionElement saveSocialInteractionElement, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241632d0(semantics, saveSocialInteractionElement.getAccessibility());
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m64809n(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m64810i(final Function0<Unit> trigger, Function2<? super InterfaceC3048a, ? super Integer, Unit> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12203Q(trigger) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1634999292, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.TripsSaveItemContainer.<anonymous> (SaveTripSocialInteraction.kt:110)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241445a());
            interfaceC3048a.mo12271u(1105643382);
            boolean zMo12274v = ((i15 & 14) == 4) | interfaceC3048a.mo12274v(this.f76416d) | interfaceC3048a.mo12203Q(this.f76417e) | interfaceC3048a.mo12203Q(this.f76418f);
            final boolean z14 = this.f76416d;
            final C37004c c37004c = this.f76417e;
            final SaveSocialInteractionElement saveSocialInteractionElement = this.f76418f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dj2.x1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22123a2.a.m64807k(trigger, z14, c37004c, saveSocialInteractionElement);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, c77024iM241438h, (Function0) objMo12199O, 3, null);
            interfaceC3048a.mo12271u(1105679677);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f76418f);
            final SaveSocialInteractionElement saveSocialInteractionElement2 = this.f76418f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: dj2.y1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22123a2.a.m64808m(saveSocialInteractionElement2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM8471d, true, (Function1) objMo12199O2);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion2.m12804g();
            String str = this.f76419g;
            boolean z15 = this.f76416d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241497e);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM12843a = C3080h.m12843a(companion, C2329e.m8720d(c18518c.m48196L1(interfaceC3048a, i16)));
            float fM48396k4 = c18518c.m48396k4(interfaceC3048a, i16);
            C18516a c18516a = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(BorderKt.m6643e(modifierM12843a, C1962k.m7183a(fM48396k4, c18516a.m48087zg(interfaceC3048a, i17)), C2329e.m8720d(c18518c.m48196L1(interfaceC3048a, i16))), c18516a.m48087zg(interfaceC3048a, i17), null, 2, null), "SaveTripSocialInteractionIconTestTag");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18470y.m46503d(z15 ? C18515R.drawable.icon__favorite : C18515R.drawable.icon__favorite_border, EnumC59867a.f237977h, C1998d1.m7348k(companion, C42759h.m134762p(c18518c.m48388j4(interfaceC3048a, i16) + c18518c.m48396k4(interfaceC3048a, i16))), null, c18516a.m47810p(interfaceC3048a, i17), interfaceC3048a, 48, 8);
            interfaceC3048a.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048a, i16)), interfaceC3048a, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "saveLabelTestTag");
            interfaceC3048a.mo12271u(-942050331);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: dj2.z1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22123a2.a.m64809n((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O3), 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m64810i(function0, function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m64796g(@NotNull final SaveSocialInteractionElement saveSocialInteractionElement, final Function1<? super TripsViewData, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(saveSocialInteractionElement, "saveSocialInteractionElement");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-282307046);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(saveSocialInteractionElement) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1983376764);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: dj2.r1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22123a2.m64797h((TripsViewData) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-282307046, i16, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.SaveTripSocialInteraction (SaveTripSocialInteraction.kt:52)");
            }
            interfaceC3048aMo12172C.mo12271u(-1983375804);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "SaveTripSocialInteractionTestTag");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            m64799j(function1, interfaceC53449i1, saveSocialInteractionElement, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 48 | ((i16 << 6) & 896), 0);
            interfaceC3048aMo12172C.mo12271u(458957005);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12810m());
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                C18422e0.m45866b(AbstractC68185j.e.f272781i, C3519q2.m15206a(C1998d1.m7348k(modifierMo7508d, C42759h.m134762p(c18518c.m48388j4(interfaceC3048aMo12172C, i18) + c18518c.m48396k4(interfaceC3048aMo12172C, i18))), "TripSaveLoadingTestTag"), null, interfaceC3048aMo12172C, AbstractC68185j.e.f272782j, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22123a2.m64798i(saveSocialInteractionElement, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m64797h(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m64798i(SaveSocialInteractionElement saveSocialInteractionElement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64796g(saveSocialInteractionElement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m64799j(Function1<? super TripsViewData, Unit> function1, @NotNull final InterfaceC53449i1<Boolean> showLoading, @NotNull final SaveSocialInteractionElement saveSocialInteractionElement, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Function1<? super TripsViewData, Unit> function12;
        int i16;
        final Function1<? super TripsViewData, Unit> function13;
        String saveText;
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        Intrinsics.checkNotNullParameter(saveSocialInteractionElement, "saveSocialInteractionElement");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-997437775);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            function12 = function1;
        } else if ((i14 & 6) == 0) {
            function12 = function1;
            i16 = (interfaceC3048aMo12172C.mo12203Q(function12) ? 4 : 2) | i14;
        } else {
            function12 = function1;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(showLoading) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(saveSocialInteractionElement) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function13 = function12;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1704995546);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: dj2.t1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22123a2.m64802m((TripsViewData) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function13 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function13 = function12;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-997437775, i16, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.TripsSaveItemContainer (SaveTripSocialInteraction.kt:81)");
            }
            InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3M116916t = C39129y1.m116916t(saveSocialInteractionElement.getSocialInteractionTripsSaveItem().getTripsSaveItem().getTripsSaveItem(), mt0.f195970l, interfaceC3048aMo12172C, 48);
            boolean zBooleanValue = interfaceC53426d3M116916t.getValue().m116839f().getValue().booleanValue();
            C37004c c37004c = new C37004c(C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())));
            if (zBooleanValue) {
                saveText = saveSocialInteractionElement.getSavedText();
                if (saveText == null) {
                    saveText = "Saved";
                }
            } else {
                saveText = saveSocialInteractionElement.getSaveText();
                if (saveText == null) {
                    saveText = "Save";
                }
            }
            Modifier modifierM7563G = C2043r1.m7563G(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12800c(), false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7580o(modifierM7563G, c18518c.m48212N1(interfaceC3048aMo12172C, i18)), 0.0f, c18518c.m48516z4(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null);
            TripsSaveItemVM value = interfaceC53426d3M116916t.getValue();
            interfaceC3048aMo12172C.mo12271u(-1704964382);
            int i19 = i16 & 112;
            boolean z14 = ((i16 & 14) == 4) | (i19 == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: dj2.u1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22123a2.m64803n(showLoading, function13, (TripsViewData) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function14 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1704960460);
            boolean z15 = i19 == 32;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: dj2.v1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22123a2.m64800k(showLoading);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C31739k2.m94229R(modifierM7352o, value, false, function14, null, null, (Function0) objMo12199O3, C76975c.m241308e(-1634999292, true, new a(zBooleanValue, c37004c, saveSocialInteractionElement, saveText), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (TripsSaveItemVM.f151658p << 3) | 12582912, 52);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.w1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22123a2.m64801l(function13, showLoading, saveSocialInteractionElement, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m64800k(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m64801l(Function1 function1, InterfaceC53449i1 interfaceC53449i1, SaveSocialInteractionElement saveSocialInteractionElement, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64799j(function1, interfaceC53449i1, saveSocialInteractionElement, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m64802m(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m64803n(InterfaceC53449i1 interfaceC53449i1, Function1 function1, TripsViewData onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC53449i1.setValue(Boolean.FALSE);
        function1.invoke(onResult);
        return Unit.f159932a;
    }
}
