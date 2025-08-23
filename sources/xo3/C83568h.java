package xo3;

import androidx.annotation.NonNull;
import com.qualtrics.digital.RequestInterceptor;
import java.util.regex.Pattern;
import org.apache.http.HttpMessage;
import uo3.C76121a;
import vo3.C78152h;
import zw3.InterfaceC88831a;
import zw3.InterfaceC88834d;

/* compiled from: NetworkRequestMetricBuilderUtil.java */
/* renamed from: xo3.h */
/* loaded from: classes10.dex */
public final class C83568h {

    /* renamed from: a */
    public static final Pattern f344557a = Pattern.compile("(^|.*\\s)datatransport/\\S+ android/($|\\s.*)");

    /* renamed from: a */
    public static Long m263420a(@NonNull HttpMessage httpMessage) {
        try {
            InterfaceC88831a firstHeader = httpMessage.getFirstHeader(RequestInterceptor.CONTENT_LENGTH);
            if (firstHeader != null) {
                return Long.valueOf(Long.parseLong(firstHeader.getValue()));
            }
            return null;
        } catch (NumberFormatException unused) {
            C76121a.m238306e().m238307a("The content-length value is not a valid number");
            return null;
        }
    }

    /* renamed from: b */
    public static String m263421b(@NonNull InterfaceC88834d interfaceC88834d) {
        String value;
        InterfaceC88831a firstHeader = interfaceC88834d.getFirstHeader(RequestInterceptor.CONTENT_TYPE);
        if (firstHeader == null || (value = firstHeader.getValue()) == null) {
            return null;
        }
        return value;
    }

    /* renamed from: c */
    public static boolean m263422c(String str) {
        return str == null || !f344557a.matcher(str).matches();
    }

    /* renamed from: d */
    public static void m263423d(C78152h c78152h) {
        if (!c78152h.m245513g()) {
            c78152h.m245518q();
        }
        c78152h.m245509b();
    }
}
