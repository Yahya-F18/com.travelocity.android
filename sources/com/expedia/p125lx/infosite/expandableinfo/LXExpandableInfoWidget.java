package com.expedia.p125lx.infosite.expandableinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.animation.TranslateYAnimator;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.util.AnimUtils;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.activityinfo.view.LXEnlistedInfoWidget;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: LXExpandableInfoWidget.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u00104\u001a\u000205H\u0002R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b%\u0010&R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b)\u0010&R+\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020,8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00067"}, m122960d2 = {"Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "infoTitleText", "Lcom/eg/android/ui/components/TextView;", "getInfoTitleText", "()Lcom/eg/android/ui/components/TextView;", "infoTitleText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "enlistedInfoWidget", "Lcom/expedia/lx/infosite/activityinfo/view/LXEnlistedInfoWidget;", "getEnlistedInfoWidget", "()Lcom/expedia/lx/infosite/activityinfo/view/LXEnlistedInfoWidget;", "enlistedInfoWidget$delegate", "readMoreIcon", "Landroid/widget/ImageButton;", "getReadMoreIcon", "()Landroid/widget/ImageButton;", "readMoreIcon$delegate", "isDescriptionExpanded", "", "()Z", "setDescriptionExpanded", "(Z)V", "descriptionHeight", "", "getDescriptionHeight", "()I", "descriptionHeight$delegate", "Lkotlin/Lazy;", "slideDownAnimator", "Lcom/expedia/bookings/androidcommon/animation/TranslateYAnimator;", "getSlideDownAnimator", "()Lcom/expedia/bookings/androidcommon/animation/TranslateYAnimator;", "slideDownAnimator$delegate", "slideUpAnimator", "getSlideUpAnimator", "slideUpAnimator$delegate", "<set-?>", "Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "handleReadMoreClick", "", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXExpandableInfoWidget extends LinearLayout {
    private static final long animationDuration = 100;

    /* renamed from: descriptionHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy descriptionHeight;

    /* renamed from: enlistedInfoWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty enlistedInfoWidget;

    /* renamed from: infoTitleText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infoTitleText;
    private boolean isDescriptionExpanded;

    /* renamed from: readMoreIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty readMoreIcon;

    /* renamed from: slideDownAnimator$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy slideDownAnimator;

    /* renamed from: slideUpAnimator$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy slideUpAnimator;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXExpandableInfoWidget.class, "infoTitleText", "getInfoTitleText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXExpandableInfoWidget.class, "enlistedInfoWidget", "getEnlistedInfoWidget()Lcom/expedia/lx/infosite/activityinfo/view/LXEnlistedInfoWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXExpandableInfoWidget.class, "readMoreIcon", "getReadMoreIcon()Landroid/widget/ImageButton;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXExpandableInfoWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/expandableinfo/LXExpandableInfoWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXExpandableInfoWidget(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.infoTitleText = KotterKnifeKt.bindView(this, C16007R.id.info_title_text);
        this.enlistedInfoWidget = KotterKnifeKt.bindView(this, C16007R.id.enlisted_info_widget);
        this.readMoreIcon = KotterKnifeKt.bindView(this, C16007R.id.read_more_icon);
        this.descriptionHeight = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.expandableinfo.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(LXExpandableInfoWidget.descriptionHeight_delegate$lambda$0(this.f53196d));
            }
        });
        this.slideDownAnimator = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.expandableinfo.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXExpandableInfoWidget.slideDownAnimator_delegate$lambda$3(this.f53197d);
            }
        });
        this.slideUpAnimator = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.expandableinfo.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXExpandableInfoWidget.slideUpAnimator_delegate$lambda$6(this.f53198d);
            }
        });
        View.inflate(context, C16007R.layout.lx_expandable_info_widget, this);
        setOnClickListener(new View.OnClickListener() { // from class: com.expedia.lx.infosite.expandableinfo.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53199d.handleReadMoreClick();
            }
        });
        this.viewModel = new NotNullObservableProperty<LXExpandableInfoWidgetViewModel>() { // from class: com.expedia.lx.infosite.expandableinfo.LXExpandableInfoWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXExpandableInfoWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXExpandableInfoWidgetViewModel lXExpandableInfoWidgetViewModel = newValue;
                this.this$0.getEnlistedInfoWidget().setViewModel(lXExpandableInfoWidgetViewModel.getEnlistedInfoWidgetViewModel());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXExpandableInfoWidgetViewModel.getTitleStream(), this.this$0.getInfoTitleText());
                ObservableViewExtensionsKt.subscribeContentDescription(lXExpandableInfoWidgetViewModel.getContentDescStream(), this.this$0.getInfoTitleText());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int descriptionHeight_delegate$lambda$0(LXExpandableInfoWidget lXExpandableInfoWidget) {
        return lXExpandableInfoWidget.getEnlistedInfoWidget().getHeight();
    }

    private final TranslateYAnimator getSlideDownAnimator() {
        return (TranslateYAnimator) this.slideDownAnimator.getValue();
    }

    private final TranslateYAnimator getSlideUpAnimator() {
        return (TranslateYAnimator) this.slideUpAnimator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleReadMoreClick() {
        if (this.isDescriptionExpanded) {
            AnimUtils.reverseRotate(getReadMoreIcon());
            getSlideUpAnimator().start();
            getViewModel().getContentDescStream().onNext(getViewModel().getCollapsedContentDescription());
            getViewModel().trackLinkLXExpandableWidgetCollapse();
        } else {
            AnimUtils.rotate(getReadMoreIcon());
            getSlideDownAnimator().start();
            getViewModel().trackLinkLXExpandableWidgetExpand();
            getViewModel().getContentDescStream().onNext(getViewModel().getExpandedContentDescription());
        }
        this.isDescriptionExpanded = !this.isDescriptionExpanded;
        announceForAccessibility(getInfoTitleText().getContentDescription());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TranslateYAnimator slideDownAnimator_delegate$lambda$3(final LXExpandableInfoWidget lXExpandableInfoWidget) {
        return new TranslateYAnimator(lXExpandableInfoWidget.getEnlistedInfoWidget(), -lXExpandableInfoWidget.getDescriptionHeight(), 0.0f, Long.valueOf(animationDuration), new Function0() { // from class: com.expedia.lx.infosite.expandableinfo.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXExpandableInfoWidget.slideDownAnimator_delegate$lambda$3$lambda$1(this.f53200d);
            }
        }, new Function0() { // from class: com.expedia.lx.infosite.expandableinfo.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXExpandableInfoWidget.slideDownAnimator_delegate$lambda$3$lambda$2(this.f53201d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit slideDownAnimator_delegate$lambda$3$lambda$1(LXExpandableInfoWidget lXExpandableInfoWidget) {
        lXExpandableInfoWidget.getEnlistedInfoWidget().setVisibility(0);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit slideDownAnimator_delegate$lambda$3$lambda$2(LXExpandableInfoWidget lXExpandableInfoWidget) {
        C78332b<Unit> expandViewClickStream = lXExpandableInfoWidget.getViewModel().getExpandViewClickStream();
        Unit unit = Unit.f159932a;
        expandViewClickStream.onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TranslateYAnimator slideUpAnimator_delegate$lambda$6(final LXExpandableInfoWidget lXExpandableInfoWidget) {
        return new TranslateYAnimator(lXExpandableInfoWidget.getEnlistedInfoWidget(), 0.0f, -lXExpandableInfoWidget.getDescriptionHeight(), Long.valueOf(animationDuration), new Function0() { // from class: com.expedia.lx.infosite.expandableinfo.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXExpandableInfoWidget.slideUpAnimator_delegate$lambda$6$lambda$4(this.f53194d);
            }
        }, new Function0() { // from class: com.expedia.lx.infosite.expandableinfo.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXExpandableInfoWidget.slideUpAnimator_delegate$lambda$6$lambda$5(this.f53195d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit slideUpAnimator_delegate$lambda$6$lambda$4(LXExpandableInfoWidget lXExpandableInfoWidget) {
        lXExpandableInfoWidget.getEnlistedInfoWidget().setVisibility(8);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit slideUpAnimator_delegate$lambda$6$lambda$5(LXExpandableInfoWidget lXExpandableInfoWidget) {
        C78332b<Unit> collapseViewClickStream = lXExpandableInfoWidget.getViewModel().getCollapseViewClickStream();
        Unit unit = Unit.f159932a;
        collapseViewClickStream.onNext(unit);
        return unit;
    }

    public final int getDescriptionHeight() {
        return ((Number) this.descriptionHeight.getValue()).intValue();
    }

    @NotNull
    public final LXEnlistedInfoWidget getEnlistedInfoWidget() {
        return (LXEnlistedInfoWidget) this.enlistedInfoWidget.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getInfoTitleText() {
        return (TextView) this.infoTitleText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ImageButton getReadMoreIcon() {
        return (ImageButton) this.readMoreIcon.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final LXExpandableInfoWidgetViewModel getViewModel() {
        return (LXExpandableInfoWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    /* renamed from: isDescriptionExpanded, reason: from getter */
    public final boolean getIsDescriptionExpanded() {
        return this.isDescriptionExpanded;
    }

    public final void setDescriptionExpanded(boolean z14) {
        this.isDescriptionExpanded = z14;
    }

    public final void setViewModel(@NotNull LXExpandableInfoWidgetViewModel lXExpandableInfoWidgetViewModel) {
        Intrinsics.checkNotNullParameter(lXExpandableInfoWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], lXExpandableInfoWidgetViewModel);
    }
}
