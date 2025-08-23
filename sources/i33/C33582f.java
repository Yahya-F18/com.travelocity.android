package i33;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSFormInputValidation.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"", "email", "", "d", "(Ljava/lang/String;)Z", "Li33/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Li33/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Li33/d;", "egdsFormInputValidation", "egcomponents_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i33.f */
/* loaded from: classes3.dex */
public final class C33582f {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC33578d f126823a = new InterfaceC33578d() { // from class: i33.e
        @Override // i33.InterfaceC33578d
        /* renamed from: a */
        public final String mo99712a(String str, List list) {
            return C33582f.m99717b(str, list);
        }
    };

    /* renamed from: b */
    public static final String m99717b(String input, List validations) {
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(validations, "validations");
        Iterator it = validations.iterator();
        while (it.hasNext()) {
            AbstractC33585g0 abstractC33585g0 = (AbstractC33585g0) it.next();
            if (abstractC33585g0 instanceof EGDSMaxLengthInputValidation) {
                EGDSMaxLengthInputValidation eGDSMaxLengthInputValidation = (EGDSMaxLengthInputValidation) abstractC33585g0;
                if (input.length() > eGDSMaxLengthInputValidation.getMaxLength()) {
                    return eGDSMaxLengthInputValidation.getErrorMessage();
                }
            } else if (abstractC33585g0 instanceof EGDSMinLengthInputValidation) {
                EGDSMinLengthInputValidation eGDSMinLengthInputValidation = (EGDSMinLengthInputValidation) abstractC33585g0;
                if (input.length() < eGDSMinLengthInputValidation.getMinLength()) {
                    return eGDSMinLengthInputValidation.getErrorMessage();
                }
            } else if (abstractC33585g0 instanceof EGDSRegexInputValidation) {
                EGDSRegexInputValidation eGDSRegexInputValidation = (EGDSRegexInputValidation) abstractC33585g0;
                if (!new Regex(eGDSRegexInputValidation.getPattern()).m130249b(input)) {
                    return eGDSRegexInputValidation.getErrorMessage();
                }
            } else if (!(abstractC33585g0 instanceof EGDSRequiredInputValidation)) {
                if (!(abstractC33585g0 instanceof EGDSMultiEmailValidation)) {
                    str = input;
                    if ((abstractC33585g0 instanceof EGDSSingleEmailValidation) && !m99719d(str)) {
                        return ((EGDSSingleEmailValidation) abstractC33585g0).getErrorMessage();
                    }
                } else if (input.length() != 0) {
                    str = input;
                    Iterator it4 = StringsKt.split$default(str, new String[]{","}, false, 0, 6, null).iterator();
                    while (it4.hasNext()) {
                        if (!m99719d((String) it4.next())) {
                            return ((EGDSMultiEmailValidation) abstractC33585g0).getErrorMessage();
                        }
                    }
                }
                input = str;
            } else if (input.length() == 0) {
                return ((EGDSRequiredInputValidation) abstractC33585g0).getErrorMessage();
            }
            str = input;
            input = str;
        }
        return "";
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC33578d m99718c() {
        return f126823a;
    }

    /* renamed from: d */
    public static final boolean m99719d(String str) {
        return new Regex("\\w+([.-]?\\w+)*@\\w+([.-]?\\w+)*(\\.\\w{2,3})+$").m130249b(StringsKt.m130352t1(str).toString());
    }
}
