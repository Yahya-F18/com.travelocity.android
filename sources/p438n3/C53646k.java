package p438n3;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AccessibilityNodeProviderCompat.java */
/* renamed from: n3.k */
/* loaded from: classes.dex */
public class C53646k {

    /* renamed from: a */
    public final Object f214910a;

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* renamed from: n3.k$a */
    public static class a extends AccessibilityNodeProvider {

        /* renamed from: a */
        public final C53646k f214911a;

        public a(C53646k c53646k) {
            this.f214911a = c53646k;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i14) {
            C53645j c53645jMo15324b = this.f214911a.mo15324b(i14);
            if (c53645jMo15324b == null) {
                return null;
            }
            return c53645jMo15324b.m168169V0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i14) {
            List<C53645j> listM168255c = this.f214911a.m168255c(str, i14);
            if (listM168255c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listM168255c.size();
            for (int i15 = 0; i15 < size; i15++) {
                arrayList.add(listM168255c.get(i15).m168169V0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i14) {
            C53645j c53645jMo15325d = this.f214911a.mo15325d(i14);
            if (c53645jMo15325d == null) {
                return null;
            }
            return c53645jMo15325d.m168169V0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i14, int i15, Bundle bundle) {
            return this.f214911a.mo15326f(i14, i15, bundle);
        }
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* renamed from: n3.k$b */
    public static class b extends a {
        public b(C53646k c53646k) {
            super(c53646k);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i14, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f214911a.mo15323a(i14, C53645j.m168124W0(accessibilityNodeInfo), str, bundle);
        }
    }

    public C53646k() {
        this.f214910a = new b(this);
    }

    /* renamed from: b */
    public C53645j mo15324b(int i14) {
        return null;
    }

    /* renamed from: c */
    public List<C53645j> m168255c(@NonNull String str, int i14) {
        return null;
    }

    /* renamed from: d */
    public C53645j mo15325d(int i14) {
        return null;
    }

    /* renamed from: e */
    public Object m168256e() {
        return this.f214910a;
    }

    /* renamed from: f */
    public boolean mo15326f(int i14, int i15, Bundle bundle) {
        return false;
    }

    public C53646k(Object obj) {
        this.f214910a = obj;
    }

    /* renamed from: a */
    public void mo15323a(int i14, @NonNull C53645j c53645j, @NonNull String str, Bundle bundle) {
    }
}
