package fm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qc3.EnumC62199a;

/* compiled from: ProductCarouselConfigState.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJN\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0011R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b\"\u0010\u001f¨\u0006$"}, m122960d2 = {"Lfm2/d;", "", "Lqc3/a;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "", "scrollPosition", "", "isZoomEnabled", "", "firstProductImage", "isMESOAd", "showFallbackImageOnError", "<init>", "(Lqc3/a;IZLjava/lang/String;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqc3/a;IZLjava/lang/String;ZZ)Lfm2/d;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lqc3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqc3/a;", "b", "I", "getScrollPosition", "Z", "g", "()Z", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fm2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductCarouselConfigState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC62199a aspectRatio;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int scrollPosition;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isZoomEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String firstProductImage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isMESOAd;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean showFallbackImageOnError;

    public ProductCarouselConfigState() {
        this(null, 0, false, null, false, false, 63, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ProductCarouselConfigState m81931b(ProductCarouselConfigState productCarouselConfigState, EnumC62199a enumC62199a, int i14, boolean z14, String str, boolean z15, boolean z16, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            enumC62199a = productCarouselConfigState.aspectRatio;
        }
        if ((i15 & 2) != 0) {
            i14 = productCarouselConfigState.scrollPosition;
        }
        if ((i15 & 4) != 0) {
            z14 = productCarouselConfigState.isZoomEnabled;
        }
        if ((i15 & 8) != 0) {
            str = productCarouselConfigState.firstProductImage;
        }
        if ((i15 & 16) != 0) {
            z15 = productCarouselConfigState.isMESOAd;
        }
        if ((i15 & 32) != 0) {
            z16 = productCarouselConfigState.showFallbackImageOnError;
        }
        boolean z17 = z15;
        boolean z18 = z16;
        return productCarouselConfigState.m81932a(enumC62199a, i14, z14, str, z17, z18);
    }

    @NotNull
    /* renamed from: a */
    public final ProductCarouselConfigState m81932a(@NotNull EnumC62199a aspectRatio, int scrollPosition, boolean isZoomEnabled, String firstProductImage, boolean isMESOAd, boolean showFallbackImageOnError) {
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        return new ProductCarouselConfigState(aspectRatio, scrollPosition, isZoomEnabled, firstProductImage, isMESOAd, showFallbackImageOnError);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC62199a getAspectRatio() {
        return this.aspectRatio;
    }

    /* renamed from: d, reason: from getter */
    public final String getFirstProductImage() {
        return this.firstProductImage;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowFallbackImageOnError() {
        return this.showFallbackImageOnError;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductCarouselConfigState)) {
            return false;
        }
        ProductCarouselConfigState productCarouselConfigState = (ProductCarouselConfigState) other;
        return this.aspectRatio == productCarouselConfigState.aspectRatio && this.scrollPosition == productCarouselConfigState.scrollPosition && this.isZoomEnabled == productCarouselConfigState.isZoomEnabled && Intrinsics.m123810e(this.firstProductImage, productCarouselConfigState.firstProductImage) && this.isMESOAd == productCarouselConfigState.isMESOAd && this.showFallbackImageOnError == productCarouselConfigState.showFallbackImageOnError;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsMESOAd() {
        return this.isMESOAd;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsZoomEnabled() {
        return this.isZoomEnabled;
    }

    public int hashCode() {
        int iHashCode = ((((this.aspectRatio.hashCode() * 31) + Integer.hashCode(this.scrollPosition)) * 31) + Boolean.hashCode(this.isZoomEnabled)) * 31;
        String str = this.firstProductImage;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isMESOAd)) * 31) + Boolean.hashCode(this.showFallbackImageOnError);
    }

    @NotNull
    public String toString() {
        return "ProductCarouselConfigState(aspectRatio=" + this.aspectRatio + ", scrollPosition=" + this.scrollPosition + ", isZoomEnabled=" + this.isZoomEnabled + ", firstProductImage=" + this.firstProductImage + ", isMESOAd=" + this.isMESOAd + ", showFallbackImageOnError=" + this.showFallbackImageOnError + ")";
    }

    public ProductCarouselConfigState(@NotNull EnumC62199a aspectRatio, int i14, boolean z14, String str, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        this.aspectRatio = aspectRatio;
        this.scrollPosition = i14;
        this.isZoomEnabled = z14;
        this.firstProductImage = str;
        this.isMESOAd = z15;
        this.showFallbackImageOnError = z16;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ProductCarouselConfigState(qc3.EnumC62199a r2, int r3, boolean r4, java.lang.String r5, boolean r6, boolean r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L6
            qc3.a r2 = qc3.EnumC62199a.f247572i
        L6:
            r9 = r8 & 2
            r0 = 0
            if (r9 == 0) goto Lc
            r3 = r0
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L11
            r4 = 1
        L11:
            r9 = r8 & 8
            if (r9 == 0) goto L16
            r5 = 0
        L16:
            r9 = r8 & 16
            if (r9 == 0) goto L1b
            r6 = r0
        L1b:
            r8 = r8 & 32
            if (r8 == 0) goto L27
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2e
        L27:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2e:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fm2.ProductCarouselConfigState.<init>(qc3.a, int, boolean, java.lang.String, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
