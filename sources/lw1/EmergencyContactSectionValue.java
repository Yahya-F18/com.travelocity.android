package lw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SectionValue.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Llw1/o;", "Llw1/f0;", "", "contactName", "Llw1/e0;", ULScreensKt.PHONE, "<init>", "(Ljava/lang/String;Llw1/e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llw1/e0;", "()Llw1/e0;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lw1.o, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class EmergencyContactSectionValue extends AbstractC45496f0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contactName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PhoneNumberSectionValue phone;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmergencyContactSectionValue(@NotNull String contactName, @NotNull PhoneNumberSectionValue phone) {
        super(null);
        Intrinsics.checkNotNullParameter(contactName, "contactName");
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.contactName = contactName;
        this.phone = phone;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PhoneNumberSectionValue getPhone() {
        return this.phone;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmergencyContactSectionValue)) {
            return false;
        }
        EmergencyContactSectionValue emergencyContactSectionValue = (EmergencyContactSectionValue) other;
        return Intrinsics.m123810e(this.contactName, emergencyContactSectionValue.contactName) && Intrinsics.m123810e(this.phone, emergencyContactSectionValue.phone);
    }

    public int hashCode() {
        return (this.contactName.hashCode() * 31) + this.phone.hashCode();
    }

    @NotNull
    public String toString() {
        return "EmergencyContactSectionValue(contactName=" + this.contactName + ", phone=" + this.phone + ")";
    }
}
