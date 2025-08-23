package ol1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.util.List;
import kl1.BookingServicingCardProperties;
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
import md0.FlightSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p061cj.BookingServicingTravelersPlaybackQuery;
import re.BookingServicingCardFragment;
import re.BookingServicingClientActionFragment;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingTravelersPlaybackQuery.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\u000e\u001a\u00020\f2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcj/t$d;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkl1/o;", "properties", "", "displayLoadingOverride", "Lkotlin/Function1;", "Lre/q1;", "", "onSuccess", PhoneLaunchActivity.TAG, "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkl1/o;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcj/t$e;", "l", "(Lcj/t$e;)Lre/q1;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ol1.f */
/* loaded from: classes18.dex */
public final class C57907f {

    /* compiled from: BookingServicingTravelersPlaybackQuery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.common.bookingDetails.travelersPlayback.BookingServicingTravelersPlaybackQueryKt$BookingServicingTravelersPlaybackQuery$2$1$1", m123675f = "BookingServicingTravelersPlaybackQuery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ol1.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230248d;

        /* renamed from: e */
        public final /* synthetic */ Function1<BookingServicingCardFragment, Unit> f230249e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BookingServicingTravelersPlaybackQuery.Data>> f230250f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super BookingServicingCardFragment, Unit> function1, InterfaceC53426d3<? extends AbstractC76863d<BookingServicingTravelersPlaybackQuery.Data>> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f230249e = function1;
            this.f230250f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f230249e, this.f230250f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BookingServicingTravelersPlaybackQuery.BookingDetails bookingDetails;
            BookingServicingTravelersPlaybackQuery.TravelersPlaybackView travelersPlaybackView;
            BookingServicingTravelersPlaybackQuery.TravelersPlayback travelersPlayback;
            C23268a.m68194g();
            if (this.f230248d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Function1<BookingServicingCardFragment, Unit> function1 = this.f230249e;
            BookingServicingTravelersPlaybackQuery.Data dataMo240752a = this.f230250f.getValue().mo240752a();
            function1.invoke((dataMo240752a == null || (bookingDetails = dataMo240752a.getBookingDetails()) == null || (travelersPlaybackView = bookingDetails.getTravelersPlaybackView()) == null || (travelersPlayback = travelersPlaybackView.getTravelersPlayback()) == null) ? null : C57907f.m181119l(travelersPlayback));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0196  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m181113f(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p061cj.BookingServicingTravelersPlaybackQuery.Data>> r18, androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final kl1.BookingServicingCardProperties r20, boolean r21, kotlin.jvm.functions.Function1<? super re.BookingServicingCardFragment, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ol1.C57907f.m181113f(n0.d3, androidx.compose.ui.Modifier, kl1.o, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m181114g(BookingServicingCardFragment bookingServicingCardFragment) {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m181115h(BookingServicingClientActionFragment bookingServicingClientActionFragment) {
        Intrinsics.checkNotNullParameter(bookingServicingClientActionFragment, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m181116i(List list, boolean z14) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m181117j(FlightSearchCriteriaInput flightSearchCriteriaInput) {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m181118k(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, BookingServicingCardProperties bookingServicingCardProperties, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m181113f(interfaceC53426d3, modifier, bookingServicingCardProperties, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final BookingServicingCardFragment m181119l(@NotNull BookingServicingTravelersPlaybackQuery.TravelersPlayback travelersPlayback) {
        Intrinsics.checkNotNullParameter(travelersPlayback, "<this>");
        BookingServicingTravelersPlaybackQuery.Card card = travelersPlayback.getCard();
        if (card != null) {
            return card.getBookingServicingCardFragment();
        }
        return null;
    }
}
