package p309i4;

import android.content.res.TypedArray;
import java.util.concurrent.ExecutorService;

/* compiled from: R8$$SyntheticClass */
/* renamed from: i4.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C33623b {
    /* renamed from: a */
    public static /* synthetic */ void m99792a(Object obj) throws Exception {
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (obj instanceof ExecutorService) {
            C33624c.m99793a((ExecutorService) obj);
        } else if (obj instanceof TypedArray) {
            ((TypedArray) obj).recycle();
        } else {
            C33625d.m99794a(obj);
        }
    }
}
