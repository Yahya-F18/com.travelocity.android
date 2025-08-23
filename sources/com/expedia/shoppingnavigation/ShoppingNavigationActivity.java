package com.expedia.shoppingnavigation;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C1514l;
import androidx.view.C1525t;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavActionHandler;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.data.UniversalLocalProviderKt;
import com.expedia.deeplink.UniversalDeepLinkParserKt;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import com.expedia.shoppingnavigation.deeplink.ShoppingDeeplinkParser;
import com.expedia.shoppingnavigation.navigation.ShoppingActionRouter;
import com.expedia.shoppingnavigation.presentation.ShoppingAppKt;
import com.expedia.shoppingnavigation.presentation.ShoppingUIStateKt;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;

/* compiled from: ShoppingNavigationActivity.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00063"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/ShoppingNavigationActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "navActionHandler", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "getNavActionHandler", "()Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "setNavActionHandler", "(Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;)V", "systemLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "getSystemLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "setSystemLogger", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "setSignInLauncher", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "egMapMemoryLogger", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "getEgMapMemoryLogger", "()Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "setEgMapMemoryLogger", "(Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;)V", "shoppingDeepLinkHandler", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "getShoppingDeepLinkHandler", "()Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "setShoppingDeepLinkHandler", "(Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;)V", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "setPointOfSaleSource", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "getEgWebViewLauncher", "()Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "setEgWebViewLauncher", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "shopping-navigation_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ShoppingNavigationActivity extends Hilt_ShoppingNavigationActivity {

    @NotNull
    public static final String IS_INTERNAL_DEEPLINK = "isInternalDeepLink";

    @NotNull
    public static final String PRODUCT_GRAPH_SHOPPING_KEY_DEEPLINK = "product_graph_shopping_key_deeplink";

    @NotNull
    public static final String PRODUCT_GRAPH_SHOPPING_KEY_IMAGE_URL = "product_graph_shopping_key_image_url";

    @NotNull
    public static final String PRODUCT_GRAPH_SHOPPING_KEY_LOB = "product_graph_shopping_key_lob";
    public EGMapMemoryLogger egMapMemoryLogger;
    public EGWebViewLauncher egWebViewLauncher;
    public GlobalNavActionHandler navActionHandler;
    public PointOfSaleSource pointOfSaleSource;
    public ShoppingDeepLinkHandler shoppingDeepLinkHandler;
    public SignInLauncher signInLauncher;
    public SystemEventLogger systemLogger;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ShoppingNavigationActivity.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\t\u001a\u0004\u0018\u00010\u0005*\u00020\nJ\f\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\nJ\n\u0010\r\u001a\u00020\u000e*\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/ShoppingNavigationActivity$Companion;", "", "<init>", "()V", "PRODUCT_GRAPH_SHOPPING_KEY_DEEPLINK", "", "PRODUCT_GRAPH_SHOPPING_KEY_IMAGE_URL", "PRODUCT_GRAPH_SHOPPING_KEY_LOB", "IS_INTERNAL_DEEPLINK", "getShoppingActivityImageUrl", "Landroid/content/Intent;", "getShoppingActivityDeepLink", "Lokhttp3/HttpUrl;", "getShoppingActivityIsInternalDeepLink", "", "shopping-navigation_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HttpUrl getShoppingActivityDeepLink(@NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "<this>");
            String stringExtra = intent.getStringExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_DEEPLINK);
            if (stringExtra != null) {
                return HttpUrl.INSTANCE.parse(stringExtra);
            }
            return null;
        }

        public final String getShoppingActivityImageUrl(@NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "<this>");
            return intent.getStringExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_IMAGE_URL);
        }

        public final boolean getShoppingActivityIsInternalDeepLink(@NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "<this>");
            return intent.getBooleanExtra("isInternalDeepLink", false);
        }

        private Companion() {
        }
    }

    @NotNull
    public final EGMapMemoryLogger getEgMapMemoryLogger() {
        EGMapMemoryLogger eGMapMemoryLogger = this.egMapMemoryLogger;
        if (eGMapMemoryLogger != null) {
            return eGMapMemoryLogger;
        }
        Intrinsics.m123828w("egMapMemoryLogger");
        return null;
    }

    @NotNull
    public final EGWebViewLauncher getEgWebViewLauncher() {
        EGWebViewLauncher eGWebViewLauncher = this.egWebViewLauncher;
        if (eGWebViewLauncher != null) {
            return eGWebViewLauncher;
        }
        Intrinsics.m123828w("egWebViewLauncher");
        return null;
    }

    @NotNull
    public final GlobalNavActionHandler getNavActionHandler() {
        GlobalNavActionHandler globalNavActionHandler = this.navActionHandler;
        if (globalNavActionHandler != null) {
            return globalNavActionHandler;
        }
        Intrinsics.m123828w("navActionHandler");
        return null;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSaleSource() {
        PointOfSaleSource pointOfSaleSource = this.pointOfSaleSource;
        if (pointOfSaleSource != null) {
            return pointOfSaleSource;
        }
        Intrinsics.m123828w("pointOfSaleSource");
        return null;
    }

    @NotNull
    public final ShoppingDeepLinkHandler getShoppingDeepLinkHandler() {
        ShoppingDeepLinkHandler shoppingDeepLinkHandler = this.shoppingDeepLinkHandler;
        if (shoppingDeepLinkHandler != null) {
            return shoppingDeepLinkHandler;
        }
        Intrinsics.m123828w("shoppingDeepLinkHandler");
        return null;
    }

    @NotNull
    public final SignInLauncher getSignInLauncher() {
        SignInLauncher signInLauncher = this.signInLauncher;
        if (signInLauncher != null) {
            return signInLauncher;
        }
        Intrinsics.m123828w("signInLauncher");
        return null;
    }

    @NotNull
    public final SystemEventLogger getSystemLogger() {
        SystemEventLogger systemEventLogger = this.systemLogger;
        if (systemEventLogger != null) {
            return systemEventLogger;
        }
        Intrinsics.m123828w("systemLogger");
        return null;
    }

    @Override // com.expedia.shoppingnavigation.Hilt_ShoppingNavigationActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object serializableExtra;
        final LineOfBusiness deepLinkLob;
        super.onCreate(savedInstanceState);
        C1514l.m4777b(this, null, null, 3, null);
        Companion companion = INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        HttpUrl shoppingActivityDeepLink = companion.getShoppingActivityDeepLink(intent);
        if (shoppingActivityDeepLink == null || (deepLinkLob = UniversalDeepLinkParserKt.parseDeepLinkLob(shoppingActivityDeepLink, getShoppingDeepLinkHandler())) == null) {
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            if (Build.VERSION.SDK_INT >= 33) {
                serializableExtra = intent2.getSerializableExtra(PRODUCT_GRAPH_SHOPPING_KEY_LOB, LineOfBusiness.class);
            } else {
                Object serializableExtra2 = intent2.getSerializableExtra(PRODUCT_GRAPH_SHOPPING_KEY_LOB);
                if (!(serializableExtra2 instanceof LineOfBusiness)) {
                    serializableExtra2 = null;
                }
                serializableExtra = (LineOfBusiness) serializableExtra2;
            }
            deepLinkLob = (LineOfBusiness) serializableExtra;
            if (deepLinkLob == null) {
                deepLinkLob = LineOfBusiness.NONE;
            }
        }
        ShoppingDeeplinkParser shoppingDeeplinkParser = ShoppingDeeplinkParser.INSTANCE;
        ShoppingDeepLinkHandler shoppingDeepLinkHandler = getShoppingDeepLinkHandler();
        String dateFormat = getPointOfSaleSource().getPointOfSale().getDateFormat();
        Intrinsics.checkNotNullExpressionValue(dateFormat, "getDateFormat(...)");
        final String deepLinkRoute = shoppingDeeplinkParser.parseDeepLinkRoute(deepLinkLob, shoppingActivityDeepLink, shoppingDeepLinkHandler, dateFormat);
        if (deepLinkRoute != null) {
            C21021e.m61612b(this, null, C76975c.m241306c(-247804969, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.shoppingnavigation.ShoppingNavigationActivity$onCreate$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-247804969, i14, -1, "com.expedia.shoppingnavigation.ShoppingNavigationActivity.onCreate.<anonymous>.<anonymous> (ShoppingNavigationActivity.kt:67)");
                    }
                    final LineOfBusiness lineOfBusiness = deepLinkLob;
                    final ShoppingNavigationActivity shoppingNavigationActivity = this;
                    final String str = deepLinkRoute;
                    Function0.m31516e(C76975c.m241308e(-1231564163, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.shoppingnavigation.ShoppingNavigationActivity$onCreate$1$1.1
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
                                C3049b.m12472S(-1231564163, i15, -1, "com.expedia.shoppingnavigation.ShoppingNavigationActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (ShoppingNavigationActivity.kt:68)");
                            }
                            C53504v1<LineOfBusiness> c53504v1M167645d = UniversalLocalProviderKt.getLocalLobProvider().m167645d(lineOfBusiness);
                            final ShoppingNavigationActivity shoppingNavigationActivity2 = shoppingNavigationActivity;
                            final LineOfBusiness lineOfBusiness2 = lineOfBusiness;
                            final String str2 = str;
                            C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-2068748867, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.shoppingnavigation.ShoppingNavigationActivity.onCreate.1.1.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                    invoke(interfaceC3048a3, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                        interfaceC3048a3.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-2068748867, i16, -1, "com.expedia.shoppingnavigation.ShoppingNavigationActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShoppingNavigationActivity.kt:71)");
                                    }
                                    Intent intent3 = shoppingNavigationActivity2.getIntent();
                                    Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
                                    ShoppingActionRouter shoppingActionRouter = new ShoppingActionRouter(lineOfBusiness2, shoppingNavigationActivity2.getNavActionHandler(), shoppingNavigationActivity2.getSystemLogger(), shoppingNavigationActivity2.getEgWebViewLauncher());
                                    C1525t onBackPressedDispatcher = shoppingNavigationActivity2.getOnBackPressedDispatcher();
                                    Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
                                    ShoppingAppKt.ShoppingApp(ShoppingUIStateKt.rememberShoppingAppState(intent3, null, shoppingActionRouter, onBackPressedDispatcher, shoppingNavigationActivity2.getSignInLauncher(), interfaceC3048a3, 0, 2), null, str2, interfaceC3048a3, 0, 2);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), 1, null);
        }
    }

    public final void setEgMapMemoryLogger(@NotNull EGMapMemoryLogger eGMapMemoryLogger) {
        Intrinsics.checkNotNullParameter(eGMapMemoryLogger, "<set-?>");
        this.egMapMemoryLogger = eGMapMemoryLogger;
    }

    public final void setEgWebViewLauncher(@NotNull EGWebViewLauncher eGWebViewLauncher) {
        Intrinsics.checkNotNullParameter(eGWebViewLauncher, "<set-?>");
        this.egWebViewLauncher = eGWebViewLauncher;
    }

    public final void setNavActionHandler(@NotNull GlobalNavActionHandler globalNavActionHandler) {
        Intrinsics.checkNotNullParameter(globalNavActionHandler, "<set-?>");
        this.navActionHandler = globalNavActionHandler;
    }

    public final void setPointOfSaleSource(@NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "<set-?>");
        this.pointOfSaleSource = pointOfSaleSource;
    }

    public final void setShoppingDeepLinkHandler(@NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler) {
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "<set-?>");
        this.shoppingDeepLinkHandler = shoppingDeepLinkHandler;
    }

    public final void setSignInLauncher(@NotNull SignInLauncher signInLauncher) {
        Intrinsics.checkNotNullParameter(signInLauncher, "<set-?>");
        this.signInLauncher = signInLauncher;
    }

    public final void setSystemLogger(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "<set-?>");
        this.systemLogger = systemEventLogger;
    }
}
