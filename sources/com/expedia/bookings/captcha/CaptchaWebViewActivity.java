package com.expedia.bookings.captcha;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: CaptchaWebViewActivity.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0017\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001c\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0017J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0014J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016JF\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0014R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/captcha/CaptchaWebViewActivity;", "Lcom/expedia/bookings/activity/WebViewActivity;", "<init>", "()V", "viewModel", "Lcom/expedia/bookings/captcha/CaptchaWebViewViewModel;", "getViewModel", "()Lcom/expedia/bookings/captcha/CaptchaWebViewViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onStart", "", "onDismiss", "onDestroy", "newUrlLoaded", "url", "", "createWebViewFragment", "Lcom/expedia/bookings/fragment/WebViewFragment;", "extras", "Landroid/os/Bundle;", "allowMobileRedirects", "", "name", "handleBack", "retryOnError", "enableDomStorage", "useWideViewPort", "Companion", "CaptchaIntentBuilder", "IntentBuilder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public class CaptchaWebViewActivity extends Hilt_CaptchaWebViewActivity {

    @NotNull
    private static final String HTML_FILE_NAME = "429_response.html";

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static AtomicBoolean hasInstance = new AtomicBoolean(false);

    /* compiled from: CaptchaWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/captcha/CaptchaWebViewActivity$CaptchaIntentBuilder;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", "url", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CaptchaIntentBuilder extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CaptchaIntentBuilder(@NotNull Context context, @NotNull String url) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            getIntent().setClass(context, CaptchaWebViewActivity.class);
            getIntent().putExtra(Constants.ARG_USE_WEB_VIEW_TITLE, true);
            getIntent().putExtra(Constants.ARG_URL, url);
            getIntent().addFlags(268435456);
        }
    }

    /* compiled from: CaptchaWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/captcha/CaptchaWebViewActivity$Companion;", "", "<init>", "()V", "HTML_FILE_NAME", "", "hasInstance", "Ljava/util/concurrent/atomic/AtomicBoolean;", "startActivity", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (CaptchaWebViewActivity.hasInstance.compareAndSet(false, true)) {
                context.startActivity(intent);
            }
        }

        private Companion() {
        }
    }

    /* compiled from: CaptchaWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/captcha/CaptchaWebViewActivity$IntentBuilder;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", "originalUrl", "", "htmlString", "baseUrl", "readWriteTools", "Lcom/expedia/bookings/captcha/FileReadWriteTools;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/captcha/FileReadWriteTools;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class IntentBuilder extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IntentBuilder(@NotNull Context context, String str, @NotNull String htmlString, String str2, @NotNull FileReadWriteTools readWriteTools) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(htmlString, "htmlString");
            Intrinsics.checkNotNullParameter(readWriteTools, "readWriteTools");
            getIntent().setClass(context, CaptchaWebViewActivity.class);
            getIntent().putExtra(Constants.ARG_ORIGINAL_URL, str);
            getIntent().putExtra(Constants.ARG_USE_WEB_VIEW_TITLE, true);
            getIntent().putExtra(Constants.ARG_BASE_URL, str2);
            getIntent().addFlags(268435456);
            try {
                readWriteTools.writeStringToFile(CaptchaWebViewActivity.HTML_FILE_NAME, htmlString);
            } catch (IOException unused) {
                getIntent().removeExtra(Constants.ARG_BASE_URL);
            }
        }
    }

    public CaptchaWebViewActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(CaptchaWebViewViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.captcha.CaptchaWebViewActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.captcha.CaptchaWebViewActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.captcha.CaptchaWebViewActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    @Override // com.expedia.bookings.activity.WebViewActivity
    public WebViewFragment createWebViewFragment(Bundle extras, boolean allowMobileRedirects, String name, boolean handleBack, boolean retryOnError, boolean enableDomStorage, boolean useWideViewPort) {
        String string = extras != null ? extras.getString(Constants.ARG_URL) : null;
        if (string != null && string.length() != 0) {
            return super.createWebViewFragment(extras, allowMobileRedirects, name, handleBack, retryOnError, enableDomStorage, useWideViewPort);
        }
        String string2 = extras != null ? extras.getString(Constants.ARG_BASE_URL) : null;
        return string2 != null ? CaptchaWebViewFragment.INSTANCE.newInstance(HTML_FILE_NAME, string2) : CaptchaWebViewFragment.INSTANCE.newInstance(null, null);
    }

    @NotNull
    public final CaptchaWebViewViewModel getViewModel() {
        return (CaptchaWebViewViewModel) this.viewModel.getValue();
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public void newUrlLoaded(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.m123810e(url, getIntent().getStringExtra(Constants.ARG_ORIGINAL_URL)) || StringsKt.m130301U(url, "about:blank", false, 2, null)) {
            finish();
        }
        String stringExtra = getIntent().getStringExtra(Constants.ARG_URL);
        if (stringExtra == null || StringsKt.m130301U(url, stringExtra, false, 2, null)) {
            return;
        }
        getViewModel().captchaCheckComplete();
        finish();
    }

    @Override // com.expedia.bookings.captcha.Hilt_CaptchaWebViewActivity, com.expedia.bookings.activity.WebViewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        hasInstance.set(false);
    }

    @Override // com.expedia.bookings.activity.WebViewActivity
    public void onDismiss() {
        getViewModel().onDismiss();
        super.onDismiss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        getViewModel().saveOriginalUrl(getIntent().getStringExtra(Constants.ARG_ORIGINAL_URL));
        super.onStart();
    }
}
