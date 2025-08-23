package androidx.browser.browseractions;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p397l3.C42818a;
import p462o2.C56830d;

@Deprecated
/* loaded from: classes.dex */
public final class BrowserServiceFileProvider extends FileProvider {
    private static final String AUTHORITY_SUFFIX = ".image_provider";
    private static final String CLIP_DATA_LABEL = "image_provider_uris";
    private static final String CONTENT_SCHEME = "content";
    private static final String FILE_EXTENSION = ".png";
    private static final String FILE_SUB_DIR = "image_provider";
    private static final String FILE_SUB_DIR_NAME = "image_provider_images/";
    private static final String LAST_CLEANUP_TIME_KEY = "last_cleanup_time";
    private static final String TAG = "BrowserServiceFP";
    static Object sFileCleanupLock = new Object();

    /* renamed from: androidx.browser.browseractions.BrowserServiceFileProvider$a */
    public class RunnableC1724a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ ContentResolver f8467d;

        /* renamed from: e */
        public final /* synthetic */ Uri f8468e;

        /* renamed from: f */
        public final /* synthetic */ C56830d f8469f;

        public RunnableC1724a(ContentResolver contentResolver, Uri uri, C56830d c56830d) {
            this.f8467d = contentResolver;
            this.f8468e = uri;
            this.f8469f = c56830d;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f8467d.openFileDescriptor(this.f8468e, "r");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    this.f8469f.mo177237y(new FileNotFoundException());
                    return;
                }
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                if (bitmapDecodeFileDescriptor == null) {
                    this.f8469f.mo177237y(new IOException("File could not be decoded."));
                } else {
                    this.f8469f.mo177236x(bitmapDecodeFileDescriptor);
                }
            } catch (IOException e14) {
                this.f8469f.mo177237y(e14);
            }
        }
    }

    /* renamed from: androidx.browser.browseractions.BrowserServiceFileProvider$b */
    public static class AsyncTaskC1725b extends AsyncTask<Void, Void, Void> {

        /* renamed from: b */
        public static final long f8470b;

        /* renamed from: c */
        public static final long f8471c;

        /* renamed from: d */
        public static final long f8472d;

        /* renamed from: a */
        public final Context f8473a;

        static {
            TimeUnit timeUnit = TimeUnit.DAYS;
            f8470b = timeUnit.toMillis(7L);
            f8471c = timeUnit.toMillis(7L);
            f8472d = timeUnit.toMillis(1L);
        }

        public AsyncTaskC1725b(Context context) {
            this.f8473a = context.getApplicationContext();
        }

        /* renamed from: b */
        public static boolean m5932b(File file) {
            return file.getName().endsWith("..png");
        }

        /* renamed from: c */
        public static boolean m5933c(SharedPreferences sharedPreferences) {
            return System.currentTimeMillis() > sharedPreferences.getLong(BrowserServiceFileProvider.LAST_CLEANUP_TIME_KEY, System.currentTimeMillis()) + f8471c;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            SharedPreferences sharedPreferences = this.f8473a.getSharedPreferences(this.f8473a.getPackageName() + BrowserServiceFileProvider.AUTHORITY_SUFFIX, 0);
            if (!m5933c(sharedPreferences)) {
                return null;
            }
            synchronized (BrowserServiceFileProvider.sFileCleanupLock) {
                try {
                    File file = new File(this.f8473a.getFilesDir(), BrowserServiceFileProvider.FILE_SUB_DIR);
                    if (!file.exists()) {
                        return null;
                    }
                    File[] fileArrListFiles = file.listFiles();
                    long jCurrentTimeMillis = System.currentTimeMillis() - f8470b;
                    boolean z14 = true;
                    for (File file2 : fileArrListFiles) {
                        if (m5932b(file2) && file2.lastModified() < jCurrentTimeMillis && !file2.delete()) {
                            Log.e(BrowserServiceFileProvider.TAG, "Fail to delete image: " + file2.getAbsoluteFile());
                            z14 = false;
                        }
                    }
                    long jCurrentTimeMillis2 = z14 ? System.currentTimeMillis() : (System.currentTimeMillis() - f8471c) + f8472d;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putLong(BrowserServiceFileProvider.LAST_CLEANUP_TIME_KEY, jCurrentTimeMillis2);
                    editorEdit.apply();
                    return null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: androidx.browser.browseractions.BrowserServiceFileProvider$c */
    public static class AsyncTaskC1726c extends AsyncTask<String, Void, Void> {

        /* renamed from: a */
        public final Context f8474a;

        /* renamed from: b */
        public final String f8475b;

        /* renamed from: c */
        public final Bitmap f8476c;

        /* renamed from: d */
        public final Uri f8477d;

        /* renamed from: e */
        public final C56830d<Uri> f8478e;

        public AsyncTaskC1726c(Context context, String str, Bitmap bitmap, Uri uri, C56830d<Uri> c56830d) {
            this.f8474a = context.getApplicationContext();
            this.f8475b = str;
            this.f8476c = bitmap;
            this.f8477d = uri;
            this.f8478e = c56830d;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(String... strArr) {
            m5938d();
            return null;
        }

        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r24) {
            new AsyncTaskC1725b(this.f8474a).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }

        /* renamed from: c */
        public final void m5937c(File file) throws IOException {
            FileOutputStream fileOutputStreamM135043d;
            C42818a c42818a = new C42818a(file);
            try {
                fileOutputStreamM135043d = c42818a.m135043d();
            } catch (IOException e14) {
                e = e14;
                fileOutputStreamM135043d = null;
            }
            try {
                this.f8476c.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamM135043d);
                fileOutputStreamM135043d.close();
                c42818a.m135042b(fileOutputStreamM135043d);
                this.f8478e.mo177236x(this.f8477d);
            } catch (IOException e15) {
                e = e15;
                c42818a.m135041a(fileOutputStreamM135043d);
                this.f8478e.mo177237y(e);
            }
        }

        /* renamed from: d */
        public final void m5938d() {
            File file = new File(this.f8474a.getFilesDir(), BrowserServiceFileProvider.FILE_SUB_DIR);
            synchronized (BrowserServiceFileProvider.sFileCleanupLock) {
                try {
                    if (!file.exists() && !file.mkdir()) {
                        this.f8478e.mo177237y(new IOException("Could not create file directory."));
                        return;
                    }
                    File file2 = new File(file, this.f8475b + BrowserServiceFileProvider.FILE_EXTENSION);
                    if (file2.exists()) {
                        this.f8478e.mo177236x(this.f8477d);
                    } else {
                        m5937c(file2);
                    }
                    file2.setLastModified(System.currentTimeMillis());
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    private static Uri generateUri(Context context, String str) {
        return new Uri.Builder().scheme(CONTENT_SCHEME).authority(context.getPackageName() + AUTHORITY_SUFFIX).path(FILE_SUB_DIR_NAME + str + FILE_EXTENSION).build();
    }

    public static void grantReadPermission(@NonNull Intent intent, List<Uri> list, @NonNull Context context) {
        if (list == null || list.size() == 0) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        intent.addFlags(1);
        ClipData clipDataNewUri = ClipData.newUri(contentResolver, CLIP_DATA_LABEL, list.get(0));
        for (int i14 = 1; i14 < list.size(); i14++) {
            clipDataNewUri.addItem(new ClipData.Item(list.get(i14)));
        }
        intent.setClipData(clipDataNewUri);
    }

    @NonNull
    public static InterfaceFutureC19207o<Bitmap> loadBitmap(@NonNull ContentResolver contentResolver, @NonNull Uri uri) {
        C56830d c56830dM177256B = C56830d.m177256B();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new RunnableC1724a(contentResolver, uri, c56830dM177256B));
        return c56830dM177256B;
    }

    @NonNull
    public static C56830d<Uri> saveBitmap(@NonNull Context context, @NonNull Bitmap bitmap, @NonNull String str, int i14) {
        String str2 = str + "_" + Integer.toString(i14);
        Uri uriGenerateUri = generateUri(context, str2);
        C56830d<Uri> c56830dM177256B = C56830d.m177256B();
        new AsyncTaskC1726c(context, str2, bitmap, uriGenerateUri, c56830dM177256B).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        return c56830dM177256B;
    }
}
