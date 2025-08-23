package uv1;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.C9064R;
import gb3.C29275d;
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
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74591w;
import wv1.C80967a;

/* compiled from: ErrorScreenGenericShortJourney.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a;\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onCloseClick", "Lkotlin/Function1;", "", "urlHandler", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "customer_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uv1.q0 */
/* loaded from: classes18.dex */
public final class C76598q0 {
    /* renamed from: c */
    public static final void m239997c(Modifier modifier, @NotNull final Function0<Unit> onCloseClick, @NotNull final Function1<? super String, Unit> urlHandler, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(urlHandler, "urlHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1354459984);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCloseClick) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(urlHandler) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1354459984, i18, -1, "com.eg.shareduicomponents.customer.notifications.ErrorScreenGenericShortJourney (ErrorScreenGenericShortJourney.kt:35)");
            }
            String strM223057b = C71330i.m223057b(C9064R.string.error_screen_generic_title, interfaceC3048aMo12172C, 0);
            String strM223057b2 = C71330i.m223057b(C9064R.string.error_screen_generic_body, interfaceC3048aMo12172C, 0);
            String strM223057b3 = C71330i.m223057b(C9064R.string.error_screen_generic_tnc, interfaceC3048aMo12172C, 0);
            new C80967a().m256142h(((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking());
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(C1998d1.m7352o(modifier4, c18518c.m48128C5(interfaceC3048aMo12172C, i19), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i19), 0.0f, 10, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), "shortJourneyGenericErrorPage");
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
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217499h, new EGDSToolBarNavigationItem(EnumC54971t.f217476f, null, false, C71330i.m223057b(C9064R.string.toolbar_close_icon_content_description, interfaceC3048aMo12172C, 0), onCloseClick, 6, null), null, null, 12, null), C3519q2.m15206a(modifier4, "shortJourneyToolbar"), null, interfaceC3048aMo12172C, 0, 4);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48152F5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, 0);
            Modifier modifier5 = modifier4;
            C18465v0.m46468a(strM223057b, new AbstractC52073a.f(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(modifier4, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i19), 7, null), "shortJourneyTitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            C18465v0.m46468a(strM223057b2, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(modifier5, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i19), 7, null), "shortJourneyBody"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, 0);
            AbstractC72106j.c cVar = new AbstractC72106j.c(strM223057b3, EnumC72105i.f289076g, false, false, 0.0f, 0, strM223057b3, 60, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(modifier5, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i19), 7, null), "shortJourneyLegalTextLink");
            interfaceC3048aMo12172C.mo12271u(622931322);
            boolean z14 = (i18 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uv1.o0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76598q0.m239998d(urlHandler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a2, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76598q0.m239999e(modifier3, onCloseClick, urlHandler, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m239998d(Function1 function1) {
        function1.invoke("https://www.expedia.com/lp/referral-terms");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m239999e(Modifier modifier, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m239997c(modifier, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
