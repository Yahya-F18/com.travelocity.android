package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcd2/i3;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcd2/k3;", "linkAction", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcd2/k3;Lqr1/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcd2/k3;", "()Lcd2/k3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqr1/d;", "getIcon", "()Lqr1/d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.i3, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class StandardLinkData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UILinkActionData linkAction;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final C62959d icon;

    public StandardLinkData(@NotNull String text, @NotNull UILinkActionData linkAction, C62959d c62959d) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(linkAction, "linkAction");
        this.text = text;
        this.linkAction = linkAction;
        this.icon = c62959d;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final UILinkActionData getLinkAction() {
        return this.linkAction;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandardLinkData)) {
            return false;
        }
        StandardLinkData standardLinkData = (StandardLinkData) other;
        return Intrinsics.m123810e(this.text, standardLinkData.text) && Intrinsics.m123810e(this.linkAction, standardLinkData.linkAction) && Intrinsics.m123810e(this.icon, standardLinkData.icon);
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.linkAction.hashCode()) * 31;
        C62959d c62959d = this.icon;
        return iHashCode + (c62959d == null ? 0 : c62959d.hashCode());
    }

    @NotNull
    public String toString() {
        return "StandardLinkData(text=" + this.text + ", linkAction=" + this.linkAction + ", icon=" + this.icon + ")";
    }
}
