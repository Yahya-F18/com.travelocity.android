package com.expedia.creditcard;

import android.content.Intent;
import android.os.Bundle;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.creditcard.CreditCardWebViewFragment;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardWebViewFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0014J(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u0016\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00140\u0017H\u0002J-\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0017¢\u0006\u0002\u0010 R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\""}, m122960d2 = {"Lcom/expedia/creditcard/CreditCardWebViewFragment;", "Lcom/expedia/bookings/fragment/WebViewFragment;", "<init>", "()V", "url", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "userAgent", "getUserAgent", "setUserAgent", "contentDisposition", "getContentDisposition", "setContentDisposition", "mimetype", "getMimetype", "setMimetype", "handlePdfDownload", "", "setPdfDownloadRelatedParameters", "downloadStateReceivedCallback", "Lkotlin/Function1;", "Landroid/content/Intent;", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardWebViewFragment extends WebViewFragment {
    public String contentDisposition;
    public String mimetype;
    public String url;
    public String userAgent;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CreditCardWebViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/creditcard/CreditCardWebViewFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/expedia/creditcard/CreditCardWebViewFragment;", "url", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CreditCardWebViewFragment newInstance(String url) {
            CreditCardWebViewFragment creditCardWebViewFragment = new CreditCardWebViewFragment();
            Bundle bundle = new Bundle();
            bundle.putString(Constants.ARG_URL, url);
            creditCardWebViewFragment.setArguments(bundle);
            return creditCardWebViewFragment;
        }

        private Companion() {
        }
    }

    private final Function1<Intent, Unit> downloadStateReceivedCallback() {
        return new Function1() { // from class: f73.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardWebViewFragment.downloadStateReceivedCallback$lambda$0(this.f96775d, (Intent) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadStateReceivedCallback$lambda$0(CreditCardWebViewFragment creditCardWebViewFragment, Intent intent) {
        if (intent != null) {
            creditCardWebViewFragment.mWebView.getContext().startActivity(intent);
        }
        return Unit.f159932a;
    }

    private final void setPdfDownloadRelatedParameters(String url, String userAgent, String contentDisposition, String mimetype) {
        setUrl(url);
        setUserAgent(userAgent);
        setContentDisposition(contentDisposition);
        setMimetype(mimetype);
    }

    @NotNull
    public final String getContentDisposition() {
        String str = this.contentDisposition;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("contentDisposition");
        return null;
    }

    @NotNull
    public final String getMimetype() {
        String str = this.mimetype;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("mimetype");
        return null;
    }

    @NotNull
    public final String getUrl() {
        String str = this.url;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("url");
        return null;
    }

    @NotNull
    public final String getUserAgent() {
        String str = this.userAgent;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("userAgent");
        return null;
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment
    public void handlePdfDownload(@NotNull String url, @NotNull String userAgent, @NotNull String contentDisposition, @NotNull String mimetype) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(contentDisposition, "contentDisposition");
        Intrinsics.checkNotNullParameter(mimetype, "mimetype");
        setPdfDownloadRelatedParameters(url, userAgent, contentDisposition, mimetype);
        this.viewModel.showPermissionDialog = showPermissionDialog();
        this.viewModel.downloadStateReceived = downloadStateReceivedCallback();
        this.viewModel.performPdfDownload(url, userAgent, contentDisposition, mimetype);
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment, androidx.fragment.app.Fragment
    @Deprecated
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (this.viewModel.checkPermissionGranted(requestCode, grantResults)) {
            this.viewModel.performPdfDownload(getUrl(), getUserAgent(), getContentDisposition(), getMimetype());
        }
    }

    public final void setContentDisposition(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentDisposition = str;
    }

    public final void setMimetype(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mimetype = str;
    }

    public final void setUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final void setUserAgent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userAgent = str;
    }
}
