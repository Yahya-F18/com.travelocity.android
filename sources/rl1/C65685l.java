package rl1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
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
import ml1.C52509p0;
import ql1.C62613g;
import re.BookingServicingClientActionFragment;
import re.BookingServicingHeadsUpSuccessFragment;
import re.BookingServicingInformationCardFragment;
import s72.C68042r;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingHeadsUpSuccess.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aA\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lre/w7;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lre/g3;", "", "onAction", "", "isAppShellEnabled", "d", "(Lre/w7;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "g", "(Lre/w7;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rl1.l */
/* loaded from: classes18.dex */
public final class C65685l {

    /* compiled from: BookingServicingHeadsUpSuccess.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.common.view.headsup.BookingServicingHeadsUpSuccessKt$BookingServicingHeadsUpSuccess$2$1", m123675f = "BookingServicingHeadsUpSuccess.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: rl1.l$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f263584d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingHeadsUpSuccessFragment f263585e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f263586f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingHeadsUpSuccessFragment bookingServicingHeadsUpSuccessFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f263585e = bookingServicingHeadsUpSuccessFragment;
            this.f263586f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f263585e, this.f263586f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f263584d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingHeadsUpSuccessFragment.DisplayAnalytic> listM203579b = this.f263585e.m203579b();
            InterfaceC74590v interfaceC74590v = this.f263586f;
            Iterator<T> it = listM203579b.iterator();
            while (it.hasNext()) {
                C68042r.m213549l(interfaceC74590v, ((BookingServicingHeadsUpSuccessFragment.DisplayAnalytic) it.next()).getClientSideAnalytics());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205864d(@org.jetbrains.annotations.NotNull final re.BookingServicingHeadsUpSuccessFragment r25, androidx.compose.p019ui.Modifier r26, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rl1.C65685l.m205864d(re.w7, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m205865e(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m205866f(BookingServicingHeadsUpSuccessFragment bookingServicingHeadsUpSuccessFragment, Modifier modifier, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m205864d(bookingServicingHeadsUpSuccessFragment, modifier, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m205867g(final BookingServicingHeadsUpSuccessFragment bookingServicingHeadsUpSuccessFragment, boolean z14, Function1<? super BookingServicingClientActionFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        final boolean z15;
        String str;
        int i15;
        Object obj;
        boolean z16;
        boolean z17 = z14;
        final Function1<? super BookingServicingClientActionFragment, Unit> function12 = function1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1308345456);
        int i16 = 2;
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(bookingServicingHeadsUpSuccessFragment) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z17) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        int i18 = i17;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z17;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1308345456, i18, -1, "com.eg.shareduicomponents.bookingservicing.common.view.headsup.InformationCard (BookingServicingHeadsUpSuccess.kt:88)");
            }
            String str2 = "AppShell Policy Card spacing";
            int i19 = 1;
            Object obj2 = null;
            float f14 = 0.0f;
            if (bookingServicingHeadsUpSuccessFragment.m203578a().isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(1045931323);
                Iterator<T> it = bookingServicingHeadsUpSuccessFragment.m203580c().iterator();
                while (it.hasNext()) {
                    C62613g.m194882b(((BookingServicingHeadsUpSuccessFragment.Element) it.next()).getBookingServicingInformationElementFragment(), C2043r1.m7573h(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "AppShell Policy Card spacing"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0.0f, 1, null), null, interfaceC3048aMo12172C, 0, 4);
                }
                interfaceC3048aMo12172C.mo12262r();
                z15 = z17;
            } else {
                interfaceC3048aMo12172C.mo12271u(1046347281);
                for (BookingServicingHeadsUpSuccessFragment.Content content : bookingServicingHeadsUpSuccessFragment.m203578a()) {
                    if (z17) {
                        interfaceC3048aMo12172C.mo12271u(-725243);
                        BookingServicingInformationCardFragment bookingServicingInformationCardFragment = content.getBookingServicingInformationCardFragment();
                        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, str2);
                        C18518c c18518c = C18518c.f60317a;
                        int i24 = C18518c.f60318b;
                        Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(C1998d1.m7352o(modifierM15206a, 0.0f, 0.0f, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i24), 7, null), c18518c.m48120B5(interfaceC3048aMo12172C, i24), f14, i16, obj2), f14, 1, obj2);
                        str = str2;
                        obj = obj2;
                        i15 = 1;
                        C52509p0.m165014c(bookingServicingInformationCardFragment, modifierM7573h, function12, false, EnumC68178c.f272727d, z17, interfaceC3048aMo12172C, (i18 & 896) | 27648 | ((i18 << 12) & 458752), 0);
                        interfaceC3048aMo12172C.mo12262r();
                        z16 = z14;
                        function12 = function1;
                    } else {
                        str = str2;
                        i15 = i19;
                        obj = obj2;
                        interfaceC3048aMo12172C.mo12271u(-94827);
                        z16 = z14;
                        function12 = function1;
                        C52509p0.m165014c(content.getBookingServicingInformationCardFragment(), C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), f14, i15, obj), function12, false, null, false, interfaceC3048aMo12172C, i18 & 896, 56);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    z17 = z16;
                    i19 = i15;
                    obj2 = obj;
                    str2 = str;
                    f14 = 0.0f;
                    i16 = 2;
                }
                z15 = z17;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rl1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C65685l.m205868h(bookingServicingHeadsUpSuccessFragment, z15, function12, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m205868h(BookingServicingHeadsUpSuccessFragment bookingServicingHeadsUpSuccessFragment, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m205867g(bookingServicingHeadsUpSuccessFragment, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
