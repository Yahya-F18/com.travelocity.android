package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MishopUIPlacardNotificationInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lmd0/ib2;", "", "Lma/w0;", "", "multiItemPriceToken", "Lmd0/jb2;", "placardType", "Lmd0/ns2;", "priceDetailsOptions", "", "Lmd0/ba3;", "shoppedProducts", "<init>", "(Lma/w0;Lmd0/jb2;Lma/w0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/jb2;", "()Lmd0/jb2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "()Ljava/util/List;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ib2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class MishopUIPlacardNotificationInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> multiItemPriceToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final jb2 placardType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PriceDetailsOptionsInput> priceDetailsOptions;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ShoppedProductInput> shoppedProducts;

    public MishopUIPlacardNotificationInput(@NotNull AbstractC46506w0<String> multiItemPriceToken, @NotNull jb2 placardType, @NotNull AbstractC46506w0<PriceDetailsOptionsInput> priceDetailsOptions, @NotNull List<ShoppedProductInput> shoppedProducts) {
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        Intrinsics.checkNotNullParameter(placardType, "placardType");
        Intrinsics.checkNotNullParameter(priceDetailsOptions, "priceDetailsOptions");
        Intrinsics.checkNotNullParameter(shoppedProducts, "shoppedProducts");
        this.multiItemPriceToken = multiItemPriceToken;
        this.placardType = placardType;
        this.priceDetailsOptions = priceDetailsOptions;
        this.shoppedProducts = shoppedProducts;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m151532a() {
        return this.multiItemPriceToken;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final jb2 getPlacardType() {
        return this.placardType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PriceDetailsOptionsInput> m151534c() {
        return this.priceDetailsOptions;
    }

    @NotNull
    /* renamed from: d */
    public final List<ShoppedProductInput> m151535d() {
        return this.shoppedProducts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MishopUIPlacardNotificationInput)) {
            return false;
        }
        MishopUIPlacardNotificationInput mishopUIPlacardNotificationInput = (MishopUIPlacardNotificationInput) other;
        return Intrinsics.m123810e(this.multiItemPriceToken, mishopUIPlacardNotificationInput.multiItemPriceToken) && this.placardType == mishopUIPlacardNotificationInput.placardType && Intrinsics.m123810e(this.priceDetailsOptions, mishopUIPlacardNotificationInput.priceDetailsOptions) && Intrinsics.m123810e(this.shoppedProducts, mishopUIPlacardNotificationInput.shoppedProducts);
    }

    public int hashCode() {
        return (((((this.multiItemPriceToken.hashCode() * 31) + this.placardType.hashCode()) * 31) + this.priceDetailsOptions.hashCode()) * 31) + this.shoppedProducts.hashCode();
    }

    @NotNull
    public String toString() {
        return "MishopUIPlacardNotificationInput(multiItemPriceToken=" + this.multiItemPriceToken + ", placardType=" + this.placardType + ", priceDetailsOptions=" + this.priceDetailsOptions + ", shoppedProducts=" + this.shoppedProducts + ")";
    }
}
