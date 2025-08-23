package ka3;

import android.content.Context;
import android.view.View;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.appsflyer.attribution.RequestError;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import du3.C23268a;
import gc3.EGDSCalendarNavigationAttributes;
import ik3.PagerState;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import jb3.C36374c;
import jr3.C37921a;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;
import zb3.EGDSCalendarDates;

/* compiled from: EGDSMonthSequenceA11yAnnoucements.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lik3/f;", "pagerState", "", "currentPage", "Lgc3/a;", "calendarNavigationAttributes", "columnCountPerPage", "Lzb3/g;", "dates", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lik3/f;ILgc3/a;ILzb3/g;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "view", "", "Ljava/time/YearMonth;", "months", "b", "(Landroid/content/Context;Landroid/view/View;Ljava/util/List;)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ka3.a */
/* loaded from: classes7.dex */
public final class C39016a {

    /* compiled from: EGDSMonthSequenceA11yAnnoucements.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendarNavigation.flexCalendar.EGDSMonthSequenceA11yAnnoucementsKt$announceMonthForAccessbility$1", m123675f = "EGDSMonthSequenceA11yAnnoucements.kt", m123676l = {RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ka3.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f151240d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f151241e;

        /* renamed from: f */
        public final /* synthetic */ int f151242f;

        /* renamed from: g */
        public final /* synthetic */ Context f151243g;

        /* renamed from: h */
        public final /* synthetic */ View f151244h;

        /* renamed from: i */
        public final /* synthetic */ List<YearMonth> f151245i;

