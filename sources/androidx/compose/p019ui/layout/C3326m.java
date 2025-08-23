package androidx.compose.p019ui.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import p165d1.C21067m;

/* compiled from: ContentScale.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a\"\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\"\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\"\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\t"}, m122960d2 = {"Ld1/m;", "srcSize", "dstSize", "", PhoneLaunchActivity.TAG, "(JJ)F", "g", "h", "e", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.m */
/* loaded from: classes.dex */
public final class C3326m {
    /* renamed from: e */
    public static final float m14126e(long j14, long j15) {
        return C21067m.m61966g(j15) / C21067m.m61966g(j14);
    }

    /* renamed from: f */
    public static final float m14127f(long j14, long j15) {
        return Math.max(m14129h(j14, j15), m14126e(j14, j15));
    }

    /* renamed from: g */
    public static final float m14128g(long j14, long j15) {
        return Math.min(m14129h(j14, j15), m14126e(j14, j15));
    }

    /* renamed from: h */
    public static final float m14129h(long j14, long j15) {
        return C21067m.m61968i(j15) / C21067m.m61968i(j14);
    }
}
