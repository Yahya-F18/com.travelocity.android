package ie0;

import android.util.Base64;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ie0.InterfaceC34162n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import we0.C79352d;

/* compiled from: DataUrlLoader.java */
/* renamed from: ie0.e */
/* loaded from: classes17.dex */
public final class C34153e<Model, Data> implements InterfaceC34162n<Model, Data> {

    /* renamed from: a */
    public final a<Data> f129683a;

    /* compiled from: DataUrlLoader.java */
    /* renamed from: ie0.e$a */
    public interface a<Data> {
        /* renamed from: a */
        Class<Data> mo101750a();

        /* renamed from: b */
        void mo101751b(Data data) throws IOException;

        /* renamed from: c */
        Data mo101752c(String str) throws IllegalArgumentException;
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: ie0.e$c */
    public static final class c<Model> implements InterfaceC34163o<Model, InputStream> {

        /* renamed from: a */
        public final a<InputStream> f129687a = new a();

        /* compiled from: DataUrlLoader.java */
        /* renamed from: ie0.e$c$a */
        public class a implements a<InputStream> {
            public a() {
            }

            @Override // ie0.C34153e.a
            /* renamed from: a */
            public Class<InputStream> mo101750a() {
                return InputStream.class;
            }

            @Override // ie0.C34153e.a
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo101751b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // ie0.C34153e.a
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream mo101752c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Model, InputStream> mo101740c(@NonNull C34166r c34166r) {
            return new C34153e(this.f129687a);
        }
    }

    public C34153e(a<Data> aVar) {
        this.f129683a = aVar;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: a */
    public boolean mo101735a(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: b */
    public InterfaceC34162n.a<Data> mo101736b(@NonNull Model model, int i14, int i15, @NonNull C8015g c8015g) {
        return new InterfaceC34162n.a<>(new C79352d(model), new b(model.toString(), this.f129683a));
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: ie0.e$b */
    public static final class b<Data> implements InterfaceC8797d<Data> {

        /* renamed from: d */
        public final String f129684d;

        /* renamed from: e */
        public final a<Data> f129685e;

        /* renamed from: f */
        public Data f129686f;

        public b(String str, a<Data> aVar) {
            this.f129684d = str;
            this.f129685e = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo35259a() {
            return this.f129685e.mo101750a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: b */
        public EnumC8009a mo35264b() {
            return EnumC8009a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        /* renamed from: c */
        public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super Data> aVar) {
            try {
                Data dataMo101752c = this.f129685e.mo101752c(this.f129684d);
                this.f129686f = dataMo101752c;
                aVar.mo35270d(dataMo101752c);
            } catch (IllegalArgumentException e14) {
                aVar.mo35271e(e14);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cleanup() {
            try {
                this.f129685e.mo101751b(this.f129686f);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cancel() {
        }
    }
}
