package y12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.lv0;
import md0.um0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfoSectionConfig.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b\u0018\u0010&R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001b\u0010)¨\u0006*"}, m122960d2 = {"Ly12/v0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "linesToDisplay", "Lmd0/um0;", "style", "Lmd0/lv0;", HeadingElement.JSON_PROPERTY_OVERFLOW, "Ly12/a0;", IconElement.JSON_PROPERTY_ICON, "Ly12/b0;", "illustration", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lmd0/um0;Lmd0/lv0;Ly12/a0;Ly12/b0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Integer;", "Lmd0/um0;", "d", "()Lmd0/um0;", "Lmd0/lv0;", "getOverflow", "()Lmd0/lv0;", "Ly12/a0;", "()Ly12/a0;", PhoneLaunchActivity.TAG, "Ly12/b0;", "()Ly12/b0;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.v0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Title {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer linesToDisplay;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final um0 style;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final lv0 overflow;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Illustration illustration;

    public Title(@NotNull String text, Integer num, @NotNull um0 style, lv0 lv0Var, Icon icon, Illustration illustration) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        this.text = text;
        this.linesToDisplay = num;
        this.style = style;
        this.overflow = lv0Var;
        this.icon = icon;
        this.illustration = illustration;
    }

    /* renamed from: a, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: b, reason: from getter */
    public final Illustration getIllustration() {
        return this.illustration;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getLinesToDisplay() {
        return this.linesToDisplay;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final um0 getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Title)) {
            return false;
        }
        Title title = (Title) other;
        return Intrinsics.m123810e(this.text, title.text) && Intrinsics.m123810e(this.linesToDisplay, title.linesToDisplay) && this.style == title.style && this.overflow == title.overflow && Intrinsics.m123810e(this.icon, title.icon) && Intrinsics.m123810e(this.illustration, title.illustration);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        Integer num = this.linesToDisplay;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.style.hashCode()) * 31;
        lv0 lv0Var = this.overflow;
        int iHashCode3 = (iHashCode2 + (lv0Var == null ? 0 : lv0Var.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode4 = (iHashCode3 + (icon == null ? 0 : icon.hashCode())) * 31;
        Illustration illustration = this.illustration;
        return iHashCode4 + (illustration != null ? illustration.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Title(text=" + this.text + ", linesToDisplay=" + this.linesToDisplay + ", style=" + this.style + ", overflow=" + this.overflow + ", icon=" + this.icon + ", illustration=" + this.illustration + ")";
    }
}
