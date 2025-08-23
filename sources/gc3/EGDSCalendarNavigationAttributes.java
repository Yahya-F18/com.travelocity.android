package gc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ja3.EnumC36354b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSCalendarNavigationAttributes.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lgc3/a;", "", "Lja3/b;", "calendarNavigationType", "", "initialPage", "monthCount", "Lgc3/b;", "semantics", "<init>", "(Lja3/b;IILgc3/b;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lja3/b;", "()Lja3/b;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgc3/b;", "d", "()Lgc3/b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: gc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSCalendarNavigationAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC36354b calendarNavigationType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int initialPage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int monthCount;

    public EGDSCalendarNavigationAttributes() {
        this(null, 0, 0, null, 15, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC36354b getCalendarNavigationType() {
        return this.calendarNavigationType;
    }

    /* renamed from: b, reason: from getter */
    public final int getInitialPage() {
        return this.initialPage;
    }

    /* renamed from: c, reason: from getter */
    public final int getMonthCount() {
        return this.monthCount;
    }

    /* renamed from: d */
    public final C29346b m87256d() {
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSCalendarNavigationAttributes)) {
            return false;
        }
        EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes = (EGDSCalendarNavigationAttributes) other;
        return this.calendarNavigationType == eGDSCalendarNavigationAttributes.calendarNavigationType && this.initialPage == eGDSCalendarNavigationAttributes.initialPage && this.monthCount == eGDSCalendarNavigationAttributes.monthCount && Intrinsics.m123810e(null, null);
    }

    public int hashCode() {
        return ((((this.calendarNavigationType.hashCode() * 31) + Integer.hashCode(this.initialPage)) * 31) + Integer.hashCode(this.monthCount)) * 31;
    }

    @NotNull
    public String toString() {
        return "EGDSCalendarNavigationAttributes(calendarNavigationType=" + this.calendarNavigationType + ", initialPage=" + this.initialPage + ", monthCount=" + this.monthCount + ", semantics=" + ((Object) null) + ")";
    }

    public EGDSCalendarNavigationAttributes(@NotNull EnumC36354b calendarNavigationType, int i14, int i15, C29346b c29346b) {
        Intrinsics.checkNotNullParameter(calendarNavigationType, "calendarNavigationType");
        this.calendarNavigationType = calendarNavigationType;
        this.initialPage = i14;
        this.monthCount = i15;
    }

    public /* synthetic */ EGDSCalendarNavigationAttributes(EnumC36354b enumC36354b, int i14, int i15, C29346b c29346b, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? EnumC36354b.f139613d : enumC36354b, (i16 & 2) != 0 ? 0 : i14, (i16 & 4) != 0 ? 12 : i15, (i16 & 8) != 0 ? null : c29346b);
    }
}
