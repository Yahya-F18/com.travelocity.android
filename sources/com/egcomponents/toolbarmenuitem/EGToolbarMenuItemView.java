package com.egcomponents.toolbarmenuitem;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.egcomponents.C9494R;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81563b;

/* compiled from: EGToolbarMenuItemView.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\f2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\f*\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lcom/egcomponents/toolbarmenuitem/EGToolbarMenuItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "setText", "(Ljava/lang/String;)V", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "setIcon", "(Ljava/lang/Integer;)V", "setContentDescription", "Lx43/b;", "actionItem", "setActionItem", "(Lx43/b;)V", "Landroid/view/View;", "roleResId", "b", "(Landroid/view/View;Ljava/lang/String;I)V", "Landroidx/appcompat/widget/AppCompatImageView;", "d", "Lkotlin/properties/ReadOnlyProperty;", "getIcon", "()Landroidx/appcompat/widget/AppCompatImageView;", IconElement.JSON_PROPERTY_ICON, "Lcom/eg/android/ui/components/TextView;", "e", "getTitle", "()Lcom/eg/android/ui/components/TextView;", "title", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGToolbarMenuItemView extends ConstraintLayout {

    /* renamed from: f */
    public static final /* synthetic */ KProperty<Object>[] f46540f = {Reflection.m123848l(new PropertyReference1Impl(EGToolbarMenuItemView.class, IconElement.JSON_PROPERTY_ICON, "getIcon()Landroidx/appcompat/widget/AppCompatImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(EGToolbarMenuItemView.class, "title", "getTitle()Lcom/eg/android/ui/components/TextView;", 0))};

    /* renamed from: g */
    public static final int f46541g = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty icon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGToolbarMenuItemView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final AppCompatImageView getIcon() {
        return (AppCompatImageView) this.icon.getValue(this, f46540f[0]);
    }

    private final TextView getTitle() {
        return (TextView) this.title.getValue(this, f46540f[1]);
    }

    private final void setContentDescription(String text) {
        m37212b(getIcon(), text, C9671R.string.accessibility_cont_desc_role_button);
    }

    private final void setIcon(Integer iconId) {
        if (iconId != null) {
            getIcon().setImageResource(iconId.intValue());
        }
        getIcon().setVisibility(iconId != null ? 0 : 8);
    }

    private final void setText(String text) {
        if (text != null) {
            getTitle().setText(text);
        }
        getTitle().setVisibility(text != null ? 0 : 8);
    }

    /* renamed from: b */
    public final void m37212b(@NotNull View view, String str, int i14) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        String string = view.getContext().getString(i14);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        view.setContentDescription(str + " " + string);
    }

    public final void setActionItem(@NotNull InterfaceViewOnClickListenerC81563b actionItem) {
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        setText(actionItem.getText());
        DrawableResource.ResIdHolder icon = actionItem.getIcon();
        setIcon(icon != null ? Integer.valueOf(icon.getId()) : null);
        setOnClickListener(actionItem);
        String accessibilityData = actionItem.getAccessibilityData();
        if (accessibilityData == null) {
            accessibilityData = actionItem.getText();
        }
        setContentDescription(accessibilityData);
    }

    public /* synthetic */ EGToolbarMenuItemView(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGToolbarMenuItemView(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        this.icon = KotterKnifeKt.bindView(this, C9494R.id.menu_item_icon);
        this.title = KotterKnifeKt.bindView(this, C9494R.id.menu_item_title);
        View.inflate(context, C9494R.layout.toolbar_menu_item, this);
    }
}
