package md0;

import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationPrefillQueryInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/r70;", "", "Lma/w0;", "", CreditCardApplicationActivity.LANDING_URL, "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "<init>", "(Lma/w0;Lmd0/la0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/la0;", "()Lmd0/la0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.r70, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CreditCardApplicationPrefillQueryInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> landingUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final la0 sourcePage;

    public CreditCardApplicationPrefillQueryInput(@NotNull AbstractC46506w0<String> landingUrl, @NotNull la0 sourcePage) {
        Intrinsics.checkNotNullParameter(landingUrl, "landingUrl");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        this.landingUrl = landingUrl;
        this.sourcePage = sourcePage;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m156619a() {
        return this.landingUrl;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final la0 getSourcePage() {
        return this.sourcePage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationPrefillQueryInput)) {
            return false;
        }
        CreditCardApplicationPrefillQueryInput creditCardApplicationPrefillQueryInput = (CreditCardApplicationPrefillQueryInput) other;
        return Intrinsics.m123810e(this.landingUrl, creditCardApplicationPrefillQueryInput.landingUrl) && this.sourcePage == creditCardApplicationPrefillQueryInput.sourcePage;
    }

    public int hashCode() {
        return (this.landingUrl.hashCode() * 31) + this.sourcePage.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationPrefillQueryInput(landingUrl=" + this.landingUrl + ", sourcePage=" + this.sourcePage + ")";
    }
}
