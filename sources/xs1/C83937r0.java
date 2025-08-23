package xs1;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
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
import md0.ti3;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p473od.SendRequestAction;
import p473od.SocialConnectionsHubPotentialSection;
import p658v0.C76975c;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import ws2.C80830a;

/* compiled from: OneGraphPeopleYouMayKnowCard.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\u000b\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u000026\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aQ\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r26\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lod/o0;", "socialConnectionsHubPotentialSection", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lmd0/ti3;", "type", "", "callBack", "d", "(Lod/o0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lod/o0$g;", "item", PhoneLaunchActivity.TAG, "(Lod/o0$g;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "connections_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xs1.r0 */
/* loaded from: classes18.dex */
public final class C83937r0 {

    /* compiled from: OneGraphPeopleYouMayKnowCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.r0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SocialConnectionsHubPotentialSection f346283d;

        /* renamed from: e */
        public final /* synthetic */ Function2<String, ti3, Unit> f346284e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection, Function2<? super String, ? super ti3, Unit> function2) {
            this.f346283d = socialConnectionsHubPotentialSection;
            this.f346284e = function2;
        }

        /* renamed from: a */
        public final void m264195a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1941486857, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphPeopleYouMayKnowCollectionCard.<anonymous> (OneGraphPeopleYouMayKnowCard.kt:49)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048a, i15)), "oneGraphPeopleYouMayKnowColumn");
            SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection = this.f346283d;
            Function2<String, ti3, Unit> function2 = this.f346284e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            String heading = socialConnectionsHubPotentialSection != null ? socialConnectionsHubPotentialSection.getHeading() : null;
            interfaceC3048a.mo12271u(315883662);
            if (heading != null) {
                C18465v0.m46468a(heading, new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion, "oneGraphPeopleYouMayKnowHeading"), 0, 0, null, interfaceC3048a, (AbstractC52073a.e.f208129f << 3) | 384, 56);
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(315902003);
            Iterator<T> it = socialConnectionsHubPotentialSection.m178756b().iterator();
            while (it.hasNext()) {
                C83937r0.m264192f((SocialConnectionsHubPotentialSection.Item) it.next(), function2, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m264195a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m264190d(final SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection, @NotNull final Function2<? super String, ? super ti3, Unit> callBack, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<SocialConnectionsHubPotentialSection.Item> listM178756b;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1308877867);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(socialConnectionsHubPotentialSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(callBack) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1308877867, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphPeopleYouMayKnowCollectionCard (OneGraphPeopleYouMayKnowCard.kt:41)");
            }
            if (socialConnectionsHubPotentialSection != null && (listM178756b = socialConnectionsHubPotentialSection.m178756b()) != null && (!listM178756b.isEmpty())) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1941486857, true, new a(socialConnectionsHubPotentialSection, callBack), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "oneGraphPeopleYouMayKnowCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
                C2049t1.m7612a(C1998d1.m7348k(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83937r0.m264191e(socialConnectionsHubPotentialSection, callBack, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m264191e(SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264190d(socialConnectionsHubPotentialSection, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* renamed from: f */
    public static final void m264192f(final SocialConnectionsHubPotentialSection.Item item, @NotNull final Function2<? super String, ? super ti3, Unit> callBack, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        String str;
        C18518c c18518c;
        ?? r24;
        int i16;
        int i17;
        SocialConnectionsHubPotentialSection.ConnectButton connectButton;
        SocialConnectionsHubPotentialSection.Pill pill;
        SocialConnectionsHubPotentialSection.User user;
        SocialConnectionsHubPotentialSection.User user2;
        SocialConnectionsHubPotentialSection.EgdsAvatar egdsAvatar;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(114284065);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(callBack) ? 32 : 16;
        }
        int i18 = i15;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(114284065, i18, -1, "com.eg.shareduicomponents.connections.onegraphconnection.PeopleYouMayKnowCollectionCardItem (OneGraphPeopleYouMayKnowCard.kt:72)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "oneGraphPeopleYouMayKnowRow");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String text = (item == null || (user2 = item.getUser()) == null || (egdsAvatar = user2.getEgdsAvatar()) == null) ? null : egdsAvatar.getText();
            interfaceC3048aMo12172C.mo12271u(1146914258);
            if (text == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                str = null;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                str = null;
                C18407a.m45697b(new AbstractC75423c.c(text), EnumC75422b.f305396l, null, false, interfaceC3048a2, 48, 12);
            }
            interfaceC3048a2.mo12262r();
            C18518c c18518c2 = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            C2049t1.m7612a(C1998d1.m7350m(companion, c18518c2.m48112A5(interfaceC3048a2, i19), 0.0f, 2, str), interfaceC3048a2, 0);
            String firstName = (item == null || (user = item.getUser()) == null) ? str : user.getFirstName();
            interfaceC3048a2.mo12271u(1146921103);
            if (firstName == null) {
                c18518c = c18518c2;
                r24 = 0;
                i16 = i18;
                i17 = i19;
            } else {
                AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99530f(), null, 10, null);
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
                companion = companion;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                c18518c = c18518c2;
                r24 = 0;
                i16 = i18;
                i17 = i19;
                C18465v0.m46468a(firstName, bVar, modifierM7538e, 0, 0, null, interfaceC3048a3, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            String primary = (item == null || (connectButton = item.getConnectButton()) == null || (pill = connectButton.getPill()) == null) ? null : pill.getPrimary();
            interfaceC3048a2.mo12271u(1146930329);
            if (primary != null) {
                AbstractC52073a.b bVar2 = new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null);
                Modifier modifierM7349l = C1998d1.m7349l(BorderKt.m6643e(companion, C1962k.m7183a(C42759h.m134762p(1), Color.INSTANCE.m13134d()), C2329e.m8720d(C42759h.m134762p(30))), c18518c.m48120B5(interfaceC3048a2, i17), c18518c.m48112A5(interfaceC3048a2, i17));
                interfaceC3048a2.mo12271u(178603068);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(item) | interfaceC3048a2.mo12203Q(interfaceC74590vM234673a) | ((i16 & 112) != 32 ? r24 : true);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: xs1.p0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83937r0.m264193g(item, interfaceC74590vM234673a, callBack);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                C18465v0.m46468a(primary, bVar2, C3519q2.m15206a(C2258n.m8471d(modifierM7349l, false, null, null, (Function0) objMo12199O, 7, null), "oneGraphPeopleYpuMayKnowConnectButton"), 0, 0, null, interfaceC3048a4, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048a2 = interfaceC3048a4;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a2, i17), 0.0f, 0.0f, 13, null), interfaceC3048a2, r24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83937r0.m264194h(item, callBack, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m264193g(SocialConnectionsHubPotentialSection.Item item, InterfaceC74590v interfaceC74590v, Function2 function2) {
        SendRequestAction sendRequestAction;
        String userToken;
        SendRequestAction sendRequestAction2;
        List<SendRequestAction.Analytic> listM178704a;
        SocialConnectionsHubPotentialSection.Action action = item.getConnectButton().getAction();
        if (action != null && (sendRequestAction2 = action.getSendRequestAction()) != null && (listM178704a = sendRequestAction2.m178704a()) != null) {
            Iterator<T> it = listM178704a.iterator();
            while (it.hasNext()) {
                C80830a.m255757f(interfaceC74590v, (SendRequestAction.Analytic) it.next(), null, 2, null);
            }
        }
        SocialConnectionsHubPotentialSection.Action action2 = item.getConnectButton().getAction();
        if (action2 != null && (sendRequestAction = action2.getSendRequestAction()) != null && (userToken = sendRequestAction.getUserToken()) != null) {
            function2.invoke(userToken, ti3.f201567j);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m264194h(SocialConnectionsHubPotentialSection.Item item, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264192f(item, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
