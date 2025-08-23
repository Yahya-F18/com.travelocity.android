package cw2;

import a03.C0083j;
import android.content.res.Resources;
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
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import kw2.C42332n;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.wj4;
import nn0.CalendarUpdateSelected;
import nn0.Event;
import s72.C68042r;
import t50.TripsUIDateSelectorAnalytics;
import t50.TripsUIDateSelectorAttributes;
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

/* compiled from: TripsChangeDatesDateSelectorCalendar.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001a¤\u0001\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062+\u0010\u000f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\t2\"\b\u0002\u0010\u0013\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00110\t2\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0016\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001aº\u0001\u0010)\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\n2+\u0010\u000f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\t2\"\b\u0002\u0010\u0013\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00110\t2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010*\"\u0018\u0010-\u001a\u00020\u0019*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"La03/j;", "viewModel", "Lt50/a2;", "tripsUIDateSelectorAttributes", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "dismissCalendar", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", "", "", "", "getDuration", "tripId", "itemIds", "telemetryComponentName", "g", "(La03/j;Lt50/a2;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lk50/c;", "analytics", "o", "(Ltz2/v;Lk50/c;)V", "Lnn0/a;", "n", "(Lk50/c;)Lnn0/a;", "Ltz2/u;", "telemetryProvider", "Lmd0/u40;", "contextInput", "Lec3/d;", "selectionSate", "", "isSingle", "flexibleDatesRange", "p", "(La03/j;Ltz2/u;Ltz2/v;Lmd0/u40;Lec3/d;ZLjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;)V", "m", "(Lt50/a2;)Lk50/c;", "submitClickStreamAnalytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw2.u */
/* loaded from: classes2.dex */
public final class C20864u {

