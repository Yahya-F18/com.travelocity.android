package p283h9;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import p283h9.AbstractC31567r;
import p615t9.C71915m;

/* compiled from: ImageSource.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lh9/m;", "Lh9/r;", "Lokio/Path;", "file", "Lokio/FileSystem;", "fileSystem", "", "diskCacheKey", "Ljava/io/Closeable;", "closeable", "Lh9/r$a;", Key.METADATA, "<init>", "(Lokio/Path;Lokio/FileSystem;Ljava/lang/String;Ljava/io/Closeable;Lh9/r$a;)V", "Lokio/BufferedSource;", "d", "()Lokio/BufferedSource;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lokio/Path;", "b", "", "close", "()V", "e", "Lokio/Path;", "getFile$coil_base_release", "Lokio/FileSystem;", "g", "()Lokio/FileSystem;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "()Ljava/lang/String;", "Ljava/io/Closeable;", "h", "Lh9/r$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lh9/r$a;", "", "i", "Z", "isClosed", "j", "Lokio/BufferedSource;", "source", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h9.m */
/* loaded from: classes12.dex */
public final class C31562m extends AbstractC31567r {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Path file;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final FileSystem fileSystem;

    /* renamed from: f, reason: from kotlin metadata */
    public final String diskCacheKey;

    /* renamed from: g, reason: from kotlin metadata */
    public final Closeable closeable;

    /* renamed from: h, reason: from kotlin metadata */
    public final AbstractC31567r.a metadata;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isClosed;

    /* renamed from: j, reason: from kotlin metadata */
    public BufferedSource source;

    public C31562m(@NotNull Path path, @NotNull FileSystem fileSystem, String str, Closeable closeable, AbstractC31567r.a aVar) {
        super(null);
        this.file = path;
        this.fileSystem = fileSystem;
        this.diskCacheKey = str;
        this.closeable = closeable;
        this.metadata = aVar;
    }

    @Override // p283h9.AbstractC31567r
    @NotNull
    /* renamed from: a */
    public synchronized Path mo93761a() {
        m93765e();
        return this.file;
    }

    @Override // p283h9.AbstractC31567r
    @NotNull
    /* renamed from: b */
    public Path mo93762b() {
        return mo93761a();
    }

    @Override // p283h9.AbstractC31567r
    /* renamed from: c, reason: from getter */
    public AbstractC31567r.a getMetadata() {
        return this.metadata;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            this.isClosed = true;
            BufferedSource bufferedSource = this.source;
            if (bufferedSource != null) {
                C71915m.m224462d(bufferedSource);
            }
            Closeable closeable = this.closeable;
            if (closeable != null) {
                C71915m.m224462d(closeable);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // p283h9.AbstractC31567r
    @NotNull
    /* renamed from: d */
    public synchronized BufferedSource mo93764d() {
        m93765e();
        BufferedSource bufferedSource = this.source;
        if (bufferedSource != null) {
            return bufferedSource;
        }
        BufferedSource bufferedSourceBuffer = Okio.buffer(getFileSystem().source(this.file));
        this.source = bufferedSourceBuffer;
        return bufferedSourceBuffer;
    }

    /* renamed from: e */
    public final void m93765e() {
        if (this.isClosed) {
            throw new IllegalStateException("closed");
        }
    }

    /* renamed from: f, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public FileSystem getFileSystem() {
        return this.fileSystem;
    }
}
