package com.expedia.bookings.itin.tripstore.utils;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ITripsJsonFileUtils.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\n\u001a\u00020\u0003H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH&J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "", "writeToFile", "", "filename", "", "content", "readFromFile", "deleteFile", "", "deleteAllFiles", "readFromFileDirectory", "", "getAllFileNames", "readFromHashedFile", "hashedFileName", "deleteHashedFile", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ITripsJsonFileUtils {
    void deleteAllFiles();

    boolean deleteFile(String filename);

    boolean deleteHashedFile(String hashedFileName);

    @NotNull
    List<String> getAllFileNames();

    String readFromFile(String filename);

    @NotNull
    List<String> readFromFileDirectory();

    String readFromHashedFile(String hashedFileName);

    void writeToFile(String filename, String content);
}
