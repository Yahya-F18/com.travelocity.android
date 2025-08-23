package com.expedia.bookings.itin.confirmation.celebratoryheader;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: CelebratoryHeaderView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "celebratoryIllustration", "Landroid/widget/ImageView;", "getCelebratoryIllustration", "()Landroid/widget/ImageView;", "celebratoryIllustration$delegate", "Lkotlin/properties/ReadOnlyProperty;", "alternateIllustration", "getAlternateIllustration", "alternateIllustration$delegate", "celebratoryText", "Landroid/widget/TextView;", "getCelebratoryText", "()Landroid/widget/TextView;", "celebratoryText$delegate", "<set-?>", "Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CelebratoryHeaderView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CelebratoryHeaderView.class, "celebratoryIllustration", "getCelebratoryIllustration()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CelebratoryHeaderView.class, "alternateIllustration", "getAlternateIllustration()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CelebratoryHeaderView.class, "celebratoryText", "getCelebratoryText()Landroid/widget/TextView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CelebratoryHeaderView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: alternateIllustration$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty alternateIllustration;

    /* renamed from: celebratoryIllustration$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty celebratoryIllustration;

    /* renamed from: celebratoryText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty celebratoryText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CelebratoryHeaderView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.celebratoryIllustration = KotterKnifeKt.bindView(this, C9867R.id.confirmation_celebratory_header_illustration);
        this.alternateIllustration = KotterKnifeKt.bindView(this, C9867R.id.confirmation_alternate_header_illustration);
        this.celebratoryText = KotterKnifeKt.bindView(this, C9867R.id.confirmation_celebratory_text);
        this.viewModel = new NotNullObservableProperty<CelebratoryHeaderViewModel>() { // from class: com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(CelebratoryHeaderViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                CelebratoryHeaderViewModel celebratoryHeaderViewModel = newValue;
                final CelebratoryHeaderView celebratoryHeaderView = this.this$0;
                celebratoryHeaderViewModel.setUseCelebratoryIllustration(new Function0<Unit>() { // from class: com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderView$viewModel$2$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        celebratoryHeaderView.getCelebratoryIllustration().setVisibility(0);
                        celebratoryHeaderView.getAlternateIllustration().setVisibility(8);
                    }
                });
                final CelebratoryHeaderView celebratoryHeaderView2 = this.this$0;
                celebratoryHeaderViewModel.setUseAlternateIllustration(new Function0<Unit>() { // from class: com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderView$viewModel$2$2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        celebratoryHeaderView2.getAlternateIllustration().setVisibility(0);
                        celebratoryHeaderView2.getCelebratoryIllustration().setVisibility(8);
                    }
                });
                final CelebratoryHeaderView celebratoryHeaderView3 = this.this$0;
                celebratoryHeaderViewModel.setUpdateCelebratoryText(new Function1<String, Unit>() { // from class: com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderView$viewModel$2$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        celebratoryHeaderView3.getCelebratoryText().setText(it);
                    }
                });
            }
        };
    }

    @NotNull
    public final ImageView getAlternateIllustration() {
        return (ImageView) this.alternateIllustration.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final ImageView getCelebratoryIllustration() {
        return (ImageView) this.celebratoryIllustration.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getCelebratoryText() {
        return (TextView) this.celebratoryText.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final CelebratoryHeaderViewModel getViewModel() {
        return (CelebratoryHeaderViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    public final void setViewModel(@NotNull CelebratoryHeaderViewModel celebratoryHeaderViewModel) {
        Intrinsics.checkNotNullParameter(celebratoryHeaderViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], celebratoryHeaderViewModel);
    }
}
