package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lp32/l;", "", "", "spotlightIcon", "", "title", "paragraph", "Lp32/i;", "button", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lp32/i;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/String;", "d", "Lp32/i;", "()Lp32/i;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.l, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ErrorData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int spotlightIcon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String paragraph;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CTAButtonData button;

    public ErrorData(int i14, @NotNull String title, String str, @NotNull CTAButtonData button) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(button, "button");
        this.spotlightIcon = i14;
        this.title = title;
        this.paragraph = str;
        this.button = button;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CTAButtonData getButton() {
        return this.button;
    }

    /* renamed from: b, reason: from getter */
    public final String getParagraph() {
        return this.paragraph;
    }

    /* renamed from: c, reason: from getter */
    public final int getSpotlightIcon() {
        return this.spotlightIcon;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorData)) {
            return false;
        }
        ErrorData errorData = (ErrorData) other;
        return this.spotlightIcon == errorData.spotlightIcon && Intrinsics.m123810e(this.title, errorData.title) && Intrinsics.m123810e(this.paragraph, errorData.paragraph) && Intrinsics.m123810e(this.button, errorData.button);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.spotlightIcon) * 31) + this.title.hashCode()) * 31;
        String str = this.paragraph;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.button.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorData(spotlightIcon=" + this.spotlightIcon + ", title=" + this.title + ", paragraph=" + this.paragraph + ", button=" + this.button + ")";
    }

    public /* synthetic */ ErrorData(int i14, String str, String str2, CTAButtonData cTAButtonData, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? C18515R.drawable.icon__info_outline : i14, str, (i15 & 4) != 0 ? null : str2, cTAButtonData);
    }
}
