package i33;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSValidation.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, m122960d2 = {"Li33/m;", "Li33/g0;", "", "errorMessage", "pattern", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.m, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGDSRegexInputValidation extends AbstractC33585g0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pattern;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSRegexInputValidation(@NotNull String errorMessage, @NotNull String pattern) {
        super(null);
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.errorMessage = errorMessage;
        this.pattern = pattern;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPattern() {
        return this.pattern;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSRegexInputValidation)) {
            return false;
        }
        EGDSRegexInputValidation eGDSRegexInputValidation = (EGDSRegexInputValidation) other;
        return Intrinsics.m123810e(this.errorMessage, eGDSRegexInputValidation.errorMessage) && Intrinsics.m123810e(this.pattern, eGDSRegexInputValidation.pattern);
    }

    public int hashCode() {
        return (this.errorMessage.hashCode() * 31) + this.pattern.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSRegexInputValidation(errorMessage=" + this.errorMessage + ", pattern=" + this.pattern + ")";
    }
}
