package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileContactInformationRequestInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/ou4;", "", "Lmd0/ns4;", PlaceTypes.ADDRESS, "Lmd0/kv4;", "emergencyContact", "Lmd0/jx4;", ULScreensKt.PHONE, "<init>", "(Lmd0/ns4;Lmd0/kv4;Lmd0/jx4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ns4;", "()Lmd0/ns4;", "b", "Lmd0/kv4;", "()Lmd0/kv4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/jx4;", "()Lmd0/jx4;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ou4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UniversalProfileContactInformationRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileAddressInput address;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileEmergencyContactInput emergencyContact;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfilePhoneInput phone;

    public UniversalProfileContactInformationRequestInput(@NotNull UniversalProfileAddressInput address, @NotNull UniversalProfileEmergencyContactInput emergencyContact, @NotNull UniversalProfilePhoneInput phone) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(emergencyContact, "emergencyContact");
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.address = address;
        this.emergencyContact = emergencyContact;
        this.phone = phone;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final UniversalProfileAddressInput getAddress() {
        return this.address;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileEmergencyContactInput getEmergencyContact() {
        return this.emergencyContact;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final UniversalProfilePhoneInput getPhone() {
        return this.phone;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileContactInformationRequestInput)) {
            return false;
        }
        UniversalProfileContactInformationRequestInput universalProfileContactInformationRequestInput = (UniversalProfileContactInformationRequestInput) other;
        return Intrinsics.m123810e(this.address, universalProfileContactInformationRequestInput.address) && Intrinsics.m123810e(this.emergencyContact, universalProfileContactInformationRequestInput.emergencyContact) && Intrinsics.m123810e(this.phone, universalProfileContactInformationRequestInput.phone);
    }

    public int hashCode() {
        return (((this.address.hashCode() * 31) + this.emergencyContact.hashCode()) * 31) + this.phone.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileContactInformationRequestInput(address=" + this.address + ", emergencyContact=" + this.emergencyContact + ", phone=" + this.phone + ")";
    }
}
