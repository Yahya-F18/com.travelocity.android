package com.expedia.hotels.reviews.dagger.modules;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVM;
import com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVMImpl;
import com.expedia.hotels.reviews.dagger.scopes.PriceBreakDownScope;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: PriceBreakDownModule.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/reviews/dagger/modules/PriceBreakDownModule;", "", "<init>", "()V", "Lxt3/a;", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVMImpl;", "viewModelProvider", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "factory", "Landroidx/appcompat/app/AppCompatActivity;", "appCompatActivity", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVM;", "providePriceBreakDownActivityViewModel", "(Lxt3/a;Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;Landroidx/appcompat/app/AppCompatActivity;)Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVM;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceBreakDownModule {
    public static final int $stable = 0;

    @PriceBreakDownScope
    @NotNull
    public final PriceBreakDownActivityVM providePriceBreakDownActivityViewModel(@NotNull InterfaceC83974a<PriceBreakDownActivityVMImpl> viewModelProvider, @NotNull ViewModelFactory factory, @NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        return (PriceBreakDownActivityVM) factory.newViewModel((FragmentActivity) appCompatActivity, (InterfaceC83974a) viewModelProvider);
    }
}
