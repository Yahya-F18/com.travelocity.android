package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.squareup.picasso.AbstractC20387w;
import com.squareup.picasso.C20383s;
import java.io.IOException;

/* compiled from: MediaStoreRequestHandler.java */
/* renamed from: com.squareup.picasso.n */
/* loaded from: classes11.dex */
public class C20378n extends C20371g {

    /* renamed from: b */
    public static final String[] f69806b = {ListElement.JSON_PROPERTY_ORIENTATION};

    /* compiled from: MediaStoreRequestHandler.java */
    /* renamed from: com.squareup.picasso.n$a */
    public enum a {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);


        /* renamed from: d */
        public final int f69811d;

        /* renamed from: e */
        public final int f69812e;

        /* renamed from: f */
        public final int f69813f;

        a(int i14, int i15, int i16) {
            this.f69811d = i14;
            this.f69812e = i15;
            this.f69813f = i16;
        }
    }

    public C20378n(Context context) {
        super(context);
    }

    /* renamed from: k */
    public static int m59214k(ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, f69806b, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int i14 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i14;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (RuntimeException unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (Throwable th4) {
            if (cursorQuery == null) {
                throw th4;
            }
            cursorQuery.close();
            throw th4;
        }
    }

    /* renamed from: l */
    public static a m59215l(int i14, int i15) {
        a aVar = a.MICRO;
        if (i14 <= aVar.f69812e && i15 <= aVar.f69813f) {
            return aVar;
        }
        a aVar2 = a.MINI;
        return (i14 > aVar2.f69812e || i15 > aVar2.f69813f) ? a.FULL : aVar2;
    }

    @Override // com.squareup.picasso.C20371g, com.squareup.picasso.AbstractC20387w
    /* renamed from: c */
    public boolean mo59140c(C20385u c20385u) {
        Uri uri = c20385u.f69869d;
        return "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    @Override // com.squareup.picasso.C20371g, com.squareup.picasso.AbstractC20387w
    /* renamed from: f */
    public AbstractC20387w.a mo59141f(C20385u c20385u, int i14) throws IOException {
        C20385u c20385u2;
        Bitmap thumbnail;
        ContentResolver contentResolver = this.f69790a.getContentResolver();
        int iM59214k = m59214k(contentResolver, c20385u.f69869d);
        String type = contentResolver.getType(c20385u.f69869d);
        boolean z14 = type != null && type.startsWith("video/");
        if (c20385u.m59259c()) {
            a aVarM59215l = m59215l(c20385u.f69873h, c20385u.f69874i);
            if (!z14 && aVarM59215l == a.FULL) {
                return new AbstractC20387w.a(null, m59204j(c20385u), C20383s.e.DISK, iM59214k);
            }
            long id4 = ContentUris.parseId(c20385u.f69869d);
            BitmapFactory.Options optionsM59290d = AbstractC20387w.m59290d(c20385u);
            optionsM59290d.inJustDecodeBounds = true;
            c20385u2 = c20385u;
            AbstractC20387w.m59288a(c20385u.f69873h, c20385u.f69874i, aVarM59215l.f69812e, aVarM59215l.f69813f, optionsM59290d, c20385u2);
            if (z14) {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id4, aVarM59215l != a.FULL ? aVarM59215l.f69811d : 1, optionsM59290d);
            } else {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id4, aVarM59215l.f69811d, optionsM59290d);
            }
            if (thumbnail != null) {
                return new AbstractC20387w.a(thumbnail, null, C20383s.e.DISK, iM59214k);
            }
        } else {
            c20385u2 = c20385u;
        }
        return new AbstractC20387w.a(null, m59204j(c20385u2), C20383s.e.DISK, iM59214k);
    }
}
