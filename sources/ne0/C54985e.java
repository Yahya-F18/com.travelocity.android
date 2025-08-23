package ne0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import ce0.C8014f;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import java.util.List;
import xe0.C82587k;

/* compiled from: ResourceDrawableDecoder.java */
/* renamed from: ne0.e */
/* loaded from: classes17.dex */
public class C54985e implements InterfaceC8017i<Uri, Drawable> {

    /* renamed from: b */
    public static final C8014f<Resources.Theme> f217524b = C8014f.m33013e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* renamed from: a */
    public final Context f217525a;

    public C54985e(Context context) {
        this.f217525a = context.getApplicationContext();
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Drawable> mo33024a(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextM171141d = m171141d(uri, authority);
            int iM171144g = m171144g(contextM171141d, uri);
            Resources.Theme theme = ((String) C82587k.m260876d(authority)).equals(this.f217525a.getPackageName()) ? (Resources.Theme) c8015g.m33020c(f217524b) : null;
            return C54984d.m171139d(theme == null ? C54982b.m171134b(this.f217525a, contextM171141d, iM171144g) : C54982b.m171133a(this.f217525a, iM171144g, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    @NonNull
    /* renamed from: d */
    public final Context m171141d(Uri uri, @NonNull String str) {
        if (str.equals(this.f217525a.getPackageName())) {
            return this.f217525a;
        }
        try {
            return this.f217525a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e14) {
            if (str.contains(this.f217525a.getPackageName())) {
                return this.f217525a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e14);
        }
    }

    /* renamed from: e */
    public final int m171142e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e14) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e14);
        }
    }

    /* renamed from: f */
    public final int m171143f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    /* renamed from: g */
    public final int m171144g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m171143f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m171142e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull Uri uri, @NonNull C8015g c8015g) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}
