package p172d8;

import android.view.View;
import android.view.WindowId;
import androidx.annotation.NonNull;

/* compiled from: WindowIdApi18.java */
/* renamed from: d8.v */
/* loaded from: classes12.dex */
public class C21355v implements InterfaceC21356w {

    /* renamed from: a */
    public final WindowId f73641a;

    public C21355v(@NonNull View view) {
        this.f73641a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C21355v) && ((C21355v) obj).f73641a.equals(this.f73641a);
    }

    public int hashCode() {
        return this.f73641a.hashCode();
    }
}
