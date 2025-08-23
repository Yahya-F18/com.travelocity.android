package com.quantummetric.instrument.internal;

import com.quantummetric.instrument.QMMaskingMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.dp */
/* loaded from: classes11.dex */
public final class C20004dp {

    /* renamed from: c */
    private final C19985cy f67619c;

    /* renamed from: b */
    private Object f67618b = new Object();

    /* renamed from: a */
    private final Set<QMMaskingMap> f67617a = new HashSet();

    /* renamed from: com.quantummetric.instrument.internal.dp$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f67620a;

        static {
            int[] iArr = new int[QMMaskingMap.Type.values().length];
            f67620a = iArr;
            try {
                iArr[QMMaskingMap.Type.Text.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67620a[QMMaskingMap.Type.MaskEverythingMode.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67620a[QMMaskingMap.Type.Images.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67620a[QMMaskingMap.Type.Inputs.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f67620a[QMMaskingMap.Type.Activity.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f67620a[QMMaskingMap.Type.Fragment.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f67620a[QMMaskingMap.Type.ViewId.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f67620a[QMMaskingMap.Type.ViewClass.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f67620a[QMMaskingMap.Type.ApiUrl.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f67620a[QMMaskingMap.Type.Headers.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f67620a[QMMaskingMap.Type.Bodies.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public C20004dp(C19985cy c19985cy) {
        this.f67619c = c19985cy;
    }

    /* renamed from: c */
    private void m57044c(QMMaskingMap qMMaskingMap) {
        QMMaskingMap.Type type = qMMaskingMap.getType();
        try {
            C20008dt c20008dtM56822h = this.f67619c.m56822h();
            List<String> regexList = qMMaskingMap.getRegexList();
            switch (AnonymousClass1.f67620a[type.ordinal()]) {
                case 9:
                    c20008dtM56822h.m57100a(regexList);
                    break;
                case 10:
                    Iterator<String> it = regexList.iterator();
                    while (it.hasNext()) {
                        c20008dtM56822h.m57097a(it.next());
                    }
                    break;
                case 11:
                    Iterator<String> it4 = regexList.iterator();
                    while (it4.hasNext()) {
                        c20008dtM56822h.m57099a("", it4.next());
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final void m57045a() {
        m57042a(true);
    }

    /* renamed from: b */
    public final void m57047b() {
        m57042a(false);
    }

    /* renamed from: b */
    private void m57043b(QMMaskingMap qMMaskingMap) {
        try {
            switch (AnonymousClass1.f67620a[qMMaskingMap.getType().ordinal()]) {
                case 1:
                    Iterator<String> it = qMMaskingMap.getRegexList().iterator();
                    while (it.hasNext()) {
                        this.f67619c.m56834t().m57069b(new JSONObject().put("regex", it.next()));
                    }
                    break;
                case 2:
                    C19973cm.f67149e = true;
                    break;
                case 3:
                    C19973cm.f67151g = true;
                    break;
                case 4:
                    C19973cm.f67147c = true;
                    break;
                case 5:
                case 6:
                    Iterator<String> it4 = qMMaskingMap.getRegexList().iterator();
                    while (it4.hasNext()) {
                        this.f67619c.m56829o().m56446a(it4.next());
                    }
                    break;
                case 7:
                    Iterator<String> it5 = qMMaskingMap.getExactMatchList().iterator();
                    while (it5.hasNext()) {
                        this.f67619c.m56834t().m57060a(it5.next(), (String) null);
                    }
                    break;
                case 8:
                    Iterator<String> it6 = qMMaskingMap.getExactMatchList().iterator();
                    while (it6.hasNext()) {
                        this.f67619c.m56834t().m57060a((String) null, it6.next());
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final void m57046a(QMMaskingMap qMMaskingMap) {
        synchronized (this.f67618b) {
            try {
                QMMaskingMap.Type type = qMMaskingMap.getType();
                Iterator<QMMaskingMap> it = this.f67617a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        this.f67617a.add(qMMaskingMap);
                        break;
                    } else if (it.next().getType().equals(type)) {
                        break;
                    }
                }
                if (this.f67619c.m56816b()) {
                    m57043b(qMMaskingMap);
                    m57044c(qMMaskingMap);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: a */
    private void m57042a(boolean z14) {
        synchronized (this.f67618b) {
            try {
                for (QMMaskingMap qMMaskingMap : this.f67617a) {
                    if (z14) {
                        m57043b(qMMaskingMap);
                    } else {
                        m57044c(qMMaskingMap);
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
