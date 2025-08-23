package com.squareup.picasso;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;

/* compiled from: StatsSnapshot.java */
/* renamed from: com.squareup.picasso.z */
/* loaded from: classes11.dex */
public class C20390z {

    /* renamed from: a */
    public final int f69934a;

    /* renamed from: b */
    public final int f69935b;

    /* renamed from: c */
    public final long f69936c;

    /* renamed from: d */
    public final long f69937d;

    /* renamed from: e */
    public final long f69938e;

    /* renamed from: f */
    public final long f69939f;

    /* renamed from: g */
    public final long f69940g;

    /* renamed from: h */
    public final long f69941h;

    /* renamed from: i */
    public final long f69942i;

    /* renamed from: j */
    public final long f69943j;

    /* renamed from: k */
    public final int f69944k;

    /* renamed from: l */
    public final int f69945l;

    /* renamed from: m */
    public final int f69946m;

    /* renamed from: n */
    public final long f69947n;

    public C20390z(int i14, int i15, long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, int i16, int i17, int i18, long j26) {
        this.f69934a = i14;
        this.f69935b = i15;
        this.f69936c = j14;
        this.f69937d = j15;
        this.f69938e = j16;
        this.f69939f = j17;
        this.f69940g = j18;
        this.f69941h = j19;
        this.f69942i = j24;
        this.f69943j = j25;
        this.f69944k = i16;
        this.f69945l = i17;
        this.f69946m = i18;
        this.f69947n = j26;
    }

    /* renamed from: a */
    public void m59310a() {
        StringWriter stringWriter = new StringWriter();
        m59311b(new PrintWriter(stringWriter));
        Log.i("Picasso", stringWriter.toString());
    }

    /* renamed from: b */
    public void m59311b(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        printWriter.println(this.f69934a);
        printWriter.print("  Cache Size: ");
        printWriter.println(this.f69935b);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((this.f69935b / this.f69934a) * 100.0f));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.f69936c);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.f69937d);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.f69944k);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.f69938e);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.f69941h);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.f69945l);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.f69939f);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.f69946m);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.f69940g);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.f69942i);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.f69943j);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.f69934a + ", size=" + this.f69935b + ", cacheHits=" + this.f69936c + ", cacheMisses=" + this.f69937d + ", downloadCount=" + this.f69944k + ", totalDownloadSize=" + this.f69938e + ", averageDownloadSize=" + this.f69941h + ", totalOriginalBitmapSize=" + this.f69939f + ", totalTransformedBitmapSize=" + this.f69940g + ", averageOriginalBitmapSize=" + this.f69942i + ", averageTransformedBitmapSize=" + this.f69943j + ", originalBitmapCount=" + this.f69945l + ", transformedBitmapCount=" + this.f69946m + ", timeStamp=" + this.f69947n + '}';
    }
}
