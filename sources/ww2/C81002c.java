package ww2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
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
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wa0.SharedUIAndroid_TripPlanningQuery;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_TripPlanningView.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008b\u0001\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/ln4;", "tripItemContext", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Lkotlin/Function0;", "onResult", "b", "(Lmd0/u40;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ww2.c */
/* loaded from: classes2.dex */
public final class C81002c {

    /* compiled from: QueryComponents_TripPlanningView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripPlanning.QueryComponents_TripPlanningViewKt$TripPlanningView$1$1", m123675f = "QueryComponents_TripPlanningView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ww2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f334635d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripPlanningQuery.Data> f334636e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripPlanningQuery f334637f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f334638g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f334639h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f334640i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SharedUIAndroid_TripPlanningQuery.Data> interfaceC0087n, SharedUIAndroid_TripPlanningQuery sharedUIAndroid_TripPlanningQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f334636e = interfaceC0087n;
            this.f334637f = sharedUIAndroid_TripPlanningQuery;
            this.f334638g = enumC81214a;
            this.f334639h = enumC76865f;
            this.f334640i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f334636e, this.f334637f, this.f334638g, this.f334639h, this.f334640i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f334635d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f334636e.mo242w(this.f334637f, this.f334638g, this.f334639h, false, this.f334640i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_TripPlanningView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ww2.c$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SharedUIAndroid_TripPlanningQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<SharedUIAndroid_TripPlanningQuery.Data>> f334641d;

        /* renamed from: e */
        public final /* synthetic */ c f334642e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f334643f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripPlanningQuery.Data>> interfaceC53426d3, c cVar, Function0<Unit> function0) {
            this.f334641d = interfaceC53426d3;
            this.f334642e = cVar;
            this.f334643f = function0;
        }

        /* renamed from: a */
        public final void m256214a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripPlanningQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1581444456, i14, -1, "com.eg.shareduicomponents.trips.tripPlanning.TripPlanningView.<anonymous> (QueryComponents_TripPlanningView.kt:103)");
            }
            C81019t.m256228N(this.f334641d, this.f334642e, this.f334643f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends SharedUIAndroid_TripPlanningQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m256214a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_TripPlanningView.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"ww2/c$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ww2.c$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripPlanningQuery.Data> f334644a;

        /* renamed from: b */
        public final /* synthetic */ SharedUIAndroid_TripPlanningQuery f334645b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f334646c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f334647d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f334648e;

        public c(InterfaceC0087n<SharedUIAndroid_TripPlanningQuery.Data> interfaceC0087n, SharedUIAndroid_TripPlanningQuery sharedUIAndroid_TripPlanningQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f334644a = interfaceC0087n;
            this.f334645b = sharedUIAndroid_TripPlanningQuery;
            this.f334646c = enumC81214a;
            this.f334647d = viewMetadata;
            this.f334648e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f334644a.mo242w(this.f334645b, this.f334646c, fetchStrategy, true, this.f334647d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f334644a.mo242w(this.f334645b, this.f334646c, this.f334648e, true, this.f334647d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0108  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256212b(md0.ContextInput r25, ma.AbstractC46506w0<md0.TripsUITripItemContextInput> r26, wz2.EnumC81214a r27, uz2.EnumC76865f r28, vz2.AbstractC78634e r29, boolean r30, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, java.lang.String r32, java.lang.String r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 977
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ww2.C81002c.m256212b(md0.u40, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m256213c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256212b(contextInput, abstractC46506w0, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
