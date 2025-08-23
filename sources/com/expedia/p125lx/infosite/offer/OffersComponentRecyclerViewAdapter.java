package com.expedia.p125lx.infosite.offer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.recyclerview.widget.C4702h;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.data.p075lx.LazyOffersState;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.ViewInflaterSource;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.date.interfaces.LXDateListener;
import com.expedia.p125lx.infosite.date.interfaces.LXSelectedDateListener;
import com.expedia.p125lx.infosite.offer.OffersComponentRecyclerViewAdapter;
import com.expedia.p125lx.infosite.offer.viewholder.offer.view.LXSDUIOfferViewHolder;
import com.expedia.p125lx.infosite.offer.viewmodel.OffersComponentRecyclerViewAdapterViewModel;
import com.expedia.p125lx.infosite.view.LXVisibilityTracker;
import com.expedia.p125lx.tracking.LXInfositeTracking;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import hi1.ActivityOfferLazyQueryParams;
import hi1.C32129g;
import hz2.C33416e;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p658v0.C76975c;
import p707wk.Offers;
import p707wk.OffersListComponent;
import uz2.AbstractC76863d;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: OffersComponentRecyclerViewAdapter.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\nH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00022\b\b\u0001\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0010058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R$\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u001008j\b\u0012\u0004\u0012\u00020\u0010`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R+\u0010F\u001a\u00020>2\u0006\u0010?\u001a\u00020>8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006G"}, m122960d2 = {"Lcom/expedia/lx/infosite/offer/OffersComponentRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/expedia/lx/infosite/date/interfaces/LXDateListener;", "Lcom/expedia/bookings/utils/ViewInflaterSource;", "layoutInflater", "Landroid/app/Activity;", "activity", "<init>", "(Lcom/expedia/bookings/utils/ViewInflaterSource;Landroid/app/Activity;)V", "", "Landroid/view/View;", "visibleViews", "", "handleVisibleViews", "(Ljava/util/List;)V", "", "resId", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "createView", "(ILandroid/view/ViewGroup;)Landroid/view/View;", "Lwk/cb;", "items", "submitItems", "Lorg/joda/time/LocalDate;", "selectedDate", "onSelectedDateListener", "(Lorg/joda/time/LocalDate;)V", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "cleanUp", "()V", "Lcom/expedia/bookings/utils/ViewInflaterSource;", "", "adapterItems", "Ljava/util/List;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/lx/infosite/view/LXVisibilityTracker;", "mVisibilityTracker$delegate", "Lkotlin/Lazy;", "getMVisibilityTracker", "()Lcom/expedia/lx/infosite/view/LXVisibilityTracker;", "mVisibilityTracker", "Ljava/util/WeakHashMap;", "mViewPositionMap", "Ljava/util/WeakHashMap;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "offerTrackArrayList", "Ljava/util/HashSet;", "mSelectedDate", "Lorg/joda/time/LocalDate;", "Lcom/expedia/lx/infosite/offer/viewmodel/OffersComponentRecyclerViewAdapterViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/infosite/offer/viewmodel/OffersComponentRecyclerViewAdapterViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/offer/viewmodel/OffersComponentRecyclerViewAdapterViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class OffersComponentRecyclerViewAdapter extends RecyclerView.AbstractC4670h<RecyclerView.AbstractC4667e0> implements LXDateListener {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(OffersComponentRecyclerViewAdapter.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/offer/viewmodel/OffersComponentRecyclerViewAdapterViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final List<Offers> adapterItems;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final ViewInflaterSource layoutInflater;
    private LocalDate mSelectedDate;

    @NotNull
    private final WeakHashMap<View, Integer> mViewPositionMap;

    /* renamed from: mVisibilityTracker$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mVisibilityTracker;

    @NotNull
    private final HashSet<Integer> offerTrackArrayList;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    public OffersComponentRecyclerViewAdapter(@NotNull ViewInflaterSource layoutInflater, @NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.layoutInflater = layoutInflater;
        this.adapterItems = new ArrayList();
        this.compositeDisposable = new C83961b();
        this.mVisibilityTracker = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.offer.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OffersComponentRecyclerViewAdapter.mVisibilityTracker_delegate$lambda$0(activity);
            }
        });
        this.mViewPositionMap = new WeakHashMap<>();
        this.offerTrackArrayList = new HashSet<>();
        this.viewModel = new NotNullObservableProperty<OffersComponentRecyclerViewAdapterViewModel>() { // from class: com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(OffersComponentRecyclerViewAdapterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                C78332b<OffersListComponent> sharedUIOffersComponentResponseStream = newValue.getSharedUIOffersComponentResponseStream();
                final OffersComponentRecyclerViewAdapter offersComponentRecyclerViewAdapter = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = sharedUIOffersComponentResponseStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(OffersListComponent offersListComponent) {
                        List listM123527n;
                        offersComponentRecyclerViewAdapter.offerTrackArrayList.clear();
                        OffersComponentRecyclerViewAdapter offersComponentRecyclerViewAdapter2 = offersComponentRecyclerViewAdapter;
                        List<OffersListComponent.Offer> listM251391c = offersListComponent.m251391c();
                        if (listM251391c != null) {
                            List<OffersListComponent.Offer> list = listM251391c;
                            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                listM123527n.add(((OffersListComponent.Offer) it.next()).getOffers());
                            }
                        } else {
                            listM123527n = null;
                        }
                        if (listM123527n == null) {
                            listM123527n = C41063f.m123527n();
                        }
                        offersComponentRecyclerViewAdapter2.submitItems(listM123527n);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.compositeDisposable);
            }
        };
        getMVisibilityTracker().setVisibilityTrackerListener(new LXVisibilityTracker.VisibilityTrackerListener() { // from class: com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter.1
            @Override // com.expedia.lx.infosite.view.LXVisibilityTracker.VisibilityTrackerListener
            public void onVisibilityChanged(List<? extends View> visibleViews, List<? extends View> invisibleViews) {
                Intrinsics.checkNotNullParameter(visibleViews, "visibleViews");
                Intrinsics.checkNotNullParameter(invisibleViews, "invisibleViews");
                OffersComponentRecyclerViewAdapter.this.handleVisibleViews(visibleViews);
            }
        });
    }

    private final View createView(int resId, ViewGroup parent) {
        return this.layoutInflater.inflate(resId, parent, false);
    }

    private final LXVisibilityTracker getMVisibilityTracker() {
        return (LXVisibilityTracker) this.mVisibilityTracker.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleVisibleViews(List<? extends View> visibleViews) {
        Iterator<? extends View> it = visibleViews.iterator();
        while (it.hasNext()) {
            Integer num = this.mViewPositionMap.get(it.next());
            if (!CollectionsKt.m123339k0(this.offerTrackArrayList, num) && num != null) {
                this.offerTrackArrayList.add(Integer.valueOf(num.intValue()));
                LXInfositeTracking.INSTANCE.trackLXOfferSectionScroll(num.intValue() + 1, this.adapterItems.size(), this.mSelectedDate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXVisibilityTracker mVisibilityTracker_delegate$lambda$0(Activity activity) {
        return new LXVisibilityTracker(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submitItems(final List<Offers> items) {
        C4702h.e eVarM22503b = C4702h.m22503b(new C4702h.b() { // from class: com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter$submitItems$diff$1
            @Override // androidx.recyclerview.widget.C4702h.b
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                return Intrinsics.m123810e(this.this$0.adapterItems.get(oldItemPosition), items.get(newItemPosition));
            }

            @Override // androidx.recyclerview.widget.C4702h.b
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                return Intrinsics.m123810e(((Offers) this.this$0.adapterItems.get(oldItemPosition)).getCreateTripAction(), items.get(newItemPosition).getCreateTripAction());
            }

            @Override // androidx.recyclerview.widget.C4702h.b
            public int getNewListSize() {
                return items.size();
            }

            @Override // androidx.recyclerview.widget.C4702h.b
            public int getOldListSize() {
                return this.this$0.adapterItems.size();
            }
        });
        Intrinsics.checkNotNullExpressionValue(eVarM22503b, "calculateDiff(...)");
        this.adapterItems.clear();
        this.adapterItems.addAll(items);
        eVarM22503b.m22516c(this);
    }

    public final void cleanUp() {
        this.compositeDisposable.m264282e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.adapterItems.size();
    }

    @NotNull
    public final OffersComponentRecyclerViewAdapterViewModel getViewModel() {
        return (OffersComponentRecyclerViewAdapterViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull RecyclerView.AbstractC4667e0 holder, @SuppressLint({"RecyclerView"}) final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((ComposeView) holder.itemView.findViewById(C16007R.id.lx_offer_card_compose_view)).setContent(C76975c.m241306c(-121134207, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter.onBindViewHolder.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-121134207, i14, -1, "com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter.onBindViewHolder.<anonymous> (OffersComponentRecyclerViewAdapter.kt:90)");
                }
                AbstractC76863d.Loading loading = new AbstractC76863d.Loading(null, null, 2, null);
                interfaceC3048a.mo12271u(555138216);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C53513x2.m167685f(loading, null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC53449i1.setValue(new AbstractC76863d.Success(OffersComponentRecyclerViewAdapter.this.adapterItems.get(position), false, null, null, C41077t.m123590j(), 14, null));
                C33416e c33416e = C33416e.f126056a;
                final OffersComponentRecyclerViewAdapter offersComponentRecyclerViewAdapter = OffersComponentRecyclerViewAdapter.this;
                final int i15 = position;
                c33416e.m99020b(C76975c.m241308e(-1443126999, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter.onBindViewHolder.1.1

                    /* compiled from: OffersComponentRecyclerViewAdapter.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter$onBindViewHolder$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C895111 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ InterfaceC53449i1<AbstractC76863d<Offers>> $cardOffer;
                        final /* synthetic */ int $position;
                        final /* synthetic */ OffersComponentRecyclerViewAdapter this$0;

                        public C895111(InterfaceC53449i1<AbstractC76863d<Offers>> interfaceC53449i1, OffersComponentRecyclerViewAdapter offersComponentRecyclerViewAdapter, int i14) {
                            this.$cardOffer = interfaceC53449i1;
                            this.this$0 = offersComponentRecyclerViewAdapter;
                            this.$position = i14;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(OffersComponentRecyclerViewAdapter offersComponentRecyclerViewAdapter, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            offersComponentRecyclerViewAdapter.getViewModel().getPrepareCreateTripResponseStream().onNext(it);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Offers invoke$lambda$3$lambda$2(OffersComponentRecyclerViewAdapter offersComponentRecyclerViewAdapter, int i14, final InterfaceC53449i1 interfaceC53449i1, ActivityOfferLazyQueryParams params, final Offers offer) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(offer, "offer");
                            offersComponentRecyclerViewAdapter.getViewModel().applyOfferFilters(params.getOfferId(), params.getActivityOfferFilterInput(), new AbstractC35179c<LazyOffersState>() { // from class: com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter$onBindViewHolder$1$1$1$2$1$1
                                @Override // ws3.InterfaceC80856x
                                public void onError(Throwable e14) {
                                    Intrinsics.checkNotNullParameter(e14, "e");
                                }

                                @Override // ws3.InterfaceC80856x
                                public void onNext(LazyOffersState offersState) {
                                    Intrinsics.checkNotNullParameter(offersState, "offersState");
                                    if (offersState instanceof LazyOffersState.Error) {
                                        return;
                                    }
                                    if (Intrinsics.m123810e(offersState, LazyOffersState.Loading.INSTANCE)) {
                                        interfaceC53449i1.setValue(new AbstractC76863d.Loading(null, null, 2, null));
                                        return;
                                    }
                                    if (!(offersState instanceof LazyOffersState.Success)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    InterfaceC53449i1<AbstractC76863d<Offers>> interfaceC53449i12 = interfaceC53449i1;
                                    Offers data = ((LazyOffersState.Success) offersState).getData();
                                    if (data == null) {
                                        data = offer;
                                    }
                                    interfaceC53449i12.setValue(new AbstractC76863d.Success(data, false, null, null, C41077t.m123590j(), 14, null));
                                }

                                @Override // ws3.InterfaceC80856x
                                public void onComplete() {
                                }
                            });
                            return (Offers) offersComponentRecyclerViewAdapter.adapterItems.get(i14);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1681226644, i14, -1, "com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter.onBindViewHolder.<anonymous>.<anonymous>.<anonymous> (OffersComponentRecyclerViewAdapter.kt:95)");
                            }
                            InterfaceC53449i1<AbstractC76863d<Offers>> interfaceC53449i1 = this.$cardOffer;
                            interfaceC3048a.mo12271u(-1951218533);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final OffersComponentRecyclerViewAdapter offersComponentRecyclerViewAdapter = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.lx.infosite.offer.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OffersComponentRecyclerViewAdapter.C160721.AnonymousClass1.C895111.invoke$lambda$1$lambda$0(offersComponentRecyclerViewAdapter, (String) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            Function1 function1 = (Function1) objMo12199O;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(-1951214020);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12283y(this.$position);
                            final OffersComponentRecyclerViewAdapter offersComponentRecyclerViewAdapter2 = this.this$0;
                            final int i15 = this.$position;
                            final InterfaceC53449i1<AbstractC76863d<Offers>> interfaceC53449i12 = this.$cardOffer;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new Function2() { // from class: com.expedia.lx.infosite.offer.c
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return OffersComponentRecyclerViewAdapter.C160721.AnonymousClass1.C895111.invoke$lambda$3$lambda$2(offersComponentRecyclerViewAdapter2, i15, interfaceC53449i12, (ActivityOfferLazyQueryParams) obj, (Offers) obj2);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            interfaceC3048a.mo12262r();
                            C32129g.m95158b(interfaceC53449i1, function1, (Function2) objMo12199O2, interfaceC3048a, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1443126999, i16, -1, "com.expedia.lx.infosite.offer.OffersComponentRecyclerViewAdapter.onBindViewHolder.<anonymous>.<anonymous> (OffersComponentRecyclerViewAdapter.kt:94)");
                        }
                        kotlin.Function0.m31514c(C76975c.m241308e(1681226644, true, new C895111(interfaceC53449i1, offersComponentRecyclerViewAdapter, i15), interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        this.mViewPositionMap.put(holder.itemView, Integer.valueOf(position));
        LXVisibilityTracker mVisibilityTracker = getMVisibilityTracker();
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        mVisibilityTracker.addView(itemView, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new LXSDUIOfferViewHolder(createView(C16007R.layout.lx_shared_ui_offers_adapter_item, parent));
    }

    @Override // com.expedia.p125lx.infosite.date.interfaces.LXDateListener
    public void onSelectedDateListener(@NotNull LocalDate selectedDate) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        LXDateListener.DefaultImpls.onSelectedDateListener(this, selectedDate);
        this.mSelectedDate = selectedDate;
    }

    @Override // com.expedia.p125lx.infosite.date.interfaces.LXDateListener
    public void registerSelectDateListener(@NotNull LXSelectedDateListener lXSelectedDateListener) {
        LXDateListener.DefaultImpls.registerSelectDateListener(this, lXSelectedDateListener);
    }

    public final void setViewModel(@NotNull OffersComponentRecyclerViewAdapterViewModel offersComponentRecyclerViewAdapterViewModel) {
        Intrinsics.checkNotNullParameter(offersComponentRecyclerViewAdapterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], offersComponentRecyclerViewAdapterViewModel);
    }
}
