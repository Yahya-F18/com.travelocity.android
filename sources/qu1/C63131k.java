package qu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import cu1.InterfaceC20687a;
import dv1.C23288l;
import gt1.RemoteValidationData;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ou1.InterfaceC58393a;
import ou1.InterfaceC58394b;
import ou1.InterfaceC58395c;
import re.CreditCardApplicationFormBenefitHeader;
import re.CreditCardApplicationFormHeader;
import re.CreditCardBanner;
import re.CreditCardCtaButton;
import re.CreditCardSheetContent;
import su1.C69728a0;

/* compiled from: FormContent.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¹\u0001\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b2\u001c\u0010\u0010\u001a\u0018\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\b2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\b2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "interactionModifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "Lou1/b;", "uiState", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lkotlin/Function1;", "Lre/mn$a;", "", "onConsentCtaPrimaryButtonClick", "onConsentCtaTertiaryButtonClick", "Lkotlin/Function2;", "", "Lcom/eg/shareduicomponents/creditcard/models/typealiases/applicationform/EgdsElementId;", "onFieldValueChange", "Lre/iq;", "onInfoLinkClick", "Lcu1/a;", "onAction", "Lgt1/a;", "onRemoteInputFieldValidation", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Lou1/b;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu1.k */
/* loaded from: classes18.dex */
public final class C63131k {
    /* renamed from: e */
    public static final void m196442e(@NotNull final Modifier interactionModifier, @NotNull final InterfaceC2006f1 paddingValues, @NotNull final InterfaceC58394b uiState, @NotNull final LazyListState lazyListState, @NotNull final Function1<? super CreditCardCtaButton.Action, Unit> onConsentCtaPrimaryButtonClick, @NotNull final Function1<? super CreditCardCtaButton.Action, Unit> onConsentCtaTertiaryButtonClick, @NotNull final Function2<? super String, ? super String, Unit> onFieldValueChange, @NotNull final Function1<? super CreditCardSheetContent, Unit> onInfoLinkClick, Function1<? super InterfaceC20687a, Unit> function1, Function1<? super RemoteValidationData, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function1<? super InterfaceC20687a, Unit> function13;
        final Function1<? super RemoteValidationData, Unit> function14;
        Function1<? super InterfaceC20687a, Unit> function15;
        final Function1<? super RemoteValidationData, Unit> function16;
        boolean z14;
        Triple triple;
        float fM48380i4;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        int i18;
        Function1<? super RemoteValidationData, Unit> function17;
        InterfaceC3048a interfaceC3048a3;
        CreditCardApplicationFormHeader header;
        Intrinsics.checkNotNullParameter(interactionModifier, "interactionModifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(onConsentCtaPrimaryButtonClick, "onConsentCtaPrimaryButtonClick");
        Intrinsics.checkNotNullParameter(onConsentCtaTertiaryButtonClick, "onConsentCtaTertiaryButtonClick");
        Intrinsics.checkNotNullParameter(onFieldValueChange, "onFieldValueChange");
        Intrinsics.checkNotNullParameter(onInfoLinkClick, "onInfoLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-894939460);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interactionModifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(paddingValues) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(uiState) : interfaceC3048aMo12172C.mo12203Q(uiState) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lazyListState) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onConsentCtaPrimaryButtonClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onConsentCtaTertiaryButtonClick) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onFieldValueChange) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 128) != 0) {
            i16 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onInfoLinkClick) ? 8388608 : 4194304;
        }
        int i19 = i15 & 256;
        if (i19 != 0) {
            i16 |= 100663296;
            function13 = function1;
        } else {
            function13 = function1;
            if ((i14 & 100663296) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 67108864 : 33554432;
            }
        }
        int i24 = i15 & 512;
        if (i24 != 0) {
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
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (i19 != 0) {
                interfaceC3048aMo12172C.mo12271u(1979705607);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: qu1.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63131k.m196443f((InterfaceC20687a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function15 = (Function1) objMo12199O;
            } else {
                function15 = function13;
            }
            if (i24 != 0) {
                interfaceC3048aMo12172C.mo12271u(1979707916);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: qu1.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63131k.m196444g((RemoteValidationData) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                function16 = (Function1) objMo12199O2;
            } else {
                function16 = function14;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-894939460, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.FormContent (FormContent.kt:35)");
            }
            boolean z15 = uiState instanceof InterfaceC58393a;
            if (z15) {
                InterfaceC58393a interfaceC58393a = (InterfaceC58393a) uiState;
                CreditCardApplicationFormHeader header2 = interfaceC58393a.getHeader();
                CreditCardBanner creditCardBanner = header2 != null ? header2.getCreditCardBanner() : null;
                z14 = z15;
                triple = new Triple(creditCardBanner, interfaceC58393a.getTitle(), interfaceC58393a.mo106249a());
            } else {
                z14 = z15;
                triple = uiState instanceof InterfaceC58395c ? new Triple(((InterfaceC58395c) uiState).m182664d(), null, null) : new Triple(null, null, null);
            }
            final CreditCardBanner creditCardBanner2 = (CreditCardBanner) triple.m122985a();
            final String str = (String) triple.m122986b();
            final List list = (List) triple.m122987c();
            final CreditCardApplicationFormBenefitHeader creditCardApplicationFormBenefitHeader = (creditCardBanner2 == null && z14 && (header = ((InterfaceC58393a) uiState).getHeader()) != null) ? header.getCreditCardApplicationFormBenefitHeader() : null;
            if (creditCardBanner2 != null) {
                interfaceC3048aMo12172C.mo12271u(1242008250);
                fM48380i4 = C18518c.f60317a.m48135D4(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else if (creditCardApplicationFormBenefitHeader != null) {
                interfaceC3048aMo12172C.mo12271u(1242076729);
                fM48380i4 = C18518c.f60317a.m48404l4(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1242119323);
                fM48380i4 = C18518c.f60317a.m48380i4(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            final Function1<? super InterfaceC20687a, Unit> function18 = function15;
            final Modifier modifierM7350m = C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i25), 0.0f, 2, null);
            final Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i25), 7, null);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(interactionModifier, paddingValues), "formContent");
            interfaceC3048aMo12172C.mo12271u(1979743801);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(modifierM7352o) | interfaceC3048aMo12172C.mo12277w(fM48380i4) | interfaceC3048aMo12172C.mo12203Q(creditCardBanner2) | interfaceC3048aMo12172C.mo12203Q(creditCardApplicationFormBenefitHeader) | interfaceC3048aMo12172C.mo12268t(modifierM7350m) | interfaceC3048aMo12172C.mo12268t(str) | interfaceC3048aMo12172C.mo12203Q(list) | ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(uiState))) | ((3670016 & i16) == 1048576) | ((29360128 & i16) == 8388608) | ((234881024 & i16) == 67108864) | ((1879048192 & i16) == 536870912) | ((57344 & i16) == 16384) | ((458752 & i16) == 131072);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                final float f14 = fM48380i4;
                i17 = 0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i18 = i16;
                Function1 function19 = new Function1() { // from class: qu1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63131k.m196445h(modifierM7352o, f14, creditCardBanner2, creditCardApplicationFormBenefitHeader, modifierM7350m, str, list, uiState, onFieldValueChange, onInfoLinkClick, function18, function16, onConsentCtaPrimaryButtonClick, onConsentCtaTertiaryButtonClick, (InterfaceC2252x) obj);
                    }
                };
                function17 = function16;
                function13 = function18;
                interfaceC3048a2.mo12187I(function19);
                objMo12199O3 = function19;
            } else {
                i17 = 0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i18 = i16;
                function17 = function16;
                function13 = function18;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a3 = interfaceC3048a2;
            C2080b.m7739a(modifierM15206a, lazyListState, null, false, null, null, null, false, (Function1) objMo12199O3, interfaceC3048a3, (i18 >> 6) & 112, 252);
            if (uiState.getIsLoading()) {
                C23288l.m68236b(interfaceC3048a3, i17);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function14 = function17;
        }
        final Function1<? super InterfaceC20687a, Unit> function110 = function13;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63131k.m196446i(interactionModifier, paddingValues, uiState, lazyListState, onConsentCtaPrimaryButtonClick, onConsentCtaTertiaryButtonClick, onFieldValueChange, onInfoLinkClick, function110, function14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m196443f(InterfaceC20687a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m196444g(RemoteValidationData remoteValidationData) {
        Intrinsics.checkNotNullParameter(remoteValidationData, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m196445h(Modifier modifier, float f14, CreditCardBanner creditCardBanner, CreditCardApplicationFormBenefitHeader creditCardApplicationFormBenefitHeader, Modifier modifier2, String str, List list, InterfaceC58394b interfaceC58394b, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        C63133l.m196447a(LazyColumn, modifier, f14, creditCardBanner, creditCardApplicationFormBenefitHeader);
        C63150t0.m196499a(LazyColumn, modifier2, str);
        C63148s0.m196495a(LazyColumn, modifier2, list);
        C63113c0.m196396a(LazyColumn, modifier2, interfaceC58394b.mo106252e(), function2, function1, function12, function13);
        C69728a0.m217711e(LazyColumn, modifier2, interfaceC58394b.getConsentCta(), function14, function15, false, null, 48, null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m196446i(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, InterfaceC58394b interfaceC58394b, LazyListState lazyListState, Function1 function1, Function1 function12, Function2 function2, Function1 function13, Function1 function14, Function1 function15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196442e(modifier, interfaceC2006f1, interfaceC58394b, lazyListState, function1, function12, function2, function13, function14, function15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
