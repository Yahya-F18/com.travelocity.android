package com.expedia.hotels.error;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.bookings.androidcommon.error.legacy.BaseErrorPresenter;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.dagger.HotelViewInjector;
import com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel;
import com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: HotelErrorPresenter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0002H\u0014J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018R+\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/hotels/error/HotelErrorPresenter;", "Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorPresenter;", "Lcom/expedia/hotels/error/HotelErrorViewModel;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;", "hotelDetailViewModel", "getHotelDetailViewModel", "()Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;", "setHotelDetailViewModel", "(Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;)V", "hotelDetailViewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "onDestroy", "", "setupViewModel", "vm", "setUp", "hotelViewInjector", "Lcom/expedia/hotels/dagger/HotelViewInjector;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelErrorPresenter extends BaseErrorPresenter<HotelErrorViewModel> {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(HotelErrorPresenter.class, "hotelDetailViewModel", "getHotelDetailViewModel()Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: hotelDetailViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty hotelDetailViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelErrorPresenter(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C15181R.layout.hotel_error_widget);
        Intrinsics.checkNotNullParameter(context, "context");
        this.hotelDetailViewModel = new NotNullObservableProperty<HotelDetailViewModel>() { // from class: com.expedia.hotels.error.HotelErrorPresenter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(HotelDetailViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final HotelDetailViewModel hotelDetailViewModel = newValue;
                hotelDetailViewModel.getHotelOffersSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.error.HotelErrorPresenter$hotelDetailViewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(HotelOffersResponse hotelOffersResponse) {
                        HotelInfoToolbarViewModel hotelInfoToolbarViewModel = hotelDetailViewModel.getHotelInfoToolbarViewModel();
                        Intrinsics.m123812g(hotelOffersResponse);
                        HotelInfoToolbarViewModel.bind$default(hotelInfoToolbarViewModel, hotelOffersResponse, false, null, null, null, 30, null);
                    }
                });
            }
        };
        getStandardToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.error.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HotelErrorPresenter._init_$lambda$1(this.f52447d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(HotelErrorPresenter hotelErrorPresenter, View view) {
        hotelErrorPresenter.getViewmodel().handleCheckoutErrors();
    }

    @NotNull
    public final HotelDetailViewModel getHotelDetailViewModel() {
        return (HotelDetailViewModel) this.hotelDetailViewModel.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.expedia.bookings.androidcommon.error.legacy.BaseErrorPresenter
    public void onDestroy() {
        getHotelDetailViewModel().onDestroy();
    }

    public final void setHotelDetailViewModel(@NotNull HotelDetailViewModel hotelDetailViewModel) {
        Intrinsics.checkNotNullParameter(hotelDetailViewModel, "<set-?>");
        this.hotelDetailViewModel.setValue(this, $$delegatedProperties[0], hotelDetailViewModel);
    }

    public final void setUp(@NotNull HotelViewInjector hotelViewInjector) {
        Intrinsics.checkNotNullParameter(hotelViewInjector, "hotelViewInjector");
        hotelViewInjector.injectView(this);
    }

    @Override // com.expedia.bookings.androidcommon.error.legacy.BaseErrorPresenter
    public void setupViewModel(@NotNull HotelErrorViewModel vm4) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        super.setupViewModel((HotelErrorPresenter) vm4);
    }
}
