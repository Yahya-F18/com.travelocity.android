package p283h9;

import au3.C5427b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import p283h9.AbstractC31567r;
import p615t9.C71915m;

/* compiled from: ImageSource.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\"¨\u0006$"}, m122960d2 = {"Lh9/u;", "Lh9/r;", "Lokio/BufferedSource;", "source", "Ljava/io/File;", "cacheDirectory", "Lh9/r$a;", Key.METADATA, "<init>", "(Lokio/BufferedSource;Ljava/io/File;Lh9/r$a;)V", "", "e", "()V", "d", "()Lokio/BufferedSource;", "Lokio/Path;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lokio/Path;", "b", "close", "Ljava/io/File;", "Lh9/r$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lh9/r$a;", "", PhoneLaunchActivity.TAG, "Z", "isClosed", "g", "Lokio/BufferedSource;", "h", "Lokio/Path;", "file", "Lokio/FileSystem;", "()Lokio/FileSystem;", "fileSystem", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h9.u */
/* loaded from: classes12.dex */
public final class C31570u extends AbstractC31567r {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final File cacheDirectory;

    /* renamed from: e, reason: from kotlin metadata */
    public final AbstractC31567r.a metadata;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isClosed;

    /* renamed from: g, reason: from kotlin metadata */
    public BufferedSource source;

    /* renamed from: h, reason: from kotlin metadata */
    public Path file;

    public C31570u(@NotNull BufferedSource bufferedSource, @NotNull File file, AbstractC31567r.a aVar) {
        super(null);
        this.cacheDirectory = file;
        this.metadata = aVar;
        this.source = bufferedSource;
        if (!file.isDirectory()) {
            throw new IllegalArgumentException("cacheDirectory must be a directory.");
        }
    }

    /* renamed from: e */
    private final void m93794e() {
        if (this.isClosed) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // p283h9.AbstractC31567r
    @NotNull
    /* renamed from: a */
    public synchronized Path mo93761a() {
        Throwable th4;
        Long lValueOf;
        try {
            m93794e();
            Path path = this.file;
            if (path != null) {
                return path;
            }
            Path path2 = Path.Companion.get$default(Path.INSTANCE, File.createTempFile("tmp", null, this.cacheDirectory), false, 1, (Object) null);
            BufferedSink bufferedSinkBuffer = Okio.buffer(m93795f().sink(path2, false));
            try {
                BufferedSource bufferedSource = this.source;
                Intrinsics.m123812g(bufferedSource);
                lValueOf = Long.valueOf(bufferedSinkBuffer.writeAll(bufferedSource));
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                        th4 = null;
                    } catch (Throwable th5) {
                        th4 = th5;
                    }
                } else {
                    th4 = null;
                }
            } catch (Throwable th6) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th7) {
                        C5427b.m25156a(th6, th7);
                    }
                }
                th4 = th6;
                lValueOf = null;
            }
            if (th4 != null) {
                throw th4;
            }
            Intrinsics.m123812g(lValueOf);
            this.source = null;
            this.file = path2;
            return path2;
        } catch (Throwable th8) {
            throw th8;
        }
    }

    @Override // p283h9.AbstractC31567r
    /* renamed from: b */
    public synchronized Path mo93762b() {
        m93794e();
        return this.file;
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
            Path path = this.file;
            if (path != null) {
                m93795f().delete(path);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // p283h9.AbstractC31567r
    @NotNull
    /* renamed from: d */
    public synchronized BufferedSource mo93764d() {
        m93794e();
        BufferedSource bufferedSource = this.source;
        if (bufferedSource != null) {
            return bufferedSource;
        }
        FileSystem fileSystemM93795f = m93795f();
        Path path = this.file;
        Intrinsics.m123812g(path);
        BufferedSource bufferedSourceBuffer = Okio.buffer(fileSystemM93795f.source(path));
        this.source = bufferedSourceBuffer;
        return bufferedSourceBuffer;
    }

    @NotNull
    /* renamed from: f */
    public FileSystem m93795f() {
        return FileSystem.SYSTEM;
    }
}
