package p423m3;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import androidx.core.C3728R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p438n3.C53645j;
import p438n3.C53646k;

/* compiled from: AccessibilityDelegateCompat.java */
/* renamed from: m3.a */
/* loaded from: classes.dex */
public class C46013a {
    private static final View.AccessibilityDelegate DEFAULT_DELEGATE = new View.AccessibilityDelegate();
    private final View.AccessibilityDelegate mBridge;
    private final View.AccessibilityDelegate mOriginalDelegate;

    /* compiled from: AccessibilityDelegateCompat.java */
    /* renamed from: m3.a$a */
    public static final class a extends View.AccessibilityDelegate {

        /* renamed from: a */
        public final C46013a f184933a;

        public a(C46013a c46013a) {
            this.f184933a = c46013a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f184933a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C53646k accessibilityNodeProvider = this.f184933a.getAccessibilityNodeProvider(view);
            if (accessibilityNodeProvider != null) {
                return (AccessibilityNodeProvider) accessibilityNodeProvider.m168256e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f184933a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C53645j c53645jM168124W0 = C53645j.m168124W0(accessibilityNodeInfo);
            c53645jM168124W0.m168143H0(C46023c1.m144989V(view));
            c53645jM168124W0.m168208s0(C46023c1.m144984Q(view));
            c53645jM168124W0.m168131B0(C46023c1.m145020n(view));
            c53645jM168124W0.m168153M0(C46023c1.m144967G(view));
            this.f184933a.onInitializeAccessibilityNodeInfo(view, c53645jM168124W0);
            c53645jM168124W0.m168181e(accessibilityNodeInfo.getText(), view);
            List<C53645j.a> actionList = C46013a.getActionList(view);
            for (int i14 = 0; i14 < actionList.size(); i14++) {
                c53645jM168124W0.m168175b(actionList.get(i14));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f184933a.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f184933a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i14, Bundle bundle) {
            return this.f184933a.performAccessibilityAction(view, i14, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i14) {
            this.f184933a.sendAccessibilityEvent(view, i14);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f184933a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }

    public C46013a() {
        this(DEFAULT_DELEGATE);
    }

    public static List<C53645j.a> getActionList(View view) {
        List<C53645j.a> list = (List) view.getTag(C3728R.id.tag_accessibility_actions);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    private boolean isSpanStillValid(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM168127p = C53645j.m168127p(view.createAccessibilityNodeInfo().getText());
            for (int i14 = 0; clickableSpanArrM168127p != null && i14 < clickableSpanArrM168127p.length; i14++) {
                if (clickableSpan.equals(clickableSpanArrM168127p[i14])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean performClickableSpanAction(int i14, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(C3728R.id.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i14)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!isSpanStillValid(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean dispatchPopulateAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public C53646k getAccessibilityNodeProvider(@NonNull View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.mOriginalDelegate.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C53646k(accessibilityNodeProvider);
        }
        return null;
    }

    public View.AccessibilityDelegate getBridge() {
        return this.mBridge;
    }

    public void onInitializeAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull C53645j c53645j) {
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, c53645j.m168169V0());
    }

    public void onPopulateAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean onRequestSendAccessibilityEvent(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean performAccessibilityAction(@NonNull View view, int i14, Bundle bundle) {
        List<C53645j.a> actionList = getActionList(view);
        boolean zPerformAccessibilityAction = false;
        int i15 = 0;
        while (true) {
            if (i15 >= actionList.size()) {
                break;
            }
            C53645j.a aVar = actionList.get(i15);
            if (aVar.m168224b() == i14) {
                zPerformAccessibilityAction = aVar.m168226d(view, bundle);
                break;
            }
            i15++;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.mOriginalDelegate.performAccessibilityAction(view, i14, bundle);
        }
        return (zPerformAccessibilityAction || i14 != C3728R.id.accessibility_action_clickable_span || bundle == null) ? zPerformAccessibilityAction : performClickableSpanAction(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void sendAccessibilityEvent(@NonNull View view, int i14) {
        this.mOriginalDelegate.sendAccessibilityEvent(view, i14);
    }

    public void sendAccessibilityEventUnchecked(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C46013a(@NonNull View.AccessibilityDelegate accessibilityDelegate) {
        this.mOriginalDelegate = accessibilityDelegate;
        this.mBridge = new a(this);
    }
}
