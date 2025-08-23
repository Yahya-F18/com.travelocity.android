package p663v5;

import android.net.Uri;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.upstream.Loader;
import java.util.List;
import java.util.Map;
import p336j5.C36137f;
import p336j5.C36144m;
import p632u5.C74793n;

/* compiled from: Chunk.java */
/* renamed from: v5.b */
/* loaded from: classes.dex */
public abstract class AbstractC77264b implements Loader.InterfaceC4458e {

    /* renamed from: a */
    public final long f313975a = C74793n.m235080a();

    /* renamed from: b */
    public final C36137f f313976b;

    /* renamed from: c */
    public final int f313977c;

    /* renamed from: d */
    public final C4165a f313978d;

    /* renamed from: e */
    public final int f313979e;

    /* renamed from: f */
    public final Object f313980f;

    /* renamed from: g */
    public final long f313981g;

    /* renamed from: h */
    public final long f313982h;

    /* renamed from: i */
    public final C36144m f313983i;

    public AbstractC77264b(InterfaceC4223a interfaceC4223a, C36137f c36137f, int i14, C4165a c4165a, int i15, Object obj, long j14, long j15) {
        this.f313983i = new C36144m(interfaceC4223a);
        this.f313976b = (C36137f) C4176a.m19074e(c36137f);
        this.f313977c = i14;
        this.f313978d = c4165a;
        this.f313979e = i15;
        this.f313980f = obj;
        this.f313981g = j14;
        this.f313982h = j15;
    }

    /* renamed from: a */
    public final long m242526a() {
        return this.f313983i.m108206o();
    }

    /* renamed from: c */
    public final long m242527c() {
        return this.f313982h - this.f313981g;
    }

    /* renamed from: d */
    public final Map<String, List<String>> m242528d() {
        return this.f313983i.m108208q();
    }

    /* renamed from: e */
    public final Uri m242529e() {
        return this.f313983i.m108207p();
    }
}
