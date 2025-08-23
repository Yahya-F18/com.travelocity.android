package androidx.media3.exoplayer.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p336j5.C36137f;

/* loaded from: classes.dex */
public final class MediaDrmCallbackException extends IOException {

    /* renamed from: d */
    public final C36137f f23693d;

    /* renamed from: e */
    public final Uri f23694e;

    /* renamed from: f */
    public final Map<String, List<String>> f23695f;

    /* renamed from: g */
    public final long f23696g;

    public MediaDrmCallbackException(C36137f c36137f, Uri uri, Map<String, List<String>> map, long j14, Throwable th4) {
        super(th4);
        this.f23693d = c36137f;
        this.f23694e = uri;
        this.f23695f = map;
        this.f23696g = j14;
    }
}
