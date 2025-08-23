package r82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityMatchValidationRule;
import p251fw.LoginNumberInputField;

/* compiled from: CustomValidations.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "input", "", "Lfw/q8$b;", "customValidations", "Lr82/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;)Lr82/a;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r82.b */
/* loaded from: classes19.dex */
public final class C63873b {
    /* renamed from: a */
    public static final CustomValidationMessage m198685a(@NotNull String input, @NotNull List<LoginNumberInputField.CustomValidation> customValidations) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(customValidations, "customValidations");
        Iterator<T> it = customValidations.iterator();
        CustomValidationMessage customValidationMessage = null;
        while (it.hasNext()) {
            IdentityMatchValidationRule identityMatchValidationRule = ((LoginNumberInputField.CustomValidation) it.next()).getIdentityCustomValidationRule().getIdentityMatchValidationRule();
            if (identityMatchValidationRule != null && Intrinsics.m123810e(identityMatchValidationRule.getMatchString(), input)) {
                customValidationMessage = new CustomValidationMessage(identityMatchValidationRule.getMessage(), identityMatchValidationRule.getTheme());
            }
        }
        return customValidationMessage;
    }
}
