package v13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PageStateModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lv13/n;", "", "", "errorHeading", "errorMessage", "elementId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v13.n, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PartialErrorData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String errorHeading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String elementId;

    public PartialErrorData(String str, @NotNull String errorMessage, @NotNull String elementId) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        this.errorHeading = str;
        this.errorMessage = errorMessage;
        this.elementId = elementId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getElementId() {
        return this.elementId;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorHeading() {
        return this.errorHeading;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartialErrorData)) {
            return false;
        }
        PartialErrorData partialErrorData = (PartialErrorData) other;
        return Intrinsics.m123810e(this.errorHeading, partialErrorData.errorHeading) && Intrinsics.m123810e(this.errorMessage, partialErrorData.errorMessage) && Intrinsics.m123810e(this.elementId, partialErrorData.elementId);
    }

    public int hashCode() {
        String str = this.errorHeading;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.errorMessage.hashCode()) * 31) + this.elementId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PartialErrorData(errorHeading=" + this.errorHeading + ", errorMessage=" + this.errorMessage + ", elementId=" + this.elementId + ")";
    }
}
