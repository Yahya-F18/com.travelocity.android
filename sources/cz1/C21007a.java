package cz1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: TCELauncher.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcz1/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "", Constants.SAVE_PREVIOUS_HOTEL_PAGE, "shouldPlayAnimation", "isInternalDeepLink", "buildNewTask", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;ZZZZZ)V", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cz1.a */
/* loaded from: classes18.dex */
public final class C21007a {

    /* renamed from: a */
    @NotNull
    public static final C21007a f72480a = new C21007a();

    /* renamed from: b */
    public static /* synthetic */ void m61553b(C21007a c21007a, Context context, String str, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        if ((i14 & 16) != 0) {
            z16 = true;
        }
        if ((i14 & 32) != 0) {
            z17 = false;
        }
        if ((i14 & 64) != 0) {
            z18 = false;
        }
        c21007a.m61554a(context, str, z14, z15, z16, z17, z18);
    }

    /* renamed from: a */
    public final void m61554a(@NotNull Context context, @NotNull String url, boolean savePreviousHotelPage, boolean shouldPlayAnimation, boolean isInternalDeepLink, boolean buildNewTask, boolean openLaunchScreenOnBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intentPutExtra = new Intent().setClassName(context, "com.expedia.bookings.activity.DeepLinkRouterActivity").putExtra("shouldPlayAnimation", shouldPlayAnimation).putExtra("isInternalDeepLink", isInternalDeepLink).putExtra("buildNewTask", buildNewTask).putExtra(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, openLaunchScreenOnBack).putExtra(Constants.SAVE_PREVIOUS_HOTEL_PAGE, savePreviousHotelPage);
        intentPutExtra.setData(Uri.parse(url));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "apply(...)");
        C0149a.startActivity(context, intentPutExtra, null);
    }
}
