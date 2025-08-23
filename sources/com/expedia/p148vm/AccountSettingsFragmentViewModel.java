package com.expedia.p148vm;

import com.expedia.bookings.account.AppThemeSelectorViewModel;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountSettingsFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/vm/AccountSettingsFragmentViewModel;", "", "appThemeSelectorViewModel", "Lcom/expedia/bookings/account/AppThemeSelectorViewModel;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "flavorConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Lcom/expedia/bookings/account/AppThemeSelectorViewModel;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "getAppThemeSelectorViewModel", "()Lcom/expedia/bookings/account/AppThemeSelectorViewModel;", IconElement.JSON_PROPERTY_ICON, "", "getIcon", "()I", "shouldShowOneKeyPreAnnouncementBanner", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AccountSettingsFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final AppThemeSelectorViewModel appThemeSelectorViewModel;

    @NotNull
    private final ProductFlavourFeatureConfig flavorConfig;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    public AccountSettingsFragmentViewModel(@NotNull AppThemeSelectorViewModel appThemeSelectorViewModel, @NotNull TnLEvaluator tnlEvaluator, @NotNull ProductFlavourFeatureConfig flavorConfig, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(appThemeSelectorViewModel, "appThemeSelectorViewModel");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(flavorConfig, "flavorConfig");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.appThemeSelectorViewModel = appThemeSelectorViewModel;
        this.tnlEvaluator = tnlEvaluator;
        this.flavorConfig = flavorConfig;
        this.pointOfSaleSource = pointOfSaleSource;
    }

    @NotNull
    public final AppThemeSelectorViewModel getAppThemeSelectorViewModel() {
        return this.appThemeSelectorViewModel;
    }

    public final int getIcon() {
        return this.flavorConfig.getPOSSpecificBrandLogo(this.pointOfSaleSource.getPointOfSale().getPointOfSaleId());
    }

    public final boolean shouldShowOneKeyPreAnnouncementBanner() {
        return this.tnlEvaluator.isVariant(TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER, true);
    }
}
