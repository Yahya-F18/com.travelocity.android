package com.onetrust.otpublishers.headless.gpp;

import com.activeandroid.annotation.Table;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.onetrust.otpublishers.headless.gpp.e */
/* loaded from: classes11.dex */
public class C19849e {

    /* renamed from: a */
    public Map<String, Object> f66461a;

    /* renamed from: b */
    public String[] f66462b;

    /* renamed from: c */
    public List<Integer> f66463c;

    public C19849e(List<Integer> list) {
        this.f66463c = list;
        m56135b();
    }

    /* renamed from: a */
    public static String m56134a(Map<String, Object> map, String[] strArr) {
        StringBuilder sb4 = new StringBuilder();
        for (String str : strArr) {
            if (map.containsKey(str)) {
                sb4.append((String) map.get(str));
            } else {
                OTLogger.m55341a(6, "GPPHeader", "encodeToBitString: field not found " + str);
            }
        }
        return sb4.toString();
    }

    /* renamed from: b */
    public final void m56135b() {
        HashMap map = new HashMap();
        this.f66461a = map;
        map.put(Table.DEFAULT_ID_NAME, C19850f.m56136a(3, 6));
        this.f66461a.put("Version", C19850f.m56136a(1, 6));
        Map<String, Object> map2 = this.f66461a;
        List<Integer> list = this.f66463c;
        Collections.sort(list);
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        while (i14 < list.size()) {
            int i15 = i14;
            while (i15 < list.size() - 1) {
                int i16 = i15 + 1;
                if (list.get(i15).intValue() + 1 == list.get(i16).intValue()) {
                    i15 = i16;
                }
            }
            int i17 = i15 + 1;
            arrayList.add(list.subList(i14, i17));
            i14 = i17;
        }
        String strM56136a = C19850f.m56136a(arrayList.size(), 12);
        int iIntValue = 0;
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            if (((List) arrayList.get(i18)).size() == 1) {
                int iIntValue2 = ((Integer) ((List) arrayList.get(i18)).get(0)).intValue() - iIntValue;
                iIntValue = ((Integer) ((List) arrayList.get(i18)).get(0)).intValue();
                strM56136a = strM56136a + "0" + C19573z.m55318d(iIntValue2);
            } else {
                int iIntValue3 = ((Integer) ((List) arrayList.get(i18)).get(0)).intValue() - iIntValue;
                int iIntValue4 = ((Integer) ((List) arrayList.get(i18)).get(((List) arrayList.get(i18)).size() - 1)).intValue() - ((Integer) ((List) arrayList.get(i18)).get(0)).intValue();
                iIntValue = ((Integer) ((List) arrayList.get(i18)).get(((List) arrayList.get(i18)).size() - 1)).intValue();
                strM56136a = strM56136a + "1" + C19573z.m55318d(iIntValue3) + C19573z.m55318d(iIntValue4);
            }
        }
        map2.put("SectionIds", strM56136a);
        this.f66462b = new String[]{Table.DEFAULT_ID_NAME, "Version", "SectionIds"};
    }
}
