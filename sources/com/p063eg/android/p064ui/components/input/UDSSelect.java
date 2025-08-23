package com.p063eg.android.p064ui.components.input;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSSelect;
import dk0.C22226f;
import ek0.C24985k;
import ik0.C34840a;
import ik0.InterfaceC34841b;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSSelect.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u00021dB\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020#H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020#H\u0016¢\u0006\u0004\b-\u0010*J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020#H\u0016¢\u0006\u0004\b/\u0010&J\u0017\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000bH\u0003¢\u0006\u0004\b7\u0010\"J\u000f\u00108\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u0010\"R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR(\u00100\u001a\u0004\u0018\u00010\u000f2\b\u0010E\u001a\u0004\u0018\u00010\u000f8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0016\u0010F\"\u0004\bG\u00102R\u0018\u0010J\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010PR\u0014\u0010T\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010SR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010[\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010XR\u0014\u0010_\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b¨\u0006e"}, m122960d2 = {"Lcom/eg/android/ui/components/input/UDSSelect;", "Lcom/eg/android/ui/components/input/UDSInput;", "Lek0/k$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", PillElement.JSON_PROPERTY_LABEL, "", "setOptionsContentDescription", "(Ljava/lang/String;)V", "", "Lcom/eg/android/ui/components/input/UDSSelect$b;", UrlParamsAndKeys.optionsParam, "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "i", "(Ljava/util/List;I)V", "id", "h", "Lcom/eg/android/ui/components/input/UDSSelect$a;", "valueChangeListener", "setValueChangeListener", "(Lcom/eg/android/ui/components/input/UDSSelect$a;)V", "", "placeholder", "setPlaceholder", "(Ljava/lang/CharSequence;)V", "getPlaceHolder", "()Ljava/lang/CharSequence;", "updateIcons", "()V", "", "animate", "initView", "(Z)V", "getInputValue", "()Ljava/lang/String;", "shouldExpandLabel", "()Z", "shouldAnimateLabel", "(Z)Z", "isFocused", "enabled", "setEnabled", "selectedOption", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/android/ui/components/input/UDSSelect$b;)V", "Landroid/content/res/TypedArray;", "typedArray", "bindViewAttributes", "(Landroid/content/res/TypedArray;)V", "l", "k", "Ldk0/f;", "d", "Ldk0/f;", "binding", "Lcom/eg/android/ui/components/TextView;", "e", "Lcom/eg/android/ui/components/TextView;", "udsSelectValue", PhoneLaunchActivity.TAG, "udsSelectPlaceholder", "g", "Ljava/util/List;", "value", "Lcom/eg/android/ui/components/input/UDSSelect$b;", "setSelectedOption", "Landroid/widget/PopupWindow;", "Landroid/widget/PopupWindow;", "window", "Landroidx/recyclerview/widget/RecyclerView;", "j", "Landroidx/recyclerview/widget/RecyclerView;", "udsSelectWindowList", "Lik0/b;", "Lik0/b;", "viewInflaterSource", "Lek0/k;", "Lek0/k;", "adapter", "m", "Lcom/eg/android/ui/components/input/UDSSelect$a;", "getUdsInputFieldLabel", "()Lcom/eg/android/ui/components/TextView;", "udsInputFieldLabel", "getUdsErrorLabel", "udsErrorLabel", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroid/widget/ImageView;", "getUdsInputFieldLeftDrawable", "()Landroid/widget/ImageView;", "udsInputFieldLeftDrawable", "b", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class UDSSelect extends UDSInput implements C24985k.b {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C22226f binding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextView udsSelectValue;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView udsSelectPlaceholder;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public List<Option> options;

    /* renamed from: h, reason: from kotlin metadata */
    public Option selectedOption;

    /* renamed from: i, reason: from kotlin metadata */
    public PopupWindow window;

    /* renamed from: j, reason: from kotlin metadata */
    public RecyclerView udsSelectWindowList;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34841b viewInflaterSource;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C24985k adapter;

    /* renamed from: m, reason: from kotlin metadata */
    public InterfaceC8895a valueChangeListener;

    /* compiled from: UDSSelect.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/android/ui/components/input/UDSSelect$a;", "", "Lcom/eg/android/ui/components/input/UDSSelect$b;", "option", "", "onValueChange", "(Lcom/eg/android/ui/components/input/UDSSelect$b;)V", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.input.UDSSelect$a */
    public interface InterfaceC8895a {
        void onValueChange(@NotNull Option option);
    }

    /* compiled from: UDSSelect.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/android/ui/components/input/UDSSelect$b;", "", "", PillElement.JSON_PROPERTY_LABEL, "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.input.UDSSelect$b, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Option(@NotNull String label, @NotNull String id4) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(id4, "id");
            this.label = label;
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.label, option.label) && Intrinsics.m123810e(this.id, option.id);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(label=" + this.label + ", id=" + this.id + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSSelect(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C22226f c22226fM65072c = C22226f.m65072c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c22226fM65072c, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = c22226fM65072c;
        TextView textView = c22226fM65072c.f76833j;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.udsSelectValue");
        this.udsSelectValue = textView;
        TextView textView2 = c22226fM65072c.f76832i;
        Intrinsics.checkNotNullExpressionValue(textView2, "binding.udsSelectPlaceholder");
        this.udsSelectPlaceholder = textView2;
        this.options = C41063f.m123527n();
        C34840a c34840a = new C34840a(context);
        this.viewInflaterSource = c34840a;
        this.adapter = new C24985k(c34840a, this);
        View.inflate(getContext(), C8877R.layout.uds_select, this);
        setOnFocusChangeListener(getFocusChangeListener());
        TypedArray styledAttributes = context.obtainStyledAttributes(attributeSet, C8877R.styleable.UDSSelect, 0, 0);
        Intrinsics.checkNotNullExpressionValue(styledAttributes, "styledAttributes");
        bindViewAttributes(styledAttributes);
        styledAttributes.recycle();
    }

    /* renamed from: f */
    public static final void m35549f(UDSSelect this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m35556l();
    }

    /* renamed from: g */
    public static final void m35550g(UDSSelect this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isEnabled()) {
            PopupWindow popupWindow = this$0.window;
            if (popupWindow != null) {
                popupWindow.showAsDropDown(this$0.getContainer());
            }
            this$0.initView(false);
        }
    }

    /* renamed from: j */
    public static /* synthetic */ void m35551j(UDSSelect uDSSelect, List list, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = -1;
        }
        uDSSelect.m35554i(list, i14);
    }

    private final void setOptionsContentDescription(String label) {
        setContentDescription(C37921a.m113651c(getContext(), C8877R.string.accessibility_cont_desc_role_dropdown_TEMPLATE).m113662l(PillElement.JSON_PROPERTY_LABEL, label).m113657b());
    }

    private final void setSelectedOption(Option option) {
        CharSequence text = this.udsSelectValue.getText();
        Intrinsics.checkNotNullExpressionValue(text, "udsSelectValue.text");
        boolean z14 = text.length() == 0;
        this.udsSelectValue.setText(option == null ? null : option.getLabel());
        if (option != null) {
            setOptionsContentDescription(option.getLabel());
        }
        CharSequence label = getLabel();
        if (label == null || label.length() == 0) {
            this.udsSelectValue.setGravity(16);
        }
        this.selectedOption = option;
        initView(z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setupPopupWindow$lambda-5, reason: not valid java name */
    public static final void m279821setupPopupWindow$lambda5(UDSSelect this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.initView(false);
    }

    @Override // ek0.C24985k.b
    /* renamed from: a */
    public void mo35552a(@NotNull Option selectedOption) {
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        setSelectedOption(selectedOption);
        InterfaceC8895a interfaceC8895a = this.valueChangeListener;
        if (interfaceC8895a != null) {
            interfaceC8895a.onValueChange(selectedOption);
        }
        PopupWindow popupWindow = this.window;
        if (popupWindow == null) {
            return;
        }
        popupWindow.dismiss();
    }

    public final void bindViewAttributes(TypedArray typedArray) {
        setLeftDrawable(typedArray.getDrawable(C8877R.styleable.UDSSelect_drawable));
        String string = typedArray.getString(C8877R.styleable.UDSSelect_label);
        if (string == null) {
            string = "";
        }
        setLabel(string);
        String string2 = typedArray.getString(C8877R.styleable.UDSSelect_fieldPlaceholder);
        setPlaceholder(string2 != null ? string2 : "");
        setEnabled(typedArray.getBoolean(C8877R.styleable.UDSSelect_android_enabled, true));
        post(new Runnable() { // from class: ek0.g
            @Override // java.lang.Runnable
            public final void run() {
                UDSSelect.m35549f(this.f89887d);
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: ek0.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSSelect.m35550g(this.f89888d, view);
            }
        });
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public ConstraintLayout getContainer() {
        ConstraintLayout constraintLayout = this.binding.f76825b;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.container");
        return constraintLayout;
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public String getInputValue() {
        Option option = this.selectedOption;
        return option == null ? "" : option.getLabel();
    }

    public final CharSequence getPlaceHolder() {
        return this.udsSelectPlaceholder.getText();
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public TextView getUdsErrorLabel() {
        TextView textView = this.binding.f76829f;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.udsErrorLabel");
        return textView;
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public TextView getUdsInputFieldLabel() {
        TextView textView = this.binding.f76830g;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.udsInputFieldLabel");
        return textView;
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    @NotNull
    public ImageView getUdsInputFieldLeftDrawable() {
        ImageView imageView = this.binding.f76831h;
        Intrinsics.checkNotNullExpressionValue(imageView, "binding.udsInputFieldLeftDrawable");
        return imageView;
    }

    /* renamed from: h */
    public final void m35553h(@NotNull String id4) {
        Object next;
        Intrinsics.checkNotNullParameter(id4, "id");
        Iterator<T> it = this.options.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(id4, ((Option) next).getId())) {
                    break;
                }
            }
        }
        Option option = (Option) next;
        if (option != null) {
            mo35552a(option);
        }
    }

    /* renamed from: i */
    public final void m35554i(@NotNull List<Option> options, int selectedIndex) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        this.adapter.m74269c(options);
        PopupWindow popupWindow = this.window;
        if (popupWindow != null) {
            popupWindow.setHeight(-2);
        }
        if (selectedIndex < 0 || selectedIndex >= options.size()) {
            return;
        }
        mo35552a(options.get(selectedIndex));
        setOptionsContentDescription(options.get(selectedIndex).getLabel());
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    public void initView(boolean animate) {
        m35555k();
        super.initView(animate);
    }

    @Override // android.view.View
    public boolean isFocused() {
        PopupWindow popupWindow;
        return super.isFocused() || ((popupWindow = this.window) != null && popupWindow.isShowing());
    }

    /* renamed from: k */
    public final void m35555k() {
        CharSequence placeHolder;
        this.udsSelectPlaceholder.setVisibility(getInputValue().length() == 0 && (placeHolder = getPlaceHolder()) != null && placeHolder.length() > 0 ? 0 : 8);
    }

    @SuppressLint({"InflateParams"})
    /* renamed from: l */
    public final void m35556l() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8877R.layout.uds_select_popup_window, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C8877R.id.udsSelectWindowList);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "windowView.findViewById(R.id.udsSelectWindowList)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.udsSelectWindowList = recyclerView;
        if (recyclerView == null) {
            Intrinsics.m123828w("udsSelectWindowList");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.udsSelectWindowList;
        if (recyclerView2 == null) {
            Intrinsics.m123828w("udsSelectWindowList");
            throw null;
        }
        recyclerView2.setHasFixedSize(true);
        RecyclerView recyclerView3 = this.udsSelectWindowList;
        if (recyclerView3 == null) {
            Intrinsics.m123828w("udsSelectWindowList");
            throw null;
        }
        recyclerView3.setAdapter(this.adapter);
        PopupWindow popupWindow = new PopupWindow(viewInflate, getWidth(), -2);
        this.window = popupWindow;
        popupWindow.setFocusable(true);
        PopupWindow popupWindow2 = this.window;
        if (popupWindow2 == null) {
            return;
        }
        popupWindow2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: ek0.i
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                UDSSelect.m279821setupPopupWindow$lambda5(this.f89889d);
            }
        });
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        getContainer().setAlpha(enabled ? 1.0f : getDisabledAlpha());
    }

    public final void setPlaceholder(CharSequence placeholder) {
        this.udsSelectPlaceholder.setText(placeholder);
        initView(false);
    }

    public final void setValueChangeListener(InterfaceC8895a valueChangeListener) {
        this.valueChangeListener = valueChangeListener;
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    public boolean shouldExpandLabel() {
        CharSequence text = this.udsSelectValue.getText();
        Intrinsics.checkNotNullExpressionValue(text, "udsSelectValue.text");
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
        if (leftDrawable == null) {
            i14 = 8;
        } else {
            getUdsInputFieldLeftDrawable().setImageTintList(ColorStateList.valueOf(getIconColor()));
            getUdsInputFieldLeftDrawable().setImageDrawable(leftDrawable);
            i14 = 0;
        }
        getUdsInputFieldLeftDrawable().setVisibility(i14);
    }

    @Override // com.p063eg.android.p064ui.components.input.UDSInput
    public boolean shouldAnimateLabel(boolean animate) {
        return animate;
    }
}
