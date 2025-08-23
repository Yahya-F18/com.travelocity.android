package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.egds.tokens.C18515R;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSScrimTitleSubtitle.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020$2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR(\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR(\u0010 \u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001c¨\u0006("}, m122960d2 = {"Lcom/expedia/android/design/component/UDSScrimTitleSubtitle;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "titleTextView", "Landroid/widget/TextView;", "getTitleTextView", "()Landroid/widget/TextView;", "titleTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "subtitleTextView", "getSubtitleTextView", "subtitleTextView$delegate", "secondSubtitleTextView", "getSecondSubtitleTextView", "secondSubtitleTextView$delegate", "value", "", "title", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", NotificationMessage.NOTIF_KEY_SUB_TITLE, "getSubtitle", "setSubtitle", "secondSubtitle", "getSecondSubtitle", "setSecondSubtitle", "setSubtitleContDesc", "", "contDesc", "", "bindAttributes", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSScrimTitleSubtitle extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSScrimTitleSubtitle.class, "titleTextView", "getTitleTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSScrimTitleSubtitle.class, "subtitleTextView", "getSubtitleTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSScrimTitleSubtitle.class, "secondSubtitleTextView", "getSecondSubtitleTextView()Landroid/widget/TextView;", 0))};

    @NotNull
    private final AttributeSet attrs;

    /* renamed from: secondSubtitleTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty secondSubtitleTextView;

    /* renamed from: subtitleTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subtitleTextView;

    /* renamed from: titleTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty titleTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSScrimTitleSubtitle(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        this.titleTextView = KotterKnifeKt.bindView(this, C9671R.id.scrim_title);
        this.subtitleTextView = KotterKnifeKt.bindView(this, C9671R.id.scrim_subtitle);
        this.secondSubtitleTextView = KotterKnifeKt.bindView(this, C9671R.id.scrim_second_subtitle);
        View.inflate(context, C9671R.layout.uds_scrim_title_subtitle, this);
        bindAttributes(context);
    }

    private final void bindAttributes(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.attrs, C9671R.styleable.UDSScrimTitleSubtitle);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getBoolean(C9671R.styleable.UDSScrimTitleSubtitle_useDisplayTitleStyle, false)) {
            getTitleTextView().setTextAppearance(C18515R.style.TextScrimBottomDisplayTitle);
        }
        TextViewExtensionsKt.setTextAndVisibility(getTitleTextView(), typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSScrimTitleSubtitle_title));
        TextViewExtensionsKt.setTextAndVisibility(getSubtitleTextView(), typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSScrimTitleSubtitle_subtitle));
        TextViewExtensionsKt.setTextAndVisibility(getSecondSubtitleTextView(), typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSScrimTitleSubtitle_secondSubtitle));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final TextView getSecondSubtitleTextView() {
        return (TextView) this.secondSubtitleTextView.getValue(this, $$delegatedProperties[2]);
    }

    private final TextView getSubtitleTextView() {
        return (TextView) this.subtitleTextView.getValue(this, $$delegatedProperties[1]);
    }

    private final TextView getTitleTextView() {
        return (TextView) this.titleTextView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final CharSequence getSecondSubtitle() {
        return getSecondSubtitleTextView().getText();
    }

    public final CharSequence getSubtitle() {
        return getSubtitleTextView().getText();
    }

    public final CharSequence getTitle() {
        return getTitleTextView().getText();
    }

    public final void setSecondSubtitle(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getSecondSubtitleTextView(), charSequence);
    }

    public final void setSubtitle(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getSubtitleTextView(), charSequence);
    }

    public final void setSubtitleContDesc(@NotNull String contDesc) {
        Intrinsics.checkNotNullParameter(contDesc, "contDesc");
        getSubtitleTextView().setContentDescription(contDesc);
    }

    public final void setTitle(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getTitleTextView(), charSequence);
    }
}
