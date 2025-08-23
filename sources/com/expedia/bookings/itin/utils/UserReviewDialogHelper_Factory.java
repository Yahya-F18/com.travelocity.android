package com.expedia.bookings.itin.utils;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.utils.AppLaunchCounter;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserReviewDialogHelper_Factory implements InterfaceC86007c<UserReviewDialogHelper> {
    private final InterfaceC83974a<AppLaunchCounter> appLaunchCounterProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<StringSource> stringProvider;

    public UserReviewDialogHelper_Factory(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<AppLaunchCounter> interfaceC83974a4, InterfaceC83974a<FeatureSource> interfaceC83974a5) {
        this.sharedPreferencesProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
        this.stringProvider = interfaceC83974a3;
        this.appLaunchCounterProvider = interfaceC83974a4;
        this.featureSourceProvider = interfaceC83974a5;
    }

    public static UserReviewDialogHelper_Factory create(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<AppLaunchCounter> interfaceC83974a4, InterfaceC83974a<FeatureSource> interfaceC83974a5) {
        return new UserReviewDialogHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static UserReviewDialogHelper newInstance(SharedPreferences sharedPreferences, DateTimeSource dateTimeSource, StringSource stringSource, AppLaunchCounter appLaunchCounter, FeatureSource featureSource) {
        return new UserReviewDialogHelper(sharedPreferences, dateTimeSource, stringSource, appLaunchCounter, featureSource);
    }

    @Override // xt3.InterfaceC83974a
    public UserReviewDialogHelper get() {
        return newInstance(this.sharedPreferencesProvider.get(), this.dateTimeSourceProvider.get(), this.stringProvider.get(), this.appLaunchCounterProvider.get(), this.featureSourceProvider.get());
    }
}
