package com.quantummetric.instrument.internal;

import com.quantummetric.instrument.EventType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.quantummetric.instrument.internal.dk */
/* loaded from: classes11.dex */
public final class C19999dk {

    /* renamed from: a */
    public static final C19991dc f67595a = new C19991dc(1073741825);

    /* renamed from: b */
    public static final C19991dc f67596b = new C19991dc(256);

    /* renamed from: c */
    public static final C19991dc f67597c = new C19991dc(512);

    /* renamed from: d */
    public static final C19991dc f67598d = new C19991dc(1024);

    /* renamed from: e */
    public static final C19991dc f67599e = new C19991dc(2048);

    /* renamed from: f */
    public static final C19991dc f67600f = new C19991dc(0);

    /* renamed from: g */
    public static final C19991dc f67601g = new C19991dc(0);

    /* renamed from: h */
    private static List<C19991dc> f67602h = new ArrayList();

    /* renamed from: a */
    private static List<C19991dc> m56997a() {
        List<C19991dc> list = f67602h;
        if (list == null || list.isEmpty()) {
            f67602h = Arrays.asList(EventType.Conversion, EventType.Login, EventType.EmailAddress, EventType.FirstName, EventType.LastName, EventType.CartValue, EventType.ABNSegment, EventType.Encrypted, f67597c, f67598d, f67599e);
        }
        return f67602h;
    }

    /* renamed from: b */
    public static int m57002b(C19991dc... c19991dcArr) {
        int i14 = 0;
        for (C19991dc c19991dc : c19991dcArr) {
            if (c19991dc != null) {
                int i15 = c19991dc.flag;
                int i16 = f67595a.flag;
                if (i15 >= i16) {
                    i15 -= i16;
                }
                Iterator<C19991dc> it = m56997a().iterator();
                while (it.hasNext()) {
                    int i17 = it.next().flag;
                    if (i17 == (i15 & i17)) {
                        i14 |= i17;
                    }
                }
            }
        }
        return i14;
    }

    /* renamed from: a */
    public static boolean m56998a(int i14) {
        return i14 == 1 || i14 == 64;
    }

    /* renamed from: b */
    public static C19991dc[] m57003b(int i14, C19991dc... c19991dcArr) {
        ArrayList arrayList = new ArrayList();
        for (C19991dc c19991dc : m56997a()) {
            if (c19991dc != null) {
                int i15 = c19991dc.flag;
                if (i15 == (i15 & i14)) {
                    arrayList.add(c19991dc);
                }
            }
        }
        if (c19991dcArr != null && c19991dcArr.length > 0) {
            arrayList.addAll(Arrays.asList(c19991dcArr));
        }
        return (C19991dc[]) arrayList.toArray(new C19991dc[arrayList.size()]);
    }

    /* renamed from: a */
    public static boolean m56999a(int i14, C19991dc... c19991dcArr) {
        int length = c19991dcArr.length;
        for (int i15 = 0; i15 < 4; i15++) {
            C19991dc c19991dc = c19991dcArr[i15];
            if (c19991dc != null) {
                int i16 = c19991dc.flag;
                if ((i14 & i16) == i16) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m57000a(C19991dc c19991dc, C19991dc... c19991dcArr) {
        if (c19991dc != null && c19991dcArr != null) {
            for (C19991dc c19991dc2 : c19991dcArr) {
                if (c19991dc2 != null) {
                    int i14 = c19991dc.flag;
                    if (i14 == (c19991dc2.flag & i14)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m57001a(C19991dc[] c19991dcArr) {
        for (C19991dc c19991dc : c19991dcArr) {
            if (c19991dc == f67600f) {
                return false;
            }
        }
        return true;
    }
}
