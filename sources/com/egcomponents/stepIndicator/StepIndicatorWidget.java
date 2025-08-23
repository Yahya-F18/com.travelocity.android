package com.egcomponents.stepIndicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C4707m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.egcomponents.stepIndicator.StepIndicatorWidget;
import com.expedia.android.design.component.UDSScrim;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.util.NotNullObservableProperty;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import n43.C53689h;
import o43.C56982a;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: StepIndicatorWidget.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002,-B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR+\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010'\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b%\u0010&R\u001b\u0010*\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010&¨\u0006."}, m122960d2 = {"Lcom/egcomponents/stepIndicator/StepIndicatorWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getLeftScrimAlpha", "()F", "getRightScrimAlpha", "", "g", "()V", "onDetachedFromWindow", "onAttachedToWindow", "Ln43/h;", "<set-?>", "d", "Lkotlin/properties/ReadWriteProperty;", "getStepIndicatorWidgetVM", "()Ln43/h;", "setStepIndicatorWidgetVM", "(Ln43/h;)V", "stepIndicatorWidgetVM", "Lxs3/c;", "e", "Lxs3/c;", "currentItemDisposable", "Landroidx/recyclerview/widget/RecyclerView;", PhoneLaunchActivity.TAG, "Lkotlin/Lazy;", "getRvFlightsStepsRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "rvFlightsStepsRecyclerView", "Lcom/expedia/android/design/component/UDSScrim;", "getUdsScrimOnFlightsStepsStart", "()Lcom/expedia/android/design/component/UDSScrim;", "udsScrimOnFlightsStepsStart", "h", "getUdsScrimOnFlightsStepsEnd", "udsScrimOnFlightsStepsEnd", "i", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class StepIndicatorWidget extends ConstraintLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty stepIndicatorWidgetVM;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC83962c currentItemDisposable;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy rvFlightsStepsRecyclerView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy udsScrimOnFlightsStepsStart;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy udsScrimOnFlightsStepsEnd;

    /* renamed from: j */
    public static final /* synthetic */ KProperty<Object>[] f46518j = {Reflection.m123844h(new MutablePropertyReference1Impl(StepIndicatorWidget.class, "stepIndicatorWidgetVM", "getStepIndicatorWidgetVM()Lcom/egcomponents/stepIndicator/StepIndicatorWidgetVM;", 0))};

    /* renamed from: k */
    public static final int f46519k = 8;

    /* compiled from: StepIndicatorWidget.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/egcomponents/stepIndicator/StepIndicatorWidget$a;", "Landroidx/recyclerview/widget/m;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "viewStart", "viewEnd", "boxStart", "boxEnd", "snapPreference", "calculateDtToFit", "(IIIII)I", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.egcomponents.stepIndicator.StepIndicatorWidget$a */
    public static final class C9501a extends C4707m {
        public C9501a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C4707m
        public int calculateDtToFit(int viewStart, int viewEnd, int boxStart, int boxEnd, int snapPreference) {
            return (boxStart + ((boxEnd - boxStart) / 2)) - (viewStart + ((viewEnd - viewStart) / 2));
        }
    }

    /* compiled from: StepIndicatorWidget.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.egcomponents.stepIndicator.StepIndicatorWidget$c */
    public static final class C9503c<T> implements InterfaceC88517g {

        /* renamed from: e */
        public final /* synthetic */ C9501a f46526e;

        public C9503c(C9501a c9501a) {
            this.f46526e = c9501a;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Integer num) {
            if (num == null || num.intValue() != 0) {
                int stepIndicatorListSize = StepIndicatorWidget.this.getStepIndicatorWidgetVM().getStepIndicatorListSize() - 1;
                if (num == null || num.intValue() != stepIndicatorListSize) {
                    this.f46526e.setTargetPosition(num.intValue());
                    RecyclerView.AbstractC4678p layoutManager = StepIndicatorWidget.this.getRvFlightsStepsRecyclerView().getLayoutManager();
                    Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    ((LinearLayoutManager) layoutManager).startSmoothScroll(this.f46526e);
                    return;
                }
            }
            RecyclerView rvFlightsStepsRecyclerView = StepIndicatorWidget.this.getRvFlightsStepsRecyclerView();
            Intrinsics.m123812g(num);
            rvFlightsStepsRecyclerView.scrollToPosition(num.intValue());
        }
    }

    /* compiled from: delegates.kt */
    @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, m122960d2 = {"com/expedia/bookings/util/DelegatesKt$notNullAndObservable$1", "Lcom/expedia/bookings/util/NotNullObservableProperty;", "newValue", "", "afterChange", "(Ljava/lang/Object;)V", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.egcomponents.stepIndicator.StepIndicatorWidget$d */
    public static final class C9504d extends NotNullObservableProperty<C53689h> {
        public C9504d() {
        }

        @Override // com.expedia.bookings.util.NotNullObservableProperty
        public void afterChange(C53689h newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            StepIndicatorWidget.this.m37151g();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepIndicatorWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stepIndicatorWidgetVM = new C9504d();
        this.rvFlightsStepsRecyclerView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: n43.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorWidget.m37148i(this.f215130d);
            }
        });
        this.udsScrimOnFlightsStepsStart = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: n43.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorWidget.m37150k(this.f215131d);
            }
        });
        this.udsScrimOnFlightsStepsEnd = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: n43.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorWidget.m37149j(this.f215132d);
            }
        });
        View.inflate(context, C9494R.layout.step_indicator, this);
    }

    private final float getLeftScrimAlpha() {
        RecyclerView.AbstractC4678p layoutManager = getRvFlightsStepsRecyclerView().getLayoutManager();
        Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() != 0) {
            return 1.0f;
        }
        return Math.max((getRvFlightsStepsRecyclerView().getChildAt(0).getX() * (-1)) / r2.getWidth(), 0.0f);
    }

    private final float getRightScrimAlpha() {
        int stepIndicatorListSize = getStepIndicatorWidgetVM().getStepIndicatorListSize() - 1;
        RecyclerView.AbstractC4678p layoutManager = getRvFlightsStepsRecyclerView().getLayoutManager();
        Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() != stepIndicatorListSize) {
            return 1.0f;
        }
        RecyclerView.AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition = getRvFlightsStepsRecyclerView().findViewHolderForAdapterPosition(stepIndicatorListSize);
        Intrinsics.m123812g(abstractC4667e0FindViewHolderForAdapterPosition);
        View itemView = abstractC4667e0FindViewHolderForAdapterPosition.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return Math.max(0.0f, (itemView.getRight() - getRvFlightsStepsRecyclerView().getWidth()) / itemView.getWidth());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getRvFlightsStepsRecyclerView() {
        Object value = this.rvFlightsStepsRecyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final UDSScrim getUdsScrimOnFlightsStepsEnd() {
        Object value = this.udsScrimOnFlightsStepsEnd.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSScrim) value;
    }

    private final UDSScrim getUdsScrimOnFlightsStepsStart() {
        Object value = this.udsScrimOnFlightsStepsStart.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSScrim) value;
    }

    /* renamed from: h */
    public static final void m37147h(StepIndicatorWidget stepIndicatorWidget, View view, int i14, int i15, int i16, int i17) {
        stepIndicatorWidget.getUdsScrimOnFlightsStepsStart().setAlpha(stepIndicatorWidget.getLeftScrimAlpha());
        stepIndicatorWidget.getUdsScrimOnFlightsStepsEnd().setAlpha(stepIndicatorWidget.getRightScrimAlpha());
    }

    /* renamed from: i */
    public static final RecyclerView m37148i(StepIndicatorWidget stepIndicatorWidget) {
        return (RecyclerView) stepIndicatorWidget.findViewById(C9494R.id.rvFlightsStepsRecyclerView);
    }

    /* renamed from: j */
    public static final UDSScrim m37149j(StepIndicatorWidget stepIndicatorWidget) {
        return (UDSScrim) stepIndicatorWidget.findViewById(C9494R.id.udsScrimOnFlightsStepsEnd);
    }

    /* renamed from: k */
    public static final UDSScrim m37150k(StepIndicatorWidget stepIndicatorWidget) {
        return (UDSScrim) stepIndicatorWidget.findViewById(C9494R.id.udsScrimOnFlightsStepsStart);
    }

    /* renamed from: g */
    public final void m37151g() {
        RecyclerView rvFlightsStepsRecyclerView = getRvFlightsStepsRecyclerView();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        rvFlightsStepsRecyclerView.setLayoutManager(linearLayoutManager);
        getRvFlightsStepsRecyclerView().setAdapter(new C56982a(getStepIndicatorWidgetVM().m168359c()));
        getRvFlightsStepsRecyclerView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: n43.g
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i14, int i15, int i16, int i17) {
                StepIndicatorWidget.m37147h(this.f215133a, view, i14, i15, i16, i17);
            }
        });
        this.currentItemDisposable = getStepIndicatorWidgetVM().m168358b().subscribe(new C9503c(new C9501a(getContext())));
        getStepIndicatorWidgetVM().m168361e();
    }

    @NotNull
    public final C53689h getStepIndicatorWidgetVM() {
        return (C53689h) this.stepIndicatorWidgetVM.getValue(this, f46518j[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            m37151g();
        } catch (Exception e14) {
            C78546a.INSTANCE.mo246636a("Error initializing adapter, error: " + e14, new Object[0]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC83962c interfaceC83962c = this.currentItemDisposable;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        getRvFlightsStepsRecyclerView().setAdapter(null);
    }

    public final void setStepIndicatorWidgetVM(@NotNull C53689h c53689h) {
        Intrinsics.checkNotNullParameter(c53689h, "<set-?>");
        this.stepIndicatorWidgetVM.setValue(this, f46518j[0], c53689h);
    }
}
