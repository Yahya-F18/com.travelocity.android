package com.expediagroup.egds.components.core.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import gd3.EGDSIconSpotlightAttributes;
import ib3.C34003h;
import jb3.C36373b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59868b;

/* compiled from: EGDSIconSpotlightView.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR.\u0010$\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010-\u001a\u00020%2\u0006\u0010&\u001a\u00020%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSIconSpotlightView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lgd3/a;", C20314k.a.f69536h, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgd3/a;)V", "Lib3/h;", "d", "Lib3/h;", "binding", "e", "Landroid/widget/FrameLayout;", "spotlightBackground", "Landroidx/appcompat/widget/AppCompatImageView;", PhoneLaunchActivity.TAG, "Landroidx/appcompat/widget/AppCompatImageView;", IconElement.JSON_PROPERTY_ICON, "Lpc3/b;", "g", "Lpc3/b;", "theme", "", "value", "h", "Ljava/lang/Integer;", "getIconSrc", "()Ljava/lang/Integer;", "setIconSrc", "(Ljava/lang/Integer;)V", "iconSrc", "", "useBackground", "i", "Z", "getSpotlight", "()Z", "setSpotlight", "(Z)V", IconElement.JSON_PROPERTY_SPOTLIGHT, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes7.dex */
public final class EGDSIconSpotlightView extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C34003h binding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout spotlightBackground;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AppCompatImageView icon;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public EnumC59868b theme;

    /* renamed from: h, reason: from kotlin metadata */
    public Integer iconSrc;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean spotlight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSIconSpotlightView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C34003h c34003hM101169c = C34003h.m101169c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c34003hM101169c, "inflate(...)");
        this.binding = c34003hM101169c;
        FrameLayout root = c34003hM101169c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.spotlightBackground = root;
        AppCompatImageView egdsIconSpotlightIcon = c34003hM101169c.f129014b;
        Intrinsics.checkNotNullExpressionValue(egdsIconSpotlightIcon, "egdsIconSpotlightIcon");
        this.icon = egdsIconSpotlightIcon;
        this.theme = EnumC59868b.f237984f;
        this.spotlight = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSIconSpotlightView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C18376R.styleable.EGDSIconSpotlightView_icon);
        if (drawable != null) {
            c34003hM101169c.f129014b.setImageDrawable(drawable);
        }
        setSpotlight(typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSIconSpotlightView_spotlight, true));
        setContentDescription(typedArrayObtainStyledAttributes.getString(C18376R.styleable.EGDSIconSpotlightView_android_contentDescription));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final void m46603a(@NotNull EGDSIconSpotlightAttributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.theme = attributes.getTheme();
        setSpotlight(attributes.getSpotlight());
        setIconSrc(Integer.valueOf(attributes.getIcon()));
        setContentDescription(attributes.getContentDescription());
    }

    public final Integer getIconSrc() {
        return this.iconSrc;
    }

    public final boolean getSpotlight() {
        return this.spotlight;
    }

    public final void setIconSrc(Integer num) {
        if (num != null) {
            this.icon.setImageResource(num.intValue());
            C36373b c36373b = C36373b.f139656a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.icon.setImageTintList(ColorStateList.valueOf(c36373b.m108747a(context, this.theme.getTint())));
        }
    }

    public final void setSpotlight(boolean z14) {
        this.spotlight = z14;
        if (!z14) {
            this.spotlightBackground.setBackgroundTintList(null);
            return;
        }
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.spotlightBackground.setBackgroundTintList(ColorStateList.valueOf(c36373b.m108747a(context, this.theme.getBackground())));
    }
}
