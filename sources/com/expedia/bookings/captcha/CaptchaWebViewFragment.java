package com.expedia.bookings.captcha;

import android.content.Context;
import android.os.Bundle;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.HtmlUtils;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.bookings.utils.Constants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CaptchaWebViewFragment.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/captcha/CaptchaWebViewFragment;", "Lcom/expedia/bookings/fragment/WebViewFragment;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CaptchaWebViewFragment extends WebViewFragment {
    public static final int $stable = 0;

    @NotNull
    public static final String ARG_HTML_FILE_NAME = "CaptchWebViewFragment.ARG_HTML_FILE_NAME";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CaptchaWebViewFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/captcha/CaptchaWebViewFragment$Companion;", "", "<init>", "()V", "ARG_HTML_FILE_NAME", "", "newInstance", "Lcom/expedia/bookings/captcha/CaptchaWebViewFragment;", "fileName", "baseUrl", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final CaptchaWebViewFragment newInstance(String fileName, String baseUrl) {
            CaptchaWebViewFragment captchaWebViewFragment = new CaptchaWebViewFragment();
            Bundle bundle = new Bundle();
            bundle.putString(CaptchaWebViewFragment.ARG_HTML_FILE_NAME, fileName);
            bundle.putString(Constants.ARG_BASE_URL, baseUrl);
            captchaWebViewFragment.setArguments(bundle);
            return captchaWebViewFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final CaptchaWebViewFragment newInstance(String str, String str2) {
        return INSTANCE.newInstance(str, str2);
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String strWrapInHeadAndBody;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(ARG_HTML_FILE_NAME) : null;
        Context context = getContext();
        if (string == null || context == null) {
            strWrapInHeadAndBody = HtmlUtils.wrapInHeadAndBody(getString(C10001R.string.generic_network_error_fallback));
        } else {
            try {
                strWrapInHeadAndBody = IoUtils.readStringFromFile(string, context);
            } catch (IOException unused) {
                strWrapInHeadAndBody = HtmlUtils.wrapInHeadAndBody(getString(C10001R.string.generic_network_error_fallback));
            }
        }
        this.mHtmlData = strWrapInHeadAndBody;
    }
}
