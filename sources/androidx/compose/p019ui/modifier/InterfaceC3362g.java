package androidx.compose.p019ui.modifier;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59285m0;
import p501p1.C59293p0;
import p501p1.InterfaceC59266g;

/* compiled from: ModifierLocalModifierNode.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u00012\u00020\u0002J+\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR$\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/modifier/g;", "Landroidx/compose/ui/modifier/i;", "Lp1/g;", "T", "Landroidx/compose/ui/modifier/c;", Element.JSON_PROPERTY_KEY, "value", "", "n1", "(Landroidx/compose/ui/modifier/c;Ljava/lang/Object;)V", "Landroidx/compose/ui/modifier/f;", "L", "()Landroidx/compose/ui/modifier/f;", "providedValues", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "current", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.modifier.g */
/* loaded from: classes.dex */
public interface InterfaceC3362g extends InterfaceC3364i, InterfaceC59266g {
    @NotNull
    /* renamed from: L */
    default AbstractC3361f getProvidedValues() {
        return C3357b.f18918a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [p0.b] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [p0.b] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // androidx.compose.p019ui.modifier.InterfaceC3364i
    /* renamed from: a */
    default <T> T mo14181a(@NotNull AbstractC3358c<T> abstractC3358c) {
        C59285m0 nodes;
        if (!getNode().getIsAttached()) {
            C56809a.m177182a("ModifierLocal accessed from an unattached node");
        }
        int iM185387a = C59293p0.m185387a(32);
        if (!getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(this);
        while (layoutNodeM185271m != null) {
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = parent;
                        ?? c59138b = 0;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC3362g) {
                                InterfaceC3362g interfaceC3362g = (InterfaceC3362g) abstractC59275jM185265g;
                                if (interfaceC3362g.getProvidedValues().mo14168a(abstractC3358c)) {
                                    return (T) interfaceC3362g.getProvidedValues().mo14169b(abstractC3358c);
                                }
                            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                int i14 = 0;
                                abstractC59275jM185265g = abstractC59275jM185265g;
                                c59138b = c59138b;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        c59138b = c59138b;
                                        if (i14 == 1) {
                                            abstractC59275jM185265g = delegate;
                                        } else {
                                            if (c59138b == 0) {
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
                                    c59138b = c59138b;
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
        return abstractC3358c.m14173a().invoke();
    }

    /* renamed from: n1 */
    default <T> void m14182n1(@NotNull AbstractC3358c<T> key, T value) {
        if (!(getProvidedValues() != C3357b.f18918a)) {
            C56809a.m177182a("In order to provide locals you must override providedValues: ModifierLocalMap");
        }
        if (!getProvidedValues().mo14168a(key)) {
            C56809a.m177182a("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + key + " was not found.");
        }
        getProvidedValues().mo14170c(key, value);
    }
}
