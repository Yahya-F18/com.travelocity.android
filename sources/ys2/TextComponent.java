package ys2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelContentExperienceCardText.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011¨\u0006 "}, m122960d2 = {"Lys2/a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd3/a;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "testTag", "", "hasTopPadding", "<init>", "(Ljava/lang/String;Lmd3/a;Ljava/lang/String;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "b", "()Lmd3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "()Z", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Lmd3/a;", "getTextStyle", "getTestTag", "Z", "getHasTopPadding", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ys2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TextComponent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a textStyle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String testTag;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean hasTopPadding;

    public TextComponent(@NotNull String text, @NotNull AbstractC52073a textStyle, @NotNull String testTag, boolean z14) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        this.text = text;
        this.textStyle = textStyle;
        this.testTag = testTag;
        this.hasTopPadding = z14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC52073a getTextStyle() {
        return this.textStyle;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTestTag() {
        return this.testTag;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getHasTopPadding() {
        return this.hasTopPadding;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextComponent)) {
            return false;
        }
        TextComponent textComponent = (TextComponent) other;
        return Intrinsics.m123810e(this.text, textComponent.text) && Intrinsics.m123810e(this.textStyle, textComponent.textStyle) && Intrinsics.m123810e(this.testTag, textComponent.testTag) && this.hasTopPadding == textComponent.hasTopPadding;
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + this.textStyle.hashCode()) * 31) + this.testTag.hashCode()) * 31) + Boolean.hashCode(this.hasTopPadding);
    }

    @NotNull
    public String toString() {
        return "TextComponent(text=" + this.text + ", textStyle=" + this.textStyle + ", testTag=" + this.testTag + ", hasTopPadding=" + this.hasTopPadding + ")";
    }
}
