package com.expedia.communications.dagger;

import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSourceImpl;
import com.expedia.bookings.androidcommon.utils.AsynchronousPersistenceSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.CommunicationCenterResponseConverter;
import com.expedia.communications.CommunicationCenterResponseConverterImpl;
import com.expedia.communications.CommunicationCenterService;
import com.expedia.communications.CommunicationCenterServiceImpl;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtilImpl;
import com.expedia.communications.inbox.CommunicationCenterRepo;
import com.expedia.communications.inbox.CommunicationCenterRepoImpl;
import com.expedia.communications.p109vm.CommunicationCenterViewModel;
import com.expedia.communications.p109vm.CommunicationCenterViewModelImpl;
import com.expedia.communications.p109vm.InboxViewModel;
import com.expedia.communications.p109vm.InboxViewModelImpl;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.communications.tracking.CommunicationCenterTrackingImpl;
import com.expedia.communications.util.CommunicationCenterActionHandlerImpl;
import com.expedia.communications.util.CommunicationCenterAppContextProvider;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import com.expedia.communications.util.CommunicationCenterConversationActionHandlerImpl;
import com.expedia.communications.util.DarkModeChecker;
import com.expedia.communications.util.DarkModeCheckerImpl;
import com.expedia.communications.util.ExploreTripsDefaultUrlProvider;
import com.expedia.communications.util.ExploreTripsDefaultUrlProviderImpl;
import com.expedia.communications.util.OptionalContextInputProvider;
import com.expedia.communications.util.OptionalContextInputSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ur1.InterfaceC76256c;

