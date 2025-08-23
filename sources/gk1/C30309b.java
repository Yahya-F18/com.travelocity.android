package gk1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.C36831k4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p378kc.EgdsAffiliateMaxLengthInputValidation;
import p378kc.EgdsAffiliateMinLengthInputValidation;
import p378kc.EgdsAffiliateRequiredInputValidation;
import p378kc.EgdsAffiliatesRegexInputValidation;

/* compiled from: InputTextValidationHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lgk1/b;", "", "<init>", "()V", "", "data", "", "Lkc/gz;", "validations", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gk1.b */
/* loaded from: classes18.dex */
public final class C30309b {
    @NotNull
    /* renamed from: a */
    public final String m90564a(@NotNull String data, List<EgdsAffiliatesRegexInputValidation> validations) {
        Object next;
        Object next2;
        Object next3;
        String errorMessage;
        String errorMessage2;
        String errorMessage3;
        Intrinsics.checkNotNullParameter(data, "data");
        if (validations != null) {
            List<EgdsAffiliatesRegexInputValidation> list = validations;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((EgdsAffiliatesRegexInputValidation) next).get__typename(), C36831k4.f141533a.m110324i())) {
                    break;
                }
            }
            EgdsAffiliatesRegexInputValidation egdsAffiliatesRegexInputValidation = (EgdsAffiliatesRegexInputValidation) next;
            EgdsAffiliateMinLengthInputValidation egdsAffiliateMinLengthInputValidation = egdsAffiliatesRegexInputValidation != null ? egdsAffiliatesRegexInputValidation.getEgdsAffiliateMinLengthInputValidation() : null;
            Iterator<T> it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                if (Intrinsics.m123810e(((EgdsAffiliatesRegexInputValidation) next2).get__typename(), C36831k4.f141533a.m110323h())) {
                    break;
                }
            }
            EgdsAffiliatesRegexInputValidation egdsAffiliatesRegexInputValidation2 = (EgdsAffiliatesRegexInputValidation) next2;
            EgdsAffiliateMaxLengthInputValidation egdsAffiliateMaxLengthInputValidation = egdsAffiliatesRegexInputValidation2 != null ? egdsAffiliatesRegexInputValidation2.getEgdsAffiliateMaxLengthInputValidation() : null;
            Iterator<T> it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it5.next();
                if (Intrinsics.m123810e(((EgdsAffiliatesRegexInputValidation) next3).get__typename(), C36831k4.f141533a.m110325j())) {
                    break;
                }
            }
            EgdsAffiliatesRegexInputValidation egdsAffiliatesRegexInputValidation3 = (EgdsAffiliatesRegexInputValidation) next3;
            EgdsAffiliateRequiredInputValidation egdsAffiliateRequiredInputValidation = egdsAffiliatesRegexInputValidation3 != null ? egdsAffiliatesRegexInputValidation3.getEgdsAffiliateRequiredInputValidation() : null;
            if (StringsKt.m130339n0(data)) {
                return (egdsAffiliateRequiredInputValidation == null || (errorMessage3 = egdsAffiliateRequiredInputValidation.getErrorMessage()) == null) ? "" : errorMessage3;
            }
            if ((egdsAffiliateMinLengthInputValidation != null ? egdsAffiliateMinLengthInputValidation.getMinLength() : 0) > data.length()) {
                return (egdsAffiliateMinLengthInputValidation == null || (errorMessage2 = egdsAffiliateMinLengthInputValidation.getErrorMessage()) == null) ? "" : errorMessage2;
            }
            if ((egdsAffiliateMaxLengthInputValidation != null ? egdsAffiliateMaxLengthInputValidation.getMaxLength() : 0) < data.length() && egdsAffiliateMaxLengthInputValidation != null && (errorMessage = egdsAffiliateMaxLengthInputValidation.getErrorMessage()) != null) {
                return errorMessage;
            }
        }
        return "";
    }
}
