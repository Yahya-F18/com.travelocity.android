package com.expedia.bookingservicing.genericBooking.headsUp.view;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.genericBooking.headsUp.p101vm.BookingServicingHeadsUpVm;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BookingServicingHeadsUpCriteriaInput;
import md0.BookingServicingStrategyInput;
import md0.EnumC47236cr;
import md0.EnumC50544sr;
import ml1.C52465d2;
import p061cj.BookingServicingHeadsUpQuery;
import p211ej.BookingServicingHeadsUpFragment;
import re.BookingServicingClientActionFragment;
import re.BookingServicingFooterFragment;
import re.BookingServicingHeadingFragment;
import re.BookingServicingHeadsUpContentFragment;
import re.BookingServicingHeadsUpSuccessFragment;
import re.BookingServicingToolbarFragment;
import rl1.C65688o;
import rl1.C65690q;

/* compiled from: BookingServicingHeadsUpScreen.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aO\u0010\f\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0081\u0001\u0010\u001b\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00182\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018H\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006 ²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "url", "Lkotlin/Function1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "onAction", "Lmd0/jr;", "queryInput", "Lmd0/nt;", "strategyInput", "Lcom/expedia/bookingservicing/genericBooking/headsUp/vm/BookingServicingHeadsUpVm;", "viewModel", "BookingServicingHeadsUpScreen", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lmd0/jr;Lmd0/nt;Lcom/expedia/bookingservicing/genericBooking/headsUp/vm/BookingServicingHeadsUpVm;Landroidx/compose/runtime/a;II)V", "Lre/pe;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lre/g3;", "handleAction", "", "isAppShellTnlEnabled", "Ln0/i1;", "title", "Lkotlin/Function0;", "footer", "content", "HeadsUpToolbar", "(Lre/pe;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLn0/i1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "onQuerySuccess", "Lre/d7;", "headsUpFooter", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BookingServicingHeadsUpScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BookingServicingHeadsUpScreen(final java.lang.String r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.bookingservicing.common.action.BookingServicingAction, kotlin.Unit> r21, md0.BookingServicingHeadsUpCriteriaInput r22, md0.BookingServicingStrategyInput r23, com.expedia.bookingservicing.genericBooking.headsUp.p101vm.BookingServicingHeadsUpVm r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.genericBooking.headsUp.view.BookingServicingHeadsUpScreenKt.BookingServicingHeadsUpScreen(java.lang.String, kotlin.jvm.functions.Function1, md0.jr, md0.nt, com.expedia.bookingservicing.genericBooking.headsUp.vm.BookingServicingHeadsUpVm, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BookingServicingHeadsUpScreen$HeadsUpQuery(final BookingServicingHeadsUpVm bookingServicingHeadsUpVm, final Function1<? super BookingServicingAction, Unit> function1, final InterfaceC53449i1<String> interfaceC53449i1, final InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i12, final InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i13, String str, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifier;
        float f14;
        interfaceC3048a.mo12271u(-320281475);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-320281475, i14, -1, "com.expedia.bookingservicing.genericBooking.headsUp.view.BookingServicingHeadsUpScreen.HeadsUpQuery (BookingServicingHeadsUpScreen.kt:67)");
        }
        BookingServicingHeadsUpCriteriaInput criteriaInput = bookingServicingHeadsUpVm.getCriteriaInput();
        interfaceC3048a.mo12271u(-715517793);
        Unit unit = null;
        if (criteriaInput == null) {
            f14 = 0.0f;
            modifier = null;
        } else {
            BookingServicingStrategyInput strategy = bookingServicingHeadsUpVm.getStrategy();
            if (strategy == null) {
                strategy = new BookingServicingStrategyInput(EnumC47236cr.f189344i, AbstractC46506w0.INSTANCE.m146519c(EnumC50544sr.f200996j), null, 4, null);
            }
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, "HeadsUpQuery"), 0.0f, 1, null);
            interfaceC3048a.mo12271u(1237090087);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(bookingServicingHeadsUpVm);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.headsUp.view.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BookingServicingHeadsUpScreenKt.m42017x626cf0a(function1, bookingServicingHeadsUpVm, (BookingServicingClientActionFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1237093702);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(bookingServicingHeadsUpVm);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.headsUp.view.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BookingServicingHeadsUpScreenKt.m42018x2ff0348e(interfaceC53449i1, bookingServicingHeadsUpVm, interfaceC53449i12, interfaceC53449i13, (BookingServicingHeadsUpQuery.Presentation) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            modifier = null;
            f14 = 0.0f;
            C65690q.m205876b(null, criteriaInput, strategy, null, null, null, false, null, null, null, modifierM7571f, function12, (Function1) objMo12199O2, interfaceC3048a, 0, 6, 1017);
            unit = Unit.f159932a;
        }
        interfaceC3048a.mo12262r();
        if (unit == null) {
            if (str == null) {
                interfaceC3048a.mo12271u(-303941487);
                Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b), f14, 2, modifier);
                interfaceC3048a.mo12271u(1237127177);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(function1);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookingservicing.genericBooking.headsUp.view.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BookingServicingHeadsUpScreenKt.m42019x14692d57(function1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C52465d2.m164919c(modifierM7350m, (Function0) objMo12199O3, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-303688031);
                C65688o.m205873b(modifier, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: BookingServicingHeadsUpScreen$HeadsUpQuery$lambda$14$lambda$11$lambda$10 */
    public static final Unit m42017x626cf0a(Function1 function1, BookingServicingHeadsUpVm bookingServicingHeadsUpVm, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(bookingServicingHeadsUpVm.handleAction(action));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: BookingServicingHeadsUpScreen$HeadsUpQuery$lambda$14$lambda$13$lambda$12 */
    public static final Unit m42018x2ff0348e(InterfaceC53449i1 interfaceC53449i1, BookingServicingHeadsUpVm bookingServicingHeadsUpVm, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, BookingServicingHeadsUpQuery.Presentation presentation) {
        BookingServicingHeadsUpFragment bookingServicingHeadsUpFragment;
        BookingServicingHeadsUpFragment.Content content;
        BookingServicingHeadsUpContentFragment bookingServicingHeadsUpContentFragment;
        BookingServicingHeadsUpSuccessFragment bookingServicingHeadsUpSuccessFragment;
        BookingServicingHeadsUpSuccessFragment.Footer footer;
        BookingServicingHeadsUpFragment bookingServicingHeadsUpFragment2;
        BookingServicingHeadsUpFragment.Content content2;
        BookingServicingHeadsUpContentFragment bookingServicingHeadsUpContentFragment2;
        BookingServicingHeadsUpSuccessFragment bookingServicingHeadsUpSuccessFragment2;
        BookingServicingHeadsUpSuccessFragment.SuccessHeading successHeading;
        BookingServicingHeadingFragment bookingServicingHeadingFragment;
        BookingServicingHeadsUpFragment bookingServicingHeadsUpFragment3;
        BookingServicingHeadsUpFragment.Toolbar toolbar;
        BookingServicingFooterFragment bookingServicingFooterFragment = null;
        interfaceC53449i12.setValue((presentation == null || (bookingServicingHeadsUpFragment3 = presentation.getBookingServicingHeadsUpFragment()) == null || (toolbar = bookingServicingHeadsUpFragment3.getToolbar()) == null) ? null : toolbar.getBookingServicingToolbarFragment());
        interfaceC53449i1.setValue(String.valueOf((presentation == null || (bookingServicingHeadsUpFragment2 = presentation.getBookingServicingHeadsUpFragment()) == null || (content2 = bookingServicingHeadsUpFragment2.getContent()) == null || (bookingServicingHeadsUpContentFragment2 = content2.getBookingServicingHeadsUpContentFragment()) == null || (bookingServicingHeadsUpSuccessFragment2 = bookingServicingHeadsUpContentFragment2.getBookingServicingHeadsUpSuccessFragment()) == null || (successHeading = bookingServicingHeadsUpSuccessFragment2.getSuccessHeading()) == null || (bookingServicingHeadingFragment = successHeading.getBookingServicingHeadingFragment()) == null) ? null : bookingServicingHeadingFragment.getHeading()));
        if (presentation != null && (bookingServicingHeadsUpFragment = presentation.getBookingServicingHeadsUpFragment()) != null && (content = bookingServicingHeadsUpFragment.getContent()) != null && (bookingServicingHeadsUpContentFragment = content.getBookingServicingHeadsUpContentFragment()) != null && (bookingServicingHeadsUpSuccessFragment = bookingServicingHeadsUpContentFragment.getBookingServicingHeadsUpSuccessFragment()) != null && (footer = bookingServicingHeadsUpSuccessFragment.getFooter()) != null) {
            bookingServicingFooterFragment = footer.getBookingServicingFooterFragment();
        }
        interfaceC53449i13.setValue(bookingServicingFooterFragment);
        bookingServicingHeadsUpVm.trackUsable();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: BookingServicingHeadsUpScreen$HeadsUpQuery$lambda$17$lambda$16$lambda$15 */
    public static final Unit m42019x14692d57(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingServicingHeadsUpScreen$lambda$18(String str, Function1 function1, BookingServicingHeadsUpCriteriaInput bookingServicingHeadsUpCriteriaInput, BookingServicingStrategyInput bookingServicingStrategyInput, BookingServicingHeadsUpVm bookingServicingHeadsUpVm, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        BookingServicingHeadsUpScreen(str, function1, bookingServicingHeadsUpCriteriaInput, bookingServicingStrategyInput, bookingServicingHeadsUpVm, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BookingServicingHeadsUpScreen$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookingServicingToolbarFragment BookingServicingHeadsUpScreen$lambda$5(InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookingServicingFooterFragment BookingServicingHeadsUpScreen$lambda$8(InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void HeadsUpToolbar(final re.BookingServicingToolbarFragment r29, androidx.compose.p019ui.Modifier r30, final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, ? extends com.expedia.bookingservicing.common.action.BookingServicingAction> r31, final kotlin.jvm.functions.Function1<? super com.expedia.bookingservicing.common.action.BookingServicingAction, kotlin.Unit> r32, final boolean r33, final kotlin.InterfaceC53449i1<java.lang.String> r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.genericBooking.headsUp.view.BookingServicingHeadsUpScreenKt.HeadsUpToolbar(re.pe, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, n0.i1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeadsUpToolbar$lambda$20$lambda$19(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeadsUpToolbar$lambda$25$lambda$22$lambda$21(Function1 function1, Function1 function12, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(function12.invoke(action));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeadsUpToolbar$lambda$25$lambda$24$lambda$23(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeadsUpToolbar$lambda$27$lambda$26(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeadsUpToolbar$lambda$28(BookingServicingToolbarFragment bookingServicingToolbarFragment, Modifier modifier, Function1 function1, Function1 function12, boolean z14, InterfaceC53449i1 interfaceC53449i1, Function2 function2, Function2 function22, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        HeadsUpToolbar(bookingServicingToolbarFragment, modifier, function1, function12, z14, interfaceC53449i1, function2, function22, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
