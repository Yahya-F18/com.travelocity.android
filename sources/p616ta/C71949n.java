package p616ta;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemoryCache.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lta/n;", "Lta/p;", "", "maxSizeBytes", "", "expireAfterMillis", "<init>", "(IJ)V", "Lta/m;", "d", "()Lta/m;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ta.n */
/* loaded from: classes12.dex */
public final class C71949n extends AbstractC71951p {

    /* renamed from: b, reason: from kotlin metadata */
    public final int maxSizeBytes;

    /* renamed from: c, reason: from kotlin metadata */
    public final long expireAfterMillis;

    public /* synthetic */ C71949n(int i14, long j14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? Integer.MAX_VALUE : i14, (i15 & 2) != 0 ? -1L : j14);
    }

    @Override // p616ta.AbstractC71951p
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C71948m mo224558b() {
        return new C71948m(this.maxSizeBytes, this.expireAfterMillis);
    }

    @JvmOverloads
    public C71949n(int i14, long j14) {
        this.maxSizeBytes = i14;
        this.expireAfterMillis = j14;
    }
}
