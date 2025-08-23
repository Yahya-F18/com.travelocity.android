package com.p063eg.android.p064ui.components;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.UDSBadge;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import dk0.C22224d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSBadge.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\n\b\u0016\u0018\u0000 G2\u00020\u0001:\u0002HIB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\b2\b\b\u0001\u0010\"\u001a\u00020\u0018¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0018¢\u0006\u0004\b'\u0010$J\u0017\u0010)\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b)\u0010(J\u0015\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\b2\b\b\u0001\u0010.\u001a\u00020\u0018¢\u0006\u0004\b/\u0010$R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010F\u001a\u00020@2\u0006\u0010A\u001a\u00020@8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006J"}, m122960d2 = {"Lcom/eg/android/ui/components/UDSBadge;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "bindViewAttributes", "()V", "Landroid/content/res/TypedArray;", C20314k.a.f69536h, "setStyleFromAttributes", "(Landroid/content/res/TypedArray;)V", "setTextStyleForSize", "updateMarginsAndPadding", "updateBadgeMarginAndPaddingForTextAndIcon", "Lcom/eg/android/ui/components/UDSBadge$a;", "getSizeParams", "()Lcom/eg/android/ui/components/UDSBadge$a;", "updateBadgeMarginAndPaddingForTextOnly", "updateBadgeMarginAndPaddingForIconOnly", "updateBadgeLayoutForIndicator", "", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "verticalPadding", "updateContainerPadding", "(II)V", "updateIconMargin", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "setIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "resId", "setIconResource", "(I)V", "Landroid/content/res/ColorStateList;", "color", "setTextColor", "(Landroid/content/res/ColorStateList;)V", "setIconColor", "", "isVisible", "setIndicatorVisibility", "(Z)V", "style", "updateStyle", "Landroid/util/AttributeSet;", "Ldk0/d;", "binding", "Ldk0/d;", "Lcom/eg/android/ui/components/TextView;", "udsBadgeText", "Lcom/eg/android/ui/components/TextView;", "Landroid/widget/ImageView;", "udsBadgeIcon", "Landroid/widget/ImageView;", "udsBadgeDot", "Landroid/widget/FrameLayout;", "udsBadgeIconDotContainer", "Landroid/widget/FrameLayout;", "badgeSize", "I", "", "value", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", TextNodeElement.JSON_PROPERTY_TEXT, "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes17.dex */
public class UDSBadge extends LinearLayout {
    private static final int BADGE_SIZE_INDICATOR = 3;
    private static final int BADGE_SIZE_LARGE = 0;
    private static final int BADGE_SIZE_NOTIFICATION = 2;

    @NotNull
    private static final Map<Integer, C8880a> BADGE_SIZE_PARAMS_MAP;
    private static final int BADGE_SIZE_SMALL = 1;
    private final AttributeSet attrs;
    private int badgeSize;

    @NotNull
    private final C22224d binding;

    @NotNull
    private final ImageView udsBadgeDot;

    @NotNull
    private final ImageView udsBadgeIcon;

    @NotNull
    private final FrameLayout udsBadgeIconDotContainer;

    @NotNull
    private final TextView udsBadgeText;

    /* compiled from: UDSBadge.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, m122960d2 = {"Lcom/eg/android/ui/components/UDSBadge$a;", "", "", "horizontalPaddingRes", "verticalPaddingRes", "minHeightRes", "minWidthRes", "textAppearanceRes", "<init>", "(IIIII)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.UDSBadge$a */
    public static final class C8880a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int horizontalPaddingRes;

        /* renamed from: b, reason: from kotlin metadata */
        public final int verticalPaddingRes;

        /* renamed from: c, reason: from kotlin metadata */
        public final int minHeightRes;

        /* renamed from: d, reason: from kotlin metadata */
        public final int minWidthRes;

        /* renamed from: e, reason: from kotlin metadata */
        public final int textAppearanceRes;

        public C8880a(int i14, int i15, int i16, int i17, int i18) {
            this.horizontalPaddingRes = i14;
            this.verticalPaddingRes = i15;
            this.minHeightRes = i16;
            this.minWidthRes = i17;
            this.textAppearanceRes = i18;
        }

        /* renamed from: a, reason: from getter */
        public final int getHorizontalPaddingRes() {
            return this.horizontalPaddingRes;
        }

        /* renamed from: b, reason: from getter */
        public final int getMinHeightRes() {
            return this.minHeightRes;
        }

        /* renamed from: c, reason: from getter */
        public final int getMinWidthRes() {
            return this.minWidthRes;
        }

        /* renamed from: d, reason: from getter */
        public final int getTextAppearanceRes() {
            return this.textAppearanceRes;
        }

        /* renamed from: e, reason: from getter */
        public final int getVerticalPaddingRes() {
            return this.verticalPaddingRes;
        }
    }

    static {
        int i14 = C8877R.dimen.badge__spacing_inner_horiz;
        int i15 = C8877R.dimen.badge__large__spacing_inner_vert;
        int i16 = C8877R.dimen.badge__large__sizing;
        Pair pairM122991a = TuplesKt.m122991a(0, new C8880a(i14, i15, i16, i16, C8877R.style.TextBadgeLarge));
        int i17 = C8877R.dimen.badge__spacing_inner_horiz;
        int i18 = C8877R.dimen.badge__small__spacing_inner_vert;
        int i19 = C8877R.dimen.badge__small__sizing;
        Pair pairM122991a2 = TuplesKt.m122991a(1, new C8880a(i17, i18, i19, i19, C8877R.style.TextBadgeSmall));
        int i24 = C8877R.dimen.badge__notification__spacing_inner_horiz;
        int i25 = C8877R.dimen.badge__notification__spacing_inner_vert;
        int i26 = C8877R.dimen.badge__small__sizing;
        Pair pairM122991a3 = TuplesKt.m122991a(2, new C8880a(i24, i25, i26, i26, C8877R.style.TextBadgeNotification1));
        int i27 = C8877R.dimen.spacing__0x;
        int i28 = C8877R.dimen.badge__large__sizing;
        BADGE_SIZE_PARAMS_MAP = C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a(3, new C8880a(i27, i27, i28, i28, C8877R.style.TextBadgeNotification1)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSBadge(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        C22224d c22224dM65067b = C22224d.m65067b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c22224dM65067b, "inflate(LayoutInflater.from(context), this)");
        this.binding = c22224dM65067b;
        TextView textView = c22224dM65067b.f76814e;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.udsBadgeText");
        this.udsBadgeText = textView;
        ImageView imageView = c22224dM65067b.f76812c;
        Intrinsics.checkNotNullExpressionValue(imageView, "binding.udsBadgeIcon");
        this.udsBadgeIcon = imageView;
        ImageView imageView2 = c22224dM65067b.f76811b;
        Intrinsics.checkNotNullExpressionValue(imageView2, "binding.udsBadgeDot");
        this.udsBadgeDot = imageView2;
        FrameLayout frameLayout = c22224dM65067b.f76813d;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "binding.udsBadgeIconDotContainer");
        this.udsBadgeIconDotContainer = frameLayout;
        bindViewAttributes();
        setHorizontalGravity(17);
    }

    private final void bindViewAttributes() {
        TypedArray attributes = getContext().obtainStyledAttributes(this.attrs, C8877R.styleable.UDSBadge);
        Intrinsics.checkNotNullExpressionValue(attributes, "attributes");
        setStyleFromAttributes(attributes);
        CharSequence text = attributes.getText(C8877R.styleable.UDSBadge_text);
        if (text == null) {
            text = "";
        }
        setText(text);
        attributes.recycle();
    }

    private final C8880a getSizeParams() {
        Map<Integer, C8880a> map = BADGE_SIZE_PARAMS_MAP;
        C8880a c8880a = map.get(Integer.valueOf(this.badgeSize));
        if (c8880a != null) {
            return c8880a;
        }
        C8880a c8880a2 = map.get(0);
        if (c8880a2 != null) {
            return c8880a2;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setIndicatorVisibility$lambda-0, reason: not valid java name */
    public static final void m279810setIndicatorVisibility$lambda0(UDSBadge this$0, boolean z14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.udsBadgeDot.setVisibility(z14 ? 0 : 8);
    }

    private final void setStyleFromAttributes(TypedArray attributes) {
        this.badgeSize = attributes.getInt(C8877R.styleable.UDSBadge_badgeSize, 0);
        setTextStyleForSize();
        setMinimumHeight(getResources().getDimensionPixelSize(getSizeParams().getMinHeightRes()));
        setMinimumWidth(getResources().getDimensionPixelSize(getSizeParams().getMinWidthRes()));
        ColorStateList colorStateList = attributes.getColorStateList(C8877R.styleable.UDSBadge_textColor);
        if (colorStateList != null) {
            setTextColor(colorStateList);
            setIconColor(colorStateList);
        }
        setIconDrawable(attributes.getDrawable(C8877R.styleable.UDSBadge_drawable));
        setIndicatorVisibility(attributes.getBoolean(C8877R.styleable.UDSBadge_isIndicatorVisible, false));
    }

    private final void setTextStyleForSize() {
        this.udsBadgeText.setTextAppearance(getSizeParams().getTextAppearanceRes());
    }

    private final void updateBadgeLayoutForIndicator() {
        if (this.badgeSize == 3) {
            post(new Runnable() { // from class: ck0.d
                @Override // java.lang.Runnable
                public final void run() {
                    UDSBadge.m279811updateBadgeLayoutForIndicator$lambda8(this.f42644d);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: updateBadgeLayoutForIndicator$lambda-8, reason: not valid java name */
    public static final void m279811updateBadgeLayoutForIndicator$lambda8(UDSBadge this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C8880a sizeParams = this$0.getSizeParams();
        ViewGroup.LayoutParams layoutParams = this$0.udsBadgeIconDotContainer.getLayoutParams();
        layoutParams.height = this$0.getResources().getDimensionPixelSize(C8877R.dimen.sizing__7x);
        layoutParams.width = this$0.getResources().getDimensionPixelSize(C8877R.dimen.sizing__7x);
        ImageView imageView = this$0.udsBadgeIcon;
        imageView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        layoutParams2.height = imageView.getResources().getDimensionPixelSize(sizeParams.getMinHeightRes());
        layoutParams2.width = imageView.getResources().getDimensionPixelSize(sizeParams.getMinWidthRes());
    }

    private final void updateBadgeMarginAndPaddingForIconOnly() {
        post(new Runnable() { // from class: ck0.b
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                UDSBadge.m279812updateBadgeMarginAndPaddingForIconOnly$lambda4(this.f42642d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: updateBadgeMarginAndPaddingForIconOnly$lambda-4, reason: not valid java name */
    public static final void m279812updateBadgeMarginAndPaddingForIconOnly$lambda4(UDSBadge this$0) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int dimensionPixelSize = this$0.getResources().getDimensionPixelSize(this$0.getSizeParams().getVerticalPaddingRes());
        this$0.updateContainerPadding(dimensionPixelSize, dimensionPixelSize);
        this$0.updateIconMargin();
    }

    private final void updateBadgeMarginAndPaddingForTextAndIcon() {
        post(new Runnable() { // from class: ck0.c
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                UDSBadge.m279813updateBadgeMarginAndPaddingForTextAndIcon$lambda2(this.f42643d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: updateBadgeMarginAndPaddingForTextAndIcon$lambda-2, reason: not valid java name */
    public static final void m279813updateBadgeMarginAndPaddingForTextAndIcon$lambda2(UDSBadge this$0) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C8880a sizeParams = this$0.getSizeParams();
        this$0.updateContainerPadding(this$0.getResources().getDimensionPixelSize(sizeParams.getHorizontalPaddingRes()), this$0.getResources().getDimensionPixelSize(sizeParams.getVerticalPaddingRes()));
        this$0.updateIconMargin();
    }

    private final void updateBadgeMarginAndPaddingForTextOnly() {
        post(new Runnable() { // from class: ck0.a
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                UDSBadge.m279814updateBadgeMarginAndPaddingForTextOnly$lambda3(this.f42641d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: updateBadgeMarginAndPaddingForTextOnly$lambda-3, reason: not valid java name */
    public static final void m279814updateBadgeMarginAndPaddingForTextOnly$lambda3(UDSBadge this$0) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C8880a sizeParams = this$0.getSizeParams();
        this$0.updateContainerPadding(this$0.getResources().getDimensionPixelSize(sizeParams.getHorizontalPaddingRes()), this$0.getResources().getDimensionPixelSize(sizeParams.getVerticalPaddingRes()));
        this$0.updateIconMargin();
    }

    private final void updateContainerPadding(int horizontalPadding, int verticalPadding) {
        setPadding(horizontalPadding, verticalPadding, horizontalPadding, verticalPadding);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateIconMargin() {
        /*
            r2 = this;
            android.widget.ImageView r0 = r2.udsBadgeIcon
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            if (r0 == 0) goto L25
            com.eg.android.ui.components.TextView r0 = r2.udsBadgeText
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r1 = "udsBadgeText.text"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = kotlin.text.StringsKt.m130339n0(r0)
            if (r0 != 0) goto L25
            android.content.res.Resources r0 = r2.getResources()
            int r1 = com.p063eg.android.p064ui.components.C8877R.dimen.badge__text__spacing_inner_left
            int r0 = r0.getDimensionPixelSize(r1)
            goto L26
        L25:
            r0 = 0
        L26:
            android.widget.ImageView r1 = r2.udsBadgeIcon
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            if (r1 == 0) goto L38
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r1.rightMargin = r0
            android.widget.ImageView r2 = r2.udsBadgeIcon
            r2.setLayoutParams(r1)
            return
        L38:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.android.p064ui.components.UDSBadge.updateIconMargin():void");
    }

    private final void updateMarginsAndPadding() {
        CharSequence text = this.udsBadgeText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "udsBadgeText.text");
        if (!StringsKt.m130339n0(text) && this.udsBadgeIcon.getDrawable() != null) {
            updateBadgeMarginAndPaddingForTextAndIcon();
            return;
        }
        CharSequence text2 = this.udsBadgeText.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "udsBadgeText.text");
        if (StringsKt.m130339n0(text2)) {
            updateBadgeMarginAndPaddingForIconOnly();
        } else {
            updateBadgeMarginAndPaddingForTextOnly();
        }
    }

    @NotNull
    public final CharSequence getText() {
        CharSequence text = this.udsBadgeText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "udsBadgeText.text");
        return text;
    }

    public final void setIconColor(ColorStateList color) {
        this.udsBadgeIcon.setImageTintList(color);
    }

    public final void setIconDrawable(Drawable drawable) {
        this.udsBadgeIcon.setImageDrawable(drawable);
        this.udsBadgeIcon.setVisibility(drawable != null ? 0 : 8);
        updateMarginsAndPadding();
        updateBadgeLayoutForIndicator();
    }

    public final void setIconResource(int resId) {
        this.udsBadgeIcon.setImageResource(resId);
        this.udsBadgeIcon.setVisibility(0);
        updateMarginsAndPadding();
        updateBadgeLayoutForIndicator();
    }

    public final void setIndicatorVisibility(final boolean isVisible) {
        post(new Runnable() { // from class: ck0.e
            @Override // java.lang.Runnable
            public final void run() {
                UDSBadge.m279810setIndicatorVisibility$lambda0(this.f42645d, isVisible);
            }
        });
    }

    public final void setText(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.udsBadgeText.setText(value);
        updateMarginsAndPadding();
    }

    public final void setTextColor(@NotNull ColorStateList color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.udsBadgeText.setTextColor(color);
    }

    public final void updateStyle(int style) throws Resources.NotFoundException {
        TypedArray attributes = getContext().obtainStyledAttributes(style, C8877R.styleable.UDSBadge);
        setBackground(attributes.getDrawable(C8877R.styleable.UDSBadge_android_background));
        Intrinsics.checkNotNullExpressionValue(attributes, "attributes");
        setStyleFromAttributes(attributes);
        attributes.recycle();
    }

    public final void setTextColor(int color) {
        this.udsBadgeText.setTextColor(color);
    }
}
