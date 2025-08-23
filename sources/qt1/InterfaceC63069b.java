package qt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import rt1.InterfaceC65966c;

/* compiled from: SessionTimeoutHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lqt1/b;", "Lrt1/c;", "", "delayDuration", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qt1.b */
/* loaded from: classes18.dex */
public interface InterfaceC63069b extends InterfaceC65966c {

    /* compiled from: SessionTimeoutHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qt1.b$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m196304a(InterfaceC63069b interfaceC63069b, long j14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startNewTimer");
            }
            if ((i14 & 1) != 0) {
                j14 = 500;
            }
            interfaceC63069b.mo196303a(j14);
        }
    }

    /* renamed from: a */
    void mo196303a(long delayDuration);
}
