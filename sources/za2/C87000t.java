package za2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.EgdsInputValidation;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValidationData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lie/g;", "Lza2/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lie/g;)Lza2/s;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: za2.t */
/* loaded from: classes19.dex */
public final class C87000t {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static final AbstractC86999s m273014a(@NotNull EgdsInputValidation egdsInputValidation) {
        EgdsRegexInputValidationFragment egdsRegexInputValidationFragment;
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidation;
        EgdsMinLengthInputValidation egdsMinLengthInputValidation;
        Intrinsics.checkNotNullParameter(egdsInputValidation, "<this>");
        String str = egdsInputValidation.get__typename();
        switch (str.hashCode()) {
            case -1012172051:
                if (str.equals("EGDSRegexInputValidation") && (egdsRegexInputValidationFragment = egdsInputValidation.getEgdsRegexInputValidationFragment()) != null) {
                    return new RegexInputValidation(egdsInputValidation.getErrorMessage(), egdsRegexInputValidationFragment.getPattern());
                }
                return null;
            case -642942244:
                if (str.equals("MultiEmailValidation")) {
                    return new MultiEmailValidation(egdsInputValidation.getErrorMessage());
                }
                return null;
            case 1420423763:
                if (str.equals("EGDSRequiredInputValidation")) {
                    return new RequiredInputValidation(egdsInputValidation.getErrorMessage());
                }
                return null;
            case 1539890922:
                if (str.equals("EGDSMaxLengthInputValidation") && (egdsMaxLengthInputValidation = egdsInputValidation.getEgdsMaxLengthInputValidation()) != null) {
                    return new MaxLengthInputValidation(egdsInputValidation.getErrorMessage(), egdsMaxLengthInputValidation.getMaxLength());
                }
                return null;
            case 1813798588:
                if (str.equals("EGDSMinLengthInputValidation") && (egdsMinLengthInputValidation = egdsInputValidation.getEgdsMinLengthInputValidation()) != null) {
                    return new MinLengthInputValidation(egdsInputValidation.getErrorMessage(), egdsMinLengthInputValidation.getMinLength());
                }
                return null;
            default:
                return null;
        }
    }
}
