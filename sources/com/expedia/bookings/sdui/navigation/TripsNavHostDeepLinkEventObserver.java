package com.expedia.bookings.sdui.navigation;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.triplist.AbstractTripsFragmentKt;
import java.lang.ref.WeakReference;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.InterfaceC33719a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: TripsNavHostDeepLinkEventObserver.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/sdui/navigation/TripsNavHostDeepLinkEventObserver;", "Landroidx/lifecycle/u;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "router", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "contextRef", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/bookings/sdui/navigation/TripsRouter;Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Ljava/lang/ref/WeakReference;)V", "Landroidx/lifecycle/x;", "source", "", "stopObserving", "(Landroidx/lifecycle/x;)V", "Landroidx/lifecycle/q$a;", "event", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "Ljava/lang/ref/WeakReference;", "", "isPendingNavigation", "Z", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsNavHostDeepLinkEventObserver implements InterfaceC4139u {
    public static final int $stable = 8;

    @NotNull
    private final TripsAction action;

    @NotNull
    private final WeakReference<Context> contextRef;
    private boolean isPendingNavigation;

    @NotNull
    private final TripsRouter router;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final UserState userState;

    public TripsNavHostDeepLinkEventObserver(@NotNull UserState userState, @NotNull SignInLauncher signInLauncher, @NotNull TripsRouter router, @NotNull TripsAction action, @NotNull WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        this.userState = userState;
        this.signInLauncher = signInLauncher;
        this.router = router;
        this.action = action;
        this.contextRef = contextRef;
    }

    private final void stopObserving(InterfaceC4149x source) {
        source.getLifecycle().mo18746d(this);
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
        Context context;
        FragmentManager childFragmentManager;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != AbstractC4126q.a.ON_START || (context = this.contextRef.get()) == null) {
            return;
        }
        InterfaceC33719a0 interfaceC33719a0 = source instanceof InterfaceC33719a0 ? (InterfaceC33719a0) source : null;
        if (interfaceC33719a0 == null) {
            Fragment fragment = source instanceof Fragment ? (Fragment) source : null;
            InterfaceC4149x interfaceC4149xM18174n0 = (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null) ? null : childFragmentManager.m18174n0(C9867R.id.nav_host_fragment_content_main);
            interfaceC33719a0 = interfaceC4149xM18174n0 instanceof InterfaceC33719a0 ? (InterfaceC33719a0) interfaceC4149xM18174n0 : null;
        }
        if (interfaceC33719a0 == null) {
            throw new IllegalStateException("Observed lifecycle must be from NavHost");
        }
        C33747p navController = interfaceC33719a0.getNavController();
        C33744n c33744nM100249A = navController.m100249A();
        if (c33744nM100249A == null) {
            return;
        }
        String str = (String) c33744nM100249A.m100218i().m18773g(AbstractTripsFragmentKt.KEY_SAVED_STATE_HANDLE_TRIPS_VIEW_ARGS);
        TripsAction tripsAction = this.action;
        TripsAction.DeepLinkAction deepLinkAction = tripsAction instanceof TripsAction.DeepLinkAction ? (TripsAction.DeepLinkAction) tripsAction : null;
        TripsViewArgs args = deepLinkAction != null ? deepLinkAction.getArgs() : null;
        if (args != null) {
            AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
            companion.getSerializersModule();
            if (Intrinsics.m123810e(companion.mo175549c(TripsViewArgs.INSTANCE.serializer(), args), str)) {
                stopObserving(source);
                return;
            }
        }
        boolean zIsUserAuthenticated = this.userState.isUserAuthenticated();
        boolean z14 = args instanceof TripsViewArgs.Invite;
        boolean pendingInvite = z14 ? ((TripsViewArgs.Invite) args).getPendingInvite() : false;
        this.isPendingNavigation = pendingInvite;
        if (!zIsUserAuthenticated && pendingInvite) {
            stopObserving(source);
            return;
        }
        if (zIsUserAuthenticated || !z14) {
            this.router.navigate(this.action, navController, context, false);
            stopObserving(source);
        } else {
            this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 62, null));
            this.isPendingNavigation = true;
        }
    }
}
