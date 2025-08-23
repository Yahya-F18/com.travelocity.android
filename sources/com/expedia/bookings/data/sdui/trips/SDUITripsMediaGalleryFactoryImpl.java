package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIImage;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsMediaGallery;

/* compiled from: SDUITripsMediaGalleryFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGalleryFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGalleryFactory;", "<init>", "()V", "Ls30/me;", "mediaGallery", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGallery;", "create", "(Ls30/me;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGallery;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsMediaGalleryFactoryImpl implements SDUITripsMediaGalleryFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsMediaGalleryFactory
    public SDUITripsMediaGallery create(@NotNull TripsMediaGallery mediaGallery) {
        ClientSideAnalytics clientSideAnalytics;
        SDUIAnalytics sDUIAnalytics;
        String strM120543g;
        Image image;
        String strM120541e;
        Intrinsics.checkNotNullParameter(mediaGallery, "mediaGallery");
        String nextButtonText = mediaGallery.getNextButtonText();
        String previousButtonText = mediaGallery.getPreviousButtonText();
        TripsMediaGallery.Analytics analytics = mediaGallery.getAnalytics();
        if (analytics == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null || (sDUIAnalytics = SDUIAnalyticsExtensionsKt.toSDUIAnalytics(clientSideAnalytics)) == null) {
            return null;
        }
        List<TripsMediaGallery.Medium> listM211824b = mediaGallery.m211824b();
        ArrayList arrayList = new ArrayList();
        for (TripsMediaGallery.Medium medium : listM211824b) {
            Image image2 = medium.getTripsMedia().getMedia().getImage();
            SDUITripsMedia sDUITripsMedia = (image2 == null || (strM120543g = image2.m120543g()) == null || (image = medium.getTripsMedia().getMedia().getImage()) == null || (strM120541e = image.m120541e()) == null) ? null : new SDUITripsMedia(new SDUIImage(strM120543g, strM120541e));
            if (sDUITripsMedia != null) {
                arrayList.add(sDUITripsMedia);
            }
        }
        return new SDUITripsMediaGallery(nextButtonText, previousButtonText, arrayList, sDUIAnalytics);
    }
}
