package rs2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import rs2.AbstractC65936k;

/* compiled from: MeSoPlaybackUpdateMessage.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "completedLoops", "maxVideoCompletedEventAllowed", "", "Lrs2/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)Ljava/util/List;", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rs2.l */
/* loaded from: classes2.dex */
public final class C65937l {
    /* renamed from: a */
    public static final List<AbstractC65936k> m206966a(int i14, int i15) {
        if (i14 < 1) {
            return C41063f.m123530q(AbstractC65936k.b.f264868e, new AbstractC65936k.a.C90101a(), new AbstractC65936k.a.b(), new AbstractC65936k.a.c(), new AbstractC65936k.OnVideoComplete(i15 == 1));
        }
        if (i14 < i15) {
            return C41062e.m123518e(new AbstractC65936k.OnVideoComplete(false));
        }
        return null;
    }

    /* renamed from: b */
    public static /* synthetic */ List m206967b(int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            i15 = 10;
        }
        return m206966a(i14, i15);
    }
}