    /* compiled from: TripsChangeDatesDateSelectorCalendar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.changeDates.TripsChangeDatesDateSelectorCalendarKt$TripsChangeDatesDateSelectorCalendar$3$1$1", m123675f = "TripsChangeDatesDateSelectorCalendar.kt", m123676l = {94}, m123677m = "invokeSuspend")
    /* renamed from: cw2.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f71921d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f71922e;

        /* renamed from: f */
        public final /* synthetic */ C42332n f71923f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC24583d interfaceC24583d, C42332n c42332n, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f71922e = interfaceC24583d;
            this.f71923f = c42332n;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f71922e, this.f71923f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f71921d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                int iIndexOf = this.f71923f.getDates().m273300a().indexOf(YearMonth.from((TemporalAccessor) CollectionsKt.m123361v0(this.f71922e.getSelection().m72622b())));
                C6361b scroller = this.f71923f.getScroller();
                this.f71921d = 1;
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0134  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m61000g(@org.jetbrains.annotations.NotNull final a03.C0083j r39, @org.jetbrains.annotations.NotNull final t50.TripsUIDateSelectorAttributes r40, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r43, kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends java.util.Map<java.lang.String, java.lang.String>> r44, @org.jetbrains.annotations.NotNull final java.lang.String r45, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r46, @org.jetbrains.annotations.NotNull final java.lang.String r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw2.C20864u.m61000g(a03.j, t50.a2, tz2.v, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, java.util.List, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Map m61001h(Long l14) {
        return C41077t.m123590j();
    }

    /* renamed from: i */
    public static final Unit m61002i(InterfaceC74590v interfaceC74590v, TripsUIDateSelectorAnalytics tripsUIDateSelectorAnalytics, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, tripsUIDateSelectorAnalytics.getCloseAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m61003j(InterfaceC84103o0 interfaceC84103o0, InterfaceC24583d interfaceC24583d, C42332n c42332n) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC24583d, c42332n, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m61004k(InterfaceC74590v interfaceC74590v, TripsUIDateSelectorAttributes tripsUIDateSelectorAttributes, TripsUIDateSelectorAnalytics tripsUIDateSelectorAnalytics, C42332n c42332n, C0083j c0083j, InterfaceC74589u interfaceC74589u, ContextInput contextInput, String str, List list, Function1 function1, Function1 function12, String str2, InterfaceC24583d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m61008o(interfaceC74590v, m61006m(tripsUIDateSelectorAttributes));
        C68042r.m213549l(interfaceC74590v, tripsUIDateSelectorAnalytics.getSubmitAnalytics().getClientSideAnalytics());
        m61009p(c0083j, interfaceC74589u, interfaceC74590v, contextInput, it, c42332n.getIsSingle(), str, list, function1, function12, c42332n.m133381u(), str2);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m61005l(C0083j c0083j, TripsUIDateSelectorAttributes tripsUIDateSelectorAttributes, InterfaceC74590v interfaceC74590v, Function0 function0, Function1 function1, Function1 function12, String str, List list, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m61000g(c0083j, tripsUIDateSelectorAttributes, interfaceC74590v, function0, function1, function12, str, list, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final TripsUIClickstreamAnalytics m61006m(TripsUIDateSelectorAttributes tripsUIDateSelectorAttributes) {
        return tripsUIDateSelectorAttributes.getClickstreamAnalytics().getTripsDateSelectorClickstreamAnalytics().getSubmitAnalytics().getTripsUIClickstreamAnalytics();
    }

    /* renamed from: n */
    public static final CalendarUpdateSelected m61007n(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new CalendarUpdateSelected(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: o */
    public static final void m61008o(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(m61007n(tripsUIClickstreamAnalytics), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: p */
    public static final void m61009p(C0083j c0083j, final InterfaceC74589u interfaceC74589u, final InterfaceC74590v interfaceC74590v, ContextInput contextInput, InterfaceC24583d interfaceC24583d, boolean z14, String str, List<String> list, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, final Function1<? super Long, ? extends Map<String, String>> function12, String str2, final String str3) {
        if (interfaceC24583d.getSelection().m72622b().isEmpty()) {
            return;
        }
        if (interfaceC24583d.getSelection().m72622b().size() != 1 || z14) {
            LocalDate localDate = (LocalDate) CollectionsKt.m123304G0(interfaceC24583d.getSelection().m72622b());
            LocalDate localDate2 = (LocalDate) CollectionsKt.m123361v0(interfaceC24583d.getSelection().m72622b());
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            DateRangeInput dateRangeInput = new DateRangeInput(new DateInput(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear()), new DateInput(localDate2.getDayOfMonth(), localDate2.getMonthValue(), localDate2.getYear()));
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            C0083j.m233s3(c0083j, new SharedUIAndroid_UpdateTripItemDatesMutation(contextInput, dateRangeInput, companion.m146518b(list), str, companion.m146519c(str2)), null, new Function1() { // from class: cw2.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C20864u.m61010q(objectRef, interfaceC74589u, str3, interfaceC74590v, function1, function12, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [T, java.lang.Long] */
    /* renamed from: q */
    public static final Unit m61010q(Ref.ObjectRef objectRef, InterfaceC74589u interfaceC74589u, String str, InterfaceC74590v interfaceC74590v, Function1 function1, Function1 function12, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Loading) {
            objectRef.f160328d = Long.valueOf(System.currentTimeMillis());
            C89027h.m279702i(interfaceC74589u, str, C78448h.m246334a());
        } else if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            InterfaceC74590v.a.m234672f(interfaceC74590v, ((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getToast().getAnalytics().getReferrerId(), ((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getToast().getAnalytics().getLinkName(), ((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getToast().getAnalytics().getEvent(), null, 8, null);
            function1.invoke(C41063f.m123532s(new C74247k0(new TripsToastSignalPayload(((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getToast().getText(), null, null, null, null, null, false, null, 254, null)), ((SharedUIAndroid_UpdateTripItemDatesMutation.Data) success.mo240752a()).getUpdateTripItemDates().getStatus() == wj4.f205465h ? new C74252n() : null));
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
