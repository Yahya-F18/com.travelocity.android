package ro2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ@\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"¨\u0006%"}, m122960d2 = {"Lro2/h;", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "origin", "destination", "Lke/z;", "startDate", "endDate", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lke/z;Lke/z;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lke/z;Lke/z;)Lro2/h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "e", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "i", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lke/z;", PhoneLaunchActivity.TAG, "()Lke/z;", "j", "(Lke/z;)V", "d", "h", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ro2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LegData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public SuggestionV4 origin;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public SuggestionV4 destination;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public Date startDate;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public Date endDate;

    public LegData() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LegData m206391b(LegData legData, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, Date date, Date date2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            suggestionV4 = legData.origin;
        }
        if ((i14 & 2) != 0) {
            suggestionV42 = legData.destination;
        }
        if ((i14 & 4) != 0) {
            date = legData.startDate;
        }
        if ((i14 & 8) != 0) {
            date2 = legData.endDate;
        }
        return legData.m206392a(suggestionV4, suggestionV42, date, date2);
    }

    @NotNull
    /* renamed from: a */
    public final LegData m206392a(SuggestionV4 origin, SuggestionV4 destination, Date startDate, Date endDate) {
        return new LegData(origin, destination, startDate, endDate);
    }

    /* renamed from: c, reason: from getter */
    public final SuggestionV4 getDestination() {
        return this.destination;
    }

    /* renamed from: d, reason: from getter */
    public final Date getEndDate() {
        return this.endDate;
    }

    /* renamed from: e, reason: from getter */
    public final SuggestionV4 getOrigin() {
        return this.origin;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegData)) {
            return false;
        }
        LegData legData = (LegData) other;
        return Intrinsics.m123810e(this.origin, legData.origin) && Intrinsics.m123810e(this.destination, legData.destination) && Intrinsics.m123810e(this.startDate, legData.startDate) && Intrinsics.m123810e(this.endDate, legData.endDate);
    }

    /* renamed from: f, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    /* renamed from: g */
    public final void m206397g(SuggestionV4 suggestionV4) {
        this.destination = suggestionV4;
    }

    /* renamed from: h */
    public final void m206398h(Date date) {
        this.endDate = date;
    }

    public int hashCode() {
        SuggestionV4 suggestionV4 = this.origin;
        int iHashCode = (suggestionV4 == null ? 0 : suggestionV4.hashCode()) * 31;
        SuggestionV4 suggestionV42 = this.destination;
        int iHashCode2 = (iHashCode + (suggestionV42 == null ? 0 : suggestionV42.hashCode())) * 31;
        Date date = this.startDate;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.endDate;
        return iHashCode3 + (date2 != null ? date2.hashCode() : 0);
    }

    /* renamed from: i */
    public final void m206399i(SuggestionV4 suggestionV4) {
        this.origin = suggestionV4;
    }

    /* renamed from: j */
    public final void m206400j(Date date) {
        this.startDate = date;
    }

    @NotNull
    public String toString() {
        return "LegData(origin=" + this.origin + ", destination=" + this.destination + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }

    public LegData(SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, Date date, Date date2) {
        this.origin = suggestionV4;
        this.destination = suggestionV42;
        this.startDate = date;
        this.endDate = date2;
    }

    public /* synthetic */ LegData(SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, Date date, Date date2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : suggestionV4, (i14 & 2) != 0 ? null : suggestionV42, (i14 & 4) != 0 ? null : date, (i14 & 8) != 0 ? null : date2);
    }
}
