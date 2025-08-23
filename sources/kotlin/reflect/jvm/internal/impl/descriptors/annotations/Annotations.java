package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: Annotations.kt */
/* loaded from: classes11.dex */
public interface Annotations extends Iterable<AnnotationDescriptor>, KMappedMarker {

    /* renamed from: o0 */
    @NotNull
    public static final Companion f161070o0 = Companion.f161071a;

    /* compiled from: Annotations.kt */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f161071a = new Companion();

        /* renamed from: b */
        @NotNull
        public static final Annotations f161072b = new Annotations() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations$Companion$EMPTY$1
            @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
            /* renamed from: V0 */
            public boolean mo30117V0(FqName fqName) {
                return Annotations.DefaultImpls.m125015b(this, fqName);
            }

            /* renamed from: b */
            public Void m125013b(FqName fqName) {
                Intrinsics.checkNotNullParameter(fqName, "fqName");
                return null;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
            /* renamed from: c */
            public /* bridge */ /* synthetic */ AnnotationDescriptor mo30119c(FqName fqName) {
                return (AnnotationDescriptor) m125013b(fqName);
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator<AnnotationDescriptor> iterator() {
                return C41063f.m123527n().iterator();
            }

            public String toString() {
                return "EMPTY";
            }
        };

        private Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final Annotations m125011a(@NotNull List<? extends AnnotationDescriptor> annotations) {
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            return annotations.isEmpty() ? f161072b : new AnnotationsImpl(annotations);
        }

        @NotNull
        /* renamed from: b */
        public final Annotations m125012b() {
            return f161072b;
        }
    }

    /* compiled from: Annotations.kt */
    @SourceDebugExtension
    public static final class DefaultImpls {
        /* renamed from: a */
        public static AnnotationDescriptor m125014a(@NotNull Annotations annotations, @NotNull FqName fqName) {
            AnnotationDescriptor next;
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Iterator<AnnotationDescriptor> it = annotations.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.mo30115e(), fqName)) {
                    break;
                }
            }
            return next;
        }

        /* renamed from: b */
        public static boolean m125015b(@NotNull Annotations annotations, @NotNull FqName fqName) {
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            return annotations.mo30119c(fqName) != null;
        }
    }

    /* renamed from: V0 */
    boolean mo30117V0(@NotNull FqName fqName);

    /* renamed from: c */
    AnnotationDescriptor mo30119c(@NotNull FqName fqName);

    boolean isEmpty();
}
