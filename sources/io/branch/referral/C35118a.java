package io.branch.referral;

import android.content.Context;
import android.text.TextUtils;
import com.expedia.flights.shared.FlightsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;

/* compiled from: AppStoreReferrer.java */
/* renamed from: io.branch.referral.a */
/* loaded from: classes11.dex */
public class C35118a {

    /* renamed from: a */
    public static String f133649a = "bnc_no_value";

    /* renamed from: a */
    public static String m104773a() {
        return f133649a;
    }

    /* renamed from: b */
    public static void m104774b(Context context, String str, long j14, long j15, String str2, Boolean bool) {
        C35121b0 c35121b0M104788z = C35121b0.m104788z(context);
        if (!TextUtils.isEmpty(str2)) {
            c35121b0M104788z.m104849m0(str2);
            if (str2.equals(EnumC35159v.Meta_Install_Referrer.m105251b())) {
                c35121b0M104788z.m104872y0(bool.booleanValue());
            }
        }
        if (j14 > 0) {
            c35121b0M104788z.m104792B0("bnc_referrer_click_ts", j14);
        }
        if (j15 > 0) {
            c35121b0M104788z.m104792B0("bnc_install_begin_ts", j15);
        }
        if (str != null) {
            try {
                String strDecode = URLDecoder.decode(str, "UTF-8");
                HashMap map = new HashMap();
                String[] strArrSplit = strDecode.split("&");
                c35121b0M104788z.m104847l0(strDecode);
                for (String str3 : strArrSplit) {
                    if (!TextUtils.isEmpty(str3)) {
                        String[] strArrSplit2 = str3.split((str3.contains("=") || !str3.contains(FlightsConstants.MINUS_OPERATOR)) ? "=" : FlightsConstants.MINUS_OPERATOR);
                        if (strArrSplit2.length > 1) {
                            map.put(URLDecoder.decode(strArrSplit2[0], "UTF-8"), URLDecoder.decode(strArrSplit2[1], "UTF-8"));
                        }
                    }
                }
                EnumC35159v enumC35159v = EnumC35159v.LinkClickID;
                if (map.containsKey(enumC35159v.m105251b())) {
                    String str4 = (String) map.get(enumC35159v.m105251b());
                    f133649a = str4;
                    c35121b0M104788z.m104790A0(str4);
                }
                EnumC35159v enumC35159v2 = EnumC35159v.IsFullAppConv;
                if (map.containsKey(enumC35159v2.m105251b())) {
                    EnumC35159v enumC35159v3 = EnumC35159v.ReferringLink;
                    if (map.containsKey(enumC35159v3.m105251b())) {
                        c35121b0M104788z.m104870x0(Boolean.parseBoolean((String) map.get(enumC35159v2.m105251b())));
                        c35121b0M104788z.m104845k0((String) map.get(enumC35159v3.m105251b()));
                    }
                }
                EnumC35159v enumC35159v4 = EnumC35159v.GoogleSearchInstallReferrer;
                if (map.containsKey(enumC35159v4.m105251b())) {
                    c35121b0M104788z.m104862t0((String) map.get(enumC35159v4.m105251b()));
                }
                if (map.containsValue(EnumC35159v.PlayAutoInstalls.m105251b())) {
                    C35140l.m105121e(context, map);
                }
            } catch (UnsupportedEncodingException e14) {
                C35134i.m105077m("Caught UnsupportedEncodingException " + e14.getMessage());
            } catch (IllegalArgumentException e15) {
                C35134i.m105077m("Caught IllegalArgumentException " + e15.getMessage());
            }
        }
    }
}
