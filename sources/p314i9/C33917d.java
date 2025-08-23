package p314i9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.ByteString;
import okio.FileSystem;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import p314i9.C33915b;
import p314i9.InterfaceC33914a;
import xv3.AbstractC84087k0;

/* compiled from: RealDiskCache.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0003\u0012\u0019\u0017B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 ¨\u0006#"}, m122960d2 = {"Li9/d;", "Li9/a;", "", "maxSize", "Lokio/Path;", "directory", "Lokio/FileSystem;", "fileSystem", "Lxv3/k0;", "cleanupDispatcher", "<init>", "(JLokio/Path;Lokio/FileSystem;Lxv3/k0;)V", "", Element.JSON_PROPERTY_KEY, "Li9/a$c;", "get", "(Ljava/lang/String;)Li9/a$c;", "Li9/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Li9/a$b;", "d", "(Ljava/lang/String;)Ljava/lang/String;", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "b", "Lokio/Path;", "()Lokio/Path;", "Lokio/FileSystem;", "getFileSystem", "()Lokio/FileSystem;", "Li9/b;", "Li9/b;", "cache", "e", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i9.d */
/* loaded from: classes12.dex */
public final class C33917d implements InterfaceC33914a {

    /* renamed from: a, reason: from kotlin metadata */
    public final long maxSize;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Path directory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final FileSystem fileSystem;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C33915b cache;

    /* compiled from: RealDiskCache.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, m122960d2 = {"Li9/d$b;", "Li9/a$b;", "Li9/b$b;", "Li9/b;", "editor", "<init>", "(Li9/b$b;)V", "Li9/d$c;", "b", "()Li9/d$c;", "", "abort", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Li9/b$b;", "Lokio/Path;", "getMetadata", "()Lokio/Path;", Key.METADATA, "getData", "data", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i9.d$b */
    public static final class b implements InterfaceC33914a.b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C33915b.b editor;

        public b(@NotNull C33915b.b bVar) {
            this.editor = bVar;
        }

        @Override // p314i9.InterfaceC33914a.b
        public void abort() {
            this.editor.m100846a();
        }

        @Override // p314i9.InterfaceC33914a.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c mo100813a() {
            C33915b.d dVarM100848c = this.editor.m100848c();
            if (dVarM100848c != null) {
                return new c(dVarM100848c);
            }
            return null;
        }

        @Override // p314i9.InterfaceC33914a.b
        @NotNull
        public Path getData() {
            return this.editor.m100851f(1);
        }

        @Override // p314i9.InterfaceC33914a.b
        @NotNull
        public Path getMetadata() {
            return this.editor.m100851f(0);
        }
    }

    /* compiled from: RealDiskCache.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, m122960d2 = {"Li9/d$c;", "Li9/a$c;", "Li9/b$d;", "Li9/b;", "snapshot", "<init>", "(Li9/b$d;)V", "", "close", "()V", "Li9/d$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li9/d$b;", "d", "Li9/b$d;", "Lokio/Path;", "getMetadata", "()Lokio/Path;", Key.METADATA, "getData", "data", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i9.d$c */
    public static final class c implements InterfaceC33914a.c {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C33915b.d snapshot;

        public c(@NotNull C33915b.d dVar) {
            this.snapshot = dVar;
        }

        @Override // p314i9.InterfaceC33914a.c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b mo100814K() {
            C33915b.b bVarM100869a = this.snapshot.m100869a();
            if (bVarM100869a != null) {
                return new b(bVarM100869a);
            }
            return null;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.snapshot.close();
        }

        @Override // p314i9.InterfaceC33914a.c
        @NotNull
        public Path getData() {
            return this.snapshot.m100870b(1);
        }

        @Override // p314i9.InterfaceC33914a.c
        @NotNull
        public Path getMetadata() {
            return this.snapshot.m100870b(0);
        }
    }

    public C33917d(long j14, @NotNull Path path, @NotNull FileSystem fileSystem, @NotNull AbstractC84087k0 abstractC84087k0) {
        this.maxSize = j14;
        this.directory = path;
        this.fileSystem = fileSystem;
        this.cache = new C33915b(getFileSystem(), getDirectory(), abstractC84087k0, getMaxSize(), 1, 2);
    }

    @Override // p314i9.InterfaceC33914a
    /* renamed from: a */
    public InterfaceC33914a.b mo100809a(@NotNull String key) {
        C33915b.b bVarM100830I = this.cache.m100830I(m100873d(key));
        if (bVarM100830I != null) {
            return new b(bVarM100830I);
        }
        return null;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public Path getDirectory() {
        return this.directory;
    }

    /* renamed from: c, reason: from getter */
    public long getMaxSize() {
        return this.maxSize;
    }

    /* renamed from: d */
    public final String m100873d(String str) {
        return ByteString.INSTANCE.encodeUtf8(str).sha256().hex();
    }

    @Override // p314i9.InterfaceC33914a
    public InterfaceC33914a.c get(@NotNull String key) {
        C33915b.d dVarM100831J = this.cache.m100831J(m100873d(key));
        if (dVarM100831J != null) {
            return new c(dVarM100831J);
        }
        return null;
    }

    @Override // p314i9.InterfaceC33914a
    @NotNull
    public FileSystem getFileSystem() {
        return this.fileSystem;
    }
}
