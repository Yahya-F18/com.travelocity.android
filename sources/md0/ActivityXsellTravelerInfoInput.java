package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityXsellTravelerInfoInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd0/m5;", "", "", "adults", "", "childAges", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/util/List;", "()Ljava/util/List;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.m5, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ActivityXsellTravelerInfoInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int adults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> childAges;

    public ActivityXsellTravelerInfoInput(int i14, @NotNull List<Integer> childAges) {
        Intrinsics.checkNotNullParameter(childAges, "childAges");
        this.adults = i14;
        this.childAges = childAges;
    }

    /* renamed from: a, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    /* renamed from: b */
    public final List<Integer> m153680b() {
        return this.childAges;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityXsellTravelerInfoInput)) {
            return false;
        }
        ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput = (ActivityXsellTravelerInfoInput) other;
        return this.adults == activityXsellTravelerInfoInput.adults && Intrinsics.m123810e(this.childAges, activityXsellTravelerInfoInput.childAges);
    }

    public int hashCode() {
        return (Integer.hashCode(this.adults) * 31) + this.childAges.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityXsellTravelerInfoInput(adults=" + this.adults + ", childAges=" + this.childAges + ")";
    }
}
