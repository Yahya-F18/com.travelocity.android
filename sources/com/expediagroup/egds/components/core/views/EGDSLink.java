package com.expediagroup.egds.components.core.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSLink;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ib3.C34000e;
import io.ably.lib.transport.Defaults;
import jb3.C36372a;
import jb3.C36373b;
import jb3.C36376e;
import jb3.C36379h;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p423m3.ViewTreeObserverOnPreDrawListenerC46062m0;
import tc3.AbstractC72104h;
import tc3.EGDSLinkAttributes;
import tc3.EGDSLinkColorStates;
import tc3.EGDSLinkColors;
import tc3.EGDSLinkDimensions;
import tc3.EnumC72105i;
import tc3.EnumC72107k;

/* compiled from: EGDSLink.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\u001dJ\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b'\u0010!J\u001f\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u00020\n*\u00020,2\u0006\u0010-\u001a\u00020\"H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\u001dR\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R*\u0010A\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u0014R*\u0010F\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010@\u001a\u0004\bF\u0010B\"\u0004\bG\u0010\u0014R$\u0010L\u001a\u00020\u00152\u0006\u0010H\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010\u0017\"\u0004\bJ\u0010K¨\u0006M"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSLink;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ltc3/d;", C20314k.a.f69536h, "", "G", "(Ltc3/d;)V", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "enabled", "setEnabled", "(Z)V", "", "getContentDescription", "()Ljava/lang/CharSequence;", "Ltc3/f;", "color", "M", "(Ltc3/f;)V", "J", "()V", "Ltc3/h;", "iconType", "L", "(Ltc3/h;)V", "", OTUXParamsKeys.OT_UX_ICON_COLOR, "I", "(I)V", "E", "D", "Ltc3/g;", "dimensions", "N", "(Ltc3/g;Ltc3/h;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "iconSize", "K", "(Landroidx/appcompat/widget/AppCompatImageView;I)V", "C", "Lib3/e;", "s", "Lib3/e;", "binding", "t", "Landroidx/appcompat/widget/AppCompatImageView;", "leadingIcon", "u", "trailingIcon", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", Defaults.ABLY_VERSION_PARAM, "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "linkText", "inverse", "w", "Z", "isInverse", "()Z", "setInverse", "inline", "x", "isInline", "setInline", "value", "getText", "setText", "(Ljava/lang/CharSequence;)V", TextNodeElement.JSON_PROPERTY_TEXT, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSLink extends LinearLayoutCompat {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C34000e binding;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final AppCompatImageView leadingIcon;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final AppCompatImageView trailingIcon;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView linkText;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean isInverse;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isInline;

    /* compiled from: View.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "run", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSLink$a */
    public static final class RunnableC18485a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ View f58798d;

        /* renamed from: e */
        public final /* synthetic */ EGDSLink f58799e;

        public RunnableC18485a(View view, EGDSLink eGDSLink) {
            this.f58798d = view;
            this.f58799e = eGDSLink;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f58799e.linkText.getLineCount() > 1) {
                this.f58799e.setVerticalGravity(48);
            } else {
                this.f58799e.setVerticalGravity(16);
            }
        }
    }

    public /* synthetic */ EGDSLink(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    /* renamed from: F */
    public static final void m46631F(View.OnClickListener clickListener, EGDSLink this$0, View view) {
        Intrinsics.checkNotNullParameter(clickListener, "$clickListener");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        clickListener.onClick(this$0);
        this$0.m46639J();
    }

    /* renamed from: H */
    public static final void m46632H(EGDSLink this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m46639J();
    }

    /* renamed from: C */
    public final void m46634C() {
        ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(this, new RunnableC18485a(this, this));
    }

    /* renamed from: D */
    public final void m46635D(AbstractC72104h iconType) {
        AppCompatImageView appCompatImageView = iconType instanceof AbstractC72104h.b ? this.leadingIcon : iconType instanceof AbstractC72104h.d ? this.trailingIcon : null;
        if (appCompatImageView != null) {
            C36379h.f139664a.m108779c(this.linkText, appCompatImageView);
        }
    }

    /* renamed from: E */
    public final void m46636E() {
        this.trailingIcon.setVisibility(8);
        this.leadingIcon.setVisibility(8);
    }

    /* renamed from: G */
    public final void m46637G(@NotNull EGDSLinkAttributes attributes) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        EGDSLinkDimensions dimensions = attributes.getLinkSize().getDimensions();
        EGDSTextView eGDSTextView = this.linkText;
        C36376e c36376e = C36376e.f139663a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        eGDSTextView.setTextSize(c36376e.m108766a(resources, dimensions.getFontSize()));
        this.linkText.setLineHeight(getResources().getDimensionPixelSize(dimensions.getLineHeight()));
        m46643N(dimensions, attributes.getIconType());
        m46641L(attributes.getIconType());
        setInline(attributes.getIsInline());
        setInverse(attributes.getIsInverse());
        setText(attributes.getLinkText());
        m46635D(attributes.getIconType());
        setOnClickListener(new View.OnClickListener() { // from class: rd3.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EGDSLink.m46632H(this.f255515d, view);
            }
        });
    }

    /* renamed from: I */
    public final void m46638I(int iconColor) {
        this.leadingIcon.setImageTintList(ColorStateList.valueOf(iconColor));
        this.trailingIcon.setImageTintList(ColorStateList.valueOf(iconColor));
    }

    /* renamed from: J */
    public final void m46639J() {
        EGDSLinkColors visitedColors;
        if (this.isInverse || (visitedColors = EnumC72107k.f289116e.getColors().getVisitedColors()) == null) {
            return;
        }
        EGDSTextView eGDSTextView = this.linkText;
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eGDSTextView.setTextColor(c36373b.m108747a(context, visitedColors.getTextColor()));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        m46638I(c36373b.m108747a(context2, visitedColors.getIconColor()));
    }

    /* renamed from: K */
    public final void m46640K(AppCompatImageView appCompatImageView, int i14) {
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        layoutParams.height = i14;
        layoutParams.width = i14;
    }

    /* renamed from: L */
    public final void m46641L(AbstractC72104h iconType) {
        if (iconType instanceof AbstractC72104h.b) {
            this.leadingIcon.setVisibility(0);
            this.trailingIcon.setVisibility(8);
            this.leadingIcon.setImageResource(((AbstractC72104h.b) iconType).getResource());
        } else if (iconType instanceof AbstractC72104h.d) {
            this.trailingIcon.setVisibility(0);
            this.leadingIcon.setVisibility(8);
            this.trailingIcon.setImageResource(((AbstractC72104h.d) iconType).getResource());
        } else if (iconType instanceof AbstractC72104h.c) {
            m46636E();
        }
    }

    /* renamed from: M */
    public final void m46642M(EGDSLinkColors color) {
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iM108747a = c36373b.m108747a(context, color.getIconColor());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iM108747a2 = c36373b.m108747a(context2, color.getTextColor());
        m46638I(iM108747a);
        this.linkText.setTextColor(iM108747a2);
    }

    /* renamed from: N */
    public final void m46643N(EGDSLinkDimensions dimensions, AbstractC72104h iconType) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(dimensions.getIconSize());
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(dimensions.getIconSpacing());
        m46640K(this.leadingIcon, dimensionPixelSize);
        m46640K(this.trailingIcon, dimensionPixelSize);
        if (iconType instanceof AbstractC72104h.b) {
            EGDSTextView eGDSTextView = this.linkText;
            eGDSTextView.setPadding(dimensionPixelSize2, eGDSTextView.getPaddingTop(), 0, eGDSTextView.getPaddingBottom());
        } else if (iconType instanceof AbstractC72104h.d) {
            EGDSTextView eGDSTextView2 = this.linkText;
            eGDSTextView2.setPadding(0, eGDSTextView2.getPaddingTop(), dimensionPixelSize2, eGDSTextView2.getPaddingBottom());
        } else if (iconType instanceof AbstractC72104h.c) {
            EGDSTextView eGDSTextView3 = this.linkText;
            eGDSTextView3.setPadding(0, eGDSTextView3.getPaddingTop(), 0, eGDSTextView3.getPaddingBottom());
        }
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        C37921a c37921aM113651c = C37921a.m113651c(getContext(), C18376R.string.accessibility_cont_desc_role_link_TEMPLATE);
        CharSequence contentDescription = super.getContentDescription();
        if (contentDescription == null) {
            contentDescription = getText();
        }
        CharSequence charSequenceM113657b = c37921aM113651c.m113662l("link_text", contentDescription).m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "format(...)");
        return charSequenceM113657b;
    }

    @NotNull
    public final CharSequence getText() {
        CharSequence text = this.linkText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        C36376e c36376e = C36376e.f139663a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        setAlpha(c36376e.m108768c(resources, enabled, C18376R.fraction.link__disabled__opacity));
    }

    public final void setInline(boolean z14) {
        this.isInline = z14;
        EGDSLinkColorStates colors = (this.isInverse ? EnumC72107k.f289117f : EnumC72107k.f289116e).getColors();
        if (!z14) {
            this.linkText.setAutoLinkMask(0);
            m46642M(colors.getDefaultColors());
            return;
        }
        m46636E();
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iM108747a = c36373b.m108747a(context, colors.getDefaultColors().getInlineTextColor());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iM108747a2 = c36373b.m108747a(context2, colors.getDefaultColors().getTextColor());
        this.linkText.setTextColor(iM108747a);
        this.linkText.setLinkTextColor(iM108747a2);
        this.linkText.setAutoLinkMask(15);
    }

    public final void setInverse(boolean z14) {
        this.isInverse = z14;
        m46642M((z14 ? EnumC72107k.f289117f : EnumC72107k.f289116e).getColors().getDefaultColors());
        if (!z14 || this.isInline) {
            this.linkText.setPaintFlags(0);
        } else {
            EGDSTextView eGDSTextView = this.linkText;
            eGDSTextView.setPaintFlags(eGDSTextView.getPaintFlags() | 8);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(final View.OnClickListener listener) {
        super.setOnClickListener(listener != null ? new View.OnClickListener() { // from class: rd3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EGDSLink.m46631F(listener, this, view);
            }
        } : null);
    }

    public final void setText(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.linkText.setText(value);
        m46634C();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSLink(@NotNull Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C34000e c34000eM101163b = C34000e.m101163b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c34000eM101163b, "inflate(...)");
        this.binding = c34000eM101163b;
        AppCompatImageView egdsLinkLeadingIcon = c34000eM101163b.f129000b;
        Intrinsics.checkNotNullExpressionValue(egdsLinkLeadingIcon, "egdsLinkLeadingIcon");
        this.leadingIcon = egdsLinkLeadingIcon;
        AppCompatImageView egdsLinkTrailingIcon = c34000eM101163b.f129002d;
        Intrinsics.checkNotNullExpressionValue(egdsLinkTrailingIcon, "egdsLinkTrailingIcon");
        this.trailingIcon = egdsLinkTrailingIcon;
        EGDSTextView egdsLinkText = c34000eM101163b.f129001c;
        Intrinsics.checkNotNullExpressionValue(egdsLinkText, "egdsLinkText");
        this.linkText = egdsLinkText;
        setAddStatesFromChildren(true);
        setClickable(true);
        setOrientation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSLink);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z14 = typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSLink_isInverse, false);
        CharSequence charSequenceM108746a = C36372a.f139655a.m108746a(typedArrayObtainStyledAttributes.getText(C18376R.styleable.EGDSLink_android_text));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C18376R.styleable.EGDSLink_android_src, 0);
        m46637G(new EGDSLinkAttributes(charSequenceM108746a, EnumC72105i.INSTANCE.m224998a(typedArrayObtainStyledAttributes.getInt(C18376R.styleable.EGDSLink_linkSize, 1)), AbstractC72104h.INSTANCE.m224990a(typedArrayObtainStyledAttributes.getInt(C18376R.styleable.EGDSLink_iconType, 0), Integer.valueOf(resourceId)), false, z14, typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSLink_isInline, false), 8, null));
        typedArrayObtainStyledAttributes.recycle();
    }
}
