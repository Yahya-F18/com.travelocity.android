package com.facebook.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.facebook.AccessToken;
import com.facebook.AsyncTaskC18753z;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.common.C18598R;
import com.facebook.internal.WebDialog;
import com.facebook.login.EnumC18694z;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import oi3.C57561g0;
import oi3.C57569k0;
import oi3.C57571l0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import ti3.C72602a;
import zi3.C87495a;

/* compiled from: WebDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 m2\u00020\u0001:\u0005nop@BB\u0019\b\u0014\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB?\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0006\u0010\u0012J/\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001aH\u0016¢\u0006\u0004\b&\u0010\u001cJ\u000f\u0010'\u001a\u00020\u001aH\u0014¢\u0006\u0004\b'\u0010\u001cJ\u000f\u0010(\u001a\u00020\u001aH\u0014¢\u0006\u0004\b(\u0010\u001cJ\u000f\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b)\u0010\u001cJ\u000f\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b*\u0010\u001cJ\u0017\u0010-\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\u0004H\u0004¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u001a¢\u0006\u0004\b8\u0010\u001cJ\u0019\u0010:\u001a\u00020\u001a2\b\u00109\u001a\u0004\u0018\u00010\fH\u0004¢\u0006\u0004\b:\u00101J\u0019\u0010=\u001a\u00020\u001a2\b\u0010<\u001a\u0004\u0018\u00010;H\u0004¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u001aH\u0016¢\u0006\u0004\b?\u0010\u001cR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010AR$\u0010I\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010P\u001a\u0004\u0018\u00010J2\b\u0010K\u001a\u0004\u0018\u00010J8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010`\u001a\b\u0018\u00010]R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R$\u0010e\u001a\u00020#2\u0006\u0010K\u001a\u00020#8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010bR$\u0010j\u001a\u00020#2\u0006\u0010K\u001a\u00020#8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bh\u0010b\u001a\u0004\bi\u0010dR\u0018\u0010l\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010k¨\u0006q"}, m122960d2 = {"Lcom/facebook/internal/WebDialog;", "Landroid/app/Dialog;", "Landroid/content/Context;", "context", "", "url", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "theme", "(Landroid/content/Context;Ljava/lang/String;I)V", "action", "Landroid/os/Bundle;", "parameters", "Lcom/facebook/login/z;", "targetApp", "Lcom/facebook/internal/WebDialog$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;ILcom/facebook/login/z;Lcom/facebook/internal/WebDialog$d;)V", "screenSize", "", "density", "noPaddingSize", "maxPaddingSize", "q", "(IFII)I", "", "o", "()V", SpacingElement.JSON_PROPERTY_MARGIN, "C", "(I)V", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "dismiss", "onStart", "onStop", "onDetachedFromWindow", "onAttachedToWindow", "Landroid/view/WindowManager$LayoutParams;", Navigation.CAR_SEARCH_PARAMS, "onWindowAttributesChanged", "(Landroid/view/WindowManager$LayoutParams;)V", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "expectedRedirectUrl", "A", "(Ljava/lang/String;)V", "urlString", "w", "(Ljava/lang/String;)Landroid/os/Bundle;", "x", "values", "z", "", "error", "y", "(Ljava/lang/Throwable;)V", "cancel", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "Lcom/facebook/internal/WebDialog$d;", "getOnCompleteListener", "()Lcom/facebook/internal/WebDialog$d;", "B", "(Lcom/facebook/internal/WebDialog$d;)V", "onCompleteListener", "Landroid/webkit/WebView;", "<set-?>", "g", "Landroid/webkit/WebView;", "r", "()Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "Landroid/app/ProgressDialog;", "h", "Landroid/app/ProgressDialog;", "spinner", "Landroid/widget/ImageView;", "i", "Landroid/widget/ImageView;", "crossImageView", "Landroid/widget/FrameLayout;", "j", "Landroid/widget/FrameLayout;", "contentFrameLayout", "Lcom/facebook/internal/WebDialog$e;", "k", "Lcom/facebook/internal/WebDialog$e;", "uploadTask", "l", "Z", "t", "()Z", "isListenerCalled", "m", "isDetached", "n", "u", "isPageFinished", "Landroid/view/WindowManager$LayoutParams;", "windowParams", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes8.dex */
public class WebDialog extends Dialog {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: q */
    public static final int f60619q = C18598R.style.com_facebook_activity_theme;

