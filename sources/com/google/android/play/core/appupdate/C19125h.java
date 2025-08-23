package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.appupdate.internal.C19132c0;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.h */
/* loaded from: classes10.dex */
public final class C19125h {

    /* renamed from: a */
    public static InterfaceC19122e f63245a;

    /* renamed from: a */
    public static synchronized InterfaceC19122e m52137a(Context context) {
        try {
            if (f63245a == null) {
                C19124g c19124g = new C19124g(null);
                c19124g.m52136b(new C19159m(C19132c0.m52166a(context)));
                f63245a = c19124g.m52135a();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f63245a;
    }
}
