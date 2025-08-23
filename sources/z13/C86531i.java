package z13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.PasswordStrengthInput;
import o03.RegexCustomValidation;
import o03.Validations;
import o03.ValidationsListItems;
import org.jetbrains.annotations.NotNull;
import w13.AbstractC78679h;
import w13.C78680i;

/* compiled from: PasswordExtensions.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lo03/ab;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/ab;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lo03/y7$c;", "b", "(Lo03/y7$c;)Ljava/lang/String;", "", "Lo03/cb$a;", "", "Lw13/h;", "d", "(Ljava/util/List;)Ljava/util/Map;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z13.i */
/* loaded from: classes3.dex */
public final class C86531i {
    @NotNull
    /* renamed from: a */
    public static final String m271555a(@NotNull Validations validations) {
        String successAccessibilityMessage;
        Intrinsics.checkNotNullParameter(validations, "<this>");
        RegexCustomValidation regexCustomValidation = validations.getRegexCustomValidation();
        if (regexCustomValidation != null && (successAccessibilityMessage = regexCustomValidation.getSuccessAccessibilityMessage()) != null) {
            return successAccessibilityMessage;
        }
        RegexCustomValidation regexCustomValidation2 = validations.getRegexCustomValidation();
        String title = regexCustomValidation2 != null ? regexCustomValidation2.getTitle() : null;
        return title == null ? "" : title;
    }

    @NotNull
    /* renamed from: b */
    public static final String m271556b(@NotNull PasswordStrengthInput.PasswordInput passwordInput) {
        Intrinsics.checkNotNullParameter(passwordInput, "<this>");
        String egdsElementId = passwordInput.getPasswordInput().getEgdsElementId();
        return egdsElementId == null ? "" : egdsElementId;
    }

    @NotNull
    /* renamed from: c */
    public static final String m271557c(@NotNull Validations validations) {
        Intrinsics.checkNotNullParameter(validations, "<this>");
        RegexCustomValidation regexCustomValidation = validations.getRegexCustomValidation();
        String title = regexCustomValidation != null ? regexCustomValidation.getTitle() : null;
        return title == null ? "" : title;
    }

    @NotNull
    /* renamed from: d */
    public static final Map<Validations, AbstractC78679h> m271558d(@NotNull List<ValidationsListItems.Validation> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        HashMap map = new HashMap();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Validations validations = ((ValidationsListItems.Validation) it.next()).getValidations();
            String strM247034c = C78680i.m247034c(validations);
            if (strM247034c == null) {
                strM247034c = "";
            }
            map.put(validations, new AbstractC78679h.a(strM247034c));
        }
        return map;
    }
}
