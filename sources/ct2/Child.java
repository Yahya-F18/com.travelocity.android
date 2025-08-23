package ct2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelContentTextRichText.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0019\b\u0082\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001a\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u001f\u0010#R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b!\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b&\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b$\u0010\u0013R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001d\u0010,¨\u0006-"}, m122960d2 = {"Lct2/a;", "", "", "type", "value", TextNodeElement.JSON_PROPERTY_TEXT, "", "bold", "emphasis", "italic", "underline", "superscript", "subscript", "url", "", "children", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "g", "getUnderline", "getSuperscript", "i", "getSubscript", "j", "k", "Ljava/util/List;", "()Ljava/util/List;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ct2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class Child {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("type")
    public final String type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("value")
    public final String value;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(TextNodeElement.JSON_PROPERTY_TEXT)
    public final String text;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("bold")
    public final Boolean bold;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("emphasis")
    public final Boolean emphasis;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("italic")
    public final Boolean italic;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("underline")
    public final Boolean underline;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("superscript")
    public final Boolean superscript;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("subscript")
    public final Boolean subscript;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("url")
    public final String url;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("children")
    public final List<Child> children;

    public Child() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* renamed from: a, reason: from getter */
    public final Boolean getBold() {
        return this.bold;
    }

    /* renamed from: b */
    public final List<Child> m60492b() {
        return this.children;
    }

    /* renamed from: c, reason: from getter */
    public final Boolean getEmphasis() {
        return this.emphasis;
    }

    /* renamed from: d, reason: from getter */
    public final Boolean getItalic() {
        return this.italic;
    }

    /* renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Child)) {
            return false;
        }
        Child child = (Child) other;
        return Intrinsics.m123810e(this.type, child.type) && Intrinsics.m123810e(this.value, child.value) && Intrinsics.m123810e(this.text, child.text) && Intrinsics.m123810e(this.bold, child.bold) && Intrinsics.m123810e(this.emphasis, child.emphasis) && Intrinsics.m123810e(this.italic, child.italic) && Intrinsics.m123810e(this.underline, child.underline) && Intrinsics.m123810e(this.superscript, child.superscript) && Intrinsics.m123810e(this.subscript, child.subscript) && Intrinsics.m123810e(this.url, child.url) && Intrinsics.m123810e(this.children, child.children);
    }

    /* renamed from: f, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: g, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: h, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.bold;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.emphasis;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.italic;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.underline;
        int iHashCode7 = (iHashCode6 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.superscript;
        int iHashCode8 = (iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.subscript;
        int iHashCode9 = (iHashCode8 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str4 = this.url;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Child> list = this.children;
        return iHashCode10 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Child(type=" + this.type + ", value=" + this.value + ", text=" + this.text + ", bold=" + this.bold + ", emphasis=" + this.emphasis + ", italic=" + this.italic + ", underline=" + this.underline + ", superscript=" + this.superscript + ", subscript=" + this.subscript + ", url=" + this.url + ", children=" + this.children + ")";
    }

    public Child(String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str4, List<Child> list) {
        this.type = str;
        this.value = str2;
        this.text = str3;
        this.bold = bool;
        this.emphasis = bool2;
        this.italic = bool3;
        this.underline = bool4;
        this.superscript = bool5;
        this.subscript = bool6;
        this.url = str4;
        this.children = list;
    }

    public /* synthetic */ Child(String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str4, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? Boolean.FALSE : bool, (i14 & 16) != 0 ? Boolean.FALSE : bool2, (i14 & 32) != 0 ? Boolean.FALSE : bool3, (i14 & 64) != 0 ? Boolean.FALSE : bool4, (i14 & 128) != 0 ? Boolean.FALSE : bool5, (i14 & 256) != 0 ? Boolean.FALSE : bool6, (i14 & 512) != 0 ? null : str4, (i14 & 1024) != 0 ? null : list);
    }
}
