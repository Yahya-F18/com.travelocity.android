package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAgeRangeValidationRule;
import tm.UniversalProfileDependsOnValidationRule;
import tm.UniversalProfileIntegerRangeValidationRule;
import tm.UniversalProfileValidationRule;

/* compiled from: UniversalProfileValidationEngine.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lzv1/s1;", "", "<init>", "()V", "", "Ltm/se;", "rules", "", "input", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "rule", "b", "(Ltm/se;Ljava/lang/String;)Ljava/lang/String;", "Ltm/w6;", "dependentInput", "d", "(Ltm/w6;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ltm/se$a;", "errorMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltm/se$a;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ltm/se$c;", "e", "(Ltm/se$c;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "regexString", "error", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "g", "(Ljava/lang/String;Ljava/lang/String;)Z", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv1.s1 */
/* loaded from: classes18.dex */
public final class C88696s1 {
    @NotNull
    /* renamed from: a */
    public final String m278642a(@NotNull List<UniversalProfileValidationRule> rules, @NotNull String input) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        Intrinsics.checkNotNullParameter(input, "input");
        if (rules.isEmpty()) {
            return "";
        }
        Iterator<UniversalProfileValidationRule> it = rules.iterator();
        while (it.hasNext()) {
            String strM278643b = m278643b(it.next(), input);
            if (strM278643b.length() > 0) {
                return strM278643b;
            }
        }
        return "";
    }

    @NotNull
    /* renamed from: b */
    public final String m278643b(@NotNull UniversalProfileValidationRule rule, @NotNull String input) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(input, "input");
        return rule.getOnUniversalProfileRegexValidationRule() != null ? m278647f(rule.getOnUniversalProfileRegexValidationRule().getUniversalProfileRegexValidationRule().getRegex(), rule.getErrorMessage(), input) : rule.getOnUniversalProfileIntegerRangeValidationRule() != null ? m278646e(rule.getOnUniversalProfileIntegerRangeValidationRule(), rule.getErrorMessage(), input) : rule.getOnUniversalProfileAgeRangeValidationRule() != null ? m278644c(rule.getOnUniversalProfileAgeRangeValidationRule(), rule.getErrorMessage(), input) : "";
    }

    /* renamed from: c */
    public final String m278644c(UniversalProfileValidationRule.OnUniversalProfileAgeRangeValidationRule rule, String errorMessage, String input) throws ParseException {
        UniversalProfileAgeRangeValidationRule universalProfileAgeRangeValidationRule;
        int iM130462T;
        try {
            universalProfileAgeRangeValidationRule = rule.getUniversalProfileAgeRangeValidationRule();
            Date date = new SimpleDateFormat("mm/dd/yyyy", Locale.getDefault()).parse(input);
            if (date == null) {
                date = new Date();
            }
            long time = new Date().getTime() - date.getTime();
            Duration.Companion companion = Duration.INSTANCE;
            iM130462T = (int) (Duration.m130462T(DurationKt.m130509t(time, DurationUnit.f164533g), DurationUnit.f164537k) / 365);
        } catch (Exception unused) {
        }
        return (iM130462T > universalProfileAgeRangeValidationRule.getMax() || universalProfileAgeRangeValidationRule.getMin() > iM130462T) ? errorMessage : "";
    }

    @NotNull
    /* renamed from: d */
    public final String m278645d(@NotNull UniversalProfileDependsOnValidationRule rule, @NotNull String input, @NotNull String dependentInput) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(dependentInput, "dependentInput");
        return (m278648g(rule.getCriteria().getUniversalProfileDependsOnCriteria().getRegex(), dependentInput) && input.length() == 0) ? rule.getErrorMessage() : "";
    }

    /* renamed from: e */
    public final String m278646e(UniversalProfileValidationRule.OnUniversalProfileIntegerRangeValidationRule rule, String errorMessage, String input) throws NumberFormatException {
        int i14;
        UniversalProfileIntegerRangeValidationRule universalProfileIntegerRangeValidationRule;
        try {
            i14 = Integer.parseInt(input);
            universalProfileIntegerRangeValidationRule = rule.getUniversalProfileIntegerRangeValidationRule();
        } catch (NumberFormatException unused) {
        }
        return (i14 > universalProfileIntegerRangeValidationRule.getMax() || universalProfileIntegerRangeValidationRule.getMin() > i14) ? errorMessage : "";
    }

    /* renamed from: f */
    public final String m278647f(String regexString, String error, String input) {
        return !m278648g(regexString, input) ? error : "";
    }

    /* renamed from: g */
    public final boolean m278648g(String regexString, String input) {
        return new Regex(regexString).m130253h(input);
    }
}
