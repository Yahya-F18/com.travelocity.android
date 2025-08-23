package com.expedia.bookings.dagger;

import com.expedia.bookings.activity.WebiewActivityIntentProvider;
import com.expedia.profile.webview.WebviewBuilderSource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebviewModule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/dagger/WebviewModule;", "", "provideWebviewBuilderSource", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "provider", "Lcom/expedia/bookings/activity/WebiewActivityIntentProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface WebviewModule {
    @NotNull
    WebviewBuilderSource provideWebviewBuilderSource(@NotNull WebiewActivityIntentProvider provider);
}
