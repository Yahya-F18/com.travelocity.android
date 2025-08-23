package xi2;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.Option;
import vi2.AbstractC77828a;

/* compiled from: FieldModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJC\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lxi2/a;", "Lxi2/e;", "", "isFocused", "isRequired", "", "requiredErrorMessage", "Lvi2/a;", "validationResult", "Lsb3/t;", "selectedOption", "<init>", "(ZZLjava/lang/String;Lvi2/a;Lsb3/t;)V", "j", "(ZZLjava/lang/String;Lvi2/a;Lsb3/t;)Lxi2/a;", "i", "()Lvi2/a;", "e", "Lsb3/t;", "l", "()Lsb3/t;", "m", "(Lsb3/t;)V", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi2.a */
/* loaded from: classes2.dex */
public final class C83022a extends AbstractC83026e {

    /* renamed from: e, reason: from kotlin metadata */
    public Option selectedOption;

    public C83022a() {
        this(false, false, null, null, null, 31, null);
    }

    /* renamed from: k */
    public static /* synthetic */ C83022a m262112k(C83022a c83022a, boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, Option option, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = c83022a.getIsFocused();
        }
        if ((i14 & 2) != 0) {
            z15 = c83022a.getIsRequired();
        }
        if ((i14 & 4) != 0) {
            str = c83022a.getRequiredErrorMessage();
        }
        if ((i14 & 8) != 0) {
            abstractC77828a = c83022a.getValidationResult();
        }
        if ((i14 & 16) != 0) {
            option = c83022a.selectedOption;
        }
        Option option2 = option;
        String str2 = str;
        return c83022a.m262114j(z14, z15, str2, abstractC77828a, option2);
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC77828a m262113i() {
        return (getIsRequired() && this.selectedOption == null) ? new AbstractC77828a.a(getRequiredErrorMessage()) : AbstractC77828a.b.f318845a;
    }

    @NotNull
    /* renamed from: j */
    public final C83022a m262114j(boolean isFocused, boolean isRequired, @NotNull String requiredErrorMessage, AbstractC77828a validationResult, Option selectedOption) {
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        return new C83022a(isFocused, isRequired, requiredErrorMessage, validationResult, selectedOption);
    }

    /* renamed from: l, reason: from getter */
    public final Option getSelectedOption() {
        return this.selectedOption;
    }

    /* renamed from: m */
    public final void m262116m(Option option) {
        this.selectedOption = option;
    }

    public /* synthetic */ C83022a(boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, Option option, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? null : abstractC77828a, (i14 & 16) != 0 ? null : option);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C83022a(boolean z14, boolean z15, @NotNull String requiredErrorMessage, AbstractC77828a abstractC77828a, Option option) {
        super(z14, z15, requiredErrorMessage, abstractC77828a, null);
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        this.selectedOption = option;
    }
}
