package rr3;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;

/* compiled from: Contexts.java */
/* renamed from: rr3.a */
/* loaded from: classes11.dex */
public final class C65912a {
    /* renamed from: a */
    public static Application m206905a(Context context) {
        if (context instanceof Application) {
            return (Application) context;
        }
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            if (baseContext instanceof Application) {
                return (Application) baseContext;
            }
        }
        throw new IllegalStateException("Could not find an Application in the given context: " + context);
    }
}
