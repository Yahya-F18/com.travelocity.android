package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsBadge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Ldh1/r;", "Ljava/io/Serializable;", "Lge/s;", "badge", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lge/s;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lge/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/s;", "e", "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.r, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PackageSearchCardMerchandisingHeader implements Serializable {

    /* renamed from: f */
    public static final int f75546f = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EgdsBadge badge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String text;

    public PackageSearchCardMerchandisingHeader(EgdsBadge egdsBadge, String str) {
        this.badge = egdsBadge;
        this.text = str;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsBadge getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchCardMerchandisingHeader)) {
            return false;
        }
        PackageSearchCardMerchandisingHeader packageSearchCardMerchandisingHeader = (PackageSearchCardMerchandisingHeader) other;
        return Intrinsics.m123810e(this.badge, packageSearchCardMerchandisingHeader.badge) && Intrinsics.m123810e(this.text, packageSearchCardMerchandisingHeader.text);
    }

    public int hashCode() {
        EgdsBadge egdsBadge = this.badge;
        int iHashCode = (egdsBadge == null ? 0 : egdsBadge.hashCode()) * 31;
        String str = this.text;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackageSearchCardMerchandisingHeader(badge=" + this.badge + ", text=" + this.text + ")";
    }
}
