package ie0;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ie0.InterfaceC34162n;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import we0.C79352d;

/* compiled from: FileLoader.java */
/* renamed from: ie0.g */
/* loaded from: classes17.dex */
public class C34155g<Data> implements InterfaceC34162n<File, Data> {

    /* renamed from: a */
    public final d<Data> f129699a;

    /* compiled from: FileLoader.java */
    /* renamed from: ie0.g$a */
    public static class a<Data> implements InterfaceC34163o<File, Data> {

        /* renamed from: a */
        public final d<Data> f129700a;

        public a(d<Data> dVar) {
            this.f129700a = dVar;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public final InterfaceC34162n<File, Data> mo101740c(@NonNull C34166r c34166r) {
            return new C34155g(this.f129700a);
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: ie0.g$b */
    public static class b extends a<ParcelFileDescriptor> {

        /* compiled from: FileLoader.java */
        /* renamed from: ie0.g$b$a */
        public class a implements d<ParcelFileDescriptor> {
            @Override // ie0.C34155g.d
            /* renamed from: a */
            public Class<ParcelFileDescriptor> mo101771a() {
                return ParcelFileDescriptor.class;
            }

            @Override // ie0.C34155g.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo101772b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // ie0.C34155g.d
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor mo101773c(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: ie0.g$d */
    public interface d<Data> {
        /* renamed from: a */
        Class<Data> mo101771a();

        /* renamed from: b */
        void mo101772b(Data data) throws IOException;

        /* renamed from: c */
        Data mo101773c(File file) throws FileNotFoundException;
    }

    /* compiled from: FileLoader.java */
    /* renamed from: ie0.g$e */
    public static class e extends a<InputStream> {

        /* compiled from: FileLoader.java */
        /* renamed from: ie0.g$e$a */
        public class a implements d<InputStream> {
            @Override // ie0.C34155g.d
            /* renamed from: a */
            public Class<InputStream> mo101771a() {
                return InputStream.class;
            }

            @Override // ie0.C34155g.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo101772b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // ie0.C34155g.d
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream mo101773c(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public C34155g(d<Data> dVar) {
        this.f129699a = dVar;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<Data> mo101736b(@NonNull File file, int i14, int i15, @NonNull C8015g c8015g) {
        return new InterfaceC34162n.a<>(new C79352d(file), new c(file, this.f129699a));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull File file) {
        return true;
    }

    /* compiled from: FileLoader.java */
    /* renamed from: ie0.g$c */
    public static final class c<Data> implements InterfaceC8797d<Data> {

        /* renamed from: d */
        public final File f129701d;

        /* renamed from: e */
        public final d<Data> f129702e;

        /* renamed from: f */
        public Data f129703f;

        public c(File file, d<Data> dVar) {
            this.f129701d = file;
            this.f129702e = dVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo35259a() {
            return this.f129702e.mo101771a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: b */
        public EnumC8009a mo35264b() {
            return EnumC8009a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        /* renamed from: c */
        public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super Data> aVar) {
            try {
                Data dataMo101773c = this.f129702e.mo101773c(this.f129701d);
                this.f129703f = dataMo101773c;
                aVar.mo35270d(dataMo101773c);
            } catch (FileNotFoundException e14) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e14);
                }
                aVar.mo35271e(e14);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cleanup() {
            Data data = this.f129703f;
            if (data != null) {
                try {
                    this.f129702e.mo101772b(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cancel() {
        }
    }
}
