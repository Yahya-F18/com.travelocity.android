package p591s0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrieNode.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aG\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007*\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00002\u000e\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001aO\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007*\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007*\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u000e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "shift", PhoneLaunchActivity.TAG, "(II)I", "K", "V", "", "", "keyIndex", Element.JSON_PROPERTY_KEY, "value", "g", "([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;", "nodeIndex", "Ls0/t;", "newNode", "j", "([Ljava/lang/Object;IILs0/t;)[Ljava/lang/Object;", "k", "([Ljava/lang/Object;IILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;", "h", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "i", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.x */
/* loaded from: classes.dex */
public final class C66948x {
    /* renamed from: f */
    public static final int m209872f(int i14, int i15) {
        return (i14 >> i15) & 31;
    }

    /* renamed from: g */
    public static final <K, V> Object[] m209873g(Object[] objArr, int i14, K k14, V v14) {
        Object[] objArr2 = new Object[objArr.length + 2];
        ArraysKt___ArraysJvmKt.m123158p(objArr, objArr2, 0, 0, i14, 6, null);
        ArraysKt___ArraysJvmKt.m123154l(objArr, objArr2, i14 + 2, i14, objArr.length);
        objArr2[i14] = k14;
        objArr2[i14 + 1] = v14;
        return objArr2;
    }

    /* renamed from: h */
    public static final Object[] m209874h(Object[] objArr, int i14) {
        Object[] objArr2 = new Object[objArr.length - 2];
        ArraysKt___ArraysJvmKt.m123158p(objArr, objArr2, 0, 0, i14, 6, null);
        ArraysKt___ArraysJvmKt.m123154l(objArr, objArr2, i14, i14 + 2, objArr.length);
        return objArr2;
    }

    /* renamed from: i */
    public static final Object[] m209875i(Object[] objArr, int i14) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ArraysKt___ArraysJvmKt.m123158p(objArr, objArr2, 0, 0, i14, 6, null);
        ArraysKt___ArraysJvmKt.m123154l(objArr, objArr2, i14, i14 + 1, objArr.length);
        return objArr2;
    }

    /* renamed from: j */
    public static final Object[] m209876j(Object[] objArr, int i14, int i15, C66944t<?, ?> c66944t) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ArraysKt___ArraysJvmKt.m123158p(objArr, objArr2, 0, 0, i14, 6, null);
        ArraysKt___ArraysJvmKt.m123154l(objArr, objArr2, i14, i14 + 2, i15);
        objArr2[i15 - 2] = c66944t;
        ArraysKt___ArraysJvmKt.m123154l(objArr, objArr2, i15 - 1, i15, objArr.length);
        return objArr2;
    }

    /* renamed from: k */
    public static final <K, V> Object[] m209877k(Object[] objArr, int i14, int i15, K k14, V v14) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        ArraysKt___ArraysJvmKt.m123154l(objArrCopyOf, objArrCopyOf, i14 + 2, i14 + 1, objArr.length);
        ArraysKt___ArraysJvmKt.m123154l(objArrCopyOf, objArrCopyOf, i15 + 2, i15, i14);
        objArrCopyOf[i15] = k14;
        objArrCopyOf[i15 + 1] = v14;
        return objArrCopyOf;
    }
}
