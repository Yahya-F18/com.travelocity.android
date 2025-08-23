package pq3;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;

/* renamed from: pq3.r */
/* loaded from: classes11.dex */
public class C60894r implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "e96108";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        try {
            c60886j.f242406a.put("FSSZ", m190264c());
        } catch (IllegalArgumentException unused) {
            c60886j.f242406a.put("FSERR", "1");
        }
    }

    @TargetApi(19)
    /* renamed from: c */
    public final String m190264c() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
        long blockCountLong2 = statFs2.getBlockCountLong() * statFs2.getBlockSizeLong();
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        if (blockCountLong != blockCountLong2) {
            if (!absolutePath.contains("/mnt/sdcard")) {
                blockCountLong += blockCountLong2;
            }
        } else if (blockCountLong != blockCountLong2) {
            blockCountLong = 0;
        }
        return Long.toString(blockCountLong / 1048576);
    }
}
