package p314i9;

import android.os.StatFs;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.clickstream.serde.Key;
import java.io.Closeable;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okio.FileSystem;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84060e1;

/* compiled from: DiskCache.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0003\b\u0010\u0011J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\u00020\n8&X§\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, m122960d2 = {"Li9/a;", "", "", Element.JSON_PROPERTY_KEY, "Li9/a$c;", "get", "(Ljava/lang/String;)Li9/a$c;", "Li9/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Li9/a$b;", "Lokio/FileSystem;", "getFileSystem", "()Lokio/FileSystem;", "getFileSystem$annotations", "()V", "fileSystem", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i9.a */
/* loaded from: classes12.dex */
public interface InterfaceC33914a {

    /* compiled from: DiskCache.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Li9/a$a;", "", "<init>", "()V", "Ljava/io/File;", "directory", "b", "(Ljava/io/File;)Li9/a$a;", "Lokio/Path;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokio/Path;)Li9/a$a;", "Li9/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li9/a;", "Lokio/Path;", "Lokio/FileSystem;", "Lokio/FileSystem;", "fileSystem", "", "D", "maxSizePercent", "", "d", "J", "minimumMaxSizeBytes", "e", "maximumMaxSizeBytes", PhoneLaunchActivity.TAG, "maxSizeBytes", "Lxv3/k0;", "g", "Lxv3/k0;", "cleanupDispatcher", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i9.a$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public Path directory;

        /* renamed from: f, reason: from kotlin metadata */
        public long maxSizeBytes;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public FileSystem fileSystem = FileSystem.SYSTEM;

        /* renamed from: c, reason: from kotlin metadata */
        public double maxSizePercent = 0.02d;

        /* renamed from: d, reason: from kotlin metadata */
        public long minimumMaxSizeBytes = 10485760;

        /* renamed from: e, reason: from kotlin metadata */
        public long maximumMaxSizeBytes = 262144000;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public AbstractC84087k0 cleanupDispatcher = C84060e1.m264495b();

        @NotNull
        /* renamed from: a */
        public final InterfaceC33914a m100810a() {
            long jM123981s;
            Path path = this.directory;
            if (path == null) {
                throw new IllegalStateException("directory == null");
            }
            if (this.maxSizePercent > MapConstants.DEFAULT_COORDINATE) {
                try {
                    File file = path.toFile();
                    file.mkdir();
                    StatFs statFs = new StatFs(file.getAbsolutePath());
                    jM123981s = C41123b.m123981s((long) (this.maxSizePercent * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.minimumMaxSizeBytes, this.maximumMaxSizeBytes);
                } catch (Exception unused) {
                    jM123981s = this.minimumMaxSizeBytes;
                }
            } else {
                jM123981s = this.maxSizeBytes;
            }
            return new C33917d(jM123981s, path, this.fileSystem, this.cleanupDispatcher);
        }

        @NotNull
        /* renamed from: b */
        public final a m100811b(@NotNull File directory) {
            return m100812c(Path.Companion.get$default(Path.INSTANCE, directory, false, 1, (Object) null));
        }

        @NotNull
        /* renamed from: c */
        public final a m100812c(@NotNull Path directory) {
            this.directory = directory;
            return this;
        }
    }

    /* compiled from: DiskCache.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m122960d2 = {"Li9/a$b;", "", "Li9/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li9/a$c;", "", "abort", "()V", "Lokio/Path;", "getMetadata", "()Lokio/Path;", Key.METADATA, "getData", "data", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i9.a$b */
    public interface b {
        /* renamed from: a */
        c mo100813a();

        void abort();

        @NotNull
        Path getData();

        @NotNull
        Path getMetadata();
    }

    /* compiled from: DiskCache.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m122960d2 = {"Li9/a$c;", "Ljava/io/Closeable;", "Lokio/Closeable;", "Li9/a$b;", "K", "()Li9/a$b;", "Lokio/Path;", "getMetadata", "()Lokio/Path;", Key.METADATA, "getData", "data", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i9.a$c */
    public interface c extends Closeable {
        /* renamed from: K */
        b mo100814K();

        @NotNull
        Path getData();

        @NotNull
        Path getMetadata();
    }

    /* renamed from: a */
    b mo100809a(@NotNull String key);

    c get(@NotNull String key);

    @NotNull
    FileSystem getFileSystem();
}
