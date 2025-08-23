package com.expedia.hotels.infosite.details.fullScreenGallery.repository;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.infosite.details.fullScreenGallery.model.SelectedItemImageData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullScreenGalleryRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepositoryImpl;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "<init>", "()V", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/model/SelectedItemImageData;", "data", "", "onImageItemSelected", "(Lcom/expedia/hotels/infosite/details/fullScreenGallery/model/SelectedItemImageData;)V", "Law3/e0;", "_imageItems", "Law3/e0;", "Law3/s0;", "imageItems", "Law3/s0;", "getImageItems", "()Law3/s0;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FullScreenGalleryRepositoryImpl implements FullScreenGalleryRepository {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<SelectedItemImageData> _imageItems;

    @NotNull
    private final InterfaceC5625s0<SelectedItemImageData> imageItems;

    public FullScreenGalleryRepositoryImpl() {
        InterfaceC5597e0<SelectedItemImageData> interfaceC5597e0M25784a = C5629u0.m25784a(new SelectedItemImageData(0, null, null, 4, null));
        this._imageItems = interfaceC5597e0M25784a;
        this.imageItems = interfaceC5597e0M25784a;
    }

    @Override // com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository
    @NotNull
    public InterfaceC5625s0<SelectedItemImageData> getImageItems() {
        return this.imageItems;
    }

    @Override // com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository
    public void onImageItemSelected(@NotNull SelectedItemImageData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC5597e0<SelectedItemImageData> interfaceC5597e0 = this._imageItems;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), data)) {
        }
    }
}
