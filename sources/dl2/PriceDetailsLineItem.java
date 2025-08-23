package dl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p587rx.PricePresentationAdditionalInformationDialog;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b5\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010'R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010$\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010$\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010$\u001a\u0004\b5\u0010\u001b\"\u0004\b6\u0010'R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010$\u001a\u0004\b8\u0010\u001b\"\u0004\b9\u0010'R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b1\u0010<\"\u0004\b=\u0010>R$\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010;\u001a\u0004\b7\u0010<\"\u0004\b?\u0010>R$\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010;\u001a\u0004\b.\u0010<\"\u0004\b@\u0010>R*\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010A\u0012\u0004\bE\u0010F\u001a\u0004\b4\u0010B\"\u0004\bC\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010A\u001a\u0004\b(\u0010B\"\u0004\bG\u0010DR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010H\u001a\u0004\b#\u0010I\"\u0004\bJ\u0010KR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010L\u001a\u0004\b:\u0010M\"\u0004\bN\u0010OR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bP\u0010R\"\u0004\bS\u0010T¨\u0006U"}, m122960d2 = {"Ldl2/u;", "", "", "title", "", "Ldl2/k2;", "titleSubText", "titleInformationPopoverText", "value", "valueSubText", "valueSubTextRight", "Ldl2/g;", IconElement.JSON_PROPERTY_ICON, "mark", "disclaimerIcon", "Ldl2/h;", "informationPopover", "additionalInformationPopover", "Lrx/uc;", "additionalInformationDialog", "Lmd3/c;", "theme", "Lmd3/d;", TextElement.JSON_PROPERTY_WEIGHT, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldl2/g;Ldl2/g;Ldl2/g;Ldl2/h;Ldl2/h;Lrx/uc;Lmd3/c;Lmd3/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;)V", "b", "Ljava/util/List;", "j", "()Ljava/util/List;", "x", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "w", "d", "k", "y", "e", "l", "z", PhoneLaunchActivity.TAG, "m", "A", "g", "Ldl2/g;", "()Ldl2/g;", "r", "(Ldl2/g;)V", "t", "q", "Ldl2/h;", "()Ldl2/h;", "s", "(Ldl2/h;)V", "getInformationPopover$annotations", "()V", "p", "Lrx/uc;", "()Lrx/uc;", "o", "(Lrx/uc;)V", "Lmd3/c;", "()Lmd3/c;", "u", "(Lmd3/c;)V", "n", "Lmd3/d;", "()Lmd3/d;", "B", "(Lmd3/d;)V", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.u, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceDetailsLineItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public List<SubText> titleSubText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public String titleInformationPopoverText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String value;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public String valueSubText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public String valueSubTextRight;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public Icon icon;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public Icon mark;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public Icon disclaimerIcon;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public InformationPopover informationPopover;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public InformationPopover additionalInformationPopover;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public PricePresentationAdditionalInformationDialog additionalInformationDialog;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public EnumC52075c theme;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public EnumC52076d weight;

    public PriceDetailsLineItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* renamed from: A */
    public final void m65482A(String str) {
        this.valueSubTextRight = str;
    }

    /* renamed from: B */
    public final void m65483B(EnumC52076d enumC52076d) {
        this.weight = enumC52076d;
    }

    /* renamed from: a, reason: from getter */
    public final PricePresentationAdditionalInformationDialog getAdditionalInformationDialog() {
        return this.additionalInformationDialog;
    }

    /* renamed from: b, reason: from getter */
    public final InformationPopover getAdditionalInformationPopover() {
        return this.additionalInformationPopover;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getDisclaimerIcon() {
        return this.disclaimerIcon;
    }

    /* renamed from: d, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: e, reason: from getter */
    public final InformationPopover getInformationPopover() {
        return this.informationPopover;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailsLineItem)) {
            return false;
        }
        PriceDetailsLineItem priceDetailsLineItem = (PriceDetailsLineItem) other;
        return Intrinsics.m123810e(this.title, priceDetailsLineItem.title) && Intrinsics.m123810e(this.titleSubText, priceDetailsLineItem.titleSubText) && Intrinsics.m123810e(this.titleInformationPopoverText, priceDetailsLineItem.titleInformationPopoverText) && Intrinsics.m123810e(this.value, priceDetailsLineItem.value) && Intrinsics.m123810e(this.valueSubText, priceDetailsLineItem.valueSubText) && Intrinsics.m123810e(this.valueSubTextRight, priceDetailsLineItem.valueSubTextRight) && Intrinsics.m123810e(this.icon, priceDetailsLineItem.icon) && Intrinsics.m123810e(this.mark, priceDetailsLineItem.mark) && Intrinsics.m123810e(this.disclaimerIcon, priceDetailsLineItem.disclaimerIcon) && Intrinsics.m123810e(this.informationPopover, priceDetailsLineItem.informationPopover) && Intrinsics.m123810e(this.additionalInformationPopover, priceDetailsLineItem.additionalInformationPopover) && Intrinsics.m123810e(this.additionalInformationDialog, priceDetailsLineItem.additionalInformationDialog) && this.theme == priceDetailsLineItem.theme && this.weight == priceDetailsLineItem.weight;
    }

    /* renamed from: f, reason: from getter */
    public final Icon getMark() {
        return this.mark;
    }

    /* renamed from: g, reason: from getter */
    public final EnumC52075c getTheme() {
        return this.theme;
    }

    /* renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SubText> list = this.titleSubText;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.titleInformationPopoverText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.valueSubText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.valueSubTextRight;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode7 = (iHashCode6 + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.mark;
        int iHashCode8 = (iHashCode7 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        Icon icon3 = this.disclaimerIcon;
        int iHashCode9 = (iHashCode8 + (icon3 == null ? 0 : icon3.hashCode())) * 31;
        InformationPopover informationPopover = this.informationPopover;
        int iHashCode10 = (iHashCode9 + (informationPopover == null ? 0 : informationPopover.hashCode())) * 31;
        InformationPopover informationPopover2 = this.additionalInformationPopover;
        int iHashCode11 = (iHashCode10 + (informationPopover2 == null ? 0 : informationPopover2.hashCode())) * 31;
        PricePresentationAdditionalInformationDialog pricePresentationAdditionalInformationDialog = this.additionalInformationDialog;
        int iHashCode12 = (iHashCode11 + (pricePresentationAdditionalInformationDialog == null ? 0 : pricePresentationAdditionalInformationDialog.hashCode())) * 31;
        EnumC52075c enumC52075c = this.theme;
        int iHashCode13 = (iHashCode12 + (enumC52075c == null ? 0 : enumC52075c.hashCode())) * 31;
        EnumC52076d enumC52076d = this.weight;
        return iHashCode13 + (enumC52076d != null ? enumC52076d.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getTitleInformationPopoverText() {
        return this.titleInformationPopoverText;
    }

    /* renamed from: j */
    public final List<SubText> m65493j() {
        return this.titleSubText;
    }

    /* renamed from: k, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: l, reason: from getter */
    public final String getValueSubText() {
        return this.valueSubText;
    }

    /* renamed from: m, reason: from getter */
    public final String getValueSubTextRight() {
        return this.valueSubTextRight;
    }

    /* renamed from: n, reason: from getter */
    public final EnumC52076d getWeight() {
        return this.weight;
    }

    /* renamed from: o */
    public final void m65498o(PricePresentationAdditionalInformationDialog pricePresentationAdditionalInformationDialog) {
        this.additionalInformationDialog = pricePresentationAdditionalInformationDialog;
    }

    /* renamed from: p */
    public final void m65499p(InformationPopover informationPopover) {
        this.additionalInformationPopover = informationPopover;
    }

    /* renamed from: q */
    public final void m65500q(Icon icon) {
        this.disclaimerIcon = icon;
    }

    /* renamed from: r */
    public final void m65501r(Icon icon) {
        this.icon = icon;
    }

    /* renamed from: s */
    public final void m65502s(InformationPopover informationPopover) {
        this.informationPopover = informationPopover;
    }

    /* renamed from: t */
    public final void m65503t(Icon icon) {
        this.mark = icon;
    }

    @NotNull
    public String toString() {
        return "PriceDetailsLineItem(title=" + this.title + ", titleSubText=" + this.titleSubText + ", titleInformationPopoverText=" + this.titleInformationPopoverText + ", value=" + this.value + ", valueSubText=" + this.valueSubText + ", valueSubTextRight=" + this.valueSubTextRight + ", icon=" + this.icon + ", mark=" + this.mark + ", disclaimerIcon=" + this.disclaimerIcon + ", informationPopover=" + this.informationPopover + ", additionalInformationPopover=" + this.additionalInformationPopover + ", additionalInformationDialog=" + this.additionalInformationDialog + ", theme=" + this.theme + ", weight=" + this.weight + ")";
    }

    /* renamed from: u */
    public final void m65504u(EnumC52075c enumC52075c) {
        this.theme = enumC52075c;
    }

    /* renamed from: v */
    public final void m65505v(String str) {
        this.title = str;
    }

    /* renamed from: w */
    public final void m65506w(String str) {
        this.titleInformationPopoverText = str;
    }

    /* renamed from: x */
    public final void m65507x(List<SubText> list) {
        this.titleSubText = list;
    }

    /* renamed from: y */
    public final void m65508y(String str) {
        this.value = str;
    }

    /* renamed from: z */
    public final void m65509z(String str) {
        this.valueSubText = str;
    }

    public PriceDetailsLineItem(String str, List<SubText> list, String str2, String str3, String str4, String str5, Icon icon, Icon icon2, Icon icon3, InformationPopover informationPopover, InformationPopover informationPopover2, PricePresentationAdditionalInformationDialog pricePresentationAdditionalInformationDialog, EnumC52075c enumC52075c, EnumC52076d enumC52076d) {
        this.title = str;
        this.titleSubText = list;
        this.titleInformationPopoverText = str2;
        this.value = str3;
        this.valueSubText = str4;
        this.valueSubTextRight = str5;
        this.icon = icon;
        this.mark = icon2;
        this.disclaimerIcon = icon3;
        this.informationPopover = informationPopover;
        this.additionalInformationPopover = informationPopover2;
        this.additionalInformationDialog = pricePresentationAdditionalInformationDialog;
        this.theme = enumC52075c;
        this.weight = enumC52076d;
    }

    public /* synthetic */ PriceDetailsLineItem(String str, List list, String str2, String str3, String str4, String str5, Icon icon, Icon icon2, Icon icon3, InformationPopover informationPopover, InformationPopover informationPopover2, PricePresentationAdditionalInformationDialog pricePresentationAdditionalInformationDialog, EnumC52075c enumC52075c, EnumC52076d enumC52076d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : str5, (i14 & 64) != 0 ? null : icon, (i14 & 128) != 0 ? null : icon2, (i14 & 256) != 0 ? null : icon3, (i14 & 512) != 0 ? null : informationPopover, (i14 & 1024) != 0 ? null : informationPopover2, (i14 & 2048) != 0 ? null : pricePresentationAdditionalInformationDialog, (i14 & 4096) != 0 ? null : enumC52075c, (i14 & Segment.SIZE) != 0 ? null : enumC52076d);
    }
}
