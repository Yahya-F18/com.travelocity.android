package pp1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.EgdsInputValidation;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import java.util.List;
import jm1.ValidationResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormInput;

/* compiled from: SmartFormsValidationEngine.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lpp1/d;", "", "<init>", "()V", "", "Lgk/b0$c;", "rules", "", "input", "Ljm1/d2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;)Ljm1/d2;", "rule", "", "b", "(Lgk/b0$c;Ljava/lang/String;)Z", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Z", "", "minLength", "d", "(ILjava/lang/String;)Z", "maxLength", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "regexString", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pp1.d */
/* loaded from: classes18.dex */
public final class C60778d {
    @NotNull
    /* renamed from: a */
    public final ValidationResult m189821a(@NotNull List<SmartFormInput.Validation> rules, @NotNull String input) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        Intrinsics.checkNotNullParameter(input, "input");
        if (rules.isEmpty()) {
            return new ValidationResult(false, null);
        }
        for (SmartFormInput.Validation validation : rules) {
            if (m189822b(validation, input)) {
                return new ValidationResult(true, validation.getEgdsInputValidation().getErrorMessage());
            }
        }
        return new ValidationResult(false, null);
    }

    /* renamed from: b */
    public final boolean m189822b(SmartFormInput.Validation rule, String input) {
        EgdsInputValidation egdsInputValidation = rule.getEgdsInputValidation();
        if (egdsInputValidation.getEgdsMaxLengthInputValidation() != null) {
            EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = egdsInputValidation.getEgdsMaxLengthInputValidation();
            Intrinsics.m123812g(egdsMaxLengthInputValidation);
            return m189823c(egdsMaxLengthInputValidation.getMaxLength(), input);
        }
        if (egdsInputValidation.getEgdsMinLengthInputValidation() != null) {
            EgdsMinLengthInputValidation egdsMinLengthInputValidation = egdsInputValidation.getEgdsMinLengthInputValidation();
            Intrinsics.m123812g(egdsMinLengthInputValidation);
            return m189824d(egdsMinLengthInputValidation.getMinLength(), input);
        }
        if (egdsInputValidation.getEgdsRegexInputValidationFragment() != null) {
            EgdsRegexInputValidationFragment egdsRegexInputValidationFragment = egdsInputValidation.getEgdsRegexInputValidationFragment();
            Intrinsics.m123812g(egdsRegexInputValidationFragment);
            return m189825e(egdsRegexInputValidationFragment.getPattern(), input);
        }
        if (Intrinsics.m123810e(rule.getEgdsInputValidation().get__typename(), "EGDSRequiredInputValidation")) {
            return m189826f(input);
        }
        throw new Error("Unrecognised validation rule");
    }

    /* renamed from: c */
    public final boolean m189823c(int maxLength, String input) {
        return input.length() > maxLength;
    }

    /* renamed from: d */
    public final boolean m189824d(int minLength, String input) {
        return input.length() < minLength;
    }

    /* renamed from: e */
    public final boolean m189825e(String regexString, String input) {
        return !new Regex(regexString).m130253h(input);
    }

    /* renamed from: f */
    public final boolean m189826f(String input) {
        return StringsKt.m130339n0(input);
    }
}
