package com.expedia.p148vm.launch;

import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import xv3.InterfaceC84103o0;

/* compiled from: DeepLinkRouterViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011JJ\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00070\u0015H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u000eH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006'"}, m122960d2 = {"Lcom/expedia/vm/launch/DeepLinkRouterViewModel;", "", "Lcom/expedia/bookings/activity/DeepLinkRouterActivity;", "activity", "", "isOnNewIntent", "Lkotlin/Function0;", "", "finishCompletion", "startProcess", "(Lcom/expedia/bookings/activity/DeepLinkRouterActivity;ZLkotlin/jvm/functions/Function0;)V", "onDestroy", "()V", "fetchOneKeyUserData", "", "url", "insertMobileDeepLink", "(Ljava/lang/String;)Ljava/lang/String;", "isInternalDeepLink", "Lxv3/o0;", "lifecycleScope", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "processedUrl", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "processDeepLink", "(Ljava/lang/String;ZLxv3/o0;Lkotlin/jvm/functions/Function1;)V", "deepLink", "isTsInternalEnabled", "(Ljava/lang/String;)Z", "shouldUseInternalTheme", "(Z)Z", "Lws3/q;", "getRouteToTcfScreen", "()Lws3/q;", "routeToTcfScreen", "getRouteToRouterActivity", "routeToRouterActivity", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface DeepLinkRouterViewModel {
    void fetchOneKeyUserData();

    @NotNull
    AbstractC80849q<Unit> getRouteToRouterActivity();

    @NotNull
    AbstractC80849q<Unit> getRouteToTcfScreen();

    String insertMobileDeepLink(String url);

    boolean isTsInternalEnabled(@NotNull String deepLink);

    void onDestroy();

    void processDeepLink(@NotNull String url, boolean isInternalDeepLink, @NotNull InterfaceC84103o0 lifecycleScope, @NotNull Function1<? super String, Unit> listener);

    boolean shouldUseInternalTheme(boolean isInternalDeepLink);

    void startProcess(@NotNull DeepLinkRouterActivity activity, boolean isOnNewIntent, @NotNull Function0<Unit> finishCompletion);
}
