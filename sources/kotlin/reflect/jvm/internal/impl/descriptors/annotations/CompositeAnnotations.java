package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import su3.C69838c;
import su3.C69839d;

/* compiled from: Annotations.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CompositeAnnotations implements Annotations {

    /* renamed from: d */
    @NotNull
    public final List<Annotations> f161079d;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeAnnotations(@NotNull List<? extends Annotations> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.f161079d = delegates;
    }

    /* renamed from: k */
    public static final AnnotationDescriptor m125021k(FqName fqName, Annotations it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo30119c(fqName);
    }

    /* renamed from: n */
    public static final Sequence m125022n(Annotations it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.m123333h0(it);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* renamed from: V0 */
    public boolean mo30117V0(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Iterator it = CollectionsKt.m123333h0(this.f161079d).iterator();
        while (it.hasNext()) {
            if (((Annotations) it.next()).mo30117V0(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* renamed from: c */
    public AnnotationDescriptor mo30119c(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return (AnnotationDescriptor) SequencesKt___SequencesKt.m130141u(SequencesKt___SequencesKt.m130122B(CollectionsKt.m123333h0(this.f161079d), new C69838c(fqName)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        List<Annotations> list = this.f161079d;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((Annotations) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt___SequencesKt.m130142v(CollectionsKt.m123333h0(this.f161079d), C69839d.f279709d).iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeAnnotations(@NotNull Annotations... delegates) {
        this((List<? extends Annotations>) ArraysKt___ArraysKt.m123250c1(delegates));
        Intrinsics.checkNotNullParameter(delegates, "delegates");
    }
}
