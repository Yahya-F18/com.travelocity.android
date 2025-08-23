package com.expedia.bookings.hotel.infosite.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivity;
import com.expedia.hotels.reviews.dagger.scopes.PriceBreakDownScope;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceBreakDownComponent.kt */
@PriceBreakDownScope
@HotelScope
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/hotel/infosite/dagger/PriceBreakDownComponent;", "", "inject", "", "priceBreakDownActivity", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivity;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface PriceBreakDownComponent {

    /* compiled from: PriceBreakDownComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/hotel/infosite/dagger/PriceBreakDownComponent$Factory;", "", "create", "Lcom/expedia/bookings/hotel/infosite/dagger/PriceBreakDownComponent;", "appCompatActivity", "Landroidx/appcompat/app/AppCompatActivity;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        PriceBreakDownComponent create(@NotNull AppCompatActivity appCompatActivity);
    }

    void inject(@NotNull PriceBreakDownActivity priceBreakDownActivity);
}
