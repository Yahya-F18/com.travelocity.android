package xs2;

import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qc3.EnumC62199a;
import sb3.EnumC68178c;

/* compiled from: TravelContentExperienceCardStyle.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001b\u0010\"R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b#\u0010 R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b$\u0010 ¨\u0006%"}, m122960d2 = {"Lxs2/a;", "", "Landroidx/compose/ui/graphics/f2;", "imageShapeBox", "Lsb3/c;", "cardBorder", "", "startPadding", "Lqc3/a;", "imageAspectRatio", "swapHeaders", "withButtons", "<init>", "(Landroidx/compose/ui/graphics/f2;Lsb3/c;ZLqc3/a;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/graphics/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/ui/graphics/f2;", "b", "Lsb3/c;", "()Lsb3/c;", "Z", "d", "()Z", "Lqc3/a;", "()Lqc3/a;", "e", PhoneLaunchActivity.TAG, "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xs2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CardProperties {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3172f2 imageShapeBox;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC68178c cardBorder;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean startPadding;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC62199a imageAspectRatio;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean swapHeaders;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean withButtons;

    public CardProperties(@NotNull InterfaceC3172f2 imageShapeBox, @NotNull EnumC68178c cardBorder, boolean z14, @NotNull EnumC62199a imageAspectRatio, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(imageShapeBox, "imageShapeBox");
        Intrinsics.checkNotNullParameter(cardBorder, "cardBorder");
        Intrinsics.checkNotNullParameter(imageAspectRatio, "imageAspectRatio");
        this.imageShapeBox = imageShapeBox;
        this.cardBorder = cardBorder;
        this.startPadding = z14;
        this.imageAspectRatio = imageAspectRatio;
        this.swapHeaders = z15;
        this.withButtons = z16;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC68178c getCardBorder() {
        return this.cardBorder;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC62199a getImageAspectRatio() {
        return this.imageAspectRatio;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final InterfaceC3172f2 getImageShapeBox() {
        return this.imageShapeBox;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getStartPadding() {
        return this.startPadding;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getSwapHeaders() {
        return this.swapHeaders;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardProperties)) {
            return false;
        }
        CardProperties cardProperties = (CardProperties) other;
        return Intrinsics.m123810e(this.imageShapeBox, cardProperties.imageShapeBox) && this.cardBorder == cardProperties.cardBorder && this.startPadding == cardProperties.startPadding && this.imageAspectRatio == cardProperties.imageAspectRatio && this.swapHeaders == cardProperties.swapHeaders && this.withButtons == cardProperties.withButtons;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getWithButtons() {
        return this.withButtons;
    }

    public int hashCode() {
        return (((((((((this.imageShapeBox.hashCode() * 31) + this.cardBorder.hashCode()) * 31) + Boolean.hashCode(this.startPadding)) * 31) + this.imageAspectRatio.hashCode()) * 31) + Boolean.hashCode(this.swapHeaders)) * 31) + Boolean.hashCode(this.withButtons);
    }

    @NotNull
    public String toString() {
        return "CardProperties(imageShapeBox=" + this.imageShapeBox + ", cardBorder=" + this.cardBorder + ", startPadding=" + this.startPadding + ", imageAspectRatio=" + this.imageAspectRatio + ", swapHeaders=" + this.swapHeaders + ", withButtons=" + this.withButtons + ")";
    }
}
