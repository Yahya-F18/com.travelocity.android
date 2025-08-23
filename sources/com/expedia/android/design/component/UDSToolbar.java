package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.systemui.WindowDecorExtensionsKt;
import com.expedia.bookings.widget.FavoriteIcon;
import com.expedia.bookings.widget.StarRatingBar;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.android.p064ui.components.TextView;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: UDSToolbar.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010E\u001a\u00020FH\u0014J\b\u0010G\u001a\u00020FH\u0002J\b\u0010H\u001a\u00020=H\u0002J\b\u0010I\u001a\u00020FH\u0002J\u0006\u0010J\u001a\u00020FJ\u0006\u0010K\u001a\u00020FJ\b\u0010L\u001a\u00020FH\u0002J\u0010\u0010M\u001a\u00020F2\b\u0010N\u001a\u0004\u0018\u00010OJ\u0010\u0010P\u001a\u00020F2\b\u0010Q\u001a\u0004\u0018\u00010OJ\u0006\u0010R\u001a\u00020FJ\u0006\u0010S\u001a\u00020FJ\u0010\u0010T\u001a\u00020F2\b\u0010U\u001a\u0004\u0018\u00010VJ\u0010\u0010W\u001a\u00020F2\b\u0010X\u001a\u0004\u0018\u00010OJ\u0010\u0010Y\u001a\u00020F2\b\u0010Z\u001a\u0004\u0018\u00010OJ\u0017\u0010[\u001a\u00020F2\n\b\u0001\u0010\\\u001a\u0004\u0018\u000100¢\u0006\u0002\u0010]J\u000e\u0010^\u001a\u00020F2\u0006\u0010_\u001a\u00020=J\u0010\u0010`\u001a\u00020F2\b\u0010a\u001a\u0004\u0018\u00010bJ\u000e\u0010c\u001a\u00020F2\u0006\u0010Z\u001a\u00020OJ\b\u0010d\u001a\u00020FH\u0002J\u000e\u0010e\u001a\u00020F2\u0006\u0010f\u001a\u00020=J\n\u0010g\u001a\u0004\u0018\u00010OH\u0016J\n\u0010h\u001a\u0004\u0018\u00010OH\u0016J\u0010\u0010i\u001a\u00020F2\u0006\u0010\\\u001a\u000200H\u0016J\u0012\u0010j\u001a\u00020F2\b\b\u0002\u0010k\u001a\u000208H\u0002J\u0018\u0010l\u001a\u00020F2\u0006\u0010m\u001a\u00020n2\u0006\u0010k\u001a\u000208H\u0002J\u000e\u0010o\u001a\u00020F2\u0006\u0010p\u001a\u00020qJ\u0012\u0010r\u001a\u00020F2\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\n\u0010s\u001a\u0004\u0018\u00010OH\u0016J\n\u0010t\u001a\u0004\u0018\u00010VH\u0016J\u0010\u0010u\u001a\u00020F2\u0006\u0010\\\u001a\u000200H\u0016J\u0012\u0010v\u001a\u00020F2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J\u0018\u0010w\u001a\u00020F2\u0006\u0010x\u001a\u0002002\u0006\u0010y\u001a\u000200H\u0014J\u001a\u0010z\u001a\u00020F2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\\\u001a\u000200H\u0016J\u001a\u0010{\u001a\u00020F2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\\\u001a\u000200H\u0016J\u0010\u0010|\u001a\u00020F2\u0006\u0010}\u001a\u000200H\u0016J\u0010\u0010~\u001a\u00020F2\u0006\u0010}\u001a\u000200H\u0016J\u0012\u0010\u007f\u001a\u00020F2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u0013\u0010\u0080\u0001\u001a\u00020F2\b\u0010Q\u001a\u0004\u0018\u00010OH\u0016J\u0012\u0010u\u001a\u00020F2\b\u0010X\u001a\u0004\u0018\u00010OH\u0016J\u0013\u0010\u0081\u0001\u001a\u00020F2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000f\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u000f\u001a\u0004\b(\u0010%R\u001b\u0010*\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u000f\u001a\u0004\b,\u0010-R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00107\u001a\u000208¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u000e\u0010;\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010>\u001a\u0004\u0018\u00010?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b@\u0010AR\u000e\u0010D\u001a\u000200X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0082\u0001"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSToolbar;", "Landroidx/appcompat/widget/Toolbar;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "toolbarTitle", "Lcom/eg/android/ui/components/TextView;", "getToolbarTitle", "()Lcom/eg/android/ui/components/TextView;", "toolbarTitle$delegate", "Lkotlin/properties/ReadOnlyProperty;", "toolbarSubtitle", "getToolbarSubtitle", "toolbarSubtitle$delegate", "toolbarNavIcon", "Landroidx/appcompat/widget/AppCompatImageButton;", "getToolbarNavIcon", "()Landroidx/appcompat/widget/AppCompatImageButton;", "toolbarNavIcon$delegate", "starRatingBar", "Lcom/expedia/bookings/widget/StarRatingBar;", "getStarRatingBar", "()Lcom/expedia/bookings/widget/StarRatingBar;", "starRatingBar$delegate", "rightAction", "Lcom/expedia/android/design/component/UDSButton;", "getRightAction", "()Lcom/expedia/android/design/component/UDSButton;", "rightAction$delegate", "rightActionMenu", "Landroid/widget/LinearLayout;", "getRightActionMenu", "()Landroid/widget/LinearLayout;", "rightActionMenu$delegate", "toolbarNavIconTouchTarget", "getToolbarNavIconTouchTarget", "toolbarNavIconTouchTarget$delegate", "centerContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getCenterContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "centerContainer$delegate", "statusBarColor", "", "whiteOverlayColor", "starRatingColor", "backgroundColor", "transparentColor", "titleColor", "subtitleColor", "iconColorFilter", "Landroid/graphics/PorterDuffColorFilter;", "getIconColorFilter", "()Landroid/graphics/PorterDuffColorFilter;", "overlayColorFilter", "lightWindow", "", "window", "Landroid/view/Window;", "getWindow", "()Landroid/view/Window;", "window$delegate", "Lkotlin/Lazy;", "down", "onFinishInflate", "", "setUdsAttributes", "isLightWindowActive", "setUdsStatusBar", "setTransparentStyle", "setDefaultStyle", "setDefaultUdsStyle", "setToolbarTitle", "title", "", "setToolbarSubtitle", NotificationMessage.NOTIF_KEY_SUB_TITLE, "disableToolbarAccessibility", "enableToolbarAccessibility", "setNavIcon", IconElement.JSON_PROPERTY_ICON, "Landroid/graphics/drawable/Drawable;", "setNavIconContentDescription", "description", "setRightActionText", TextNodeElement.JSON_PROPERTY_TEXT, "setRightActionIcon", "resId", "(Ljava/lang/Integer;)V", "setRightActionEnable", "enabled", "setRightActionClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "setRightActionAccessibilityText", "updateTitleWeight", "updateElevationOnScroll", "canScroll", "getTitle", "getSubtitle", "inflateMenu", "updateToolbarMenuIconColorFilter", "colorFilter", "setChildColorFilter", "item", "Landroid/view/MenuItem;", "setOnScrollChangeElevationListener", "view", "Landroid/view/View;", "setNavigationOnClickListener", "getNavigationContentDescription", "getNavigationIcon", "setNavigationContentDescription", "setOverflowIcon", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setTitleTextAppearance", "setSubtitleTextAppearance", "setTitleTextColor", "color", "setSubtitleTextColor", "setTitle", "setSubtitle", "setNavigationIcon", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public class UDSToolbar extends Toolbar {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSToolbar.class, "toolbarTitle", "getToolbarTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSToolbar.class, "toolbarSubtitle", "getToolbarSubtitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSToolbar.class, "toolbarNavIcon", "getToolbarNavIcon()Landroidx/appcompat/widget/AppCompatImageButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSToolbar.class, "starRatingBar", "getStarRatingBar()Lcom/expedia/bookings/widget/StarRatingBar;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSToolbar.class, "rightAction", "getRightAction()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSToolbar.class, "rightActionMenu", "getRightActionMenu()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSToolbar.class, "toolbarNavIconTouchTarget", "getToolbarNavIconTouchTarget()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSToolbar.class, "centerContainer", "getCenterContainer()Landroidx/constraintlayout/widget/ConstraintLayout;", 0))};
    private final AttributeSet attrs;
    private final int backgroundColor;

    /* renamed from: centerContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty centerContainer;
    private final int down;

    @NotNull
    private final PorterDuffColorFilter iconColorFilter;
    private boolean lightWindow;

    @NotNull
    private final PorterDuffColorFilter overlayColorFilter;

    /* renamed from: rightAction$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightAction;

    /* renamed from: rightActionMenu$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightActionMenu;

    /* renamed from: starRatingBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty starRatingBar;
    private final int starRatingColor;
    private final int statusBarColor;
    private final int subtitleColor;
    private final int titleColor;

    /* renamed from: toolbarNavIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbarNavIcon;

    /* renamed from: toolbarNavIconTouchTarget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbarNavIconTouchTarget;

    /* renamed from: toolbarSubtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbarSubtitle;

    /* renamed from: toolbarTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbarTitle;
    private final int transparentColor;
    private final int whiteOverlayColor;

    /* renamed from: window$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy window;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSToolbar(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.toolbarTitle = KotterKnifeKt.bindView(this, C9671R.id.uds_toolbar_title);
        this.toolbarSubtitle = KotterKnifeKt.bindView(this, C9671R.id.uds_toolbar_subtitle);
        this.toolbarNavIcon = KotterKnifeKt.bindView(this, C9671R.id.uds_toolbar_navigation_icon);
        this.starRatingBar = KotterKnifeKt.bindView(this, C9671R.id.uds_toolbar_star_rating_bar);
        this.rightAction = KotterKnifeKt.bindView(this, C9671R.id.uds_toolbar_right_action);
        this.rightActionMenu = KotterKnifeKt.bindView(this, C9671R.id.uds_toolbar_right_menu_action);
        this.toolbarNavIconTouchTarget = KotterKnifeKt.bindView(this, C9671R.id.uds_toolbar_navigation_icon_touch_target);
        this.centerContainer = KotterKnifeKt.bindView(this, C9671R.id.uds_toolbar_center_container);
        this.statusBarColor = C0149a.getColor(context, C9671R.color.statusBarBackground);
        int color = C0149a.getColor(context, C18515R.color.toolbar__overlay__icon__fill_color);
        this.whiteOverlayColor = color;
        this.starRatingColor = C0149a.getColor(context, C18515R.color.star_rating_white_background__fill_color);
        this.backgroundColor = C0149a.getColor(context, C18515R.color.toolbar__background_color);
        this.transparentColor = C0149a.getColor(context, C9671R.color.transparent);
        this.titleColor = C0149a.getColor(context, C18515R.color.toolbar__title__text_color);
        this.subtitleColor = C0149a.getColor(context, C18515R.color.toolbar__sub_title__text_color);
        int color2 = C0149a.getColor(context, C18515R.color.toolbar__icon__fill_color);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.iconColorFilter = new PorterDuffColorFilter(color2, mode);
        this.overlayColorFilter = new PorterDuffColorFilter(color, mode);
        this.lightWindow = true;
        this.window = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.android.design.component.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UDSToolbar.window_delegate$lambda$0(this.f46728d);
            }
        });
        this.down = -1;
        View.inflate(context, C9671R.layout.uds_toolbar, this);
        setTouchscreenBlocksFocus(false);
        setUdsAttributes();
        setDefaultUdsStyle();
        Window window = getWindow();
        if (window != null) {
            WindowDecorExtensionsKt.setOpaqueStatusBar(window);
        }
        setUdsStatusBar();
        getToolbarNavIconTouchTarget().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSToolbar._init_$lambda$1(this.f46681d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(UDSToolbar uDSToolbar, View view) {
        uDSToolbar.getToolbarNavIcon().performClick();
    }

    private final ConstraintLayout getCenterContainer() {
        return (ConstraintLayout) this.centerContainer.getValue(this, $$delegatedProperties[7]);
    }

    private final LinearLayout getToolbarNavIconTouchTarget() {
        return (LinearLayout) this.toolbarNavIconTouchTarget.getValue(this, $$delegatedProperties[6]);
    }

    private final Window getWindow() {
        return (Window) this.window.getValue();
    }

    private final boolean isLightWindowActive() {
        Configuration configuration;
        Resources resources = getContext().getResources();
        Integer numValueOf = (resources == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.uiMode & 48);
        return numValueOf == null || numValueOf.intValue() != 32;
    }

    private final void setChildColorFilter(MenuItem item, PorterDuffColorFilter colorFilter) {
        Drawable drawable;
        Drawable drawableMutate;
        if (item.getActionView() == null || !(item.getActionView() instanceof ViewGroup) || (item.getActionView() instanceof FavoriteIcon)) {
            return;
        }
        View actionView = item.getActionView();
        Intrinsics.m123813h(actionView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) actionView;
        int childCount = viewGroup.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = viewGroup.getChildAt(i14);
            if ((childAt instanceof ImageView) && (drawable = ((ImageView) childAt).getDrawable()) != null && (drawableMutate = drawable.mutate()) != null) {
                drawableMutate.setColorFilter(colorFilter);
            }
        }
    }

    private final void setDefaultUdsStyle() {
        setElevation(getContext().getResources().getDimension(C18515R.dimen.elevation__1));
        setContentInsetStartWithNavigation(0);
        setBackgroundColor(this.backgroundColor);
        setMinimumHeight(getResources().getDimensionPixelSize(C18515R.dimen.toolbar__sizing_height));
        setContentInsetsRelative(0, 0);
        if (getMenu().hasVisibleItems()) {
            updateToolbarMenuIconColorFilter$default(this, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnScrollChangeElevationListener$lambda$3(UDSToolbar uDSToolbar, View view, int i14, int i15, int i16, int i17) {
        uDSToolbar.updateElevationOnScroll(view.canScrollVertically(uDSToolbar.down));
    }

    private final void setUdsAttributes() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, C9671R.styleable.UDSToolbar);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            setToolbarTitle(typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSToolbar_title));
            setToolbarSubtitle(typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSToolbar_subtitle));
            setNavIcon(typedArrayObtainStyledAttributes.getDrawable(C9671R.styleable.UDSToolbar_navigationIcon));
            setNavIconContentDescription(typedArrayObtainStyledAttributes.getString(C9671R.styleable.UDSToolbar_navigationContentDescription));
            setRightActionText(typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSToolbar_rightActionText));
            this.lightWindow = typedArrayObtainStyledAttributes.getBoolean(C9671R.styleable.UDSToolbar_lightWindow, isLightWindowActive());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final void setUdsStatusBar() {
        if (this.lightWindow) {
            Window window = getWindow();
            if (window != null) {
                WindowDecorExtensionsKt.setLightStatusBar(window);
            }
        } else {
            Window window2 = getWindow();
            if (window2 != null) {
                WindowDecorExtensionsKt.setDarkStatusBar(window2);
            }
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setStatusBarColor(this.statusBarColor);
        }
    }

    private final void updateTitleWeight() {
        ViewGroup.LayoutParams layoutParams = getToolbarTitle().getLayoutParams();
        ConstraintLayout.C3708b c3708b = layoutParams instanceof ConstraintLayout.C3708b ? (ConstraintLayout.C3708b) layoutParams : null;
        if (c3708b != null) {
            if (getStarRatingBar().getVisibility() == 8 && getToolbarSubtitle().getVisibility() == 8 && c3708b.f20689M != 0.5f) {
                c3708b.f20689M = 0.5f;
            } else {
                if (c3708b.f20689M == 0.6f) {
                    return;
                }
                c3708b.f20689M = 0.6f;
            }
        }
    }

    private final void updateToolbarMenuIconColorFilter(PorterDuffColorFilter colorFilter) {
        Drawable icon;
        Drawable drawableMutate;
        int size = getMenu().size();
        for (int i14 = 0; i14 < size; i14++) {
            MenuItem item = getMenu().getItem(i14);
            if (item != null && (icon = item.getIcon()) != null && (drawableMutate = icon.mutate()) != null) {
                drawableMutate.setColorFilter(colorFilter);
            }
            Intrinsics.m123812g(item);
            setChildColorFilter(item, colorFilter);
        }
        Drawable overflowIcon = getOverflowIcon();
        if (overflowIcon != null) {
            overflowIcon.setColorFilter(colorFilter);
        }
    }

    public static /* synthetic */ void updateToolbarMenuIconColorFilter$default(UDSToolbar uDSToolbar, PorterDuffColorFilter porterDuffColorFilter, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateToolbarMenuIconColorFilter");
        }
        if ((i14 & 1) != 0) {
            porterDuffColorFilter = uDSToolbar.iconColorFilter;
        }
        uDSToolbar.updateToolbarMenuIconColorFilter(porterDuffColorFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Window window_delegate$lambda$0(UDSToolbar uDSToolbar) {
        FragmentActivity parentActivity = ViewExtensionsKt.getParentActivity(uDSToolbar);
        if (parentActivity != null) {
            return parentActivity.getWindow();
        }
        return null;
    }

    public final void disableToolbarAccessibility() {
        getToolbarTitle().setImportantForAccessibility(2);
        getToolbarSubtitle().setImportantForAccessibility(2);
        getToolbarTitle().setFocusable(false);
        getToolbarTitle().setFocusableInTouchMode(false);
        getToolbarSubtitle().setFocusable(false);
        getToolbarSubtitle().setFocusableInTouchMode(false);
        getCenterContainer().setFocusable(false);
        getCenterContainer().setFocusableInTouchMode(false);
        getCenterContainer().setImportantForAccessibility(2);
    }

    public final void enableToolbarAccessibility() {
        getToolbarTitle().setImportantForAccessibility(1);
        getToolbarSubtitle().setImportantForAccessibility(1);
        getToolbarTitle().setFocusable(true);
        getToolbarTitle().setFocusableInTouchMode(true);
        getToolbarSubtitle().setFocusable(true);
        getToolbarSubtitle().setFocusableInTouchMode(true);
        getCenterContainer().setFocusable(true);
        getCenterContainer().setFocusableInTouchMode(true);
        getCenterContainer().setImportantForAccessibility(1);
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @NotNull
    public final PorterDuffColorFilter getIconColorFilter() {
        return this.iconColorFilter;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getNavigationContentDescription() {
        return getToolbarNavIcon().getContentDescription();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public Drawable getNavigationIcon() {
        return getToolbarNavIcon().getDrawable();
    }

    @NotNull
    public final UDSButton getRightAction() {
        return (UDSButton) this.rightAction.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final LinearLayout getRightActionMenu() {
        return (LinearLayout) this.rightActionMenu.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final StarRatingBar getStarRatingBar() {
        return (StarRatingBar) this.starRatingBar.getValue(this, $$delegatedProperties[3]);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getSubtitle() {
        return getToolbarSubtitle().getText();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getTitle() {
        return getToolbarTitle().getText();
    }

    @NotNull
    public final AppCompatImageButton getToolbarNavIcon() {
        return (AppCompatImageButton) this.toolbarNavIcon.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getToolbarSubtitle() {
        return (TextView) this.toolbarSubtitle.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getToolbarTitle() {
        return (TextView) this.toolbarTitle.getValue(this, $$delegatedProperties[0]);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int resId) {
        super.inflateMenu(resId);
        updateToolbarMenuIconColorFilter$default(this, null, 1, null);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 3) {
            getCenterContainer().setLayoutParams(new Toolbar.C1675g(-2, -2, 8388627));
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = getContext().getResources().getDimensionPixelSize(C18515R.dimen.toolbar__sizing_height);
        }
    }

    public final void setDefaultStyle() {
        Drawable drawableMutate;
        setDefaultUdsStyle();
        setUdsStatusBar();
        getToolbarTitle().setTextColor(this.titleColor);
        getToolbarSubtitle().setTextColor(this.subtitleColor);
        getToolbarTitle().setShadowLayer(0.0f, 0.0f, 0.0f, this.titleColor);
        getToolbarSubtitle().setShadowLayer(0.0f, 0.0f, 0.0f, this.subtitleColor);
        Drawable drawable = getToolbarNavIcon().getDrawable();
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            drawableMutate.setColorFilter(this.iconColorFilter);
        }
        getStarRatingBar().setStarColor(this.starRatingColor);
    }

    public final void setNavIcon(Drawable icon) {
        Drawable drawableMutate;
        if (icon != null && (drawableMutate = icon.mutate()) != null) {
            drawableMutate.setColorFilter(this.iconColorFilter);
        }
        getToolbarNavIcon().setImageDrawable(icon);
        boolean z14 = icon != null;
        ViewExtensionsKt.setVisibility(getToolbarNavIconTouchTarget(), z14);
        getCenterContainer().setPadding(z14 ? 0 : getResources().getDimensionPixelSize(C18515R.dimen.sizing__4x), 0, 0, 0);
    }

    public final void setNavIconContentDescription(CharSequence description) {
        getToolbarNavIcon().setContentDescription(description);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationContentDescription(CharSequence description) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener listener) {
        getToolbarNavIcon().setOnClickListener(listener);
    }

    public final void setOnScrollChangeElevationListener(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.expedia.android.design.component.y
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view2, int i14, int i15, int i16, int i17) {
                UDSToolbar.setOnScrollChangeElevationListener$lambda$3(this.f46727a, view2, i14, i15, i16, i17);
            }
        });
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOverflowIcon(Drawable icon) {
        Drawable drawableMutate;
        if (icon != null && (drawableMutate = icon.mutate()) != null) {
            drawableMutate.setColorFilter(this.iconColorFilter);
        }
        super.setOverflowIcon(icon);
    }

    public final void setRightActionAccessibilityText(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getRightAction().setContentDescription(text);
    }

    public final void setRightActionClickListener(View.OnClickListener listener) {
        getRightAction().setOnClickListener(listener);
    }

    public final void setRightActionEnable(boolean enabled) {
        getRightAction().setEnabled(enabled);
    }

    public final void setRightActionIcon(Integer resId) {
        getRightAction().setIconResId(resId);
        getRightAction().setVisibility(resId != null ? 0 : 8);
    }

    public final void setRightActionText(CharSequence text) {
        getRightAction().setTextAndVisibility(text);
    }

    public final void setToolbarSubtitle(CharSequence subtitle) {
        TextViewExtensionsKt.setTextAndVisibility(getToolbarSubtitle(), subtitle);
        updateTitleWeight();
    }

    public final void setToolbarTitle(CharSequence title) {
        TextViewExtensionsKt.setTextAndVisibility(getToolbarTitle(), title);
        updateTitleWeight();
    }

    public final void setTransparentStyle() {
        Drawable drawableMutate;
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(this.transparentColor);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            WindowDecorExtensionsKt.statusBarContrastEnforced(window2, true);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            WindowDecorExtensionsKt.setDecorWindowedMode(window3);
        }
        setElevation(0.0f);
        setBackgroundColor(this.transparentColor);
        getToolbarTitle().setTextColor(this.whiteOverlayColor);
        getToolbarSubtitle().setTextColor(this.whiteOverlayColor);
        getToolbarTitle().setShadowLayer(3.0f, 3.0f, 3.0f, C0149a.getColor(getContext(), C18515R.color.shadow__1_color));
        getToolbarSubtitle().setShadowLayer(3.0f, 3.0f, 3.0f, C0149a.getColor(getContext(), C18515R.color.shadow__2_color));
        Drawable drawable = getToolbarNavIcon().getDrawable();
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            drawableMutate.setColorFilter(this.overlayColorFilter);
        }
        getStarRatingBar().setStarColor(this.whiteOverlayColor);
        updateToolbarMenuIconColorFilter(this.overlayColorFilter);
    }

    public final void updateElevationOnScroll(boolean canScroll) {
        setElevation(getContext().getResources().getDimension(canScroll ? C18515R.dimen.toolbar__sticky__elevated__elevation_elevation : C18515R.dimen.toolbar__default__shadow_elevation));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationContentDescription(int resId) {
        if (getToolbarNavIcon().getDrawable() != null) {
            setNavIconContentDescription(getContext().getString(resId));
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable icon) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence subtitle) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextColor(int color) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence title) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextColor(int color) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextAppearance(Context context, int resId) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextAppearance(Context context, int resId) {
    }
}
