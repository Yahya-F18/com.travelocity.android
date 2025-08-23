package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lcd2/a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "theme", "<init>", "(Ljava/lang/String;Lqr1/d;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lqr1/d;Ljava/lang/String;)Lcd2/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lqr1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqr1/d;", "getTheme", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AmenityData {

    /* renamed from: d */
    public static final int f40397d = C62959d.f251130g;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final C62959d icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String theme;

    public AmenityData(@NotNull String text, @NotNull C62959d icon, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.text = text;
        this.icon = icon;
        this.theme = str;
    }

    /* renamed from: b */
    public static /* synthetic */ AmenityData m32350b(AmenityData amenityData, String str, C62959d c62959d, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = amenityData.text;
        }
        if ((i14 & 2) != 0) {
            c62959d = amenityData.icon;
        }
        if ((i14 & 4) != 0) {
            str2 = amenityData.theme;
        }
        return amenityData.m32351a(str, c62959d, str2);
    }

    @NotNull
    /* renamed from: a */
    public final AmenityData m32351a(@NotNull String text, @NotNull C62959d icon, String theme) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new AmenityData(text, icon, theme);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmenityData)) {
            return false;
        }
        AmenityData amenityData = (AmenityData) other;
        return Intrinsics.m123810e(this.text, amenityData.text) && Intrinsics.m123810e(this.icon, amenityData.icon) && Intrinsics.m123810e(this.theme, amenityData.theme);
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.icon.hashCode()) * 31;
        String str = this.theme;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AmenityData(text=" + this.text + ", icon=" + this.icon + ", theme=" + this.theme + ")";
    }
}
