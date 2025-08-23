package dl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b \u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u001aR$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u001d\"\u0004\b&\u0010\u001f¨\u0006*"}, m122960d2 = {"Ldl2/f;", "", "", "title", "Ldl2/g;", IconElement.JSON_PROPERTY_ICON, "mark", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "disclaimerText", "disclaimerIcon", "<init>", "(Ljava/lang/String;Ldl2/g;Ldl2/g;Lmd0/tn3;Ljava/lang/String;Ldl2/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "setTitle", "(Ljava/lang/String;)V", "b", "Ldl2/g;", "()Ldl2/g;", "g", "(Ldl2/g;)V", "h", "d", "Lmd0/tn3;", "()Lmd0/tn3;", "setWeight", "(Lmd0/tn3;)V", "e", "getDisclaimerText", PhoneLaunchActivity.TAG, "getDisclaimerIcon", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FooterLineItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public Icon icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public Icon mark;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public tn3 weight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public String disclaimerText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public Icon disclaimerIcon;

    public FooterLineItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: b, reason: from getter */
    public final Icon getMark() {
        return this.mark;
    }

    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: d, reason: from getter */
    public final tn3 getWeight() {
        return this.weight;
    }

    /* renamed from: e */
    public final void m65265e(Icon icon) {
        this.disclaimerIcon = icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FooterLineItem)) {
            return false;
        }
        FooterLineItem footerLineItem = (FooterLineItem) other;
        return Intrinsics.m123810e(this.title, footerLineItem.title) && Intrinsics.m123810e(this.icon, footerLineItem.icon) && Intrinsics.m123810e(this.mark, footerLineItem.mark) && this.weight == footerLineItem.weight && Intrinsics.m123810e(this.disclaimerText, footerLineItem.disclaimerText) && Intrinsics.m123810e(this.disclaimerIcon, footerLineItem.disclaimerIcon);
    }

    /* renamed from: f */
    public final void m65266f(String str) {
        this.disclaimerText = str;
    }

    /* renamed from: g */
    public final void m65267g(Icon icon) {
        this.icon = icon;
    }

    /* renamed from: h */
    public final void m65268h(Icon icon) {
        this.mark = icon;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.mark;
        int iHashCode3 = (iHashCode2 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        tn3 tn3Var = this.weight;
        int iHashCode4 = (iHashCode3 + (tn3Var == null ? 0 : tn3Var.hashCode())) * 31;
        String str2 = this.disclaimerText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Icon icon3 = this.disclaimerIcon;
        return iHashCode5 + (icon3 != null ? icon3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FooterLineItem(title=" + this.title + ", icon=" + this.icon + ", mark=" + this.mark + ", weight=" + this.weight + ", disclaimerText=" + this.disclaimerText + ", disclaimerIcon=" + this.disclaimerIcon + ")";
    }

    public FooterLineItem(String str, Icon icon, Icon icon2, tn3 tn3Var, String str2, Icon icon3) {
        this.title = str;
        this.icon = icon;
        this.mark = icon2;
        this.weight = tn3Var;
        this.disclaimerText = str2;
        this.disclaimerIcon = icon3;
    }

    public /* synthetic */ FooterLineItem(String str, Icon icon, Icon icon2, tn3 tn3Var, String str2, Icon icon3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : icon, (i14 & 4) != 0 ? null : icon2, (i14 & 8) != 0 ? null : tn3Var, (i14 & 16) != 0 ? null : str2, (i14 & 32) != 0 ? null : icon3);
    }
}
