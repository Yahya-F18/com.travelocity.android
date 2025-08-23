package com.expedia.hotels.infosite.details.fullScreenGallery.repository;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.infosite.details.fullScreenGallery.viewModel.FullScreenGalleryViewModelImpl;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: FullScreenGalleryViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryViewModelFactory;", "Landroidx/lifecycle/g1$c;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "repository", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "hotelTracking", "<init>", "(Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/hotels/reviews/tracking/IHotelTracking;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "getRepository", "()Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FullScreenGalleryViewModelFactory implements C4095g1.c {
    public static final int $stable = 8;

    @NotNull
    private final IHotelTracking hotelTracking;

    @NotNull
    private final FullScreenGalleryRepository repository;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public FullScreenGalleryViewModelFactory(@NotNull FullScreenGalleryRepository repository, @NotNull TnLEvaluator tnLEvaluator, @NotNull IHotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        this.repository = repository;
        this.tnLEvaluator = tnLEvaluator;
        this.hotelTracking = hotelTracking;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull Class cls, @NotNull AbstractC78835a abstractC78835a) {
        return super.create(cls, abstractC78835a);
    }

    @NotNull
    public final IHotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    @NotNull
    public final FullScreenGalleryRepository getRepository() {
        return this.repository;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull KClass kClass, @NotNull AbstractC78835a abstractC78835a) {
        return super.create(kClass, abstractC78835a);
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new FullScreenGalleryViewModelImpl(this.repository, this.tnLEvaluator, this.hotelTracking);
    }
}
