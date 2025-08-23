package com.p063eg.clickstream.dagger.components;

import android.content.Context;
import android.net.NetworkRequest;
import com.google.gson.C19427e;
import com.p063eg.clickstream.ApplicationDataProvider;
import com.p063eg.clickstream.CachedEventPublisher;
import com.p063eg.clickstream.CachedEventPublisher_Factory;
import com.p063eg.clickstream.CachedWorkRequester;
import com.p063eg.clickstream.CachedWorkRequester_Factory;
import com.p063eg.clickstream.CachedWorkerDelegate;
import com.p063eg.clickstream.Clickstream;
import com.p063eg.clickstream.ClickstreamApplicationDataProvider;
import com.p063eg.clickstream.ClickstreamPayloadFactory;
import com.p063eg.clickstream.ClickstreamPayloadFactory2;
import com.p063eg.clickstream.ClickstreamPayloadFactory_Factory;
import com.p063eg.clickstream.ClickstreamTracker;
import com.p063eg.clickstream.DataCaptureTracker;
import com.p063eg.clickstream.JsonMerger;
import com.p063eg.clickstream.android.AndroidSdkDataProvider;
import com.p063eg.clickstream.android.AndroidSdkDataProvider_Factory;
import com.p063eg.clickstream.android.ApplicationLifecycleEventProcessor;
import com.p063eg.clickstream.android.ApplicationLifecycleEventProcessor_LifecycleTracker_Factory;
import com.p063eg.clickstream.android.ClickstreamApi;
import com.p063eg.clickstream.android.ClickstreamWebViewClient;
import com.p063eg.clickstream.android.ClickstreamWebviewDecorator;
import com.p063eg.clickstream.android.ConnectivityObserver;
import com.p063eg.clickstream.android.EventManagerApi;
import com.p063eg.clickstream.api.DeviceContextProvider;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.dagger.components.ClickstreamComponent;
import com.p063eg.clickstream.dagger.modules.C8965x9b133439;
import com.p063eg.clickstream.dagger.modules.C8966x36dc6719;
import com.p063eg.clickstream.dagger.modules.C8967x8f80f94d;
import com.p063eg.clickstream.dagger.modules.C8968xb2660a09;
import com.p063eg.clickstream.dagger.modules.C8969x2556033d;
import com.p063eg.clickstream.dagger.modules.C8970xee2b321d;
import com.p063eg.clickstream.dagger.modules.C8971xb2ff2cd8;
import com.p063eg.clickstream.dagger.modules.C8972xd27e254f;
import com.p063eg.clickstream.dagger.modules.C8973x8369abb;
import com.p063eg.clickstream.dagger.modules.C8974x4f634c0e;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_CachedWorkerDelegateFactory;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_ClickstreamFactory;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_ClickstreamWebViewClientFactory;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_ClickstreamWebviewDecoratorFactory;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_DateTimeSourceFactory;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_DelayFactory;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_DeviceIdContextProviderFactory;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_LifecycleTrackerFactory;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_RetriesFactory;
import com.p063eg.clickstream.dagger.modules.ClickstreamModule_ScopeFactory;
import com.p063eg.clickstream.dagger.modules.NetworkingModule;
import com.p063eg.clickstream.dagger.modules.NetworkingModule_ClickstreamApiFactory;
import com.p063eg.clickstream.dagger.modules.NetworkingModule_EventManagerApiFactory;
import com.p063eg.clickstream.dagger.modules.NetworkingModule_EventManagerRetrofitFactory;
import com.p063eg.clickstream.dagger.modules.NetworkingModule_EventValidatorFactory;
import com.p063eg.clickstream.dagger.modules.NetworkingModule_GsonFactory;
import com.p063eg.clickstream.dagger.modules.NetworkingModule_RetrofitFactory;
import com.p063eg.clickstream.dagger.modules.StorageModule;
import com.p063eg.clickstream.dagger.modules.StorageModule_PersistentStorageFactory;
import com.p063eg.clickstream.dagger.modules.TransportModule;
import com.p063eg.clickstream.debugger.DefaultEventValidator;
import com.p063eg.clickstream.debugger.DefaultEventValidator_Factory;
import com.p063eg.clickstream.debugger.EventValidator;
import com.p063eg.clickstream.event.AppBackgroundEvent;
import com.p063eg.clickstream.event.AppBackgroundEvent_Builder_Factory;
import com.p063eg.clickstream.event.AppClosedEvent;
import com.p063eg.clickstream.event.AppClosedEvent_Builder_Factory;
import com.p063eg.clickstream.event.AppForegroundEvent;
import com.p063eg.clickstream.event.AppForegroundEvent_Builder_Factory;
import com.p063eg.clickstream.event.AppOpenEvent;
import com.p063eg.clickstream.event.AppOpenEvent_Builder_Factory;
import com.p063eg.clickstream.event.DataCaptureEvent;
import com.p063eg.clickstream.event_merger.EventMerger;
import com.p063eg.clickstream.serde.Packer;
import com.p063eg.clickstream.storage.Persistence;
import com.p063eg.clickstream.time.DateTimeProvider_Factory;
import com.p063eg.clickstream.time.DateTimeSource;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.C86006b;
import yr3.C86008d;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class DaggerClickstreamComponent {

    public static final class ClickstreamComponentImpl implements ClickstreamComponent {
        private InterfaceC83974a<DateTimeSource> DateTimeSourceProvider;
        private InterfaceC83974a<Context> androidApplicationContextProvider;
        private InterfaceC83974a<AndroidSdkDataProvider> androidSdkDataProvider;
        private InterfaceC83974a<ApplicationDataProvider> applicationDataProvider;
        private InterfaceC83974a<AppOpenEvent.Builder> builderProvider;
        private InterfaceC83974a<AppClosedEvent.Builder> builderProvider2;
        private InterfaceC83974a<AppForegroundEvent.Builder> builderProvider3;
        private InterfaceC83974a<AppBackgroundEvent.Builder> builderProvider4;
        private InterfaceC83974a<CachedEventPublisher> cachedEventPublisherProvider;
        private InterfaceC83974a<CachedWorkRequester> cachedWorkRequesterProvider;
        private InterfaceC83974a<CachedWorkerDelegate> cachedWorkerDelegateProvider;
        private InterfaceC83974a<ClickstreamApi> clickstreamApiProvider;
        private InterfaceC83974a<ClickstreamApplicationDataProvider> clickstreamApplicationDataProvider;
        private final ClickstreamComponentImpl clickstreamComponentImpl;

        /* renamed from: clickstreamPayloadFactory$clickstream_sdk_android_releaseProvider */
        private InterfaceC83974a<ClickstreamPayloadFactory2> f44583x3fd2efac;
        private InterfaceC83974a<ClickstreamPayloadFactory> clickstreamPayloadFactoryProvider;
        private InterfaceC83974a<Clickstream> clickstreamProvider;
        private InterfaceC83974a<ClickstreamTracker> clickstreamTracker$clickstream_sdk_android_releaseProvider;
        private InterfaceC83974a<ClickstreamWebViewClient> clickstreamWebViewClientProvider;
        private InterfaceC83974a<ClickstreamWebviewDecorator> clickstreamWebviewDecoratorProvider;
        private InterfaceC83974a<DefaultEventValidator> defaultEventValidatorProvider;
        private InterfaceC83974a<Long> delayProvider;
        private InterfaceC83974a<DeviceContextProvider> deviceIdContextProvider;
        private InterfaceC83974a<EventManagerApi> eventManagerApiProvider;
        private InterfaceC83974a<Retrofit> eventManagerRetrofitProvider;
        private InterfaceC83974a<EventMerger> eventMerger$clickstream_sdk_android_releaseProvider;
        private InterfaceC83974a<Packer> eventPacker$clickstream_sdk_android_releaseProvider;
        private InterfaceC83974a<EventValidator> eventValidatorProvider;
        private InterfaceC83974a<C19427e> gsonProvider;
        private InterfaceC83974a<ApplicationLifecycleEventProcessor.LifecycleTracker> lifecycleTrackerProvider;
        private InterfaceC83974a<ApplicationLifecycleEventProcessor> lifecycleTrackerProvider2;
        private InterfaceC83974a<OkHttpClient> okHttpClientProvider;
        private InterfaceC83974a<Persistence<Long, String>> persistentStorageProvider;

        /* renamed from: provideCachedEventPublisher$clickstream_sdk_android_releaseProvider */
        private InterfaceC83974a<EventPublisher> f44584x9e0706d;

        /* renamed from: provideConnectivityObserver$clickstream_sdk_android_releaseProvider */
        private InterfaceC83974a<ConnectivityObserver> f44585xda4086d6;
        private InterfaceC83974a<NetworkRequest> provideNetworkRequest$clickstream_sdk_android_releaseProvider;
        private InterfaceC83974a<Integer> retriesProvider;
        private InterfaceC83974a<Retrofit> retrofitProvider;
        private InterfaceC83974a<JsonMerger> schemaMerger$clickstream_sdk_android_releaseProvider;
        private InterfaceC83974a<InterfaceC84103o0> scopeProvider;
        private InterfaceC83974a<String> subdomainProvider;
        private final TransportModule transportModule;

        private DataCaptureEvent.Builder dataCaptureEventBuilder() {
            return C8970xee2b321d.externalEventBuilder$clickstream_sdk_android_release(this.transportModule, this.f44584x9e0706d.get(), this.DateTimeSourceProvider.get());
        }

        private void initialize(ClickstreamModule clickstreamModule, TransportModule transportModule, NetworkingModule networkingModule, StorageModule storageModule, ApplicationDataProvider applicationDataProvider, ClickstreamApplicationDataProvider clickstreamApplicationDataProvider, String str, Context context, OkHttpClient okHttpClient) {
            this.subdomainProvider = C86008d.m270113a(str);
            this.okHttpClientProvider = C86008d.m270113a(okHttpClient);
            InterfaceC83974a<C19427e> interfaceC83974aM270110c = C86006b.m270110c(NetworkingModule_GsonFactory.create(networkingModule));
            this.gsonProvider = interfaceC83974aM270110c;
            InterfaceC83974a<Retrofit> interfaceC83974aM270110c2 = C86006b.m270110c(NetworkingModule_RetrofitFactory.create(networkingModule, this.subdomainProvider, this.okHttpClientProvider, interfaceC83974aM270110c));
            this.retrofitProvider = interfaceC83974aM270110c2;
            this.clickstreamApiProvider = C86006b.m270110c(NetworkingModule_ClickstreamApiFactory.create(networkingModule, interfaceC83974aM270110c2));
            InterfaceC86007c interfaceC86007cM270113a = C86008d.m270113a(context);
            this.androidApplicationContextProvider = interfaceC86007cM270113a;
            this.persistentStorageProvider = C86006b.m270110c(StorageModule_PersistentStorageFactory.create(storageModule, interfaceC86007cM270113a));
            this.scopeProvider = C86006b.m270110c(ClickstreamModule_ScopeFactory.create(clickstreamModule));
            this.retriesProvider = C86006b.m270110c(ClickstreamModule_RetriesFactory.create(clickstreamModule));
            this.delayProvider = C86006b.m270110c(ClickstreamModule_DelayFactory.create(clickstreamModule));
            InterfaceC83974a<CachedWorkerDelegate> interfaceC83974aM270110c3 = C86006b.m270110c(ClickstreamModule_CachedWorkerDelegateFactory.create(clickstreamModule, this.clickstreamApiProvider, this.persistentStorageProvider, this.gsonProvider));
            this.cachedWorkerDelegateProvider = interfaceC83974aM270110c3;
            this.clickstreamProvider = C86006b.m270110c(ClickstreamModule_ClickstreamFactory.create(clickstreamModule, this.persistentStorageProvider, this.androidApplicationContextProvider, interfaceC83974aM270110c3));
            InterfaceC83974a<Retrofit> interfaceC83974aM270110c4 = C86006b.m270110c(NetworkingModule_EventManagerRetrofitFactory.create(networkingModule, this.okHttpClientProvider, this.gsonProvider));
            this.eventManagerRetrofitProvider = interfaceC83974aM270110c4;
            InterfaceC83974a<EventManagerApi> interfaceC83974aM270110c5 = C86006b.m270110c(NetworkingModule_EventManagerApiFactory.create(networkingModule, interfaceC83974aM270110c4));
            this.eventManagerApiProvider = interfaceC83974aM270110c5;
            DefaultEventValidator_Factory defaultEventValidator_FactoryCreate = DefaultEventValidator_Factory.create(interfaceC83974aM270110c5);
            this.defaultEventValidatorProvider = defaultEventValidator_FactoryCreate;
            this.eventValidatorProvider = C86006b.m270110c(NetworkingModule_EventValidatorFactory.create(networkingModule, defaultEventValidator_FactoryCreate));
            this.DateTimeSourceProvider = C86006b.m270110c(ClickstreamModule_DateTimeSourceFactory.create(clickstreamModule, DateTimeProvider_Factory.create()));
            this.cachedWorkRequesterProvider = CachedWorkRequester_Factory.create(this.androidApplicationContextProvider);
            InterfaceC83974a<NetworkRequest> interfaceC83974aM270110c6 = C86006b.m270110c(C8973x8369abb.create(transportModule));
            this.provideNetworkRequest$clickstream_sdk_android_releaseProvider = interfaceC83974aM270110c6;
            InterfaceC83974a<ConnectivityObserver> interfaceC83974aM270110c7 = C86006b.m270110c(C8972xd27e254f.create(transportModule, this.androidApplicationContextProvider, interfaceC83974aM270110c6));
            this.f44585xda4086d6 = interfaceC83974aM270110c7;
            CachedEventPublisher_Factory cachedEventPublisher_FactoryCreate = CachedEventPublisher_Factory.create(this.clickstreamApiProvider, this.persistentStorageProvider, this.scopeProvider, this.retriesProvider, this.delayProvider, this.clickstreamProvider, this.gsonProvider, this.eventValidatorProvider, this.DateTimeSourceProvider, this.cachedWorkRequesterProvider, interfaceC83974aM270110c7);
            this.cachedEventPublisherProvider = cachedEventPublisher_FactoryCreate;
            this.f44584x9e0706d = C86006b.m270110c(C8971xb2ff2cd8.create(transportModule, cachedEventPublisher_FactoryCreate));
            this.deviceIdContextProvider = C86006b.m270110c(ClickstreamModule_DeviceIdContextProviderFactory.create(clickstreamModule, this.androidApplicationContextProvider));
            InterfaceC86007c interfaceC86007cM270113a2 = C86008d.m270113a(clickstreamApplicationDataProvider);
            this.clickstreamApplicationDataProvider = interfaceC86007cM270113a2;
            ClickstreamPayloadFactory_Factory clickstreamPayloadFactory_FactoryCreate = ClickstreamPayloadFactory_Factory.create(this.deviceIdContextProvider, interfaceC86007cM270113a2, this.DateTimeSourceProvider);
            this.clickstreamPayloadFactoryProvider = clickstreamPayloadFactory_FactoryCreate;
            this.builderProvider = AppOpenEvent_Builder_Factory.create(this.f44584x9e0706d, clickstreamPayloadFactory_FactoryCreate, this.DateTimeSourceProvider);
            this.builderProvider2 = AppClosedEvent_Builder_Factory.create(this.f44584x9e0706d, this.clickstreamPayloadFactoryProvider, this.DateTimeSourceProvider);
            this.builderProvider3 = AppForegroundEvent_Builder_Factory.create(this.f44584x9e0706d, this.clickstreamPayloadFactoryProvider, this.DateTimeSourceProvider);
            AppBackgroundEvent_Builder_Factory appBackgroundEvent_Builder_FactoryCreate = AppBackgroundEvent_Builder_Factory.create(this.f44584x9e0706d, this.clickstreamPayloadFactoryProvider, this.DateTimeSourceProvider);
            this.builderProvider4 = appBackgroundEvent_Builder_FactoryCreate;
            ApplicationLifecycleEventProcessor_LifecycleTracker_Factory applicationLifecycleEventProcessor_LifecycleTracker_FactoryCreate = ApplicationLifecycleEventProcessor_LifecycleTracker_Factory.create(this.builderProvider, this.builderProvider2, this.builderProvider3, appBackgroundEvent_Builder_FactoryCreate);
            this.lifecycleTrackerProvider = applicationLifecycleEventProcessor_LifecycleTracker_FactoryCreate;
            this.lifecycleTrackerProvider2 = C86006b.m270110c(ClickstreamModule_LifecycleTrackerFactory.create(clickstreamModule, applicationLifecycleEventProcessor_LifecycleTracker_FactoryCreate));
            InterfaceC83974a<ClickstreamWebviewDecorator> interfaceC83974aM270110c8 = C86006b.m270110c(ClickstreamModule_ClickstreamWebviewDecoratorFactory.create(clickstreamModule, this.deviceIdContextProvider, this.clickstreamApplicationDataProvider));
            this.clickstreamWebviewDecoratorProvider = interfaceC83974aM270110c8;
            this.clickstreamWebViewClientProvider = C86006b.m270110c(ClickstreamModule_ClickstreamWebViewClientFactory.create(clickstreamModule, interfaceC83974aM270110c8));
            this.applicationDataProvider = C86008d.m270113a(applicationDataProvider);
            this.androidSdkDataProvider = AndroidSdkDataProvider_Factory.create(this.androidApplicationContextProvider, this.deviceIdContextProvider);
            this.schemaMerger$clickstream_sdk_android_releaseProvider = C86006b.m270110c(C8974x4f634c0e.create(transportModule));
            InterfaceC83974a<Packer> interfaceC83974aM270110c9 = C86006b.m270110c(C8969x2556033d.create(transportModule));
            this.eventPacker$clickstream_sdk_android_releaseProvider = interfaceC83974aM270110c9;
            InterfaceC83974a<EventMerger> interfaceC83974aM270110c10 = C86006b.m270110c(C8968xb2660a09.create(transportModule, this.gsonProvider, this.schemaMerger$clickstream_sdk_android_releaseProvider, interfaceC83974aM270110c9));
            this.eventMerger$clickstream_sdk_android_releaseProvider = interfaceC83974aM270110c10;
            InterfaceC83974a<ClickstreamPayloadFactory2> interfaceC83974aM270110c11 = C86006b.m270110c(C8965x9b133439.create(transportModule, this.applicationDataProvider, this.androidSdkDataProvider, this.gsonProvider, interfaceC83974aM270110c10, this.schemaMerger$clickstream_sdk_android_releaseProvider));
            this.f44583x3fd2efac = interfaceC83974aM270110c11;
            this.clickstreamTracker$clickstream_sdk_android_releaseProvider = C86006b.m270110c(C8966x36dc6719.create(transportModule, interfaceC83974aM270110c11, this.f44584x9e0706d));
        }

        @Override // com.p063eg.clickstream.dagger.components.ClickstreamComponent
        public Clickstream clickstream() {
            return this.clickstreamProvider.get();
        }

        @Override // com.p063eg.clickstream.dagger.components.ClickstreamComponent
        public ClickstreamTracker clickstreamTracker() {
            return this.clickstreamTracker$clickstream_sdk_android_releaseProvider.get();
        }

        @Override // com.p063eg.clickstream.dagger.components.ClickstreamComponent
        public ClickstreamWebViewClient clickstreamWebViewClient() {
            return this.clickstreamWebViewClientProvider.get();
        }

        @Override // com.p063eg.clickstream.dagger.components.ClickstreamComponent
        public DataCaptureTracker dataCaptureTracker() {
            return C8967x8f80f94d.dataCaptureTracker$clickstream_sdk_android_release(this.transportModule, dataCaptureEventBuilder());
        }

        @Override // com.p063eg.clickstream.dagger.components.ClickstreamComponent
        public ApplicationLifecycleEventProcessor eventProcessor() {
            return this.lifecycleTrackerProvider2.get();
        }

        @Override // com.p063eg.clickstream.dagger.components.ClickstreamComponent
        public EventValidator eventValidator() {
            return this.eventValidatorProvider.get();
        }

        private ClickstreamComponentImpl(ClickstreamModule clickstreamModule, TransportModule transportModule, NetworkingModule networkingModule, StorageModule storageModule, ApplicationDataProvider applicationDataProvider, ClickstreamApplicationDataProvider clickstreamApplicationDataProvider, String str, Context context, OkHttpClient okHttpClient) {
            this.clickstreamComponentImpl = this;
            this.transportModule = transportModule;
            initialize(clickstreamModule, transportModule, networkingModule, storageModule, applicationDataProvider, clickstreamApplicationDataProvider, str, context, okHttpClient);
        }
    }

    public static final class Factory implements ClickstreamComponent.Factory {
        @Override // com.eg.clickstream.dagger.components.ClickstreamComponent.Factory
        public ClickstreamComponent create(ApplicationDataProvider applicationDataProvider, ClickstreamApplicationDataProvider clickstreamApplicationDataProvider, String str, Context context, OkHttpClient okHttpClient) {
            C86010f.m270119b(applicationDataProvider);
            C86010f.m270119b(clickstreamApplicationDataProvider);
            C86010f.m270119b(str);
            C86010f.m270119b(context);
            C86010f.m270119b(okHttpClient);
            return new ClickstreamComponentImpl(new ClickstreamModule(), new TransportModule(), new NetworkingModule(), new StorageModule(), applicationDataProvider, clickstreamApplicationDataProvider, str, context, okHttpClient);
        }

        private Factory() {
        }
    }

    private DaggerClickstreamComponent() {
    }

    public static ClickstreamComponent.Factory factory() {
        return new Factory();
    }
}
