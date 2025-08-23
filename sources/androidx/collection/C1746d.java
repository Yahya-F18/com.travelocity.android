package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p626u.C74594a;

/* compiled from: ArraySet.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"E", "Landroidx/collection/b;", "", "hash", "b", "(Landroidx/collection/b;I)I", "", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/collection/b;Ljava/lang/Object;I)I", "d", "(Landroidx/collection/b;)I", "size", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/collection/b;I)V", "collection"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.collection.d */
/* loaded from: classes.dex */
public final class C1746d {
    /* renamed from: a */
    public static final <E> void m6019a(@NotNull C1740b<E> c1740b, int i14) {
        Intrinsics.checkNotNullParameter(c1740b, "<this>");
        c1740b.m5983s(new int[i14]);
        c1740b.m5982q(new Object[i14]);
    }

    /* renamed from: b */
    public static final <E> int m6020b(@NotNull C1740b<E> c1740b, int i14) {
        Intrinsics.checkNotNullParameter(c1740b, "<this>");
        try {
            return C74594a.m234674a(c1740b.getHashes(), c1740b.m5980o(), i14);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public static final <E> int m6021c(@NotNull C1740b<E> c1740b, Object obj, int i14) {
        Intrinsics.checkNotNullParameter(c1740b, "<this>");
        int iM5980o = c1740b.m5980o();
        if (iM5980o == 0) {
            return -1;
        }
        int iM6020b = m6020b(c1740b, i14);
        if (iM6020b < 0 || Intrinsics.m123810e(obj, c1740b.getArray()[iM6020b])) {
            return iM6020b;
        }
        int i15 = iM6020b + 1;
        while (i15 < iM5980o && c1740b.getHashes()[i15] == i14) {
            if (Intrinsics.m123810e(obj, c1740b.getArray()[i15])) {
                return i15;
            }
            i15++;
        }
        for (int i16 = iM6020b - 1; i16 >= 0 && c1740b.getHashes()[i16] == i14; i16--) {
            if (Intrinsics.m123810e(obj, c1740b.getArray()[i16])) {
                return i16;
            }
        }
        return ~i15;
    }

    /* renamed from: d */
    public static final <E> int m6022d(@NotNull C1740b<E> c1740b) {
        Intrinsics.checkNotNullParameter(c1740b, "<this>");
        return m6021c(c1740b, null, 0);
    }
}
