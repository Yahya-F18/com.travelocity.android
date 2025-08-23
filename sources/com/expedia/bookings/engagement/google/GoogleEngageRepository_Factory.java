package com.expedia.bookings.engagement.google;

import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.destination.DestinationTravelGuideRemoteDataSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageRepository_Factory implements InterfaceC86007c<GoogleEngageRepository> {
    private final InterfaceC83974a<DestinationTravelGuideRemoteDataSource> destinationTravelGuideRemoteDataSourceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<GoogleEngageMapper> googleEngageMapperProvider;
    private final InterfaceC83974a<GoogleEngageImageInformationRetriever> imageInformationRetrieverProvider;
    private final InterfaceC83974a<GoogleEngageSourceAttacher> sourceAttacherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public GoogleEngageRepository_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<GoogleEngageMapper> interfaceC83974a3, InterfaceC83974a<DestinationTravelGuideRemoteDataSource> interfaceC83974a4, InterfaceC83974a<UriProvider> interfaceC83974a5, InterfaceC83974a<GoogleEngageImageInformationRetriever> interfaceC83974a6, InterfaceC83974a<GoogleEngageSourceAttacher> interfaceC83974a7) {
        this.stringSourceProvider = interfaceC83974a;
        this.endPointProvider = interfaceC83974a2;
        this.googleEngageMapperProvider = interfaceC83974a3;
        this.destinationTravelGuideRemoteDataSourceProvider = interfaceC83974a4;
        this.uriProvider = interfaceC83974a5;
        this.imageInformationRetrieverProvider = interfaceC83974a6;
        this.sourceAttacherProvider = interfaceC83974a7;
    }

    public static GoogleEngageRepository_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<GoogleEngageMapper> interfaceC83974a3, InterfaceC83974a<DestinationTravelGuideRemoteDataSource> interfaceC83974a4, InterfaceC83974a<UriProvider> interfaceC83974a5, InterfaceC83974a<GoogleEngageImageInformationRetriever> interfaceC83974a6, InterfaceC83974a<GoogleEngageSourceAttacher> interfaceC83974a7) {
        return new GoogleEngageRepository_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static GoogleEngageRepository newInstance(StringSource stringSource, EndpointProviderInterface endpointProviderInterface, GoogleEngageMapper googleEngageMapper, DestinationTravelGuideRemoteDataSource destinationTravelGuideRemoteDataSource, UriProvider uriProvider, GoogleEngageImageInformationRetriever googleEngageImageInformationRetriever, GoogleEngageSourceAttacher googleEngageSourceAttacher) {
        return new GoogleEngageRepository(stringSource, endpointProviderInterface, googleEngageMapper, destinationTravelGuideRemoteDataSource, uriProvider, googleEngageImageInformationRetriever, googleEngageSourceAttacher);
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngageRepository get() {
        return newInstance(this.stringSourceProvider.get(), this.endPointProvider.get(), this.googleEngageMapperProvider.get(), this.destinationTravelGuideRemoteDataSourceProvider.get(), this.uriProvider.get(), this.imageInformationRetrieverProvider.get(), this.sourceAttacherProvider.get());
    }
}
