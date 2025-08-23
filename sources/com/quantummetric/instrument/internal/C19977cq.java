package com.quantummetric.instrument.internal;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.quantummetric.instrument.internal.cq */
/* loaded from: classes11.dex */
public final class C19977cq {

    /* renamed from: a */
    private C19984cx f67182a;

    /* renamed from: b */
    private Map<Integer, Long> f67183b = new ConcurrentHashMap();

    /* renamed from: c */
    private C19969ci f67184c = new C19969ci();

    /* renamed from: d */
    private int f67185d = 0;

    /* renamed from: e */
    private int f67186e = 0;

    public C19977cq(C19984cx c19984cx) {
        this.f67182a = c19984cx;
    }

    /* renamed from: a */
    public static /* synthetic */ int m56688a(C19977cq c19977cq) {
        int i14 = c19977cq.f67186e;
        c19977cq.f67186e = i14 + 1;
        return i14;
    }

    /* renamed from: a */
    public final Long m56692a(int i14) {
        return this.f67183b.get(Integer.valueOf(i14));
    }

    /* renamed from: a */
    public final void m56693a() {
        this.f67183b.clear();
        this.f67184c.clear();
    }

    /* renamed from: a */
    public final synchronized void m56694a(final Bitmap bitmap, int i14, final boolean z14, InterfaceC19990db<Long> interfaceC19990db) {
        C19977cq c19977cq;
        Throwable th4;
        int generationId;
        try {
            try {
                this.f67185d++;
                if (bitmap != null) {
                    try {
                        generationId = bitmap.getGenerationId();
                    } catch (Throwable th5) {
                        th4 = th5;
                        c19977cq = this;
                        throw th4;
                    }
                } else {
                    generationId = 0;
                }
                final int i15 = generationId;
                final int i16 = (i14 != 0 || bitmap == null) ? i14 : i15;
                Long l14 = i16 != 0 ? this.f67183b.get(Integer.valueOf(i16)) : null;
                if (l14 == null && z14) {
                    l14 = this.f67183b.get(Integer.valueOf(i15));
                }
                if (l14 == null && i16 != 0) {
                    CopyOnWriteArrayList<InterfaceC19990db<Long>> copyOnWriteArrayList = this.f67184c.get(Integer.valueOf(i16));
                    if (copyOnWriteArrayList != null) {
                        Iterator<InterfaceC19990db<Long>> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            if (it.next().equals(interfaceC19990db)) {
                            }
                        }
                    }
                    CopyOnWriteArrayList<InterfaceC19990db<Long>> copyOnWriteArrayList2 = this.f67184c.get(Integer.valueOf(i16));
                    if (copyOnWriteArrayList2 != null) {
                        copyOnWriteArrayList2.add(interfaceC19990db);
                        return;
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList3 = new CopyOnWriteArrayList();
                    this.f67184c.put(Integer.valueOf(i16), copyOnWriteArrayList3);
                    copyOnWriteArrayList3.add(interfaceC19990db);
                    C19911ag.m56195a(new Runnable() { // from class: com.quantummetric.instrument.internal.cq.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C19977cq.m56688a(C19977cq.this);
                            long jM56789a = C19977cq.this.f67182a.m56789a(bitmap);
                            if (jM56789a != 0) {
                                C19977cq.this.f67183b.put(Integer.valueOf(i16), Long.valueOf(jM56789a));
                            }
                            if (z14 && i15 > 0) {
                                C19977cq.this.f67183b.put(Integer.valueOf(i15), Long.valueOf(jM56789a));
                            }
                            C19977cq.m56689a(C19977cq.this, jM56789a, i16);
                        }
                    });
                    return;
                }
                interfaceC19990db.mo56149a(l14);
            } catch (Throwable th6) {
                th = th6;
                th4 = th;
                throw th4;
            }
        } catch (Throwable th7) {
            th = th7;
            c19977cq = this;
            th4 = th;
            throw th4;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56689a(C19977cq c19977cq, long j14, int i14) {
        CopyOnWriteArrayList<InterfaceC19990db<Long>> copyOnWriteArrayList = c19977cq.f67184c.get(Integer.valueOf(i14));
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC19990db<Long>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().mo56149a(Long.valueOf(j14));
            }
            c19977cq.f67184c.remove(Integer.valueOf(i14));
        }
    }
}
