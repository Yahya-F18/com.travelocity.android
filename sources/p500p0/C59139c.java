package p500p0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MutableVector.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;I)V", "fromIndex", "toIndex", "d", "(Ljava/util/List;II)V", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p0.c */
/* loaded from: classes.dex */
public final class C59139c {
    /* renamed from: c */
    public static final void m185095c(List<?> list, int i14) {
        int size = list.size();
        if (i14 < 0 || i14 >= size) {
            throw new IndexOutOfBoundsException("Index " + i14 + " is out of bounds. The list has " + size + " elements.");
        }
    }

    /* renamed from: d */
    public static final void m185096d(List<?> list, int i14, int i15) {
        int size = list.size();
        if (i14 > i15) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i14 + ") is greater than toIndex (" + i15 + ").");
        }
        if (i14 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i14 + ") is less than 0.");
        }
        if (i15 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i15 + ") is more than than the list size (" + size + ')');
    }
}
