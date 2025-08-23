package ml1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import kl1.BookingServicingCardProperties;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC49088lq;
import md0.FlightSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingClientActionFragment;
import re.BookingServicingExternalComponent;
import re.BookingServicingSummaryFragment;

/* compiled from: BookingServicingSummary.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÉ\u0001\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2>\b\u0002\u0010\u0012\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00060\n2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00102\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lre/ae;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lre/g3;", "", "callToActionOnClick", "Lkl1/o;", "properties", "Lkotlin/Function2;", "", "Lml1/l;", "Lkotlin/ParameterName;", "name", "checkboxes", "", "isCheckAll", "onCheckChanged", "Lmd0/uy0;", "onSearchSubmit", "refundSummaryAsHeading", "onClickLink", "Lml1/w;", "extComponents", "hidePriceSummary", "h", "(Lre/ae;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkl1/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lml1/w;ZLandroidx/compose/runtime/a;II)V", "Lre/d5;", PhoneLaunchActivity.TAG, "(Lre/d5;Lml1/w;ZLandroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml1.m1 */
/* loaded from: classes18.dex */
public final class C52500m1 {

    /* compiled from: BookingServicingSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ml1.m1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f210239a;

        static {
            int[] iArr = new int[EnumC49088lq.values().length];
            try {
                iArr[EnumC49088lq.f195161i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC49088lq.f195162j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC49088lq.f195160h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC49088lq.f195163k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC49088lq.f195159g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f210239a = iArr;
        }
    }

    /* renamed from: f */
    public static final void m164986f(@NotNull final BookingServicingExternalComponent data, @NotNull final BookingServicingExtComponents extComponents, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function2<InterfaceC3048a, Integer, Unit> function2M165066c;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extComponents, "extComponents");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-175890195);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(extComponents) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-175890195, i16, -1, "com.eg.shareduicomponents.bookingservicing.common.BookingServicingReviewExtComponentsView (BookingServicingSummary.kt:95)");
            }
            int i18 = a.f210239a[data.getRef().ordinal()];
            if (i18 == 1) {
                interfaceC3048aMo12172C.mo12271u(688364070);
                if (!z14 && (function2M165066c = extComponents.m165066c()) != null) {
                    function2M165066c.invoke(interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (i18 == 2) {
                interfaceC3048aMo12172C.mo12271u(688523813);
                Function2<InterfaceC3048a, Integer, Unit> function2M165067d = extComponents.m165067d();
                if (function2M165067d != null) {
                    function2M165067d.invoke(interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (i18 == 3) {
                interfaceC3048aMo12172C.mo12271u(688657857);
                Function2<InterfaceC3048a, Integer, Unit> function2M165065b = extComponents.m165065b();
                if (function2M165065b != null) {
                    function2M165065b.invoke(interfaceC3048aMo12172C, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (i18 == 4) {
                interfaceC3048aMo12172C.mo12271u(688791684);
                Function2<InterfaceC3048a, Integer, Unit> function2M165068e = extComponents.m165068e();
                if (function2M165068e != null) {
                    function2M165068e.invoke(interfaceC3048aMo12172C, 0);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (i18 != 5) {
                interfaceC3048aMo12172C.mo12271u(689008963);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(688925728);
                Function2<InterfaceC3048a, Integer, Unit> function2M165064a = extComponents.m165064a();
                if (function2M165064a != null) {
                    function2M165064a.invoke(interfaceC3048aMo12172C, 0);
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml1.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52500m1.m164987g(data, extComponents, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m164987g(BookingServicingExternalComponent bookingServicingExternalComponent, BookingServicingExtComponents bookingServicingExtComponents, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164986f(bookingServicingExternalComponent, bookingServicingExtComponents, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164988h(@org.jetbrains.annotations.NotNull final re.BookingServicingSummaryFragment r27, androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kl1.BookingServicingCardProperties r30, kotlin.jvm.functions.Function2<? super java.util.List<ml1.C52494l>, ? super java.lang.Boolean, kotlin.Unit> r31, kotlin.jvm.functions.Function1<? super md0.FlightSearchCriteriaInput, kotlin.Unit> r32, boolean r33, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r34, ml1.BookingServicingExtComponents r35, boolean r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 953
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52500m1.m164988h(re.ae, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kl1.o, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, ml1.w, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m164989i(List list, boolean z14) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m164990j(BookingServicingSummaryFragment bookingServicingSummaryFragment, Modifier modifier, Function1 function1, BookingServicingCardProperties bookingServicingCardProperties, Function2 function2, Function1 function12, boolean z14, Function1 function13, BookingServicingExtComponents bookingServicingExtComponents, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164988h(bookingServicingSummaryFragment, modifier, function1, bookingServicingCardProperties, function2, function12, z14, function13, bookingServicingExtComponents, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m164991k(FlightSearchCriteriaInput flightSearchCriteriaInput) {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m164992l(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
