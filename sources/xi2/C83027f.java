package xi2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.OffersInquiryFormInputValidation;
import vi2.AbstractC77828a;
import vi2.C77829b;

/* compiled from: FieldModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJU\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lxi2/f;", "Lxi2/e;", "", "isFocused", "isRequired", "", "requiredErrorMessage", "Lvi2/a;", "validationResult", "value", "", "Lre/l40;", "validationList", "<init>", "(ZZLjava/lang/String;Lvi2/a;Ljava/lang/String;Ljava/util/List;)V", "j", "(ZZLjava/lang/String;Lvi2/a;Ljava/lang/String;Ljava/util/List;)Lxi2/f;", "i", "(Ljava/lang/String;)Lvi2/a;", "e", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "n", "(Ljava/lang/String;)V", PhoneLaunchActivity.TAG, "Ljava/util/List;", "l", "()Ljava/util/List;", "setValidationList", "(Ljava/util/List;)V", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi2.f */
/* loaded from: classes2.dex */
public final class C83027f extends AbstractC83026e {

    /* renamed from: e, reason: from kotlin metadata */
    public String value;

    /* renamed from: f, reason: from kotlin metadata */
    public List<OffersInquiryFormInputValidation> validationList;

    public C83027f() {
        this(false, false, null, null, null, null, 63, null);
    }

    /* renamed from: k */
    public static /* synthetic */ C83027f m262139k(C83027f c83027f, boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, String str2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = c83027f.getIsFocused();
        }
        if ((i14 & 2) != 0) {
            z15 = c83027f.getIsRequired();
        }
        if ((i14 & 4) != 0) {
            str = c83027f.getRequiredErrorMessage();
        }
        if ((i14 & 8) != 0) {
            abstractC77828a = c83027f.getValidationResult();
        }
        if ((i14 & 16) != 0) {
            str2 = c83027f.value;
        }
        if ((i14 & 32) != 0) {
            list = c83027f.validationList;
        }
        String str3 = str2;
        List list2 = list;
        return c83027f.m262141j(z14, z15, str, abstractC77828a, str3, list2);
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC77828a m262140i(String value) {
        AbstractC77828a abstractC77828aM244732g = C77829b.m244732g(value == null ? "" : value, this.validationList);
        if (abstractC77828aM244732g instanceof AbstractC77828a.a) {
            return abstractC77828aM244732g;
        }
        if (!getIsRequired()) {
            return AbstractC77828a.b.f318845a;
        }
        if (value == null) {
            value = "";
        }
        return C77829b.m244730e(value, getRequiredErrorMessage());
    }

    @NotNull
    /* renamed from: j */
    public final C83027f m262141j(boolean isFocused, boolean isRequired, @NotNull String requiredErrorMessage, AbstractC77828a validationResult, String value, List<OffersInquiryFormInputValidation> validationList) {
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        return new C83027f(isFocused, isRequired, requiredErrorMessage, validationResult, value, validationList);
    }

    /* renamed from: l */
    public final List<OffersInquiryFormInputValidation> m262142l() {
        return this.validationList;
    }

    /* renamed from: m, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: n */
    public final void m262144n(String str) {
        this.value = str;
    }

    public /* synthetic */ C83027f(boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, String str2, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? null : abstractC77828a, (i14 & 16) != 0 ? null : str2, (i14 & 32) != 0 ? null : list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C83027f(boolean z14, boolean z15, @NotNull String requiredErrorMessage, AbstractC77828a abstractC77828a, String str, List<OffersInquiryFormInputValidation> list) {
        super(z14, z15, requiredErrorMessage, abstractC77828a, null);
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        this.value = str;
        this.validationList = list;
    }
}
