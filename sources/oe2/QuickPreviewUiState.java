package oe2;

import cd2.LodgingCardData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.UserSelectedFiltersInput;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContent;
import uz2.AbstractC76863d;

/* compiled from: QuickPreviewUiState.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0092\u0001\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b(\u0010+R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00068\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b,\u0010+R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b&\u00104\u001a\u0004\b-\u0010\u001bR\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u00105\u001a\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Loe2/c;", "", "Lcd2/k;", "selectedCard", "", "searchResultsIndex", "Luz2/d;", "", "Loe2/a;", "propertyImages", "Lem/x0;", "productHighlights", "Loe2/b;", "propertyVideo", "Loe2/i;", "saveTripToast", "", "isLoadingSaveTrip", "", "regionId", "Lmd0/uz4;", "userSelectedFiltersInput", "<init>", "(Lcd2/k;Ljava/lang/Integer;Luz2/d;Luz2/d;Luz2/d;Loe2/i;ZLjava/lang/String;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcd2/k;Ljava/lang/Integer;Luz2/d;Luz2/d;Luz2/d;Loe2/i;ZLjava/lang/String;Ljava/util/List;)Loe2/c;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcd2/k;", "i", "()Lcd2/k;", "b", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luz2/d;", "d", "()Luz2/d;", "e", PhoneLaunchActivity.TAG, "Loe2/i;", "g", "()Loe2/i;", "Z", "k", "()Z", "Ljava/lang/String;", "Ljava/util/List;", "j", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oe2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class QuickPreviewUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final LodgingCardData selectedCard;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer searchResultsIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC76863d<List<PropertyImage>> propertyImages;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC76863d<ShoppingProductContent> productHighlights;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC76863d<PropertyVideo> propertyVideo;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final SaveTripToastForQuickPreview saveTripToast;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isLoadingSaveTrip;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String regionId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<UserSelectedFiltersInput> userSelectedFiltersInput;

    public QuickPreviewUiState() {
        this(null, null, null, null, null, null, false, null, null, 511, null);
    }

    /* renamed from: b */
    public static /* synthetic */ QuickPreviewUiState m179233b(QuickPreviewUiState quickPreviewUiState, LodgingCardData lodgingCardData, Integer num, AbstractC76863d abstractC76863d, AbstractC76863d abstractC76863d2, AbstractC76863d abstractC76863d3, SaveTripToastForQuickPreview saveTripToastForQuickPreview, boolean z14, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            lodgingCardData = quickPreviewUiState.selectedCard;
        }
        if ((i14 & 2) != 0) {
            num = quickPreviewUiState.searchResultsIndex;
        }
        if ((i14 & 4) != 0) {
            abstractC76863d = quickPreviewUiState.propertyImages;
        }
        if ((i14 & 8) != 0) {
            abstractC76863d2 = quickPreviewUiState.productHighlights;
        }
        if ((i14 & 16) != 0) {
            abstractC76863d3 = quickPreviewUiState.propertyVideo;
        }
        if ((i14 & 32) != 0) {
            saveTripToastForQuickPreview = quickPreviewUiState.saveTripToast;
        }
        if ((i14 & 64) != 0) {
            z14 = quickPreviewUiState.isLoadingSaveTrip;
        }
        if ((i14 & 128) != 0) {
            str = quickPreviewUiState.regionId;
        }
        if ((i14 & 256) != 0) {
            list = quickPreviewUiState.userSelectedFiltersInput;
        }
        String str2 = str;
        List list2 = list;
        SaveTripToastForQuickPreview saveTripToastForQuickPreview2 = saveTripToastForQuickPreview;
        boolean z15 = z14;
        AbstractC76863d abstractC76863d4 = abstractC76863d3;
        AbstractC76863d abstractC76863d5 = abstractC76863d;
        return quickPreviewUiState.m179234a(lodgingCardData, num, abstractC76863d5, abstractC76863d2, abstractC76863d4, saveTripToastForQuickPreview2, z15, str2, list2);
    }

    @NotNull
    /* renamed from: a */
    public final QuickPreviewUiState m179234a(LodgingCardData selectedCard, Integer searchResultsIndex, @NotNull AbstractC76863d<? extends List<PropertyImage>> propertyImages, @NotNull AbstractC76863d<ShoppingProductContent> productHighlights, @NotNull AbstractC76863d<PropertyVideo> propertyVideo, SaveTripToastForQuickPreview saveTripToast, boolean isLoadingSaveTrip, String regionId, List<UserSelectedFiltersInput> userSelectedFiltersInput) {
        Intrinsics.checkNotNullParameter(propertyImages, "propertyImages");
        Intrinsics.checkNotNullParameter(productHighlights, "productHighlights");
        Intrinsics.checkNotNullParameter(propertyVideo, "propertyVideo");
        return new QuickPreviewUiState(selectedCard, searchResultsIndex, propertyImages, productHighlights, propertyVideo, saveTripToast, isLoadingSaveTrip, regionId, userSelectedFiltersInput);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC76863d<ShoppingProductContent> m179235c() {
        return this.productHighlights;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC76863d<List<PropertyImage>> m179236d() {
        return this.propertyImages;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC76863d<PropertyVideo> m179237e() {
        return this.propertyVideo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickPreviewUiState)) {
            return false;
        }
        QuickPreviewUiState quickPreviewUiState = (QuickPreviewUiState) other;
        return Intrinsics.m123810e(this.selectedCard, quickPreviewUiState.selectedCard) && Intrinsics.m123810e(this.searchResultsIndex, quickPreviewUiState.searchResultsIndex) && Intrinsics.m123810e(this.propertyImages, quickPreviewUiState.propertyImages) && Intrinsics.m123810e(this.productHighlights, quickPreviewUiState.productHighlights) && Intrinsics.m123810e(this.propertyVideo, quickPreviewUiState.propertyVideo) && Intrinsics.m123810e(this.saveTripToast, quickPreviewUiState.saveTripToast) && this.isLoadingSaveTrip == quickPreviewUiState.isLoadingSaveTrip && Intrinsics.m123810e(this.regionId, quickPreviewUiState.regionId) && Intrinsics.m123810e(this.userSelectedFiltersInput, quickPreviewUiState.userSelectedFiltersInput);
    }

    /* renamed from: f, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* renamed from: g, reason: from getter */
    public final SaveTripToastForQuickPreview getSaveTripToast() {
        return this.saveTripToast;
    }

    /* renamed from: h, reason: from getter */
    public final Integer getSearchResultsIndex() {
        return this.searchResultsIndex;
    }

    public int hashCode() {
        LodgingCardData lodgingCardData = this.selectedCard;
        int iHashCode = (lodgingCardData == null ? 0 : lodgingCardData.hashCode()) * 31;
        Integer num = this.searchResultsIndex;
        int iHashCode2 = (((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.propertyImages.hashCode()) * 31) + this.productHighlights.hashCode()) * 31) + this.propertyVideo.hashCode()) * 31;
        SaveTripToastForQuickPreview saveTripToastForQuickPreview = this.saveTripToast;
        int iHashCode3 = (((iHashCode2 + (saveTripToastForQuickPreview == null ? 0 : saveTripToastForQuickPreview.hashCode())) * 31) + Boolean.hashCode(this.isLoadingSaveTrip)) * 31;
        String str = this.regionId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<UserSelectedFiltersInput> list = this.userSelectedFiltersInput;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final LodgingCardData getSelectedCard() {
        return this.selectedCard;
    }

    /* renamed from: j */
    public final List<UserSelectedFiltersInput> m179242j() {
        return this.userSelectedFiltersInput;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsLoadingSaveTrip() {
        return this.isLoadingSaveTrip;
    }

    @NotNull
    public String toString() {
        return "QuickPreviewUiState(selectedCard=" + this.selectedCard + ", searchResultsIndex=" + this.searchResultsIndex + ", propertyImages=" + this.propertyImages + ", productHighlights=" + this.productHighlights + ", propertyVideo=" + this.propertyVideo + ", saveTripToast=" + this.saveTripToast + ", isLoadingSaveTrip=" + this.isLoadingSaveTrip + ", regionId=" + this.regionId + ", userSelectedFiltersInput=" + this.userSelectedFiltersInput + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QuickPreviewUiState(LodgingCardData lodgingCardData, Integer num, @NotNull AbstractC76863d<? extends List<PropertyImage>> propertyImages, @NotNull AbstractC76863d<ShoppingProductContent> productHighlights, @NotNull AbstractC76863d<PropertyVideo> propertyVideo, SaveTripToastForQuickPreview saveTripToastForQuickPreview, boolean z14, String str, List<UserSelectedFiltersInput> list) {
        Intrinsics.checkNotNullParameter(propertyImages, "propertyImages");
        Intrinsics.checkNotNullParameter(productHighlights, "productHighlights");
        Intrinsics.checkNotNullParameter(propertyVideo, "propertyVideo");
        this.selectedCard = lodgingCardData;
        this.searchResultsIndex = num;
        this.propertyImages = propertyImages;
        this.productHighlights = productHighlights;
        this.propertyVideo = propertyVideo;
        this.saveTripToast = saveTripToastForQuickPreview;
        this.isLoadingSaveTrip = z14;
        this.regionId = str;
        this.userSelectedFiltersInput = list;
    }

    public /* synthetic */ QuickPreviewUiState(LodgingCardData lodgingCardData, Integer num, AbstractC76863d abstractC76863d, AbstractC76863d abstractC76863d2, AbstractC76863d abstractC76863d3, SaveTripToastForQuickPreview saveTripToastForQuickPreview, boolean z14, String str, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : lodgingCardData, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d, (i14 & 8) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d2, (i14 & 16) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d3, (i14 & 32) != 0 ? null : saveTripToastForQuickPreview, (i14 & 64) != 0 ? false : z14, (i14 & 128) != 0 ? null : str, (i14 & 256) != 0 ? null : list);
    }
}
