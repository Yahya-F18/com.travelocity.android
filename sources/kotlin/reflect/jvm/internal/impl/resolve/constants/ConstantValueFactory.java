package kotlin.reflect.jvm.internal.impl.resolve.constants;

import iv3.C35665a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstantValueFactory.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ConstantValueFactory {

    /* renamed from: a */
    @NotNull
    public static final ConstantValueFactory f163323a = new ConstantValueFactory();

    private ConstantValueFactory() {
    }

    /* renamed from: d */
    public static final KotlinType m128821d(PrimitiveType primitiveType, ModuleDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SimpleType simpleTypeM124561O = it.mo124917q().m124561O(primitiveType);
        Intrinsics.checkNotNullExpressionValue(simpleTypeM124561O, "getPrimitiveArrayKotlinType(...)");
        return simpleTypeM124561O;
    }

    /* renamed from: f */
    public static /* synthetic */ ConstantValue m128822f(ConstantValueFactory constantValueFactory, Object obj, ModuleDescriptor moduleDescriptor, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            moduleDescriptor = null;
        }
        return constantValueFactory.m128825e(obj, moduleDescriptor);
    }

    /* renamed from: b */
    public final ArrayValue m128823b(List<?> list, ModuleDescriptor moduleDescriptor, PrimitiveType primitiveType) {
        List listQ1 = CollectionsKt.m123352q1(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listQ1.iterator();
        while (it.hasNext()) {
            ConstantValue constantValueM128822f = m128822f(this, it.next(), null, 2, null);
            if (constantValueM128822f != null) {
                arrayList.add(constantValueM128822f);
            }
        }
        if (moduleDescriptor == null) {
            return new ArrayValue(arrayList, new C35665a(primitiveType));
        }
        SimpleType simpleTypeM124561O = moduleDescriptor.mo124917q().m124561O(primitiveType);
        Intrinsics.checkNotNullExpressionValue(simpleTypeM124561O, "getPrimitiveArrayKotlinType(...)");
        return new TypedArrayValue(arrayList, simpleTypeM124561O);
    }

    @NotNull
    /* renamed from: c */
    public final ArrayValue m128824c(@NotNull List<? extends ConstantValue<?>> value, @NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        return new TypedArrayValue(value, type);
    }

    /* renamed from: e */
    public final ConstantValue<?> m128825e(Object obj, ModuleDescriptor moduleDescriptor) {
        if (obj instanceof Byte) {
            return new ByteValue(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new ShortValue(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new IntValue(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new LongValue(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new CharValue(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new FloatValue(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new DoubleValue(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new BooleanValue(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new StringValue((String) obj);
        }
        if (obj instanceof byte[]) {
            return m128823b(ArraysKt___ArraysKt.m123238W0((byte[]) obj), moduleDescriptor, PrimitiveType.f160676l);
        }
        if (obj instanceof short[]) {
            return m128823b(ArraysKt___ArraysKt.m123252d1((short[]) obj), moduleDescriptor, PrimitiveType.f160677m);
        }
        if (obj instanceof int[]) {
            return m128823b(ArraysKt___ArraysKt.m123246a1((int[]) obj), moduleDescriptor, PrimitiveType.f160678n);
        }
        if (obj instanceof long[]) {
            return m128823b(ArraysKt___ArraysKt.m123248b1((long[]) obj), moduleDescriptor, PrimitiveType.f160680p);
        }
        if (obj instanceof char[]) {
            return m128823b(ArraysKt___ArraysKt.m123240X0((char[]) obj), moduleDescriptor, PrimitiveType.f160675k);
        }
        if (obj instanceof float[]) {
            return m128823b(ArraysKt___ArraysKt.m123244Z0((float[]) obj), moduleDescriptor, PrimitiveType.f160679o);
        }
        if (obj instanceof double[]) {
            return m128823b(ArraysKt___ArraysKt.m123242Y0((double[]) obj), moduleDescriptor, PrimitiveType.f160681q);
        }
        if (obj instanceof boolean[]) {
            return m128823b(ArraysKt___ArraysKt.m123254e1((boolean[]) obj), moduleDescriptor, PrimitiveType.f160674j);
        }
        if (obj == null) {
            return new NullValue();
        }
        return null;
    }
}
