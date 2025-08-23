package w22;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsAncillaryCriteriaInput;
import p786yr.AndroidSeatCellDetailsLoadedQuery;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_FlightsSeatDetailsLoaded.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÁ\u0001\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000f2\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a2\u0006\u0010\u001c\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/b01;", "ancillaryCriteria", "Lma/w0;", "Lmd0/i91;", "queryState", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "isExpanded", "Lro/b$p;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/SeatCellDetailsLoadingData;", "loadingData", "isFISSteppedEnabled", "Lkotlin/Function0;", "onToolbarClick", "b", "(Lmd0/u40;Lmd0/b01;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;ZLro/b$p;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w22.i0 */
/* loaded from: classes19.dex */
public final class C78737i0 {

    /* compiled from: QueryComponents_FlightsSeatDetailsLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.QueryComponents_FlightsSeatDetailsLoadedKt$FlightsSeatDetailsLoaded$1$1", m123675f = "QueryComponents_FlightsSeatDetailsLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w22.i0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323116d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<AndroidSeatCellDetailsLoadedQuery.Data> f323117e;

        /* renamed from: f */
        public final /* synthetic */ AndroidSeatCellDetailsLoadedQuery f323118f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f323119g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f323120h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f323121i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<AndroidSeatCellDetailsLoadedQuery.Data> interfaceC0087n, AndroidSeatCellDetailsLoadedQuery androidSeatCellDetailsLoadedQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f323117e = interfaceC0087n;
            this.f323118f = androidSeatCellDetailsLoadedQuery;
            this.f323119g = enumC81214a;
            this.f323120h = enumC76865f;
            this.f323121i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f323117e, this.f323118f, this.f323119g, this.f323120h, this.f323121i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f323116d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f323117e.mo242w(this.f323118f, this.f323119g, this.f323120h, false, this.f323121i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_FlightsSeatDetailsLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.i0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidSeatCellDetailsLoadedQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidSeatCellDetailsLoadedQuery.Data>> f323122d;

        /* renamed from: e */
        public final /* synthetic */ boolean f323123e;

        /* renamed from: f */
        public final /* synthetic */ c f323124f;

        /* renamed from: g */
        public final /* synthetic */ AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading f323125g;

        /* renamed from: h */
        public final /* synthetic */ boolean f323126h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f323127i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<AndroidSeatCellDetailsLoadedQuery.Data>> interfaceC53426d3, boolean z14, c cVar, AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, boolean z15, Function0<Unit> function0) {
            this.f323122d = interfaceC53426d3;
            this.f323123e = z14;
            this.f323124f = cVar;
            this.f323125g = onFlightsSeatCellDetailsLoading;
            this.f323126h = z15;
            this.f323127i = function0;
        }

        /* renamed from: a */
        public final void m247367a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<AndroidSeatCellDetailsLoadedQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1172987454, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatDetailsLoaded.<anonymous> (QueryComponents_FlightsSeatDetailsLoaded.kt:110)");
            }
            C78713a0.m247158r(this.f323122d, this.f323123e, this.f323124f, this.f323125g, this.f323126h, this.f323127i, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidSeatCellDetailsLoadedQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m247367a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_FlightsSeatDetailsLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"w22/i0$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.i0$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<AndroidSeatCellDetailsLoadedQuery.Data> f323128a;

        /* renamed from: b */
        public final /* synthetic */ AndroidSeatCellDetailsLoadedQuery f323129b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f323130c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f323131d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f323132e;

        public c(InterfaceC0087n<AndroidSeatCellDetailsLoadedQuery.Data> interfaceC0087n, AndroidSeatCellDetailsLoadedQuery androidSeatCellDetailsLoadedQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f323128a = interfaceC0087n;
            this.f323129b = androidSeatCellDetailsLoadedQuery;
            this.f323130c = enumC81214a;
            this.f323131d = viewMetadata;
            this.f323132e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f323128a.mo242w(this.f323129b, this.f323130c, fetchStrategy, true, this.f323131d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f323128a.mo242w(this.f323129b, this.f323130c, this.f323132e, true, this.f323131d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0120  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247365b(md0.ContextInput r33, @org.jetbrains.annotations.NotNull final md0.FlightsAncillaryCriteriaInput r34, ma.AbstractC46506w0<? extends md0.i91> r35, ma.AbstractC46506w0<md0.ShoppingContextInput> r36, wz2.EnumC81214a r37, uz2.EnumC76865f r38, vz2.AbstractC78634e r39, boolean r40, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, java.lang.String r42, java.lang.String r43, final boolean r44, @org.jetbrains.annotations.NotNull final ro.AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading r45, final boolean r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w22.C78737i0.m247365b(md0.u40, md0.b01, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, boolean, ro.b$p, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m247366c(ContextInput contextInput, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, boolean z15, AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading, boolean z16, Function0 function0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m247365b(contextInput, flightsAncillaryCriteriaInput, abstractC46506w0, abstractC46506w02, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, z15, onFlightsSeatCellDetailsLoading, z16, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
