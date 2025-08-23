package androidx.work;

import androidx.work.C4902g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayCreatingInputMerger.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/work/ArrayCreatingInputMerger;", "Landroidx/work/n;", "<init>", "()V", "", "Landroidx/work/g;", "inputs", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Landroidx/work/g;", "", "array1", "array2", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "array", "obj", "Ljava/lang/Class;", "valueClass", "b", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "d", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ArrayCreatingInputMerger extends AbstractC4947n {
    @Override // androidx.work.AbstractC4947n
    @NotNull
    /* renamed from: a */
    public C4902g mo23308a(@NotNull List<C4902g> inputs) throws Throwable {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        C4902g.a aVar = new C4902g.a();
        HashMap map = new HashMap();
        Iterator<C4902g> it = inputs.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapM23393i = it.next().m23393i();
            Intrinsics.checkNotNullExpressionValue(mapM23393i, "input.keyValueMap");
            for (Map.Entry<String, Object> entry : mapM23393i.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                Class cls = value != null ? value.getClass() : String.class;
                Object obj = map.get(key);
                Intrinsics.checkNotNullExpressionValue(key, "key");
                if (obj != null) {
                    Class<?> cls2 = obj.getClass();
                    if (Intrinsics.m123810e(cls2, cls)) {
                        Intrinsics.checkNotNullExpressionValue(value, "value");
                        value = m23310c(obj, value);
                    } else {
                        if (!Intrinsics.m123810e(cls2.getComponentType(), cls)) {
                            throw new IllegalArgumentException();
                        }
                        value = m23309b(obj, value, cls);
                    }
                } else if (!cls.isArray()) {
                    value = m23311d(value, cls);
                }
                Intrinsics.checkNotNullExpressionValue(value, "if (existingValue == nul…      }\n                }");
                map.put(key, value);
            }
        }
        aVar.m23398c(map);
        C4902g c4902gM23396a = aVar.m23396a();
        Intrinsics.checkNotNullExpressionValue(c4902gM23396a, "output.build()");
        return c4902gM23396a;
    }

    /* renamed from: b */
    public final Object m23309b(Object array, Object obj, Class<?> valueClass) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        int length = Array.getLength(array);
        Object newArray = Array.newInstance(valueClass, length + 1);
        System.arraycopy(array, 0, newArray, 0, length);
        Array.set(newArray, length, obj);
        Intrinsics.checkNotNullExpressionValue(newArray, "newArray");
        return newArray;
    }

    /* renamed from: c */
    public final Object m23310c(Object array1, Object array2) throws NegativeArraySizeException {
        int length = Array.getLength(array1);
        int length2 = Array.getLength(array2);
        Class<?> componentType = array1.getClass().getComponentType();
        Intrinsics.m123812g(componentType);
        Object newArray = Array.newInstance(componentType, length + length2);
        System.arraycopy(array1, 0, newArray, 0, length);
        System.arraycopy(array2, 0, newArray, length, length2);
        Intrinsics.checkNotNullExpressionValue(newArray, "newArray");
        return newArray;
    }

    /* renamed from: d */
    public final Object m23311d(Object obj, Class<?> valueClass) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object newArray = Array.newInstance(valueClass, 1);
        Array.set(newArray, 0, obj);
        Intrinsics.checkNotNullExpressionValue(newArray, "newArray");
        return newArray;
    }
}
