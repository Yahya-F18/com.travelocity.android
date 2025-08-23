package un3;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.nio.charset.Charset;
import mk3.C52410c;
import mk3.InterfaceC52415h;
import mk3.InterfaceC52417j;
import nk3.C55380a;
import nn3.AbstractC55686c0;
import nn3.C55713p0;
import pk3.C60517u;
import qn3.AbstractC62696f0;
import rn3.C65744j;
import vn3.InterfaceC78121j;

/* compiled from: DataTransportCrashlyticsReportSender.java */
/* renamed from: un3.b */
/* loaded from: classes10.dex */
public class C76101b {

    /* renamed from: c */
    public static final C65744j f308513c = new C65744j();

    /* renamed from: d */
    public static final String f308514d = m238238d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* renamed from: e */
    public static final String f308515e = m238238d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* renamed from: f */
    public static final InterfaceC52415h<AbstractC62696f0, byte[]> f308516f = new InterfaceC52415h() { // from class: un3.a
        @Override // mk3.InterfaceC52415h
        public final Object apply(Object obj) {
            return C76101b.f308513c.m206078M((AbstractC62696f0) obj).getBytes(Charset.forName("UTF-8"));
        }
    };

    /* renamed from: a */
    public final C76104e f308517a;

    /* renamed from: b */
    public final InterfaceC52415h<AbstractC62696f0, byte[]> f308518b;

    public C76101b(C76104e c76104e, InterfaceC52415h<AbstractC62696f0, byte[]> interfaceC52415h) {
        this.f308517a = c76104e;
        this.f308518b = interfaceC52415h;
    }

    /* renamed from: b */
    public static C76101b m238237b(Context context, InterfaceC78121j interfaceC78121j, C55713p0 c55713p0) {
        C60517u.m189062f(context);
        InterfaceC52417j interfaceC52417jM189066h = C60517u.m189060c().m189066h(new C55380a(f308514d, f308515e));
        C52410c c52410cM164858b = C52410c.m164858b(TypeaheadConstants.RESPONSE_FORMAT);
        InterfaceC52415h<AbstractC62696f0, byte[]> interfaceC52415h = f308516f;
        return new C76101b(new C76104e(interfaceC52417jM189066h.mo164866a("FIREBASE_CRASHLYTICS_REPORT", AbstractC62696f0.class, c52410cM164858b, interfaceC52415h), interfaceC78121j.mo245428a(), c55713p0), interfaceC52415h);
    }

    /* renamed from: d */
    public static String m238238d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb4 = new StringBuilder(str.length() + str2.length());
        for (int i14 = 0; i14 < str.length(); i14++) {
            sb4.append(str.charAt(i14));
            if (str2.length() > i14) {
                sb4.append(str2.charAt(i14));
            }
        }
        return sb4.toString();
    }

    @NonNull
    /* renamed from: c */
    public Task<AbstractC55686c0> m238239c(@NonNull AbstractC55686c0 abstractC55686c0, boolean z14) {
        return this.f308517a.m238249i(abstractC55686c0, z14).getTask();
    }
}
