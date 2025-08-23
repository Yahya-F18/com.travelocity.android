package com.expedia.bookings.utils.intent;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntentFactoryImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J \u0010\b\u001a\u00020\t\"\b\b\u0000\u0010\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/utils/intent/IntentFactoryImpl;", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "context", "Landroid/content/Context;", "uriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/UriProvider;)V", "createIntent", "Landroid/content/Intent;", "actionView", "", "parse", "Landroid/net/Uri;", "uriString", "T", "Landroid/app/Activity;", "activityClass", "Ljava/lang/Class;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class IntentFactoryImpl implements IntentFactory {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final UriProvider uriProvider;

    public IntentFactoryImpl(@NotNull Context context, @NotNull UriProvider uriProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        this.context = context;
        this.uriProvider = uriProvider;
    }

    @Override // com.expedia.bookings.utils.intent.IntentFactory
    @NotNull
    public Intent createIntent(@NotNull String actionView, @NotNull Uri parse) {
        Intrinsics.checkNotNullParameter(actionView, "actionView");
        Intrinsics.checkNotNullParameter(parse, "parse");
        return new Intent(actionView, parse);
    }

    @Override // com.expedia.bookings.utils.intent.IntentFactory
    @NotNull
    public Intent createIntent(@NotNull String actionView, @NotNull String uriString) {
        Intrinsics.checkNotNullParameter(actionView, "actionView");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        return new Intent(actionView, this.uriProvider.parse(uriString));
    }

    @Override // com.expedia.bookings.utils.intent.IntentFactory
    @NotNull
    public <T extends Activity> Intent createIntent(@NotNull Class<T> activityClass) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        return new Intent(this.context, (Class<?>) activityClass);
    }
}
