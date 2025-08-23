package androidx.compose.foundation.text.input.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: EditingBuffer.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\"\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0005"}, m122960d2 = {"Lx1/t0;", "target", "deleted", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJ)J", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.k0 */
/* loaded from: classes.dex */
public final class C2463k0 {
    /* renamed from: a */
    public static final long m9520a(long j14, long j15) {
        int iM257763j;
        int iM257765l = C81433t0.m257765l(j14);
        int iM257764k = C81433t0.m257764k(j14);
        if (C81433t0.m257769p(j15, j14)) {
            if (C81433t0.m257757d(j15, j14)) {
                iM257765l = C81433t0.m257765l(j15);
                iM257764k = iM257765l;
            } else {
                if (C81433t0.m257757d(j14, j15)) {
                    iM257763j = C81433t0.m257763j(j15);
                } else if (C81433t0.m257758e(j15, iM257765l)) {
                    iM257765l = C81433t0.m257765l(j15);
                    iM257763j = C81433t0.m257763j(j15);
                } else {
                    iM257764k = C81433t0.m257765l(j15);
                }
                iM257764k -= iM257763j;
            }
        } else if (iM257764k > C81433t0.m257765l(j15)) {
            iM257765l -= C81433t0.m257763j(j15);
            iM257763j = C81433t0.m257763j(j15);
            iM257764k -= iM257763j;
        }
        return C81435u0.m257778b(iM257765l, iM257764k);
    }
}
