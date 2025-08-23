package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionUISPrimeAnalytics;
import com.expedia.bookings.sdui.TripsTypographyInlineLinkViewModel;
import com.expedia.bookings.sdui.TripsTypographyInlineTextItem;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTypographyInlineLinkItemFactory.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u0010\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineLinkItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineLinkItemFactory;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "<init>", "(Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "", "Lcom/expedia/bookings/sdui/TripsTypographyInlineTextItem;", "textItems", "Lb53/a;", "style", "", "listPosition", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "Lj23/d$n1;", "create", "(Ljava/util/List;Lb53/a;Ljava/lang/Integer;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lj23/d$n1;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "", "oneKeyLabel", "Ljava/lang/String;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsTypographyInlineLinkItemFactoryImpl implements TripsTypographyInlineLinkItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final String oneKeyLabel;

    public TripsTypographyInlineLinkItemFactoryImpl(@NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.analyticsLogger = analyticsLogger;
        this.oneKeyLabel = "OneKeyLabel";
    }

    @Override // com.expedia.bookings.sdui.factory.TripsTypographyInlineLinkItemFactory
    @NotNull
    public AbstractC36062d.TypographyInlineLink create(@NotNull List<TripsTypographyInlineTextItem> textItems, @NotNull EnumC6044a style, Integer listPosition, SDUIImpressionAnalytics impressionAnalytics) {
        SDUIImpressionUISPrimeAnalytics uisPrimeAnalytics;
        String referrerId;
        Intrinsics.checkNotNullParameter(textItems, "textItems");
        Intrinsics.checkNotNullParameter(style, "style");
        if (impressionAnalytics != null && (uisPrimeAnalytics = impressionAnalytics.getUisPrimeAnalytics()) != null && (referrerId = uisPrimeAnalytics.getReferrerId()) != null && StringsKt.m130297S(referrerId, this.oneKeyLabel, true)) {
            AnalyticsLogger.DefaultImpls.logImpression$default(this.analyticsLogger, impressionAnalytics, null, 2, null);
        }
        return new AbstractC36062d.TypographyInlineLink(new TripsTypographyInlineLinkViewModel(style, textItems, listPosition, null, 8, null));
    }
}
