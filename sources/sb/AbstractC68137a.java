package sb;

import com.expedia.bookings.utils.Constants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.net.URI;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;

/* renamed from: sb.a */
/* loaded from: classes12.dex */
public abstract class AbstractC68137a {
    /* renamed from: a */
    public static final String m213837a(String str) {
        if (str == null) {
            return "https://client-api.arkoselabs.com";
        }
        try {
            if (!C41405k.m130413P(str, "http://", false, 2, null) && !C41405k.m130413P(str, Constants.HTTPS_PREFIX, false, 2, null)) {
                str = Constants.HTTPS_PREFIX + str;
            }
            URI uri = new URI(str);
            String host = uri.getHost();
            if (host != null && StringsKt.split$default(host, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null).size() == 2) {
                host = "client-api" + TypeaheadConstants.DOT_VALUE + host;
            }
            return uri.getScheme() + "://" + host;
        } catch (Exception unused) {
            return "https://client-api.arkoselabs.com";
        }
    }
}
