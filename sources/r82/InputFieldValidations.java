package r82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginValidations.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lr82/c;", "Lr82/d;", "", "errorMessage", "pattern", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getErrorMessage", "b", "getPattern", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r82.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class InputFieldValidations implements InterfaceC63875d {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pattern;

    public InputFieldValidations(@NotNull String errorMessage, @NotNull String pattern) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.errorMessage = errorMessage;
        this.pattern = pattern;
    }

    @Override // r82.InterfaceC63875d
    @NotNull
    /* renamed from: a */
    public String mo198686a(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return !new Regex(this.pattern).m130253h(value) ? getErrorMessage() : "";
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputFieldValidations)) {
            return false;
        }
        InputFieldValidations inputFieldValidations = (InputFieldValidations) other;
        return Intrinsics.m123810e(this.errorMessage, inputFieldValidations.errorMessage) && Intrinsics.m123810e(this.pattern, inputFieldValidations.pattern);
    }

    @Override // r82.InterfaceC63875d
    @NotNull
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        return (this.errorMessage.hashCode() * 31) + this.pattern.hashCode();
    }

    @NotNull
    public String toString() {
        return "InputFieldValidations(errorMessage=" + this.errorMessage + ", pattern=" + this.pattern + ")";
    }
}
