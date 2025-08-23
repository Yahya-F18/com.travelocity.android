package com.expedia.p125lx.infosite.date.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.date.interfaces.LXDateListener;
import com.expedia.p125lx.infosite.date.interfaces.LXSelectedDateListener;
import com.expedia.p125lx.infosite.date.viewmodel.LXDateButtonViewModel;
import com.expedia.p125lx.infosite.date.viewmodel.LXDateRangeWidgetViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXDateRangeWidget.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006!"}, m122960d2 = {"Lcom/expedia/lx/infosite/date/view/LXDateRangeWidget;", "Landroid/widget/HorizontalScrollView;", "Lcom/expedia/lx/infosite/date/interfaces/LXDateListener;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dateContainer", "Landroid/widget/LinearLayout;", "getDateContainer", "()Landroid/widget/LinearLayout;", "dateContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "selectDateListener", "Lcom/expedia/lx/infosite/date/interfaces/LXSelectedDateListener;", "<set-?>", "Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "selectFirstDateWithAvailabilities", "", "updateDateRangeWithSelectedDate", "selectedDate", "Lorg/joda/time/LocalDate;", "registerSelectDateListener", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXDateRangeWidget extends HorizontalScrollView implements LXDateListener {
    private static final long ANIMATION_DURATION = 500;

    /* renamed from: dateContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dateContainer;
    private LXSelectedDateListener selectDateListener;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXDateRangeWidget.class, "dateContainer", "getDateContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXDateRangeWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModel;", 0))};

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: LXDateRangeWidget.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/lx/infosite/date/view/LXDateRangeWidget$Companion;", "", "<init>", "()V", "ANIMATION_DURATION", "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXDateRangeWidget(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.dateContainer = KotterKnifeKt.bindView(this, C16007R.id.date_container);
        View.inflate(context, C16007R.layout.lx_date_range_widget, this);
        setHorizontalScrollBarEnabled(false);
        this.viewModel = new NotNullObservableProperty<LXDateRangeWidgetViewModel>() { // from class: com.expedia.lx.infosite.date.view.LXDateRangeWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXDateRangeWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXDateRangeWidgetViewModel lXDateRangeWidgetViewModel = newValue;
                this.this$0.getDateContainer().removeAllViews();
                C78332b<LXDateButtonViewModel> dateButtonViewModelStream = lXDateRangeWidgetViewModel.getDateButtonViewModelStream();
                final LXDateRangeWidget lXDateRangeWidget = this.this$0;
                dateButtonViewModelStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.date.view.LXDateRangeWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(LXDateButtonViewModel lXDateButtonViewModel) {
                        LXDateButton lXDateButton = (LXDateButton) C10637Ui.inflate(C16007R.layout.lx_date_button, lXDateRangeWidget.getDateContainer(), false);
                        lXDateButton.setViewModel(lXDateButtonViewModel);
                        lXDateRangeWidget.getDateContainer().addView(lXDateButton);
                    }
                });
                C78332b<Unit> selectFirstAvailableDateStream = lXDateRangeWidgetViewModel.getSelectFirstAvailableDateStream();
                final LXDateRangeWidget lXDateRangeWidget2 = this.this$0;
                selectFirstAvailableDateStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.date.view.LXDateRangeWidget$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXDateRangeWidget2.selectFirstDateWithAvailabilities();
                    }
                });
                C78332b<LocalDate> updateDateRangeStream = lXDateRangeWidgetViewModel.getUpdateDateRangeStream();
                final LXDateRangeWidget lXDateRangeWidget3 = this.this$0;
                updateDateRangeStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.date.view.LXDateRangeWidget$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(LocalDate localDate) {
                        LXDateRangeWidget lXDateRangeWidget4 = lXDateRangeWidget3;
                        Intrinsics.m123812g(localDate);
                        lXDateRangeWidget4.updateDateRangeWithSelectedDate(localDate);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getDateContainer() {
        return (LinearLayout) this.dateContainer.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectFirstDateWithAvailabilities() {
        final int i14;
        final int childCount = getDateContainer().getChildCount();
        final int dimension = (int) getResources().getDimension(C16007R.dimen.lx_offer_dates_container_width);
        int i15 = 0;
        while (true) {
            if (i15 >= childCount) {
                i14 = 0;
                break;
            } else {
                if (getDateContainer().getChildAt(i15).isEnabled()) {
                    View childAt = getDateContainer().getChildAt(i15);
                    Intrinsics.m123813h(childAt, "null cannot be cast to non-null type com.expedia.lx.infosite.date.view.LXDateButton");
                    i14 = i15 * dimension;
                    updateDateRangeWithSelectedDate(((LXDateButton) childAt).getViewModel().getDate());
                    break;
                }
                i15++;
            }
        }
        scrollTo(dimension * childCount, 0);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.lx.infosite.date.view.LXDateRangeWidget.selectFirstDateWithAvailabilities.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                LXDateRangeWidget.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                LXDateRangeWidget.this.scrollTo(dimension * childCount, 0);
            }
        });
        postDelayed(new Runnable() { // from class: com.expedia.lx.infosite.date.view.a
            @Override // java.lang.Runnable
            public final void run() {
                LXDateRangeWidget.selectFirstDateWithAvailabilities$lambda$1(this.f53191d, i14);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectFirstDateWithAvailabilities$lambda$1(LXDateRangeWidget lXDateRangeWidget, int i14) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(lXDateRangeWidget, "scrollX", i14);
        objectAnimatorOfInt.setDuration(500L);
        objectAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDateRangeWithSelectedDate(LocalDate selectedDate) {
        int childCount = getDateContainer().getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getDateContainer().getChildAt(i14);
            Intrinsics.m123813h(childAt, "null cannot be cast to non-null type com.expedia.lx.infosite.date.view.LXDateButton");
            LXDateButton lXDateButton = (LXDateButton) childAt;
            if (lXDateButton.getViewModel().getDate() == selectedDate) {
                lXDateButton.setButtonSelected(true);
                getViewModel().getBuildOffersStream().onNext(selectedDate);
                getViewModel().getTrackDateChange();
                LXSelectedDateListener lXSelectedDateListener = this.selectDateListener;
                if (lXSelectedDateListener == null) {
                    Intrinsics.m123828w("selectDateListener");
                    lXSelectedDateListener = null;
                }
                lXSelectedDateListener.onSelectedDateListener(selectedDate);
            } else {
                lXDateButton.setButtonSelected(false);
            }
        }
    }

    @NotNull
    public final LXDateRangeWidgetViewModel getViewModel() {
        return (LXDateRangeWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.expedia.p125lx.infosite.date.interfaces.LXDateListener
    public void onSelectedDateListener(@NotNull LocalDate localDate) {
        LXDateListener.DefaultImpls.onSelectedDateListener(this, localDate);
    }

    @Override // com.expedia.p125lx.infosite.date.interfaces.LXDateListener
    public void registerSelectDateListener(@NotNull LXSelectedDateListener selectDateListener) {
        Intrinsics.checkNotNullParameter(selectDateListener, "selectDateListener");
        LXDateListener.DefaultImpls.registerSelectDateListener(this, selectDateListener);
        this.selectDateListener = selectDateListener;
    }

    public final void setViewModel(@NotNull LXDateRangeWidgetViewModel lXDateRangeWidgetViewModel) {
        Intrinsics.checkNotNullParameter(lXDateRangeWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], lXDateRangeWidgetViewModel);
    }
}
