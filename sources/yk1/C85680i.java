package yk1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import hm1.C32389a;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ml1.C52517s;
import p061cj.BookingServicingAcceptReviewAndroidQuery;
import re.BookingServicingClientActionFragment;
import re.BookingServicingErrorFragment;
import re.BookingServicingReviewAcceptContentFragment;
import re.BookingServicingReviewAcceptSuccessFragment;
import tz2.InterfaceC74590v;

/* compiled from: AcceptReviewQuery.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ae\u0010\u000e\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcj/f$d;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "forceRefresh", "Lkotlin/Function1;", "Lcj/f$e;", "", "onQuerySuccess", "Lre/g3;", "onAction", "g", "(Ln0/d3;Landroidx/compose/ui/Modifier;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/bb;", "data", "m", "(Lre/bb;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yk1.i */
/* loaded from: classes18.dex */
public final class C85680i {

    /* compiled from: AcceptReviewQuery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yk1.i$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, InterfaceC35841c.class, "invoke", "invoke()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC35841c) this.receiver).invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0113  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269116g(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p061cj.BookingServicingAcceptReviewAndroidQuery.Data>> r16, androidx.compose.p019ui.Modifier r17, iz2.InterfaceC35841c r18, kotlin.jvm.functions.Function1<? super p061cj.BookingServicingAcceptReviewAndroidQuery.ReviewAccept, kotlin.Unit> r19, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yk1.C85680i.m269116g(n0.d3, androidx.compose.ui.Modifier, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m269117h(BookingServicingAcceptReviewAndroidQuery.ReviewAccept reviewAccept) {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m269118i(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m269119j(Function1 function1, InterfaceC74590v interfaceC74590v, final InterfaceC35841c interfaceC35841c, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C32389a.m95908b(action, new Function0() { // from class: yk1.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C85680i.m269120k(interfaceC35841c);
            }
        }, function1, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m269120k(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m269121l(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m269116g(interfaceC53426d3, modifier, interfaceC35841c, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m269122m(final BookingServicingReviewAcceptContentFragment bookingServicingReviewAcceptContentFragment, final Function1<? super BookingServicingClientActionFragment, Unit> function1, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-216667165);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(bookingServicingReviewAcceptContentFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-216667165, i16, -1, "com.eg.shareduicomponents.bookingservicing.bookingaccept.views.review.SuccessContentView (AcceptReviewQuery.kt:61)");
            }
            BookingServicingReviewAcceptSuccessFragment bookingServicingReviewAcceptSuccessFragment = bookingServicingReviewAcceptContentFragment.getBookingServicingReviewAcceptSuccessFragment();
            interfaceC3048aMo12172C.mo12271u(-260756983);
            if (bookingServicingReviewAcceptSuccessFragment == null) {
                modifier2 = modifier4;
            } else {
                modifier2 = modifier4;
                C85683l.m269126c(bookingServicingReviewAcceptSuccessFragment, modifier2, function1, interfaceC3048aMo12172C, ((i16 >> 3) & 112) | ((i16 << 3) & 896), 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingErrorFragment bookingServicingErrorFragment = bookingServicingReviewAcceptContentFragment.getBookingServicingErrorFragment();
            if (bookingServicingErrorFragment != null) {
                Modifier modifier5 = modifier2;
                C52517s.m165028c(bookingServicingErrorFragment, function1, modifier5, interfaceC3048aMo12172C, i16 & 1008, 0);
                modifier2 = modifier5;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yk1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85680i.m269123n(bookingServicingReviewAcceptContentFragment, function1, modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m269123n(BookingServicingReviewAcceptContentFragment bookingServicingReviewAcceptContentFragment, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m269122m(bookingServicingReviewAcceptContentFragment, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
