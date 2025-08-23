package com.quantummetric.instrument.internal;

import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.node.UiApplier;
import androidx.compose.runtime.AbstractApplier;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.InterfaceC53427e;

/* renamed from: com.quantummetric.instrument.internal.aj */
/* loaded from: classes11.dex */
final class C19914aj extends AbstractApplier<LayoutNode> {

    /* renamed from: a */
    private static Method f66576a;

    /* renamed from: b */
    private final UiApplier f66577b;

    /* renamed from: c */
    private final HashSet<LayoutNode> f66578c;

    /* renamed from: d */
    private boolean f66579d;

    /* renamed from: e */
    private final C19985cy f66580e;

    private C19914aj(UiApplier uiApplier) {
        super(uiApplier.getRoot());
        this.f66577b = uiApplier;
        this.f66578c = new HashSet<>();
        this.f66580e = C19985cy.m56806a();
    }

    /* renamed from: a */
    public static AbstractApplier<?> m56203a(InterfaceC53427e<?> interfaceC53427e) {
        if (interfaceC53427e instanceof UiApplier) {
            return new C19914aj((UiApplier) interfaceC53427e);
        }
        return null;
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public final /* synthetic */ void down(Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        UiApplier uiApplier = this.f66577b;
        if (uiApplier != null) {
            uiApplier.down(layoutNode);
            try {
                LayoutNode current = this.f66577b.getCurrent();
                if (current.m14235M0()) {
                    this.f66578c.add(current);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public final /* bridge */ /* synthetic */ Object getCurrent() {
        UiApplier uiApplier = this.f66577b;
        if (uiApplier != null) {
            return uiApplier.getCurrent();
        }
        return null;
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public final /* synthetic */ void insertBottomUp(int i14, Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        UiApplier uiApplier = this.f66577b;
        if (uiApplier != null) {
            uiApplier.insertBottomUp(i14, layoutNode);
            try {
                this.f66580e.m56837w().m57303a(layoutNode, this.f66577b.getCurrent());
                LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
                if (layoutNodeM14301q0.m14235M0()) {
                    this.f66578c.add(layoutNodeM14301q0);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public final /* bridge */ /* synthetic */ void insertTopDown(int i14, Object obj) {
        LayoutNode layoutNode = (LayoutNode) obj;
        UiApplier uiApplier = this.f66577b;
        if (uiApplier != null) {
            uiApplier.insertTopDown(i14, layoutNode);
        }
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public final void move(int i14, int i15, int i16) {
        UiApplier uiApplier = this.f66577b;
        if (uiApplier != null) {
            uiApplier.move(i14, i15, i16);
        }
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public final void onBeginChanges() {
        UiApplier uiApplier = this.f66577b;
        if (uiApplier != null) {
            uiApplier.onBeginChanges();
        }
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public final void onClear() {
        try {
            List<LayoutNode> listM14237N = getRoot().m14237N();
            if (f66576a == null) {
                Method declaredMethod = this.f66577b.getClass().getDeclaredMethod("onClear", null);
                f66576a = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            this.f66580e.m56837w().m57306a(listM14237N);
            f66576a.invoke(this.f66577b, null);
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public final void onEndChanges() {
        UiApplier uiApplier = this.f66577b;
        if (uiApplier != null) {
            uiApplier.onEndChanges();
            if (this.f66578c.isEmpty() || this.f66579d) {
                return;
            }
            this.f66579d = true;
            C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.aj.1
                @Override // java.lang.Runnable
                public final void run() {
                    C19914aj.m56204a(C19914aj.this);
                    C19914aj.this.f66580e.m56837w().m57305a(C19914aj.this.f66578c);
                    C19914aj.this.f66578c.clear();
                }
            }, 200);
        }
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public final void remove(int i14, int i15) {
        if (this.f66577b != null) {
            ArrayList arrayList = new ArrayList(i15);
            try {
                List<LayoutNode> listM14237N = this.f66577b.getCurrent().m14237N();
                for (int i16 = i14; i16 < i14 + i15; i16++) {
                    if (listM14237N.size() > i14) {
                        arrayList.add(listM14237N.get(i16));
                    }
                }
            } catch (Throwable unused) {
            }
            this.f66577b.remove(i14, i15);
            this.f66580e.m56837w().m57306a(arrayList);
        }
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    /* renamed from: up */
    public final void mo12153up() {
        UiApplier uiApplier = this.f66577b;
        if (uiApplier != null) {
            uiApplier.mo12153up();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m56204a(C19914aj c19914aj) {
        c19914aj.f66579d = false;
        return false;
    }
}
