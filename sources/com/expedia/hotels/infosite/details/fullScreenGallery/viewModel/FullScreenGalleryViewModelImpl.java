package com.expedia.hotels.infosite.details.fullScreenGallery.viewModel;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.infosite.details.fullScreenGallery.model.SelectedItemImageData;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullScreenGalleryViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R \u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R \u0010,\u001a\b\u0012\u0004\u0012\u00020)0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'¨\u0006."}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/fullScreenGallery/viewModel/FullScreenGalleryViewModelImpl;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/viewModel/FullScreenGalleryViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "repository", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "hotelTracking", "<init>", "(Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/hotels/reviews/tracking/IHotelTracking;)V", "", "isPinchToZoomEnabled", "()Z", "", "newOrientation", "", "onOrientationChanged", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "onImageChanged", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "getRepository", "()Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "_previousImageIndex", "I", "_currentOrientation", "Ljava/lang/Integer;", "Law3/s0;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/model/SelectedItemImageData;", "selectedData", "Law3/s0;", "getSelectedData", "()Law3/s0;", "Law3/e0;", "Lnd3/x;", "_toolbarType", "Law3/e0;", "toolbarType", "getToolbarType", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FullScreenGalleryViewModelImpl extends AbstractC4086d1 implements FullScreenGalleryViewModel {
    public static final int $stable = 8;
    private Integer _currentOrientation;
    private int _previousImageIndex;

    @NotNull
    private final InterfaceC5597e0<EnumC54975x> _toolbarType;

    @NotNull
    private final IHotelTracking hotelTracking;

    @NotNull
    private final FullScreenGalleryRepository repository;

    @NotNull
    private final InterfaceC5625s0<SelectedItemImageData> selectedData;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC5625s0<EnumC54975x> toolbarType;

    public FullScreenGalleryViewModelImpl(@NotNull FullScreenGalleryRepository repository, @NotNull TnLEvaluator tnLEvaluator, @NotNull IHotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        this.repository = repository;
        this.tnLEvaluator = tnLEvaluator;
        this.hotelTracking = hotelTracking;
        this._previousImageIndex = repository.getImageItems().getValue().getSelectedIndex();
        this.selectedData = repository.getImageItems();
        InterfaceC5597e0<EnumC54975x> interfaceC5597e0M25784a = C5629u0.m25784a(EnumC54975x.f217496e);
        this._toolbarType = interfaceC5597e0M25784a;
        this.toolbarType = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    @NotNull
    public final IHotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    @NotNull
    public final FullScreenGalleryRepository getRepository() {
        return this.repository;
    }

    @Override // com.expedia.hotels.infosite.details.fullScreenGallery.viewModel.FullScreenGalleryViewModel
    @NotNull
    public InterfaceC5625s0<SelectedItemImageData> getSelectedData() {
        return this.selectedData;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // com.expedia.hotels.infosite.details.fullScreenGallery.viewModel.FullScreenGalleryViewModel
    @NotNull
    public InterfaceC5625s0<EnumC54975x> getToolbarType() {
        return this.toolbarType;
    }

    @Override // com.expedia.hotels.infosite.details.fullScreenGallery.viewModel.FullScreenGalleryViewModel
    public boolean isPinchToZoomEnabled() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.details.fullScreenGallery.viewModel.FullScreenGalleryViewModel
    public void onImageChanged(int index) {
        Integer num = this._currentOrientation;
        if (num != null) {
            int iIntValue = num.intValue();
            int i14 = this._previousImageIndex;
            if (index > i14) {
                this.hotelTracking.trackFullScreenGalleryNextImage(i14, iIntValue);
            } else if (index < i14) {
                this.hotelTracking.trackFullScreenGalleryPreviousImage(i14, iIntValue);
            }
            this._previousImageIndex = index;
        }
    }

    @Override // com.expedia.hotels.infosite.details.fullScreenGallery.viewModel.FullScreenGalleryViewModel
    public void onOrientationChanged(int newOrientation) {
        Integer num = this._currentOrientation;
        if (num == null || num.intValue() != newOrientation) {
            this.hotelTracking.trackFullScreenGalleryOrientationChange(newOrientation);
        }
        this._currentOrientation = Integer.valueOf(newOrientation);
        if (newOrientation == 2) {
            this._toolbarType.mo25601h(EnumC54975x.f217500i);
        } else {
            this._toolbarType.mo25601h(EnumC54975x.f217496e);
        }
    }
}
