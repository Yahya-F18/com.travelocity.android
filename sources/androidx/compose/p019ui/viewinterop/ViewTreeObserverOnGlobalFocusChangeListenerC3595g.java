package androidx.compose.p019ui.viewinterop;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.focus.C3123k;
import androidx.compose.p019ui.focus.C3124k0;
import androidx.compose.p019ui.focus.C3126l0;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.FocusTargetNode;
import androidx.compose.p019ui.focus.InterfaceC3133p;
import androidx.compose.p019ui.focus.InterfaceC3136r;
import androidx.compose.p019ui.focus.InterfaceC3139u;
import androidx.compose.p019ui.node.InterfaceC3387m;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59293p0;

/* compiled from: FocusGroupNode.android.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0015\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010%\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m122960d2 = {"Landroidx/compose/ui/viewinterop/g;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/focus/u;", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "Landroid/view/View$OnAttachStateChangeListener;", "<init>", "()V", "Landroidx/compose/ui/focus/r;", "focusProperties", "", "h1", "(Landroidx/compose/ui/focus/r;)V", "Landroidx/compose/ui/focus/e;", "focusDirection", "Landroidx/compose/ui/focus/y;", "I1", "(I)Landroidx/compose/ui/focus/y;", "J1", "Landroid/view/View;", "oldFocus", "newFocus", "onGlobalFocusChanged", "(Landroid/view/View;Landroid/view/View;)V", "onAttach", "onDetach", Defaults.ABLY_VERSION_PARAM, "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "Landroidx/compose/ui/focus/FocusTargetNode;", "H1", "()Landroidx/compose/ui/focus/FocusTargetNode;", "d", "Landroid/view/View;", "getFocusedChild", "()Landroid/view/View;", "setFocusedChild", "focusedChild", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.viewinterop.g */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC3595g extends Modifier.AbstractC3066a implements InterfaceC3139u, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {

    /* renamed from: d, reason: from kotlin metadata */
    public View focusedChild;

    /* compiled from: FocusGroupNode.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.g$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<C3111e, C3143y> {
        public a(Object obj) {
            super(1, obj, ViewTreeObserverOnGlobalFocusChangeListenerC3595g.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3143y invoke(C3111e c3111e) {
            return m15481r(c3111e.getValue());
        }

        @NotNull
        /* renamed from: r */
        public final C3143y m15481r(int i14) {
            return ((ViewTreeObserverOnGlobalFocusChangeListenerC3595g) this.receiver).m15479I1(i14);
        }
    }

    /* compiled from: FocusGroupNode.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.g$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<C3111e, C3143y> {
        public b(Object obj) {
            super(1, obj, ViewTreeObserverOnGlobalFocusChangeListenerC3595g.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3143y invoke(C3111e c3111e) {
            return m15482r(c3111e.getValue());
        }

        @NotNull
        /* renamed from: r */
        public final C3143y m15482r(int i14) {
            return ((ViewTreeObserverOnGlobalFocusChangeListenerC3595g) this.receiver).m15480J1(i14);
        }
    }

    /* renamed from: H1 */
    public final FocusTargetNode m15478H1() {
        int iM185387a = C59293p0.m185387a(1024);
        if (!getNode().getIsAttached()) {
            C56809a.m177183b("visitLocalDescendants called on an unattached node");
        }
        Modifier.AbstractC3066a node = getNode();
        if ((node.getAggregateChildKindSet() & iM185387a) != 0) {
            boolean z14 = false;
            for (Modifier.AbstractC3066a child = node.getChild(); child != null; child = child.getChild()) {
                if ((child.getKindSet() & iM185387a) != 0) {
                    Modifier.AbstractC3066a abstractC3066aM185265g = child;
                    C59138b c59138b = null;
                    while (abstractC3066aM185265g != null) {
                        if (abstractC3066aM185265g instanceof FocusTargetNode) {
                            FocusTargetNode focusTargetNode = (FocusTargetNode) abstractC3066aM185265g;
                            if (z14) {
                                return focusTargetNode;
                            }
                            z14 = true;
                        } else if ((abstractC3066aM185265g.getKindSet() & iM185387a) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                            int i14 = 0;
                            for (Modifier.AbstractC3066a delegate = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                if ((delegate.getKindSet() & iM185387a) != 0) {
                                    i14++;
                                    if (i14 == 1) {
                                        abstractC3066aM185265g = delegate;
                                    } else {
                                        if (c59138b == null) {
                                            c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                        }
                                        if (abstractC3066aM185265g != null) {
                                            c59138b.m185067c(abstractC3066aM185265g);
                                            abstractC3066aM185265g = null;
                                        }
                                        c59138b.m185067c(delegate);
                                    }
                                }
                            }
                            if (i14 == 1) {
                            }
                        }
                        abstractC3066aM185265g = C59269h.m185265g(c59138b);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @NotNull
    /* renamed from: I1 */
    public final C3143y m15479I1(int focusDirection) {
        View viewM15477g = C3594f.m15477g(this);
        if (viewM15477g.isFocused() || viewM15477g.hasFocus()) {
            return C3143y.INSTANCE.m13098c();
        }
        InterfaceC3133p focusOwner = C59269h.m185272n(this).getFocusOwner();
        Object objM185272n = C59269h.m185272n(this);
        Intrinsics.m123813h(objM185272n, "null cannot be cast to non-null type android.view.View");
        return C3123k.m12987b(viewM15477g, C3123k.m12988c(focusDirection), C3594f.m15476f(focusOwner, (View) objM185272n, viewM15477g)) ? C3143y.INSTANCE.m13098c() : C3143y.INSTANCE.m13097b();
    }

    @NotNull
    /* renamed from: J1 */
    public final C3143y m15480J1(int focusDirection) {
        View viewM15477g = C3594f.m15477g(this);
        if (!viewM15477g.hasFocus()) {
            return C3143y.INSTANCE.m13098c();
        }
        InterfaceC3133p focusOwner = C59269h.m185272n(this).getFocusOwner();
        Object objM185272n = C59269h.m185272n(this);
        Intrinsics.m123813h(objM185272n, "null cannot be cast to non-null type android.view.View");
        View view = (View) objM185272n;
        if (!(viewM15477g instanceof ViewGroup)) {
            if (view.requestFocus()) {
                return C3143y.INSTANCE.m13098c();
            }
            throw new IllegalStateException("host view did not take focus");
        }
        Rect rectM15476f = C3594f.m15476f(focusOwner, view, viewM15477g);
        Integer numM12988c = C3123k.m12988c(focusDirection);
        int iIntValue = numM12988c != null ? numM12988c.intValue() : 130;
        FocusFinder focusFinder = FocusFinder.getInstance();
        View view2 = this.focusedChild;
        View viewFindNextFocus = view2 != null ? focusFinder.findNextFocus((ViewGroup) view, view2, iIntValue) : focusFinder.findNextFocusFromRect((ViewGroup) view, rectM15476f, iIntValue);
        if (viewFindNextFocus != null && C3594f.m15474d(viewM15477g, viewFindNextFocus)) {
            viewFindNextFocus.requestFocus(iIntValue, rectM15476f);
            return C3143y.INSTANCE.m13097b();
        }
        if (view.requestFocus()) {
            return C3143y.INSTANCE.m13098c();
        }
        throw new IllegalStateException("host view did not take focus");
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3139u
    /* renamed from: h1 */
    public void mo6733h1(@NotNull InterfaceC3136r focusProperties) {
        focusProperties.mo13073r(false);
        focusProperties.mo13079x(new a(this));
        focusProperties.mo13076u(new b(this));
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        super.onAttach();
        C3594f.m15477g(this).addOnAttachStateChangeListener(this);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        C3594f.m15477g(this).removeOnAttachStateChangeListener(this);
        this.focusedChild = null;
        super.onDetach();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View oldFocus, View newFocus) {
        if (C59269h.m185271m(this).getOwner() == null) {
            return;
        }
        View viewM15477g = C3594f.m15477g(this);
        InterfaceC3133p focusOwner = C59269h.m185272n(this).getFocusOwner();
        InterfaceC3387m interfaceC3387mM185272n = C59269h.m185272n(this);
        boolean z14 = (oldFocus == null || Intrinsics.m123810e(oldFocus, interfaceC3387mM185272n) || !C3594f.m15474d(viewM15477g, oldFocus)) ? false : true;
        boolean z15 = (newFocus == null || Intrinsics.m123810e(newFocus, interfaceC3387mM185272n) || !C3594f.m15474d(viewM15477g, newFocus)) ? false : true;
        if (z14 && z15) {
            this.focusedChild = newFocus;
            return;
        }
        if (!z15) {
            if (!z14) {
                this.focusedChild = null;
                return;
            }
            this.focusedChild = null;
            if (m15478H1().m12922O1().mo12972a()) {
                focusOwner.mo12892g(false, true, false, C3111e.INSTANCE.m12959c());
                return;
            }
            return;
        }
        this.focusedChild = newFocus;
        FocusTargetNode focusTargetNodeM15478H1 = m15478H1();
        if (focusTargetNodeM15478H1.m12922O1().mo12973b()) {
            return;
        }
        C3124k0 c3124k0Mo12889b = focusOwner.mo12889b();
        try {
            if (c3124k0Mo12889b.ongoingTransaction) {
                c3124k0Mo12889b.m12997g();
            }
            c3124k0Mo12889b.m12996f();
            C3126l0.m13017j(focusTargetNodeM15478H1);
            c3124k0Mo12889b.m12998h();
        } catch (Throwable th4) {
            c3124k0Mo12889b.m12998h();
            throw th4;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View v14) {
        v14.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View v14) {
        v14.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }
}
