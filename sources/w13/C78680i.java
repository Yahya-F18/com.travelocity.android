package w13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.CommonWordsValidation;
import o03.ForbiddenInputsValidation;
import o03.MaxLengthInputValidation;
import o03.MinLengthInputValidation;
import o03.RegexCustomValidation;
import o03.RegexInputValidation;
import o03.RequiredInputValidation;
import o03.Validations;
import org.jetbrains.annotations.NotNull;
import w13.AbstractC78679h;

/* compiled from: ValidationResult.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aI\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\"\b\u0002\u0010\u0006\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lo03/ab;", "", "value", "commonWords", "Lkotlin/Function1;", "", "inputsResolver", "Lw13/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/ab;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lw13/h;", "validationList", "d", "(Ljava/lang/String;Ljava/util/List;)Lw13/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/ab;)Ljava/lang/String;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w13.i */
/* loaded from: classes3.dex */
public final class C78680i {
    @NotNull
    /* renamed from: a */
    public static final AbstractC78679h m247032a(@NotNull Validations validations, @NotNull String value, String str, Function1<? super List<String>, ? extends List<String>> function1) {
        List<String> listM177067b;
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(validations, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        MinLengthInputValidation minLengthInputValidation = validations.getMinLengthInputValidation();
        if (minLengthInputValidation != null) {
            return C78675d.m247027a(minLengthInputValidation, value);
        }
        MaxLengthInputValidation maxLengthInputValidation = validations.getMaxLengthInputValidation();
        if (maxLengthInputValidation != null) {
            return C78674c.m247026a(maxLengthInputValidation, value);
        }
        RegexInputValidation regexInputValidation = validations.getRegexInputValidation();
        if (regexInputValidation != null) {
            return C78677f.m247029a(regexInputValidation, value);
        }
        RequiredInputValidation requiredInputValidation = validations.getRequiredInputValidation();
        if (requiredInputValidation != null) {
            return C78678g.m247030a(requiredInputValidation, value);
        }
        RegexCustomValidation regexCustomValidation = validations.getRegexCustomValidation();
        if (regexCustomValidation != null) {
            return C78676e.m247028a(regexCustomValidation, value);
        }
        CommonWordsValidation commonWordsValidation = validations.getCommonWordsValidation();
        if (commonWordsValidation != null) {
            return C78672a.m247024a(commonWordsValidation, value, str);
        }
        ForbiddenInputsValidation forbiddenInputsValidation = validations.getForbiddenInputsValidation();
        if (forbiddenInputsValidation == null) {
            return AbstractC78679h.b.f322605a;
        }
        ForbiddenInputsValidation forbiddenInputsValidation2 = validations.getForbiddenInputsValidation();
        if (forbiddenInputsValidation2 == null || (listM177067b = forbiddenInputsValidation2.m177067b()) == null) {
            return AbstractC78679h.b.f322605a;
        }
        if (function1 == null || (arrayList = function1.invoke(listM177067b)) == null) {
            arrayList = new ArrayList<>();
        }
        return C78673b.m247025a(forbiddenInputsValidation, value, arrayList);
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC78679h m247033b(Validations validations, String str, String str2, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 4) != 0) {
            function1 = null;
        }
        return m247032a(validations, str, str2, function1);
    }

    /* renamed from: c */
    public static final String m247034c(@NotNull Validations validations) {
        Intrinsics.checkNotNullParameter(validations, "<this>");
        RegexInputValidation regexInputValidation = validations.getRegexInputValidation();
        if (regexInputValidation != null) {
            return regexInputValidation.getErrorMessage();
        }
        MinLengthInputValidation minLengthInputValidation = validations.getMinLengthInputValidation();
        if (minLengthInputValidation != null) {
            return minLengthInputValidation.getErrorMessage();
        }
        MaxLengthInputValidation maxLengthInputValidation = validations.getMaxLengthInputValidation();
        if (maxLengthInputValidation != null) {
            return maxLengthInputValidation.getErrorMessage();
        }
        RequiredInputValidation requiredInputValidation = validations.getRequiredInputValidation();
        if (requiredInputValidation != null) {
            return requiredInputValidation.getErrorMessage();
        }
        RegexCustomValidation regexCustomValidation = validations.getRegexCustomValidation();
        if (regexCustomValidation != null) {
            return regexCustomValidation.getErrorMessage();
        }
        ForbiddenInputsValidation forbiddenInputsValidation = validations.getForbiddenInputsValidation();
        if (forbiddenInputsValidation != null) {
            return forbiddenInputsValidation.getErrorMessage();
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC78679h m247035d(@NotNull String value, List<Validations> list) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (list != null) {
            Iterator<Validations> it = list.iterator();
            while (it.hasNext()) {
                String str = value;
                AbstractC78679h abstractC78679hM247033b = m247033b(it.next(), str, null, null, 6, null);
                if (abstractC78679hM247033b instanceof AbstractC78679h.a) {
                    return abstractC78679hM247033b;
                }
                value = str;
            }
        }
        return AbstractC78679h.b.f322605a;
    }
}
