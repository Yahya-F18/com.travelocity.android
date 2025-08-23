package com.expedia.creditcard.utils;

import android.app.Activity;
import android.content.Context;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.deeplink.HomeDeepLink;
import com.expedia.bookings.deeplink.HomeDeepLinkParserHelper;
import com.expedia.bookings.deeplink.UniversalDeepLinkParser;
import com.expedia.bookings.platformfeatures.p085di.AppString;
import com.expedia.bookings.platformfeatures.p085di.AppStrings;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardInternalLinkRouter.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/creditcard/utils/CreditCardInternalLinkRouter;", "", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "uriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "universalDeepLinkParser", "Lcom/expedia/bookings/deeplink/UniversalDeepLinkParser;", "homeDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/HomeDeepLinkParserHelper;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "brand", "", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/deeplink/UniversalDeepLinkParser;Lcom/expedia/bookings/deeplink/HomeDeepLinkParserHelper;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Ljava/lang/String;)V", PlaceTypes.ROUTE, "", "link", "context", "Landroid/content/Context;", "mode", "Lcom/expedia/creditcard/utils/CreditCardInternalLinkRouter$RouteMode;", "routeToWebViewActivity", "routeToDeeplinkRouterActivity", "isNotRecognizedAsDeeplink", "", "RouteMode", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardInternalLinkRouter {
    public static final int $stable = 8;

    @NotNull
    private final String brand;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private final HomeDeepLinkParserHelper homeDeepLinkParserHelper;

    @NotNull
    private final UniversalDeepLinkParser universalDeepLinkParser;

    @NotNull
    private final UriProvider uriProvider;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CreditCardInternalLinkRouter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/creditcard/utils/CreditCardInternalLinkRouter$RouteMode;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "WEBVIEW", "DEEPLINK", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RouteMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RouteMode[] $VALUES;
        public static final RouteMode AUTO = new RouteMode("AUTO", 0);
        public static final RouteMode WEBVIEW = new RouteMode("WEBVIEW", 1);
        public static final RouteMode DEEPLINK = new RouteMode("DEEPLINK", 2);

        private static final /* synthetic */ RouteMode[] $values() {
            return new RouteMode[]{AUTO, WEBVIEW, DEEPLINK};
        }

        static {
            RouteMode[] routeModeArr$values = $values();
            $VALUES = routeModeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(routeModeArr$values);
        }

        private RouteMode(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<RouteMode> getEntries() {
            return $ENTRIES;
        }

        public static RouteMode valueOf(String str) {
            return (RouteMode) Enum.valueOf(RouteMode.class, str);
        }

        public static RouteMode[] values() {
            return (RouteMode[]) $VALUES.clone();
        }
    }

    /* compiled from: CreditCardInternalLinkRouter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RouteMode.values().length];
            try {
                iArr[RouteMode.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RouteMode.DEEPLINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RouteMode.WEBVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CreditCardInternalLinkRouter(@NotNull DeepLinkIntentFactory deepLinkIntentFactory, @NotNull UriProvider uriProvider, @NotNull UniversalDeepLinkParser universalDeepLinkParser, @NotNull HomeDeepLinkParserHelper homeDeepLinkParserHelper, @NotNull EGWebViewLauncher webViewLauncher, @AppString(AppStrings.BRAND) @NotNull String brand) {
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(universalDeepLinkParser, "universalDeepLinkParser");
        Intrinsics.checkNotNullParameter(homeDeepLinkParserHelper, "homeDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.deepLinkIntentFactory = deepLinkIntentFactory;
        this.uriProvider = uriProvider;
        this.universalDeepLinkParser = universalDeepLinkParser;
        this.homeDeepLinkParserHelper = homeDeepLinkParserHelper;
        this.webViewLauncher = webViewLauncher;
        this.brand = brand;
    }

    private final boolean isNotRecognizedAsDeeplink(String link) {
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(link);
        return (httpUrl == null || this.homeDeepLinkParserHelper.isHomeUniversalUrl(httpUrl) || !(DeepLinkParser.DefaultImpls.parseDeepLink$default(this.universalDeepLinkParser, httpUrl, false, 2, null) instanceof HomeDeepLink)) ? false : true;
    }

    public static /* synthetic */ void route$default(CreditCardInternalLinkRouter creditCardInternalLinkRouter, String str, Context context, RouteMode routeMode, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            routeMode = RouteMode.AUTO;
        }
        creditCardInternalLinkRouter.route(str, context, routeMode);
    }

    private final void routeToDeeplinkRouterActivity(String link, Context context) {
        context.startActivity(DeepLinkIntentFactory.DefaultImpls.create$default(this.deepLinkIntentFactory, context, this.uriProvider.parse(link), false, false, false, false, 56, null));
    }

    private final void routeToWebViewActivity(String link, Context context) {
        EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(this.webViewLauncher, context, this.brand, link, null, true, false, false, false, false, false, 992, null);
    }

    public final void route(@NotNull String link, @NotNull Context context, @NotNull RouteMode mode) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (context instanceof Activity) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
            if (i14 == 1) {
                route(link, context);
            } else if (i14 == 2) {
                routeToDeeplinkRouterActivity(link, context);
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                routeToWebViewActivity(link, context);
            }
        }
    }

    private final void route(String link, Context context) {
        if (isNotRecognizedAsDeeplink(link)) {
            routeToWebViewActivity(link, context);
        } else {
            routeToDeeplinkRouterActivity(link, context);
        }
    }
}