    /* renamed from: r */
    public static volatile int f60620r;

    /* renamed from: d, reason: from kotlin metadata */
    public String url;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String expectedRedirectUrl;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC18624d onCompleteListener;

    /* renamed from: g, reason: from kotlin metadata */
    public WebView webView;

    /* renamed from: h, reason: from kotlin metadata */
    public ProgressDialog spinner;

    /* renamed from: i, reason: from kotlin metadata */
    public ImageView crossImageView;

    /* renamed from: j, reason: from kotlin metadata */
    public FrameLayout contentFrameLayout;

    /* renamed from: k, reason: from kotlin metadata */
    public AsyncTaskC18625e uploadTask;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isListenerCalled;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isDetached;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isPageFinished;

    /* renamed from: o, reason: from kotlin metadata */
    public WindowManager.LayoutParams windowParams;

    /* compiled from: WebDialog.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\u0007\u0010\bJ=\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010!\u001a\u00020 8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010&\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u0014\u0010'\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001dR\u0014\u0010)\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\u001dR\u0014\u0010,\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u001dR\u0014\u0010-\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010$R\u0018\u0010.\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u001d¨\u00061"}, m122960d2 = {"Lcom/facebook/internal/WebDialog$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", "", "action", "Landroid/os/Bundle;", "parameters", "", "theme", "Lcom/facebook/internal/WebDialog$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/facebook/internal/WebDialog;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;ILcom/facebook/internal/WebDialog$d;)Lcom/facebook/internal/WebDialog;", "Lcom/facebook/login/z;", "targetApp", "d", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;ILcom/facebook/login/z;Lcom/facebook/internal/WebDialog$d;)Lcom/facebook/internal/WebDialog;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "e", "(I)V", "API_EC_DIALOG_CANCEL", "I", "BACKGROUND_GRAY", "DEFAULT_THEME", "", "DISABLE_SSL_CHECK_FOR_TESTING", "Z", "DISPLAY_TOUCH", "Ljava/lang/String;", "LOG_TAG", "MAX_PADDING_SCREEN_HEIGHT", "MAX_PADDING_SCREEN_WIDTH", "", "MIN_SCALE_FACTOR", "D", "NO_PADDING_SCREEN_HEIGHT", "NO_PADDING_SCREEN_WIDTH", "PLATFORM_DIALOG_PATH_REGEX", "initCallback", "Ljava/lang/Object;", "webDialogTheme", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.internal.WebDialog$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final int m48983a() {
            C57571l0.m180003l();
            return WebDialog.f60620r;
        }

        @JvmStatic
        /* renamed from: b */
        public final void m48984b(Context context) throws PackageManager.NameNotFoundException {
            if (context == null) {
                return;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if ((applicationInfo == null ? null : applicationInfo.metaData) != null && WebDialog.f60620r == 0) {
                    m48987e(applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: c */
        public final WebDialog m48985c(@NotNull Context context, String action, Bundle parameters, int theme, InterfaceC18624d listener) throws PackageManager.NameNotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            WebDialog.m48961s(context);
            return new WebDialog(context, action, parameters, theme, EnumC18694z.FACEBOOK, listener, null);
        }

        @JvmStatic
        @NotNull
        /* renamed from: d */
        public final WebDialog m48986d(@NotNull Context context, String action, Bundle parameters, int theme, @NotNull EnumC18694z targetApp, InterfaceC18624d listener) throws PackageManager.NameNotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(targetApp, "targetApp");
            WebDialog.m48961s(context);
            return new WebDialog(context, action, parameters, theme, targetApp, listener, null);
        }

        @JvmStatic
        /* renamed from: e */
        public final void m48987e(int theme) {
            if (theme == 0) {
                theme = WebDialog.f60619q;
            }
            WebDialog.f60620r = theme;
        }

        public Companion() {
        }
    }

    /* compiled from: WebDialog.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/facebook/internal/WebDialog$c;", "Landroid/webkit/WebViewClient;", "<init>", "(Lcom/facebook/internal/WebDialog;)V", "Landroid/webkit/WebView;", "view", "", "url", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "", "errorCode", "description", "failingUrl", "", "onReceivedError", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "Landroid/webkit/SslErrorHandler;", "handler", "Landroid/net/http/SslError;", "error", "onReceivedSslError", "(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V", "Landroid/graphics/Bitmap;", "favicon", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.internal.WebDialog$c */
    public final class C18623c extends WebViewClient {

        /* renamed from: a */
        public final /* synthetic */ WebDialog f60640a;

        public C18623c(WebDialog this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f60640a = this$0;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView view, @NotNull String url) {
            ProgressDialog progressDialog;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            if (!this.f60640a.isDetached && (progressDialog = this.f60640a.spinner) != null) {
                progressDialog.dismiss();
            }
            FrameLayout frameLayout = this.f60640a.contentFrameLayout;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            WebView webView = this.f60640a.getWebView();
            if (webView != null) {
                webView.setVisibility(0);
            }
            ImageView imageView = this.f60640a.crossImageView;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            this.f60640a.isPageFinished = true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@NotNull WebView view, @NotNull String url, Bitmap favicon) {
            ProgressDialog progressDialog;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            C57569k0 c57569k0 = C57569k0.f228819a;
            C57569k0.m179928e0("FacebookSDK.WebDialog", Intrinsics.m123821p("Webview loading URL: ", url));
            super.onPageStarted(view, url, favicon);
            if (this.f60640a.isDetached || (progressDialog = this.f60640a.spinner) == null) {
                return;
            }
            progressDialog.show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(@NotNull WebView view, int errorCode, @NotNull String description, @NotNull String failingUrl) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            super.onReceivedError(view, errorCode, description, failingUrl);
            this.f60640a.m48973y(new FacebookDialogException(description, errorCode, failingUrl));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(@NotNull WebView view, @NotNull SslErrorHandler handler, @NotNull SslError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(error, "error");
            super.onReceivedSslError(view, handler, error);
            handler.cancel();
            this.f60640a.m48973y(new FacebookDialogException(null, -11, null));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull String url) throws NumberFormatException {
            int i14;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            C57569k0 c57569k0 = C57569k0.f228819a;
            C57569k0.m179928e0("FacebookSDK.WebDialog", Intrinsics.m123821p("Redirect URL: ", url));
            Uri uri = Uri.parse(url);
            boolean z14 = uri.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", uri.getPath());
            if (!C41405k.m130413P(url, this.f60640a.expectedRedirectUrl, false, 2, null)) {
                if (C41405k.m130413P(url, "fbconnect://cancel", false, 2, null)) {
                    this.f60640a.cancel();
                    return true;
                }
                if (!z14 && !StringsKt.m130301U(url, "touch", false, 2, null)) {
                    try {
                        this.f60640a.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                        return true;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                return false;
            }
            Bundle bundleMo48971w = this.f60640a.mo48971w(url);
            String string = bundleMo48971w.getString("error");
            if (string == null) {
                string = bundleMo48971w.getString("error_type");
            }
            String string2 = bundleMo48971w.getString("error_msg");
            if (string2 == null) {
                string2 = bundleMo48971w.getString("error_message");
            }
            if (string2 == null) {
                string2 = bundleMo48971w.getString("error_description");
            }
            String string3 = bundleMo48971w.getString("error_code");
            if (string3 == null || C57569k0.m179918X(string3)) {
                i14 = -1;
            } else {
                try {
                    i14 = Integer.parseInt(string3);
                } catch (NumberFormatException unused2) {
                }
            }
            if (C57569k0.m179918X(string) && C57569k0.m179918X(string2) && i14 == -1) {
                this.f60640a.m48974z(bundleMo48971w);
            } else if ((string == null || !(Intrinsics.m123810e(string, "access_denied") || Intrinsics.m123810e(string, "OAuthAccessDeniedException"))) && i14 != 4201) {
                this.f60640a.m48973y(new FacebookServiceException(new FacebookRequestError(i14, string, string2), string2));
            } else {
                this.f60640a.cancel();
            }
            return true;
        }
    }

    /* compiled from: WebDialog.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/facebook/internal/WebDialog$d;", "", "Landroid/os/Bundle;", "values", "Lcom/facebook/FacebookException;", "error", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Bundle;Lcom/facebook/FacebookException;)V", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.internal.WebDialog$d */
    public interface InterfaceC18624d {
        /* renamed from: a */
        void mo48988a(Bundle values, FacebookException error);
    }

    /* compiled from: WebDialog.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0003\"\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R$\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u00150\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/facebook/internal/WebDialog$e;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "", "", "action", "Landroid/os/Bundle;", "parameters", "<init>", "(Lcom/facebook/internal/WebDialog;Ljava/lang/String;Landroid/os/Bundle;)V", "p0", "b", "([Ljava/lang/Void;)[Ljava/lang/String;", "results", "", "d", "([Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "Landroid/os/Bundle;", "Ljava/lang/Exception;", "Lkotlin/Exception;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Ljava/lang/Exception;", "exceptions", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.internal.WebDialog$e */
    public final class AsyncTaskC18625e extends AsyncTask<Void, Void, String[]> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String action;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Bundle parameters;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public Exception[] exceptions;

        /* renamed from: d */
        public final /* synthetic */ WebDialog f60644d;

        public AsyncTaskC18625e(@NotNull WebDialog this$0, @NotNull String action, Bundle parameters) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f60644d = this$0;
            this.action = action;
            this.parameters = parameters;
            this.exceptions = new Exception[0];
        }

        /* renamed from: c */
        public static final void m48990c(String[] results, int i14, AsyncTaskC18625e this$0, CountDownLatch latch, C18593b0 response) {
            FacebookRequestError error;
            String str;
            Intrinsics.checkNotNullParameter(results, "$results");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(latch, "$latch");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                error = response.getError();
                str = "Error staging photo.";
            } catch (Exception e14) {
                this$0.exceptions[i14] = e14;
            }
            if (error != null) {
                String strM48692c = error.m48692c();
                if (strM48692c != null) {
                    str = strM48692c;
                }
                throw new FacebookGraphResponseException(response, str);
            }
            JSONObject graphObject = response.getGraphObject();
            if (graphObject == null) {
                throw new FacebookException("Error staging photo.");
            }
            String strOptString = graphObject.optString("uri");
            if (strOptString == null) {
                throw new FacebookException("Error staging photo.");
            }
            results[i14] = strOptString;
            latch.countDown();
        }

        /* renamed from: b */
        public String[] m48991b(@NotNull Void... p04) {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                if (C72602a.m228783d(this)) {
                    return null;
                }
                try {
                    Intrinsics.checkNotNullParameter(p04, "p0");
                    String[] stringArray = this.parameters.getStringArray("media");
                    if (stringArray == null) {
                        return null;
                    }
                    final String[] strArr = new String[stringArray.length];
                    this.exceptions = new Exception[stringArray.length];
                    final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                    ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    AccessToken accessTokenM48650e = AccessToken.INSTANCE.m48650e();
                    try {
                        int length = stringArray.length - 1;
                        if (length >= 0) {
                            final int i14 = 0;
                            while (true) {
                                int i15 = i14 + 1;
                                if (isCancelled()) {
                                    Iterator it = concurrentLinkedQueue.iterator();
                                    while (it.hasNext()) {
                                        ((AsyncTaskC18753z) it.next()).cancel(true);
                                    }
                                    return null;
                                }
                                Uri uri = Uri.parse(stringArray[i14]);
                                if (C57569k0.m179920Z(uri)) {
                                    strArr[i14] = uri.toString();
                                    countDownLatch.countDown();
                                } else {
                                    GraphRequest.InterfaceC18579b interfaceC18579b = new GraphRequest.InterfaceC18579b() { // from class: oi3.p0
                                        @Override // com.facebook.GraphRequest.InterfaceC18579b
                                        /* renamed from: a */
                                        public final void mo3336a(C18593b0 c18593b0) {
                                            WebDialog.AsyncTaskC18625e.m48990c(strArr, i14, this, countDownLatch, c18593b0);
                                        }
                                    };
                                    C87495a c87495a = C87495a.f362282a;
                                    Intrinsics.checkNotNullExpressionValue(uri, "uri");
                                    concurrentLinkedQueue.add(C87495a.m274843a(accessTokenM48650e, uri, interfaceC18579b).m48726l());
                                }
                                if (i15 > length) {
                                    break;
                                }
                                i14 = i15;
                            }
                        }
                        countDownLatch.await();
                        return strArr;
                    } catch (Exception unused) {
                        Iterator it4 = concurrentLinkedQueue.iterator();
                        while (it4.hasNext()) {
                            ((AsyncTaskC18753z) it4.next()).cancel(true);
                        }
                        return null;
                    }
                } catch (Throwable th4) {
                    C72602a.m228781b(th4, this);
                    return null;
                }
            } catch (Throwable th5) {
                C72602a.m228781b(th5, this);
                return null;
            }
        }

        /* renamed from: d */
        public void m48992d(String[] results) {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                if (C72602a.m228783d(this)) {
                    return;
                }
                try {
                    ProgressDialog progressDialog = this.f60644d.spinner;
                    if (progressDialog != null) {
                        progressDialog.dismiss();
                    }
                    Exception[] excArr = this.exceptions;
                    int length = excArr.length;
                    int i14 = 0;
                    while (i14 < length) {
                        Exception exc = excArr[i14];
                        i14++;
                        if (exc != null) {
                            this.f60644d.m48973y(exc);
                            return;
                        }
                    }
                    if (results == null) {
                        this.f60644d.m48973y(new FacebookException("Failed to stage photos for web dialog"));
                        return;
                    }
                    List listM123146d = ArraysKt___ArraysJvmKt.m123146d(results);
                    if (listM123146d.contains(null)) {
                        this.f60644d.m48973y(new FacebookException("Failed to stage photos for web dialog"));
                        return;
                    }
                    C57569k0 c57569k0 = C57569k0.f228819a;
                    C57569k0.m179939k0(this.parameters, "media", new JSONArray((Collection) listM123146d));
                    this.f60644d.url = C57569k0.m179931g(C57561g0.m179867b(), C18749v.m49453w() + "/dialog/" + this.action, this.parameters).toString();
                    ImageView imageView = this.f60644d.crossImageView;
                    if (imageView == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    this.f60644d.m48965C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
                } catch (Throwable th4) {
                    C72602a.m228781b(th4, this);
                }
            } catch (Throwable th5) {
                C72602a.m228781b(th5, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.String[]] */
        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ String[] doInBackground(Void[] voidArr) {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                if (C72602a.m228783d(this)) {
                    return null;
                }
                try {
                    this = m48991b(voidArr);
                    return this;
                } catch (Throwable th4) {
                    C72602a.m228781b(th4, this);
                    return null;
                }
            } catch (Throwable th5) {
                C72602a.m228781b(th5, this);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(String[] strArr) {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                if (C72602a.m228783d(this)) {
                    return;
                }
                try {
                    m48992d(strArr);
                } catch (Throwable th4) {
                    C72602a.m228781b(th4, this);
                }
            } catch (Throwable th5) {
                C72602a.m228781b(th5, this);
            }
        }
    }

    /* compiled from: WebDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.internal.WebDialog$f */
    public /* synthetic */ class C18626f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f60645a;

        static {
            int[] iArr = new int[EnumC18694z.valuesCustom().length];
            iArr[EnumC18694z.INSTAGRAM.ordinal()] = 1;
            f60645a = iArr;
        }
    }

    public /* synthetic */ WebDialog(Context context, String str, Bundle bundle, int i14, EnumC18694z enumC18694z, InterfaceC18624d interfaceC18624d, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, bundle, i14, enumC18694z, interfaceC18624d);
    }

