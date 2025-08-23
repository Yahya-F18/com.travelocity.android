package com.expedia.bookings.storefront.airattach;

import com.expedia.bookings.androidcommon.uilistitem.AirAttachCardItem;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AirAttachCardFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;", "", "airAttachCard", "Lcom/expedia/bookings/androidcommon/uilistitem/AirAttachCardItem;", "tripFolders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface AirAttachCardFactory {
    AirAttachCardItem airAttachCard(@NotNull List<TripFolder> tripFolders);
}
