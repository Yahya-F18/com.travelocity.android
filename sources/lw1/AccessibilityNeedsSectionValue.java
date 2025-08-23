package lw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SectionValue.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Llw1/d;", "Llw1/f0;", "", "accessibilityNeeds", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lw1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AccessibilityNeedsSectionValue extends AbstractC45496f0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityNeeds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityNeedsSectionValue(@NotNull String accessibilityNeeds) {
        super(null);
        Intrinsics.checkNotNullParameter(accessibilityNeeds, "accessibilityNeeds");
        this.accessibilityNeeds = accessibilityNeeds;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityNeeds() {
        return this.accessibilityNeeds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccessibilityNeedsSectionValue) && Intrinsics.m123810e(this.accessibilityNeeds, ((AccessibilityNeedsSectionValue) other).accessibilityNeeds);
    }

    public int hashCode() {
        return this.accessibilityNeeds.hashCode();
    }

    @NotNull
    public String toString() {
        return "AccessibilityNeedsSectionValue(accessibilityNeeds=" + this.accessibilityNeeds + ")";
    }
}
