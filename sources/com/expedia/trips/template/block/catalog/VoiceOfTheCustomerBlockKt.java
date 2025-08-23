package com.expedia.trips.template.block.catalog;

import com.expedia.trips.template.TripsScreen;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: VoiceOfTheCustomerBlock.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"pageName", "", "Lcom/expedia/trips/template/TripsScreen;", "getPageName", "(Lcom/expedia/trips/template/TripsScreen;)Ljava/lang/String;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class VoiceOfTheCustomerBlockKt {

    /* compiled from: VoiceOfTheCustomerBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripsScreen.values().length];
            try {
                iArr[TripsScreen.TRIP_OVERVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripsScreen.TRIP_ITEM_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripsScreen.TRIP_ASSIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripsScreen.TRIP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripsScreen.TRIP_PENDING_INVITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripsScreen.TRIP_RIDE_SHARE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getPageName(TripsScreen tripsScreen) {
        switch (WhenMappings.$EnumSwitchMapping$0[tripsScreen.ordinal()]) {
            case 1:
                return "app.TripOverview";
            case 2:
                return "app.TripItemDetails";
            case 3:
                return "app.TripToDo";
            case 4:
                return "app.TripList";
            case 5:
                return "app.PendingInvite";
            case 6:
                return "app.TripRideShare";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
