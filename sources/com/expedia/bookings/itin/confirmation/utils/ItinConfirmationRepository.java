package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import kotlin.Metadata;

/* compiled from: ItinConfirmationRepository.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0011H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "getFolder", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getItin", "()Lcom/expedia/bookings/itin/tripstore/data/Itin;", "errorId", "", "getErrorId", "()Ljava/lang/String;", "folderId", "getFolderId", "fetchFolders", "", "clearFolders", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinConfirmationRepository {
    void clearFolders();

    void fetchFolders();

    String getErrorId();

    TripFolder getFolder();

    String getFolderId();

    Itin getItin();
}
