package com.expedia.profile.profilebase;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.profile.C17494R;
import com.expedia.profile.common.UrlPathProvider;
import com.expedia.profile.webview.WebviewBuilderSource;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import uw1.InterfaceC76717b;
import uw1.InterfaceC76718c;

/* compiled from: TravelerInfoActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/profile/profilebase/TravelerInfoActionHandlerImpl;", "Luw1/c;", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webviewBuilderSource", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "<init>", "(Lcom/expedia/profile/webview/WebviewBuilderSource;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "", PlaceTypes.ROUTE, "", "handleRoute", "(Ljava/lang/String;)V", "Luw1/b;", "action", "handle", "(Luw1/b;)V", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Li7/p;", "navController", "Li7/p;", "getNavController", "()Li7/p;", "setNavController", "(Li7/p;)V", "Lkotlin/Function0;", "backCallback", "Lkotlin/jvm/functions/Function0;", "getBackCallback", "()Lkotlin/jvm/functions/Function0;", "setBackCallback", "(Lkotlin/jvm/functions/Function0;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TravelerInfoActionHandlerImpl implements InterfaceC76718c {
    public static final int $stable = 8;
    private Function0<Unit> backCallback;

    @NotNull
    private final EndpointProviderInterface endPointProvider;
    private C33747p navController;

    @NotNull
    private final WebviewBuilderSource webviewBuilderSource;

    public TravelerInfoActionHandlerImpl(@NotNull WebviewBuilderSource webviewBuilderSource, @NotNull EndpointProviderInterface endPointProvider) {
        Intrinsics.checkNotNullParameter(webviewBuilderSource, "webviewBuilderSource");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        this.webviewBuilderSource = webviewBuilderSource;
        this.endPointProvider = endPointProvider;
    }

    private final void handleRoute(String route) {
        if (C41405k.m130413P(route, "/user/myprofile/tsa", false, 2, null)) {
            C33747p c33747p = this.navController;
            if (c33747p != null) {
                c33747p.m100267O(C17494R.id.action_travelerInfoFragment_to_tsa);
                return;
            }
            return;
        }
        if (C41405k.m130413P(route, "/user/myprofile/passport", false, 2, null)) {
            C33747p c33747p2 = this.navController;
            if (c33747p2 != null) {
                c33747p2.m100267O(C17494R.id.action_travelerInfoFragment_to_passport);
                return;
            }
            return;
        }
        if (C41405k.m130413P(route, "/user/myprofile/flightpreferences", false, 2, null)) {
            C33747p c33747p3 = this.navController;
            if (c33747p3 != null) {
                c33747p3.m100267O(C17494R.id.action_travelerInfoFragment_to_flightPref);
                return;
            }
            return;
        }
        if (C41405k.m130413P(route, "/user/myprofile/ffm", false, 2, null)) {
            C33747p c33747p4 = this.navController;
            if (c33747p4 != null) {
                c33747p4.m100267O(C17494R.id.action_travelerInfoFragment_to_ffm);
                return;
            }
            return;
        }
        if (C41405k.m130413P(route, "/ContactInfoEdit", false, 2, null)) {
            C33747p c33747p5 = this.navController;
            if (c33747p5 != null) {
                c33747p5.m100267O(C17494R.id.action_travelerInfoFragment_to_contactInfoEditFragment);
                return;
            }
            return;
        }
        if (C41405k.m130413P(route, "/BasicInfoEdit", false, 2, null)) {
            C33747p c33747p6 = this.navController;
            if (c33747p6 != null) {
                c33747p6.m100267O(C17494R.id.action_travelerInfoFragment_to_basicInfoEditFragment);
                return;
            }
            return;
        }
        C33747p c33747p7 = this.navController;
        if (c33747p7 != null) {
            c33747p7.getContext().startActivity(WebviewBuilderSource.DefaultImpls.provide$default(this.webviewBuilderSource, this.endPointProvider.getE3EndpointUrlWithPath(UrlPathProvider.INSTANCE.getPath(route)), false, false, null, null, 30, null));
        }
    }

    public final Function0<Unit> getBackCallback() {
        return this.backCallback;
    }

    public final C33747p getNavController() {
        return this.navController;
    }

    @Override // uw1.InterfaceC76718c
    public void handle(@NotNull InterfaceC76717b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!Intrinsics.m123810e(action, InterfaceC76717b.a.f311226a)) {
            if (!(action instanceof InterfaceC76717b.e)) {
                throw new NoWhenBranchMatchedException();
            }
            handleRoute(((InterfaceC76717b.e) action).getRoute());
        } else {
            Function0<Unit> function0 = this.backCallback;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void setBackCallback(Function0<Unit> function0) {
        this.backCallback = function0;
    }

    public final void setNavController(C33747p c33747p) {
        this.navController = c33747p;
    }
}
