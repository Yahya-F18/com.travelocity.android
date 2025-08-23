package w82;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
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
import b82.AbstractC6229y0;
import b82.C6203l0;
import b82.InterfaceC6190f;
import b82.InterfaceC6223v0;
import b82.InterfaceC6230z;
import bw.IdentityUserDetailsFormQuery;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.identity.common.C9300p0;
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
import nd3.EnumC54971t;
import p191dw.IdentityUserDetailsFormSuccessResponse;

/* compiled from: UserDetails.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lw82/p;", "userDetailsViewModel", "Lbw/n$b;", "data", "Lnd3/t;", "toolbarIcon", "", "k", "(Lw82/p;Lbw/n$b;Lnd3/t;Landroidx/compose/runtime/a;II)V", "g", "(Lw82/p;Lnd3/t;Landroidx/compose/runtime/a;I)V", "Lbw/n$c;", "identityUserDetailsForm", "i", "(Lbw/n$c;Landroidx/compose/runtime/a;I)V", "e", "(Lw82/p;Landroidx/compose/runtime/a;I)V", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w82.e */
/* loaded from: classes19.dex */
public final class C78994e {
    /* renamed from: e */
    public static final void m247941e(final C79005p c79005p, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(742919531);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c79005p) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(742919531, i15, -1, "com.eg.shareduicomponents.identity.userdetails.CenterContent (UserDetails.kt:89)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C79006q userDetailsWidgetsSource = c79005p.getUserDetailsWidgetsSource();
            InterfaceC6230z firstNameProvider = userDetailsWidgetsSource != null ? userDetailsWidgetsSource.getFirstNameProvider() : null;
            interfaceC3048aMo12172C.mo12271u(1469652405);
            if (firstNameProvider != null) {
                C9300p0.m36474N0(C3519q2.m15206a(companion, "userDetailsFirstName"), firstNameProvider, c79005p, interfaceC3048aMo12172C, ((i15 << 6) & 896) | 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            C79006q userDetailsWidgetsSource2 = c79005p.getUserDetailsWidgetsSource();
            InterfaceC6230z lastNameProvider = userDetailsWidgetsSource2 != null ? userDetailsWidgetsSource2.getLastNameProvider() : null;
            interfaceC3048aMo12172C.mo12271u(1469661993);
            if (lastNameProvider != null) {
                C9300p0.m36474N0(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "userDetailsLastName"), lastNameProvider, c79005p, interfaceC3048aMo12172C, (i15 << 6) & 896);
            }
            interfaceC3048aMo12172C.mo12262r();
            C79006q userDetailsWidgetsSource3 = c79005p.getUserDetailsWidgetsSource();
            InterfaceC6190f userCommunicationConsentSectionProvider = userDetailsWidgetsSource3 != null ? userDetailsWidgetsSource3.getUserCommunicationConsentSectionProvider() : null;
            interfaceC3048aMo12172C.mo12271u(1469674965);
            if (userCommunicationConsentSectionProvider != null) {
                C9300p0.m36485T(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "userdetailsConcent"), userCommunicationConsentSectionProvider, c79005p, interfaceC3048aMo12172C, (i15 << 6) & 896);
            }
            interfaceC3048aMo12172C.mo12262r();
            C79006q userDetailsWidgetsSource4 = c79005p.getUserDetailsWidgetsSource();
            C6203l0 continueButtonProvider = userDetailsWidgetsSource4 != null ? userDetailsWidgetsSource4.getContinueButtonProvider() : null;
            interfaceC3048aMo12172C.mo12271u(1469688823);
            if (continueButtonProvider != null) {
                C9300p0.m36473N(C2043r1.m7573h(C1998d1.m7352o(C3519q2.m15206a(companion, "userDetailsContinueButton"), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 5, null), 0.0f, 1, null), continueButtonProvider, c79005p, interfaceC3048aMo12172C, (i15 << 6) & 896);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w82.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78994e.m247942f(c79005p, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m247942f(C79005p c79005p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247941e(c79005p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m247943g(C79005p c79005p, EnumC54971t enumC54971t, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final C79005p c79005p2;
        final EnumC54971t enumC54971t2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-458081953);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c79005p) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC54971t) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c79005p2 = c79005p;
            enumC54971t2 = enumC54971t;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-458081953, i15, -1, "com.eg.shareduicomponents.identity.userdetails.ToolBar (UserDetails.kt:55)");
            }
            C79006q userDetailsWidgetsSource = c79005p.getUserDetailsWidgetsSource();
            InterfaceC6223v0 toolBarProvider = userDetailsWidgetsSource != null ? userDetailsWidgetsSource.getToolBarProvider() : null;
            if (toolBarProvider == null) {
                c79005p2 = c79005p;
                enumC54971t2 = enumC54971t;
            } else {
                c79005p2 = c79005p;
                enumC54971t2 = enumC54971t;
                C9300p0.m36488U0(C3519q2.m15206a(Modifier.INSTANCE, "userdetailsToolBar"), enumC54971t2, toolBarProvider, c79005p2, new AbstractC6229y0.OnBackIntent(null, 1, null), interfaceC3048aMo12172C, (i15 & 112) | 6 | ((i15 << 9) & 7168));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w82.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78994e.m247944h(c79005p2, enumC54971t2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m247944h(C79005p c79005p, EnumC54971t enumC54971t, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m247943g(c79005p, enumC54971t, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m247945i(final IdentityUserDetailsFormQuery.IdentityUserDetailsForm identityUserDetailsForm, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(655328403);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identityUserDetailsForm) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(655328403, i15, -1, "com.eg.shareduicomponents.identity.userdetails.TopContent (UserDetails.kt:70)");
            }
            IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse = identityUserDetailsForm.getIdentityUserDetailsFormSuccessResponse();
            String heading = identityUserDetailsFormSuccessResponse != null ? identityUserDetailsFormSuccessResponse.getHeading() : null;
            interfaceC3048aMo12172C.mo12271u(-2101832315);
            if (heading != null) {
                C9300p0.m36515j0(heading, C3519q2.m15206a(Modifier.INSTANCE, "userDetailsHeading"), null, interfaceC3048aMo12172C, 48, 4);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse2 = identityUserDetailsForm.getIdentityUserDetailsFormSuccessResponse();
            String description = identityUserDetailsFormSuccessResponse2 != null ? identityUserDetailsFormSuccessResponse2.getDescription() : null;
            if (description != null) {
                C9300p0.m36484S0(description, C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "userDetailsTitle"), 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w82.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78994e.m247946j(identityUserDetailsForm, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m247946j(IdentityUserDetailsFormQuery.IdentityUserDetailsForm identityUserDetailsForm, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247945i(identityUserDetailsForm, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247947k(@org.jetbrains.annotations.NotNull final w82.C79005p r18, @org.jetbrains.annotations.NotNull final bw.IdentityUserDetailsFormQuery.Data r19, nd3.EnumC54971t r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w82.C78994e.m247947k(w82.p, bw.n$b, nd3.t, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m247948l(C79005p c79005p, IdentityUserDetailsFormQuery.Data data, EnumC54971t enumC54971t, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247947k(c79005p, data, enumC54971t, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
