package gm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgm2/f;", "", "", "contentDescription", "Lnd3/t;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lnd3/t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnd3/t;", "()Lnd3/t;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class NavigationIconData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EnumC54971t icon;

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationIconData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC54971t getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationIconData)) {
            return false;
        }
        NavigationIconData navigationIconData = (NavigationIconData) other;
        return Intrinsics.m123810e(this.contentDescription, navigationIconData.contentDescription) && this.icon == navigationIconData.icon;
    }

    public int hashCode() {
        String str = this.contentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        EnumC54971t enumC54971t = this.icon;
        return iHashCode + (enumC54971t != null ? enumC54971t.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NavigationIconData(contentDescription=" + this.contentDescription + ", icon=" + this.icon + ")";
    }

    public NavigationIconData(String str, EnumC54971t enumC54971t) {
        this.contentDescription = str;
        this.icon = enumC54971t;
    }

    public /* synthetic */ NavigationIconData(String str, EnumC54971t enumC54971t, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : enumC54971t);
    }
}
