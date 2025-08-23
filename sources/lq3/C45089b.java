package lq3;

import android.content.Intent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.identity.presentation.LoginContainerActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULDeeplinkParser.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0000*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lokhttp3/HttpUrl;", "deepLink", "Llq3/a;", "b", "(Lokhttp3/HttpUrl;)Llq3/a;", "Landroid/content/Intent;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Intent;)Lokhttp3/HttpUrl;", "identity_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq3.b */
/* loaded from: classes11.dex */
public final class C45089b {
    /* renamed from: a */
    public static final HttpUrl m142343a(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        String stringExtra = intent.getStringExtra(LoginContainerActivity.UL_CONTAINER_DEEPLINK_KEY);
        if (stringExtra != null) {
            return HttpUrl.INSTANCE.parse(stringExtra);
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final ULDeeplinkData m142344b(HttpUrl httpUrl) {
        return new ULDeeplinkData(httpUrl != null ? httpUrl.queryParameter(LoginContainerActivity.DEFAULT_VIEW) : null, httpUrl != null ? httpUrl.queryParameter(LoginContainerActivity.PAGE_LOCATION) : null);
    }
}