    /* renamed from: D */
    public static final boolean m48945D(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    /* renamed from: p */
    public static final void m48960p(WebDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cancel();
    }

    @JvmStatic
    /* renamed from: s */
    public static final void m48961s(Context context) throws PackageManager.NameNotFoundException {
        INSTANCE.m48984b(context);
    }

    /* renamed from: v */
    public static final void m48962v(WebDialog this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cancel();
    }

    /* renamed from: A */
    public final void m48963A(@NotNull String expectedRedirectUrl) {
        Intrinsics.checkNotNullParameter(expectedRedirectUrl, "expectedRedirectUrl");
        this.expectedRedirectUrl = expectedRedirectUrl;
    }

    /* renamed from: B */
    public final void m48964B(InterfaceC18624d interfaceC18624d) {
        this.onCompleteListener = interfaceC18624d;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: C */
    public final void m48965C(int margin) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        final Context context = getContext();
        WebView webView = new WebView(context) { // from class: com.facebook.internal.WebDialog$setUpWebView$1
            @Override // android.webkit.WebView, android.view.View
            public void onWindowFocusChanged(boolean hasWindowFocus) {
                try {
                    super.onWindowFocusChanged(hasWindowFocus);
                } catch (NullPointerException unused) {
                }
            }
        };
        this.webView = webView;
        webView.setVerticalScrollBarEnabled(false);
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.setHorizontalScrollBarEnabled(false);
        }
        WebView webView3 = this.webView;
        if (webView3 != null) {
            webView3.setWebViewClient(new C18623c(this));
        }
        WebView webView4 = this.webView;
        WebSettings settings = webView4 == null ? null : webView4.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView5 = this.webView;
        if (webView5 != null) {
            String str = this.url;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            webView5.loadUrl(str);
        }
        WebView webView6 = this.webView;
        if (webView6 != null) {
            webView6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        WebView webView7 = this.webView;
        if (webView7 != null) {
            webView7.setVisibility(4);
        }
        WebView webView8 = this.webView;
        WebSettings settings2 = webView8 == null ? null : webView8.getSettings();
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        WebView webView9 = this.webView;
        WebSettings settings3 = webView9 != null ? webView9.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        WebView webView10 = this.webView;
        if (webView10 != null) {
            webView10.setFocusable(true);
        }
        WebView webView11 = this.webView;
        if (webView11 != null) {
            webView11.setFocusableInTouchMode(true);
        }
        WebView webView12 = this.webView;
        if (webView12 != null) {
            webView12.setOnTouchListener(new View.OnTouchListener() { // from class: oi3.m0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return WebDialog.m48945D(view, motionEvent);
                }
            });
        }
        linearLayout.setPadding(margin, margin, margin, margin);
        linearLayout.addView(this.webView);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.contentFrameLayout;
        if (frameLayout == null) {
            return;
        }
        frameLayout.addView(linearLayout);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.onCompleteListener == null || this.isListenerCalled) {
            return;
        }
        m48973y(new FacebookOperationCanceledException());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ProgressDialog progressDialog;
        WebView webView = this.webView;
        if (webView != null) {
            webView.stopLoading();
        }
        if (!this.isDetached && (progressDialog = this.spinner) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    /* renamed from: o */
    public final void m48966o() throws Resources.NotFoundException {
        ImageView imageView = new ImageView(getContext());
        this.crossImageView = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: oi3.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebDialog.m48960p(this.f228879d, view);
            }
        });
        Drawable drawable = getContext().getResources().getDrawable(C18598R.drawable.com_facebook_close);
        ImageView imageView2 = this.crossImageView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.crossImageView;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        WindowManager.LayoutParams attributes;
        this.isDetached = false;
        C57569k0 c57569k0 = C57569k0.f228819a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (C57569k0.m179935i0(context) && (layoutParams = this.windowParams) != null) {
            if ((layoutParams == null ? null : layoutParams.token) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    Window window = ownerActivity == null ? null : ownerActivity.getWindow();
                    layoutParams.token = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                WindowManager.LayoutParams layoutParams2 = this.windowParams;
                C57569k0.m179928e0("FacebookSDK.WebDialog", Intrinsics.m123821p("Set token on onAttachedToWindow(): ", layoutParams2 != null ? layoutParams2.token : null));
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.spinner = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.spinner;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(C18598R.string.com_facebook_loading));
        }
        ProgressDialog progressDialog3 = this.spinner;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.spinner;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: oi3.n0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    WebDialog.m48962v(this.f228871d, dialogInterface);
                }
            });
        }
        requestWindowFeature(1);
        this.contentFrameLayout = new FrameLayout(getContext());
        m48972x();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        m48966o();
        if (this.url != null) {
            ImageView imageView = this.crossImageView;
            if (imageView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m48965C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.contentFrameLayout;
        if (frameLayout != null) {
            frameLayout.addView(this.crossImageView, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.contentFrameLayout;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.isDetached = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (keyCode == 4) {
            WebView webView = this.webView;
            if (webView != null) {
                if (Intrinsics.m123810e(webView == null ? null : Boolean.valueOf(webView.canGoBack()), Boolean.TRUE)) {
                    WebView webView2 = this.webView;
                    if (webView2 == null) {
                        return true;
                    }
                    webView2.goBack();
                    return true;
                }
            }
            cancel();
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        AsyncTaskC18625e asyncTaskC18625e = this.uploadTask;
        if (asyncTaskC18625e != null) {
            if ((asyncTaskC18625e == null ? null : asyncTaskC18625e.getStatus()) == AsyncTask.Status.PENDING) {
                AsyncTaskC18625e asyncTaskC18625e2 = this.uploadTask;
                if (asyncTaskC18625e2 != null) {
                    asyncTaskC18625e2.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.spinner;
                if (progressDialog == null) {
                    return;
                }
                progressDialog.show();
                return;
            }
        }
        m48972x();
    }

    @Override // android.app.Dialog
    public void onStop() {
        AsyncTaskC18625e asyncTaskC18625e = this.uploadTask;
        if (asyncTaskC18625e != null) {
            asyncTaskC18625e.cancel(true);
            ProgressDialog progressDialog = this.spinner;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowAttributesChanged(@NotNull WindowManager.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.token == null) {
            this.windowParams = params;
        }
        super.onWindowAttributesChanged(params);
    }

    /* renamed from: q */
    public final int m48967q(int screenSize, float density, int noPaddingSize, int maxPaddingSize) {
        int i14 = (int) (screenSize / density);
        return (int) (screenSize * (i14 <= noPaddingSize ? 1.0d : i14 >= maxPaddingSize ? 0.5d : (((maxPaddingSize - i14) / (maxPaddingSize - noPaddingSize)) * 0.5d) + 0.5d));
    }

    /* renamed from: r, reason: from getter */
    public final WebView getWebView() {
        return this.webView;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getIsListenerCalled() {
        return this.isListenerCalled;
    }

    /* renamed from: u, reason: from getter */
    public final boolean getIsPageFinished() {
        return this.isPageFinished;
    }

    @NotNull
    /* renamed from: w */
    public Bundle mo48971w(String urlString) {
        Uri uri = Uri.parse(urlString);
        C57569k0 c57569k0 = C57569k0.f228819a;
        Bundle bundleM179937j0 = C57569k0.m179937j0(uri.getQuery());
        bundleM179937j0.putAll(C57569k0.m179937j0(uri.getFragment()));
        return bundleM179937j0;
    }

    /* renamed from: x */
    public final void m48972x() {
        Object systemService = getContext().getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i14 = displayMetrics.widthPixels;
        int i15 = displayMetrics.heightPixels;
        int i16 = i14 < i15 ? i14 : i15;
        if (i14 < i15) {
            i14 = i15;
        }
        int iMin = Math.min(m48967q(i16, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int iMin2 = Math.min(m48967q(i14, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(iMin, iMin2);
    }

    /* renamed from: y */
    public final void m48973y(Throwable error) {
        if (this.onCompleteListener == null || this.isListenerCalled) {
            return;
        }
        this.isListenerCalled = true;
        FacebookException facebookException = error instanceof FacebookException ? (FacebookException) error : new FacebookException(error);
        InterfaceC18624d interfaceC18624d = this.onCompleteListener;
        if (interfaceC18624d != null) {
            interfaceC18624d.mo48988a(null, facebookException);
        }
        dismiss();
    }

    /* renamed from: z */
    public final void m48974z(Bundle values) {
        InterfaceC18624d interfaceC18624d = this.onCompleteListener;
        if (interfaceC18624d == null || this.isListenerCalled) {
            return;
        }
        this.isListenerCalled = true;
        if (interfaceC18624d != null) {
            interfaceC18624d.mo48988a(values, null);
        }
        dismiss();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebDialog(@NotNull Context context, @NotNull String url) {
        this(context, url, INSTANCE.m48983a());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public WebDialog(Context context, String str, int i14) {
        super(context, i14 == 0 ? INSTANCE.m48983a() : i14);
        this.expectedRedirectUrl = "fbconnect://success";
        this.url = str;
    }

    public WebDialog(Context context, String str, Bundle bundle, int i14, EnumC18694z enumC18694z, InterfaceC18624d interfaceC18624d) {
        Uri uriM179931g;
        super(context, i14 == 0 ? INSTANCE.m48983a() : i14);
        this.expectedRedirectUrl = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = C57569k0.m179913R(context) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.expectedRedirectUrl = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString(LayoutGridElement.JSON_PROPERTY_DISPLAY, "touch");
        bundle.putString("client_id", C18749v.m49443m());
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str3 = String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{C18749v.m49410B()}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
        bundle.putString("sdk", str3);
        this.onCompleteListener = interfaceC18624d;
        if (Intrinsics.m123810e(str, TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE) && bundle.containsKey("media")) {
            this.uploadTask = new AsyncTaskC18625e(this, str, bundle);
            return;
        }
        if (C18626f.f60645a[enumC18694z.ordinal()] == 1) {
            uriM179931g = C57569k0.m179931g(C57561g0.m179876k(), "oauth/authorize", bundle);
        } else {
            uriM179931g = C57569k0.m179931g(C57561g0.m179867b(), C18749v.m49453w() + "/dialog/" + ((Object) str), bundle);
        }
        this.url = uriM179931g.toString();
    }

    /* compiled from: WebDialog.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB-\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\tR(\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R$\u0010 \u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR(\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010(¨\u0006*"}, m122960d2 = {"Lcom/facebook/internal/WebDialog$a;", "", "Landroid/content/Context;", "context", "", "action", "Landroid/os/Bundle;", "parameters", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V", "applicationId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V", "Lcom/facebook/internal/WebDialog$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "h", "(Lcom/facebook/internal/WebDialog$d;)Lcom/facebook/internal/WebDialog$a;", "Lcom/facebook/internal/WebDialog;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/facebook/internal/WebDialog;", "", "b", "<set-?>", "Landroid/content/Context;", "d", "()Landroid/content/Context;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "", "I", "g", "()I", "theme", "e", "Lcom/facebook/internal/WebDialog$d;", "()Lcom/facebook/internal/WebDialog$d;", PhoneLaunchActivity.TAG, "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "Lcom/facebook/AccessToken;", "Lcom/facebook/AccessToken;", "accessToken", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.internal.WebDialog$a */
    public static class C18621a {

        /* renamed from: a, reason: from kotlin metadata */
        public Context context;

        /* renamed from: b, reason: from kotlin metadata */
        public String applicationId;

        /* renamed from: c, reason: from kotlin metadata */
        public String action;

        /* renamed from: d, reason: from kotlin metadata */
        public int theme;

        /* renamed from: e, reason: from kotlin metadata */
        public InterfaceC18624d listener;

        /* renamed from: f, reason: from kotlin metadata */
        public Bundle parameters;

        /* renamed from: g, reason: from kotlin metadata */
        public AccessToken accessToken;

        public C18621a(@NotNull Context context, @NotNull String action, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            AccessToken.Companion companion = AccessToken.INSTANCE;
            this.accessToken = companion.m48650e();
            if (!companion.m48652g()) {
                String strM179905F = C57569k0.m179905F(context);
                if (strM179905F == null) {
                    throw new FacebookException("Attempted to create a builder without a valid access token or a valid default Application ID.");
                }
                this.applicationId = strM179905F;
            }
            m48976b(context, action, bundle);
        }

        /* renamed from: a */
        public WebDialog mo48975a() {
            AccessToken accessToken = this.accessToken;
            if (accessToken != null) {
                Bundle bundle = this.parameters;
                if (bundle != null) {
                    bundle.putString("app_id", accessToken == null ? null : accessToken.getApplicationId());
                }
                Bundle bundle2 = this.parameters;
                if (bundle2 != null) {
                    AccessToken accessToken2 = this.accessToken;
                    bundle2.putString("access_token", accessToken2 != null ? accessToken2.getToken() : null);
                }
            } else {
                Bundle bundle3 = this.parameters;
                if (bundle3 != null) {
                    bundle3.putString("app_id", this.applicationId);
                }
            }
            Companion companion = WebDialog.INSTANCE;
            Context context = this.context;
            if (context != null) {
                return companion.m48985c(context, this.action, this.parameters, this.theme, this.listener);
            }
            throw new IllegalStateException("Required value was null.");
        }

        /* renamed from: b */
        public final void m48976b(Context context, String action, Bundle parameters) {
            this.context = context;
            this.action = action;
            if (parameters != null) {
                this.parameters = parameters;
            } else {
                this.parameters = new Bundle();
            }
        }

        /* renamed from: c, reason: from getter */
        public final String getApplicationId() {
            return this.applicationId;
        }

        /* renamed from: d, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* renamed from: e, reason: from getter */
        public final InterfaceC18624d getListener() {
            return this.listener;
        }

        /* renamed from: f, reason: from getter */
        public final Bundle getParameters() {
            return this.parameters;
        }

        /* renamed from: g, reason: from getter */
        public final int getTheme() {
            return this.theme;
        }

        @NotNull
        /* renamed from: h */
        public final C18621a m48982h(InterfaceC18624d listener) {
            this.listener = listener;
            return this;
        }

        public C18621a(@NotNull Context context, String str, @NotNull String action, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            this.applicationId = C57571l0.m180002k(str == null ? C57569k0.m179905F(context) : str, "applicationId");
            m48976b(context, action, bundle);
        }
    }
}
