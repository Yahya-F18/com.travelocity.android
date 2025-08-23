package vi2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import re.EgdsRequiredInputValidation;
import re.OffersInquiryFormInputValidation;
import vi2.AbstractC77828a;

/* compiled from: ValidationResult.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000b\u001a\u00020\u0005*\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000e\u001a\u00020\u0005*\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0011\u001a\u00020\u0005*\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0014\u001a\u00020\u0005*\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0017\u001a\u00020\u0005*\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"", "value", "", "Lre/l40;", "validationList", "Lvi2/a;", "g", "(Ljava/lang/String;Ljava/util/List;)Lvi2/a;", "errorMessage", "e", "(Ljava/lang/String;Ljava/lang/String;)Lvi2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/l40;Ljava/lang/String;)Lvi2/a;", "Lre/wt;", PhoneLaunchActivity.TAG, "(Lre/wt;Ljava/lang/String;Ljava/lang/String;)Lvi2/a;", "Lie/i;", "b", "(Lie/i;Ljava/lang/String;Ljava/lang/String;)Lvi2/a;", "Lie/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lie/k;Ljava/lang/String;Ljava/lang/String;)Lvi2/a;", "Lie/p;", "d", "(Lie/p;Ljava/lang/String;Ljava/lang/String;)Lvi2/a;", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vi2.b */
/* loaded from: classes2.dex */
public final class C77829b {
    /* renamed from: a */
    public static final AbstractC77828a m244726a(OffersInquiryFormInputValidation offersInquiryFormInputValidation, String str) {
        EgdsMinLengthInputValidation egdsMinLengthInputValidation = offersInquiryFormInputValidation.getEgdsMinLengthInputValidation();
        if (egdsMinLengthInputValidation != null) {
            return m244728c(egdsMinLengthInputValidation, str, offersInquiryFormInputValidation.getErrorMessage());
        }
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = offersInquiryFormInputValidation.getEgdsMaxLengthInputValidation();
        if (egdsMaxLengthInputValidation != null) {
            return m244727b(egdsMaxLengthInputValidation, str, offersInquiryFormInputValidation.getErrorMessage());
        }
        EgdsRegexInputValidationFragment egdsRegexInputValidationFragment = offersInquiryFormInputValidation.getEgdsRegexInputValidationFragment();
        if (egdsRegexInputValidationFragment != null) {
            return m244729d(egdsRegexInputValidationFragment, str, offersInquiryFormInputValidation.getErrorMessage());
        }
        EgdsRequiredInputValidation egdsRequiredInputValidation = offersInquiryFormInputValidation.getEgdsRequiredInputValidation();
        return egdsRequiredInputValidation != null ? m244731f(egdsRequiredInputValidation, str, offersInquiryFormInputValidation.getErrorMessage()) : AbstractC77828a.b.f318845a;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC77828a m244727b(@NotNull EgdsMaxLengthInputValidation egdsMaxLengthInputValidation, @NotNull String value, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(egdsMaxLengthInputValidation, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return value.length() <= egdsMaxLengthInputValidation.getMaxLength() ? AbstractC77828a.b.f318845a : new AbstractC77828a.a(errorMessage);
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC77828a m244728c(@NotNull EgdsMinLengthInputValidation egdsMinLengthInputValidation, @NotNull String value, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(egdsMinLengthInputValidation, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return value.length() >= egdsMinLengthInputValidation.getMinLength() ? AbstractC77828a.b.f318845a : new AbstractC77828a.a(errorMessage);
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC77828a m244729d(@NotNull EgdsRegexInputValidationFragment egdsRegexInputValidationFragment, @NotNull String value, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(egdsRegexInputValidationFragment, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new Regex(egdsRegexInputValidationFragment.getPattern()).m130253h(value) ? AbstractC77828a.b.f318845a : new AbstractC77828a.a(errorMessage);
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC77828a m244730e(@NotNull String value, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return (value.length() == 0 || StringsKt.m130339n0(value)) ? new AbstractC77828a.a(errorMessage) : AbstractC77828a.b.f318845a;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC77828a m244731f(@NotNull EgdsRequiredInputValidation egdsRequiredInputValidation, @NotNull String value, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(egdsRequiredInputValidation, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return m244730e(value, errorMessage);
    }

    @NotNull
    /* renamed from: g */
    public static final AbstractC77828a m244732g(@NotNull String value, List<OffersInquiryFormInputValidation> list) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (list != null) {
            Iterator<OffersInquiryFormInputValidation> it = list.iterator();
            while (it.hasNext()) {
                AbstractC77828a abstractC77828aM244726a = m244726a(it.next(), value);
                if (abstractC77828aM244726a instanceof AbstractC77828a.a) {
                    return abstractC77828aM244726a;
                }
            }
        }
        return AbstractC77828a.b.f318845a;
    }
}
