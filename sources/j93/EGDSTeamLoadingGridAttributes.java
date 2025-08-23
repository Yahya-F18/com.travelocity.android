package j93;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamFlexGridAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\t¨\u0006\u0014"}, m122960d2 = {"Lj93/b;", "", "", "loadingItemCount", "", "loadingContentDescription", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", "air-app-excellence_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: j93.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTeamLoadingGridAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int loadingItemCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String loadingContentDescription;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTeamLoadingGridAttributes() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final String getLoadingContentDescription() {
        return this.loadingContentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final int getLoadingItemCount() {
        return this.loadingItemCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamLoadingGridAttributes)) {
            return false;
        }
        EGDSTeamLoadingGridAttributes eGDSTeamLoadingGridAttributes = (EGDSTeamLoadingGridAttributes) other;
        return this.loadingItemCount == eGDSTeamLoadingGridAttributes.loadingItemCount && Intrinsics.m123810e(this.loadingContentDescription, eGDSTeamLoadingGridAttributes.loadingContentDescription);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.loadingItemCount) * 31;
        String str = this.loadingContentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSTeamLoadingGridAttributes(loadingItemCount=" + this.loadingItemCount + ", loadingContentDescription=" + this.loadingContentDescription + ")";
    }

    public EGDSTeamLoadingGridAttributes(int i14, String str) {
        this.loadingItemCount = i14;
        this.loadingContentDescription = str;
    }

    public /* synthetic */ EGDSTeamLoadingGridAttributes(int i14, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 7 : i14, (i15 & 2) != 0 ? null : str);
    }
}
