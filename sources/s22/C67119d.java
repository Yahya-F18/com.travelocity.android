package s22;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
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
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import p415lq.ClientActionFragment;
import p415lq.FlightsAncillaryErrorMessageFragment;
import p415lq.FlightsAncillarySummaryCardFragment;
import q22.C61870h;
import q22.PreLoadAncillaryCardSection;
import ro.AndroidFlightsAncillarySummaryLoadedQuery;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsAncillaryCardLoaded.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0091\u0001\u0010\u0014\u001a\u00020\t2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lro/a$c;", "state", "", "inlineErrorMessage", "Ln0/i1;", "headerData", "Lkotlin/Function0;", "", "openAncillaryPageAction", "openFareSelectionPageAction", "Lq22/p;", "preLoadData", "Lkotlin/Function1;", "Lmd0/d01;", "onDisplayActionContent", "", "sendTrackerEvents", "errorAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Ljava/lang/String;Ln0/i1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lq22/p;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s22.d */
/* loaded from: classes19.dex */
public final class C67119d {

    /* compiled from: FlightsAncillaryCardLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.loaded.FlightsAncillaryCardLoadedKt$FlightsAncillaryCardLoaded$3$1", m123675f = "FlightsAncillaryCardLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: s22.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268726d;

        /* renamed from: e */
        public final /* synthetic */ boolean f268727e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidFlightsAncillarySummaryLoadedQuery.Data>> f268728f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f268729g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, InterfaceC53426d3<? extends AbstractC76863d<AndroidFlightsAncillarySummaryLoadedQuery.Data>> interfaceC53426d3, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f268727e = z14;
            this.f268728f = interfaceC53426d3;
            this.f268729g = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f268727e, this.f268728f, this.f268729g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AndroidFlightsAncillarySummaryLoadedQuery.Data dataMo240752a;
            List<FlightsAncillarySummaryCardFragment.AnalyticsList> listM193018e;
            C23268a.m68194g();
            if (this.f268726d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f268727e && (dataMo240752a = this.f268728f.getValue().mo240752a()) != null && (listM193018e = C61870h.m193018e(dataMo240752a)) != null) {
                List<FlightsAncillarySummaryCardFragment.AnalyticsList> list = listM193018e;
                InterfaceC74590v interfaceC74590v = this.f268729g;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C68042r.m213550m(interfaceC74590v, ((FlightsAncillarySummaryCardFragment.AnalyticsList) it.next()).getClientSideAnalytics(), vr0.f205001h);
                    arrayList.add(Unit.f159932a);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsAncillaryCardLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.loaded.FlightsAncillaryCardLoadedKt$FlightsAncillaryCardLoaded$4$1", m123675f = "FlightsAncillaryCardLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: s22.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268730d;

        /* renamed from: e */
        public final /* synthetic */ boolean f268731e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidFlightsAncillarySummaryLoadedQuery.Data>> f268732f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f268733g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(boolean z14, InterfaceC53426d3<? extends AbstractC76863d<AndroidFlightsAncillarySummaryLoadedQuery.Data>> interfaceC53426d3, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f268731e = z14;
            this.f268732f = interfaceC53426d3;
            this.f268733g = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f268731e, this.f268732f, this.f268733g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AndroidFlightsAncillarySummaryLoadedQuery.Data dataMo240752a;
            List<FlightsAncillarySummaryCardFragment.ErrorMessage> listM193021h;
            C23268a.m68194g();
            if (this.f268730d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f268731e && (dataMo240752a = this.f268732f.getValue().mo240752a()) != null && (listM193021h = C61870h.m193021h(dataMo240752a)) != null) {
                InterfaceC74590v interfaceC74590v = this.f268733g;
                Iterator<T> it = listM193021h.iterator();
                while (it.hasNext()) {
                    List<FlightsAncillaryErrorMessageFragment.AnalyticsList> listM140300b = ((FlightsAncillarySummaryCardFragment.ErrorMessage) it.next()).getFlightsAncillaryErrorMessageFragment().m140300b();
                    if (listM140300b != null) {
                        List<FlightsAncillaryErrorMessageFragment.AnalyticsList> list = listM140300b;
                        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it4 = list.iterator();
                        while (it4.hasNext()) {
                            C68042r.m213550m(interfaceC74590v, ((FlightsAncillaryErrorMessageFragment.AnalyticsList) it4.next()).getClientSideAnalytics(), vr0.f205001h);
                            arrayList.add(Unit.f159932a);
                        }
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m210457c(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<ro.AndroidFlightsAncillarySummaryLoadedQuery.Data>> r24, final java.lang.String r25, kotlin.InterfaceC53449i1<java.lang.String> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, q22.PreLoadAncillaryCardSection r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.d01, kotlin.Unit> r30, final boolean r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s22.C67119d.m210457c(n0.d3, java.lang.String, n0.i1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, q22.p, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m210458d(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, InterfaceC74590v interfaceC74590v) {
        List<ClientActionFragment.AnalyticsList> listM193014a;
        AndroidFlightsAncillarySummaryLoadedQuery.Data data = (AndroidFlightsAncillarySummaryLoadedQuery.Data) ((AbstractC76863d) interfaceC53426d3.getValue()).mo240752a();
        if (data == null || !C61870h.m193027n(data)) {
            function02.invoke();
        } else {
            function0.invoke();
        }
        AndroidFlightsAncillarySummaryLoadedQuery.Data data2 = (AndroidFlightsAncillarySummaryLoadedQuery.Data) ((AbstractC76863d) interfaceC53426d3.getValue()).mo240752a();
        if (data2 != null && (listM193014a = C61870h.m193014a(data2)) != null) {
            List<ClientActionFragment.AnalyticsList> list = listM193014a;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C68042r.m213549l(interfaceC74590v, ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
                arrayList.add(Unit.f159932a);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m210459e(InterfaceC53426d3 interfaceC53426d3, String str, InterfaceC53449i1 interfaceC53449i1, Function0 function0, Function0 function02, PreLoadAncillaryCardSection preLoadAncillaryCardSection, Function1 function1, boolean z14, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m210457c(interfaceC53426d3, str, interfaceC53449i1, function0, function02, preLoadAncillaryCardSection, function1, z14, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
