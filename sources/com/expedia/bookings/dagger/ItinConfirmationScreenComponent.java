package com.expedia.bookings.dagger;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.dagger.tags.DeepLinkRouterScope;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRouterActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationScreenComponent.kt */
@TripScreenScope
@DeepLinkRouterScope
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ItinConfirmationScreenComponent;", "", "inject", "", "itinConfirmationActivity", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationActivity;", "itinConfirmationRouterActivity", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRouterActivity;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinConfirmationScreenComponent {

    /* compiled from: ItinConfirmationScreenComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ItinConfirmationScreenComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/ItinConfirmationScreenComponent;", "appCompatActivity", "Landroidx/appcompat/app/AppCompatActivity;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        ItinConfirmationScreenComponent create(@NotNull AppCompatActivity appCompatActivity, @NotNull Context context);
    }

    void inject(@NotNull ItinConfirmationActivity itinConfirmationActivity);

    void inject(@NotNull ItinConfirmationRouterActivity itinConfirmationRouterActivity);
}
