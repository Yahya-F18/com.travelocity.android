package androidx.room;

import android.content.Context;
import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p010a8.C0327a;
import p665v7.C77326b;
import p665v7.C77327c;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;

/* compiled from: SQLiteCopyOpenHelper.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u001f\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010\u000e\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, m122960d2 = {"Landroidx/room/f0;", "Ly7/h;", "Landroidx/room/i;", "Landroid/content/Context;", "context", "", "copyFromAssetPath", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "copyFromInputStream", "", "databaseVersion", "delegate", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILy7/h;)V", "", "enabled", "", "setWriteAheadLoggingEnabled", "(Z)V", "close", "()V", "Landroidx/room/h;", "databaseConfiguration", "d", "(Landroidx/room/h;)V", "writable", "e", "destinationFile", "b", "(Ljava/io/File;Z)V", "databaseFile", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/content/Context;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Ljava/io/File;", "g", "Ljava/util/concurrent/Callable;", "h", "I", "i", "Ly7/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ly7/h;", "j", "Landroidx/room/h;", "k", "Z", "verified", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Ly7/g;", "getWritableDatabase", "()Ly7/g;", "writableDatabase", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.room.f0 */
/* loaded from: classes12.dex */
public final class C4733f0 implements InterfaceC84912h, InterfaceC4738i {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: e, reason: from kotlin metadata */
    public final String copyFromAssetPath;

    /* renamed from: f, reason: from kotlin metadata */
    public final File copyFromFile;

    /* renamed from: g, reason: from kotlin metadata */
    public final Callable<InputStream> copyFromInputStream;

    /* renamed from: h, reason: from kotlin metadata */
    public final int databaseVersion;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84912h delegate;

    /* renamed from: j, reason: from kotlin metadata */
    public C4736h databaseConfiguration;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean verified;

    public C4733f0(@NotNull Context context, String str, File file, Callable<InputStream> callable, int i14, @NotNull InterfaceC84912h delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.context = context;
        this.copyFromAssetPath = str;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.databaseVersion = i14;
        this.delegate = delegate;
    }

    @Override // androidx.room.InterfaceC4738i
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC84912h getDelegate() {
        return this.delegate;
    }

    /* renamed from: b */
    public final void m22724b(File destinationFile, boolean writable) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.copyFromAssetPath != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.context.getAssets().open(this.copyFromAssetPath));
            Intrinsics.checkNotNullExpressionValue(readableByteChannelNewChannel, "newChannel(context.assets.open(copyFromAssetPath))");
        } else if (this.copyFromFile != null) {
            readableByteChannelNewChannel = new FileInputStream(this.copyFromFile).getChannel();
            Intrinsics.checkNotNullExpressionValue(readableByteChannelNewChannel, "FileInputStream(copyFromFile).channel");
        } else {
            Callable<InputStream> callable = this.copyFromInputStream;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel(callable.call());
                Intrinsics.checkNotNullExpressionValue(readableByteChannelNewChannel, "newChannel(inputStream)");
            } catch (Exception e14) {
                throw new IOException("inputStreamCallable exception on call", e14);
            }
        }
        File intermediateFile = File.createTempFile("room-copy-helper", ".tmp", this.context.getCacheDir());
        intermediateFile.deleteOnExit();
        FileChannel output = new FileOutputStream(intermediateFile).getChannel();
        Intrinsics.checkNotNullExpressionValue(output, "output");
        C77327c.m242637a(readableByteChannelNewChannel, output);
        File parentFile = destinationFile.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + destinationFile.getAbsolutePath());
        }
        Intrinsics.checkNotNullExpressionValue(intermediateFile, "intermediateFile");
        m22725c(intermediateFile, writable);
        if (intermediateFile.renameTo(destinationFile)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + intermediateFile.getAbsolutePath() + ") to destination (" + destinationFile.getAbsolutePath() + ").");
    }

    /* renamed from: c */
    public final void m22725c(File databaseFile, boolean writable) {
        C4736h c4736h = this.databaseConfiguration;
        if (c4736h == null) {
            Intrinsics.m123828w("databaseConfiguration");
            c4736h = null;
        }
        c4736h.getClass();
    }

    @Override // p767y7.InterfaceC84912h, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        getDelegate().close();
        this.verified = false;
    }

    /* renamed from: d */
    public final void m22726d(@NotNull C4736h databaseConfiguration) {
        Intrinsics.checkNotNullParameter(databaseConfiguration, "databaseConfiguration");
        this.databaseConfiguration = databaseConfiguration;
    }

    /* renamed from: e */
    public final void m22727e(boolean writable) throws IOException {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databaseFile = this.context.getDatabasePath(databaseName);
        C4736h c4736h = this.databaseConfiguration;
        C4736h c4736h2 = null;
        if (c4736h == null) {
            Intrinsics.m123828w("databaseConfiguration");
            c4736h = null;
        }
        C0327a c0327a = new C0327a(databaseName, this.context.getFilesDir(), c4736h.multiInstanceInvalidation);
        try {
            C0327a.m921c(c0327a, false, 1, null);
            if (!databaseFile.exists()) {
                try {
                    Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                    m22724b(databaseFile, writable);
                    c0327a.m923d();
                    return;
                } catch (IOException e14) {
                    throw new RuntimeException("Unable to copy database file.", e14);
                }
            }
            try {
                Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                int iM242636d = C77326b.m242636d(databaseFile);
                if (iM242636d == this.databaseVersion) {
                    c0327a.m923d();
                    return;
                }
                C4736h c4736h3 = this.databaseConfiguration;
                if (c4736h3 == null) {
                    Intrinsics.m123828w("databaseConfiguration");
                } else {
                    c4736h2 = c4736h3;
                }
                if (c4736h2.m22730a(iM242636d, this.databaseVersion)) {
                    c0327a.m923d();
                    return;
                }
                if (this.context.deleteDatabase(databaseName)) {
                    try {
                        m22724b(databaseFile, writable);
                    } catch (IOException e15) {
                        Log.w("ROOM", "Unable to copy database file.", e15);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                c0327a.m923d();
                return;
            } catch (IOException e16) {
                Log.w("ROOM", "Unable to read database version.", e16);
                c0327a.m923d();
                return;
            }
        } catch (Throwable th4) {
            c0327a.m923d();
            throw th4;
        }
        c0327a.m923d();
        throw th4;
    }

    @Override // p767y7.InterfaceC84912h
    public String getDatabaseName() {
        return getDelegate().getDatabaseName();
    }

    @Override // p767y7.InterfaceC84912h
    @NotNull
    public InterfaceC84911g getWritableDatabase() throws IOException {
        if (!this.verified) {
            m22727e(true);
            this.verified = true;
        }
        return getDelegate().getWritableDatabase();
    }

    @Override // p767y7.InterfaceC84912h
    public void setWriteAheadLoggingEnabled(boolean enabled) {
        getDelegate().setWriteAheadLoggingEnabled(enabled);
    }
}
