package com.expedia.bookings.dagger;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.bookings.activity.DeepLinkWebViewActivity;
import com.expedia.bookings.dagger.tags.DeepLinkRouterScope;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkRouterComponent.kt */
@DeepLinkRouterScope
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/dagger/DeepLinkRouterComponent;", "", "inject", "", "deepLinkRouterActivity", "Lcom/expedia/bookings/activity/DeepLinkRouterActivity;", "activity", "Lcom/expedia/bookings/activity/DeepLinkWebViewActivity;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface DeepLinkRouterComponent {

    /* compiled from: DeepLinkRouterComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/DeepLinkRouterComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/DeepLinkRouterComponent;", "context", "Landroid/content/Context;", "appCompatActivity", "Landroidx/appcompat/app/AppCompatActivity;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        DeepLinkRouterComponent create(@NotNull Context context, @NotNull AppCompatActivity appCompatActivity);
    }

    void inject(@NotNull DeepLinkRouterActivity deepLinkRouterActivity);

    void inject(@NotNull DeepLinkWebViewActivity activity);
}
