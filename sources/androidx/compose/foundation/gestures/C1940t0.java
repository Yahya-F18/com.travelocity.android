package androidx.compose.foundation.gestures;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p421m1.PointerInputChange;

/* compiled from: DragGestureDetector.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u00020\u0007*\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00020\u0007*\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\n\u0010\tJ%\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0007H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/foundation/gestures/t0;", "", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "<init>", "(Landroidx/compose/foundation/gestures/c0;)V", "Ld1/g;", "", "d", "(J)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lm1/x;", "dragEvent", "touchSlop", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;F)Ld1/g;", "", "e", "()V", "b", "(F)J", "Landroidx/compose/foundation/gestures/c0;", "getOrientation", "()Landroidx/compose/foundation/gestures/c0;", "J", "totalPositionChange", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.t0 */
/* loaded from: classes.dex */
public final class C1940t0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final EnumC1906c0 orientation;

    /* renamed from: b, reason: from kotlin metadata */
    public long totalPositionChange;

    /* JADX WARN: Multi-variable type inference failed */
    public C1940t0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final C21061g m7094a(@NotNull PointerInputChange dragEvent, float touchSlop) {
        long jM61901r = C21061g.m61901r(this.totalPositionChange, C21061g.m61900q(dragEvent.getPosition(), dragEvent.getPreviousPosition()));
        this.totalPositionChange = jM61901r;
        if ((this.orientation == null ? C21061g.m61894k(jM61901r) : Math.abs(m7097d(jM61901r))) >= touchSlop) {
            return C21061g.m61887d(m7095b(touchSlop));
        }
        return null;
    }

    /* renamed from: b */
    public final long m7095b(float touchSlop) {
        if (this.orientation == null) {
            long j14 = this.totalPositionChange;
            return C21061g.m61900q(this.totalPositionChange, C21061g.m61902s(C21061g.m61891h(j14, C21061g.m61894k(j14)), touchSlop));
        }
        float fM7097d = m7097d(this.totalPositionChange) - (Math.signum(m7097d(this.totalPositionChange)) * touchSlop);
        float fM7096c = m7096c(this.totalPositionChange);
        return this.orientation == EnumC1906c0.Horizontal ? C21062h.m61909a(fM7097d, fM7096c) : C21062h.m61909a(fM7096c, fM7097d);
    }

    /* renamed from: c */
    public final float m7096c(long j14) {
        return this.orientation == EnumC1906c0.Horizontal ? C21061g.m61897n(j14) : C21061g.m61896m(j14);
    }

    /* renamed from: d */
    public final float m7097d(long j14) {
        return this.orientation == EnumC1906c0.Horizontal ? C21061g.m61896m(j14) : C21061g.m61897n(j14);
    }

    /* renamed from: e */
    public final void m7098e() {
        this.totalPositionChange = C21061g.INSTANCE.m61908c();
    }

    public C1940t0(EnumC1906c0 enumC1906c0) {
        this.orientation = enumC1906c0;
        this.totalPositionChange = C21061g.INSTANCE.m61908c();
    }

    public /* synthetic */ C1940t0(EnumC1906c0 enumC1906c0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : enumC1906c0);
    }
}
