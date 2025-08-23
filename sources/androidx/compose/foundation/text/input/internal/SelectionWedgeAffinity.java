package androidx.compose.foundation.text.input.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TransformedTextFieldState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/y2;", "", "Landroidx/compose/foundation/text/input/internal/o3;", "startAffinity", "endAffinity", "<init>", "(Landroidx/compose/foundation/text/input/internal/o3;Landroidx/compose/foundation/text/input/internal/o3;)V", "affinity", "(Landroidx/compose/foundation/text/input/internal/o3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/internal/o3;", "()Landroidx/compose/foundation/text/input/internal/o3;", "b", "getEndAffinity", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.y2, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class SelectionWedgeAffinity {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC2486o3 startAffinity;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC2486o3 endAffinity;

    public SelectionWedgeAffinity(@NotNull EnumC2486o3 enumC2486o3, @NotNull EnumC2486o3 enumC2486o32) {
        this.startAffinity = enumC2486o3;
        this.endAffinity = enumC2486o32;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC2486o3 getStartAffinity() {
        return this.startAffinity;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectionWedgeAffinity)) {
            return false;
        }
        SelectionWedgeAffinity selectionWedgeAffinity = (SelectionWedgeAffinity) other;
        return this.startAffinity == selectionWedgeAffinity.startAffinity && this.endAffinity == selectionWedgeAffinity.endAffinity;
    }

    public int hashCode() {
        return (this.startAffinity.hashCode() * 31) + this.endAffinity.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectionWedgeAffinity(startAffinity=" + this.startAffinity + ", endAffinity=" + this.endAffinity + ')';
    }

    public SelectionWedgeAffinity(@NotNull EnumC2486o3 enumC2486o3) {
        this(enumC2486o3, enumC2486o3);
    }
}
