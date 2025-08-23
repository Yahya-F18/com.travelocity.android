package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* compiled from: ImageDownload.java */
/* renamed from: com.google.firebase.messaging.g0 */
/* loaded from: classes10.dex */
public class C19357g0 implements Closeable {

    /* renamed from: d */
    public final URL f63975d;

    /* renamed from: e */
    public volatile Future<?> f63976e;

    /* renamed from: f */
    public Task<Bitmap> f63977f;

    public C19357g0(URL url) {
        this.f63975d = url;
    }

    /* renamed from: a */
    public static /* synthetic */ void m53483a(C19357g0 c19357g0, TaskCompletionSource taskCompletionSource) {
        c19357g0.getClass();
        try {
            taskCompletionSource.setResult(c19357g0.m53485b());
        } catch (Exception e14) {
            taskCompletionSource.setException(e14);
        }
    }

    /* renamed from: d */
    public static C19357g0 m53484d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new C19357g0(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    /* renamed from: b */
    public Bitmap m53485b() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.f63975d);
        }
        byte[] bArrM53486c = m53486c();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM53486c, 0, bArrM53486c.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.f63975d);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f63975d);
        }
        return bitmapDecodeByteArray;
    }

    /* renamed from: c */
    public final byte[] m53486c() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f63975d.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrM53433d = C19341b.m53433d(C19341b.m53431b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrM53433d.length + " bytes from " + this.f63975d);
            }
            if (bArrM53433d.length <= 1048576) {
                return bArrM53433d;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th4) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f63976e.cancel(true);
    }

    /* renamed from: e */
    public Task<Bitmap> m53487e() {
        return (Task) Preconditions.checkNotNull(this.f63977f);
    }

    /* renamed from: f */
    public void m53488f(ExecutorService executorService) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f63976e = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.f0
            @Override // java.lang.Runnable
            public final void run() {
                C19357g0.m53483a(this.f63969d, taskCompletionSource);
            }
        });
        this.f63977f = taskCompletionSource.getTask();
    }
}
