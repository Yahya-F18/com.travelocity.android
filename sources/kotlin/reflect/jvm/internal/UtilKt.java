package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.FareFinderTestTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference;
import kotlin.jvm.internal.RepeatableContainer;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KCallable;
import kotlin.reflect.KType;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectAnnotationSource;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotation;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinarySourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.NullValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.TypedArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.text.C41405k;
import nu3.C56189a2;
import org.jetbrains.annotations.NotNull;

/* compiled from: util.kt */
@Metadata(m122959d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0019*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010#\u001a\u0004\u0018\u00010\"*\u0006\u0012\u0002\b\u00030!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u0004\u0018\u00010\"*\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u0004\u0018\u00010(*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010.*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00103\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b3\u00104\u001a'\u00108\u001a\u00028\u0000\"\u0004\b\u0000\u001052\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0080\bø\u0001\u0000¢\u0006\u0004\b8\u00109\u001an\u0010J\u001a\u00028\u0001\"\b\b\u0000\u0010;*\u00020:\"\b\b\u0001\u0010=*\u00020<2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010?\u001a\u00028\u00002\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u001d\u0010I\u001a\u0019\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010F¢\u0006\u0002\bHH\u0000¢\u0006\u0004\bJ\u0010K\"\u001a\u0010P\u001a\u00020L8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010M\u001a\u0004\bN\u0010O\"\u0018\u0010U\u001a\u00020R*\u00020Q8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T\"\u0018\u0010W\u001a\u00020R*\u00020Q8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bV\u0010T\"\u001a\u0010[\u001a\u0004\u0018\u00010X*\u00020<8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\\"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "Ljava/lang/Class;", "q", "(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;", "Ljava/lang/ClassLoader;", "classLoader", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "kotlinClassId", "", "arrayDimensions", "n", "(Ljava/lang/ClassLoader;Lkotlin/reflect/jvm/internal/impl/name/ClassId;I)Ljava/lang/Class;", "", "packageName", "className", "m", "(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Class;", PhoneLaunchActivity.TAG, "(Ljava/lang/Class;)Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;", "Lkotlin/reflect/KVisibility;", "r", "(Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;)Lkotlin/reflect/KVisibility;", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;", "", "", "e", "(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;)Ljava/util/List;", "t", "(Ljava/util/List;)Ljava/util/List;", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;", "p", "(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Ljava/lang/annotation/Annotation;", "Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;", "", "s", "(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/KFunctionImpl;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;)Lkotlin/reflect/jvm/internal/KFunctionImpl;", "Lkotlin/reflect/jvm/internal/KPropertyImpl;", "d", "(Ljava/lang/Object;)Lkotlin/reflect/jvm/internal/KPropertyImpl;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "b", "(Ljava/lang/Object;)Lkotlin/reflect/jvm/internal/KCallableImpl;", "Ljava/lang/reflect/Type;", "type", "g", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;", "R", "Lkotlin/Function0;", "block", "reflectionCall", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;", "M", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "D", "moduleAnchor", "proto", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;", "nameResolver", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;", "typeTable", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;", "metadataVersion", "Lkotlin/Function2;", "Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;", "Lkotlin/ExtensionFunctionType;", "createDescriptor", "deserializeToDescriptor", "(Ljava/lang/Class;Lorg/jetbrains/kotlin/protobuf/MessageLite;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;Lorg/jetbrains/kotlin/metadata/deserialization/BinaryVersion;Lkotlin/jvm/functions/Function2;)Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "getJVM_STATIC", "()Lorg/jetbrains/kotlin/name/FqName;", "JVM_STATIC", "Lkotlin/reflect/KType;", "", "l", "(Lkotlin/reflect/KType;)Z", "isInlineClassType", "k", "needsMultiFieldValueClassFlattening", "Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "getInstanceReceiverParameter", "(Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;", "instanceReceiverParameter", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class UtilKt {

    /* renamed from: a */
    @NotNull
    public static final FqName f160596a = new FqName("kotlin.jvm.JvmStatic");

    /* compiled from: util.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160597a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.f160674j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.f160675k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.f160676l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.f160677m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.f160678n.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.f160679o.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.f160680p.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.f160681q.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f160597a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final Object m124386a(ArrayValue arrayValue, ClassLoader classLoader) throws NegativeArraySizeException {
        KotlinType kotlinTypeM128863e;
        Class clsM124400o;
        TypedArrayValue typedArrayValue = arrayValue instanceof TypedArrayValue ? (TypedArrayValue) arrayValue : null;
        if (typedArrayValue == null || (kotlinTypeM128863e = typedArrayValue.m128863e()) == null) {
            return null;
        }
        List<? extends ConstantValue<?>> listMo128819b = arrayValue.mo128819b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo128819b, 10));
        Iterator<T> it = listMo128819b.iterator();
        while (it.hasNext()) {
            arrayList.add(m124404s((ConstantValue) it.next(), classLoader));
        }
        PrimitiveType primitiveTypeM124514N = KotlinBuiltIns.m124514N(kotlinTypeM128863e);
        int i14 = 0;
        switch (primitiveTypeM124514N == null ? -1 : WhenMappings.f160597a[primitiveTypeM124514N.ordinal()]) {
            case -1:
                if (!KotlinBuiltIns.m124522c0(kotlinTypeM128863e)) {
                    throw new IllegalStateException(("Not an array type: " + kotlinTypeM128863e).toString());
                }
                KotlinType type = ((TypeProjection) CollectionsKt.m123324a1(kotlinTypeM128863e.mo128790K0())).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                ClassifierDescriptor classifierDescriptorMo124677c = type.mo128792M0().mo124677c();
                ClassDescriptor classDescriptor = classifierDescriptorMo124677c instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124677c : null;
                if (classDescriptor == null) {
                    throw new IllegalStateException(("Not a class type: " + type).toString());
                }
                if (KotlinBuiltIns.m124543v0(type)) {
                    int size = arrayValue.mo128819b().size();
                    String[] strArr = new String[size];
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.String");
                        strArr[i14] = obj;
                        i14++;
                    }
                    return strArr;
                }
                if (KotlinBuiltIns.m124533l0(classDescriptor)) {
                    int size2 = arrayValue.mo128819b().size();
                    Class[] clsArr = new Class[size2];
                    while (i14 < size2) {
                        Object obj2 = arrayList.get(i14);
                        Intrinsics.m123813h(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                        clsArr[i14] = obj2;
                        i14++;
                    }
                    return clsArr;
                }
                ClassId classIdM128884n = DescriptorUtilsKt.m128884n(classDescriptor);
                if (classIdM128884n == null || (clsM124400o = m124400o(classLoader, classIdM128884n, 0, 4, null)) == null) {
                    return null;
                }
                Object objNewInstance = Array.newInstance((Class<?>) clsM124400o, arrayValue.mo128819b().size());
                Intrinsics.m123813h(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                Object[] objArr = (Object[]) objNewInstance;
                int size3 = arrayList.size();
                while (i14 < size3) {
                    objArr[i14] = arrayList.get(i14);
                    i14++;
                }
                return objArr;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                int size4 = arrayValue.mo128819b().size();
                boolean[] zArr = new boolean[size4];
                while (i14 < size4) {
                    Object obj3 = arrayList.get(i14);
                    Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    zArr[i14] = ((Boolean) obj3).booleanValue();
                    i14++;
                }
                return zArr;
            case 2:
                int size5 = arrayValue.mo128819b().size();
                char[] cArr = new char[size5];
                while (i14 < size5) {
                    Object obj4 = arrayList.get(i14);
                    Intrinsics.m123813h(obj4, "null cannot be cast to non-null type kotlin.Char");
                    cArr[i14] = ((Character) obj4).charValue();
                    i14++;
                }
                return cArr;
            case 3:
                int size6 = arrayValue.mo128819b().size();
                byte[] bArr = new byte[size6];
                while (i14 < size6) {
                    Object obj5 = arrayList.get(i14);
                    Intrinsics.m123813h(obj5, "null cannot be cast to non-null type kotlin.Byte");
                    bArr[i14] = ((Byte) obj5).byteValue();
                    i14++;
                }
                return bArr;
            case 4:
                int size7 = arrayValue.mo128819b().size();
                short[] sArr = new short[size7];
                while (i14 < size7) {
                    Object obj6 = arrayList.get(i14);
                    Intrinsics.m123813h(obj6, "null cannot be cast to non-null type kotlin.Short");
                    sArr[i14] = ((Short) obj6).shortValue();
                    i14++;
                }
                return sArr;
            case 5:
                int size8 = arrayValue.mo128819b().size();
                int[] iArr = new int[size8];
                while (i14 < size8) {
                    Object obj7 = arrayList.get(i14);
                    Intrinsics.m123813h(obj7, "null cannot be cast to non-null type kotlin.Int");
                    iArr[i14] = ((Integer) obj7).intValue();
                    i14++;
                }
                return iArr;
            case 6:
                int size9 = arrayValue.mo128819b().size();
                float[] fArr = new float[size9];
                while (i14 < size9) {
                    Object obj8 = arrayList.get(i14);
                    Intrinsics.m123813h(obj8, "null cannot be cast to non-null type kotlin.Float");
                    fArr[i14] = ((Float) obj8).floatValue();
                    i14++;
                }
                return fArr;
            case 7:
                int size10 = arrayValue.mo128819b().size();
                long[] jArr = new long[size10];
                while (i14 < size10) {
                    Object obj9 = arrayList.get(i14);
                    Intrinsics.m123813h(obj9, "null cannot be cast to non-null type kotlin.Long");
                    jArr[i14] = ((Long) obj9).longValue();
                    i14++;
                }
                return jArr;
            case 8:
                int size11 = arrayValue.mo128819b().size();
                double[] dArr = new double[size11];
                while (i14 < size11) {
                    Object obj10 = arrayList.get(i14);
                    Intrinsics.m123813h(obj10, "null cannot be cast to non-null type kotlin.Double");
                    dArr[i14] = ((Double) obj10).doubleValue();
                    i14++;
                }
                return dArr;
        }
    }

    /* renamed from: b */
    public static final KCallableImpl<?> m124387b(Object obj) {
        KCallableImpl<?> kCallableImpl = obj instanceof KCallableImpl ? (KCallableImpl) obj : null;
        if (kCallableImpl != null) {
            return kCallableImpl;
        }
        KFunctionImpl kFunctionImplM124388c = m124388c(obj);
        return kFunctionImplM124388c != null ? kFunctionImplM124388c : m124389d(obj);
    }

    /* renamed from: c */
    public static final KFunctionImpl m124388c(Object obj) {
        KFunctionImpl kFunctionImpl = obj instanceof KFunctionImpl ? (KFunctionImpl) obj : null;
        if (kFunctionImpl != null) {
            return kFunctionImpl;
        }
        FunctionReference functionReference = obj instanceof FunctionReference ? (FunctionReference) obj : null;
        KCallable kCallableCompute = functionReference != null ? functionReference.compute() : null;
        if (kCallableCompute instanceof KFunctionImpl) {
            return (KFunctionImpl) kCallableCompute;
        }
        return null;
    }

    /* renamed from: d */
    public static final KPropertyImpl<?> m124389d(Object obj) {
        KPropertyImpl<?> kPropertyImpl = obj instanceof KPropertyImpl ? (KPropertyImpl) obj : null;
        if (kPropertyImpl != null) {
            return kPropertyImpl;
        }
        PropertyReference propertyReference = obj instanceof PropertyReference ? (PropertyReference) obj : null;
        KCallable kCallableCompute = propertyReference != null ? propertyReference.compute() : null;
        if (kCallableCompute instanceof KPropertyImpl) {
            return (KPropertyImpl) kCallableCompute;
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public static final List<Annotation> m124390e(@NotNull Annotated annotated) {
        Annotation annotationM124401p;
        Intrinsics.checkNotNullParameter(annotated, "<this>");
        Annotations annotations = annotated.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (AnnotationDescriptor annotationDescriptor : annotations) {
            SourceElement sourceElementMo30116i = annotationDescriptor.mo30116i();
            if (sourceElementMo30116i instanceof ReflectAnnotationSource) {
                annotationM124401p = ((ReflectAnnotationSource) sourceElementMo30116i).m125314d();
            } else if (sourceElementMo30116i instanceof RuntimeSourceElementFactory.RuntimeSourceElement) {
                ReflectJavaElement reflectJavaElementMo125340c = ((RuntimeSourceElementFactory.RuntimeSourceElement) sourceElementMo30116i).mo125340c();
                ReflectJavaAnnotation reflectJavaAnnotation = reflectJavaElementMo125340c instanceof ReflectJavaAnnotation ? (ReflectJavaAnnotation) reflectJavaElementMo125340c : null;
                annotationM124401p = reflectJavaAnnotation != null ? reflectJavaAnnotation.m125375O() : null;
            } else {
                annotationM124401p = m124401p(annotationDescriptor);
            }
            if (annotationM124401p != null) {
                arrayList.add(annotationM124401p);
            }
        }
        return m124405t(arrayList);
    }

    @NotNull
    /* renamed from: f */
    public static final Class<?> m124391f(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return Array.newInstance(cls, 0).getClass();
    }

    /* renamed from: g */
    public static final Object m124392g(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (Intrinsics.m123810e(cls, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (Intrinsics.m123810e(cls, Character.TYPE)) {
            return (char) 0;
        }
        if (Intrinsics.m123810e(cls, Byte.TYPE)) {
            return (byte) 0;
        }
        if (Intrinsics.m123810e(cls, Short.TYPE)) {
            return (short) 0;
        }
        if (Intrinsics.m123810e(cls, Integer.TYPE)) {
            return 0;
        }
        if (Intrinsics.m123810e(cls, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (Intrinsics.m123810e(cls, Long.TYPE)) {
            return 0L;
        }
        if (Intrinsics.m123810e(cls, Double.TYPE)) {
            return Double.valueOf(MapConstants.DEFAULT_COORDINATE);
        }
        if (Intrinsics.m123810e(cls, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    @NotNull
    /* renamed from: h */
    public static final <M extends MessageLite, D extends CallableDescriptor> D m124393h(@NotNull Class<?> moduleAnchor, @NotNull M proto, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, @NotNull BinaryVersion metadataVersion, @NotNull Function2<? super MemberDeserializer, ? super M, ? extends D> createDescriptor) {
        List<ProtoBuf.TypeParameter> listM127125i0;
        Intrinsics.checkNotNullParameter(moduleAnchor, "moduleAnchor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(createDescriptor, "createDescriptor");
        RuntimeModuleData runtimeModuleDataM124352a = ModuleByClassLoaderKt.m124352a(moduleAnchor);
        if (proto instanceof ProtoBuf.Function) {
            listM127125i0 = ((ProtoBuf.Function) proto).m126959h0();
        } else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            listM127125i0 = ((ProtoBuf.Property) proto).m127125i0();
        }
        List<ProtoBuf.TypeParameter> list = listM127125i0;
        DeserializationComponents deserializationComponentsM125335a = runtimeModuleDataM124352a.m125335a();
        ModuleDescriptor moduleDescriptorM125336b = runtimeModuleDataM124352a.m125336b();
        VersionRequirementTable versionRequirementTableM127636b = VersionRequirementTable.f162722b.m127636b();
        Intrinsics.m123812g(list);
        return createDescriptor.invoke(new MemberDeserializer(new DeserializationContext(deserializationComponentsM125335a, nameResolver, moduleDescriptorM125336b, typeTable, versionRequirementTableM127636b, metadataVersion, null, null, list)), proto);
    }

    /* renamed from: i */
    public static final ReceiverParameterDescriptor m124394i(@NotNull CallableDescriptor callableDescriptor) {
        Intrinsics.checkNotNullParameter(callableDescriptor, "<this>");
        if (callableDescriptor.mo124811e0() == null) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo124658b = callableDescriptor.mo124658b();
        Intrinsics.m123813h(declarationDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((ClassDescriptor) declarationDescriptorMo124658b).mo124823W();
    }

    @NotNull
    /* renamed from: j */
    public static final FqName m124395j() {
        return f160596a;
    }

    /* renamed from: k */
    public static final boolean m124396k(@NotNull KType kType) {
        KotlinType kotlinTypeM124346s;
        Intrinsics.checkNotNullParameter(kType, "<this>");
        KTypeImpl kTypeImpl = kType instanceof KTypeImpl ? (KTypeImpl) kType : null;
        return (kTypeImpl == null || (kotlinTypeM124346s = kTypeImpl.getType()) == null || !InlineClassesUtilsKt.m128631i(kotlinTypeM124346s)) ? false : true;
    }

    /* renamed from: l */
    public static final boolean m124397l(@NotNull KType kType) {
        KotlinType kotlinTypeM124346s;
        Intrinsics.checkNotNullParameter(kType, "<this>");
        KTypeImpl kTypeImpl = kType instanceof KTypeImpl ? (KTypeImpl) kType : null;
        return (kTypeImpl == null || (kotlinTypeM124346s = kTypeImpl.getType()) == null || !InlineClassesUtilsKt.m128625c(kotlinTypeM124346s)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: m */
    public static final Class<?> m124398m(ClassLoader classLoader, String str, String str2, int i14) {
        if (Intrinsics.m123810e(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb4 = new StringBuilder();
        if (i14 > 0) {
            for (int i15 = 0; i15 < i14; i15++) {
                sb4.append("[");
            }
            sb4.append("L");
        }
        if (str.length() > 0) {
            sb4.append(str + '.');
        }
        sb4.append(C41405k.m130406I(str2, '.', '$', false, 4, null));
        if (i14 > 0) {
            sb4.append(";");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ReflectJavaClassFinderKt.m125318a(classLoader, string);
    }

    /* renamed from: n */
    public static final Class<?> m124399n(ClassLoader classLoader, ClassId classId, int i14) {
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f160894a;
        FqNameUnsafe fqNameUnsafeM127861j = classId.m127839a().m127861j();
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafeM127861j, "toUnsafe(...)");
        ClassId classIdM124718n = javaToKotlinClassMap.m124718n(fqNameUnsafeM127861j);
        if (classIdM124718n != null) {
            classId = classIdM124718n;
        }
        String strM127853b = classId.m127843f().m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        String strM127853b2 = classId.m127844g().m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b2, "asString(...)");
        return m124398m(classLoader, strM127853b, strM127853b2, i14);
    }

    /* renamed from: o */
    public static /* synthetic */ Class m124400o(ClassLoader classLoader, ClassId classId, int i14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            i14 = 0;
        }
        return m124399n(classLoader, classId, i14);
    }

    /* renamed from: p */
    public static final Annotation m124401p(AnnotationDescriptor annotationDescriptor) {
        ClassDescriptor classDescriptorM128882l = DescriptorUtilsKt.m128882l(annotationDescriptor);
        Class<?> clsM124402q = classDescriptorM128882l != null ? m124402q(classDescriptorM128882l) : null;
        if (clsM124402q == null) {
            clsM124402q = null;
        }
        if (clsM124402q == null) {
            return null;
        }
        Set<Map.Entry<Name, ConstantValue<?>>> setEntrySet = annotationDescriptor.mo30113a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Name name = (Name) entry.getKey();
            ConstantValue constantValue = (ConstantValue) entry.getValue();
            ClassLoader classLoader = clsM124402q.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
            Object objM124404s = m124404s(constantValue, classLoader);
            Pair pairM122991a = objM124404s != null ? TuplesKt.m122991a(name.m127888b(), objM124404s) : null;
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        return (Annotation) AnnotationConstructorCallerKt.m124419h(clsM124402q, C41077t.m123602v(arrayList), null, 4, null);
    }

    /* renamed from: q */
    public static final Class<?> m124402q(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
        SourceElement sourceElementMo124660i = classDescriptor.mo124660i();
        Intrinsics.checkNotNullExpressionValue(sourceElementMo124660i, "getSource(...)");
        if (sourceElementMo124660i instanceof KotlinJvmBinarySourceElement) {
            KotlinJvmBinaryClass kotlinJvmBinaryClassM126408d = ((KotlinJvmBinarySourceElement) sourceElementMo124660i).m126408d();
            Intrinsics.m123813h(kotlinJvmBinaryClassM126408d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((ReflectKotlinClass) kotlinJvmBinaryClassM126408d).m125324f();
        }
        if (sourceElementMo124660i instanceof RuntimeSourceElementFactory.RuntimeSourceElement) {
            ReflectJavaElement reflectJavaElementMo125340c = ((RuntimeSourceElementFactory.RuntimeSourceElement) sourceElementMo124660i).mo125340c();
            Intrinsics.m123813h(reflectJavaElementMo125340c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((ReflectJavaClass) reflectJavaElementMo125340c).getElement();
        }
        ClassId classIdM128884n = DescriptorUtilsKt.m128884n(classDescriptor);
        if (classIdM128884n == null) {
            return null;
        }
        return m124399n(ReflectClassUtilKt.m125371j(classDescriptor.getClass()), classIdM128884n, 0);
    }

    /* renamed from: r */
    public static final KVisibility m124403r(@NotNull DescriptorVisibility descriptorVisibility) {
        Intrinsics.checkNotNullParameter(descriptorVisibility, "<this>");
        if (Intrinsics.m123810e(descriptorVisibility, DescriptorVisibilities.f160985e)) {
            return KVisibility.f160439d;
        }
        if (Intrinsics.m123810e(descriptorVisibility, DescriptorVisibilities.f160983c)) {
            return KVisibility.f160440e;
        }
        if (Intrinsics.m123810e(descriptorVisibility, DescriptorVisibilities.f160984d)) {
            return KVisibility.f160441f;
        }
        if (Intrinsics.m123810e(descriptorVisibility, DescriptorVisibilities.f160981a) || Intrinsics.m123810e(descriptorVisibility, DescriptorVisibilities.f160982b)) {
            return KVisibility.f160442g;
        }
        return null;
    }

    /* renamed from: s */
    public static final Object m124404s(ConstantValue<?> constantValue, ClassLoader classLoader) {
        if (constantValue instanceof AnnotationValue) {
            return m124401p(((AnnotationValue) constantValue).mo128819b());
        }
        if (constantValue instanceof ArrayValue) {
            return m124386a((ArrayValue) constantValue, classLoader);
        }
        if (constantValue instanceof EnumValue) {
            Pair<? extends ClassId, ? extends Name> pairMo128819b = ((EnumValue) constantValue).mo128819b();
            ClassId classIdM122967a = pairMo128819b.m122967a();
            Name nameM122968b = pairMo128819b.m122968b();
            Class clsM124400o = m124400o(classLoader, classIdM122967a, 0, 4, null);
            if (clsM124400o != null) {
                return C56189a2.m175361a(clsM124400o, nameM122968b.m127888b());
            }
            return null;
        }
        if (!(constantValue instanceof KClassValue)) {
            if ((constantValue instanceof ErrorValue) || (constantValue instanceof NullValue)) {
                return null;
            }
            return constantValue.mo128819b();
        }
        KClassValue.Value valueMo128819b = ((KClassValue) constantValue).mo128819b();
        if (valueMo128819b instanceof KClassValue.Value.NormalClass) {
            KClassValue.Value.NormalClass normalClass = (KClassValue.Value.NormalClass) valueMo128819b;
            return m124399n(classLoader, normalClass.m128854b(), normalClass.m128853a());
        }
        if (!(valueMo128819b instanceof KClassValue.Value.LocalClass)) {
            throw new NoWhenBranchMatchedException();
        }
        ClassifierDescriptor classifierDescriptorMo124677c = ((KClassValue.Value.LocalClass) valueMo128819b).m128852a().mo128792M0().mo124677c();
        ClassDescriptor classDescriptor = classifierDescriptorMo124677c instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124677c : null;
        if (classDescriptor != null) {
            return m124402q(classDescriptor);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List<? extends java.lang.annotation.Annotation>, java.util.List<java.lang.annotation.Annotation>] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List<java.lang.annotation.Annotation>] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList, java.util.Collection] */
    /* renamed from: t */
    public static final List<Annotation> m124405t(List<? extends Annotation> list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        List listM123518e;
        Iterable<Annotation> iterable = (Iterable) list;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return list;
        }
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.m123810e(JvmClassMappingKt.m123762b(JvmClassMappingKt.m123761a((Annotation) it.next())).getSimpleName(), FareFinderTestTags.Container)) {
                list = new ArrayList<>();
                for (Annotation annotation : iterable) {
                    Class clsM123762b = JvmClassMappingKt.m123762b(JvmClassMappingKt.m123761a(annotation));
                    if (!Intrinsics.m123810e(clsM123762b.getSimpleName(), FareFinderTestTags.Container) || clsM123762b.getAnnotation(RepeatableContainer.class) == null) {
                        listM123518e = C41062e.m123518e(annotation);
                    } else {
                        Object objInvoke = clsM123762b.getDeclaredMethod("value", null).invoke(annotation, null);
                        Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listM123518e = ArraysKt___ArraysJvmKt.m123146d((Annotation[]) objInvoke);
                    }
                    C41068k.m123544E(list, listM123518e);
                }
            }
        }
        return list;
    }
}
