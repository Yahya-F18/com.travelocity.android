package qd2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ns2.TravelAdsVideoContainer;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingGalleryCarousel;

/* compiled from: LodgingGalleryData.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b#\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b*\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b&\u00100R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b,\u00101\u001a\u0004\b.\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00100R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b5\u0010'\u001a\u0004\b\"\u0010)R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b6\u0010'\u001a\u0004\b$\u0010)¨\u00067"}, m122960d2 = {"Lqd2/a;", "", "", "accessibilityHeadingText", "nextButtonText", "previousButtonText", "", "Lqd2/b;", "media", "mediaFit", "Lns2/c;", "travelAdsVideoContainer", "Lke/m4;", "intersectionAnalytics", "Lke/l;", "navAnalytics", "imageClickAnalytics", "Loy/v7$a;", "adaptExAnalyticsAttemptEvent", "Loy/v7$b;", "adaptExAnalyticsSuccessEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lns2/c;Lke/m4;Lke/l;Lke/m4;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getNextButtonText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getPreviousButtonText", "d", "Ljava/util/List;", "e", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lns2/c;", "h", "()Lns2/c;", "g", "Lke/m4;", "()Lke/m4;", "Lke/l;", "()Lke/l;", "i", "getImageClickAnalytics", "j", "k", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qd2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GalleryData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityHeadingText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String nextButtonText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String previousButtonText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImageMediaItem> media;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String mediaFit;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TravelAdsVideoContainer travelAdsVideoContainer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final UisPrimeClientSideAnalytics intersectionAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics navAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final UisPrimeClientSideAnalytics imageClickAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent> adaptExAnalyticsAttemptEvent;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<LodgingGalleryCarousel.AdaptExAnalyticsSuccessEvent> adaptExAnalyticsSuccessEvent;

    public GalleryData() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityHeadingText() {
        return this.accessibilityHeadingText;
    }

    /* renamed from: b */
    public final List<LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent> m193926b() {
        return this.adaptExAnalyticsAttemptEvent;
    }

    /* renamed from: c */
    public final List<LodgingGalleryCarousel.AdaptExAnalyticsSuccessEvent> m193927c() {
        return this.adaptExAnalyticsSuccessEvent;
    }

    /* renamed from: d, reason: from getter */
    public final UisPrimeClientSideAnalytics getIntersectionAnalytics() {
        return this.intersectionAnalytics;
    }

    @NotNull
    /* renamed from: e */
    public final List<ImageMediaItem> m193929e() {
        return this.media;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryData)) {
            return false;
        }
        GalleryData galleryData = (GalleryData) other;
        return Intrinsics.m123810e(this.accessibilityHeadingText, galleryData.accessibilityHeadingText) && Intrinsics.m123810e(this.nextButtonText, galleryData.nextButtonText) && Intrinsics.m123810e(this.previousButtonText, galleryData.previousButtonText) && Intrinsics.m123810e(this.media, galleryData.media) && Intrinsics.m123810e(this.mediaFit, galleryData.mediaFit) && Intrinsics.m123810e(this.travelAdsVideoContainer, galleryData.travelAdsVideoContainer) && Intrinsics.m123810e(this.intersectionAnalytics, galleryData.intersectionAnalytics) && Intrinsics.m123810e(this.navAnalytics, galleryData.navAnalytics) && Intrinsics.m123810e(this.imageClickAnalytics, galleryData.imageClickAnalytics) && Intrinsics.m123810e(this.adaptExAnalyticsAttemptEvent, galleryData.adaptExAnalyticsAttemptEvent) && Intrinsics.m123810e(this.adaptExAnalyticsSuccessEvent, galleryData.adaptExAnalyticsSuccessEvent);
    }

    /* renamed from: f, reason: from getter */
    public final String getMediaFit() {
        return this.mediaFit;
    }

    /* renamed from: g, reason: from getter */
    public final ClientSideAnalytics getNavAnalytics() {
        return this.navAnalytics;
    }

    /* renamed from: h, reason: from getter */
    public final TravelAdsVideoContainer getTravelAdsVideoContainer() {
        return this.travelAdsVideoContainer;
    }

    public int hashCode() {
        int iHashCode = this.accessibilityHeadingText.hashCode() * 31;
        String str = this.nextButtonText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.previousButtonText;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.media.hashCode()) * 31;
        String str3 = this.mediaFit;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TravelAdsVideoContainer travelAdsVideoContainer = this.travelAdsVideoContainer;
        int iHashCode5 = (iHashCode4 + (travelAdsVideoContainer == null ? 0 : travelAdsVideoContainer.hashCode())) * 31;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = this.intersectionAnalytics;
        int iHashCode6 = (iHashCode5 + (uisPrimeClientSideAnalytics == null ? 0 : uisPrimeClientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.navAnalytics;
        int iHashCode7 = (iHashCode6 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics2 = this.imageClickAnalytics;
        int iHashCode8 = (iHashCode7 + (uisPrimeClientSideAnalytics2 == null ? 0 : uisPrimeClientSideAnalytics2.hashCode())) * 31;
        List<LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent> list = this.adaptExAnalyticsAttemptEvent;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List<LodgingGalleryCarousel.AdaptExAnalyticsSuccessEvent> list2 = this.adaptExAnalyticsSuccessEvent;
        return iHashCode9 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GalleryData(accessibilityHeadingText=" + this.accessibilityHeadingText + ", nextButtonText=" + this.nextButtonText + ", previousButtonText=" + this.previousButtonText + ", media=" + this.media + ", mediaFit=" + this.mediaFit + ", travelAdsVideoContainer=" + this.travelAdsVideoContainer + ", intersectionAnalytics=" + this.intersectionAnalytics + ", navAnalytics=" + this.navAnalytics + ", imageClickAnalytics=" + this.imageClickAnalytics + ", adaptExAnalyticsAttemptEvent=" + this.adaptExAnalyticsAttemptEvent + ", adaptExAnalyticsSuccessEvent=" + this.adaptExAnalyticsSuccessEvent + ")";
    }

    public GalleryData(@NotNull String accessibilityHeadingText, String str, String str2, @NotNull List<ImageMediaItem> media, String str3, TravelAdsVideoContainer travelAdsVideoContainer, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, ClientSideAnalytics clientSideAnalytics, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics2, List<LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent> list, List<LodgingGalleryCarousel.AdaptExAnalyticsSuccessEvent> list2) {
        Intrinsics.checkNotNullParameter(accessibilityHeadingText, "accessibilityHeadingText");
        Intrinsics.checkNotNullParameter(media, "media");
        this.accessibilityHeadingText = accessibilityHeadingText;
        this.nextButtonText = str;
        this.previousButtonText = str2;
        this.media = media;
        this.mediaFit = str3;
        this.travelAdsVideoContainer = travelAdsVideoContainer;
        this.intersectionAnalytics = uisPrimeClientSideAnalytics;
        this.navAnalytics = clientSideAnalytics;
        this.imageClickAnalytics = uisPrimeClientSideAnalytics2;
        this.adaptExAnalyticsAttemptEvent = list;
        this.adaptExAnalyticsSuccessEvent = list2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ GalleryData(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.util.List r5, java.lang.String r6, ns2.TravelAdsVideoContainer r7, ke.UisPrimeClientSideAnalytics r8, ke.ClientSideAnalytics r9, ke.UisPrimeClientSideAnalytics r10, java.util.List r11, java.util.List r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
        /*
            r1 = this;
            r14 = r13 & 1
            if (r14 == 0) goto L6
            java.lang.String r2 = ""
        L6:
            r14 = r13 & 2
            r0 = 0
            if (r14 == 0) goto Lc
            r3 = r0
        Lc:
            r14 = r13 & 4
            if (r14 == 0) goto L11
            r4 = r0
        L11:
            r14 = r13 & 8
            if (r14 == 0) goto L19
            java.util.List r5 = kotlin.collections.C41063f.m123527n()
        L19:
            r14 = r13 & 16
            if (r14 == 0) goto L1e
            r6 = r0
        L1e:
            r14 = r13 & 32
            if (r14 == 0) goto L23
            r7 = r0
        L23:
            r14 = r13 & 64
            if (r14 == 0) goto L28
            r8 = r0
        L28:
            r14 = r13 & 128(0x80, float:1.794E-43)
            if (r14 == 0) goto L2d
            r9 = r0
        L2d:
            r14 = r13 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L32
            r10 = r0
        L32:
            r14 = r13 & 512(0x200, float:7.175E-43)
            if (r14 == 0) goto L37
            r11 = r0
        L37:
            r13 = r13 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L48
            r14 = r0
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L54
        L48:
            r14 = r12
            r13 = r11
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L54:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qd2.GalleryData.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, ns2.c, ke.m4, ke.l, ke.m4, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
