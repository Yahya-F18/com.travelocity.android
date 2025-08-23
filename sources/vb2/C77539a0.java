package vb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ly.LodgingPriceInsightTrackingAction;
import ly.LodgingPriceInsightTrackingView;
import ly.LodgingPriceInsightsTrackingToast;
import md0.m22;
import md0.n22;
import md0.p32;
import md0.r22;
import org.jetbrains.annotations.NotNull;
import p363jy.PriceTrackingHeaderQuery;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: LodgingPriceAlertsExtensions.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b0\b*\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\b*\u00020\u0004¢\u0006\u0004\b\u001a\u0010\r\u001a#\u0010\u001c\u001a\u0004\u0018\u00010\u0011*\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0018*\u0004\u0018\u00010\t¢\u0006\u0004\b\u001e\u0010\u001f\u001aG\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020#0\"*\u001c\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b\u0018\u00010\b2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Ljy/c$b;", "Lvb2/k1;", "j", "(Ljy/c$b;)Lvb2/k1;", "Lly/g;", "Lvb2/l1;", "i", "(Lly/g;)Lvb2/l1;", "", "Lmd0/r22;", "Lmd0/n22;", "Lvb2/a;", "b", "(Lly/g;)Ljava/util/Map;", "", "Lly/g$a;", "mutationType", "Lly/a;", "d", "(Ljava/util/List;Lmd0/r22;)Lly/a;", "toastType", "Lke/n;", PhoneLaunchActivity.TAG, "(Lly/a;Lmd0/n22;)Lke/n;", "Lmd0/p32;", "Lvb2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "subscriptionStatus", "e", "(Ljava/util/List;Lmd0/p32;)Lly/a;", "k", "(Lmd0/r22;)Lmd0/p32;", "Ltz2/v;", "tracking", "Lkotlin/Function2;", "", "g", "(Ljava/util/Map;Ltz2/v;)Lkotlin/jvm/functions/Function2;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb2.a0 */
/* loaded from: classes19.dex */
public final class C77539a0 {

