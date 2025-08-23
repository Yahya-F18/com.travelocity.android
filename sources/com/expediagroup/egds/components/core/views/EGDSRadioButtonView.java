package com.expediagroup.egds.components.core.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSRadioButtonView;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ib3.C34002g;
import java.util.ArrayList;
import java.util.List;
import jb3.C36372a;
import jb3.C36376e;
import jb3.C36379h;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rb3.InterfaceC64034b;
import sb3.EGDSRadioButtonViewAttributes;

/* compiled from: EGDSRadioButtonView.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSRadioButtonView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lsb3/l;", C20314k.a.f69536h, "(Landroid/content/Context;Lsb3/l;)V", "Landroid/content/res/TypedArray;", "styledAttributes", "", "d", "(Landroid/content/res/TypedArray;)V", "e", "(Lsb3/l;)V", PhoneLaunchActivity.TAG, "()V", "Lib3/g;", "Lib3/g;", "binding", "Lrb3/b;", "Lrb3/b;", "checkChangeListener", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSRadioButtonView extends ConstraintLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C34002g binding;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC64034b checkChangeListener;

    public /* synthetic */ EGDSRadioButtonView(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    /* renamed from: c */
    public static final void m46664c(EGDSRadioButtonView this$0, CompoundButton compoundButton, boolean z14) {
        InterfaceC64034b interfaceC64034b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z14 && (interfaceC64034b = this$0.checkChangeListener) != null) {
            interfaceC64034b.onSelect();
        }
        this$0.m46667f();
    }

    /* renamed from: d */
    private final void m46665d(TypedArray styledAttributes) {
        String string = styledAttributes.getString(C18376R.styleable.EGDSRadioButtonView_label);
        if (string == null) {
            string = "";
        }
        m46666e(new EGDSRadioButtonViewAttributes(string, styledAttributes.getString(C18376R.styleable.EGDSRadioButtonView_suffix), styledAttributes.getString(C18376R.styleable.EGDSRadioButtonView_description), null, styledAttributes.getBoolean(C18376R.styleable.EGDSRadioButtonView_isEnabled, true), false, 40, null));
    }

    /* renamed from: e */
    public final void m46666e(@NotNull EGDSRadioButtonViewAttributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.binding.f129009d.setText(attributes.getLabel());
        C36379h c36379h = C36379h.f139664a;
        EGDSTextView radioButtonDescription = this.binding.f129008c;
        Intrinsics.checkNotNullExpressionValue(radioButtonDescription, "radioButtonDescription");
        c36379h.m108780d(radioButtonDescription, attributes.getDescription());
        EGDSTextView radioButtonSuffix = this.binding.f129011f;
        Intrinsics.checkNotNullExpressionValue(radioButtonSuffix, "radioButtonSuffix");
        c36379h.m108780d(radioButtonSuffix, attributes.getSuffix());
        if (attributes.getSuffix() != null) {
            C3714c c3714c = new C3714c();
            c3714c.m16090n(this);
            c3714c.m16088l(C18376R.id.radio_button_touch_target, 7);
            c3714c.m16093q(C18376R.id.radio_button_touch_target, 7, C18376R.id.radio_button_suffix, 7);
            c3714c.m16086i(this);
        }
        this.checkChangeListener = attributes.getListener();
        this.binding.f129007b.setChecked(attributes.getIsChecked());
        this.binding.f129012g.setEnabled(attributes.getIsEnabled());
        C36376e c36376e = C36376e.f139663a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        setAlpha(c36376e.m108769d(resources, attributes.getIsEnabled() ? C18376R.fraction.opacity__100 : C18376R.fraction.radio_button__disabled__opacity));
        m46667f();
    }

    /* renamed from: f */
    public final void m46667f() {
        int i14 = this.binding.f129007b.isChecked() ? C18376R.string.radio_button_checked_TEMPLATE : C18376R.string.radio_button_not_checked_TEMPLATE;
        C36372a c36372a = C36372a.f139655a;
        List listM123530q = C41063f.m123530q(c36372a.m108746a(this.binding.f129009d.getText()), c36372a.m108746a(this.binding.f129008c.getText()), c36372a.m108746a(this.binding.f129011f.getText()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM123530q) {
            if (((CharSequence) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        this.binding.f129012g.setContentDescription(C37921a.m113651c(getContext(), i14).m113662l("labels", CollectionsKt.m123302E0(arrayList, " ", null, null, 0, null, null, 62, null)).m113657b().toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSRadioButtonView(@NotNull Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C34002g c34002gM101167b = C34002g.m101167b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c34002gM101167b, "inflate(...)");
        this.binding = c34002gM101167b;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSRadioButtonView, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            m46665d(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(C18376R.dimen.spacing__2x);
        setPadding(getPaddingLeft(), dimensionPixelSize, getPaddingRight(), dimensionPixelSize);
        setImportantForAccessibility(2);
        c34002gM101167b.f129007b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: rd3.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                EGDSRadioButtonView.m46664c(this.f255516a, compoundButton, z14);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EGDSRadioButtonView(@NotNull Context context, @NotNull EGDSRadioButtonViewAttributes attributes) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m46666e(attributes);
    }
}
