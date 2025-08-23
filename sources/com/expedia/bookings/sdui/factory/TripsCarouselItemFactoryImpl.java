package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCarouselItemFactory.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsCarouselItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsCarouselItemFactory;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resourceFetcher", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "Lcom/expedia/bookings/sdui/factory/TripsImageTopCardFactory;", "imageTopCardFactory", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;", "slimCardFactory", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "screenDimensionSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;Lcom/expedia/bookings/sdui/factory/TripsImageTopCardFactory;Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUICarouselContainer;", "carousel", "Lj23/d$b;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUICarouselContainer;)Lj23/d$b;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "Lcom/expedia/bookings/sdui/factory/TripsImageTopCardFactory;", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsCarouselItemFactoryImpl implements TripsCarouselItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsImageTopCardFactory imageTopCardFactory;

    @NotNull
    private final IFetchResources resourceFetcher;

    @NotNull
    private final ResourceFinder resourceFinder;

    @NotNull
    private final ScreenDimensionSource screenDimensionSource;

    @NotNull
    private final TripsSlimCardFactory slimCardFactory;

    public TripsCarouselItemFactoryImpl(@NotNull IFetchResources resourceFetcher, @NotNull ResourceFinder resourceFinder, @NotNull TripsImageTopCardFactory imageTopCardFactory, @NotNull TripsSlimCardFactory slimCardFactory, @NotNull ScreenDimensionSource screenDimensionSource) {
        Intrinsics.checkNotNullParameter(resourceFetcher, "resourceFetcher");
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        Intrinsics.checkNotNullParameter(imageTopCardFactory, "imageTopCardFactory");
        Intrinsics.checkNotNullParameter(slimCardFactory, "slimCardFactory");
        Intrinsics.checkNotNullParameter(screenDimensionSource, "screenDimensionSource");
        this.resourceFetcher = resourceFetcher;
        this.resourceFinder = resourceFinder;
        this.imageTopCardFactory = imageTopCardFactory;
        this.slimCardFactory = slimCardFactory;
        this.screenDimensionSource = screenDimensionSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0127  */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.expedia.bookings.data.DrawableResource] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.expedia.bookings.data.DrawableResource$ResIdHolder] */
    @Override // com.expedia.bookings.sdui.factory.TripsCarouselItemFactory
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j23.AbstractC36062d.Carousel create(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.sdui.trips.SDUICarouselContainer r14) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.factory.TripsCarouselItemFactoryImpl.create(com.expedia.bookings.data.sdui.trips.SDUICarouselContainer):j23.d$b");
    }
}
