package lw2;

import a03.C0083j;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import ib0.TripsUIUpdateTripItemDatesPrimer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p90.TripItemUnavailablePrice;
import p90.TripsItemPriceLinkButton;
import s72.C68042r;
import t50.TripsUIDatePickerAttributes;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import zz2.C89027h;

/* compiled from: ItemUnavailablePrice.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\"\b\u0002\u0010\r\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b0\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0018\u001a\u00020\u0015*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lp90/m;", AppsFlyerConstants.PRICE, "Lkotlin/Function0;", "", "onRefreshItemClick", "Landroidx/compose/ui/Modifier;", "modifier", "La03/j;", "viewModule", "Lkotlin/Function1;", "", "", "", "getDuration", "e", "(Lp90/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;La03/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lp90/z;", "j", "(Lp90/m;)Lp90/z;", "link", "Lt50/q1;", "Lib0/e;", "k", "(Lt50/q1;)Lib0/e;", "primer", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw2.e1 */
/* loaded from: classes2.dex */
public final class C45531e1 {

    /* compiled from: ItemUnavailablePrice.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lw2.e1$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Long, Map<String, ? extends String>> {

        /* renamed from: d */
        public static final a f182898d = new a();

        public a() {
            super(1, C89027h.class, "getLoadingDurationData", "getLoadingDurationData(Ljava/lang/Long;)Ljava/util/Map;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Map<String, String> invoke(Long l14) {
            return C89027h.m279694a(l14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0193  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143403e(@org.jetbrains.annotations.NotNull final p90.TripItemUnavailablePrice r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.p019ui.Modifier r30, a03.C0083j r31, kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends java.util.Map<java.lang.String, java.lang.String>> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lw2.C45531e1.m143403e(p90.m, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, a03.j, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m143404f(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m143405g(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m143406h(InterfaceC74590v interfaceC74590v, TripsItemPriceLinkButton tripsItemPriceLinkButton, Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        C68042r.m213549l(interfaceC74590v, tripsItemPriceLinkButton.getAnalytics().getClientSideAnalytics());
        if (tripsItemPriceLinkButton.getAction().getOnTripsUIRefreshItemPriceAction() != null) {
            function0.invoke();
        }
        if (tripsItemPriceLinkButton.getAction().getTripsUIDatePickerAttributes() != null) {
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m143407i(TripItemUnavailablePrice tripItemUnavailablePrice, Function0 function0, Modifier modifier, C0083j c0083j, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143403e(tripItemUnavailablePrice, function0, modifier, c0083j, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final TripsItemPriceLinkButton m143408j(TripItemUnavailablePrice tripItemUnavailablePrice) {
        TripItemUnavailablePrice.LinkButton linkButton = tripItemUnavailablePrice.getLinkButton();
        if (linkButton != null) {
            return linkButton.getTripsItemPriceLinkButton();
        }
        return null;
    }

    /* renamed from: k */
    public static final TripsUIUpdateTripItemDatesPrimer m143409k(TripsUIDatePickerAttributes tripsUIDatePickerAttributes) {
        return tripsUIDatePickerAttributes.getUpdateItemDatesPrimer().getTripsUIUpdateTripItemDatesPrimer();
    }
}
