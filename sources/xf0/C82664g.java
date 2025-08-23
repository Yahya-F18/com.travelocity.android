package xf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg0.C29928f;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import wf0.C79366c;

/* compiled from: MoveDataMigrationOperation.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0016B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lxf0/g;", "Lxf0/d;", "Ljava/io/File;", "fromDir", "toDir", "Lwf0/c;", "fileMover", "Lbf0/a;", "internalLogger", "<init>", "(Ljava/io/File;Ljava/io/File;Lwf0/c;Lbf0/a;)V", "", "run", "()V", "d", "Ljava/io/File;", "b", "()Ljava/io/File;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lwf0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwf0/c;", "g", "Lbf0/a;", "getInternalLogger$dd_sdk_android_core_release", "()Lbf0/a;", "h", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: xf0.g */
/* loaded from: classes17.dex */
public final class C82664g implements InterfaceRunnableC82661d {

    /* renamed from: i */
    public static final long f341294i = TimeUnit.MILLISECONDS.toNanos(500);

    /* renamed from: d, reason: from kotlin metadata */
    public final File fromDir;

    /* renamed from: e, reason: from kotlin metadata */
    public final File toDir;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C79366c fileMover;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: MoveDataMigrationOperation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xf0.g$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f341299d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Can't move data from a null directory";
        }
    }

    /* compiled from: MoveDataMigrationOperation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xf0.g$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f341300d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Can't move data to a null directory";
        }
    }

    /* compiled from: MoveDataMigrationOperation.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xf0.g$d */
    public static final class d extends Lambda implements Function0<Boolean> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(C82664g.this.getFileMover().m250205c(C82664g.this.getFromDir(), C82664g.this.getToDir()));
        }
    }

    public C82664g(File file, File file2, @NotNull C79366c fileMover, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(fileMover, "fileMover");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.fromDir = file;
        this.toDir = file2;
        this.fileMover = fileMover;
        this.internalLogger = internalLogger;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C79366c getFileMover() {
        return this.fileMover;
    }

    /* renamed from: b, reason: from getter */
    public final File getFromDir() {
        return this.fromDir;
    }

    /* renamed from: c, reason: from getter */
    public final File getToDir() {
        return this.toDir;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.fromDir == null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, b.f341299d, null, false, null, 56, null);
        } else if (this.toDir == null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, c.f341300d, null, false, null, 56, null);
        } else {
            C29928f.m89294a(3, f341294i, this.internalLogger, new d());
        }
    }
}
