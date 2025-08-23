package com.expedia.hotels.infosite.performance;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PdpComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/hotels/infosite/performance/PdpComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PRODUCT_PAGE_LAYOUT", "PRODUCT_GALLERY", "PROPERTY_PRICE_BAR", "PRODUCT_HEADLINE", "HIGHLIGHT_BENEFITS", "PRODUCT_RATING", "PRODUCT_HIGHLIGHTS", "PRODUCT_AMENITIES", "GUEST_CHOICE_V2", "PRODUCT_LOCATION_REDESIGN", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PdpComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PdpComponentId[] $VALUES;

    @NotNull
    private final String id;
    public static final PdpComponentId PRODUCT_PAGE_LAYOUT = new PdpComponentId("PRODUCT_PAGE_LAYOUT", 0, "page_layout");
    public static final PdpComponentId PRODUCT_GALLERY = new PdpComponentId("PRODUCT_GALLERY", 1, ProductDetailsComponentIdKt.PRODUCT_DETAILS_CAROUSEL_TEMPLATE_ID);
    public static final PdpComponentId PROPERTY_PRICE_BAR = new PdpComponentId("PROPERTY_PRICE_BAR", 2, ProductDetailsComponentIdKt.PRODUCT_BOTTOM_BAR_TEMPLATE_ID);
    public static final PdpComponentId PRODUCT_HEADLINE = new PdpComponentId("PRODUCT_HEADLINE", 3, ProductDetailsComponentIdKt.PRODUCT_HEADLINE_TEMPLATE_ID);
    public static final PdpComponentId HIGHLIGHT_BENEFITS = new PdpComponentId("HIGHLIGHT_BENEFITS", 4, ProductDetailsComponentIdKt.HIGHLIGHTED_BENEFITS_TEMPLATE_ID);
    public static final PdpComponentId PRODUCT_RATING = new PdpComponentId("PRODUCT_RATING", 5, ProductDetailsComponentIdKt.PRODUCT_RATING_TEMPLATE_ID);
    public static final PdpComponentId PRODUCT_HIGHLIGHTS = new PdpComponentId("PRODUCT_HIGHLIGHTS", 6, ProductDetailsComponentIdKt.PRODUCT_HIGHLIGHTS_TEMPLATE_ID);
    public static final PdpComponentId PRODUCT_AMENITIES = new PdpComponentId("PRODUCT_AMENITIES", 7, ProductDetailsComponentIdKt.PRODUCT_AMENITIES_TEMPLATE_ID);
    public static final PdpComponentId GUEST_CHOICE_V2 = new PdpComponentId("GUEST_CHOICE_V2", 8, ProductDetailsComponentIdKt.GUEST_CHOICE_V2_TEMPLATE_ID);
    public static final PdpComponentId PRODUCT_LOCATION_REDESIGN = new PdpComponentId("PRODUCT_LOCATION_REDESIGN", 9, ProductDetailsComponentIdKt.PRODUCT_LOCATION_REDESIGN_TEMPLATE_ID);

    private static final /* synthetic */ PdpComponentId[] $values() {
        return new PdpComponentId[]{PRODUCT_PAGE_LAYOUT, PRODUCT_GALLERY, PROPERTY_PRICE_BAR, PRODUCT_HEADLINE, HIGHLIGHT_BENEFITS, PRODUCT_RATING, PRODUCT_HIGHLIGHTS, PRODUCT_AMENITIES, GUEST_CHOICE_V2, PRODUCT_LOCATION_REDESIGN};
    }

    static {
        PdpComponentId[] pdpComponentIdArr$values = $values();
        $VALUES = pdpComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pdpComponentIdArr$values);
    }

    private PdpComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<PdpComponentId> getEntries() {
        return $ENTRIES;
    }

    public static PdpComponentId valueOf(String str) {
        return (PdpComponentId) Enum.valueOf(PdpComponentId.class, str);
    }

    public static PdpComponentId[] values() {
        return (PdpComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
