package com.expedia.bookings.itin.confirmation.utils;

import android.content.Context;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationViewItineraryRouter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "navUtils", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", PlaceTypes.ROUTE, "", "context", "Landroid/content/Context;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationViewItineraryRouter {
    public static final int $stable = 8;

    @NotNull
    private final ItinIdentifier itinIdentifier;

    @NotNull
    private final INavUtilsWrapper navUtils;

    @NotNull
    private final ItinConfirmationRepository repository;

    public ItinConfirmationViewItineraryRouter(@NotNull ItinConfirmationRepository repository, @NotNull ItinIdentifier itinIdentifier, @NotNull INavUtilsWrapper navUtils) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        this.repository = repository;
        this.itinIdentifier = itinIdentifier;
        this.navUtils = navUtils;
    }

    public final void route(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.navUtils.goToItinFromConfirmation(context, this.itinIdentifier.getItinId(), this.repository.getFolderId());
    }
}
