package com.expedia;

import android.net.Uri;
import com.expedia.bookings.deeplink.VrboTripsDeepLinkParserHelperImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookings.webview.WebViewConstants;
import java.net.URL;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import ur1.InterfaceC76255b;
import wt2.C80866a;

/* compiled from: PaymentsHandler.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/PaymentsHandlerImpl;", "Lcom/expedia/PaymentsHandler;", "Lcom/expedia/bookings/deeplink/VrboTripsDeepLinkParserHelperImpl;", "vrboDeepLinkParserHelper", "Lwt2/a;", "mIntentLauncher", "<init>", "(Lcom/expedia/bookings/deeplink/VrboTripsDeepLinkParserHelperImpl;Lwt2/a;)V", "Lur1/b$k;", "action", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "wrapper", "", "handle", "(Lur1/b$k;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "Ljava/net/URL;", "url", "Landroid/net/Uri;", "parseInboxDeeplink", "(Ljava/net/URL;)Landroid/net/Uri;", "Lcom/expedia/bookings/deeplink/VrboTripsDeepLinkParserHelperImpl;", "Lwt2/a;", "getIntentLauncher", "()Lwt2/a;", "intentLauncher", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PaymentsHandlerImpl implements PaymentsHandler {
    public static final int $stable = 8;

    @NotNull
    private final C80866a mIntentLauncher;

    @NotNull
    private VrboTripsDeepLinkParserHelperImpl vrboDeepLinkParserHelper;

    public PaymentsHandlerImpl(@NotNull VrboTripsDeepLinkParserHelperImpl vrboDeepLinkParserHelper, @NotNull C80866a mIntentLauncher) {
        Intrinsics.checkNotNullParameter(vrboDeepLinkParserHelper, "vrboDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(mIntentLauncher, "mIntentLauncher");
        this.vrboDeepLinkParserHelper = vrboDeepLinkParserHelper;
        this.mIntentLauncher = mIntentLauncher;
    }

    @Override // com.expedia.PaymentsHandler
    @NotNull
    /* renamed from: getIntentLauncher, reason: from getter */
    public C80866a getMIntentLauncher() {
        return this.mIntentLauncher;
    }

    @Override // com.expedia.PaymentsHandler
    public void handle(@NotNull InterfaceC76255b.k action, @NotNull INavUtilsWrapper wrapper) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        String url = action.getUrl();
        if (this.vrboDeepLinkParserHelper.isVrboDeeplink(HttpUrl.INSTANCE.get(url))) {
            String string = parseInboxDeeplink(new URL(url)).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt.m130339n0(string)) {
                INavUtilsWrapper.DefaultImpls.startWebViewActivity$default(wrapper, action.getContext(), url, false, 4, null);
            } else {
                C80866a.m255859d(getMIntentLauncher(), action.getContext(), string, false, true, false, false, 32, null);
            }
        }
    }

    @Override // com.expedia.PaymentsHandler
    @NotNull
    public Uri parseInboxDeeplink(URL url) {
        String host = url != null ? url.getHost() : null;
        HashMap<String, String> tripViewIdItemId = this.vrboDeepLinkParserHelper.getTripViewIdItemId(url);
        if (!tripViewIdItemId.containsKey("tripViewId") || !tripViewIdItemId.containsKey("tripItemId")) {
            Uri uri = Uri.parse("");
            Intrinsics.m123812g(uri);
            return uri;
        }
        Uri uri2 = Uri.parse(Constants.HTTPS_PREFIX + host + WebViewConstants.ITIN_URL + ((Object) tripViewIdItemId.get("tripViewId")) + "/details/" + ((Object) tripViewIdItemId.get("tripItemId")) + "/pricing-and-rewards");
        Intrinsics.m123812g(uri2);
        return uri2;
    }
}
