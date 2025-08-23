package com.facebook.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.internal.DialogC18627a;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57550b;
import oi3.C57555d0;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FacebookWebFallbackDialog.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m122960d2 = {"Lcom/facebook/internal/a;", "Lcom/facebook/internal/WebDialog;", "Landroid/content/Context;", "context", "", "url", "expectedRedirectUrl", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "w", "(Ljava/lang/String;)Landroid/os/Bundle;", "", "cancel", "()V", "", "s", "Z", "waitingForDialogToClose", "t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.internal.a */
/* loaded from: classes8.dex */
public final class DialogC18627a extends WebDialog {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: u */
    public static final String f60647u = DialogC18627a.class.getName();

    /* renamed from: s, reason: from kotlin metadata */
    public boolean waitingForDialogToClose;

    /* compiled from: FacebookWebFallbackDialog.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/facebook/internal/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "expectedRedirectUrl", "Lcom/facebook/internal/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/internal/a;", "", "OS_BACK_BUTTON_RESPONSE_TIMEOUT_MILLISECONDS", "I", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.internal.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final DialogC18627a m48995a(@NotNull Context context, @NotNull String url, @NotNull String expectedRedirectUrl) throws PackageManager.NameNotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(expectedRedirectUrl, "expectedRedirectUrl");
            WebDialog.m48961s(context);
            return new DialogC18627a(context, url, expectedRedirectUrl, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ DialogC18627a(Context context, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2);
    }

    /* renamed from: F */
    public static final void m48994F(DialogC18627a this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.cancel();
    }

    @Override // com.facebook.internal.WebDialog, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        WebView webView = getCom.expedia.cars.utils.CarsTestingTags.WEB_VIEW java.lang.String();
        if (!getIsPageFinished() || getIsListenerCalled() || webView == null || !webView.isShown()) {
            super.cancel();
        } else {
            if (this.waitingForDialogToClose) {
                return;
            }
            this.waitingForDialogToClose = true;
            webView.loadUrl(Intrinsics.m123821p("javascript:", "(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();"));
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: oi3.k
                @Override // java.lang.Runnable
                public final void run() {
                    DialogC18627a.m48994F(this.f228818d);
                }
            }, Constants.REVIEWS_SCREEN_LOADING_ANIMATION_DURATION);
        }
    }

    @Override // com.facebook.internal.WebDialog
    @NotNull
    /* renamed from: w */
    public Bundle mo48971w(String url) {
        Uri uri = Uri.parse(url);
        C57569k0 c57569k0 = C57569k0.f228819a;
        Bundle bundleM179937j0 = C57569k0.m179937j0(uri.getQuery());
        String string = bundleM179937j0.getString("bridge_args");
        bundleM179937j0.remove("bridge_args");
        if (!C57569k0.m179918X(string)) {
            try {
                bundleM179937j0.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", C57550b.m179795a(new JSONObject(string)));
            } catch (JSONException e14) {
                C57569k0 c57569k02 = C57569k0.f228819a;
                C57569k0.m179930f0(f60647u, "Unable to parse bridge_args JSON", e14);
            }
        }
        String string2 = bundleM179937j0.getString("method_results");
        bundleM179937j0.remove("method_results");
        if (!C57569k0.m179918X(string2)) {
            try {
                bundleM179937j0.putBundle("com.facebook.platform.protocol.RESULT_ARGS", C57550b.m179795a(new JSONObject(string2)));
            } catch (JSONException e15) {
                C57569k0 c57569k03 = C57569k0.f228819a;
                C57569k0.m179930f0(f60647u, "Unable to parse bridge_args JSON", e15);
            }
        }
        bundleM179937j0.remove("version");
        bundleM179937j0.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", C57555d0.m179827u());
        return bundleM179937j0;
    }

    public DialogC18627a(Context context, String str, String str2) {
        super(context, str);
        m48963A(str2);
    }
}
