package androidx.media3.datasource;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p200e5.InterfaceC24014k;
import p336j5.C36137f;
import p336j5.InterfaceC36146o;

/* compiled from: DataSource.java */
/* renamed from: androidx.media3.datasource.a */
/* loaded from: classes.dex */
public interface InterfaceC4223a extends InterfaceC24014k {

    /* compiled from: DataSource.java */
    /* renamed from: androidx.media3.datasource.a$a */
    public interface a {
        /* renamed from: a */
        InterfaceC4223a mo19446a();
    }

    /* renamed from: a */
    long mo19440a(C36137f c36137f) throws IOException;

    /* renamed from: c */
    default Map<String, List<String>> mo19451c() {
        return Collections.EMPTY_MAP;
    }

    void close() throws IOException;

    /* renamed from: d */
    void mo19452d(InterfaceC36146o interfaceC36146o);

    /* renamed from: g */
    Uri mo19441g();
}
