package zb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSMonthHeaderAttributes.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lzb3/j;", "", "Lzb3/i;", "alignment", "", "isVisible", "displayYearFirst", "<init>", "(Lzb3/i;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzb3/i;", "()Lzb3/i;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.j, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSCalendarMonthTitleAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC87073i alignment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isVisible;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean displayYearFirst;

    public EGDSCalendarMonthTitleAttributes() {
        this(null, false, false, 7, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC87073i getAlignment() {
        return this.alignment;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getDisplayYearFirst() {
        return this.displayYearFirst;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSCalendarMonthTitleAttributes)) {
            return false;
        }
        EGDSCalendarMonthTitleAttributes eGDSCalendarMonthTitleAttributes = (EGDSCalendarMonthTitleAttributes) other;
        return this.alignment == eGDSCalendarMonthTitleAttributes.alignment && this.isVisible == eGDSCalendarMonthTitleAttributes.isVisible && this.displayYearFirst == eGDSCalendarMonthTitleAttributes.displayYearFirst;
    }

    public int hashCode() {
        return (((this.alignment.hashCode() * 31) + Boolean.hashCode(this.isVisible)) * 31) + Boolean.hashCode(this.displayYearFirst);
    }

    @NotNull
    public String toString() {
        return "EGDSCalendarMonthTitleAttributes(alignment=" + this.alignment + ", isVisible=" + this.isVisible + ", displayYearFirst=" + this.displayYearFirst + ")";
    }

    public EGDSCalendarMonthTitleAttributes(@NotNull EnumC87073i alignment, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.alignment = alignment;
        this.isVisible = z14;
        this.displayYearFirst = z15;
    }

    public /* synthetic */ EGDSCalendarMonthTitleAttributes(EnumC87073i enumC87073i, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC87073i.f360001e : enumC87073i, (i14 & 2) != 0 ? true : z14, (i14 & 4) != 0 ? false : z15);
    }
}
