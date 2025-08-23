package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JourneyDetailsBadge.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lp32/w;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lp32/z;", "link", "Lp32/h;", "badge", "<init>", "(Ljava/lang/String;Lp32/z;Lp32/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lp32/z;", "()Lp32/z;", "Lp32/h;", "()Lp32/h;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.w, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneyDetailsBadge {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LinkData link;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final BadgeData badge;

    public JourneyDetailsBadge(@NotNull String text, LinkData linkData, @NotNull BadgeData badge) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(badge, "badge");
        this.text = text;
        this.link = linkData;
        this.badge = badge;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BadgeData getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final LinkData getLink() {
        return this.link;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyDetailsBadge)) {
            return false;
        }
        JourneyDetailsBadge journeyDetailsBadge = (JourneyDetailsBadge) other;
        return Intrinsics.m123810e(this.text, journeyDetailsBadge.text) && Intrinsics.m123810e(this.link, journeyDetailsBadge.link) && Intrinsics.m123810e(this.badge, journeyDetailsBadge.badge);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        LinkData linkData = this.link;
        return ((iHashCode + (linkData == null ? 0 : linkData.hashCode())) * 31) + this.badge.hashCode();
    }

    @NotNull
    public String toString() {
        return "JourneyDetailsBadge(text=" + this.text + ", link=" + this.link + ", badge=" + this.badge + ")";
    }
}
