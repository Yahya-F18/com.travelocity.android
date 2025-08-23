package vc2;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nq1.CarouselImageTrackingData;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyGalleryData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0010Be\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJn\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b$\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b \u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001e\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b%\u0010)R\u0017\u0010-\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001b\u0010*\u001a\u0004\b.\u0010,R\u0017\u00101\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b0\u0010,R\u0017\u00103\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b2\u0010,¨\u00064"}, m122960d2 = {"Lvc2/b;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "propertyId", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "imageIndex", "imageListSize", "filterSelection", "Lnq1/a;", "carouselImageAnalyticsData", "Lvc2/b$a;", "interaction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lnq1/a;Lvc2/b$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lnq1/a;Lvc2/b$a;)Lvc2/b;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "j", "b", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "g", "Lnq1/a;", "()Lnq1/a;", "Lvc2/b$a;", "()Lvc2/b$a;", "Z", "k", "()Z", "isFullScreenGalleryAnalytics", "l", "isMainGalleryAnalytics", "n", "isRoomsAndRatesAnalytics", "m", "isRoomDialogGalleryAnalytics", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vc2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyGalleryAnalyticsData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String referrerId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String propertyId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String linkName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer imageIndex;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer imageListSize;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String filterSelection;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final CarouselImageTrackingData carouselImageAnalyticsData;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final a interaction;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean isFullScreenGalleryAnalytics;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean isMainGalleryAnalytics;

    /* renamed from: k, reason: from kotlin metadata */
    public final boolean isRoomsAndRatesAnalytics;

    /* renamed from: l, reason: from kotlin metadata */
    public final boolean isRoomDialogGalleryAnalytics;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PropertyGalleryData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lvc2/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vc2.b$a */
    public static final class a {

        /* renamed from: d */
        public static final a f316602d = new a("MosaicGalleryImpression", 0);

        /* renamed from: e */
        public static final a f316603e = new a("MosaicGallerySwipe", 1);

        /* renamed from: f */
        public static final a f316604f = new a("FullScreenGalleryImpression", 2);

        /* renamed from: g */
        public static final a f316605g = new a("FullScreenGallerySwipe", 3);

        /* renamed from: h */
        public static final a f316606h = new a("FullScreenGallerySwipeRoomsAndRates", 4);

        /* renamed from: i */
        public static final a f316607i = new a("ChevronIconClick", 5);

        /* renamed from: j */
        public static final a f316608j = new a("CarouselImageClick", 6);

        /* renamed from: k */
        public static final a f316609k = new a("RoomsAndRatesImpression", 7);

        /* renamed from: l */
        public static final a f316610l = new a("RoomsAndRatesCarouselSwipe", 8);

        /* renamed from: m */
        public static final a f316611m = new a("RoomsAndRatesImageClick", 9);

        /* renamed from: n */
        public static final a f316612n = new a("GalleryListImpression", 10);

        /* renamed from: o */
        public static final a f316613o = new a("GalleryFilterOptionClick", 11);

        /* renamed from: p */
        public static final a f316614p = new a("GalleryImageClick", 12);

        /* renamed from: q */
        public static final a f316615q = new a("ListTypeChangeClick", 13);

        /* renamed from: r */
        public static final a f316616r = new a("RoomDialogClickImage", 14);

        /* renamed from: s */
        public static final a f316617s = new a("RoomDialogImageClickIcon", 15);

        /* renamed from: t */
        public static final a f316618t = new a("RoomDialogSwipeEvent", 16);

        /* renamed from: u */
        public static final a f316619u = new a("None", 17);

        /* renamed from: v */
        public static final /* synthetic */ a[] f316620v;

        /* renamed from: w */
        public static final /* synthetic */ EnumEntries f316621w;

        static {
            a[] aVarArrM243518a = m243518a();
            f316620v = aVarArrM243518a;
            f316621w = EnumEntriesKt.m123683a(aVarArrM243518a);
        }

        public a(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ a[] m243518a() {
            return new a[]{f316602d, f316603e, f316604f, f316605g, f316606h, f316607i, f316608j, f316609k, f316610l, f316611m, f316612n, f316613o, f316614p, f316615q, f316616r, f316617s, f316618t, f316619u};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f316620v.clone();
        }
    }

    public PropertyGalleryAnalyticsData() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    /* renamed from: b */
    public static /* synthetic */ PropertyGalleryAnalyticsData m243504b(PropertyGalleryAnalyticsData propertyGalleryAnalyticsData, String str, String str2, String str3, Integer num, Integer num2, String str4, CarouselImageTrackingData carouselImageTrackingData, a aVar, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = propertyGalleryAnalyticsData.referrerId;
        }
        if ((i14 & 2) != 0) {
            str2 = propertyGalleryAnalyticsData.propertyId;
        }
        if ((i14 & 4) != 0) {
            str3 = propertyGalleryAnalyticsData.linkName;
        }
        if ((i14 & 8) != 0) {
            num = propertyGalleryAnalyticsData.imageIndex;
        }
        if ((i14 & 16) != 0) {
            num2 = propertyGalleryAnalyticsData.imageListSize;
        }
        if ((i14 & 32) != 0) {
            str4 = propertyGalleryAnalyticsData.filterSelection;
        }
        if ((i14 & 64) != 0) {
            carouselImageTrackingData = propertyGalleryAnalyticsData.carouselImageAnalyticsData;
        }
        if ((i14 & 128) != 0) {
            aVar = propertyGalleryAnalyticsData.interaction;
        }
        CarouselImageTrackingData carouselImageTrackingData2 = carouselImageTrackingData;
        a aVar2 = aVar;
        Integer num3 = num2;
        String str5 = str4;
        return propertyGalleryAnalyticsData.m243505a(str, str2, str3, num, num3, str5, carouselImageTrackingData2, aVar2);
    }

    @NotNull
    /* renamed from: a */
    public final PropertyGalleryAnalyticsData m243505a(String referrerId, String propertyId, String linkName, Integer imageIndex, Integer imageListSize, String filterSelection, CarouselImageTrackingData carouselImageAnalyticsData, @NotNull a interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        return new PropertyGalleryAnalyticsData(referrerId, propertyId, linkName, imageIndex, imageListSize, filterSelection, carouselImageAnalyticsData, interaction);
    }

    /* renamed from: c, reason: from getter */
    public final CarouselImageTrackingData getCarouselImageAnalyticsData() {
        return this.carouselImageAnalyticsData;
    }

    /* renamed from: d, reason: from getter */
    public final String getFilterSelection() {
        return this.filterSelection;
    }

    /* renamed from: e, reason: from getter */
    public final Integer getImageIndex() {
        return this.imageIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyGalleryAnalyticsData)) {
            return false;
        }
        PropertyGalleryAnalyticsData propertyGalleryAnalyticsData = (PropertyGalleryAnalyticsData) other;
        return Intrinsics.m123810e(this.referrerId, propertyGalleryAnalyticsData.referrerId) && Intrinsics.m123810e(this.propertyId, propertyGalleryAnalyticsData.propertyId) && Intrinsics.m123810e(this.linkName, propertyGalleryAnalyticsData.linkName) && Intrinsics.m123810e(this.imageIndex, propertyGalleryAnalyticsData.imageIndex) && Intrinsics.m123810e(this.imageListSize, propertyGalleryAnalyticsData.imageListSize) && Intrinsics.m123810e(this.filterSelection, propertyGalleryAnalyticsData.filterSelection) && Intrinsics.m123810e(this.carouselImageAnalyticsData, propertyGalleryAnalyticsData.carouselImageAnalyticsData) && this.interaction == propertyGalleryAnalyticsData.interaction;
    }

    /* renamed from: f, reason: from getter */
    public final Integer getImageListSize() {
        return this.imageListSize;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final a getInteraction() {
        return this.interaction;
    }

    /* renamed from: h, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    public int hashCode() {
        String str = this.referrerId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.propertyId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.linkName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.imageIndex;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.imageListSize;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.filterSelection;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CarouselImageTrackingData carouselImageTrackingData = this.carouselImageAnalyticsData;
        return ((iHashCode6 + (carouselImageTrackingData != null ? carouselImageTrackingData.hashCode() : 0)) * 31) + this.interaction.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    /* renamed from: j, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsFullScreenGalleryAnalytics() {
        return this.isFullScreenGalleryAnalytics;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getIsMainGalleryAnalytics() {
        return this.isMainGalleryAnalytics;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getIsRoomDialogGalleryAnalytics() {
        return this.isRoomDialogGalleryAnalytics;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsRoomsAndRatesAnalytics() {
        return this.isRoomsAndRatesAnalytics;
    }

    @NotNull
    public String toString() {
        return "PropertyGalleryAnalyticsData(referrerId=" + this.referrerId + ", propertyId=" + this.propertyId + ", linkName=" + this.linkName + ", imageIndex=" + this.imageIndex + ", imageListSize=" + this.imageListSize + ", filterSelection=" + this.filterSelection + ", carouselImageAnalyticsData=" + this.carouselImageAnalyticsData + ", interaction=" + this.interaction + ")";
    }

    public PropertyGalleryAnalyticsData(String str, String str2, String str3, Integer num, Integer num2, String str4, CarouselImageTrackingData carouselImageTrackingData, @NotNull a interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.referrerId = str;
        this.propertyId = str2;
        this.linkName = str3;
        this.imageIndex = num;
        this.imageListSize = num2;
        this.filterSelection = str4;
        this.carouselImageAnalyticsData = carouselImageTrackingData;
        this.interaction = interaction;
        boolean z14 = true;
        this.isFullScreenGalleryAnalytics = interaction == a.f316604f || interaction == a.f316605g;
        this.isMainGalleryAnalytics = interaction == a.f316612n || interaction == a.f316614p;
        this.isRoomsAndRatesAnalytics = interaction == a.f316610l || interaction == a.f316611m || interaction == a.f316609k;
        if (interaction != a.f316618t && interaction != a.f316617s && interaction != a.f316616r) {
            z14 = false;
        }
        this.isRoomDialogGalleryAnalytics = z14;
    }

    public /* synthetic */ PropertyGalleryAnalyticsData(String str, String str2, String str3, Integer num, Integer num2, String str4, CarouselImageTrackingData carouselImageTrackingData, a aVar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? null : num2, (i14 & 32) != 0 ? null : str4, (i14 & 64) != 0 ? null : carouselImageTrackingData, (i14 & 128) != 0 ? a.f316619u : aVar);
    }
}
