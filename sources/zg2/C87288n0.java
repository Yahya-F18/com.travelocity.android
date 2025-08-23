package zg2;

import android.text.format.DateFormat;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.PropertySearchCriteriaInput;
import mr1.C53092a;
import mr1.C53099h;
import org.jetbrains.annotations.NotNull;
import rv0.CalendarClosed;
import rv0.Event;
import rv0.Experience;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xh2.AbstractC82992a;
import xv3.InterfaceC84103o0;

/* compiled from: PropertyPriceSummaryDateSelector.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aY\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\t0\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u001b\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\u0018*\u00020\u0019H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\u0002*\u00020\u0019H\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010\"\u001a\u00020\t*\u00020!H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006(²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010'\u001a\u0004\u0018\u00010&8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lmd0/w23;", "propertySearchCriteriaInput", "Lzg2/f0;", "config", "Lkotlin/Function0;", "", "onCalendarError", "Lkotlin/Function1;", "Lmd0/lc0;", "onDatesChanged", "h", "(Lmd0/u40;Ljava/lang/String;Lmd0/w23;Lzg2/f0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lxh2/a$a;", "calendarAction", "startDateString", "endDateString", "selectedDates", "Lzg2/c;", "y", "(Lxh2/a$a;Ljava/lang/String;Ljava/lang/String;Lmd0/lc0;)Lzg2/c;", "Lmd0/fc0;", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "B", "(Lmd0/fc0;)Ljava/time/LocalDate;", "A", "(Ljava/time/LocalDate;)Lmd0/fc0;", "x", "(Ljava/time/LocalDate;)Ljava/lang/String;", "Ltz2/v;", "z", "(Ltz2/v;)V", "", "showCalendar", "Lmr1/h$a;", "inquirySignalPayload", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.n0 */
/* loaded from: classes19.dex */
public final class C87288n0 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zg2.n0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361329d;

        /* renamed from: e */
        public /* synthetic */ Object f361330e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f361331f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f361332g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f361333h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f361334i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f361331f = interfaceC77835d;
            this.f361332g = coroutineContext;
            this.f361333h = function1;
            this.f361334i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f361331f, this.f361332g, this.f361333h, this.f361334i, continuation);
            aVar.f361330e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361329d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f361330e;
            this.f361331f.subscribe(Reflection.m123839c(C53099h.class), interfaceC84103o0, this.f361332g, this.f361333h, this.f361334i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zg2.n0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361335d;

        /* renamed from: e */
        public /* synthetic */ Object f361336e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f361337f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f361338g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f361339h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f361340i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f361337f = interfaceC77835d;
            this.f361338g = coroutineContext;
            this.f361339h = function1;
            this.f361340i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f361337f, this.f361338g, this.f361339h, this.f361340i, continuation);
            bVar.f361336e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361335d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f361336e;
            this.f361337f.subscribe(Reflection.m123839c(C87307s.class), interfaceC84103o0, this.f361338g, this.f361339h, this.f361340i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: A */
    public static final DateInput m274150A(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        int year = localDate.getYear();
        return new DateInput(localDate.getDayOfMonth(), localDate.getMonthValue(), year);
    }

    /* renamed from: B */
    public static final LocalDate m274151B(DateInput dateInput) {
        return LocalDate.of(dateInput.getYear(), dateInput.getMonth(), dateInput.getDay());
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274159h(@org.jetbrains.annotations.NotNull final md0.ContextInput r29, @org.jetbrains.annotations.NotNull final java.lang.String r30, final md0.PropertySearchCriteriaInput r31, @org.jetbrains.annotations.NotNull final zg2.PropertyPriceSummaryDateSelectorConfig r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function1<? super md0.DateRangeInput, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.C87288n0.m274159h(md0.u40, java.lang.String, md0.w23, zg2.f0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m274160i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final String m274161j(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: k */
    public static final void m274162k(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: l */
    public static final C53099h.OpenCalendarPayload m274163l(InterfaceC53449i1<C53099h.OpenCalendarPayload> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final void m274164m(InterfaceC53449i1<C53099h.OpenCalendarPayload> interfaceC53449i1, C53099h.OpenCalendarPayload openCalendarPayload) {
        interfaceC53449i1.setValue(openCalendarPayload);
    }

    /* renamed from: n */
    public static final Unit m274165n(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C53099h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m274164m(interfaceC53449i1, it.getPayload());
        m274172u(interfaceC53449i12, true);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m274166o(InterfaceC53449i1 interfaceC53449i1, C87307s it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m274172u(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m274167p(InterfaceC53449i1 interfaceC53449i1) {
        m274172u(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m274168q(DateRangeInput dateRangeInput, InterfaceC77835d interfaceC77835d, Function1 function1, InterfaceC74590v interfaceC74590v, Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, AbstractC82992a calendarAction) {
        Intrinsics.checkNotNullParameter(calendarAction, "calendarAction");
        if (calendarAction instanceof AbstractC82992a.OnDatesSubmitted) {
            DateSubmitData dateSubmitDataM274176y = m274176y((AbstractC82992a.OnDatesSubmitted) calendarAction, m274173v(interfaceC53449i1), m274161j(interfaceC53449i12), dateRangeInput);
            m274174w(interfaceC53449i1, dateSubmitDataM274176y.getStartDateString());
            m274162k(interfaceC53449i12, dateSubmitDataM274176y.getEndDateString());
            if (m274163l(interfaceC53449i13) != null) {
                interfaceC77835d.publish(new C53092a(new C53092a.DatesChangedPayload(dateSubmitDataM274176y.getStartDateString(), dateSubmitDataM274176y.getEndDateString(), dateSubmitDataM274176y.getDateRangeInput())));
            } else {
                function1.invoke(dateSubmitDataM274176y.getDateRangeInput());
            }
            m274177z(interfaceC74590v);
        } else if (!(calendarAction instanceof AbstractC82992a.OnSelectedDates) && !(calendarAction instanceof AbstractC82992a.OnPlaybackClick)) {
            if (Intrinsics.m123810e(calendarAction, AbstractC82992a.e.f342477a)) {
                m274172u(interfaceC53449i14, false);
                m274164m(interfaceC53449i13, null);
            } else {
                if (!Intrinsics.m123810e(calendarAction, AbstractC82992a.b.f342473a)) {
                    throw new NoWhenBranchMatchedException();
                }
                function0.invoke();
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m274169r(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, PropertyPriceSummaryDateSelectorConfig propertyPriceSummaryDateSelectorConfig, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274159h(contextInput, str, propertySearchCriteriaInput, propertyPriceSummaryDateSelectorConfig, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m274170s(DateRangeInput dateRangeInput) {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final boolean m274171t(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final void m274172u(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: v */
    public static final String m274173v(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: w */
    public static final void m274174w(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    @NotNull
    /* renamed from: x */
    public static final String m274175x(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        String str = localDate.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EE, MMM d")));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* renamed from: y */
    public static final DateSubmitData m274176y(AbstractC82992a.OnDatesSubmitted onDatesSubmitted, String str, String str2, DateRangeInput dateRangeInput) {
        LocalDate localDate = (LocalDate) CollectionsKt.firstOrNull(onDatesSubmitted.getSelectionState().getSelection().m72622b());
        LocalDate localDate2 = (LocalDate) CollectionsKt.m123306I0(onDatesSubmitted.getSelectionState().getSelection().m72622b());
        if (Intrinsics.m123810e(localDate, localDate2)) {
            localDate2 = null;
            localDate = null;
        }
        String strM274175x = localDate != null ? m274175x(localDate) : null;
        if (strM274175x == null) {
            strM274175x = "";
        }
        String strM274175x2 = localDate2 != null ? m274175x(localDate2) : null;
        String str3 = strM274175x2 != null ? strM274175x2 : "";
        if (localDate2 == null || localDate == null) {
            return (localDate2 == null && localDate == null) ? new DateSubmitData(strM274175x, str3, null) : new DateSubmitData(strM274175x, str3, null);
        }
        DateRangeInput dateRangeInput2 = new DateRangeInput(m274150A(localDate2), m274150A(localDate));
        if (!Intrinsics.m123810e(dateRangeInput2, dateRangeInput)) {
            dateRangeInput = dateRangeInput2;
        }
        return new DateSubmitData(strM274175x, str3, dateRangeInput);
    }

    /* renamed from: z */
    public static final void m274177z(InterfaceC74590v interfaceC74590v) {
        InterfaceC74590v.a.m234668b(interfaceC74590v, CalendarClosed.INSTANCE.m207272a(Event.INSTANCE.m207275a().m207274a(), new Experience("Product Details", null, 2, null)).m207271a(), null, 2, null);
    }
}
