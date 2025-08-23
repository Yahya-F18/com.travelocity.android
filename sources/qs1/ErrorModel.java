package qs1;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg1.Banner;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lqs1/j;", "", "", GrowthMobileProviderImpl.MESSAGE, "Lqs1/k;", "type", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "<init>", "(Ljava/lang/String;Lqs1/k;Ljava/lang/String;)V", "Llg1/h;", "banner", "(Llg1/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqs1/k;", "getType", "()Lqs1/k;", "getType$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.j, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ErrorModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC63002k type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconId;

    public ErrorModel() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorModel)) {
            return false;
        }
        ErrorModel errorModel = (ErrorModel) other;
        return Intrinsics.m123810e(this.message, errorModel.message) && this.type == errorModel.type && Intrinsics.m123810e(this.iconId, errorModel.iconId);
    }

    public int hashCode() {
        return (((this.message.hashCode() * 31) + this.type.hashCode()) * 31) + this.iconId.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorModel(message=" + this.message + ", type=" + this.type + ", iconId=" + this.iconId + ")";
    }

    public ErrorModel(@NotNull String message, @NotNull EnumC63002k type, @NotNull String iconId) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        this.message = message;
        this.type = type;
        this.iconId = iconId;
    }

    public /* synthetic */ ErrorModel(String str, EnumC63002k enumC63002k, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? EnumC63002k.f251368e : enumC63002k, (i14 & 4) != 0 ? "icon__info" : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorModel(@NotNull Banner banner) {
        this(banner.getTitle(), EnumC63002k.f251368e, banner.getIcon().getIcon().getToken());
        Intrinsics.checkNotNullParameter(banner, "banner");
    }
}
