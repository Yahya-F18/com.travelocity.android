package androidx.compose.foundation.text.selection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p307i2.EnumC33518i;
import p724x1.C81435u0;

/* compiled from: Selection.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u000fB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\fø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/q;", "", "Landroidx/compose/foundation/text/selection/q$a;", "start", "end", "", "handlesCrossed", "<init>", "(Landroidx/compose/foundation/text/selection/q$a;Landroidx/compose/foundation/text/selection/q$a;Z)V", "other", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/text/selection/q;)Landroidx/compose/foundation/text/selection/q;", "Lx1/t0;", "g", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/q$a;Landroidx/compose/foundation/text/selection/q$a;Z)Landroidx/compose/foundation/text/selection/q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/text/selection/q$a;", "e", "()Landroidx/compose/foundation/text/selection/q$a;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "d", "()Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.q, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class Selection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AnchorInfo start;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AnchorInfo end;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean handlesCrossed;

    /* compiled from: Selection.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/q$a;", "", "Li2/i;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "", "offset", "", "selectableId", "<init>", "(Li2/i;IJ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li2/i;IJ)Landroidx/compose/foundation/text/selection/q$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Li2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Li2/i;", "b", "I", "d", "J", "e", "()J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.q$a, reason: from toString */
    public static final /* data */ class AnchorInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC33518i direction;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int offset;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long selectableId;

        public AnchorInfo(@NotNull EnumC33518i enumC33518i, int i14, long j14) {
            this.direction = enumC33518i;
            this.offset = i14;
            this.selectableId = j14;
        }

        /* renamed from: b */
        public static /* synthetic */ AnchorInfo m10234b(AnchorInfo anchorInfo, EnumC33518i enumC33518i, int i14, long j14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                enumC33518i = anchorInfo.direction;
            }
            if ((i15 & 2) != 0) {
                i14 = anchorInfo.offset;
            }
            if ((i15 & 4) != 0) {
                j14 = anchorInfo.selectableId;
            }
            return anchorInfo.m10235a(enumC33518i, i14, j14);
        }

        @NotNull
        /* renamed from: a */
        public final AnchorInfo m10235a(@NotNull EnumC33518i direction, int offset, long selectableId) {
            return new AnchorInfo(direction, offset, selectableId);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EnumC33518i getDirection() {
            return this.direction;
        }

        /* renamed from: d, reason: from getter */
        public final int getOffset() {
            return this.offset;
        }

        /* renamed from: e, reason: from getter */
        public final long getSelectableId() {
            return this.selectableId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnchorInfo)) {
                return false;
            }
            AnchorInfo anchorInfo = (AnchorInfo) other;
            return this.direction == anchorInfo.direction && this.offset == anchorInfo.offset && this.selectableId == anchorInfo.selectableId;
        }

        public int hashCode() {
            return (((this.direction.hashCode() * 31) + Integer.hashCode(this.offset)) * 31) + Long.hashCode(this.selectableId);
        }

        @NotNull
        public String toString() {
            return "AnchorInfo(direction=" + this.direction + ", offset=" + this.offset + ", selectableId=" + this.selectableId + ')';
        }
    }

    public Selection(@NotNull AnchorInfo anchorInfo, @NotNull AnchorInfo anchorInfo2, boolean z14) {
        this.start = anchorInfo;
        this.end = anchorInfo2;
        this.handlesCrossed = z14;
    }

    /* renamed from: b */
    public static /* synthetic */ Selection m10227b(Selection selection, AnchorInfo anchorInfo, AnchorInfo anchorInfo2, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            anchorInfo = selection.start;
        }
        if ((i14 & 2) != 0) {
            anchorInfo2 = selection.end;
        }
        if ((i14 & 4) != 0) {
            z14 = selection.handlesCrossed;
        }
        return selection.m10228a(anchorInfo, anchorInfo2, z14);
    }

    @NotNull
    /* renamed from: a */
    public final Selection m10228a(@NotNull AnchorInfo start, @NotNull AnchorInfo end, boolean handlesCrossed) {
        return new Selection(start, end, handlesCrossed);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AnchorInfo getEnd() {
        return this.end;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getHandlesCrossed() {
        return this.handlesCrossed;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AnchorInfo getStart() {
        return this.start;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Selection)) {
            return false;
        }
        Selection selection = (Selection) other;
        return Intrinsics.m123810e(this.start, selection.start) && Intrinsics.m123810e(this.end, selection.end) && this.handlesCrossed == selection.handlesCrossed;
    }

    @NotNull
    /* renamed from: f */
    public final Selection m10232f(Selection other) {
        if (other == null) {
            return this;
        }
        boolean z14 = this.handlesCrossed;
        if (z14 || other.handlesCrossed) {
            return new Selection(other.handlesCrossed ? other.start : other.end, z14 ? this.end : this.start, true);
        }
        return m10227b(this, null, other.end, false, 5, null);
    }

    /* renamed from: g */
    public final long m10233g() {
        return C81435u0.m257778b(this.start.getOffset(), this.end.getOffset());
    }

    public int hashCode() {
        return (((this.start.hashCode() * 31) + this.end.hashCode()) * 31) + Boolean.hashCode(this.handlesCrossed);
    }

    @NotNull
    public String toString() {
        return "Selection(start=" + this.start + ", end=" + this.end + ", handlesCrossed=" + this.handlesCrossed + ')';
    }
}
