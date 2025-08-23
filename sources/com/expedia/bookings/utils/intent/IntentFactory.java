package com.expedia.bookings.utils.intent;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntentFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0007H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/utils/intent/IntentFactory;", "", "createIntent", "Landroid/content/Intent;", "T", "Landroid/app/Activity;", "activityClass", "Ljava/lang/Class;", "actionView", "", "parse", "Landroid/net/Uri;", "uriString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IntentFactory {
    @NotNull
    <T extends Activity> Intent createIntent(@NotNull Class<T> activityClass);

    @NotNull
    Intent createIntent(@NotNull String actionView, @NotNull Uri parse);

    @NotNull
    Intent createIntent(@NotNull String actionView, @NotNull String uriString);
}
