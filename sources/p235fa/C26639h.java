package p235fa;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.C8628l0;
import com.airbnb.lottie.C8640s;
import io.ably.lib.http.HttpConstants;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import p315ia.C33940d;

/* compiled from: NetworkFetcher.java */
/* renamed from: fa.h */
/* loaded from: classes12.dex */
public class C26639h {

    /* renamed from: a */
    public final C26638g f97159a;

    /* renamed from: b */
    @NonNull
    public final InterfaceC26637f f97160b;

    public C26639h(C26638g c26638g, @NonNull InterfaceC26637f interfaceC26637f) {
        this.f97159a = c26638g;
        this.f97160b = interfaceC26637f;
    }

    /* renamed from: a */
    public final C8619h m78995a(Context context, @NonNull String str, String str2) {
        C26638g c26638g;
        Pair<EnumC26634c, InputStream> pairM78990a;
        if (str2 == null || (c26638g = this.f97159a) == null || (pairM78990a = c26638g.m78990a(str)) == null) {
            return null;
        }
        EnumC26634c enumC26634c = (EnumC26634c) pairM78990a.first;
        InputStream inputStream = (InputStream) pairM78990a.second;
        C8628l0<C8619h> c8628l0M34896E = enumC26634c == EnumC26634c.ZIP ? C8640s.m34896E(context, new ZipInputStream(inputStream), str2) : C8640s.m34918q(inputStream, str2);
        if (c8628l0M34896E.m34874b() != null) {
            return c8628l0M34896E.m34874b();
        }
        return null;
    }

    @NonNull
    /* renamed from: b */
    public final C8628l0<C8619h> m78996b(Context context, @NonNull String str, String str2) throws IOException {
        C8628l0<C8619h> c8628l0;
        C33940d.m100964a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC26635d interfaceC26635dMo78986a = this.f97160b.mo78986a(str);
                if (interfaceC26635dMo78986a.isSuccessful()) {
                    c8628l0 = m78998d(context, str, interfaceC26635dMo78986a.mo78984j0(), interfaceC26635dMo78986a.mo78983g0(), str2);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Completed fetch from network. Success: ");
                    sb4.append(c8628l0.m34874b() != null);
                    C33940d.m100964a(sb4.toString());
                } else {
                    c8628l0 = new C8628l0<>(new IllegalArgumentException(interfaceC26635dMo78986a.mo78985n()));
                }
                try {
                    interfaceC26635dMo78986a.close();
                    return c8628l0;
                } catch (IOException e14) {
                    C33940d.m100967d("LottieFetchResult close failed ", e14);
                    return c8628l0;
                }
            } catch (Exception e15) {
                C8628l0<C8619h> c8628l02 = new C8628l0<>(e15);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e16) {
                        C33940d.m100967d("LottieFetchResult close failed ", e16);
                    }
                }
                return c8628l02;
            }
        } catch (Throwable th4) {
            if (0 == 0) {
                throw th4;
            }
            try {
                closeable.close();
                throw th4;
            } catch (IOException e17) {
                C33940d.m100967d("LottieFetchResult close failed ", e17);
                throw th4;
            }
        }
    }

    @NonNull
    /* renamed from: c */
    public C8628l0<C8619h> m78997c(Context context, @NonNull String str, String str2) {
        C8619h c8619hM78995a = m78995a(context, str, str2);
        if (c8619hM78995a != null) {
            return new C8628l0<>(c8619hM78995a);
        }
        C33940d.m100964a("Animation for " + str + " not found in cache. Fetching from network.");
        return m78996b(context, str, str2);
    }

    @NonNull
    /* renamed from: d */
    public final C8628l0<C8619h> m78998d(Context context, @NonNull String str, @NonNull InputStream inputStream, String str2, String str3) throws IOException {
        C8628l0<C8619h> c8628l0M79000f;
        EnumC26634c enumC26634c;
        C26638g c26638g;
        if (str2 == null) {
            str2 = HttpConstants.ContentTypes.JSON;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            C33940d.m100964a("Handling zip response.");
            EnumC26634c enumC26634c2 = EnumC26634c.ZIP;
            c8628l0M79000f = m79000f(context, str, inputStream, str3);
            enumC26634c = enumC26634c2;
        } else {
            C33940d.m100964a("Received json response.");
            enumC26634c = EnumC26634c.JSON;
            c8628l0M79000f = m78999e(str, inputStream, str3);
        }
        if (str3 != null && c8628l0M79000f.m34874b() != null && (c26638g = this.f97159a) != null) {
            c26638g.m78993e(str, enumC26634c);
        }
        return c8628l0M79000f;
    }

    @NonNull
    /* renamed from: e */
    public final C8628l0<C8619h> m78999e(@NonNull String str, @NonNull InputStream inputStream, String str2) throws IOException {
        C26638g c26638g;
        return (str2 == null || (c26638g = this.f97159a) == null) ? C8640s.m34918q(inputStream, null) : C8640s.m34918q(new FileInputStream(c26638g.m78994f(str, inputStream, EnumC26634c.JSON).getAbsolutePath()), str);
    }

    @NonNull
    /* renamed from: f */
    public final C8628l0<C8619h> m79000f(Context context, @NonNull String str, @NonNull InputStream inputStream, String str2) throws IOException {
        C26638g c26638g;
        return (str2 == null || (c26638g = this.f97159a) == null) ? C8640s.m34896E(context, new ZipInputStream(inputStream), null) : C8640s.m34896E(context, new ZipInputStream(new FileInputStream(c26638g.m78994f(str, inputStream, EnumC26634c.ZIP))), str);
    }
}
