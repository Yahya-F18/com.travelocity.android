package androidx.compose.p019ui.modifier;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.C3375a;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59293p0;

/* compiled from: ModifierLocalManager.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f¢\u0006\u0004\b\u0010\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f¢\u0006\u0004\b\u0011\u0010\u000fJ1\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00122\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u001e\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u001e\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\"¨\u0006$"}, m122960d2 = {"Landroidx/compose/ui/modifier/e;", "", "Landroidx/compose/ui/node/m;", "owner", "<init>", "(Landroidx/compose/ui/node/m;)V", "", "b", "()V", "e", "Landroidx/compose/ui/node/a;", "node", "Landroidx/compose/ui/modifier/c;", Element.JSON_PROPERTY_KEY, PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/node/a;Landroidx/compose/ui/modifier/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "Landroidx/compose/ui/Modifier$a;", "", "set", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier$a;Landroidx/compose/ui/modifier/c;Ljava/util/Set;)V", "Landroidx/compose/ui/node/m;", "getOwner", "()Landroidx/compose/ui/node/m;", "Lp0/b;", "Lp0/b;", "inserted", "insertedLocal", "Landroidx/compose/ui/node/LayoutNode;", "removed", "removedLocal", "", "Z", "invalidated", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.modifier.e */
/* loaded from: classes.dex */
public final class C3360e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3387m owner;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C59138b<C3375a> inserted = new C59138b<>(new C3375a[16], 0);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C59138b<AbstractC3358c<?>> insertedLocal = new C59138b<>(new AbstractC3358c[16], 0);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C59138b<LayoutNode> removed = new C59138b<>(new LayoutNode[16], 0);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C59138b<AbstractC3358c<?>> removedLocal = new C59138b<>(new AbstractC3358c[16], 0);

    /* renamed from: f, reason: from kotlin metadata */
    public boolean invalidated;

    /* compiled from: ModifierLocalManager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.modifier.e$a */
    public static final class a extends Lambda implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C3360e.this.m14179e();
        }
    }

    public C3360e(@NotNull InterfaceC3387m interfaceC3387m) {
        this.owner = interfaceC3387m;
    }

    /* renamed from: a */
    public final void m14175a(@NotNull C3375a node, @NotNull AbstractC3358c<?> key) {
        this.inserted.m185067c(node);
        this.insertedLocal.m185067c(key);
        m14176b();
    }

    /* renamed from: b */
    public final void m14176b() {
        if (this.invalidated) {
            return;
        }
        this.invalidated = true;
        this.owner.mo14714x(new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Set, java.util.Set<androidx.compose.ui.node.a>] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: c */
    public final void m14177c(Modifier.AbstractC3066a node, AbstractC3358c<?> key, Set<C3375a> set) {
        int iM185387a = C59293p0.m185387a(32);
        if (!node.getNode().getIsAttached()) {
            C56809a.m177183b("visitSubtreeIf called on an unattached node");
        }
        C59138b c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
        Modifier.AbstractC3066a child = node.getNode().getChild();
        if (child == null) {
            C59269h.m185261c(c59138b, node.getNode());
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
                            if (abstractC59275jM185265g instanceof InterfaceC3362g) {
                                InterfaceC3362g interfaceC3362g = (InterfaceC3362g) abstractC59275jM185265g;
                                if (interfaceC3362g instanceof C3375a) {
                                    C3375a c3375a = (C3375a) interfaceC3362g;
                                    if ((c3375a.getCom.expediagroup.ui.platform.mojo.protocol.model.ModuleResponse.JSON_PROPERTY_ELEMENT java.lang.String() instanceof ModifierLocalConsumer) && c3375a.m14342J1().contains(key)) {
                                        set.add(interfaceC3362g);
                                    }
                                }
                                if (interfaceC3362g.getProvidedValues().mo14168a(key)) {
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

    /* renamed from: d */
    public final void m14178d(@NotNull C3375a node, @NotNull AbstractC3358c<?> key) {
        this.removed.m185067c(C59269h.m185271m(node));
        this.removedLocal.m185067c(key);
        m14176b();
    }

    /* renamed from: e */
    public final void m14179e() {
        int i14 = 0;
        this.invalidated = false;
        HashSet hashSet = new HashSet();
        C59138b<LayoutNode> c59138b = this.removed;
        int size = c59138b.getSize();
        if (size > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138b.m185078p();
            int i15 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArrM185078p[i15];
                AbstractC3358c<?> abstractC3358c = this.removedLocal.m185078p()[i15];
                if (layoutNode.getNodes().getHead().getIsAttached()) {
                    m14177c(layoutNode.getNodes().getHead(), abstractC3358c, hashSet);
                }
                i15++;
            } while (i15 < size);
        }
        this.removed.m185073k();
        this.removedLocal.m185073k();
        C59138b<C3375a> c59138b2 = this.inserted;
        int size2 = c59138b2.getSize();
        if (size2 > 0) {
            C3375a[] c3375aArrM185078p = c59138b2.m185078p();
            do {
                C3375a c3375a = c3375aArrM185078p[i14];
                AbstractC3358c<?> abstractC3358c2 = this.insertedLocal.m185078p()[i14];
                if (c3375a.getIsAttached()) {
                    m14177c(c3375a, abstractC3358c2, hashSet);
                }
                i14++;
            } while (i14 < size2);
        }
        this.inserted.m185073k();
        this.insertedLocal.m185073k();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C3375a) it.next()).m14348P1();
        }
    }

    /* renamed from: f */
    public final void m14180f(@NotNull C3375a node, @NotNull AbstractC3358c<?> key) {
        this.inserted.m185067c(node);
        this.insertedLocal.m185067c(key);
        m14176b();
    }
}
