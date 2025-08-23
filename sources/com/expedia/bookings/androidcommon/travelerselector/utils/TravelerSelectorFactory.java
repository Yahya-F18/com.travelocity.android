package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.travelerselector.TravelerSelectorFragment;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorInputConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JO\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00100\rH&¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "", "create", "Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment;", "config", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "info", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "tracker", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "onClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TravelerSelectorFactory {

    /* compiled from: TravelerSelectorFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ TravelerSelectorFragment create$default(TravelerSelectorFactory travelerSelectorFactory, TravelerSelectorInputConfig travelerSelectorInputConfig, TravelerSelectionInfo travelerSelectionInfo, TravelerSelectorTracker travelerSelectorTracker, ProductFlavourFeatureConfig productFlavourFeatureConfig, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            if ((i14 & 2) != 0) {
                travelerSelectionInfo = null;
            }
            return travelerSelectorFactory.create(travelerSelectorInputConfig, travelerSelectionInfo, travelerSelectorTracker, productFlavourFeatureConfig, function1);
        }
    }

    @NotNull
    TravelerSelectorFragment create(@NotNull TravelerSelectorInputConfig config, TravelerSelectionInfo info, @NotNull TravelerSelectorTracker tracker, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull Function1<? super TravelerSelectionInfo, Unit> onClick);
}
