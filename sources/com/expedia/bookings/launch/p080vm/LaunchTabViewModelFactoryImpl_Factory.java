package com.expedia.bookings.launch.p080vm;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.displaylogic.DiscoverTabAnimationStateHolder;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.inbox.CommunicationCenterRepo;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchTabViewModelFactoryImpl_Factory implements InterfaceC86007c<LaunchTabViewModelFactoryImpl> {
    private final InterfaceC83974a<BrandNameSource> brandNameProvider;
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> communicationCenterBucketingUtilProvider;
    private final InterfaceC83974a<CommunicationCenterRepo> communicationCenterRepoProvider;
    private final InterfaceC83974a<DiscoverTabAnimationStateHolder> discoverTabAnimationStateHolderProvider;
    private final InterfaceC83974a<CoroutineContext> dispatcherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public LaunchTabViewModelFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<CommunicationCenterRepo> interfaceC83974a5, InterfaceC83974a<BrandNameSource> interfaceC83974a6, InterfaceC83974a<DiscoverTabAnimationStateHolder> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<CoroutineContext> interfaceC83974a9) {
        this.stringSourceProvider = interfaceC83974a;
        this.communicationCenterBucketingUtilProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.communicationCenterRepoProvider = interfaceC83974a5;
        this.brandNameProvider = interfaceC83974a6;
        this.discoverTabAnimationStateHolderProvider = interfaceC83974a7;
        this.systemEventLoggerProvider = interfaceC83974a8;
        this.dispatcherProvider = interfaceC83974a9;
    }

    public static LaunchTabViewModelFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<CommunicationCenterRepo> interfaceC83974a5, InterfaceC83974a<BrandNameSource> interfaceC83974a6, InterfaceC83974a<DiscoverTabAnimationStateHolder> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<CoroutineContext> interfaceC83974a9) {
        return new LaunchTabViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static LaunchTabViewModelFactoryImpl newInstance(StringSource stringSource, CommunicationCenterBucketingUtil communicationCenterBucketingUtil, IUserStateManager iUserStateManager, TnLEvaluator tnLEvaluator, CommunicationCenterRepo communicationCenterRepo, BrandNameSource brandNameSource, DiscoverTabAnimationStateHolder discoverTabAnimationStateHolder, SystemEventLogger systemEventLogger, CoroutineContext coroutineContext) {
        return new LaunchTabViewModelFactoryImpl(stringSource, communicationCenterBucketingUtil, iUserStateManager, tnLEvaluator, communicationCenterRepo, brandNameSource, discoverTabAnimationStateHolder, systemEventLogger, coroutineContext);
    }

    @Override // xt3.InterfaceC83974a
    public LaunchTabViewModelFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.communicationCenterBucketingUtilProvider.get(), this.userStateManagerProvider.get(), this.tnLEvaluatorProvider.get(), this.communicationCenterRepoProvider.get(), this.brandNameProvider.get(), this.discoverTabAnimationStateHolderProvider.get(), this.systemEventLoggerProvider.get(), this.dispatcherProvider.get());
    }
}
