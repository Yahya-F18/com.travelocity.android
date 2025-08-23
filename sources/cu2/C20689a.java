package cu2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextAreaInputField;
import ge.EgdsTextInputFieldFragment;
import ie.EgdsInputValidation;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSTextAreaValidation;

/* compiled from: InputValidations.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\n\u001a\u0019\u0010\r\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\n\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lge/ca$c;", "", "input", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lge/ca$c;Ljava/lang/String;)Ljava/lang/String;", "Lge/f9$c;", "b", "(Lge/f9$c;Ljava/lang/String;)Ljava/lang/String;", "Lie/g;", "d", "(Lie/g;Ljava/lang/String;)Ljava/lang/String;", "g", "e", PhoneLaunchActivity.TAG, "", "Lsb3/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lsb3/n;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cu2.a */
/* loaded from: classes2.dex */
public final class C20689a {
    /* renamed from: a */
    public static final EGDSTextAreaValidation m60621a(List<EgdsTextAreaInputField.Validation> list) {
        Object next;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EgdsTextAreaInputField.Validation) next).getEgdsInputValidation().getEgdsMaxLengthInputValidation() != null) {
                    break;
                }
            }
            EgdsTextAreaInputField.Validation validation = (EgdsTextAreaInputField.Validation) next;
            if (validation != null) {
                EGDSTextAreaValidation eGDSTextAreaValidation = new EGDSTextAreaValidation(null, null, null, null, null, 31, null);
                EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = validation.getEgdsInputValidation().getEgdsMaxLengthInputValidation();
                eGDSTextAreaValidation.m213972f(egdsMaxLengthInputValidation != null ? Integer.valueOf(egdsMaxLengthInputValidation.getMaxLength()) : null);
                eGDSTextAreaValidation.m213973g(validation.getEgdsInputValidation().getErrorMessage());
                return eGDSTextAreaValidation;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final String m60622b(@NotNull EgdsTextAreaInputField.Validation validation, @NotNull String input) {
        Intrinsics.checkNotNullParameter(validation, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        return m60624d(validation.getEgdsInputValidation(), input);
    }

    @NotNull
    /* renamed from: c */
    public static final String m60623c(@NotNull EgdsTextInputFieldFragment.Validation validation, @NotNull String input) {
        Intrinsics.checkNotNullParameter(validation, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        return m60624d(validation.getEgdsInputValidation(), input);
    }

    @NotNull
    /* renamed from: d */
    public static final String m60624d(@NotNull EgdsInputValidation egdsInputValidation, @NotNull String input) {
        Intrinsics.checkNotNullParameter(egdsInputValidation, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        String str = egdsInputValidation.get__typename();
        int iHashCode = str.hashCode();
        return iHashCode != -1012172051 ? iHashCode != 1420423763 ? (iHashCode == 1539890922 && str.equals("EGDSMaxLengthInputValidation")) ? m60625e(egdsInputValidation, input) : "" : str.equals("EGDSRequiredInputValidation") ? m60627g(egdsInputValidation, input) : "" : !str.equals("EGDSRegexInputValidation") ? "" : m60626f(egdsInputValidation, input);
    }

    @NotNull
    /* renamed from: e */
    public static final String m60625e(@NotNull EgdsInputValidation egdsInputValidation, @NotNull String input) {
        Intrinsics.checkNotNullParameter(egdsInputValidation, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = egdsInputValidation.getEgdsMaxLengthInputValidation();
        if (egdsMaxLengthInputValidation != null) {
            String errorMessage = input.length() > egdsMaxLengthInputValidation.getMaxLength() ? egdsInputValidation.getErrorMessage() : "";
            if (errorMessage != null) {
                return errorMessage;
            }
        }
        return "";
    }

    @NotNull
    /* renamed from: f */
    public static final String m60626f(@NotNull EgdsInputValidation egdsInputValidation, @NotNull String input) {
        String pattern;
        Intrinsics.checkNotNullParameter(egdsInputValidation, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        EgdsRegexInputValidationFragment egdsRegexInputValidationFragment = egdsInputValidation.getEgdsRegexInputValidationFragment();
        return (egdsRegexInputValidationFragment == null || (pattern = egdsRegexInputValidationFragment.getPattern()) == null || new Regex(pattern, RegexOption.f164495k).m130253h(input)) ? "" : egdsInputValidation.getErrorMessage();
    }

    @NotNull
    /* renamed from: g */
    public static final String m60627g(@NotNull EgdsInputValidation egdsInputValidation, @NotNull String input) {
        Intrinsics.checkNotNullParameter(egdsInputValidation, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        return StringsKt.m130339n0(input) ? egdsInputValidation.getErrorMessage() : "";
    }
}
