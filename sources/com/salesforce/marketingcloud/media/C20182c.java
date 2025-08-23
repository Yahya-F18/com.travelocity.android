package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.collection.C1738a0;
import com.expedia.bookings.utils.Constants;
import p052c3.C7440a;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.c */
/* loaded from: classes11.dex */
public class C20182c {

    /* renamed from: a */
    private final C1738a0<String, b> f68904a;

    /* renamed from: com.salesforce.marketingcloud.media.c$a */
    public class a extends C1738a0<String, b> {
        public a(int i14) {
            super(i14);
        }

        @Override // androidx.collection.C1738a0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, b bVar) {
            return bVar.f68907b;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.media.c$b */
    public static final class b {

        /* renamed from: a */
        final Bitmap f68906a;

        /* renamed from: b */
        final int f68907b;

        public b(Bitmap bitmap, int i14) {
            this.f68906a = bitmap;
            this.f68907b = i14;
        }
    }

    public C20182c(Context context) {
        this.f68904a = new a(m58238a(context));
    }

    /* renamed from: a */
    private static int m58238a(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        return (int) ((((context.getApplicationInfo().flags & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass()) * 1048576) / 10);
    }

    /* renamed from: a */
    public void m58240a() {
        this.f68904a.evictAll();
    }

    /* renamed from: a */
    public Bitmap m58239a(String str) {
        b bVar = this.f68904a.get(str);
        if (bVar != null) {
            return bVar.f68906a;
        }
        return null;
    }

    /* renamed from: a */
    public void m58241a(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return;
        }
        int iM31262a = C7440a.m31262a(bitmap);
        int iMaxSize = this.f68904a.maxSize();
        C1738a0<String, b> c1738a0 = this.f68904a;
        if (iM31262a > iMaxSize) {
            c1738a0.remove(str);
        } else {
            c1738a0.put(str, new b(bitmap, iM31262a));
        }
    }
}
