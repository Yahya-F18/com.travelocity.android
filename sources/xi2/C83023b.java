package xi2;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vi2.AbstractC77828a;

/* compiled from: FieldModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJC\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxi2/b;", "Lxi2/e;", "", "isFocused", "isRequired", "", "requiredErrorMessage", "Lvi2/a;", "validationResult", "isChecked", "<init>", "(ZZLjava/lang/String;Lvi2/a;Ljava/lang/Boolean;)V", "j", "(ZZLjava/lang/String;Lvi2/a;Ljava/lang/Boolean;)Lxi2/b;", "i", "(Ljava/lang/Boolean;)Lvi2/a;", "e", "Ljava/lang/Boolean;", "l", "()Ljava/lang/Boolean;", "m", "(Ljava/lang/Boolean;)V", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xi2.b */
/* loaded from: classes2.dex */
public final class C83023b extends AbstractC83026e {

    /* renamed from: e, reason: from kotlin metadata */
    public Boolean isChecked;

    public C83023b() {
        this(false, false, null, null, null, 31, null);
    }

    /* renamed from: k */
    public static /* synthetic */ C83023b m262117k(C83023b c83023b, boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, Boolean bool, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = c83023b.getIsFocused();
        }
        if ((i14 & 2) != 0) {
            z15 = c83023b.getIsRequired();
        }
        if ((i14 & 4) != 0) {
            str = c83023b.getRequiredErrorMessage();
        }
        if ((i14 & 8) != 0) {
            abstractC77828a = c83023b.getValidationResult();
        }
        if ((i14 & 16) != 0) {
            bool = c83023b.isChecked;
        }
        Boolean bool2 = bool;
        String str2 = str;
        return c83023b.m262119j(z14, z15, str2, abstractC77828a, bool2);
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC77828a m262118i(Boolean isChecked) {
        return (getIsRequired() && Intrinsics.m123810e(isChecked, Boolean.FALSE)) ? new AbstractC77828a.a(getRequiredErrorMessage()) : AbstractC77828a.b.f318845a;
    }

    @NotNull
    /* renamed from: j */
    public final C83023b m262119j(boolean isFocused, boolean isRequired, @NotNull String requiredErrorMessage, AbstractC77828a validationResult, Boolean isChecked) {
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        return new C83023b(isFocused, isRequired, requiredErrorMessage, validationResult, isChecked);
    }

    /* renamed from: l, reason: from getter */
    public final Boolean getIsChecked() {
        return this.isChecked;
    }

    /* renamed from: m */
    public final void m262121m(Boolean bool) {
        this.isChecked = bool;
    }

    public /* synthetic */ C83023b(boolean z14, boolean z15, String str, AbstractC77828a abstractC77828a, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? null : abstractC77828a, (i14 & 16) != 0 ? null : bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C83023b(boolean z14, boolean z15, @NotNull String requiredErrorMessage, AbstractC77828a abstractC77828a, Boolean bool) {
        super(z14, z15, requiredErrorMessage, abstractC77828a, null);
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        this.isChecked = bool;
    }
}
