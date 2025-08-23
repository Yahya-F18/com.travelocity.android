package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import eb2.AbstractC24458p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;

/* compiled from: TripsToolbarVM.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lkb2/f2;", "", "", "title", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "contentDescription", "Leb2/p;", "action", "<init>", "(Ljava/lang/String;Lqr1/d;Ljava/lang/String;Leb2/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lqr1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqr1/d;", "Leb2/p;", "()Leb2/p;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.f2, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsToolbarActionItem {

    /* renamed from: e */
    public static final int f151474e = C62959d.f251130g;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final C62959d icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AbstractC24458p action;

    public TripsToolbarActionItem(String str, C62959d c62959d, @NotNull String contentDescription, AbstractC24458p abstractC24458p) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.title = str;
        this.icon = c62959d;
        this.contentDescription = contentDescription;
        this.action = abstractC24458p;
    }

    /* renamed from: a, reason: from getter */
    public final AbstractC24458p getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: c, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsToolbarActionItem)) {
            return false;
        }
        TripsToolbarActionItem tripsToolbarActionItem = (TripsToolbarActionItem) other;
        return Intrinsics.m123810e(this.title, tripsToolbarActionItem.title) && Intrinsics.m123810e(this.icon, tripsToolbarActionItem.icon) && Intrinsics.m123810e(this.contentDescription, tripsToolbarActionItem.contentDescription) && Intrinsics.m123810e(this.action, tripsToolbarActionItem.action);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C62959d c62959d = this.icon;
        int iHashCode2 = (((iHashCode + (c62959d == null ? 0 : c62959d.hashCode())) * 31) + this.contentDescription.hashCode()) * 31;
        AbstractC24458p abstractC24458p = this.action;
        return iHashCode2 + (abstractC24458p != null ? abstractC24458p.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsToolbarActionItem(title=" + this.title + ", icon=" + this.icon + ", contentDescription=" + this.contentDescription + ", action=" + this.action + ")";
    }
}
