package com.expedia.bookings.engagement.google.images;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageImageInformationRetriever_Factory implements InterfaceC86007c<GoogleEngageImageInformationRetriever> {
    private final InterfaceC83974a<GoogleEngageImageDownloader> googleEngageImageDownloaderProvider;
    private final InterfaceC83974a<GoogleEngageTelemetry> googleEngageTelemetryProvider;

    public GoogleEngageImageInformationRetriever_Factory(InterfaceC83974a<GoogleEngageImageDownloader> interfaceC83974a, InterfaceC83974a<GoogleEngageTelemetry> interfaceC83974a2) {
        this.googleEngageImageDownloaderProvider = interfaceC83974a;
        this.googleEngageTelemetryProvider = interfaceC83974a2;
    }

    public static GoogleEngageImageInformationRetriever_Factory create(InterfaceC83974a<GoogleEngageImageDownloader> interfaceC83974a, InterfaceC83974a<GoogleEngageTelemetry> interfaceC83974a2) {
        return new GoogleEngageImageInformationRetriever_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static GoogleEngageImageInformationRetriever newInstance(GoogleEngageImageDownloader googleEngageImageDownloader, GoogleEngageTelemetry googleEngageTelemetry) {
        return new GoogleEngageImageInformationRetriever(googleEngageImageDownloader, googleEngageTelemetry);
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngageImageInformationRetriever get() {
        return newInstance(this.googleEngageImageDownloaderProvider.get(), this.googleEngageTelemetryProvider.get());
    }
}
