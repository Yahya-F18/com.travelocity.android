package p611t5;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.upstream.C4463c;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p611t5.InterfaceC71649a;

/* compiled from: FilteringManifestParser.java */
/* renamed from: t5.b */
/* loaded from: classes.dex */
public final class C71650b<T extends InterfaceC71649a<T>> implements C4463c.a<T> {

    /* renamed from: a */
    public final C4463c.a<? extends T> f287183a;

    /* renamed from: b */
    public final List<StreamKey> f287184b;

    public C71650b(C4463c.a<? extends T> aVar, List<StreamKey> list) {
        this.f287183a = aVar;
        this.f287184b = list;
    }

    @Override // androidx.media3.exoplayer.upstream.C4463c.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public T mo20454a(Uri uri, InputStream inputStream) throws IOException {
        T tMo20454a = this.f287183a.mo20454a(uri, inputStream);
        List<StreamKey> list = this.f287184b;
        return (list == null || list.isEmpty()) ? tMo20454a : (T) tMo20454a.mo20525a(this.f287184b);
    }
}
