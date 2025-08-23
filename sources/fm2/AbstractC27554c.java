package fm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import gm2.EnumC30361o;
import gm2.EnumC30365s;
import gm2.NavigationIconData;
import gm2.ProductGalleryAnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductImageInfo;

/* compiled from: ProductCarouselAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lfm2/c;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "Lfm2/c$a;", "Lfm2/c$b;", "Lfm2/c$c;", "Lfm2/c$d;", "Lfm2/c$e;", "Lfm2/c$f;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fm2.c */
/* loaded from: classes2.dex */
public abstract class AbstractC27554c {

    /* compiled from: ProductCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lfm2/c$b;", "Lfm2/c;", "Lgm2/l;", "productGalleryAnalyticsData", "<init>", "(Lgm2/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgm2/l;", "()Lgm2/l;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.c$b */
    public static final class b extends AbstractC27554c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ProductGalleryAnalyticsData productGalleryAnalyticsData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull ProductGalleryAnalyticsData productGalleryAnalyticsData) {
            super(null);
            Intrinsics.checkNotNullParameter(productGalleryAnalyticsData, "productGalleryAnalyticsData");
            this.productGalleryAnalyticsData = productGalleryAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductGalleryAnalyticsData getProductGalleryAnalyticsData() {
            return this.productGalleryAnalyticsData;
        }
    }

    /* compiled from: ProductCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0011\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\r\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lfm2/c$c;", "Lfm2/c;", "", "isSwipeRight", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "productId", "imageListSize", "Lns/v0$a;", "imageAnalytics", "<init>", "(ZILjava/lang/String;Ljava/lang/Integer;Lns/v0$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "e", "()Z", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lns/v0$a;", "()Lns/v0$a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.c$c */
    public static final class c extends AbstractC27554c {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean isSwipeRight;

        /* renamed from: b, reason: from kotlin metadata */
        public final int index;

        /* renamed from: c, reason: from kotlin metadata */
        public final String productId;

        /* renamed from: d, reason: from kotlin metadata */
        public final Integer imageListSize;

        /* renamed from: e, reason: from kotlin metadata */
        public final ProductImageInfo.Analytics imageAnalytics;

        public c(boolean z14, int i14, String str, Integer num, ProductImageInfo.Analytics analytics) {
            super(null);
            this.isSwipeRight = z14;
            this.index = i14;
            this.productId = str;
            this.imageListSize = num;
            this.imageAnalytics = analytics;
        }

        /* renamed from: a, reason: from getter */
        public final ProductImageInfo.Analytics getImageAnalytics() {
            return this.imageAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final Integer getImageListSize() {
            return this.imageListSize;
        }

        /* renamed from: c, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* renamed from: d, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getIsSwipeRight() {
            return this.isSwipeRight;
        }
    }

    /* compiled from: ProductCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lfm2/c$d;", "Lfm2/c;", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "componentName", "errorName", "errorDescription", "Lgm2/s;", "event", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgm2/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lgm2/s;", "()Lgm2/s;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.c$d, reason: from toString */
    public static final /* data */ class ProductGalleryVideoTracking extends AbstractC27554c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String serverPayload;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String errorName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String errorDescription;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC30365s event;

        public /* synthetic */ ProductGalleryVideoTracking(String str, String str2, String str3, String str4, EnumC30365s enumC30365s, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, enumC30365s);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getComponentName() {
            return this.componentName;
        }

        /* renamed from: b, reason: from getter */
        public final String getErrorDescription() {
            return this.errorDescription;
        }

        /* renamed from: c, reason: from getter */
        public final String getErrorName() {
            return this.errorName;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EnumC30365s getEvent() {
            return this.event;
        }

        /* renamed from: e, reason: from getter */
        public final String getServerPayload() {
            return this.serverPayload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductGalleryVideoTracking)) {
                return false;
            }
            ProductGalleryVideoTracking productGalleryVideoTracking = (ProductGalleryVideoTracking) other;
            return Intrinsics.m123810e(this.serverPayload, productGalleryVideoTracking.serverPayload) && Intrinsics.m123810e(this.componentName, productGalleryVideoTracking.componentName) && Intrinsics.m123810e(this.errorName, productGalleryVideoTracking.errorName) && Intrinsics.m123810e(this.errorDescription, productGalleryVideoTracking.errorDescription) && this.event == productGalleryVideoTracking.event;
        }

        public int hashCode() {
            String str = this.serverPayload;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.componentName.hashCode()) * 31;
            String str2 = this.errorName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.errorDescription;
            return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.event.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductGalleryVideoTracking(serverPayload=" + this.serverPayload + ", componentName=" + this.componentName + ", errorName=" + this.errorName + ", errorDescription=" + this.errorDescription + ", event=" + this.event + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductGalleryVideoTracking(String str, @NotNull String componentName, String str2, String str3, @NotNull EnumC30365s event) {
            super(null);
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(event, "event");
            this.serverPayload = str;
            this.componentName = componentName;
            this.errorName = str2;
            this.errorDescription = str3;
            this.event = event;
        }
    }

    /* compiled from: ProductCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lfm2/c$e;", "Lfm2/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.c$e */
    public static final /* data */ class e extends AbstractC27554c {

        /* renamed from: a */
        @NotNull
        public static final e f101413a = new e();

        public e() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return 1152911026;
        }

        @NotNull
        public String toString() {
            return "ScrollToButtonClick";
        }
    }

    /* compiled from: ProductCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lfm2/c$f;", "Lfm2/c;", "", "shouldScroll", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.c$f */
    public static final class f extends AbstractC27554c {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean shouldScroll;

        public f(boolean z14) {
            super(null);
            this.shouldScroll = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getShouldScroll() {
            return this.shouldScroll;
        }
    }

    public /* synthetic */ AbstractC27554c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC27554c() {
    }

    /* compiled from: ProductCarouselAction.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001a\u0010\"¨\u0006#"}, m122960d2 = {"Lfm2/c$a;", "Lfm2/c;", "Lgm2/o;", "productGalleryListType", "", "currentIndex", "", "selectedLabel", "", "showSeeAllReviewsButton", "Lgm2/f;", "navigationIconData", "<init>", "(Lgm2/o;ILjava/lang/String;ZLgm2/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgm2/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lgm2/o;", "b", "I", "Ljava/lang/String;", "d", "Z", "e", "()Z", "Lgm2/f;", "()Lgm2/f;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fm2.c$a, reason: from toString */
    public static final /* data */ class GalleryDialog extends AbstractC27554c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC30361o productGalleryListType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int currentIndex;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String selectedLabel;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean showSeeAllReviewsButton;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final NavigationIconData navigationIconData;

        public /* synthetic */ GalleryDialog(EnumC30361o enumC30361o, int i14, String str, boolean z14, NavigationIconData navigationIconData, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(enumC30361o, i14, (i15 & 4) != 0 ? "" : str, (i15 & 8) != 0 ? true : z14, (i15 & 16) != 0 ? new NavigationIconData(null, null, 3, null) : navigationIconData);
        }

        /* renamed from: a, reason: from getter */
        public final int getCurrentIndex() {
            return this.currentIndex;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final NavigationIconData getNavigationIconData() {
            return this.navigationIconData;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EnumC30361o getProductGalleryListType() {
            return this.productGalleryListType;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSelectedLabel() {
            return this.selectedLabel;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getShowSeeAllReviewsButton() {
            return this.showSeeAllReviewsButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GalleryDialog)) {
                return false;
            }
            GalleryDialog galleryDialog = (GalleryDialog) other;
            return this.productGalleryListType == galleryDialog.productGalleryListType && this.currentIndex == galleryDialog.currentIndex && Intrinsics.m123810e(this.selectedLabel, galleryDialog.selectedLabel) && this.showSeeAllReviewsButton == galleryDialog.showSeeAllReviewsButton && Intrinsics.m123810e(this.navigationIconData, galleryDialog.navigationIconData);
        }

        public int hashCode() {
            return (((((((this.productGalleryListType.hashCode() * 31) + Integer.hashCode(this.currentIndex)) * 31) + this.selectedLabel.hashCode()) * 31) + Boolean.hashCode(this.showSeeAllReviewsButton)) * 31) + this.navigationIconData.hashCode();
        }

        @NotNull
        public String toString() {
            return "GalleryDialog(productGalleryListType=" + this.productGalleryListType + ", currentIndex=" + this.currentIndex + ", selectedLabel=" + this.selectedLabel + ", showSeeAllReviewsButton=" + this.showSeeAllReviewsButton + ", navigationIconData=" + this.navigationIconData + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GalleryDialog(@NotNull EnumC30361o productGalleryListType, int i14, @NotNull String selectedLabel, boolean z14, @NotNull NavigationIconData navigationIconData) {
            super(null);
            Intrinsics.checkNotNullParameter(productGalleryListType, "productGalleryListType");
            Intrinsics.checkNotNullParameter(selectedLabel, "selectedLabel");
            Intrinsics.checkNotNullParameter(navigationIconData, "navigationIconData");
            this.productGalleryListType = productGalleryListType;
            this.currentIndex = i14;
            this.selectedLabel = selectedLabel;
            this.showSeeAllReviewsButton = z14;
            this.navigationIconData = navigationIconData;
        }
    }
}
