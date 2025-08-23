package com.expediagroup.egds.components.core.composables;

import android.content.res.Configuration;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSCarouselItemStyle.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\f\u0011\nB!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u0005H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\n\u0010\u0012\u0082\u0001\u0002\u0013\u0014\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/m;", "", "", "withPeek", "loopEnabled", "Ll2/h;", CarouselElement.JSON_PROPERTY_ITEM_SPACING, "<init>", "(ZZF)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)F", "Z", "d", "()Z", "b", "F", "Lcom/expediagroup/egds/components/core/composables/m$a;", "Lcom/expediagroup/egds/components/core/composables/m$b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.expediagroup.egds.components.core.composables.m */
/* loaded from: classes7.dex */
public abstract class AbstractC18442m {

    /* renamed from: d */
    public static final int f57326d = 0;

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean withPeek;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean loopEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    public final float itemSpacing;

    /* compiled from: EGDSCarouselItemStyle.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/m$a;", "Lcom/expediagroup/egds/components/core/composables/m;", "", "itemCount", "", "withPeek", "loopEnabled", "Ll2/h;", CarouselElement.JSON_PROPERTY_ITEM_SPACING, "<init>", "(IZZFLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)I", "e", "I", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m$a */
    public static final class a extends AbstractC18442m {

        /* renamed from: f */
        public static final int f57330f = 0;

        /* renamed from: e, reason: from kotlin metadata */
        public final int itemCount;

        public /* synthetic */ a(int i14, boolean z14, boolean z15, float f14, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, z14, z15, f14);
        }

