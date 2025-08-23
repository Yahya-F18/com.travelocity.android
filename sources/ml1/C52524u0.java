package ml1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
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
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.BookingServicingClientActionFragment;
import re.BookingServicingLink;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingLink.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/x8;", "data", "Lkotlin/Function1;", "Lre/g3;", "", "onClick", "e", "(Landroidx/compose/ui/Modifier;Lre/x8;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "isFocused", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml1.u0 */
/* loaded from: classes18.dex */
public final class C52524u0 {

    /* compiled from: BookingServicingLink.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.common.BookingServicingLinkKt$BookingServicingLink$2$1", m123675f = "BookingServicingLink.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ml1.u0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210312d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingLink f210313e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f210314f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingLink bookingServicingLink, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f210313e = bookingServicingLink;
            this.f210314f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f210313e, this.f210314f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f210312d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingLink.DisplayAnalytic> listM203787c = this.f210313e.m203787c();
            if (listM203787c != null) {
                InterfaceC74590v interfaceC74590v = this.f210314f;
                Iterator<T> it = listM203787c.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((BookingServicingLink.DisplayAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m165049e(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final re.BookingServicingLink r17, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52524u0.m165049e(androidx.compose.ui.Modifier, re.x8, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m165050f(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final boolean m165051g(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final Unit m165052h(BookingServicingLink bookingServicingLink, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, bookingServicingLink.getLink().getEgdsStandardLink().getText());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m165053i(Function1 function1, BookingServicingLink bookingServicingLink, BookingServicingClientActionFragment bookingServicingClientActionFragment) {
        BookingServicingClientActionFragment bookingServicingClientActionFragment2;
        BookingServicingLink.Action action = bookingServicingLink.getAction();
        if (action != null && (bookingServicingClientActionFragment2 = action.getBookingServicingClientActionFragment()) != null) {
            bookingServicingClientActionFragment = bookingServicingClientActionFragment2;
        }
        function1.invoke(bookingServicingClientActionFragment);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m165054j(Modifier modifier, BookingServicingLink bookingServicingLink, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165049e(modifier, bookingServicingLink, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
