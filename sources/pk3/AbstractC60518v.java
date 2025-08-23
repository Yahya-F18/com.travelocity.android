package pk3;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import xk3.InterfaceC83159d;

/* compiled from: TransportRuntimeComponent.java */
/* renamed from: pk3.v */
/* loaded from: classes10.dex */
public abstract class AbstractC60518v implements Closeable {

    /* compiled from: TransportRuntimeComponent.java */
    /* renamed from: pk3.v$a */
    public interface a {
        /* renamed from: a */
        a mo189028a(Context context);

        AbstractC60518v build();
    }

    /* renamed from: a */
    public abstract InterfaceC83159d mo189030a();

    /* renamed from: b */
    public abstract C60517u mo189031b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo189030a().close();
    }
}
