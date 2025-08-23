package b02;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: CatRecsUIConfiguration.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0019\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001f"}, m122960d2 = {"Lb02/a;", "", "Landroidx/compose/ui/Modifier;", "tabModifier", "Ll2/h;", "tabEdgePadding", "listHorizontalPadding", "innerVerticalPadding", "headerModifier", "<init>", "(Landroidx/compose/ui/Modifier;FFFLandroidx/compose/ui/Modifier;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/Modifier;", "e", "()Landroidx/compose/ui/Modifier;", "b", "F", "d", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b02.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CatRecsUIConfiguration {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier tabModifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float tabEdgePadding;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float listHorizontalPadding;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float innerVerticalPadding;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier headerModifier;

    /* compiled from: CatRecsUIConfiguration.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lb02/a$a;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "tabModifier", "Ll2/h;", "tabEdgePadding", "listHorizontalPadding", "innerVerticalPadding", "headerModifier", "Lb02/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;FFFLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)Lb02/a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b02.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final CatRecsUIConfiguration m26303a(Modifier modifier, float f14, float f15, float f16, Modifier modifier2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
            interfaceC3048a.mo12271u(440597603);
            if ((i15 & 1) != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if ((i15 & 2) != 0) {
                f14 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            }
            float f17 = f14;
            if ((i15 & 4) != 0) {
                f15 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            }
            float f18 = f15;
            if ((i15 & 8) != 0) {
                f16 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            }
            float f19 = f16;
            if ((i15 & 16) != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            Modifier modifier4 = modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(440597603, i14, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.CatRecsUIConfiguration.Companion.getConfiguration (CatRecsUIConfiguration.kt:22)");
            }
            CatRecsUIConfiguration catRecsUIConfiguration = new CatRecsUIConfiguration(modifier3, f17, f18, f19, modifier4, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return catRecsUIConfiguration;
        }

        public Companion() {
        }
    }

    public /* synthetic */ CatRecsUIConfiguration(Modifier modifier, float f14, float f15, float f16, Modifier modifier2, DefaultConstructorMarker defaultConstructorMarker) {
        this(modifier, f14, f15, f16, modifier2);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Modifier getHeaderModifier() {
        return this.headerModifier;
    }

    /* renamed from: b, reason: from getter */
    public final float getInnerVerticalPadding() {
        return this.innerVerticalPadding;
    }

    /* renamed from: c, reason: from getter */
    public final float getListHorizontalPadding() {
        return this.listHorizontalPadding;
    }

    /* renamed from: d, reason: from getter */
    public final float getTabEdgePadding() {
        return this.tabEdgePadding;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Modifier getTabModifier() {
        return this.tabModifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatRecsUIConfiguration)) {
            return false;
        }
        CatRecsUIConfiguration catRecsUIConfiguration = (CatRecsUIConfiguration) other;
        return Intrinsics.m123810e(this.tabModifier, catRecsUIConfiguration.tabModifier) && C42759h.m134764r(this.tabEdgePadding, catRecsUIConfiguration.tabEdgePadding) && C42759h.m134764r(this.listHorizontalPadding, catRecsUIConfiguration.listHorizontalPadding) && C42759h.m134764r(this.innerVerticalPadding, catRecsUIConfiguration.innerVerticalPadding) && Intrinsics.m123810e(this.headerModifier, catRecsUIConfiguration.headerModifier);
    }

    public int hashCode() {
        return (((((((this.tabModifier.hashCode() * 31) + C42759h.m134765t(this.tabEdgePadding)) * 31) + C42759h.m134765t(this.listHorizontalPadding)) * 31) + C42759h.m134765t(this.innerVerticalPadding)) * 31) + this.headerModifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "CatRecsUIConfiguration(tabModifier=" + this.tabModifier + ", tabEdgePadding=" + C42759h.m134766u(this.tabEdgePadding) + ", listHorizontalPadding=" + C42759h.m134766u(this.listHorizontalPadding) + ", innerVerticalPadding=" + C42759h.m134766u(this.innerVerticalPadding) + ", headerModifier=" + this.headerModifier + ")";
    }

    public CatRecsUIConfiguration(Modifier tabModifier, float f14, float f15, float f16, Modifier headerModifier) {
        Intrinsics.checkNotNullParameter(tabModifier, "tabModifier");
        Intrinsics.checkNotNullParameter(headerModifier, "headerModifier");
        this.tabModifier = tabModifier;
        this.tabEdgePadding = f14;
        this.listHorizontalPadding = f15;
        this.innerVerticalPadding = f16;
        this.headerModifier = headerModifier;
    }
}
