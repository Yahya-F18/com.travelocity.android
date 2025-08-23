package com.expediagroup.egds.components.core.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ib3.C33996a;
import jb3.C36372a;
import jb3.C36373b;
import jb3.C36376e;
import jb3.C36379h;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p423m3.ViewTreeObserverOnPreDrawListenerC46062m0;
import sb3.EnumC68197v;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EGDSButtonColorStates;
import xb3.EGDSButtonDimens;
import xb3.EGDSButtonIconDimens;
import xb3.EGDSButtonLabelDimens;
import xb3.EGDSButtonSpacing;
import xb3.EGDSButtonSpacingDimens;
import xb3.EnumC82433c;
import xb3.EnumC82438h;

/* compiled from: EGDSButton.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010#\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\r2\b\b\u0001\u0010%\u001a\u00020\u000b2\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020)H\u0002¢\u0006\u0004\b2\u00100J\u001f\u00105\u001a\u00020\r2\u0006\u00104\u001a\u0002032\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\r2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J\u001b\u0010@\u001a\u00020\r2\n\b\u0001\u0010?\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010D\u001a\u00020\r2\u0006\u0010B\u001a\u0002032\u0006\u0010C\u001a\u00020!H\u0002¢\u0006\u0004\bD\u00106J\u0015\u0010E\u001a\u0004\u0018\u00010\u000b*\u00020)H\u0002¢\u0006\u0004\bE\u0010FJ\u001d\u0010I\u001a\u00020\r*\u00020\b2\b\u0010H\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010LR\u0014\u0010P\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010OR\u0014\u0010S\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010RR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010RR\u0014\u0010V\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010UR\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010XR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ZR\u0016\u0010\\\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010[R\u0016\u0010C\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010]R.\u0010c\u001a\u0004\u0018\u00010\u001c2\b\u0010^\u001a\u0004\u0018\u00010\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010_\u001a\u0004\b`\u0010\u001e\"\u0004\ba\u0010bR(\u0010g\u001a\u0004\u0018\u00010G2\b\u0010H\u001a\u0004\u0018\u00010G8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\b\u000e\u0010f¨\u0006h"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/ImageView;", "getIconImageView", "()Landroid/widget/ImageView;", "", "iconRes", "", "setIcon", "(I)V", "Lxb3/f;", "iconType", "setIconType", "(Lxb3/f;)V", "Lxb3/a;", C20314k.a.f69536h, "d", "(Lxb3/a;)V", "", "enabled", "setEnabled", "(Z)V", "", "getContentDescription", "()Ljava/lang/CharSequence;", "Lxb3/d;", "dimens", "Lxb3/k;", "type", PhoneLaunchActivity.TAG, "(Lxb3/d;Lxb3/k;)V", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "e", "(ILjava/lang/Integer;)V", "Lxb3/b;", "background", "isFloatingFullWidth", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxb3/b;Z)V", "textColors", "n", "(Lxb3/b;)V", "iconColors", "k", "Lxb3/j;", "spacing", "g", "(Lxb3/j;Lxb3/k;)V", "Lxb3/e;", "iconDimens", "l", "(Lxb3/e;)V", "Lxb3/g;", "labelDimens", "m", "(Lxb3/g;)V", "elevation", "i", "(Ljava/lang/Integer;)V", "outerSpacing", "buttonType", "h", "b", "(Lxb3/b;)Ljava/lang/Integer;", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "j", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;)V", "Lib3/a;", "Lib3/a;", "binding", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "buttonLabel", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "leadingIcon", "trailingIcon", "Landroid/widget/FrameLayout;", "container", "Lcom/expediagroup/egds/components/core/views/Scrim;", "Lcom/expediagroup/egds/components/core/views/Scrim;", "scrim", "Lxb3/f;", "Z", "isInverse", "Lxb3/k;", TextNodeElement.JSON_PROPERTY_TEXT, "Ljava/lang/CharSequence;", "getLabel", "setLabel", "(Ljava/lang/CharSequence;)V", PillElement.JSON_PROPERTY_LABEL, "getIcon", "()Landroid/graphics/drawable/Drawable;", "(Landroid/graphics/drawable/Drawable;)V", IconElement.JSON_PROPERTY_ICON, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSButton extends FrameLayout {

    /* renamed from: n */
    public static final int f58727n = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C33996a binding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView buttonLabel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AppCompatImageView leadingIcon;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AppCompatImageView trailingIcon;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout container;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Scrim scrim;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public AbstractC82436f iconType;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isInverse;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public AbstractC82441k buttonType;

    /* renamed from: m, reason: from kotlin metadata */
    public CharSequence label;

    /* compiled from: EGDSButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSButton$a */
    public /* synthetic */ class C18474a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f58738a;

        static {
            int[] iArr = new int[EnumC82433c.values().length];
            try {
                iArr[EnumC82433c.f340224f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC82433c.f340225g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f58738a = iArr;
        }
    }

    /* compiled from: View.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "run", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSButton$b */
    public static final class RunnableC18475b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ View f58739d;

        /* renamed from: e */
        public final /* synthetic */ Integer f58740e;

        /* renamed from: f */
        public final /* synthetic */ EGDSButton f58741f;

        /* renamed from: g */
        public final /* synthetic */ int f58742g;

        public RunnableC18475b(View view, Integer num, EGDSButton eGDSButton, int i14) {
            this.f58739d = view;
            this.f58740e = num;
            this.f58741f = eGDSButton;
            this.f58742g = i14;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iIntValue;
            Integer num = this.f58740e;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                ViewGroup.LayoutParams layoutParams = this.f58741f.getLayoutParams();
                iIntValue = (layoutParams != null ? Integer.valueOf(layoutParams.width) : null) != null ? this.f58741f.getLayoutParams().width : -2;
            }
            this.f58741f.container.setMinimumWidth(iIntValue);
            this.f58741f.container.setMinimumHeight(this.f58742g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSButton(@NotNull Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C33996a c33996aM101155b = C33996a.m101155b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c33996aM101155b, "inflate(...)");
        this.binding = c33996aM101155b;
        EGDSTextView egdsButtonLabel = c33996aM101155b.f128979e;
        Intrinsics.checkNotNullExpressionValue(egdsButtonLabel, "egdsButtonLabel");
        this.buttonLabel = egdsButtonLabel;
        AppCompatImageView egdsButtonIconLeading = c33996aM101155b.f128977c;
        Intrinsics.checkNotNullExpressionValue(egdsButtonIconLeading, "egdsButtonIconLeading");
        this.leadingIcon = egdsButtonIconLeading;
        AppCompatImageView egdsButtonIconTrailing = c33996aM101155b.f128978d;
        Intrinsics.checkNotNullExpressionValue(egdsButtonIconTrailing, "egdsButtonIconTrailing");
        this.trailingIcon = egdsButtonIconTrailing;
        FrameLayout egdsButtonContainer = c33996aM101155b.f128976b;
        Intrinsics.checkNotNullExpressionValue(egdsButtonContainer, "egdsButtonContainer");
        this.container = egdsButtonContainer;
        Scrim egdsButtonScrim = c33996aM101155b.f128980f;
        Intrinsics.checkNotNullExpressionValue(egdsButtonScrim, "egdsButtonScrim");
        this.scrim = egdsButtonScrim;
        this.iconType = AbstractC82436f.d.f340245d;
        this.buttonType = new AbstractC82441k.Primary(EnumC82438h.f340253g);
        setAddStatesFromChildren(true);
        setClickable(true);
        setFocusable(true);
        if (attributeSet == null) {
            m46576d(new EGDSButtonAttributes(this.buttonType, null, null, false, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null));
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSButton);
        String string = C36372a.f139655a.m108746a(typedArrayObtainStyledAttributes.getText(C18376R.styleable.EGDSButton_android_text)).toString();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C18376R.styleable.EGDSButton_icon, 0);
        AbstractC82436f abstractC82436fM260405a = AbstractC82436f.INSTANCE.m260405a(typedArrayObtainStyledAttributes.getInt(C18376R.styleable.EGDSButton_iconType, 0), Integer.valueOf(resourceId));
        boolean z14 = typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSButton_isActive, false);
        boolean z15 = typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSButton_isEnabled, true);
        m46576d(new EGDSButtonAttributes(AbstractC82441k.INSTANCE.m260427a(typedArrayObtainStyledAttributes.getInteger(C18376R.styleable.EGDSButton_buttonType, 0), EnumC82438h.INSTANCE.m260411a(typedArrayObtainStyledAttributes.getInteger(C18376R.styleable.EGDSButton_egdsButtonSize, 1), abstractC82436fM260405a instanceof AbstractC82436f.IconOnly), EnumC82433c.INSTANCE.m260392a(typedArrayObtainStyledAttributes.getInt(C18376R.styleable.EGDSButton_alignToContent, 0))), abstractC82436fM260405a, string, typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSButton_isInverse, false), z15, z14, null, 64, null));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final ImageView getIconImageView() {
        AbstractC82436f abstractC82436f = this.iconType;
        if (abstractC82436f instanceof AbstractC82436f.d) {
            return null;
        }
        if (abstractC82436f instanceof AbstractC82436f.Trailing) {
            return this.trailingIcon;
        }
        if (abstractC82436f instanceof AbstractC82436f.Leading ? true : abstractC82436f instanceof AbstractC82436f.IconOnly) {
            return this.leadingIcon;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public final Integer m46574b(EGDSButtonColorStates eGDSButtonColorStates) {
        return this.isInverse ? eGDSButtonColorStates.getInverse() : Integer.valueOf(eGDSButtonColorStates.getDefault());
    }

    /* renamed from: c */
    public final void m46575c(EGDSButtonColorStates background, boolean isFloatingFullWidth) {
        Integer numM46574b = m46574b(background);
        if (numM46574b != null) {
            int iIntValue = numM46574b.intValue();
            FrameLayout frameLayout = this.container;
            C36373b c36373b = C36373b.f139656a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            frameLayout.setBackground(c36373b.m108749c(context, iIntValue));
        }
        this.scrim.setVisibility(isFloatingFullWidth ? 0 : 8);
    }

    /* renamed from: d */
    public final void m46576d(@NotNull EGDSButtonAttributes attributes) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.buttonType = attributes.getButtonType();
        this.isInverse = attributes.getIsInverse();
        setLabel(attributes.getLabel());
        setActivated(attributes.getIsActive());
        setEnabled(attributes.getIsEnabled());
        AbstractC82441k buttonType = attributes.getButtonType();
        m46586n(buttonType.getLabelColors());
        m46575c(buttonType.getBackground(), buttonType instanceof AbstractC82441k.d);
        EGDSButtonDimens c82434dM260410b = buttonType.getSize().getDimens();
        m46578f(c82434dM260410b, buttonType);
        m46585m(c82434dM260410b.getLabelDimens());
        setIconType(attributes.getIconType());
        m46581i(c82434dM260410b.getElevation());
    }

    /* renamed from: e */
    public final void m46577e(int height, Integer width) throws Resources.NotFoundException {
        Integer numValueOf;
        int dimensionPixelSize = getResources().getDimensionPixelSize(height);
        if (width != null) {
            numValueOf = Integer.valueOf(getResources().getDimensionPixelSize(width.intValue()));
        } else {
            numValueOf = null;
        }
        ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(this, new RunnableC18475b(this, numValueOf, this, dimensionPixelSize));
    }

    /* renamed from: f */
    public final void m46578f(EGDSButtonDimens dimens, AbstractC82441k type) throws Resources.NotFoundException {
        EGDSButtonSpacingDimens outerSpacing;
        EGDSButtonSpacingDimens innerSpacing;
        m46577e(dimens.getHeight(), dimens.getWidth());
        Integer numM260399g = dimens.getTouchTargetSize();
        if (numM260399g != null) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(numM260399g.intValue());
            setMinimumHeight(dimensionPixelSize);
            setMinimumWidth(dimensionPixelSize);
        }
        Integer numM260393a = dimens.getCornerRadius();
        if (numM260393a != null) {
            int iIntValue = numM260393a.intValue();
            Drawable drawableMutate = this.container.getBackground().mutate();
            Intrinsics.m123813h(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) drawableMutate).setCornerRadius(getResources().getDimension(iIntValue));
        }
        EGDSButtonSpacing eGDSButtonSpacingM260398f = dimens.getSpacing();
        if (eGDSButtonSpacingM260398f != null && (innerSpacing = eGDSButtonSpacingM260398f.getInnerSpacing()) != null) {
            m46579g(innerSpacing, type);
        }
        EGDSButtonSpacing eGDSButtonSpacingM260398f2 = dimens.getSpacing();
        if (eGDSButtonSpacingM260398f2 == null || (outerSpacing = eGDSButtonSpacingM260398f2.getOuterSpacing()) == null) {
            return;
        }
        m46580h(outerSpacing, type);
    }

    /* renamed from: g */
    public final void m46579g(EGDSButtonSpacingDimens spacing, AbstractC82441k type) throws Resources.NotFoundException {
        boolean z14 = type instanceof AbstractC82441k.Tertiary;
        int dimensionPixelSize = getResources().getDimensionPixelSize((!z14 || spacing.getTertiaryOffset() == null) ? spacing.getHorizontal() : spacing.getTertiaryOffset().intValue());
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(spacing.getVertical());
        if (z14) {
            int i14 = C18474a.f58738a[((AbstractC82441k.Tertiary) type).getContentAlignment().ordinal()];
            if (i14 == 1) {
                setTranslationX(-dimensionPixelSize);
            } else if (i14 == 2) {
                setTranslationX(dimensionPixelSize);
            }
        }
        this.container.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        C37921a c37921aM113651c = C37921a.m113651c(getContext(), C18376R.string.accessibility_cont_desc_role_button_TEMPLATE);
        CharSequence contentDescription = super.getContentDescription();
        if (contentDescription == null && (contentDescription = this.label) == null) {
            contentDescription = "";
        }
        CharSequence charSequenceM113657b = c37921aM113651c.m113662l("button_label", contentDescription).m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "format(...)");
        return charSequenceM113657b;
    }

    public final Drawable getIcon() {
        ImageView iconImageView = getIconImageView();
        if (iconImageView != null) {
            return iconImageView.getDrawable();
        }
        return null;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    /* renamed from: h */
    public final void m46580h(EGDSButtonSpacingDimens outerSpacing, AbstractC82441k buttonType) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(outerSpacing.getHorizontal());
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(outerSpacing.getVertical());
        ViewGroup.LayoutParams layoutParams = this.container.getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (buttonType instanceof AbstractC82441k.d ? true : buttonType instanceof AbstractC82441k.b) {
            marginLayoutParams.setMargins(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        } else if (buttonType instanceof AbstractC82441k.c) {
            setPadding(getPaddingStart(), getPaddingTop(), dimensionPixelSize, dimensionPixelSize2);
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(C18376R.dimen.spacing__0x__half);
            marginLayoutParams.setMargins(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
        }
    }

    /* renamed from: i */
    public final void m46581i(Integer elevation) {
        if (elevation != null) {
            this.container.setElevation(getResources().getDimension(elevation.intValue()));
        } else {
            this.container.setElevation(0.0f);
        }
    }

    /* renamed from: j */
    public final void m46582j(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        imageView.setVisibility(drawable != null ? 0 : 8);
    }

    /* renamed from: k */
    public final void m46583k(EGDSButtonColorStates iconColors) {
        Integer numM46574b = m46574b(iconColors);
        if (numM46574b != null) {
            int iIntValue = numM46574b.intValue();
            ImageView iconImageView = getIconImageView();
            if (iconImageView == null) {
                return;
            }
            C36373b c36373b = C36373b.f139656a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iconImageView.setImageTintList(c36373b.m108748b(context, iIntValue));
        }
    }

    /* renamed from: l */
    public final void m46584l(EGDSButtonIconDimens iconDimens) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(iconDimens.getIconSize());
        ImageView iconImageView = getIconImageView();
        ViewGroup.LayoutParams layoutParams = iconImageView != null ? iconImageView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.height = dimensionPixelSize;
            marginLayoutParams.width = dimensionPixelSize;
            Integer iconSpacing = iconDimens.getIconSpacing();
            if (iconSpacing != null) {
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(iconSpacing.intValue());
                AbstractC82436f abstractC82436f = this.iconType;
                if (abstractC82436f instanceof AbstractC82436f.Leading) {
                    marginLayoutParams.setMarginEnd(dimensionPixelSize2);
                } else if (abstractC82436f instanceof AbstractC82436f.IconOnly) {
                    marginLayoutParams.setMargins(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
                } else if (abstractC82436f instanceof AbstractC82436f.Trailing) {
                    marginLayoutParams.setMarginStart(dimensionPixelSize2);
                }
            }
        }
    }

    /* renamed from: m */
    public final void m46585m(EGDSButtonLabelDimens labelDimens) throws Resources.NotFoundException {
        if (labelDimens == null) {
            this.buttonLabel.setVisibility(8);
            return;
        }
        EGDSTextView eGDSTextView = this.buttonLabel;
        C36376e c36376e = C36376e.f139663a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        eGDSTextView.setTextSize(c36376e.m108766a(resources, labelDimens.getFontSize()));
        this.buttonLabel.setLineHeight(getResources().getDimensionPixelSize(labelDimens.getLineHeight()));
        Integer labelStyle = labelDimens.getLabelStyle();
        if (labelStyle != null) {
            this.buttonLabel.setTextAppearance(labelStyle.intValue());
        }
        this.buttonLabel.setTypefaceByWeight(EnumC68197v.f272870g.ordinal());
    }

    /* renamed from: n */
    public final void m46586n(EGDSButtonColorStates textColors) {
        Integer numM46574b;
        if (textColors == null || (numM46574b = m46574b(textColors)) == null) {
            return;
        }
        int iIntValue = numM46574b.intValue();
        EGDSTextView eGDSTextView = this.buttonLabel;
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eGDSTextView.setTextColor(c36373b.m108748b(context, iIntValue));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setClickable(enabled);
        C36376e c36376e = C36376e.f139663a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        setAlpha(c36376e.m108768c(resources, enabled, C18376R.fraction.button__disabled__opacity));
    }

    public final void setIcon(Drawable drawable) {
        ImageView iconImageView = getIconImageView();
        if (iconImageView != null) {
            m46582j(iconImageView, drawable);
        }
        AbstractC82436f abstractC82436f = this.iconType;
        if (abstractC82436f instanceof AbstractC82436f.IconOnly) {
            C36379h.f139664a.m108780d(this.buttonLabel, null);
            return;
        }
        if (abstractC82436f instanceof AbstractC82436f.d) {
            this.leadingIcon.setVisibility(8);
            this.trailingIcon.setVisibility(8);
        } else if (abstractC82436f instanceof AbstractC82436f.Leading) {
            this.trailingIcon.setVisibility(8);
        } else if (abstractC82436f instanceof AbstractC82436f.Trailing) {
            this.leadingIcon.setVisibility(8);
        }
    }

    public final void setIconType(@NotNull AbstractC82436f iconType) throws Resources.NotFoundException {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        this.iconType = iconType;
        Integer drawable2 = iconType.getDrawable();
        if (drawable2 != null) {
            drawable = C0149a.getDrawable(getContext(), drawable2.intValue());
        } else {
            drawable = null;
        }
        setIcon(drawable);
        ImageView iconImageView = getIconImageView();
        if (iconImageView != null) {
            iconImageView.setContentDescription(iconType.getContentDescription());
        }
        m46583k(this.buttonType.getIconColors());
        m46584l(this.buttonType.getSize().getDimens().getIconDimens());
        ImageView iconImageView2 = getIconImageView();
        if (iconImageView2 != null) {
            C36379h.f139664a.m108779c(this.buttonLabel, iconImageView2);
        }
    }

    public final void setLabel(CharSequence charSequence) {
        this.label = charSequence;
        if (this.iconType instanceof AbstractC82436f.IconOnly) {
            charSequence = null;
        }
        C36379h.f139664a.m108780d(this.buttonLabel, charSequence);
    }

    public final void setIcon(int iconRes) {
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setIcon(c36373b.m108749c(context, iconRes));
    }
}
