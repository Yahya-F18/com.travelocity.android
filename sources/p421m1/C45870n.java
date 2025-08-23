package p421m1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21067m;
import p396l2.C42769r;

/* compiled from: PointerEvent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u001d\u0010\u000e\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001e\u0010\u0012\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a$\u0010\u0016\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Lm1/x;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "j", "k", "Ld1/g;", "g", "(Lm1/x;)J", "h", "ignoreConsumed", "i", "(Lm1/x;Z)J", "Ll2/r;", "size", "e", "(Lm1/x;J)Z", "Ld1/m;", "extendedTouchPadding", PhoneLaunchActivity.TAG, "(Lm1/x;JJ)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.n */
/* loaded from: classes.dex */
public final class C45870n {
    /* renamed from: a */
    public static final boolean m144487a(@NotNull PointerInputChange c45883x) {
        return (c45883x.m144584p() || c45883x.getPreviousPressed() || !c45883x.getPressed()) ? false : true;
    }

    /* renamed from: b */
    public static final boolean m144488b(@NotNull PointerInputChange c45883x) {
        return !c45883x.getPreviousPressed() && c45883x.getPressed();
    }

    /* renamed from: c */
    public static final boolean m144489c(@NotNull PointerInputChange c45883x) {
        return (c45883x.m144584p() || !c45883x.getPreviousPressed() || c45883x.getPressed()) ? false : true;
    }

    /* renamed from: d */
    public static final boolean m144490d(@NotNull PointerInputChange c45883x) {
        return c45883x.getPreviousPressed() && !c45883x.getPressed();
    }

    @Deprecated
    /* renamed from: e */
    public static final boolean m144491e(@NotNull PointerInputChange c45883x, long j14) {
        long jM144576h = c45883x.getPosition();
        float fM61896m = C21061g.m61896m(jM144576h);
        float fM61897n = C21061g.m61897n(jM144576h);
        return fM61896m < 0.0f || fM61896m > ((float) C42769r.m134846g(j14)) || fM61897n < 0.0f || fM61897n > ((float) C42769r.m134845f(j14));
    }

    /* renamed from: f */
    public static final boolean m144492f(@NotNull PointerInputChange c45883x, long j14, long j15) {
        if (!C45861i0.m144447g(c45883x.getType(), C45861i0.INSTANCE.m144453d())) {
            return m144491e(c45883x, j14);
        }
        long jM144576h = c45883x.getPosition();
        float fM61896m = C21061g.m61896m(jM144576h);
        float fM61897n = C21061g.m61897n(jM144576h);
        return fM61896m < (-C21067m.m61968i(j15)) || fM61896m > ((float) C42769r.m134846g(j14)) + C21067m.m61968i(j15) || fM61897n < (-C21067m.m61966g(j15)) || fM61897n > ((float) C42769r.m134845f(j14)) + C21067m.m61966g(j15);
    }

    /* renamed from: g */
    public static final long m144493g(@NotNull PointerInputChange c45883x) {
        return m144495i(c45883x, false);
    }

    /* renamed from: h */
    public static final long m144494h(@NotNull PointerInputChange c45883x) {
        return m144495i(c45883x, true);
    }

    /* renamed from: i */
    public static final long m144495i(PointerInputChange c45883x, boolean z14) {
        return (z14 || !c45883x.m144584p()) ? C21061g.m61900q(c45883x.getPosition(), c45883x.getPreviousPosition()) : C21061g.INSTANCE.m61908c();
    }

    /* renamed from: j */
    public static final boolean m144496j(@NotNull PointerInputChange c45883x) {
        return !C21061g.m61893j(m144495i(c45883x, false), C21061g.INSTANCE.m61908c());
    }

    /* renamed from: k */
    public static final boolean m144497k(@NotNull PointerInputChange c45883x) {
        return !C21061g.m61893j(m144495i(c45883x, true), C21061g.INSTANCE.m61908c());
    }
}
