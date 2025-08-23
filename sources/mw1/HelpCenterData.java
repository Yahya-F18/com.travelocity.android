package mw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nw1.CardData;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpCenter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lmw1/a;", "", "", "toolbarTitle", "heading", "", "Lnw1/a;", "list", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mw1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class HelpCenterData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String toolbarTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CardData> list;

    public HelpCenterData(@NotNull String toolbarTitle, @NotNull String heading, @NotNull List<CardData> list) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(list, "list");
        this.toolbarTitle = toolbarTitle;
        this.heading = heading;
        this.list = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: b */
    public final List<CardData> m167065b() {
        return this.list;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpCenterData)) {
            return false;
        }
        HelpCenterData helpCenterData = (HelpCenterData) other;
        return Intrinsics.m123810e(this.toolbarTitle, helpCenterData.toolbarTitle) && Intrinsics.m123810e(this.heading, helpCenterData.heading) && Intrinsics.m123810e(this.list, helpCenterData.list);
    }

    public int hashCode() {
        return (((this.toolbarTitle.hashCode() * 31) + this.heading.hashCode()) * 31) + this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "HelpCenterData(toolbarTitle=" + this.toolbarTitle + ", heading=" + this.heading + ", list=" + this.list + ")";
    }
}
