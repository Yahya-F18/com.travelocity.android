package au1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import lt1.C45278k;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormValidation.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lau1/g;", "Lau1/a;", "", "errorMessage", "<init>", "(Ljava/lang/String;)V", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getErrorMessage", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: au1.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RequiredInputValidation implements InterfaceC5413a {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    public RequiredInputValidation(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
    }

    @Override // au1.InterfaceC5413a
    @NotNull
    /* renamed from: a */
    public String mo25133a(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return StringsKt.m130339n0(value) ? getErrorMessage() : C45278k.m142997a(StringCompanionObject.f160334a);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RequiredInputValidation) && Intrinsics.m123810e(this.errorMessage, ((RequiredInputValidation) other).errorMessage);
    }

    @Override // au1.InterfaceC5413a
    @NotNull
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        return this.errorMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "RequiredInputValidation(errorMessage=" + this.errorMessage + ")";
    }
}
