package a02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: DiscoveryCarousel.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"La02/f;", "", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La02/f$a;", "La02/f$b;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a02.f */
/* loaded from: classes19.dex */
public interface InterfaceC0051f {

    /* compiled from: DiscoveryCarousel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"La02/f$a;", "La02/f;", "La02/g0;", "carouselConfig", "<init>", "(La02/g0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La02/g0;", "()La02/g0;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.f$a, reason: from toString */
    public static final /* data */ class EGDSCarousel implements InterfaceC0051f {

        /* renamed from: b */
        public static final int f202b = CarouselFreeScrollVisibleItemStyle.f216068d;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSCarouselConfig carouselConfig;

        public EGDSCarousel(@NotNull EGDSCarouselConfig carouselConfig) {
            Intrinsics.checkNotNullParameter(carouselConfig, "carouselConfig");
            this.carouselConfig = carouselConfig;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSCarouselConfig getCarouselConfig() {
            return this.carouselConfig;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGDSCarousel) && Intrinsics.m123810e(this.carouselConfig, ((EGDSCarousel) other).carouselConfig);
        }

        public int hashCode() {
            return this.carouselConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGDSCarousel(carouselConfig=" + this.carouselConfig + ")";
        }
    }

    /* compiled from: DiscoveryCarousel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"La02/f$b;", "La02/f;", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.f$b, reason: from toString */
    public static final /* data */ class LazyRow implements InterfaceC0051f {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float horizontalPadding;

        public /* synthetic */ LazyRow(float f14, DefaultConstructorMarker defaultConstructorMarker) {
            this(f14);
        }

        /* renamed from: a, reason: from getter */
        public final float getHorizontalPadding() {
            return this.horizontalPadding;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LazyRow) && C42759h.m134764r(this.horizontalPadding, ((LazyRow) other).horizontalPadding);
        }

        public int hashCode() {
            return C42759h.m134765t(this.horizontalPadding);
        }

        @NotNull
        public String toString() {
            return "LazyRow(horizontalPadding=" + C42759h.m134766u(this.horizontalPadding) + ")";
        }

        public LazyRow(float f14) {
            this.horizontalPadding = f14;
        }
    }
}
