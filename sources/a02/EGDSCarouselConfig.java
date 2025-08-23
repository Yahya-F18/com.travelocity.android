package a02;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: DiscoveryCarousel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\u0016\u0010\"R\u0011\u0010%\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010$¨\u0006&"}, m122960d2 = {"La02/g0;", "", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "Lna3/d;", "visibleItemStyle", "Landroidx/compose/ui/c$c;", "contentAlignment", "<init>", "(Landroidx/compose/ui/Modifier;FLna3/d;Landroidx/compose/ui/c$c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/Modifier;", "d", "()Landroidx/compose/ui/Modifier;", "b", "F", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lna3/d;", "e", "()Lna3/d;", "Landroidx/compose/ui/c$c;", "()Landroidx/compose/ui/c$c;", "Lna3/a$a;", "()Lna3/a$a;", "innerPaddingStyle", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a02.g0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class EGDSCarouselConfig {

    /* renamed from: e */
    public static final int f215e = CarouselFreeScrollVisibleItemStyle.f216068d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier modifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float horizontalPadding;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final CarouselFreeScrollVisibleItemStyle visibleItemStyle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3070c.c contentAlignment;

    public /* synthetic */ EGDSCarouselConfig(Modifier modifier, float f14, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, InterfaceC3070c.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(modifier, f14, carouselFreeScrollVisibleItemStyle, cVar);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC3070c.c getContentAlignment() {
        return this.contentAlignment;
    }

    /* renamed from: b, reason: from getter */
    public final float getHorizontalPadding() {
        return this.horizontalPadding;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC53901a.a m148c() {
        return new AbstractC53901a.a(this.horizontalPadding, null);
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final CarouselFreeScrollVisibleItemStyle getVisibleItemStyle() {
        return this.visibleItemStyle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSCarouselConfig)) {
            return false;
        }
        EGDSCarouselConfig eGDSCarouselConfig = (EGDSCarouselConfig) other;
        return Intrinsics.m123810e(this.modifier, eGDSCarouselConfig.modifier) && C42759h.m134764r(this.horizontalPadding, eGDSCarouselConfig.horizontalPadding) && Intrinsics.m123810e(this.visibleItemStyle, eGDSCarouselConfig.visibleItemStyle) && Intrinsics.m123810e(this.contentAlignment, eGDSCarouselConfig.contentAlignment);
    }

    public int hashCode() {
        return (((((this.modifier.hashCode() * 31) + C42759h.m134765t(this.horizontalPadding)) * 31) + this.visibleItemStyle.hashCode()) * 31) + this.contentAlignment.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSCarouselConfig(modifier=" + this.modifier + ", horizontalPadding=" + C42759h.m134766u(this.horizontalPadding) + ", visibleItemStyle=" + this.visibleItemStyle + ", contentAlignment=" + this.contentAlignment + ")";
    }

    public EGDSCarouselConfig(Modifier modifier, float f14, CarouselFreeScrollVisibleItemStyle visibleItemStyle, InterfaceC3070c.c contentAlignment) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(visibleItemStyle, "visibleItemStyle");
        Intrinsics.checkNotNullParameter(contentAlignment, "contentAlignment");
        this.modifier = modifier;
        this.horizontalPadding = f14;
        this.visibleItemStyle = visibleItemStyle;
        this.contentAlignment = contentAlignment;
    }
}
