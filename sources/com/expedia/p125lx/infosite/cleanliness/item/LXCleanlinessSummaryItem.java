package com.expedia.p125lx.infosite.cleanliness.item;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCleanlinessSummaryItem.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/lx/infosite/cleanliness/item/LXCleanlinessSummaryItem;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "itemIconImageView", "Landroid/widget/ImageView;", "getItemIconImageView", "()Landroid/widget/ImageView;", "itemIconImageView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "itemTextView", "Lcom/eg/android/ui/components/TextView;", "getItemTextView", "()Lcom/eg/android/ui/components/TextView;", "itemTextView$delegate", "setIcon", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "", "setText", TextNodeElement.JSON_PROPERTY_TEXT, "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXCleanlinessSummaryItem extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXCleanlinessSummaryItem.class, "itemIconImageView", "getItemIconImageView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXCleanlinessSummaryItem.class, "itemTextView", "getItemTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: itemIconImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty itemIconImageView;

    /* renamed from: itemTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty itemTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXCleanlinessSummaryItem(@NotNull Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.itemIconImageView = KotterKnifeKt.bindView(this, C16007R.id.item_icon);
        this.itemTextView = KotterKnifeKt.bindView(this, C16007R.id.item_name);
        View.inflate(context, C16007R.layout.lx_cleanliness_summary_item_layout, this);
    }

    private final ImageView getItemIconImageView() {
        return (ImageView) this.itemIconImageView.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getItemTextView() {
        return (TextView) this.itemTextView.getValue(this, $$delegatedProperties[1]);
    }

    public final void setIcon(int iconId) {
        getItemIconImageView().setImageResource(iconId);
    }

    public final void setText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getItemTextView().setText(text);
    }
}
