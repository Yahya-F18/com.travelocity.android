package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import java.util.Map;
import java.util.WeakHashMap;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;
import p438n3.C53646k;

/* compiled from: RecyclerViewAccessibilityDelegate.java */
/* renamed from: androidx.recyclerview.widget.s */
/* loaded from: classes12.dex */
public class C4713s extends C46013a {

    /* renamed from: a */
    public final RecyclerView f26025a;

    /* renamed from: b */
    public final a f26026b;

    /* compiled from: RecyclerViewAccessibilityDelegate.java */
    /* renamed from: androidx.recyclerview.widget.s$a */
    public static class a extends C46013a {

        /* renamed from: a */
        public final C4713s f26027a;

        /* renamed from: b */
        public Map<View, C46013a> f26028b = new WeakHashMap();

        public a(@NonNull C4713s c4713s) {
            this.f26027a = c4713s;
        }

        /* renamed from: a */
        public C46013a m22602a(View view) {
            return this.f26028b.remove(view);
        }

        /* renamed from: b */
        public void m22603b(View view) {
            C46013a c46013aM145016l = C46023c1.m145016l(view);
            if (c46013aM145016l == null || c46013aM145016l == this) {
                return;
            }
            this.f26028b.put(view, c46013aM145016l);
        }

        @Override // p423m3.C46013a
        public boolean dispatchPopulateAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C46013a c46013a = this.f26028b.get(view);
            return c46013a != null ? c46013a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // p423m3.C46013a
        public C53646k getAccessibilityNodeProvider(@NonNull View view) {
            C46013a c46013a = this.f26028b.get(view);
            return c46013a != null ? c46013a.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C46013a c46013a = this.f26028b.get(view);
            if (c46013a != null) {
                c46013a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, @NonNull @SuppressLint({"InvalidNullabilityOverride"}) C53645j c53645j) {
            if (this.f26027a.m22601b() || this.f26027a.f26025a.getLayoutManager() == null) {
                super.onInitializeAccessibilityNodeInfo(view, c53645j);
                return;
            }
            this.f26027a.f26025a.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, c53645j);
            C46013a c46013a = this.f26028b.get(view);
            if (c46013a != null) {
                c46013a.onInitializeAccessibilityNodeInfo(view, c53645j);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, c53645j);
            }
        }

        @Override // p423m3.C46013a
        public void onPopulateAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C46013a c46013a = this.f26028b.get(view);
            if (c46013a != null) {
                c46013a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // p423m3.C46013a
        public boolean onRequestSendAccessibilityEvent(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C46013a c46013a = this.f26028b.get(viewGroup);
            return c46013a != null ? c46013a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // p423m3.C46013a
        public boolean performAccessibilityAction(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, int i14, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
            if (this.f26027a.m22601b() || this.f26027a.f26025a.getLayoutManager() == null) {
                return super.performAccessibilityAction(view, i14, bundle);
            }
            C46013a c46013a = this.f26028b.get(view);
            if (c46013a != null) {
                if (c46013a.performAccessibilityAction(view, i14, bundle)) {
                    return true;
                }
            } else if (super.performAccessibilityAction(view, i14, bundle)) {
                return true;
            }
            return this.f26027a.f26025a.getLayoutManager().performAccessibilityActionForItem(view, i14, bundle);
        }

        @Override // p423m3.C46013a
        public void sendAccessibilityEvent(@NonNull View view, int i14) {
            C46013a c46013a = this.f26028b.get(view);
            if (c46013a != null) {
                c46013a.sendAccessibilityEvent(view, i14);
            } else {
                super.sendAccessibilityEvent(view, i14);
            }
        }

        @Override // p423m3.C46013a
        public void sendAccessibilityEventUnchecked(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C46013a c46013a = this.f26028b.get(view);
            if (c46013a != null) {
                c46013a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public C4713s(@NonNull RecyclerView recyclerView) {
        this.f26025a = recyclerView;
        C46013a c46013aM22600a = m22600a();
        if (c46013aM22600a == null || !(c46013aM22600a instanceof a)) {
            this.f26026b = new a(this);
        } else {
            this.f26026b = (a) c46013aM22600a;
        }
    }

    @NonNull
    /* renamed from: a */
    public C46013a m22600a() {
        return this.f26026b;
    }

    /* renamed from: b */
    public boolean m22601b() {
        return this.f26025a.hasPendingAdapterUpdates();
    }

    @Override // p423m3.C46013a
    public void onInitializeAccessibilityEvent(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, @NonNull @SuppressLint({"InvalidNullabilityOverride"}) AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m22601b()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // p423m3.C46013a
    public void onInitializeAccessibilityNodeInfo(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, @NonNull @SuppressLint({"InvalidNullabilityOverride"}) C53645j c53645j) {
        super.onInitializeAccessibilityNodeInfo(view, c53645j);
        if (m22601b() || this.f26025a.getLayoutManager() == null) {
            return;
        }
        this.f26025a.getLayoutManager().onInitializeAccessibilityNodeInfo(c53645j);
    }

    @Override // p423m3.C46013a
    public boolean performAccessibilityAction(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, int i14, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.performAccessibilityAction(view, i14, bundle)) {
            return true;
        }
        if (m22601b() || this.f26025a.getLayoutManager() == null) {
            return false;
        }
        return this.f26025a.getLayoutManager().performAccessibilityAction(i14, bundle);
    }
}
