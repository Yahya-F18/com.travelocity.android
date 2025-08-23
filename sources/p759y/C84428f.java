package p759y;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: ContextMenuPopupPositionProvider.android.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u001a1\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\t\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\f\u001a'\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a'\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\f¨\u0006\u0010"}, m122960d2 = {"", "position", "popupLength", "windowLength", "", "closeAffinity", "b", "(IIIZ)I", "h", "(IIIZ)Z", "g", "e", "(IIZ)I", "d", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y.f */
/* loaded from: classes.dex */
public final class C84428f {
    /* renamed from: a */
    public static final int m265638a(int i14, int i15, boolean z14) {
        return m265643f(i14, i15, !z14);
    }

    /* renamed from: b */
    public static final int m265639b(int i14, int i15, int i16, boolean z14) {
        return i15 >= i16 ? m265643f(i15, i16, z14) : m265644g(i14, i15, i16, z14) ? m265642e(i14, i15, z14) : m265645h(i14, i15, i16, z14) ? m265641d(i14, i15, z14) : m265638a(i15, i16, z14);
    }

    /* renamed from: c */
    public static /* synthetic */ int m265640c(int i14, int i15, int i16, boolean z14, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            z14 = true;
        }
        return m265639b(i14, i15, i16, z14);
    }

    /* renamed from: d */
    public static final int m265641d(int i14, int i15, boolean z14) {
        return m265642e(i14, i15, !z14);
    }

    /* renamed from: e */
    public static final int m265642e(int i14, int i15, boolean z14) {
        return z14 ? i14 : i14 - i15;
    }

    /* renamed from: f */
    public static final int m265643f(int i14, int i15, boolean z14) {
        if (z14) {
            return 0;
        }
        return i15 - i14;
    }

    /* renamed from: g */
    public static final boolean m265644g(int i14, int i15, int i16, boolean z14) {
        return m265645h(i14, i15, i16, !z14);
    }

    /* renamed from: h */
    public static final boolean m265645h(int i14, int i15, int i16, boolean z14) {
        return z14 ? i15 <= i14 : i16 - i15 > i14;
    }
}
