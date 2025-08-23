package iw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20875c0;
import cw3.C20881f0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Semaphore.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010\"\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010\"\u0014\u0010\u0019\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\f¨\u0006\u001a"}, m122960d2 = {"", "permits", "acquiredPermits", "Liw3/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)Liw3/h;", "", "id", "Liw3/m;", "prev", "j", "(JLiw3/m;)Liw3/m;", "I", "MAX_SPIN_CYCLES", "Lcw3/c0;", "b", "Lcw3/c0;", "PERMIT", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "TAKEN", "d", "BROKEN", "e", "CANCELLED", PhoneLaunchActivity.TAG, "SEGMENT_SIZE", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iw3.l */
/* loaded from: classes11.dex */
public final class C35710l {

    /* renamed from: a */
    public static final int f136701a = C20881f0.m61063e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* renamed from: b */
    @NotNull
    public static final C20875c0 f136702b = new C20875c0("PERMIT");

    /* renamed from: c */
    @NotNull
    public static final C20875c0 f136703c = new C20875c0("TAKEN");

    /* renamed from: d */
    @NotNull
    public static final C20875c0 f136704d = new C20875c0("BROKEN");

    /* renamed from: e */
    @NotNull
    public static final C20875c0 f136705e = new C20875c0("CANCELLED");

    /* renamed from: f */
    public static final int f136706f = C20881f0.m61063e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    @NotNull
    /* renamed from: a */
    public static final InterfaceC35706h m106840a(int i14, int i15) {
        return new C35709k(i14, i15);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC35706h m106841b(int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        return m106840a(i14, i15);
    }

    /* renamed from: j */
    public static final C35711m m106849j(long j14, C35711m c35711m) {
        return new C35711m(j14, c35711m, 0);
    }
}
