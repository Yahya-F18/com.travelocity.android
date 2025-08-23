package com.expedia.hotels.utils;

import com.expedia.bookings.apollographql.type.ExposureInput;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ExposureInputs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelExposureInputs.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fJ\u0016\u0010\r\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0016\u0010\u000e\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0016\u0010\u000f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0016\u0010\u0010\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0016\u0010\u0011\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0016\u0010\u0012\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0016\u0010\u0013\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0016\u0010\u0014\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelExposureInputs;", "Lcom/expedia/bookings/utils/ExposureInputs;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getExposureInputs", "", "Lcom/expedia/bookings/apollographql/type/ExposureInput;", "addSharedUIUnits", "", "abacusOverrides", "", "addNoCreditCardTestOverride", "addFranceHISTestOverride", "addBEXHISTestOverride", "addFranceBreakfastWifiTestOverride", "addHotelSearchOptionsOverride", "addClickstreamTrackingPOCOverride", "addHybridWebCheckoutOverride", "addOneKeyLoyaltyBannerOverride", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelExposureInputs implements ExposureInputs {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public HotelExposureInputs(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    private final void addBEXHISTestOverride(List<ExposureInput> abacusOverrides) {
        abacusOverrides.add(createAbTestOverride(Constants.HOTEL_BEX_HIS_TEST_OVERRIDE_ID, true));
    }

    private final void addClickstreamTrackingPOCOverride(List<ExposureInput> abacusOverrides) {
        abacusOverrides.add(createAbTestOverride("43695", true));
    }

    private final void addFranceBreakfastWifiTestOverride(List<ExposureInput> abacusOverrides) {
        abacusOverrides.add(createAbTestOverride(Constants.HOTEL_FR_BREAKFAST_WIFI_TEST_OVERRIDE_ID, true));
    }

    private final void addFranceHISTestOverride(List<ExposureInput> abacusOverrides) {
        abacusOverrides.add(createAbTestOverride(Constants.HOTEL_BEX_HIS_FR_TEST_OVERRIDE_ID, true));
    }

    private final void addHotelSearchOptionsOverride(List<ExposureInput> abacusOverrides) {
        abacusOverrides.add(createAbTestOverride("33771", true));
    }

    private final void addHybridWebCheckoutOverride(List<ExposureInput> abacusOverrides) {
        if (TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.HYBRID_CHECKOUT, false, 2, null)) {
            abacusOverrides.add(createAbTestOverride("53730", true));
            abacusOverrides.add(createAbTestOverride("53731", true));
            abacusOverrides.add(createAbTestOverride("47882", true));
        }
    }

    private final void addNoCreditCardTestOverride(List<ExposureInput> abacusOverrides) {
        abacusOverrides.add(createAbTestOverride(Constants.HOTEL_NO_CREDIT_CARD_TEST_OVERRIDE_ID, true));
    }

    private final void addOneKeyLoyaltyBannerOverride(List<ExposureInput> abacusOverrides) {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
            abacusOverrides.add(createAbTestOverride("45649", true));
        }
    }

    public final void addSharedUIUnits(@NotNull List<ExposureInput> abacusOverrides) {
        Intrinsics.checkNotNullParameter(abacusOverrides, "abacusOverrides");
        abacusOverrides.add(createAbTestOverride(Constants.HOTEL_RETURN_SHARED_UI_UNITS_OVERRIDE_ID, true));
    }

    @Override // com.expedia.bookings.utils.ExposureInputs
    @NotNull
    public ExposureInput createAbTestOverride(@NotNull ABTest aBTest, @NotNull ABTestEvaluator aBTestEvaluator) {
        return ExposureInputs.DefaultImpls.createAbTestOverride(this, aBTest, aBTestEvaluator);
    }

    @Override // com.expedia.bookings.utils.ExposureInputs
    @NotNull
    public List<ExposureInput> getExposureInputs() {
        ArrayList arrayList = new ArrayList();
        addNoCreditCardTestOverride(arrayList);
        addFranceHISTestOverride(arrayList);
        addFranceBreakfastWifiTestOverride(arrayList);
        addHotelSearchOptionsOverride(arrayList);
        addBEXHISTestOverride(arrayList);
        addClickstreamTrackingPOCOverride(arrayList);
        addOneKeyLoyaltyBannerOverride(arrayList);
        addHybridWebCheckoutOverride(arrayList);
        return arrayList;
    }

    @Override // com.expedia.bookings.utils.ExposureInputs
    @NotNull
    public ExposureInput createAbTestOverride(@NotNull String str, int i14) {
        return ExposureInputs.DefaultImpls.createAbTestOverride(this, str, i14);
    }

    @Override // com.expedia.bookings.utils.ExposureInputs
    @NotNull
    public ExposureInput createAbTestOverride(@NotNull String str, boolean z14) {
        return ExposureInputs.DefaultImpls.createAbTestOverride(this, str, z14);
    }
}
