package tg1;

import aw3.C5629u0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vd0.EgdsMaxLengthInputValidation;
import vd0.EgdsMinLengthInputValidation;
import vd0.EgdsRegexInputValidation;
import vd0.EgdsRequiredInputValidation;
import vd0.EgdsTextInputField;
import vd0.PaymentAllowedBrandValidation;
import vd0.PaymentCardNumberLuhnValidation;

/* compiled from: ValidationEngine.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0011\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072$\b\u0002\u0010\r\u001a\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0019\u0010\u0016JW\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\"\u0010\r\u001a\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u001eJ)\u0010\"\u001a\u00020\u000e2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Ltg1/a;", "", "<init>", "()V", "", "Lvd0/m$c;", "rules", "", "input", "cardBrand", "Lkotlin/Pair;", "Law3/s0;", "", "maxMinLengthForCVV", "", "isCVVValidation", "Ltg1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;Z)Ltg1/c;", "maxLength", "maxLengthForCVV", PhoneLaunchActivity.TAG, "(ILjava/lang/String;Ljava/lang/Integer;Z)Z", "minLength", "minLengthForCVV", "g", "rule", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lvd0/m$c;Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;Z)Ljava/lang/String;", "i", "(Ljava/lang/String;)Z", "cardNo", "e", "allowedBrands", "d", "(Ljava/util/List;Ljava/lang/String;)Z", "pattern", "h", "(Ljava/lang/String;Ljava/lang/String;)Z", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tg1.a */
/* loaded from: classes17.dex */
public final class C72529a {

    /* renamed from: a */
    @NotNull
    public static final C72529a f292924a = new C72529a();

