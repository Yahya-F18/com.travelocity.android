package yi2;

import aj2.InterfaceC1111s1;
import android.text.format.DateFormat;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import md0.DateInput;
import md0.DateRangeInput;
import md0.PropertySearchCriteriaInput;
import mr1.C53092a;
import mr1.C53099h;
import rc3.EGDSTextInputAttributes;
import sb3.IconData;
import vj0.InterfaceC77835d;
import wi2.C79495d;
import xi2.AbstractC83026e;
import xi2.C83024c;
import xv3.InterfaceC84103o0;

/* compiled from: InquiryDatePicker.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aC\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001aG\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 ²\u0006\u000e\u0010\u001e\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/lc0;", "dateRangeInput", "Laj2/s1;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "newDatesSelected", "n", "(Lmd0/lc0;Laj2/s1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lrc3/b;", "attributesFirst", "attributesSecond", "Lsb3/s;", "iconData", "", "enabled", "Lkotlin/Function0;", "click", "j", "(Lrc3/b;Lrc3/b;Lsb3/s;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lmd0/fc0;", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "B", "(Lmd0/fc0;)Ljava/time/LocalDate;", "", "A", "(Ljava/time/LocalDate;)Ljava/lang/String;", "checkInValue", "checkOutValue", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yi2.d0 */
/* loaded from: classes2.dex */
public final class C85520d0 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: yi2.d0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f352913d;

        /* renamed from: e */
        public /* synthetic */ Object f352914e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f352915f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f352916g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f352917h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f352918i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f352915f = interfaceC77835d;
            this.f352916g = coroutineContext;
            this.f352917h = function1;
            this.f352918i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f352915f, this.f352916g, this.f352917h, this.f352918i, continuation);
            aVar.f352914e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f352913d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f352914e;
            this.f352915f.subscribe(Reflection.m123839c(C53092a.class), interfaceC84103o0, this.f352916g, this.f352917h, this.f352918i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InquiryDatePicker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.offersinquiry.components.InquiryDatePickerKt$InquiryDatePicker$2$1", m123675f = "InquiryDatePicker.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yi2.d0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f352919d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1111s1 f352920e;

        /* renamed from: f */
        public final /* synthetic */ LocalDate f352921f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f352922g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1111s1 interfaceC1111s1, LocalDate localDate, InterfaceC53449i1<String> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f352920e = interfaceC1111s1;
            this.f352921f = localDate;
            this.f352922g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f352920e, this.f352921f, this.f352922g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f352919d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C79495d.m250666e(this.f352920e, "checkInDate", C85520d0.m268756u(this.f352922g), this.f352921f, false, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InquiryDatePicker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.offersinquiry.components.InquiryDatePickerKt$InquiryDatePicker$3$1", m123675f = "InquiryDatePicker.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yi2.d0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f352923d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1111s1 f352924e;

        /* renamed from: f */
        public final /* synthetic */ LocalDate f352925f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f352926g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC1111s1 interfaceC1111s1, LocalDate localDate, InterfaceC53449i1<String> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f352924e = interfaceC1111s1;
            this.f352925f = localDate;
            this.f352926g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f352924e, this.f352925f, this.f352926g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f352923d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C79495d.m250666e(this.f352924e, "checkOutDate", C85520d0.m268758w(this.f352926g), this.f352925f, false, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final String m268734A(LocalDate localDate) {
        String str = localDate.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EE, MMM d")));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* renamed from: B */
    public static final LocalDate m268735B(DateInput dateInput) {
        return LocalDate.of(dateInput.getYear(), dateInput.getMonth(), dateInput.getDay());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010e  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268745j(final rc3.EGDSTextInputAttributes r31, final rc3.EGDSTextInputAttributes r32, final sb3.IconData r33, final boolean r34, androidx.compose.p019ui.Modifier r35, final kotlin.jvm.functions.Function0<kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yi2.C85520d0.m268745j(rc3.b, rc3.b, sb3.s, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final InterfaceC53449i1 m268746k(EGDSTextInputAttributes eGDSTextInputAttributes) {
        return C53513x2.m167685f(eGDSTextInputAttributes.getInputValue(), null, 2, null);
    }

    /* renamed from: l */
    public static final InterfaceC53449i1 m268747l(EGDSTextInputAttributes eGDSTextInputAttributes) {
        return C53513x2.m167685f(eGDSTextInputAttributes.getInputValue(), null, 2, null);
    }

    /* renamed from: m */
    public static final Unit m268748m(EGDSTextInputAttributes eGDSTextInputAttributes, EGDSTextInputAttributes eGDSTextInputAttributes2, IconData iconData, boolean z14, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268745j(eGDSTextInputAttributes, eGDSTextInputAttributes2, iconData, z14, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014e  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268749n(final md0.DateRangeInput r29, @org.jetbrains.annotations.NotNull final aj2.InterfaceC1111s1 r30, androidx.compose.p019ui.Modifier r31, kotlin.jvm.functions.Function1<? super md0.DateRangeInput, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yi2.C85520d0.m268749n(md0.lc0, aj2.s1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m268750o(DateRangeInput dateRangeInput) {
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m268751p(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m268757v(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m268752q(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m268759x(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m268753r(InterfaceC77835d interfaceC77835d, PropertySearchCriteriaInput propertySearchCriteriaInput) {
        interfaceC77835d.publish(new C53099h(new C53099h.OpenCalendarPayload(propertySearchCriteriaInput, "SINGLE_UNIT_VR")));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m268754s(InterfaceC1111s1 interfaceC1111s1, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C53092a signal) {
        DateInput end;
        DateInput start;
        Intrinsics.checkNotNullParameter(signal, "signal");
        C53092a.DatesChangedPayload payload = signal.getPayload();
        AbstractC83026e abstractC83026eMo3571t1 = interfaceC1111s1.mo3571t1("checkInDate");
        LocalDate localDateM268735B = null;
        C83024c c83024c = abstractC83026eMo3571t1 instanceof C83024c ? (C83024c) abstractC83026eMo3571t1 : null;
        AbstractC83026e abstractC83026eMo3571t12 = interfaceC1111s1.mo3571t1("checkOutDate");
        C83024c c83024c2 = abstractC83026eMo3571t12 instanceof C83024c ? (C83024c) abstractC83026eMo3571t12 : null;
        m268757v(interfaceC53449i1, payload.getStartDateString());
        if (c83024c != null) {
            c83024c.m262128o(m268756u(interfaceC53449i1));
        }
        if (c83024c != null) {
            DateRangeInput dateRangeInput = payload.getDateRangeInput();
            c83024c.m262127n((dateRangeInput == null || (start = dateRangeInput.getStart()) == null) ? null : m268735B(start));
        }
        m268759x(interfaceC53449i12, payload.getEndDateString());
        if (c83024c2 != null) {
            c83024c2.m262128o(m268758w(interfaceC53449i12));
        }
        if (c83024c2 != null) {
            DateRangeInput dateRangeInput2 = payload.getDateRangeInput();
            if (dateRangeInput2 != null && (end = dateRangeInput2.getEnd()) != null) {
                localDateM268735B = m268735B(end);
            }
            c83024c2.m262127n(localDateM268735B);
        }
        interfaceC1111s1.mo3569l1("checkInDate", c83024c);
        interfaceC1111s1.mo3569l1("checkOutDate", c83024c2);
        function1.invoke(payload.getDateRangeInput());
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m268755t(DateRangeInput dateRangeInput, InterfaceC1111s1 interfaceC1111s1, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268749n(dateRangeInput, interfaceC1111s1, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final String m268756u(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: v */
    public static final void m268757v(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: w */
    public static final String m268758w(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: x */
    public static final void m268759x(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }
}
