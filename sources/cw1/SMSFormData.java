package cw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.Option;

/* compiled from: SMSFormData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcw1/p0;", "", "Lsb3/t;", "countryCode", "", "phoneNumber", "<init>", "(Lsb3/t;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsb3/t;", "()Lsb3/t;", "b", "Ljava/lang/String;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cw1.p0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SMSFormData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Option countryCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String phoneNumber;

    public SMSFormData(Option option, String str) {
        this.countryCode = option;
        this.phoneNumber = str;
    }

    /* renamed from: a, reason: from getter */
    public final Option getCountryCode() {
        return this.countryCode;
    }

    /* renamed from: b, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SMSFormData)) {
            return false;
        }
        SMSFormData sMSFormData = (SMSFormData) other;
        return Intrinsics.m123810e(this.countryCode, sMSFormData.countryCode) && Intrinsics.m123810e(this.phoneNumber, sMSFormData.phoneNumber);
    }

    public int hashCode() {
        Option option = this.countryCode;
        int iHashCode = (option == null ? 0 : option.hashCode()) * 31;
        String str = this.phoneNumber;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SMSFormData(countryCode=" + this.countryCode + ", phoneNumber=" + this.phoneNumber + ")";
    }
}
