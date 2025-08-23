package kotlin;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: AffiliateIntentLauncher.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ljj1/c2;", "", "<init>", "()V", "", "url", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroid/content/Context;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.c2 */
/* loaded from: classes18.dex */
public final class C36733c2 {

    /* renamed from: a */
    @NotNull
    public static final C36733c2 f141118a = new C36733c2();

    /* renamed from: a */
    public final void m109908a(String url, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (url == null || url.length() == 0) {
            return;
        }
        Intent intentPutExtra = new Intent().setClassName(context, "com.expedia.bookings.activity.DeepLinkRouterActivity").putExtra("shouldPlayAnimation", false).putExtra("isInternalDeepLink", true).putExtra(Codes.INFOSITE_DEEPLINK_DONT_BACK_TO_SEARCH, true).putExtra(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, false);
        intentPutExtra.setData(Uri.parse(url));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "apply(...)");
        C0149a.startActivity(context, intentPutExtra, null);
    }
}
