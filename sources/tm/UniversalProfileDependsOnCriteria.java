package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileDependsOnCriteria.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Ltm/s6;", "Lma/m0;", "", "dependantFieldId", "field", "regex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.s6, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileDependsOnCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dependantFieldId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String field;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String regex;

    public UniversalProfileDependsOnCriteria(@NotNull String dependantFieldId, @NotNull String field, @NotNull String regex) {
        Intrinsics.checkNotNullParameter(dependantFieldId, "dependantFieldId");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(regex, "regex");
        this.dependantFieldId = dependantFieldId;
        this.field = field;
        this.regex = regex;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDependantFieldId() {
        return this.dependantFieldId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getField() {
        return this.field;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileDependsOnCriteria)) {
            return false;
        }
        UniversalProfileDependsOnCriteria universalProfileDependsOnCriteria = (UniversalProfileDependsOnCriteria) other;
        return Intrinsics.m123810e(this.dependantFieldId, universalProfileDependsOnCriteria.dependantFieldId) && Intrinsics.m123810e(this.field, universalProfileDependsOnCriteria.field) && Intrinsics.m123810e(this.regex, universalProfileDependsOnCriteria.regex);
    }

    public int hashCode() {
        return (((this.dependantFieldId.hashCode() * 31) + this.field.hashCode()) * 31) + this.regex.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileDependsOnCriteria(dependantFieldId=" + this.dependantFieldId + ", field=" + this.field + ", regex=" + this.regex + ")";
    }
}
