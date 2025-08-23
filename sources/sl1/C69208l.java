package sl1;

import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import dl1.C22303z;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightSearchCriteriaInput;
import md0.vr0;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.BookingServicingClientActionFragment;
import re.BookingServicingExitDialog;
import sl1.C69208l;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: BookingServicingExitDialog.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aa\u0010\r\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aS\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lre/v4;", "data", "Landroidx/compose/material/f2;", "state", "Lkotlin/Function1;", "Lre/g3;", "", "onClick", "Lkotlin/Function0;", "onClose", "Landroidx/compose/ui/Modifier;", "modifier", "onClickLink", "k", "(Lre/v4;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "o", "(Lre/v4;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sl1.l */
/* loaded from: classes18.dex */
public final class C69208l {

    /* compiled from: BookingServicingExitDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sl1.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingExitDialog f277425d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f277426e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f277427f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f277428g;

        /* renamed from: h */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f277429h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f277430i;

        /* renamed from: j */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f277431j;

        /* compiled from: BookingServicingExitDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sl1.l$a$a, reason: collision with other inner class name */
        public static final class C90134a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ BookingServicingExitDialog f277432d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f277433e;

            /* renamed from: f */
            public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f277434f;

            /* renamed from: g */
            public final /* synthetic */ Modifier f277435g;

            /* renamed from: h */
            public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f277436h;

            /* JADX WARN: Multi-variable type inference failed */
            public C90134a(BookingServicingExitDialog bookingServicingExitDialog, C2738f2 c2738f2, Function1<? super BookingServicingClientActionFragment, Unit> function1, Modifier modifier, Function1<? super BookingServicingClientActionFragment, Unit> function12) {
                this.f277432d = bookingServicingExitDialog;
                this.f277433e = c2738f2;
                this.f277434f = function1;
                this.f277435g = modifier;
                this.f277436h = function12;
            }

            /* renamed from: a */
            public final void m216302a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1728618994, i14, -1, "com.eg.shareduicomponents.bookingservicing.dialog.BookingServicingExitDialog.<anonymous>.<anonymous> (BookingServicingExitDialog.kt:68)");
                }
                C69208l.m216291o(this.f277432d, this.f277433e, this.f277434f, this.f277435g, this.f277436h, interfaceC3048a, C2738f2.f14586e << 3, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m216302a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(BookingServicingExitDialog bookingServicingExitDialog, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, C2738f2 c2738f2, Function1<? super BookingServicingClientActionFragment, Unit> function1, Modifier modifier, Function1<? super BookingServicingClientActionFragment, Unit> function12) {
            this.f277425d = bookingServicingExitDialog;
            this.f277426e = interfaceC74590v;
            this.f277427f = function0;
            this.f277428g = c2738f2;
            this.f277429h = function1;
            this.f277430i = modifier;
            this.f277431j = function12;
        }

        /* renamed from: h */
        public static final Unit m216300h(BookingServicingExitDialog bookingServicingExitDialog, InterfaceC74590v interfaceC74590v, Function0 function0) {
            UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = bookingServicingExitDialog.getSheet().getOnEGDSSheet().getCloseAnalytics().getUisPrimeClientSideAnalytics();
            interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), C22303z.m65199Z(uisPrimeClientSideAnalytics.m120756c()));
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m216301g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(160428539, i14, -1, "com.eg.shareduicomponents.bookingservicing.dialog.BookingServicingExitDialog.<anonymous> (BookingServicingExitDialog.kt:52)");
            }
            interfaceC3048a.mo12271u(-2085152207);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f277425d) | interfaceC3048a.mo12203Q(this.f277426e) | interfaceC3048a.mo12268t(this.f277427f);
            final BookingServicingExitDialog bookingServicingExitDialog = this.f277425d;
            final InterfaceC74590v interfaceC74590v = this.f277426e;
            final Function0<Unit> function0 = this.f277427f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sl1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69208l.a.m216300h(bookingServicingExitDialog, interfaceC74590v, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            String closeAccessibility = this.f277425d.getSheet().getOnEGDSSheet().getCloseAccessibility();
            if (closeAccessibility == null && (closeAccessibility = this.f277425d.getSheet().getOnEGDSSheet().getCloseText()) == null) {
                closeAccessibility = "";
            }
            C87004d.m273024e(new AbstractC7990d.b(function02, closeAccessibility, false, C76975c.m241308e(1728618994, true, new C90134a(this.f277425d, this.f277428g, this.f277429h, this.f277430i, this.f277431j), interfaceC3048a, 54), 4, null), null, this.f277428g, true, false, false, C69220x.f277471a.m216325a(), interfaceC3048a, 1797120 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m216301g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingExitDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.dialog.BookingServicingExitDialogKt$BottomSheetContent$2$1", m123675f = "BookingServicingExitDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: sl1.l$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277437d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingExitDialog f277438e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f277439f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BookingServicingExitDialog bookingServicingExitDialog, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f277438e = bookingServicingExitDialog;
            this.f277439f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f277438e, this.f277439f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f277437d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingExitDialog.DisplayAnalyticsList> listM203357c = this.f277438e.m203357c();
            InterfaceC74590v interfaceC74590v = this.f277439f;
            Iterator<T> it = listM203357c.iterator();
            while (it.hasNext()) {
                UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = ((BookingServicingExitDialog.DisplayAnalyticsList) it.next()).getUisPrimeClientSideAnalytics();
                interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205001h.getRawValue(), C22303z.m65199Z(uisPrimeClientSideAnalytics.m120756c()));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingExitDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.dialog.BookingServicingExitDialogKt$BottomSheetContent$4$2$1$1$1$1", m123675f = "BookingServicingExitDialog.kt", m123676l = {141}, m123677m = "invokeSuspend")
    /* renamed from: sl1.l$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277440d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f277441e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2738f2 c2738f2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f277441e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f277441e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f277440d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f277441e;
                this.f277440d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0119  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216287k(@org.jetbrains.annotations.NotNull final re.BookingServicingExitDialog r19, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2738f2 r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.p019ui.Modifier r23, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl1.C69208l.m216287k(re.v4, androidx.compose.material.f2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m216288l(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m216289m(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m216290n(BookingServicingExitDialog bookingServicingExitDialog, C2738f2 c2738f2, Function1 function1, Function0 function0, Modifier modifier, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216287k(bookingServicingExitDialog, c2738f2, function1, function0, modifier, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fb  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216291o(@org.jetbrains.annotations.NotNull final re.BookingServicingExitDialog r30, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2738f2 r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r32, androidx.compose.p019ui.Modifier r33, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl1.C69208l.m216291o(re.v4, androidx.compose.material.f2, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m216292p(BookingServicingExitDialog bookingServicingExitDialog, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = bookingServicingExitDialog.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m216293q(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m216294r(Function1 function1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(action);
        C84086k.m264625d(interfaceC84103o0, null, null, new c(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m216295s(List list, boolean z14) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m216296t(FlightSearchCriteriaInput flightSearchCriteriaInput) {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m216297u(BookingServicingExitDialog bookingServicingExitDialog, C2738f2 c2738f2, Function1 function1, Modifier modifier, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216291o(bookingServicingExitDialog, c2738f2, function1, modifier, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m216298v(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
