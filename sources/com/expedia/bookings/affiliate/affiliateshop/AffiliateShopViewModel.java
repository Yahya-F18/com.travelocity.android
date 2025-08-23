package com.expedia.bookings.affiliate.affiliateshop;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesCuratedTripRequestInput;
import md0.AffiliatesTravelerCollectionDetailsRequestInput;
import md0.AffiliatesTravelerShopDetailsRequestInput;
import md0.VideoExperienceCarousalRequestInput;
import md0.i05;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateShopViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ5\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0003R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00178\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00178\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u001f\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00178\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u001b¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/affiliate/affiliateshop/AffiliateShopViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "shopName", "", "setAffiliatesTravelerShopDetailsRequestInput", "(Ljava/lang/String;)V", "collectionName", "setAffiliateTravellerCollectionDetailsRequestInput", "(Ljava/lang/String;Ljava/lang/String;)V", "videoId", "setVideoExperienceRequestInput", "curatedTripHandle", "setAffiliateCuratedTripRequestInput", "processShopDeepLink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "resetVideoExperienceRequestInput", "Law3/e0;", "Lmd0/hi;", "_affiliatesTravelerShopDetailsRequestInput", "Law3/e0;", "Law3/s0;", "affiliatesTravelerShopDetailsRequestInput", "Law3/s0;", "getAffiliatesTravelerShopDetailsRequestInput", "()Law3/s0;", "Lmd0/vh;", "_affiliateTravellerCollectionDetailsRequestInput", "affiliateTravellerCollectionDetailsRequestInput", "getAffiliateTravellerCollectionDetailsRequestInput", "Lmd0/e05;", "_videoExperienceRequestInput", "videoExperienceRequestInput", "getVideoExperienceRequestInput", "Lmd0/qa;", "_curatedTripRequestInput", "curatedTripRequestInput", "getCuratedTripRequestInput", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AffiliateShopViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<AffiliatesTravelerCollectionDetailsRequestInput> _affiliateTravellerCollectionDetailsRequestInput;

    @NotNull
    private final InterfaceC5597e0<AffiliatesTravelerShopDetailsRequestInput> _affiliatesTravelerShopDetailsRequestInput;

    @NotNull
    private final InterfaceC5597e0<AffiliatesCuratedTripRequestInput> _curatedTripRequestInput;

    @NotNull
    private final InterfaceC5597e0<VideoExperienceCarousalRequestInput> _videoExperienceRequestInput;

    @NotNull
    private final InterfaceC5625s0<AffiliatesTravelerCollectionDetailsRequestInput> affiliateTravellerCollectionDetailsRequestInput;

    @NotNull
    private final InterfaceC5625s0<AffiliatesTravelerShopDetailsRequestInput> affiliatesTravelerShopDetailsRequestInput;

    @NotNull
    private final InterfaceC5625s0<AffiliatesCuratedTripRequestInput> curatedTripRequestInput;

    @NotNull
    private final InterfaceC5625s0<VideoExperienceCarousalRequestInput> videoExperienceRequestInput;

    public AffiliateShopViewModel() {
        InterfaceC5597e0<AffiliatesTravelerShopDetailsRequestInput> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._affiliatesTravelerShopDetailsRequestInput = interfaceC5597e0M25784a;
        this.affiliatesTravelerShopDetailsRequestInput = interfaceC5597e0M25784a;
        InterfaceC5597e0<AffiliatesTravelerCollectionDetailsRequestInput> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._affiliateTravellerCollectionDetailsRequestInput = interfaceC5597e0M25784a2;
        this.affiliateTravellerCollectionDetailsRequestInput = interfaceC5597e0M25784a2;
        InterfaceC5597e0<VideoExperienceCarousalRequestInput> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        this._videoExperienceRequestInput = interfaceC5597e0M25784a3;
        this.videoExperienceRequestInput = interfaceC5597e0M25784a3;
        InterfaceC5597e0<AffiliatesCuratedTripRequestInput> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this._curatedTripRequestInput = interfaceC5597e0M25784a4;
        this.curatedTripRequestInput = interfaceC5597e0M25784a4;
    }

    private final void setAffiliateCuratedTripRequestInput(String shopName, String curatedTripHandle) {
        InterfaceC5597e0<AffiliatesCuratedTripRequestInput> interfaceC5597e0 = this._curatedTripRequestInput;
        AffiliatesCuratedTripRequestInput affiliatesCuratedTripRequestInput = null;
        if (curatedTripHandle != null && shopName != null) {
            affiliatesCuratedTripRequestInput = new AffiliatesCuratedTripRequestInput(shopName, curatedTripHandle);
        }
        interfaceC5597e0.setValue(affiliatesCuratedTripRequestInput);
    }

    private final void setAffiliateTravellerCollectionDetailsRequestInput(String shopName, String collectionName) {
        InterfaceC5597e0<AffiliatesTravelerCollectionDetailsRequestInput> interfaceC5597e0 = this._affiliateTravellerCollectionDetailsRequestInput;
        AffiliatesTravelerCollectionDetailsRequestInput affiliatesTravelerCollectionDetailsRequestInput = null;
        if (collectionName != null && shopName != null) {
            affiliatesTravelerCollectionDetailsRequestInput = new AffiliatesTravelerCollectionDetailsRequestInput(collectionName, shopName);
        }
        interfaceC5597e0.setValue(affiliatesTravelerCollectionDetailsRequestInput);
    }

    private final void setAffiliatesTravelerShopDetailsRequestInput(String shopName) {
        this._affiliatesTravelerShopDetailsRequestInput.setValue(shopName != null ? new AffiliatesTravelerShopDetailsRequestInput(shopName) : null);
    }

    private final void setVideoExperienceRequestInput(String shopName, String videoId) {
        InterfaceC5597e0<VideoExperienceCarousalRequestInput> interfaceC5597e0 = this._videoExperienceRequestInput;
        VideoExperienceCarousalRequestInput videoExperienceCarousalRequestInput = null;
        if (videoId != null && shopName != null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            videoExperienceCarousalRequestInput = new VideoExperienceCarousalRequestInput(companion.m146518b(shopName), null, null, i05.f192663i, "1", companion.m146518b(videoId), 6, null);
        }
        interfaceC5597e0.setValue(videoExperienceCarousalRequestInput);
    }

    @NotNull
    public final InterfaceC5625s0<AffiliatesTravelerCollectionDetailsRequestInput> getAffiliateTravellerCollectionDetailsRequestInput() {
        return this.affiliateTravellerCollectionDetailsRequestInput;
    }

    @NotNull
    public final InterfaceC5625s0<AffiliatesTravelerShopDetailsRequestInput> getAffiliatesTravelerShopDetailsRequestInput() {
        return this.affiliatesTravelerShopDetailsRequestInput;
    }

    @NotNull
    public final InterfaceC5625s0<AffiliatesCuratedTripRequestInput> getCuratedTripRequestInput() {
        return this.curatedTripRequestInput;
    }

    @NotNull
    public final InterfaceC5625s0<VideoExperienceCarousalRequestInput> getVideoExperienceRequestInput() {
        return this.videoExperienceRequestInput;
    }

    public final void processShopDeepLink(String shopName, String collectionName, String videoId, String curatedTripHandle) {
        setAffiliatesTravelerShopDetailsRequestInput(shopName);
        setAffiliateTravellerCollectionDetailsRequestInput(shopName, collectionName);
        setVideoExperienceRequestInput(shopName, videoId);
        setAffiliateCuratedTripRequestInput(shopName, curatedTripHandle);
    }

    public final void resetVideoExperienceRequestInput() {
        this._videoExperienceRequestInput.setValue(null);
    }
}
