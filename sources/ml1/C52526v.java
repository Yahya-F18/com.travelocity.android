package ml1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import re.BookingServicingErrorSummaryFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingErrorSummary.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lre/r4;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/focus/y;", "focusRequester", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/r4;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;II)V", "Lre/r4$b;", "", PhoneLaunchActivity.TAG, "(Lre/r4$b;)Ljava/lang/String;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml1.v */
/* loaded from: classes18.dex */
public final class C52526v {

    /* compiled from: BookingServicingErrorSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.common.BookingServicingErrorSummaryKt$BookingServicingErrorSummary$2$1", m123675f = "BookingServicingErrorSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ml1.v$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210315d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingErrorSummaryFragment f210316e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f210317f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingErrorSummaryFragment bookingServicingErrorSummaryFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f210316e = bookingServicingErrorSummaryFragment;
            this.f210317f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f210316e, this.f210317f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f210315d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingErrorSummaryFragment.DisplayAnalytic> listM202610a = this.f210316e.m202610a();
            if (listM202610a != null) {
                InterfaceC74590v interfaceC74590v = this.f210317f;
                Iterator<T> it = listM202610a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((BookingServicingErrorSummaryFragment.DisplayAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0210  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m165060c(@org.jetbrains.annotations.NotNull final re.BookingServicingErrorSummaryFragment r16, androidx.compose.p019ui.Modifier r17, androidx.compose.p019ui.focus.C3143y r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52526v.m165060c(re.r4, androidx.compose.ui.Modifier, androidx.compose.ui.focus.y, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m165061d(BookingServicingErrorSummaryFragment.ErrorMessage errorMessage, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(m165063f(errorMessage), null, null, 6, null));
        C77035t.m241632d0(clearAndSetSemantics, m165063f(errorMessage));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m165062e(BookingServicingErrorSummaryFragment bookingServicingErrorSummaryFragment, Modifier modifier, C3143y c3143y, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165060c(bookingServicingErrorSummaryFragment, modifier, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final String m165063f(@NotNull BookingServicingErrorSummaryFragment.ErrorMessage errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "<this>");
        StringBuilder sb4 = new StringBuilder();
        String heading = errorMessage.getUiBanner().getHeading();
        if (heading == null) {
            heading = "";
        }
        sb4.append(heading);
        sb4.append(errorMessage.getUiBanner().getMessage());
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
