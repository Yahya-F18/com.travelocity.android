package com.expedia.p148vm.launch;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import au3.C5429d;
import com.expedia.analytics.legacy.carnival.model.PushNotificationConstants;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.deeplink.DeepLinkHandlerUtil;
import com.expedia.bookings.deeplink.DeepLinkIntentExtra;
import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.hob.HobDeeplinkParser;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.notification.INotificationUtils;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.DeepLinkUtils;
import com.expedia.bookings.utils.HttpUrlParser;
import com.expedia.bookings.utils.SEOCIDProvider;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.util.CGPSerializableMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41080w;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: DeepLinkHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001LBY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J7\u0010&\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\"H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b.\u0010\u001bJ\u0017\u0010/\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u0010\u001bJ\u0017\u00100\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u0010\u001bJ\u0019\u00101\u001a\u0004\u0018\u00010+2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b3\u0010\u001bJ\u0019\u00104\u001a\u0004\u0018\u00010+2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b4\u00102J\u0017\u00105\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u0010\u001bJ#\u00106\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b6\u0010!J\r\u00107\u001a\u00020\u001e¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010>R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010?R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010@R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010AR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER!\u0010K\u001a\b\u0012\u0004\u0012\u00020+0F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006M"}, m122960d2 = {"Lcom/expedia/vm/launch/DeepLinkHandler;", "", "Lcom/expedia/bookings/utils/DeepLinkUtils;", "deepLinkUtils", "Lcom/expedia/bookings/utils/HttpUrlParser;", "httpUrlParser", "Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;", "deepLinkHandlerUtil", "Lcom/expedia/bookings/utils/SEOCIDProvider;", "seocidProvider", "Lcom/expedia/bookings/deeplink/DeepLinkIntentExtra;", "deepLinkIntentExtra", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "deepLinkLogger", "Lcom/expedia/bookings/notification/INotificationUtils;", "notificationUtils", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "platformEntryDataCollector", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;", "googleEngageTelemetry", "<init>", "(Lcom/expedia/bookings/utils/DeepLinkUtils;Lcom/expedia/bookings/utils/HttpUrlParser;Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;Lcom/expedia/bookings/utils/SEOCIDProvider;Lcom/expedia/bookings/deeplink/DeepLinkIntentExtra;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/deeplink/DeepLinkLogger;Lcom/expedia/bookings/notification/INotificationUtils;Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;)V", "Landroid/content/Intent;", "", "deeplinkIsFromSalesforcePush", "(Landroid/content/Intent;)Z", CancelUrlParams.intent, "Lkotlin/Function0;", "", "onFinish", "handleDeepLinkFromIntent", "(Landroid/content/Intent;Lkotlin/jvm/functions/Function0;)V", "Landroid/net/Uri;", "uri", "Landroid/os/Bundle;", "bundle", "handleDeepLinkUri", "(Landroid/net/Uri;Landroid/os/Bundle;Lkotlin/jvm/functions/Function0;Landroid/content/Intent;)V", "url", "trackCollectionsOpen", "(Landroid/net/Uri;)V", "", "getDeeplinkUriString", "(Landroid/net/Uri;)Ljava/lang/String;", "skipSearchFormOnBack", "skipTripHomeOnBack", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, "deferredDeepLink", "(Landroid/content/Intent;)Ljava/lang/String;", Constants.SAVE_PREVIOUS_HOTEL_PAGE, "getDeepLinkReferrer", FlightsConstants.SHOW_CLOSE_BUTTON, "handleDeepLink", "onDestroy", "()V", "Lcom/expedia/bookings/utils/DeepLinkUtils;", "Lcom/expedia/bookings/utils/HttpUrlParser;", "Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;", "Lcom/expedia/bookings/utils/SEOCIDProvider;", "Lcom/expedia/bookings/deeplink/DeepLinkIntentExtra;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "Lcom/expedia/bookings/notification/INotificationUtils;", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "", "ignoredPaths$delegate", "Lkotlin/Lazy;", "getIgnoredPaths", "()Ljava/util/Set;", "ignoredPaths", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DeepLinkHandler {

    @Deprecated
    @NotNull
    public static final String URL = "url";

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final DeepLinkHandlerUtil deepLinkHandlerUtil;

    @NotNull
    private final DeepLinkIntentExtra deepLinkIntentExtra;

    @NotNull
    private final DeepLinkLogger deepLinkLogger;

    @NotNull
    private final DeepLinkUtils deepLinkUtils;

    @NotNull
    private final GoogleEngageTelemetry googleEngageTelemetry;

    @NotNull
    private final HttpUrlParser httpUrlParser;

    /* renamed from: ignoredPaths$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy ignoredPaths;

    @NotNull
    private final INotificationUtils notificationUtils;

    @NotNull
    private final PlatformEntryDataCollector platformEntryDataCollector;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final SEOCIDProvider seocidProvider;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: DeepLinkHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/vm/launch/DeepLinkHandler$Companion;", "", "<init>", "()V", "URL", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DeepLinkHandler(@NotNull DeepLinkUtils deepLinkUtils, @NotNull HttpUrlParser httpUrlParser, @NotNull DeepLinkHandlerUtil deepLinkHandlerUtil, @NotNull SEOCIDProvider seocidProvider, @NotNull DeepLinkIntentExtra deepLinkIntentExtra, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull DeepLinkLogger deepLinkLogger, @NotNull INotificationUtils notificationUtils, @NotNull PlatformEntryDataCollector platformEntryDataCollector, @NotNull GoogleEngageTelemetry googleEngageTelemetry) {
        Intrinsics.checkNotNullParameter(deepLinkUtils, "deepLinkUtils");
        Intrinsics.checkNotNullParameter(httpUrlParser, "httpUrlParser");
        Intrinsics.checkNotNullParameter(deepLinkHandlerUtil, "deepLinkHandlerUtil");
        Intrinsics.checkNotNullParameter(seocidProvider, "seocidProvider");
        Intrinsics.checkNotNullParameter(deepLinkIntentExtra, "deepLinkIntentExtra");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(deepLinkLogger, "deepLinkLogger");
        Intrinsics.checkNotNullParameter(notificationUtils, "notificationUtils");
        Intrinsics.checkNotNullParameter(platformEntryDataCollector, "platformEntryDataCollector");
        Intrinsics.checkNotNullParameter(googleEngageTelemetry, "googleEngageTelemetry");
        this.deepLinkUtils = deepLinkUtils;
        this.httpUrlParser = httpUrlParser;
        this.deepLinkHandlerUtil = deepLinkHandlerUtil;
        this.seocidProvider = seocidProvider;
        this.deepLinkIntentExtra = deepLinkIntentExtra;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.deepLinkLogger = deepLinkLogger;
        this.notificationUtils = notificationUtils;
        this.platformEntryDataCollector = platformEntryDataCollector;
        this.googleEngageTelemetry = googleEngageTelemetry;
        this.compositeDisposable = new C83961b();
        this.ignoredPaths = C5429d.m25160c(C41080w.m123628d("/rewards/targetoffer"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean deeplinkIsFromSalesforcePush(Intent intent) {
        Bundle extras = intent.getExtras();
        return BoolExtensionsKt.orFalse(Boolean.valueOf(C41405k.m130399B(extras != null ? extras.getString("_sid", "") : null, PushNotificationConstants.KEY_PUSH_SFMC_PROVIDER_VALUE, false, 2, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String deferredDeepLink(Intent intent) {
        return intent.getStringExtra(Constants.DEFERRED_DEEPLINK_EXTRA_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDeepLinkReferrer(Intent intent) {
        Parcelable parcelableExtra;
        if (Build.VERSION.SDK_INT >= 33) {
            parcelableExtra = (Parcelable) intent.getParcelableExtra("android.intent.extra.REFERRER", Parcelable.class);
        } else {
            parcelableExtra = intent.getParcelableExtra("android.intent.extra.REFERRER");
            if (parcelableExtra == null) {
                parcelableExtra = null;
            }
        }
        if (parcelableExtra != null) {
            return parcelableExtra.toString();
        }
        return null;
    }

    private final String getDeeplinkUriString(Uri uri) {
        if (this.productFlavourFeatureConfig.shouldChangeSchema()) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return C41405k.m130407J(string, HobDeeplinkParser.INSTANCE.getHobScheme(), CarSearchUrlQueryParams.SCHEME_HTTPS, false, 4, null);
        }
        String string2 = uri.toString();
        Intrinsics.m123812g(string2);
        return string2;
    }

    private final Set<String> getIgnoredPaths() {
        return (Set) this.ignoredPaths.getValue();
    }

    private final void handleDeepLinkFromIntent(Intent intent, Function0<Unit> onFinish) {
        Uri data = intent.getData();
        Bundle extras = intent.getExtras();
        this.platformEntryDataCollector.updateReferrer(getDeepLinkReferrer(intent));
        if (data != null && data.getHost() != null) {
            handleDeepLinkUri(data, extras, onFinish, intent);
        } else {
            DeepLinkLogger.DefaultImpls.logDeepLinkFailure$default(this.deepLinkLogger, data != null ? data.toString() : null, extras != null ? extras.toString() : null, null, 4, null);
            onFinish.invoke();
        }
    }

    private final void handleDeepLinkUri(final Uri uri, final Bundle bundle, final Function0<Unit> onFinish, final Intent intent) {
        Object serializableExtra;
        CGPSerializableMap cGPSerializableMap;
        Object serializableExtra2;
        final boolean booleanExtra = intent.getBooleanExtra("isInternalDeepLink", false);
        boolean zK0 = CollectionsKt.m123339k0(getIgnoredPaths(), uri.getPath());
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33) {
            serializableExtra = intent.getSerializableExtra(BranchConstants.CGP_BRANCH_MAP, CGPSerializableMap.class);
        } else {
            Object serializableExtra3 = intent.getSerializableExtra(BranchConstants.CGP_BRANCH_MAP);
            if (!(serializableExtra3 instanceof CGPSerializableMap)) {
                serializableExtra3 = null;
            }
            serializableExtra = (CGPSerializableMap) serializableExtra3;
        }
        if (serializableExtra != null) {
            if (i14 >= 33) {
                serializableExtra2 = intent.getSerializableExtra(BranchConstants.CGP_BRANCH_MAP, CGPSerializableMap.class);
            } else {
                Object serializableExtra4 = intent.getSerializableExtra(BranchConstants.CGP_BRANCH_MAP);
                if (!(serializableExtra4 instanceof CGPSerializableMap)) {
                    serializableExtra4 = null;
                }
                serializableExtra2 = (CGPSerializableMap) serializableExtra4;
            }
            cGPSerializableMap = (CGPSerializableMap) serializableExtra2;
        } else {
            cGPSerializableMap = null;
        }
        trackCollectionsOpen(uri);
        InterfaceC83962c interfaceC83962cSubscribe = this.deepLinkUtils.parseAndTrackDeepLink(this.httpUrlParser.parse(getDeeplinkUriString(uri)), getDeepLinkReferrer(intent), booleanExtra || zK0, cGPSerializableMap != null ? cGPSerializableMap.getData() : null).doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.vm.launch.DeepLinkHandler.handleDeepLinkUri.1
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Bundle bundle2;
                Intrinsics.checkNotNullParameter(it, "it");
                if (DeepLinkHandler.this.deeplinkIsFromSalesforcePush(intent) && (bundle2 = bundle) != null) {
                    DeepLinkHandler.this.notificationUtils.trackSFMCPushClick(uri, bundle2);
                }
                boolean booleanExtra2 = intent.getBooleanExtra("buildNewTask", true);
                boolean zIsSEOReferrer = DeepLinkHandler.this.seocidProvider.isSEOReferrer(DeepLinkHandler.this.getDeepLinkReferrer(intent));
                DeepLinkHandler.this.deepLinkIntentExtra.setOpenLaunchScreenOnBack(DeepLinkHandler.this.openLaunchScreenOnBack(intent));
                DeepLinkHandler.this.deepLinkIntentExtra.setSkipSearchFormOnBack(DeepLinkHandler.this.skipSearchFormOnBack(intent));
                DeepLinkHandler.this.deepLinkIntentExtra.setSkipTripHomeOnBack(DeepLinkHandler.this.skipTripHomeOnBack(intent));
                DeepLinkHandler.this.deepLinkIntentExtra.setSavePreviousHotelPage(DeepLinkHandler.this.savePreviousHotelPage(intent));
                DeepLinkHandler.this.deepLinkIntentExtra.setShowCloseButton(DeepLinkHandler.this.showCloseButton(intent));
                DeepLinkHandler.this.deepLinkIntentExtra.setIsInternalDeepLink(booleanExtra);
                DeepLinkHandlerUtil deepLinkHandlerUtil = DeepLinkHandler.this.deepLinkHandlerUtil;
                String scheme = uri.getScheme();
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                deepLinkHandlerUtil.parseAndRouteDeeplink(scheme, string, DeepLinkHandler.this.deferredDeepLink(intent), booleanExtra2, onFinish, zIsSEOReferrer);
            }
        }).onErrorResumeNext(new InterfaceC88525o() { // from class: com.expedia.vm.launch.DeepLinkHandler.handleDeepLinkUri.2
            @Override // zs3.InterfaceC88525o
            public final InterfaceC80854v<? extends Unit> apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return AbstractC80849q.just(Unit.f159932a);
            }
        }).subscribe();
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean openLaunchScreenOnBack(Intent intent) {
        return intent.getBooleanExtra(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean savePreviousHotelPage(Intent intent) {
        return intent.getBooleanExtra(Constants.SAVE_PREVIOUS_HOTEL_PAGE, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean showCloseButton(Intent intent) {
        return intent.getBooleanExtra(Constants.SHOW_CLOSE_BUTTON, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean skipSearchFormOnBack(Intent intent) {
        return intent.getBooleanExtra(Codes.INFOSITE_DEEPLINK_DONT_BACK_TO_SEARCH, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean skipTripHomeOnBack(Intent intent) {
        return intent.getBooleanExtra(Codes.TRIPS_DEEPLINK_SKIP_TO_HOME_ON_BACK, false);
    }

    private final void trackCollectionsOpen(Uri url) {
        if (Intrinsics.m123810e(url.getQueryParameter("source"), UIListItemIds.DEALS_COLLECTION_CAROUSEL)) {
            GoogleEngageTelemetry.logEvent$default(this.googleEngageTelemetry, "DeepLinkHandler", GoogleEngageEventType.COLLECTIONS_APP_OPEN, C41076s.m123584f(TuplesKt.m122991a("url", url.toString())), null, 8, null);
        }
    }

    public final void handleDeepLink(@NotNull Intent intent, @NotNull Function0<Unit> onFinish) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        handleDeepLinkFromIntent(intent, onFinish);
    }

    public final void onDestroy() {
        this.compositeDisposable.m264282e();
    }
}
