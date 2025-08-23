package p438n3;

import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;

/* compiled from: AccessibilityManagerCompat.java */
/* renamed from: n3.c */
/* loaded from: classes.dex */
public final class C53638c {

    /* compiled from: AccessibilityManagerCompat.java */
    /* renamed from: n3.c$a */
    public interface a {
        void onTouchExplorationStateChanged(boolean z14);
    }

    /* compiled from: AccessibilityManagerCompat.java */
    /* renamed from: n3.c$b */
    public static final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a */
        public final a f214855a;

        public b(@NonNull a aVar) {
            this.f214855a = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f214855a.equals(((b) obj).f214855a);
            }
            return false;
        }

        public int hashCode() {
            return this.f214855a.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z14) {
            this.f214855a.onTouchExplorationStateChanged(z14);
        }
    }

    /* renamed from: a */
    public static boolean m168113a(@NonNull AccessibilityManager accessibilityManager, @NonNull a aVar) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new b(aVar));
    }

    /* renamed from: b */
    public static boolean m168114b(@NonNull AccessibilityManager accessibilityManager, @NonNull a aVar) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new b(aVar));
    }
}