/* compiled from: CommunicationsModule.kt */
@Metadata(m122959d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!J\u0017\u0010'\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020#H\u0001¢\u0006\u0004\b%\u0010&J\u0017\u0010,\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020(H\u0001¢\u0006\u0004\b*\u0010+J\u0017\u00101\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020-H\u0001¢\u0006\u0004\b/\u00100J\u0017\u00106\u001a\u0002032\u0006\u0010\u0005\u001a\u000202H\u0001¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u0010\u0005\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010?\u001a\u00020<2\u0006\u0010\u0005\u001a\u00020;H\u0001¢\u0006\u0004\b=\u0010>J\u0017\u0010D\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020@H\u0001¢\u0006\u0004\bB\u0010CJ\u0017\u0010I\u001a\u00020F2\u0006\u0010\u0005\u001a\u00020EH\u0001¢\u0006\u0004\bG\u0010HJ\u0017\u0010L\u001a\u00020K2\u0006\u0010\u0005\u001a\u00020JH\u0007¢\u0006\u0004\bL\u0010M¨\u0006N"}, m122960d2 = {"Lcom/expedia/communications/dagger/CommunicationsModule;", "", "<init>", "()V", "Lcom/expedia/communications/CommunicationCenterResponseConverterImpl;", "impl", "Lcom/expedia/communications/CommunicationCenterResponseConverter;", "provideCommunicationCenterResponseConverter$communications_release", "(Lcom/expedia/communications/CommunicationCenterResponseConverterImpl;)Lcom/expedia/communications/CommunicationCenterResponseConverter;", "provideCommunicationCenterResponseConverter", "Lcom/expedia/communications/CommunicationCenterServiceImpl;", "Lcom/expedia/communications/CommunicationCenterService;", "provideCommunicationCenterService$communications_release", "(Lcom/expedia/communications/CommunicationCenterServiceImpl;)Lcom/expedia/communications/CommunicationCenterService;", "provideCommunicationCenterService", "Lcom/expedia/communications/vm/CommunicationCenterViewModelImpl;", "Lcom/expedia/communications/vm/CommunicationCenterViewModel;", "provideCommunicationCenterViewModel$communications_release", "(Lcom/expedia/communications/vm/CommunicationCenterViewModelImpl;)Lcom/expedia/communications/vm/CommunicationCenterViewModel;", "provideCommunicationCenterViewModel", "Lcom/expedia/communications/vm/InboxViewModelImpl;", "Lcom/expedia/communications/vm/InboxViewModel;", "provideInboxViewModel$communications_release", "(Lcom/expedia/communications/vm/InboxViewModelImpl;)Lcom/expedia/communications/vm/InboxViewModel;", "provideInboxViewModel", "Lcom/expedia/bookings/androidcommon/utils/AsynchronousPersistenceSource;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "providePersistenceProvider$communications_release", "(Lcom/expedia/bookings/androidcommon/utils/AsynchronousPersistenceSource;)Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "providePersistenceProvider", "Lcom/expedia/communications/util/CommunicationCenterActionHandlerImpl;", "Lur1/c;", "provideCommunicationCenterActionHandlerImpl$communications_release", "(Lcom/expedia/communications/util/CommunicationCenterActionHandlerImpl;)Lur1/c;", "provideCommunicationCenterActionHandlerImpl", "Lcom/expedia/communications/util/CommunicationCenterAppContextProvider;", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "provideCommunicationCenterAppContextSource$communications_release", "(Lcom/expedia/communications/util/CommunicationCenterAppContextProvider;)Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "provideCommunicationCenterAppContextSource", "Lcom/expedia/communications/util/ExploreTripsDefaultUrlProviderImpl;", "Lcom/expedia/communications/util/ExploreTripsDefaultUrlProvider;", "providesExploreTripsDefaultUrlProvider$communications_release", "(Lcom/expedia/communications/util/ExploreTripsDefaultUrlProviderImpl;)Lcom/expedia/communications/util/ExploreTripsDefaultUrlProvider;", "providesExploreTripsDefaultUrlProvider", "Lcom/expedia/communications/tracking/CommunicationCenterTrackingImpl;", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "provideCommunicationCenterTracking$communications_release", "(Lcom/expedia/communications/tracking/CommunicationCenterTrackingImpl;)Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "provideCommunicationCenterTracking", "Lcom/expedia/communications/util/OptionalContextInputProvider;", "Lcom/expedia/communications/util/OptionalContextInputSource;", "provideOptionalContextInputSource$communications_release", "(Lcom/expedia/communications/util/OptionalContextInputProvider;)Lcom/expedia/communications/util/OptionalContextInputSource;", "provideOptionalContextInputSource", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSourceImpl;", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "providesPushNotificationPersistenceSource", "(Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSourceImpl;)Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "Lcom/expedia/communications/util/DarkModeCheckerImpl;", "Lcom/expedia/communications/util/DarkModeChecker;", "provideDarkModeChecker$communications_release", "(Lcom/expedia/communications/util/DarkModeCheckerImpl;)Lcom/expedia/communications/util/DarkModeChecker;", "provideDarkModeChecker", "Lcom/expedia/communications/util/CommunicationCenterConversationActionHandlerImpl;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "provideCommunicationCenterConversationActionHandler$communications_release", "(Lcom/expedia/communications/util/CommunicationCenterConversationActionHandlerImpl;)Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "provideCommunicationCenterConversationActionHandler", "Lcom/expedia/communications/inbox/CommunicationCenterRepoImpl;", "Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "provideCommunicationCenterRepo$communications_release", "(Lcom/expedia/communications/inbox/CommunicationCenterRepoImpl;)Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "provideCommunicationCenterRepo", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtilImpl;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "providesCommunicationCenterBucketingUtil", "(Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtilImpl;)Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationsModule {
    public static final int $stable = 0;

    @NotNull
    /* renamed from: provideCommunicationCenterActionHandlerImpl$communications_release */
    public final InterfaceC76256c m42903xf8c1e0df(@NotNull CommunicationCenterActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    /* renamed from: provideCommunicationCenterAppContextSource$communications_release */
    public final CommunicationCenterAppContextSource m42904x8f37b56(@NotNull CommunicationCenterAppContextProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    /* renamed from: provideCommunicationCenterConversationActionHandler$communications_release */
    public final CommunicationCenterConversationActionHandler m42905x33ba2642(@NotNull CommunicationCenterConversationActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CommunicationCenterRepo provideCommunicationCenterRepo$communications_release(@NotNull CommunicationCenterRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    /* renamed from: provideCommunicationCenterResponseConverter$communications_release */
    public final CommunicationCenterResponseConverter m42906xb78cde94(@NotNull CommunicationCenterResponseConverterImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CommunicationCenterService provideCommunicationCenterService$communications_release(@NotNull CommunicationCenterServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CommunicationCenterTracking provideCommunicationCenterTracking$communications_release(@NotNull CommunicationCenterTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CommunicationCenterViewModel provideCommunicationCenterViewModel$communications_release(@NotNull CommunicationCenterViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final DarkModeChecker provideDarkModeChecker$communications_release(@NotNull DarkModeCheckerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InboxViewModel provideInboxViewModel$communications_release(@NotNull InboxViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OptionalContextInputSource provideOptionalContextInputSource$communications_release(@NotNull OptionalContextInputProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PersistenceProvider providePersistenceProvider$communications_release(@NotNull AsynchronousPersistenceSource impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CommunicationCenterBucketingUtil providesCommunicationCenterBucketingUtil(@NotNull CommunicationCenterBucketingUtilImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ExploreTripsDefaultUrlProvider providesExploreTripsDefaultUrlProvider$communications_release(@NotNull ExploreTripsDefaultUrlProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PushNotificationPersistenceSource providesPushNotificationPersistenceSource(@NotNull PushNotificationPersistenceSourceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
