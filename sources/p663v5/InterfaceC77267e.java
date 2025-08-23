package p663v5;

import java.util.NoSuchElementException;

/* compiled from: MediaChunkIterator.java */
/* renamed from: v5.e */
/* loaded from: classes.dex */
public interface InterfaceC77267e {

    /* renamed from: a */
    public static final InterfaceC77267e f313987a = new a();

    /* compiled from: MediaChunkIterator.java */
    /* renamed from: v5.e$a */
    public class a implements InterfaceC77267e {
        @Override // p663v5.InterfaceC77267e
        /* renamed from: a */
        public long mo177704a() {
            throw new NoSuchElementException();
        }

        @Override // p663v5.InterfaceC77267e
        /* renamed from: b */
        public long mo177705b() {
            throw new NoSuchElementException();
        }

        @Override // p663v5.InterfaceC77267e
        public boolean next() {
            return false;
        }
    }

    /* renamed from: a */
    long mo177704a();

    /* renamed from: b */
    long mo177705b();

    boolean next();
}
