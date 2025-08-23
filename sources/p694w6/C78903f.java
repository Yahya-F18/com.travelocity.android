package p694w6;

import androidx.media3.common.util.C4176a;
import java.util.Collections;
import java.util.List;
import p261g5.C28880a;
import p664v6.InterfaceC77302k;

/* compiled from: CeaSubtitle.java */
/* renamed from: w6.f */
/* loaded from: classes12.dex */
public final class C78903f implements InterfaceC77302k {

    /* renamed from: d */
    public final List<C28880a> f323819d;

    public C78903f(List<C28880a> list) {
        this.f323819d = list;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: a */
    public long mo27188a(int i14) {
        C4176a.m19070a(i14 == 0);
        return 0L;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: b */
    public int mo27189b() {
        return 1;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: i */
    public int mo27190i(long j14) {
        return j14 < 0 ? 0 : -1;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: k */
    public List<C28880a> mo27191k(long j14) {
        return j14 >= 0 ? this.f323819d : Collections.EMPTY_LIST;
    }
}
