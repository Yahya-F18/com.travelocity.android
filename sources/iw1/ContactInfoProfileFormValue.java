package iw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lw1.AddressSectionValue;
import lw1.EmergencyContactSectionValue;
import lw1.PhoneNumberSectionValue;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileFormValue.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Liw1/b;", "Liw1/i;", "Llw1/e0;", "mobileNumber", "Llw1/o;", "emergencyContact", "Llw1/f;", PlaceTypes.ADDRESS, "<init>", "(Llw1/e0;Llw1/o;Llw1/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llw1/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llw1/e0;", "b", "Llw1/o;", "()Llw1/o;", "Llw1/f;", "()Llw1/f;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iw1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ContactInfoProfileFormValue implements InterfaceC35685i {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PhoneNumberSectionValue mobileNumber;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EmergencyContactSectionValue emergencyContact;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AddressSectionValue address;

    public ContactInfoProfileFormValue(@NotNull PhoneNumberSectionValue mobileNumber, @NotNull EmergencyContactSectionValue emergencyContact, @NotNull AddressSectionValue address) {
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        Intrinsics.checkNotNullParameter(emergencyContact, "emergencyContact");
        Intrinsics.checkNotNullParameter(address, "address");
        this.mobileNumber = mobileNumber;
        this.emergencyContact = emergencyContact;
        this.address = address;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AddressSectionValue getAddress() {
        return this.address;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EmergencyContactSectionValue getEmergencyContact() {
        return this.emergencyContact;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PhoneNumberSectionValue getMobileNumber() {
        return this.mobileNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactInfoProfileFormValue)) {
            return false;
        }
        ContactInfoProfileFormValue contactInfoProfileFormValue = (ContactInfoProfileFormValue) other;
        return Intrinsics.m123810e(this.mobileNumber, contactInfoProfileFormValue.mobileNumber) && Intrinsics.m123810e(this.emergencyContact, contactInfoProfileFormValue.emergencyContact) && Intrinsics.m123810e(this.address, contactInfoProfileFormValue.address);
    }

    public int hashCode() {
        return (((this.mobileNumber.hashCode() * 31) + this.emergencyContact.hashCode()) * 31) + this.address.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContactInfoProfileFormValue(mobileNumber=" + this.mobileNumber + ", emergencyContact=" + this.emergencyContact + ", address=" + this.address + ")";
    }
}
