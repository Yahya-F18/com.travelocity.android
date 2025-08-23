package androidx.media3.datasource;

import com.google.android.gms.location.GeofenceStatusCodes;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import mm3.C52594c;
import p336j5.C36137f;

/* loaded from: classes.dex */
public class HttpDataSource$HttpDataSourceException extends DataSourceException {

    /* renamed from: e */
    public final C36137f f23105e;

    /* renamed from: f */
    public final int f23106f;

    public HttpDataSource$HttpDataSourceException(C36137f c36137f, int i14, int i15) {
        super(m19448b(i14, i15));
        this.f23105e = c36137f;
        this.f23106f = i15;
    }

    /* renamed from: b */
    public static int m19448b(int i14, int i15) {
        if (i14 == 2000 && i15 == 1) {
            return 2001;
        }
        return i14;
    }

    /* renamed from: c */
    public static HttpDataSource$HttpDataSourceException m19449c(final IOException iOException, final C36137f c36137f, int i14) {
        String message = iOException.getMessage();
        int i15 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION : (message == null || !C52594c.m165221e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i15 == 2007 ? new HttpDataSource$HttpDataSourceException(iOException, c36137f) { // from class: androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException
        } : new HttpDataSource$HttpDataSourceException(iOException, c36137f, i15, i14);
    }

    public HttpDataSource$HttpDataSourceException(String str, C36137f c36137f, int i14, int i15) {
        super(str, m19448b(i14, i15));
        this.f23105e = c36137f;
        this.f23106f = i15;
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, C36137f c36137f, int i14, int i15) {
        super(iOException, m19448b(i14, i15));
        this.f23105e = c36137f;
        this.f23106f = i15;
    }

    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, C36137f c36137f, int i14, int i15) {
        super(str, iOException, m19448b(i14, i15));
        this.f23105e = c36137f;
        this.f23106f = i15;
    }
}
