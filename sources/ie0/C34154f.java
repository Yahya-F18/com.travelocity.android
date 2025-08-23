package ie0;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ie0.InterfaceC34162n;
import java.io.IOException;
import java.io.InputStream;
import ne0.C54982b;
import ne0.C54985e;
import we0.C79352d;

/* compiled from: DirectResourceLoader.java */
/* renamed from: ie0.f */
/* loaded from: classes17.dex */
public final class C34154f<DataT> implements InterfaceC34162n<Integer, DataT> {

    /* renamed from: a */
    public final Context f129689a;

    /* renamed from: b */
    public final e<DataT> f129690b;

    /* compiled from: DirectResourceLoader.java */
    /* renamed from: ie0.f$a */
    public static final class a implements InterfaceC34163o<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* renamed from: a */
        public final Context f129691a;

        public a(Context context) {
            this.f129691a = context;
        }

        @Override // ie0.C34154f.e
        /* renamed from: a */
        public Class<AssetFileDescriptor> mo101760a() {
            return AssetFileDescriptor.class;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Integer, AssetFileDescriptor> mo101740c(@NonNull C34166r c34166r) {
            return new C34154f(this.f129691a, this);
        }

        @Override // ie0.C34154f.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo101761b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // ie0.C34154f.e
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor mo101762d(Resources.Theme theme, Resources resources, int i14) {
            return resources.openRawResourceFd(i14);
        }
    }

    /* compiled from: DirectResourceLoader.java */
    /* renamed from: ie0.f$c */
    public static final class c implements InterfaceC34163o<Integer, InputStream>, e<InputStream> {

        /* renamed from: a */
        public final Context f129693a;

        public c(Context context) {
            this.f129693a = context;
        }

        @Override // ie0.C34154f.e
        /* renamed from: a */
        public Class<InputStream> mo101760a() {
            return InputStream.class;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Integer, InputStream> mo101740c(@NonNull C34166r c34166r) {
            return new C34154f(this.f129693a, this);
        }

        @Override // ie0.C34154f.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo101761b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // ie0.C34154f.e
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public InputStream mo101762d(Resources.Theme theme, Resources resources, int i14) {
            return resources.openRawResource(i14);
        }
    }

    /* compiled from: DirectResourceLoader.java */
    /* renamed from: ie0.f$e */
    public interface e<DataT> {
        /* renamed from: a */
        Class<DataT> mo101760a();

        /* renamed from: b */
        void mo101761b(DataT datat) throws IOException;

        /* renamed from: d */
        DataT mo101762d(Resources.Theme theme, Resources resources, int i14);
    }

    public C34154f(Context context, e<DataT> eVar) {
        this.f129689a = context.getApplicationContext();
        this.f129690b = eVar;
    }

    /* renamed from: c */
    public static InterfaceC34163o<Integer, AssetFileDescriptor> m101755c(Context context) {
        return new a(context);
    }

    /* renamed from: e */
    public static InterfaceC34163o<Integer, Drawable> m101756e(Context context) {
        return new b(context);
    }

    /* renamed from: g */
    public static InterfaceC34163o<Integer, InputStream> m101757g(Context context) {
        return new c(context);
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<DataT> mo101736b(@NonNull Integer num, int i14, int i15, @NonNull C8015g c8015g) {
        Resources.Theme theme = (Resources.Theme) c8015g.m33020c(C54985e.f217524b);
        return new InterfaceC34162n.a<>(new C79352d(num), new d(theme, theme != null ? theme.getResources() : this.f129689a.getResources(), this.f129690b, num.intValue()));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Integer num) {
        return true;
    }

    /* compiled from: DirectResourceLoader.java */
    /* renamed from: ie0.f$d */
    public static final class d<DataT> implements InterfaceC8797d<DataT> {

        /* renamed from: d */
        public final Resources.Theme f129694d;

        /* renamed from: e */
        public final Resources f129695e;

        /* renamed from: f */
        public final e<DataT> f129696f;

        /* renamed from: g */
        public final int f129697g;

        /* renamed from: h */
        public DataT f129698h;

        public d(Resources.Theme theme, Resources resources, e<DataT> eVar, int i14) {
            this.f129694d = theme;
            this.f129695e = resources;
            this.f129696f = eVar;
            this.f129697g = i14;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: a */
        public Class<DataT> mo35259a() {
            return this.f129696f.mo101760a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: b */
        public EnumC8009a mo35264b() {
            return EnumC8009a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [DataT, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        /* renamed from: c */
        public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super DataT> aVar) {
            try {
                DataT datatMo101762d = this.f129696f.mo101762d(this.f129694d, this.f129695e, this.f129697g);
                this.f129698h = datatMo101762d;
                aVar.mo35270d(datatMo101762d);
            } catch (Resources.NotFoundException e14) {
                aVar.mo35271e(e14);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cleanup() {
            DataT datat = this.f129698h;
            if (datat != null) {
                try {
                    this.f129696f.mo101761b(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cancel() {
        }
    }

    /* compiled from: DirectResourceLoader.java */
    /* renamed from: ie0.f$b */
    public static final class b implements InterfaceC34163o<Integer, Drawable>, e<Drawable> {

        /* renamed from: a */
        public final Context f129692a;

        public b(Context context) {
            this.f129692a = context;
        }

        @Override // ie0.C34154f.e
        /* renamed from: a */
        public Class<Drawable> mo101760a() {
            return Drawable.class;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Integer, Drawable> mo101740c(@NonNull C34166r c34166r) {
            return new C34154f(this.f129692a, this);
        }

        @Override // ie0.C34154f.e
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Drawable mo101762d(Resources.Theme theme, Resources resources, int i14) {
            return C54982b.m171133a(this.f129692a, i14, theme);
        }

        @Override // ie0.C34154f.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo101761b(Drawable drawable) throws IOException {
        }
    }
}
