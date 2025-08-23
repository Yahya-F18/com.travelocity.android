package p311i6;

import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* compiled from: MotionPhotoDescription.java */
/* renamed from: i6.c */
/* loaded from: classes12.dex */
public final class C33696c {

    /* renamed from: a */
    public final long f127213a;

    /* renamed from: b */
    public final List<a> f127214b;

    /* compiled from: MotionPhotoDescription.java */
    /* renamed from: i6.c$a */
    public static final class a {

        /* renamed from: a */
        public final String f127215a;

        /* renamed from: b */
        public final String f127216b;

        /* renamed from: c */
        public final long f127217c;

        /* renamed from: d */
        public final long f127218d;

        public a(String str, String str2, long j14, long j15) {
            this.f127215a = str;
            this.f127216b = str2;
            this.f127217c = j14;
            this.f127218d = j15;
        }
    }

    public C33696c(long j14, List<a> list) {
        this.f127213a = j14;
        this.f127214b = list;
    }

    /* renamed from: a */
    public MotionPhotoMetadata m99960a(long j14) {
        long j15;
        if (this.f127214b.size() < 2) {
            return null;
        }
        long j16 = j14;
        long j17 = -1;
        long j18 = -1;
        long j19 = -1;
        long j24 = -1;
        boolean z14 = false;
        for (int size = this.f127214b.size() - 1; size >= 0; size--) {
            a aVar = this.f127214b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f127215a) | z14;
            if (size == 0) {
                j16 -= aVar.f127218d;
                j15 = 0;
            } else {
                j15 = j16 - aVar.f127217c;
            }
            long j25 = j15;
            long j26 = j16;
            j16 = j25;
            if (!zEquals || j16 == j26) {
                z14 = zEquals;
            } else {
                j24 = j26 - j16;
                j19 = j16;
                z14 = false;
            }
            if (size == 0) {
                j17 = j16;
                j18 = j26;
            }
        }
        if (j19 == -1 || j24 == -1 || j17 == -1 || j18 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j17, j18, this.f127213a, j19, j24);
    }
}
