package bp2;

import bc3.C6361b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import gc3.EGDSCalendarNavigationAttributes;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lc3.EGDSDateSelectorAttributes;
import org.jetbrains.annotations.NotNull;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;

/* compiled from: DateSelectorAttributes.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\u001c\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b(\u0010\u0014R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b-\u00100\u001a\u0004\b/\u0010\u0014¨\u00061"}, m122960d2 = {"Lbp2/c;", "", "Lzb3/e;", "calendarAttributes", "Lzb3/g;", "calendarDates", "Lgc3/a;", "calendarNavigationAttributes", "Llc3/a;", C20314k.a.f69536h, "Lbc3/b;", "scroller", "Lke/z;", "upperBound", "", "clearButtonLabel", "submitButtonLabel", "<init>", "(Lzb3/e;Lzb3/g;Lgc3/a;Llc3/a;Lbc3/b;Lke/z;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzb3/e;", "b", "()Lzb3/e;", "Lzb3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzb3/g;", "Lgc3/a;", "d", "()Lgc3/a;", "Llc3/a;", "()Llc3/a;", "e", "Lbc3/b;", PhoneLaunchActivity.TAG, "()Lbc3/b;", "Lke/z;", "h", "()Lke/z;", "g", "Ljava/lang/String;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bp2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DateSelectorAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSCalendarAttributes calendarAttributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSCalendarDates calendarDates;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSCalendarNavigationAttributes calendarNavigationAttributes;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSDateSelectorAttributes attributes;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final C6361b scroller;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Date upperBound;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String clearButtonLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String submitButtonLabel;

    public DateSelectorAttributes(@NotNull EGDSCalendarAttributes calendarAttributes, @NotNull EGDSCalendarDates calendarDates, @NotNull EGDSCalendarNavigationAttributes calendarNavigationAttributes, @NotNull EGDSDateSelectorAttributes attributes, @NotNull C6361b scroller, Date date, String str, String str2) {
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(calendarDates, "calendarDates");
        Intrinsics.checkNotNullParameter(calendarNavigationAttributes, "calendarNavigationAttributes");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(scroller, "scroller");
        this.calendarAttributes = calendarAttributes;
        this.calendarDates = calendarDates;
        this.calendarNavigationAttributes = calendarNavigationAttributes;
        this.attributes = attributes;
        this.scroller = scroller;
        this.upperBound = date;
        this.clearButtonLabel = str;
        this.submitButtonLabel = str2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSDateSelectorAttributes getAttributes() {
        return this.attributes;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSCalendarAttributes getCalendarAttributes() {
        return this.calendarAttributes;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EGDSCalendarDates getCalendarDates() {
        return this.calendarDates;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EGDSCalendarNavigationAttributes getCalendarNavigationAttributes() {
        return this.calendarNavigationAttributes;
    }

    /* renamed from: e, reason: from getter */
    public final String getClearButtonLabel() {
        return this.clearButtonLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateSelectorAttributes)) {
            return false;
        }
        DateSelectorAttributes dateSelectorAttributes = (DateSelectorAttributes) other;
        return Intrinsics.m123810e(this.calendarAttributes, dateSelectorAttributes.calendarAttributes) && Intrinsics.m123810e(this.calendarDates, dateSelectorAttributes.calendarDates) && Intrinsics.m123810e(this.calendarNavigationAttributes, dateSelectorAttributes.calendarNavigationAttributes) && Intrinsics.m123810e(this.attributes, dateSelectorAttributes.attributes) && Intrinsics.m123810e(this.scroller, dateSelectorAttributes.scroller) && Intrinsics.m123810e(this.upperBound, dateSelectorAttributes.upperBound) && Intrinsics.m123810e(this.clearButtonLabel, dateSelectorAttributes.clearButtonLabel) && Intrinsics.m123810e(this.submitButtonLabel, dateSelectorAttributes.submitButtonLabel);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final C6361b getScroller() {
        return this.scroller;
    }

    /* renamed from: g, reason: from getter */
    public final String getSubmitButtonLabel() {
        return this.submitButtonLabel;
    }

    /* renamed from: h, reason: from getter */
    public final Date getUpperBound() {
        return this.upperBound;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.calendarAttributes.hashCode() * 31) + this.calendarDates.hashCode()) * 31) + this.calendarNavigationAttributes.hashCode()) * 31) + this.attributes.hashCode()) * 31) + this.scroller.hashCode()) * 31;
        Date date = this.upperBound;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        String str = this.clearButtonLabel;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.submitButtonLabel;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DateSelectorAttributes(calendarAttributes=" + this.calendarAttributes + ", calendarDates=" + this.calendarDates + ", calendarNavigationAttributes=" + this.calendarNavigationAttributes + ", attributes=" + this.attributes + ", scroller=" + this.scroller + ", upperBound=" + this.upperBound + ", clearButtonLabel=" + this.clearButtonLabel + ", submitButtonLabel=" + this.submitButtonLabel + ")";
    }
}