    /* compiled from: LodgingPriceAlertsExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vb2.a0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f316184a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f316185b;

        static {
            int[] iArr = new int[r22.values().length];
            try {
                iArr[r22.f198895g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r22.f198896h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r22.f198897i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[r22.f198898j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f316184a = iArr;
            int[] iArr2 = new int[p32.values().length];
            try {
                iArr2[p32.f197466g.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[p32.f197468i.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f316185b = iArr2;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Map<r22, Map<n22, AlertMessageAnalytics>> m243277b(@NotNull LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView) {
        LodgingPriceInsightTrackingAction lodgingPriceInsightTrackingActionM243279d;
        Intrinsics.checkNotNullParameter(lodgingPriceInsightTrackingView, "<this>");
        r22[] r22VarArrM156558c = r22.INSTANCE.m156558c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(r22VarArrM156558c.length), 16));
        for (r22 r22Var : r22VarArrM156558c) {
            n22[] n22VarArrM154200c = n22.INSTANCE.m154200c();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(n22VarArrM154200c.length), 16));
            for (n22 n22Var : n22VarArrM154200c) {
                List<LodgingPriceInsightTrackingView.Action> listM143580a = lodgingPriceInsightTrackingView.m143580a();
                linkedHashMap2.put(n22Var, new AlertMessageAnalytics((listM143580a == null || (lodgingPriceInsightTrackingActionM243279d = m243279d(listM143580a, r22Var)) == null) ? null : m243281f(lodgingPriceInsightTrackingActionM243279d, n22Var)));
            }
            linkedHashMap.put(r22Var, linkedHashMap2);
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: c */
    public static final Map<p32, BellIconAnalytics> m243278c(@NotNull LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView) {
        LodgingPriceInsightTrackingAction lodgingPriceInsightTrackingActionM243280e;
        LodgingPriceInsightTrackingAction.PriceTrackingButton priceTrackingButton;
        UiPrimaryButton uiPrimaryButton;
        UiPrimaryButton.Analytics1 analytics;
        LodgingPriceInsightTrackingAction lodgingPriceInsightTrackingActionM243280e2;
        LodgingPriceInsightTrackingAction.ImpressionAnalytics impressionAnalytics;
        Intrinsics.checkNotNullParameter(lodgingPriceInsightTrackingView, "<this>");
        p32[] p32VarArrM155387c = p32.INSTANCE.m155387c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(p32VarArrM155387c.length), 16));
        for (p32 p32Var : p32VarArrM155387c) {
            List<LodgingPriceInsightTrackingView.Action> listM143580a = lodgingPriceInsightTrackingView.m143580a();
            ClientSideAnalytics clientSideAnalytics = null;
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = (listM143580a == null || (lodgingPriceInsightTrackingActionM243280e2 = m243280e(listM143580a, p32Var)) == null || (impressionAnalytics = lodgingPriceInsightTrackingActionM243280e2.getImpressionAnalytics()) == null) ? null : impressionAnalytics.getClientSideImpressionEventAnalytics();
            List<LodgingPriceInsightTrackingView.Action> listM143580a2 = lodgingPriceInsightTrackingView.m143580a();
            if (listM143580a2 != null && (lodgingPriceInsightTrackingActionM243280e = m243280e(listM143580a2, p32Var)) != null && (priceTrackingButton = lodgingPriceInsightTrackingActionM243280e.getPriceTrackingButton()) != null && (uiPrimaryButton = priceTrackingButton.getUiPrimaryButton()) != null && (analytics = uiPrimaryButton.getAnalytics()) != null) {
                clientSideAnalytics = analytics.getClientSideAnalytics();
            }
            linkedHashMap.put(p32Var, new BellIconAnalytics(clientSideImpressionEventAnalytics, clientSideAnalytics));
        }
        return linkedHashMap;
    }

    /* renamed from: d */
    public static final LodgingPriceInsightTrackingAction m243279d(List<LodgingPriceInsightTrackingView.Action> list, r22 r22Var) {
        m22 m22Var;
        Object next;
        int i14 = a.f316184a[r22Var.ordinal()];
        if (i14 == 1) {
            m22Var = m22.f195442g;
        } else if (i14 == 2) {
            m22Var = m22.f195443h;
        } else {
            if (i14 != 3 && i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            m22Var = m22.f195444i;
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((LodgingPriceInsightTrackingView.Action) next).getLodgingPriceInsightTrackingAction().getActionType() == m22Var) {
                    break;
                }
            }
            LodgingPriceInsightTrackingView.Action action = (LodgingPriceInsightTrackingView.Action) next;
            if (action != null) {
                return action.getLodgingPriceInsightTrackingAction();
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final LodgingPriceInsightTrackingAction m243280e(List<LodgingPriceInsightTrackingView.Action> list, p32 p32Var) {
        m22 m22Var;
        Object next;
        int i14 = a.f316185b[p32Var.ordinal()];
        if (i14 == 1) {
            m22Var = m22.f195443h;
        } else {
            if (i14 != 2) {
                return null;
            }
            m22Var = m22.f195442g;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((LodgingPriceInsightTrackingView.Action) next).getLodgingPriceInsightTrackingAction().getActionType() == m22Var) {
                break;
            }
        }
        LodgingPriceInsightTrackingView.Action action = (LodgingPriceInsightTrackingView.Action) next;
        if (action != null) {
            return action.getLodgingPriceInsightTrackingAction();
        }
        return null;
    }

    /* renamed from: f */
    public static final ClientSideImpressionEventAnalytics m243281f(LodgingPriceInsightTrackingAction lodgingPriceInsightTrackingAction, n22 n22Var) {
        List<LodgingPriceInsightTrackingAction.PriceInsightsTrackingToast> listM143560d;
        Object next;
        LodgingPriceInsightsTrackingToast lodgingPriceInsightsTrackingToast;
        LodgingPriceInsightsTrackingToast.ImpressionAnalytics impressionAnalytics;
        if (lodgingPriceInsightTrackingAction != null && (listM143560d = lodgingPriceInsightTrackingAction.m143560d()) != null) {
            Iterator<T> it = listM143560d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((LodgingPriceInsightTrackingAction.PriceInsightsTrackingToast) next).getLodgingPriceInsightsTrackingToast().getType() == n22Var) {
                    break;
                }
            }
            LodgingPriceInsightTrackingAction.PriceInsightsTrackingToast priceInsightsTrackingToast = (LodgingPriceInsightTrackingAction.PriceInsightsTrackingToast) next;
            if (priceInsightsTrackingToast != null && (lodgingPriceInsightsTrackingToast = priceInsightsTrackingToast.getLodgingPriceInsightsTrackingToast()) != null && (impressionAnalytics = lodgingPriceInsightsTrackingToast.getImpressionAnalytics()) != null) {
                return impressionAnalytics.getClientSideImpressionEventAnalytics();
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public static final Function2<r22, n22, Unit> m243282g(final Map<r22, ? extends Map<n22, AlertMessageAnalytics>> map, @NotNull final InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        return new Function2() { // from class: vb2.z
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C77539a0.m243283h(map, tracking, (r22) obj, (n22) obj2);
            }
        };
    }

    /* renamed from: h */
    public static final Unit m243283h(Map map, InterfaceC74590v interfaceC74590v, r22 mutationType, n22 toastType) {
        Map map2;
        AlertMessageAnalytics alertMessageAnalytics;
        ClientSideImpressionEventAnalytics impression;
        Intrinsics.checkNotNullParameter(mutationType, "mutationType");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        if (map != null && (map2 = (Map) map.get(mutationType)) != null && (alertMessageAnalytics = (AlertMessageAnalytics) map2.get(toastType)) != null && (impression = alertMessageAnalytics.getImpression()) != null) {
            C68042r.m213551n(interfaceC74590v, impression);
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: i */
    public static final PriceAlertsAnalytics m243284i(@NotNull LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView) {
        Intrinsics.checkNotNullParameter(lodgingPriceInsightTrackingView, "<this>");
        return new PriceAlertsAnalytics(m243278c(lodgingPriceInsightTrackingView), m243277b(lodgingPriceInsightTrackingView));
    }

    @NotNull
    /* renamed from: j */
    public static final LodgingPriceAlertsState m243285j(@NotNull PriceTrackingHeaderQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView = data.getPriceTrackingHeaderQuery().getLodgingPriceInsightTrackingView();
        Boolean showBottomSheet = lodgingPriceInsightTrackingView.getShowBottomSheet();
        return new LodgingPriceAlertsState(showBottomSheet != null ? showBottomSheet.booleanValue() : false, lodgingPriceInsightTrackingView.getSubscriptionId(), lodgingPriceInsightTrackingView.getSubscriptionStatus(), m243284i(lodgingPriceInsightTrackingView));
    }

    @NotNull
    /* renamed from: k */
    public static final p32 m243286k(r22 r22Var) {
        int i14 = r22Var == null ? -1 : a.f316184a[r22Var.ordinal()];
        if (i14 != 1) {
            if (i14 == 2) {
                return p32.f197468i;
            }
            if (i14 != 3) {
                return p32.f197469j;
            }
        }
        return p32.f197466g;
    }
}
