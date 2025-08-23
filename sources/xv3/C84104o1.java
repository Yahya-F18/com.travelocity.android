package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20875c0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.common.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006*\u001e\b\u0002\u0010\f\u001a\u0004\b\u0000\u0010\n\"\b\u0012\u0004\u0012\u00028\u00000\u000b2\b\u0012\u0004\u0012\u00028\u00000\u000b¨\u0006\r"}, m122960d2 = {"", "timeMillis", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)J", "Lcw3/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcw3/c0;", "DISPOSED_TASK", "b", "CLOSED_EMPTY", "T", "Lcw3/p;", "Queue", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.o1 */
/* loaded from: classes11.dex */
public final class C84104o1 {

    /* renamed from: a */
    @NotNull
    public static final C20875c0 f346795a = new C20875c0("REMOVED_TASK");

    /* renamed from: b */
    @NotNull
    public static final C20875c0 f346796b = new C20875c0("CLOSED_EMPTY");

    /* renamed from: c */
    public static final long m264680c(long j14) {
        if (j14 <= 0) {
            return 0L;
        }
        if (j14 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j14 * 1000000;
    }
}
