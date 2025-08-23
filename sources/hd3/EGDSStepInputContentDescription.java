package hd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSStepInputAttributes.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lhd3/b;", "", "", "incrementText", "decrementText", "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: hd3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSStepInputContentDescription {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String incrementText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String decrementText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    public EGDSStepInputContentDescription(@NotNull String incrementText, @NotNull String decrementText, String str) {
        Intrinsics.checkNotNullParameter(incrementText, "incrementText");
        Intrinsics.checkNotNullParameter(decrementText, "decrementText");
        this.incrementText = incrementText;
        this.decrementText = decrementText;
        this.contentDescription = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDecrementText() {
        return this.decrementText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getIncrementText() {
        return this.incrementText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSStepInputContentDescription)) {
            return false;
        }
        EGDSStepInputContentDescription eGDSStepInputContentDescription = (EGDSStepInputContentDescription) other;
        return Intrinsics.m123810e(this.incrementText, eGDSStepInputContentDescription.incrementText) && Intrinsics.m123810e(this.decrementText, eGDSStepInputContentDescription.decrementText) && Intrinsics.m123810e(this.contentDescription, eGDSStepInputContentDescription.contentDescription);
    }

    public int hashCode() {
        int iHashCode = ((this.incrementText.hashCode() * 31) + this.decrementText.hashCode()) * 31;
        String str = this.contentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSStepInputContentDescription(incrementText=" + this.incrementText + ", decrementText=" + this.decrementText + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ EGDSStepInputContentDescription(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3);
    }
}
