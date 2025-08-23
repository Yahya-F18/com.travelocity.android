package p283h9;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import p283h9.AbstractC31567r;
import p615t9.C71915m;

/* compiled from: ImageSource.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lokio/Path;", "file", "Lokio/FileSystem;", "fileSystem", "", "diskCacheKey", "Ljava/io/Closeable;", "closeable", "Lh9/r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokio/Path;Lokio/FileSystem;Ljava/lang/String;Ljava/io/Closeable;)Lh9/r;", "Lokio/BufferedSource;", "source", "Landroid/content/Context;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokio/BufferedSource;Landroid/content/Context;)Lh9/r;", "Lh9/r$a;", Key.METADATA, "b", "(Lokio/BufferedSource;Landroid/content/Context;Lh9/r$a;)Lh9/r;", "coil-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: h9.s */
/* loaded from: classes12.dex */
public final class C31568s {
    @JvmName
    @NotNull
    /* renamed from: a */
    public static final AbstractC31567r m93787a(@NotNull BufferedSource bufferedSource, @NotNull Context context) {
        return new C31570u(bufferedSource, C71915m.m224471m(context), null);
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public static final AbstractC31567r m93788b(@NotNull BufferedSource bufferedSource, @NotNull Context context, AbstractC31567r.a aVar) {
        return new C31570u(bufferedSource, C71915m.m224471m(context), aVar);
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public static final AbstractC31567r m93789c(@NotNull Path path, @NotNull FileSystem fileSystem, String str, Closeable closeable) {
        return new C31562m(path, fileSystem, str, closeable, null);
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC31567r m93790d(Path path, FileSystem fileSystem, String str, Closeable closeable, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            fileSystem = FileSystem.SYSTEM;
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        if ((i14 & 8) != 0) {
            closeable = null;
        }
        return m93789c(path, fileSystem, str, closeable);
    }
}
