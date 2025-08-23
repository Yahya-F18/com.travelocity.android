package com.expedia.bookings.sharedui;

import com.expedia.bookings.androidcommon.permissions.sharedUI.NoOpPermissionRequesterHandlerImpl;
import com.expedia.bookings.androidcommon.permissions.sharedUI.NotificationPermissionRequesterImpl;
import com.expedia.bookings.androidcommon.permissions.sharedUI.PermissionRequesterHandlerImpl;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;
import tz2.AbstractC74583o;
import tz2.InterfaceC74570b;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74586r;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.C77833b;
import vj0.InterfaceC77835d;
import zk2.InterfaceC87968d;

/* compiled from: SharedUIModule.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 22\u00020\u0001:\u00012J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u001bH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u001fH'¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020#H'¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020'H'¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u0003\u001a\u00020+H'¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020,2\u0006\u0010\u0003\u001a\u00020/H'¢\u0006\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/SharedUIModule;", "", "Lcom/expedia/bookings/sharedui/SharedUIInitiatorImpl;", "impl", "Lcom/expedia/bookings/sharedui/SharedUIInitiator;", "provideSharedUIInitiator", "(Lcom/expedia/bookings/sharedui/SharedUIInitiatorImpl;)Lcom/expedia/bookings/sharedui/SharedUIInitiator;", "Lcom/expedia/bookings/sharedui/SharedUIExperimentProvider;", "Ltz2/o;", "provideSharedUIExperimentProvider", "(Lcom/expedia/bookings/sharedui/SharedUIExperimentProvider;)Ltz2/o;", "Lcom/expedia/bookings/sharedui/BEXTracking;", "Ltz2/v;", "provideSharedUITracking", "(Lcom/expedia/bookings/sharedui/BEXTracking;)Ltz2/v;", "Lcom/expedia/bookings/sharedui/BEXTrackingProvider;", "Ltz2/w;", "provideSharedUITrackingProvider", "(Lcom/expedia/bookings/sharedui/BEXTrackingProvider;)Ltz2/w;", "Lcom/expedia/bookings/sharedui/SharedUITelemetryProvider;", "Ltz2/u;", "provideSharedUITelemetryProvider", "(Lcom/expedia/bookings/sharedui/SharedUITelemetryProvider;)Ltz2/u;", "Lcom/expedia/bookings/sharedui/SharedUIApolloInterceptorsProvider;", "Ltz2/b;", "provideSharedUIApolloInterceptorsProvider", "(Lcom/expedia/bookings/sharedui/SharedUIApolloInterceptorsProvider;)Ltz2/b;", "Lcom/expedia/bookings/sharedui/SharedUIClientInfoProvider;", "Ltz2/c;", "provideSharedUIClientInfoProvider", "(Lcom/expedia/bookings/sharedui/SharedUIClientInfoProvider;)Ltz2/c;", "Lcom/expedia/bookings/sharedui/SharedUIPermissionProvider;", "Ltz2/r;", "provideSharedUIPermissionProvider", "(Lcom/expedia/bookings/sharedui/SharedUIPermissionProvider;)Ltz2/r;", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/NotificationPermissionRequesterImpl;", "Lsz2/a;", "providesNotificationPermissionRequester", "(Lcom/expedia/bookings/androidcommon/permissions/sharedUI/NotificationPermissionRequesterImpl;)Lsz2/a;", "Lvj0/b;", "Lvj0/d;", "provideSignalProvider", "(Lvj0/b;)Lvj0/d;", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PermissionRequesterHandlerImpl;", "Lzk2/d;", "providesPermissionRequesterHandler", "(Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PermissionRequesterHandlerImpl;)Lzk2/d;", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/NoOpPermissionRequesterHandlerImpl;", "providesNoOpPermissionRequesterHandler", "(Lcom/expedia/bookings/androidcommon/permissions/sharedUI/NoOpPermissionRequesterHandlerImpl;)Lzk2/d;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface SharedUIModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: SharedUIModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/SharedUIModule$Companion;", "", "<init>", "()V", "Lzk2/d;", "permissionRequesterHandlerImpl", "noOpPermissionRequesterHandlerImpl", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "providesPermissionRequesterHandler", "(Lzk2/d;Lzk2/d;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lzk2/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final InterfaceC87968d providesPermissionRequesterHandler(@NotNull InterfaceC87968d permissionRequesterHandlerImpl, @NotNull InterfaceC87968d noOpPermissionRequesterHandlerImpl, @NotNull TnLEvaluator tnLEvaluator) {
            Intrinsics.checkNotNullParameter(permissionRequesterHandlerImpl, "permissionRequesterHandlerImpl");
            Intrinsics.checkNotNullParameter(noOpPermissionRequesterHandlerImpl, "noOpPermissionRequesterHandlerImpl");
            Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
            return TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.GENERIC_PERMISSION_REQUESTER, false, 2, null) ? permissionRequesterHandlerImpl : noOpPermissionRequesterHandlerImpl;
        }
    }

    @NotNull
    InterfaceC74570b provideSharedUIApolloInterceptorsProvider(@NotNull SharedUIApolloInterceptorsProvider impl);

    @NotNull
    InterfaceC74571c provideSharedUIClientInfoProvider(@NotNull SharedUIClientInfoProvider impl);

    @NotNull
    AbstractC74583o provideSharedUIExperimentProvider(@NotNull SharedUIExperimentProvider impl);

    @NotNull
    SharedUIInitiator provideSharedUIInitiator(@NotNull SharedUIInitiatorImpl impl);

    @NotNull
    InterfaceC74586r provideSharedUIPermissionProvider(@NotNull SharedUIPermissionProvider impl);

    @NotNull
    InterfaceC74589u provideSharedUITelemetryProvider(@NotNull SharedUITelemetryProvider impl);

    @NotNull
    InterfaceC74590v provideSharedUITracking(@NotNull BEXTracking impl);

    @NotNull
    InterfaceC74591w provideSharedUITrackingProvider(@NotNull BEXTrackingProvider impl);

    @NotNull
    InterfaceC77835d provideSignalProvider(@NotNull C77833b impl);

    @NotNull
    InterfaceC87968d providesNoOpPermissionRequesterHandler(@NotNull NoOpPermissionRequesterHandlerImpl impl);

    @NotNull
    InterfaceC71247a providesNotificationPermissionRequester(@NotNull NotificationPermissionRequesterImpl impl);

    @NotNull
    InterfaceC87968d providesPermissionRequesterHandler(@NotNull PermissionRequesterHandlerImpl impl);
}
