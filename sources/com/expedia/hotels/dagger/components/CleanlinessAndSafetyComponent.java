package com.expedia.hotels.dagger.components;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.cleanlinessPractices.CleanlinessAndSafetyActivity;
import com.expedia.bookings.androidcommon.cleanlinessPractices.dagger.CleanlinessAndSafetyScope;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CleanlinessAndSafetyComponent.kt */
@CleanlinessAndSafetyScope
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/hotels/dagger/components/CleanlinessAndSafetyComponent;", "", "inject", "", "cleanlinessAndSafetyActivity", "Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivity;", "Factory", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CleanlinessAndSafetyComponent {

    /* compiled from: CleanlinessAndSafetyComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/hotels/dagger/components/CleanlinessAndSafetyComponent$Factory;", "", "create", "Lcom/expedia/hotels/dagger/components/CleanlinessAndSafetyComponent;", "appCompatActivity", "Landroidx/appcompat/app/AppCompatActivity;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        CleanlinessAndSafetyComponent create(@NotNull AppCompatActivity appCompatActivity);
    }

    void inject(@NotNull CleanlinessAndSafetyActivity cleanlinessAndSafetyActivity);
}
