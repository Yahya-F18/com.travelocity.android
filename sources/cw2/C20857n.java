package cw2;

import a03.C0083j;
import androidx.compose.runtime.InterfaceC3048a;
import bc3.C6361b;
import du3.C23268a;
import e80.SharedUIAndroid_UpdateTripItemDatesMutation;
import ec3.InterfaceC24583d;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kw2.C42329k;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.wj4;
import s72.C68042r;
import t50.TripsUIDatePickerAnalytics;
import t50.TripsUIDatePickerAttributes;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.C74252n;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vv2.C78448h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zz2.C89027h;

/* compiled from: TripsChangeDatesCalendar.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a¤\u0001\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062+\u0010\u000f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\t2\"\b\u0002\u0010\u0013\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00110\t2\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0016\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aº\u0001\u0010\"\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\n2+\u0010\u000f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\t2\"\b\u0002\u0010\u0013\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00110\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"La03/j;", "viewModel", "Lt50/q1;", "tripsUIDatePickerAttributes", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "dismissCalendar", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", "", "", "", "getDuration", "tripId", "itemIds", "telemetryComponentName", "h", "(La03/j;Lt50/q1;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ltz2/u;", "telemetryProvider", "Lmd0/u40;", "contextInput", "Lec3/d;", "selectionSate", "", "isSingle", "flexibleDatesRange", "n", "(La03/j;Ltz2/u;Ltz2/v;Lmd0/u40;Lec3/d;ZLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw2.n */
/* loaded from: classes2.dex */
public final class C20857n {

