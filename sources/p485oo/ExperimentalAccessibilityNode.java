package p485oo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExperimentalAccessibilityNode.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Loo/c;", "Lma/m0;", "", "description", "", "importantForAccessibility", "role", "mergeDescendants", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.c, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ExperimentalAccessibilityNode implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean importantForAccessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String role;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Boolean mergeDescendants;

    public ExperimentalAccessibilityNode(String str, Boolean bool, String str2, Boolean bool2) {
        this.description = str;
        this.importantForAccessibility = bool;
        this.role = str2;
        this.mergeDescendants = bool2;
    }

    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getImportantForAccessibility() {
        return this.importantForAccessibility;
    }

    /* renamed from: c, reason: from getter */
    public final Boolean getMergeDescendants() {
        return this.mergeDescendants;
    }

    /* renamed from: d, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalAccessibilityNode)) {
            return false;
        }
        ExperimentalAccessibilityNode experimentalAccessibilityNode = (ExperimentalAccessibilityNode) other;
        return Intrinsics.m123810e(this.description, experimentalAccessibilityNode.description) && Intrinsics.m123810e(this.importantForAccessibility, experimentalAccessibilityNode.importantForAccessibility) && Intrinsics.m123810e(this.role, experimentalAccessibilityNode.role) && Intrinsics.m123810e(this.mergeDescendants, experimentalAccessibilityNode.mergeDescendants);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.importantForAccessibility;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.role;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.mergeDescendants;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperimentalAccessibilityNode(description=" + this.description + ", importantForAccessibility=" + this.importantForAccessibility + ", role=" + this.role + ", mergeDescendants=" + this.mergeDescendants + ")";
    }
}
