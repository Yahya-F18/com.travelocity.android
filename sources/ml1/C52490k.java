package ml1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kl0;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import p760y0.SnapshotStateList;
import re.BookingServicingBasicCheckBox;
import re.BookingServicingCheckboxesAreaFragment;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: BookingServicingCheckBoxesArea.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aa\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022>\b\u0002\u0010\r\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aq\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132<\u0010\r\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013*\b\u0012\u0004\u0012\u00020\u00170\u00052\u0006\u0010\u0018\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a)\u0010!\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0015\u0010$\u001a\u00020\u0011*\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010(\u001a\u0004\u0018\u00010'*\u00020&2\u0006\u0010\u0018\u001a\u00020\u0011H\u0000¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lre/c3;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "", "Lml1/l;", "Lkotlin/ParameterName;", "name", "checkboxes", "", "isCheckAll", "", "onCheckChanged", PhoneLaunchActivity.TAG, "(Lre/c3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "Lw1/a;", "selectAllCheckboxState", "Ly0/v;", "individualsState", "j", "(Lre/c3;Ln0/i1;Ly0/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lre/c3$b;", "toggleableState", "checkedList", "o", "(Ljava/util/List;Lw1/a;Ly0/v;)Ly0/v;", "list", "n", "(Ljava/util/List;)Ly0/v;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "p", "(Ly0/v;ILml1/l;)V", "Lmd0/kl0;", "q", "(Lmd0/kl0;)Lw1/a;", "Lre/n0;", "Lke/l;", "m", "(Lre/n0;Lw1/a;)Lke/l;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml1.k */
/* loaded from: classes18.dex */
public final class C52490k {

    /* compiled from: BookingServicingCheckBoxesArea.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ml1.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f210199a;

        static {
            int[] iArr = new int[kl0.values().length];
            try {
                iArr[kl0.f194392g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f210199a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164966f(@org.jetbrains.annotations.NotNull final re.BookingServicingCheckboxesAreaFragment r28, androidx.compose.p019ui.Modifier r29, kotlin.jvm.functions.Function2<? super java.util.List<ml1.C52494l>, ? super java.lang.Boolean, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52490k.m164966f(re.c3, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m164967g(List list, boolean z14) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m164968h(SnapshotStateList snapshotStateList, int i14, BookingServicingBasicCheckBox bookingServicingBasicCheckBox, Function2 function2, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, BookingServicingCheckboxesAreaFragment.Individual individual, EnumC78664a toggleableState) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        m164976p(snapshotStateList, i14, new C52494l(i14, toggleableState, bookingServicingBasicCheckBox.getValue(), bookingServicingBasicCheckBox.getName(), Boolean.valueOf(bookingServicingBasicCheckBox.getEnabled())));
        function2.invoke(snapshotStateList, Boolean.FALSE);
        EnumC78664a enumC78664a = EnumC78664a.Off;
        if (toggleableState == enumC78664a && interfaceC53449i1.getValue() == EnumC78664a.On) {
            interfaceC53449i1.setValue(enumC78664a);
        }
        C68042r.m213549l(interfaceC74590v, m164973m(individual.getBookingServicingBasicCheckBox(), toggleableState));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m164969i(BookingServicingCheckboxesAreaFragment bookingServicingCheckboxesAreaFragment, Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164966f(bookingServicingCheckboxesAreaFragment, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m164970j(final BookingServicingCheckboxesAreaFragment bookingServicingCheckboxesAreaFragment, final InterfaceC53449i1<EnumC78664a> interfaceC53449i1, final SnapshotStateList<C52494l> snapshotStateList, final Function2<? super List<C52494l>, ? super Boolean, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final SnapshotStateList<C52494l> snapshotStateList2;
        Function2<? super List<C52494l>, ? super Boolean, Unit> function22;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1909287395);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bookingServicingCheckboxesAreaFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            snapshotStateList2 = snapshotStateList;
            i15 |= interfaceC3048aMo12172C.mo12268t(snapshotStateList2) ? 256 : 128;
        } else {
            snapshotStateList2 = snapshotStateList;
        }
        if ((i14 & 3072) == 0) {
            function22 = function2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 2048 : 1024;
        } else {
            function22 = function2;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1909287395, i16, -1, "com.eg.shareduicomponents.bookingservicing.common.CheckAll (BookingServicingCheckBoxesArea.kt:86)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            BookingServicingCheckboxesAreaFragment.CheckAll checkAll = bookingServicingCheckboxesAreaFragment.getCheckAll();
            BookingServicingBasicCheckBox bookingServicingBasicCheckBox = checkAll != null ? checkAll.getBookingServicingBasicCheckBox() : null;
            if (bookingServicingBasicCheckBox == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "CheckAll");
                String text = bookingServicingBasicCheckBox.getLabel().getText();
                String description = bookingServicingBasicCheckBox.getDescription();
                boolean required = bookingServicingBasicCheckBox.getRequired();
                String errorMessage = bookingServicingBasicCheckBox.getErrorMessage();
                boolean enabled = bookingServicingBasicCheckBox.getEnabled();
                interfaceC3048aMo12172C.mo12271u(1037021975);
                boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(bookingServicingCheckboxesAreaFragment) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(bookingServicingBasicCheckBox);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    final BookingServicingBasicCheckBox bookingServicingBasicCheckBox2 = bookingServicingBasicCheckBox;
                    final Function2<? super List<C52494l>, ? super Boolean, Unit> function23 = function22;
                    Function1 function1 = new Function1() { // from class: ml1.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C52490k.m164971k(function23, bookingServicingCheckboxesAreaFragment, snapshotStateList2, tracking, bookingServicingBasicCheckBox2, (EnumC78664a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function1);
                    objMo12199O = function1;
                }
                interfaceC3048aMo12172C.mo12262r();
                C18448p.m46205g(text, modifierM15206a, interfaceC53449i1, enabled, required, null, description, errorMessage, (Function1) objMo12199O, null, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 48, 544);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(2104266530);
                if (!bookingServicingCheckboxesAreaFragment.m199628b().isEmpty()) {
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52490k.m164972l(bookingServicingCheckboxesAreaFragment, interfaceC53449i1, snapshotStateList, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m164971k(Function2 function2, BookingServicingCheckboxesAreaFragment bookingServicingCheckboxesAreaFragment, SnapshotStateList snapshotStateList, InterfaceC74590v interfaceC74590v, BookingServicingBasicCheckBox bookingServicingBasicCheckBox, EnumC78664a toggleableState) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        function2.invoke(m164975o(bookingServicingCheckboxesAreaFragment.m199628b(), toggleableState, snapshotStateList), Boolean.TRUE);
        C68042r.m213549l(interfaceC74590v, m164973m(bookingServicingBasicCheckBox, toggleableState));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m164972l(BookingServicingCheckboxesAreaFragment bookingServicingCheckboxesAreaFragment, InterfaceC53449i1 interfaceC53449i1, SnapshotStateList snapshotStateList, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164970j(bookingServicingCheckboxesAreaFragment, interfaceC53449i1, snapshotStateList, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final ClientSideAnalytics m164973m(@NotNull BookingServicingBasicCheckBox bookingServicingBasicCheckBox, @NotNull EnumC78664a toggleableState) {
        Intrinsics.checkNotNullParameter(bookingServicingBasicCheckBox, "<this>");
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        if (toggleableState == EnumC78664a.On) {
            BookingServicingBasicCheckBox.CheckedAnalytics checkedAnalytics = bookingServicingBasicCheckBox.getCheckedAnalytics();
            if (checkedAnalytics != null) {
                return checkedAnalytics.getClientSideAnalytics();
            }
            return null;
        }
        BookingServicingBasicCheckBox.UncheckedAnalytics uncheckedAnalytics = bookingServicingBasicCheckBox.getUncheckedAnalytics();
        if (uncheckedAnalytics != null) {
            return uncheckedAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: n */
    public static final SnapshotStateList<C52494l> m164974n(List<BookingServicingCheckboxesAreaFragment.Individual> list) {
        SnapshotStateList<C52494l> snapshotStateListM167619f = C53493s2.m167619f();
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            BookingServicingBasicCheckBox bookingServicingBasicCheckBox = ((BookingServicingCheckboxesAreaFragment.Individual) obj).getBookingServicingBasicCheckBox();
            snapshotStateListM167619f.add(i14, new C52494l(i14, m164977q(bookingServicingBasicCheckBox.getState()), bookingServicingBasicCheckBox.getValue(), bookingServicingBasicCheckBox.getName(), Boolean.valueOf(bookingServicingBasicCheckBox.getEnabled())));
            i14 = i15;
        }
        return snapshotStateListM167619f;
    }

    /* renamed from: o */
    public static final SnapshotStateList<C52494l> m164975o(List<BookingServicingCheckboxesAreaFragment.Individual> list, EnumC78664a enumC78664a, SnapshotStateList<C52494l> snapshotStateList) {
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            BookingServicingCheckboxesAreaFragment.Individual individual = (BookingServicingCheckboxesAreaFragment.Individual) obj;
            m164976p(snapshotStateList, i14, new C52494l(i14, enumC78664a, individual.getBookingServicingBasicCheckBox().getValue(), individual.getBookingServicingBasicCheckBox().getName(), Boolean.valueOf(individual.getBookingServicingBasicCheckBox().getEnabled())));
            i14 = i15;
        }
        return snapshotStateList;
    }

    /* renamed from: p */
    public static final void m164976p(SnapshotStateList<C52494l> snapshotStateList, int i14, C52494l c52494l) {
        if (CollectionsKt.m123365x0(snapshotStateList, i14) != null) {
            snapshotStateList.set(i14, c52494l);
        } else {
            snapshotStateList.add(i14, c52494l);
        }
    }

    /* renamed from: q */
    public static final EnumC78664a m164977q(kl0 kl0Var) {
        return (kl0Var == null ? -1 : a.f210199a[kl0Var.ordinal()]) == 1 ? EnumC78664a.On : EnumC78664a.Off;
    }
}
