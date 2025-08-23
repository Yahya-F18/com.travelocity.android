package gw1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C88662h0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import tm.ProfileStandardMessagingCard;
import tm.UniversalProfileButton;
import tm.UniversalProfileDashboard;
import tm.UniversalProfileDashboardMessagingCard;
import tm.UniversalProfileSignOutDialog;
import yv1.AbstractC86175e;
import yv1.C86172b;

/* compiled from: Dashboard.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aC\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0006\u0010\u0015\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a9\u0010\u001d\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001a\u001a\u00020\u00072\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\tH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u0003H\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Ltm/a5;", "dashboard", "", "Ltm/o5;", "debugCards", "Landroidx/compose/ui/Modifier;", "modifier", "", "showSignOutDialog", "Lkotlin/Function1;", "Lyv1/e;", "", "eventCallback", "l", "(Ltm/a5;Ljava/util/List;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltm/oc;", "dialog", "Lge/m1;", "cancel", "Lkotlin/Function0;", "dismiss", "confirm", "confirmCallback", "x", "(Ltm/oc;Lge/m1;Lkotlin/jvm/functions/Function0;Lge/m1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "cards", "shouldBeMoreSpacing", "Ltm/o5$a;", "cardClicked", "u", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltm/n;", "z", "(Ltm/o5;)Ltm/n;", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw1.t */
/* loaded from: classes18.dex */
public final class C30890t {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0253 A[LOOP:0: B:104:0x024d->B:106:0x0253, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c7  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m91993l(@org.jetbrains.annotations.NotNull final tm.UniversalProfileDashboard r28, @org.jetbrains.annotations.NotNull final java.util.List<tm.UniversalProfileDashboardMessagingCard> r29, androidx.compose.p019ui.Modifier r30, final boolean r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super yv1.AbstractC86175e, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw1.C30890t.m91993l(tm.a5, java.util.List, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final String m91994m() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: n */
    public static final Unit m91995n(Function1 function1, UniversalProfileButton.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(C86172b.m270531a(action));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m91996o(UniversalProfileButton universalProfileButton, Function1 function1) {
        List<UniversalProfileButton.Analytic> listM231203a = universalProfileButton.getAction().m231203a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM231203a, 10));
        Iterator<T> it = listM231203a.iterator();
        while (it.hasNext()) {
            arrayList.add(((UniversalProfileButton.Analytic) it.next()).getUniversalProfileAnalyticEvent());
        }
        function1.invoke(new AbstractC86175e.DismissSignOutDialog(arrayList));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m91997p(Function1 function1, UniversalProfileButton universalProfileButton) {
        function1.invoke(new AbstractC86175e.DismissSignOutDialog(null, 1, null));
        function1.invoke(C86172b.m270531a(universalProfileButton.getAction()));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m91998q(Function1 function1, UniversalProfileButton.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(C86172b.m270531a(action));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m91999r(Function1 function1, UniversalProfileDashboardMessagingCard.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(C86172b.m270532b(action));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m92000s(UniversalProfileDashboard universalProfileDashboard, List list, Modifier modifier, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91993l(universalProfileDashboard, list, modifier, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m92001t(UniversalProfileDashboard universalProfileDashboard, Function1 function1) {
        List<UniversalProfileDashboard.Impression> listM230889d = universalProfileDashboard.m230889d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM230889d, 10));
        Iterator<T> it = listM230889d.iterator();
        while (it.hasNext()) {
            arrayList.add(((UniversalProfileDashboard.Impression) it.next()).getUniversalProfileAnalyticEvent());
        }
        function1.invoke(new AbstractC86175e.Analytics(arrayList));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m92002u(final List<UniversalProfileDashboardMessagingCard> list, final boolean z14, final Function1<? super UniversalProfileDashboardMessagingCard.Action, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        float fM48128C5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1673797023);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1673797023, i15, -1, "com.eg.shareduicomponents.customerprofile.dashboard.DashboardCards (Dashboard.kt:163)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(-1244264026);
            for (final UniversalProfileDashboardMessagingCard universalProfileDashboardMessagingCard : list) {
                ProfileStandardMessagingCard profileStandardMessagingCardM92007z = m92007z(universalProfileDashboardMessagingCard);
                AbstractC52073a eVar = (profileStandardMessagingCardM92007z.getHeading() == null || profileStandardMessagingCardM92007z.getMessage().length() <= 0) ? new AbstractC52073a.e(null, null, 0, null, 15, null) : new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null);
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(82888148);
                    interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(82960564);
                    interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
                    interfaceC3048aMo12172C.mo12262r();
                }
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(83086083);
                    fM48128C5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(83143619);
                    fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                }
                AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "DASHBOARD_CARD");
                interfaceC3048aMo12172C.mo12271u(-1244227549);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(universalProfileDashboardMessagingCard);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: gw1.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C30890t.m92003v(function1, universalProfileDashboardMessagingCard);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C88662h0.m278579m(profileStandardMessagingCardM92007z, modifierM15206a, eVar, bVar, interfaceC2006f1M7338a, fM48128C5, (Function0) objMo12199O, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 6) | 48 | (AbstractC52073a.b.f208126f << 9), 0);
                i15 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30890t.m92004w(list, z14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m92003v(Function1 function1, UniversalProfileDashboardMessagingCard universalProfileDashboardMessagingCard) {
        function1.invoke(universalProfileDashboardMessagingCard.getAction());
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m92004w(List list, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92002u(list, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m92005x(UniversalProfileSignOutDialog universalProfileSignOutDialog, EgdsButton egdsButton, final Function0<Unit> function0, EgdsButton egdsButton2, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        final UniversalProfileSignOutDialog universalProfileSignOutDialog2;
        int i15;
        EgdsButton egdsButton3;
        final EgdsButton egdsButton4;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(296456597);
        if ((i14 & 6) == 0) {
            universalProfileSignOutDialog2 = universalProfileSignOutDialog;
            i15 = (interfaceC3048aMo12172C.mo12203Q(universalProfileSignOutDialog2) ? 4 : 2) | i14;
        } else {
            universalProfileSignOutDialog2 = universalProfileSignOutDialog;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            egdsButton3 = egdsButton;
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsButton3) ? 32 : 16;
        } else {
            egdsButton3 = egdsButton;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            egdsButton4 = egdsButton2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsButton4) ? 2048 : 1024;
        } else {
            egdsButton4 = egdsButton2;
        }
        if ((i14 & 24576) == 0) {
            function03 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function03 = function02;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(296456597, i15, -1, "com.eg.shareduicomponents.customerprofile.dashboard.SignOutDialog (Dashboard.kt:141)");
            }
            String title = universalProfileSignOutDialog2.getTitle();
            String description = universalProfileSignOutDialog2.getHeading().getUniversalProfileHeading().getDescription();
            if (description == null) {
                description = "";
            }
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            String primary = egdsButton3.getPrimary();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary == null ? "" : primary, false, function0, 2, null);
            String primary2 = egdsButton4.getPrimary();
            C18450q.m46267d(title, description, enumC46643c, new EGDSDialogButtonAttributes[]{eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(primary2 == null ? "" : primary2, false, function03, 2, null)}, function0, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384 | ((i15 << 6) & 57344));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final EgdsButton egdsButton5 = egdsButton3;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30890t.m92006y(universalProfileSignOutDialog2, egdsButton5, function0, egdsButton4, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m92006y(UniversalProfileSignOutDialog universalProfileSignOutDialog, EgdsButton egdsButton, Function0 function0, EgdsButton egdsButton2, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92005x(universalProfileSignOutDialog, egdsButton, function0, egdsButton2, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final ProfileStandardMessagingCard m92007z(UniversalProfileDashboardMessagingCard universalProfileDashboardMessagingCard) {
        return universalProfileDashboardMessagingCard.getCard().getProfileStandardMessagingCard();
    }
}
