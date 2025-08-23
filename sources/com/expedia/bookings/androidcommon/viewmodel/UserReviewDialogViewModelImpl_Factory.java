package com.expedia.bookings.androidcommon.viewmodel;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.tracking.AppReviewTracking;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UserReviewDialogViewModelImpl_Factory implements InterfaceC86007c<UserReviewDialogViewModelImpl> {
    private final InterfaceC83974a<AppReviewTracking> appReviewTrackingProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<String> packageNameProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<StringSource> stringProvider;

    public UserReviewDialogViewModelImpl_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4, InterfaceC83974a<AppReviewTracking> interfaceC83974a5, InterfaceC83974a<EGIntentFactory> interfaceC83974a6) {
        this.packageNameProvider = interfaceC83974a;
        this.sharedPreferencesProvider = interfaceC83974a2;
        this.stringProvider = interfaceC83974a3;
        this.dateTimeSourceProvider = interfaceC83974a4;
        this.appReviewTrackingProvider = interfaceC83974a5;
        this.intentFactoryProvider = interfaceC83974a6;
    }

    public static UserReviewDialogViewModelImpl_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4, InterfaceC83974a<AppReviewTracking> interfaceC83974a5, InterfaceC83974a<EGIntentFactory> interfaceC83974a6) {
        return new UserReviewDialogViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static UserReviewDialogViewModelImpl newInstance(String str, SharedPreferences sharedPreferences, StringSource stringSource, DateTimeSource dateTimeSource, AppReviewTracking appReviewTracking, EGIntentFactory eGIntentFactory) {
        return new UserReviewDialogViewModelImpl(str, sharedPreferences, stringSource, dateTimeSource, appReviewTracking, eGIntentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public UserReviewDialogViewModelImpl get() {
        return newInstance(this.packageNameProvider.get(), this.sharedPreferencesProvider.get(), this.stringProvider.get(), this.dateTimeSourceProvider.get(), this.appReviewTrackingProvider.get(), this.intentFactoryProvider.get());
    }
}
