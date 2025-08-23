package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.google.gson.C19427e;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010#J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0&H\u0016¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140&H\u0016¢\u0006\u0004\b)\u0010(J\u001b\u0010*\u001a\u0004\u0018\u00010\u00142\b\u0010$\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b*\u0010\u0019J\u0019\u0010,\u001a\u0004\u0018\u00010\r2\u0006\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010-R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010.R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010/R \u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0014008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R \u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripsRepositoryImpl;", "Lcom/expedia/bookings/itin/tripstore/utils/TripsRepository;", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "tripFolderJsonFileUtils", "tripDetailsJsonFileUtils", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/itin/tripstore/utils/TripsHasher;", "hasher", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;Lcom/google/gson/e;Lcom/expedia/bookings/itin/tripstore/utils/TripsHasher;)V", "", "hashed", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "getTripFolderFromHashedID", "(Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "tripFolder", "", "addFolderToMap", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolder;Ljava/lang/String;)V", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itin", "addItinToMap", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;Ljava/lang/String;)V", "getItinFromHashedId", "(Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/Itin;", "folder", "addFolder", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolder;)V", "addItin", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "clearCache", "()V", "folderId", "removeFolder", "(Ljava/lang/String;)V", "itinId", "removeItin", "", "getTripFolders", "()Ljava/util/List;", "getItinList", "getItin", "tripFolderId", "getTripFolderDetails", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "Lcom/google/gson/e;", "Lcom/expedia/bookings/itin/tripstore/utils/TripsHasher;", "Ljava/util/concurrent/ConcurrentMap;", "itinMap", "Ljava/util/concurrent/ConcurrentMap;", "folderMap", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripsRepositoryImpl implements TripsRepository {
    public static final int $stable = 8;

    @NotNull
    private final ConcurrentMap<String, TripFolder> folderMap;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final TripsHasher hasher;

    @NotNull
    private final ConcurrentMap<String, Itin> itinMap;

    @NotNull
    private final ITripsJsonFileUtils tripDetailsJsonFileUtils;

    @NotNull
    private final ITripsJsonFileUtils tripFolderJsonFileUtils;

    public TripsRepositoryImpl(@NotNull ITripsJsonFileUtils tripFolderJsonFileUtils, @NotNull ITripsJsonFileUtils tripDetailsJsonFileUtils, @NotNull C19427e gson, @NotNull TripsHasher hasher) {
        Intrinsics.checkNotNullParameter(tripFolderJsonFileUtils, "tripFolderJsonFileUtils");
        Intrinsics.checkNotNullParameter(tripDetailsJsonFileUtils, "tripDetailsJsonFileUtils");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(hasher, "hasher");
        this.tripFolderJsonFileUtils = tripFolderJsonFileUtils;
        this.tripDetailsJsonFileUtils = tripDetailsJsonFileUtils;
        this.gson = gson;
        this.hasher = hasher;
        this.itinMap = new ConcurrentHashMap();
        this.folderMap = new ConcurrentHashMap();
    }

    private final void addFolderToMap(TripFolder tripFolder, String hashed) {
        this.folderMap.put(hashed, tripFolder);
    }

    private final void addItinToMap(Itin itin, String hashed) {
        this.itinMap.put(hashed, itin);
    }

    private final Itin getItinFromHashedId(String hashed) {
        Itin itin = this.itinMap.get(hashed);
        if (itin == null) {
            itin = null;
            try {
                String fromHashedFile = this.tripDetailsJsonFileUtils.readFromHashedFile(hashed);
                if (fromHashedFile != null) {
                    itin = ((ItinDetailsResponse) this.gson.m53906l(fromHashedFile, ItinDetailsResponse.class)).getItin();
                }
            } catch (Exception unused) {
            }
            if (itin != null) {
                addItinToMap(itin, hashed);
            }
        }
        return itin;
    }

    private final TripFolder getTripFolderFromHashedID(String hashed) {
        TripFolder tripFolder = this.folderMap.get(hashed);
        if (tripFolder == null) {
            tripFolder = null;
            try {
                String fromHashedFile = this.tripFolderJsonFileUtils.readFromHashedFile(hashed);
                if (fromHashedFile != null) {
                    tripFolder = (TripFolder) this.gson.m53906l(fromHashedFile, TripFolder.class);
                }
            } catch (Exception unused) {
            }
            if (tripFolder != null) {
                addFolderToMap(tripFolder, hashed);
            }
        }
        return tripFolder;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripsRepository
    public void addFolder(@NotNull TripFolder folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        addFolderToMap(folder, this.hasher.hashString(folder.getTripFolderId()));
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripsRepository
    public void addItin(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        String tripId = itin.getTripId();
        if (tripId != null) {
            addItinToMap(itin, this.hasher.hashString(tripId));
        }
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripsRepository
    public void clearCache() {
        this.folderMap.clear();
        this.itinMap.clear();
    }

    @Override // com.expedia.bookings.androidcommon.itin.ItinSource
    public Itin getItin(String itinId) {
        if (itinId != null) {
            return getItinFromHashedId(this.hasher.hashString(itinId));
        }
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.itin.ItinSource
    @NotNull
    public List<Itin> getItinList() {
        List<String> allFileNames = this.tripDetailsJsonFileUtils.getAllFileNames();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = allFileNames.iterator();
        while (it.hasNext()) {
            Itin itinFromHashedId = getItinFromHashedId((String) it.next());
            if (itinFromHashedId != null) {
                arrayList.add(itinFromHashedId);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.FolderProvider
    public TripFolder getTripFolderDetails(@NotNull String tripFolderId) {
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        return getTripFolderFromHashedID(this.hasher.hashString(tripFolderId));
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.FolderProvider
    @NotNull
    public List<TripFolder> getTripFolders() {
        List<String> allFileNames = this.tripFolderJsonFileUtils.getAllFileNames();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = allFileNames.iterator();
        while (it.hasNext()) {
            TripFolder tripFolderFromHashedID = getTripFolderFromHashedID((String) it.next());
            if (tripFolderFromHashedID != null) {
                arrayList.add(tripFolderFromHashedID);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripsRepository
    public void removeFolder(@NotNull String folderId) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        this.folderMap.remove(this.hasher.hashString(folderId));
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripsRepository
    public void removeItin(@NotNull String itinId) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(itinId, "itinId");
        this.itinMap.remove(this.hasher.hashString(itinId));
    }
}
