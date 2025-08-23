package b02;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import na3.AbstractC53901a;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: CollectionTabCarouselUIConfiguration.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lb02/g;", "", "Ll2/h;", "nonCarouselHorizontalPadding", "Lna3/a;", "carouselInnerPaddingStyle", "tabsPadding", "", "useLazyCarousel", "<init>", "(FLna3/a;FZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", "Lna3/a;", "()Lna3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "()Z", "e", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b02.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CollectionTabCarouselUIConfiguration {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f30796f = AbstractC53901a.f216053a;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float nonCarouselHorizontalPadding;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC53901a carouselInnerPaddingStyle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float tabsPadding;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean useLazyCarousel;

    /* compiled from: CollectionTabCarouselUIConfiguration.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lb02/g$a;", "", "<init>", "()V", "Ll2/h;", "nonCarouselHorizontalPadding", "Lna3/a;", "carouselInnerPaddingStyle", "tabsPadding", "", "useLazyCarousel", "Lb02/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLna3/a;FZLandroidx/compose/runtime/a;II)Lb02/g;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b02.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final CollectionTabCarouselUIConfiguration m26337a(float f14, AbstractC53901a abstractC53901a, float f15, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
            interfaceC3048a.mo12271u(1634539490);
            if ((i15 & 1) != 0) {
                f14 = C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b);
            }
            float f16 = f14;
            if ((i15 & 2) != 0) {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                abstractC53901a = new AbstractC53901a.a(c18518c.m48144E5(interfaceC3048a, i16), c18518c.m48152F5(interfaceC3048a, i16), c18518c.m48444q4(interfaceC3048a, i16), null);
            }
            AbstractC53901a abstractC53901a2 = abstractC53901a;
            if ((i15 & 4) != 0) {
                f15 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            }
            float f17 = f15;
            if ((i15 & 8) != 0) {
                z14 = true;
            }
            boolean z15 = z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1634539490, i14, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.CollectionTabCarouselUIConfiguration.Companion.getConfiguration (CollectionTabCarouselUIConfiguration.kt:25)");
            }
            CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration = new CollectionTabCarouselUIConfiguration(f16, abstractC53901a2, f17, z15, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return collectionTabCarouselUIConfiguration;
        }

        public Companion() {
        }
    }

    public /* synthetic */ CollectionTabCarouselUIConfiguration(float f14, AbstractC53901a abstractC53901a, float f15, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, abstractC53901a, f15, z14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC53901a getCarouselInnerPaddingStyle() {
        return this.carouselInnerPaddingStyle;
    }

    /* renamed from: b, reason: from getter */
    public final float getNonCarouselHorizontalPadding() {
        return this.nonCarouselHorizontalPadding;
    }

    /* renamed from: c, reason: from getter */
    public final float getTabsPadding() {
        return this.tabsPadding;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getUseLazyCarousel() {
        return this.useLazyCarousel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionTabCarouselUIConfiguration)) {
            return false;
        }
        CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration = (CollectionTabCarouselUIConfiguration) other;
        return C42759h.m134764r(this.nonCarouselHorizontalPadding, collectionTabCarouselUIConfiguration.nonCarouselHorizontalPadding) && Intrinsics.m123810e(this.carouselInnerPaddingStyle, collectionTabCarouselUIConfiguration.carouselInnerPaddingStyle) && C42759h.m134764r(this.tabsPadding, collectionTabCarouselUIConfiguration.tabsPadding) && this.useLazyCarousel == collectionTabCarouselUIConfiguration.useLazyCarousel;
    }

    public int hashCode() {
        return (((((C42759h.m134765t(this.nonCarouselHorizontalPadding) * 31) + this.carouselInnerPaddingStyle.hashCode()) * 31) + C42759h.m134765t(this.tabsPadding)) * 31) + Boolean.hashCode(this.useLazyCarousel);
    }

    @NotNull
    public String toString() {
        return "CollectionTabCarouselUIConfiguration(nonCarouselHorizontalPadding=" + C42759h.m134766u(this.nonCarouselHorizontalPadding) + ", carouselInnerPaddingStyle=" + this.carouselInnerPaddingStyle + ", tabsPadding=" + C42759h.m134766u(this.tabsPadding) + ", useLazyCarousel=" + this.useLazyCarousel + ")";
    }

    public CollectionTabCarouselUIConfiguration(float f14, AbstractC53901a carouselInnerPaddingStyle, float f15, boolean z14) {
        Intrinsics.checkNotNullParameter(carouselInnerPaddingStyle, "carouselInnerPaddingStyle");
        this.nonCarouselHorizontalPadding = f14;
        this.carouselInnerPaddingStyle = carouselInnerPaddingStyle;
        this.tabsPadding = f15;
        this.useLazyCarousel = z14;
    }
}
