package p199e4;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: SingleProcessDataStore.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Le4/b;", "T", "Le4/m;", "value", "", "hashCode", "<init>", "(Ljava/lang/Object;I)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "I", "getHashCode", "()I", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: e4.b */
/* loaded from: classes.dex */
public final class C23921b<T> extends AbstractC23932m<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final T value;

    /* renamed from: b, reason: from kotlin metadata */
    public final int hashCode;

    public C23921b(T t14, int i14) {
        super(null);
        this.value = t14;
        this.hashCode = i14;
    }

    /* renamed from: a */
    public final void m70350a() {
        T t14 = this.value;
        if (!((t14 != null ? t14.hashCode() : 0) == this.hashCode)) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    /* renamed from: b */
    public final T m70351b() {
        return this.value;
    }
}
