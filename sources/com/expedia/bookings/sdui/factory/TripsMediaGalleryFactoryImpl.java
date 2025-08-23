package com.expedia.bookings.sdui.factory;

import android.view.View;
import com.expedia.bookings.androidcommon.mediagallery.MediaGalleryData;
import com.expedia.bookings.androidcommon.mediagallery.MediaGalleryImage;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsMedia;
import com.expedia.bookings.data.sdui.trips.SDUITripsMediaGallery;
import com.expedia.bookings.sdui.TripsGalleryCarouselViewModel;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMediaGalleryFactory.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryFactory;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryImageFactory;", "tripsMediaGalleryImageFactory", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryImageFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGallery;", "tripsMediaGallery", "Lj23/d$f0;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGallery;)Lj23/d$f0;", "Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;", "mediaGalleryData", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "Landroid/view/View$OnClickListener;", "getImageClickListener", "(Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Landroid/view/View$OnClickListener;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryImageFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsMediaGalleryFactoryImpl implements TripsMediaGalleryFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    @NotNull
    private final TripsMediaGalleryImageFactory tripsMediaGalleryImageFactory;

    public TripsMediaGalleryFactoryImpl(@NotNull TripsActionHandler tripsActionHandler, @NotNull TripsMediaGalleryImageFactory tripsMediaGalleryImageFactory) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripsMediaGalleryImageFactory, "tripsMediaGalleryImageFactory");
        this.tripsActionHandler = tripsActionHandler;
        this.tripsMediaGalleryImageFactory = tripsMediaGalleryImageFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getImageClickListener$lambda$2(TripsMediaGalleryFactoryImpl tripsMediaGalleryFactoryImpl, MediaGalleryData mediaGalleryData, SDUIAnalytics sDUIAnalytics, boolean z14, View view) {
        TripsActionHandler tripsActionHandler = tripsMediaGalleryFactoryImpl.tripsActionHandler;
        Intrinsics.m123812g(view);
        tripsActionHandler.onClick(view, new TripsAction.OpenMediaGalleryAction(mediaGalleryData), sDUIAnalytics, Boolean.valueOf(z14));
    }

    @Override // com.expedia.bookings.sdui.factory.TripsMediaGalleryFactory
    @NotNull
    public AbstractC36062d.GalleryCarousel create(@NotNull SDUITripsMediaGallery tripsMediaGallery) {
        Intrinsics.checkNotNullParameter(tripsMediaGallery, "tripsMediaGallery");
        List<SDUITripsMedia> media = tripsMediaGallery.getMedia();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(media, 10));
        for (SDUITripsMedia sDUITripsMedia : media) {
            arrayList.add(new MediaGalleryImage(sDUITripsMedia.getMedia().getUrl(), sDUITripsMedia.getMedia().getDescription()));
        }
        List<SDUITripsMedia> media2 = tripsMediaGallery.getMedia();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(media2, 10));
        int i14 = 0;
        for (Object obj : media2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList2.add(this.tripsMediaGalleryImageFactory.create(((SDUITripsMedia) obj).getMedia(), getImageClickListener(new MediaGalleryData(arrayList, i14, tripsMediaGallery.getPreviousButtonText(), tripsMediaGallery.getNextButtonText()), tripsMediaGallery.getAnalytics(), false)));
            i14 = i15;
        }
        return new AbstractC36062d.GalleryCarousel(new TripsGalleryCarouselViewModel(arrayList2, null, null, null, 0, null, tripsMediaGallery.getPreviousButtonText(), tripsMediaGallery.getNextButtonText(), 62, null));
    }

    @NotNull
    public final View.OnClickListener getImageClickListener(@NotNull final MediaGalleryData mediaGalleryData, @NotNull final SDUIAnalytics analytics, final boolean enabledForOfflineView) {
        Intrinsics.checkNotNullParameter(mediaGalleryData, "mediaGalleryData");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new View.OnClickListener() { // from class: com.expedia.bookings.sdui.factory.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TripsMediaGalleryFactoryImpl.getImageClickListener$lambda$2(this.f49032d, mediaGalleryData, analytics, enabledForOfflineView, view);
            }
        };
    }
}
