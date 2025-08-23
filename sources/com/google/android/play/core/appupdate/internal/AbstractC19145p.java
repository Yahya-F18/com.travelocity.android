package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import fm3.InterfaceC27624a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.p */
/* loaded from: classes10.dex */
public abstract class AbstractC19145p {

    /* renamed from: a */
    public final C19146q f63273a;

    /* renamed from: b */
    public final IntentFilter f63274b;

    /* renamed from: c */
    public final Context f63275c;

    /* renamed from: d */
    public final Set f63276d = new HashSet();

    /* renamed from: e */
    public zzk f63277e = null;

    /* renamed from: f */
    public volatile boolean f63278f = false;

    public AbstractC19145p(C19146q c19146q, IntentFilter intentFilter, Context context) {
        this.f63273a = c19146q;
        this.f63274b = intentFilter;
        this.f63275c = C19132c0.m52166a(context);
    }

    /* renamed from: a */
    public abstract void mo52138a(Context context, Intent intent);

    /* renamed from: b */
    public final synchronized void m52178b(Object obj) {
        Iterator it = new HashSet(this.f63276d).iterator();
        while (it.hasNext()) {
            ((InterfaceC27624a) it.next()).m82126a(obj);
        }
    }
}
