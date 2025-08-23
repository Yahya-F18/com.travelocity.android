package com.expediagroup.egds.components.core.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSRadioGroupView;
import jb3.C36373b;
import jb3.C36376e;
import jb3.C36379h;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p423m3.C46047i1;
import sb3.EGDSRadioButtonViewAttributes;
import sb3.EGDSRadioGroupViewModel;

/* compiled from: EGDSRadioGroupView.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSRadioGroupView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expediagroup/egds/components/core/views/EGDSRadioButtonView;", "clickedView", "", "setSelections", "(Lcom/expediagroup/egds/components/core/views/EGDSRadioButtonView;)V", "Lsb3/m;", "viewModel", "setViewModel", "(Lsb3/m;)V", "", "error", "setError", "(Ljava/lang/String;)V", "Landroid/view/View;", "child", "onViewAdded", "(Landroid/view/View;)V", "b", "()V", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "d", "Lkotlin/Lazy;", "getErrorTextView", "()Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "errorTextView", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSRadioGroupView extends LinearLayout {

    /* renamed from: e */
    public static final int f58829e = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy errorTextView;

    /* compiled from: EGDSRadioGroupView.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "g", "()Lcom/expediagroup/egds/components/core/views/EGDSTextView;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSRadioGroupView$a */
    public static final class C18488a extends Lambda implements Function0<EGDSTextView> {

        /* renamed from: d */
        public final /* synthetic */ Context f58831d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18488a(Context context) {
            super(0);
            this.f58831d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final EGDSTextView invoke() {
            EGDSTextView eGDSTextView = new EGDSTextView(this.f58831d, null, 0, 6, null);
            eGDSTextView.setTextColor(C36373b.f139656a.m108747a(this.f58831d, C18376R.color.radio_button__error__text_color));
            C36376e c36376e = C36376e.f139663a;
            Resources resources = eGDSTextView.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            eGDSTextView.setTextSize(c36376e.m108766a(resources, C18376R.dimen.radio_button__error__font_size));
            eGDSTextView.setLineHeight(eGDSTextView.getResources().getDimensionPixelSize(C18376R.dimen.radio_button__error__font_line_height));
            eGDSTextView.setVisibility(8);
            return eGDSTextView;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSRadioGroupView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.errorTextView = LazyKt__LazyJVMKt.m122956b(new C18488a(context));
        setOrientation(1);
        m46670b();
        setPadding(getPaddingLeft(), getResources().getDimensionPixelSize(C18376R.dimen.spacing__2x), getPaddingRight(), getPaddingBottom());
    }

    /* renamed from: c */
    public static final void m46669c(EGDSRadioGroupView this$0, View view, View view2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setSelections((EGDSRadioButtonView) view);
    }

    private final EGDSTextView getErrorTextView() {
        return (EGDSTextView) this.errorTextView.getValue();
    }

    private final void setSelections(EGDSRadioButtonView clickedView) {
        for (View view : C46047i1.m145298a(this)) {
            if (view instanceof EGDSRadioButtonView) {
                boolean zM123810e = Intrinsics.m123810e(view, clickedView);
                EGDSRadioButton eGDSRadioButton = (EGDSRadioButton) view.findViewById(C18376R.id.radio_button);
                eGDSRadioButton.setChecked(zM123810e);
                eGDSRadioButton.setSelected(zM123810e);
            }
        }
    }

    /* renamed from: b */
    public final void m46670b() {
        addView(getErrorTextView(), 0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(final View child) {
        super.onViewAdded(child);
        if (child == null || !(child instanceof EGDSRadioButtonView)) {
            return;
        }
        ((EGDSRadioButtonView) child).findViewById(C18376R.id.radio_button_touch_target).setOnClickListener(new View.OnClickListener() { // from class: rd3.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EGDSRadioGroupView.m46669c(this.f255517d, child, view);
            }
        });
    }

    public final void setError(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        C36379h.f139664a.m108780d(getErrorTextView(), error);
    }

    public final void setViewModel(@NotNull EGDSRadioGroupViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        removeAllViews();
        m46670b();
        for (EGDSRadioButtonViewAttributes eGDSRadioButtonViewAttributes : viewModel.m213966a()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            addView(new EGDSRadioButtonView(context, eGDSRadioButtonViewAttributes));
        }
    }
}
