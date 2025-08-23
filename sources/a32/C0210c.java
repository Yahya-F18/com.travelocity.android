package a32;

import androidx.compose.runtime.InterfaceC3048a;
import as.EGDSBasicTabsFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kd3.EGDSTab;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FlightsTravelerTab.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Las/a;", "tabsFragment", "Ln0/i1;", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lkotlin/Function1;", "", "onTabSelected", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Las/a;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Las/a$c;", "Lkd3/a;", PhoneLaunchActivity.TAG, "(Las/a$c;)Lkd3/a;", "", "tabs", "Las/a$b;", "g", "(Lkd3/a;Ljava/util/List;)Las/a$b;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a32.c */
/* loaded from: classes19.dex */
public final class C0210c {
    /* JADX WARN: Removed duplicated region for block: B:52:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf A[LOOP:0: B:54:0x00b9->B:56:0x00bf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m608c(@org.jetbrains.annotations.NotNull final as.EGDSBasicTabsFragment r13, kotlin.InterfaceC53449i1<java.lang.Integer> r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a32.C0210c.m608c(as.a, n0.i1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m609d(List list, List list2, InterfaceC74590v interfaceC74590v, Function1 function1, int i14) {
        EGDSBasicTabsFragment.OnEGDSBasicTab onEGDSBasicTabM612g = m612g((EGDSTab) list.get(i14), list2);
        if (onEGDSBasicTabM612g != null) {
            EGDSBasicTabsFragment.ClickAnalytics clickAnalytics = onEGDSBasicTabM612g.getClickAnalytics();
            C68042r.m213549l(interfaceC74590v, clickAnalytics != null ? clickAnalytics.getClientSideAnalytics() : null);
            function1.invoke(Integer.valueOf(i14));
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m610e(EGDSBasicTabsFragment eGDSBasicTabsFragment, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m608c(eGDSBasicTabsFragment, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final EGDSTab m611f(EGDSBasicTabsFragment.Tab tab) {
        EGDSBasicTabsFragment.OnEGDSBasicTab onEGDSBasicTab = tab.getOnEGDSBasicTab();
        String label = onEGDSBasicTab != null ? onEGDSBasicTab.getLabel() : null;
        if (label == null) {
            label = "";
        }
        return new EGDSTab(label, false, 2, null);
    }

    /* renamed from: g */
    public static final EGDSBasicTabsFragment.OnEGDSBasicTab m612g(EGDSTab eGDSTab, List<EGDSBasicTabsFragment.Tab> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EGDSBasicTabsFragment.OnEGDSBasicTab onEGDSBasicTab = ((EGDSBasicTabsFragment.Tab) next).getOnEGDSBasicTab();
            if (Intrinsics.m123810e(onEGDSBasicTab != null ? onEGDSBasicTab.getLabel() : null, eGDSTab.getText())) {
                break;
            }
        }
        EGDSBasicTabsFragment.Tab tab = (EGDSBasicTabsFragment.Tab) next;
        if (tab != null) {
            return tab.getOnEGDSBasicTab();
        }
        return null;
    }
}
