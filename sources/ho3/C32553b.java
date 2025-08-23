package ho3;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* compiled from: CrossProcessLock.java */
/* renamed from: ho3.b */
/* loaded from: classes10.dex */
public class C32553b {

    /* renamed from: a */
    public final FileChannel f122369a;

    /* renamed from: b */
    public final FileLock f122370b;

    public C32553b(FileChannel fileChannel, FileLock fileLock) {
        this.f122369a = fileChannel;
        this.f122370b = fileLock;
    }

    /* renamed from: a */
    public static C32553b m96407a(Context context, String str) throws IOException {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), str), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
            } catch (IOException | Error | OverlappingFileLockException e14) {
                e = e14;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e15) {
            e = e15;
            channel = null;
            fileLockLock = null;
        }
        try {
            return new C32553b(channel, fileLockLock);
        } catch (IOException | Error | OverlappingFileLockException e16) {
            e = e16;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLockLock != null) {
                try {
                    fileLockLock.release();
                } catch (IOException unused) {
                }
            }
            if (channel != null) {
                try {
                    channel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public void m96408b() throws IOException {
        try {
            this.f122370b.release();
            this.f122369a.close();
        } catch (IOException e14) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e14);
        }
    }
}
