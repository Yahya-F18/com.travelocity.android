package androidx.media3.datasource;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import p336j5.C36137f;

/* loaded from: classes.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {

    /* renamed from: g */
    public final int f23108g;

    /* renamed from: h */
    public final String f23109h;

    /* renamed from: i */
    public final Map<String, List<String>> f23110i;

    /* renamed from: j */
    public final byte[] f23111j;

    public HttpDataSource$InvalidResponseCodeException(int i14, String str, IOException iOException, Map<String, List<String>> map, C36137f c36137f, byte[] bArr) {
        super("Response code: " + i14, iOException, c36137f, 2004, 1);
        this.f23108g = i14;
        this.f23109h = str;
        this.f23110i = map;
        this.f23111j = bArr;
    }
}
