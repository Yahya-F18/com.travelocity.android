package er3;

import java.io.IOException;
import java.util.List;
import okio.BufferedSource;

/* compiled from: PushObserver.java */
/* renamed from: er3.m */
/* loaded from: classes11.dex */
public interface InterfaceC25567m {

    /* renamed from: a */
    public static final InterfaceC25567m f92380a = new a();

    /* renamed from: a */
    void mo76021a(int i14, EnumC25555a enumC25555a);

    boolean onData(int i14, BufferedSource bufferedSource, int i15, boolean z14) throws IOException;

    boolean onHeaders(int i14, List<C25560f> list, boolean z14);

    boolean onRequest(int i14, List<C25560f> list);

    /* compiled from: PushObserver.java */
    /* renamed from: er3.m$a */
    public static class a implements InterfaceC25567m {
        @Override // er3.InterfaceC25567m
        public boolean onData(int i14, BufferedSource bufferedSource, int i15, boolean z14) throws IOException {
            bufferedSource.skip(i15);
            return true;
        }

        @Override // er3.InterfaceC25567m
        public boolean onHeaders(int i14, List<C25560f> list, boolean z14) {
            return true;
        }

        @Override // er3.InterfaceC25567m
        public boolean onRequest(int i14, List<C25560f> list) {
            return true;
        }

        @Override // er3.InterfaceC25567m
        /* renamed from: a */
        public void mo76021a(int i14, EnumC25555a enumC25555a) {
        }
    }
}
