package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIToast;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsButton;
import s30.TripsInlineActionToast;
import s30.TripsStackedActionToast;
import s30.TripsToast;

/* compiled from: SDUITripsToastFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "buttonFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;)V", "Ls30/zn;", "apiTripsToast", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "create", "(Ls30/zn;)Lcom/expedia/bookings/data/sdui/SDUIToast;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsToastFactoryImpl implements SDUITripsToastFactory {

    @NotNull
    private final SDUITripsButtonFactory buttonFactory;

    public SDUITripsToastFactoryImpl(@NotNull SDUITripsButtonFactory buttonFactory) {
        Intrinsics.checkNotNullParameter(buttonFactory, "buttonFactory");
        this.buttonFactory = buttonFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsToastFactory
    public SDUIToast create(@NotNull TripsToast apiTripsToast) {
        TripsInlineActionToast.Button button;
        TripsButton tripsButton;
        SDUIButton sDUIButtonCreate;
        TripsStackedActionToast.Button button2;
        TripsButton tripsButton2;
        SDUIButton sDUIButtonCreate2;
        Intrinsics.checkNotNullParameter(apiTripsToast, "apiTripsToast");
        String str = apiTripsToast.get__typename();
        int iHashCode = str.hashCode();
        if (iHashCode != -911324662) {
            if (iHashCode != -381187240) {
                if (iHashCode == 474350827 && str.equals("TripsInfoToast")) {
                    return new SDUIToast.SDUIInfoToast(SDUIAnalyticsExtensionsKt.toSDUIAnalytics(apiTripsToast.getImpressionTracking()), apiTripsToast.getPrimary());
                }
            } else if (str.equals("TripsStackedActionToast")) {
                TripsStackedActionToast tripsStackedActionToast = apiTripsToast.getTripsStackedActionToast();
                if (tripsStackedActionToast == null || (button2 = tripsStackedActionToast.getButton()) == null || (tripsButton2 = button2.getTripsButton()) == null || (sDUIButtonCreate2 = this.buttonFactory.create(tripsButton2)) == null) {
                    return null;
                }
                return new SDUIToast.SDUIStackedActionToast(SDUIAnalyticsExtensionsKt.toSDUIAnalytics(apiTripsToast.getImpressionTracking()), apiTripsToast.getPrimary(), sDUIButtonCreate2);
            }
        } else if (str.equals("TripsInlineActionToast")) {
            TripsInlineActionToast tripsInlineActionToast = apiTripsToast.getTripsInlineActionToast();
            if (tripsInlineActionToast == null || (button = tripsInlineActionToast.getButton()) == null || (tripsButton = button.getTripsButton()) == null || (sDUIButtonCreate = this.buttonFactory.create(tripsButton)) == null) {
                return null;
            }
            return new SDUIToast.SDUIInlineActionToast(SDUIAnalyticsExtensionsKt.toSDUIAnalytics(apiTripsToast.getImpressionTracking()), apiTripsToast.getPrimary(), sDUIButtonCreate);
        }
        return new SDUIToast.SDUIInfoToast(SDUIAnalyticsExtensionsKt.toSDUIAnalytics(apiTripsToast.getImpressionTracking()), apiTripsToast.getPrimary());
    }
}
