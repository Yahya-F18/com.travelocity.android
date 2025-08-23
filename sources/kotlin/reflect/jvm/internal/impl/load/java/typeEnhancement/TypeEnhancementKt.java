package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import bv3.C7066e;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeEnhancement.kt */
/* loaded from: classes11.dex */
public final class TypeEnhancementKt {

    /* renamed from: a */
    @NotNull
    public static final Annotations f161931a;

    /* renamed from: b */
    @NotNull
    public static final C7066e f161932b;

    /* compiled from: typeEnhancement.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f161933a;

        static {
            int[] iArr = new int[NullabilityQualifier.values().length];
            try {
                iArr[NullabilityQualifier.f161902e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NullabilityQualifier.f161903f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f161933a = iArr;
        }
    }

    static {
        FqName ENHANCED_NULLABILITY_ANNOTATION = JvmAnnotationNames.f161591v;
        Intrinsics.checkNotNullExpressionValue(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        f161931a = new C7066e(ENHANCED_NULLABILITY_ANNOTATION);
        FqName ENHANCED_MUTABILITY_ANNOTATION = JvmAnnotationNames.f161592w;
        Intrinsics.checkNotNullExpressionValue(ENHANCED_MUTABILITY_ANNOTATION, "ENHANCED_MUTABILITY_ANNOTATION");
        f161932b = new C7066e(ENHANCED_MUTABILITY_ANNOTATION);
    }

    /* renamed from: e */
    public static final Annotations m126248e(List<? extends Annotations> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new CompositeAnnotations((List<? extends Annotations>) CollectionsKt.m123352q1(list)) : (Annotations) CollectionsKt.m123324a1(list);
        }
        throw new IllegalStateException("At least one Annotations object expected");
    }

    /* renamed from: f */
    public static final ClassifierDescriptor m126249f(ClassifierDescriptor classifierDescriptor, JavaTypeQualifiers javaTypeQualifiers, TypeComponentPosition typeComponentPosition) {
        JavaToKotlinClassMapper javaToKotlinClassMapper = JavaToKotlinClassMapper.f160914a;
        if (!TypeComponentPositionKt.m126241a(typeComponentPosition) || !(classifierDescriptor instanceof ClassDescriptor)) {
            return null;
        }
        if (javaTypeQualifiers.m126113e() == MutabilityQualifier.f161896d && typeComponentPosition == TypeComponentPosition.f161925d) {
            ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptor;
            if (javaToKotlinClassMapper.m124728c(classDescriptor)) {
                return javaToKotlinClassMapper.m124726a(classDescriptor);
            }
        }
        if (javaTypeQualifiers.m126113e() == MutabilityQualifier.f161897e && typeComponentPosition == TypeComponentPosition.f161926e) {
            ClassDescriptor classDescriptor2 = (ClassDescriptor) classifierDescriptor;
            if (javaToKotlinClassMapper.m124729d(classDescriptor2)) {
                return javaToKotlinClassMapper.m124727b(classDescriptor2);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public static final Annotations m126250g() {
        return f161931a;
    }

    /* renamed from: h */
    public static final Boolean m126251h(JavaTypeQualifiers javaTypeQualifiers, TypeComponentPosition typeComponentPosition) {
        if (!TypeComponentPositionKt.m126241a(typeComponentPosition)) {
            return null;
        }
        NullabilityQualifier nullabilityQualifierM126114f = javaTypeQualifiers.m126114f();
        int i14 = nullabilityQualifierM126114f == null ? -1 : WhenMappings.f161933a[nullabilityQualifierM126114f.ordinal()];
        if (i14 == 1) {
            return Boolean.TRUE;
        }
        if (i14 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    /* renamed from: i */
    public static final boolean m126252i(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return TypeEnhancementUtilsKt.m126255c(SimpleClassicTypeSystemContext.f163898a, kotlinType);
    }
}
