package xs1;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p473od.SocialConnectionsHubAcceptedSection;
import p473od.SocialConnectionsViewProfileAction;
import p658v0.C76975c;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import xs1.C83919i0;

/* compiled from: OneGraphConnectionsCard.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a:\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lod/n;", "socialConnectionsHubPotentialSection", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "token", "", "connectionCallBack", "g", "(Lod/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lod/n$e;", "items", "d", "(Lod/n$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "connections_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xs1.i0 */
/* loaded from: classes18.dex */
public final class C83919i0 {

    /* compiled from: OneGraphConnectionsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.i0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SocialConnectionsHubAcceptedSection f346220d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f346221e;

        /* compiled from: OneGraphConnectionsCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xs1.i0$a$a, reason: collision with other inner class name */
        public static final class C90317a implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SocialConnectionsHubAcceptedSection f346222d;

            /* renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f346223e;

            /* JADX WARN: Multi-variable type inference failed */
            public C90317a(SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection, Function1<? super String, Unit> function1) {
                this.f346222d = socialConnectionsHubAcceptedSection;
                this.f346223e = function1;
            }

            /* renamed from: a */
            public final void m264175a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 48) == 0) {
                    i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1305230980, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphConnectionsCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OneGraphConnectionsCard.kt:65)");
                }
                if (!this.f346222d.m178727b().isEmpty()) {
                    C83919i0.m264167d(this.f346222d.m178727b().get(i14), this.f346223e, interfaceC3048a, 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m264175a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection, Function1<? super String, Unit> function1) {
            this.f346220d = socialConnectionsHubAcceptedSection;
            this.f346221e = function1;
        }

        /* renamed from: h */
        public static final Unit m264173h(SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection, Function1 function1, InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            InterfaceC2252x.m8446e(LazyRow, socialConnectionsHubAcceptedSection.m178727b().size(), null, null, C76975c.m241306c(1305230980, true, new C90317a(socialConnectionsHubAcceptedSection, function1)), 6, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m264174g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2073208049, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphConnectionsCard.<anonymous> (OneGraphConnectionsCard.kt:43)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifierM7573h, c18518c.m48144E5(interfaceC3048a, i15)), "oneGraphSocialConnectionPotentialSectionColumn");
            final SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection = this.f346220d;
            final Function1<String, Unit> function1 = this.f346221e;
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
            interfaceC3048a.mo12271u(-2029057760);
            C18465v0.m46468a(socialConnectionsHubAcceptedSection.getHeading(), new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.e.f208129f << 3, 60);
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), interfaceC3048a, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "oneGraphCollectionCardLazyList");
            InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(0.0f, 0.0f, 3, null);
            interfaceC3048a.mo12271u(-2029037938);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(socialConnectionsHubAcceptedSection) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xs1.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83919i0.a.m264173h(socialConnectionsHubAcceptedSection, function1, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7740b(modifierM15206a2, null, interfaceC2006f1M7340c, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 390, Constants.SWIPE_THRESHOLD_VELOCITY);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m264174g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m264167d(@NotNull final SocialConnectionsHubAcceptedSection.Item items, @NotNull final Function1<? super String, Unit> connectionCallBack, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(connectionCallBack, "connectionCallBack");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-231094057);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(items) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(connectionCallBack) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-231094057, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.CollectionCardItem (OneGraphConnectionsCard.kt:77)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "collectionCardItem");
            interfaceC3048aMo12172C.mo12271u(77326220);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(items);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xs1.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83919i0.m264168e(items, connectionCallBack);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            String text = items.getEgdsAvatar().getText();
            interfaceC3048aMo12172C.mo12271u(463478128);
            if (text != null) {
                C18407a.m45697b(new AbstractC75423c.c(text), EnumC75422b.f305396l, C3519q2.m15206a(companion, "collectionCardItemAvatar"), false, interfaceC3048aMo12172C, 432, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C1998d1.m7350m(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 1, null), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(items.getFirstName(), new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(companion, "oneGraphFirstNameView"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83919i0.m264169f(items, connectionCallBack, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m264168e(SocialConnectionsHubAcceptedSection.Item item, Function1 function1) {
        SocialConnectionsViewProfileAction socialConnectionsViewProfileAction;
        String userToken;
        SocialConnectionsHubAcceptedSection.Action action = item.getAction();
        if (action != null && (socialConnectionsViewProfileAction = action.getSocialConnectionsViewProfileAction()) != null && (userToken = socialConnectionsViewProfileAction.getUserToken()) != null) {
            function1.invoke(userToken);
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m264169f(SocialConnectionsHubAcceptedSection.Item item, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264167d(item, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m264170g(final SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection, @NotNull final Function1<? super String, Unit> connectionCallBack, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<SocialConnectionsHubAcceptedSection.Item> listM178727b;
        Intrinsics.checkNotNullParameter(connectionCallBack, "connectionCallBack");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1527174339);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(socialConnectionsHubAcceptedSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(connectionCallBack) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1527174339, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphConnectionsCard (OneGraphConnectionsCard.kt:33)");
            }
            if (socialConnectionsHubAcceptedSection != null && (listM178727b = socialConnectionsHubAcceptedSection.m178727b()) != null && (!listM178727b.isEmpty())) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-2073208049, true, new a(socialConnectionsHubAcceptedSection, connectionCallBack), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "oneGraphSocialConnectionPotentialSectionCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
                C2049t1.m7612a(C3519q2.m15206a(C1998d1.m7348k(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), "oneGraphCollectionCardPaddingAfterItems"), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83919i0.m264171h(socialConnectionsHubAcceptedSection, connectionCallBack, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m264171h(SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264170g(socialConnectionsHubAcceptedSection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
