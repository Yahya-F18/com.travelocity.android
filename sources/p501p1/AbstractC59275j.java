package p501p1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.AbstractC3386l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: DelegatingNode.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0018\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00028\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0014H\u0004¢\u0006\u0004\b#\u0010\u001cJ$\u0010(\u001a\u00020\u00072\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070$H\u0080\b¢\u0006\u0004\b&\u0010'J\u000f\u0010*\u001a\u00020\u0007H\u0010¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010,\u001a\u00020\u0007H\u0010¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010.\u001a\u00020\u0007H\u0010¢\u0006\u0004\b-\u0010\u0003J\u000f\u00100\u001a\u00020\u0007H\u0010¢\u0006\u0004\b/\u0010\u0003J\u000f\u00102\u001a\u00020\u0007H\u0010¢\u0006\u0004\b1\u0010\u0003R \u00103\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u0010\u0003\u001a\u0004\b5\u00106R$\u0010\"\u001a\u0004\u0018\u00010\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010 ¨\u0006<"}, m122960d2 = {"Lp1/j;", "Landroidx/compose/ui/Modifier$a;", "<init>", "()V", "", "delegateKindSet", "delegateNode", "", "validateDelegateKindSet", "(ILandroidx/compose/ui/Modifier$a;)V", "newKindSet", "", "recalculateOwner", "updateNodeKindSet", "(IZ)V", "Landroidx/compose/ui/node/l;", "coordinator", "updateCoordinator$ui_release", "(Landroidx/compose/ui/node/l;)V", "updateCoordinator", "Lp1/g;", "T", "delegatableNode", "delegateUnprotected$ui_release", "(Lp1/g;)Lp1/g;", "delegateUnprotected", "instance", "undelegateUnprotected$ui_release", "(Lp1/g;)V", "undelegateUnprotected", "owner", "setAsDelegateTo$ui_release", "(Landroidx/compose/ui/Modifier$a;)V", "setAsDelegateTo", "delegate", "undelegate", "Lkotlin/Function1;", "block", "forEachImmediateDelegate$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "forEachImmediateDelegate", "markAsAttached$ui_release", "markAsAttached", "runAttachLifecycle$ui_release", "runAttachLifecycle", "runDetachLifecycle$ui_release", "runDetachLifecycle", "markAsDetached$ui_release", "markAsDetached", "reset$ui_release", "reset", "selfKindSet", "I", "getSelfKindSet$ui_release", "()I", "getSelfKindSet$ui_release$annotations", "Landroidx/compose/ui/Modifier$a;", "getDelegate$ui_release", "()Landroidx/compose/ui/Modifier$a;", "setDelegate$ui_release", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.j */
/* loaded from: classes.dex */
public abstract class AbstractC59275j extends Modifier.AbstractC3066a {
    public static final int $stable = 8;
    private Modifier.AbstractC3066a delegate;
    private final int selfKindSet = C59295q0.m185394g(this);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    private final void updateNodeKindSet(int newKindSet, boolean recalculateOwner) {
        Modifier.AbstractC3066a child;
        int kindSet = getKindSet();
        setKindSet$ui_release(newKindSet);
        if (kindSet != newKindSet) {
            if (C59269h.m185264f(this)) {
                setAggregateChildKindSet$ui_release(newKindSet);
            }
            if (getIsAttached()) {
                Modifier.AbstractC3066a node = getNode();
                ?? parent = this;
                while (parent != 0) {
                    newKindSet |= parent.getKindSet();
                    parent.setKindSet$ui_release(newKindSet);
                    if (parent == node) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                if (recalculateOwner && parent == node) {
                    newKindSet = C59295q0.m185395h(node);
                    node.setKindSet$ui_release(newKindSet);
                }
                int aggregateChildKindSet = newKindSet | ((parent == 0 || (child = parent.getChild()) == null) ? 0 : child.getAggregateChildKindSet());
                for (Modifier.AbstractC3066a parent2 = parent; parent2 != null; parent2 = parent2.getParent()) {
                    aggregateChildKindSet |= parent2.getKindSet();
                    parent2.setAggregateChildKindSet$ui_release(aggregateChildKindSet);
                }
            }
        }
    }

    private final void validateDelegateKindSet(int delegateKindSet, Modifier.AbstractC3066a delegateNode) {
        int kindSet = getKindSet();
        if ((delegateKindSet & C59293p0.m185387a(2)) == 0 || (C59293p0.m185387a(2) & kindSet) == 0 || (this instanceof InterfaceC59308x)) {
            return;
        }
        C56809a.m177183b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + delegateNode);
    }

