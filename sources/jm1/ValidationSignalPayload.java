package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0018\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, m122960d2 = {"Ljm1/e2;", "", "", "moduleName", "Ljm1/c2;", "validationPhase", "Ljm1/y1;", "sourceType", "", "errorCount", "bookingIdentifier", "<init>", "(Ljava/lang/String;Ljm1/c2;Ljm1/y1;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getModuleName", "b", "Ljm1/c2;", "getValidationPhase", "()Ljm1/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljm1/y1;", "getSourceType", "()Ljm1/y1;", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.e2, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ValidationSignalPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moduleName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC37215c2 validationPhase;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC37291y1 sourceType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer errorCount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bookingIdentifier;

    public ValidationSignalPayload(@NotNull String moduleName, @NotNull EnumC37215c2 validationPhase, @NotNull EnumC37291y1 sourceType, Integer num, @NotNull String bookingIdentifier) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(validationPhase, "validationPhase");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(bookingIdentifier, "bookingIdentifier");
        this.moduleName = moduleName;
        this.validationPhase = validationPhase;
        this.sourceType = sourceType;
        this.errorCount = num;
        this.bookingIdentifier = bookingIdentifier;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBookingIdentifier() {
        return this.bookingIdentifier;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getErrorCount() {
        return this.errorCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationSignalPayload)) {
            return false;
        }
        ValidationSignalPayload validationSignalPayload = (ValidationSignalPayload) other;
        return Intrinsics.m123810e(this.moduleName, validationSignalPayload.moduleName) && this.validationPhase == validationSignalPayload.validationPhase && this.sourceType == validationSignalPayload.sourceType && Intrinsics.m123810e(this.errorCount, validationSignalPayload.errorCount) && Intrinsics.m123810e(this.bookingIdentifier, validationSignalPayload.bookingIdentifier);
    }

    public int hashCode() {
        int iHashCode = ((((this.moduleName.hashCode() * 31) + this.validationPhase.hashCode()) * 31) + this.sourceType.hashCode()) * 31;
        Integer num = this.errorCount;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.bookingIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "ValidationSignalPayload(moduleName=" + this.moduleName + ", validationPhase=" + this.validationPhase + ", sourceType=" + this.sourceType + ", errorCount=" + this.errorCount + ", bookingIdentifier=" + this.bookingIdentifier + ")";
    }

    public /* synthetic */ ValidationSignalPayload(String str, EnumC37215c2 enumC37215c2, EnumC37291y1 enumC37291y1, Integer num, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, enumC37215c2, enumC37291y1, (i14 & 8) != 0 ? null : num, str2);
    }
}
