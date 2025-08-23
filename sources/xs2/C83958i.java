package xs2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21639b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p658v0.C76975c;
import pq1.C60875j;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;

/* compiled from: TravelContentExperienceCardLoading.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lxs2/a;", "cardProperties", "", "b", "(Lxs2/a;Landroidx/compose/runtime/a;II)V", "travel-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xs2.i */
/* loaded from: classes2.dex */
public final class C83958i {

    /* compiled from: TravelContentExperienceCardLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs2.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CardProperties f346393d;

        public a(CardProperties cardProperties) {
            this.f346393d = cardProperties;
        }

        /* renamed from: a */
        public final void m264275a(InterfaceC3048a interfaceC3048a, int i14) {
            float fM48461s5;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-101901855, i14, -1, "com.eg.shareduicomponents.travelcontent.editorial.experiencecard.TravelContentExperienceCardLoading.<anonymous> (TravelContentExperienceCardLoading.kt:29)");
            }
            CardProperties cardProperties = this.f346393d;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            InterfaceC3172f2 imageShapeBox = cardProperties.getImageShapeBox();
            EnumC21639b enumC21639b = (!(imageShapeBox instanceof RoundedCornerShape) && Intrinsics.m123810e(imageShapeBox, C3220s1.m13574a())) ? EnumC21639b.f74830d : EnumC21639b.f74831e;
            EnumC21639b enumC21639b2 = enumC21639b;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C60875j.m190233i(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48215N4(interfaceC3048a, i15), 7, null), enumC21639b2, c18518c.m48115B0(interfaceC3048a, i15), c18518c.m48207M4(interfaceC3048a, i15), 0.0f, null, true, null, interfaceC3048a, 1572864, 176);
            if (cardProperties.getStartPadding()) {
                interfaceC3048a.mo12271u(-37178905);
                fM48461s5 = c18518c.m48128C5(interfaceC3048a, i15);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-37177049);
                fM48461s5 = c18518c.m48461s5(interfaceC3048a, i15);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM7352o = C1998d1.m7352o(companion, fM48461s5, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 6, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C60875j.m190242r(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 7, null), null, null, null, null, 0.0f, null, interfaceC3048a, 0, WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048a.mo12271u(-1480684875);
            if (cardProperties.getWithButtons()) {
                Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 7, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7352o2);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C60875j.m190233i(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 11, null), null, 0.0f, c18518c.m48295X4(interfaceC3048a, i15), c18518c.m48135D4(interfaceC3048a, i15), null, false, null, interfaceC3048a, 0, 230);
                C60875j.m190233i(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 11, null), null, 0.0f, c18518c.m48295X4(interfaceC3048a, i15), c18518c.m48135D4(interfaceC3048a, i15), null, false, null, interfaceC3048a, 0, 230);
                C60875j.m190242r(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), null, null, null, null, 0.0f, null, interfaceC3048a, 48, 124);
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            Unit unit = Unit.f159932a;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m264275a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m264273b(CardProperties cardProperties, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final CardProperties cardProperties2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2061232411);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            cardProperties2 = cardProperties;
        } else if ((i14 & 6) == 0) {
            cardProperties2 = cardProperties;
            i16 = (interfaceC3048aMo12172C.mo12268t(cardProperties2) ? 4 : 2) | i14;
        } else {
            cardProperties2 = cardProperties;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            CardProperties cardProperties3 = i17 != 0 ? EnumC83959j.f346394f.getCardProperties() : cardProperties2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2061232411, i16, -1, "com.eg.shareduicomponents.travelcontent.editorial.experiencecard.TravelContentExperienceCardLoading (TravelContentExperienceCardLoading.kt:23)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-101901855, true, new a(cardProperties3), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C3519q2.m15206a(Modifier.INSTANCE, cardProperties3.getWithButtons() ? "TravelContentExperienceCardSkeletonWithButtons" : "TravelContentExperienceCardSkeletonWithoutButtons"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            cardProperties2 = cardProperties3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83958i.m264274c(cardProperties2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m264274c(CardProperties cardProperties, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m264273b(cardProperties, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
