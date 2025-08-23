package re2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.C9064R;
import java.util.Iterator;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.AbstractC52077e;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re2.C65322l;
import rf3.C65389h;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sy.ShoppingRangeIndicatorCardDisclaimerFragment;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xc3.EnumC82459c;
import za3.C87004d;

/* compiled from: ShoppingRangeIndicatorCard.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001aA\u0010\u0012\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre2/a;", "data", "", "q", "(Landroidx/compose/ui/Modifier;Lre2/a;Landroidx/compose/runtime/a;II)V", "Lcq1/j;", "dialogHelper", "", "header", "", "paragraphs", "bottomButtonLabel", "i", "(Lcq1/j;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onBottomButtonClick", "n", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: re2.l */
/* loaded from: classes19.dex */
public final class C65322l {

    /* compiled from: ShoppingRangeIndicatorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: re2.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f261672d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f261673e;

        /* renamed from: f */
        public final /* synthetic */ String f261674f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f261675g;

        public a(String str, List<String> list, String str2, C20475j c20475j) {
            this.f261672d = str;
            this.f261673e = list;
            this.f261674f = str2;
            this.f261675g = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m204352h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m204353g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-368339456, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.rangeindicator.BottomSheetDialog.<anonymous> (ShoppingRangeIndicatorCard.kt:130)");
            }
            String str = this.f261672d;
            List<String> list = this.f261673e;
            String str2 = this.f261674f;
            interfaceC3048a.mo12271u(-1479164665);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f261675g);
            final C20475j c20475j = this.f261675g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: re2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65322l.a.m204352h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C65322l.m204343n(str, list, str2, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m204353g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingRangeIndicatorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: re2.l$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShoppingRangeIndicatorCardData f261676d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f261677e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f261678f;

        public b(ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData, Function0<Unit> function0, InterfaceC74590v interfaceC74590v) {
            this.f261676d = shoppingRangeIndicatorCardData;
            this.f261677e = function0;
            this.f261678f = interfaceC74590v;
        }

        /* renamed from: i */
        public static final Unit m204356i(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241675z(clearAndSetSemantics);
            C77035t.m241666u0(clearAndSetSemantics, "ShoppingRange Range Indicator");
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m204357k(Function0 function0, ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData, InterfaceC74590v interfaceC74590v) {
            function0.invoke();
            ShoppingRangeIndicatorCardDisclaimerFragment.ClientSideAnalytics disclaimerClickAnalytics = shoppingRangeIndicatorCardData.getDisclaimerClickAnalytics();
            if (disclaimerClickAnalytics != null) {
                InterfaceC74590v.a.m234672f(interfaceC74590v, disclaimerClickAnalytics.getReferrerId(), disclaimerClickAnalytics.getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m204358h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1592378535, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.rangeindicator.ShoppingRangeIndicatorCard.<anonymous> (ShoppingRangeIndicatorCard.kt:79)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48128C5(interfaceC3048a, i15));
            final ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData = this.f261676d;
            final Function0<Unit> function0 = this.f261677e;
            final InterfaceC74590v interfaceC74590v = this.f261678f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 1, null);
            interfaceC3048a.mo12271u(-89108755);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: re2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C65322l.b.m204356i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C65389h.m204566h(shoppingRangeIndicatorCardData.m204326g(), shoppingRangeIndicatorCardData.m204325f(), C77028m.m241495c(modifierM7350m, (Function1) objMo12199O), null, 0.0f, 0.0f, interfaceC3048a, 0, 56);
            String disclaimerMessage = shoppingRangeIndicatorCardData.getDisclaimerMessage();
            interfaceC3048a.mo12271u(-89095130);
            if (disclaimerMessage != null) {
                Modifier modifierM15206a = C3519q2.m15206a(companion, "ShoppingRange Disclaimer Message");
                EnumC82459c enumC82459c = EnumC82459c.f340384e;
                interfaceC3048a.mo12271u(1791527298);
                boolean zMo12268t = interfaceC3048a.mo12268t(function0) | interfaceC3048a.mo12203Q(shoppingRangeIndicatorCardData) | interfaceC3048a.mo12203Q(interfaceC74590v);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: re2.n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65322l.b.m204357k(function0, shoppingRangeIndicatorCardData, interfaceC74590v);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18435i0.m46004a(modifierM15206a, disclaimerMessage, null, null, enumC82459c, false, (Function0) objMo12199O2, interfaceC3048a, 24582, 44);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m204358h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingRangeIndicatorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re2.l$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f261679d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingRangeIndicatorCardData f261680e;

        public c(C20475j c20475j, ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData) {
            this.f261679d = c20475j;
            this.f261680e = shoppingRangeIndicatorCardData;
        }

        /* renamed from: a */
        public final void m204359a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(808385943, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.rangeindicator.ShoppingRangeIndicatorCard.<anonymous>.<anonymous>.<anonymous> (ShoppingRangeIndicatorCard.kt:62)");
            }
            C65322l.m204338i(this.f261679d, this.f261680e.getDisclaimerModalHeader(), this.f261680e.m204324e(), this.f261680e.getDisclaimerModalBottomButtonLabel(), interfaceC3048a, C20475j.f70343e);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m204359a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m204338i(final C20475j c20475j, final String str, final List<String> list, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-404781115);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-404781115, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.rangeindicator.BottomSheetDialog (ShoppingRangeIndicatorCard.kt:122)");
            }
            interfaceC3048aMo12172C.mo12271u(2047526920);
            int i16 = i15 & 14;
            boolean z14 = true;
            boolean z15 = i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(c20475j));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: re2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65322l.m204340k(c20475j);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.b bVar = new AbstractC7990d.b((Function0) objMo12199O, C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048aMo12172C, 0), false, C76975c.m241308e(-368339456, true, new a(str, list, str2, c20475j), interfaceC3048aMo12172C, 54), 4, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(2047543741);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: re2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C65322l.m204341l((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null);
            int i17 = i15;
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            interfaceC3048aMo12172C.mo12271u(2047550016);
            if (i16 != 4 && ((i17 & 8) == 0 || !interfaceC3048aMo12172C.mo12203Q(c20475j))) {
                z14 = false;
            }
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: re2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C65322l.m204342m(c20475j, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87004d.m273024e(bVar, modifierM241498f, C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O3, true, interfaceC3048aMo12172C, 3078, 2), true, false, false, null, interfaceC3048aMo12172C, 224256 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 64);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: re2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65322l.m204339j(c20475j, str, list, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m204339j(C20475j c20475j, String str, List list, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204338i(c20475j, str, list, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m204340k(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m204341l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m204342m(C20475j c20475j, EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it != EnumC2743g2.Hidden) {
            return false;
        }
        c20475j.m59708g();
        return true;
    }

    /* renamed from: n */
    public static final void m204343n(final String str, final List<String> list, final String str2, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        boolean z14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1370048936);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        int i17 = 2048;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1370048936, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.rangeindicator.BottomSheetDialogContent (ShoppingRangeIndicatorCard.kt:163)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ShoppingRange Disclaimer Modal");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1979341449);
            if (str == null) {
                i16 = i15;
                z14 = false;
            } else {
                int i18 = i15;
                i16 = i18;
                z14 = false;
                C18400a1.m45686b(str, AbstractC52077e.g.f208213b, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "ShoppingRange Disclaimer Modal Header"), null, false, null, null, 0, interfaceC3048aMo12172C, (i18 & 14) | (AbstractC52077e.g.f208222k << 3), 248);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1979352246);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C18400a1.m45686b((String) it.next(), AbstractC52077e.p.f208300b, null, null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.p.f208309k << 3, 252);
                    i17 = i17;
                }
            }
            int i19 = i17;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), "ShoppingRange Disclaimer Modal Bottom Button");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, str2, false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(1979370791);
            boolean z15 = (i16 & 7168) != i19 ? z14 : true;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: re2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65322l.m204344o(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a2, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: re2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65322l.m204345p(str, list, str2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m204344o(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m204345p(String str, List list, String str2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m204343n(str, list, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m204346q(Modifier modifier, @NotNull final ShoppingRangeIndicatorCardData data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(55459276);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(55459276, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.rangeindicator.ShoppingRangeIndicatorCard (ShoppingRangeIndicatorCard.kt:55)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(2145335143);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2145337217);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: re2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65322l.m204347r(c20475j, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1592378535, true, new b(data, (Function0) objMo12199O, tracking), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), modifier2, null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | ((i16 << 3) & 112), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: re2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65322l.m204348s(modifier2, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m204347r(C20475j c20475j, ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData) {
        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241306c(808385943, true, new c(c20475j, shoppingRangeIndicatorCardData)), 0, 5, null), false, false, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m204348s(Modifier modifier, ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204346q(modifier, shoppingRangeIndicatorCardData, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
