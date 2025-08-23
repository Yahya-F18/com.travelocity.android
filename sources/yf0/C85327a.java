package yf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import io.ably.lib.transport.Defaults;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import rf0.AbstractC65347g;
import rf0.BatchClosedMetadata;
import rf0.InterfaceC65345e;
import wf0.C79365b;
import wf0.FilePersistenceConfig;
import wf0.InterfaceC79367d;

/* compiled from: BatchFileOrchestrator.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u0000 V2\u00020\u0001:\u000202B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010\u0010J\u0019\u0010*\u001a\u0004\u0018\u00010\u00022\u0006\u0010)\u001a\u00020\u000eH\u0017¢\u0006\u0004\b*\u0010\u0013J\u001f\u0010-\u001a\u0004\u0018\u00010\u00022\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020+H\u0017¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0017¢\u0006\u0004\b/\u0010&J\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0017¢\u0006\u0004\b0\u0010&J\u0011\u00101\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b1\u0010\u0015J\u0019\u00102\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0017¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00107R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010A\u001a\u00060?R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010@R\u001a\u0010E\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\f\n\u0004\b-\u0010B\u0012\u0004\bC\u0010DR\u001a\u0010H\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\f\n\u0004\bF\u0010B\u0012\u0004\bG\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u00107R\u0016\u0010J\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010BR\u0016\u0010L\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010BR\u0016\u0010M\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010BR\u0018\u0010O\u001a\u00020\u0002*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u00103R\u0018\u0010R\u001a\u00020\u000e*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR \u0010U\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006W"}, m122960d2 = {"Lyf0/a;", "Lwf0/d;", "Ljava/io/File;", "rootDir", "Lwf0/e;", "config", "Lbf0/a;", "internalLogger", "Lrf0/e;", "metricsDispatcher", "Ljava/util/concurrent/atomic/AtomicInteger;", "pendingFiles", "<init>", "(Ljava/io/File;Lwf0/e;Lbf0/a;Lrf0/e;Ljava/util/concurrent/atomic/AtomicInteger;)V", "", Defaults.ABLY_VERSION_PARAM, "()Z", "wasForced", "j", "(Z)Ljava/io/File;", "s", "()Ljava/io/File;", "file", "", "delayMs", "u", "(Ljava/io/File;J)Z", "", "files", "n", "(Ljava/util/List;)Ljava/util/List;", "", "o", "(Ljava/util/List;)V", "sendMetric", "l", "(Ljava/io/File;Z)J", "w", "()Ljava/util/List;", "x", "i", "forceNewFile", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "excludeFiles", "g", "(Ljava/util/Set;)Ljava/io/File;", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "b", "(Ljava/io/File;)Ljava/io/File;", "", "d", "()I", "Ljava/io/File;", "Lwf0/e;", "getConfig$dd_sdk_android_core_release", "()Lwf0/e;", "Lbf0/a;", "Lrf0/e;", "e", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lyf0/a$a;", "Lyf0/a$a;", "fileFilter", "J", "getRecentReadDelayMs$annotations", "()V", "recentReadDelayMs", "h", "getRecentWriteDelayMs$annotations", "recentWriteDelayMs", "previousFile", "previousFileItemCount", "k", "lastFileAccessTimestamp", "lastCleanupTimestamp", "r", Key.METADATA, "t", "(Ljava/io/File;)Z", "isBatchFile", "q", "(Ljava/util/List;)Ljava/io/File;", "latestBatchFile", "m", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yf0.a */
/* loaded from: classes17.dex */
public final class C85327a implements InterfaceC79367d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File rootDir;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FilePersistenceConfig config;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC65345e metricsDispatcher;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger pendingFiles;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final a fileFilter;

    /* renamed from: g, reason: from kotlin metadata */
    public final long recentReadDelayMs;

    /* renamed from: h, reason: from kotlin metadata */
    public final long recentWriteDelayMs;

    /* renamed from: i, reason: from kotlin metadata */
    public File previousFile;

    /* renamed from: j, reason: from kotlin metadata */
    public long previousFileItemCount;

    /* renamed from: k, reason: from kotlin metadata */
    public long lastFileAccessTimestamp;

    /* renamed from: l, reason: from kotlin metadata */
    public long lastCleanupTimestamp;

    /* compiled from: BatchFileOrchestrator.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyf0/a$a;", "Ljava/io/FileFilter;", "<init>", "(Lyf0/a;)V", "Ljava/io/File;", "file", "", "accept", "(Ljava/io/File;)Z", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.a$a */
    public final class a implements FileFilter {
        public a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            if (file == null) {
                return false;
            }
            return C85327a.this.m268137t(file);
        }
    }

    /* compiled from: BatchFileOrchestrator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ long f352136d;

        /* renamed from: e */
        public final /* synthetic */ long f352137e;

        /* renamed from: f */
        public final /* synthetic */ long f352138f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, long j15, long j16) {
            super(0);
            this.f352136d = j14;
            this.f352137e = j15;
            this.f352138f = j16;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Too much disk space used (%d/%d): cleaning up to free %d bytes…", Arrays.copyOf(new Object[]{Long.valueOf(this.f352136d), Long.valueOf(this.f352137e), Long.valueOf(this.f352138f)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: BatchFileOrchestrator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.a$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f352139d;

        /* renamed from: e */
        public final /* synthetic */ C85327a f352140e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(File file, C85327a c85327a) {
            super(0);
            this.f352139d = file;
            this.f352140e = c85327a;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The file provided (%s) doesn't belong to the current folder (%s)", Arrays.copyOf(new Object[]{this.f352139d.getPath(), this.f352140e.rootDir.getPath()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: BatchFileOrchestrator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.a$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f352141d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(File file) {
            super(0);
            this.f352141d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The file provided is not a batch file: %s", Arrays.copyOf(new Object[]{this.f352141d.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: BatchFileOrchestrator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.a$f */
    public static final class f extends Lambda implements Function0<String> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The provided root dir is not writable: %s", Arrays.copyOf(new Object[]{C85327a.this.rootDir.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: BatchFileOrchestrator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.a$g */
    public static final class g extends Lambda implements Function0<String> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The provided root file is not a directory: %s", Arrays.copyOf(new Object[]{C85327a.this.rootDir.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: BatchFileOrchestrator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: yf0.a$h */
    public static final class h extends Lambda implements Function0<String> {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The provided root dir can't be created: %s", Arrays.copyOf(new Object[]{C85327a.this.rootDir.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C85327a(@NotNull File rootDir, @NotNull FilePersistenceConfig config, @NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC65345e metricsDispatcher, @NotNull AtomicInteger pendingFiles) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(metricsDispatcher, "metricsDispatcher");
        Intrinsics.checkNotNullParameter(pendingFiles, "pendingFiles");
        this.rootDir = rootDir;
        this.config = config;
        this.internalLogger = internalLogger;
        this.metricsDispatcher = metricsDispatcher;
        this.pendingFiles = pendingFiles;
        this.fileFilter = new a();
        this.recentReadDelayMs = C38171b.m114356e(config.getRecentDelayMs() * 1.05d);
        this.recentWriteDelayMs = C38171b.m114356e(config.getRecentDelayMs() * 0.95d);
    }

    /* renamed from: k */
    public static /* synthetic */ File m268126k(C85327a c85327a, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return c85327a.m268129j(z14);
    }

    /* renamed from: m */
    public static /* synthetic */ long m268127m(C85327a c85327a, File file, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return c85327a.m268130l(file, z14);
    }

    @Override // wf0.InterfaceC79367d
    @NotNull
    /* renamed from: a */
    public List<File> mo250206a() {
        return m268133p();
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: b */
    public File mo250207b(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!Intrinsics.m123810e(file.getParent(), this.rootDir.getPath())) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.DEBUG, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new d(file, this), null, false, null, 56, null);
        }
        if (m268137t(file)) {
            return m268135r(file);
        }
        InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new e(file), null, false, null, 56, null);
        return null;
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: c */
    public File mo250208c(boolean forceNewFile) {
        if (!m268139v()) {
            return null;
        }
        if (m268128i()) {
            m268132o(m268131n(m268140w()));
            this.lastCleanupTimestamp = System.currentTimeMillis();
        }
        if (forceNewFile) {
            return m268129j(true);
        }
        File fileM268136s = m268136s();
        return fileM268136s == null ? m268126k(this, false, 1, null) : fileM268136s;
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: d */
    public int mo250209d() {
        return this.pendingFiles.decrementAndGet();
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: f */
    public File mo250210f() {
        if (m268139v()) {
            return this.rootDir;
        }
        return null;
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: g */
    public File mo250211g(@NotNull Set<? extends File> excludeFiles) {
        Intrinsics.checkNotNullParameter(excludeFiles, "excludeFiles");
        Object obj = null;
        if (!m268139v()) {
            return null;
        }
        List<File> listM268131n = m268131n(m268141x());
        this.lastCleanupTimestamp = System.currentTimeMillis();
        this.pendingFiles.set(listM268131n.size());
        Iterator<T> it = listM268131n.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            File file = (File) next;
            if (!excludeFiles.contains(file) && !m268138u(file, this.recentReadDelayMs)) {
                obj = next;
                break;
            }
        }
        return (File) obj;
    }

    /* renamed from: i */
    public final boolean m268128i() {
        return System.currentTimeMillis() - this.lastCleanupTimestamp > this.config.getCleanupFrequencyThreshold();
    }

    /* renamed from: j */
    public final File m268129j(boolean wasForced) {
        File file = new File(this.rootDir, String.valueOf(System.currentTimeMillis()));
        File file2 = this.previousFile;
        long j14 = this.lastFileAccessTimestamp;
        if (file2 != null) {
            this.metricsDispatcher.mo204451e(file2, new BatchClosedMetadata(j14, wasForced, this.previousFileItemCount));
        }
        this.previousFile = file;
        this.previousFileItemCount = 1L;
        this.lastFileAccessTimestamp = System.currentTimeMillis();
        this.pendingFiles.incrementAndGet();
        return file;
    }

    /* renamed from: l */
    public final long m268130l(File file, boolean sendMetric) {
        if (!C79365b.m250177d(file, this.internalLogger)) {
            return 0L;
        }
        long jM250179f = C79365b.m250179f(file, this.internalLogger);
        if (!C79365b.m250176c(file, this.internalLogger)) {
            return 0L;
        }
        if (sendMetric) {
            this.metricsDispatcher.mo204450c(file, AbstractC65347g.d.f261858a, this.pendingFiles.decrementAndGet());
        }
        return jM250179f;
    }

    /* renamed from: n */
    public final List<File> m268131n(List<? extends File> files) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.config.getOldFileThreshold();
        ArrayList arrayList = new ArrayList();
        for (File file : files) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.name");
            Long lQ = StringsKt.m130275q(name);
            if ((lQ != null ? lQ.longValue() : 0L) < jCurrentTimeMillis) {
                if (C79365b.m250176c(file, this.internalLogger)) {
                    this.metricsDispatcher.mo204450c(file, AbstractC65347g.c.f261857a, this.pendingFiles.decrementAndGet());
                }
                if (C79365b.m250177d(m268135r(file), this.internalLogger)) {
                    C79365b.m250176c(m268135r(file), this.internalLogger);
                }
                file = null;
            }
            if (file != null) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public final void m268132o(List<? extends File> files) {
        List<? extends File> list = files;
        Iterator<T> it = list.iterator();
        long jM250179f = 0;
        while (it.hasNext()) {
            jM250179f += C79365b.m250179f((File) it.next(), this.internalLogger);
        }
        long maxDiskSpace = this.config.getMaxDiskSpace();
        long jM268130l = jM250179f - maxDiskSpace;
        if (jM268130l > 0) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new c(jM250179f, maxDiskSpace, jM268130l), null, false, null, 56, null);
            for (File file : CollectionsKt.m123328e1(list)) {
                if (jM268130l > 0) {
                    jM268130l = (jM268130l - m268130l(file, true)) - m268127m(this, m268135r(file), false, 2, null);
                }
            }
        }
    }

    @NotNull
    /* renamed from: p */
    public List<File> m268133p() {
        return !m268139v() ? C41063f.m123527n() : m268141x();
    }

    /* renamed from: q */
    public final File m268134q(List<? extends File> list) {
        return (File) CollectionsKt.m123308K0(list);
    }

    /* renamed from: r */
    public final File m268135r(File file) {
        return new File(file.getPath() + "_metadata");
    }

    /* renamed from: s */
    public final File m268136s() {
        File fileM268134q = m268134q(m268140w());
        if (fileM268134q == null) {
            return null;
        }
        File file = this.previousFile;
        long j14 = this.previousFileItemCount;
        if (!Intrinsics.m123810e(file, fileM268134q)) {
            return null;
        }
        boolean zM268138u = m268138u(fileM268134q, this.recentWriteDelayMs);
        boolean z14 = C79365b.m250179f(fileM268134q, this.internalLogger) < this.config.getMaxBatchSize();
        boolean z15 = j14 < ((long) this.config.getMaxItemsPerBatch());
        if (!zM268138u || !z14 || !z15) {
            return null;
        }
        this.previousFileItemCount = j14 + 1;
        this.lastFileAccessTimestamp = System.currentTimeMillis();
        return fileM268134q;
    }

    /* renamed from: t */
    public final boolean m268137t(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "name");
        return StringsKt.m130275q(name) != null;
    }

    /* renamed from: u */
    public final boolean m268138u(File file, long delayMs) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        Long lQ = StringsKt.m130275q(name);
        return (lQ != null ? lQ.longValue() : 0L) >= jCurrentTimeMillis - delayMs;
    }

    /* renamed from: v */
    public final boolean m268139v() {
        if (C79365b.m250177d(this.rootDir, this.internalLogger)) {
            if (!this.rootDir.isDirectory()) {
                InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new g(), null, false, null, 56, null);
                return false;
            }
            if (C79365b.m250175b(this.rootDir, this.internalLogger)) {
                return true;
            }
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new f(), null, false, null, 56, null);
            return false;
        }
        synchronized (this.rootDir) {
            if (C79365b.m250177d(this.rootDir, this.internalLogger)) {
                return true;
            }
            if (C79365b.m250182i(this.rootDir, this.internalLogger)) {
                return true;
            }
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new h(), null, false, null, 56, null);
            return false;
        }
    }

    /* renamed from: w */
    public final List<File> m268140w() {
        File[] fileArrM250181h = C79365b.m250181h(this.rootDir, this.fileFilter, this.internalLogger);
        if (fileArrM250181h == null) {
            fileArrM250181h = new File[0];
        }
        return ArraysKt___ArraysKt.m123250c1(fileArrM250181h);
    }

    /* renamed from: x */
    public final List<File> m268141x() {
        return CollectionsKt.m123328e1(m268140w());
    }

    public /* synthetic */ C85327a(File file, FilePersistenceConfig filePersistenceConfig, InterfaceC6448a interfaceC6448a, InterfaceC65345e interfaceC65345e, AtomicInteger atomicInteger, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, filePersistenceConfig, interfaceC6448a, interfaceC65345e, (i14 & 16) != 0 ? new AtomicInteger(0) : atomicInteger);
    }
}
