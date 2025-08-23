package com.expedia.hotels.infosite.performance;

import com.expedia.bookings.androidcommon.performance.ComponentRequest;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PdpComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/hotels/infosite/performance/PdpComponentRequest;", "Lcom/expedia/bookings/androidcommon/performance/ComponentRequest;", "", "requestName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PRODUCT_PAGE_LAYOUT", "PRODUCT_GALLERY", "PROPERTY_PRICE_BAR", "PRODUCT_HEADLINE", "HIGHLIGHT_BENEFITS", "PRODUCT_RATING", "PRODUCT_HIGHLIGHTS", "PRODUCT_AMENITIES", "PRODUCT_LOCATION_REDESIGN", "GUEST_CHOICE_V2", ReqResponseLog.KEY_REQUEST, "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PdpComponentRequest implements ComponentRequest {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PdpComponentRequest[] $VALUES;

    @NotNull
    private final String requestName;
    public static final PdpComponentRequest PRODUCT_PAGE_LAYOUT = new PdpComponentRequest("PRODUCT_PAGE_LAYOUT", 0, "TemplatePageLayout");
    public static final PdpComponentRequest PRODUCT_GALLERY = new PdpComponentRequest("PRODUCT_GALLERY", 1, "ProductGallery");
    public static final PdpComponentRequest PROPERTY_PRICE_BAR = new PdpComponentRequest("PROPERTY_PRICE_BAR", 2, "BottomBar");
    public static final PdpComponentRequest PRODUCT_HEADLINE = new PdpComponentRequest("PRODUCT_HEADLINE", 3, ProductDetailsIdentifiers.TEST_TAG_HEADLINE);
    public static final PdpComponentRequest HIGHLIGHT_BENEFITS = new PdpComponentRequest("HIGHLIGHT_BENEFITS", 4, "PropertySummaryHighlightedBenefits");
    public static final PdpComponentRequest PRODUCT_RATING = new PdpComponentRequest("PRODUCT_RATING", 5, "ProductRatingSummaryQuery");
    public static final PdpComponentRequest PRODUCT_HIGHLIGHTS = new PdpComponentRequest("PRODUCT_HIGHLIGHTS", 6, "ProductHighlightsQuery");
    public static final PdpComponentRequest PRODUCT_AMENITIES = new PdpComponentRequest("PRODUCT_AMENITIES", 7, ProductDetailsIdentifiers.TEST_TAG_AMENITIES);
    public static final PdpComponentRequest PRODUCT_LOCATION_REDESIGN = new PdpComponentRequest("PRODUCT_LOCATION_REDESIGN", 8, ProductDetailsIdentifiers.TEST_TAG_LOCATION);
    public static final PdpComponentRequest GUEST_CHOICE_V2 = new PdpComponentRequest("GUEST_CHOICE_V2", 9, "RandomAccessOne");

    private static final /* synthetic */ PdpComponentRequest[] $values() {
        return new PdpComponentRequest[]{PRODUCT_PAGE_LAYOUT, PRODUCT_GALLERY, PROPERTY_PRICE_BAR, PRODUCT_HEADLINE, HIGHLIGHT_BENEFITS, PRODUCT_RATING, PRODUCT_HIGHLIGHTS, PRODUCT_AMENITIES, PRODUCT_LOCATION_REDESIGN, GUEST_CHOICE_V2};
    }

    static {
        PdpComponentRequest[] pdpComponentRequestArr$values = $values();
        $VALUES = pdpComponentRequestArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pdpComponentRequestArr$values);
    }

    private PdpComponentRequest(String str, int i14, String str2) {
        this.requestName = str2;
    }

    @NotNull
    public static EnumEntries<PdpComponentRequest> getEntries() {
        return $ENTRIES;
    }

    public static PdpComponentRequest valueOf(String str) {
        return (PdpComponentRequest) Enum.valueOf(PdpComponentRequest.class, str);
    }

    public static PdpComponentRequest[] values() {
        return (PdpComponentRequest[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentRequest
    @NotNull
    /* renamed from: request, reason: from getter */
    public String getRequestName() {
        return this.requestName;
    }
}
