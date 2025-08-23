package com.expedia.bookings.itin.common;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.data.PaymentModel;
import com.expedia.bookings.platformfeatures.pos.GetPointOfSaleId;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TaxesLabelProvider.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/TaxesLabelProviderImpl;", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getPointOfSaleId", "Lcom/expedia/bookings/platformfeatures/pos/GetPointOfSaleId;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/pos/GetPointOfSaleId;)V", "getTaxesLabel", "", "defaultLabelRes", "", "isSwissDomesticFlight", "", "paymentModel", "Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;", "(Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;)Ljava/lang/String;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TaxesLabelProviderImpl implements TaxesLabelProvider {
    public static final int $stable = 8;

    @NotNull
    private final GetPointOfSaleId getPointOfSaleId;

    @NotNull
    private final StringSource stringProvider;

    public TaxesLabelProviderImpl(@NotNull StringSource stringProvider, @NotNull GetPointOfSaleId getPointOfSaleId) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(getPointOfSaleId, "getPointOfSaleId");
        this.stringProvider = stringProvider;
        this.getPointOfSaleId = getPointOfSaleId;
    }

    @Override // com.expedia.bookings.itin.common.TaxesLabelProvider
    @NotNull
    public String getTaxesLabel(Integer defaultLabelRes, Boolean isSwissDomesticFlight, PaymentModel paymentModel) {
        return this.stringProvider.fetch((this.getPointOfSaleId.invoke() != PointOfSaleId.SWITZERLAND || Intrinsics.m123810e(isSwissDomesticFlight, Boolean.FALSE) || paymentModel == PaymentModel.HOTEL_COLLECT) ? defaultLabelRes != null ? defaultLabelRes.intValue() : C9867R.string.itin_price_summary_taxes_and_fees_label : C9867R.string.itin_price_summary_vat_label);
    }
}
