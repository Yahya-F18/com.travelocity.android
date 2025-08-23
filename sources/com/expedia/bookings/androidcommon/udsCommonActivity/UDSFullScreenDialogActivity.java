package com.expedia.bookings.androidcommon.udsCommonActivity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.systemui.WindowDecorExtensionsKt;
import com.expediagroup.egds.tokens.C18515R;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSFullScreenDialogActivity.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "toolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "container$delegate", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setToolbarTitle", "toolbarTitle", "", "setToolbarNavIconContentDesc", "setContentView", "layoutResID", "", "view", "Landroid/view/View;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public class UDSFullScreenDialogActivity extends AbstractAppCompatActivity {

    @NotNull
    public static final String DISPLAY_STATE = "DISPLAY_STATE";
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSFullScreenDialogActivity.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSFullScreenDialogActivity.class, "container", "getContainer()Landroid/widget/FrameLayout;", 0))};
    public static final int $stable = 8;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar = KotterKnifeKt.bindOptionalView(this, C9671R.id.uds_toolbar);

    /* renamed from: container$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty container = KotterKnifeKt.bindView(this, C9671R.id.container);

    /* compiled from: UDSFullScreenDialogActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UDSFullScreenDialogDisplayState.values().length];
            try {
                iArr[UDSFullScreenDialogDisplayState.LIGHT_NO_TOOLBAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UDSFullScreenDialogDisplayState.DARK_WITH_TOOLBAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UDSFullScreenDialogDisplayState.DARK_WITH_INLINED_TOOLBAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void setToolbarNavIconContentDesc(String toolbarTitle) {
        AppCompatImageButton toolbarNavIcon;
        UDSToolbar toolbar = getToolbar();
        CharSequence contentDescription = (toolbar == null || (toolbarNavIcon = toolbar.getToolbarNavIcon()) == null) ? null : toolbarNavIcon.getContentDescription();
        if (contentDescription == null || StringsKt.m130339n0(contentDescription)) {
            C37921a c37921aM113651c = C37921a.m113651c(this, C9671R.string.toolbar_nav_icon_close_cont_desc_TEMPLATE);
            c37921aM113651c.m113662l("toolbar_title", toolbarTitle);
            UDSToolbar toolbar2 = getToolbar();
            if (toolbar2 != null) {
                toolbar2.setNavIconContentDescription(c37921aM113651c.m113657b().toString());
            }
        }
    }

    @NotNull
    public final FrameLayout getContainer() {
        return (FrameLayout) this.container.getValue(this, $$delegatedProperties[1]);
    }

    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object serializableExtra;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra(DISPLAY_STATE, UDSFullScreenDialogDisplayState.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra(DISPLAY_STATE);
            if (!(serializableExtra2 instanceof UDSFullScreenDialogDisplayState)) {
                serializableExtra2 = null;
            }
            serializableExtra = (UDSFullScreenDialogDisplayState) serializableExtra2;
        }
        UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState = (UDSFullScreenDialogDisplayState) serializableExtra;
        int i14 = uDSFullScreenDialogDisplayState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[uDSFullScreenDialogDisplayState.ordinal()];
        if (i14 == 1) {
            super.setContentView(C9671R.layout.uds_full_screen_dialog_empty);
            setTheme(C9671R.style.UDSFullScreenDialog_Normal);
            Window window = getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            WindowDecorExtensionsKt.statusBarContrastEnforced(window, true);
        } else if (i14 == 2) {
            super.setContentView(C9671R.layout.uds_full_screen_dialog_light);
            setTheme(C9671R.style.UDSFullScreenDialog_Normal);
            UDSToolbar toolbar = getToolbar();
            Intrinsics.m123812g(toolbar);
            toolbar.setDefaultStyle();
        } else if (i14 == 3) {
            super.setContentView(C9671R.layout.uds_full_screen_dialog_dark);
            UDSToolbar toolbar2 = getToolbar();
            Intrinsics.m123812g(toolbar2);
            toolbar2.setTransparentStyle();
            setTheme(C9671R.style.UDSFullScreenDialog_Dark);
            Window window2 = getWindow();
            window2.setStatusBarColor(getResources().getColor(C18515R.color.dialog__full_screen__dark__background_color, getTheme()));
            Intrinsics.m123812g(window2);
            WindowDecorExtensionsKt.setDarkStatusBar(window2);
        } else if (i14 == 4) {
            super.setContentView(C9671R.layout.uds_full_screen_dialog_dark_inlined_toolbar);
            UDSToolbar toolbar3 = getToolbar();
            Intrinsics.m123812g(toolbar3);
            toolbar3.setTransparentStyle();
            setTheme(C9671R.style.UDSFullScreenDialog_Dark);
            Window window3 = getWindow();
            window3.setStatusBarColor(getResources().getColor(C18515R.color.dialog__full_screen__dark__background_color, getTheme()));
            Intrinsics.m123812g(window3);
            WindowDecorExtensionsKt.setDarkStatusBar(window3);
        }
        UDSToolbar toolbar4 = getToolbar();
        if (toolbar4 != null) {
            toolbar4.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.udsCommonActivity.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f48071d.finishAfterTransition();
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResID) {
        View viewInflate = getLayoutInflater().inflate(layoutResID, (ViewGroup) null);
        getContainer().addView(viewInflate);
        UDSToolbar toolbar = getToolbar();
        if (toolbar != null) {
            Intrinsics.m123812g(viewInflate);
            toolbar.setOnScrollChangeElevationListener(viewInflate);
        }
    }

    public final void setToolbarTitle(@NotNull String toolbarTitle) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        UDSToolbar toolbar = getToolbar();
        if (toolbar != null) {
            toolbar.setToolbarTitle(toolbarTitle);
        }
        setToolbarNavIconContentDesc(toolbarTitle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getContainer().addView(view);
        UDSToolbar toolbar = getToolbar();
        if (toolbar != null) {
            toolbar.setOnScrollChangeElevationListener(view);
        }
    }
}
