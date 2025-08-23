package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.AbstractC3668j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstraintLayoutBaseScope.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR \u0010\u0014\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0012\u0010\rR \u0010\u0018\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u0012\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0016\u0010\rR \u0010\u001c\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u0012\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001a\u0010\r¨\u0006\u001d"}, m122960d2 = {"Landroidx/constraintlayout/compose/g0;", "", "id", "<init>", "(Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getId$compose_release", "()Ljava/lang/Object;", "Landroidx/constraintlayout/compose/j$c;", "b", "Landroidx/constraintlayout/compose/j$c;", "getStart", "()Landroidx/constraintlayout/compose/j$c;", "getStart$annotations", "()V", "start", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getAbsoluteLeft", "getAbsoluteLeft$annotations", "absoluteLeft", "d", "getEnd", "getEnd$annotations", "end", "e", "getAbsoluteRight", "getAbsoluteRight$annotations", "absoluteRight", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.g0 */
/* loaded from: classes.dex */
public final class C3663g0 {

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
    public final AbstractC3668j.VerticalAnchor end;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3668j.VerticalAnchor absoluteRight;

    public C3663g0(@NotNull Object id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        this.start = new AbstractC3668j.VerticalAnchor(id4, -2);
        this.absoluteLeft = new AbstractC3668j.VerticalAnchor(id4, 0);
        this.end = new AbstractC3668j.VerticalAnchor(id4, -1);
        this.absoluteRight = new AbstractC3668j.VerticalAnchor(id4, 1);
    }
}
