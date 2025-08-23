package sl1;

import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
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
import md0.EnumC51582xt;
import md0.EnumC51792yt;
import md0.vr0;
import nd3.EnumC54971t;
import re.BookingServicingClientActionFragment;
import re.BookingServicingToolbarFragment;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingToolbar.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lre/pe;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lre/g3;", "", "dialogCTAOnClick", "Lkotlin/Function0;", "onToolBarNavigate", "", "isAppShellEnabled", "i", "(Lre/pe;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "Lxv3/o0;", "scope", "Landroidx/compose/material/f2;", "state", "Ltz2/v;", "tracking", "r", "(Lre/pe;Lxv3/o0;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Ltz2/v;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "Lmd0/xt;", "navigationType", "Lnd3/t;", "q", "(Lmd0/xt;)Lnd3/t;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sl1.w */
/* loaded from: classes18.dex */
public final class C69219w {

    /* compiled from: BookingServicingToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.dialog.BookingServicingToolbarKt$BookingServicingToolbar$4$1$1$1", m123675f = "BookingServicingToolbar.kt", m123676l = {114}, m123677m = "invokeSuspend")
    /* renamed from: sl1.w$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277465d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f277466e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f277466e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f277466e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f277465d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f277466e;
                this.f277465d = 1;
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sl1.w$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f277467a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f277468b;

        static {
            int[] iArr = new int[EnumC51792yt.values().length];
            try {
                iArr[EnumC51792yt.f206983h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC51792yt.f206982g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f277467a = iArr;
            int[] iArr2 = new int[EnumC51582xt.values().length];
            try {
                iArr2[EnumC51582xt.f206322g.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC51582xt.f206323h.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC51582xt.f206324i.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC51582xt.f206326k.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC51582xt.f206325j.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f277468b = iArr2;
        }
    }

    /* compiled from: BookingServicingToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.dialog.BookingServicingToolbarKt$getNavigationAction$1$1$1", m123675f = "BookingServicingToolbar.kt", m123676l = {133}, m123677m = "invokeSuspend")
    /* renamed from: sl1.w$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277469d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f277470e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2738f2 c2738f2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f277470e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f277470e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f277469d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f277470e;
                this.f277469d = 1;
                if (c2738f2.m10814n(this) == objM68194g) {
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

    /* JADX WARN: Removed duplicated region for block: B:160:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216314i(@org.jetbrains.annotations.NotNull final re.BookingServicingToolbarFragment r34, androidx.compose.p019ui.Modifier r35, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, boolean r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl1.C69219w.m216314i(re.pe, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m216315j(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m216316k(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m216317l(BookingServicingToolbarFragment bookingServicingToolbarFragment, Modifier modifier, Function1 function1, Function0 function0, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m216314i(bookingServicingToolbarFragment, modifier, function1, function0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m216318m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final boolean m216319n(EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* renamed from: o */
    public static final Unit m216320o(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m216321p(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final EnumC54971t m216322q(EnumC51582xt enumC51582xt) {
        int i14 = enumC51582xt == null ? -1 : b.f277468b[enumC51582xt.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? EnumC54971t.f217475e : EnumC54971t.f217478h : EnumC54971t.f217477g : EnumC54971t.f217476f : EnumC54971t.f217475e : EnumC54971t.f217475e;
    }

    /* renamed from: r */
    public static final Function0<Unit> m216323r(final BookingServicingToolbarFragment bookingServicingToolbarFragment, final InterfaceC84103o0 interfaceC84103o0, final C2738f2 c2738f2, final Function0<Unit> function0, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1916455456);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1916455456, i14, -1, "com.eg.shareduicomponents.bookingservicing.dialog.getNavigationAction (BookingServicingToolbar.kt:129)");
        }
        interfaceC3048a.mo12271u(2039877457);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(bookingServicingToolbarFragment) | interfaceC3048a.mo12203Q(interfaceC84103o0) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12203Q(c2738f2)) || (i14 & 384) == 256) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(function0)) || (i14 & 3072) == 2048) | interfaceC3048a.mo12203Q(interfaceC74590v);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Function0 function02 = new Function0() { // from class: sl1.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C69219w.m216324s(bookingServicingToolbarFragment, interfaceC84103o0, function0, c2738f2, interfaceC74590v);
                }
            };
            interfaceC3048a.mo12187I(function02);
            objMo12199O = function02;
        }
        Function0<Unit> function03 = (Function0) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function03;
    }

    /* renamed from: s */
    public static final Unit m216324s(BookingServicingToolbarFragment bookingServicingToolbarFragment, InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v) {
        if (bookingServicingToolbarFragment.getDialog() != null) {
            C84086k.m264625d(interfaceC84103o0, null, null, new c(c2738f2, null), 3, null);
        } else {
            function0.invoke();
        }
        for (BookingServicingClientActionFragment.AnalyticsList analyticsList : bookingServicingToolbarFragment.getNavigation().getBookingServicingToolbarNavigationFragment().getAction().getBookingServicingClientActionFragment().m200379b()) {
            String referrerId = analyticsList.getClientSideAnalytics().getReferrerId();
            String linkName = analyticsList.getClientSideAnalytics().getLinkName();
            vr0 eventType = analyticsList.getClientSideAnalytics().getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
        return Unit.f159932a;
    }
}
