package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Metadata.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ly12/a;", "", "", "description", "role", "", "importantForAccessibility", "mergeDescendants", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AccessibilityNode {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String role;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Boolean importantForAccessibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean mergeDescendants;

    public AccessibilityNode(String str, String str2, Boolean bool, Boolean bool2) {
        this.description = str;
        this.role = str2;
        this.importantForAccessibility = bool;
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
        if (!(other instanceof AccessibilityNode)) {
            return false;
        }
        AccessibilityNode accessibilityNode = (AccessibilityNode) other;
        return Intrinsics.m123810e(this.description, accessibilityNode.description) && Intrinsics.m123810e(this.role, accessibilityNode.role) && Intrinsics.m123810e(this.importantForAccessibility, accessibilityNode.importantForAccessibility) && Intrinsics.m123810e(this.mergeDescendants, accessibilityNode.mergeDescendants);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.role;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.importantForAccessibility;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.mergeDescendants;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccessibilityNode(description=" + this.description + ", role=" + this.role + ", importantForAccessibility=" + this.importantForAccessibility + ", mergeDescendants=" + this.mergeDescendants + ")";
    }
}
