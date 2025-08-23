package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Await.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u000e\u000bB\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086@¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u000b\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¨\u0006\u000f"}, m122960d2 = {"Lxv3/e;", "T", "", "", "Lxv3/v0;", "deferreds", "<init>", "([Lxv3/v0;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Lxv3/v0;", "notCompletedCount", "b", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.e */
/* loaded from: classes11.dex */
public final class C84058e<T> {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f346719b = AtomicIntegerFieldUpdater.newUpdater(C84058e.class, "notCompletedCount$volatile");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84131v0<T>[] deferreds;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* compiled from: Await.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R<\u0010\u001d\u001a\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0018\u001a\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00170\"8\u0002X\u0082\u0004¨\u0006$"}, m122960d2 = {"Lxv3/e$a;", "Lxv3/f2;", "Lxv3/n;", "", "continuation", "<init>", "(Lxv3/e;Lxv3/n;)V", "", "cause", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Throwable;)V", "h", "Lxv3/n;", "Lxv3/g1;", "i", "Lxv3/g1;", "y", "()Lxv3/g1;", "B", "(Lxv3/g1;)V", "handle", "Lxv3/e$b;", "Lxv3/e;", "value", "x", "()Lxv3/e$b;", "A", "(Lxv3/e$b;)V", "disposer", "", "u", "()Z", "onCancelling", "", "_disposer", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xv3.e$a */
    public final class a extends AbstractC84066f2 {

        /* renamed from: k */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f346721k = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84098n<List<? extends T>> continuation;

        /* renamed from: i, reason: from kotlin metadata */
        public InterfaceC84070g1 handle;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull InterfaceC84098n<? super List<? extends T>> interfaceC84098n) {
            this.continuation = interfaceC84098n;
        }

        /* renamed from: A */
        public final void m264487A(C84058e<T>.b bVar) {
            f346721k.set(this, bVar);
        }

        /* renamed from: B */
        public final void m264488B(@NotNull InterfaceC84070g1 interfaceC84070g1) {
            this.handle = interfaceC84070g1;
        }

        @Override // xv3.AbstractC84066f2
        /* renamed from: u */
        public boolean mo264421u() {
            return false;
        }

        @Override // xv3.AbstractC84066f2
        /* renamed from: v */
        public void mo264422v(Throwable cause) {
            if (cause != null) {
                Object objMo106809d0 = this.continuation.mo106809d0(cause);
                if (objMo106809d0 != null) {
                    this.continuation.mo106806M(objMo106809d0);
                    C84058e<T>.b bVarM264489x = m264489x();
                    if (bVarM264489x != null) {
                        bVarM264489x.m264491b();
                        return;
                    }
                    return;
                }
                return;
            }
            if (C84058e.m264484d().decrementAndGet(C84058e.this) == 0) {
                InterfaceC84098n<List<? extends T>> interfaceC84098n = this.continuation;
                InterfaceC84131v0[] interfaceC84131v0Arr = C84058e.this.deferreds;
                ArrayList arrayList = new ArrayList(interfaceC84131v0Arr.length);
                for (InterfaceC84131v0 interfaceC84131v0 : interfaceC84131v0Arr) {
                    arrayList.add(interfaceC84131v0.mo264748g());
                }
                interfaceC84098n.resumeWith(Result.m122974b(arrayList));
            }
        }

        /* renamed from: x */
        public final C84058e<T>.b m264489x() {
            return (b) f346721k.get(this);
        }

        @NotNull
        /* renamed from: y */
        public final InterfaceC84070g1 m264490y() {
            InterfaceC84070g1 interfaceC84070g1 = this.handle;
            if (interfaceC84070g1 != null) {
                return interfaceC84070g1;
            }
            Intrinsics.m123828w("handle");
            return null;
        }
    }

    /* compiled from: Await.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f0\u0003R\b\u0012\u0004\u0012\u00028\u00000\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f0\u0003R\b\u0012\u0004\u0012\u00028\u00000\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lxv3/e$b;", "Lxv3/m;", "", "Lxv3/e$a;", "Lxv3/e;", "nodes", "<init>", "(Lxv3/e;[Lxv3/e$a;)V", "", "b", "()V", "", "cause", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "d", "[Lxv3/e$a;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xv3.e$b */
    public final class b implements InterfaceC84094m {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C84058e<T>.a[] nodes;

        public b(@NotNull C84058e<T>.a[] aVarArr) {
            this.nodes = aVarArr;
        }

        @Override // xv3.InterfaceC84094m
        /* renamed from: a */
        public void mo98477a(Throwable cause) {
            m264491b();
        }

        /* renamed from: b */
        public final void m264491b() {
            for (C84058e<T>.a aVar : this.nodes) {
                aVar.m264490y().dispose();
            }
        }

        @NotNull
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.nodes + ']';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C84058e(@NotNull InterfaceC84131v0<? extends T>[] interfaceC84131v0Arr) {
        this.deferreds = interfaceC84131v0Arr;
        this.notCompletedCount$volatile = interfaceC84131v0Arr.length;
    }

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m264484d() {
        return f346719b;
    }

    /* renamed from: c */
    public final Object m264485c(@NotNull Continuation<? super List<? extends T>> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        int length = this.deferreds.length;
        a[] aVarArr = new a[length];
        for (int i14 = 0; i14 < length; i14++) {
            InterfaceC84131v0 interfaceC84131v0 = this.deferreds[i14];
            interfaceC84131v0.start();
            a aVar = new a(c84106p);
            aVar.m264488B(C84061e2.m264512o(interfaceC84131v0, false, aVar, 1, null));
            Unit unit = Unit.f159932a;
            aVarArr[i14] = aVar;
        }
        C84058e<T>.b bVar = new b(aVarArr);
        for (int i15 = 0; i15 < length; i15++) {
            aVarArr[i15].m264487A(bVar);
        }
        if (c84106p.mo106814r()) {
            bVar.m264491b();
        } else {
            C84114r.m264728c(c84106p, bVar);
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }
}
