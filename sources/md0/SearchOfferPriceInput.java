package md0;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchOfferPriceInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lmd0/u83;", "", "Lma/w0;", "", "multiItemPriceToken", "offerTimestamp", "", "pointsApplied", "Lmd0/uc2;", AppsFlyerConstants.PRICE, "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.u83, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SearchOfferPriceInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> multiItemPriceToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> offerTimestamp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> pointsApplied;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<MoneyInput> price;

    public SearchOfferPriceInput() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m159030a() {
        return this.multiItemPriceToken;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m159031b() {
        return this.offerTimestamp;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m159032c() {
        return this.pointsApplied;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<MoneyInput> m159033d() {
        return this.price;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchOfferPriceInput)) {
            return false;
        }
        SearchOfferPriceInput searchOfferPriceInput = (SearchOfferPriceInput) other;
        return Intrinsics.m123810e(this.multiItemPriceToken, searchOfferPriceInput.multiItemPriceToken) && Intrinsics.m123810e(this.offerTimestamp, searchOfferPriceInput.offerTimestamp) && Intrinsics.m123810e(this.pointsApplied, searchOfferPriceInput.pointsApplied) && Intrinsics.m123810e(this.price, searchOfferPriceInput.price);
    }

    public int hashCode() {
        return (((((this.multiItemPriceToken.hashCode() * 31) + this.offerTimestamp.hashCode()) * 31) + this.pointsApplied.hashCode()) * 31) + this.price.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchOfferPriceInput(multiItemPriceToken=" + this.multiItemPriceToken + ", offerTimestamp=" + this.offerTimestamp + ", pointsApplied=" + this.pointsApplied + ", price=" + this.price + ")";
    }

    public SearchOfferPriceInput(@NotNull AbstractC46506w0<String> multiItemPriceToken, @NotNull AbstractC46506w0<String> offerTimestamp, @NotNull AbstractC46506w0<Boolean> pointsApplied, @NotNull AbstractC46506w0<MoneyInput> price) {
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        Intrinsics.checkNotNullParameter(offerTimestamp, "offerTimestamp");
        Intrinsics.checkNotNullParameter(pointsApplied, "pointsApplied");
        Intrinsics.checkNotNullParameter(price, "price");
        this.multiItemPriceToken = multiItemPriceToken;
        this.offerTimestamp = offerTimestamp;
        this.pointsApplied = pointsApplied;
        this.price = price;
    }

    public /* synthetic */ SearchOfferPriceInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
