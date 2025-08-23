package kl2;

import android.content.res.Resources;
import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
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
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import ol2.C57925l;
import p396l2.C42759h;
import p457nx.AndroidPriceInsightsSummaryQuery;
import p587rx.APIPriceInsightsCard;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pq1.C60875j;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightsTimeSeriesCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aS\u0010\u000e\u001a\u00020\f2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lnx/a$b;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lol2/l;", "toggleViewModel", "", "shouldShow", "isOptimisedPriceInsights", "Lkotlin/Function0;", "", "onContentShown", "e", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lol2/l;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "h", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kl2.h */
/* loaded from: classes2.dex */
public final class C40804h {

    /* compiled from: PriceInsightsTimeSeriesCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl2.h$a */
    public static final class a implements Function4<InterfaceC1804c, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidPriceInsightsSummaryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidPriceInsightsSummaryQuery.Data>> f158697d;

        /* renamed from: e */
        public final /* synthetic */ C57925l f158698e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f158699f;

        /* renamed from: g */
        public final /* synthetic */ boolean f158700g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f158701h;

        /* renamed from: i */
        public final /* synthetic */ boolean f158702i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f158703j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f158704k;

        /* compiled from: PriceInsightsTimeSeriesCard.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.PriceInsightsTimeSeriesCardKt$PriceInsightsTimeSeriesCard$2$3$6$1", m123675f = "PriceInsightsTimeSeriesCard.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: kl2.h$a$a, reason: collision with other inner class name */
        public static final class C89883a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f158705d;

            /* renamed from: e */
            public final /* synthetic */ APIPriceInsightsCard f158706e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f158707f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89883a(APIPriceInsightsCard aPIPriceInsightsCard, InterfaceC74590v interfaceC74590v, Continuation<? super C89883a> continuation) {
                super(2, continuation);
                this.f158706e = aPIPriceInsightsCard;
                this.f158707f = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89883a(this.f158706e, this.f158707f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                List<APIPriceInsightsCard.DisplayAnalyticsList> listM209150c;
                C23268a.m68194g();
                if (this.f158705d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                APIPriceInsightsCard aPIPriceInsightsCard = this.f158706e;
                if (aPIPriceInsightsCard != null && (listM209150c = aPIPriceInsightsCard.m209150c()) != null) {
                    List<APIPriceInsightsCard.DisplayAnalyticsList> list = listM209150c;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    for (APIPriceInsightsCard.DisplayAnalyticsList displayAnalyticsList : list) {
                        arrayList.add(new ClientSideAnalytics(displayAnalyticsList.getEvent(), displayAnalyticsList.getReferrerId(), vr0.f205001h));
                    }
                    InterfaceC74590v interfaceC74590v = this.f158707f;
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C68042r.m213549l(interfaceC74590v, (ClientSideAnalytics) it.next());
                        arrayList2.add(Unit.f159932a);
                    }
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89883a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<AndroidPriceInsightsSummaryQuery.Data>> interfaceC53426d3, C57925l c57925l, Function0<Unit> function0, boolean z14, Modifier modifier, boolean z15, InterfaceC74590v interfaceC74590v, InterfaceC53426d3<Boolean> interfaceC53426d32) {
            this.f158697d = interfaceC53426d3;
            this.f158698e = c57925l;
            this.f158699f = function0;
            this.f158700g = z14;
            this.f158701h = modifier;
            this.f158702i = z15;
            this.f158703j = interfaceC74590v;
            this.f158704k = interfaceC53426d32;
        }

        /* renamed from: i */
        public static final Unit m122466i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSCardDivider");
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m122467k(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "PriceInsightsTimeSeriesCard");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:104:0x0258  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x0292  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x0297  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x029a  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x02a4  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x02fd  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x0313  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01fa  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0200  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0205  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x020f  */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m122468h(androidx.compose.animation.InterfaceC1804c r21, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p457nx.AndroidPriceInsightsSummaryQuery.Data>> r22, androidx.compose.runtime.InterfaceC3048a r23, int r24) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 892
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kl2.C40804h.a.m122468h(androidx.compose.animation.c, n0.d3, androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidPriceInsightsSummaryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m122468h(interfaceC1804c, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122457e(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p457nx.AndroidPriceInsightsSummaryQuery.Data>> r19, androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final ol2.C57925l r21, final boolean r22, final boolean r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl2.C40804h.m122457e(n0.d3, androidx.compose.ui.Modifier, ol2.l, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final C1827n m122458f(InterfaceC1809e AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return C1802b.m6345e(C1836s.m6522o(C76914j.m240974n(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, 0, null, 6, null), 0.0f, 2, null), C1836s.m6524q(C76914j.m240974n(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, 0, null, 6, null), 0.0f, 2, null));
    }

    /* renamed from: g */
    public static final Unit m122459g(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, C57925l c57925l, boolean z14, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122457e(interfaceC53426d3, modifier, c57925l, z14, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m122460h(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1516905397);
        int i17 = i15 & 1;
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
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1516905397, i16, -1, "com.eg.shareduicomponents.priceinsights.PriceInsightsTimeSeriesLoadingCard (PriceInsightsTimeSeriesCard.kt:211)");
            }
            interfaceC3048aMo12172C.mo12271u(-1313581284);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kl2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40804h.m122461i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C77028m.m241498f(modifier3, false, (Function1) objMo12199O, 1, null), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48120B5(interfaceC3048aMo12172C, i18));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i18)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            Modifier modifier4 = modifier3;
            C60875j.m190242r(null, null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 384, 123);
            C60875j.m190233i(null, null, 0.0f, C42759h.m134762p(c18518c.m48199L4(interfaceC3048aMo12172C, i18) + c18518c.m48143E4(interfaceC3048aMo12172C, i18)), 0.0f, null, true, null, interfaceC3048aMo12172C, 1572864, 183);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C18436j.m46023m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            C60875j.m190242r(null, null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, 127);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kl2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40804h.m122462j(modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m122461i(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "PriceInsightsTimeSeriesLoadingCard");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m122462j(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122460h(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
