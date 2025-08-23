package com.google.android.libraries.places.internal;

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

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbmh implements HostnameVerifier {
    public static final zzbmh zza = new zzbmh();
    private static final Pattern zzb = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    private zzbmh() {
    }

    private static List zza(X509Certificate x509Certificate, int i14) throws CertificateParsingException {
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

    private static final boolean zzb(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(TypeaheadConstants.DOT_VALUE) && !str.endsWith(TypeaheadConstants.TWO_DOT_VALUE) && str2 != null && str2.length() != 0 && !str2.startsWith(TypeaheadConstants.DOT_VALUE) && !str2.endsWith(TypeaheadConstants.TWO_DOT_VALUE)) {
            if (!str.endsWith(TypeaheadConstants.DOT_VALUE)) {
                str = str.concat(TypeaheadConstants.DOT_VALUE);
            }
            if (!str2.endsWith(TypeaheadConstants.DOT_VALUE)) {
                str2 = str2.concat(TypeaheadConstants.DOT_VALUE);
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
            return length <= 0 || str.lastIndexOf(46, length + (-1)) == -1;
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) throws CertificateParsingException {
        String strZza;
        try {
            X509Certificate x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
            if (zzb.matcher(str).matches()) {
                List listZza = zza(x509Certificate, 7);
                int size = listZza.size();
                for (int i14 = 0; i14 < size; i14++) {
                    if (str.equalsIgnoreCase((String) listZza.get(i14))) {
                        return true;
                    }
                }
                return false;
            }
            String lowerCase = str.toLowerCase(Locale.US);
            List listZza2 = zza(x509Certificate, 2);
            int size2 = listZza2.size();
            int i15 = 0;
            boolean z14 = false;
            while (i15 < size2) {
                if (zzb(lowerCase, (String) listZza2.get(i15))) {
                    return true;
                }
                i15++;
                z14 = true;
            }
            if (z14 || (strZza = new zzbme(x509Certificate.getSubjectX500Principal()).zza("cn")) == null) {
                return false;
            }
            return zzb(lowerCase, strZza);
        } catch (SSLException unused) {
            return false;
        }
    }
}
