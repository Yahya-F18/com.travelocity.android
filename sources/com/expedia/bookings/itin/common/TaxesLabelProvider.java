package com.expedia.bookings.itin.common;

import com.expedia.bookings.itin.tripstore.data.PaymentModel;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TaxesLabelProvider.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J1\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "", "getTaxesLabel", "", "defaultLabelRes", "", "isSwissDomesticFlight", "", "paymentModel", "Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;", "(Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/expedia/bookings/itin/tripstore/data/PaymentModel;)Ljava/lang/String;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TaxesLabelProvider {

    /* compiled from: TaxesLabelProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ String getTaxesLabel$default(TaxesLabelProvider taxesLabelProvider, Integer num, Boolean bool, PaymentModel paymentModel, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTaxesLabel");
            }
            if ((i14 & 1) != 0) {
                num = null;
            }
            if ((i14 & 2) != 0) {
                bool = null;
            }
            if ((i14 & 4) != 0) {
                paymentModel = null;
            }
            return taxesLabelProvider.getTaxesLabel(num, bool, paymentModel);
        }
    }

    @NotNull
    String getTaxesLabel(Integer defaultLabelRes, Boolean isSwissDomesticFlight, PaymentModel paymentModel);
}
