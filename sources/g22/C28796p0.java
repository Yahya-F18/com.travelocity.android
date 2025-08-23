package g22;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.AbstractC5880b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f22.InterfaceC26297a;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vm0;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import y12.ClientSideAnalytics;
import y12.ExperimentalAction;
import y12.ExperimentalAnalytics;
import y12.ExperimentalModal;
import y12.Icon;

/* compiled from: Links.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Ly12/m;", OTUXParamsKeys.OT_UX_LINKS, "Lf22/a;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lf22/a;Landroidx/compose/runtime/a;I)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.p0 */
/* loaded from: classes19.dex */
public final class C28796p0 {
    /* renamed from: c */
    public static final void m85794c(@NotNull final Modifier modifier, @NotNull final List<ExperimentalAction> links, @NotNull final InterfaceC26297a viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String token;
        int i16;
        Integer numM195972m;
        int i17;
        int i18;
        int i19;
        Function0 function0;
        Unit unit;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1353112689);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(links) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        int i24 = i15;
        if ((i24 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1353112689, i24, -1, "com.eg.shareduicomponents.fastTrack.ui.views.Links (Links.kt:27)");
            }
            interfaceC3048aMo12172C.mo12271u(-1454383576);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            int i25 = i24 & 896;
            C28777k1.m85733B(interfaceC53449i1, modifier, viewModel, interfaceC3048aMo12172C, ((i24 << 3) & 112) | 6 | i25, 0);
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "LINK");
            int i26 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i27 = C18518c.f60318b;
            Modifier modifierM7558B = C2043r1.m7558B(companion2, c18518c.m48461s5(interfaceC3048aMo12172C, i27), c18518c.m48436p4(interfaceC3048aMo12172C, i27));
            interfaceC3048aMo12172C.mo12271u(1898204746);
            Iterator it = links.iterator();
            while (it.hasNext()) {
                final ExperimentalAction experimentalAction = (ExperimentalAction) it.next();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, i26);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i26);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                Iterator it4 = it;
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(1415767600);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(experimentalAction) | (i25 == 256 || ((i24 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel)));
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: g22.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28796p0.m85795d(experimentalAction, viewModel, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function02 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                Icon icon = experimentalAction.getData().getIcon();
                if (icon == null || (token = icon.getToken()) == null || StringsKt.m130339n0(token)) {
                    token = null;
                }
                interfaceC3048aMo12172C.mo12271u(1415778676);
                if (token == null) {
                    numM195972m = null;
                    i16 = 0;
                } else {
                    i16 = 0;
                    numM195972m = C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1415781827);
                if (numM195972m == null) {
                    i17 = i24;
                    i18 = i16;
                    unit = null;
                    i19 = i25;
                    function0 = function02;
                } else {
                    int iIntValue = numM195972m.intValue();
                    if (experimentalAction.getData().getIconPosition() == vm0.f204870h) {
                        interfaceC3048aMo12172C.mo12271u(1036517407);
                        int i28 = i25;
                        function0 = function02;
                        i18 = i16;
                        i19 = i28;
                        i17 = i24;
                        C18409b0.m45711a(new AbstractC72106j.d(experimentalAction.getData().getText(), EnumC72105i.f289076g, false, true, iIntValue, experimentalAction.getData().getText()), modifierM7558B, function0, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        i17 = i24;
                        i18 = i16;
                        i19 = i25;
                        function0 = function02;
                        interfaceC3048aMo12172C.mo12271u(1037135392);
                        C18409b0.m45711a(new AbstractC72106j.b(experimentalAction.getData().getText(), EnumC72105i.f289076g, false, true, iIntValue, experimentalAction.getData().getText()), modifierM7558B, function0, false, interfaceC3048aMo12172C, AbstractC72106j.b.f289103l, 8);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1415781879);
                if (unit == null) {
                    C18409b0.m45711a(new AbstractC72106j.c(experimentalAction.getData().getText(), EnumC72105i.f289076g, false, true, 0.0f, 0, experimentalAction.getData().getText(), 48, null), modifierM7558B, function0, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                i24 = i17;
                i25 = i19;
                i26 = i18;
                it = it4;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28796p0.m85796e(modifier, links, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m85795d(ExperimentalAction experimentalAction, InterfaceC26297a interfaceC26297a, InterfaceC53449i1 interfaceC53449i1) {
        ClientSideAnalytics client;
        ExperimentalAnalytics analytics = experimentalAction.getAnalytics();
        if (analytics != null && (client = analytics.getClient()) != null) {
            interfaceC26297a.mo78035q0(client);
        }
        interfaceC26297a.onAction(new AbstractC5880b.OnLinkClick(experimentalAction));
        ExperimentalModal modal = experimentalAction.getData().getAction().getModal();
        if (modal != null) {
            interfaceC53449i1.setValue(modal.getId());
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m85796e(Modifier modifier, List list, InterfaceC26297a interfaceC26297a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85794c(modifier, list, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
