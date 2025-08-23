package ie0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import de0.C21679b;
import ie0.InterfaceC34162n;
import java.io.File;
import java.io.FileNotFoundException;
import we0.C79352d;

/* compiled from: MediaStoreFileLoader.java */
/* renamed from: ie0.k */
/* loaded from: classes17.dex */
public final class C34159k implements InterfaceC34162n<Uri, File> {

    /* renamed from: a */
    public final Context f129714a;

    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: ie0.k$a */
    public static final class a implements InterfaceC34163o<Uri, File> {

        /* renamed from: a */
        public final Context f129715a;

        public a(Context context) {
            this.f129715a = context;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, File> mo101740c(C34166r c34166r) {
            return new C34159k(this.f129715a);
        }
    }

    public C34159k(Context context) {
        this.f129714a = context;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<File> mo101736b(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        return new InterfaceC34162n.a<>(new C79352d(uri), new b(this.f129714a, uri));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Uri uri) {
        return C21679b.m63708b(uri);
    }

    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: ie0.k$b */
    public static class b implements InterfaceC8797d<File> {

        /* renamed from: f */
        public static final String[] f129716f = {"_data"};

        /* renamed from: d */
        public final Context f129717d;

        /* renamed from: e */
        public final Uri f129718e;

        public b(Context context, Uri uri) {
            this.f129717d = context;
            this.f129718e = uri;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: a */
        public Class<File> mo35259a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: b */
        public EnumC8009a mo35264b() {
            return EnumC8009a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        /* renamed from: c */
        public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super File> aVar) {
            Cursor cursorQuery = this.f129717d.getContentResolver().query(this.f129718e, f129716f, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th4) {
                    cursorQuery.close();
                    throw th4;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.mo35270d(new File(string));
                return;
            }
            aVar.mo35271e(new FileNotFoundException("Failed to find file path for: " + this.f129718e));
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cleanup() {
        }
    }
}
