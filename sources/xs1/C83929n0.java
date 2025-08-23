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
import p473od.AcceptConnectionAction;
import p473od.DeclineConnectionAction;
import p473od.SocialConnectionsHubPendingSection;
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

/* compiled from: OneGraphPendingRequestConnectionCard.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\u000b\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u000026\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aO\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r26\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lod/z;", "socialConnectionsHubPendingSection", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lmd0/ti3;", "type", "", "callBack", "e", "(Lod/z;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lod/z$j;", "items", "g", "(Lod/z$j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "connections_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xs1.n0 */
/* loaded from: classes18.dex */
public final class C83929n0 {

    /* compiled from: OneGraphPendingRequestConnectionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.n0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SocialConnectionsHubPendingSection f346255d;

        /* renamed from: e */
        public final /* synthetic */ Function2<String, ti3, Unit> f346256e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SocialConnectionsHubPendingSection socialConnectionsHubPendingSection, Function2<? super String, ? super ti3, Unit> function2) {
            this.f346255d = socialConnectionsHubPendingSection;
            this.f346256e = function2;
        }

        /* renamed from: a */
        public final void m264186a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(28148804, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphPendingRequestConnectionCard.<anonymous> (OneGraphPendingRequestConnectionCard.kt:52)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048a, i15)), "oneGraphPendingRequestCollectionColumn");
            SocialConnectionsHubPendingSection socialConnectionsHubPendingSection = this.f346255d;
            Function2<String, ti3, Unit> function2 = this.f346256e;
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
            interfaceC3048a.mo12271u(-1159655102);
            C18465v0.m46468a(socialConnectionsHubPendingSection.getHeading(), new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion, "oneGraphPendingRequestCollectionHeading"), 0, 0, null, interfaceC3048a, (AbstractC52073a.e.f208129f << 3) | 384, 56);
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-1159634974);
            Iterator<T> it = socialConnectionsHubPendingSection.m178880b().iterator();
            while (it.hasNext()) {
                C83929n0.m264182g((SocialConnectionsHubPendingSection.Item) it.next(), function2, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m264186a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m264180e(final SocialConnectionsHubPendingSection socialConnectionsHubPendingSection, @NotNull final Function2<? super String, ? super ti3, Unit> callBack, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<SocialConnectionsHubPendingSection.Item> listM178880b;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1639146224);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(socialConnectionsHubPendingSection) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1639146224, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphPendingRequestConnectionCard (OneGraphPendingRequestConnectionCard.kt:42)");
            }
            if (socialConnectionsHubPendingSection != null && (listM178880b = socialConnectionsHubPendingSection.m178880b()) != null && (!listM178880b.isEmpty())) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(28148804, true, new a(socialConnectionsHubPendingSection, callBack), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "oneGraphPendingRequestCollectionCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
                C2049t1.m7612a(C3519q2.m15206a(C1998d1.m7348k(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), "OneGraphPendingRequestCollectionCardSpacer"), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83929n0.m264181f(socialConnectionsHubPendingSection, callBack, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m264181f(SocialConnectionsHubPendingSection socialConnectionsHubPendingSection, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264180e(socialConnectionsHubPendingSection, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m264182g(@NotNull final SocialConnectionsHubPendingSection.Item items, @NotNull final Function2<? super String, ? super ti3, Unit> callBack, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object obj;
        int i16;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1547420698);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(items) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(callBack) ? 32 : 16;
        }
        int i17 = i15;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1547420698, i17, -1, "com.eg.shareduicomponents.connections.onegraphconnection.PendingCollectionCardItem (OneGraphPendingRequestConnectionCard.kt:79)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "oneGraphPendingRequestCollectionItemRow");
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
            String text = items.getRequestedFrom().getEgdsAvatar().getText();
            interfaceC3048aMo12172C.mo12271u(-957163669);
            if (text == null) {
                obj = null;
            } else {
                obj = null;
                C18407a.m45697b(new AbstractC75423c.c(text), EnumC75422b.f305396l, null, false, interfaceC3048aMo12172C, 48, 12);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C1998d1.m7350m(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, 2, obj), interfaceC3048aMo12172C, 0);
            String firstName = items.getRequestedFrom().getFirstName();
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99530f(), null, 10, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), "OneGraphPendingRequestCollectionItemFirstName");
            int i19 = AbstractC52073a.b.f208126f;
            C18465v0.m46468a(firstName, bVar, modifierM15206a2, 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 56);
            String primary = items.getAcceptButton().getPill().getPrimary();
            interfaceC3048aMo12172C.mo12271u(-957144898);
            if (primary != null) {
                AbstractC52073a.b bVar2 = new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null);
                Modifier modifierM6643e = BorderKt.m6643e(companion, C1962k.m7183a(C42759h.m134762p(1), Color.INSTANCE.m13134d()), C2329e.m8720d(C42759h.m134762p(30)));
                interfaceC3048aMo12172C.mo12271u(1844143935);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(items) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i17 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: xs1.k0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83929n0.m264184i(items, callBack, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(primary, bVar2, C3519q2.m15206a(C1998d1.m7349l(C2258n.m8471d(modifierM6643e, false, null, null, (Function0) objMo12199O, 7, null), c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48112A5(interfaceC3048aMo12172C, i18)), "acceptButton"), 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C1998d1.m7350m(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, 2, null), interfaceC3048aMo12172C, 0);
            String primary2 = items.getDenyButton().getPill().getPrimary();
            interfaceC3048aMo12172C.mo12271u(-957111685);
            if (primary2 == null) {
                i16 = 0;
            } else {
                AbstractC52073a.b bVar3 = new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null);
                Modifier modifierM6643e2 = BorderKt.m6643e(companion, C1962k.m7183a(C42759h.m134762p(1), Color.INSTANCE.m13134d()), C2329e.m8720d(C42759h.m134762p(30)));
                interfaceC3048aMo12172C.mo12271u(1844178297);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(items) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i17 & 112) == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: xs1.l0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83929n0.m264183h(items, callBack, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = 0;
                C18465v0.m46468a(primary2, bVar3, C3519q2.m15206a(C1998d1.m7349l(C2258n.m8471d(modifierM6643e2, false, null, null, (Function0) objMo12199O2, 7, null), c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48112A5(interfaceC3048aMo12172C, i18)), "denyButton"), 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C83929n0.m264185j(items, callBack, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m264183h(SocialConnectionsHubPendingSection.Item item, Function2 function2, InterfaceC74590v interfaceC74590v) {
        DeclineConnectionAction declineConnectionAction;
        String userToken;
        SocialConnectionsHubPendingSection.Action1 action = item.getDenyButton().getAction();
        if (action != null && (declineConnectionAction = action.getDeclineConnectionAction()) != null && (userToken = declineConnectionAction.getUserToken()) != null) {
            Iterator<T> it = item.getDenyButton().getAction().getDeclineConnectionAction().m178630a().iterator();
            while (it.hasNext()) {
                C80830a.m255755d(interfaceC74590v, (DeclineConnectionAction.Analytic) it.next(), null, 2, null);
            }
            function2.invoke(userToken, ti3.f201565h);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m264184i(SocialConnectionsHubPendingSection.Item item, Function2 function2, InterfaceC74590v interfaceC74590v) {
        AcceptConnectionAction acceptConnectionAction;
        String userToken;
        SocialConnectionsHubPendingSection.Action action = item.getAcceptButton().getAction();
        if (action != null && (acceptConnectionAction = action.getAcceptConnectionAction()) != null && (userToken = acceptConnectionAction.getUserToken()) != null) {
            Iterator<T> it = item.getAcceptButton().getAction().getAcceptConnectionAction().m178598a().iterator();
            while (it.hasNext()) {
                C80830a.m255753b(interfaceC74590v, (AcceptConnectionAction.Analytic) it.next(), null, 2, null);
            }
            function2.invoke(userToken, ti3.f201564g);
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m264185j(SocialConnectionsHubPendingSection.Item item, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264182g(item, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
