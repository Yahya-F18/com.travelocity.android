package androidx.media3.exoplayer.source;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p037b6.C6076i0;
import p037b6.InterfaceC6095s;
import p200e5.InterfaceC24014k;
import p425m5.C46288v3;

/* compiled from: ProgressiveMediaExtractor.java */
/* renamed from: androidx.media3.exoplayer.source.p */
/* loaded from: classes.dex */
public interface InterfaceC4438p {

    /* compiled from: ProgressiveMediaExtractor.java */
    /* renamed from: androidx.media3.exoplayer.source.p$a */
    public interface a {
        /* renamed from: a */
        InterfaceC4438p mo21211a(C46288v3 c46288v3);
    }

    /* renamed from: a */
    void mo21206a(long j14, long j15);

    /* renamed from: b */
    int mo21207b(C6076i0 c6076i0) throws IOException;

    /* renamed from: c */
    long mo21208c();

    /* renamed from: d */
    void mo21209d(InterfaceC24014k interfaceC24014k, Uri uri, Map<String, List<String>> map, long j14, long j15, InterfaceC6095s interfaceC6095s) throws IOException;

    /* renamed from: e */
    void mo21210e();

    void release();
}
