package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.fv4;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileDependsOnFieldIdentificationCriteriaFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 ¨\u0006!"}, m122960d2 = {"Ltm/u6;", "Lma/m0;", "", "dependsOnFieldIdentifier", "", "dependsOnFieldValues", "fieldIdentifier", "Lmd0/fv4;", "operator", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lmd0/fv4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/fv4;", "()Lmd0/fv4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.u6, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileDependsOnFieldIdentificationCriteriaFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dependsOnFieldIdentifier;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> dependsOnFieldValues;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fieldIdentifier;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final fv4 operator;

    public UniversalProfileDependsOnFieldIdentificationCriteriaFragment(@NotNull String dependsOnFieldIdentifier, @NotNull List<String> dependsOnFieldValues, @NotNull String fieldIdentifier, @NotNull fv4 operator) {
        Intrinsics.checkNotNullParameter(dependsOnFieldIdentifier, "dependsOnFieldIdentifier");
        Intrinsics.checkNotNullParameter(dependsOnFieldValues, "dependsOnFieldValues");
        Intrinsics.checkNotNullParameter(fieldIdentifier, "fieldIdentifier");
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.dependsOnFieldIdentifier = dependsOnFieldIdentifier;
        this.dependsOnFieldValues = dependsOnFieldValues;
        this.fieldIdentifier = fieldIdentifier;
        this.operator = operator;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDependsOnFieldIdentifier() {
        return this.dependsOnFieldIdentifier;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m231951b() {
        return this.dependsOnFieldValues;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFieldIdentifier() {
        return this.fieldIdentifier;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final fv4 getOperator() {
        return this.operator;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileDependsOnFieldIdentificationCriteriaFragment)) {
            return false;
        }
        UniversalProfileDependsOnFieldIdentificationCriteriaFragment universalProfileDependsOnFieldIdentificationCriteriaFragment = (UniversalProfileDependsOnFieldIdentificationCriteriaFragment) other;
        return Intrinsics.m123810e(this.dependsOnFieldIdentifier, universalProfileDependsOnFieldIdentificationCriteriaFragment.dependsOnFieldIdentifier) && Intrinsics.m123810e(this.dependsOnFieldValues, universalProfileDependsOnFieldIdentificationCriteriaFragment.dependsOnFieldValues) && Intrinsics.m123810e(this.fieldIdentifier, universalProfileDependsOnFieldIdentificationCriteriaFragment.fieldIdentifier) && this.operator == universalProfileDependsOnFieldIdentificationCriteriaFragment.operator;
    }

    public int hashCode() {
        return (((((this.dependsOnFieldIdentifier.hashCode() * 31) + this.dependsOnFieldValues.hashCode()) * 31) + this.fieldIdentifier.hashCode()) * 31) + this.operator.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileDependsOnFieldIdentificationCriteriaFragment(dependsOnFieldIdentifier=" + this.dependsOnFieldIdentifier + ", dependsOnFieldValues=" + this.dependsOnFieldValues + ", fieldIdentifier=" + this.fieldIdentifier + ", operator=" + this.operator + ")";
    }
}
