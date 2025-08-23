package p439n4;

import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.ErrnoException;
import android.system.Os;
import java.io.FileDescriptor;

/* compiled from: ExifInterfaceUtils.java */
/* renamed from: n4.b */
/* loaded from: classes.dex */
public class C53673b {

    /* compiled from: ExifInterfaceUtils.java */
    /* renamed from: n4.b$a */
    public static class a {
        /* renamed from: a */
        public static void m168348a(FileDescriptor fileDescriptor) throws ErrnoException {
            Os.close(fileDescriptor);
        }

        /* renamed from: b */
        public static FileDescriptor m168349b(FileDescriptor fileDescriptor) throws ErrnoException {
            return Os.dup(fileDescriptor);
        }

        /* renamed from: c */
        public static long m168350c(FileDescriptor fileDescriptor, long j14, int i14) throws ErrnoException {
            return Os.lseek(fileDescriptor, j14, i14);
        }
    }

    /* compiled from: ExifInterfaceUtils.java */
    /* renamed from: n4.b$b */
    public static class b {
        /* renamed from: a */
        public static void m168351a(MediaMetadataRetriever mediaMetadataRetriever, MediaDataSource mediaDataSource) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(mediaDataSource);
        }
    }

    /* renamed from: a */
    public static long[] m168346a(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i14 = 0; i14 < iArr.length; i14++) {
            jArr[i14] = iArr[i14];
        }
        return jArr;
    }

    /* renamed from: b */
    public static boolean m168347b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i14 = 0; i14 < bArr2.length; i14++) {
            if (bArr[i14] != bArr2[i14]) {
                return false;
            }
        }
        return true;
    }
}
