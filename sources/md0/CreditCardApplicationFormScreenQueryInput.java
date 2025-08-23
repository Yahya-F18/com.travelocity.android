package md0;

import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationFormScreenQueryInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lmd0/i70;", "", "", "acquisitionId", "Lma/w0;", "", "Lmd0/df1;", "applicationFormPrefillInfo", "Lmd0/pa0;", "cardType", "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "<init>", "(Ljava/lang/String;Lma/w0;Lmd0/pa0;Lmd0/la0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/pa0;", "()Lmd0/pa0;", "d", "Lmd0/la0;", "()Lmd0/la0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.i70, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CreditCardApplicationFormScreenQueryInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String acquisitionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GraphQLPairInput>> applicationFormPrefillInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final pa0 cardType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final la0 sourcePage;

    /* JADX WARN: Multi-variable type inference failed */
    public CreditCardApplicationFormScreenQueryInput(@NotNull String acquisitionId, @NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> applicationFormPrefillInfo, @NotNull pa0 cardType, @NotNull la0 sourcePage) {
        Intrinsics.checkNotNullParameter(acquisitionId, "acquisitionId");
        Intrinsics.checkNotNullParameter(applicationFormPrefillInfo, "applicationFormPrefillInfo");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        this.acquisitionId = acquisitionId;
        this.applicationFormPrefillInfo = applicationFormPrefillInfo;
        this.cardType = cardType;
        this.sourcePage = sourcePage;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAcquisitionId() {
        return this.acquisitionId;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<GraphQLPairInput>> m151473b() {
        return this.applicationFormPrefillInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final pa0 getCardType() {
        return this.cardType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final la0 getSourcePage() {
        return this.sourcePage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationFormScreenQueryInput)) {
            return false;
        }
        CreditCardApplicationFormScreenQueryInput creditCardApplicationFormScreenQueryInput = (CreditCardApplicationFormScreenQueryInput) other;
        return Intrinsics.m123810e(this.acquisitionId, creditCardApplicationFormScreenQueryInput.acquisitionId) && Intrinsics.m123810e(this.applicationFormPrefillInfo, creditCardApplicationFormScreenQueryInput.applicationFormPrefillInfo) && this.cardType == creditCardApplicationFormScreenQueryInput.cardType && this.sourcePage == creditCardApplicationFormScreenQueryInput.sourcePage;
    }

    public int hashCode() {
        return (((((this.acquisitionId.hashCode() * 31) + this.applicationFormPrefillInfo.hashCode()) * 31) + this.cardType.hashCode()) * 31) + this.sourcePage.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationFormScreenQueryInput(acquisitionId=" + this.acquisitionId + ", applicationFormPrefillInfo=" + this.applicationFormPrefillInfo + ", cardType=" + this.cardType + ", sourcePage=" + this.sourcePage + ")";
    }
}
