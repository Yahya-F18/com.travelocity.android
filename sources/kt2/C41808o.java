package kt2;

import a60.TripsUITab;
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
import bb3.C6305f;
import iz2.InterfaceC35841c;
import java.util.List;
import java.util.Map;
import k90.TripsUIComments;
import k90.TripsUICommentsAndVotesTabs;
import k90.TripsUICommentsTab;
import k90.TripsUIVotesTab;
import k90.TripsUIVotesTabContent;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt2.C45284a0;
import nt2.C56027d;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: TripsCommentsAndVotes.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0010*\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0018\u0010!\u001a\u00020\u001e*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0018\u0010+\u001a\u00020(*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lk90/y;", "tabs", "Liz2/c;", "forceRefresh", "", "g", "(Lk90/y;Liz2/c;Landroidx/compose/runtime/a;I)V", "Lk90/k0;", "tripsUICommentsTab", "e", "(Lk90/k0;Landroidx/compose/runtime/a;I)V", "Lk90/g2;", "tripsUIVotesTab", "j", "(Lk90/g2;Landroidx/compose/runtime/a;I)V", "", "Lkd3/a;", "s", "(Lk90/y;)Ljava/util/List;", "La60/a;", "r", "(La60/a;)Lkd3/a;", "Lk90/y$b;", "Lke/l;", "m", "(Lk90/y$b;)Lke/l;", "analytics", "Lk90/y$a;", "l", "(Lk90/y$a;)Lke/l;", "Lk90/h2;", "q", "(Lk90/g2;)Lk90/h2;", "votes", "Lk90/g2$b;", "o", "(Lk90/g2$b;)Lke/l;", "Lk90/k0$b;", "n", "(Lk90/k0$b;)Lke/l;", "Lk90/n;", "p", "(Lk90/k0;)Lk90/n;", "comments", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kt2.o */
/* loaded from: classes2.dex */
public final class C41808o {
    /* renamed from: e */
    public static final void m131648e(@NotNull final TripsUICommentsTab tripsUICommentsTab, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUICommentsTab, "tripsUICommentsTab");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1573946466);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUICommentsTab) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1573946466, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.CommentsTab (TripsCommentsAndVotes.kt:60)");
            }
            C45284a0.m143012G(m131659p(tripsUICommentsTab), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kt2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41808o.m131649f(tripsUICommentsTab, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m131649f(TripsUICommentsTab tripsUICommentsTab, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131648e(tripsUICommentsTab, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m131650g(@NotNull final TripsUICommentsAndVotesTabs tabs, @NotNull final InterfaceC35841c forceRefresh, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-610435839);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tabs) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(forceRefresh) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-610435839, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.TripsCommentsAndVotes (TripsCommentsAndVotes.kt:29)");
            }
            interfaceC3048aMo12172C.mo12271u(-840383798);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(1, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a(0, m131656m(tabs.getVotesTab())), TuplesKt.m122991a(1, m131655l(tabs.getCommentsTab())));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "TripsCommentsAndVotesTabs");
            AbstractC40124b.c cVar = AbstractC40124b.c.f156113f;
            List<EGDSTab> listM131662s = m131662s(tabs);
            interfaceC3048aMo12172C.mo12271u(522711166);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(mapM123594n) | interfaceC3048aMo12172C.mo12203Q(forceRefresh);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: kt2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41808o.m131651h(interfaceC74590vM234673a, mapM123594n, interfaceC53449i1, forceRefresh, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C6305f.m27638b(cVar, listM131662s, modifierM15206a, interfaceC53449i1, (Function1) objMo12199O2, interfaceC3048aMo12172C, AbstractC40124b.c.f156115h | 3456, 0);
            if (((Number) interfaceC53449i1.getValue()).intValue() == 0) {
                interfaceC3048aMo12172C.mo12271u(522720914);
                m131653j(tabs.getVotesTab().getTripsUIVotesTab(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(522722843);
                m131648e(tabs.getCommentsTab().getTripsUICommentsTab(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kt2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41808o.m131652i(tabs, forceRefresh, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m131651h(InterfaceC74590v interfaceC74590v, Map map, InterfaceC53449i1 interfaceC53449i1, InterfaceC35841c interfaceC35841c, int i14) {
        C68042r.m213549l(interfaceC74590v, (ClientSideAnalytics) map.get(Integer.valueOf(i14)));
        if (((Number) interfaceC53449i1.getValue()).intValue() == 1) {
            interfaceC35841c.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m131652i(TripsUICommentsAndVotesTabs tripsUICommentsAndVotesTabs, InterfaceC35841c interfaceC35841c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131650g(tripsUICommentsAndVotesTabs, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m131653j(@NotNull final TripsUIVotesTab tripsUIVotesTab, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUIVotesTab, "tripsUIVotesTab");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1324915570);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIVotesTab) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1324915570, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.VotesTab (TripsCommentsAndVotes.kt:67)");
            }
            C56027d.m174824d(m131660q(tripsUIVotesTab), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kt2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41808o.m131654k(tripsUIVotesTab, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m131654k(TripsUIVotesTab tripsUIVotesTab, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131653j(tripsUIVotesTab, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final ClientSideAnalytics m131655l(TripsUICommentsAndVotesTabs.CommentsTab commentsTab) {
        return m131657n(commentsTab.getTripsUICommentsTab().getTab());
    }

    /* renamed from: m */
    public static final ClientSideAnalytics m131656m(TripsUICommentsAndVotesTabs.VotesTab votesTab) {
        return m131658o(votesTab.getTripsUIVotesTab().getTab());
    }

    /* renamed from: n */
    public static final ClientSideAnalytics m131657n(TripsUICommentsTab.Tab tab) {
        return tab.getTripsUITab().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: o */
    public static final ClientSideAnalytics m131658o(TripsUIVotesTab.Tab tab) {
        return tab.getTripsUITab().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: p */
    public static final TripsUIComments m131659p(TripsUICommentsTab tripsUICommentsTab) {
        return tripsUICommentsTab.getContent().getTripsUIComments();
    }

    /* renamed from: q */
    public static final TripsUIVotesTabContent m131660q(TripsUIVotesTab tripsUIVotesTab) {
        return tripsUIVotesTab.getContent().getTripsUIVotesTabContent();
    }

    /* renamed from: r */
    public static final EGDSTab m131661r(TripsUITab tripsUITab) {
        return new EGDSTab(tripsUITab.getName(), false, 2, null);
    }

    /* renamed from: s */
    public static final List<EGDSTab> m131662s(TripsUICommentsAndVotesTabs tripsUICommentsAndVotesTabs) {
        return C41063f.m123530q(m131661r(tripsUICommentsAndVotesTabs.getVotesTab().getTripsUIVotesTab().getTab().getTripsUITab()), m131661r(tripsUICommentsAndVotesTabs.getCommentsTab().getTripsUICommentsTab().getTab().getTripsUITab()));
    }
}
