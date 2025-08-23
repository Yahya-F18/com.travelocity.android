package com.expedia.hotels.infosite.details.fullScreenGallery.viewModel;

import aw3.InterfaceC5625s0;
import com.expedia.hotels.infosite.details.fullScreenGallery.model.SelectedItemImageData;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullScreenGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\tR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/fullScreenGallery/viewModel/FullScreenGalleryViewModel;", "", "", "isPinchToZoomEnabled", "()Z", "", "newOrientation", "", "onOrientationChanged", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "onImageChanged", "Law3/s0;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/model/SelectedItemImageData;", "getSelectedData", "()Law3/s0;", "selectedData", "Lnd3/x;", "getToolbarType", "toolbarType", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FullScreenGalleryViewModel {
    @NotNull
    InterfaceC5625s0<SelectedItemImageData> getSelectedData();

    @NotNull
    InterfaceC5625s0<EnumC54975x> getToolbarType();

    boolean isPinchToZoomEnabled();

    void onImageChanged(int index);

    void onOrientationChanged(int newOrientation);
}
