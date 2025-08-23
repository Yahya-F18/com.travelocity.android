package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextLinkStyles.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lx1/p0;", "", "Lx1/e0;", "style", "focusedStyle", "hoveredStyle", "pressedStyle", "<init>", "(Lx1/e0;Lx1/e0;Lx1/e0;Lx1/e0;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/e0;", "d", "()Lx1/e0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.p0 */
/* loaded from: classes.dex */
public final class C81425p0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final SpanStyle style;

    /* renamed from: b, reason: from kotlin metadata */
    public final SpanStyle focusedStyle;

    /* renamed from: c, reason: from kotlin metadata */
    public final SpanStyle hoveredStyle;

    /* renamed from: d, reason: from kotlin metadata */
    public final SpanStyle pressedStyle;

    public C81425p0() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final SpanStyle getFocusedStyle() {
        return this.focusedStyle;
    }

    /* renamed from: b, reason: from getter */
    public final SpanStyle getHoveredStyle() {
        return this.hoveredStyle;
    }

    /* renamed from: c, reason: from getter */
    public final SpanStyle getPressedStyle() {
        return this.pressedStyle;
    }

    /* renamed from: d, reason: from getter */
    public final SpanStyle getStyle() {
        return this.style;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof C81425p0)) {
            return false;
        }
        C81425p0 c81425p0 = (C81425p0) other;
        return Intrinsics.m123810e(this.style, c81425p0.style) && Intrinsics.m123810e(this.focusedStyle, c81425p0.focusedStyle) && Intrinsics.m123810e(this.hoveredStyle, c81425p0.hoveredStyle) && Intrinsics.m123810e(this.pressedStyle, c81425p0.pressedStyle);
    }

    public int hashCode() {
        SpanStyle c81403e0 = this.style;
        int iHashCode = (c81403e0 != null ? c81403e0.hashCode() : 0) * 31;
        SpanStyle c81403e02 = this.focusedStyle;
        int iHashCode2 = (iHashCode + (c81403e02 != null ? c81403e02.hashCode() : 0)) * 31;
        SpanStyle c81403e03 = this.hoveredStyle;
        int iHashCode3 = (iHashCode2 + (c81403e03 != null ? c81403e03.hashCode() : 0)) * 31;
        SpanStyle c81403e04 = this.pressedStyle;
        return iHashCode3 + (c81403e04 != null ? c81403e04.hashCode() : 0);
    }

    public C81425p0(SpanStyle c81403e0, SpanStyle c81403e02, SpanStyle c81403e03, SpanStyle c81403e04) {
        this.style = c81403e0;
        this.focusedStyle = c81403e02;
        this.hoveredStyle = c81403e03;
        this.pressedStyle = c81403e04;
    }

    public /* synthetic */ C81425p0(SpanStyle c81403e0, SpanStyle c81403e02, SpanStyle c81403e03, SpanStyle c81403e04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c81403e0, (i14 & 2) != 0 ? null : c81403e02, (i14 & 4) != 0 ? null : c81403e03, (i14 & 8) != 0 ? null : c81403e04);
    }
}
