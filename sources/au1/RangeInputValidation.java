package au1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import lt1.C45278k;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormValidation.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001c"}, m122960d2 = {"Lau1/e;", "Lau1/a;", "", "errorMessage", "", "min", "max", "<init>", "(Ljava/lang/String;II)V", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getErrorMessage", "b", "I", "getMin", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getMax", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: au1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RangeInputValidation implements InterfaceC5413a {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int min;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int max;

    public RangeInputValidation(@NotNull String errorMessage, int i14, int i15) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
        this.min = i14;
        this.max = i15;
    }

    @Override // au1.InterfaceC5413a
    @NotNull
    /* renamed from: a */
    public String mo25133a(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Integer intOrNull = StringsKt.toIntOrNull(value);
        if (intOrNull != null) {
            int iIntValue = intOrNull.intValue();
            int i14 = this.min;
            if (iIntValue <= this.max && i14 <= iIntValue) {
                return C45278k.m142997a(StringCompanionObject.f160334a);
            }
        }
        return getErrorMessage();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RangeInputValidation)) {
            return false;
        }
        RangeInputValidation rangeInputValidation = (RangeInputValidation) other;
        return Intrinsics.m123810e(this.errorMessage, rangeInputValidation.errorMessage) && this.min == rangeInputValidation.min && this.max == rangeInputValidation.max;
    }

    @Override // au1.InterfaceC5413a
    @NotNull
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        return (((this.errorMessage.hashCode() * 31) + Integer.hashCode(this.min)) * 31) + Integer.hashCode(this.max);
    }

    @NotNull
    public String toString() {
        return "RangeInputValidation(errorMessage=" + this.errorMessage + ", min=" + this.min + ", max=" + this.max + ")";
    }
}
