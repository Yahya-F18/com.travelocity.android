package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;

/* compiled from: Platform.common.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\n*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0012*\u00020\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lpw3/f;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpw3/f;)Ljava/util/Set;", "", "", "b", "(Ljava/util/List;)[Lpw3/f;", "Lkotlin/reflect/KClass;", "", PhoneLaunchActivity.TAG, "(Lkotlin/reflect/KClass;)Ljava/lang/Void;", "e", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "className", "d", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/reflect/KType;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;", "Lkotlin/reflect/KTypeProjection;", "g", "(Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/KType;", "[Lpw3/f;", "EMPTY_DESCRIPTOR_ARRAY", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.c2 */
/* loaded from: classes11.dex */
public final class C66201c2 {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC61517f[] f265700a = new InterfaceC61517f[0];

    @NotNull
    /* renamed from: a */
    public static final Set<String> m207648a(@NotNull InterfaceC61517f interfaceC61517f) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        if (interfaceC61517f instanceof InterfaceC66253n) {
            return ((InterfaceC66253n) interfaceC61517f).mo192123a();
        }
        HashSet hashSet = new HashSet(interfaceC61517f.getElementsCount());
        int elementsCount = interfaceC61517f.getElementsCount();
        for (int i14 = 0; i14 < elementsCount; i14++) {
            hashSet.add(interfaceC61517f.mo192111f(i14));
        }
        return hashSet;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC61517f[] m207649b(List<? extends InterfaceC61517f> list) {
        InterfaceC61517f[] interfaceC61517fArr;
        List<? extends InterfaceC61517f> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (interfaceC61517fArr = (InterfaceC61517f[]) list.toArray(new InterfaceC61517f[0])) == null) ? f265700a : interfaceC61517fArr;
    }

    @NotNull
    /* renamed from: c */
    public static final KClass<Object> m207650c(@NotNull KType kType) {
        Intrinsics.checkNotNullParameter(kType, "<this>");
        KClassifier kClassifierMo123898g = kType.mo123898g();
        if (kClassifierMo123898g instanceof KClass) {
            return (KClass) kClassifierMo123898g;
        }
        if (!(kClassifierMo123898g instanceof KTypeParameter)) {
            throw new IllegalArgumentException("Only KClass supported as classifier, got " + kClassifierMo123898g);
        }
        throw new IllegalArgumentException("Captured type parameter " + kClassifierMo123898g + " from generic non-reified function. Such functionality cannot be supported because " + kClassifierMo123898g + " is erased, either specify serializer explicitly or make calling function inline with reified " + kClassifierMo123898g + '.');
    }

    @NotNull
    /* renamed from: d */
    public static final String m207651d(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return "Serializer for class '" + className + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    @NotNull
    /* renamed from: e */
    public static final String m207652e(@NotNull KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        String strMo123794y = kClass.mo123794y();
        if (strMo123794y == null) {
            strMo123794y = "<local class name not available>";
        }
        return m207651d(strMo123794y);
    }

    @NotNull
    /* renamed from: f */
    public static final Void m207653f(@NotNull KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        throw new SerializationException(m207652e(kClass));
    }

    @NotNull
    /* renamed from: g */
    public static final KType m207654g(@NotNull KTypeProjection kTypeProjection) {
        Intrinsics.checkNotNullParameter(kTypeProjection, "<this>");
        KType kTypeM123997c = kTypeProjection.m123997c();
        if (kTypeM123997c != null) {
            return kTypeM123997c;
        }
        throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + kTypeProjection.m123997c()).toString());
    }
}
