package hn1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextInputFieldFragment;
import ie.EgdsInputValidation;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentEgdsMaxLengthInputValidation;
import p513pi.PaymentEgdsMinLengthInputValidation;
import p513pi.PaymentEgdsRegexInputValidation;
import p513pi.PaymentEgdsRequiredInputValidation;
import p513pi.PaymentsTextInputField;
import p737xe.PaymentForm;

/* compiled from: GiftCardMapper.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00000\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0000H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "Lpi/k5$c;", "Lge/ca$c;", "b", "(Ljava/util/List;)Ljava/util/List;", "Lxe/i0$a;", "elements", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/Map;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hn1.a */
/* loaded from: classes18.dex */
public final class C32422a {
    @NotNull
    /* renamed from: a */
    public static final Map<String, List<EgdsTextInputFieldFragment.Validation>> m96028a(@NotNull List<PaymentForm.Element> elements) {
        List<EgdsTextInputFieldFragment.Validation> listM123527n;
        List<EgdsTextInputFieldFragment.Validation> listM123527n2;
        Intrinsics.checkNotNullParameter(elements, "elements");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (PaymentForm.Element element : elements) {
            if (element.getPaymentInputTextFieldGC() != null) {
                List<PaymentsTextInputField.Validation> listM187873k = element.getPaymentInputTextFieldGC().getContent().getPaymentsTextInputField().m187873k();
                if (listM187873k == null || (listM123527n = m96029b(listM187873k)) == null) {
                    listM123527n = C41063f.m123527n();
                }
                linkedHashMap.put("CARD_NUMBER", listM123527n);
            } else if (element.getPaymentInformativeInputField() != null) {
                List<PaymentsTextInputField.Validation> listM187873k2 = element.getPaymentInformativeInputField().getContent().getPaymentsTextInputField().m187873k();
                if (listM187873k2 == null || (listM123527n2 = m96029b(listM187873k2)) == null) {
                    listM123527n2 = C41063f.m123527n();
                }
                linkedHashMap.put("PIN", listM123527n2);
            }
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: b */
    public static final List<EgdsTextInputFieldFragment.Validation> m96029b(@NotNull List<PaymentsTextInputField.Validation> list) {
        String errorMessage;
        String str;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<PaymentsTextInputField.Validation> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (PaymentsTextInputField.Validation validation : list2) {
            PaymentEgdsRequiredInputValidation paymentEgdsRequiredInputValidation = validation.getPaymentEgdsRequiredInputValidation();
            PaymentEgdsMinLengthInputValidation paymentEgdsMinLengthInputValidation = validation.getPaymentEgdsMinLengthInputValidation();
            PaymentEgdsMaxLengthInputValidation paymentEgdsMaxLengthInputValidation = validation.getPaymentEgdsMaxLengthInputValidation();
            PaymentEgdsRegexInputValidation paymentEgdsRegexInputValidation = validation.getPaymentEgdsRegexInputValidation();
            String str2 = paymentEgdsRequiredInputValidation != null ? "EGDSRequiredInputValidation" : "";
            EgdsRegexInputValidationFragment egdsRegexInputValidationFragment = null;
            if (paymentEgdsRequiredInputValidation == null || (errorMessage = paymentEgdsRequiredInputValidation.getErrorMessage()) == null) {
                if (paymentEgdsMinLengthInputValidation != null) {
                    errorMessage = paymentEgdsMinLengthInputValidation.getErrorMessage();
                } else {
                    errorMessage = paymentEgdsMaxLengthInputValidation != null ? paymentEgdsMaxLengthInputValidation.getErrorMessage() : null;
                    if (errorMessage == null) {
                        errorMessage = paymentEgdsRegexInputValidation != null ? paymentEgdsRegexInputValidation.getErrorMessage() : null;
                        if (errorMessage == null) {
                            str = "";
                        }
                    }
                }
                str = errorMessage;
            } else {
                str = errorMessage;
            }
            EgdsMinLengthInputValidation egdsMinLengthInputValidation = paymentEgdsMinLengthInputValidation != null ? new EgdsMinLengthInputValidation(paymentEgdsMinLengthInputValidation.getMinLength()) : null;
            EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = paymentEgdsMaxLengthInputValidation != null ? new EgdsMaxLengthInputValidation(paymentEgdsMaxLengthInputValidation.getMaxLength()) : null;
            if (paymentEgdsRegexInputValidation != null) {
                egdsRegexInputValidationFragment = new EgdsRegexInputValidationFragment(paymentEgdsRegexInputValidation.getPattern());
            }
            arrayList.add(new EgdsTextInputFieldFragment.Validation("", new EgdsInputValidation(str2, str, egdsMinLengthInputValidation, egdsMaxLengthInputValidation, egdsRegexInputValidationFragment)));
        }
        return arrayList;
    }
}
