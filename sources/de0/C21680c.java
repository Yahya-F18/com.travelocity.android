package de0;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.C8800g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ThumbFetcher.java */
/* renamed from: de0.c */
/* loaded from: classes17.dex */
public class C21680c implements InterfaceC8797d<InputStream> {

    /* renamed from: d */
    public final Uri f75013d;

    /* renamed from: e */
    public final C21682e f75014e;

    /* renamed from: f */
    public InputStream f75015f;

    /* compiled from: ThumbFetcher.java */
    /* renamed from: de0.c$a */
    public static class a implements InterfaceC21681d {

        /* renamed from: b */
        public static final String[] f75016b = {"_data"};

        /* renamed from: a */
        public final ContentResolver f75017a;

        public a(ContentResolver contentResolver) {
            this.f75017a = contentResolver;
        }

        @Override // de0.InterfaceC21681d
        /* renamed from: a */
        public Cursor mo63716a(Uri uri) {
            return this.f75017a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f75016b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: ThumbFetcher.java */
    /* renamed from: de0.c$b */
    public static class b implements InterfaceC21681d {

        /* renamed from: b */
        public static final String[] f75018b = {"_data"};

        /* renamed from: a */
        public final ContentResolver f75019a;

        public b(ContentResolver contentResolver) {
            this.f75019a = contentResolver;
        }

        @Override // de0.InterfaceC21681d
        /* renamed from: a */
        public Cursor mo63716a(Uri uri) {
            return this.f75019a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f75018b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public C21680c(Uri uri, C21682e c21682e) {
        this.f75013d = uri;
        this.f75014e = c21682e;
    }

    /* renamed from: d */
    public static C21680c m63712d(Context context, Uri uri, InterfaceC21681d interfaceC21681d) {
        return new C21680c(uri, new C21682e(ComponentCallbacks2C8780b.m35156c(context).m35170j().m35143g(), interfaceC21681d, ComponentCallbacks2C8780b.m35156c(context).m35165e(), context.getContentResolver()));
    }

    /* renamed from: e */
    public static C21680c m63713e(Context context, Uri uri) {
        return m63712d(context, uri, new a(context.getContentResolver()));
    }

    /* renamed from: f */
    public static C21680c m63714f(Context context, Uri uri) {
        return m63712d(context, uri, new b(context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo35259a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    @NonNull
    /* renamed from: b */
    public EnumC8009a mo35264b() {
        return EnumC8009a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    /* renamed from: c */
    public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamM63715g = m63715g();
            this.f75015f = inputStreamM63715g;
            aVar.mo35270d(inputStreamM63715g);
        } catch (FileNotFoundException e14) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e14);
            }
            aVar.mo35271e(e14);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    public void cleanup() throws IOException {
        InputStream inputStream = this.f75015f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: g */
    public final InputStream m63715g() throws Throwable {
        InputStream inputStreamM63720d = this.f75014e.m63720d(this.f75013d);
        int iM63717a = inputStreamM63720d != null ? this.f75014e.m63717a(this.f75013d) : -1;
        return iM63717a != -1 ? new C8800g(inputStreamM63720d, iM63717a) : inputStreamM63720d;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    public void cancel() {
    }
}
