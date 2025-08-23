package e43;

import android.graphics.drawable.Drawable;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableAdditionInformation.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b$\u0010%R+\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b!\u0010%R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\u001d\u0010%R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b&\u0010)¨\u0006*"}, m122960d2 = {"Le43/l;", "", "", "primary", "Landroid/graphics/drawable/Drawable;", MJExtensionShareKt.SHARE_TRIP_ICON_ID, MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "closeLabel", "", "secondaries", "Lkotlin/Pair;", "enrichedSecondariesPair", "enrichedSecondaries", "Le43/j;", "infoIconListener", "<init>", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Le43/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Landroid/graphics/drawable/Drawable;", "e", "()Landroid/graphics/drawable/Drawable;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "getSecondaries", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "h", "Le43/j;", "()Le43/j;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.l, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PriceTableAdditionInformation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Drawable iconId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String iconDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String closeLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Pair<String, String>> enrichedSecondariesPair;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> enrichedSecondaries;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final InterfaceC23962j infoIconListener;

    public PriceTableAdditionInformation(@NotNull String primary, Drawable drawable, String str, @NotNull String closeLabel, @NotNull List<String> secondaries, List<Pair<String, String>> list, @NotNull List<String> enrichedSecondaries, InterfaceC23962j interfaceC23962j) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(closeLabel, "closeLabel");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(enrichedSecondaries, "enrichedSecondaries");
        this.primary = primary;
        this.iconId = drawable;
        this.iconDescription = str;
        this.closeLabel = closeLabel;
        this.secondaries = secondaries;
        this.enrichedSecondariesPair = list;
        this.enrichedSecondaries = enrichedSecondaries;
        this.infoIconListener = interfaceC23962j;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCloseLabel() {
        return this.closeLabel;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m70462b() {
        return this.enrichedSecondaries;
    }

    /* renamed from: c */
    public final List<Pair<String, String>> m70463c() {
        return this.enrichedSecondariesPair;
    }

    /* renamed from: d, reason: from getter */
    public final String getIconDescription() {
        return this.iconDescription;
    }

    /* renamed from: e, reason: from getter */
    public final Drawable getIconId() {
        return this.iconId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceTableAdditionInformation)) {
            return false;
        }
        PriceTableAdditionInformation priceTableAdditionInformation = (PriceTableAdditionInformation) other;
        return Intrinsics.m123810e(this.primary, priceTableAdditionInformation.primary) && Intrinsics.m123810e(this.iconId, priceTableAdditionInformation.iconId) && Intrinsics.m123810e(this.iconDescription, priceTableAdditionInformation.iconDescription) && Intrinsics.m123810e(this.closeLabel, priceTableAdditionInformation.closeLabel) && Intrinsics.m123810e(this.secondaries, priceTableAdditionInformation.secondaries) && Intrinsics.m123810e(this.enrichedSecondariesPair, priceTableAdditionInformation.enrichedSecondariesPair) && Intrinsics.m123810e(this.enrichedSecondaries, priceTableAdditionInformation.enrichedSecondaries) && Intrinsics.m123810e(this.infoIconListener, priceTableAdditionInformation.infoIconListener);
    }

    /* renamed from: f, reason: from getter */
    public final InterfaceC23962j getInfoIconListener() {
        return this.infoIconListener;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        Drawable drawable = this.iconId;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str = this.iconDescription;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.closeLabel.hashCode()) * 31) + this.secondaries.hashCode()) * 31;
        List<Pair<String, String>> list = this.enrichedSecondariesPair;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.enrichedSecondaries.hashCode()) * 31;
        InterfaceC23962j interfaceC23962j = this.infoIconListener;
        return iHashCode4 + (interfaceC23962j != null ? interfaceC23962j.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceTableAdditionInformation(primary=" + this.primary + ", iconId=" + this.iconId + ", iconDescription=" + this.iconDescription + ", closeLabel=" + this.closeLabel + ", secondaries=" + this.secondaries + ", enrichedSecondariesPair=" + this.enrichedSecondariesPair + ", enrichedSecondaries=" + this.enrichedSecondaries + ", infoIconListener=" + this.infoIconListener + ")";
    }

    public /* synthetic */ PriceTableAdditionInformation(String str, Drawable drawable, String str2, String str3, List list, List list2, List list3, InterfaceC23962j interfaceC23962j, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, drawable, str2, str3, list, list2, list3, (i14 & 128) != 0 ? null : interfaceC23962j);
    }
}
