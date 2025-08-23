package com.expedia.profile.navigation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileDeeplinkIntentFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/navigation/ProfileDeeplinkIntentFactory;", "", "create", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "openExternally", "", "buildNewTask", "shouldPlayAnimation", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ProfileDeeplinkIntentFactory {

    /* compiled from: ProfileDeeplinkIntentFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Intent create$default(ProfileDeeplinkIntentFactory profileDeeplinkIntentFactory, Context context, Uri uri, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            if ((i14 & 8) != 0) {
                z15 = false;
            }
            if ((i14 & 16) != 0) {
                z16 = false;
            }
            return profileDeeplinkIntentFactory.create(context, uri, z14, z15, z16);
        }
    }

    @NotNull
    Intent create(@NotNull Context context, @NotNull Uri uri, boolean openExternally, boolean buildNewTask, boolean shouldPlayAnimation);
}
