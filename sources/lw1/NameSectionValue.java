package lw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SectionValue.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, m122960d2 = {"Llw1/d0;", "Llw1/f0;", "", "firstName", "lastName", "middleName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lw1.d0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NameSectionValue extends AbstractC45496f0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String firstName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lastName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String middleName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NameSectionValue(@NotNull String firstName, @NotNull String lastName, String str) {
        super(null);
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* renamed from: c, reason: from getter */
    public final String getMiddleName() {
        return this.middleName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NameSectionValue)) {
            return false;
        }
        NameSectionValue nameSectionValue = (NameSectionValue) other;
        return Intrinsics.m123810e(this.firstName, nameSectionValue.firstName) && Intrinsics.m123810e(this.lastName, nameSectionValue.lastName) && Intrinsics.m123810e(this.middleName, nameSectionValue.middleName);
    }

    public int hashCode() {
        int iHashCode = ((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31;
        String str = this.middleName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "NameSectionValue(firstName=" + this.firstName + ", lastName=" + this.lastName + ", middleName=" + this.middleName + ")";
    }
}
