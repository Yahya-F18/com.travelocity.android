package com.expedia.bookingservicing.changeBooking.flight.view;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.p098vm.ChangeYourFlightViewModel;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expediagroup.egds.tokens.C18518c;
import dl1.C22262b;
import dl1.C22270f;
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
import md0.BookingServicingChangeCriteriaInput;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import re.BookingChangeFlightInputType;
import re.BookingServicingChangePresentation;
import re.BookingServicingClientActionFragment;
import rz2.C66892f0;

/* compiled from: ChangeYourFlight.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aR\u0010\r\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001at\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"", "url", "Lre/y;", "bookingChangeFlightInputType", "Lcom/expedia/bookingservicing/changeBooking/flight/vm/ChangeYourFlightViewModel;", "viewModel", "Lkotlin/Function1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "Lkotlin/ParameterName;", "name", "action", "", "onAction", "ChangeYourFlight", "(Ljava/lang/String;Lre/y;Lcom/expedia/bookingservicing/changeBooking/flight/vm/ChangeYourFlightViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "Lre/l2;", "onQuerySuccess", "title", "ChangeYourFlightQuery", "(Ljava/lang/String;Lre/y;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookingservicing/changeBooking/flight/vm/ChangeYourFlightViewModel;Landroidx/compose/ui/Modifier;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ChangeYourFlightKt {
    /* JADX WARN: Removed duplicated region for block: B:78:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019b  */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object, kotlin.coroutines.Continuation, n0.r2] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ChangeYourFlight(final java.lang.String r16, re.BookingChangeFlightInputType r17, com.expedia.bookingservicing.changeBooking.flight.p098vm.ChangeYourFlightViewModel r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.bookingservicing.common.action.BookingServicingAction, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.changeBooking.flight.view.ChangeYourFlightKt.ChangeYourFlight(java.lang.String, re.y, com.expedia.bookingservicing.changeBooking.flight.vm.ChangeYourFlightViewModel, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChangeYourFlight$lambda$3(String str, BookingChangeFlightInputType bookingChangeFlightInputType, ChangeYourFlightViewModel changeYourFlightViewModel, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ChangeYourFlight(str, bookingChangeFlightInputType, changeYourFlightViewModel, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChangeYourFlightQuery(final String str, final BookingChangeFlightInputType bookingChangeFlightInputType, final Function1<? super BookingServicingAction, Unit> function1, final ChangeYourFlightViewModel changeYourFlightViewModel, final Modifier modifier, final InterfaceC53449i1<BookingServicingChangePresentation> interfaceC53449i1, final InterfaceC53449i1<String> interfaceC53449i12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1983478717);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(bookingChangeFlightInputType) : interfaceC3048aMo12172C.mo12203Q(bookingChangeFlightInputType) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(changeYourFlightViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            modifier2 = modifier;
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            modifier2 = modifier;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1983478717, i15, -1, "com.expedia.bookingservicing.changeBooking.flight.view.ChangeYourFlightQuery (ChangeYourFlight.kt:104)");
            }
            if (str == null && bookingChangeFlightInputType == null) {
                interfaceC3048aMo12172C.mo12271u(-934501982);
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48216N5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "ChangeYourFlightErrorTag");
                interfaceC3048aMo12172C.mo12271u(1355334755);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookingservicing.changeBooking.flight.view.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChangeYourFlightKt.ChangeYourFlightQuery$lambda$11$lambda$10(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C22262b.m65131b(modifierM15206a, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-935287863);
                String str2 = bookingChangeFlightInputType == null ? str : null;
                ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
                boolean allowTelemetry = changeYourFlightViewModel.getAllowTelemetry();
                String str3 = str2;
                boolean zIsE2EUIFeatureEnabled = changeYourFlightViewModel.isE2EUIFeatureEnabled();
                interfaceC3048aMo12172C.mo12271u(1355305981);
                int i16 = i15 & 896;
                boolean zMo12203Q = (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(changeYourFlightViewModel);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function2() { // from class: com.expedia.bookingservicing.changeBooking.flight.view.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChangeYourFlightKt.ChangeYourFlightQuery$lambda$5$lambda$4(function1, changeYourFlightViewModel, (BookingServicingClientActionFragment) obj, (BookingServicingChangeCriteriaInput) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function2 function2 = (Function2) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1355316911);
                boolean z15 = i16 == 256;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookingservicing.changeBooking.flight.view.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChangeYourFlightKt.ChangeYourFlightQuery$lambda$7$lambda$6(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1355322011);
                boolean zMo12203Q2 = ((i15 & 458752) == 131072) | ((3670016 & i15) == 1048576) | interfaceC3048aMo12172C.mo12203Q(changeYourFlightViewModel);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: com.expedia.bookingservicing.changeBooking.flight.view.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChangeYourFlightKt.ChangeYourFlightQuery$lambda$9$lambda$8(interfaceC53449i1, interfaceC53449i12, changeYourFlightViewModel, (BookingServicingChangePresentation) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C22270f.m65136d(str3, function2, contextInputM209675E, modifier2, allowTelemetry, bookingChangeFlightInputType, function0, (Function1) objMo12199O4, zIsE2EUIFeatureEnabled, interfaceC3048aMo12172C, ((i15 >> 3) & 7168) | (BookingChangeFlightInputType.f261109m << 15) | ((i15 << 12) & 458752), 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookingservicing.changeBooking.flight.view.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChangeYourFlightKt.ChangeYourFlightQuery$lambda$12(str, bookingChangeFlightInputType, function1, changeYourFlightViewModel, modifier, interfaceC53449i1, interfaceC53449i12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChangeYourFlightQuery$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChangeYourFlightQuery$lambda$12(String str, BookingChangeFlightInputType bookingChangeFlightInputType, Function1 function1, ChangeYourFlightViewModel changeYourFlightViewModel, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ChangeYourFlightQuery(str, bookingChangeFlightInputType, function1, changeYourFlightViewModel, modifier, interfaceC53449i1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChangeYourFlightQuery$lambda$5$lambda$4(Function1 function1, ChangeYourFlightViewModel changeYourFlightViewModel, BookingServicingClientActionFragment action, BookingServicingChangeCriteriaInput bookingServicingChangeCriteriaInput) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(changeYourFlightViewModel.handleScreenAction(action, bookingServicingChangeCriteriaInput));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChangeYourFlightQuery$lambda$7$lambda$6(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChangeYourFlightQuery$lambda$9$lambda$8(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, ChangeYourFlightViewModel changeYourFlightViewModel, BookingServicingChangePresentation event) {
        Intrinsics.checkNotNullParameter(event, "event");
        interfaceC53449i1.setValue(event);
        interfaceC53449i12.setValue(String.valueOf(event.getHeading()));
        changeYourFlightViewModel.trackUsable();
        return Unit.f159932a;
    }
}
