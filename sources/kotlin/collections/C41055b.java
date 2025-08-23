package kotlin.collections;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.Array;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArraysJVM.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"T", "", "reference", "", "size", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([Ljava/lang/Object;I)[Ljava/lang/Object;", "toIndex", "", "b", "(II)V", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/ArraysKt")
/* renamed from: kotlin.collections.b */
/* loaded from: classes11.dex */
public class C41055b {
    @NotNull
    /* renamed from: a */
    public static final <T> T[] m123401a(@NotNull T[] reference, int i14) throws NegativeArraySizeException {
        Intrinsics.checkNotNullParameter(reference, "reference");
        Object objNewInstance = Array.newInstance(reference.getClass().getComponentType(), i14);
        Intrinsics.m123813h(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (T[]) ((Object[]) objNewInstance);
    }

    @SinceKotlin
    /* renamed from: b */
    public static final void m123402b(int i14, int i15) {
        if (i14 <= i15) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i14 + ") is greater than size (" + i15 + ").");
    }
}
