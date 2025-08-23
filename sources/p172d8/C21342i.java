package p172d8;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.transition.AbstractC4806e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TransitionValues.java */
/* renamed from: d8.i */
/* loaded from: classes12.dex */
public class C21342i {

    /* renamed from: b */
    public View f73630b;

    /* renamed from: a */
    public final Map<String, Object> f73629a = new HashMap();

    /* renamed from: c */
    public final ArrayList<AbstractC4806e> f73631c = new ArrayList<>();

    @Deprecated
    public C21342i() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C21342i)) {
            return false;
        }
        C21342i c21342i = (C21342i) obj;
        return this.f73630b == c21342i.f73630b && this.f73629a.equals(c21342i.f73629a);
    }

    public int hashCode() {
        return (this.f73630b.hashCode() * 31) + this.f73629a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f73630b + "\n") + "    values:";
        for (String str2 : this.f73629a.keySet()) {
            str = str + "    " + str2 + ": " + this.f73629a.get(str2) + "\n";
        }
        return str;
    }

    public C21342i(@NonNull View view) {
        this.f73630b = view;
    }
}
