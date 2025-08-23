package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeEnhancementUtils.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeEnhancementUtilsKt {
    @NotNull
    /* renamed from: a */
    public static final JavaTypeQualifiers m126253a(@NotNull JavaTypeQualifiers javaTypeQualifiers, @NotNull Collection<JavaTypeQualifiers> superQualifiers, boolean z14, boolean z15, boolean z16) {
        NullabilityQualifier nullabilityQualifierM126257e;
        boolean z17;
        Intrinsics.checkNotNullParameter(javaTypeQualifiers, "<this>");
        Intrinsics.checkNotNullParameter(superQualifiers, "superQualifiers");
        Collection<JavaTypeQualifiers> collection = superQualifiers;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            NullabilityQualifier nullabilityQualifierM126254b = m126254b((JavaTypeQualifiers) it.next());
            if (nullabilityQualifierM126254b != null) {
                arrayList.add(nullabilityQualifierM126254b);
            }
        }
        NullabilityQualifier nullabilityQualifierM126257e2 = m126257e(CollectionsKt.m123362v1(arrayList), m126254b(javaTypeQualifiers), z14);
        if (nullabilityQualifierM126257e2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it4 = collection.iterator();
            while (it4.hasNext()) {
                NullabilityQualifier nullabilityQualifierM126114f = ((JavaTypeQualifiers) it4.next()).m126114f();
                if (nullabilityQualifierM126114f != null) {
                    arrayList2.add(nullabilityQualifierM126114f);
                }
            }
            nullabilityQualifierM126257e = m126257e(CollectionsKt.m123362v1(arrayList2), javaTypeQualifiers.m126114f(), z14);
        } else {
            nullabilityQualifierM126257e = nullabilityQualifierM126257e2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it5 = collection.iterator();
        while (it5.hasNext()) {
            MutabilityQualifier mutabilityQualifierM126113e = ((JavaTypeQualifiers) it5.next()).m126113e();
            if (mutabilityQualifierM126113e != null) {
                arrayList3.add(mutabilityQualifierM126113e);
            }
        }
        MutabilityQualifier mutabilityQualifier = (MutabilityQualifier) m126256d(CollectionsKt.m123362v1(arrayList3), MutabilityQualifier.f161897e, MutabilityQualifier.f161896d, javaTypeQualifiers.m126113e(), z14);
        NullabilityQualifier nullabilityQualifier = null;
        if (nullabilityQualifierM126257e != null && !z16 && (!z15 || nullabilityQualifierM126257e != NullabilityQualifier.f161902e)) {
            nullabilityQualifier = nullabilityQualifierM126257e;
        }
        boolean z18 = false;
        if (nullabilityQualifier == NullabilityQualifier.f161903f) {
            if (!javaTypeQualifiers.m126112d()) {
                if (!collection.isEmpty()) {
                    Iterator<T> it6 = collection.iterator();
                    while (it6.hasNext()) {
                        if (((JavaTypeQualifiers) it6.next()).m126112d()) {
                        }
                    }
                }
                z17 = false;
            }
            z17 = true;
            break;
        }
        z17 = false;
        if (nullabilityQualifier != null && nullabilityQualifierM126257e2 != nullabilityQualifierM126257e) {
            z18 = true;
        }
        return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, z17, z18);
    }

    /* renamed from: b */
    public static final NullabilityQualifier m126254b(JavaTypeQualifiers javaTypeQualifiers) {
        if (javaTypeQualifiers.m126115g()) {
            return null;
        }
        return javaTypeQualifiers.m126114f();
    }

    /* renamed from: c */
    public static final boolean m126255c(@NotNull TypeSystemCommonBackendContext typeSystemCommonBackendContext, @NotNull KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter(typeSystemCommonBackendContext, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        FqName ENHANCED_NULLABILITY_ANNOTATION = JvmAnnotationNames.f161591v;
        Intrinsics.checkNotNullExpressionValue(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return typeSystemCommonBackendContext.mo128722S(type, ENHANCED_NULLABILITY_ANNOTATION);
    }

    /* renamed from: d */
    public static final <T> T m126256d(Set<? extends T> set, T t14, T t15, T t16, boolean z14) {
        Set<? extends T> setV1;
        if (!z14) {
            if (t16 != null && (setV1 = CollectionsKt.m123362v1(C41082y.m123638n(set, t16))) != null) {
                set = setV1;
            }
            return (T) CollectionsKt.m123325b1(set);
        }
        T t17 = set.contains(t14) ? t14 : set.contains(t15) ? t15 : null;
        if (Intrinsics.m123810e(t17, t14) && Intrinsics.m123810e(t16, t15)) {
            return null;
        }
        return t16 == null ? t17 : t16;
    }

    /* renamed from: e */
    public static final NullabilityQualifier m126257e(Set<? extends NullabilityQualifier> set, NullabilityQualifier nullabilityQualifier, boolean z14) {
        NullabilityQualifier nullabilityQualifier2 = NullabilityQualifier.f161901d;
        return nullabilityQualifier == nullabilityQualifier2 ? nullabilityQualifier2 : (NullabilityQualifier) m126256d(set, NullabilityQualifier.f161903f, NullabilityQualifier.f161902e, nullabilityQualifier, z14);
    }
}
