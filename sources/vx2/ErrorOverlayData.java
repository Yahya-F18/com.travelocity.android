package vx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lvx2/v;", "", "", "errorTitle", "errorDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.v, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ErrorOverlayData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorDescription;

    public ErrorOverlayData(@NotNull String errorTitle, @NotNull String errorDescription) {
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorDescription, "errorDescription");
        this.errorTitle = errorTitle;
        this.errorDescription = errorDescription;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorOverlayData)) {
            return false;
        }
        ErrorOverlayData errorOverlayData = (ErrorOverlayData) other;
        return Intrinsics.m123810e(this.errorTitle, errorOverlayData.errorTitle) && Intrinsics.m123810e(this.errorDescription, errorOverlayData.errorDescription);
    }

    public int hashCode() {
        return (this.errorTitle.hashCode() * 31) + this.errorDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorOverlayData(errorTitle=" + this.errorTitle + ", errorDescription=" + this.errorDescription + ")";
    }
}
