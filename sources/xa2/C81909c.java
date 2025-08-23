package xa2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import za2.AbstractC86999s;
import za2.MaxLengthInputValidation;
import za2.MinLengthInputValidation;
import za2.MultiEmailValidation;
import za2.RegexInputValidation;
import za2.RequiredInputValidation;

/* compiled from: FormInputValidation.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Lxa2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxa2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxa2/a;", "egdsFormInputValidation", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xa2.c */
/* loaded from: classes19.dex */
public final class C81909c {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC81907a f338745a = new InterfaceC81907a() { // from class: xa2.b
        @Override // xa2.InterfaceC81907a
        /* renamed from: a */
        public final String mo259378a(String str, List list) {
            return C81909c.m259380b(str, list);
        }
    };

    /* renamed from: b */
    public static final String m259380b(String input, List validations) {
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(validations, "validations");
        Iterator it = validations.iterator();
        while (it.hasNext()) {
            AbstractC86999s abstractC86999s = (AbstractC86999s) it.next();
            if (abstractC86999s instanceof MaxLengthInputValidation) {
                MaxLengthInputValidation maxLengthInputValidation = (MaxLengthInputValidation) abstractC86999s;
                if (input.length() > maxLengthInputValidation.getMaxLength()) {
                    return maxLengthInputValidation.getErrorMessage();
                }
            } else if (abstractC86999s instanceof MinLengthInputValidation) {
                MinLengthInputValidation minLengthInputValidation = (MinLengthInputValidation) abstractC86999s;
                if (input.length() < minLengthInputValidation.getMinLength()) {
                    return minLengthInputValidation.getErrorMessage();
                }
            } else if (abstractC86999s instanceof RegexInputValidation) {
                RegexInputValidation regexInputValidation = (RegexInputValidation) abstractC86999s;
                if (!new Regex(regexInputValidation.getPattern()).m130249b(input)) {
                    return regexInputValidation.getErrorMessage();
                }
            } else if (abstractC86999s instanceof RequiredInputValidation) {
                if (StringsKt.m130339n0(input)) {
                    return ((RequiredInputValidation) abstractC86999s).getErrorMessage();
                }
            } else {
                if (!(abstractC86999s instanceof MultiEmailValidation)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!StringsKt.m130339n0(input)) {
                    Regex regex = new Regex("^[^@,]+@[a-zA-Z0-9-]+(?:\\.[a-zA-Z0-9-]{2,64})*$");
                    str = input;
                    Iterator it4 = StringsKt.split$default(str, new String[]{","}, false, 0, 6, null).iterator();
                    while (it4.hasNext()) {
                        if (!regex.m130249b(StringsKt.m130352t1((String) it4.next()).toString())) {
                            return ((MultiEmailValidation) abstractC86999s).getErrorMessage();
                        }
                    }
                }
                input = str;
            }
            str = input;
            input = str;
        }
        return "";
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC81907a m259381c() {
        return f338745a;
    }
}
