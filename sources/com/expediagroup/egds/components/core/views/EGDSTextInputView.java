package com.expediagroup.egds.components.core.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.style.ForegroundColorSpan;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18447o0;
import com.expediagroup.egds.components.core.views.EGDSTextInputView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21575f;
import ib3.C34004i;
import io.ably.lib.transport.Defaults;
import java.util.List;
import jb3.C36372a;
import jb3.C36373b;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.AbstractC68184i;
import sb3.EGDSTextInputViewModel;
import sb3.EnumC68191p;
import sb3.EnumC68196u;
import sb3.Option;

/* compiled from: EGDSTextInputView.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0015\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001d\u001a\u00020\f2\b\b\u0001\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\u001d\u0010!J\u0017\u0010\"\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\"\u0010\u001eJ\u0017\u0010\"\u001a\u00020\f2\b\b\u0001\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010!J\u001f\u0010'\u001a\u00020\f2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020%¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b0\u0010/J\u0019\u00103\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\f2\u0006\u00105\u001a\u00020\u0017H\u0014¢\u0006\u0004\b6\u0010\u001aJ\u0017\u00107\u001a\u00020\f2\u0006\u00105\u001a\u00020\u0017H\u0014¢\u0006\u0004\b7\u0010\u001aJ\u000f\u00108\u001a\u00020\fH\u0014¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\f2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001fH\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\f2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\fH\u0002¢\u0006\u0004\bG\u00109J\u000f\u0010H\u001a\u00020\fH\u0002¢\u0006\u0004\bH\u00109J\u000f\u0010I\u001a\u00020\fH\u0002¢\u0006\u0004\bI\u00109J\u000f\u0010J\u001a\u00020\fH\u0002¢\u0006\u0004\bJ\u00109J\u000f\u0010K\u001a\u00020\fH\u0002¢\u0006\u0004\bK\u00109R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010W\u001a\u00020R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001a\u0010]\u001a\u00020X8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010c\u001a\u00020^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010f\u001a\u00020X8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010Z\u001a\u0004\be\u0010\\R\u0014\u0010i\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010hR\u0014\u0010k\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010hR\u0014\u0010m\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010hR\u0014\u0010o\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010ZR\u0014\u0010s\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010u\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010rR\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010z\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010|\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010yR\u001d\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001f\u0010\u0084\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0005\b\u0083\u0001\u0010BR\u001f\u0010\u0087\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0082\u0001\u001a\u0005\b\u0086\u0001\u0010BR\u001f\u0010\u008a\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0088\u0001\u0010\u0082\u0001\u001a\u0005\b\u0089\u0001\u0010BR\"\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0082\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R!\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b?\u0010\u0082\u0001\u001a\u0006\b\u008f\u0001\u0010\u008d\u0001¨\u0006\u0091\u0001"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSTextInputView;", "Lcom/expediagroup/egds/components/core/views/EGDSInputView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lsb3/q;", "getViewModel", "()Lsb3/q;", "viewModel", "", "setViewModel", "(Lsb3/q;)V", "", "Lsb3/t;", UrlParamsAndKeys.optionsParam, "selectedOption", "Lkotlin/Function1;", "onOptionSelected", "N", "(Ljava/util/List;Lsb3/t;Lkotlin/jvm/functions/Function1;)V", "", "isRequired", "setIsRequired", "(Z)V", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "setLeftDrawable", "(Landroid/graphics/drawable/Drawable;)V", "", "drawableRes", "(I)V", "setRightDrawable", "Lsb3/u;", "paymentTypeRightDrawable", "", "paymentContentDescription", "L", "(Lsb3/u;Ljava/lang/String;)V", "instructions", "setInstructions", "(Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "clickListener", "setLeftDrawableClickListener", "(Landroid/view/View$OnClickListener;)V", "setRightDrawableClickListener", "Landroid/view/View$OnFocusChangeListener;", "focusChangeListener", "setOnFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "animate", PhoneLaunchActivity.TAG, "e", "t", "()V", "", "getInstructionsAccessibilityString", "()Ljava/lang/CharSequence;", "Landroid/content/res/TypedArray;", "styledAttributes", "H", "(Landroid/content/res/TypedArray;)V", "getIconColor", "()I", "Lsb3/p;", "type", "setupTextInputType", "(Lsb3/p;)V", "Q", "O", "W", "K", "I", "n", "Lsb3/q;", "Lib3/i;", "o", "Lib3/i;", "binding", "Landroidx/appcompat/widget/AppCompatEditText;", "p", "Landroidx/appcompat/widget/AppCompatEditText;", "getEditText", "()Landroidx/appcompat/widget/AppCompatEditText;", "editText", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "q", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "getEditTextLabel", "()Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "editTextLabel", "Landroidx/constraintlayout/widget/ConstraintLayout;", "r", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getEditTextContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "editTextContainer", "s", "getErrorLabel", "errorLabel", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "leftDrawable", "u", "rightDrawable", Defaults.ABLY_VERSION_PARAM, "paymentTypeDrawable", "w", "inputInstructions", "Landroidx/constraintlayout/widget/Guideline;", "x", "Landroidx/constraintlayout/widget/Guideline;", "guidelineTop", "y", "guidelineBottom", "z", "Landroid/view/View$OnFocusChangeListener;", "A", "Landroid/view/View$OnClickListener;", "leftDrawableClickListener", "B", "rightDrawableClickListener", "Ln0/i1;", "C", "Ln0/i1;", "selectPopupExpanded", "D", "Lkotlin/Lazy;", "getDefaultIconColor", "defaultIconColor", "E", "getFocusIconColor", "focusIconColor", "F", "getErrorIconColor", "errorIconColor", "G", "getPasswordVisibleDrawable", "()Landroid/graphics/drawable/Drawable;", "passwordVisibleDrawable", "getPasswordHiddenDrawable", "passwordHiddenDrawable", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSTextInputView extends EGDSInputView {

    /* renamed from: A, reason: from kotlin metadata */
    public View.OnClickListener leftDrawableClickListener;

    /* renamed from: B, reason: from kotlin metadata */
    public View.OnClickListener rightDrawableClickListener;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Boolean> selectPopupExpanded;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy defaultIconColor;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy focusIconColor;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Lazy errorIconColor;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final Lazy passwordVisibleDrawable;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Lazy passwordHiddenDrawable;

    /* renamed from: n, reason: from kotlin metadata */
    public EGDSTextInputViewModel viewModel;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C34004i binding;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final AppCompatEditText editText;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView editTextLabel;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final ConstraintLayout editTextContainer;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView errorLabel;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final ImageView leftDrawable;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final ImageView rightDrawable;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final ImageView paymentTypeDrawable;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView inputInstructions;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Guideline guidelineTop;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Guideline guidelineBottom;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final View.OnFocusChangeListener focusChangeListener;

    /* compiled from: EGDSTextInputView.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$a */
    public /* synthetic */ class C18489a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f58861a;

        static {
            int[] iArr = new int[EnumC68191p.values().length];
            try {
                iArr[EnumC68191p.f272819g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68191p.f272818f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC68191p.f272820h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC68191p.f272821i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC68191p.f272822j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC68191p.f272823k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC68191p.f272824l.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC68191p.f272825m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC68191p.f272826n.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC68191p.f272817e.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f58861a = iArr;
        }
    }

    /* compiled from: EGDSTextInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$b */
    public static final class C18490b extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ Context f58862d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18490b(Context context) {
            super(0);
            this.f58862d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(C36373b.f139656a.m108747a(this.f58862d, C18376R.color.input__default__icon__fill_color));
        }
    }

    /* compiled from: EGDSTextInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$c */
    public static final class C18491c extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ Context f58863d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18491c(Context context) {
            super(0);
            this.f58863d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(C36373b.f139656a.m108747a(this.f58863d, C18376R.color.input__error__icon__fill_color));
        }
    }

    /* compiled from: EGDSTextInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$d */
    public static final class C18492d extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ Context f58864d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18492d(Context context) {
            super(0);
            this.f58864d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(C36373b.f139656a.m108747a(this.f58864d, C18376R.color.input__focus__icon__fill_color));
        }
    }

    /* compiled from: EGDSTextInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/graphics/drawable/Drawable;", "g", "()Landroid/graphics/drawable/Drawable;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$e */
    public static final class C18493e extends Lambda implements Function0<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ Context f58865d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18493e(Context context) {
            super(0);
            this.f58865d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Drawable invoke() {
            return C36373b.f139656a.m108749c(this.f58865d, C18376R.drawable.icon__visibility_off);
        }
    }

    /* compiled from: EGDSTextInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/graphics/drawable/Drawable;", "g", "()Landroid/graphics/drawable/Drawable;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$f */
    public static final class C18494f extends Lambda implements Function0<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ Context f58866d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18494f(Context context) {
            super(0);
            this.f58866d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Drawable invoke() {
            return C36373b.f139656a.m108749c(this.f58866d, C18376R.drawable.icon__visibility);
        }
    }

    /* compiled from: EGDSTextInputView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$g */
    public static final class C18495g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Option> f58867d;

        /* renamed from: e */
        public final /* synthetic */ List<Option> f58868e;

        /* renamed from: f */
        public final /* synthetic */ EGDSTextInputView f58869f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Option, Unit> f58870g;

        /* compiled from: EGDSTextInputView.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$g$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<Option> f58871d;

            /* renamed from: e */
            public final /* synthetic */ EGDSTextInputView f58872e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Option> f58873f;

            /* renamed from: g */
            public final /* synthetic */ Function1<Option, Unit> f58874g;

            /* compiled from: EGDSTextInputView.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lsb3/t;", "option", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsb3/t;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$g$a$a, reason: collision with other inner class name */
            public static final class C89588a extends Lambda implements Function1<Option, Unit> {

                /* renamed from: d */
                public final /* synthetic */ EGDSTextInputView f58875d;

                /* renamed from: e */
                public final /* synthetic */ Function1<Option, Unit> f58876e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC53449i1<Option> f58877f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89588a(EGDSTextInputView eGDSTextInputView, Function1<? super Option, Unit> function1, InterfaceC53449i1<Option> interfaceC53449i1) {
                    super(1);
                    this.f58875d = eGDSTextInputView;
                    this.f58876e = function1;
                    this.f58877f = interfaceC53449i1;
                }

                /* renamed from: a */
                public final void m46709a(@NotNull Option option) {
                    Intrinsics.checkNotNullParameter(option, "option");
                    this.f58875d.getEditText().setText(option.getLabel());
                    this.f58876e.invoke(option);
                    this.f58877f.setValue(option);
                    this.f58875d.getEditText().clearFocus();
                    this.f58875d.m46611g(false);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Option option) {
                    m46709a(option);
                    return Unit.f159932a;
                }
            }

            /* compiled from: EGDSTextInputView.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$g$a$b */
            public static final class b extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ EGDSTextInputView f58878d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(EGDSTextInputView eGDSTextInputView) {
                    super(0);
                    this.f58878d = eGDSTextInputView;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f58878d.selectPopupExpanded.setValue(Boolean.valueOf(!((Boolean) this.f58878d.selectPopupExpanded.getValue()).booleanValue()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<Option> list, EGDSTextInputView eGDSTextInputView, InterfaceC53449i1<Option> interfaceC53449i1, Function1<? super Option, Unit> function1) {
                super(2);
                this.f58871d = list;
                this.f58872e = eGDSTextInputView;
                this.f58873f = interfaceC53449i1;
                this.f58874g = function1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1346484887, i14, -1, "com.expediagroup.egds.components.core.views.EGDSTextInputView.setSelectOptions.<anonymous>.<anonymous>.<anonymous> (EGDSTextInputView.kt:176)");
                }
                C18447o0.m46187b(this.f58871d, new C89588a(this.f58872e, this.f58874g, this.f58873f), this.f58872e.selectPopupExpanded, new b(this.f58872e), C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), this.f58873f.getValue(), null, interfaceC3048a, 24584, 64);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18495g(InterfaceC53449i1<Option> interfaceC53449i1, List<Option> list, EGDSTextInputView eGDSTextInputView, Function1<? super Option, Unit> function1) {
            super(2);
            this.f58867d = interfaceC53449i1;
            this.f58868e = list;
            this.f58869f = eGDSTextInputView;
            this.f58870g = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-769731966, i14, -1, "com.expediagroup.egds.components.core.views.EGDSTextInputView.setSelectOptions.<anonymous>.<anonymous> (EGDSTextInputView.kt:174)");
            }
            interfaceC3048a.mo12271u(-52043213);
            Object obj = this.f58867d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                interfaceC3048a.mo12187I(obj);
            } else {
                obj = objMo12199O;
            }
            interfaceC3048a.mo12262r();
            C21575f.m63402a(0, 0, C76975c.m241308e(1346484887, true, new a(this.f58868e, this.f58869f, (InterfaceC53449i1) obj, this.f58870g), interfaceC3048a, 54), interfaceC3048a, 384, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public /* synthetic */ EGDSTextInputView(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    /* renamed from: D */
    public static final void m46678D(EGDSTextInputView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isEnabled()) {
            View.OnClickListener onClickListener = this$0.rightDrawableClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            this$0.requestFocus();
        }
    }

    /* renamed from: E */
    public static final void m46679E(EGDSTextInputView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isEnabled()) {
            View.OnClickListener onClickListener = this$0.leftDrawableClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            this$0.requestFocus();
        }
    }

    /* renamed from: J */
    public static final void m46682J(EGDSTextInputView this$0, View view, boolean z14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m46611g(true);
        View.OnFocusChangeListener externalFocusChangeListener = this$0.getExternalFocusChangeListener();
        if (externalFocusChangeListener != null) {
            externalFocusChangeListener.onFocusChange(view, z14);
        }
    }

    /* renamed from: M */
    public static /* synthetic */ void m46683M(EGDSTextInputView eGDSTextInputView, EnumC68196u enumC68196u, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "";
        }
        eGDSTextInputView.m46699L(enumC68196u, str);
    }

    /* renamed from: P */
    public static final void m46684P(EGDSTextInputView this$0, View view, boolean z14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z14) {
            EGDSTextInputViewModel eGDSTextInputViewModel = this$0.viewModel;
            if (eGDSTextInputViewModel == null) {
                Intrinsics.m123828w("viewModel");
                eGDSTextInputViewModel = null;
            }
            View.OnClickListener clickListener = eGDSTextInputViewModel.getClickListener();
            if (clickListener != null) {
                clickListener.onClick(view);
            }
        }
    }

    /* renamed from: R */
    public static final void m46685R(EGDSTextInputView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.selectPopupExpanded.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
    }

    /* renamed from: S */
    public static final void m46686S(EGDSTextInputView this$0, View view, boolean z14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z14) {
            this$0.selectPopupExpanded.setValue(Boolean.valueOf(!r3.getValue().booleanValue()));
            view.requestFocus();
        }
        this$0.m46611g(false);
    }

    /* renamed from: T */
    public static final void m46687T(EGDSTextInputView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getEditText().requestFocus();
        this$0.selectPopupExpanded.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
    }

    /* renamed from: U */
    public static final void m46688U(EGDSTextInputView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setValue("");
    }

    /* renamed from: V */
    public static final void m46689V(EGDSTextInputView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getEditText().getTransformationMethod() instanceof PasswordTransformationMethod) {
            this$0.m46703W();
        } else {
            this$0.m46698K();
        }
    }

    private final int getDefaultIconColor() {
        return ((Number) this.defaultIconColor.getValue()).intValue();
    }

    private final int getErrorIconColor() {
        return ((Number) this.errorIconColor.getValue()).intValue();
    }

    private final int getFocusIconColor() {
        return ((Number) this.focusIconColor.getValue()).intValue();
    }

    private final int getIconColor() {
        return m46614k() ? getErrorIconColor() : isFocused() ? getFocusIconColor() : getDefaultIconColor();
    }

    private final Drawable getPasswordHiddenDrawable() {
        return (Drawable) this.passwordHiddenDrawable.getValue();
    }

    private final Drawable getPasswordVisibleDrawable() {
        return (Drawable) this.passwordVisibleDrawable.getValue();
    }

    private final void setupTextInputType(EnumC68191p type) {
        switch (C18489a.f58861a[type.ordinal()]) {
            case 1:
                setRightDrawable(C18376R.drawable.icon__cancel);
                getEditText().addTextChangedListener(new C18496h());
                this.rightDrawableClickListener = new View.OnClickListener() { // from class: rd3.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EGDSTextInputView.m46688U(this.f255522d, view);
                    }
                };
                this.rightDrawable.setContentDescription(getContext().getString(C18376R.string.clear_text_input_cont_desc));
                break;
            case 2:
                setRightDrawable(C18376R.drawable.icon__info_outline);
                this.rightDrawable.setContentDescription(getContext().getString(C18376R.string.info_text_input_cont_desc));
                break;
            case 3:
                m46698K();
                this.rightDrawableClickListener = new View.OnClickListener() { // from class: rd3.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EGDSTextInputView.m46689V(this.f255523d, view);
                    }
                };
                break;
            case 4:
                getEditText().setInputType(2);
                m46683M(this, EnumC68196u.f272854e, null, 2, null);
                break;
            case 5:
                getEditText().setInputType(3);
                break;
            case 6:
                getEditText().setInputType(2);
                break;
            case 7:
                m46702Q();
                break;
            case 8:
                m46701O();
                break;
            case 9:
                getEditText().setInputType(32);
                break;
        }
    }

    /* renamed from: H */
    public final void m46696H(TypedArray styledAttributes) {
        String string = styledAttributes.getString(C18376R.styleable.EGDSTextInputView_value);
        boolean z14 = styledAttributes.getBoolean(C18376R.styleable.EGDSTextInputView_editable, true);
        String string2 = styledAttributes.getString(C18376R.styleable.EGDSTextInputView_label);
        if (string2 == null) {
            throw new IllegalStateException("Label for EGDSTextInputView cannot be empty");
        }
        setViewModel(new EGDSTextInputViewModel(string2, string, styledAttributes.getString(C18376R.styleable.EGDSTextInputView_placeholder), z14, C36372a.f139655a.m108746a(styledAttributes.getString(C18376R.styleable.EGDSTextInputView_errorMessage)).toString(), styledAttributes.getDrawable(C18376R.styleable.EGDSTextInputView_leftDrawable), styledAttributes.getDrawable(C18376R.styleable.EGDSTextInputView_rightDrawable), EnumC68191p.INSTANCE.m213983a(styledAttributes.getInteger(C18376R.styleable.EGDSTextInputView_textInputType, 0)), styledAttributes.getString(C18376R.styleable.EGDSTextInputView_instructions), null, null, null, 3584, null));
    }

    /* renamed from: I */
    public final void m46697I() throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(C18376R.dimen.input__floated_label__font_line_height);
        int dimensionPixelSize2 = (getResources().getDimensionPixelSize(C18376R.dimen.input__sizing_height) - (getResources().getDimensionPixelSize(C18376R.dimen.input__value__font_line_height) + dimensionPixelSize)) / 2;
        this.guidelineTop.setGuidelineBegin(dimensionPixelSize2);
        this.guidelineBottom.setGuidelineEnd(dimensionPixelSize2);
        ViewGroup.LayoutParams layoutParams = getEditText().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = dimensionPixelSize2 + dimensionPixelSize;
        getEditText().setLayoutParams(marginLayoutParams);
    }

    /* renamed from: K */
    public final void m46698K() {
        setRightDrawable(getPasswordVisibleDrawable());
        getEditText().setTransformationMethod(PasswordTransformationMethod.getInstance());
        getEditText().setInputType(129);
        AppCompatEditText editText = getEditText();
        Editable text = getEditText().getText();
        editText.setSelection(text != null ? text.length() : 0);
        this.rightDrawable.setContentDescription(getContext().getString(C18376R.string.show_password_cont_desc));
    }

    /* renamed from: L */
    public final void m46699L(@NotNull EnumC68196u paymentTypeRightDrawable, @NotNull String paymentContentDescription) {
        Intrinsics.checkNotNullParameter(paymentTypeRightDrawable, "paymentTypeRightDrawable");
        Intrinsics.checkNotNullParameter(paymentContentDescription, "paymentContentDescription");
        if (paymentTypeRightDrawable.getCom.expedia.cars.utils.CarConstants.KEY_DRAWABLE java.lang.String() == null || paymentTypeRightDrawable == EnumC68196u.f272854e) {
            this.paymentTypeDrawable.setVisibility(8);
            this.paymentTypeDrawable.setImageDrawable(null);
            this.paymentTypeDrawable.setContentDescription("");
            return;
        }
        this.paymentTypeDrawable.setVisibility(0);
        ImageView imageView = this.paymentTypeDrawable;
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(c36373b.m108749c(context, paymentTypeRightDrawable.getCom.expedia.cars.utils.CarConstants.KEY_DRAWABLE java.lang.String().intValue()));
        this.paymentTypeDrawable.setContentDescription(paymentContentDescription);
    }

    /* renamed from: N */
    public final void m46700N(@NotNull List<Option> options, Option selectedOption, @NotNull Function1<? super Option, Unit> onOptionSelected) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        ComposeView composeView = this.binding.f129024j;
        Intrinsics.m123812g(composeView);
        composeView.setVisibility(0);
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(selectedOption, null, 2, null);
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setContent(C76975c.m241306c(-769731966, true, new C18495g(interfaceC53449i1M167685f, options, this, onOptionSelected)));
    }

    /* renamed from: O */
    public final void m46701O() {
        getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: rd3.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                EGDSTextInputView.m46684P(this.f255524d, view, z14);
            }
        });
        getEditText().setKeyListener(null);
    }

    /* renamed from: Q */
    public final void m46702Q() {
        getEditText().setInputType(0);
        this.rightDrawableClickListener = new View.OnClickListener() { // from class: rd3.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EGDSTextInputView.m46687T(this.f255525d, view);
            }
        };
        getEditText().setOnClickListener(new View.OnClickListener() { // from class: rd3.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EGDSTextInputView.m46685R(this.f255526d, view);
            }
        });
        getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: rd3.o
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                EGDSTextInputView.m46686S(this.f255527d, view, z14);
            }
        });
    }

    /* renamed from: W */
    public final void m46703W() {
        setRightDrawable(getPasswordHiddenDrawable());
        getEditText().setTransformationMethod(null);
        getEditText().setInputType(144);
        AppCompatEditText editText = getEditText();
        Editable text = getEditText().getText();
        editText.setSelection(text != null ? text.length() : 0);
        this.rightDrawable.setContentDescription(getContext().getString(C18376R.string.hide_password_cont_desc));
    }

    @Override // com.expediagroup.egds.components.core.views.EGDSInputView
    /* renamed from: e */
    public void mo46609e(boolean animate) {
        if (getCollapseAnimator().isRunning()) {
            return;
        }
        if (!animate) {
            getCollapseAnimator().setDuration(0L);
        }
        getCollapseAnimator().start();
        C3714c c3714c = new C3714c();
        c3714c.m16090n(getEditTextContainer());
        c3714c.m16088l(getEditTextLabel().getId(), 4);
        TransitionManager.beginDelayedTransition(getEditTextContainer(), m46615l(animate));
        c3714c.m16086i(getEditTextContainer());
    }

    @Override // com.expediagroup.egds.components.core.views.EGDSInputView
    /* renamed from: f */
    public void mo46610f(boolean animate) {
        if (getExpandAnimator().isRunning()) {
            return;
        }
        if (!animate) {
            getExpandAnimator().setDuration(0L);
        }
        getExpandAnimator().start();
        C3714c c3714c = new C3714c();
        c3714c.m16090n(getEditTextContainer());
        c3714c.m16093q(getEditTextLabel().getId(), 4, C18376R.id.guideline_bottom, 3);
        TransitionManager.beginDelayedTransition(getEditTextContainer(), m46615l(animate));
        c3714c.m16086i(getEditTextContainer());
    }

    @Override // com.expediagroup.egds.components.core.views.EGDSInputView
    @NotNull
    public AppCompatEditText getEditText() {
        return this.editText;
    }

    @Override // com.expediagroup.egds.components.core.views.EGDSInputView
    @NotNull
    public ConstraintLayout getEditTextContainer() {
        return this.editTextContainer;
    }

    @Override // com.expediagroup.egds.components.core.views.EGDSInputView
    @NotNull
    public EGDSTextView getEditTextLabel() {
        return this.editTextLabel;
    }

    @Override // com.expediagroup.egds.components.core.views.EGDSInputView
    @NotNull
    public EGDSTextView getErrorLabel() {
        return this.errorLabel;
    }

    @Override // com.expediagroup.egds.components.core.views.EGDSInputView
    @NotNull
    public CharSequence getInstructionsAccessibilityString() {
        return C36372a.f139655a.m108746a(this.inputInstructions.getText());
    }

    public final void setInstructions(@NotNull String instructions) {
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        this.inputInstructions.setVisibility(0);
        this.inputInstructions.setText(instructions);
    }

    public final void setIsRequired(boolean isRequired) {
        if (isRequired) {
            SpannableString spannableString = new SpannableString(" *");
            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(C18376R.color.input__required_indicator__text_color, null)), 0, spannableString.length(), 33);
            getEditTextLabel().append(spannableString);
            String string = getContext().getString(C18376R.string.required_content_description);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            getEditTextLabel().setContentDescription(C41405k.m130407J(getEditTextLabel().getText().toString(), "*", string, false, 4, null));
        }
    }

    public final void setLeftDrawable(Drawable drawable) {
        if (drawable == null) {
            this.leftDrawable.setVisibility(8);
            return;
        }
        mo46623t();
        this.leftDrawable.setImageDrawable(drawable);
        this.leftDrawable.setVisibility(0);
    }

    public final void setLeftDrawableClickListener(View.OnClickListener clickListener) {
        this.leftDrawableClickListener = clickListener;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener focusChangeListener) {
        setExternalFocusChangeListener(focusChangeListener);
    }

    public final void setRightDrawable(Drawable drawable) {
        if (drawable == null) {
            this.rightDrawable.setVisibility(8);
            return;
        }
        this.rightDrawable.setImageTintList(ColorStateList.valueOf(getDefaultIconColor()));
        this.rightDrawable.setImageDrawable(drawable);
        this.rightDrawable.setVisibility(0);
    }

    public final void setRightDrawableClickListener(View.OnClickListener clickListener) {
        this.rightDrawableClickListener = clickListener;
    }

    public final void setViewModel(@NotNull EGDSTextInputViewModel viewModel) {
        Drawable rightDrawable;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        super.setViewModel((AbstractC68184i) viewModel);
        if (viewModel.getTextInputType() == EnumC68191p.f272824l) {
            C36373b c36373b = C36373b.f139656a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            rightDrawable = c36373b.m108749c(context, C18376R.drawable.icon__expand_more);
        } else {
            rightDrawable = viewModel.getRightDrawable();
        }
        setRightDrawable(rightDrawable);
        setLeftDrawable(viewModel.getLeftDrawable());
        setupTextInputType(viewModel.getTextInputType());
        setIsRequired(viewModel.getIsRequiredField());
        String instructions = viewModel.getInstructions();
        if (instructions != null) {
            setInstructions(instructions);
        }
        List<Option> listM213989v = viewModel.m213989v();
        if (listM213989v != null) {
            m46700N(listM213989v, null, viewModel.m213987t());
        }
    }

    @Override // com.expediagroup.egds.components.core.views.EGDSInputView
    /* renamed from: t */
    public void mo46623t() {
        this.leftDrawable.setColorFilter(getIconColor());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSTextInputView(@NotNull Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C34004i c34004iM101172b = C34004i.m101172b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c34004iM101172b, "inflate(...)");
        this.binding = c34004iM101172b;
        AppCompatEditText editText = c34004iM101172b.f129016b;
        Intrinsics.checkNotNullExpressionValue(editText, "editText");
        this.editText = editText;
        EGDSTextView editTextLabel = c34004iM101172b.f129018d;
        Intrinsics.checkNotNullExpressionValue(editTextLabel, "editTextLabel");
        this.editTextLabel = editTextLabel;
        ConstraintLayout editTextContainer = c34004iM101172b.f129017c;
        Intrinsics.checkNotNullExpressionValue(editTextContainer, "editTextContainer");
        this.editTextContainer = editTextContainer;
        EGDSTextView errorLabel = c34004iM101172b.f129019e;
        Intrinsics.checkNotNullExpressionValue(errorLabel, "errorLabel");
        this.errorLabel = errorLabel;
        ImageView textInputLeftDrawable = c34004iM101172b.f129025k;
        Intrinsics.checkNotNullExpressionValue(textInputLeftDrawable, "textInputLeftDrawable");
        this.leftDrawable = textInputLeftDrawable;
        ImageView textInputRightDrawable = c34004iM101172b.f129027m;
        Intrinsics.checkNotNullExpressionValue(textInputRightDrawable, "textInputRightDrawable");
        this.rightDrawable = textInputRightDrawable;
        ImageView textInputPaymentDrawable = c34004iM101172b.f129026l;
        Intrinsics.checkNotNullExpressionValue(textInputPaymentDrawable, "textInputPaymentDrawable");
        this.paymentTypeDrawable = textInputPaymentDrawable;
        EGDSTextView inputInstructions = c34004iM101172b.f129022h;
        Intrinsics.checkNotNullExpressionValue(inputInstructions, "inputInstructions");
        this.inputInstructions = inputInstructions;
        Guideline guidelineTop = c34004iM101172b.f129021g;
        Intrinsics.checkNotNullExpressionValue(guidelineTop, "guidelineTop");
        this.guidelineTop = guidelineTop;
        Guideline guidelineBottom = c34004iM101172b.f129020f;
        Intrinsics.checkNotNullExpressionValue(guidelineBottom, "guidelineBottom");
        this.guidelineBottom = guidelineBottom;
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: rd3.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                EGDSTextInputView.m46682J(this.f255519d, view, z14);
            }
        };
        this.focusChangeListener = onFocusChangeListener;
        this.selectPopupExpanded = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.defaultIconColor = LazyKt__LazyJVMKt.m122956b(new C18490b(context));
        this.focusIconColor = LazyKt__LazyJVMKt.m122956b(new C18492d(context));
        this.errorIconColor = LazyKt__LazyJVMKt.m122956b(new C18491c(context));
        this.passwordVisibleDrawable = LazyKt__LazyJVMKt.m122956b(new C18494f(context));
        this.passwordHiddenDrawable = LazyKt__LazyJVMKt.m122956b(new C18493e(context));
        m46612h();
        getEditText().setOnFocusChangeListener(onFocusChangeListener);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSTextInputView, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            m46696H(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }
        textInputRightDrawable.setOnClickListener(new View.OnClickListener() { // from class: rd3.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EGDSTextInputView.m46678D(this.f255520d, view);
            }
        });
        textInputLeftDrawable.setOnClickListener(new View.OnClickListener() { // from class: rd3.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EGDSTextInputView.m46679E(this.f255521d, view);
            }
        });
        m46697I();
    }

    @Override // com.expediagroup.egds.components.core.views.EGDSInputView
    @NotNull
    public EGDSTextInputViewModel getViewModel() {
        EGDSTextInputViewModel eGDSTextInputViewModel = this.viewModel;
        if (eGDSTextInputViewModel != null) {
            return eGDSTextInputViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    public final void setLeftDrawable(int drawableRes) {
        if (drawableRes == 0) {
            setLeftDrawable((Drawable) null);
            return;
        }
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setLeftDrawable(c36373b.m108749c(context, drawableRes));
    }

    public final void setRightDrawable(int drawableRes) {
        if (drawableRes == 0) {
            setRightDrawable((Drawable) null);
            return;
        }
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setRightDrawable(c36373b.m108749c(context, drawableRes));
    }

    /* compiled from: TextView.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"com/expediagroup/egds/components/core/views/EGDSTextInputView$h", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "core-ktx_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSTextInputView$h */
    public static final class C18496h implements TextWatcher {
        public C18496h() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s14) {
            EGDSTextInputView.this.rightDrawable.setVisibility(String.valueOf(s14).length() > 0 ? 0 : 8);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
        }
    }
}
