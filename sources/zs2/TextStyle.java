package zs2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelContentHeroBannerStyle.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lzs2/c;", "", "Lmd3/a;", "headerStyle", "descriptionStyle", "<init>", "(Lmd3/a;Lmd3/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd3/a;", "b", "()Lmd3/a;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zs2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TextStyle {

    /* renamed from: c */
    public static final int f366376c = AbstractC52073a.f208120e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a headerStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a descriptionStyle;

    public TextStyle(@NotNull AbstractC52073a headerStyle, @NotNull AbstractC52073a descriptionStyle) {
        Intrinsics.checkNotNullParameter(headerStyle, "headerStyle");
        Intrinsics.checkNotNullParameter(descriptionStyle, "descriptionStyle");
        this.headerStyle = headerStyle;
        this.descriptionStyle = descriptionStyle;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC52073a getDescriptionStyle() {
        return this.descriptionStyle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC52073a getHeaderStyle() {
        return this.headerStyle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextStyle)) {
            return false;
        }
        TextStyle textStyle = (TextStyle) other;
        return Intrinsics.m123810e(this.headerStyle, textStyle.headerStyle) && Intrinsics.m123810e(this.descriptionStyle, textStyle.descriptionStyle);
    }

    public int hashCode() {
        return (this.headerStyle.hashCode() * 31) + this.descriptionStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "TextStyle(headerStyle=" + this.headerStyle + ", descriptionStyle=" + this.descriptionStyle + ")";
    }
}
