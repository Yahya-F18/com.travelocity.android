package com.expediagroup.egds.components.core.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSCheckboxView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.material.card.MaterialCardView;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ib3.C33997b;
import java.util.ArrayList;
import java.util.List;
import jb3.C36372a;
import jb3.C36373b;
import jb3.C36376e;
import jb3.C36379h;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rb3.InterfaceC64033a;
import sb3.EGDSCheckboxAttributes;

/* compiled from: EGDSCheckboxView.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0007J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u000eJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u001dJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\fJ\u000f\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00103R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00103R\u0014\u00106\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00103R\u0014\u00107\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00103R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00108R.\u0010?\u001a\u0004\u0018\u00010\"2\b\u0010:\u001a\u0004\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010;\u001a\u0004\b<\u0010$\"\u0004\b=\u0010>R$\u0010B\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b@\u00108\"\u0004\bA\u0010\fR*\u0010F\u001a\u00020\b2\u0006\u0010C\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00108\u001a\u0004\b)\u0010\u001d\"\u0004\bE\u0010\fR$\u0010N\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010R\u001a\u00020\"2\u0006\u0010O\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010$\"\u0004\bQ\u0010>R(\u0010U\u001a\u0004\u0018\u00010\"2\b\u0010O\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010$\"\u0004\bT\u0010>R(\u0010X\u001a\u0004\u0018\u00010\"2\b\u0010O\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010$\"\u0004\bW\u0010>R(\u0010[\u001a\u0004\u0018\u00010\"2\b\u0010O\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u0010$\"\u0004\bZ\u0010>¨\u0006\\"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSCheckboxView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isSelected", "", "m", "(Z)V", "l", "()V", "k", PhoneLaunchActivity.TAG, "g", "j", "h", "", "d", "(Z)Ljava/lang/String;", "Lsb3/g;", C20314k.a.f69536h, "i", "(Lsb3/g;)V", "toggle", "isEnabled", "()Z", "enabled", "setEnabled", "selected", "setSelected", "", "getContentDescription", "()Ljava/lang/CharSequence;", "Lib3/b;", "Lib3/b;", "binding", "Landroidx/appcompat/widget/AppCompatImageView;", "e", "Landroidx/appcompat/widget/AppCompatImageView;", "check", "Lcom/google/android/material/card/MaterialCardView;", "Lcom/google/android/material/card/MaterialCardView;", "checkboxBackground", "Landroid/view/View;", "Landroid/view/View;", "touchTarget", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "checkboxLabel", "checkboxSuffix", "checkboxError", "checkboxDescription", "Z", "_indeterminate", "value", "Ljava/lang/CharSequence;", "getGroupHeading", "setGroupHeading", "(Ljava/lang/CharSequence;)V", "groupHeading", "n", "setGrouped", "isGrouped", "indeterminate", "o", "setIndeterminate", "isIndeterminate", "Lrb3/a;", "p", "Lrb3/a;", "getClickListener", "()Lrb3/a;", "setClickListener", "(Lrb3/a;)V", "clickListener", TextNodeElement.JSON_PROPERTY_TEXT, "getLabel", "setLabel", PillElement.JSON_PROPERTY_LABEL, "getError", "setError", "error", "getSuffix", "setSuffix", "suffix", "getDescription", "setDescription", "description", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSCheckboxView extends ConstraintLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C33997b binding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AppCompatImageView check;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final MaterialCardView checkboxBackground;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final View touchTarget;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView checkboxLabel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView checkboxSuffix;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView checkboxError;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView checkboxDescription;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean _indeterminate;

    /* renamed from: m, reason: from kotlin metadata */
    public CharSequence groupHeading;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isGrouped;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean isIndeterminate;

    /* renamed from: p, reason: from kotlin metadata */
    public InterfaceC64033a clickListener;

    public /* synthetic */ EGDSCheckboxView(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    /* renamed from: c */
    public static final void m46590c(EGDSCheckboxView this$0, View view) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toggle();
    }

    private final void setGrouped(boolean z14) {
        this.isGrouped = z14;
        this.checkboxError.setVisibility(8);
    }

    /* renamed from: d */
    public final String m46591d(boolean isSelected) {
        int i14 = get_indeterminate() ? C18376R.string.checkbox_indeterminate_TEMPLATE : isSelected ? C18376R.string.checkbox_checked_TEMPLATE : C18376R.string.checkbox_not_checked_TEMPLATE;
        C36372a c36372a = C36372a.f139655a;
        List listM123530q = C41063f.m123530q(c36372a.m108746a(this.groupHeading), getLabel(), c36372a.m108746a(getSuffix()), c36372a.m108746a(getDescription()), c36372a.m108746a(getError()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM123530q) {
            if (((CharSequence) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return C37921a.m113651c(getContext(), i14).m113662l("labels", CollectionsKt.m123302E0(arrayList, " ", null, null, 0, null, null, 62, null)).m113657b().toString();
    }

    /* renamed from: e, reason: from getter */
    public final boolean get_indeterminate() {
        return this._indeterminate;
    }

    /* renamed from: f */
    public final void m46593f() {
        MaterialCardView materialCardView = this.checkboxBackground;
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        materialCardView.setBackgroundTintList(c36373b.m108748b(context, C18376R.color.egds_checkbox_default_background));
        this.checkboxBackground.setStrokeColor(getContext().getColorStateList(C18376R.color.egds_checkbox_default_border));
    }

    /* renamed from: g */
    public final void m46594g() {
        MaterialCardView materialCardView = this.checkboxBackground;
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        materialCardView.setBackgroundTintList(c36373b.m108748b(context, C18376R.color.egds_checkbox_error_background));
        this.checkboxBackground.setStrokeColor(getContext().getColorStateList(C18376R.color.egds_checkbox_error_border));
    }

    public final InterfaceC64033a getClickListener() {
        return this.clickListener;
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        CharSequence contentDescription = this.touchTarget.getContentDescription();
        Intrinsics.checkNotNullExpressionValue(contentDescription, "getContentDescription(...)");
        return contentDescription;
    }

    public final CharSequence getDescription() {
        return this.checkboxDescription.getText();
    }

    public final CharSequence getError() {
        return this.checkboxError.getText();
    }

    public final CharSequence getGroupHeading() {
        return this.groupHeading;
    }

    @NotNull
    public final CharSequence getLabel() {
        CharSequence text = this.checkboxLabel.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final CharSequence getSuffix() {
        return this.checkboxSuffix.getText();
    }

    /* renamed from: h */
    public final void m46595h(Context context, AttributeSet attrs) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C18376R.styleable.EGDSCheckboxView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSCheckboxView_isEnabled, true));
        setSelected(typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSCheckboxView_isSelected, false));
        setGrouped(typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSCheckboxView_isGrouped, false));
        CharSequence text = typedArrayObtainStyledAttributes.getText(C18376R.styleable.EGDSCheckboxView_label);
        if (text == null) {
            text = "";
        }
        setLabel(text);
        setSuffix(typedArrayObtainStyledAttributes.getText(C18376R.styleable.EGDSCheckboxView_suffix));
        setError(typedArrayObtainStyledAttributes.getText(C18376R.styleable.EGDSCheckboxView_error));
        setDescription(typedArrayObtainStyledAttributes.getText(C18376R.styleable.EGDSCheckboxView_description));
        setIndeterminate(typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSCheckboxView_isIndeterminate, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: i */
    public final void m46596i(@NotNull EGDSCheckboxAttributes attributes) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        setGrouped(attributes.getIsGrouped());
        setSelected(attributes.getIsSelected());
        setIndeterminate(attributes.getIsIndeterminate());
        setEnabled(attributes.getIsEnabled());
        setError(attributes.getError());
        setDescription(attributes.getDescription());
        setLabel(attributes.getLabel());
        setSuffix(attributes.getSuffix());
        this.clickListener = attributes.getClickListener();
        setGroupHeading(attributes.getGroupHeading());
        m46599l();
        m46597j();
        m46598k();
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.touchTarget.isEnabled();
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.checkboxBackground.isSelected();
    }

    /* renamed from: j */
    public final void m46597j() throws Resources.NotFoundException {
        int dimensionPixelSize;
        MaterialCardView materialCardView = this.checkboxBackground;
        if (this.checkboxError.getVisibility() == 0) {
            dimensionPixelSize = getResources().getDimensionPixelSize(isSelected() ? C18376R.dimen.checkbox__selected__error__border_width : C18376R.dimen.checkbox__unselected__error__border_width);
        } else {
            dimensionPixelSize = isSelected() ? getResources().getDimensionPixelSize(C18376R.dimen.checkbox__selected__default__border_width) : getResources().getDimensionPixelSize(C18376R.dimen.checkbox__unchecked__default__border_width);
        }
        materialCardView.setStrokeWidth(dimensionPixelSize);
    }

    /* renamed from: k */
    public final void m46598k() {
        CharSequence error = getError();
        if (error == null || error.length() == 0) {
            m46593f();
        } else {
            m46594g();
        }
    }

    /* renamed from: l */
    public final void m46599l() {
        if (get_indeterminate()) {
            AppCompatImageView appCompatImageView = this.check;
            C36373b c36373b = C36373b.f139656a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            appCompatImageView.setImageDrawable(c36373b.m108749c(context, C18376R.drawable.icon__remove));
            return;
        }
        AppCompatImageView appCompatImageView2 = this.check;
        C36373b c36373b2 = C36373b.f139656a;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        appCompatImageView2.setImageDrawable(c36373b2.m108749c(context2, C18376R.drawable.egds_checkbox_check));
    }

    /* renamed from: m */
    public final void m46600m(boolean isSelected) {
        this.touchTarget.setContentDescription(m46591d(isSelected));
    }

    public final void setClickListener(InterfaceC64033a interfaceC64033a) {
        this.clickListener = interfaceC64033a;
    }

    public final void setDescription(CharSequence charSequence) {
        C36379h.f139664a.m108780d(this.checkboxDescription, charSequence);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        if (get_indeterminate()) {
            enabled = false;
        }
        this.touchTarget.setEnabled(enabled);
        this.checkboxBackground.setEnabled(enabled);
        C36376e c36376e = C36376e.f139663a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        setAlpha(c36376e.m108768c(resources, enabled, C18376R.fraction.checkbox__disabled__opacity));
        m46600m(isSelected());
    }

    public final void setError(CharSequence charSequence) throws Resources.NotFoundException {
        this.checkboxError.setText(charSequence);
        if (!this.isGrouped) {
            this.checkboxError.setVisibility(charSequence == null || charSequence.length() == 0 ? 8 : 0);
            this.checkboxError.setFocusable(true);
        }
        m46598k();
        m46597j();
    }

    public final void setGroupHeading(CharSequence charSequence) {
        this.groupHeading = charSequence;
        m46600m(isSelected());
    }

    public final void setIndeterminate(boolean z14) throws Resources.NotFoundException {
        this.isIndeterminate = z14;
        this._indeterminate = z14;
        if (z14) {
            setSelected(true);
            this.touchTarget.setEnabled(false);
            this.checkboxBackground.setEnabled(false);
        } else {
            this.touchTarget.setEnabled(isEnabled());
            this.checkboxBackground.setEnabled(false);
            setSelected(isSelected());
        }
        m46599l();
        m46600m(isSelected());
    }

    public final void setLabel(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.checkboxLabel.setText(text);
        m46600m(isSelected());
    }

    @Override // android.view.View
    public void setSelected(boolean selected) throws Resources.NotFoundException {
        this.checkboxBackground.setSelected(selected);
        m46597j();
    }

    public final void setSuffix(CharSequence charSequence) {
        C36379h.f139664a.m108780d(this.checkboxSuffix, charSequence);
    }

    public final void toggle() throws Resources.NotFoundException {
        m46600m(!isSelected());
        setSelected(!isSelected());
        if (isEnabled()) {
            if (isSelected()) {
                InterfaceC64033a interfaceC64033a = this.clickListener;
                if (interfaceC64033a != null) {
                    interfaceC64033a.onSelect();
                    return;
                }
                return;
            }
            InterfaceC64033a interfaceC64033a2 = this.clickListener;
            if (interfaceC64033a2 != null) {
                interfaceC64033a2.onUnselect();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGDSCheckboxView(@NotNull Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C33997b c33997bM101157b = C33997b.m101157b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c33997bM101157b, "inflate(...)");
        this.binding = c33997bM101157b;
        AppCompatImageView checkboxCheck = c33997bM101157b.f128984d;
        Intrinsics.checkNotNullExpressionValue(checkboxCheck, "checkboxCheck");
        this.check = checkboxCheck;
        MaterialCardView checkboxBackground = c33997bM101157b.f128983c;
        Intrinsics.checkNotNullExpressionValue(checkboxBackground, "checkboxBackground");
        this.checkboxBackground = checkboxBackground;
        View checkboxTouchTarget = c33997bM101157b.f128989i;
        Intrinsics.checkNotNullExpressionValue(checkboxTouchTarget, "checkboxTouchTarget");
        this.touchTarget = checkboxTouchTarget;
        EGDSTextView checkboxLabel = c33997bM101157b.f128987g;
        Intrinsics.checkNotNullExpressionValue(checkboxLabel, "checkboxLabel");
        this.checkboxLabel = checkboxLabel;
        EGDSTextView checkboxSuffix = c33997bM101157b.f128988h;
        Intrinsics.checkNotNullExpressionValue(checkboxSuffix, "checkboxSuffix");
        this.checkboxSuffix = checkboxSuffix;
        EGDSTextView checkboxError = c33997bM101157b.f128986f;
        Intrinsics.checkNotNullExpressionValue(checkboxError, "checkboxError");
        this.checkboxError = checkboxError;
        EGDSTextView checkboxDescription = c33997bM101157b.f128985e;
        Intrinsics.checkNotNullExpressionValue(checkboxDescription, "checkboxDescription");
        this.checkboxDescription = checkboxDescription;
        m46595h(context, attributeSet);
        m46599l();
        m46597j();
        m46598k();
        checkboxTouchTarget.setOnClickListener(new View.OnClickListener() { // from class: rd3.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                EGDSCheckboxView.m46590c(this.f255511d, view);
            }
        });
    }
}
