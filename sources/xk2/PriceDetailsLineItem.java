package xk2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010#R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u0017\"\u0004\b,\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010#R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b*\u00102\"\u0004\b3\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b0\u00102\"\u0004\b6\u00104R$\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u00101\u001a\u0004\b\u001f\u00102\"\u0004\b7\u00104R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00108\u001a\u0004\b$\u00109\"\u0004\b:\u0010;R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010<\u001a\u0004\b-\u0010=\"\u0004\b>\u0010?R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010@\u001a\u0004\b5\u0010A\"\u0004\bB\u0010CR$\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010@\u001a\u0004\bD\u0010A\"\u0004\bE\u0010C¨\u0006F"}, m122960d2 = {"Lxk2/i;", "", "", "title", "", "Lxk2/j;", "titleSubText", "value", "valueSubText", "Lxk2/e;", IconElement.JSON_PROPERTY_ICON, "mark", "disclaimerIcon", "Lke/l;", "disclaimerIconAnalytics", "Lxk2/f;", "informationPopover", "Lmd3/c;", "theme", "valueTheme", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lxk2/e;Lxk2/e;Lxk2/e;Lke/l;Lxk2/f;Lmd3/c;Lmd3/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "r", "(Ljava/lang/String;)V", "b", "Ljava/util/List;", "h", "()Ljava/util/List;", "s", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "t", "d", "j", "u", "e", "Lxk2/e;", "()Lxk2/e;", "n", "(Lxk2/e;)V", PhoneLaunchActivity.TAG, "p", "l", "Lke/l;", "()Lke/l;", "m", "(Lke/l;)V", "Lxk2/f;", "()Lxk2/f;", "o", "(Lxk2/f;)V", "Lmd3/c;", "()Lmd3/c;", "q", "(Lmd3/c;)V", "k", Defaults.ABLY_VERSION_PARAM, "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk2.i, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceDetailsLineItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public List<SubText> titleSubText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public String value;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String valueSubText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public Icon icon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public Icon mark;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public Icon disclaimerIcon;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public ClientSideAnalytics disclaimerIconAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public InformationPopover informationPopover;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public EnumC52075c theme;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public EnumC52075c valueTheme;

    public PriceDetailsLineItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* renamed from: a, reason: from getter */
    public final Icon getDisclaimerIcon() {
        return this.disclaimerIcon;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getDisclaimerIconAnalytics() {
        return this.disclaimerIconAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: d, reason: from getter */
    public final InformationPopover getInformationPopover() {
        return this.informationPopover;
    }

    /* renamed from: e, reason: from getter */
    public final Icon getMark() {
        return this.mark;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailsLineItem)) {
            return false;
        }
        PriceDetailsLineItem priceDetailsLineItem = (PriceDetailsLineItem) other;
        return Intrinsics.m123810e(this.title, priceDetailsLineItem.title) && Intrinsics.m123810e(this.titleSubText, priceDetailsLineItem.titleSubText) && Intrinsics.m123810e(this.value, priceDetailsLineItem.value) && Intrinsics.m123810e(this.valueSubText, priceDetailsLineItem.valueSubText) && Intrinsics.m123810e(this.icon, priceDetailsLineItem.icon) && Intrinsics.m123810e(this.mark, priceDetailsLineItem.mark) && Intrinsics.m123810e(this.disclaimerIcon, priceDetailsLineItem.disclaimerIcon) && Intrinsics.m123810e(this.disclaimerIconAnalytics, priceDetailsLineItem.disclaimerIconAnalytics) && Intrinsics.m123810e(this.informationPopover, priceDetailsLineItem.informationPopover) && this.theme == priceDetailsLineItem.theme && this.valueTheme == priceDetailsLineItem.valueTheme;
    }

    /* renamed from: f, reason: from getter */
    public final EnumC52075c getTheme() {
        return this.theme;
    }

    /* renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: h */
    public final List<SubText> m262404h() {
        return this.titleSubText;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SubText> list = this.titleSubText;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.value;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.valueSubText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode5 = (iHashCode4 + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.mark;
        int iHashCode6 = (iHashCode5 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        Icon icon3 = this.disclaimerIcon;
        int iHashCode7 = (iHashCode6 + (icon3 == null ? 0 : icon3.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.disclaimerIconAnalytics;
        int iHashCode8 = (iHashCode7 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        InformationPopover informationPopover = this.informationPopover;
        int iHashCode9 = (iHashCode8 + (informationPopover == null ? 0 : informationPopover.hashCode())) * 31;
        EnumC52075c enumC52075c = this.theme;
        int iHashCode10 = (iHashCode9 + (enumC52075c == null ? 0 : enumC52075c.hashCode())) * 31;
        EnumC52075c enumC52075c2 = this.valueTheme;
        return iHashCode10 + (enumC52075c2 != null ? enumC52075c2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: j, reason: from getter */
    public final String getValueSubText() {
        return this.valueSubText;
    }

    /* renamed from: k, reason: from getter */
    public final EnumC52075c getValueTheme() {
        return this.valueTheme;
    }

    /* renamed from: l */
    public final void m262408l(Icon icon) {
        this.disclaimerIcon = icon;
    }

    /* renamed from: m */
    public final void m262409m(ClientSideAnalytics clientSideAnalytics) {
        this.disclaimerIconAnalytics = clientSideAnalytics;
    }

    /* renamed from: n */
    public final void m262410n(Icon icon) {
        this.icon = icon;
    }

    /* renamed from: o */
    public final void m262411o(InformationPopover informationPopover) {
        this.informationPopover = informationPopover;
    }

    /* renamed from: p */
    public final void m262412p(Icon icon) {
        this.mark = icon;
    }

    /* renamed from: q */
    public final void m262413q(EnumC52075c enumC52075c) {
        this.theme = enumC52075c;
    }

    /* renamed from: r */
    public final void m262414r(String str) {
        this.title = str;
    }

    /* renamed from: s */
    public final void m262415s(List<SubText> list) {
        this.titleSubText = list;
    }

    /* renamed from: t */
    public final void m262416t(String str) {
        this.value = str;
    }

    @NotNull
    public String toString() {
        return "PriceDetailsLineItem(title=" + this.title + ", titleSubText=" + this.titleSubText + ", value=" + this.value + ", valueSubText=" + this.valueSubText + ", icon=" + this.icon + ", mark=" + this.mark + ", disclaimerIcon=" + this.disclaimerIcon + ", disclaimerIconAnalytics=" + this.disclaimerIconAnalytics + ", informationPopover=" + this.informationPopover + ", theme=" + this.theme + ", valueTheme=" + this.valueTheme + ")";
    }

    /* renamed from: u */
    public final void m262417u(String str) {
        this.valueSubText = str;
    }

    /* renamed from: v */
    public final void m262418v(EnumC52075c enumC52075c) {
        this.valueTheme = enumC52075c;
    }

    public PriceDetailsLineItem(String str, List<SubText> list, String str2, String str3, Icon icon, Icon icon2, Icon icon3, ClientSideAnalytics clientSideAnalytics, InformationPopover informationPopover, EnumC52075c enumC52075c, EnumC52075c enumC52075c2) {
        this.title = str;
        this.titleSubText = list;
        this.value = str2;
        this.valueSubText = str3;
        this.icon = icon;
        this.mark = icon2;
        this.disclaimerIcon = icon3;
        this.disclaimerIconAnalytics = clientSideAnalytics;
        this.informationPopover = informationPopover;
        this.theme = enumC52075c;
        this.valueTheme = enumC52075c2;
    }

    public /* synthetic */ PriceDetailsLineItem(String str, List list, String str2, String str3, Icon icon, Icon icon2, Icon icon3, ClientSideAnalytics clientSideAnalytics, InformationPopover informationPopover, EnumC52075c enumC52075c, EnumC52075c enumC52075c2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : icon, (i14 & 32) != 0 ? null : icon2, (i14 & 64) != 0 ? null : icon3, (i14 & 128) != 0 ? null : clientSideAnalytics, (i14 & 256) != 0 ? null : informationPopover, (i14 & 512) != 0 ? null : enumC52075c, (i14 & 1024) != 0 ? null : enumC52075c2);
    }
}