    /* renamed from: b */
    public static /* synthetic */ ValidationResult m228562b(C72529a c72529a, List list, String str, String str2, Pair pair, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i14 & 8) != 0) {
            pair = new Pair(C5629u0.m25784a(null), C5629u0.m25784a(null));
        }
        Pair pair2 = pair;
        if ((i14 & 16) != 0) {
            z14 = false;
        }
        return c72529a.m228563a(list, str, str3, pair2, z14);
    }

    @NotNull
    /* renamed from: a */
    public final ValidationResult m228563a(@NotNull List<EgdsTextInputField.Validation> rules, @NotNull String input, String cardBrand, @NotNull Pair<? extends InterfaceC5625s0<Integer>, ? extends InterfaceC5625s0<Integer>> maxMinLengthForCVV, boolean isCVVValidation) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(maxMinLengthForCVV, "maxMinLengthForCVV");
        if (rules.isEmpty() && !isCVVValidation) {
            return new ValidationResult(false, null);
        }
        Iterator<EgdsTextInputField.Validation> it = rules.iterator();
        while (it.hasNext()) {
            C72529a c72529a = this;
            String str = input;
            String str2 = cardBrand;
            Pair<? extends InterfaceC5625s0<Integer>, ? extends InterfaceC5625s0<Integer>> pair = maxMinLengthForCVV;
            boolean z14 = isCVVValidation;
            String strM228564c = c72529a.m228564c(it.next(), str, str2, pair, z14);
            if (strM228564c != null) {
                return new ValidationResult(true, strM228564c);
            }
            this = c72529a;
            input = str;
            cardBrand = str2;
            maxMinLengthForCVV = pair;
            isCVVValidation = z14;
        }
        return new ValidationResult(false, null);
    }

    /* renamed from: c */
    public final String m228564c(EgdsTextInputField.Validation rule, String input, String cardBrand, Pair<? extends InterfaceC5625s0<Integer>, ? extends InterfaceC5625s0<Integer>> maxMinLengthForCVV, boolean isCVVValidation) {
        PaymentAllowedBrandValidation paymentAllowedBrandValidation;
        PaymentCardNumberLuhnValidation paymentCardNumberLuhnValidation;
        EgdsMinLengthInputValidation egdsMinLengthInputValidation;
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidation;
        EgdsRegexInputValidation egdsRegexInputValidation;
        EgdsRequiredInputValidation egdsRequiredInputValidation;
        if (rule.getEgdsRequiredInputValidation() != null) {
            if (m228570i(input) || (egdsRequiredInputValidation = rule.getEgdsRequiredInputValidation()) == null) {
                return null;
            }
            return egdsRequiredInputValidation.getErrorMessage();
        }
        if (rule.getEgdsRegexInputValidation() != null) {
            EgdsRegexInputValidation egdsRegexInputValidation2 = rule.getEgdsRegexInputValidation();
            String pattern = egdsRegexInputValidation2 != null ? egdsRegexInputValidation2.getPattern() : null;
            if (pattern == null) {
                pattern = "";
            }
            if (m228569h(pattern, input) || (egdsRegexInputValidation = rule.getEgdsRegexInputValidation()) == null) {
                return null;
            }
            return egdsRegexInputValidation.getErrorMessage();
        }
        if (rule.getEgdsMaxLengthInputValidation() != null) {
            EgdsMaxLengthInputValidation egdsMaxLengthInputValidation2 = rule.getEgdsMaxLengthInputValidation();
            Intrinsics.m123812g(egdsMaxLengthInputValidation2);
            if (m228567f(egdsMaxLengthInputValidation2.getMaxLength(), input, maxMinLengthForCVV.m122970e().getValue(), isCVVValidation) || (egdsMaxLengthInputValidation = rule.getEgdsMaxLengthInputValidation()) == null) {
                return null;
            }
            return egdsMaxLengthInputValidation.getErrorMessage();
        }
        if (rule.getEgdsMinLengthInputValidation() != null) {
            EgdsMinLengthInputValidation egdsMinLengthInputValidation2 = rule.getEgdsMinLengthInputValidation();
            Intrinsics.m123812g(egdsMinLengthInputValidation2);
            if (m228568g(egdsMinLengthInputValidation2.getMinLength(), input, maxMinLengthForCVV.m122971f().getValue(), isCVVValidation) || (egdsMinLengthInputValidation = rule.getEgdsMinLengthInputValidation()) == null) {
                return null;
            }
            return egdsMinLengthInputValidation.getErrorMessage();
        }
        if (rule.getPaymentCardNumberLuhnValidation() != null) {
            if (m228566e(input) || (paymentCardNumberLuhnValidation = rule.getPaymentCardNumberLuhnValidation()) == null) {
                return null;
            }
            return paymentCardNumberLuhnValidation.getErrorMessage();
        }
        if (rule.getPaymentAllowedBrandValidation() != null) {
            PaymentAllowedBrandValidation paymentAllowedBrandValidation2 = rule.getPaymentAllowedBrandValidation();
            if (!m228565d(paymentAllowedBrandValidation2 != null ? paymentAllowedBrandValidation2.m243689a() : null, cardBrand) && (paymentAllowedBrandValidation = rule.getPaymentAllowedBrandValidation()) != null) {
                return paymentAllowedBrandValidation.getErrorMessage();
            }
        }
        return null;
    }

    /* renamed from: d */
    public final boolean m228565d(List<String> allowedBrands, String cardBrand) {
        if (cardBrand == null || StringsKt.m130339n0(cardBrand)) {
            return true;
        }
        if (allowedBrands != null) {
            return allowedBrands.contains(cardBrand);
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m228566e(String cardNo) {
        int i14 = 0;
        boolean z14 = false;
        for (int length = cardNo.length() - 1; -1 < length; length--) {
            int iCharAt = cardNo.charAt(length) - '0';
            if (z14) {
                iCharAt *= 2;
            }
            i14 = i14 + (iCharAt / 10) + (iCharAt % 10);
            z14 = !z14;
        }
        return i14 % 10 == 0;
    }

    /* renamed from: f */
    public final boolean m228567f(int maxLength, @NotNull String input, Integer maxLengthForCVV, boolean isCVVValidation) {
        Intrinsics.checkNotNullParameter(input, "input");
        return (maxLengthForCVV == null || !isCVVValidation) ? input.length() <= maxLength : input.length() <= maxLengthForCVV.intValue();
    }

    /* renamed from: g */
    public final boolean m228568g(int minLength, @NotNull String input, Integer minLengthForCVV, boolean isCVVValidation) {
        Intrinsics.checkNotNullParameter(input, "input");
        return (minLengthForCVV == null || !isCVVValidation) ? input.length() >= minLength : input.length() >= minLengthForCVV.intValue();
    }

    /* renamed from: h */
    public final boolean m228569h(String pattern, String input) {
        return new Regex(pattern).m130253h(input);
    }

    /* renamed from: i */
    public final boolean m228570i(String input) {
        return !StringsKt.m130339n0(input);
    }
}
