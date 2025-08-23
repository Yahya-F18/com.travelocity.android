package p222ey;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileInteractionAnalyticEvent;

/* compiled from: UniversalProfileImageCropperFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001 B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Ley/v3;", "Lma/m0;", "", "__typename", "zoomHeading", "", "zoomSensitivity", "", "Ley/v3$a;", "zoomAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "b", PhoneLaunchActivity.TAG, "D", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()D", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.v3, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UniversalProfileImageCropperFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String zoomHeading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final double zoomSensitivity;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ZoomAnalytic> zoomAnalytics;

    /* compiled from: UniversalProfileImageCropperFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/v3$a;", "", "", "__typename", "Ltm/o9;", "universalProfileInteractionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/o9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/o9;", "()Ltm/o9;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.v3$a, reason: from toString */
    public static final /* data */ class ZoomAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent;

        public ZoomAnalytic(@NotNull String __typename, @NotNull UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileInteractionAnalyticEvent, "universalProfileInteractionAnalyticEvent");
            this.__typename = __typename;
            this.universalProfileInteractionAnalyticEvent = universalProfileInteractionAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileInteractionAnalyticEvent getUniversalProfileInteractionAnalyticEvent() {
            return this.universalProfileInteractionAnalyticEvent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ZoomAnalytic)) {
                return false;
            }
            ZoomAnalytic zoomAnalytic = (ZoomAnalytic) other;
            return Intrinsics.m123810e(this.__typename, zoomAnalytic.__typename) && Intrinsics.m123810e(this.universalProfileInteractionAnalyticEvent, zoomAnalytic.universalProfileInteractionAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileInteractionAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ZoomAnalytic(__typename=" + this.__typename + ", universalProfileInteractionAnalyticEvent=" + this.universalProfileInteractionAnalyticEvent + ")";
        }
    }

    public UniversalProfileImageCropperFragment(@NotNull String __typename, @NotNull String zoomHeading, double d14, @NotNull List<ZoomAnalytic> zoomAnalytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(zoomHeading, "zoomHeading");
        Intrinsics.checkNotNullParameter(zoomAnalytics, "zoomAnalytics");
        this.__typename = __typename;
        this.zoomHeading = zoomHeading;
        this.zoomSensitivity = d14;
        this.zoomAnalytics = zoomAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<ZoomAnalytic> m77341a() {
        return this.zoomAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getZoomHeading() {
        return this.zoomHeading;
    }

    /* renamed from: c, reason: from getter */
    public final double getZoomSensitivity() {
        return this.zoomSensitivity;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileImageCropperFragment)) {
            return false;
        }
        UniversalProfileImageCropperFragment universalProfileImageCropperFragment = (UniversalProfileImageCropperFragment) other;
        return Intrinsics.m123810e(this.__typename, universalProfileImageCropperFragment.__typename) && Intrinsics.m123810e(this.zoomHeading, universalProfileImageCropperFragment.zoomHeading) && Double.compare(this.zoomSensitivity, universalProfileImageCropperFragment.zoomSensitivity) == 0 && Intrinsics.m123810e(this.zoomAnalytics, universalProfileImageCropperFragment.zoomAnalytics);
    }

    public int hashCode() {
        return (((((this.__typename.hashCode() * 31) + this.zoomHeading.hashCode()) * 31) + Double.hashCode(this.zoomSensitivity)) * 31) + this.zoomAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileImageCropperFragment(__typename=" + this.__typename + ", zoomHeading=" + this.zoomHeading + ", zoomSensitivity=" + this.zoomSensitivity + ", zoomAnalytics=" + this.zoomAnalytics + ")";
    }
}
