package tc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSLinkStyle.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ltc3/b;", "", "", "completeText", "linkKey", "", "Ltc3/a;", OTUXParamsKeys.OT_UX_LINKS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSInlineLinks {

    /* renamed from: d */
    public static final int f289046d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String completeText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkKey;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSInlineLinkModel> links;

    public EGDSInlineLinks(@NotNull String completeText, @NotNull String linkKey, @NotNull List<EGDSInlineLinkModel> links) {
        Intrinsics.checkNotNullParameter(completeText, "completeText");
        Intrinsics.checkNotNullParameter(linkKey, "linkKey");
        Intrinsics.checkNotNullParameter(links, "links");
        this.completeText = completeText;
        this.linkKey = linkKey;
        this.links = links;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCompleteText() {
        return this.completeText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLinkKey() {
        return this.linkKey;
    }

    @NotNull
    /* renamed from: c */
    public final List<EGDSInlineLinkModel> m224974c() {
        return this.links;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSInlineLinks)) {
            return false;
        }
        EGDSInlineLinks eGDSInlineLinks = (EGDSInlineLinks) other;
        return Intrinsics.m123810e(this.completeText, eGDSInlineLinks.completeText) && Intrinsics.m123810e(this.linkKey, eGDSInlineLinks.linkKey) && Intrinsics.m123810e(this.links, eGDSInlineLinks.links);
    }

    public int hashCode() {
        return (((this.completeText.hashCode() * 31) + this.linkKey.hashCode()) * 31) + this.links.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSInlineLinks(completeText=" + this.completeText + ", linkKey=" + this.linkKey + ", links=" + this.links + ")";
    }
}
