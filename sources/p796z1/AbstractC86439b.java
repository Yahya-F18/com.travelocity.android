package p796z1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: SegmentFinder.android.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0007¨\u0006\r"}, m122960d2 = {"Lz1/b;", "Lz1/d;", "<init>", "()V", "", "offset", PhoneLaunchActivity.TAG, "(I)I", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "d", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: z1.b */
/* loaded from: classes.dex */
public abstract class AbstractC86439b implements InterfaceC86441d {
    @Override // p796z1.InterfaceC86441d
    /* renamed from: a */
    public int mo271226a(int offset) {
        int iMo271231f = mo271231f(offset);
        if (iMo271231f == -1 || mo271231f(iMo271231f) == -1) {
            return -1;
        }
        return iMo271231f;
    }

    @Override // p796z1.InterfaceC86441d
    /* renamed from: b */
    public int mo271227b(int offset) {
        int iMo271230e = mo271230e(offset);
        if (iMo271230e == -1 || mo271230e(iMo271230e) == -1) {
            return -1;
        }
        return iMo271230e;
    }

    @Override // p796z1.InterfaceC86441d
    /* renamed from: c */
    public int mo271228c(int offset) {
        return mo271231f(offset);
    }

    @Override // p796z1.InterfaceC86441d
    /* renamed from: d */
    public int mo271229d(int offset) {
        return mo271230e(offset);
    }

    /* renamed from: e */
    public abstract int mo271230e(int offset);

    /* renamed from: f */
    public abstract int mo271231f(int offset);
}
