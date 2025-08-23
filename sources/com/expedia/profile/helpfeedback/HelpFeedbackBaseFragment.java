package com.expedia.profile.helpfeedback;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import by2.C7209a;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.PlayStoreEntensionsKt;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.fragment.SharedUIFragment;
import com.expedia.profile.helpfeedback.actionhandler.HelpFeedbackActionHandler;
import com.expedia.profile.utils.Constants;
import com.expedia.profile.utils.UrlUtil;
import com.expedia.profile.webview.WebviewBuilderSource;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.UniversalProfileContextInput;
import mw1.C53311r;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;

/* compiled from: HelpFeedbackBaseFragment.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006?"}, m122960d2 = {"Lcom/expedia/profile/helpfeedback/HelpFeedbackBaseFragment;", "Lcom/expedia/profile/fragment/SharedUIFragment;", "<init>", "()V", "", "View", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "getUpContextProvider", "()Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "setUpContextProvider", "(Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "Lmd0/qu4;", "universalProfileContextInput", "Lmd0/qu4;", "getUniversalProfileContextInput", "()Lmd0/qu4;", "setUniversalProfileContextInput", "(Lmd0/qu4;)V", "Lcom/expedia/profile/helpfeedback/actionhandler/HelpFeedbackActionHandler;", "actionHandler", "Lcom/expedia/profile/helpfeedback/actionhandler/HelpFeedbackActionHandler;", "getActionHandler", "()Lcom/expedia/profile/helpfeedback/actionhandler/HelpFeedbackActionHandler;", "setActionHandler", "(Lcom/expedia/profile/helpfeedback/actionhandler/HelpFeedbackActionHandler;)V", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webviewBuilderSource", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "getWebviewBuilderSource", "()Lcom/expedia/profile/webview/WebviewBuilderSource;", "setWebviewBuilderSource", "(Lcom/expedia/profile/webview/WebviewBuilderSource;)V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndPointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "setEndPointProvider", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Lcom/expedia/profile/utils/UrlUtil;", "urlUtil", "Lcom/expedia/profile/utils/UrlUtil;", "getUrlUtil", "()Lcom/expedia/profile/utils/UrlUtil;", "setUrlUtil", "(Lcom/expedia/profile/utils/UrlUtil;)V", "Li7/p;", "navController", "Li7/p;", "getNavController", "()Li7/p;", "setNavController", "(Li7/p;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class HelpFeedbackBaseFragment extends SharedUIFragment {
    public static final int $stable = 8;
    public HelpFeedbackActionHandler actionHandler;
    public BexApiContextInputProvider contextInputProvider;
    public EndpointProviderInterface endPointProvider;
    public C33747p navController;
    public UniversalProfileContextInput universalProfileContextInput;
    public UniversalProfileContextProvider upContextProvider;
    public UrlUtil urlUtil;
    public WebviewBuilderSource webviewBuilderSource;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$10$lambda$1$lambda$0(HelpFeedbackBaseFragment helpFeedbackBaseFragment) {
        helpFeedbackBaseFragment.requireActivity().finish();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$10$lambda$3$lambda$2(C33747p c33747p, HelpFeedbackBaseFragment helpFeedbackBaseFragment) {
        String packageName;
        Context context = c33747p.getContext();
        FragmentActivity activity = helpFeedbackBaseFragment.getActivity();
        PlayStoreEntensionsKt.openPlayStore(context, String.valueOf((activity == null || (packageName = activity.getPackageName()) == null) ? null : StringsKt.m130283G0(packageName, ".debug")));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$10$lambda$5$lambda$4(C33747p c33747p, String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intent data = new Intent("android.intent.action.DIAL").setData(Uri.parse("tel:" + number));
        Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
        c33747p.getContext().startActivity(data);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$10$lambda$7$lambda$6(C33747p c33747p, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        new C7209a(c33747p.getContext()).m30519d(title).m30518c(Constants.HELP_AND_FEEDBACK).m30520e();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$10$lambda$9$lambda$8(C33747p c33747p, HelpFeedbackBaseFragment helpFeedbackBaseFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = c33747p.getContext();
        WebviewBuilderSource webviewBuilderSource = helpFeedbackBaseFragment.getWebviewBuilderSource();
        if (!helpFeedbackBaseFragment.getUrlUtil().isNetworkUrl(it)) {
            it = helpFeedbackBaseFragment.getEndPointProvider().getE3EndpointUrlWithPath(it);
        }
        context.startActivity(WebviewBuilderSource.DefaultImpls.provide$default(webviewBuilderSource, it, false, false, null, null, 30, null));
        return Unit.f159932a;
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment
    public void View(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1842244705);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1842244705, i14, -1, "com.expedia.profile.helpfeedback.HelpFeedbackBaseFragment.View (HelpFeedbackBaseFragment.kt:47)");
        }
        setNavController(C38792d.m115975a(this));
        getActionHandler().setNavController(getNavController());
        interfaceC3048a.mo12271u(-66772113);
        final C33747p navController = getNavController();
        HelpFeedbackActionHandler actionHandler = getActionHandler();
        interfaceC3048a.mo12271u(1030549321);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.profile.helpfeedback.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HelpFeedbackBaseFragment.View$lambda$10$lambda$1$lambda$0(this.f54749d);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        actionHandler.setBackCallback((Function0) objMo12199O);
        HelpFeedbackActionHandler actionHandler2 = getActionHandler();
        interfaceC3048a.mo12271u(1030552606);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(navController) | interfaceC3048a.mo12203Q(this);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.profile.helpfeedback.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HelpFeedbackBaseFragment.View$lambda$10$lambda$3$lambda$2(navController, this);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        actionHandler2.setOpenPlayStore((Function0) objMo12199O2);
        HelpFeedbackActionHandler actionHandler3 = getActionHandler();
        interfaceC3048a.mo12271u(1030557614);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(navController);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.profile.helpfeedback.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HelpFeedbackBaseFragment.View$lambda$10$lambda$5$lambda$4(navController, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        actionHandler3.setOpenCallIntent((Function1) objMo12199O3);
        HelpFeedbackActionHandler actionHandler4 = getActionHandler();
        interfaceC3048a.mo12271u(1030564120);
        boolean zMo12203Q4 = interfaceC3048a.mo12203Q(navController);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new Function1() { // from class: com.expedia.profile.helpfeedback.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HelpFeedbackBaseFragment.View$lambda$10$lambda$7$lambda$6(navController, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        actionHandler4.setOpenVacIntent((Function1) objMo12199O4);
        HelpFeedbackActionHandler actionHandler5 = getActionHandler();
        interfaceC3048a.mo12271u(1030571993);
        boolean zMo12203Q5 = interfaceC3048a.mo12203Q(navController) | interfaceC3048a.mo12203Q(this);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O5 = new Function1() { // from class: com.expedia.profile.helpfeedback.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HelpFeedbackBaseFragment.View$lambda$10$lambda$9$lambda$8(navController, this, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        interfaceC3048a.mo12262r();
        actionHandler5.setOpenWebView((Function1) objMo12199O5);
        interfaceC3048a.mo12262r();
        getUiWrapper().Display(C76975c.m241308e(527041462, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.helpfeedback.HelpFeedbackBaseFragment.View.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(527041462, i15, -1, "com.expedia.profile.helpfeedback.HelpFeedbackBaseFragment.View.<anonymous> (HelpFeedbackBaseFragment.kt:80)");
                }
                C53311r.m167101h(HelpFeedbackBaseFragment.this.getContextInputProvider().getContextInput(), HelpFeedbackBaseFragment.this.getUniversalProfileContextInput(), HelpFeedbackBaseFragment.this.getUpContextProvider().getClientInfoInput(), HelpFeedbackBaseFragment.this.getActionHandler(), null, null, interfaceC3048a2, 0, 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final HelpFeedbackActionHandler getActionHandler() {
        HelpFeedbackActionHandler helpFeedbackActionHandler = this.actionHandler;
        if (helpFeedbackActionHandler != null) {
            return helpFeedbackActionHandler;
        }
        Intrinsics.m123828w("actionHandler");
        return null;
    }

    @NotNull
    public final BexApiContextInputProvider getContextInputProvider() {
        BexApiContextInputProvider bexApiContextInputProvider = this.contextInputProvider;
        if (bexApiContextInputProvider != null) {
            return bexApiContextInputProvider;
        }
        Intrinsics.m123828w("contextInputProvider");
        return null;
    }

    @NotNull
    public final EndpointProviderInterface getEndPointProvider() {
        EndpointProviderInterface endpointProviderInterface = this.endPointProvider;
        if (endpointProviderInterface != null) {
            return endpointProviderInterface;
        }
        Intrinsics.m123828w("endPointProvider");
        return null;
    }

    @NotNull
    public final C33747p getNavController() {
        C33747p c33747p = this.navController;
        if (c33747p != null) {
            return c33747p;
        }
        Intrinsics.m123828w("navController");
        return null;
    }

    @NotNull
    public final UniversalProfileContextInput getUniversalProfileContextInput() {
        UniversalProfileContextInput universalProfileContextInput = this.universalProfileContextInput;
        if (universalProfileContextInput != null) {
            return universalProfileContextInput;
        }
        Intrinsics.m123828w("universalProfileContextInput");
        return null;
    }

    @NotNull
    public final UniversalProfileContextProvider getUpContextProvider() {
        UniversalProfileContextProvider universalProfileContextProvider = this.upContextProvider;
        if (universalProfileContextProvider != null) {
            return universalProfileContextProvider;
        }
        Intrinsics.m123828w("upContextProvider");
        return null;
    }

    @NotNull
    public final UrlUtil getUrlUtil() {
        UrlUtil urlUtil = this.urlUtil;
        if (urlUtil != null) {
            return urlUtil;
        }
        Intrinsics.m123828w("urlUtil");
        return null;
    }

    @NotNull
    public final WebviewBuilderSource getWebviewBuilderSource() {
        WebviewBuilderSource webviewBuilderSource = this.webviewBuilderSource;
        if (webviewBuilderSource != null) {
            return webviewBuilderSource;
        }
        Intrinsics.m123828w("webviewBuilderSource");
        return null;
    }

    public final void setActionHandler(@NotNull HelpFeedbackActionHandler helpFeedbackActionHandler) {
        Intrinsics.checkNotNullParameter(helpFeedbackActionHandler, "<set-?>");
        this.actionHandler = helpFeedbackActionHandler;
    }

    public final void setContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.contextInputProvider = bexApiContextInputProvider;
    }

    public final void setEndPointProvider(@NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "<set-?>");
        this.endPointProvider = endpointProviderInterface;
    }

    public final void setNavController(@NotNull C33747p c33747p) {
        Intrinsics.checkNotNullParameter(c33747p, "<set-?>");
        this.navController = c33747p;
    }

    public final void setUniversalProfileContextInput(@NotNull UniversalProfileContextInput universalProfileContextInput) {
        Intrinsics.checkNotNullParameter(universalProfileContextInput, "<set-?>");
        this.universalProfileContextInput = universalProfileContextInput;
    }

    public final void setUpContextProvider(@NotNull UniversalProfileContextProvider universalProfileContextProvider) {
        Intrinsics.checkNotNullParameter(universalProfileContextProvider, "<set-?>");
        this.upContextProvider = universalProfileContextProvider;
    }

    public final void setUrlUtil(@NotNull UrlUtil urlUtil) {
        Intrinsics.checkNotNullParameter(urlUtil, "<set-?>");
        this.urlUtil = urlUtil;
    }

    public final void setWebviewBuilderSource(@NotNull WebviewBuilderSource webviewBuilderSource) {
        Intrinsics.checkNotNullParameter(webviewBuilderSource, "<set-?>");
        this.webviewBuilderSource = webviewBuilderSource;
    }
}
