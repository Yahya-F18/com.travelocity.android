package p336j5;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.C4176a;
import androidx.media3.datasource.InterfaceC4223a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: PriorityDataSource.java */
/* renamed from: j5.l */
/* loaded from: classes.dex */
public final class C36143l implements InterfaceC4223a {

    /* renamed from: a */
    public final InterfaceC4223a f138688a;

    /* renamed from: b */
    public final PriorityTaskManager f138689b;

    /* renamed from: c */
    public final int f138690c;

    public C36143l(InterfaceC4223a interfaceC4223a, PriorityTaskManager priorityTaskManager, int i14) {
        this.f138688a = (InterfaceC4223a) C4176a.m19074e(interfaceC4223a);
        this.f138689b = (PriorityTaskManager) C4176a.m19074e(priorityTaskManager);
        this.f138690c = i14;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        this.f138689b.m18858b(this.f138690c);
        return this.f138688a.mo19440a(c36137f);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: c */
    public Map<String, List<String>> mo19451c() {
        return this.f138688a.mo19451c();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws IOException {
        this.f138688a.close();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: d */
    public void mo19452d(InterfaceC36146o interfaceC36146o) {
        C4176a.m19074e(interfaceC36146o);
        this.f138688a.mo19452d(interfaceC36146o);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return this.f138688a.mo19441g();
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        this.f138689b.m18858b(this.f138690c);
        return this.f138688a.read(bArr, i14, i15);
    }
}
