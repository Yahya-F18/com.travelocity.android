package com.expedia.bookings.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.profile.navigation.ProfileDeeplinkIntentFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileDeeplinkIntentFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/ProfileDeeplinkIntentFactoryImpl;", "Lcom/expedia/profile/navigation/ProfileDeeplinkIntentFactory;", "<init>", "()V", "create", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "openExternally", "", "buildNewTask", "shouldPlayAnimation", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ProfileDeeplinkIntentFactoryImpl implements ProfileDeeplinkIntentFactory {
    public static final int $stable = 0;

    @NotNull
    public static final ProfileDeeplinkIntentFactoryImpl INSTANCE = new ProfileDeeplinkIntentFactoryImpl();

    private ProfileDeeplinkIntentFactoryImpl() {
    }

    @Override // com.expedia.profile.navigation.ProfileDeeplinkIntentFactory
    @NotNull
    public Intent create(@NotNull Context context, @NotNull Uri uri, boolean openExternally, boolean buildNewTask, boolean shouldPlayAnimation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (openExternally) {
            return new Intent("android.intent.action.VIEW", uri);
        }
        Intent intentPutExtra = new Intent(context, (Class<?>) DeepLinkRouterActivity.class).putExtra("buildNewTask", buildNewTask).putExtra("shouldPlayAnimation", shouldPlayAnimation).putExtra("isInternalDeepLink", true);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        intentPutExtra.setData(uri);
        return intentPutExtra;
    }
}
