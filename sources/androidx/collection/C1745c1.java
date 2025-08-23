package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p626u.C74594a;

/* compiled from: SparseArrayCompat.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"E", "Landroidx/collection/b1;", "", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/collection/b1;I)Ljava/lang/Object;", "", "d", "(Landroidx/collection/b1;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "DELETED", "collection"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.c1 */
/* loaded from: classes.dex */
public final class C1745c1 {

    /* renamed from: a */
    @NotNull
    public static final Object f8514a = new Object();

    /* renamed from: c */
    public static final <E> E m6017c(@NotNull C1742b1<E> c1742b1, int i14) {
        E e14;
        Intrinsics.checkNotNullParameter(c1742b1, "<this>");
        int iM234674a = C74594a.m234674a(c1742b1.keys, c1742b1.size, i14);
        if (iM234674a < 0 || (e14 = (E) c1742b1.values[iM234674a]) == f8514a) {
            return null;
        }
        return e14;
    }

    /* renamed from: d */
    public static final <E> void m6018d(C1742b1<E> c1742b1) {
        int i14 = c1742b1.size;
        int[] iArr = c1742b1.keys;
        Object[] objArr = c1742b1.values;
        int i15 = 0;
        for (int i16 = 0; i16 < i14; i16++) {
            Object obj = objArr[i16];
            if (obj != f8514a) {
                if (i16 != i15) {
                    iArr[i15] = iArr[i16];
                    objArr[i15] = obj;
                    objArr[i16] = null;
                }
                i15++;
            }
        }
        c1742b1.garbage = false;
        c1742b1.size = i15;
    }
}
