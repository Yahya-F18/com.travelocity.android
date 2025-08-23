package com.expedia.hotels.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.view.C1525t;
import androidx.view.ComponentActivity;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.bookings.widget.ScrollView;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpecialNoticeWidget.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bR\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/hotels/widget/SpecialNoticeWidget;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "descriptionView", "Lcom/eg/android/ui/components/TextView;", "getDescriptionView", "()Lcom/eg/android/ui/components/TextView;", "descriptionView$delegate", "scrollView", "Lcom/expedia/bookings/widget/ScrollView;", "getScrollView", "()Lcom/expedia/bookings/widget/ScrollView;", "scrollView$delegate", "setText", "", "toolbarTitle", "", "description", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SpecialNoticeWidget extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(SpecialNoticeWidget.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(SpecialNoticeWidget.class, "descriptionView", "getDescriptionView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SpecialNoticeWidget.class, "scrollView", "getScrollView()Lcom/expedia/bookings/widget/ScrollView;", 0))};
    public static final int $stable = 8;

    /* renamed from: descriptionView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty descriptionView;

    /* renamed from: scrollView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty scrollView;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialNoticeWidget(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolbar = KotterKnifeKt.bindView(this, C15181R.id.toolbar);
        this.descriptionView = KotterKnifeKt.bindView(this, C15181R.id.content_description);
        this.scrollView = KotterKnifeKt.bindView(this, C15181R.id.special_notice_scroll_view);
        View.inflate(getContext(), C15181R.layout.widget_special_notice, this);
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.widget.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpecialNoticeWidget._init_$lambda$1(context, view);
            }
        });
        addView(C10637Ui.setUpStatusBar(context, getToolbar(), null));
        AccessibilityUtil.setFocusToToolbarNavigationIcon(getToolbar());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(Context context, View view) {
        View viewFindViewById;
        C1525t onBackPressedDispatcher;
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity != null && (onBackPressedDispatcher = componentActivity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.m4808l();
        }
        if (componentActivity == null || (viewFindViewById = componentActivity.findViewById(C15181R.id.fees_info_icon)) == null || !ViewExtensionsKt.isVisible(viewFindViewById)) {
            return;
        }
        AccessibilityUtil.INSTANCE.setFocusForView(viewFindViewById);
    }

    @NotNull
    public final TextView getDescriptionView() {
        return (TextView) this.descriptionView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final ScrollView getScrollView() {
        return (ScrollView) this.scrollView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    public final void setText(@NotNull String toolbarTitle, @NotNull String description) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(description, "description");
        getToolbar().setToolbarTitle(toolbarTitle);
        TextView descriptionView = getDescriptionView();
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        descriptionView.setText(htmlCompat.fromHtml(StrUtils.getFormattedContent(context, description)));
    }
}
