package nl1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import em1.AbstractC25168b;
import iz2.InterfaceC35841c;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p061cj.BookingServicingBookingDetailsQuery;
import re.BookingServicingClientActionFragment;
import re.BookingServicingFlightsTripSummaryCardFragment;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingBookingDetailsQueryView.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ao\u0010\u0010\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcj/g$e;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "displayLoadingOverride", "Lkotlin/Function1;", "Lre/g3;", "", "onAction", "Lre/v6;", "onSuccess", "Liz2/c;", "forceRefresh", "e", "(Ln0/d3;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nl1.e */
/* loaded from: classes18.dex */
public final class C55404e {

    /* compiled from: BookingServicingBookingDetailsQueryView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.common.bookingDetails.details.BookingServicingBookingDetailsQueryViewKt$BookingServicingBookingDetailsQueryView$4$1", m123675f = "BookingServicingBookingDetailsQueryView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nl1.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f219392d;

        /* renamed from: e */
        public final /* synthetic */ Function1<BookingServicingFlightsTripSummaryCardFragment, Unit> f219393e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BookingServicingBookingDetailsQuery.Data>> f219394f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super BookingServicingFlightsTripSummaryCardFragment, Unit> function1, InterfaceC53426d3<? extends AbstractC76863d<BookingServicingBookingDetailsQuery.Data>> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f219393e = function1;
            this.f219394f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f219393e, this.f219394f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BookingServicingBookingDetailsQuery.BookingDetails bookingDetails;
            BookingServicingBookingDetailsQuery.DetailsAndPriceSummaryView detailsAndPriceSummaryView;
            BookingServicingBookingDetailsQuery.DetailsAndPriceSummaryView1 detailsAndPriceSummaryView2;
            BookingServicingBookingDetailsQuery.BookingDetails1 bookingDetails2;
            C23268a.m68194g();
            if (this.f219392d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Function1<BookingServicingFlightsTripSummaryCardFragment, Unit> function1 = this.f219393e;
            BookingServicingBookingDetailsQuery.Data dataMo240752a = this.f219394f.getValue().mo240752a();
            function1.invoke((dataMo240752a == null || (bookingDetails = dataMo240752a.getBookingDetails()) == null || (detailsAndPriceSummaryView = bookingDetails.getDetailsAndPriceSummaryView()) == null || (detailsAndPriceSummaryView2 = detailsAndPriceSummaryView.getDetailsAndPriceSummaryView()) == null || (bookingDetails2 = detailsAndPriceSummaryView2.getBookingDetails()) == null) ? null : bookingDetails2.getBookingServicingFlightsTripSummaryCardFragment());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0143  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172521e(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p061cj.BookingServicingBookingDetailsQuery.Data>> r17, androidx.compose.p019ui.Modifier r18, boolean r19, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super re.BookingServicingFlightsTripSummaryCardFragment, kotlin.Unit> r21, iz2.InterfaceC35841c r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl1.C55404e.m172521e(n0.d3, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m172522f(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m172523g(BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment) {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m172524h(InterfaceC35841c interfaceC35841c, AbstractC25168b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC25168b.a) {
            interfaceC35841c.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m172525i(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, boolean z14, Function1 function1, Function1 function12, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172521e(interfaceC53426d3, modifier, z14, function1, function12, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
