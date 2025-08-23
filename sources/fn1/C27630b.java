package fn1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import dn1.GiftCardSheetContentState;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PaymentMethodAttributeInput;
import md0.xx1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p737xe.PaymentSheet;
import zm1.EnumC88004a;

/* compiled from: GiftCardFullSheetContent.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a½\u0001\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000b2\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lxe/o1;", "paymentSheet", "Lkotlin/Function1;", "", "", "showWebViewDialog", "", "Lmd0/jp2;", "onClick", "Ldn1/b;", "giftCardSheetContentState", "Lkotlin/Function2;", "onValueChange", "updateErrorMessage", "Lzm1/a;", "trackGiftCardModuleEvent", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "isNewInModuleErrorEnabled", "Lkotlin/Function0;", "onAdditionalDismissRequest", "b", "(Lxe/o1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ldn1/b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fn1.b */
/* loaded from: classes18.dex */
public final class C27630b {
    /* renamed from: b */
    public static final void m82152b(@NotNull final PaymentSheet paymentSheet, @NotNull final Function1<? super String, Unit> showWebViewDialog, @NotNull final Function1<? super List<PaymentMethodAttributeInput>, Unit> function1, @NotNull final GiftCardSheetContentState giftCardSheetContentState, @NotNull final Function2<? super String, ? super String, Unit> onValueChange, @NotNull final Function2<? super String, ? super String, Unit> function2, @NotNull final Function1<? super EnumC88004a, Unit> function12, @NotNull final String str, @NotNull final xx1 xx1Var, final boolean z14, @NotNull final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        boolean z15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        int i17;
        Function1<? super List<PaymentMethodAttributeInput>, Unit> onClick = function1;
        GiftCardSheetContentState giftCardSheetContentState2 = giftCardSheetContentState;
        Function2<? super String, ? super String, Unit> updateErrorMessage = function2;
        Function1<? super EnumC88004a, Unit> trackGiftCardModuleEvent = function12;
        String sessionId = str;
        xx1 lineOfBusiness = xx1Var;
        Function0<Unit> onAdditionalDismissRequest = function0;
        Intrinsics.checkNotNullParameter(paymentSheet, "paymentSheet");
        Intrinsics.checkNotNullParameter(showWebViewDialog, "showWebViewDialog");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(giftCardSheetContentState2, "giftCardSheetContentState");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(updateErrorMessage, "updateErrorMessage");
        Intrinsics.checkNotNullParameter(trackGiftCardModuleEvent, "trackGiftCardModuleEvent");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(onAdditionalDismissRequest, "onAdditionalDismissRequest");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1078078364);
        int i18 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(paymentSheet) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(showWebViewDialog) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(giftCardSheetContentState2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(onValueChange) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(updateErrorMessage) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(trackGiftCardModuleEvent) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(sessionId) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(lineOfBusiness) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            z15 = z14;
            i18 |= interfaceC3048aMo12172C.mo12274v(z15) ? 536870912 : 268435456;
        } else {
            z15 = z14;
        }
        int i19 = (i15 & 6) == 0 ? i15 | (interfaceC3048aMo12172C.mo12203Q(onAdditionalDismissRequest) ? 4 : 2) : i15;
        if ((i18 & 306783379) == 306783378 && (i19 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1078078364, i18, i19, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.GiftCardFullSheetContent (GiftCardFullSheetContent.kt:25)");
            }
            String sheetId = paymentSheet.getSheetId();
            if (Intrinsics.m123810e(sheetId, "PaymentGiftCardSheet")) {
                interfaceC3048aMo12172C.mo12271u(496783296);
                List<PaymentSheet.Content> listM260711a = paymentSheet.m260711a();
                if (listM260711a != null) {
                    for (PaymentSheet.Content content : listM260711a) {
                        interfaceC3048aMo12172C.mo12271u(496785194);
                        if (content.getPaymentForm() != null) {
                            int i24 = (i18 & 7168) | ((i18 >> 3) & 112) | (57344 & i18) | (458752 & i18) | (3670016 & i18) | (29360128 & i18) | (234881024 & i18);
                            i16 = i19;
                            i17 = i18;
                            C27635d0.m82154A(content.getPaymentForm(), onClick, null, giftCardSheetContentState2, onValueChange, updateErrorMessage, trackGiftCardModuleEvent, sessionId, lineOfBusiness, z15, onAdditionalDismissRequest, interfaceC3048aMo12172C, (1879048192 & i18) | i24, i19 & 14, 4);
                        } else {
                            i16 = i19;
                            i17 = i18;
                        }
                        InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                        interfaceC3048a3.mo12262r();
                        onClick = function1;
                        giftCardSheetContentState2 = giftCardSheetContentState;
                        updateErrorMessage = function2;
                        trackGiftCardModuleEvent = function12;
                        sessionId = str;
                        lineOfBusiness = xx1Var;
                        z15 = z14;
                        onAdditionalDismissRequest = function0;
                        i18 = i17;
                        interfaceC3048aMo12172C = interfaceC3048a3;
                        i19 = i16;
                    }
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else {
                int i25 = i18;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (Intrinsics.m123810e(sheetId, "PaymentHelpGiftCardSheet")) {
                    interfaceC3048a2.mo12271u(496810316);
                    if (paymentSheet.m260711a() != null) {
                        C27637f.m82225d(paymentSheet.m260711a(), null, showWebViewDialog, interfaceC3048a2, (i25 << 3) & 896, 2);
                    }
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-1778522404);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fn1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27630b.m82153c(paymentSheet, showWebViewDialog, function1, giftCardSheetContentState, onValueChange, function2, function12, str, xx1Var, z14, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m82153c(PaymentSheet paymentSheet, Function1 function1, Function1 function12, GiftCardSheetContentState giftCardSheetContentState, Function2 function2, Function2 function22, Function1 function13, String str, xx1 xx1Var, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82152b(paymentSheet, function1, function12, giftCardSheetContentState, function2, function22, function13, str, xx1Var, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }
}
