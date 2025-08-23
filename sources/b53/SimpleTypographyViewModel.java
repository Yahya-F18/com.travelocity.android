package b53;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleTypographyViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010$\u001a\u0004\u0018\u00010\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010)\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lb53/o;", "Lb53/n;", "Lb53/a;", "baseStyle", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "contentDescription", "<init>", "(Lb53/a;Ljava/lang/CharSequence;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lb53/a;", "getBaseStyle", "()Lb53/a;", "e", "Ljava/lang/CharSequence;", "getText", "()Ljava/lang/CharSequence;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "getContentDescription", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "g", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "h", "Ljava/lang/Integer;", "getListPosition", "()Ljava/lang/Integer;", "listPosition", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b53.o, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class SimpleTypographyViewModel implements InterfaceC6057n {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC6044a baseStyle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CharSequence text;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: g, reason: from kotlin metadata */
    public final DrawableResource.ResIdHolder icon;

    /* renamed from: h, reason: from kotlin metadata */
    public final Integer listPosition;

    public SimpleTypographyViewModel(@NotNull EnumC6044a baseStyle, @NotNull CharSequence text, String str) {
        Intrinsics.checkNotNullParameter(baseStyle, "baseStyle");
        Intrinsics.checkNotNullParameter(text, "text");
        this.baseStyle = baseStyle;
        this.text = text;
        this.contentDescription = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleTypographyViewModel)) {
            return false;
        }
        SimpleTypographyViewModel simpleTypographyViewModel = (SimpleTypographyViewModel) other;
        return this.baseStyle == simpleTypographyViewModel.baseStyle && Intrinsics.m123810e(this.text, simpleTypographyViewModel.text) && Intrinsics.m123810e(this.contentDescription, simpleTypographyViewModel.contentDescription);
    }

    @Override // b53.InterfaceC6057n
    @NotNull
    public EnumC6044a getBaseStyle() {
        return this.baseStyle;
    }

    @Override // b53.InterfaceC6057n
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // b53.InterfaceC6057n
    public DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @Override // b53.InterfaceC6057n
    public Integer getListPosition() {
        return this.listPosition;
    }

    @Override // b53.InterfaceC6057n
    @NotNull
    public CharSequence getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((this.baseStyle.hashCode() * 31) + this.text.hashCode()) * 31;
        String str = this.contentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        EnumC6044a enumC6044a = this.baseStyle;
        CharSequence charSequence = this.text;
        return "SimpleTypographyViewModel(baseStyle=" + enumC6044a + ", text=" + ((Object) charSequence) + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ SimpleTypographyViewModel(EnumC6044a enumC6044a, CharSequence charSequence, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC6044a, charSequence, (i14 & 4) != 0 ? null : str);
    }
}
