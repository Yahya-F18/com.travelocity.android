package zb3;

import ac3.AbstractC0653a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSCalendarAttributes.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013BY\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0014Jj\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b$\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b0\u0010/R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010-\u001a\u0004\b1\u0010/R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b3\u0010\u001bR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b1\u00104\u001a\u0004\b)\u00105¨\u00066"}, m122960d2 = {"Lzb3/e;", "", "Lac3/a;", LayoutGridElement.JSON_PROPERTY_COLUMNS, "Lzb3/n;", "dayCell", "Lzb3/k;", "selectionHandleRounding", "Lzb3/p;", "header", "", "showGridlines", "showSiblingsMonths", "showPadWeeks", "", "startingMonthIndex", "Lzb3/d;", "datesAccessibilityLabels", "<init>", "(Lac3/a;Lzb3/n;Lzb3/k;Lzb3/p;ZZZILzb3/d;)V", "(Lac3/a;Lzb3/n;Lzb3/k;Lzb3/p;ZZZI)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lac3/a;Lzb3/n;Lzb3/k;Lzb3/p;ZZZILzb3/d;)Lzb3/e;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lac3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lac3/a;", "b", "Lzb3/n;", "e", "()Lzb3/n;", "Lzb3/k;", "g", "()Lzb3/k;", "d", "Lzb3/p;", PhoneLaunchActivity.TAG, "()Lzb3/p;", "Z", "h", "()Z", "j", "i", "I", "k", "Lzb3/d;", "()Lzb3/d;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSCalendarAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC0653a columns;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSDayCellAttributes dayCell;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC87075k selectionHandleRounding;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSMonthHeaderAttributes header;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showGridlines;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean showSiblingsMonths;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean showPadWeeks;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int startingMonthIndex;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final DatesAccessibilityLabels datesAccessibilityLabels;

    public EGDSCalendarAttributes() {
        this(null, null, null, null, false, false, false, 0, null, 511, null);
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSCalendarAttributes m273281b(EGDSCalendarAttributes eGDSCalendarAttributes, AbstractC0653a abstractC0653a, EGDSDayCellAttributes eGDSDayCellAttributes, EnumC87075k enumC87075k, EGDSMonthHeaderAttributes eGDSMonthHeaderAttributes, boolean z14, boolean z15, boolean z16, int i14, DatesAccessibilityLabels datesAccessibilityLabels, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            abstractC0653a = eGDSCalendarAttributes.columns;
        }
        if ((i15 & 2) != 0) {
            eGDSDayCellAttributes = eGDSCalendarAttributes.dayCell;
        }
        if ((i15 & 4) != 0) {
            enumC87075k = eGDSCalendarAttributes.selectionHandleRounding;
        }
        if ((i15 & 8) != 0) {
            eGDSMonthHeaderAttributes = eGDSCalendarAttributes.header;
        }
        if ((i15 & 16) != 0) {
            z14 = eGDSCalendarAttributes.showGridlines;
        }
        if ((i15 & 32) != 0) {
            z15 = eGDSCalendarAttributes.showSiblingsMonths;
        }
        if ((i15 & 64) != 0) {
            z16 = eGDSCalendarAttributes.showPadWeeks;
        }
        if ((i15 & 128) != 0) {
            i14 = eGDSCalendarAttributes.startingMonthIndex;
        }
        if ((i15 & 256) != 0) {
            datesAccessibilityLabels = eGDSCalendarAttributes.datesAccessibilityLabels;
        }
        int i16 = i14;
        DatesAccessibilityLabels datesAccessibilityLabels2 = datesAccessibilityLabels;
        boolean z17 = z15;
        boolean z18 = z16;
        boolean z19 = z14;
        EnumC87075k enumC87075k2 = enumC87075k;
        return eGDSCalendarAttributes.m273282a(abstractC0653a, eGDSDayCellAttributes, enumC87075k2, eGDSMonthHeaderAttributes, z19, z17, z18, i16, datesAccessibilityLabels2);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSCalendarAttributes m273282a(@NotNull AbstractC0653a columns, @NotNull EGDSDayCellAttributes dayCell, @NotNull EnumC87075k selectionHandleRounding, @NotNull EGDSMonthHeaderAttributes header, boolean showGridlines, boolean showSiblingsMonths, boolean showPadWeeks, int startingMonthIndex, @NotNull DatesAccessibilityLabels datesAccessibilityLabels) {
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(dayCell, "dayCell");
        Intrinsics.checkNotNullParameter(selectionHandleRounding, "selectionHandleRounding");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(datesAccessibilityLabels, "datesAccessibilityLabels");
        return new EGDSCalendarAttributes(columns, dayCell, selectionHandleRounding, header, showGridlines, showSiblingsMonths, showPadWeeks, startingMonthIndex, datesAccessibilityLabels);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC0653a getColumns() {
        return this.columns;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DatesAccessibilityLabels getDatesAccessibilityLabels() {
        return this.datesAccessibilityLabels;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EGDSDayCellAttributes getDayCell() {
        return this.dayCell;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSCalendarAttributes)) {
            return false;
        }
        EGDSCalendarAttributes eGDSCalendarAttributes = (EGDSCalendarAttributes) other;
        return Intrinsics.m123810e(this.columns, eGDSCalendarAttributes.columns) && Intrinsics.m123810e(this.dayCell, eGDSCalendarAttributes.dayCell) && this.selectionHandleRounding == eGDSCalendarAttributes.selectionHandleRounding && Intrinsics.m123810e(this.header, eGDSCalendarAttributes.header) && this.showGridlines == eGDSCalendarAttributes.showGridlines && this.showSiblingsMonths == eGDSCalendarAttributes.showSiblingsMonths && this.showPadWeeks == eGDSCalendarAttributes.showPadWeeks && this.startingMonthIndex == eGDSCalendarAttributes.startingMonthIndex && Intrinsics.m123810e(this.datesAccessibilityLabels, eGDSCalendarAttributes.datesAccessibilityLabels);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final EGDSMonthHeaderAttributes getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EnumC87075k getSelectionHandleRounding() {
        return this.selectionHandleRounding;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getShowGridlines() {
        return this.showGridlines;
    }

    public int hashCode() {
        return (((((((((((((((this.columns.hashCode() * 31) + this.dayCell.hashCode()) * 31) + this.selectionHandleRounding.hashCode()) * 31) + this.header.hashCode()) * 31) + Boolean.hashCode(this.showGridlines)) * 31) + Boolean.hashCode(this.showSiblingsMonths)) * 31) + Boolean.hashCode(this.showPadWeeks)) * 31) + Integer.hashCode(this.startingMonthIndex)) * 31) + this.datesAccessibilityLabels.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getShowPadWeeks() {
        return this.showPadWeeks;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getShowSiblingsMonths() {
        return this.showSiblingsMonths;
    }

    /* renamed from: k, reason: from getter */
    public final int getStartingMonthIndex() {
        return this.startingMonthIndex;
    }

    @NotNull
    public String toString() {
        return "EGDSCalendarAttributes(columns=" + this.columns + ", dayCell=" + this.dayCell + ", selectionHandleRounding=" + this.selectionHandleRounding + ", header=" + this.header + ", showGridlines=" + this.showGridlines + ", showSiblingsMonths=" + this.showSiblingsMonths + ", showPadWeeks=" + this.showPadWeeks + ", startingMonthIndex=" + this.startingMonthIndex + ", datesAccessibilityLabels=" + this.datesAccessibilityLabels + ")";
    }

    public EGDSCalendarAttributes(@NotNull AbstractC0653a columns, @NotNull EGDSDayCellAttributes dayCell, @NotNull EnumC87075k selectionHandleRounding, @NotNull EGDSMonthHeaderAttributes header, boolean z14, boolean z15, boolean z16, int i14, @NotNull DatesAccessibilityLabels datesAccessibilityLabels) {
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(dayCell, "dayCell");
        Intrinsics.checkNotNullParameter(selectionHandleRounding, "selectionHandleRounding");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(datesAccessibilityLabels, "datesAccessibilityLabels");
        this.columns = columns;
        this.dayCell = dayCell;
        this.selectionHandleRounding = selectionHandleRounding;
        this.header = header;
        this.showGridlines = z14;
        this.showSiblingsMonths = z15;
        this.showPadWeeks = z16;
        this.startingMonthIndex = i14;
        this.datesAccessibilityLabels = datesAccessibilityLabels;
    }

    public /* synthetic */ EGDSCalendarAttributes(AbstractC0653a abstractC0653a, EGDSDayCellAttributes eGDSDayCellAttributes, EnumC87075k enumC87075k, EGDSMonthHeaderAttributes eGDSMonthHeaderAttributes, boolean z14, boolean z15, boolean z16, int i14, DatesAccessibilityLabels datesAccessibilityLabels, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? new AbstractC0653a.Fixed(1) : abstractC0653a, (i15 & 2) != 0 ? new EGDSDayCellAttributes(null, null, null, null, null, C87065a.f359971a.m273270a(), 31, null) : eGDSDayCellAttributes, (i15 & 4) != 0 ? EnumC87075k.f360010e : enumC87075k, (i15 & 8) != 0 ? new EGDSMonthHeaderAttributes(null, null, 3, null) : eGDSMonthHeaderAttributes, (i15 & 16) != 0 ? false : z14, (i15 & 32) != 0 ? false : z15, (i15 & 64) != 0 ? false : z16, (i15 & 128) == 0 ? i14 : 0, (i15 & 256) != 0 ? new DatesAccessibilityLabels(null, null, null, 7, null) : datesAccessibilityLabels);
    }

    public /* synthetic */ EGDSCalendarAttributes(AbstractC0653a abstractC0653a, EGDSDayCellAttributes eGDSDayCellAttributes, EnumC87075k enumC87075k, EGDSMonthHeaderAttributes eGDSMonthHeaderAttributes, boolean z14, boolean z15, boolean z16, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? new AbstractC0653a.Fixed(1) : abstractC0653a, (i15 & 2) != 0 ? new EGDSDayCellAttributes(null, null, null, null, null, C87065a.f359971a.m273271b(), 31, null) : eGDSDayCellAttributes, (i15 & 4) != 0 ? EnumC87075k.f360010e : enumC87075k, (i15 & 8) != 0 ? new EGDSMonthHeaderAttributes(null, null, 3, null) : eGDSMonthHeaderAttributes, (i15 & 16) != 0 ? false : z14, (i15 & 32) != 0 ? false : z15, (i15 & 64) != 0 ? false : z16, (i15 & 128) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EGDSCalendarAttributes(@NotNull AbstractC0653a columns, @NotNull EGDSDayCellAttributes dayCell, @NotNull EnumC87075k selectionHandleRounding, @NotNull EGDSMonthHeaderAttributes header, boolean z14, boolean z15, boolean z16, int i14) {
        this(columns, dayCell, selectionHandleRounding, header, z14, z15, z16, i14, new DatesAccessibilityLabels(null, null, null, 7, null));
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(dayCell, "dayCell");
        Intrinsics.checkNotNullParameter(selectionHandleRounding, "selectionHandleRounding");
        Intrinsics.checkNotNullParameter(header, "header");
    }
}
