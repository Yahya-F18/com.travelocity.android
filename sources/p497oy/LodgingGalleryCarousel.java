package p497oy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingGalleryCarousel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\"\u001f3$!1Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001f\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b+\u0010\u0016R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b,\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b(\u0010/R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b1\u0010%R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b3\u0010%¨\u00064"}, m122960d2 = {"Loy/v7;", "Lma/m0;", "", "accessibilityHeadingText", "", "Loy/v7$e;", "media", "Loy/v7$d;", "intersectionAnalytics", "Loy/v7$c;", "imageClickAnalytics", "nextButtonText", "previousButtonText", "Loy/v7$f;", "navClickAnalytics", "Loy/v7$a;", "adaptExAnalyticsAttemptEvents", "Loy/v7$b;", "adaptExAnalyticsSuccessEvents", "<init>", "(Ljava/lang/String;Ljava/util/List;Loy/v7$d;Loy/v7$c;Ljava/lang/String;Ljava/lang/String;Loy/v7$f;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Loy/v7$d;", "()Loy/v7$d;", "g", "Loy/v7$c;", "()Loy/v7$c;", "h", "i", "j", "Loy/v7$f;", "()Loy/v7$f;", "k", "b", "l", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.v7, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingGalleryCarousel implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityHeadingText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Medium> media;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final IntersectionAnalytics intersectionAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ImageClickAnalytics imageClickAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String nextButtonText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String previousButtonText;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final NavClickAnalytics navClickAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<AdaptExAnalyticsAttemptEvent> adaptExAnalyticsAttemptEvents;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<AdaptExAnalyticsSuccessEvent> adaptExAnalyticsSuccessEvents;

    /* compiled from: LodgingGalleryCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v7$a;", "", "", "__typename", "Loy/t0;", "lodgingAdaptExAnalyticsEvent", "<init>", "(Ljava/lang/String;Loy/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/t0;", "()Loy/t0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v7$a, reason: from toString */
    public static final /* data */ class AdaptExAnalyticsAttemptEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent;

        public AdaptExAnalyticsAttemptEvent(@NotNull String __typename, @NotNull LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingAdaptExAnalyticsEvent, "lodgingAdaptExAnalyticsEvent");
            this.__typename = __typename;
            this.lodgingAdaptExAnalyticsEvent = lodgingAdaptExAnalyticsEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingAdaptExAnalyticsEvent getLodgingAdaptExAnalyticsEvent() {
            return this.lodgingAdaptExAnalyticsEvent;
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
            if (!(other instanceof AdaptExAnalyticsAttemptEvent)) {
                return false;
            }
            AdaptExAnalyticsAttemptEvent adaptExAnalyticsAttemptEvent = (AdaptExAnalyticsAttemptEvent) other;
            return Intrinsics.m123810e(this.__typename, adaptExAnalyticsAttemptEvent.__typename) && Intrinsics.m123810e(this.lodgingAdaptExAnalyticsEvent, adaptExAnalyticsAttemptEvent.lodgingAdaptExAnalyticsEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingAdaptExAnalyticsEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdaptExAnalyticsAttemptEvent(__typename=" + this.__typename + ", lodgingAdaptExAnalyticsEvent=" + this.lodgingAdaptExAnalyticsEvent + ")";
        }
    }

    /* compiled from: LodgingGalleryCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v7$b;", "", "", "__typename", "Loy/t0;", "lodgingAdaptExAnalyticsEvent", "<init>", "(Ljava/lang/String;Loy/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/t0;", "()Loy/t0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v7$b, reason: from toString */
    public static final /* data */ class AdaptExAnalyticsSuccessEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent;

        public AdaptExAnalyticsSuccessEvent(@NotNull String __typename, @NotNull LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingAdaptExAnalyticsEvent, "lodgingAdaptExAnalyticsEvent");
            this.__typename = __typename;
            this.lodgingAdaptExAnalyticsEvent = lodgingAdaptExAnalyticsEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingAdaptExAnalyticsEvent getLodgingAdaptExAnalyticsEvent() {
            return this.lodgingAdaptExAnalyticsEvent;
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
            if (!(other instanceof AdaptExAnalyticsSuccessEvent)) {
                return false;
            }
            AdaptExAnalyticsSuccessEvent adaptExAnalyticsSuccessEvent = (AdaptExAnalyticsSuccessEvent) other;
            return Intrinsics.m123810e(this.__typename, adaptExAnalyticsSuccessEvent.__typename) && Intrinsics.m123810e(this.lodgingAdaptExAnalyticsEvent, adaptExAnalyticsSuccessEvent.lodgingAdaptExAnalyticsEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingAdaptExAnalyticsEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdaptExAnalyticsSuccessEvent(__typename=" + this.__typename + ", lodgingAdaptExAnalyticsEvent=" + this.lodgingAdaptExAnalyticsEvent + ")";
        }
    }

    /* compiled from: LodgingGalleryCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v7$c;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v7$c, reason: from toString */
    public static final /* data */ class ImageClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public ImageClickAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof ImageClickAnalytics)) {
                return false;
            }
            ImageClickAnalytics imageClickAnalytics = (ImageClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, imageClickAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, imageClickAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageClickAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: LodgingGalleryCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v7$d;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v7$d, reason: from toString */
    public static final /* data */ class IntersectionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public IntersectionAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof IntersectionAnalytics)) {
                return false;
            }
            IntersectionAnalytics intersectionAnalytics = (IntersectionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, intersectionAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, intersectionAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "IntersectionAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: LodgingGalleryCarousel.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Loy/v7$e;", "", "", "__typename", "id", "trackingId", "Loy/o8;", "lodgingMediaItem", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loy/o8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loy/o8;", "()Loy/o8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v7$e, reason: from toString */
    public static final /* data */ class Medium {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String trackingId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingMediaItem lodgingMediaItem;

        public Medium(@NotNull String __typename, String str, String str2, @NotNull LodgingMediaItem lodgingMediaItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingMediaItem, "lodgingMediaItem");
            this.__typename = __typename;
            this.id = str;
            this.trackingId = str2;
            this.lodgingMediaItem = lodgingMediaItem;
        }

        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final LodgingMediaItem getLodgingMediaItem() {
            return this.lodgingMediaItem;
        }

        /* renamed from: c, reason: from getter */
        public final String getTrackingId() {
            return this.trackingId;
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
            if (!(other instanceof Medium)) {
                return false;
            }
            Medium medium = (Medium) other;
            return Intrinsics.m123810e(this.__typename, medium.__typename) && Intrinsics.m123810e(this.id, medium.id) && Intrinsics.m123810e(this.trackingId, medium.trackingId) && Intrinsics.m123810e(this.lodgingMediaItem, medium.lodgingMediaItem);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.id;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.trackingId;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.lodgingMediaItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Medium(__typename=" + this.__typename + ", id=" + this.id + ", trackingId=" + this.trackingId + ", lodgingMediaItem=" + this.lodgingMediaItem + ")";
        }
    }

    /* compiled from: LodgingGalleryCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v7$f;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v7$f, reason: from toString */
    public static final /* data */ class NavClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public NavClickAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof NavClickAnalytics)) {
                return false;
            }
            NavClickAnalytics navClickAnalytics = (NavClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, navClickAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, navClickAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavClickAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public LodgingGalleryCarousel(@NotNull String accessibilityHeadingText, @NotNull List<Medium> media, IntersectionAnalytics intersectionAnalytics, ImageClickAnalytics imageClickAnalytics, String str, String str2, NavClickAnalytics navClickAnalytics, List<AdaptExAnalyticsAttemptEvent> list, List<AdaptExAnalyticsSuccessEvent> list2) {
        Intrinsics.checkNotNullParameter(accessibilityHeadingText, "accessibilityHeadingText");
        Intrinsics.checkNotNullParameter(media, "media");
        this.accessibilityHeadingText = accessibilityHeadingText;
        this.media = media;
        this.intersectionAnalytics = intersectionAnalytics;
        this.imageClickAnalytics = imageClickAnalytics;
        this.nextButtonText = str;
        this.previousButtonText = str2;
        this.navClickAnalytics = navClickAnalytics;
        this.adaptExAnalyticsAttemptEvents = list;
        this.adaptExAnalyticsSuccessEvents = list2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityHeadingText() {
        return this.accessibilityHeadingText;
    }

    /* renamed from: b */
    public final List<AdaptExAnalyticsAttemptEvent> m184234b() {
        return this.adaptExAnalyticsAttemptEvents;
    }

    /* renamed from: c */
    public final List<AdaptExAnalyticsSuccessEvent> m184235c() {
        return this.adaptExAnalyticsSuccessEvents;
    }

    /* renamed from: d, reason: from getter */
    public final ImageClickAnalytics getImageClickAnalytics() {
        return this.imageClickAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final IntersectionAnalytics getIntersectionAnalytics() {
        return this.intersectionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingGalleryCarousel)) {
            return false;
        }
        LodgingGalleryCarousel lodgingGalleryCarousel = (LodgingGalleryCarousel) other;
        return Intrinsics.m123810e(this.accessibilityHeadingText, lodgingGalleryCarousel.accessibilityHeadingText) && Intrinsics.m123810e(this.media, lodgingGalleryCarousel.media) && Intrinsics.m123810e(this.intersectionAnalytics, lodgingGalleryCarousel.intersectionAnalytics) && Intrinsics.m123810e(this.imageClickAnalytics, lodgingGalleryCarousel.imageClickAnalytics) && Intrinsics.m123810e(this.nextButtonText, lodgingGalleryCarousel.nextButtonText) && Intrinsics.m123810e(this.previousButtonText, lodgingGalleryCarousel.previousButtonText) && Intrinsics.m123810e(this.navClickAnalytics, lodgingGalleryCarousel.navClickAnalytics) && Intrinsics.m123810e(this.adaptExAnalyticsAttemptEvents, lodgingGalleryCarousel.adaptExAnalyticsAttemptEvents) && Intrinsics.m123810e(this.adaptExAnalyticsSuccessEvents, lodgingGalleryCarousel.adaptExAnalyticsSuccessEvents);
    }

    @NotNull
    /* renamed from: f */
    public final List<Medium> m184238f() {
        return this.media;
    }

    /* renamed from: g, reason: from getter */
    public final NavClickAnalytics getNavClickAnalytics() {
        return this.navClickAnalytics;
    }

    /* renamed from: h, reason: from getter */
    public final String getNextButtonText() {
        return this.nextButtonText;
    }

    public int hashCode() {
        int iHashCode = ((this.accessibilityHeadingText.hashCode() * 31) + this.media.hashCode()) * 31;
        IntersectionAnalytics intersectionAnalytics = this.intersectionAnalytics;
        int iHashCode2 = (iHashCode + (intersectionAnalytics == null ? 0 : intersectionAnalytics.hashCode())) * 31;
        ImageClickAnalytics imageClickAnalytics = this.imageClickAnalytics;
        int iHashCode3 = (iHashCode2 + (imageClickAnalytics == null ? 0 : imageClickAnalytics.hashCode())) * 31;
        String str = this.nextButtonText;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.previousButtonText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        NavClickAnalytics navClickAnalytics = this.navClickAnalytics;
        int iHashCode6 = (iHashCode5 + (navClickAnalytics == null ? 0 : navClickAnalytics.hashCode())) * 31;
        List<AdaptExAnalyticsAttemptEvent> list = this.adaptExAnalyticsAttemptEvents;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<AdaptExAnalyticsSuccessEvent> list2 = this.adaptExAnalyticsSuccessEvents;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getPreviousButtonText() {
        return this.previousButtonText;
    }

    @NotNull
    public String toString() {
        return "LodgingGalleryCarousel(accessibilityHeadingText=" + this.accessibilityHeadingText + ", media=" + this.media + ", intersectionAnalytics=" + this.intersectionAnalytics + ", imageClickAnalytics=" + this.imageClickAnalytics + ", nextButtonText=" + this.nextButtonText + ", previousButtonText=" + this.previousButtonText + ", navClickAnalytics=" + this.navClickAnalytics + ", adaptExAnalyticsAttemptEvents=" + this.adaptExAnalyticsAttemptEvents + ", adaptExAnalyticsSuccessEvents=" + this.adaptExAnalyticsSuccessEvents + ")";
    }
}
