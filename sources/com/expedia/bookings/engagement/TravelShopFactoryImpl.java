package com.expedia.bookings.engagement;

import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelShopItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelShopFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J$\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/engagement/TravelShopFactoryImpl;", "Lcom/expedia/bookings/engagement/TravelShopFactory;", "tnlTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getTravelShopsVar1", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelShopItem;", "data", LastActivitySignalDataKt.LAST_ACTIVITY_SIGNAL_KEY, "", "getTravelShopsVar3", "getTRavelShopsVar2", "getTravelShopItem", "variant", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelShopFactoryImpl implements TravelShopFactory {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    public TravelShopFactoryImpl(@NotNull TnLEvaluator tnlTestEvaluator) {
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        this.tnlTestEvaluator = tnlTestEvaluator;
    }

    private final DestinationTravelShopItem getTRavelShopsVar2(DestinationTravelShopItem data) {
        if (this.tnlTestEvaluator.isVariantTwo(TnLMVTValue.TRAVEL_SHOP_PREVIEW_MODULE, true)) {
            return data;
        }
        return null;
    }

    private final DestinationTravelShopItem getTravelShopsVar1(DestinationTravelShopItem data, boolean lastActivitySignal) {
        TnLEvaluator tnLEvaluator = this.tnlTestEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.TRAVEL_SHOP_PREVIEW_MODULE;
        if (tnLEvaluator.isVariantOne(tnLMVTValue, true) || ((this.tnlTestEvaluator.isVariantTwo(tnLMVTValue, true) && lastActivitySignal) || (this.tnlTestEvaluator.isVariantNth(tnLMVTValue, 3, true) && lastActivitySignal))) {
            return data;
        }
        return null;
    }

    private final DestinationTravelShopItem getTravelShopsVar3(DestinationTravelShopItem data) {
        if (this.tnlTestEvaluator.isVariantNth(TnLMVTValue.TRAVEL_SHOP_PREVIEW_MODULE, 3, true)) {
            return data;
        }
        return null;
    }

    @Override // com.expedia.bookings.engagement.TravelShopFactory
    public DestinationTravelShopItem getTravelShopItem(int variant, DestinationTravelShopItem data, boolean lastActivitySignal) {
        if (data != null) {
            data.setCanShowLink(this.tnlTestEvaluator.isVariant(TnLMVTValue.TRAVEL_SHOP_LINK, true));
        }
        if (variant == 1) {
            return getTravelShopsVar1(data, lastActivitySignal);
        }
        if (variant == 2) {
            return getTRavelShopsVar2(data);
        }
        if (variant != 3) {
            return null;
        }
        return getTravelShopsVar3(data);
    }
}
