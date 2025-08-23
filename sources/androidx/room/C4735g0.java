package androidx.room;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p767y7.InterfaceC84912h;

/* compiled from: SQLiteCopyOpenHelperFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/room/g0;", "Ly7/h$c;", "", "mCopyFromAssetPath", "Ljava/io/File;", "mCopyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "mCopyFromInputStream", "mDelegate", "<init>", "(Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Ly7/h$c;)V", "Ly7/h$b;", "configuration", "Ly7/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/h$b;)Ly7/h;", "Ljava/lang/String;", "b", "Ljava/io/File;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/concurrent/Callable;", "d", "Ly7/h$c;", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.room.g0 */
/* loaded from: classes12.dex */
public final class C4735g0 implements InterfaceC84912h.c {

    /* renamed from: a, reason: from kotlin metadata */
    public final String mCopyFromAssetPath;

    /* renamed from: b, reason: from kotlin metadata */
    public final File mCopyFromFile;

    /* renamed from: c, reason: from kotlin metadata */
    public final Callable<InputStream> mCopyFromInputStream;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84912h.c mDelegate;

    public C4735g0(String str, File file, Callable<InputStream> callable, @NotNull InterfaceC84912h.c mDelegate) {
        Intrinsics.checkNotNullParameter(mDelegate, "mDelegate");
        this.mCopyFromAssetPath = str;
        this.mCopyFromFile = file;
        this.mCopyFromInputStream = callable;
        this.mDelegate = mDelegate;
    }

    @Override // p767y7.InterfaceC84912h.c
    @NotNull
    /* renamed from: a */
    public InterfaceC84912h mo22714a(@NotNull InterfaceC84912h.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C4733f0(configuration.context, this.mCopyFromAssetPath, this.mCopyFromFile, this.mCopyFromInputStream, configuration.callback.version, this.mDelegate.mo22714a(configuration));
    }
}
