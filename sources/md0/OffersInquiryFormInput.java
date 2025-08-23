package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OffersInquiryFormInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lmd0/ug2;", "", "Lma/w0;", "", "petsIncluded", "Lmd0/lw2;", "primaryPropertyCriteriaInput", "<init>", "(Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ug2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class OffersInquiryFormInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> petsIncluded;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PrimaryPropertyCriteriaInput> primaryPropertyCriteriaInput;

    /* JADX WARN: Multi-variable type inference failed */
    public OffersInquiryFormInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<Boolean> m159147a() {
        return this.petsIncluded;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<PrimaryPropertyCriteriaInput> m159148b() {
        return this.primaryPropertyCriteriaInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffersInquiryFormInput)) {
            return false;
        }
        OffersInquiryFormInput offersInquiryFormInput = (OffersInquiryFormInput) other;
        return Intrinsics.m123810e(this.petsIncluded, offersInquiryFormInput.petsIncluded) && Intrinsics.m123810e(this.primaryPropertyCriteriaInput, offersInquiryFormInput.primaryPropertyCriteriaInput);
    }

    public int hashCode() {
        return (this.petsIncluded.hashCode() * 31) + this.primaryPropertyCriteriaInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "OffersInquiryFormInput(petsIncluded=" + this.petsIncluded + ", primaryPropertyCriteriaInput=" + this.primaryPropertyCriteriaInput + ")";
    }

    public OffersInquiryFormInput(@NotNull AbstractC46506w0<Boolean> petsIncluded, @NotNull AbstractC46506w0<PrimaryPropertyCriteriaInput> primaryPropertyCriteriaInput) {
        Intrinsics.checkNotNullParameter(petsIncluded, "petsIncluded");
        Intrinsics.checkNotNullParameter(primaryPropertyCriteriaInput, "primaryPropertyCriteriaInput");
        this.petsIncluded = petsIncluded;
        this.primaryPropertyCriteriaInput = primaryPropertyCriteriaInput;
    }

    public /* synthetic */ OffersInquiryFormInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
