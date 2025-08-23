package ci1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.zl0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b\u001a\u0010%¨\u0006&"}, m122960d2 = {"Lci1/f;", "", "", PillElement.JSON_PROPERTY_LABEL, "Lci1/n;", "date", "Lmd0/zl0;", "theme", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "selected", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lci1/n;Lmd0/zl0;Ljava/lang/String;Ljava/lang/Boolean;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lci1/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lci1/n;", "Lmd0/zl0;", PhoneLaunchActivity.TAG, "()Lmd0/zl0;", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Lke/l;", "()Lke/l;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class Dates {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final OfferDate date;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final zl0 theme;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean selected;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    public Dates(@NotNull String label, @NotNull OfferDate date, zl0 zl0Var, String str, Boolean bool, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(date, "date");
        this.label = label;
        this.date = date;
        this.theme = zl0Var;
        this.accessibility = str;
        this.selected = bool;
        this.clientSideAnalytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final OfferDate getDate() {
        return this.date;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: e, reason: from getter */
    public final Boolean getSelected() {
        return this.selected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Dates)) {
            return false;
        }
        Dates dates = (Dates) other;
        return Intrinsics.m123810e(this.label, dates.label) && Intrinsics.m123810e(this.date, dates.date) && this.theme == dates.theme && Intrinsics.m123810e(this.accessibility, dates.accessibility) && Intrinsics.m123810e(this.selected, dates.selected) && Intrinsics.m123810e(this.clientSideAnalytics, dates.clientSideAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final zl0 getTheme() {
        return this.theme;
    }

    public int hashCode() {
        int iHashCode = ((this.label.hashCode() * 31) + this.date.hashCode()) * 31;
        zl0 zl0Var = this.theme;
        int iHashCode2 = (iHashCode + (zl0Var == null ? 0 : zl0Var.hashCode())) * 31;
        String str = this.accessibility;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.selected;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        return iHashCode4 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Dates(label=" + this.label + ", date=" + this.date + ", theme=" + this.theme + ", accessibility=" + this.accessibility + ", selected=" + this.selected + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
    }
}
