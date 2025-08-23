package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.google.gson.C19427e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonToFoldersUtil.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/JsonToFoldersUtil;", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "fileUtils", "Lcom/google/gson/e;", "gson", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;Lcom/google/gson/e;)V", "", "", "foldersJsonList", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "parseTripFolders", "(Ljava/util/List;)Ljava/util/List;", "folderDetailsJson", "parseTripFolderDetails", "(Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "getTripFolders", "()Ljava/util/List;", "tripFolderId", "getTripFolderDetails", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "Lcom/google/gson/e;", "LOGGING_TAG", "Ljava/lang/String;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class JsonToFoldersUtil implements FolderProvider {
    public static final int $stable = 8;

    @NotNull
    private final String LOGGING_TAG;

    @NotNull
    private final ITripsJsonFileUtils fileUtils;

    @NotNull
    private final C19427e gson;

    public JsonToFoldersUtil(@NotNull ITripsJsonFileUtils fileUtils, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(fileUtils, "fileUtils");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.fileUtils = fileUtils;
        this.gson = gson;
        this.LOGGING_TAG = "JsonToFoldersUtil";
    }

    private final TripFolder parseTripFolderDetails(String folderDetailsJson) {
        if (folderDetailsJson == null || StringsKt.m130339n0(folderDetailsJson)) {
            return null;
        }
        try {
            return (TripFolder) this.gson.m53906l(folderDetailsJson, TripFolder.class);
        } catch (Exception e14) {
            Log.m40552d(this.LOGGING_TAG, String.valueOf(e14.getCause()));
            return null;
        }
    }

    private final List<TripFolder> parseTripFolders(List<String> foldersJsonList) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = foldersJsonList.iterator();
        while (it.hasNext()) {
            try {
                TripFolder tripFolder = (TripFolder) this.gson.m53906l((String) it.next(), TripFolder.class);
                Intrinsics.m123812g(tripFolder);
                arrayList.add(tripFolder);
            } catch (Exception e14) {
                Log.m40552d(this.LOGGING_TAG, String.valueOf(e14.getCause()));
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.FolderProvider
    public TripFolder getTripFolderDetails(@NotNull String tripFolderId) {
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        return parseTripFolderDetails(this.fileUtils.readFromFile(tripFolderId));
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.FolderProvider
    @NotNull
    public List<TripFolder> getTripFolders() {
        return parseTripFolders(this.fileUtils.readFromFileDirectory());
    }
}
