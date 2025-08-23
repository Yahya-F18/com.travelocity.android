package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;

/* compiled from: CollectionSerializers.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b!\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005H ¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00028\u0000H ¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058 X \u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lrw3/l2;", "Array", "", "<init>", "()V", "", "requiredCapacity", "", "b", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "d", "()I", "position", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: rw3.l2 */
/* loaded from: classes11.dex */
public abstract class AbstractC66246l2<Array> {
    /* renamed from: c */
    public static /* synthetic */ void m207774c(AbstractC66246l2 abstractC66246l2, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureCapacity");
        }
        if ((i15 & 1) != 0) {
            i14 = abstractC66246l2.mo207565d() + 1;
        }
        abstractC66246l2.mo207564b(i14);
    }

    /* renamed from: a */
    public abstract Array mo207563a();

    /* renamed from: b */
    public abstract void mo207564b(int requiredCapacity);

    /* renamed from: d */
    public abstract int mo207565d();
}
