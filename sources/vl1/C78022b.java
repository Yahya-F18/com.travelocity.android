package vl1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import re.BookingServicingChangeRedirectPresentationFragment;
import re.BookingServicingClientActionFragment;
import xv3.InterfaceC84103o0;

/* compiled from: RedirectActionQuery.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\f\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcj/b$c;", "state", "Lkotlin/Function1;", "Lre/g3;", "", "onActionSuccess", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/focus/y;", "focusRequester", "b", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vl1.b */
/* loaded from: classes18.dex */
public final class C78022b {

    /* compiled from: RedirectActionQuery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.redirectAction.RedirectActionQueryKt$RedirectActionQuery$2$1$1", m123675f = "RedirectActionQuery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vl1.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f319633d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingChangeRedirectPresentationFragment f319634e;

        /* renamed from: f */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f319635f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(BookingServicingChangeRedirectPresentationFragment bookingServicingChangeRedirectPresentationFragment, Function1<? super BookingServicingClientActionFragment, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f319634e = bookingServicingChangeRedirectPresentationFragment;
            this.f319635f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f319634e, this.f319635f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BookingServicingChangeRedirectPresentationFragment.OnBookingServicingAppNavigation onBookingServicingAppNavigation;
            BookingServicingChangeRedirectPresentationFragment.OnBookingServicingChangeRedirectAction onBookingServicingChangeRedirectAction;
            C23268a.m68194g();
            if (this.f319633d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            BookingServicingChangeRedirectPresentationFragment bookingServicingChangeRedirectPresentationFragment = this.f319634e;
            if (bookingServicingChangeRedirectPresentationFragment != null && (onBookingServicingChangeRedirectAction = bookingServicingChangeRedirectPresentationFragment.getOnBookingServicingChangeRedirectAction()) != null) {
                this.f319635f.invoke(onBookingServicingChangeRedirectAction.getBookingServicingClientActionFragment());
            }
            BookingServicingChangeRedirectPresentationFragment bookingServicingChangeRedirectPresentationFragment2 = this.f319634e;
            if (bookingServicingChangeRedirectPresentationFragment2 != null && (onBookingServicingAppNavigation = bookingServicingChangeRedirectPresentationFragment2.getOnBookingServicingAppNavigation()) != null) {
                this.f319635f.invoke(onBookingServicingAppNavigation.getBookingServicingClientActionFragment());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d2  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245174b(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p061cj.BookingServiceChangeRedirectQuery.Data>> r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r18, androidx.compose.p019ui.Modifier r19, androidx.compose.p019ui.focus.C3143y r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vl1.C78022b.m245174b(n0.d3, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.ui.focus.y, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m245175c(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Modifier modifier, C3143y c3143y, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245174b(interfaceC53426d3, function1, modifier, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
