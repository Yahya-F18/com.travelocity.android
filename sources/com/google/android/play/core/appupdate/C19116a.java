package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import java.util.Map;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.a */
/* loaded from: classes10.dex */
public class C19116a {

    /* renamed from: a */
    @NonNull
    public final String f63221a;

    /* renamed from: b */
    public final int f63222b;

    /* renamed from: c */
    public final int f63223c;

    /* renamed from: d */
    public final int f63224d;

    /* renamed from: e */
    public final Integer f63225e;

    /* renamed from: f */
    public final int f63226f;

    /* renamed from: g */
    public final long f63227g;

    /* renamed from: h */
    public final long f63228h;

    /* renamed from: i */
    public final long f63229i;

    /* renamed from: j */
    public final long f63230j;

    /* renamed from: k */
    public final PendingIntent f63231k;

    /* renamed from: l */
    public final PendingIntent f63232l;

    /* renamed from: m */
    public final PendingIntent f63233m;

    /* renamed from: n */
    public final PendingIntent f63234n;

    /* renamed from: o */
    public final Map f63235o;

    /* renamed from: p */
    public boolean f63236p = false;

    public C19116a(@NonNull String str, int i14, int i15, int i16, Integer num, int i17, long j14, long j15, long j16, long j17, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        this.f63221a = str;
        this.f63222b = i14;
        this.f63223c = i15;
        this.f63224d = i16;
        this.f63225e = num;
        this.f63226f = i17;
        this.f63227g = j14;
        this.f63228h = j15;
        this.f63229i = j16;
        this.f63230j = j17;
        this.f63231k = pendingIntent;
        this.f63232l = pendingIntent2;
        this.f63233m = pendingIntent3;
        this.f63234n = pendingIntent4;
        this.f63235o = map;
    }

    /* renamed from: e */
    public static C19116a m52118e(@NonNull String str, int i14, int i15, int i16, Integer num, int i17, long j14, long j15, long j16, long j17, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        return new C19116a(str, i14, i15, i16, num, i17, j14, j15, j16, j17, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    /* renamed from: a */
    public boolean m52119a(int i14) {
        return m52122d(AbstractC19121d.m52129c(i14)) != null;
    }

    /* renamed from: b */
    public boolean m52120b(@NonNull AbstractC19121d abstractC19121d) {
        return m52122d(abstractC19121d) != null;
    }

    /* renamed from: c */
    public int m52121c() {
        return this.f63223c;
    }

    /* renamed from: d */
    public final PendingIntent m52122d(AbstractC19121d abstractC19121d) {
        if (abstractC19121d.mo52132b() == 0) {
            PendingIntent pendingIntent = this.f63232l;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (m52125h(abstractC19121d)) {
                return this.f63234n;
            }
            return null;
        }
        if (abstractC19121d.mo52132b() == 1) {
            PendingIntent pendingIntent2 = this.f63231k;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (m52125h(abstractC19121d)) {
                return this.f63233m;
            }
        }
        return null;
    }

    /* renamed from: f */
    public final void m52123f() {
        this.f63236p = true;
    }

    /* renamed from: g */
    public final boolean m52124g() {
        return this.f63236p;
    }

    /* renamed from: h */
    public final boolean m52125h(AbstractC19121d abstractC19121d) {
        return abstractC19121d.mo52131a() && this.f63229i <= this.f63230j;
    }
}
