package com.expedia.bookings.itin.flight.pricingRewards.summary.container;

import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: FlightItinPricingContainerViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModel;", "", "<init>", "()V", "", "createLabels", "Lvt3/a;", "", "titleSubject", "Lvt3/a;", "getTitleSubject", "()Lvt3/a;", "Lvt3/b;", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "createPricingLabelSubject", "Lvt3/b;", "getCreatePricingLabelSubject", "()Lvt3/b;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class FlightItinPricingContainerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<ItinPricingRewardsPriceLineItem> createPricingLabelSubject;

    @NotNull
    private final C78331a<String> titleSubject;

    public FlightItinPricingContainerViewModel() {
        C78331a<String> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.titleSubject = c78331aM246046c;
        C78332b<ItinPricingRewardsPriceLineItem> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.createPricingLabelSubject = c78332bM246056c;
    }

    public abstract void createLabels();

    @NotNull
    public final C78332b<ItinPricingRewardsPriceLineItem> getCreatePricingLabelSubject() {
        return this.createPricingLabelSubject;
    }

    @NotNull
    public final C78331a<String> getTitleSubject() {
        return this.titleSubject;
    }
}
