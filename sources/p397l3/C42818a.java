package p397l3;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.SyncFailedException;

/* compiled from: AtomicFile.java */
/* renamed from: l3.a */
/* loaded from: classes.dex */
public class C42818a {

    /* renamed from: a */
    public final File f170654a;

    /* renamed from: b */
    public final File f170655b;

    /* renamed from: c */
    public final File f170656c;

    public C42818a(@NonNull File file) {
        this.f170654a = file;
        this.f170655b = new File(file.getPath() + ".new");
        this.f170656c = new File(file.getPath() + ".bak");
    }

    /* renamed from: c */
    public static void m135039c(@NonNull File file, @NonNull File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    /* renamed from: e */
    public static boolean m135040e(@NonNull FileOutputStream fileOutputStream) throws SyncFailedException {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m135041a(FileOutputStream fileOutputStream) throws IOException {
        if (fileOutputStream == null) {
            return;
        }
        if (!m135040e(fileOutputStream)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e14) {
            Log.e("AtomicFile", "Failed to close file output stream", e14);
        }
        if (this.f170655b.delete()) {
            return;
        }
        Log.e("AtomicFile", "Failed to delete new file " + this.f170655b);
    }

    /* renamed from: b */
    public void m135042b(FileOutputStream fileOutputStream) throws IOException {
        if (fileOutputStream == null) {
            return;
        }
        if (!m135040e(fileOutputStream)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e14) {
            Log.e("AtomicFile", "Failed to close file output stream", e14);
        }
        m135039c(this.f170655b, this.f170654a);
    }

    @NonNull
    /* renamed from: d */
    public FileOutputStream m135043d() throws IOException {
        if (this.f170656c.exists()) {
            m135039c(this.f170656c, this.f170654a);
        }
        try {
            return new FileOutputStream(this.f170655b);
        } catch (FileNotFoundException unused) {
            if (!this.f170655b.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + this.f170655b);
            }
            try {
                return new FileOutputStream(this.f170655b);
            } catch (FileNotFoundException e14) {
                throw new IOException("Failed to create new file " + this.f170655b, e14);
            }
        }
    }
}
