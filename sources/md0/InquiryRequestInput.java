package md0;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InquiryRequestInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0018R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lmd0/zo1;", "", "Lma/w0;", "", "inquirerPhoneCountryCode", "inquirerPhoneNumber", GrowthMobileProviderImpl.MESSAGE, "", "optInForMarketing", "petsIncluded", "Lmd0/lw2;", "primaryPropertyCriteriaInput", "<init>", "(Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lmd0/lw2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "e", PhoneLaunchActivity.TAG, "Lmd0/lw2;", "()Lmd0/lw2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.zo1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InquiryRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> inquirerPhoneCountryCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> inquirerPhoneNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> optInForMarketing;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> petsIncluded;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput;

    public InquiryRequestInput(@NotNull AbstractC46506w0<String> inquirerPhoneCountryCode, @NotNull AbstractC46506w0<String> inquirerPhoneNumber, @NotNull String message, @NotNull AbstractC46506w0<Boolean> optInForMarketing, @NotNull AbstractC46506w0<Boolean> petsIncluded, @NotNull PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput) {
        Intrinsics.checkNotNullParameter(inquirerPhoneCountryCode, "inquirerPhoneCountryCode");
        Intrinsics.checkNotNullParameter(inquirerPhoneNumber, "inquirerPhoneNumber");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(optInForMarketing, "optInForMarketing");
        Intrinsics.checkNotNullParameter(petsIncluded, "petsIncluded");
        Intrinsics.checkNotNullParameter(primaryPropertyCriteriaInput, "primaryPropertyCriteriaInput");
        this.inquirerPhoneCountryCode = inquirerPhoneCountryCode;
        this.inquirerPhoneNumber = inquirerPhoneNumber;
        this.message = message;
        this.optInForMarketing = optInForMarketing;
        this.petsIncluded = petsIncluded;
        this.primaryPropertyCriteriaInput = primaryPropertyCriteriaInput;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m163501a() {
        return this.inquirerPhoneCountryCode;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m163502b() {
        return this.inquirerPhoneNumber;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<Boolean> m163504d() {
        return this.optInForMarketing;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Boolean> m163505e() {
        return this.petsIncluded;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InquiryRequestInput)) {
            return false;
        }
        InquiryRequestInput inquiryRequestInput = (InquiryRequestInput) other;
        return Intrinsics.m123810e(this.inquirerPhoneCountryCode, inquiryRequestInput.inquirerPhoneCountryCode) && Intrinsics.m123810e(this.inquirerPhoneNumber, inquiryRequestInput.inquirerPhoneNumber) && Intrinsics.m123810e(this.message, inquiryRequestInput.message) && Intrinsics.m123810e(this.optInForMarketing, inquiryRequestInput.optInForMarketing) && Intrinsics.m123810e(this.petsIncluded, inquiryRequestInput.petsIncluded) && Intrinsics.m123810e(this.primaryPropertyCriteriaInput, inquiryRequestInput.primaryPropertyCriteriaInput);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final PrimaryPropertyCriteriaInput getPrimaryPropertyCriteriaInput() {
        return this.primaryPropertyCriteriaInput;
    }

    public int hashCode() {
        return (((((((((this.inquirerPhoneCountryCode.hashCode() * 31) + this.inquirerPhoneNumber.hashCode()) * 31) + this.message.hashCode()) * 31) + this.optInForMarketing.hashCode()) * 31) + this.petsIncluded.hashCode()) * 31) + this.primaryPropertyCriteriaInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "InquiryRequestInput(inquirerPhoneCountryCode=" + this.inquirerPhoneCountryCode + ", inquirerPhoneNumber=" + this.inquirerPhoneNumber + ", message=" + this.message + ", optInForMarketing=" + this.optInForMarketing + ", petsIncluded=" + this.petsIncluded + ", primaryPropertyCriteriaInput=" + this.primaryPropertyCriteriaInput + ")";
    }
}
