package com.expedia.bookings.storefront.sponsoredcontent.marquee;

import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.androidcommon.uilistitem.MarqueeItem;
import com.expedia.bookings.androidcommon.uilistitem.MarqueeQueryParams;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MarqueeItemFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactoryImpl;", "Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "privacyTrackingAllowedProvider", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;)V", "marqueeRepositionFeatureGateEnabled", "", "getMarqueeRepositionFeatureGateEnabled", "()Z", "marqueeRepositionTest", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "getMarqueeRepositionTest", "()Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "clickHandlingFeatureGate", "getClickHandlingFeatureGate", "createMarqueeItem", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "addingForOriginalPosition", "fromTemplateApi", "isVideoPlacement", "createMarqueeItemInternal", "createVideoMarqueeItem", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MarqueeItemFactoryImpl implements MarqueeItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public MarqueeItemFactoryImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(privacyTrackingAllowedProvider, "privacyTrackingAllowedProvider");
        this.tnLEvaluator = tnLEvaluator;
        this.privacyTrackingAllowedProvider = privacyTrackingAllowedProvider;
    }

    private final StorefrontItem createMarqueeItemInternal() {
        return new MarqueeItem(new MarqueeQueryParams("App.LaunchScreen", Constants.MARQUEE_SPONSORED_CONTENT_ID, TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.MESO_CONSENT_TRACKING_VARIANT1, false, 2, null) && this.privacyTrackingAllowedProvider.getIsAllowed(), null, 8, null), UIListItemIds.MARQUEE_CARD, getMarqueeRepositionFeatureGateEnabled() && (EvaluationDataExtensionsKt.isControl(getMarqueeRepositionTest()) || EvaluationDataExtensionsKt.isVariantOne(getMarqueeRepositionTest())), getClickHandlingFeatureGate(), false, 16, null);
    }

    private final StorefrontItem createVideoMarqueeItem() {
        boolean z14 = false;
        if (TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.MESO_CONSENT_TRACKING_VARIANT1, false, 2, null) && this.privacyTrackingAllowedProvider.getIsAllowed()) {
            z14 = true;
        }
        return new MarqueeItem(new MarqueeQueryParams("App.LaunchScreen", Constants.MARQUEE_VIDEO_SPONSORED_CONTENT_ID, z14, Constants.MARQUEE_VIDEO_VARIANT_TYPE), UIListItemIds.MARQUEE_CARD_VIDEO, true, getClickHandlingFeatureGate(), true);
    }

    private final boolean getClickHandlingFeatureGate() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.MESO_WEBVIEW_HANDLING_CHANGE_FEATURE_GATE, true);
    }

    private final boolean getMarqueeRepositionFeatureGateEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.MESO_HOME_MARQUEE_AD_POSITION_FEATURE_GATE, true);
    }

    private final EvaluationData getMarqueeRepositionTest() {
        return this.tnLEvaluator.getEvaluationData(TnLMVTValue.MESO_HOME_MARQUEE_AD_POSITION_TEST, true);
    }

    @Override // com.expedia.bookings.storefront.sponsoredcontent.marquee.MarqueeItemFactory
    public StorefrontItem createMarqueeItem(boolean addingForOriginalPosition, boolean fromTemplateApi, boolean isVideoPlacement) {
        boolean z14 = getMarqueeRepositionFeatureGateEnabled() && (EvaluationDataExtensionsKt.isVariantOne(getMarqueeRepositionTest()) || EvaluationDataExtensionsKt.isVariantTwo(getMarqueeRepositionTest()));
        if (isVideoPlacement) {
            return createVideoMarqueeItem();
        }
        if (fromTemplateApi || addingForOriginalPosition != z14) {
            return createMarqueeItemInternal();
        }
        return null;
    }
}
