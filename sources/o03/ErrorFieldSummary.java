package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorFieldSummary.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0013\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lo03/r0;", "Lma/m0;", "", "blockId", "elementId", "errorText", "heading", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.r0, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ErrorFieldSummary implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String blockId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String elementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String heading;

    public ErrorFieldSummary(@NotNull String blockId, @NotNull String elementId, @NotNull String errorText, String str) {
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        this.blockId = blockId;
        this.elementId = elementId;
        this.errorText = errorText;
        this.heading = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBlockId() {
        return this.blockId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getElementId() {
        return this.elementId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getErrorText() {
        return this.errorText;
    }

    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorFieldSummary)) {
            return false;
        }
        ErrorFieldSummary errorFieldSummary = (ErrorFieldSummary) other;
        return Intrinsics.m123810e(this.blockId, errorFieldSummary.blockId) && Intrinsics.m123810e(this.elementId, errorFieldSummary.elementId) && Intrinsics.m123810e(this.errorText, errorFieldSummary.errorText) && Intrinsics.m123810e(this.heading, errorFieldSummary.heading);
    }

    public int hashCode() {
        int iHashCode = ((((this.blockId.hashCode() * 31) + this.elementId.hashCode()) * 31) + this.errorText.hashCode()) * 31;
        String str = this.heading;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ErrorFieldSummary(blockId=" + this.blockId + ", elementId=" + this.elementId + ", errorText=" + this.errorText + ", heading=" + this.heading + ")";
    }
}
