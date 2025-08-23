package p314i9;

import au3.C5427b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okio.BufferedSink;
import okio.FileSystem;
import okio.ForwardingFileSystem;
import okio.Okio;
import okio.Path;
import okio.Sink;
import org.jetbrains.annotations.NotNull;
import p615t9.C71907e;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84103o0;

/* compiled from: DiskLruCache.kt */
@Metadata(m122959d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\b\b*\u0001]\b\u0000\u0018\u0000 `2\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0004abc8B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0013J#\u0010!\u001a\u00020\u00112\n\u0010\u001e\u001a\u00060\u001dR\u00020\u00002\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u00020\u001f2\n\u0010&\u001a\u00060%R\u00020\u0000H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010\u0013J\u000f\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010\u0013J\u000f\u0010+\u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010$J\u000f\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010\u0013J\u000f\u0010-\u001a\u00020\u0011H\u0002¢\u0006\u0004\b-\u0010\u0013J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0017H\u0002¢\u0006\u0004\b/\u0010\u001aJ\r\u00100\u001a\u00020\u0011¢\u0006\u0004\b0\u0010\u0013J\u001e\u00102\u001a\b\u0018\u000101R\u00020\u00002\u0006\u0010.\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b2\u00103J\u001b\u00104\u001a\b\u0018\u00010\u001dR\u00020\u00002\u0006\u0010.\u001a\u00020\u0017¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0011H\u0016¢\u0006\u0004\b6\u0010\u0013J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00102R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00104R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00104R\u0014\u0010>\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00109R\u0014\u0010@\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00109R\u0014\u0010B\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00109R8\u0010G\u001a&\u0012\u0004\u0012\u00020\u0017\u0012\b\u0012\u00060%R\u00020\u00000Cj\u0012\u0012\u0004\u0012\u00020\u0017\u0012\b\u0012\u00060%R\u00020\u0000`D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00102R\u0016\u0010O\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u00104R\u0018\u0010R\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010\u0015R\u0016\u0010V\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010\u0015R\u0016\u0010X\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010\u0015R\u0016\u0010Z\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010\u0015R\u0016\u0010\\\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\u0015R\u0014\u0010\u0005\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006d"}, m122960d2 = {"Li9/b;", "Ljava/io/Closeable;", "Lokio/Closeable;", "Ljava/io/Flushable;", "Lokio/FileSystem;", "fileSystem", "Lokio/Path;", "directory", "Lxv3/k0;", "cleanupDispatcher", "", "maxSize", "", Constants.APP_VERSION_COOKIE, "valueCount", "<init>", "(Lokio/FileSystem;Lokio/Path;Lxv3/k0;JII)V", "", "i0", "()V", "Lokio/BufferedSink;", "Z", "()Lokio/BufferedSink;", "", "line", "k0", "(Ljava/lang/String;)V", "c0", "q0", "Li9/b$b;", "editor", "", "success", "z", "(Li9/b$b;Z)V", "Q", "()Z", "Li9/b$c;", "entry", "l0", "(Li9/b$c;)Z", "y", "n0", "m0", "A", "Y", Element.JSON_PROPERTY_KEY, "o0", "O", "Li9/b$d;", "J", "(Ljava/lang/String;)Li9/b$d;", "I", "(Ljava/lang/String;)Li9/b$b;", "close", "flush", "d", "Lokio/Path;", "e", PhoneLaunchActivity.TAG, "g", "h", "journalFile", "i", "journalFileTmp", "j", "journalFileBackup", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "k", "Ljava/util/LinkedHashMap;", "lruEntries", "Lxv3/o0;", "l", "Lxv3/o0;", "cleanupScope", "m", "size", "n", "operationsSinceRewrite", "o", "Lokio/BufferedSink;", "journalWriter", "p", "hasJournalErrors", "q", "initialized", "r", "closed", "s", "mostRecentTrimFailed", "t", "mostRecentRebuildFailed", "i9/b$e", "u", "Li9/b$e;", Defaults.ABLY_VERSION_PARAM, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i9.b */
/* loaded from: classes12.dex */
public final class C33915b implements Closeable, Flushable {

