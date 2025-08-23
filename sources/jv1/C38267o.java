package jv1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import re.CreditCardRewardsActivityHistoryExpando;
import re.CreditCardRewardsActivityItems;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: RewardsActivityItems.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aE\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00050\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013²\u0006\u000e\u0010\t\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lre/cq$a;", "items", "", "i", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "", "isExpanded", "Lre/pp;", "history", "Lkotlin/Function2;", "Lke/l;", "onClick", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;ZLre/pp;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "n", "(Landroidx/compose/runtime/a;I)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jv1.o */
/* loaded from: classes18.dex */
public final class C38267o {

    /* compiled from: RewardsActivityItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jv1.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardRewardsActivityHistoryExpando f147898d;

        public a(CreditCardRewardsActivityHistoryExpando creditCardRewardsActivityHistoryExpando) {
            this.f147898d = creditCardRewardsActivityHistoryExpando;
        }

        /* renamed from: a */
        public final void m114559a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1264430832, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.activity.items.RewardsActivityItem.<anonymous> (RewardsActivityItems.kt:81)");
            }
            C38261i.m114538d(null, this.f147898d.getValue().getCreditCardRewardsActivityIconText(), this.f147898d.getTitle(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), interfaceC3048a, AbstractC52073a.c.f208127f << 9, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m114559a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RewardsActivityItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jv1.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardRewardsActivityHistoryExpando f147899d;

        public b(CreditCardRewardsActivityHistoryExpando creditCardRewardsActivityHistoryExpando) {
            this.f147899d = creditCardRewardsActivityHistoryExpando;
        }

        /* renamed from: a */
        public final void m114560a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1684782257, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.activity.items.RewardsActivityItem.<anonymous> (RewardsActivityItems.kt:90)");
            }
            C38257e.m114527e(null, this.f147899d, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m114560a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m114549f(Modifier modifier, final boolean z14, final CreditCardRewardsActivityHistoryExpando creditCardRewardsActivityHistoryExpando, final Function2<? super Boolean, ? super ClientSideAnalytics, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1334817037);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(creditCardRewardsActivityHistoryExpando) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1334817037, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.activity.items.RewardsActivityItem (RewardsActivityItems.kt:72)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "rewardsActivityItem");
            boolean zIsEmpty = creditCardRewardsActivityHistoryExpando.m202368b().isEmpty();
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1264430832, true, new a(creditCardRewardsActivityHistoryExpando), interfaceC3048aMo12172C, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-1684782257, true, new b(creditCardRewardsActivityHistoryExpando), interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12271u(-187043589);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(creditCardRewardsActivityHistoryExpando) | ((i16 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jv1.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38267o.m114551h(creditCardRewardsActivityHistoryExpando, function2, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18460t.m46397a(C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, z14, (Function1) objMo12199O)), modifierM15206a, false, false, zIsEmpty, interfaceC3048aMo12172C, 3456, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38267o.m114550g(modifier2, z14, creditCardRewardsActivityHistoryExpando, function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m114550g(Modifier modifier, boolean z14, CreditCardRewardsActivityHistoryExpando creditCardRewardsActivityHistoryExpando, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114549f(modifier, z14, creditCardRewardsActivityHistoryExpando, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m114551h(CreditCardRewardsActivityHistoryExpando creditCardRewardsActivityHistoryExpando, Function2 function2, boolean z14) {
        CreditCardRewardsActivityHistoryExpando.ExpandAnalytics expandAnalytics;
        ClientSideAnalytics clientSideAnalytics = null;
        if (z14 && (expandAnalytics = creditCardRewardsActivityHistoryExpando.getExpandAnalytics()) != null) {
            clientSideAnalytics = expandAnalytics.getClientSideAnalytics();
        }
        function2.invoke(Boolean.valueOf(z14), clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m114552i(Modifier modifier, @NotNull final List<CreditCardRewardsActivityItems.Item> items, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2059442563);
        int i17 = i15 & 1;
        int i18 = 2;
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(items) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2059442563, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.activity.items.RewardsActivityItems (RewardsActivityItems.kt:31)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            InterfaceC53489r2 interfaceC53489r2 = null;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(modifier3, null, false, 3, null), "rewardsActivityItems");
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
            interfaceC3048aMo12172C.mo12271u(1403930062);
            int i19 = 0;
            for (Object obj : items) {
                int i24 = i19 + 1;
                if (i19 < 0) {
                    C41063f.m123537x();
                }
                CreditCardRewardsActivityHistoryExpando creditCardRewardsActivityHistoryExpando = ((CreditCardRewardsActivityItems.Item) obj).getCreditCardRewardsActivityHistoryExpando();
                interfaceC3048aMo12172C.mo12271u(885080281);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, interfaceC53489r2, i18, interfaceC53489r2);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i25 = C18518c.f60318b;
                float fM48120B5 = c18518c.m48120B5(interfaceC3048aMo12172C, i25);
                interfaceC3048aMo12172C.mo12271u(1403939636);
                float fM48112A5 = i19 == C41063f.m123529p(items) ? c18518c.m48112A5(interfaceC3048aMo12172C, i25) : C42759h.m134762p(0);
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, 0.0f, fM48120B5, fM48112A5, 3, null);
                boolean zM114553j = m114553j(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12271u(885095289);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function2() { // from class: jv1.j
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return C38267o.m114555l(tracking, interfaceC53449i1, ((Boolean) obj2).booleanValue(), (ClientSideAnalytics) obj3);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i26 = i19;
                m114549f(modifierM7352o, zM114553j, creditCardRewardsActivityHistoryExpando, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12271u(1403953395);
                if (i26 != C41063f.m123529p(items)) {
                    m114557n(interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                i19 = i24;
                i18 = 2;
                interfaceC53489r2 = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C38267o.m114556m(modifier3, items, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final boolean m114553j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m114554k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final Unit m114555l(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, boolean z14, ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        m114554k(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m114556m(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114552i(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m114557n(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1755996519);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1755996519, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.activity.items.RewardsActivityItemsDivider (RewardsActivityItems.kt:109)");
            }
            C18452r.m46347a(C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "rewardsActivityItemsDivider"), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38267o.m114558o(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m114558o(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114557n(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
