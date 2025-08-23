package rw1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C88657f1;
import kotlin.C88662h0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tm.ProfileStandardMessagingCard;
import tm.UniversalProfileHeading;
import tm.UniversalProfileLoginInformationSettings;
import tm.UniversalProfileLoginInformationSettingsMessagingCard;

/* compiled from: LoginInformation.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltm/x9;", "loginInformation", "Lrw1/f;", "handler", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltm/x9;Lrw1/f;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw1.i */
/* loaded from: classes18.dex */
public final class C66111i {
    /* renamed from: c */
    public static final void m207328c(@NotNull final UniversalProfileLoginInformationSettings loginInformation, @NotNull final InterfaceC66105f handler, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(loginInformation, "loginInformation");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1149836890);
        int i18 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(loginInformation) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i18 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(handler) : interfaceC3048aMo12172C.mo12203Q(handler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        int i19 = i18;
        if ((i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1149836890, i19, -1, "com.eg.shareduicomponents.customerprofile.settings.LoginInformation (LoginInformation.kt:21)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48144E5(interfaceC3048aMo12172C, i24));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            UniversalProfileLoginInformationSettings.Heading heading = loginInformation.getHeading();
            UniversalProfileHeading universalProfileHeading = heading != null ? heading.getUniversalProfileHeading() : null;
            interfaceC3048aMo12172C.mo12271u(-526494951);
            if (universalProfileHeading != null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = i19;
                i15 = i24;
                i17 = 0;
                C88657f1.m278549i(universalProfileHeading, C3519q2.m15206a(Modifier.INSTANCE, "LOGIN_HEADING"), null, null, null, interfaceC3048a2, 48, 28);
            } else {
                i15 = i24;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = i19;
                i17 = 0;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-526487120);
            if (!loginInformation.m232096b().isEmpty()) {
                Modifier modifierM7555a = C2042r0.m7555a(Modifier.INSTANCE, EnumC2048t0.Min);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48120B5(interfaceC3048a2, i15)), companion.m12808k(), interfaceC3048a2, i17);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, i17);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7555a);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                interfaceC3048a2.mo12271u(1835713741);
                int i25 = i17;
                for (Object obj : loginInformation.m232096b()) {
                    int i26 = i25 + 1;
                    if (i25 < 0) {
                        C41063f.m123537x();
                    }
                    final UniversalProfileLoginInformationSettingsMessagingCard universalProfileLoginInformationSettingsMessagingCard = ((UniversalProfileLoginInformationSettings.Option) obj).getUniversalProfileLoginInformationSettingsMessagingCard();
                    ProfileStandardMessagingCard profileStandardMessagingCard = universalProfileLoginInformationSettingsMessagingCard.getCard().getProfileStandardMessagingCard();
                    Modifier modifierM7571f = C2043r1.m7571f(InterfaceC2039q.m7546b(c2044s, C3519q2.m15206a(Modifier.INSTANCE, "LOGIN_CARD_" + i25), 1.0f, false, 2, null), 0.0f, 1, null);
                    interfaceC3048a2.mo12271u(1409268420);
                    int i27 = (((i16 & 112) == 32 || ((i16 & 64) != 0 && interfaceC3048a2.mo12203Q(handler))) ? 1 : i17) | (interfaceC3048a2.mo12203Q(universalProfileLoginInformationSettingsMessagingCard) ? 1 : 0);
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (i27 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: rw1.g
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C66111i.m207329d(handler, universalProfileLoginInformationSettingsMessagingCard);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O);
                    }
                    interfaceC3048a2.mo12262r();
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    C88662h0.m278579m(profileStandardMessagingCard, modifierM7571f, null, null, null, 0.0f, (Function0) objMo12199O, interfaceC3048a3, 0, 60);
                    interfaceC3048a2 = interfaceC3048a3;
                    i25 = i26;
                    i17 = i17;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C66111i.m207330e(loginInformation, handler, modifier, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m207329d(InterfaceC66105f interfaceC66105f, UniversalProfileLoginInformationSettingsMessagingCard universalProfileLoginInformationSettingsMessagingCard) {
        interfaceC66105f.mo207325v1(universalProfileLoginInformationSettingsMessagingCard);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m207330e(UniversalProfileLoginInformationSettings universalProfileLoginInformationSettings, InterfaceC66105f interfaceC66105f, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207328c(universalProfileLoginInformationSettings, interfaceC66105f, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
