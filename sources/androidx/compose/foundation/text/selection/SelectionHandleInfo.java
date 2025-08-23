package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.EnumC2569k;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: SelectionHandles.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/b0;", "", "Landroidx/compose/foundation/text/k;", "handle", "Ld1/g;", "position", "Landroidx/compose/foundation/text/selection/a0;", "anchor", "", "visible", "<init>", "(Landroidx/compose/foundation/text/k;JLandroidx/compose/foundation/text/selection/a0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/k;", "getHandle", "()Landroidx/compose/foundation/text/k;", "b", "J", "getPosition-F1C5BW0", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/text/selection/a0;", "getAnchor", "()Landroidx/compose/foundation/text/selection/a0;", "d", "Z", "getVisible", "()Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.b0, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class SelectionHandleInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC2569k handle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long position;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC2593a0 anchor;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean visible;

    public /* synthetic */ SelectionHandleInfo(EnumC2569k enumC2569k, long j14, EnumC2593a0 enumC2593a0, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC2569k, j14, enumC2593a0, z14);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectionHandleInfo)) {
            return false;
        }
        SelectionHandleInfo selectionHandleInfo = (SelectionHandleInfo) other;
        return this.handle == selectionHandleInfo.handle && C21061g.m61893j(this.position, selectionHandleInfo.position) && this.anchor == selectionHandleInfo.anchor && this.visible == selectionHandleInfo.visible;
    }

    public int hashCode() {
        return (((((this.handle.hashCode() * 31) + C21061g.m61898o(this.position)) * 31) + this.anchor.hashCode()) * 31) + Boolean.hashCode(this.visible);
    }

    @NotNull
    public String toString() {
        return "SelectionHandleInfo(handle=" + this.handle + ", position=" + ((Object) C21061g.m61903t(this.position)) + ", anchor=" + this.anchor + ", visible=" + this.visible + ')';
    }

    public SelectionHandleInfo(EnumC2569k enumC2569k, long j14, EnumC2593a0 enumC2593a0, boolean z14) {
        this.handle = enumC2569k;
        this.position = j14;
        this.anchor = enumC2593a0;
        this.visible = z14;
    }
}
