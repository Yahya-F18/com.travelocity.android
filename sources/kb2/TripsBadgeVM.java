package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vb3.EnumC77608b;
import vb3.EnumC77609c;

/* compiled from: TripsBadgeVM.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lkb2/j0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "contentDescription", "Lvb3/c;", "theme", "Lvb3/b;", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lvb3/c;Lvb3/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lvb3/c;", "d", "()Lvb3/c;", "Lvb3/b;", "()Lvb3/b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.j0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsBadgeVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EnumC77609c theme;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC77608b size;

    public TripsBadgeVM(String str, String str2, EnumC77609c enumC77609c, @NotNull EnumC77608b size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.text = str;
        this.contentDescription = str2;
        this.theme = enumC77609c;
        this.size = size;
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC77608b getSize() {
        return this.size;
    }

    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: d, reason: from getter */
    public final EnumC77609c getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsBadgeVM)) {
            return false;
        }
        TripsBadgeVM tripsBadgeVM = (TripsBadgeVM) other;
        return Intrinsics.m123810e(this.text, tripsBadgeVM.text) && Intrinsics.m123810e(this.contentDescription, tripsBadgeVM.contentDescription) && this.theme == tripsBadgeVM.theme && this.size == tripsBadgeVM.size;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        EnumC77609c enumC77609c = this.theme;
        return ((iHashCode2 + (enumC77609c != null ? enumC77609c.hashCode() : 0)) * 31) + this.size.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsBadgeVM(text=" + this.text + ", contentDescription=" + this.contentDescription + ", theme=" + this.theme + ", size=" + this.size + ")";
    }
}
