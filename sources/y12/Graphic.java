package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfoSectionConfig.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ly12/w;", "", "Ly12/a0;", IconElement.JSON_PROPERTY_ICON, "Ly12/g0;", "mark", "<init>", "(Ly12/a0;Ly12/g0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly12/a0;", "()Ly12/a0;", "b", "Ly12/g0;", "()Ly12/g0;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.w, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Graphic {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Mark mark;

    public Graphic(Icon icon, Mark mark) {
        this.icon = icon;
        this.mark = mark;
    }

    /* renamed from: a, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: b, reason: from getter */
    public final Mark getMark() {
        return this.mark;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Graphic)) {
            return false;
        }
        Graphic graphic = (Graphic) other;
        return Intrinsics.m123810e(this.icon, graphic.icon) && Intrinsics.m123810e(this.mark, graphic.mark);
    }

    public int hashCode() {
        Icon icon = this.icon;
        int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
        Mark mark = this.mark;
        return iHashCode + (mark != null ? mark.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Graphic(icon=" + this.icon + ", mark=" + this.mark + ")";
    }
}
