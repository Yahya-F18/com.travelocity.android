package com.expedia.bookings.itin.confirmation.hotel;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.coupon.ItinConfirmationCouponInfoViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelItinConfirmationCouponInfoViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/hotel/HotelItinConfirmationCouponInfoViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/coupon/ItinConfirmationCouponInfoViewModel;", "strings", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", TextNodeElement.JSON_PROPERTY_TEXT, "", "getText", "()Ljava/lang/String;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelItinConfirmationCouponInfoViewModelImpl implements ItinConfirmationCouponInfoViewModel {
    public static final int $stable = 0;

    @NotNull
    private final String text;

    public HotelItinConfirmationCouponInfoViewModelImpl(@NotNull StringSource strings) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        this.text = strings.fetch(C9867R.string.itin_confirmation_coupon_info_text);
    }

    @Override // com.expedia.bookings.itin.confirmation.coupon.ItinConfirmationCouponInfoViewModel
    @NotNull
    public String getText() {
        return this.text;
    }
}
