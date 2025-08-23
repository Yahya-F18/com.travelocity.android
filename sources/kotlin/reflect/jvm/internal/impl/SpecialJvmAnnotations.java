package kotlin.reflect.jvm.internal.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpecialJvmAnnotations.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SpecialJvmAnnotations {

    /* renamed from: a */
    @NotNull
    public static final SpecialJvmAnnotations f160646a = new SpecialJvmAnnotations();

    /* renamed from: b */
    @NotNull
    public static final Set<ClassId> f160647b;

    /* renamed from: c */
    @NotNull
    public static final ClassId f160648c;

    static {
        List listM123530q = C41063f.m123530q(JvmAnnotationNames.f161570a, JvmAnnotationNames.f161581l, JvmAnnotationNames.f161582m, JvmAnnotationNames.f161573d, JvmAnnotationNames.f161575f, JvmAnnotationNames.f161578i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ClassId.Companion companion = ClassId.f162852d;
        Iterator it = listM123530q.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(companion.m127850c((FqName) it.next()));
        }
        f160647b = linkedHashSet;
        ClassId.Companion companion2 = ClassId.f162852d;
        FqName REPEATABLE_ANNOTATION = JvmAnnotationNames.f161579j;
        Intrinsics.checkNotNullExpressionValue(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        f160648c = companion2.m127850c(REPEATABLE_ANNOTATION);
    }

    private SpecialJvmAnnotations() {
    }

    @NotNull
    /* renamed from: a */
    public final ClassId m124472a() {
        return f160648c;
    }

    @NotNull
    /* renamed from: b */
    public final Set<ClassId> m124473b() {
        return f160647b;
    }

    /* renamed from: c */
    public final boolean m124474c(@NotNull KotlinJvmBinaryClass klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        klass.mo125323e(new KotlinJvmBinaryClass.AnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations$isAnnotatedWithContainerMetaAnnotation$1
            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
            /* renamed from: c */
            public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo124476c(ClassId classId, SourceElement source) {
                Intrinsics.checkNotNullParameter(classId, "classId");
                Intrinsics.checkNotNullParameter(source, "source");
                if (!Intrinsics.m123810e(classId, JvmAbi.f161565a.m125598a())) {
                    return null;
                }
                booleanRef.f160321d = true;
                return null;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
            /* renamed from: a */
            public void mo124475a() {
            }
        }, null);
        return booleanRef.f160321d;
    }
}
