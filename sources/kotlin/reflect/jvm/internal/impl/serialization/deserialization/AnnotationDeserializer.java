package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.BooleanValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.CharValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.DoubleValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.FloatValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnnotationDeserializer.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class AnnotationDeserializer {

    /* renamed from: a */
    @NotNull
    public final ModuleDescriptor f163482a;

    /* renamed from: b */
    @NotNull
    public final NotFoundClasses f163483b;

    /* compiled from: AnnotationDeserializer.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f163484a;

        static {
            int[] iArr = new int[ProtoBuf.Annotation.Argument.Value.Type.values().length];
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f163484a = iArr;
        }
    }

    public AnnotationDeserializer(@NotNull ModuleDescriptor module, @NotNull NotFoundClasses notFoundClasses) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        this.f163482a = module;
        this.f163483b = notFoundClasses;
    }

    @NotNull
    /* renamed from: a */
    public final AnnotationDescriptor m129038a(@NotNull ProtoBuf.Annotation proto, @NotNull NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        ClassDescriptor classDescriptorM129042e = m129042e(NameResolverUtilKt.m129140a(nameResolver, proto.m126508w()));
        Map mapM123590j = C41077t.m123590j();
        if (proto.m126506t() != 0 && !ErrorUtils.m129900m(classDescriptorM129042e) && DescriptorUtils.m128616t(classDescriptorM129042e)) {
            Collection<ClassConstructorDescriptor> collectionMo124666p = classDescriptorM129042e.mo124666p();
            Intrinsics.checkNotNullExpressionValue(collectionMo124666p, "getConstructors(...)");
            ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) CollectionsKt.m123325b1(collectionMo124666p);
            if (classConstructorDescriptor != null) {
                List<ValueParameterDescriptor> listMo124814j = classConstructorDescriptor.mo124814j();
                Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
                List<ValueParameterDescriptor> list = listMo124814j;
                LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
                for (Object obj : list) {
                    linkedHashMap.put(((ValueParameterDescriptor) obj).getName(), obj);
                }
                List<ProtoBuf.Annotation.Argument> listM126507u = proto.m126507u();
                Intrinsics.checkNotNullExpressionValue(listM126507u, "getArgumentList(...)");
                ArrayList arrayList = new ArrayList();
                for (ProtoBuf.Annotation.Argument argument : listM126507u) {
                    Intrinsics.m123812g(argument);
                    Pair<Name, ConstantValue<?>> pairM129041d = m129041d(argument, linkedHashMap, nameResolver);
                    if (pairM129041d != null) {
                        arrayList.add(pairM129041d);
                    }
                }
                mapM123590j = C41077t.m123602v(arrayList);
            }
        }
        return new AnnotationDescriptorImpl(classDescriptorM129042e.mo124825t(), mapM123590j, SourceElement.f161032a);
    }

    /* renamed from: b */
    public final boolean m129039b(ConstantValue<?> constantValue, KotlinType kotlinType, ProtoBuf.Annotation.Argument.Value value) {
        ProtoBuf.Annotation.Argument.Value.Type typeM126568O = value.m126568O();
        int i14 = typeM126568O == null ? -1 : WhenMappings.f163484a[typeM126568O.ordinal()];
        if (i14 == 10) {
            ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
            ClassDescriptor classDescriptor = classifierDescriptorMo124677c instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124677c : null;
            return classDescriptor == null || KotlinBuiltIns.m124533l0(classDescriptor);
        }
        if (i14 != 13) {
            return Intrinsics.m123810e(constantValue.mo128809a(this.f163482a), kotlinType);
        }
        if (!(constantValue instanceof ArrayValue) || ((ArrayValue) constantValue).mo128819b().size() != value.m126560F().size()) {
            throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + constantValue).toString());
        }
        KotlinType kotlinTypeM124576k = m129040c().m124576k(kotlinType);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeM124576k, "getArrayElementType(...)");
        ArrayValue arrayValue = (ArrayValue) constantValue;
        Iterable iterableM123528o = C41063f.m123528o(arrayValue.mo128819b());
        if ((iterableM123528o instanceof Collection) && ((Collection) iterableM123528o).isEmpty()) {
            return true;
        }
        Iterator it = iterableM123528o.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            ConstantValue<?> constantValue2 = arrayValue.mo128819b().get(iNextInt);
            ProtoBuf.Annotation.Argument.Value valueM126558D = value.m126558D(iNextInt);
            Intrinsics.checkNotNullExpressionValue(valueM126558D, "getArrayElement(...)");
            if (!m129039b(constantValue2, kotlinTypeM124576k, valueM126558D)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public final KotlinBuiltIns m129040c() {
        return this.f163482a.mo124917q();
    }

    /* renamed from: d */
    public final Pair<Name, ConstantValue<?>> m129041d(ProtoBuf.Annotation.Argument argument, Map<Name, ? extends ValueParameterDescriptor> map, NameResolver nameResolver) {
        ValueParameterDescriptor valueParameterDescriptor = map.get(NameResolverUtilKt.m129141b(nameResolver, argument.m126519r()));
        if (valueParameterDescriptor == null) {
            return null;
        }
        Name nameM129141b = NameResolverUtilKt.m129141b(nameResolver, argument.m126519r());
        KotlinType type = valueParameterDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        ProtoBuf.Annotation.Argument.Value valueM126520t = argument.m126520t();
        Intrinsics.checkNotNullExpressionValue(valueM126520t, "getValue(...)");
        return new Pair<>(nameM129141b, m129044g(type, valueM126520t, nameResolver));
    }

    /* renamed from: e */
    public final ClassDescriptor m129042e(ClassId classId) {
        return FindClassInModuleKt.m124878d(this.f163482a, classId, this.f163483b);
    }

    @NotNull
    /* renamed from: f */
    public final ConstantValue<?> m129043f(@NotNull KotlinType expectedType, @NotNull ProtoBuf.Annotation.Argument.Value value, @NotNull NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Boolean boolMo127597d = Flags.f162688P.mo127597d(value.m126564K());
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        boolean zBooleanValue = boolMo127597d.booleanValue();
        ProtoBuf.Annotation.Argument.Value.Type typeM126568O = value.m126568O();
        switch (typeM126568O == null ? -1 : WhenMappings.f163484a[typeM126568O.ordinal()]) {
            case 1:
                byte bM126566M = (byte) value.m126566M();
                return zBooleanValue ? new UByteValue(bM126566M) : new ByteValue(bM126566M);
            case 2:
                return new CharValue((char) value.m126566M());
            case 3:
                short sM126566M = (short) value.m126566M();
                return zBooleanValue ? new UShortValue(sM126566M) : new ShortValue(sM126566M);
            case 4:
                int iM126566M = (int) value.m126566M();
                return zBooleanValue ? new UIntValue(iM126566M) : new IntValue(iM126566M);
            case 5:
                long jM126566M = value.m126566M();
                return zBooleanValue ? new ULongValue(jM126566M) : new LongValue(jM126566M);
            case 6:
                return new FloatValue(value.m126565L());
            case 7:
                return new DoubleValue(value.m126562I());
            case 8:
                return new BooleanValue(value.m126566M() != 0);
            case 9:
                return new StringValue(nameResolver.getString(value.m126567N()));
            case 10:
                return new KClassValue(NameResolverUtilKt.m129140a(nameResolver, value.m126561G()), value.m126557C());
            case 11:
                return new EnumValue(NameResolverUtilKt.m129140a(nameResolver, value.m126561G()), NameResolverUtilKt.m129141b(nameResolver, value.m126563J()));
            case 12:
                ProtoBuf.Annotation annotationM126556B = value.m126556B();
                Intrinsics.checkNotNullExpressionValue(annotationM126556B, "getAnnotation(...)");
                return new AnnotationValue(m129038a(annotationM126556B, nameResolver));
            case 13:
                ConstantValueFactory constantValueFactory = ConstantValueFactory.f163323a;
                List<ProtoBuf.Annotation.Argument.Value> listM126560F = value.m126560F();
                Intrinsics.checkNotNullExpressionValue(listM126560F, "getArrayElementList(...)");
                List<ProtoBuf.Annotation.Argument.Value> list = listM126560F;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (ProtoBuf.Annotation.Argument.Value value2 : list) {
                    SimpleType simpleTypeM124574i = m129040c().m124574i();
                    Intrinsics.checkNotNullExpressionValue(simpleTypeM124574i, "getAnyType(...)");
                    Intrinsics.m123812g(value2);
                    arrayList.add(m129043f(simpleTypeM124574i, value2, nameResolver));
                }
                return constantValueFactory.m128824c(arrayList, expectedType);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.m126568O() + " (expected " + expectedType + ')').toString());
        }
    }

    /* renamed from: g */
    public final ConstantValue<?> m129044g(KotlinType kotlinType, ProtoBuf.Annotation.Argument.Value value, NameResolver nameResolver) {
        ConstantValue<?> constantValueM129043f = m129043f(kotlinType, value, nameResolver);
        if (!m129039b(constantValueM129043f, kotlinType, value)) {
            constantValueM129043f = null;
        }
        if (constantValueM129043f != null) {
            return constantValueM129043f;
        }
        return ErrorValue.f163326b.m128829a("Unexpected argument value: actual type " + value.m126568O() + " != expected type " + kotlinType);
    }
}