    @NotNull
    public final <T extends InterfaceC59266g> T delegate(@NotNull T delegatableNode) {
        Modifier.AbstractC3066a node = delegatableNode.getNode();
        if (node != delegatableNode) {
            Modifier.AbstractC3066a abstractC3066a = delegatableNode instanceof Modifier.AbstractC3066a ? (Modifier.AbstractC3066a) delegatableNode : null;
            Modifier.AbstractC3066a parent = abstractC3066a != null ? abstractC3066a.getParent() : null;
            if (node == getNode() && Intrinsics.m123810e(parent, this)) {
                return delegatableNode;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (node.getIsAttached()) {
            C56809a.m177183b("Cannot delegate to an already attached node");
        }
        node.setAsDelegateTo$ui_release(getNode());
        int kindSet = getKindSet();
        int iM185395h = C59295q0.m185395h(node);
        node.setKindSet$ui_release(iM185395h);
        validateDelegateKindSet(iM185395h, node);
        node.setChild$ui_release(this.delegate);
        this.delegate = node;
        node.setParent$ui_release(this);
        updateNodeKindSet(getKindSet() | iM185395h, false);
        if (getIsAttached()) {
            if ((iM185395h & C59293p0.m185387a(2)) == 0 || (kindSet & C59293p0.m185387a(2)) != 0) {
                updateCoordinator$ui_release(getCoordinator());
            } else {
                C59285m0 nodes = C59269h.m185271m(this).getNodes();
                getNode().updateCoordinator$ui_release(null);
                nodes.m185337D();
            }
            node.markAsAttached$ui_release();
            node.runAttachLifecycle$ui_release();
            C59295q0.m185388a(node);
        }
        return delegatableNode;
    }

    @NotNull
    public final <T extends InterfaceC59266g> T delegateUnprotected$ui_release(@NotNull T delegatableNode) {
        return (T) delegate(delegatableNode);
    }

    public final void forEachImmediateDelegate$ui_release(@NotNull Function1<? super Modifier.AbstractC3066a, Unit> block) {
        for (Modifier.AbstractC3066a delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            block.invoke(delegate);
        }
    }

    /* renamed from: getDelegate$ui_release, reason: from getter */
    public final Modifier.AbstractC3066a getDelegate() {
        return this.delegate;
    }

    /* renamed from: getSelfKindSet$ui_release, reason: from getter */
    public final int getSelfKindSet() {
        return this.selfKindSet;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void markAsAttached$ui_release() {
        super.markAsAttached$ui_release();
        for (Modifier.AbstractC3066a delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.updateCoordinator$ui_release(getCoordinator());
            if (!delegate.getIsAttached()) {
                delegate.markAsAttached$ui_release();
            }
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void markAsDetached$ui_release() {
        for (Modifier.AbstractC3066a delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.markAsDetached$ui_release();
        }
        super.markAsDetached$ui_release();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void reset$ui_release() {
        super.reset$ui_release();
        for (Modifier.AbstractC3066a delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.reset$ui_release();
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void runAttachLifecycle$ui_release() {
        for (Modifier.AbstractC3066a delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.runAttachLifecycle$ui_release();
        }
        super.runAttachLifecycle$ui_release();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void runDetachLifecycle$ui_release() {
        super.runDetachLifecycle$ui_release();
        for (Modifier.AbstractC3066a delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.runDetachLifecycle$ui_release();
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void setAsDelegateTo$ui_release(@NotNull Modifier.AbstractC3066a owner) {
        super.setAsDelegateTo$ui_release(owner);
        for (Modifier.AbstractC3066a delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.setAsDelegateTo$ui_release(owner);
        }
    }

    public final void setDelegate$ui_release(Modifier.AbstractC3066a abstractC3066a) {
        this.delegate = abstractC3066a;
    }

    public final void undelegate(@NotNull InterfaceC59266g instance) {
        Modifier.AbstractC3066a abstractC3066a = null;
        for (Modifier.AbstractC3066a child = this.delegate; child != null; child = child.getChild()) {
            if (child == instance) {
                if (child.getIsAttached()) {
                    C59295q0.m185391d(child);
                    child.runDetachLifecycle$ui_release();
                    child.markAsDetached$ui_release();
                }
                child.setAsDelegateTo$ui_release(child);
                child.setAggregateChildKindSet$ui_release(0);
                if (abstractC3066a == null) {
                    this.delegate = child.getChild();
                } else {
                    abstractC3066a.setChild$ui_release(child.getChild());
                }
                child.setChild$ui_release(null);
                child.setParent$ui_release(null);
                int kindSet = getKindSet();
                int iM185395h = C59295q0.m185395h(this);
                updateNodeKindSet(iM185395h, true);
                if (getIsAttached() && (kindSet & C59293p0.m185387a(2)) != 0 && (C59293p0.m185387a(2) & iM185395h) == 0) {
                    C59285m0 nodes = C59269h.m185271m(this).getNodes();
                    getNode().updateCoordinator$ui_release(null);
                    nodes.m185337D();
                    return;
                }
                return;
            }
            abstractC3066a = child;
        }
        throw new IllegalStateException(("Could not find delegate: " + instance).toString());
    }

    public final void undelegateUnprotected$ui_release(@NotNull InterfaceC59266g instance) {
        undelegate(instance);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void updateCoordinator$ui_release(AbstractC3386l coordinator) {
        super.updateCoordinator$ui_release(coordinator);
        for (Modifier.AbstractC3066a delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.updateCoordinator$ui_release(coordinator);
        }
    }

    public static /* synthetic */ void getSelfKindSet$ui_release$annotations() {
    }
}
