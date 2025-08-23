package com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.design.C9671R;
import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.p095vm.CancelHeadsUpVm;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import gb3.C29275d;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.BookingServicingCancelCriteriaInput;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import p607t1.C71330i;
import re.BookingServicingClientActionFragment;
import re.BookingServicingToolbarFragment;
import sl1.C69219w;

/* compiled from: CancelHeadsUpScreen.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u0010\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012²\u0006\u0010\u0010\r\u001a\u0004\u0018\u00010\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "url", "Lkotlin/Function1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "onAction", "Lcom/expedia/bookingservicing/cancelBooking/flight/screens/headsUp/vm/CancelHeadsUpVm;", "viewModel", "Lmd0/so;", "cancelCriteriaInput", "CancelHeadsUpScreen", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookingservicing/cancelBooking/flight/screens/headsUp/vm/CancelHeadsUpVm;Lmd0/so;Landroidx/compose/runtime/a;II)V", "Lre/pe;", "data", "Lre/g3;", "handleAction", "CancelHeadsUpToolbar", "(Lre/pe;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CancelHeadsUpScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0180  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, kotlin.coroutines.Continuation, n0.r2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CancelHeadsUpScreen(final java.lang.String r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.bookingservicing.common.action.BookingServicingAction, kotlin.Unit> r19, com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.p095vm.CancelHeadsUpVm r20, md0.BookingServicingCancelCriteriaInput r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view.CancelHeadsUpScreenKt.CancelHeadsUpScreen(java.lang.String, kotlin.jvm.functions.Function1, com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.vm.CancelHeadsUpVm, md0.so, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookingServicingToolbarFragment CancelHeadsUpScreen$lambda$2(InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CancelHeadsUpScreen$lambda$3(InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i1, BookingServicingToolbarFragment bookingServicingToolbarFragment) {
        interfaceC53449i1.setValue(bookingServicingToolbarFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CancelHeadsUpScreen$lambda$4(String str, Function1 function1, CancelHeadsUpVm cancelHeadsUpVm, BookingServicingCancelCriteriaInput bookingServicingCancelCriteriaInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CancelHeadsUpScreen(str, function1, cancelHeadsUpVm, bookingServicingCancelCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CancelHeadsUpToolbar(final BookingServicingToolbarFragment bookingServicingToolbarFragment, final Function1<? super BookingServicingClientActionFragment, ? extends BookingServicingAction> function1, final Function1<? super BookingServicingAction, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Unit unit;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-585100158);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(bookingServicingToolbarFragment) : interfaceC3048aMo12172C.mo12203Q(bookingServicingToolbarFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-585100158, i16, -1, "com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view.CancelHeadsUpToolbar (CancelHeadsUpScreen.kt:99)");
            }
            interfaceC3048aMo12172C.mo12271u(907244535);
            if (bookingServicingToolbarFragment == null) {
                unit = null;
            } else {
                interfaceC3048aMo12172C.mo12271u(1743953935);
                int i17 = i16 & 896;
                boolean z14 = (i17 == 256) | ((i16 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CancelHeadsUpScreenKt.CancelHeadsUpToolbar$lambda$9$lambda$6$lambda$5(function12, function1, (BookingServicingClientActionFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function13 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1743951071);
                boolean z15 = i17 == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CancelHeadsUpScreenKt.CancelHeadsUpToolbar$lambda$9$lambda$8$lambda$7(function12);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C69219w.m216314i(bookingServicingToolbarFragment, null, function13, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, BookingServicingToolbarFragment.f259198i, 18);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                EnumC54975x enumC54975x = EnumC54975x.f217496e;
                EnumC54971t enumC54971t = EnumC54971t.f217475e;
                String strM223057b = C71330i.m223057b(C9671R.string.toolbar_nav_icon_cont_desc, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(907261312);
                boolean z16 = (i16 & 896) == 256;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CancelHeadsUpScreenKt.CancelHeadsUpToolbar$lambda$11$lambda$10(function12);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, strM223057b, (Function0) objMo12199O3, 6, null), null, null, 12, null), null, null, interfaceC3048aMo12172C, 0, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CancelHeadsUpScreenKt.CancelHeadsUpToolbar$lambda$12(bookingServicingToolbarFragment, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CancelHeadsUpToolbar$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CancelHeadsUpToolbar$lambda$12(BookingServicingToolbarFragment bookingServicingToolbarFragment, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        CancelHeadsUpToolbar(bookingServicingToolbarFragment, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CancelHeadsUpToolbar$lambda$9$lambda$6$lambda$5(Function1 function1, Function1 function12, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(function12.invoke(action));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CancelHeadsUpToolbar$lambda$9$lambda$8$lambda$7(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }
}
