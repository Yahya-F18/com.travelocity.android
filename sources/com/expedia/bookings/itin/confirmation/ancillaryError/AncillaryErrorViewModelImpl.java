package com.expedia.bookings.itin.confirmation.ancillaryError;

import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.tripstore.data.AncillaryBookingError;
import com.expedia.bookings.itin.tripstore.data.Itin;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AncillaryErrorViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/ancillaryError/AncillaryErrorViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/ancillaryError/ItinAncillaryErrorViewModel;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;)V", "bindAncillaryErrorViewList", "", "Lcom/expedia/bookings/itin/tripstore/data/AncillaryBookingError;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AncillaryErrorViewModelImpl implements ItinAncillaryErrorViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationRepository repository;

    public AncillaryErrorViewModelImpl(@NotNull ItinConfirmationRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    @Override // com.expedia.bookings.itin.confirmation.ancillaryError.ItinAncillaryErrorViewModel
    public List<AncillaryBookingError> bindAncillaryErrorViewList() {
        Itin itin = this.repository.getItin();
        if (itin != null) {
            return itin.getAncillaryBookingErrors();
        }
        return null;
    }
}
