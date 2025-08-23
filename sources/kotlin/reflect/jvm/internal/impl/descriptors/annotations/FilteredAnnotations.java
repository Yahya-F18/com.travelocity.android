package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: Annotations.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FilteredAnnotations implements Annotations {

    /* renamed from: d */
    @NotNull
    public final Annotations f161080d;

    /* renamed from: e */
    public final boolean f161081e;

    /* renamed from: f */
    @NotNull
    public final Function1<FqName, Boolean> f161082f;

    /* JADX WARN: Multi-variable type inference failed */
    public FilteredAnnotations(@NotNull Annotations delegate, boolean z14, @NotNull Function1<? super FqName, Boolean> fqNameFilter) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
        this.f161080d = delegate;
        this.f161081e = z14;
        this.f161082f = fqNameFilter;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* renamed from: V0 */
    public boolean mo30117V0(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (this.f161082f.invoke(fqName).booleanValue()) {
            return this.f161080d.mo30117V0(fqName);
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m125023b(AnnotationDescriptor annotationDescriptor) {
        FqName fqNameMo30115e = annotationDescriptor.mo30115e();
        return fqNameMo30115e != null && this.f161082f.invoke(fqNameMo30115e).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* renamed from: c */
    public AnnotationDescriptor mo30119c(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (this.f161082f.invoke(fqName).booleanValue()) {
            return this.f161080d.mo30119c(fqName);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        boolean z14;
        Annotations annotations = this.f161080d;
        if ((annotations instanceof Collection) && ((Collection) annotations).isEmpty()) {
            z14 = false;
        } else {
            Iterator<AnnotationDescriptor> it = annotations.iterator();
            while (it.hasNext()) {
                if (m125023b(it.next())) {
                    z14 = true;
                    break;
                }
            }
            z14 = false;
        }
        return this.f161081e ? !z14 : z14;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<AnnotationDescriptor> iterator() {
        Annotations annotations = this.f161080d;
        ArrayList arrayList = new ArrayList();
        for (AnnotationDescriptor annotationDescriptor : annotations) {
            if (m125023b(annotationDescriptor)) {
                arrayList.add(annotationDescriptor);
            }
        }
        return arrayList.iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilteredAnnotations(@NotNull Annotations delegate, @NotNull Function1<? super FqName, Boolean> fqNameFilter) {
        this(delegate, false, fqNameFilter);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
    }
}
