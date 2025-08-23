package kl1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode;
import fl1.C27463f0;
import fl1.C27493u0;
import hl1.C32361a;
import hl1.C32362b;
import il1.BookingServicingTravelerSelectorData;
import j10.EGDSOpenDatePickerActionFragment;
import java.util.List;
import kl1.AbstractC40785q0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightSearchCriteriaInput;
import ml1.C52466e;
import ml1.C52490k;
import ml1.C52519s1;
import ml1.C52524u0;
import ml1.C52525u1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import qo2.AbstractC62778b;
import qo2.C62786d1;
import re.BookingServicingCardCallToActionFragment;
import re.BookingServicingCardElement;
import re.BookingServicingCheckboxesAreaFragment;
import re.BookingServicingClientActionFragment;
import re.BookingServicingCustomTriggerDatePickerFragment;
import re.BookingServicingCustomTriggerTravelerSelectorFragment;
import re.BookingServicingLink;
import re.BookingServicingSearchForm;
import re.BookingServicingTextFragment;
import re.BookingServicingTextsFragment;
import ro2.EnumC65768b;
import ro2.FlightSearchFormPaddings;

/* compiled from: BookingServicingCardElement.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0097\u0001\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/o1;", "data", "Lmd0/uy0;", "criteria", "Lkl1/a;", "callToActionCardData", "Lkl1/q;", "checkboxesAreaData", "Lkotlin/Function1;", "", "onSearchSubmit", "Ln0/i1;", "", "onSearchFormFailure", "Lre/g3;", "onClickLink", "Lil1/c;", "travelerSelectorData", "Lkl1/q0;", "onDatesAndTravelersButtonAction", "h", "(Landroidx/compose/ui/Modifier;Lre/o1;Lmd0/uy0;Lkl1/a;Lkl1/q;Lkotlin/jvm/functions/Function1;Ln0/i1;Lkotlin/jvm/functions/Function1;Lil1/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kl1.i */
/* loaded from: classes18.dex */
public final class C40768i {
    /* renamed from: h */
    public static final void m122359h(Modifier modifier, @NotNull final BookingServicingCardElement data, final FlightSearchCriteriaInput flightSearchCriteriaInput, @NotNull final BookingServicingCardCtaData callToActionCardData, @NotNull final BookingServicingCheckboxesAreaData checkboxesAreaData, @NotNull final Function1<? super FlightSearchCriteriaInput, Unit> onSearchSubmit, InterfaceC53449i1<Boolean> interfaceC53449i1, Function1<? super BookingServicingClientActionFragment, Unit> function1, BookingServicingTravelerSelectorData bookingServicingTravelerSelectorData, Function1<? super AbstractC40785q0, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC53449i1<Boolean> interfaceC53449i1M167685f;
        Function1<? super BookingServicingClientActionFragment, Unit> function13;
        Function1<? super AbstractC40785q0, Unit> function14;
        char c14;
        BookingServicingTravelerSelectorData bookingServicingTravelerSelectorData2;
        Function1<? super AbstractC40785q0, Unit> function15;
        final InterfaceC53449i1<Boolean> interfaceC53449i12;
        Function1<? super BookingServicingClientActionFragment, Unit> function16;
        int i17;
        int i18;
        Function1<? super BookingServicingClientActionFragment, Unit> function17;
        final Function1<? super AbstractC40785q0, Unit> function18;
        BookingServicingTravelerSelectorData bookingServicingTravelerSelectorData3;
        Modifier modifier3;
        Function1<? super BookingServicingClientActionFragment, Unit> function19;
        int i19;
        Function1<? super AbstractC40785q0, Unit> function110;
        boolean z14;
        Function1<? super BookingServicingClientActionFragment, Unit> function111;
        boolean z15;
        int i24;
        InterfaceC53449i1<Boolean> interfaceC53449i13;
        int i25;
        final Function1<? super AbstractC40785q0, Unit> function112;
        final Modifier modifier4;
        BookingServicingTravelerSelectorData bookingServicingTravelerSelectorData4;
        final Function1<? super BookingServicingClientActionFragment, Unit> function113;
        final Function1<? super AbstractC40785q0, Unit> function114;
        final BookingServicingTravelerSelectorData bookingServicingTravelerSelectorData5;
        final InterfaceC53449i1<Boolean> interfaceC53449i14;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callToActionCardData, "callToActionCardData");
        Intrinsics.checkNotNullParameter(checkboxesAreaData, "checkboxesAreaData");
        Intrinsics.checkNotNullParameter(onSearchSubmit, "onSearchSubmit");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1754998486);
        int i26 = i15 & 1;
        if (i26 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(flightSearchCriteriaInput) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(callToActionCardData) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(checkboxesAreaData) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onSearchSubmit) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            if ((i15 & 64) == 0) {
                interfaceC53449i1M167685f = interfaceC53449i1;
                int i27 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1M167685f) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
                i16 |= i27;
            } else {
                interfaceC53449i1M167685f = interfaceC53449i1;
            }
            i16 |= i27;
        } else {
            interfaceC53449i1M167685f = interfaceC53449i1;
        }
        int i28 = i15 & 128;
        if (i28 != 0) {
            i16 |= 12582912;
            function13 = function1;
        } else {
            function13 = function1;
            if ((i14 & 12582912) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 8388608 : 4194304;
            }
        }
        if ((i14 & 100663296) == 0) {
            i16 |= ((i15 & 256) == 0 && interfaceC3048aMo12172C.mo12203Q(bookingServicingTravelerSelectorData)) ? 67108864 : 33554432;
        }
        int i29 = i15 & 512;
        if (i29 != 0) {
            i16 |= 805306368;
            function14 = function12;
        } else {
            function14 = function12;
            if ((i14 & 805306368) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function14) ? 536870912 : 268435456;
            }
        }
        if ((i16 & 306783379) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function114 = function14;
            modifier4 = modifier2;
            interfaceC53449i14 = interfaceC53449i1M167685f;
            function113 = function13;
            bookingServicingTravelerSelectorData5 = bookingServicingTravelerSelectorData;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if (i26 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i15 & 64) != 0) {
                    c14 = 2;
                    i16 &= -3670017;
                    interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                } else {
                    c14 = 2;
                }
                if (i28 != 0) {
                    interfaceC3048aMo12172C.mo12271u(2113501317);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: kl1.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C40768i.m122360i((BookingServicingClientActionFragment) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    function13 = (Function1) objMo12199O;
                }
                if ((i15 & 256) != 0) {
                    bookingServicingTravelerSelectorData2 = new BookingServicingTravelerSelectorData(0, null, 0, 0, 0, 0, 63, null);
                    i16 &= -234881025;
                } else {
                    bookingServicingTravelerSelectorData2 = bookingServicingTravelerSelectorData;
                }
                if (i29 != 0) {
                    interfaceC3048aMo12172C.mo12271u(2113507333);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: kl1.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C40768i.m122366o((AbstractC40785q0) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    function15 = (Function1) objMo12199O2;
                } else {
                    function15 = function14;
                }
                interfaceC53449i12 = interfaceC53449i1M167685f;
                function16 = function13;
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 64) != 0) {
                    i16 &= -3670017;
                }
                if ((i15 & 256) != 0) {
                    i16 &= -234881025;
                }
                bookingServicingTravelerSelectorData2 = bookingServicingTravelerSelectorData;
                function15 = function14;
                interfaceC53449i12 = interfaceC53449i1M167685f;
                function16 = function13;
                c14 = 2;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(1754998486, i16, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingCardElement (BookingServicingCardElement.kt:48)");
            }
            BookingServicingCardCallToActionFragment bookingServicingCardCallToActionFragment = data.getBookingServicingCardCallToActionFragment();
            interfaceC3048aMo12172C.mo12271u(2113509513);
            if (bookingServicingCardCallToActionFragment == null) {
                i17 = i16;
                i18 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                Function1<BookingServicingClientActionFragment, Unit> function1M122351b = callToActionCardData.m122351b();
                interfaceC3048aMo12172C.mo12271u(2113510871);
                if (function1M122351b == null) {
                    i17 = i16;
                    i18 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    int i34 = i16;
                    i17 = i34;
                    i18 = Http2.INITIAL_MAX_FRAME_SIZE;
                    C52466e.m164923b(bookingServicingCardCallToActionFragment, modifier2, callToActionCardData.getButtonType(), function1M122351b, interfaceC3048aMo12172C, (i34 << 3) & 112, 0);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingTextsFragment bookingServicingTextsFragment = data.getBookingServicingTextsFragment();
            interfaceC3048aMo12172C.mo12271u(2113520046);
            if (bookingServicingTextsFragment != null) {
                C52525u1.m165056b(bookingServicingTextsFragment, modifier2, interfaceC3048aMo12172C, (i17 << 3) & 112, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingTextFragment bookingServicingTextFragment = data.getBookingServicingTextFragment();
            interfaceC3048aMo12172C.mo12271u(2113524749);
            if (bookingServicingTextFragment == null) {
                function17 = function16;
                function18 = function15;
                bookingServicingTravelerSelectorData3 = bookingServicingTravelerSelectorData2;
            } else {
                function17 = function16;
                function18 = function15;
                bookingServicingTravelerSelectorData3 = bookingServicingTravelerSelectorData2;
                C52519s1.m165036f(bookingServicingTextFragment, modifier2, false, null, 0, interfaceC3048aMo12172C, (i17 << 3) & 112, 28);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingCheckboxesAreaFragment bookingServicingCheckboxesAreaFragment = data.getBookingServicingCheckboxesAreaFragment();
            interfaceC3048aMo12172C.mo12271u(2113529893);
            if (bookingServicingCheckboxesAreaFragment != null) {
                interfaceC3048aMo12172C.mo12271u(-719090319);
                boolean z16 = (57344 & i17) == i18;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function2() { // from class: kl1.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C40768i.m122361j(checkboxesAreaData, (List) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C52490k.m164966f(bookingServicingCheckboxesAreaFragment, modifier2, (Function2) objMo12199O3, interfaceC3048a2, (i17 << 3) & 112, 0);
                interfaceC3048aMo12172C = interfaceC3048a2;
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier2;
            BookingServicingLink bookingServicingLink = data.getBookingServicingLink();
            interfaceC3048aMo12172C.mo12271u(2113539057);
            if (bookingServicingLink == null) {
                function19 = function17;
                modifier3 = modifier5;
            } else {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                Function1<? super BookingServicingClientActionFragment, Unit> function115 = function17;
                C52524u0.m165049e(modifier5, bookingServicingLink, function115, interfaceC3048a3, (i17 & 14) | ((i17 >> 15) & 896), 0);
                modifier3 = modifier5;
                function19 = function115;
                interfaceC3048aMo12172C = interfaceC3048a3;
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier6 = modifier3;
            BookingServicingCustomTriggerDatePickerFragment bookingServicingCustomTriggerDatePickerFragment = data.getBookingServicingCustomTriggerDatePickerFragment();
            interfaceC3048aMo12172C.mo12271u(2113545739);
            if (bookingServicingCustomTriggerDatePickerFragment == null) {
                function110 = function18;
                z14 = true;
                i19 = 536870912;
            } else {
                interfaceC3048aMo12172C.mo12271u(-719074039);
                boolean z17 = (i17 & 1879048192) == 536870912;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function3() { // from class: kl1.e
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return C40768i.m122362k(function18, (String) obj, (String) obj2, (EGDSOpenDatePickerActionFragment.DatePicker) obj3);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                i19 = 536870912;
                function110 = function18;
                z14 = true;
                C27463f0.m81745g(modifier6, bookingServicingCustomTriggerDatePickerFragment, null, false, (Function3) objMo12199O4, interfaceC3048aMo12172C, i17 & 14, 12);
                Unit unit6 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingSearchForm bookingServicingSearchForm = data.getBookingServicingSearchForm();
            interfaceC3048aMo12172C.mo12271u(2113560617);
            if (bookingServicingSearchForm == null) {
                int i35 = i19;
                interfaceC53449i13 = interfaceC53449i12;
                i25 = i35;
                function111 = function19;
                i24 = i17;
                z15 = z14;
                modifier4 = modifier6;
                function112 = function110;
            } else {
                interfaceC3048aMo12172C.mo12271u(-719061847);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(flightSearchCriteriaInput);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                FullScreenMode.Off off = FullScreenMode.Off.f46121d;
                C18518c c18518c = C18518c.f60317a;
                int i36 = C18518c.f60318b;
                function111 = function19;
                FlightSearchFormPaddings flightSearchFormPaddings = new FlightSearchFormPaddings(C1998d1.m7341d(c18518c.m48461s5(interfaceC3048aMo12172C, i36), c18518c.m48461s5(interfaceC3048aMo12172C, i36), c18518c.m48517z5(interfaceC3048aMo12172C, i36), c18518c.m48461s5(interfaceC3048aMo12172C, i36)), C1998d1.m7341d(c18518c.m48461s5(interfaceC3048aMo12172C, i36), C42759h.m134762p(c18518c.m48112A5(interfaceC3048aMo12172C, i36) + c18518c.m48469t5(interfaceC3048aMo12172C, i36)), c18518c.m48517z5(interfaceC3048aMo12172C, i36), c18518c.m48517z5(interfaceC3048aMo12172C, i36)));
                List listM123518e = C41062e.m123518e(EnumC65768b.f264192e);
                Modifier modifierM7555a = C2042r0.m7555a(C2043r1.m7573h(modifier6, 0.0f, 1, null), EnumC2048t0.Max);
                interfaceC3048aMo12172C.mo12271u(-719030228);
                boolean z18 = ((458752 & i17) == 131072) | ((((3670016 & i17) ^ 1572864) > 1048576 && interfaceC3048aMo12172C.mo12268t(interfaceC53449i12)) || (i17 & 1572864) == 1048576);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (z18 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: kl1.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40768i.m122363l(onSearchSubmit, interfaceC53449i12, (AbstractC62778b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                z15 = true;
                Function1<? super AbstractC40785q0, Unit> function116 = function110;
                InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                i24 = i17;
                int i37 = i19;
                interfaceC53449i13 = interfaceC53449i12;
                i25 = i37;
                function112 = function116;
                modifier4 = modifier6;
                C62786d1.m195643j0(modifierM7555a, off, flightSearchCriteriaInput, false, false, false, listM123518e, false, interfaceC53449i15, flightSearchFormPaddings, null, null, false, (Function1) objMo12199O6, interfaceC3048a4, (FullScreenMode.Off.f46122e << 3) | 1597440 | (i17 & 896) | (FlightSearchFormPaddings.f264206d << 27), 0, 7336);
                interfaceC3048aMo12172C = interfaceC3048a4;
                Unit unit7 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingCustomTriggerTravelerSelectorFragment bookingServicingCustomTriggerTravelerSelectorFragment = data.getBookingServicingCustomTriggerTravelerSelectorFragment();
            if (bookingServicingCustomTriggerTravelerSelectorFragment == null) {
                bookingServicingTravelerSelectorData4 = bookingServicingTravelerSelectorData3;
            } else {
                interfaceC3048aMo12172C.mo12271u(-719005395);
                boolean z19 = (i24 & 1879048192) == i25 ? z15 : false;
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (z19 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O7 = new Function2() { // from class: kl1.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C40768i.m122364m(function112, ((Integer) obj).intValue(), (List) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                bookingServicingTravelerSelectorData4 = bookingServicingTravelerSelectorData3;
                C32362b c32362b = new C32362b(bookingServicingCustomTriggerTravelerSelectorFragment, bookingServicingTravelerSelectorData4, (Function2) objMo12199O7);
                interfaceC3048aMo12172C.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C32361a.class), interfaceC4101i1M258235a, null, c32362b, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12221Z();
                C27493u0.m81796i((C32361a) abstractC4086d1M258242e, modifier4, interfaceC3048aMo12172C, (i24 << 3) & 112, 0);
                Unit unit8 = Unit.f159932a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function113 = function111;
            function114 = function112;
            bookingServicingTravelerSelectorData5 = bookingServicingTravelerSelectorData4;
            interfaceC53449i14 = interfaceC53449i13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kl1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40768i.m122365n(modifier4, data, flightSearchCriteriaInput, callToActionCardData, checkboxesAreaData, onSearchSubmit, interfaceC53449i14, function113, bookingServicingTravelerSelectorData5, function114, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m122360i(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m122361j(BookingServicingCheckboxesAreaData bookingServicingCheckboxesAreaData, List checkBoxes, boolean z14) {
        Intrinsics.checkNotNullParameter(checkBoxes, "checkBoxes");
        bookingServicingCheckboxesAreaData.m122426c().invoke(checkBoxes, Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m122362k(Function1 function1, String str, String str2, EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        function1.invoke(new AbstractC40785q0.OnCheckAvailabilityButtonClicked(str, str2, datePicker));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m122363l(Function1 function1, InterfaceC53449i1 interfaceC53449i1, AbstractC62778b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC62778b.f) {
            function1.invoke(((AbstractC62778b.f) action).getFlightSRPParams().m206368a());
        } else if (action instanceof AbstractC62778b.a) {
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m122364m(Function1 function1, int i14, List children) {
        Intrinsics.checkNotNullParameter(children, "children");
        function1.invoke(new AbstractC40785q0.TravelerSelectorDoneButtonAction(i14, children));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m122365n(Modifier modifier, BookingServicingCardElement bookingServicingCardElement, FlightSearchCriteriaInput flightSearchCriteriaInput, BookingServicingCardCtaData bookingServicingCardCtaData, BookingServicingCheckboxesAreaData bookingServicingCheckboxesAreaData, Function1 function1, InterfaceC53449i1 interfaceC53449i1, Function1 function12, BookingServicingTravelerSelectorData bookingServicingTravelerSelectorData, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122359h(modifier, bookingServicingCardElement, flightSearchCriteriaInput, bookingServicingCardCtaData, bookingServicingCheckboxesAreaData, function1, interfaceC53449i1, function12, bookingServicingTravelerSelectorData, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m122366o(AbstractC40785q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
