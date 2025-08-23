package com.expediagroup.egds.components.core.views;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.transition.AutoTransition;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSInputView;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import jb3.C36373b;
import jb3.C36376e;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import lb3.C43393b;
import org.jetbrains.annotations.NotNull;
import p423m3.C46023c1;
import p631u4.C74757b;
import sb3.AbstractC68184i;

/* compiled from: EGDSInputView.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u0011J\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020!¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\n¢\u0006\u0004\b'\u0010\u0011J\u0017\u0010)\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010!¢\u0006\u0004\b)\u0010$J\u0015\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020!¢\u0006\u0004\b+\u0010$J\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0012H$¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0012H$¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\nH\u0014¢\u0006\u0004\b/\u0010\u0011J\u000f\u00100\u001a\u00020!H\u0016¢\u0006\u0004\b0\u00101J\u0011\u00103\u001a\u0004\u0018\u000102H&¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0012H\u0004¢\u0006\u0004\b5\u0010-J\u0017\u00107\u001a\u0002062\u0006\u0010\u0015\u001a\u00020\u0012H\u0004¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020!¢\u0006\u0004\b9\u00101J\r\u0010:\u001a\u00020\u0012¢\u0006\u0004\b:\u0010\u0014J\r\u0010;\u001a\u00020\n¢\u0006\u0004\b;\u0010\u0011J\r\u0010<\u001a\u00020!¢\u0006\u0004\b<\u00101J7\u0010C\u001a\u00020\n2\u0006\u0010=\u001a\u00020\u00122\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020>2\u0006\u0010B\u001a\u00020>H\u0014¢\u0006\u0004\bC\u0010DJ!\u0010H\u001a\u00020\u00122\u0006\u0010E\u001a\u00020>2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010P\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010N\u001a\u0004\bO\u0010\u000fR\u001b\u0010R\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010N\u001a\u0004\bQ\u0010\u000fR\u001b\u0010T\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010N\u001a\u0004\bS\u0010\u000fR\u0014\u0010W\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010VR\u0014\u0010Y\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010VR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082D¢\u0006\u0006\n\u0004\b[\u0010\\R\u001b\u0010a\u001a\u00020^8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b:\u0010N\u001a\u0004\b_\u0010`R\u001b\u0010c\u001a\u00020^8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b7\u0010N\u001a\u0004\bb\u0010`R$\u0010j\u001a\u0004\u0018\u00010d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8&X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020o8&X¦\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0014\u0010v\u001a\u00020s8&X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0014\u0010x\u001a\u00020o8&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010qR$\u0010{\u001a\u00020\u00122\u0006\u0010y\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010\u0014\"\u0004\bz\u0010-¨\u0006|"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSInputView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Typeface;", "typeface", "", "setTypeface", "(Landroid/graphics/Typeface;)V", "Landroid/graphics/drawable/Drawable;", "getBackgroundDrawable", "()Landroid/graphics/drawable/Drawable;", "s", "()V", "", "q", "()Z", "animate", "p", "(Z)Z", "o", "r", "Lsb3/i;", "getViewModel", "()Lsb3/i;", "h", "viewModel", "setViewModel", "(Lsb3/i;)V", "", "value", "setValue", "(Ljava/lang/String;)V", "errorMessage", "setError", "n", "placeholder", "setPlaceholder", PillElement.JSON_PROPERTY_LABEL, "setLabel", PhoneLaunchActivity.TAG, "(Z)V", "e", "t", "getValidationAccessibilityString", "()Ljava/lang/String;", "", "getInstructionsAccessibilityString", "()Ljava/lang/CharSequence;", "g", "Landroid/transition/AutoTransition;", "l", "(Z)Landroid/transition/AutoTransition;", "getInputValue", "k", "m", "getErrorText", "changed", "", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Landroid/graphics/Rect;", "previouslyFocusedRect", "requestFocus", "(ILandroid/graphics/Rect;)Z", "Landroid/view/View$OnClickListener;", "d", "Landroid/view/View$OnClickListener;", "containerClickListener", "Lkotlin/Lazy;", "getBackgroundDrawableInFocus", "backgroundDrawableInFocus", "getBackgroundDrawableDefault", "backgroundDrawableDefault", "getBackgroundDrawableError", "backgroundDrawableError", "", "F", "labelSize", "i", "floatedLabelSize", "", "j", "J", "labelAnimationDuration", "Landroid/animation/ObjectAnimator;", "getExpandAnimator", "()Landroid/animation/ObjectAnimator;", "expandAnimator", "getCollapseAnimator", "collapseAnimator", "Landroid/view/View$OnFocusChangeListener;", "Landroid/view/View$OnFocusChangeListener;", "getExternalFocusChangeListener", "()Landroid/view/View$OnFocusChangeListener;", "setExternalFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "externalFocusChangeListener", "Landroidx/appcompat/widget/AppCompatEditText;", "getEditText", "()Landroidx/appcompat/widget/AppCompatEditText;", "editText", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "getEditTextLabel", "()Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "editTextLabel", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getEditTextContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "editTextContainer", "getErrorLabel", "errorLabel", "editable", "setEditable", "isEditable", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public abstract class EGDSInputView extends LinearLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public View.OnClickListener containerClickListener;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy backgroundDrawableInFocus;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy backgroundDrawableDefault;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy backgroundDrawableError;

    /* renamed from: h, reason: from kotlin metadata */
    public final float labelSize;

    /* renamed from: i, reason: from kotlin metadata */
    public final float floatedLabelSize;

    /* renamed from: j, reason: from kotlin metadata */
    public final long labelAnimationDuration;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy expandAnimator;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy collapseAnimator;

    /* renamed from: m, reason: from kotlin metadata */
    public View.OnFocusChangeListener externalFocusChangeListener;

    /* compiled from: EGDSInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/graphics/drawable/Drawable;", "g", "()Landroid/graphics/drawable/Drawable;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSInputView$a */
    public static final class C18477a extends Lambda implements Function0<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ Context f58784d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18477a(Context context) {
            super(0);
            this.f58784d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Drawable invoke() {
            Drawable drawableM108749c = C36373b.f139656a.m108749c(this.f58784d, C18376R.drawable.input_background_default);
            if (drawableM108749c != null) {
                return drawableM108749c;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* compiled from: EGDSInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/graphics/drawable/Drawable;", "g", "()Landroid/graphics/drawable/Drawable;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSInputView$b */
    public static final class C18478b extends Lambda implements Function0<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ Context f58785d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18478b(Context context) {
            super(0);
            this.f58785d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Drawable invoke() {
            Drawable drawableM108749c = C36373b.f139656a.m108749c(this.f58785d, C18376R.drawable.input_background_error);
            if (drawableM108749c != null) {
                return drawableM108749c;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* compiled from: EGDSInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/graphics/drawable/Drawable;", "g", "()Landroid/graphics/drawable/Drawable;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSInputView$c */
    public static final class C18479c extends Lambda implements Function0<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ Context f58786d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18479c(Context context) {
            super(0);
            this.f58786d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Drawable invoke() {
            Drawable drawableM108749c = C36373b.f139656a.m108749c(this.f58786d, C18376R.drawable.input_background_in_focus);
            if (drawableM108749c != null) {
                return drawableM108749c;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* compiled from: EGDSInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/animation/ObjectAnimator;", "kotlin.jvm.PlatformType", "g", "()Landroid/animation/ObjectAnimator;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSInputView$d */
    public static final class C18480d extends Lambda implements Function0<ObjectAnimator> {
        public C18480d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final ObjectAnimator invoke() {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(EGDSInputView.this.getEditTextLabel(), TextElement.JSON_PROPERTY_TEXT_SIZE, EGDSInputView.this.labelSize, EGDSInputView.this.floatedLabelSize);
            objectAnimatorOfFloat.setDuration(EGDSInputView.this.labelAnimationDuration);
            objectAnimatorOfFloat.setInterpolator(new C74757b());
            return objectAnimatorOfFloat;
        }
    }

    /* compiled from: EGDSInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/animation/ObjectAnimator;", "kotlin.jvm.PlatformType", "g", "()Landroid/animation/ObjectAnimator;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSInputView$e */
    public static final class C18481e extends Lambda implements Function0<ObjectAnimator> {
        public C18481e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final ObjectAnimator invoke() {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(EGDSInputView.this.getEditTextLabel(), TextElement.JSON_PROPERTY_TEXT_SIZE, EGDSInputView.this.floatedLabelSize, EGDSInputView.this.labelSize);
            objectAnimatorOfFloat.setDuration(EGDSInputView.this.labelAnimationDuration);
            objectAnimatorOfFloat.setInterpolator(new C74757b());
            return objectAnimatorOfFloat;
        }
    }

    /* compiled from: EGDSInputView.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/expediagroup/egds/components/core/views/EGDSInputView$h", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSInputView$h */
    public static final class ViewTreeObserverOnGlobalLayoutListenerC18484h implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC18484h() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            EGDSInputView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            EGDSInputView.this.getEditTextContainer().setMinHeight(EGDSInputView.this.getEditTextContainer().getHeight());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSInputView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.backgroundDrawableInFocus = LazyKt__LazyJVMKt.m122956b(new C18479c(context));
        this.backgroundDrawableDefault = LazyKt__LazyJVMKt.m122956b(new C18477a(context));
        this.backgroundDrawableError = LazyKt__LazyJVMKt.m122956b(new C18478b(context));
        C36376e c36376e = C36376e.f139663a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.labelSize = c36376e.m108766a(resources, C18376R.dimen.input__label__font_size);
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        this.floatedLabelSize = c36376e.m108766a(resources2, C18376R.dimen.input__floated_label__font_size);
        this.labelAnimationDuration = 100L;
        this.expandAnimator = LazyKt__LazyJVMKt.m122956b(new C18481e());
        this.collapseAnimator = LazyKt__LazyJVMKt.m122956b(new C18480d());
    }

    private final Drawable getBackgroundDrawable() {
        return getEditText().isFocused() ? getBackgroundDrawableInFocus() : m46614k() ? getBackgroundDrawableError() : getBackgroundDrawableDefault();
    }

    private final Drawable getBackgroundDrawableDefault() {
        return (Drawable) this.backgroundDrawableDefault.getValue();
    }

    private final Drawable getBackgroundDrawableError() {
        return (Drawable) this.backgroundDrawableError.getValue();
    }

    private final Drawable getBackgroundDrawableInFocus() {
        return (Drawable) this.backgroundDrawableInFocus.getValue();
    }

    /* renamed from: i */
    public static final void m46608i(EGDSInputView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isEnabled()) {
            View.OnClickListener onClickListener = this$0.containerClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            this$0.getEditText().requestFocus();
        }
    }

    private final void setTypeface(Typeface typeface) {
        getEditTextLabel().setTypeface(typeface);
        getEditText().setTypeface(typeface);
    }

    /* renamed from: e */
    public abstract void mo46609e(boolean animate);

    /* renamed from: f */
    public abstract void mo46610f(boolean animate);

    /* renamed from: g */
    public final void m46611g(boolean animate) {
        if (m46620q()) {
            mo46610f(animate);
        } else {
            mo46609e(m46619p(animate));
        }
        m46618o();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setTypeface(new AbstractC18527l.d(context).getTypeface());
        mo46623t();
    }

    @NotNull
    public final ObjectAnimator getCollapseAnimator() {
        Object value = this.collapseAnimator.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    @NotNull
    public abstract AppCompatEditText getEditText();

    @NotNull
    public abstract ConstraintLayout getEditTextContainer();

    @NotNull
    public abstract EGDSTextView getEditTextLabel();

    @NotNull
    public abstract EGDSTextView getErrorLabel();

    @NotNull
    public final String getErrorText() {
        return getViewModel().getErrorMessage();
    }

    @NotNull
    public final ObjectAnimator getExpandAnimator() {
        Object value = this.expandAnimator.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final View.OnFocusChangeListener getExternalFocusChangeListener() {
        return this.externalFocusChangeListener;
    }

    @NotNull
    public final String getInputValue() {
        return String.valueOf(getEditText().getText());
    }

    public abstract CharSequence getInstructionsAccessibilityString();

    @NotNull
    public String getValidationAccessibilityString() {
        return "";
    }

    @NotNull
    public abstract AbstractC68184i getViewModel();

    /* renamed from: h */
    public final void m46612h() {
        setOrientation(1);
        getEditTextContainer().setOnClickListener(new View.OnClickListener() { // from class: rd3.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EGDSInputView.m46608i(this.f255512d, view);
            }
        });
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC18484h());
        getExpandAnimator().addListener(new C18482f());
        getCollapseAnimator().addListener(new C18483g());
    }

    /* renamed from: j */
    public final boolean m46613j() {
        return getViewModel().getIsEditable();
    }

    /* renamed from: k */
    public final boolean m46614k() {
        return getViewModel().m213938g();
    }

    @NotNull
    /* renamed from: l */
    public final AutoTransition m46615l(boolean animate) {
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.setDuration(!animate ? 0L : this.labelAnimationDuration);
        autoTransition.setInterpolator((TimeInterpolator) new C74757b());
        return autoTransition;
    }

    /* renamed from: m */
    public final void m46616m() {
        getViewModel().m213940i();
        m46622s();
    }

    /* renamed from: n */
    public final void m46617n() {
        m46622s();
    }

    /* renamed from: o */
    public final void m46618o() {
        getEditTextContainer().setBackground(getBackgroundDrawable());
        invalidate();
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed) {
            m46611g(false);
        }
    }

    /* renamed from: p */
    public final boolean m46619p(boolean animate) {
        return getInputValue().length() == 0 && getViewModel().getPlaceholder() == null && animate;
    }

    /* renamed from: q */
    public final boolean m46620q() {
        return !getEditText().isFocused() && getInputValue().length() == 0 && getViewModel().getPlaceholder() == null;
    }

    /* renamed from: r */
    public final void m46621r() {
        if (m46613j()) {
            C46023c1.m145043y0(this, 2);
            C46023c1.m145043y0(getEditText(), 1);
            C46023c1.m145021n0(getEditText(), new C43393b(this));
        } else {
            C46023c1.m145043y0(this, 1);
            C46023c1.m145043y0(getEditText(), 2);
            C46023c1.m145021n0(getEditText(), null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        return getEditText().requestFocus(direction, previouslyFocusedRect);
    }

    /* renamed from: s */
    public final void m46622s() {
        getErrorLabel().setText(getViewModel().getErrorMessage());
        getErrorLabel().setVisibility(getViewModel().m213933b() ? 0 : 8);
        m46611g(false);
    }

    public final void setEditable(boolean z14) {
        getViewModel().mo213941j(z14);
        if (!z14) {
            getEditText().setKeyListener(null);
            C36376e c36376e = C36376e.f139663a;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            setAlpha(c36376e.m108769d(resources, C18376R.fraction.input__disabled__opacity));
        }
        getEditText().setFocusable(z14);
        m46621r();
    }

    public final void setError(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        getViewModel().m213942k(errorMessage);
        m46617n();
    }

    public final void setExternalFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.externalFocusChangeListener = onFocusChangeListener;
    }

    public final void setLabel(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        getViewModel().mo213944m(label);
        getEditTextLabel().setText(label);
    }

    public final void setPlaceholder(String placeholder) {
        getViewModel().mo213945n(placeholder);
        getEditText().setHint(placeholder);
    }

    public final void setValue(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getViewModel().mo213947p(value);
        getEditText().setText(value, TextView.BufferType.EDITABLE);
        m46611g(false);
    }

    public final void setViewModel(@NotNull AbstractC68184i viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String value = viewModel.getValue();
        if (value != null) {
            setValue(value);
        }
        setEditable(viewModel.getIsEditable());
        m46622s();
        setLabel(viewModel.getLabel());
        setPlaceholder(viewModel.getPlaceholder());
    }

    /* renamed from: t */
    public void mo46623t() {
    }

    /* compiled from: Animator.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m122960d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSInputView$f */
    public static final class C18482f implements Animator.AnimatorListener {
        public C18482f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animator) {
            EGDSInputView.this.getEditTextLabel().setLineHeight(EGDSInputView.this.getContext().getResources().getDimensionPixelOffset(C18376R.dimen.input__label__font_line_height));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m122960d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSInputView$g */
    public static final class C18483g implements Animator.AnimatorListener {
        public C18483g() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animator) {
            EGDSInputView.this.getEditTextLabel().setLineHeight(EGDSInputView.this.getContext().getResources().getDimensionPixelOffset(C18376R.dimen.input__floated_label__font_line_height));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animator) {
        }
    }
}
