package com.expediagroup.egds.components.core.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ib3.C33998c;
import java.util.Iterator;
import java.util.List;
import jb3.C36379h;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p423m3.C46047i1;
import sb3.EGDSCheckBoxGroupViewModel;
import sb3.EGDSCheckboxAttributes;

/* compiled from: EGDSCheckBoxGroupView.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R(\u0010/\u001a\u0004\u0018\u00010\b2\b\u0010,\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010\n\"\u0004\b.\u0010\u0016R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b0\u0010\n¨\u00061"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSCheckBoxGroupView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getFirstCheckboxError", "()Ljava/lang/CharSequence;", "Lsb3/f;", "viewModel", "", "setViewModel", "(Lsb3/f;)V", "Landroid/view/View;", "view", "onViewAdded", "(Landroid/view/View;)V", "error", "b", "(Ljava/lang/CharSequence;)V", "d", "Landroid/util/AttributeSet;", "", "", "e", "Ljava/util/List;", "childIds", "Lib3/c;", PhoneLaunchActivity.TAG, "Lib3/c;", "root", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "g", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "groupHeading", "h", "groupError", "Landroid/widget/LinearLayout;", "i", "Landroid/widget/LinearLayout;", "container", TextNodeElement.JSON_PROPERTY_TEXT, "getHeading", "setHeading", "heading", "getError", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSCheckBoxGroupView extends ConstraintLayout {

    /* renamed from: j */
    public static final int f58743j = 8;

    /* renamed from: d, reason: from kotlin metadata */
    public final AttributeSet attributeSet;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> childIds;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C33998c root;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView groupHeading;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView groupError;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout container;

    /* compiled from: EGDSCheckBoxGroupView.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/View;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSCheckBoxGroupView$a */
    public static final class C18476a extends Lambda implements Function1<View, CharSequence> {

        /* renamed from: d */
        public static final C18476a f58750d = new C18476a();

        public C18476a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull View it) {
            Intrinsics.checkNotNullParameter(it, "it");
            EGDSCheckboxView eGDSCheckboxView = it instanceof EGDSCheckboxView ? (EGDSCheckboxView) it : null;
            if (eGDSCheckboxView != null) {
                return eGDSCheckboxView.getError();
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGDSCheckBoxGroupView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attributeSet = attributeSet;
        this.childIds = C41063f.m123530q(Integer.valueOf(C18376R.id.checkboxGroupContainer), Integer.valueOf(C18376R.id.checkboxGroupError), Integer.valueOf(C18376R.id.checkboxGroupHeader));
        C33998c c33998cM101159b = C33998c.m101159b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c33998cM101159b, "inflate(...)");
        this.root = c33998cM101159b;
        EGDSTextView checkboxGroupHeader = c33998cM101159b.f128995d;
        Intrinsics.checkNotNullExpressionValue(checkboxGroupHeader, "checkboxGroupHeader");
        this.groupHeading = checkboxGroupHeader;
        EGDSTextView checkboxGroupError = c33998cM101159b.f128994c;
        Intrinsics.checkNotNullExpressionValue(checkboxGroupError, "checkboxGroupError");
        this.groupError = checkboxGroupError;
        LinearLayout checkboxGroupContainer = c33998cM101159b.f128993b;
        Intrinsics.checkNotNullExpressionValue(checkboxGroupContainer, "checkboxGroupContainer");
        this.container = checkboxGroupContainer;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSCheckBoxGroupView);
        setHeading(typedArrayObtainStyledAttributes.getText(C18376R.styleable.EGDSCheckBoxGroupView_heading));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final CharSequence getFirstCheckboxError() {
        Object next;
        Iterator it = SequencesKt___SequencesKt.m130122B(C46047i1.m145298a(this.container), C18476a.f58750d).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!StringsKt.m130339n0((CharSequence) next)) {
                break;
            }
        }
        return (CharSequence) next;
    }

    /* renamed from: b */
    public final void m46587b(CharSequence error) {
        C36379h.f139664a.m108780d(this.groupError, error);
    }

    public final CharSequence getError() {
        return this.groupError.getText();
    }

    public final CharSequence getHeading() {
        return this.groupHeading.getText();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view == null || this.childIds.contains(Integer.valueOf(view.getId())) || !(view instanceof EGDSCheckboxView)) {
            return;
        }
        removeView(view);
        this.container.addView(view);
        ((EGDSCheckboxView) view).setGroupHeading(getHeading());
        m46587b(getFirstCheckboxError());
    }

    public final void setHeading(CharSequence charSequence) {
        C36379h.f139664a.m108780d(this.groupHeading, charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setViewModel(@NotNull EGDSCheckBoxGroupViewModel viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.container.removeAllViews();
        C36379h.f139664a.m108780d(this.groupHeading, viewModel.getHeading());
        for (EGDSCheckboxAttributes eGDSCheckboxAttributes : viewModel.m213917a()) {
            eGDSCheckboxAttributes.m213929k(viewModel.getHeading());
            LinearLayout linearLayout = this.container;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            EGDSCheckboxView eGDSCheckboxView = new EGDSCheckboxView(context, null, 2, 0 == true ? 1 : 0);
            eGDSCheckboxView.m46596i(eGDSCheckboxAttributes);
            linearLayout.addView(eGDSCheckboxView);
        }
        m46587b(getFirstCheckboxError());
    }
}
