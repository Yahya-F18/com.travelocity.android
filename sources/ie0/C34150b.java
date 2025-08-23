package ie0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ie0.InterfaceC34162n;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import we0.C79352d;

/* compiled from: ByteArrayLoader.java */
/* renamed from: ie0.b */
/* loaded from: classes17.dex */
public class C34150b<Data> implements InterfaceC34162n<byte[], Data> {

    /* renamed from: a */
    public final b<Data> f129677a;

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: ie0.b$a */
    public static class a implements InterfaceC34163o<byte[], ByteBuffer> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: ie0.b$a$a, reason: collision with other inner class name */
        public class C89796a implements b<ByteBuffer> {
            public C89796a() {
            }

            @Override // ie0.C34150b.b
            /* renamed from: a */
            public Class<ByteBuffer> mo101743a() {
                return ByteBuffer.class;
            }

            @Override // ie0.C34150b.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer mo101744b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<byte[], ByteBuffer> mo101740c(@NonNull C34166r c34166r) {
            return new C34150b(new C89796a());
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: ie0.b$b */
    public interface b<Data> {
        /* renamed from: a */
        Class<Data> mo101743a();

        /* renamed from: b */
        Data mo101744b(byte[] bArr);
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: ie0.b$d */
    public static class d implements InterfaceC34163o<byte[], InputStream> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: ie0.b$d$a */
        public class a implements b<InputStream> {
            public a() {
            }

            @Override // ie0.C34150b.b
            /* renamed from: a */
            public Class<InputStream> mo101743a() {
                return InputStream.class;
            }

            @Override // ie0.C34150b.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream mo101744b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<byte[], InputStream> mo101740c(@NonNull C34166r c34166r) {
            return new C34150b(new a());
        }
    }

    public C34150b(b<Data> bVar) {
        this.f129677a = bVar;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<Data> mo101736b(@NonNull byte[] bArr, int i14, int i15, @NonNull C8015g c8015g) {
        return new InterfaceC34162n.a<>(new C79352d(bArr), new c(bArr, this.f129677a));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull byte[] bArr) {
        return true;
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: ie0.b$c */
    public static class c<Data> implements InterfaceC8797d<Data> {

        /* renamed from: d */
        public final byte[] f129679d;

        /* renamed from: e */
        public final b<Data> f129680e;

        public c(byte[] bArr, b<Data> bVar) {
            this.f129679d = bArr;
            this.f129680e = bVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo35259a() {
            return this.f129680e.mo101743a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: b */
        public EnumC8009a mo35264b() {
            return EnumC8009a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        /* renamed from: c */
        public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super Data> aVar) {
            aVar.mo35270d(this.f129680e.mo101744b(this.f129679d));
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cleanup() {
        }
    }
}
