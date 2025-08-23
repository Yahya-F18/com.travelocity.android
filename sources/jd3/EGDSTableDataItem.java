package jd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ljd3/j;", "Ljd3/v;", "", "title", "", "value", "Ljd3/o;", "sourceReference", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljd3/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "Ljd3/o;", "()Ljd3/o;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.j, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTableDataItem extends AbstractC36539v {

    /* renamed from: e */
    public static final int f140121e = 8;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Object value;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final C36532o sourceReference;

    public EGDSTableDataItem(@NotNull String title, Object obj, @NotNull C36532o sourceReference) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sourceReference, "sourceReference");
        this.title = title;
        this.value = obj;
        this.sourceReference = sourceReference;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final C36532o getSourceReference() {
        return this.sourceReference;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: e, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTableDataItem)) {
            return false;
        }
        EGDSTableDataItem eGDSTableDataItem = (EGDSTableDataItem) other;
        return Intrinsics.m123810e(this.title, eGDSTableDataItem.title) && Intrinsics.m123810e(this.value, eGDSTableDataItem.value) && Intrinsics.m123810e(this.sourceReference, eGDSTableDataItem.sourceReference);
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        Object obj = this.value;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.sourceReference.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTableDataItem(title=" + this.title + ", value=" + this.value + ", sourceReference=" + this.sourceReference + ")";
    }
}
