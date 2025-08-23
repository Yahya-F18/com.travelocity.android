package dc2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingToolbarData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJH\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001f\u0010\u000f¨\u0006\""}, m122960d2 = {"Ldc2/b;", "", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lnd3/x;", "type", "Lnd3/t;", "navIcon", "navIconContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnd3/x;Lnd3/t;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lnd3/x;Lnd3/t;Ljava/lang/String;)Ldc2/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnd3/x;", "g", "()Lnd3/x;", "d", "Lnd3/t;", "()Lnd3/t;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dc2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingToolbarData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC54975x type;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC54971t navIcon;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String navIconContentDescription;

    public LodgingToolbarData() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingToolbarData m63497b(LodgingToolbarData lodgingToolbarData, String str, String str2, EnumC54975x enumC54975x, EnumC54971t enumC54971t, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lodgingToolbarData.title;
        }
        if ((i14 & 2) != 0) {
            str2 = lodgingToolbarData.subtitle;
        }
        if ((i14 & 4) != 0) {
            enumC54975x = lodgingToolbarData.type;
        }
        if ((i14 & 8) != 0) {
            enumC54971t = lodgingToolbarData.navIcon;
        }
        if ((i14 & 16) != 0) {
            str3 = lodgingToolbarData.navIconContentDescription;
        }
        String str4 = str3;
        EnumC54975x enumC54975x2 = enumC54975x;
        return lodgingToolbarData.m63498a(str, str2, enumC54975x2, enumC54971t, str4);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingToolbarData m63498a(String title, String subtitle, @NotNull EnumC54975x type, @NotNull EnumC54971t navIcon, String navIconContentDescription) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(navIcon, "navIcon");
        return new LodgingToolbarData(title, subtitle, type, navIcon, navIconContentDescription);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC54971t getNavIcon() {
        return this.navIcon;
    }

    /* renamed from: d, reason: from getter */
    public final String getNavIconContentDescription() {
        return this.navIconContentDescription;
    }

    /* renamed from: e, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingToolbarData)) {
            return false;
        }
        LodgingToolbarData lodgingToolbarData = (LodgingToolbarData) other;
        return Intrinsics.m123810e(this.title, lodgingToolbarData.title) && Intrinsics.m123810e(this.subtitle, lodgingToolbarData.subtitle) && this.type == lodgingToolbarData.type && this.navIcon == lodgingToolbarData.navIcon && Intrinsics.m123810e(this.navIconContentDescription, lodgingToolbarData.navIconContentDescription);
    }

    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EnumC54975x getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31) + this.navIcon.hashCode()) * 31;
        String str3 = this.navIconContentDescription;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingToolbarData(title=" + this.title + ", subtitle=" + this.subtitle + ", type=" + this.type + ", navIcon=" + this.navIcon + ", navIconContentDescription=" + this.navIconContentDescription + ")";
    }

    public LodgingToolbarData(String str, String str2, @NotNull EnumC54975x type, @NotNull EnumC54971t navIcon, String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(navIcon, "navIcon");
        this.title = str;
        this.subtitle = str2;
        this.type = type;
        this.navIcon = navIcon;
        this.navIconContentDescription = str3;
    }

    public /* synthetic */ LodgingToolbarData(String str, String str2, EnumC54975x enumC54975x, EnumC54971t enumC54971t, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? EnumC54975x.f217496e : enumC54975x, (i14 & 8) != 0 ? EnumC54971t.f217475e : enumC54971t, (i14 & 16) != 0 ? null : str3);
    }
}
