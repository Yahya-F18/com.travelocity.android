package com.expedia.bookings.activity;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import androidx.view.result.ActivityResult;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelper;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.ChatBotTracking;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.HttpUrlParser;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28658m;
import sw3.AbstractC70099b;

/* compiled from: ChatBotWebViewActivity.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 F2\u00020\u0001:\u0002FGB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\nR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00102R0\u00107\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020605\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R0\u0010@\u001a\u0010\u0012\f\u0012\n ?*\u0004\u0018\u00010>0>0=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006H"}, m122960d2 = {"Lcom/expedia/bookings/activity/ChatBotWebViewActivity;", "Lcom/expedia/bookings/activity/WebViewActivity;", "<init>", "()V", "", "url", "Landroid/webkit/WebResourceRequest;", ReqResponseLog.KEY_REQUEST, "", "handleUrlLoading", "(Ljava/lang/String;Landroid/webkit/WebResourceRequest;)Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onStop", IdentifiersLandingPage.TEST_TAG_LOADING, "setLoading", "(Z)V", "shouldOverrideUrlLoading", "Lcom/expedia/bookings/tracking/ChatBotTracking;", "chatBotTracking", "Lcom/expedia/bookings/tracking/ChatBotTracking;", "getChatBotTracking", "()Lcom/expedia/bookings/tracking/ChatBotTracking;", "setChatBotTracking", "(Lcom/expedia/bookings/tracking/ChatBotTracking;)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "setSystemEventLogger", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;", "communicationCenterDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;", "getCommunicationCenterDeepLinkParserHelper", "()Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;", "setCommunicationCenterDeepLinkParserHelper", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "pageName", "Ljava/lang/String;", "trackingPageName", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "filePathCallback", "Landroid/webkit/ValueCallback;", "getFilePathCallback", "()Landroid/webkit/ValueCallback;", "setFilePathCallback", "(Landroid/webkit/ValueCallback;)V", "Lf/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "filePickerLauncher", "Lf/b;", "getFilePickerLauncher", "()Lf/b;", "setFilePickerLauncher", "(Lf/b;)V", "Companion", "IntentBuilder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public class ChatBotWebViewActivity extends Hilt_ChatBotWebViewActivity {
    public ChatBotTracking chatBotTracking;
    public CommunicationCenterDeepLinkParserHelper communicationCenterDeepLinkParserHelper;
    private ValueCallback<Uri[]> filePathCallback;

    @NotNull
    private AbstractC26144b<Intent> filePickerLauncher;
    public SystemEventLogger systemEventLogger;
    public TnLEvaluator tnLEvaluator;
    public static final int $stable = 8;

    @NotNull
    private static final String ARG_PAGE_NAME = "ARG_PAGE_NAME";

    @NotNull
    private static final String ARG_TRACKING_PAGE_NAME = "ARG_TRACKING_PAGE_NAME";

    @NotNull
    private static final String ARG_TITLE = "ARG_TITLE";

    @NotNull
    private String pageName = "";

    @NotNull
    private String trackingPageName = "";

    /* compiled from: ChatBotWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/activity/ChatBotWebViewActivity$IntentBuilder;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "setPageName", "pageName", "", "setTrackingPageName", "trackingPageName", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class IntentBuilder extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IntentBuilder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            getIntent().setClass(context, ChatBotWebViewActivity.class);
        }

        public final WebViewActivity.IntentBuilder setPageName(@NotNull String pageName) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            getIntent().putExtra(ChatBotWebViewActivity.ARG_PAGE_NAME, pageName);
            return this;
        }

        public final WebViewActivity.IntentBuilder setTrackingPageName(@NotNull String trackingPageName) {
            Intrinsics.checkNotNullParameter(trackingPageName, "trackingPageName");
            getIntent().putExtra(ChatBotWebViewActivity.ARG_TRACKING_PAGE_NAME, trackingPageName);
            return this;
        }
    }

    public ChatBotWebViewActivity() {
        AbstractC26144b<Intent> abstractC26144bRegisterForActivityResult = registerForActivityResult(new C28658m(), new InterfaceC26143a() { // from class: com.expedia.bookings.activity.d
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                ChatBotWebViewActivity.filePickerLauncher$lambda$7(this.f47306a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC26144bRegisterForActivityResult, "registerForActivityResult(...)");
        this.filePickerLauncher = abstractC26144bRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void filePickerLauncher$lambda$7(ChatBotWebViewActivity chatBotWebViewActivity, ActivityResult activityResult) {
        Uri uri;
        if (chatBotWebViewActivity.filePathCallback != null) {
            if (activityResult.m4785b() == -1) {
                Intent intentM4784a = activityResult.m4784a();
                ArrayList arrayList = new ArrayList();
                if (intentM4784a != null) {
                    ClipData clipData = intentM4784a.getClipData();
                    if (clipData != null) {
                        int itemCount = clipData.getItemCount();
                        for (int i14 = 0; i14 < itemCount; i14++) {
                            ClipData.Item itemAt = clipData.getItemAt(i14);
                            if (itemAt != null && (uri = itemAt.getUri()) != null) {
                                String string = uri.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                if (string.length() <= 0) {
                                    uri = null;
                                }
                                if (uri != null) {
                                    arrayList.add(uri);
                                }
                            }
                        }
                    } else {
                        Uri data = intentM4784a.getData();
                        if (data != null) {
                            String string2 = data.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            if (string2.length() <= 0) {
                                data = null;
                            }
                            if (data != null) {
                                arrayList.add(data);
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    ValueCallback<Uri[]> valueCallback = chatBotWebViewActivity.filePathCallback;
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(null);
                    }
                } else {
                    ValueCallback<Uri[]> valueCallback2 = chatBotWebViewActivity.filePathCallback;
                    if (valueCallback2 != 0) {
                        valueCallback2.onReceiveValue(arrayList.toArray(new Uri[0]));
                    }
                }
            } else {
                ValueCallback<Uri[]> valueCallback3 = chatBotWebViewActivity.filePathCallback;
                if (valueCallback3 != null) {
                    valueCallback3.onReceiveValue(null);
                }
            }
        }
        chatBotWebViewActivity.filePathCallback = null;
    }

    private final boolean handleUrlLoading(String url, WebResourceRequest request) {
        HttpUrl httpUrl = new HttpUrlParser().parse(url);
        if (httpUrl == null) {
            return false;
        }
        if (getCommunicationCenterDeepLinkParserHelper().isCommunicationCenterDeepLink(httpUrl)) {
            CommunicationCenterDeepLink fromHttpUrl = getCommunicationCenterDeepLinkParserHelper().parseFromHttpUrl(httpUrl);
            Intent intent = new Intent(this, (Class<?>) PhoneLaunchActivity.class);
            intent.setFlags(603979776);
            AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
            aVar.getSerializersModule();
            intent.putExtra(PhoneLaunchActivity.ARG_COMMUNICATION_CENTER_ID, aVar.mo175549c(CommunicationCenterDeepLink.INSTANCE.serializer(), fromHttpUrl));
            startActivity(intent);
            return true;
        }
        if (request == null || request.isRedirect()) {
            return false;
        }
        Intent intent2 = new Intent(this, (Class<?>) ChatBotWebViewActivity.class);
        intent2.putExtra(Constants.ARG_URL, httpUrl.url().toString());
        intent2.putExtra(ARG_TITLE, " ");
        startActivity(intent2);
        return true;
    }

    @NotNull
    public final ChatBotTracking getChatBotTracking() {
        ChatBotTracking chatBotTracking = this.chatBotTracking;
        if (chatBotTracking != null) {
            return chatBotTracking;
        }
        Intrinsics.m123828w("chatBotTracking");
        return null;
    }

    @NotNull
    public final CommunicationCenterDeepLinkParserHelper getCommunicationCenterDeepLinkParserHelper() {
        CommunicationCenterDeepLinkParserHelper communicationCenterDeepLinkParserHelper = this.communicationCenterDeepLinkParserHelper;
        if (communicationCenterDeepLinkParserHelper != null) {
            return communicationCenterDeepLinkParserHelper;
        }
        Intrinsics.m123828w("communicationCenterDeepLinkParserHelper");
        return null;
    }

    public final ValueCallback<Uri[]> getFilePathCallback() {
        return this.filePathCallback;
    }

    @NotNull
    public final AbstractC26144b<Intent> getFilePickerLauncher() {
        return this.filePickerLauncher;
    }

    @NotNull
    public final SystemEventLogger getSystemEventLogger() {
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        if (systemEventLogger != null) {
            return systemEventLogger;
        }
        Intrinsics.m123828w("systemEventLogger");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @Override // com.expedia.bookings.activity.Hilt_ChatBotWebViewActivity, com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra(ARG_PAGE_NAME);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.pageName = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(ARG_TRACKING_PAGE_NAME);
        this.trackingPageName = stringExtra2 != null ? stringExtra2 : "";
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (isFinishing()) {
            getChatBotTracking().trackChatBotWebViewClose(this.trackingPageName);
        }
    }

    public final void setChatBotTracking(@NotNull ChatBotTracking chatBotTracking) {
        Intrinsics.checkNotNullParameter(chatBotTracking, "<set-?>");
        this.chatBotTracking = chatBotTracking;
    }

    public final void setCommunicationCenterDeepLinkParserHelper(@NotNull CommunicationCenterDeepLinkParserHelper communicationCenterDeepLinkParserHelper) {
        Intrinsics.checkNotNullParameter(communicationCenterDeepLinkParserHelper, "<set-?>");
        this.communicationCenterDeepLinkParserHelper = communicationCenterDeepLinkParserHelper;
    }

    public final void setFilePathCallback(ValueCallback<Uri[]> valueCallback) {
        this.filePathCallback = valueCallback;
    }

    public final void setFilePickerLauncher(@NotNull AbstractC26144b<Intent> abstractC26144b) {
        Intrinsics.checkNotNullParameter(abstractC26144b, "<set-?>");
        this.filePickerLauncher = abstractC26144b;
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public void setLoading(boolean loading) {
        super.setLoading(false);
    }

    public final void setSystemEventLogger(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "<set-?>");
        this.systemEventLogger = systemEventLogger;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public boolean shouldOverrideUrlLoading(@NotNull String url, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(url, "url");
        return handleUrlLoading(url, request);
    }
}
