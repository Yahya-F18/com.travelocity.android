package cw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import xv3.C84119s0;

/* compiled from: LockFreeLinkedList.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0004H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001f\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u001e\u001a\u00060\u0000j\u0002`\u0004H\u0082\u0010¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u00020\u000e2\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004H\u0082\u0010¢\u0006\u0004\b#\u0010\u0017R\u0014\u0010%\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0015\u0010)\u001a\u00060\u0000j\u0002`\u00048F¢\u0006\u0006\u001a\u0004\b(\u0010\u0017R\u0015\u0010+\u001a\u00060\u0000j\u0002`\u00048F¢\u0006\u0006\u001a\u0004\b*\u0010\u0017R\u0011\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\u00018\u0002X\u0082\u0004R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00000\u00018\u0002X\u0082\u0004R\u0013\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00018\u0002X\u0082\u0004¨\u0006/"}, m122960d2 = {"Lcw3/n;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Node;", "node", "", "e", "(Lcw3/n;)Z", "", "permissionsBitmask", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcw3/n;I)Z", "forbiddenElementsBit", "", PhoneLaunchActivity.TAG, "(I)V", "next", "d", "(Lcw3/n;Lcw3/n;)Z", "q", "()Z", "r", "()Lcw3/n;", "", "toString", "()Ljava/lang/String;", "Lcw3/w;", "s", "()Lcw3/w;", "current", "h", "(Lcw3/n;)Lcw3/n;", "i", "(Lcw3/n;)V", "g", "p", "isRemoved", "j", "()Ljava/lang/Object;", "k", "nextNode", "l", "prevNode", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.n */
/* loaded from: classes11.dex */
public class C20896n {

    /* renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f71971d = AtomicReferenceFieldUpdater.newUpdater(C20896n.class, Object.class, "_next$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f71972e = AtomicReferenceFieldUpdater.newUpdater(C20896n.class, Object.class, "_prev$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f71973f = AtomicReferenceFieldUpdater.newUpdater(C20896n.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* renamed from: c */
    public final boolean m61123c(@NotNull C20896n node, int permissionsBitmask) {
        C20896n c20896nM61132l;
        do {
            c20896nM61132l = m61132l();
            if (c20896nM61132l instanceof C20892l) {
                return (((C20892l) c20896nM61132l).forbiddenElementsBitmask & permissionsBitmask) == 0 && c20896nM61132l.m61123c(node, permissionsBitmask);
            }
        } while (!c20896nM61132l.m61124d(node, this));
        return true;
    }

    @PublishedApi
    /* renamed from: d */
    public final boolean m61124d(@NotNull C20896n node, @NotNull C20896n next) {
        f71972e.set(node, this);
        f71971d.set(node, next);
        if (!C56828b.m177246a(f71971d, this, next, node)) {
            return false;
        }
        node.m61129i(next);
        return true;
    }

    /* renamed from: e */
    public final boolean m61125e(@NotNull C20896n node) {
        f71972e.set(node, this);
        f71971d.set(node, this);
        while (m61130j() == this) {
            if (C56828b.m177246a(f71971d, this, this, node)) {
                node.m61129i(this);
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m61126f(int forbiddenElementsBit) {
        m61123c(new C20892l(forbiddenElementsBit), forbiddenElementsBit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (p462o2.C56828b.m177246a(cw3.C20896n.f71971d, r3, r2, ((cw3.C20906w) r4).f71993a) != false) goto L21;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final cw3.C20896n m61127g() {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = m61121n()
            java.lang.Object r0 = r0.get(r7)
            cw3.n r0 = (cw3.C20896n) r0
            r1 = 0
            r2 = r0
        Lc:
            r3 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = m61120m()
            java.lang.Object r4 = r4.get(r2)
            if (r4 != r7) goto L26
            if (r0 != r2) goto L1a
            goto L25
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = m61121n()
            boolean r0 = p462o2.C56828b.m177246a(r1, r7, r0, r2)
            if (r0 != 0) goto L25
            goto L0
        L25:
            return r2
        L26:
            boolean r5 = r7.mo61117p()
            if (r5 == 0) goto L2d
            return r1
        L2d:
            boolean r5 = r4 instanceof cw3.C20906w
            if (r5 == 0) goto L4f
            if (r3 == 0) goto L44
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = m61120m()
            cw3.w r4 = (cw3.C20906w) r4
            cw3.n r4 = r4.ref
            boolean r2 = p462o2.C56828b.m177246a(r5, r3, r2, r4)
            if (r2 != 0) goto L42
            goto L0
        L42:
            r2 = r3
            goto Lc
        L44:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = m61121n()
            java.lang.Object r2 = r4.get(r2)
            cw3.n r2 = (cw3.C20896n) r2
            goto Ld
        L4f:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.Intrinsics.m123813h(r4, r3)
            r3 = r4
            cw3.n r3 = (cw3.C20896n) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: cw3.C20896n.m61127g():cw3.n");
    }

    /* renamed from: h */
    public final C20896n m61128h(C20896n current) {
        while (current.mo61117p()) {
            current = (C20896n) f71972e.get(current);
        }
        return current;
    }

    /* renamed from: i */
    public final void m61129i(C20896n next) {
        C20896n c20896n;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f71972e;
        do {
            c20896n = (C20896n) atomicReferenceFieldUpdater.get(next);
            if (m61130j() != next) {
                return;
            }
        } while (!C56828b.m177246a(f71972e, next, c20896n, this));
        if (mo61117p()) {
            next.m61127g();
        }
    }

    @NotNull
    /* renamed from: j */
    public final Object m61130j() {
        return f71971d.get(this);
    }

    @NotNull
    /* renamed from: k */
    public final C20896n m61131k() {
        C20896n c20896n;
        Object objM61130j = m61130j();
        C20906w c20906w = objM61130j instanceof C20906w ? (C20906w) objM61130j : null;
        if (c20906w != null && (c20896n = c20906w.ref) != null) {
            return c20896n;
        }
        Intrinsics.m123813h(objM61130j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C20896n) objM61130j;
    }

    @NotNull
    /* renamed from: l */
    public final C20896n m61132l() {
        C20896n c20896nM61127g = m61127g();
        return c20896nM61127g == null ? m61128h((C20896n) f71972e.get(this)) : c20896nM61127g;
    }

    /* renamed from: p */
    public boolean mo61117p() {
        return m61130j() instanceof C20906w;
    }

    /* renamed from: q */
    public boolean m61133q() {
        return m61134r() == null;
    }

    @PublishedApi
    /* renamed from: r */
    public final C20896n m61134r() {
        Object objM61130j;
        C20896n c20896n;
        do {
            objM61130j = m61130j();
            if (objM61130j instanceof C20906w) {
                return ((C20906w) objM61130j).ref;
            }
            if (objM61130j == this) {
                return (C20896n) objM61130j;
            }
            Intrinsics.m123813h(objM61130j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            c20896n = (C20896n) objM61130j;
        } while (!C56828b.m177246a(f71971d, this, objM61130j, c20896n.m61135s()));
        c20896n.m61127g();
        return null;
    }

    /* renamed from: s */
    public final C20906w m61135s() {
        C20906w c20906w = (C20906w) f71973f.get(this);
        if (c20906w != null) {
            return c20906w;
        }
        C20906w c20906w2 = new C20906w(this);
        f71973f.set(this, c20906w2);
        return c20906w2;
    }

    @NotNull
    public String toString() {
        return new PropertyReference0Impl(this) { // from class: cw3.n.a
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return C84119s0.m264733a(this.receiver);
            }
        } + '@' + C84119s0.m264734b(this);
    }
}