    /* renamed from: w */
    @NotNull
    public static final Regex f128481w = new Regex("[a-z0-9_-]{1,120}");

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Path directory;

    /* renamed from: e, reason: from kotlin metadata */
    public final long maxSize;

    /* renamed from: f, reason: from kotlin metadata */
    public final int appVersion;

    /* renamed from: g, reason: from kotlin metadata */
    public final int valueCount;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Path journalFile;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Path journalFileTmp;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Path journalFileBackup;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, c> lruEntries;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 cleanupScope;

    /* renamed from: m, reason: from kotlin metadata */
    public long size;

    /* renamed from: n, reason: from kotlin metadata */
    public int operationsSinceRewrite;

    /* renamed from: o, reason: from kotlin metadata */
    public BufferedSink journalWriter;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean hasJournalErrors;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean initialized;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean closed;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean mostRecentTrimFailed;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean mostRecentRebuildFailed;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final e fileSystem;

    /* compiled from: DiskLruCache.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Li9/b$b;", "", "Li9/b$c;", "Li9/b;", "entry", "<init>", "(Li9/b;Li9/b$c;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lokio/Path;", PhoneLaunchActivity.TAG, "(I)Lokio/Path;", "", "e", "()V", "b", "Li9/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Li9/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "success", "d", "(Z)V", "Li9/b$c;", "g", "()Li9/b$c;", "Z", "closed", "", "[Z", "h", "()[Z", "written", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i9.b$b */
    public final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final c entry;

        /* renamed from: b, reason: from kotlin metadata */
        public boolean closed;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final boolean[] written;

        public b(@NotNull c cVar) {
            this.entry = cVar;
            this.written = new boolean[C33915b.this.valueCount];
        }

        /* renamed from: a */
        public final void m100846a() {
            m100849d(false);
        }

        /* renamed from: b */
        public final void m100847b() {
            m100849d(true);
        }

        /* renamed from: c */
        public final d m100848c() {
            d dVarM100831J;
            C33915b c33915b = C33915b.this;
            synchronized (c33915b) {
                m100847b();
                dVarM100831J = c33915b.m100831J(this.entry.getKey());
            }
            return dVarM100831J;
        }

