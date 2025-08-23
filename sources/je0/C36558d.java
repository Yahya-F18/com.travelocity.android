package je0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import de0.C21679b;
import ie0.C34166r;
import ie0.InterfaceC34162n;
import ie0.InterfaceC34163o;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import we0.C79352d;

/* compiled from: QMediaStoreUriLoader.java */
/* renamed from: je0.d */
/* loaded from: classes17.dex */
public final class C36558d<DataT> implements InterfaceC34162n<Uri, DataT> {

    /* renamed from: a */
    public final Context f140209a;

    /* renamed from: b */
    public final InterfaceC34162n<File, DataT> f140210b;

    /* renamed from: c */
    public final InterfaceC34162n<Uri, DataT> f140211c;

    /* renamed from: d */
    public final Class<DataT> f140212d;

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: je0.d$a */
    public static abstract class a<DataT> implements InterfaceC34163o<Uri, DataT> {

        /* renamed from: a */
        public final Context f140213a;

        /* renamed from: b */
        public final Class<DataT> f140214b;

        public a(Context context, Class<DataT> cls) {
            this.f140213a = context;
            this.f140214b = cls;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public final InterfaceC34162n<Uri, DataT> mo101740c(@NonNull C34166r c34166r) {
            return new C36558d(this.f140213a, c34166r.m101806d(File.class, this.f140214b), c34166r.m101806d(Uri.class, this.f140214b), this.f140214b);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: je0.d$b */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: je0.d$c */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: je0.d$d */
    public static final class d<DataT> implements InterfaceC8797d<DataT> {

        /* renamed from: n */
        public static final String[] f140215n = {"_data"};

        /* renamed from: d */
        public final Context f140216d;

        /* renamed from: e */
        public final InterfaceC34162n<File, DataT> f140217e;

        /* renamed from: f */
        public final InterfaceC34162n<Uri, DataT> f140218f;

        /* renamed from: g */
        public final Uri f140219g;

        /* renamed from: h */
        public final int f140220h;

        /* renamed from: i */
        public final int f140221i;

        /* renamed from: j */
        public final C8015g f140222j;

        /* renamed from: k */
        public final Class<DataT> f140223k;

        /* renamed from: l */
        public volatile boolean f140224l;

        /* renamed from: m */
        public volatile InterfaceC8797d<DataT> f140225m;

        public d(Context context, InterfaceC34162n<File, DataT> interfaceC34162n, InterfaceC34162n<Uri, DataT> interfaceC34162n2, Uri uri, int i14, int i15, C8015g c8015g, Class<DataT> cls) {
            this.f140216d = context.getApplicationContext();
            this.f140217e = interfaceC34162n;
            this.f140218f = interfaceC34162n2;
            this.f140219g = uri;
            this.f140220h = i14;
            this.f140221i = i15;
            this.f140222j = c8015g;
            this.f140223k = cls;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: a */
        public Class<DataT> mo35259a() {
            return this.f140223k;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: b */
        public EnumC8009a mo35264b() {
            return EnumC8009a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        /* renamed from: c */
        public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super DataT> aVar) {
            try {
                InterfaceC8797d<DataT> interfaceC8797dM109200e = m109200e();
                if (interfaceC8797dM109200e == null) {
                    aVar.mo35271e(new IllegalArgumentException("Failed to build fetcher for: " + this.f140219g));
                    return;
                }
                this.f140225m = interfaceC8797dM109200e;
                if (this.f140224l) {
                    cancel();
                } else {
                    interfaceC8797dM109200e.mo35265c(enumC8785g, aVar);
                }
            } catch (FileNotFoundException e14) {
                aVar.mo35271e(e14);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cancel() {
            this.f140224l = true;
            InterfaceC8797d<DataT> interfaceC8797d = this.f140225m;
            if (interfaceC8797d != null) {
                interfaceC8797d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cleanup() {
            InterfaceC8797d<DataT> interfaceC8797d = this.f140225m;
            if (interfaceC8797d != null) {
                interfaceC8797d.cleanup();
            }
        }

        /* renamed from: d */
        public final InterfaceC34162n.a<DataT> m109199d() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f140217e.mo101736b(m109202g(this.f140219g), this.f140220h, this.f140221i, this.f140222j);
            }
            return this.f140218f.mo101736b(m109201f() ? MediaStore.setRequireOriginal(this.f140219g) : this.f140219g, this.f140220h, this.f140221i, this.f140222j);
        }

        /* renamed from: e */
        public final InterfaceC8797d<DataT> m109200e() throws FileNotFoundException {
            InterfaceC34162n.a<DataT> aVarM109199d = m109199d();
            if (aVarM109199d != null) {
                return aVarM109199d.f129727c;
            }
            return null;
        }

        /* renamed from: f */
        public final boolean m109201f() {
            return this.f140216d.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @NonNull
        /* renamed from: g */
        public final File m109202g(Uri uri) throws FileNotFoundException {
            try {
                Cursor cursorQuery = this.f140216d.getContentResolver().query(uri, f140215n, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } finally {
            }
        }
    }

    public C36558d(Context context, InterfaceC34162n<File, DataT> interfaceC34162n, InterfaceC34162n<Uri, DataT> interfaceC34162n2, Class<DataT> cls) {
        this.f140209a = context.getApplicationContext();
        this.f140210b = interfaceC34162n;
        this.f140211c = interfaceC34162n2;
        this.f140212d = cls;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<DataT> mo101736b(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        return new InterfaceC34162n.a<>(new C79352d(uri), new d(this.f140209a, this.f140210b, this.f140211c, uri, i14, i15, c8015g, this.f140212d));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Uri uri) {
        return C21679b.m63708b(uri);
    }
}
