package el1;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p658v0.C76975c;
import re.BookingServicingClientActionFragment;
import re.BookingServicingRulesAndRestrictionsPresentation;

/* compiled from: BookingServicingSheetAction.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ao\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/wb;", "data", "Lkotlin/Function1;", "Lre/g3;", "", "callToActionOnClick", "onClickContinue", "onAction", "Lkotlin/Function0;", "onDismiss", "d", "(Landroidx/compose/ui/Modifier;Lre/wb;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: el1.m */
/* loaded from: classes18.dex */
public final class C25041m {

    /* compiled from: BookingServicingSheetAction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: el1.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingRulesAndRestrictionsPresentation f90007d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f90008e;

        /* renamed from: f */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f90009f;

        /* renamed from: g */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f90010g;

        /* renamed from: h */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f90011h;

        /* compiled from: BookingServicingSheetAction.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: el1.m$a$a, reason: collision with other inner class name */
        public static final class C89663a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ BookingServicingRulesAndRestrictionsPresentation f90012d;

            /* renamed from: e */
            public final /* synthetic */ Modifier f90013e;

            /* renamed from: f */
            public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f90014f;

            /* renamed from: g */
            public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f90015g;

            /* renamed from: h */
            public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f90016h;

            /* JADX WARN: Multi-variable type inference failed */
            public C89663a(BookingServicingRulesAndRestrictionsPresentation bookingServicingRulesAndRestrictionsPresentation, Modifier modifier, Function1<? super BookingServicingClientActionFragment, Unit> function1, Function1<? super BookingServicingClientActionFragment, Unit> function12, Function1<? super BookingServicingClientActionFragment, Unit> function13) {
                this.f90012d = bookingServicingRulesAndRestrictionsPresentation;
                this.f90013e = modifier;
                this.f90014f = function1;
                this.f90015g = function12;
                this.f90016h = function13;
            }

            /* renamed from: a */
            public final void m74396a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1622955813, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.headsUpDialog.AirlinesPoliciesDialog.<anonymous>.<anonymous> (BookingServicingSheetAction.kt:46)");
                }
                Modifier modifierM7555a = C2042r0.m7555a(ScrollKt.m6667f(C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), "AirlinePoliciesPageView"), ScrollKt.m6664c(0, interfaceC3048a, 6, 0), false, null, false, 14, null), EnumC2048t0.Max);
                BookingServicingRulesAndRestrictionsPresentation bookingServicingRulesAndRestrictionsPresentation = this.f90012d;
                Modifier modifier = this.f90013e;
                Function1<BookingServicingClientActionFragment, Unit> function1 = this.f90014f;
                Function1<BookingServicingClientActionFragment, Unit> function12 = this.f90015g;
                Function1<BookingServicingClientActionFragment, Unit> function13 = this.f90016h;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7555a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C25037i.m74377i(bookingServicingRulesAndRestrictionsPresentation, modifier, function1, function12, function13, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m74396a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(BookingServicingRulesAndRestrictionsPresentation bookingServicingRulesAndRestrictionsPresentation, Modifier modifier, Function1<? super BookingServicingClientActionFragment, Unit> function1, Function1<? super BookingServicingClientActionFragment, Unit> function12, Function1<? super BookingServicingClientActionFragment, Unit> function13) {
            this.f90007d = bookingServicingRulesAndRestrictionsPresentation;
            this.f90008e = modifier;
            this.f90009f = function1;
            this.f90010g = function12;
            this.f90011h = function13;
        }

        /* renamed from: a */
        public final void m74395a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-427995935, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.headsUpDialog.AirlinesPoliciesDialog.<anonymous> (BookingServicingSheetAction.kt:43)");
            }
            C2774l3.m10993a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, 0L, 0L, null, 0.0f, C76975c.m241308e(1622955813, true, new C89663a(this.f90007d, this.f90008e, this.f90009f, this.f90010g, this.f90011h), interfaceC3048a, 54), interfaceC3048a, 1572870, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m74395a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m74391d(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final re.BookingServicingRulesAndRestrictionsPresentation r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: el1.C25041m.m74391d(androidx.compose.ui.Modifier, re.wb, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m74392e(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m74393f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m74394g(Modifier modifier, BookingServicingRulesAndRestrictionsPresentation bookingServicingRulesAndRestrictionsPresentation, Function1 function1, Function1 function12, Function1 function13, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m74391d(modifier, bookingServicingRulesAndRestrictionsPresentation, function1, function12, function13, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
