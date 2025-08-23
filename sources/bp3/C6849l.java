package bp3;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import java.net.URI;
import uo3.C76121a;

/* compiled from: URLAllowlist.java */
/* renamed from: bp3.l */
/* loaded from: classes10.dex */
public class C6849l {

    /* renamed from: a */
    public static String[] f35770a;

    /* renamed from: a */
    public static boolean m29492a(@NonNull URI uri, @NonNull Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context.getPackageName());
        if (identifier == 0) {
            return true;
        }
        C76121a.m238306e().m238307a("Detected domain allowlist, only allowlisted domains will be measured.");
        if (f35770a == null) {
            f35770a = resources.getStringArray(identifier);
        }
        String host = uri.getHost();
        if (host == null) {
            return true;
        }
        for (String str : f35770a) {
            if (host.contains(str)) {
                return true;
            }
        }
        return false;
    }
}
