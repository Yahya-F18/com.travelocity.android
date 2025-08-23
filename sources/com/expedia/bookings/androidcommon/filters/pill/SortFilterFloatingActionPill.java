package com.expedia.bookings.androidcommon.filters.pill;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import ar1.C5117c;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import db3.C21575f;
import hz2.C33416e;
import jr3.C37921a;
import kotlin.C53481p2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53439g1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77022g;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EnumC68193r;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import zq1.C88283u;

/* compiled from: SortFilterFloatingActionPill.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u0000 \u0083\u00012\u00020\u0001:\u0002\u0083\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b#\u0010\u001dJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\bH\u0007¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0007¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\bH\u0007¢\u0006\u0004\b(\u0010&R\u001b\u0010.\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00102\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010+\u001a\u0004\b:\u0010;R\u001b\u0010?\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010+\u001a\u0004\b>\u0010-R\u001b\u0010B\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010+\u001a\u0004\bA\u0010-R\u001b\u0010E\u001a\u0002038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010+\u001a\u0004\bD\u00106R\u001b\u0010H\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010+\u001a\u0004\bG\u00101R!\u0010N\u001a\u00020I8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bJ\u0010+\u0012\u0004\bM\u0010\n\u001a\u0004\bK\u0010LR!\u0010R\u001a\u00020\u00018FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bO\u0010+\u0012\u0004\bQ\u0010\n\u001a\u0004\bP\u00101R\u001b\u0010W\u001a\u00020S8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010+\u001a\u0004\bU\u0010VR\u001b\u0010Z\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010+\u001a\u0004\bY\u0010VR\u001b\u0010]\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010+\u001a\u0004\b\\\u0010VR\u0017\u0010_\u001a\u00020^8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\"\u0010c\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010\u001dR\"\u0010h\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010d\u001a\u0004\bi\u0010f\"\u0004\bj\u0010\u001dR+\u0010\u0017\u001a\u00020\u00162\u0006\u0010k\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010f\"\u0004\bo\u0010\u001dR(\u0010p\u001a\b\u0012\u0004\u0012\u00020\b0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010w\u001a\u00020\u00162\u0006\u0010v\u001a\u00020\u00168\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bw\u0010d\u001a\u0004\bx\u0010fR\u001a\u0010|\u001a\u00020\u00128FX\u0087\u0004¢\u0006\f\u0012\u0004\b{\u0010\n\u001a\u0004\by\u0010zR\u001a\u0010\u007f\u001a\u00020\u00128FX\u0087\u0004¢\u0006\f\u0012\u0004\b~\u0010\n\u001a\u0004\b}\u0010zR\u001d\u0010\u0082\u0001\u001a\u00020\u00128FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u0081\u0001\u0010\n\u001a\u0005\b\u0080\u0001\u0010z¨\u0006\u0085\u0001²\u0006\u000f\u0010\u0084\u0001\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/pill/SortFilterFloatingActionPill;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setFloatingActionsContent", "()V", "", "debounceTimeMillis", "Lkotlin/Function0;", "onClick", "onDebouncedClick", "(JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function0;", "setToggleAccessibility", "", "count", "setFilterAccessibility", "(I)V", "", "showMap", "isFilterOnly", "setToggleState", "(ZZ)V", "hasValidData", "setFiltersSectionVisibility", "(Z)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "setFilterContent", "(Ljava/lang/Integer;Ljava/lang/String;)V", "compose", "updateFloatingActionsLayout", "disposeComposeViews", "MapToggleContent", "(Landroidx/compose/runtime/a;I)V", ProductSearchResultsIdentifiers.TEST_TAG_ADD_A_PLACE, "SnackBarHostContainerContent", "Lcom/eg/android/ui/components/TextView;", "toggleViewButton$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToggleViewButton", "()Lcom/eg/android/ui/components/TextView;", "toggleViewButton", "toggleContainer$delegate", "getToggleContainer", "()Landroid/widget/LinearLayout;", "toggleContainer", "Landroid/widget/ImageView;", "toggleIcon$delegate", "getToggleIcon", "()Landroid/widget/ImageView;", "toggleIcon", "Landroid/view/View;", "verticalDivider$delegate", "getVerticalDivider", "()Landroid/view/View;", "verticalDivider", "filterButton$delegate", "getFilterButton", "filterButton", "filterCountText$delegate", "getFilterCountText", "filterCountText", "filterIcon$delegate", "getFilterIcon", "filterIcon", "filterContainer$delegate", "getFilterContainer", "filterContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "legacyPill$delegate", "getLegacyPill", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "getLegacyPill$annotations", "legacyPill", "floatingActions$delegate", "getFloatingActions", "getFloatingActions$annotations", "floatingActions", "Landroidx/compose/ui/platform/ComposeView;", "mapToggle$delegate", "getMapToggle", "()Landroidx/compose/ui/platform/ComposeView;", "mapToggle", "addAPlaceButton$delegate", "getAddAPlaceButton", "addAPlaceButton", "snackBarHostContainer$delegate", "getSnackBarHostContainer", "snackBarHostContainer", "Landroidx/compose/material/h3;", "snackBarHostState", "Landroidx/compose/material/h3;", "getSnackBarHostState", "()Landroidx/compose/material/h3;", "showFiltersOnListMode", "Z", "getShowFiltersOnListMode", "()Z", "setShowFiltersOnListMode", "showFiltersOnMapMode", "getShowFiltersOnMapMode", "setShowFiltersOnMapMode", "<set-?>", "showMap$delegate", "Ln0/i1;", "getShowMap", "setShowMap", "onToggle", "Lkotlin/jvm/functions/Function0;", "getOnToggle", "()Lkotlin/jvm/functions/Function0;", "setOnToggle", "(Lkotlin/jvm/functions/Function0;)V", "value", "showLegacyPill", "getShowLegacyPill", "getToggleContentDescriptionRes", "()I", "getToggleContentDescriptionRes$annotations", "toggleContentDescriptionRes", "getToggleIconRes", "getToggleIconRes$annotations", "toggleIconRes", "getToggleLabelRes", "getToggleLabelRes$annotations", "toggleLabelRes", "Companion", "lastClickTimeMillis", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SortFilterFloatingActionPill extends LinearLayout {
    public static final long DEBOUNCE_TIME_MILLIS = 500;

    /* renamed from: addAPlaceButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty addAPlaceButton;

    /* renamed from: filterButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty filterButton;

    /* renamed from: filterContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty filterContainer;

    /* renamed from: filterCountText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty filterCountText;

    /* renamed from: filterIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty filterIcon;

    /* renamed from: floatingActions$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty floatingActions;

    /* renamed from: legacyPill$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty legacyPill;

    /* renamed from: mapToggle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty mapToggle;

    @NotNull
    private Function0<Unit> onToggle;
    private boolean showFiltersOnListMode;
    private boolean showFiltersOnMapMode;
    private boolean showLegacyPill;

    /* renamed from: showMap$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 showMap;

    /* renamed from: snackBarHostContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty snackBarHostContainer;

    @NotNull
    private final C2749h3 snackBarHostState;

    /* renamed from: toggleContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toggleContainer;

    /* renamed from: toggleIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toggleIcon;

    /* renamed from: toggleViewButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toggleViewButton;

    /* renamed from: verticalDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty verticalDivider;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "toggleViewButton", "getToggleViewButton()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "toggleContainer", "getToggleContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "toggleIcon", "getToggleIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "verticalDivider", "getVerticalDivider()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "filterButton", "getFilterButton()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "filterCountText", "getFilterCountText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "filterIcon", "getFilterIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "filterContainer", "getFilterContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "legacyPill", "getLegacyPill()Landroidx/constraintlayout/widget/ConstraintLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "floatingActions", "getFloatingActions()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "mapToggle", "getMapToggle()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "addAPlaceButton", "getAddAPlaceButton()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SortFilterFloatingActionPill.class, "snackBarHostContainer", "getSnackBarHostContainer()Landroidx/compose/ui/platform/ComposeView;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int ToggleContentDescriptionMapRes = C10001R.string.show_map;
    private static final int ToggleIconMapRes = C18515R.drawable.icon__map;
    private static final int ToggleLabelMapRes = C9671R.string.hotel_results_map_button;
    private static final int ToggleContentDescriptionListRes = C10001R.string.show_list;
    private static final int ToggleIconListRes = C18515R.drawable.icon__view_list;
    private static final int ToggleLabelListRes = C9671R.string.hotel_results_list_button;

    /* compiled from: SortFilterFloatingActionPill.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u000bR\u001c\u0010\u0012\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0015\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0017\u0010\u000bR\u001c\u0010\u0018\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/pill/SortFilterFloatingActionPill$Companion;", "", "<init>", "()V", "DEBOUNCE_TIME_MILLIS", "", "getDEBOUNCE_TIME_MILLIS$annotations", "ToggleContentDescriptionMapRes", "", "getToggleContentDescriptionMapRes$annotations", "getToggleContentDescriptionMapRes", "()I", "ToggleIconMapRes", "getToggleIconMapRes$annotations", "getToggleIconMapRes", "ToggleLabelMapRes", "getToggleLabelMapRes$annotations", "getToggleLabelMapRes", "ToggleContentDescriptionListRes", "getToggleContentDescriptionListRes$annotations", "getToggleContentDescriptionListRes", "ToggleIconListRes", "getToggleIconListRes$annotations", "getToggleIconListRes", "ToggleLabelListRes", "getToggleLabelListRes$annotations", "getToggleLabelListRes", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getToggleContentDescriptionListRes() {
            return SortFilterFloatingActionPill.ToggleContentDescriptionListRes;
        }

        public final int getToggleContentDescriptionMapRes() {
            return SortFilterFloatingActionPill.ToggleContentDescriptionMapRes;
        }

        public final int getToggleIconListRes() {
            return SortFilterFloatingActionPill.ToggleIconListRes;
        }

        public final int getToggleIconMapRes() {
            return SortFilterFloatingActionPill.ToggleIconMapRes;
        }

        public final int getToggleLabelListRes() {
            return SortFilterFloatingActionPill.ToggleLabelListRes;
        }

        public final int getToggleLabelMapRes() {
            return SortFilterFloatingActionPill.ToggleLabelMapRes;
        }

        private Companion() {
        }

        public static /* synthetic */ void getDEBOUNCE_TIME_MILLIS$annotations() {
        }

        public static /* synthetic */ void getToggleContentDescriptionListRes$annotations() {
        }

        public static /* synthetic */ void getToggleContentDescriptionMapRes$annotations() {
        }

        public static /* synthetic */ void getToggleIconListRes$annotations() {
        }

        public static /* synthetic */ void getToggleIconMapRes$annotations() {
        }

        public static /* synthetic */ void getToggleLabelListRes$annotations() {
        }

        public static /* synthetic */ void getToggleLabelMapRes$annotations() {
        }
    }

    /* compiled from: SortFilterFloatingActionPill.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill$MapToggleContent$1 */
    public static final class C102591 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $contentDescription;
        final /* synthetic */ String $label;

        public C102591(String str, String str2) {
            this.$label = str;
            this.$contentDescription = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SortFilterFloatingActionPill sortFilterFloatingActionPill) {
            sortFilterFloatingActionPill.getOnToggle().invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2104206958, i14, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.MapToggleContent.<anonymous> (SortFilterFloatingActionPill.kt:193)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b));
            AbstractC82441k.b bVar = AbstractC82441k.b.f340271b;
            AbstractC82436f.Leading leading = new AbstractC82436f.Leading(SortFilterFloatingActionPill.this.getToggleIconRes(), null, 2, null);
            SortFilterFloatingActionPill sortFilterFloatingActionPill = SortFilterFloatingActionPill.this;
            interfaceC3048a.mo12271u(-210997032);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(SortFilterFloatingActionPill.this);
            final SortFilterFloatingActionPill sortFilterFloatingActionPill2 = SortFilterFloatingActionPill.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.filters.pill.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SortFilterFloatingActionPill.C102591.invoke$lambda$1$lambda$0(sortFilterFloatingActionPill2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45619h(bVar, sortFilterFloatingActionPill.onDebouncedClick(0L, (Function0) objMo12199O, interfaceC3048a, 0, 1), modifierM7348k, leading, this.$label, null, false, false, false, null, this.$contentDescription, interfaceC3048a, 6, 0, 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SortFilterFloatingActionPill.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill$SnackBarHostContainerContent$1 */
    public static final class C102601 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C102601() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241644j0(semantics, C77022g.INSTANCE.m241424a());
            C77035t.m241600E0(semantics, -1.0f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1723478250, i14, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.SnackBarHostContainerContent.<anonymous> (SortFilterFloatingActionPill.kt:231)");
            }
            Modifier modifierM7644e = C2066z0.m7644e(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 1, null);
            interfaceC3048a.mo12271u(634717832);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.filters.pill.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SortFilterFloatingActionPill.C102601.invoke$lambda$1$lambda$0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18467w0.m46480b(C77028m.m241498f(modifierM7644e, false, (Function1) objMo12199O, 1, null), SortFilterFloatingActionPill.this.getSnackBarHostState(), EnumC68193r.f272843e, interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public /* synthetic */ SortFilterFloatingActionPill(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAPlaceContent$lambda$2(SortFilterFloatingActionPill sortFilterFloatingActionPill, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        sortFilterFloatingActionPill.AddAPlaceContent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapToggleContent$lambda$1(SortFilterFloatingActionPill sortFilterFloatingActionPill, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        sortFilterFloatingActionPill.MapToggleContent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnackBarHostContainerContent$lambda$3(SortFilterFloatingActionPill sortFilterFloatingActionPill, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        sortFilterFloatingActionPill.SnackBarHostContainerContent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final ComposeView getAddAPlaceButton() {
        return (ComposeView) this.addAPlaceButton.getValue(this, $$delegatedProperties[11]);
    }

    private final ComposeView getSnackBarHostContainer() {
        return (ComposeView) this.snackBarHostContainer.getValue(this, $$delegatedProperties[12]);
    }

    private final ImageView getToggleIcon() {
        return (ImageView) this.toggleIcon.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Function0<Unit> onDebouncedClick(final long j14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(558883715);
        boolean z14 = true;
        if ((i15 & 1) != 0) {
            j14 = 500;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(558883715, i14, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.onDebouncedClick (SortFilterFloatingActionPill.kt:254)");
        }
        interfaceC3048a.mo12271u(833987161);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53481p2.m167584a(0L);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53439g1 interfaceC53439g1 = (InterfaceC53439g1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(833989292);
        boolean z15 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12286z(j14)) || (i14 & 6) == 4;
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(function0)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean z16 = z15 | z14;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z16 || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.filters.pill.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SortFilterFloatingActionPill.onDebouncedClick$lambda$9$lambda$8(j14, function0, interfaceC53439g1);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function0<Unit> function02 = (Function0) objMo12199O2;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDebouncedClick$lambda$9$lambda$8(long j14, Function0 function0, InterfaceC53439g1 interfaceC53439g1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - interfaceC53439g1.mo12781b() >= j14) {
            interfaceC53439g1.mo12783x(jCurrentTimeMillis);
            function0.invoke();
        }
        return Unit.f159932a;
    }

    private final void setFilterAccessibility(int count) {
        StringBuilder sb4 = new StringBuilder();
        if (count > 0) {
            sb4.append(C37921a.m113653e(getContext().getResources().getQuantityString(C10001R.plurals.number_filters_announcement_text_TEMPLATE, count)).m113661k("number", count).m113657b().toString());
            sb4.append(". ");
        }
        CharSequence text = getFilterButton().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (StringsKt.m130339n0(text)) {
            sb4.append(getResources().getString(C10001R.string.hotel_results_filters_button));
        } else {
            sb4.append(getFilterButton().getText());
        }
        TextView filterButton = getFilterButton();
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AccessibilityUtil.appendRoleContDesc(filterButton, string, C10001R.string.accessibility_cont_desc_role_button);
    }

    public static /* synthetic */ void setFiltersSectionVisibility$default(SortFilterFloatingActionPill sortFilterFloatingActionPill, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        sortFilterFloatingActionPill.setFiltersSectionVisibility(z14);
    }

    private final void setFloatingActionsContent() {
        getMapToggle().setContent(C76975c.m241306c(702898557, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.setFloatingActionsContent.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(702898557, i14, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.setFloatingActionsContent.<anonymous> (SortFilterFloatingActionPill.kt:176)");
                }
                SortFilterFloatingActionPill.this.MapToggleContent(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        getAddAPlaceButton().setContent(C76975c.m241306c(-1928455180, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.setFloatingActionsContent.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1928455180, i14, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.setFloatingActionsContent.<anonymous> (SortFilterFloatingActionPill.kt:177)");
                }
                SortFilterFloatingActionPill.this.AddAPlaceContent(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        getSnackBarHostContainer().setContent(C76975c.m241306c(-1226520587, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.setFloatingActionsContent.3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1226520587, i14, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.setFloatingActionsContent.<anonymous> (SortFilterFloatingActionPill.kt:178)");
                }
                SortFilterFloatingActionPill.this.SnackBarHostContainerContent(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final void setShowMap(boolean z14) {
        this.showMap.setValue(Boolean.valueOf(z14));
    }

    private final void setToggleAccessibility() {
        String string = getContext().getString(getToggleContentDescriptionRes());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AccessibilityUtil.appendRoleContDesc(getToggleViewButton(), string, C10001R.string.accessibility_cont_desc_role_button);
        AccessibilityUtil.appendRoleContDesc(getToggleContainer(), string, C10001R.string.accessibility_cont_desc_role_button);
    }

    public static /* synthetic */ void setToggleState$default(SortFilterFloatingActionPill sortFilterFloatingActionPill, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = false;
        }
        sortFilterFloatingActionPill.setToggleState(z14, z15);
    }

    public final void AddAPlaceContent(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1398774205);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1398774205, i15, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.AddAPlaceContent (SortFilterFloatingActionPill.kt:206)");
            }
            boolean z14 = !getShowMap();
            AbstractC1840u abstractC1840uM6522o = C1836s.m6522o(null, 0.0f, 3, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C1811f.m6367g(z14, null, abstractC1840uM6522o.m6605c(C1836s.m6516i(null, companion.m12808k(), false, null, 13, null)), C1836s.m6524q(null, 0.0f, 3, null).m6615c(C1836s.m6530w(null, companion.m12808k(), false, null, 13, null)), null, C76975c.m241308e(-816367509, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.AddAPlaceContent.1

                /* compiled from: SortFilterFloatingActionPill.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill$AddAPlaceContent$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ SortFilterFloatingActionPill this$0;

                    public AnonymousClass1(SortFilterFloatingActionPill sortFilterFloatingActionPill) {
                        this.this$0 = sortFilterFloatingActionPill;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0() {
                        C33416e.f126056a.m99023f().publish(C88283u.f365319a);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1403314401, i14, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.AddAPlaceContent.<anonymous>.<anonymous> (SortFilterFloatingActionPill.kt:213)");
                        }
                        Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b));
                        AbstractC82441k.b bVar = AbstractC82441k.b.f340271b;
                        C5117c c5117c = C5117c.f27778a;
                        int i15 = C5117c.f27779b;
                        String strM24112c = c5117c.m24112c(interfaceC3048a, i15);
                        AbstractC82436f.Leading leading = new AbstractC82436f.Leading(c5117c.m24111b(), null, 2, null);
                        SortFilterFloatingActionPill sortFilterFloatingActionPill = this.this$0;
                        interfaceC3048a.mo12271u(990438017);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.filters.pill.f
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SortFilterFloatingActionPill.C102581.AnonymousClass1.invoke$lambda$1$lambda$0();
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        EGDSButtonKt.m45619h(bVar, sortFilterFloatingActionPill.onDebouncedClick(0L, (Function0) objMo12199O, interfaceC3048a, 48, 1), modifierM7348k, leading, strM24112c, null, false, false, false, null, c5117c.m24110a(interfaceC3048a, i15), interfaceC3048a, 6, 0, 992);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a2, int i16) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-816367509, i16, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.AddAPlaceContent.<anonymous> (SortFilterFloatingActionPill.kt:212)");
                    }
                    C21575f.m63405d(null, C76975c.m241308e(-1403314401, true, new AnonymousClass1(SortFilterFloatingActionPill.this), interfaceC3048a2, 54), interfaceC3048a2, 48, 1);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 200064, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.filters.pill.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SortFilterFloatingActionPill.AddAPlaceContent$lambda$2(this.f47622d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void MapToggleContent(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(573223354);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(573223354, i15, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.MapToggleContent (SortFilterFloatingActionPill.kt:189)");
            }
            C21575f.m63405d(null, C76975c.m241308e(2104206958, true, new C102591(C71330i.m223057b(getToggleLabelRes(), interfaceC3048aMo12172C, 0), C71330i.m223057b(getToggleContentDescriptionRes(), interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.filters.pill.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SortFilterFloatingActionPill.MapToggleContent$lambda$1(this.f47626d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void SnackBarHostContainerContent(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1428597302);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1428597302, i15, -1, "com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.SnackBarHostContainerContent (SortFilterFloatingActionPill.kt:229)");
            }
            C21575f.m63405d(null, C76975c.m241308e(1723478250, true, new C102601(), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.filters.pill.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SortFilterFloatingActionPill.SnackBarHostContainerContent$lambda$3(this.f47624d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void disposeComposeViews() {
        getMapToggle().disposeComposition();
        getAddAPlaceButton().disposeComposition();
        getSnackBarHostContainer().disposeComposition();
    }

    @NotNull
    public final TextView getFilterButton() {
        return (TextView) this.filterButton.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final LinearLayout getFilterContainer() {
        return (LinearLayout) this.filterContainer.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final TextView getFilterCountText() {
        return (TextView) this.filterCountText.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final ImageView getFilterIcon() {
        return (ImageView) this.filterIcon.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final LinearLayout getFloatingActions() {
        return (LinearLayout) this.floatingActions.getValue(this, $$delegatedProperties[9]);
    }

    @NotNull
    public final ConstraintLayout getLegacyPill() {
        return (ConstraintLayout) this.legacyPill.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final ComposeView getMapToggle() {
        return (ComposeView) this.mapToggle.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final Function0<Unit> getOnToggle() {
        return this.onToggle;
    }

    public final boolean getShowFiltersOnListMode() {
        return this.showFiltersOnListMode;
    }

    public final boolean getShowFiltersOnMapMode() {
        return this.showFiltersOnMapMode;
    }

    public final boolean getShowLegacyPill() {
        return this.showLegacyPill;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getShowMap() {
        return ((Boolean) this.showMap.getValue()).booleanValue();
    }

    @NotNull
    public final C2749h3 getSnackBarHostState() {
        return this.snackBarHostState;
    }

    @NotNull
    public final LinearLayout getToggleContainer() {
        return (LinearLayout) this.toggleContainer.getValue(this, $$delegatedProperties[1]);
    }

    public final int getToggleContentDescriptionRes() {
        boolean showMap = getShowMap();
        if (showMap) {
            return ToggleContentDescriptionMapRes;
        }
        if (showMap) {
            throw new NoWhenBranchMatchedException();
        }
        return ToggleContentDescriptionListRes;
    }

    public final int getToggleIconRes() {
        boolean showMap = getShowMap();
        if (showMap) {
            return ToggleIconMapRes;
        }
        if (showMap) {
            throw new NoWhenBranchMatchedException();
        }
        return ToggleIconListRes;
    }

    public final int getToggleLabelRes() {
        boolean showMap = getShowMap();
        if (showMap) {
            return ToggleLabelMapRes;
        }
        if (showMap) {
            throw new NoWhenBranchMatchedException();
        }
        return ToggleLabelListRes;
    }

    @NotNull
    public final TextView getToggleViewButton() {
        return (TextView) this.toggleViewButton.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final View getVerticalDivider() {
        return (View) this.verticalDivider.getValue(this, $$delegatedProperties[3]);
    }

    public final void setFilterContent(Integer count, String text) {
        TextView filterCountText = getFilterCountText();
        String string = count != null ? count.toString() : null;
        if (string == null) {
            string = "";
        }
        filterCountText.setText(string);
        getFilterCountText().setVisibility((count != null ? count.intValue() : 0) > 0 ? 0 : 8);
        getFilterIcon().setVisibility((count != null ? count.intValue() : 0) == 0 ? 0 : 8);
        TextView filterButton = getFilterButton();
        if (text == null) {
            text = getContext().getString(C10001R.string.hotel_results_filters_button);
            Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
        }
        filterButton.setText(text);
        setFilterAccessibility(count != null ? count.intValue() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setFiltersSectionVisibility(boolean r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L12
            boolean r5 = r4.getShowMap()
            if (r5 == 0) goto Lc
            boolean r5 = r4.showFiltersOnListMode
            goto Le
        Lc:
            boolean r5 = r4.showFiltersOnMapMode
        Le:
            if (r5 == 0) goto L12
            r5 = 1
            goto L13
        L12:
            r5 = r0
        L13:
            android.view.View r1 = r4.getVerticalDivider()
            r2 = 8
            if (r5 == 0) goto L1d
            r3 = r0
            goto L1e
        L1d:
            r3 = r2
        L1e:
            r1.setVisibility(r3)
            android.widget.LinearLayout r4 = r4.getFilterContainer()
            if (r5 == 0) goto L28
            goto L29
        L28:
            r0 = r2
        L29:
            r4.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill.setFiltersSectionVisibility(boolean):void");
    }

    public final void setOnToggle(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onToggle = function0;
    }

    public final void setShowFiltersOnListMode(boolean z14) {
        this.showFiltersOnListMode = z14;
    }

    public final void setShowFiltersOnMapMode(boolean z14) {
        this.showFiltersOnMapMode = z14;
    }

    public final void setToggleState(boolean showMap, boolean isFilterOnly) {
        if (isFilterOnly) {
            getToggleContainer().setVisibility(8);
            getVerticalDivider().setVisibility(8);
            return;
        }
        setShowMap(showMap);
        getToggleViewButton().setText(getContext().getString(getToggleLabelRes()));
        getToggleIcon().setImageResource(getToggleIconRes());
        setToggleAccessibility();
        setFiltersSectionVisibility$default(this, false, 1, null);
    }

    public final void updateFloatingActionsLayout(boolean compose) {
        boolean z14 = !compose;
        this.showLegacyPill = z14;
        if (z14) {
            getFloatingActions().setVisibility(8);
            getLegacyPill().setVisibility(0);
        } else {
            if (!compose) {
                throw new NoWhenBranchMatchedException();
            }
            getLegacyPill().setVisibility(8);
            getFloatingActions().setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortFilterFloatingActionPill(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.toggleViewButton = KotterKnifeKt.bindView(this, C10001R.id.fap_toggle_view_button);
        this.toggleContainer = KotterKnifeKt.bindView(this, C10001R.id.fap_toggle_container);
        this.toggleIcon = KotterKnifeKt.bindView(this, C10001R.id.fap_toggle_icon);
        this.verticalDivider = KotterKnifeKt.bindView(this, C10001R.id.vertical_divider);
        this.filterButton = KotterKnifeKt.bindView(this, C10001R.id.fap_filter_button);
        this.filterCountText = KotterKnifeKt.bindView(this, C10001R.id.fap_filter_number_text);
        this.filterIcon = KotterKnifeKt.bindView(this, C10001R.id.fap_filter_icon);
        this.filterContainer = KotterKnifeKt.bindView(this, C10001R.id.fap_filter_container);
        this.legacyPill = KotterKnifeKt.bindView(this, C10001R.id.legacy_pill);
        this.floatingActions = KotterKnifeKt.bindView(this, C10001R.id.floating_actions);
        this.mapToggle = KotterKnifeKt.bindView(this, C10001R.id.map_toggle);
        this.addAPlaceButton = KotterKnifeKt.bindView(this, C10001R.id.add_a_place);
        this.snackBarHostContainer = KotterKnifeKt.bindView(this, C10001R.id.snackbar_host_container);
        this.snackBarHostState = new C2749h3();
        this.showFiltersOnListMode = true;
        this.showFiltersOnMapMode = true;
        this.showMap = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.onToggle = new Function0() { // from class: com.expedia.bookings.androidcommon.filters.pill.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        this.showLegacyPill = true;
        View.inflate(context, C10001R.layout.hotel_search_floating_action_pill_layout, this);
        updateFloatingActionsLayout(false);
        setFilterContent(0, null);
        setToggleState$default(this, true, false, 2, null);
        setFloatingActionsContent();
    }

    public static /* synthetic */ void getFloatingActions$annotations() {
    }

    public static /* synthetic */ void getLegacyPill$annotations() {
    }

    public static /* synthetic */ void getToggleContentDescriptionRes$annotations() {
    }

    public static /* synthetic */ void getToggleIconRes$annotations() {
    }

    public static /* synthetic */ void getToggleLabelRes$annotations() {
    }
}
