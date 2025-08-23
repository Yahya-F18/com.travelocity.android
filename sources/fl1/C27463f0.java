package fl1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import bc3.C6361b;
import du3.C23268a;
import ec3.InterfaceC24583d;
import ec3.Selection;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EGDSSingleDatePickerFragment;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.TemporalAccessor;
import java.util.List;
import jl1.C37067f;
import ke.Date;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lc3.EGDSDateSelectorAttributes;
import re.BookingServicingCustomTriggerDatePickerFragment;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingCustomTriggerDatePickerFragment.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\u001a\u0086\u0001\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062O\u0010\u0011\u001aK\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0082\u0001\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2O\u0010\u0011\u001aK\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00100\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010!\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t¢\u0006\u0004\b!\u0010\"¨\u0006'²\u0006\u000e\u0010$\u001a\u0004\u0018\u00010#8\nX\u008a\u0084\u0002²\u0006\u0012\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0%8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/u3;", "data", "Lbc3/b;", "scroller", "", "isSingle", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "startDate", "endDate", "Lj10/q$b;", "datePicker", "", "onDoneButtonClicked", "g", "(Landroidx/compose/ui/Modifier;Lre/u3;Lbc3/b;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lec3/d;", "selectionState", "Llc3/a;", "dateSelectorAttributes", "Ljl1/f;", "viewModel", "Lke/z;", "upperBound", "dateSelector", "r", "(Lec3/d;Llc3/a;Ljl1/f;Lke/z;Lkotlin/jvm/functions/Function3;)V", "Ljava/time/LocalDate;", "pattern", "q", "(Ljava/time/LocalDate;Ljava/lang/String;)Ljava/lang/String;", "", "currentMonth", "", "initialDates", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fl1.f0 */
/* loaded from: classes18.dex */
public final class C27463f0 {

    /* compiled from: BookingServicingCustomTriggerDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.BookingServicingCustomTriggerDatePickerFragmentKt$BookingServicingCustomTriggerDatePicker$1$1", m123675f = "BookingServicingCustomTriggerDatePickerFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fl1.f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101073d;

        /* renamed from: e */
        public final /* synthetic */ C37067f f101074e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Integer> f101075f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C37067f c37067f, InterfaceC53426d3<Integer> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f101074e = c37067f;
            this.f101075f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f101074e, this.f101075f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101073d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Integer numM81746h = C27463f0.m81746h(this.f101075f);
            if (numM81746h != null) {
                this.f101074e.m110877K3(numM81746h.intValue());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingCustomTriggerDatePickerFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.BookingServicingCustomTriggerDatePickerFragmentKt$BookingServicingCustomTriggerDatePicker$4$1$1", m123675f = "BookingServicingCustomTriggerDatePickerFragment.kt", m123676l = {117}, m123677m = "invokeSuspend")
    /* renamed from: fl1.f0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101076d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f101077e;

        /* renamed from: f */
        public final /* synthetic */ C37067f f101078f;

        /* renamed from: g */
        public final /* synthetic */ C6361b f101079g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC24583d interfaceC24583d, C37067f c37067f, C6361b c6361b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f101077e = interfaceC24583d;
            this.f101078f = c37067f;
            this.f101079g = c6361b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f101077e, this.f101078f, this.f101079g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f101076d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                int iIndexOf = this.f101078f.m110895z3().m273300a().indexOf(YearMonth.from((TemporalAccessor) CollectionsKt.m123361v0(this.f101077e.getSelection().m72622b())));
                C6361b c6361b = this.f101079g;
                this.f101076d = 1;
                if (c6361b.m27726d(iIndexOf, 0, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81745g(androidx.compose.p019ui.Modifier r32, @org.jetbrains.annotations.NotNull final re.BookingServicingCustomTriggerDatePickerFragment r33, bc3.C6361b r34, boolean r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super j10.EGDSOpenDatePickerActionFragment.DatePicker, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 995
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.C27463f0.m81745g(androidx.compose.ui.Modifier, re.u3, bc3.b, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Integer m81746h(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final Unit m81747i(C37067f c37067f) {
        c37067f.m110874H3();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m81748j(C37067f c37067f) {
        c37067f.m110879M3();
        c37067f.m110875I3();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m81749k(InterfaceC84103o0 interfaceC84103o0, InterfaceC24583d interfaceC24583d, C37067f c37067f, C6361b c6361b) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(interfaceC24583d, c37067f, c6361b, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m81750l(InterfaceC24583d interfaceC24583d, C37067f c37067f, BookingServicingCustomTriggerDatePickerFragment bookingServicingCustomTriggerDatePickerFragment, Function3 function3, InterfaceC24583d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EGDSDateSelectorAttributes dateSelectorAttributes = c37067f.getDateSelectorAttributes();
        EGDSSingleDatePickerFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = bookingServicingCustomTriggerDatePickerFragment.getDatePicker().getEGDSSingleDatePickerFragment().getValidDaysUpperBoundInclusive();
        m81756r(interfaceC24583d, dateSelectorAttributes, c37067f, validDaysUpperBoundInclusive != null ? validDaysUpperBoundInclusive.getDate() : null, function3);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m81751m(Modifier modifier, BookingServicingCustomTriggerDatePickerFragment bookingServicingCustomTriggerDatePickerFragment, C6361b c6361b, boolean z14, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81745g(modifier, bookingServicingCustomTriggerDatePickerFragment, c6361b, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final List<LocalDate> m81752n(InterfaceC53449i1<List<LocalDate>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: o */
    public static final Unit m81753o(C37067f c37067f, Selection selection, Selection newSelection) {
        Intrinsics.checkNotNullParameter(selection, "<unused var>");
        Intrinsics.checkNotNullParameter(newSelection, "newSelection");
        c37067f.m110878L3(newSelection);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m81755q(java.time.LocalDate r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "MMM d"
            r1 = 0
            if (r4 == 0) goto Lf
            int r2 = r4.length()
            if (r2 <= 0) goto Lc
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 != 0) goto L10
        Lf:
            r4 = r0
        L10:
            java.time.format.DateTimeFormatter r4 = java.time.format.DateTimeFormatter.ofPattern(r4)     // Catch: java.lang.IllegalArgumentException -> L15
            goto L19
        L15:
            java.time.format.DateTimeFormatter r4 = java.time.format.DateTimeFormatter.ofPattern(r0)
        L19:
            if (r3 == 0) goto L1f
            java.lang.String r1 = r3.format(r4)
        L1f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.C27463f0.m81755q(java.time.LocalDate, java.lang.String):java.lang.String");
    }

    /* renamed from: r */
    public static final void m81756r(InterfaceC24583d interfaceC24583d, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, C37067f c37067f, Date date, Function3<? super String, ? super String, ? super EGDSOpenDatePickerActionFragment.DatePicker, Unit> function3) {
        LocalDate localDatePlusDays;
        LocalDate localDate = (LocalDate) CollectionsKt.firstOrNull(interfaceC24583d.getSelection().m72622b());
        if (eGDSDateSelectorAttributes.getIsSingle() || interfaceC24583d.getSelection().m72622b().isEmpty()) {
            localDatePlusDays = null;
        } else {
            LocalDate localDate2 = (LocalDate) CollectionsKt.m123361v0(interfaceC24583d.getSelection().m72622b());
            localDatePlusDays = (LocalDate) CollectionsKt.m123304G0(interfaceC24583d.getSelection().m72622b());
            Object objG0 = CollectionsKt.m123304G0(interfaceC24583d.getSelection().m72622b());
            boolean startEndRangeSameDate = interfaceC24583d.getSelection().getStartEndRangeSameDate();
            if (date != null) {
                objG0 = LocalDate.of(date.getYear(), date.getMonth(), date.getDay());
            }
            if (Intrinsics.m123810e(localDate2, localDatePlusDays) && !Intrinsics.m123810e(localDate2, objG0) && !startEndRangeSameDate) {
                localDatePlusDays = localDatePlusDays.plusDays(1L);
            }
        }
        c37067f.m110876J3();
        function3.invoke(m81755q(localDate, c37067f.getDateFormat()), m81755q(localDatePlusDays, c37067f.getDateFormat()), c37067f.m110871E3(localDate));
    }
}
