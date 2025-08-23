package tb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC46996bm;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingMessagingResultData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, m122960d2 = {"Ltb2/y;", "", "Lmd0/bm;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "", "description", "url", "<init>", "(Lmd0/bm;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/bm;", "getAspectRatio", "()Lmd0/bm;", "b", "Ljava/lang/String;", "getDescription", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getUrl", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tb2.y, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class MessagingImage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EnumC46996bm aspectRatio;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String url;

    public MessagingImage() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagingImage)) {
            return false;
        }
        MessagingImage messagingImage = (MessagingImage) other;
        return this.aspectRatio == messagingImage.aspectRatio && Intrinsics.m123810e(this.description, messagingImage.description) && Intrinsics.m123810e(this.url, messagingImage.url);
    }

    public int hashCode() {
        EnumC46996bm enumC46996bm = this.aspectRatio;
        int iHashCode = (enumC46996bm == null ? 0 : enumC46996bm.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagingImage(aspectRatio=" + this.aspectRatio + ", description=" + this.description + ", url=" + this.url + ")";
    }

    public MessagingImage(EnumC46996bm enumC46996bm, String str, String str2) {
        this.aspectRatio = enumC46996bm;
        this.description = str;
        this.url = str2;
    }

    public /* synthetic */ MessagingImage(EnumC46996bm enumC46996bm, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : enumC46996bm, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2);
    }
}
