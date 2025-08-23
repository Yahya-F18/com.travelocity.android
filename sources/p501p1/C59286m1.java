package p501p1;

import androidx.compose.p019ui.C3069b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;
import p500p0.C59138b;

/* compiled from: TraversableNode.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\r\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0012\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0012\u0010\u000e\u001a/\u0010\u0013\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, m122960d2 = {"Lp1/g;", "", Element.JSON_PROPERTY_KEY, "Lp1/l1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/g;Ljava/lang/Object;)Lp1/l1;", "T", "b", "(Lp1/l1;)Lp1/l1;", "Lkotlin/Function1;", "", "block", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp1/g;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "d", "(Lp1/l1;Lkotlin/jvm/functions/Function1;)V", "Lp1/k1;", "e", PhoneLaunchActivity.TAG, "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.m1 */
/* loaded from: classes.dex */
public final class C59286m1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: a */
    public static final InterfaceC59283l1 m185366a(@NotNull InterfaceC59266g interfaceC59266g, Object obj) {
        C59285m0 nodes;
        int iM185387a = C59293p0.m185387a(262144);
        if (!interfaceC59266g.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = interfaceC59266g.getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(interfaceC59266g);
        while (layoutNodeM185271m != null) {
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = parent;
                        C59138b c59138b = null;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59283l1) {
                                InterfaceC59283l1 interfaceC59283l1 = (InterfaceC59283l1) abstractC59275jM185265g;
                                if (Intrinsics.m123810e(obj, interfaceC59283l1.getTraverseKey())) {
                                    return interfaceC59283l1;
                                }
                            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                int i14 = 0;
                                abstractC59275jM185265g = abstractC59275jM185265g;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC59275jM185265g = delegate;
                                        } else {
                                            if (c59138b == null) {
                                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC59275jM185265g != 0) {
                                                c59138b.m185067c(abstractC59275jM185265g);
                                                abstractC59275jM185265g = 0;
                                            }
                                            c59138b.m185067c(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            layoutNodeM185271m = layoutNodeM185271m.m14301q0();
            parent = (layoutNodeM185271m == null || (nodes = layoutNodeM185271m.getNodes()) == null) ? null : nodes.getTail();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: b */
    public static final <T extends InterfaceC59283l1> T m185367b(@NotNull T t14) {
        C59285m0 nodes;
        int iM185387a = C59293p0.m185387a(262144);
        if (!t14.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = t14.getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(t14);
        while (layoutNodeM185271m != null) {
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = parent;
                        C59138b c59138b = null;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59283l1) {
                                T t15 = (T) abstractC59275jM185265g;
                                if (Intrinsics.m123810e(t14.getTraverseKey(), t15.getTraverseKey()) && C3069b.m12794a(t14, t15)) {
                                    return t15;
                                }
                            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                int i14 = 0;
                                abstractC59275jM185265g = abstractC59275jM185265g;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC59275jM185265g = delegate;
                                        } else {
                                            if (c59138b == null) {
                                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC59275jM185265g != 0) {
                                                c59138b.m185067c(abstractC59275jM185265g);
                                                abstractC59275jM185265g = 0;
                                            }
                                            c59138b.m185067c(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            layoutNodeM185271m = layoutNodeM185271m.m14301q0();
            parent = (layoutNodeM185271m == null || (nodes = layoutNodeM185271m.getNodes()) == null) ? null : nodes.getTail();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$a] */
    /* renamed from: c */
    public static final void m185368c(@NotNull InterfaceC59266g interfaceC59266g, Object obj, @NotNull Function1<? super InterfaceC59283l1, Boolean> function1) {
        C59285m0 nodes;
        int iM185387a = C59293p0.m185387a(262144);
        if (!interfaceC59266g.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = interfaceC59266g.getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(interfaceC59266g);
        while (layoutNodeM185271m != null) {
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = parent;
                        C59138b c59138b = null;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59283l1) {
                                InterfaceC59283l1 interfaceC59283l1 = (InterfaceC59283l1) abstractC59275jM185265g;
                                if (!(Intrinsics.m123810e(obj, interfaceC59283l1.getTraverseKey()) ? function1.invoke(interfaceC59283l1).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((abstractC59275jM185265g.getKindSet() & iM185387a) != 0) && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                    Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                    int i14 = 0;
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM185387a) != 0) {
                                            i14++;
                                            if (i14 == 1) {
                                                abstractC59275jM185265g = delegate;
                                            } else {
                                                if (c59138b == null) {
                                                    c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                                }
                                                if (abstractC59275jM185265g != 0) {
                                                    c59138b.m185067c(abstractC59275jM185265g);
                                                    abstractC59275jM185265g = 0;
                                                }
                                                c59138b.m185067c(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        abstractC59275jM185265g = abstractC59275jM185265g;
                                    }
                                    if (i14 == 1) {
                                    }
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            layoutNodeM185271m = layoutNodeM185271m.m14301q0();
            parent = (layoutNodeM185271m == null || (nodes = layoutNodeM185271m.getNodes()) == null) ? null : nodes.getTail();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.Modifier$a] */
    /* renamed from: d */
    public static final <T extends InterfaceC59283l1> void m185369d(@NotNull T t14, @NotNull Function1<? super T, Boolean> function1) {
        C59285m0 nodes;
        int iM185387a = C59293p0.m185387a(262144);
        if (!t14.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = t14.getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(t14);
        while (layoutNodeM185271m != null) {
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = parent;
                        C59138b c59138b = null;
                        while (abstractC59275jM185265g != 0) {
                            boolean zBooleanValue = true;
                            if (abstractC59275jM185265g instanceof InterfaceC59283l1) {
                                InterfaceC59283l1 interfaceC59283l1 = (InterfaceC59283l1) abstractC59275jM185265g;
                                if (Intrinsics.m123810e(t14.getTraverseKey(), interfaceC59283l1.getTraverseKey()) && C3069b.m12794a(t14, interfaceC59283l1)) {
                                    zBooleanValue = function1.invoke(interfaceC59283l1).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((abstractC59275jM185265g.getKindSet() & iM185387a) != 0) && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                    Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                    int i14 = 0;
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM185387a) != 0) {
                                            i14++;
                                            if (i14 == 1) {
                                                abstractC59275jM185265g = delegate;
                                            } else {
                                                if (c59138b == null) {
                                                    c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                                }
                                                if (abstractC59275jM185265g != 0) {
                                                    c59138b.m185067c(abstractC59275jM185265g);
                                                    abstractC59275jM185265g = 0;
                                                }
                                                c59138b.m185067c(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        abstractC59275jM185265g = abstractC59275jM185265g;
                                    }
                                    if (i14 == 1) {
                                    }
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            layoutNodeM185271m = layoutNodeM185271m.m14301q0();
            parent = (layoutNodeM185271m == null || (nodes = layoutNodeM185271m.getNodes()) == null) ? null : nodes.getTail();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* renamed from: e */
    public static final void m185370e(@NotNull InterfaceC59266g interfaceC59266g, Object obj, @NotNull Function1<? super InterfaceC59283l1, ? extends EnumC59280k1> function1) {
        int iM185387a = C59293p0.m185387a(262144);
        if (!interfaceC59266g.getNode().getIsAttached()) {
            C56809a.m177183b("visitSubtreeIf called on an unattached node");
        }
        C59138b c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
        Modifier.AbstractC3066a child = interfaceC59266g.getNode().getChild();
        if (child == null) {
            C59269h.m185261c(c59138b, interfaceC59266g.getNode());
        } else {
            c59138b.m185067c(child);
        }
        while (c59138b.m185082t()) {
            Modifier.AbstractC3066a abstractC3066a = (Modifier.AbstractC3066a) c59138b.m185087y(c59138b.getSize() - 1);
            if ((abstractC3066a.getAggregateChildKindSet() & iM185387a) != 0) {
                for (Modifier.AbstractC3066a child2 = abstractC3066a; child2 != null; child2 = child2.getChild()) {
                    if ((child2.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = child2;
                        C59138b c59138b2 = null;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59283l1) {
                                InterfaceC59283l1 interfaceC59283l1 = (InterfaceC59283l1) abstractC59275jM185265g;
                                EnumC59280k1 enumC59280k1Invoke = Intrinsics.m123810e(obj, interfaceC59283l1.getTraverseKey()) ? function1.invoke(interfaceC59283l1) : EnumC59280k1.ContinueTraversal;
                                if (enumC59280k1Invoke == EnumC59280k1.CancelTraversal) {
                                    return;
                                }
                                if (enumC59280k1Invoke == EnumC59280k1.SkipSubtreeAndContinueTraversal) {
                                    break;
                                }
                            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                int i14 = 0;
                                abstractC59275jM185265g = abstractC59275jM185265g;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC59275jM185265g = delegate;
                                        } else {
                                            if (c59138b2 == null) {
                                                c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC59275jM185265g != 0) {
                                                c59138b2.m185067c(abstractC59275jM185265g);
                                                abstractC59275jM185265g = 0;
                                            }
                                            c59138b2.m185067c(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b2);
                        }
                    }
                }
            }
            C59269h.m185261c(c59138b, abstractC3066a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* renamed from: f */
    public static final <T extends InterfaceC59283l1> void m185371f(@NotNull T t14, @NotNull Function1<? super T, ? extends EnumC59280k1> function1) {
        int iM185387a = C59293p0.m185387a(262144);
        if (!t14.getNode().getIsAttached()) {
            C56809a.m177183b("visitSubtreeIf called on an unattached node");
        }
        C59138b c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
        Modifier.AbstractC3066a child = t14.getNode().getChild();
        if (child == null) {
            C59269h.m185261c(c59138b, t14.getNode());
        } else {
            c59138b.m185067c(child);
        }
        while (c59138b.m185082t()) {
            Modifier.AbstractC3066a abstractC3066a = (Modifier.AbstractC3066a) c59138b.m185087y(c59138b.getSize() - 1);
            if ((abstractC3066a.getAggregateChildKindSet() & iM185387a) != 0) {
                for (Modifier.AbstractC3066a child2 = abstractC3066a; child2 != null; child2 = child2.getChild()) {
                    if ((child2.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = child2;
                        C59138b c59138b2 = null;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59283l1) {
                                InterfaceC59283l1 interfaceC59283l1 = (InterfaceC59283l1) abstractC59275jM185265g;
                                EnumC59280k1 enumC59280k1Invoke = (Intrinsics.m123810e(t14.getTraverseKey(), interfaceC59283l1.getTraverseKey()) && C3069b.m12794a(t14, interfaceC59283l1)) ? function1.invoke(interfaceC59283l1) : EnumC59280k1.ContinueTraversal;
                                if (enumC59280k1Invoke == EnumC59280k1.CancelTraversal) {
                                    return;
                                }
                                if (enumC59280k1Invoke == EnumC59280k1.SkipSubtreeAndContinueTraversal) {
                                    break;
                                }
                            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                int i14 = 0;
                                abstractC59275jM185265g = abstractC59275jM185265g;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC59275jM185265g = delegate;
                                        } else {
                                            if (c59138b2 == null) {
                                                c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC59275jM185265g != 0) {
                                                c59138b2.m185067c(abstractC59275jM185265g);
                                                abstractC59275jM185265g = 0;
                                            }
                                            c59138b2.m185067c(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b2);
                        }
                    }
                }
            }
            C59269h.m185261c(c59138b, abstractC3066a);
        }
    }
}
