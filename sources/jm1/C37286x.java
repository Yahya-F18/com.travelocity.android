package jm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextInputFieldFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutValidationEngine.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ljm1/x;", "", "<init>", "()V", "", "Lge/ca$c;", "rules", "", "input", "Ljm1/d2;", PhoneLaunchActivity.TAG, "(Ljava/util/List;Ljava/lang/String;)Ljm1/d2;", "Lie/g;", "rule", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lie/g;Ljava/lang/String;)Ljava/lang/String;", "", "e", "(Ljava/lang/String;)Z", "", "minLength", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILjava/lang/String;)Z", "maxLength", "b", "regexString", "d", "(Ljava/lang/String;Ljava/lang/String;)Z", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jm1.x */
/* loaded from: classes18.dex */
public final class C37286x {
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064 A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m111469a(ie.EgdsInputValidation r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = r5.get__typename()
            java.lang.String r1 = r5.getErrorMessage()
            java.lang.String r2 = "EGDSRequiredInputValidation"
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r2)
            r2 = 0
            if (r0 == 0) goto L18
            boolean r4 = r4.m111473e(r6)
            if (r4 != 0) goto L64
            goto L63
        L18:
            ie.p r0 = r5.getEgdsRegexInputValidationFragment()
            if (r0 == 0) goto L35
            ie.p r5 = r5.getEgdsRegexInputValidationFragment()
            if (r5 == 0) goto L29
            java.lang.String r5 = r5.getPattern()
            goto L2a
        L29:
            r5 = r2
        L2a:
            if (r5 != 0) goto L2e
            java.lang.String r5 = ""
        L2e:
            boolean r4 = r4.m111472d(r5, r6)
            if (r4 != 0) goto L64
            goto L63
        L35:
            ie.i r0 = r5.getEgdsMaxLengthInputValidation()
            r3 = 0
            if (r0 == 0) goto L4d
            ie.i r5 = r5.getEgdsMaxLengthInputValidation()
            if (r5 == 0) goto L4a
            int r5 = r5.getMaxLength()
            boolean r3 = r4.m111470b(r5, r6)
        L4a:
            if (r3 != 0) goto L64
            goto L63
        L4d:
            ie.k r0 = r5.getEgdsMinLengthInputValidation()
            if (r0 == 0) goto L64
            ie.k r5 = r5.getEgdsMinLengthInputValidation()
            if (r5 == 0) goto L61
            int r5 = r5.getMinLength()
            boolean r3 = r4.m111471c(r5, r6)
        L61:
            if (r3 != 0) goto L64
        L63:
            return r1
        L64:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jm1.C37286x.m111469a(ie.g, java.lang.String):java.lang.String");
    }

    /* renamed from: b */
    public final boolean m111470b(int maxLength, String input) {
        return input.length() <= maxLength;
    }

    /* renamed from: c */
    public final boolean m111471c(int minLength, String input) {
        return input.length() >= minLength;
    }

    /* renamed from: d */
    public final boolean m111472d(String regexString, String input) {
        return new Regex(regexString).m130253h(input);
    }

    /* renamed from: e */
    public final boolean m111473e(String input) {
        return !StringsKt.m130339n0(input);
    }

    @NotNull
    /* renamed from: f */
    public final ValidationResult m111474f(@NotNull List<EgdsTextInputFieldFragment.Validation> rules, @NotNull String input) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        Intrinsics.checkNotNullParameter(input, "input");
        if (rules.isEmpty()) {
            return new ValidationResult(false, null);
        }
        Iterator<EgdsTextInputFieldFragment.Validation> it = rules.iterator();
        while (it.hasNext()) {
            String strM111469a = m111469a(it.next().getEgdsInputValidation(), input);
            if (strM111469a != null) {
                return new ValidationResult(true, strM111469a);
            }
        }
        return new ValidationResult(false, null);
    }
}
