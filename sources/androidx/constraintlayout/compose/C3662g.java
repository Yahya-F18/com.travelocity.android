package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.AbstractC3668j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstraintLayoutBaseScope.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR \u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR \u0010\u0019\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u0015\u0012\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0016\u0010\u0017R \u0010\u001b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u0012\u0004\b\u001a\u0010\u000f\u001a\u0004\b\n\u0010\rR \u0010\u001f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u0012\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001d\u0010\rR \u0010\"\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u0015\u0012\u0004\b!\u0010\u000f\u001a\u0004\b\u0005\u0010\u0017R \u0010)\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010\u000f\u001a\u0004\b&\u0010'¨\u0006*"}, m122960d2 = {"Landroidx/constraintlayout/compose/g;", "", "id", "<init>", "(Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", "Landroidx/constraintlayout/compose/j$c;", "b", "Landroidx/constraintlayout/compose/j$c;", "d", "()Landroidx/constraintlayout/compose/j$c;", "getStart$annotations", "()V", "start", "getAbsoluteLeft", "getAbsoluteLeft$annotations", "absoluteLeft", "Landroidx/constraintlayout/compose/j$b;", "Landroidx/constraintlayout/compose/j$b;", "e", "()Landroidx/constraintlayout/compose/j$b;", "getTop$annotations", "top", "getEnd$annotations", "end", PhoneLaunchActivity.TAG, "getAbsoluteRight", "getAbsoluteRight$annotations", "absoluteRight", "g", "getBottom$annotations", "bottom", "Landroidx/constraintlayout/compose/j$a;", "h", "Landroidx/constraintlayout/compose/j$a;", "getBaseline", "()Landroidx/constraintlayout/compose/j$a;", "getBaseline$annotations", "baseline", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.g */
/* loaded from: classes.dex */
public final class C3662g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3668j.VerticalAnchor start;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3668j.VerticalAnchor absoluteLeft;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3668j.HorizontalAnchor top;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3668j.VerticalAnchor end;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3668j.VerticalAnchor absoluteRight;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3668j.HorizontalAnchor bottom;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3668j.BaselineAnchor baseline;

    public C3662g(@NotNull Object id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        this.start = new AbstractC3668j.VerticalAnchor(id4, -2);
        this.absoluteLeft = new AbstractC3668j.VerticalAnchor(id4, 0);
        this.top = new AbstractC3668j.HorizontalAnchor(id4, 0);
        this.end = new AbstractC3668j.VerticalAnchor(id4, -1);
        this.absoluteRight = new AbstractC3668j.VerticalAnchor(id4, 1);
        this.bottom = new AbstractC3668j.HorizontalAnchor(id4, 1);
        this.baseline = new AbstractC3668j.BaselineAnchor(id4);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC3668j.HorizontalAnchor getBottom() {
        return this.bottom;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC3668j.VerticalAnchor getEnd() {
        return this.end;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Object getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC3668j.VerticalAnchor getStart() {
        return this.start;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AbstractC3668j.HorizontalAnchor getTop() {
        return this.top;
    }
}
