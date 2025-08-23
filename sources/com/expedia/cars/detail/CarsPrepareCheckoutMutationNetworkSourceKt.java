package com.expedia.cars.detail;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CurrencyInfo;
import com.expedia.cars.data.details.Price;
import com.expedia.cars.data.details.PriceSubInfo;
import com.expedia.cars.data.details.PriceSummary;
import com.expedia.cars.data.details.Url;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import ma.AbstractC46506w0;
import md0.CarNaturalKeyInput;
import md0.CheckoutOptionInput;
import md0.ContextInput;
import md0.ExposureInput;
import md0.MoneyInput;
import md0.OfferTokenInput;
import md0.j00;
import md0.xx1;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;

/* compiled from: CarsPrepareCheckoutMutationNetworkSource.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "", "carDetailsOfferToken", "Lcom/expedia/cars/data/details/PriceSummary;", "carDetailsPriceSummary", "Lcom/expedia/cars/data/details/CarActionableItem;", "carReserveAction", "Ljg/a;", "createCarsPrepareCheckoutMutation", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Ljava/lang/String;Lcom/expedia/cars/data/details/PriceSummary;Lcom/expedia/cars/data/details/CarActionableItem;)Ljg/a;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsPrepareCheckoutMutationNetworkSourceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidPropertyCheckoutPrepareCheckoutMutation createCarsPrepareCheckoutMutation(BexApiContextInputProvider bexApiContextInputProvider, String str, PriceSummary priceSummary, CarActionableItem carActionableItem) {
        Url url;
        Price price;
        CurrencyInfo currencyInfo;
        ContextInput contextInputCreateContextInput = bexApiContextInputProvider.createContextInput(C41062e.m123518e(new ExposureInput(1, "50653")));
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(C41062e.m123518e(new OfferTokenInput(xx1.f206404h, str == null ? "" : str)));
        if (str == null) {
            str = "";
        }
        String value = null;
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(C41062e.m123518e(new CarNaturalKeyInput(str, null, 2, null)));
        double amount = priceSummary.getTotal().getPrice().getAmount();
        PriceSubInfo lead = priceSummary.getLead();
        AbstractC46506w0.Present presentM146518b = companion.m146518b(new MoneyInput(amount, companion.m146518b((lead == null || (price = lead.getPrice()) == null || (currencyInfo = price.getCurrencyInfo()) == null) ? null : currencyInfo.getCode())));
        j00 j00Var = j00.f193278n;
        if (carActionableItem != null && (url = carActionableItem.getUrl()) != null) {
            value = url.getValue();
        }
        return new AndroidPropertyCheckoutPrepareCheckoutMutation(contextInputCreateContextInput, null, null, null, abstractC46506w0M146519c2, null, presentM146518b, companion.m146519c(C41062e.m123518e(new CheckoutOptionInput(j00Var, value != null ? value : ""))), abstractC46506w0M146519c, 46, null);
    }
}
