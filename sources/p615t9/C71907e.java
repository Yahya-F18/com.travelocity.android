package p615t9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import okio.FileSystem;
import okio.Path;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileSystems.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, m122960d2 = {"Lokio/FileSystem;", "Lokio/Path;", "file", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokio/FileSystem;Lokio/Path;)V", "directory", "b", "coil-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: t9.e */
/* loaded from: classes12.dex */
public final class C71907e {
    /* renamed from: a */
    public static final void m224439a(@NotNull FileSystem fileSystem, @NotNull Path path) throws IOException {
        if (fileSystem.exists(path)) {
            return;
        }
        C71915m.m224462d(fileSystem.sink(path));
    }

    /* renamed from: b */
    public static final void m224440b(@NotNull FileSystem fileSystem, @NotNull Path path) throws IOException {
        try {
            IOException iOException = null;
            for (Path path2 : fileSystem.list(path)) {
                try {
                    if (fileSystem.metadata(path2).getIsDirectory()) {
                        m224440b(fileSystem, path2);
                    }
                    fileSystem.delete(path2);
                } catch (IOException e14) {
                    if (iOException == null) {
                        iOException = e14;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }
}
