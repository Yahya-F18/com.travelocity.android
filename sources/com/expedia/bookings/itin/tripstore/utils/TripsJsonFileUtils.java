package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.androidcommon.utils.Log;
import gu3.C30750c;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsJsonFileUtils.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripsJsonFileUtils;", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "tripsDirectory", "Ljava/io/File;", "tripsHasher", "Lcom/expedia/bookings/itin/tripstore/utils/TripsHasher;", "<init>", "(Ljava/io/File;Lcom/expedia/bookings/itin/tripstore/utils/TripsHasher;)V", "writeToFile", "", "filename", "", "content", "readFromFile", "readFromFileDirectory", "", "deleteFile", "", "deleteAllFiles", "getAllFileNames", "readFromHashedFile", "hashedFileName", "deleteHashedFile", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripsJsonFileUtils implements ITripsJsonFileUtils {

    @NotNull
    private static final String LOGGING_TAG = "TRIPS_JSON_FILE_UTILS";

    @NotNull
    private static final String TEMP_FILE = "TEMP_FILE";

    @NotNull
    private final File tripsDirectory;

    @NotNull
    private final TripsHasher tripsHasher;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TripsJsonFileUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripsJsonFileUtils$Companion;", "", "<init>", "()V", "LOGGING_TAG", "", TripsJsonFileUtils.TEMP_FILE, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TripsJsonFileUtils(@NotNull File tripsDirectory, @NotNull TripsHasher tripsHasher) {
        Intrinsics.checkNotNullParameter(tripsDirectory, "tripsDirectory");
        Intrinsics.checkNotNullParameter(tripsHasher, "tripsHasher");
        this.tripsDirectory = tripsDirectory;
        this.tripsHasher = tripsHasher;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils
    public synchronized void deleteAllFiles() {
        File[] fileArrListFiles;
        try {
            if (this.tripsDirectory.exists() && (fileArrListFiles = this.tripsDirectory.listFiles()) != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            Log.m40551d("TRIPS_JSON_FILE_UTILS Exception occurred while deleting file : " + Unit.f159932a);
        }
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils
    public synchronized boolean deleteFile(String filename) {
        try {
            if (this.tripsDirectory.exists() && filename != null && filename.length() > 0) {
                return new File(this.tripsDirectory, this.tripsHasher.hashString(filename)).delete();
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            Log.m40551d("TRIPS_JSON_FILE_UTILS Exception occurred while deleting file : " + Unit.f159932a);
        }
        return false;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils
    public synchronized boolean deleteHashedFile(String hashedFileName) {
        try {
            if (this.tripsDirectory.exists() && hashedFileName != null && hashedFileName.length() > 0) {
                return new File(this.tripsDirectory, hashedFileName).delete();
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            Log.m40551d("TRIPS_JSON_FILE_UTILS Exception occurred while deleting hashed file name : " + Unit.f159932a);
        }
        return false;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils
    @NotNull
    public synchronized List<String> getAllFileNames() {
        ArrayList arrayList = new ArrayList();
        try {
            if (this.tripsDirectory.exists()) {
                File[] fileArrListFiles = this.tripsDirectory.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        arrayList.add(name);
                    }
                }
                return arrayList;
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            Log.m40551d("TRIPS_JSON_FILE_UTILS Exception occurred while reading file name : " + Unit.f159932a);
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils
    public synchronized String readFromFile(String filename) {
        try {
            if (this.tripsDirectory.exists() && filename != null && filename.length() > 0) {
                File file = new File(this.tripsDirectory, this.tripsHasher.hashString(filename));
                return file.exists() ? C30750c.m91797i(file, null, 1, null) : null;
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            Log.m40551d("TRIPS_JSON_FILE_UTILS Exception occurred while reading from file : " + Unit.f159932a);
        }
        return null;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils
    @NotNull
    public synchronized List<String> readFromFileDirectory() {
        ArrayList arrayList = new ArrayList();
        try {
            if (this.tripsDirectory.exists()) {
                File[] fileArrListFiles = this.tripsDirectory.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        Intrinsics.m123812g(file);
                        arrayList.add(C30750c.m91797i(file, null, 1, null));
                    }
                }
                return arrayList;
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            Log.m40551d("TRIPS_JSON_FILE_UTILS Exception occurred while reading from file : " + Unit.f159932a);
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils
    public synchronized String readFromHashedFile(String hashedFileName) {
        try {
            if (this.tripsDirectory.exists() && hashedFileName != null && hashedFileName.length() > 0) {
                File file = new File(this.tripsDirectory, hashedFileName);
                return file.exists() ? C30750c.m91797i(file, null, 1, null) : null;
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            Log.m40551d("TRIPS_JSON_FILE_UTILS Exception occurred while reading from hashed file name : " + Unit.f159932a);
        }
        return null;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils
    public synchronized void writeToFile(String filename, String content) {
        try {
            if (this.tripsDirectory.exists() && filename != null && filename.length() > 0 && content != null && content.length() > 0) {
                String strHashString = this.tripsHasher.hashString(filename);
                File file = new File(this.tripsDirectory, TEMP_FILE);
                File file2 = new File(this.tripsDirectory, strHashString);
                C30750c.m91799k(file, content, null, 2, null);
                file.renameTo(file2);
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            Log.m40551d("TRIPS_JSON_FILE_UTILS Exception occurred while writing into file : " + Unit.f159932a);
        }
    }
}
