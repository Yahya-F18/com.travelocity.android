package io2;

import android.content.Context;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import fo2.C27696q;
import fo2.C27697r;
import fo2.C27700u;
import ge.EgdsBasicOption;
import ge.EgdsBasicSelect;
import ge.EgdsHeading;
import io.ably.lib.transport.Defaults;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.um0;
import p433mj.LoyaltyRewardsActivityQuery;
import p479oj.LoyaltyRewardsActivityExpandoPeekFragment;
import p479oj.LoyaltyRewardsActivityItems;
import qq1.C62931l;
import rz2.C66903q;
import sb3.IconData;
import sb3.Option;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import wp1.C80145a;

/* compiled from: RewardsActivityLedger.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aY\u0010\f\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001aI\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a1\u0010\u0018\u001a\u00020\t*\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a+\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b\"\u0010#¨\u0006&²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lmj/a$c;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "refreshDataAction", "Lkotlin/Function1;", "", "", "onLinkClicked", "onBrandFilterUpdated", "r", "(Luz2/d;Landroidx/compose/ui/Modifier;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmj/a$d;", "data", "m", "(Lmj/a$d;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "title", "t", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/q;", "Loj/v0;", "items", "h", "(Landroidx/compose/foundation/layout/q;Loj/v0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lge/v0;", "rewardFilter", "o", "(Lge/v0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lge/v0$c;", "selectOptions", "Lsb3/t;", Defaults.ABLY_VERSION_PARAM, "(Ljava/util/List;)Ljava/util/List;", "", "isListExpanded", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: io2.a1 */
/* loaded from: classes2.dex */
public final class C35189a1 {
    /* renamed from: h */
    public static final void m105299h(final InterfaceC2039q interfaceC2039q, final LoyaltyRewardsActivityItems loyaltyRewardsActivityItems, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<LoyaltyRewardsActivityItems.Record> listM180659b;
        LoyaltyRewardsActivityItems.ShowMorePeek showMorePeek;
        LoyaltyRewardsActivityExpandoPeekFragment loyaltyRewardsActivityExpandoPeekFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-83073543);
        if ((i14 & 48) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsActivityItems) ? 32 : 16) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 145) == 144 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-83073543, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.ActivityLedger (RewardsActivityLedger.kt:128)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(6361786);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            Integer initialVisibleItems = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf((loyaltyRewardsActivityItems == null || (showMorePeek = loyaltyRewardsActivityItems.getShowMorePeek()) == null || (loyaltyRewardsActivityExpandoPeekFragment = showMorePeek.getLoyaltyRewardsActivityExpandoPeekFragment()) == null) ? false : loyaltyRewardsActivityExpandoPeekFragment.getExpanded()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean zM105302k = m105302k(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(6367850);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zM105302k);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O2 == companion.m12453a()) {
                if (m105302k(interfaceC53449i1)) {
                    if (loyaltyRewardsActivityItems != null && (listM180659b = loyaltyRewardsActivityItems.m180659b()) != null) {
                        initialVisibleItems = Integer.valueOf(listM180659b.size());
                    }
                } else if (loyaltyRewardsActivityItems != null) {
                    initialVisibleItems = loyaltyRewardsActivityItems.getInitialVisibleItems();
                }
                interfaceC3048aMo12172C.mo12187I(initialVisibleItems);
                objMo12199O2 = initialVisibleItems;
            }
            interfaceC3048aMo12172C.mo12262r();
            C27696q.m82523q(loyaltyRewardsActivityItems, (Integer) objMo12199O2, function1, interfaceC3048aMo12172C, (i15 & 896) | ((i15 >> 3) & 14));
            if (loyaltyRewardsActivityItems != null) {
                boolean zM105302k2 = m105302k(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12271u(-1641276083);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsActivityItems) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: io2.x0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35189a1.m105300i(loyaltyRewardsActivityItems, interfaceC53449i1, tracking, interfaceC74589u);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27700u.m82545c(loyaltyRewardsActivityItems, zM105302k2, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35189a1.m105301j(interfaceC2039q, loyaltyRewardsActivityItems, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m105300i(LoyaltyRewardsActivityItems loyaltyRewardsActivityItems, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        if (m105302k(interfaceC53449i1)) {
            LoyaltyRewardsActivityItems.ShowLessAnalytics showLessAnalytics = loyaltyRewardsActivityItems.getShowLessAnalytics();
            if (showLessAnalytics != null) {
                C80145a.m253205d(C80145a.f331080a, showLessAnalytics.getPayload(), interfaceC74590v, interfaceC74589u, showLessAnalytics.getEventName(), showLessAnalytics.getEventVersion(), null, 32, null);
            }
        } else {
            LoyaltyRewardsActivityItems.ShowMoreAnalytics showMoreAnalytics = loyaltyRewardsActivityItems.getShowMoreAnalytics();
            if (showMoreAnalytics != null) {
                C80145a.m253205d(C80145a.f331080a, showMoreAnalytics.getPayload(), interfaceC74590v, interfaceC74589u, showMoreAnalytics.getEventName(), showMoreAnalytics.getEventVersion(), null, 32, null);
            }
        }
        m105303l(interfaceC53449i1, !m105302k(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m105301j(InterfaceC2039q interfaceC2039q, LoyaltyRewardsActivityItems loyaltyRewardsActivityItems, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105299h(interfaceC2039q, loyaltyRewardsActivityItems, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final boolean m105302k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final void m105303l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105304m(p433mj.LoyaltyRewardsActivityQuery.LoyaltyRewardsActivity r16, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r17, androidx.compose.p019ui.Modifier r18, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io2.C35189a1.m105304m(mj.a$d, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m105305n(LoyaltyRewardsActivityQuery.LoyaltyRewardsActivity loyaltyRewardsActivity, Function1 function1, Modifier modifier, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105304m(loyaltyRewardsActivity, function1, modifier, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m105306o(final EgdsBasicSelect egdsBasicSelect, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(459843759);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsBasicSelect) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            int i16 = -1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(459843759, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsActivityBrandFilter (RewardsActivityLedger.kt:186)");
            }
            List<EgdsBasicSelect.Option> listM88343g = egdsBasicSelect.m88343g();
            interfaceC3048aMo12172C.mo12271u(1538272558);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM88343g);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m105313v(listM88343g);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            List list = (List) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Iterator<EgdsBasicSelect.Option> it = listM88343g.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                EgdsBasicOption egdsBasicOption = it.next().getEgdsBasicOption();
                if (egdsBasicOption != null ? Intrinsics.m123810e(egdsBasicOption.getSelected(), Boolean.TRUE) : false) {
                    i16 = i17;
                    break;
                }
                i17++;
            }
            int iM123969g = C41123b.m123969g(0, i16);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            EgdsBasicSelect.Icon icon = egdsBasicSelect.getIcon();
            interfaceC3048aMo12172C.mo12271u(1020927884);
            IconData iconDataM82542a = icon == null ? null : C27697r.m82542a(icon, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            interfaceC3048aMo12172C.mo12262r();
            Option option = (Option) CollectionsKt.m123365x0(list, iM123969g);
            boolean z14 = !egdsBasicSelect.getDisabled();
            String errorMessage = egdsBasicSelect.getErrorMessage();
            if (errorMessage == null) {
                errorMessage = "";
            }
            String str = errorMessage;
            String label = egdsBasicSelect.getLabel();
            boolean readOnly = egdsBasicSelect.getReadOnly();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "RewardsActivityBrandFilter");
            interfaceC3048aMo12172C.mo12271u(1020945386);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1020938173);
            boolean z15 = (i15 & 112) == 32;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: io2.v0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35189a1.m105307p(function1, (Option) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75354a.m236218b(list, option, (Function1) objMo12199O3, interfaceC53449i1, modifierM15206a, null, label, null, iconDataM82542a, false, str, readOnly, z14, null, interfaceC3048a2, (IconData.f272847d << 24) | 27648, 0, 8864);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35189a1.m105308q(egdsBasicSelect, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m105307p(Function1 function1, Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        function1.invoke(option.getIdentifier());
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m105308q(EgdsBasicSelect egdsBasicSelect, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105306o(egdsBasicSelect, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0146  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105309r(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p433mj.LoyaltyRewardsActivityQuery.Data> r13, androidx.compose.p019ui.Modifier r14, iz2.InterfaceC35841c r15, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io2.C35189a1.m105309r(uz2.d, androidx.compose.ui.Modifier, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m105310s(AbstractC76863d abstractC76863d, Modifier modifier, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105309r(abstractC76863d, modifier, interfaceC35841c, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m105311t(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1905338111);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1905338111, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsActivityTitle (RewardsActivityLedger.kt:115)");
            }
            C62931l.m195906b(null, new EgdsHeading(str, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 29);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35189a1.m105312u(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m105312u(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105311t(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final List<Option> m105313v(List<EgdsBasicSelect.Option> list) {
        List<EgdsBasicSelect.Option> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (EgdsBasicSelect.Option option : list2) {
            EgdsBasicOption egdsBasicOption = option.getEgdsBasicOption();
            String label = egdsBasicOption != null ? egdsBasicOption.getLabel() : null;
            String str = "";
            if (label == null) {
                label = "";
            }
            EgdsBasicOption egdsBasicOption2 = option.getEgdsBasicOption();
            String value = egdsBasicOption2 != null ? egdsBasicOption2.getValue() : null;
            if (value != null) {
                str = value;
            }
            arrayList.add(new Option(label, str));
        }
        return CollectionsKt.m123352q1(arrayList);
    }
}
