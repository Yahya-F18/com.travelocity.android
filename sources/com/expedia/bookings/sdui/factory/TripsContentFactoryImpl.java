package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsContentFactory.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsContentFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsContentFactory;", "Lcom/expedia/bookings/sdui/factory/TripsContentListFactory;", "contentListFactory", "Lcom/expedia/bookings/sdui/factory/TripsContentColumnsFactory;", "columnsFactory", "Lcom/expedia/bookings/sdui/factory/TripsEmblemsInlineContentFactory;", "emblemsFactory", "Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentListFactory;", "tripsEmbeddedContentListFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsContentListFactory;Lcom/expedia/bookings/sdui/factory/TripsContentColumnsFactory;Lcom/expedia/bookings/sdui/factory/TripsEmblemsInlineContentFactory;Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentListFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;", "content", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Ljava/util/List;", "Lcom/expedia/bookings/sdui/factory/TripsContentListFactory;", "Lcom/expedia/bookings/sdui/factory/TripsContentColumnsFactory;", "Lcom/expedia/bookings/sdui/factory/TripsEmblemsInlineContentFactory;", "Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentListFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsContentFactoryImpl implements TripsContentFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsContentColumnsFactory columnsFactory;

    @NotNull
    private final TripsContentListFactory contentListFactory;

    @NotNull
    private final TripsEmblemsInlineContentFactory emblemsFactory;

    @NotNull
    private final TripsEmbeddedContentListFactory tripsEmbeddedContentListFactory;

    public TripsContentFactoryImpl(@NotNull TripsContentListFactory contentListFactory, @NotNull TripsContentColumnsFactory columnsFactory, @NotNull TripsEmblemsInlineContentFactory emblemsFactory, @NotNull TripsEmbeddedContentListFactory tripsEmbeddedContentListFactory) {
        Intrinsics.checkNotNullParameter(contentListFactory, "contentListFactory");
        Intrinsics.checkNotNullParameter(columnsFactory, "columnsFactory");
        Intrinsics.checkNotNullParameter(emblemsFactory, "emblemsFactory");
        Intrinsics.checkNotNullParameter(tripsEmbeddedContentListFactory, "tripsEmbeddedContentListFactory");
        this.contentListFactory = contentListFactory;
        this.columnsFactory = columnsFactory;
        this.emblemsFactory = emblemsFactory;
        this.tripsEmbeddedContentListFactory = tripsEmbeddedContentListFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsContentFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsContent content, SDUIImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (content instanceof SDUITripsContent.TripsContentList) {
            return this.contentListFactory.create((SDUITripsContent.TripsContentList) content, impressionAnalytics);
        }
        if (content instanceof SDUITripsContent.TripsContentColumns) {
            return this.columnsFactory.create((SDUITripsContent.TripsContentColumns) content);
        }
        if (content instanceof SDUITripsContent.TripsEmblemsInlineContent) {
            return this.emblemsFactory.create((SDUITripsContent.TripsEmblemsInlineContent) content);
        }
        if (content instanceof SDUITripsContent.TripsEmbeddedContentList) {
            return this.tripsEmbeddedContentListFactory.create((SDUITripsContent.TripsEmbeddedContentList) content);
        }
        throw new NoWhenBranchMatchedException();
    }
}
