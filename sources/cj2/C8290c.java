package cj2;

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

/* compiled from: IntentLauncher.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJO\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcj2/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "", "d", "(Landroid/content/Context;Ljava/lang/String;)V", "shareText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", Constants.SAVE_PREVIOUS_HOTEL_PAGE, "shouldPlayAnimation", "isInternalDeepLink", "buildNewTask", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;ZZZZZ)V", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cj2.c */
/* loaded from: classes2.dex */
public final class C8290c {

    /* renamed from: a */
    @NotNull
    public static final C8290c f42521a = new C8290c();

    /* renamed from: b */
    public static final int f42522b = 0;

    /* renamed from: b */
    public static /* synthetic */ void m33987b(C8290c c8290c, Context context, String str, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, Object obj) {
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
        c8290c.m33988a(context, str, z14, z15, z16, z17, z18);
    }

    /* renamed from: a */
    public final void m33988a(@NotNull Context context, @NotNull String url, boolean savePreviousHotelPage, boolean shouldPlayAnimation, boolean isInternalDeepLink, boolean buildNewTask, boolean openLaunchScreenOnBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intentPutExtra = new Intent().setClassName(context, "com.expedia.bookings.activity.DeepLinkRouterActivity").putExtra("shouldPlayAnimation", shouldPlayAnimation).putExtra("isInternalDeepLink", isInternalDeepLink).putExtra("buildNewTask", buildNewTask).putExtra(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, openLaunchScreenOnBack).putExtra(Constants.SAVE_PREVIOUS_HOTEL_PAGE, savePreviousHotelPage);
        intentPutExtra.setData(Uri.parse(url));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "apply(...)");
        C0149a.startActivity(context, intentPutExtra, null);
    }

    /* renamed from: c */
    public final void m33989c(@NotNull Context context, @NotNull String shareText) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareText, "shareText");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", shareText);
        context.startActivity(Intent.createChooser(intent, "Share link via"));
    }

    /* renamed from: d */
    public final void m33990d(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C0149a.startActivity(context, new Intent("android.intent.action.VIEW", Uri.parse(url)), null);
    }
}