        /* renamed from: d */
        public final void m100849d(boolean success) {
            C33915b c33915b = C33915b.this;
            synchronized (c33915b) {
                try {
                    if (this.closed) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.m123810e(this.entry.getCurrentEditor(), this)) {
                        c33915b.m100845z(this, success);
                    }
                    this.closed = true;
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* renamed from: e */
        public final void m100850e() {
            if (Intrinsics.m123810e(this.entry.getCurrentEditor(), this)) {
                this.entry.m100866m(true);
            }
        }

        @NotNull
        /* renamed from: f */
        public final Path m100851f(int index) {
            Path path;
            C33915b c33915b = C33915b.this;
            synchronized (c33915b) {
                if (this.closed) {
                    throw new IllegalStateException("editor is closed");
                }
                this.written[index] = true;
                Path path2 = this.entry.m100856c().get(index);
                C71907e.m224439a(c33915b.fileSystem, path2);
                path = path2;
            }
            return path;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final c getEntry() {
            return this.entry;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final boolean[] getWritten() {
            return this.written;
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u000fR\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0013\u0010\"R'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b \u0010\"R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R(\u00105\u001a\b\u0018\u000100R\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u00101\u001a\u0004\b\u0018\u00102\"\u0004\b3\u00104R\"\u0010;\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00107\u001a\u0004\b,\u00108\"\u0004\b9\u0010:¨\u0006<"}, m122960d2 = {"Li9/b$c;", "", "", Element.JSON_PROPERTY_KEY, "<init>", "(Li9/b;Ljava/lang/String;)V", "", "strings", "", "j", "(Ljava/util/List;)V", "Lokio/BufferedSink;", "writer", "o", "(Lokio/BufferedSink;)V", "Li9/b$d;", "Li9/b;", "n", "()Li9/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "b", "[J", "e", "()[J", "lengths", "Ljava/util/ArrayList;", "Lokio/Path;", "Lkotlin/collections/ArrayList;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "cleanFiles", "dirtyFiles", "", "Z", "g", "()Z", "l", "(Z)V", "readable", PhoneLaunchActivity.TAG, "h", "m", "zombie", "Li9/b$b;", "Li9/b$b;", "()Li9/b$b;", "i", "(Li9/b$b;)V", "currentEditor", "", "I", "()I", "k", "(I)V", "lockingSnapshotCount", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i9.b$c */
    public final class c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final long[] lengths;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<Path> cleanFiles;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<Path> dirtyFiles;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean readable;

        /* renamed from: f, reason: from kotlin metadata */
        public boolean zombie;

        /* renamed from: g, reason: from kotlin metadata */
        public b currentEditor;

        /* renamed from: h, reason: from kotlin metadata */
        public int lockingSnapshotCount;

        public c(@NotNull String str) {
            this.key = str;
            this.lengths = new long[C33915b.this.valueCount];
            this.cleanFiles = new ArrayList<>(C33915b.this.valueCount);
            this.dirtyFiles = new ArrayList<>(C33915b.this.valueCount);
            StringBuilder sb4 = new StringBuilder(str);
            sb4.append('.');
            int length = sb4.length();
            int i14 = C33915b.this.valueCount;
            for (int i15 = 0; i15 < i14; i15++) {
                sb4.append(i15);
                this.cleanFiles.add(C33915b.this.directory.resolve(sb4.toString()));
                sb4.append(".tmp");
                this.dirtyFiles.add(C33915b.this.directory.resolve(sb4.toString()));
                sb4.setLength(length);
            }
        }

        @NotNull
        /* renamed from: a */
        public final ArrayList<Path> m100854a() {
            return this.cleanFiles;
        }

        /* renamed from: b, reason: from getter */
        public final b getCurrentEditor() {
            return this.currentEditor;
        }

        @NotNull
        /* renamed from: c */
        public final ArrayList<Path> m100856c() {
            return this.dirtyFiles;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final long[] getLengths() {
            return this.lengths;
        }

        /* renamed from: f, reason: from getter */
        public final int getLockingSnapshotCount() {
            return this.lockingSnapshotCount;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getReadable() {
            return this.readable;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getZombie() {
            return this.zombie;
        }

        /* renamed from: i */
        public final void m100862i(b bVar) {
            this.currentEditor = bVar;
        }

        /* renamed from: j */
        public final void m100863j(@NotNull List<String> strings) throws IOException {
            if (strings.size() != C33915b.this.valueCount) {
                throw new IOException("unexpected journal line: " + strings);
            }
            try {
                int size = strings.size();
                for (int i14 = 0; i14 < size; i14++) {
                    this.lengths[i14] = Long.parseLong(strings.get(i14));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + strings);
            }
        }

        /* renamed from: k */
        public final void m100864k(int i14) {
            this.lockingSnapshotCount = i14;
        }

        /* renamed from: l */
        public final void m100865l(boolean z14) {
            this.readable = z14;
        }

        /* renamed from: m */
        public final void m100866m(boolean z14) {
            this.zombie = z14;
        }

        /* renamed from: n */
        public final d m100867n() {
            if (!this.readable || this.currentEditor != null || this.zombie) {
                return null;
            }
            ArrayList<Path> arrayList = this.cleanFiles;
            C33915b c33915b = C33915b.this;
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (!c33915b.fileSystem.exists(arrayList.get(i14))) {
                    try {
                        c33915b.m100839l0(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.lockingSnapshotCount++;
            return C33915b.this.new d(this);
        }

        /* renamed from: o */
        public final void m100868o(@NotNull BufferedSink writer) throws IOException {
            for (long j14 : this.lengths) {
                writer.writeByte(32).writeDecimalLong(j14);
            }
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0005\u001a\u00060\u0003R\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Li9/b$d;", "Ljava/io/Closeable;", "Lokio/Closeable;", "Li9/b$c;", "Li9/b;", "entry", "<init>", "(Li9/b;Li9/b$c;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lokio/Path;", "b", "(I)Lokio/Path;", "", "close", "()V", "Li9/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li9/b$b;", "d", "Li9/b$c;", "getEntry", "()Li9/b$c;", "", "e", "Z", "closed", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i9.b$d */
    public final class d implements Closeable {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final c entry;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean closed;

        public d(@NotNull c cVar) {
            this.entry = cVar;
        }

        /* renamed from: a */
        public final b m100869a() {
            b bVarM100830I;
            C33915b c33915b = C33915b.this;
            synchronized (c33915b) {
                close();
                bVarM100830I = c33915b.m100830I(this.entry.getKey());
            }
            return bVarM100830I;
        }

        @NotNull
        /* renamed from: b */
        public final Path m100870b(int index) {
            if (this.closed) {
                throw new IllegalStateException("snapshot is closed");
            }
            return this.entry.m100854a().get(index);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            C33915b c33915b = C33915b.this;
            synchronized (c33915b) {
                try {
                    this.entry.m100864k(r1.getLockingSnapshotCount() - 1);
                    if (this.entry.getLockingSnapshotCount() == 0 && this.entry.getZombie()) {
                        c33915b.m100839l0(this.entry);
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"i9/b$e", "Lokio/ForwardingFileSystem;", "Lokio/Path;", "file", "", "mustCreate", "Lokio/Sink;", "sink", "(Lokio/Path;Z)Lokio/Sink;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i9.b$e */
    public static final class e extends ForwardingFileSystem {
        public e(FileSystem fileSystem) {
            super(fileSystem);
        }

        @Override // okio.ForwardingFileSystem, okio.FileSystem
        @NotNull
        public Sink sink(@NotNull Path file, boolean mustCreate) throws IOException {
            Path pathParent = file.parent();
            if (pathParent != null) {
                createDirectories(pathParent);
            }
            return super.sink(file, mustCreate);
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.disk.DiskLruCache$launchCleanup$1", m123675f = "DiskLruCache.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: i9.b$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128516d;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C33915b.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f128516d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C33915b c33915b = C33915b.this;
            synchronized (c33915b) {
                if (!c33915b.initialized || c33915b.closed) {
                    return Unit.f159932a;
                }
                try {
                    c33915b.m100841n0();
                } catch (IOException unused) {
                    c33915b.mostRecentTrimFailed = true;
                }
                try {
                    if (c33915b.m100833Q()) {
                        c33915b.m100843q0();
                    }
                } catch (IOException unused2) {
                    c33915b.mostRecentRebuildFailed = true;
                    c33915b.journalWriter = Okio.buffer(Okio.blackhole());
                }
                return Unit.f159932a;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "it", "Ljava/io/IOException;", "Lokio/IOException;", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i9.b$g */
    public static final class g extends Lambda implements Function1<IOException, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IOException iOException) {
            invoke2(iOException);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull IOException iOException) {
            C33915b.this.hasJournalErrors = true;
        }
    }

    public C33915b(@NotNull FileSystem fileSystem, @NotNull Path path, @NotNull AbstractC84087k0 abstractC84087k0, long j14, int i14, int i15) {
        this.directory = path;
        this.maxSize = j14;
        this.appVersion = i14;
        this.valueCount = i15;
        if (j14 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i15 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.journalFile = path.resolve("journal");
        this.journalFileTmp = path.resolve("journal.tmp");
        this.journalFileBackup = path.resolve("journal.bkp");
        this.lruEntries = new LinkedHashMap<>(0, 0.75f, true);
        this.cleanupScope = C84107p0.m264714a(C84137w2.m264752b(null, 1, null).plus(abstractC84087k0.m264628y0(1)));
        this.fileSystem = new e(fileSystem);
    }

    /* renamed from: A */
    public final void m100829A() throws IOException {
        close();
        C71907e.m224440b(this.fileSystem, this.directory);
    }

    /* renamed from: I */
    public final synchronized b m100830I(@NotNull String key) {
        m100844y();
        m100842o0(key);
        m100832O();
        c cVar = this.lruEntries.get(key);
        if ((cVar != null ? cVar.getCurrentEditor() : null) != null) {
            return null;
        }
        if (cVar != null && cVar.getLockingSnapshotCount() != 0) {
            return null;
        }
        if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
            BufferedSink bufferedSink = this.journalWriter;
            Intrinsics.m123812g(bufferedSink);
            bufferedSink.writeUtf8("DIRTY");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(key);
            bufferedSink.writeByte(10);
            bufferedSink.flush();
            if (this.hasJournalErrors) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(key);
                this.lruEntries.put(key, cVar);
            }
            b bVar = new b(cVar);
            cVar.m100862i(bVar);
            return bVar;
        }
        m100834Y();
        return null;
    }

    /* renamed from: J */
    public final synchronized d m100831J(@NotNull String key) {
        d dVarM100867n;
        m100844y();
        m100842o0(key);
        m100832O();
        c cVar = this.lruEntries.get(key);
        if (cVar != null && (dVarM100867n = cVar.m100867n()) != null) {
            this.operationsSinceRewrite++;
            BufferedSink bufferedSink = this.journalWriter;
            Intrinsics.m123812g(bufferedSink);
            bufferedSink.writeUtf8("READ");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(key);
            bufferedSink.writeByte(10);
            if (m100833Q()) {
                m100834Y();
            }
            return dVarM100867n;
        }
        return null;
    }

    /* renamed from: O */
    public final synchronized void m100832O() {
        try {
            if (this.initialized) {
                return;
            }
            this.fileSystem.delete(this.journalFileTmp);
            if (this.fileSystem.exists(this.journalFileBackup)) {
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.delete(this.journalFileBackup);
                } else {
                    this.fileSystem.atomicMove(this.journalFileBackup, this.journalFile);
                }
            }
            if (this.fileSystem.exists(this.journalFile)) {
                try {
                    m100837i0();
                    m100836c0();
                    this.initialized = true;
                    return;
                } catch (IOException unused) {
                    try {
                        m100829A();
                        this.closed = false;
                    } catch (Throwable th4) {
                        this.closed = false;
                        throw th4;
                    }
                }
            }
            m100843q0();
            this.initialized = true;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* renamed from: Q */
    public final boolean m100833Q() {
        return this.operationsSinceRewrite >= 2000;
    }

    /* renamed from: Y */
    public final void m100834Y() {
        C84086k.m264625d(this.cleanupScope, null, null, new f(null), 3, null);
    }

    /* renamed from: Z */
    public final BufferedSink m100835Z() {
        return Okio.buffer(new C33916c(this.fileSystem.appendingSink(this.journalFile), new g()));
    }

    /* renamed from: c0 */
    public final void m100836c0() throws IOException {
        Iterator<c> it = this.lruEntries.values().iterator();
        long j14 = 0;
        while (it.hasNext()) {
            c next = it.next();
            int i14 = 0;
            if (next.getCurrentEditor() == null) {
                int i15 = this.valueCount;
                while (i14 < i15) {
                    j14 += next.getLengths()[i14];
                    i14++;
                }
            } else {
                next.m100862i(null);
                int i16 = this.valueCount;
                while (i14 < i16) {
                    this.fileSystem.delete(next.m100854a().get(i14));
                    this.fileSystem.delete(next.m100856c().get(i14));
                    i14++;
                }
                it.remove();
            }
        }
        this.size = j14;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.initialized && !this.closed) {
                for (c cVar : (c[]) this.lruEntries.values().toArray(new c[0])) {
                    b currentEditor = cVar.getCurrentEditor();
                    if (currentEditor != null) {
                        currentEditor.m100850e();
                    }
                }
                m100841n0();
                C84107p0.m264717d(this.cleanupScope, null, 1, null);
                BufferedSink bufferedSink = this.journalWriter;
                Intrinsics.m123812g(bufferedSink);
                bufferedSink.close();
                this.journalWriter = null;
                this.closed = true;
                return;
            }
            this.closed = true;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.initialized) {
            m100844y();
            m100841n0();
            BufferedSink bufferedSink = this.journalWriter;
            Intrinsics.m123812g(bufferedSink);
            bufferedSink.flush();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m100837i0() throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.String r0 = ", "
            i9.b$e r1 = r11.fileSystem
            okio.Path r2 = r11.journalFile
            okio.Source r1 = r1.source(r2)
            okio.BufferedSource r1 = okio.Okio.buffer(r1)
            r2 = 0
            java.lang.String r3 = r1.readUtf8LineStrict()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r4 = r1.readUtf8LineStrict()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r5 = r1.readUtf8LineStrict()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r6 = r1.readUtf8LineStrict()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r7 = r1.readUtf8LineStrict()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r8 = "libcore.io.DiskLruCache"
            boolean r8 = kotlin.jvm.internal.Intrinsics.m123810e(r8, r3)     // Catch: java.lang.Throwable -> L5c
            if (r8 == 0) goto L81
            java.lang.String r8 = "1"
            boolean r8 = kotlin.jvm.internal.Intrinsics.m123810e(r8, r4)     // Catch: java.lang.Throwable -> L5c
            if (r8 == 0) goto L81
            int r8 = r11.appVersion     // Catch: java.lang.Throwable -> L5c
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L5c
            boolean r8 = kotlin.jvm.internal.Intrinsics.m123810e(r8, r5)     // Catch: java.lang.Throwable -> L5c
            if (r8 == 0) goto L81
            int r8 = r11.valueCount     // Catch: java.lang.Throwable -> L5c
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L5c
            boolean r8 = kotlin.jvm.internal.Intrinsics.m123810e(r8, r6)     // Catch: java.lang.Throwable -> L5c
            if (r8 == 0) goto L81
            int r8 = r7.length()     // Catch: java.lang.Throwable -> L5c
            if (r8 > 0) goto L81
            r0 = 0
        L52:
            java.lang.String r3 = r1.readUtf8LineStrict()     // Catch: java.lang.Throwable -> L5c java.io.EOFException -> L5e
            r11.m100838k0(r3)     // Catch: java.lang.Throwable -> L5c java.io.EOFException -> L5e
            int r0 = r0 + 1
            goto L52
        L5c:
            r11 = move-exception
            goto Lb5
        L5e:
            java.util.LinkedHashMap<java.lang.String, i9.b$c> r3 = r11.lruEntries     // Catch: java.lang.Throwable -> L5c
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L5c
            int r0 = r0 - r3
            r11.operationsSinceRewrite = r0     // Catch: java.lang.Throwable -> L5c
            boolean r0 = r1.exhausted()     // Catch: java.lang.Throwable -> L5c
            if (r0 != 0) goto L71
            r11.m100843q0()     // Catch: java.lang.Throwable -> L5c
            goto L77
        L71:
            okio.BufferedSink r0 = r11.m100835Z()     // Catch: java.lang.Throwable -> L5c
            r11.journalWriter = r0     // Catch: java.lang.Throwable -> L5c
        L77:
            kotlin.Unit r11 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L5c
            if (r1 == 0) goto Lc2
            r1.close()     // Catch: java.lang.Throwable -> L7f
            goto Lc2
        L7f:
            r2 = move-exception
            goto Lc2
        L81:
            java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L5c
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5c
            r8.<init>()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r9 = "unexpected journal header: ["
            r8.append(r9)     // Catch: java.lang.Throwable -> L5c
            r8.append(r3)     // Catch: java.lang.Throwable -> L5c
            r8.append(r0)     // Catch: java.lang.Throwable -> L5c
            r8.append(r4)     // Catch: java.lang.Throwable -> L5c
            r8.append(r0)     // Catch: java.lang.Throwable -> L5c
            r8.append(r5)     // Catch: java.lang.Throwable -> L5c
            r8.append(r0)     // Catch: java.lang.Throwable -> L5c
            r8.append(r6)     // Catch: java.lang.Throwable -> L5c
            r8.append(r0)     // Catch: java.lang.Throwable -> L5c
            r8.append(r7)     // Catch: java.lang.Throwable -> L5c
            r0 = 93
            r8.append(r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Throwable -> L5c
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L5c
            throw r11     // Catch: java.lang.Throwable -> L5c
        Lb5:
            if (r1 == 0) goto Lbf
            r1.close()     // Catch: java.lang.Throwable -> Lbb
            goto Lbf
        Lbb:
            r0 = move-exception
            au3.C5427b.m25156a(r11, r0)
        Lbf:
            r10 = r2
            r2 = r11
            r11 = r10
        Lc2:
            if (r2 != 0) goto Lc8
            kotlin.jvm.internal.Intrinsics.m123812g(r11)
            return
        Lc8:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p314i9.C33915b.m100837i0():void");
    }

    /* renamed from: k0 */
    public final void m100838k0(String line) throws IOException {
        String strSubstring;
        int iK0 = StringsKt.m130333k0(line, ' ', 0, false, 6, null);
        if (iK0 == -1) {
            throw new IOException("unexpected journal line: " + line);
        }
        int i14 = iK0 + 1;
        int iK02 = StringsKt.m130333k0(line, ' ', i14, false, 4, null);
        if (iK02 == -1) {
            strSubstring = line.substring(i14);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (iK0 == 6 && C41405k.m130413P(line, "REMOVE", false, 2, null)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = line.substring(i14, iK02);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        LinkedHashMap<String, c> linkedHashMap = this.lruEntries;
        c cVar = linkedHashMap.get(strSubstring);
        if (cVar == null) {
            cVar = new c(strSubstring);
            linkedHashMap.put(strSubstring, cVar);
        }
        c cVar2 = cVar;
        if (iK02 != -1 && iK0 == 5 && C41405k.m130413P(line, "CLEAN", false, 2, null)) {
            String strSubstring2 = line.substring(iK02 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            List<String> listS0 = StringsKt.m130298S0(strSubstring2, new char[]{' '}, false, 0, 6, null);
            cVar2.m100865l(true);
            cVar2.m100862i(null);
            cVar2.m100863j(listS0);
            return;
        }
        if (iK02 == -1 && iK0 == 5 && C41405k.m130413P(line, "DIRTY", false, 2, null)) {
            cVar2.m100862i(new b(cVar2));
            return;
        }
        if (iK02 == -1 && iK0 == 4 && C41405k.m130413P(line, "READ", false, 2, null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + line);
    }

    /* renamed from: l0 */
    public final boolean m100839l0(c entry) throws IOException {
        BufferedSink bufferedSink;
        if (entry.getLockingSnapshotCount() > 0 && (bufferedSink = this.journalWriter) != null) {
            bufferedSink.writeUtf8("DIRTY");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(entry.getKey());
            bufferedSink.writeByte(10);
            bufferedSink.flush();
        }
        if (entry.getLockingSnapshotCount() > 0 || entry.getCurrentEditor() != null) {
            entry.m100866m(true);
            return true;
        }
        int i14 = this.valueCount;
        for (int i15 = 0; i15 < i14; i15++) {
            this.fileSystem.delete(entry.m100854a().get(i15));
            this.size -= entry.getLengths()[i15];
            entry.getLengths()[i15] = 0;
        }
        this.operationsSinceRewrite++;
        BufferedSink bufferedSink2 = this.journalWriter;
        if (bufferedSink2 != null) {
            bufferedSink2.writeUtf8("REMOVE");
            bufferedSink2.writeByte(32);
            bufferedSink2.writeUtf8(entry.getKey());
            bufferedSink2.writeByte(10);
        }
        this.lruEntries.remove(entry.getKey());
        if (m100833Q()) {
            m100834Y();
        }
        return true;
    }

    /* renamed from: m0 */
    public final boolean m100840m0() throws IOException {
        for (c cVar : this.lruEntries.values()) {
            if (!cVar.getZombie()) {
                m100839l0(cVar);
                return true;
            }
        }
        return false;
    }

    /* renamed from: n0 */
    public final void m100841n0() {
        while (this.size > this.maxSize) {
            if (!m100840m0()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    /* renamed from: o0 */
    public final void m100842o0(String key) {
        if (f128481w.m130253h(key)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + key + '\"').toString());
    }

    /* renamed from: q0 */
    public final synchronized void m100843q0() {
        Unit unit;
        try {
            BufferedSink bufferedSink = this.journalWriter;
            if (bufferedSink != null) {
                bufferedSink.close();
            }
            BufferedSink bufferedSinkBuffer = Okio.buffer(this.fileSystem.sink(this.journalFileTmp, false));
            Throwable th4 = null;
            try {
                bufferedSinkBuffer.writeUtf8("libcore.io.DiskLruCache").writeByte(10);
                bufferedSinkBuffer.writeUtf8("1").writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(this.appVersion).writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(this.valueCount).writeByte(10);
                bufferedSinkBuffer.writeByte(10);
                for (c cVar : this.lruEntries.values()) {
                    if (cVar.getCurrentEditor() != null) {
                        bufferedSinkBuffer.writeUtf8("DIRTY");
                        bufferedSinkBuffer.writeByte(32);
                        bufferedSinkBuffer.writeUtf8(cVar.getKey());
                        bufferedSinkBuffer.writeByte(10);
                    } else {
                        bufferedSinkBuffer.writeUtf8("CLEAN");
                        bufferedSinkBuffer.writeByte(32);
                        bufferedSinkBuffer.writeUtf8(cVar.getKey());
                        cVar.m100868o(bufferedSinkBuffer);
                        bufferedSinkBuffer.writeByte(10);
                    }
                }
                unit = Unit.f159932a;
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th5) {
                        th4 = th5;
                    }
                }
            } catch (Throwable th6) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th7) {
                        C5427b.m25156a(th6, th7);
                    }
                }
                unit = null;
                th4 = th6;
            }
            if (th4 != null) {
                throw th4;
            }
            Intrinsics.m123812g(unit);
            if (this.fileSystem.exists(this.journalFile)) {
                this.fileSystem.atomicMove(this.journalFile, this.journalFileBackup);
                this.fileSystem.atomicMove(this.journalFileTmp, this.journalFile);
                this.fileSystem.delete(this.journalFileBackup);
            } else {
                this.fileSystem.atomicMove(this.journalFileTmp, this.journalFile);
            }
            this.journalWriter = m100835Z();
            this.operationsSinceRewrite = 0;
            this.hasJournalErrors = false;
            this.mostRecentRebuildFailed = false;
        } catch (Throwable th8) {
            throw th8;
        }
    }

    /* renamed from: y */
    public final void m100844y() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: z */
    public final synchronized void m100845z(b editor, boolean success) {
        c entry = editor.getEntry();
        if (!Intrinsics.m123810e(entry.getCurrentEditor(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        int i14 = 0;
        if (!success || entry.getZombie()) {
            int i15 = this.valueCount;
            while (i14 < i15) {
                this.fileSystem.delete(entry.m100856c().get(i14));
                i14++;
            }
        } else {
            int i16 = this.valueCount;
            for (int i17 = 0; i17 < i16; i17++) {
                if (editor.getWritten()[i17] && !this.fileSystem.exists(entry.m100856c().get(i17))) {
                    editor.m100846a();
                    return;
                }
            }
            int i18 = this.valueCount;
            while (i14 < i18) {
                Path path = entry.m100856c().get(i14);
                Path path2 = entry.m100854a().get(i14);
                if (this.fileSystem.exists(path)) {
                    this.fileSystem.atomicMove(path, path2);
                } else {
                    C71907e.m224439a(this.fileSystem, entry.m100854a().get(i14));
                }
                long j14 = entry.getLengths()[i14];
                Long size = this.fileSystem.metadata(path2).getSize();
                long jLongValue = size != null ? size.longValue() : 0L;
                entry.getLengths()[i14] = jLongValue;
                this.size = (this.size - j14) + jLongValue;
                i14++;
            }
        }
        entry.m100862i(null);
        if (entry.getZombie()) {
            m100839l0(entry);
            return;
        }
        this.operationsSinceRewrite++;
        BufferedSink bufferedSink = this.journalWriter;
        Intrinsics.m123812g(bufferedSink);
        if (success || entry.getReadable()) {
            entry.m100865l(true);
            bufferedSink.writeUtf8("CLEAN");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(entry.getKey());
            entry.m100868o(bufferedSink);
            bufferedSink.writeByte(10);
        } else {
            this.lruEntries.remove(entry.getKey());
            bufferedSink.writeUtf8("REMOVE");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(entry.getKey());
            bufferedSink.writeByte(10);
        }
        bufferedSink.flush();
        if (this.size > this.maxSize || m100833Q()) {
            m100834Y();
        }
    }
}
