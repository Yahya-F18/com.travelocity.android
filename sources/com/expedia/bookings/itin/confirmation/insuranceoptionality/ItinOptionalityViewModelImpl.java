package com.expedia.bookings.itin.confirmation.insuranceoptionality;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinOptionalityViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/insuranceoptionality/ItinOptionalityViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/insuranceoptionality/ItinOptionalityViewModel;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "posInfoProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)V", "getErrorMessage", "", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinOptionalityViewModelImpl implements ItinOptionalityViewModel {

    @NotNull
    public static final String OPTIONALITY_ERROR_ERROR_ID = "16089";

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private final StringSource stringSource;
    public static final int $stable = 8;

    public ItinOptionalityViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull StringSource stringSource, @NotNull IPOSInfoProvider posInfoProvider) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        this.repository = repository;
        this.stringSource = stringSource;
        this.posInfoProvider = posInfoProvider;
    }

    @Override // com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityViewModel
    public String getErrorMessage() {
        if (!Intrinsics.m123810e(this.repository.getErrorId(), OPTIONALITY_ERROR_ERROR_ID)) {
            return null;
        }
        String twoLetterCountryCode = this.posInfoProvider.getTwoLetterCountryCode();
        return (C41405k.m130398A(twoLetterCountryCode, OTCCPAGeolocationConstants.f65053US, true) || C41405k.m130398A(twoLetterCountryCode, "mx", true)) ? this.stringSource.fetch(C9867R.string.error_insurance_optionality_us_pos) : this.stringSource.fetch(C9867R.string.error_insurance_optionality_row_pos);
    }
}
