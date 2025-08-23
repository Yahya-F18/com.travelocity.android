package com.expedia.bookings.dagger;

import com.expedia.bookings.stories.StandardImpressionProvider;
import com.expedia.bookings.stories.StoriesImpressionProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class StoriesModule_ProvideImpressionProviderFactory implements InterfaceC86007c<StoriesImpressionProvider> {
    private final InterfaceC83974a<Boolean> isWatchAllProvider;
    private final StoriesModule module;
    private final InterfaceC83974a<StandardImpressionProvider> standardImpressionProvider;

    public StoriesModule_ProvideImpressionProviderFactory(StoriesModule storiesModule, InterfaceC83974a<Boolean> interfaceC83974a, InterfaceC83974a<StandardImpressionProvider> interfaceC83974a2) {
        this.module = storiesModule;
        this.isWatchAllProvider = interfaceC83974a;
        this.standardImpressionProvider = interfaceC83974a2;
    }

    public static StoriesModule_ProvideImpressionProviderFactory create(StoriesModule storiesModule, InterfaceC83974a<Boolean> interfaceC83974a, InterfaceC83974a<StandardImpressionProvider> interfaceC83974a2) {
        return new StoriesModule_ProvideImpressionProviderFactory(storiesModule, interfaceC83974a, interfaceC83974a2);
    }

    public static StoriesImpressionProvider provideImpressionProvider(StoriesModule storiesModule, boolean z14, StandardImpressionProvider standardImpressionProvider) {
        return (StoriesImpressionProvider) C86010f.m270122e(storiesModule.provideImpressionProvider(z14, standardImpressionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public StoriesImpressionProvider get() {
        return provideImpressionProvider(this.module, this.isWatchAllProvider.get().booleanValue(), this.standardImpressionProvider.get());
    }
}
