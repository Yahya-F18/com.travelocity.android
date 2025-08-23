package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.CurrencyInfo;
import com.expedia.cars.data.details.DiscountBadge;
import com.expedia.cars.data.details.Icon;
import com.expedia.cars.data.details.Mark;
import com.expedia.cars.data.details.PaymentInfo;
import com.expedia.cars.data.details.Price;
import com.expedia.cars.data.details.PriceSubInfo;
import com.expedia.cars.data.details.PriceSummary;
import com.expedia.cars.data.details.Reference;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;
import tl.CarPhrase;
import tl.CarsRichText;

/* compiled from: MockPriceSummary.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/cars/components/mockData/MockPriceSummary;", "", "<init>", "()V", "priceSummary", "Lcom/expedia/cars/data/details/PriceSummary;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockPriceSummary {
    public static final int $stable = 0;

    @NotNull
    public static final MockPriceSummary INSTANCE = new MockPriceSummary();

    private MockPriceSummary() {
    }

    @NotNull
    public final PriceSummary priceSummary() {
        return new PriceSummary("Price is $100 now", new DiscountBadge(new Icon("", "", "", null, null), new Mark("", null), "", "DEAL_MEMBER"), new PriceSubInfo("22.0 per day", new Price(22.0d, "$22", new CurrencyInfo("USD", "USD Dollar", "$")), "per day"), null, new PaymentInfo(null, new Icon("", "", "", null, null), ""), C41063f.m123527n(), C41063f.m123527n(), new Reference("", new Price(50.0d, "$50", new CurrencyInfo("USD", "USD Dollar", "$"))), false, new PriceSubInfo(null, new Price(50.0d, "$45", new CurrencyInfo("USD", "USD Dollar", "$")), "total"), C41062e.m123518e(new CarPhrase("", null, new CarPhrase.OnCarPhrasePairText(new CarPhrase.RichText("", new CarsRichText("Free Cancellation", "positive", null)), new CarPhrase.RichSubText("", new CarsRichText("Cancellation till Oct 18", "positive", null))), null, null, null, null, null)));
    }
}
