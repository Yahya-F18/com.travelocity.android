package gv1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p699wb.CreditCardRewardsActivityQuery;
import re.CreditCardRewardsActivityItems;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: RewardsActivity.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a?\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\u0010\u0010\r\u001a\u0004\u0018\u00010\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "uniqueKeyName", "Lwb/e0$c;", "data", "Lkotlin/Function1;", "Lke/s3;", "", "onClick", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lwb/e0$c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "visibleItemsCount", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gv1.j */
/* loaded from: classes18.dex */
public final class C30775j {
    /* JADX WARN: Removed duplicated region for block: B:103:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x020b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m91854e(androidx.compose.p019ui.Modifier r27, java.lang.String r28, @org.jetbrains.annotations.NotNull final p699wb.CreditCardRewardsActivityQuery.CreditCardRewardsActivity r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gv1.C30775j.m91854e(androidx.compose.ui.Modifier, java.lang.String, wb.e0$c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Integer m91855f(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g */
    public static final Unit m91856g(InterfaceC74590v interfaceC74590v, Function1 function1, UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C68042r.m213549l(interfaceC74590v, it.getAnalytics().getClientSideAnalytics());
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m91857h(InterfaceC74590v interfaceC74590v, CreditCardRewardsActivityItems creditCardRewardsActivityItems, InterfaceC53449i1 interfaceC53449i1, ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        m91860k(interfaceC53449i1, Integer.valueOf(creditCardRewardsActivityItems.m199789a().size()));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m91858i(CreditCardRewardsActivityQuery.CreditCardRewardsActivity creditCardRewardsActivity, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics;
        CreditCardRewardsActivityQuery.ImpressionAnalytics impressionAnalytics = creditCardRewardsActivity.getImpressionAnalytics();
        if (impressionAnalytics != null && (clientSideAnalytics = impressionAnalytics.getClientSideAnalytics()) != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m91859j(Modifier modifier, String str, CreditCardRewardsActivityQuery.CreditCardRewardsActivity creditCardRewardsActivity, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91854e(modifier, str, creditCardRewardsActivity, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m91860k(InterfaceC53449i1<Integer> interfaceC53449i1, Integer num) {
        interfaceC53449i1.setValue(num);
    }
}
