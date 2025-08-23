package com.expedia.bookings.itin.tripstore;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.extensions.TripFolderExtensionsKt;
import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSource;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOrphanHelper;
import com.expedia.bookings.itin.tripstore.utils.TripsRepository;
import com.expedia.bookings.utils.DateTimeSource;
import com.google.gson.C19427e;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsStorageManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0015H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u00152\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130!H\u0016¢\u0006\u0004\b)\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/TripsStorageManagerImpl;", "Lcom/expedia/bookings/itin/tripstore/TripsStorageManager;", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "tripFolderJsonFileUtils", "tripDetailsJsonFileUtils", "Lcom/expedia/bookings/itin/tripstore/utils/TripsRepository;", "tripsRepo", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "jsonToFolderUtil", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOrphanHelper;", "orphanHelper", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "tripFolderOfflineDataSource", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;Lcom/expedia/bookings/itin/tripstore/utils/TripsRepository;Lcom/google/gson/e;Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOrphanHelper;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;)V", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "folderFromApi", "", "writeTripFolderToDiskAndOverwriteIfInfoChanged", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolder;)V", "folderFromDisk", "", "shouldOverwriteTripFolder", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolder;Lcom/expedia/bookings/itin/tripstore/data/TripFolder;)Z", "", "folderId", "folder", "writeAndAddToRepo", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/TripFolder;)V", "", "Lcom/expedia/bookings/itin/tripstore/data/ItinDetailsResponse;", "tripDetails", "storeTripDetailsToLocalStorage", "(Ljava/util/List;)V", "clearStorage", "()V", "folders", "writeFoldersToDisk", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "Lcom/expedia/bookings/itin/tripstore/utils/TripsRepository;", "Lcom/google/gson/e;", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOrphanHelper;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripsStorageManagerImpl implements TripsStorageManager {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final FolderProvider jsonToFolderUtil;

    @NotNull
    private final TripFolderOrphanHelper orphanHelper;

    @NotNull
    private final ITripsJsonFileUtils tripDetailsJsonFileUtils;

    @NotNull
    private final ITripsJsonFileUtils tripFolderJsonFileUtils;

    @NotNull
    private final TripFolderOfflineDataSource tripFolderOfflineDataSource;

    @NotNull
    private final TripsRepository tripsRepo;

    public TripsStorageManagerImpl(@NotNull ITripsJsonFileUtils tripFolderJsonFileUtils, @NotNull ITripsJsonFileUtils tripDetailsJsonFileUtils, @NotNull TripsRepository tripsRepo, @NotNull C19427e gson, @NotNull FolderProvider jsonToFolderUtil, @NotNull TripFolderOrphanHelper orphanHelper, @NotNull DateTimeSource dateTimeSource, @NotNull TripFolderOfflineDataSource tripFolderOfflineDataSource) {
        Intrinsics.checkNotNullParameter(tripFolderJsonFileUtils, "tripFolderJsonFileUtils");
        Intrinsics.checkNotNullParameter(tripDetailsJsonFileUtils, "tripDetailsJsonFileUtils");
        Intrinsics.checkNotNullParameter(tripsRepo, "tripsRepo");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(jsonToFolderUtil, "jsonToFolderUtil");
        Intrinsics.checkNotNullParameter(orphanHelper, "orphanHelper");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(tripFolderOfflineDataSource, "tripFolderOfflineDataSource");
        this.tripFolderJsonFileUtils = tripFolderJsonFileUtils;
        this.tripDetailsJsonFileUtils = tripDetailsJsonFileUtils;
        this.tripsRepo = tripsRepo;
        this.gson = gson;
        this.jsonToFolderUtil = jsonToFolderUtil;
        this.orphanHelper = orphanHelper;
        this.dateTimeSource = dateTimeSource;
        this.tripFolderOfflineDataSource = tripFolderOfflineDataSource;
    }

    private final boolean shouldOverwriteTripFolder(TripFolder folderFromApi, TripFolder folderFromDisk) {
        if (folderFromDisk == null || !TripFolderExtensionsKt.isDetail(folderFromDisk)) {
            return true;
        }
        return (Intrinsics.m123810e(folderFromApi.getTitle(), folderFromDisk.getTitle()) && Intrinsics.m123810e(folderFromApi.getLocalizedDateRange().getLongDateRange(), folderFromDisk.getLocalizedDateRange().getLongDateRange()) && !(folderFromApi.getBookingStatus() != folderFromDisk.getBookingStatus()) && Intrinsics.m123810e(CollectionsKt.m123328e1(folderFromApi.getLobs()), CollectionsKt.m123328e1(folderFromDisk.getLobs()))) ? false : true;
    }

    private final void writeTripFolderToDiskAndOverwriteIfInfoChanged(TripFolder folderFromApi) {
        String tripFolderId = folderFromApi.getTripFolderId();
        if (shouldOverwriteTripFolder(folderFromApi, this.jsonToFolderUtil.getTripFolderDetails(tripFolderId))) {
            folderFromApi.setLastUpdatedTime(this.dateTimeSource.now());
            writeAndAddToRepo(tripFolderId, folderFromApi);
        }
    }

    @Override // com.expedia.bookings.itin.tripstore.TripsStorageManager
    public void clearStorage() {
        this.tripFolderJsonFileUtils.deleteAllFiles();
        this.tripDetailsJsonFileUtils.deleteAllFiles();
        this.tripsRepo.clearCache();
    }

    @Override // com.expedia.bookings.itin.tripstore.TripsStorageManager
    public void storeTripDetailsToLocalStorage(@NotNull List<ItinDetailsResponse> tripDetails) {
        Intrinsics.checkNotNullParameter(tripDetails, "tripDetails");
        for (ItinDetailsResponse itinDetailsResponse : tripDetails) {
            Itin itin = itinDetailsResponse.getItin();
            if (itin != null) {
                this.tripDetailsJsonFileUtils.writeToFile(itin.getTripId(), this.gson.m53917x(itinDetailsResponse));
            }
        }
    }

    @Override // com.expedia.bookings.itin.tripstore.TripsStorageManager
    public void writeAndAddToRepo(@NotNull String folderId, @NotNull TripFolder folder) {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        Intrinsics.checkNotNullParameter(folder, "folder");
        this.tripFolderJsonFileUtils.writeToFile(folderId, this.gson.m53917x(folder));
    }

    @Override // com.expedia.bookings.itin.tripstore.TripsStorageManager
    public void writeFoldersToDisk(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        Iterator<T> it = folders.iterator();
        while (it.hasNext()) {
            writeTripFolderToDiskAndOverwriteIfInfoChanged((TripFolder) it.next());
        }
        this.orphanHelper.removeOrphanFoldersAndItinDetails(folders);
        this.tripFolderOfflineDataSource.reloadFromDisk();
    }
}
