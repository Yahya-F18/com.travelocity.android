package r82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityTextInputField;
import p251fw.LoginNumberInputField;
import p251fw.PasswordInput;
import p251fw.RequiredInputValidation;

/* compiled from: ValidationExtensions.kt */
@Metadata(m122959d1 = {"\u00008\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0006\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0001*\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"E", "", "", "input", "", "showErrorExplicitly", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;Z)Ljava/lang/String;", "Lfw/u9$a;", "validation", "e", "(Lfw/u9$a;Ljava/lang/String;)Ljava/lang/String;", "Lfw/q8$d;", PhoneLaunchActivity.TAG, "(Lfw/q8$d;Ljava/lang/String;Z)Ljava/lang/String;", "Lr82/d;", "result", "d", "(Lr82/d;Ljava/lang/String;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfw/q8$d;)Lr82/d;", "Lfw/p6;", "Lr82/c;", "g", "(Lfw/p6;)Ljava/util/List;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r82.f */
/* loaded from: classes19.dex */
public final class C63877f {
    @NotNull
    /* renamed from: a */
    public static final <E> String m198687a(List<? extends E> list, @NotNull String input, boolean z14) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (list == null) {
            return "";
        }
        for (Object obj : list) {
            if (obj instanceof LoginNumberInputField.Validation) {
                return m198692f((LoginNumberInputField.Validation) obj, input, z14);
            }
            if (obj instanceof PasswordInput.Validation) {
                return m198691e((PasswordInput.Validation) obj, input);
            }
        }
        return "";
    }

    /* renamed from: b */
    public static /* synthetic */ String m198688b(List list, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m198687a(list, str, z14);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC63875d m198689c(@NotNull LoginNumberInputField.Validation validation) {
        Intrinsics.checkNotNullParameter(validation, "<this>");
        return validation.getLoginRegexValidationRule() != null ? new InputFieldValidations(validation.getLoginRegexValidationRule().getErrorMessage(), validation.getLoginRegexValidationRule().getRegex()) : C63876e.f254711a;
    }

    /* renamed from: d */
    public static final String m198690d(InterfaceC63875d interfaceC63875d, String str) {
        return interfaceC63875d.mo198686a(str).length() > 0 ? interfaceC63875d.getErrorMessage() : "";
    }

    /* renamed from: e */
    public static final String m198691e(PasswordInput.Validation validation, String str) {
        validation.getRequiredInputValidation();
        if (str.length() != 0) {
            return "";
        }
        RequiredInputValidation requiredInputValidation = validation.getRequiredInputValidation();
        String errorMessage = requiredInputValidation != null ? requiredInputValidation.getErrorMessage() : null;
        return errorMessage == null ? "" : errorMessage;
    }

    /* renamed from: f */
    public static final String m198692f(LoginNumberInputField.Validation validation, String str, boolean z14) {
        InterfaceC63875d interfaceC63875dM198689c = m198689c(validation);
        return z14 ? interfaceC63875dM198689c.getErrorMessage() : m198690d(interfaceC63875dM198689c, str);
    }

    /* renamed from: g */
    public static final List<InputFieldValidations> m198693g(@NotNull IdentityTextInputField identityTextInputField) {
        Intrinsics.checkNotNullParameter(identityTextInputField, "<this>");
        List<IdentityTextInputField.RegexValidation> listM84216c = identityTextInputField.m84216c();
        if (listM84216c == null) {
            return null;
        }
        List<IdentityTextInputField.RegexValidation> list = listM84216c;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (IdentityTextInputField.RegexValidation regexValidation : list) {
            arrayList.add(new InputFieldValidations(regexValidation.getLoginRegexValidationRule().getErrorMessage(), regexValidation.getLoginRegexValidationRule().getRegex()));
        }
        return arrayList;
    }
}