        @Override // com.expediagroup.egds.components.core.composables.AbstractC18442m
        /* renamed from: c */
        public int mo46078c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1865555551);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1865555551, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSCarouselItemStyle.FixedVisibleItems.getNumberOfVisiblePages (EGDSCarouselItemStyle.kt:113)");
            }
            int i15 = this.itemCount;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return i15;
        }

        public /* synthetic */ a(int i14, boolean z14, boolean z15, float f14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? false : z14, (i15 & 4) != 0 ? false : z15, (i15 & 8) != 0 ? C42759h.INSTANCE.m134772c() : f14, null);
        }

        public a(int i14, boolean z14, boolean z15, float f14) {
            super(z14, z15, f14, null);
            this.itemCount = i14;
        }
    }

    /* compiled from: EGDSCarouselItemStyle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/m$b;", "Lcom/expediagroup/egds/components/core/composables/m;", "", "withPeek", "loopEnabled", "Ll2/h;", CarouselElement.JSON_PROPERTY_ITEM_SPACING, "Lcom/expediagroup/egds/components/core/composables/m$c;", "visibleItemsConfig", "<init>", "(ZZFLcom/expediagroup/egds/components/core/composables/m$c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)I", "e", "Lcom/expediagroup/egds/components/core/composables/m$c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.m$b */
    public static final class b extends AbstractC18442m {

        /* renamed from: f */
        public static final int f57332f = 0;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final VisibleItemsConfig visibleItemsConfig;

        public /* synthetic */ b(boolean z14, boolean z15, float f14, VisibleItemsConfig visibleItemsConfig, DefaultConstructorMarker defaultConstructorMarker) {
            this(z14, z15, f14, visibleItemsConfig);
        }

        @Override // com.expediagroup.egds.components.core.composables.AbstractC18442m
        /* renamed from: c */
        public int mo46078c(InterfaceC3048a interfaceC3048a, int i14) {
            int extraLargeBreakpoint;
            interfaceC3048a.mo12271u(-638918721);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-638918721, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSCarouselItemStyle.ResponsiveVisibleItems.getNumberOfVisiblePages (EGDSCarouselItemStyle.kt:127)");
            }
            float fM134762p = C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp);
            interfaceC3048a.mo12271u(-1880604675);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            boolean z14 = C42759h.m134760k(fM134762p).compareTo(C42759h.m134760k(c18518c.m48234Q(interfaceC3048a, i15))) <= 0 && C42759h.m134760k(fM134762p).compareTo(C42759h.m134760k(c18518c.m48469t5(interfaceC3048a, i15))) >= 0;
            interfaceC3048a.mo12262r();
            if (z14) {
                extraLargeBreakpoint = this.visibleItemsConfig.getSmallBreakpoint();
            } else {
                interfaceC3048a.mo12271u(-1880600412);
                boolean z15 = C42759h.m134760k(fM134762p).compareTo(C42759h.m134760k(c18518c.m48218O(interfaceC3048a, i15))) <= 0 && C42759h.m134760k(fM134762p).compareTo(C42759h.m134760k(c18518c.m48226P(interfaceC3048a, i15))) >= 0;
                interfaceC3048a.mo12262r();
                if (z15) {
                    extraLargeBreakpoint = this.visibleItemsConfig.getMediumBreakpoint();
                } else {
                    interfaceC3048a.mo12271u(-1880595902);
                    boolean z16 = C42759h.m134760k(fM134762p).compareTo(C42759h.m134760k(c18518c.m48202M(interfaceC3048a, i15))) <= 0 && C42759h.m134760k(fM134762p).compareTo(C42759h.m134760k(c18518c.m48210N(interfaceC3048a, i15))) >= 0;
                    interfaceC3048a.mo12262r();
                    if (z16) {
                        extraLargeBreakpoint = this.visibleItemsConfig.getLargeBreakpoint();
                    } else {
                        interfaceC3048a.mo12271u(-1880591476);
                        boolean z17 = C42759h.m134760k(fM134762p).compareTo(C42759h.m134760k(c18518c.m48186K(interfaceC3048a, i15))) <= 0 && C42759h.m134760k(fM134762p).compareTo(C42759h.m134760k(c18518c.m48194L(interfaceC3048a, i15))) >= 0;
                        interfaceC3048a.mo12262r();
                        extraLargeBreakpoint = z17 ? this.visibleItemsConfig.getExtraLargeBreakpoint() : this.visibleItemsConfig.getExtraExtraLargeBreakpoint();
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return extraLargeBreakpoint;
        }

        public /* synthetic */ b(boolean z14, boolean z15, float f14, VisibleItemsConfig visibleItemsConfig, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? C42759h.INSTANCE.m134772c() : f14, (i14 & 8) != 0 ? new VisibleItemsConfig(0, 0, 0, 0, 0, 31, null) : visibleItemsConfig, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, boolean z15, float f14, VisibleItemsConfig visibleItemsConfig) {
            super(z14, z15, f14, null);
            Intrinsics.checkNotNullParameter(visibleItemsConfig, "visibleItemsConfig");
            this.visibleItemsConfig = visibleItemsConfig;
        }
    }

    /* compiled from: EGDSCarouselItemStyle.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJB\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/m$c;", "", "", "smallBreakpoint", "mediumBreakpoint", "largeBreakpoint", "extraLargeBreakpoint", "extraExtraLargeBreakpoint", "<init>", "(IIIII)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIIII)Lcom/expediagroup/egds/components/core/composables/m$c;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "g", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.m$c, reason: from toString */
    public static final /* data */ class VisibleItemsConfig {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int smallBreakpoint;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int mediumBreakpoint;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int largeBreakpoint;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int extraLargeBreakpoint;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int extraExtraLargeBreakpoint;

        public VisibleItemsConfig() {
            this(0, 0, 0, 0, 0, 31, null);
        }

        /* renamed from: b */
        public static /* synthetic */ VisibleItemsConfig m46080b(VisibleItemsConfig visibleItemsConfig, int i14, int i15, int i16, int i17, int i18, int i19, Object obj) {
            if ((i19 & 1) != 0) {
                i14 = visibleItemsConfig.smallBreakpoint;
            }
            if ((i19 & 2) != 0) {
                i15 = visibleItemsConfig.mediumBreakpoint;
            }
            if ((i19 & 4) != 0) {
                i16 = visibleItemsConfig.largeBreakpoint;
            }
            if ((i19 & 8) != 0) {
                i17 = visibleItemsConfig.extraLargeBreakpoint;
            }
            if ((i19 & 16) != 0) {
                i18 = visibleItemsConfig.extraExtraLargeBreakpoint;
            }
            int i24 = i18;
            int i25 = i16;
            return visibleItemsConfig.m46081a(i14, i15, i25, i17, i24);
        }

        @NotNull
        /* renamed from: a */
        public final VisibleItemsConfig m46081a(int smallBreakpoint, int mediumBreakpoint, int largeBreakpoint, int extraLargeBreakpoint, int extraExtraLargeBreakpoint) {
            return new VisibleItemsConfig(smallBreakpoint, mediumBreakpoint, largeBreakpoint, extraLargeBreakpoint, extraExtraLargeBreakpoint);
        }

        /* renamed from: c, reason: from getter */
        public final int getExtraExtraLargeBreakpoint() {
            return this.extraExtraLargeBreakpoint;
        }

        /* renamed from: d, reason: from getter */
        public final int getExtraLargeBreakpoint() {
            return this.extraLargeBreakpoint;
        }

        /* renamed from: e, reason: from getter */
        public final int getLargeBreakpoint() {
            return this.largeBreakpoint;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VisibleItemsConfig)) {
                return false;
            }
            VisibleItemsConfig visibleItemsConfig = (VisibleItemsConfig) other;
            return this.smallBreakpoint == visibleItemsConfig.smallBreakpoint && this.mediumBreakpoint == visibleItemsConfig.mediumBreakpoint && this.largeBreakpoint == visibleItemsConfig.largeBreakpoint && this.extraLargeBreakpoint == visibleItemsConfig.extraLargeBreakpoint && this.extraExtraLargeBreakpoint == visibleItemsConfig.extraExtraLargeBreakpoint;
        }

        /* renamed from: f, reason: from getter */
        public final int getMediumBreakpoint() {
            return this.mediumBreakpoint;
        }

        /* renamed from: g, reason: from getter */
        public final int getSmallBreakpoint() {
            return this.smallBreakpoint;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.smallBreakpoint) * 31) + Integer.hashCode(this.mediumBreakpoint)) * 31) + Integer.hashCode(this.largeBreakpoint)) * 31) + Integer.hashCode(this.extraLargeBreakpoint)) * 31) + Integer.hashCode(this.extraExtraLargeBreakpoint);
        }

        @NotNull
        public String toString() {
            return "VisibleItemsConfig(smallBreakpoint=" + this.smallBreakpoint + ", mediumBreakpoint=" + this.mediumBreakpoint + ", largeBreakpoint=" + this.largeBreakpoint + ", extraLargeBreakpoint=" + this.extraLargeBreakpoint + ", extraExtraLargeBreakpoint=" + this.extraExtraLargeBreakpoint + ")";
        }

        public VisibleItemsConfig(int i14, int i15, int i16, int i17, int i18) {
            this.smallBreakpoint = i14;
            this.mediumBreakpoint = i15;
            this.largeBreakpoint = i16;
            this.extraLargeBreakpoint = i17;
            this.extraExtraLargeBreakpoint = i18;
        }

        public /* synthetic */ VisibleItemsConfig(int i14, int i15, int i16, int i17, int i18, int i19, DefaultConstructorMarker defaultConstructorMarker) {
            this((i19 & 1) != 0 ? 2 : i14, (i19 & 2) != 0 ? 3 : i15, (i19 & 4) != 0 ? 4 : i16, (i19 & 8) != 0 ? 5 : i17, (i19 & 16) != 0 ? 6 : i18);
        }
    }

    public /* synthetic */ AbstractC18442m(boolean z14, boolean z15, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, z15, f14);
    }

    /* renamed from: a */
    public final float m46076a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(21504738);
        if (C3049b.m12463J()) {
            C3049b.m12472S(21504738, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSCarouselItemStyle.getItemSpacing (EGDSCarouselItemStyle.kt:17)");
        }
        float fM48120B5 = C42759h.m134764r(this.itemSpacing, C42759h.INSTANCE.m134772c()) ? C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b) : this.itemSpacing;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48120B5;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getLoopEnabled() {
        return this.loopEnabled;
    }

    /* renamed from: c */
    public abstract int mo46078c(InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: d, reason: from getter */
    public final boolean getWithPeek() {
        return this.withPeek;
    }

    public AbstractC18442m(boolean z14, boolean z15, float f14) {
        this.withPeek = z14;
        this.loopEnabled = z15;
        this.itemSpacing = f14;
    }
}
