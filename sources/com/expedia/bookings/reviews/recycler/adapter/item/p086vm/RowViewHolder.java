package com.expedia.bookings.reviews.recycler.adapter.item.p086vm;

import android.view.View;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder;
import com.expedia.bookings.data.hotels.NewReview;
import com.expedia.bookings.data.hotels.ViewHolderData;
import com.expedia.bookings.data.p075lx.NewLXReview;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: RowViewHolder.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015R\u001b\u0010'\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0015R\u001b\u0010*\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0013\u001a\u0004\b)\u0010\u0015R\u001b\u0010-\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0013\u001a\u0004\b,\u0010\u0015R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/item/vm/RowViewHolder;", "Lcom/expedia/bookings/androidcommon/recycler/viewHolder/EGViewHolder;", "Landroid/view/View;", "root", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "rowViewModel", "<init>", "(Landroid/view/View;Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;)V", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "viewHolderData", "", "bindData", "(Lcom/expedia/bookings/data/hotels/ViewHolderData;)V", "onViewRecycled", "()V", "Landroid/view/View;", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "Lcom/eg/android/ui/components/TextView;", "ratingAndDescTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getRatingAndDescTextView", "()Lcom/eg/android/ui/components/TextView;", "ratingAndDescTextView", "authorTextView$delegate", "getAuthorTextView", "authorTextView", "dateTextView$delegate", "getDateTextView", "dateTextView", "Lcom/expedia/android/design/component/UDSLink;", "translateUDSLink$delegate", "getTranslateUDSLink", "()Lcom/expedia/android/design/component/UDSLink;", "translateUDSLink", "contentTextView$delegate", "getContentTextView", "contentTextView", "stayDurationTextView$delegate", "getStayDurationTextView", "stayDurationTextView", "reviewOnTextView$delegate", "getReviewOnTextView", "reviewOnTextView", "userLocationTextView$delegate", "getUserLocationTextView", "userLocationTextView", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class RowViewHolder extends EGViewHolder {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(RowViewHolder.class, "ratingAndDescTextView", "getRatingAndDescTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RowViewHolder.class, "authorTextView", "getAuthorTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RowViewHolder.class, "dateTextView", "getDateTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RowViewHolder.class, "translateUDSLink", "getTranslateUDSLink()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123848l(new PropertyReference1Impl(RowViewHolder.class, "contentTextView", "getContentTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RowViewHolder.class, "stayDurationTextView", "getStayDurationTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RowViewHolder.class, "reviewOnTextView", "getReviewOnTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RowViewHolder.class, "userLocationTextView", "getUserLocationTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: authorTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty authorTextView;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: contentTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty contentTextView;

    /* renamed from: dateTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dateTextView;

    /* renamed from: ratingAndDescTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty ratingAndDescTextView;

    /* renamed from: reviewOnTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty reviewOnTextView;

    @NotNull
    private final View root;

    @NotNull
    private final ReviewRowViewModel rowViewModel;

    /* renamed from: stayDurationTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stayDurationTextView;

    /* renamed from: translateUDSLink$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty translateUDSLink;

    /* renamed from: userLocationTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty userLocationTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RowViewHolder(@NotNull View root, @NotNull ReviewRowViewModel rowViewModel) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rowViewModel, "rowViewModel");
        this.root = root;
        this.rowViewModel = rowViewModel;
        this.ratingAndDescTextView = KotterKnifeKt.bindView(this, C10001R.id.review_rating_and_desc);
        this.authorTextView = KotterKnifeKt.bindView(this, C10001R.id.author);
        this.dateTextView = KotterKnifeKt.bindView(this, C10001R.id.date);
        this.translateUDSLink = KotterKnifeKt.bindView(this, C10001R.id.translate);
        this.contentTextView = KotterKnifeKt.bindView(this, C10001R.id.content);
        this.stayDurationTextView = KotterKnifeKt.bindView(this, C10001R.id.stay_duration);
        this.reviewOnTextView = KotterKnifeKt.bindView(this, C10001R.id.reviewedOn);
        this.userLocationTextView = KotterKnifeKt.bindView(this, C10001R.id.user_location);
        this.compositeDisposable = new C83961b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindData$lambda$0(final RowViewHolder rowViewHolder, final ViewHolderData viewHolderData, View view) {
        InterfaceC83962c interfaceC83962cSubscribe;
        C78331a<String> c78331aTranslateReview = rowViewHolder.rowViewModel.translateReview((NewReview) viewHolderData);
        if (c78331aTranslateReview == null || (interfaceC83962cSubscribe = c78331aTranslateReview.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.reviews.recycler.adapter.item.vm.RowViewHolder$bindData$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                this.this$0.getTranslateUDSLink().setTextAndVisibility(str);
                TextViewExtensionsKt.setTextAndVisibility(this.this$0.getContentTextView(), this.this$0.rowViewModel.getContent((NewReview) viewHolderData));
            }
        })) == null) {
            return;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, rowViewHolder.compositeDisposable);
    }

    private final TextView getAuthorTextView() {
        return (TextView) this.authorTextView.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getContentTextView() {
        return (TextView) this.contentTextView.getValue(this, $$delegatedProperties[4]);
    }

    private final TextView getDateTextView() {
        return (TextView) this.dateTextView.getValue(this, $$delegatedProperties[2]);
    }

    private final TextView getRatingAndDescTextView() {
        return (TextView) this.ratingAndDescTextView.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getReviewOnTextView() {
        return (TextView) this.reviewOnTextView.getValue(this, $$delegatedProperties[6]);
    }

    private final TextView getStayDurationTextView() {
        return (TextView) this.stayDurationTextView.getValue(this, $$delegatedProperties[5]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSLink getTranslateUDSLink() {
        return (UDSLink) this.translateUDSLink.getValue(this, $$delegatedProperties[3]);
    }

    private final TextView getUserLocationTextView() {
        return (TextView) this.userLocationTextView.getValue(this, $$delegatedProperties[7]);
    }

    @Override // com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder
    public void bindData(final ViewHolderData viewHolderData) {
        if (viewHolderData instanceof NewReview) {
            NewReview newReview = (NewReview) viewHolderData;
            TextViewExtensionsKt.setTextAndVisibility(getRatingAndDescTextView(), this.rowViewModel.getRatingWithDescription(newReview));
            getRatingAndDescTextView().setContentDescription(this.rowViewModel.getRatingAccessibilityLabel(newReview));
            TextViewExtensionsKt.setTextAndVisibility(getAuthorTextView(), this.rowViewModel.getAuthor(newReview));
            TextViewExtensionsKt.setTextAndVisibility(getDateTextView(), this.rowViewModel.getDate(newReview));
            getTranslateUDSLink().setTextAndVisibility(this.rowViewModel.getTranslateReviewCtaText(newReview));
            TextViewExtensionsKt.setTextAndVisibility(getContentTextView(), this.rowViewModel.getContent(newReview));
            TextViewExtensionsKt.setTextAndVisibility(getStayDurationTextView(), this.rowViewModel.getStayDuration(newReview));
            getTranslateUDSLink().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.reviews.recycler.adapter.item.vm.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RowViewHolder.bindData$lambda$0(this.f48978d, viewHolderData, view);
                }
            });
            return;
        }
        if (viewHolderData instanceof NewLXReview) {
            NewLXReview newLXReview = (NewLXReview) viewHolderData;
            TextViewExtensionsKt.setTextAndVisibility(getRatingAndDescTextView(), newLXReview.getRatingMessage());
            getRatingAndDescTextView().setContentDescription(this.rowViewModel.getRatingAccessiblityText(newLXReview.getRatingMessage()));
            TextViewExtensionsKt.setTextAndVisibility(getAuthorTextView(), newLXReview.getAuthor());
            TextViewExtensionsKt.setTextAndVisibility(getDateTextView(), newLXReview.getSubmissionDate());
            TextViewExtensionsKt.setTextAndVisibility(getContentTextView(), newLXReview.getText());
            TextViewExtensionsKt.setTextAndVisibility(getReviewOnTextView(), newLXReview.getReviewedOn());
            TextViewExtensionsKt.setTextAndVisibility(getUserLocationTextView(), newLXReview.getUserLocation());
            TextViewExtensionsKt.setTextAndVisibility(getStayDurationTextView(), newLXReview.getActivityDate());
        }
    }

    @Override // com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder
    public void onViewRecycled() {
        this.compositeDisposable.m264282e();
    }
}
