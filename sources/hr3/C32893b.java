package hr3;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* compiled from: OkHostnameVerifier.java */
/* renamed from: hr3.b */
/* loaded from: classes11.dex */
public final class C32893b implements HostnameVerifier {

    /* renamed from: a */
    public static final C32893b f123976a = new C32893b();

    /* renamed from: b */
    public static final Pattern f123977b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* renamed from: a */
    public static List<String> m97624a(X509Certificate x509Certificate) throws CertificateParsingException {
        List<String> listM97625b = m97625b(x509Certificate, 7);
        List<String> listM97625b2 = m97625b(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(listM97625b.size() + listM97625b2.size());
        arrayList.addAll(listM97625b);
        arrayList.addAll(listM97625b2);
        return arrayList;
    }

    /* renamed from: b */
    public static List<String> m97625b(X509Certificate x509Certificate, int i14) throws CertificateParsingException {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i14 && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* renamed from: d */
    public static boolean m97626d(String str) {
        return f123977b.matcher(str).matches();
    }

    /* renamed from: c */
    public boolean m97627c(String str, X509Certificate x509Certificate) {
        return m97626d(str) ? m97630g(str, x509Certificate) : m97629f(str, x509Certificate);
    }

    /* renamed from: e */
    public final boolean m97628e(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(TypeaheadConstants.DOT_VALUE) && !str.endsWith(TypeaheadConstants.TWO_DOT_VALUE) && str2 != null && str2.length() != 0 && !str2.startsWith(TypeaheadConstants.DOT_VALUE) && !str2.endsWith(TypeaheadConstants.TWO_DOT_VALUE)) {
            if (!str.endsWith(TypeaheadConstants.DOT_VALUE)) {
                str = str + '.';
            }
            if (!str2.endsWith(TypeaheadConstants.DOT_VALUE)) {
                str2 = str2 + '.';
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String strSubstring = lowerCase.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m97629f(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        String strM97617b;
        String lowerCase = str.toLowerCase(Locale.US);
        List<String> listM97625b = m97625b(x509Certificate, 2);
        int size = listM97625b.size();
        int i14 = 0;
        boolean z14 = false;
        while (i14 < size) {
            if (m97628e(lowerCase, listM97625b.get(i14))) {
                return true;
            }
            i14++;
            z14 = true;
        }
        if (z14 || (strM97617b = new C32892a(x509Certificate.getSubjectX500Principal()).m97617b("cn")) == null) {
            return false;
        }
        return m97628e(lowerCase, strM97617b);
    }

    /* renamed from: g */
    public final boolean m97630g(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        List<String> listM97625b = m97625b(x509Certificate, 7);
        int size = listM97625b.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (str.equalsIgnoreCase(listM97625b.get(i14))) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return m97627c(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
