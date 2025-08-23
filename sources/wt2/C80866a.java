package wt2;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: IntentLauncher.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lwt2/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "", "openExternally", BottomSheetElement.JSON_PROPERTY_IS_MODAL, Constants.OPEN_LAUNCH_SCREEN_ON_BACK, "tripsNavCloseButtonEnabled", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ljava/lang/String;ZZZZ)V", "email", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)V", "phoneNumber", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wt2.a */
/* loaded from: classes2.dex */
public final class C80866a {

    /* renamed from: a */
    @NotNull
    public static final C80866a f334067a = new C80866a();

    /* renamed from: b */
    public static final int f334068b = 0;

    /* renamed from: d */
    public static /* synthetic */ void m255859d(C80866a c80866a, Context context, String str, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
        if ((i14 & 32) != 0) {
            z17 = false;
        }
        c80866a.m255862c(context, str, z14, z15, z16, z17);
    }

    @Deprecated
    /* renamed from: a */
    public final void m255860a(@NotNull Context context, @NotNull String email) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(email, "email");
        C0149a.startActivity(context, new Intent("android.intent.action.SENDTO", Uri.parse(email)), null);
    }

    @Deprecated
    /* renamed from: b */
    public final void m255861b(@NotNull Context context, @NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        C0149a.startActivity(context, new Intent("android.intent.action.DIAL", Uri.parse(phoneNumber)), null);
    }

    @Deprecated
    /* renamed from: c */
    public final void m255862c(@NotNull Context context, @NotNull String url, boolean openExternally, boolean isModal, boolean openLaunchScreenOnBack, boolean tripsNavCloseButtonEnabled) {
        Intent intentPutExtra;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (openExternally) {
            intentPutExtra = new Intent("android.intent.action.VIEW", Uri.parse(url));
        } else {
            if (isModal) {
                url = url + "/isModal";
            }
            Uri uri = Uri.parse(url);
            intentPutExtra = new Intent().setClassName(context, "com.expedia.bookings.activity.DeepLinkRouterActivity").putExtra("shouldPlayAnimation", false).putExtra("isInternalDeepLink", true).putExtra(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, openLaunchScreenOnBack);
            intentPutExtra.setData(uri);
            Intrinsics.m123812g(intentPutExtra);
        }
        if (tripsNavCloseButtonEnabled) {
            intentPutExtra.putExtra(Constants.SHOW_CLOSE_BUTTON, true);
            intentPutExtra.putExtra(Codes.INFOSITE_DEEPLINK_DONT_BACK_TO_SEARCH, true);
        }
        C0149a.startActivity(context, intentPutExtra, null);
    }
}
