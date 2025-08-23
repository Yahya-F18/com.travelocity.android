package com.expedia.p125lx.searchresults;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC4708n;
import androidx.recyclerview.widget.C4697c;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.loading.LoadingViewHolder;
import com.expedia.bookings.androidcommon.recycler.viewHolder.UDSMessagingCardViewHolder;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.searchresults.LXAdapterItem;
import com.expedia.p125lx.searchresults.header.HeaderViewHolder;
import com.expedia.p125lx.searchresults.noresultheading.NoResultHeadingViewHolder;
import com.expedia.p125lx.searchresults.onekey.OneKeyViewHolder;
import com.expedia.p125lx.searchresults.viewmodel.LXResultsRecyclerAdapterViewModel;
import com.expedia.p125lx.survey.LXQualtricsConstants;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p475of.ActivityMessagingCard;
import vt3.C78331a;
import zs3.InterfaceC88517g;

/* compiled from: LXResultsRecyclerAdapter.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bB\u0011\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u001f\u0010\u001e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R+\u00106\u001a\u00020.2\u0006\u0010/\u001a\u00020.8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXResultsRecyclerAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroidx/recyclerview/widget/c;", "config", "<init>", "(Landroidx/recyclerview/widget/c;)V", "()V", "Ljava/util/concurrent/Executor;", "executor", "(Ljava/util/concurrent/Executor;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "createLoadingViewHolder", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$e0;", "createHeaderViewHolder", "createActivityViewHolder", "createNoResultViewHolder", "createMessagingCard", "Lcom/expedia/bookings/androidcommon/recycler/viewHolder/UDSMessagingCardViewHolder;", "holder", "Lcom/expedia/lx/searchresults/LXAdapterItem$MessagingCard;", "info", "", "bindMessagingCard", "(Lcom/expedia/bookings/androidcommon/recycler/viewHolder/UDSMessagingCardViewHolder;Lcom/expedia/lx/searchresults/LXAdapterItem$MessagingCard;)V", "createOneKeyViewHolder", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "position", "getItemViewType", "(I)I", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "onViewRecycled", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtricsSurvey", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "getQualtricsSurvey", "()Lcom/expedia/bookings/survey/QualtricsSurvey;", "setQualtricsSurvey", "(Lcom/expedia/bookings/survey/QualtricsSurvey;)V", "Lcom/expedia/lx/searchresults/viewmodel/LXResultsRecyclerAdapterViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/LXResultsRecyclerAdapterViewModel;", "setViewModel", "(Lcom/expedia/lx/searchresults/viewmodel/LXResultsRecyclerAdapterViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXResultsRecyclerAdapter extends AbstractC4708n<LXAdapterItem, RecyclerView.AbstractC4667e0> {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(LXResultsRecyclerAdapter.class, "viewModel", "getViewModel()Lcom/expedia/lx/searchresults/viewmodel/LXResultsRecyclerAdapterViewModel;", 0))};
    public static final int $stable = 8;
    public QualtricsSurvey qualtricsSurvey;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    private LXResultsRecyclerAdapter(C4697c<LXAdapterItem> c4697c) {
        super(c4697c);
        this.viewModel = new NotNullObservableProperty<LXResultsRecyclerAdapterViewModel>() { // from class: com.expedia.lx.searchresults.LXResultsRecyclerAdapter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXResultsRecyclerAdapterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXResultsRecyclerAdapterViewModel lXResultsRecyclerAdapterViewModel = newValue;
                this.this$0.setQualtricsSurvey(lXResultsRecyclerAdapterViewModel.getLxDependencySource().getQualtricsSurvey());
                C78331a<List<LXAdapterItem>> adapterItemsStream = lXResultsRecyclerAdapterViewModel.getAdapterItemsStream();
                final LXResultsRecyclerAdapter lXResultsRecyclerAdapter = this.this$0;
                adapterItemsStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.LXResultsRecyclerAdapter$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<LXAdapterItem> list) {
                        lXResultsRecyclerAdapter.submitList(list);
                    }
                });
            }
        };
    }

    private final void bindMessagingCard(UDSMessagingCardViewHolder holder, LXAdapterItem.MessagingCard info) {
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NamedDrawableFinder namedDrawableFinder = new NamedDrawableFinder(context);
        UDSMessagingCard messagingCard = holder.getMessagingCard();
        messagingCard.setHeading(info.getTitle());
        messagingCard.setBody(info.getSubtitle());
        messagingCard.setBottomLink(info.getPrimaryButtonText());
        ActivityMessagingCard.Analytics1 analytics = info.getAnalytics();
        if (analytics != null) {
            getViewModel().getNoResultHeadingTrackStream().onNext(analytics);
        }
        messagingCard.setLeftIconImageWithBackground(namedDrawableFinder.getIconDrawableFromName(info.getIcon()));
        final ActivityMessagingCard.ClickAction primaryButtonAction = info.getPrimaryButtonAction();
        if (primaryButtonAction != null) {
            messagingCard.setBottomLinkClickListener(new View.OnClickListener() { // from class: com.expedia.lx.searchresults.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LXResultsRecyclerAdapter.bindMessagingCard$lambda$4$lambda$3$lambda$2(this.f53289d, primaryButtonAction, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindMessagingCard$lambda$4$lambda$3$lambda$2(LXResultsRecyclerAdapter lXResultsRecyclerAdapter, ActivityMessagingCard.ClickAction clickAction, View view) {
        lXResultsRecyclerAdapter.getViewModel().getPrimaryAction().onNext(clickAction);
    }

    private final RecyclerView.AbstractC4667e0 createActivityViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C16007R.layout.section_lx_search_row, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new ActivityViewHolder(viewInflate);
    }

    private final RecyclerView.AbstractC4667e0 createHeaderViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C16007R.layout.lx_activity_count_header_cell, parent, false);
        Intrinsics.m123812g(viewInflate);
        HeaderViewHolder headerViewHolder = new HeaderViewHolder(viewInflate);
        headerViewHolder.setViewModel(getViewModel().getHeaderViewHolderViewModel());
        return headerViewHolder;
    }

    private final RecyclerView.AbstractC4667e0 createLoadingViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C10001R.layout.search_results_loading_cell, parent, false);
        viewInflate.setContentDescription(parent.getContext().getString(C16007R.string.lx_searching_things_to_do));
        Intrinsics.m123812g(viewInflate);
        return new LoadingViewHolder(viewInflate);
    }

    private final RecyclerView.AbstractC4667e0 createMessagingCard(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C10001R.layout.messaging_card_holder, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new UDSMessagingCardViewHolder(viewInflate);
    }

    private final RecyclerView.AbstractC4667e0 createNoResultViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C16007R.layout.lx_no_result_heading_row, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new NoResultHeadingViewHolder(viewInflate);
    }

    private final RecyclerView.AbstractC4667e0 createOneKeyViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C16007R.layout.lx_search_results_onekey_cell, parent, false);
        Intrinsics.m123812g(viewInflate);
        OneKeyViewHolder oneKeyViewHolder = new OneKeyViewHolder(viewInflate);
        oneKeyViewHolder.setViewModel(getViewModel().getOneKeyViewHolderViewModel());
        return oneKeyViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        return getItem(position).getKey();
    }

    @NotNull
    public final QualtricsSurvey getQualtricsSurvey() {
        QualtricsSurvey qualtricsSurvey = this.qualtricsSurvey;
        if (qualtricsSurvey != null) {
            return qualtricsSurvey;
        }
        Intrinsics.m123828w("qualtricsSurvey");
        return null;
    }

    @NotNull
    public final LXResultsRecyclerAdapterViewModel getViewModel() {
        return (LXResultsRecyclerAdapterViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull final RecyclerView.AbstractC4667e0 holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LXAdapterItem item = getItem(position);
        if (holder instanceof LoadingViewHolder) {
            LoadingViewHolder loadingViewHolder = (LoadingViewHolder) holder;
            loadingViewHolder.setAnimator(getViewModel().getLxDependencySource().getAnimationAnimatorSource().setupLoadingAnimation(loadingViewHolder.getBackgroundImageView(), position % 2 == 0));
            return;
        }
        if (holder instanceof HeaderViewHolder) {
            HeaderViewHolder headerViewHolder = (HeaderViewHolder) holder;
            headerViewHolder.resetView();
            Intrinsics.m123813h(item, "null cannot be cast to non-null type com.expedia.lx.searchresults.LXAdapterItem.Header");
            LXAdapterItem.Header header = (LXAdapterItem.Header) item;
            headerViewHolder.getViewModel().getHeaderInfo().onNext(new LXAdapterItem.Header(header.getSearchType(), header.getActivitiesCount(), header.getSwpPrimaryText(), header.getSwpSecondaryText(), header.getHasResultsLoaded(), header.getSortDisclaimer()));
            return;
        }
        if (holder instanceof ActivityViewHolder) {
            Intrinsics.m123813h(item, "null cannot be cast to non-null type com.expedia.lx.searchresults.LXAdapterItem.ActivityItemBEX");
            ActivityViewHolder activityViewHolder = (ActivityViewHolder) holder;
            activityViewHolder.setViewModel(getViewModel().activityViewHolderViewModel());
            activityViewHolder.getViewModel().getActivityInfoStream().onNext((LXAdapterItem.ActivityItemBEX) item);
            getViewModel().getAdapterItemsStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.LXResultsRecyclerAdapter.onBindViewHolder.1
                @Override // zs3.InterfaceC88517g
                public final void accept(List<? extends LXAdapterItem> list) {
                    Intrinsics.m123812g(list);
                    if (position == (list.size() * 30) / 100 && this.getViewModel().shouldShowQualtricsSurveyEGTnL()) {
                        QualtricsSurvey qualtricsSurvey = this.getQualtricsSurvey();
                        Context context = holder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        qualtricsSurvey.showSurvey(context, "SV_5hVUJyx0VnmpeZM", LXQualtricsConstants.INTERCEPT_ID);
                    }
                }
            });
            return;
        }
        if (holder instanceof UDSMessagingCardViewHolder) {
            Intrinsics.m123813h(item, "null cannot be cast to non-null type com.expedia.lx.searchresults.LXAdapterItem.MessagingCard");
            bindMessagingCard((UDSMessagingCardViewHolder) holder, (LXAdapterItem.MessagingCard) item);
        } else if (holder instanceof NoResultHeadingViewHolder) {
            Intrinsics.m123813h(item, "null cannot be cast to non-null type com.expedia.lx.searchresults.LXAdapterItem.NoResultHeadingCard");
            ((NoResultHeadingViewHolder) holder).setHeader(((LXAdapterItem.NoResultHeadingCard) item).getTitle());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            return createHeaderViewHolder(parent);
        }
        if (viewType == 1) {
            return createActivityViewHolder(parent);
        }
        if (viewType == 2) {
            return createMessagingCard(parent);
        }
        if (viewType == 3) {
            return createLoadingViewHolder(parent);
        }
        if (viewType == 4) {
            return createOneKeyViewHolder(parent);
        }
        if (viewType == 5) {
            return createNoResultViewHolder(parent);
        }
        throw new UnsupportedOperationException("Did not recognise the viewType");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onViewRecycled(@NotNull RecyclerView.AbstractC4667e0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ActivityViewHolder) {
            ((ActivityViewHolder) holder).cleanUp();
        } else if (holder instanceof LoadingViewHolder) {
            ((LoadingViewHolder) holder).cancelAnimation();
        }
        super.onViewRecycled(holder);
    }

    public final void setQualtricsSurvey(@NotNull QualtricsSurvey qualtricsSurvey) {
        Intrinsics.checkNotNullParameter(qualtricsSurvey, "<set-?>");
        this.qualtricsSurvey = qualtricsSurvey;
    }

    public final void setViewModel(@NotNull LXResultsRecyclerAdapterViewModel lXResultsRecyclerAdapterViewModel) {
        Intrinsics.checkNotNullParameter(lXResultsRecyclerAdapterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], lXResultsRecyclerAdapterViewModel);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LXResultsRecyclerAdapter() {
        C4697c c4697cM22464a = new C4697c.a(LxAdapterItemDiffCallback.INSTANCE).m22464a();
        Intrinsics.checkNotNullExpressionValue(c4697cM22464a, "build(...)");
        this((C4697c<LXAdapterItem>) c4697cM22464a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LXResultsRecyclerAdapter(@NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        C4697c c4697cM22464a = new C4697c.a(LxAdapterItemDiffCallback.INSTANCE).m22465b(executor).m22464a();
        Intrinsics.checkNotNullExpressionValue(c4697cM22464a, "build(...)");
        this((C4697c<LXAdapterItem>) c4697cM22464a);
    }
}