    /* compiled from: TripsChangeDatesCalendar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.changeDates.TripsChangeDatesCalendarKt$TripsChangeDatesCalendar$3$1$1", m123675f = "TripsChangeDatesCalendar.kt", m123676l = {94}, m123677m = "invokeSuspend")
    /* renamed from: cw2.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f71883d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f71884e;

        /* renamed from: f */
        public final /* synthetic */ C42329k f71885f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC24583d interfaceC24583d, C42329k c42329k, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f71884e = interfaceC24583d;
            this.f71885f = c42329k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f71884e, this.f71885f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f71883d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                int iIndexOf = this.f71885f.getDates().m273300a().indexOf(YearMonth.from((TemporalAccessor) CollectionsKt.m123361v0(this.f71884e.getSelection().m72622b())));
                C6361b scroller = this.f71885f.getScroller();
                this.f71883d = 1;
                if (scroller.m27726d(iIndexOf, 0, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0134  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60984h(@org.jetbrains.annotations.NotNull final a03.C0083j r38, @org.jetbrains.annotations.NotNull final t50.TripsUIDatePickerAttributes r39, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r42, kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends java.util.Map<java.lang.String, java.lang.String>> r43, @org.jetbrains.annotations.NotNull final java.lang.String r44, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r45, @org.jetbrains.annotations.NotNull final java.lang.String r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw2.C20857n.m60984h(a03.j, t50.q1, tz2.v, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, java.util.List, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Map m60985i(Long l14) {
        return C41077t.m123590j();
    }

    /* renamed from: j */
    public static final Unit m60986j(InterfaceC74590v interfaceC74590v, TripsUIDatePickerAnalytics tripsUIDatePickerAnalytics, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, tripsUIDatePickerAnalytics.getCloseAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m60987k(InterfaceC84103o0 interfaceC84103o0, InterfaceC24583d interfaceC24583d, C42329k c42329k) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC24583d, c42329k, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m60988l(InterfaceC74590v interfaceC74590v, TripsUIDatePickerAnalytics tripsUIDatePickerAnalytics, C0083j c0083j, InterfaceC74589u interfaceC74589u, ContextInput contextInput, C42329k c42329k, String str, List list, Function1 function1, Function1 function12, String str2, InterfaceC24583d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C68042r.m213549l(interfaceC74590v, tripsUIDatePickerAnalytics.getSubmitAnalytics().getClientSideAnalytics());
        m60991o(c0083j, interfaceC74589u, interfaceC74590v, contextInput, it, c42329k.getIsSingle(), str, list, function1, function12, null, str2, 1024, null);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m60989m(C0083j c0083j, TripsUIDatePickerAttributes tripsUIDatePickerAttributes, InterfaceC74590v interfaceC74590v, Function0 function0, Function1 function1, Function1 function12, String str, List list, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60984h(c0083j, tripsUIDatePickerAttributes, interfaceC74590v, function0, function1, function12, str, list, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m60990n(C0083j c0083j, final InterfaceC74589u interfaceC74589u, final InterfaceC74590v interfaceC74590v, ContextInput contextInput, InterfaceC24583d interfaceC24583d, boolean z14, String str, List<String> list, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, final Function1<? super Long, ? extends Map<String, String>> function12, String str2, final String str3) {
        if (interfaceC24583d.getSelection().m72622b().isEmpty()) {
            return;
        }
        if (interfaceC24583d.getSelection().m72622b().size() != 1 || z14) {
            LocalDate localDate = (LocalDate) CollectionsKt.m123304G0(interfaceC24583d.getSelection().m72622b());
            LocalDate localDate2 = (LocalDate) CollectionsKt.m123361v0(interfaceC24583d.getSelection().m72622b());
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            DateRangeInput dateRangeInput = new DateRangeInput(new DateInput(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear()), new DateInput(localDate2.getDayOfMonth(), localDate2.getMonthValue(), localDate2.getYear()));
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            C0083j.m233s3(c0083j, new SharedUIAndroid_UpdateTripItemDatesMutation(contextInput, dateRangeInput, companion.m146519c(list), str, companion.m146519c(str2)), null, new Function1() { // from class: cw2.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C20857n.m60993q(objectRef, interfaceC74589u, str3, interfaceC74590v, function1, function12, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    /* renamed from: o */
    public static /* synthetic */ void m60991o(C0083j c0083j, InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v, ContextInput contextInput, InterfaceC24583d interfaceC24583d, boolean z14, String str, List list, Function1 function1, Function1 function12, String str2, String str3, int i14, Object obj) {
        m60990n(c0083j, interfaceC74589u, interfaceC74590v, contextInput, interfaceC24583d, z14, str, list, function1, (i14 & 512) != 0 ? new Function1() { // from class: cw2.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C20857n.m60992p((Long) obj2);
            }
        } : function12, (i14 & 1024) != 0 ? null : str2, str3);
    }

    /* renamed from: p */
    public static final Map m60992p(Long l14) {
        return C41077t.m123590j();
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [T, java.lang.Long] */
    /* renamed from: q */
    public static final Unit m60993q(Ref.ObjectRef objectRef, InterfaceC74589u interfaceC74589u, String str, InterfaceC74590v interfaceC74590v, Function1 function1, Function1 function12, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Loading) {
            objectRef.f160328d = Long.valueOf(System.currentTimeMillis());
            C89027h.m279702i(interfaceC74589u, str, C78448h.m246334a());
        } else if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            InterfaceC74590v.a.m234672f(interfaceC74590v, ((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getToast().getAnalytics().getReferrerId(), ((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getToast().getAnalytics().getLinkName(), ((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getToast().getAnalytics().getEvent(), null, 8, null);
            List listM123518e = ((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getStatus() == wj4.f205465h ? C41062e.m123518e(new C74252n()) : null;
            List listM123531r = C41063f.m123531r(new C74247k0(new TripsToastSignalPayload(((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getToast().getText(), null, null, null, null, null, false, null, 254, null)));
            if (listM123518e == null) {
                listM123518e = C41063f.m123527n();
            }
            function1.invoke(CollectionsKt.m123319V0(listM123531r, listM123518e));
            C89027h.m279703j(interfaceC74589u, str, C41077t.m123597q(C41077t.m123597q((Map) function12.invoke(objectRef.f160328d), C41076s.m123584f(TuplesKt.m122991a("Toast", ((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getStatus().getRawValue()))), C78448h.m246334a()));
            objectRef.f160328d = null;
        } else {
            if (!(result instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            C89027h.m279698e(interfaceC74589u, str, (AbstractC76863d.Error) result, C41077t.m123597q((Map) function12.invoke(objectRef.f160328d), C78448h.m246334a()));
            objectRef.f160328d = null;
        }
        return Unit.f159932a;
    }
}
