package com.p063eg.android.p064ui.components.input;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import dk0.C22225e;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;

/* compiled from: UDSFormField.kt */
@Metadata(m122959d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 ¬\u00012\u00020\u0001:\u0004\u00ad\u0001®\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u0014J\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010\u0014J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\n2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b.\u0010-J\u0017\u00101\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b3\u00102J\u0017\u00104\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b4\u00102J\u0015\u00106\u001a\u00020\n2\u0006\u00105\u001a\u00020\u000f¢\u0006\u0004\b6\u0010\"J\u0015\u00109\u001a\u00020\n2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u000207¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020\u000fH\u0016¢\u0006\u0004\b>\u0010\"J\u0017\u0010@\u001a\u00020\n2\b\b\u0001\u0010?\u001a\u000207¢\u0006\u0004\b@\u0010:J\u0017\u0010@\u001a\u00020\n2\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\b@\u0010CJ\u000f\u0010D\u001a\u0004\u0018\u00010A¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\n2\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\n2\b\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u000f¢\u0006\u0004\bO\u0010\"J\u0017\u0010Q\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bS\u0010TJ\u0015\u0010W\u001a\u00020\n2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u0017\u0010[\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u00010Y¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\u00020\n2\u0006\u0010]\u001a\u000207¢\u0006\u0004\b^\u0010:J\u0015\u0010`\u001a\u00020\n2\u0006\u0010_\u001a\u000207¢\u0006\u0004\b`\u0010:J\u0017\u0010c\u001a\u00020\n2\b\u0010b\u001a\u0004\u0018\u00010a¢\u0006\u0004\bc\u0010dJ\u0015\u0010f\u001a\u00020\n2\u0006\u0010e\u001a\u000207¢\u0006\u0004\bf\u0010:J\u001d\u0010f\u001a\u00020\n2\u0006\u0010g\u001a\u0002072\u0006\u0010h\u001a\u000207¢\u0006\u0004\bf\u0010iJ\r\u0010j\u001a\u00020\u000f¢\u0006\u0004\bj\u0010\u001dJ\u0015\u0010k\u001a\u00020\n2\u0006\u0010=\u001a\u00020\u000f¢\u0006\u0004\bk\u0010\"J\u0019\u0010m\u001a\u00020\n2\b\u0010l\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\bm\u00102J\u000f\u0010n\u001a\u00020\u000fH\u0016¢\u0006\u0004\bn\u0010\u001dJ\u000f\u0010o\u001a\u00020\u000fH\u0016¢\u0006\u0004\bo\u0010\u001dJ7\u0010u\u001a\u00020\n2\u0006\u0010p\u001a\u00020\u000f2\u0006\u0010q\u001a\u0002072\u0006\u0010r\u001a\u0002072\u0006\u0010s\u001a\u0002072\u0006\u0010t\u001a\u000207H\u0014¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020\u000fH\u0016¢\u0006\u0004\bw\u0010\u001dJ\u000f\u0010x\u001a\u00020\nH\u0016¢\u0006\u0004\bx\u0010\u0014J!\u0010|\u001a\u00020\u000f2\u0006\u0010y\u001a\u0002072\b\u0010{\u001a\u0004\u0018\u00010zH\u0016¢\u0006\u0004\b|\u0010}J#\u0010\u0081\u0001\u001a\u00020\n2\u000f\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020\u007f\u0018\u00010~H\u0014¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J#\u0010\u0083\u0001\u001a\u00020\n2\u000f\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020\u007f\u0018\u00010~H\u0014¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001J\u000f\u0010\u0084\u0001\u001a\u00020\r¢\u0006\u0005\b\u0084\u0001\u0010TR\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0017\u0010O\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bO\u0010\u0090\u0001R\u0017\u0010j\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010\u0090\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0092\u0001R\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R!\u0010\u0098\u0001\u001a\u0004\u0018\u00010A8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010ER!\u0010\u009b\u0001\u001a\u0004\u0018\u00010A8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u0096\u0001\u001a\u0005\b\u009a\u0001\u0010ER\u0017\u0010\u009c\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0092\u0001R\u0018\u0010 \u0001\u001a\u00030\u009d\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¢\u0001\u001a\u00030\u009d\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u009f\u0001R\u0018\u0010\u0080\u0001\u001a\u00030£\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010¨\u0001\u001a\u00030\u0088\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R+\u0010«\u0001\u001a\u0004\u0018\u00010\r2\t\u0010©\u0001\u001a\u0004\u0018\u00010\r8F@FX\u0086\u000e¢\u0006\r\u001a\u0005\bª\u0001\u0010T\"\u0004\b\u0011\u0010R¨\u0006¯\u0001"}, m122960d2 = {"Lcom/eg/android/ui/components/input/UDSFormField;", "Lcom/eg/android/ui/components/input/UDSInput;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/content/res/TypedArray;", "typedArray", "", "bindViewAttributes", "(Landroid/content/res/TypedArray;)V", "", "charSequence", "", "animate", "setText", "(Ljava/lang/CharSequence;Z)V", "setupAccessibility", "()V", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "(Landroid/graphics/Typeface;)V", "setLabelTypeface", "setTextTypeface", "updatePasswordToggleIcon", "shouldShowPassword", "()Z", "isPasswordField", "showPassword", "hidePassword", "initView", "(Z)V", "shouldExpandLabel", "shouldAnimateLabel", "(Z)Z", "", "getInputValue", "()Ljava/lang/String;", "updateIcons", "Landroid/text/TextWatcher;", "textWatcher", "addTextWatcher", "(Landroid/text/TextWatcher;)V", "removeTextWatcher", "Landroid/view/View$OnClickListener;", "clickListener", "setLeftImageClickListener", "(Landroid/view/View$OnClickListener;)V", "setRightImageClickListener", "setFormFieldClickListener", "shouldBeSingleLine", "setFieldLabelSingleLine", "", "inputType", "setInputType", "(I)V", "getInputType", "()I", "enabled", "setEnabled", "drawableRes", "setRightDrawable", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "(Landroid/graphics/drawable/Drawable;)V", "getRightDrawable", "()Landroid/graphics/drawable/Drawable;", "Landroid/text/method/TransformationMethod;", "transformationMethod", "setTransformationMethod", "(Landroid/text/method/TransformationMethod;)V", "Landroid/text/method/LinkMovementMethod;", "movementMethod", "setMovementMethod", "(Landroid/text/method/LinkMovementMethod;)V", "editable", "isFieldEditable", "placeholder", "setPlaceholder", "(Ljava/lang/CharSequence;)V", "getPlaceHolder", "()Ljava/lang/CharSequence;", "Landroid/text/TextUtils$TruncateAt;", "ellipsis", "setEllipsize", "(Landroid/text/TextUtils$TruncateAt;)V", "Landroid/text/method/KeyListener;", "keyListener", "setKeyListener", "(Landroid/text/method/KeyListener;)V", "imeOption", "setIMEOptions", "numberOfCharacters", "setMaxLength", "Landroid/widget/TextView$OnEditorActionListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnEditorActionListener", "(Landroid/widget/TextView$OnEditorActionListener;)V", "pos", "setSelection", "start", "stop", "(II)V", "isPasswordVisibilityToggleEnabled", "setPasswordVisibilityToggleEnabled", "l", "setOnClickListener", "hasOnClickListeners", "performClick", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "isFocused", "clearFocus", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Landroid/graphics/Rect;", "previouslyFocusedRect", "requestFocus", "(ILandroid/graphics/Rect;)Z", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "container", "dispatchSaveInstanceState", "(Landroid/util/SparseArray;)V", "dispatchRestoreInstanceState", "getErrorText", "Ldk0/e;", "binding", "Ldk0/e;", "Landroid/widget/ImageView;", "udsFormFieldRightDrawable", "Landroid/widget/ImageView;", "Landroid/widget/EditText;", "udsFormFieldEditText", "Landroid/widget/EditText;", "rightDrawable", "Landroid/graphics/drawable/Drawable;", "Z", "leftImageClickListener", "Landroid/view/View$OnClickListener;", "rightImageClickListener", "containerClickListener", "passwordVisibleDrawable$delegate", "Lkotlin/Lazy;", "getPasswordVisibleDrawable", "passwordVisibleDrawable", "passwordHiddenDrawable$delegate", "getPasswordHiddenDrawable", "passwordHiddenDrawable", "passwordToggleClickListener", "Lcom/eg/android/ui/components/TextView;", "getUdsInputFieldLabel", "()Lcom/eg/android/ui/components/TextView;", "udsInputFieldLabel", "getUdsErrorLabel", "udsErrorLabel", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "getUdsInputFieldLeftDrawable", "()Landroid/widget/ImageView;", "udsInputFieldLeftDrawable", "value", "getText", TextNodeElement.JSON_PROPERTY_TEXT, "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes17.dex */
public class UDSFormField extends UDSInput {
    private static final int DEFAULT_IME_OPTION = 1;
    private static final int DEFAULT_INPUT_TYPE = 1;
    private static final boolean DEFAULT_IS_EDITABLE = true;
    private static final boolean DEFAULT_IS_ENABLED = true;
    private static final int DEFAULT_MAX_LENGTH = 150;

    @NotNull
    private final C22225e binding;
    private View.OnClickListener containerClickListener;
    private boolean isFieldEditable;
    private boolean isPasswordVisibilityToggleEnabled;
    private View.OnClickListener leftImageClickListener;

    /* renamed from: passwordHiddenDrawable$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy passwordHiddenDrawable;

    @NotNull
    private final View.OnClickListener passwordToggleClickListener;

    /* renamed from: passwordVisibleDrawable$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy passwordVisibleDrawable;
    private Drawable rightDrawable;
    private View.OnClickListener rightImageClickListener;

    @NotNull
    private final EditText udsFormFieldEditText;

    @NotNull
    private final ImageView udsFormFieldRightDrawable;

    /* compiled from: UDSFormField.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/android/ui/components/input/UDSFormField$a;", "Lm3/a;", "Lcom/eg/android/ui/components/input/UDSFormField;", "formField", "<init>", "(Lcom/eg/android/ui/components/input/UDSFormField;)V", "Landroid/view/View;", "host", "Ln3/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ln3/j;)V", "Landroid/view/accessibility/AccessibilityEvent;", "event", "onPopulateAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/android/ui/components/input/UDSFormField;", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.input.UDSFormField$a */
    public static final class C8882a extends C46013a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final UDSFormField formField;

        public C8882a(@NotNull UDSFormField formField) {
            Intrinsics.checkNotNullParameter(formField, "formField");
            this.formField = formField;
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull C53645j info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            CharSequence text = this.formField.getText();
            boolean z14 = false;
            boolean z15 = text == null || text.length() == 0;
            CharSequence label = this.formField.getLabel();
            CharSequence placeHolder = this.formField.getPlaceHolder();
            if (z15 && placeHolder != null && placeHolder.length() != 0) {
                label = ((Object) label) + ", " + ((Object) placeHolder);
            }
            boolean z16 = label == null || label.length() == 0;
            CharSequence errorText = this.formField.getErrorText();
            if (this.formField.getIsInErrorState() && errorText != null && errorText.length() != 0) {
                z14 = true;
            }
            if (!z15) {
                info.m168155N0(text);
            } else if (!z16) {
                info.m168155N0(label);
            }
            if (!z16) {
                info.m168210t0(label);
                info.m168149K0(z15);
            }
            if (z14) {
                info.m168202p0(errorText);
                info.m168195l0(true);
            }
        }

        @Override // p423m3.C46013a
        public void onPopulateAccessibilityEvent(@NotNull View host, @NotNull AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(event, "event");
            super.onPopulateAccessibilityEvent(host, event);
            CharSequence text = this.formField.getText();
            if (text == null || text.length() == 0) {
                text = this.formField.getLabel();
            }
            if (text.length() > 0) {
                event.getText().add(text);
            }
        }
    }

    /* compiled from: UDSFormField.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m122960d2 = {"<anonymous>", "Landroid/graphics/drawable/Drawable;"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.input.UDSFormField$c */
    public static final class C8884c extends Lambda implements Function0<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ Context f44361d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8884c(Context context) {
            super(0);
            this.f44361d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Drawable invoke() {
            return this.f44361d.getDrawable(C8877R.drawable.icon__visibility_off);
        }
    }

    /* compiled from: UDSFormField.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m122960d2 = {"<anonymous>", "Landroid/graphics/drawable/Drawable;"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.input.UDSFormField$d */
    public static final class C8885d extends Lambda implements Function0<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ Context f44362d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8885d(Context context) {
            super(0);
            this.f44362d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Drawable invoke() {
            return this.f44362d.getDrawable(C8877R.drawable.icon__visibility);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSFormField(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C22225e c22225eM65069c = C22225e.m65069c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c22225eM65069c, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = c22225eM65069c;
        ImageView imageView = c22225eM65069c.f76821g;
        Intrinsics.checkNotNullExpressionValue(imageView, "binding.udsFormFieldRightDrawable");
        this.udsFormFieldRightDrawable = imageView;
        EditText editText = c22225eM65069c.f76820f;
        Intrinsics.checkNotNullExpressionValue(editText, "binding.udsFormFieldEditText");
        this.udsFormFieldEditText = editText;
        this.isFieldEditable = true;
        this.isPasswordVisibilityToggleEnabled = true;
        this.passwordVisibleDrawable = LazyKt__LazyJVMKt.m122956b(new C8885d(context));
        this.passwordHiddenDrawable = LazyKt__LazyJVMKt.m122956b(new C8884c(context));
        this.passwordToggleClickListener = new View.OnClickListener() { // from class: ek0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSFormField.m279819passwordToggleClickListener$lambda0(this.f89881d, view);
            }
        };
        editText.setOnFocusChangeListener(getFocusChangeListener());
        TypedArray styledAttributes = context.obtainStyledAttributes(attributeSet, C8877R.styleable.UDSFormField, 0, 0);
        Intrinsics.checkNotNullExpressionValue(styledAttributes, "styledAttributes");
        bindViewAttributes(styledAttributes);
        styledAttributes.recycle();
        getUdsInputFieldLeftDrawable().setOnClickListener(new View.OnClickListener() { // from class: ek0.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSFormField.m279815_init_$lambda1(this.f89882d, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: ek0.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSFormField.m279816_init_$lambda2(this.f89883d, view);
            }
        });
        getContainer().setOnClickListener(new View.OnClickListener() { // from class: ek0.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSFormField.m279817_init_$lambda3(this.f89884d, view);
            }
        });
        editText.setOnClickListener(new View.OnClickListener() { // from class: ek0.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSFormField.m279818_init_$lambda4(this.f89885d, view);
            }
        });
        setTypeface(new AbstractC18527l.d(context).getTypeface());
        setSaveEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: _init_$lambda-1, reason: not valid java name */
    public static final void m279815_init_$lambda1(UDSFormField this$0, View view) {
        View.OnClickListener onClickListener;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.isEnabled() || (onClickListener = this$0.leftImageClickListener) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m279816_init_$lambda2(UDSFormField this$0, View view) {
        View.OnClickListener onClickListener;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.isEnabled() || (onClickListener = this$0.rightImageClickListener) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: _init_$lambda-3, reason: not valid java name */
    public static final void m279817_init_$lambda3(UDSFormField this$0, View view) {
        View.OnClickListener onClickListener;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.isEnabled() || (onClickListener = this$0.containerClickListener) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: _init_$lambda-4, reason: not valid java name */
    public static final void m279818_init_$lambda4(UDSFormField this$0, View view) {
        View.OnClickListener onClickListener;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.isEnabled() || (onClickListener = this$0.containerClickListener) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    private final void bindViewAttributes(TypedArray typedArray) {
        setLeftDrawable(typedArray.getDrawable(C8877R.styleable.UDSFormField_leftDrawable));
        this.rightDrawable = typedArray.getDrawable(C8877R.styleable.UDSFormField_rightDrawable);
        setInputType(typedArray.getInt(C8877R.styleable.UDSFormField_android_inputType, 1));
        setIMEOptions(typedArray.getInt(C8877R.styleable.UDSFormField_android_imeOptions, 1));
        setMaxLength(typedArray.getInt(C8877R.styleable.UDSFormField_android_maxLength, DEFAULT_MAX_LENGTH));
        setFieldLabel(typedArray.getString(C8877R.styleable.UDSFormField_fieldLabel));
        setText$default(this, typedArray.getString(C8877R.styleable.UDSFormField_fieldText), false, 2, null);
        setPlaceholder(typedArray.getString(C8877R.styleable.UDSFormField_fieldPlaceholder));
        isFieldEditable(typedArray.getBoolean(C8877R.styleable.UDSFormField_fieldIsEditable, true));
        setEnabled(typedArray.getBoolean(C8877R.styleable.UDSFormField_android_enabled, true));
        setPasswordVisibilityToggleEnabled(typedArray.getBoolean(C8877R.styleable.UDSFormField_passwordVisibilityToggleEnabled, false));
        setFieldLabelSingleLine(typedArray.getBoolean(C8877R.styleable.UDSFormField_fieldLabelSingleLine, false));
    }

    private final Drawable getPasswordHiddenDrawable() {
        return (Drawable) this.passwordHiddenDrawable.getValue();
    }

    private final Drawable getPasswordVisibleDrawable() {
        return (Drawable) this.passwordVisibleDrawable.getValue();
    }

    private final void hidePassword() {
        this.udsFormFieldEditText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        EditText editText = this.udsFormFieldEditText;
        editText.setSelection(editText.getText().length());
    }

    private final boolean isPasswordField() {
        int inputType = this.udsFormFieldEditText.getInputType() & 4095;
        return inputType == 129 || inputType == 225 || inputType == 18;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: passwordToggleClickListener$lambda-0, reason: not valid java name */
    public static final void m279819passwordToggleClickListener$lambda0(UDSFormField this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.shouldShowPassword()) {
            this$0.hidePassword();
        } else {
            this$0.showPassword();
        }
        this$0.updatePasswordToggleIcon();
    }

    private final void setLabelTypeface(Typeface typeface) {
        getUdsInputFieldLabel().setTypeface(typeface);
    }

    public static /* synthetic */ void setText$default(UDSFormField uDSFormField, CharSequence charSequence, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setText");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        uDSFormField.setText(charSequence, z14);
    }

    private final void setTextTypeface(Typeface typeface) {
        this.udsFormFieldEditText.setTypeface(typeface);
    }

    private final void setTypeface(Typeface typeface) {
        setLabelTypeface(typeface);
        setTextTypeface(typeface);
    }

    private final void setupAccessibility() {
        if (this.isFieldEditable) {
            C46023c1.m145043y0(this, 2);
            C46023c1.m145043y0(this.udsFormFieldEditText, 1);
            C46023c1.m145021n0(this.udsFormFieldEditText, new C8882a(this));
        } else {
            C46023c1.m145043y0(this, 1);
            C46023c1.m145043y0(this.udsFormFieldEditText, 2);
            C46023c1.m145021n0(this.udsFormFieldEditText, null);
        }
    }

    private final boolean shouldShowPassword() {
        return this.isPasswordVisibilityToggleEnabled && !(this.udsFormFieldEditText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private final void showPassword() {
        this.udsFormFieldEditText.setTransformationMethod(null);
        EditText editText = this.udsFormFieldEditText;
        editText.setSelection(editText.getText().length());
    }

    private final void updatePasswordToggleIcon() {
        if (this.isPasswordVisibilityToggleEnabled) {
            this.rightDrawable = shouldShowPassword() ? getPasswordVisibleDrawable() : getPasswordHiddenDrawable();
            this.udsFormFieldRightDrawable.setContentDescription(getContext().getString(shouldShowPassword() ? C8877R.string.hide_password_cont_desc : C8877R.string.show_password_cont_desc));
            updateIcons();
        }
    }

    public final void addTextWatcher(@NotNull TextWatcher textWatcher) {
        Intrinsics.checkNotNullParameter(textWatcher, "textWatcher");
        this.udsFormFieldEditText.addTextChangedListener(textWatcher);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.udsFormFieldEditText.clearFocus();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
        dispatchThawSelfOnly(container);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> container) {
        dispatchFreezeSelfOnly(container);
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public ConstraintLayout getContainer() {
        ConstraintLayout constraintLayout = this.binding.f76816b;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.container");
        return constraintLayout;
    }

    @NotNull
    public final CharSequence getErrorText() {
        CharSequence text = getUdsErrorLabel().getText();
        Intrinsics.checkNotNullExpressionValue(text, "udsErrorLabel.text");
        return text;
    }

    public final int getInputType() {
        return this.udsFormFieldEditText.getInputType();
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public String getInputValue() {
        return this.udsFormFieldEditText.getText().toString();
    }

    public final CharSequence getPlaceHolder() {
        return this.udsFormFieldEditText.getHint();
    }

    public final Drawable getRightDrawable() {
        return this.rightDrawable;
    }

    public final CharSequence getText() {
        return this.udsFormFieldEditText.getText();
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public TextView getUdsErrorLabel() {
        TextView textView = this.binding.f76819e;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.udsErrorLabel");
        return textView;
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public TextView getUdsInputFieldLabel() {
        TextView textView = this.binding.f76822h;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.udsInputFieldLabel");
        return textView;
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public ImageView getUdsInputFieldLeftDrawable() {
        ImageView imageView = this.binding.f76823i;
        Intrinsics.checkNotNullExpressionValue(imageView, "binding.udsInputFieldLeftDrawable");
        return imageView;
    }

    @Override // android.view.View
    public boolean hasOnClickListeners() {
        return this.containerClickListener != null;
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    public void initView(boolean animate) {
        super.initView(animate);
        if (shouldExpandLabel() && this.isFieldEditable) {
            EditText editText = this.udsFormFieldEditText;
            editText.setSelection(editText.getText().length());
        }
    }

    public final void isFieldEditable(boolean editable) {
        this.isFieldEditable = editable;
        if (!editable) {
            setKeyListener(null);
        }
        this.udsFormFieldEditText.setFocusable(this.isFieldEditable);
        setupAccessibility();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.udsFormFieldEditText.isFocused();
    }

    /* renamed from: isPasswordVisibilityToggleEnabled, reason: from getter */
    public final boolean getIsPasswordVisibilityToggleEnabled() {
        return this.isPasswordVisibilityToggleEnabled;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed) {
            initView(false);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        View.OnClickListener onClickListener = this.containerClickListener;
        if (onClickListener == null) {
            return true;
        }
        onClickListener.onClick(this);
        return true;
    }

    public final void removeTextWatcher(@NotNull TextWatcher textWatcher) {
        Intrinsics.checkNotNullParameter(textWatcher, "textWatcher");
        this.udsFormFieldEditText.removeTextChangedListener(textWatcher);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        return this.udsFormFieldEditText.requestFocus(direction, previouslyFocusedRect);
    }

    public final void setEllipsize(@NotNull TextUtils.TruncateAt ellipsis) {
        Intrinsics.checkNotNullParameter(ellipsis, "ellipsis");
        this.udsFormFieldEditText.setEllipsize(ellipsis);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.udsFormFieldEditText.setEnabled(enabled);
        getContainer().setAlpha(enabled ? 1.0f : getDisabledAlpha());
    }

    public final void setFieldLabelSingleLine(boolean shouldBeSingleLine) {
        getUdsInputFieldLabel().setSingleLine(shouldBeSingleLine);
        getUdsInputFieldLabel().setEllipsize(shouldBeSingleLine ? TextUtils.TruncateAt.END : null);
    }

    public final void setFormFieldClickListener(View.OnClickListener clickListener) {
        this.containerClickListener = clickListener;
    }

    public final void setIMEOptions(int imeOption) {
        this.udsFormFieldEditText.setImeOptions(imeOption);
    }

    public final void setInputType(int inputType) {
        this.udsFormFieldEditText.setInputType(inputType);
        if (isPasswordField()) {
            setPasswordVisibilityToggleEnabled(this.isPasswordVisibilityToggleEnabled);
        }
    }

    public final void setKeyListener(KeyListener keyListener) {
        this.udsFormFieldEditText.setKeyListener(keyListener);
    }

    public final void setLeftImageClickListener(View.OnClickListener clickListener) {
        this.leftImageClickListener = clickListener;
    }

    public final void setMaxLength(int numberOfCharacters) {
        this.udsFormFieldEditText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(numberOfCharacters)});
    }

    public final void setMovementMethod(LinkMovementMethod movementMethod) {
        this.udsFormFieldEditText.setMovementMethod(movementMethod);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l14) {
        setFormFieldClickListener(l14);
    }

    public final void setOnEditorActionListener(TextView.OnEditorActionListener listener) {
        this.udsFormFieldEditText.setOnEditorActionListener(listener);
    }

    public final void setPasswordVisibilityToggleEnabled(boolean enabled) {
        this.isPasswordVisibilityToggleEnabled = enabled;
        if (isPasswordField()) {
            this.rightImageClickListener = enabled ? this.passwordToggleClickListener : null;
            updatePasswordToggleIcon();
            updateIcons();
        }
    }

    public final void setPlaceholder(CharSequence placeholder) {
        this.udsFormFieldEditText.setHint(placeholder);
    }

    public final void setRightDrawable(int drawableRes) {
        if (drawableRes == 0) {
            setRightDrawable((Drawable) null);
        } else {
            this.rightDrawable = C0149a.getDrawable(getContext(), drawableRes);
            updateIcons();
        }
    }

    public final void setRightImageClickListener(View.OnClickListener clickListener) {
        this.rightImageClickListener = clickListener;
    }

    public final void setSelection(int pos) {
        this.udsFormFieldEditText.setSelection(pos);
    }

    public final void setText(CharSequence charSequence) {
        setText(charSequence, false);
    }

    public final void setTransformationMethod(TransformationMethod transformationMethod) {
        this.udsFormFieldEditText.setTransformationMethod(transformationMethod);
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    public boolean shouldAnimateLabel(boolean animate) {
        return getInputValue().length() == 0 && animate;
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    public boolean shouldExpandLabel() {
        if (this.udsFormFieldEditText.isFocused()) {
            return true;
        }
        Editable text = this.udsFormFieldEditText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "udsFormFieldEditText.text");
        if (text.length() > 0) {
            return true;
        }
        CharSequence placeHolder = getPlaceHolder();
        return placeHolder != null && placeHolder.length() > 0;
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    public void updateIcons() {
        int i14;
        Drawable leftDrawable = getLeftDrawable();
        int i15 = 0;
        if (leftDrawable == null) {
            i14 = 8;
        } else {
            getUdsInputFieldLeftDrawable().setImageTintList(ColorStateList.valueOf(getIconColor()));
            getUdsInputFieldLeftDrawable().setImageDrawable(leftDrawable);
            i14 = 0;
        }
        Drawable drawable = this.rightDrawable;
        if (drawable == null) {
            i15 = 8;
        } else {
            this.udsFormFieldRightDrawable.setImageDrawable(drawable);
        }
        getUdsInputFieldLeftDrawable().setVisibility(i14);
        this.udsFormFieldRightDrawable.setVisibility(i15);
    }

    private final void setText(CharSequence charSequence, boolean animate) {
        this.udsFormFieldEditText.setText(charSequence, TextView.BufferType.EDITABLE);
        initView(animate);
    }

    public final void setSelection(int start, int stop) {
        this.udsFormFieldEditText.setSelection(start, stop);
    }

    public final void setRightDrawable(Drawable drawable) {
        if (drawable == null) {
            this.udsFormFieldRightDrawable.setVisibility(8);
        }
        this.rightDrawable = drawable;
        updateIcons();
    }
}
