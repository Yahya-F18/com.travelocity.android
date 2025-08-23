package com.expedia.bookings.notification;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.bookings.androidcommon.utils.BrandSpecificImages;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotifierProvider_Factory implements InterfaceC86007c<NotifierProvider> {
    private final InterfaceC83974a<BrandSpecificImages> brandSpecificImagesProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<TripsDeepLinkGenerator> deepLinkGeneratorProvider;
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<android.app.NotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<Resources> resourcesProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public NotifierProvider_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGIntentFactory> interfaceC83974a2, InterfaceC83974a<TripsDeepLinkGenerator> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<android.app.NotificationManager> interfaceC83974a5, InterfaceC83974a<Resources> interfaceC83974a6, InterfaceC83974a<BrandSpecificImages> interfaceC83974a7) {
        this.contextProvider = interfaceC83974a;
        this.intentFactoryProvider = interfaceC83974a2;
        this.deepLinkGeneratorProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.notificationManagerProvider = interfaceC83974a5;
        this.resourcesProvider = interfaceC83974a6;
        this.brandSpecificImagesProvider = interfaceC83974a7;
    }

    public static NotifierProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGIntentFactory> interfaceC83974a2, InterfaceC83974a<TripsDeepLinkGenerator> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<android.app.NotificationManager> interfaceC83974a5, InterfaceC83974a<Resources> interfaceC83974a6, InterfaceC83974a<BrandSpecificImages> interfaceC83974a7) {
        return new NotifierProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static NotifierProvider newInstance(Context context, EGIntentFactory eGIntentFactory, TripsDeepLinkGenerator tripsDeepLinkGenerator, StringSource stringSource, android.app.NotificationManager notificationManager, Resources resources, BrandSpecificImages brandSpecificImages) {
        return new NotifierProvider(context, eGIntentFactory, tripsDeepLinkGenerator, stringSource, notificationManager, resources, brandSpecificImages);
    }

    @Override // xt3.InterfaceC83974a
    public NotifierProvider get() {
        return newInstance(this.contextProvider.get(), this.intentFactoryProvider.get(), this.deepLinkGeneratorProvider.get(), this.stringSourceProvider.get(), this.notificationManagerProvider.get(), this.resourcesProvider.get(), this.brandSpecificImagesProvider.get());
    }
}
