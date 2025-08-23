package p436n1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42776y;
import p396l2.C42777z;
import p436n1.C53534c;
import p461o1.C56809a;

/* compiled from: VelocityTracker.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u0012\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R(\u0010\u001e\u001a\u00020\u00068\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001c\u0010\u001dR\"\u0010!\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m122960d2 = {"Ln1/d;", "", "<init>", "()V", "", "timeMillis", "Ld1/g;", "position", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJ)V", "Ll2/y;", "b", "()J", "maximumVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)J", PhoneLaunchActivity.TAG, "Ln1/c$a;", "Ln1/c$a;", "getStrategy$annotations", "strategy", "Ln1/c;", "Ln1/c;", "xVelocityTracker", "yVelocityTracker", "d", "J", "g", "(J)V", "currentPointerPositionAccumulator", "e", "h", "lastMoveEventTimeStamp", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n1.d */
/* loaded from: classes.dex */
public final class C53535d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C53534c.a strategy;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C53534c xVelocityTracker;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C53534c yVelocityTracker;

    /* renamed from: d, reason: from kotlin metadata */
    public long currentPointerPositionAccumulator;

    /* renamed from: e, reason: from kotlin metadata */
    public long lastMoveEventTimeStamp;

    public C53535d() {
        C53534c.a aVar = C53536e.m167771h() ? C53534c.a.Impulse : C53534c.a.Lsq2;
        this.strategy = aVar;
        boolean z14 = false;
        int i14 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.xVelocityTracker = new C53534c(z14, aVar, i14, defaultConstructorMarker);
        this.yVelocityTracker = new C53534c(z14, aVar, i14, defaultConstructorMarker);
        this.currentPointerPositionAccumulator = C21061g.INSTANCE.m61908c();
    }

    /* renamed from: a */
    public final void m167756a(long timeMillis, long position) {
        this.xVelocityTracker.m167750a(timeMillis, C21061g.m61896m(position));
        this.yVelocityTracker.m167750a(timeMillis, C21061g.m61897n(position));
    }

    /* renamed from: b */
    public final long m167757b() {
        return m167758c(C42777z.m134909a(Float.MAX_VALUE, Float.MAX_VALUE));
    }

    /* renamed from: c */
    public final long m167758c(long maximumVelocity) {
        if (!(C42776y.m134900h(maximumVelocity) > 0.0f && C42776y.m134901i(maximumVelocity) > 0.0f)) {
            C56809a.m177183b("maximumVelocity should be a positive value. You specified=" + ((Object) C42776y.m134906n(maximumVelocity)));
        }
        return C42777z.m134909a(this.xVelocityTracker.m167753d(C42776y.m134900h(maximumVelocity)), this.yVelocityTracker.m167753d(C42776y.m134901i(maximumVelocity)));
    }

    /* renamed from: d, reason: from getter */
    public final long getCurrentPointerPositionAccumulator() {
        return this.currentPointerPositionAccumulator;
    }

    /* renamed from: e, reason: from getter */
    public final long getLastMoveEventTimeStamp() {
        return this.lastMoveEventTimeStamp;
    }

    /* renamed from: f */
    public final void m167761f() {
        this.xVelocityTracker.m167754e();
        this.yVelocityTracker.m167754e();
        this.lastMoveEventTimeStamp = 0L;
    }

    /* renamed from: g */
    public final void m167762g(long j14) {
        this.currentPointerPositionAccumulator = j14;
    }

    /* renamed from: h */
    public final void m167763h(long j14) {
        this.lastMoveEventTimeStamp = j14;
    }
}
