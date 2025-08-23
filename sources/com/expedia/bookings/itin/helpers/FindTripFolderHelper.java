package com.expedia.bookings.itin.helpers;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderProduct;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FindTripFolderHelper.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0003H&J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0003H&J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u0003H&J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0003H&J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0003H&J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "", "getTripFolderIdFor", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "getTripFolderFor", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "tripFolderId", "getTripFolderProductFor", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderProduct;", "uniqueId", FlightsConstants.LEG_NUMBER, "getTripFolderIdFromItinId", "itinId", "getTripFolderIdFromUniqueId", "getTripFolderFromUniqueId", "getTripFolderIdFromItinNum", "itinNum", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface FindTripFolderHelper {
    TripFolder getTripFolderFor(@NotNull String tripFolderId);

    TripFolder getTripFolderFromUniqueId(@NotNull String uniqueId);

    String getTripFolderIdFor(@NotNull ItinIdentifier identifier);

    String getTripFolderIdFromItinId(@NotNull String itinId);

    String getTripFolderIdFromItinNum(@NotNull String itinNum);

    String getTripFolderIdFromUniqueId(@NotNull String uniqueId);

    TripFolderProduct getTripFolderProductFor(@NotNull String uniqueId);

    TripFolderProduct getTripFolderProductFor(@NotNull String uniqueId, String legNumber);
}
