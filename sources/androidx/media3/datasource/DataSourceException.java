package androidx.media3.datasource;

import java.io.IOException;

/* loaded from: classes.dex */
public class DataSourceException extends IOException {

    /* renamed from: d */
    public final int f23099d;

    public DataSourceException(int i14) {
        this.f23099d = i14;
    }

    /* renamed from: a */
    public static boolean m19442a(IOException iOException) {
        for (IOException cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f23099d == 2008) {
                return true;
            }
        }
        return false;
    }

    public DataSourceException(Throwable th4, int i14) {
        super(th4);
        this.f23099d = i14;
    }

    public DataSourceException(String str, int i14) {
        super(str);
        this.f23099d = i14;
    }

    public DataSourceException(String str, Throwable th4, int i14) {
        super(str, th4);
        this.f23099d = i14;
    }
}
