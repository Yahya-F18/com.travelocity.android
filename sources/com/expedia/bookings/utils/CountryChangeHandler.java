package com.expedia.bookings.utils;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.SettingUtilsWrapper;
import com.expedia.bookings.itin.utils.PrivateDataUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CountryChangeHandler.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/utils/CountryChangeHandler;", "", "privateDataUtil", "Lcom/expedia/bookings/itin/utils/PrivateDataUtil;", "posHelper", "Lcom/expedia/bookings/utils/PointOfSaleHelper;", "settingUtilsWrapper", "Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;", "<init>", "(Lcom/expedia/bookings/itin/utils/PrivateDataUtil;Lcom/expedia/bookings/utils/PointOfSaleHelper;Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;)V", "countryChanged", "", "pointOfSaleId", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CountryChangeHandler {
    public static final int $stable = SettingUtilsWrapper.$stable;

    @NotNull
    private final PointOfSaleHelper posHelper;

    @NotNull
    private final PrivateDataUtil privateDataUtil;

    @NotNull
    private final SettingUtilsWrapper settingUtilsWrapper;

    public CountryChangeHandler(@NotNull PrivateDataUtil privateDataUtil, @NotNull PointOfSaleHelper posHelper, @NotNull SettingUtilsWrapper settingUtilsWrapper) {
        Intrinsics.checkNotNullParameter(privateDataUtil, "privateDataUtil");
        Intrinsics.checkNotNullParameter(posHelper, "posHelper");
        Intrinsics.checkNotNullParameter(settingUtilsWrapper, "settingUtilsWrapper");
        this.privateDataUtil = privateDataUtil;
        this.posHelper = posHelper;
        this.settingUtilsWrapper = settingUtilsWrapper;
    }

    public final void countryChanged(int pointOfSaleId) {
        this.settingUtilsWrapper.save(C9869R.string.PointOfSaleKey, String.valueOf(pointOfSaleId));
        this.privateDataUtil.clear();
        this.posHelper.onPointOfSaleChanged();
    }
}