        /* compiled from: EGDSMonthSequenceA11yAnnoucements.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ka3.a$a$a, reason: collision with other inner class name */
        public static final class C89877a extends Lambda implements Function0<Integer> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f151246d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89877a(PagerState pagerState) {
                super(0);
                this.f151246d = pagerState;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(this.f151246d.m104309f());
            }
        }

        /* compiled from: EGDSMonthSequenceA11yAnnoucements.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendarNavigation.flexCalendar.EGDSMonthSequenceA11yAnnoucementsKt$announceMonthForAccessbility$1$3", m123675f = "EGDSMonthSequenceA11yAnnoucements.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: ka3.a$a$b */
        public static final class b extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f151247d;

            /* renamed from: e */
            public final /* synthetic */ Context f151248e;

            /* renamed from: f */
            public final /* synthetic */ View f151249f;

            /* renamed from: g */
            public final /* synthetic */ List<YearMonth> f151250g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, View view, List<YearMonth> list, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f151248e = context;
                this.f151249f = view;
                this.f151250g = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f151248e, this.f151249f, this.f151250g, continuation);
            }

            public final Object invoke(int i14, Continuation<? super Unit> continuation) {
                return ((b) create(Integer.valueOf(i14), continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f151247d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C39016a.m116544b(this.f151248e, this.f151249f, this.f151250g);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
                return invoke(num.intValue(), continuation);
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ka3.a$a$c */
        public static final class c implements InterfaceC5604i<Integer> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f151251d;

            /* renamed from: e */
            public final /* synthetic */ int f151252e;

            /* compiled from: Emitters.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: ka3.a$a$c$a, reason: collision with other inner class name */
            public static final class C89878a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f151253d;

                /* renamed from: e */
                public final /* synthetic */ int f151254e;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendarNavigation.flexCalendar.EGDSMonthSequenceA11yAnnoucementsKt$announceMonthForAccessbility$1$invokeSuspend$$inlined$filter$1$2", m123675f = "EGDSMonthSequenceA11yAnnoucements.kt", m123676l = {223}, m123677m = "emit")
                @SourceDebugExtension
                /* renamed from: ka3.a$a$c$a$a, reason: collision with other inner class name */
                public static final class C89879a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f151255d;

                    /* renamed from: e */
                    public int f151256e;

                    public C89879a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f151255d = obj;
                        this.f151256e |= Integer.MIN_VALUE;
                        return C89878a.this.emit(null, this);
                    }
                }

                public C89878a(InterfaceC5606j interfaceC5606j, int i14) {
                    this.f151253d = interfaceC5606j;
                    this.f151254e = i14;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ka3.C39016a.a.c.C89878a.C89879a
                        if (r0 == 0) goto L13
                        r0 = r6
                        ka3.a$a$c$a$a r0 = (ka3.C39016a.a.c.C89878a.C89879a) r0
                        int r1 = r0.f151256e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f151256e = r1
                        goto L18
                    L13:
                        ka3.a$a$c$a$a r0 = new ka3.a$a$c$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f151255d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f151256e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.f151253d
                        r2 = r5
                        java.lang.Number r2 = (java.lang.Number) r2
                        int r2 = r2.intValue()
                        int r4 = r4.f151254e
                        if (r2 != r4) goto L4a
                        r0.f151256e = r3
                        java.lang.Object r4 = r6.emit(r5, r0)
                        if (r4 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ka3.C39016a.a.c.C89878a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public c(InterfaceC5604i interfaceC5604i, int i14) {
                this.f151251d = interfaceC5604i;
                this.f151252e = i14;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(@NotNull InterfaceC5606j<? super Integer> interfaceC5606j, @NotNull Continuation continuation) {
                Object objCollect = this.f151251d.collect(new C89878a(interfaceC5606j, this.f151252e), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PagerState pagerState, int i14, Context context, View view, List<YearMonth> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f151241e = pagerState;
            this.f151242f = i14;
            this.f151243g = context;
            this.f151244h = view;
            this.f151245i = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f151241e, this.f151242f, this.f151243g, this.f151244h, this.f151245i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f151240d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                c cVar = new c(C53493s2.m167632s(new C89877a(this.f151241e)), this.f151242f);
                b bVar = new b(this.f151243g, this.f151244h, this.f151245i, null);
                this.f151240d = 1;
                if (C5608k.m25696k(cVar, bVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSMonthSequenceA11yAnnoucements.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ka3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f151258d;

        /* renamed from: e */
        public final /* synthetic */ int f151259e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f151260f;

        /* renamed from: g */
        public final /* synthetic */ int f151261g;

        /* renamed from: h */
        public final /* synthetic */ EGDSCalendarDates f151262h;

        /* renamed from: i */
        public final /* synthetic */ int f151263i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PagerState pagerState, int i14, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, int i15, EGDSCalendarDates eGDSCalendarDates, int i16) {
            super(2);
            this.f151258d = pagerState;
            this.f151259e = i14;
            this.f151260f = eGDSCalendarNavigationAttributes;
            this.f151261g = i15;
            this.f151262h = eGDSCalendarDates;
            this.f151263i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C39016a.m116543a(this.f151258d, this.f151259e, this.f151260f, this.f151261g, this.f151262h, interfaceC3048a, C53512x1.m167679a(this.f151263i | 1));
        }
    }

    /* renamed from: a */
    public static final void m116543a(@NotNull PagerState pagerState, int i14, @NotNull EGDSCalendarNavigationAttributes calendarNavigationAttributes, int i15, @NotNull EGDSCalendarDates dates, InterfaceC3048a interfaceC3048a, int i16) {
        int i17;
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(calendarNavigationAttributes, "calendarNavigationAttributes");
        Intrinsics.checkNotNullParameter(dates, "dates");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(160227752);
        if (C3049b.m12463J()) {
            i17 = i16;
            C3049b.m12472S(160227752, i17, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.flexCalendar.announceMonthForAccessbility (EGDSMonthSequenceA11yAnnoucements.kt:27)");
        } else {
            i17 = i16;
        }
        View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        YearMonth yearMonth = (YearMonth) CollectionsKt.m123361v0(dates.m273300a());
        YearMonth yearMonthPlusMonths = yearMonth.plusMonths(C41123b.m123974l(i15 - 1, calendarNavigationAttributes.getMonthCount() - 1));
        Intrinsics.m123812g(yearMonthPlusMonths);
        C90423g0.m167427g(Integer.valueOf(pagerState.m104309f()), new a(pagerState, i14, context, view, C36374c.m108752c(yearMonth, yearMonthPlusMonths), null), interfaceC3048aMo12172C, 64);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(pagerState, i14, calendarNavigationAttributes, i15, dates, i17));
        }
    }

    /* renamed from: b */
    public static final void m116544b(@NotNull Context context, @NotNull View view, @NotNull List<YearMonth> months) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(months, "months");
        int size = months.size();
        if (size != 0) {
            if (size == 1) {
                view.announceForAccessibility(C37921a.m113651c(context, C18376R.string.accessibility_calendar_navigation_now_showing_single_month).m113662l("month", m116545c((YearMonth) CollectionsKt.m123361v0(months))).m113657b().toString());
            } else if (size != 2) {
                view.announceForAccessibility(C37921a.m113651c(context, C18376R.string.accessibility_calendar_navigation_now_showing_month_range).m113662l("start_month", m116545c((YearMonth) CollectionsKt.m123361v0(months))).m113662l("end_month", m116545c((YearMonth) CollectionsKt.m123304G0(months))).m113657b().toString());
            } else {
                view.announceForAccessibility(C37921a.m113651c(context, C18376R.string.accessibility_calendar_navigation_now_showing_two_months).m113662l("first_month", m116545c((YearMonth) CollectionsKt.m123361v0(months))).m113662l("second_month", m116545c((YearMonth) CollectionsKt.m123304G0(months))).m113657b().toString());
            }
        }
    }

    /* renamed from: c */
    public static final String m116545c(YearMonth yearMonth) {
        return yearMonth.format(DateTimeFormatter.ofPattern("MMMM", Locale.getDefault()));
    }
}
