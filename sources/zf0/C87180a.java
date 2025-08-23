package zf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wf0.C79365b;
import wf0.InterfaceC79367d;

/* compiled from: SingleFileOrchestrator.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u0004\u0018\u00010\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0017¢\u0006\u0004\b\u0015\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lzf0/a;", "Lwf0/d;", "Ljava/io/File;", "file", "Lbf0/a;", "internalLogger", "<init>", "(Ljava/io/File;Lbf0/a;)V", "", "forceNewFile", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Ljava/io/File;", "", "excludeFiles", "g", "(Ljava/util/Set;)Ljava/io/File;", "", "e", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/io/File;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "(Ljava/io/File;)Ljava/io/File;", "", "d", "()I", "Ljava/io/File;", "Lbf0/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: zf0.a */
/* loaded from: classes17.dex */
public final class C87180a implements InterfaceC79367d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File file;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    public C87180a(@NotNull File file, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.file = file;
        this.internalLogger = internalLogger;
    }

    @Override // wf0.InterfaceC79367d
    @NotNull
    /* renamed from: a */
    public List<File> mo250206a() {
        return m273907e();
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: b */
    public File mo250207b(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return null;
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: c */
    public File mo250208c(boolean forceNewFile) {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            C79365b.m250182i(parentFile, this.internalLogger);
        }
        return this.file;
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: d */
    public int mo250209d() {
        return 0;
    }

    @NotNull
    /* renamed from: e */
    public List<File> m273907e() {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            C79365b.m250182i(parentFile, this.internalLogger);
        }
        return C41062e.m123518e(this.file);
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: f */
    public File mo250210f() {
        return null;
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: g */
    public File mo250211g(@NotNull Set<? extends File> excludeFiles) {
        Intrinsics.checkNotNullParameter(excludeFiles, "excludeFiles");
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            C79365b.m250182i(parentFile, this.internalLogger);
        }
        if (excludeFiles.contains(this.file)) {
            return null;
        }
        return this.file;
    }
}
