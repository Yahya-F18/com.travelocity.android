package com.expedia.bookings.tripplanning;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.p090vo.TripPlanningArgs;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.AnimatorSource;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expediagroup.egds.tokens.C18515R;
import com.google.gson.C19427e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: TripPlanningFoldersActivity.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 g2\u00020\u0001:\u0001gB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010Q\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001b\u0010a\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010Y\u001a\u0004\b_\u0010`R\u001b\u0010f\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010Y\u001a\u0004\bd\u0010e¨\u0006h"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningFoldersActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/google/gson/e;", "gson", "Lcom/google/gson/e;", "getGson", "()Lcom/google/gson/e;", "setGson", "(Lcom/google/gson/e;)V", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersActivityViewModel;", "tripPlanningFoldersActivityViewModel", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersActivityViewModel;", "getTripPlanningFoldersActivityViewModel", "()Lcom/expedia/bookings/tripplanning/TripPlanningFoldersActivityViewModel;", "setTripPlanningFoldersActivityViewModel", "(Lcom/expedia/bookings/tripplanning/TripPlanningFoldersActivityViewModel;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "setCompositeDisposable", "(Lxs3/b;)V", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "imageLoader", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "getImageLoader", "()Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "setImageLoader", "(Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "setAbTestEvaluator", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getFetchResources", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "setFetchResources", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "getFeatureSource", "()Lcom/expedia/bookings/features/FeatureSource;", "setFeatureSource", "(Lcom/expedia/bookings/features/FeatureSource;)V", "Lcom/expedia/bookings/utils/AnimatorSource;", "animatorSource", "Lcom/expedia/bookings/utils/AnimatorSource;", "getAnimatorSource", "()Lcom/expedia/bookings/utils/AnimatorSource;", "setAnimatorSource", "(Lcom/expedia/bookings/utils/AnimatorSource;)V", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "layoutInflater", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "getLayoutInflater", "()Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "setLayoutInflater", "(Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;)V", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "onRefreshListener", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "getOnRefreshListener", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "setOnRefreshListener", "(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V", "Lcom/expedia/android/design/component/UDSToolbar;", "tripPlanningFoldersToolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getTripPlanningFoldersToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "tripPlanningFoldersToolbar", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "tripPlanningSwipeRefreshLayout$delegate", "getTripPlanningSwipeRefreshLayout", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "tripPlanningSwipeRefreshLayout", "Landroidx/recyclerview/widget/RecyclerView;", "tripPlanningRecyclerView$delegate", "getTripPlanningRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "tripPlanningRecyclerView", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningFoldersActivity extends Hilt_TripPlanningFoldersActivity {

    @NotNull
    private static final String FILTER_CRITERIA = "FILTER_CRITERIA";
    public ABTestEvaluator abTestEvaluator;
    public AnimatorSource animatorSource;
    public C83961b compositeDisposable;
    public FeatureSource featureSource;
    public IFetchResources fetchResources;
    public C19427e gson;
    public ImageLoader imageLoader;
    public EGLayoutInflater layoutInflater;
    private SwipeRefreshLayout.InterfaceC4786j onRefreshListener;
    public StringSource stringSource;
    public TripPlanningFoldersActivityViewModel tripPlanningFoldersActivityViewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TripPlanningFoldersActivity.class, "tripPlanningFoldersToolbar", "getTripPlanningFoldersToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripPlanningFoldersActivity.class, "tripPlanningSwipeRefreshLayout", "getTripPlanningSwipeRefreshLayout()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(TripPlanningFoldersActivity.class, "tripPlanningRecyclerView", "getTripPlanningRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: tripPlanningFoldersToolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tripPlanningFoldersToolbar = KotterKnifeKt.bindView(this, C9869R.id.trip_planning_folders_toolbar);

    /* renamed from: tripPlanningSwipeRefreshLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tripPlanningSwipeRefreshLayout = KotterKnifeKt.bindView(this, C9869R.id.trip_planning_swipe_refresh_layout);

    /* renamed from: tripPlanningRecyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tripPlanningRecyclerView = KotterKnifeKt.bindView(this, C9869R.id.trip_planning_folders_recycler_view);

    /* compiled from: TripPlanningFoldersActivity.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningFoldersActivity$Companion;", "", "<init>", "()V", TripPlanningFoldersActivity.FILTER_CRITERIA, "", "launchIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "filterCriteria", "Lcom/expedia/bookings/vo/TripPlanningArgs;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent launchIntent(@NotNull Context context, @NotNull TripPlanningArgs filterCriteria) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(filterCriteria, "filterCriteria");
            Intent intentPutExtra = new Intent(context, (Class<?>) TripPlanningFoldersActivity.class).putExtra(TripPlanningFoldersActivity.FILTER_CRITERIA, filterCriteria);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        private Companion() {
        }
    }

    private final UDSToolbar getTripPlanningFoldersToolbar() {
        return (UDSToolbar) this.tripPlanningFoldersToolbar.getValue(this, $$delegatedProperties[0]);
    }

    private final RecyclerView getTripPlanningRecyclerView() {
        return (RecyclerView) this.tripPlanningRecyclerView.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SwipeRefreshLayout getTripPlanningSwipeRefreshLayout() {
        return (SwipeRefreshLayout) this.tripPlanningSwipeRefreshLayout.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        if (aBTestEvaluator != null) {
            return aBTestEvaluator;
        }
        Intrinsics.m123828w("abTestEvaluator");
        return null;
    }

    @NotNull
    public final AnimatorSource getAnimatorSource() {
        AnimatorSource animatorSource = this.animatorSource;
        if (animatorSource != null) {
            return animatorSource;
        }
        Intrinsics.m123828w("animatorSource");
        return null;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        C83961b c83961b = this.compositeDisposable;
        if (c83961b != null) {
            return c83961b;
        }
        Intrinsics.m123828w("compositeDisposable");
        return null;
    }

    @NotNull
    public final FeatureSource getFeatureSource() {
        FeatureSource featureSource = this.featureSource;
        if (featureSource != null) {
            return featureSource;
        }
        Intrinsics.m123828w("featureSource");
        return null;
    }

    @NotNull
    public final IFetchResources getFetchResources() {
        IFetchResources iFetchResources = this.fetchResources;
        if (iFetchResources != null) {
            return iFetchResources;
        }
        Intrinsics.m123828w("fetchResources");
        return null;
    }

    @NotNull
    public final C19427e getGson() {
        C19427e c19427e = this.gson;
        if (c19427e != null) {
            return c19427e;
        }
        Intrinsics.m123828w("gson");
        return null;
    }

    @NotNull
    public final ImageLoader getImageLoader() {
        ImageLoader imageLoader = this.imageLoader;
        if (imageLoader != null) {
            return imageLoader;
        }
        Intrinsics.m123828w("imageLoader");
        return null;
    }

    @Override // android.app.Activity
    @NotNull
    public final EGLayoutInflater getLayoutInflater() {
        EGLayoutInflater eGLayoutInflater = this.layoutInflater;
        if (eGLayoutInflater != null) {
            return eGLayoutInflater;
        }
        Intrinsics.m123828w("layoutInflater");
        return null;
    }

    public final SwipeRefreshLayout.InterfaceC4786j getOnRefreshListener() {
        return this.onRefreshListener;
    }

    @NotNull
    public final StringSource getStringSource() {
        StringSource stringSource = this.stringSource;
        if (stringSource != null) {
            return stringSource;
        }
        Intrinsics.m123828w("stringSource");
        return null;
    }

    @NotNull
    public final TripPlanningFoldersActivityViewModel getTripPlanningFoldersActivityViewModel() {
        TripPlanningFoldersActivityViewModel tripPlanningFoldersActivityViewModel = this.tripPlanningFoldersActivityViewModel;
        if (tripPlanningFoldersActivityViewModel != null) {
            return tripPlanningFoldersActivityViewModel;
        }
        Intrinsics.m123828w("tripPlanningFoldersActivityViewModel");
        return null;
    }

    @Override // com.expedia.bookings.tripplanning.Hilt_TripPlanningFoldersActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Parcelable parcelable;
        super.onCreate(savedInstanceState);
        setContentView(C9869R.layout.trip_planning_folders_activity);
        getTripPlanningFoldersToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.tripplanning.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f49414d.onBackPressed();
            }
        });
        final TripPlanningFoldersViewModel tripPlanningFoldersViewModel = getTripPlanningFoldersActivityViewModel().getTripPlanningFoldersViewModel();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(FILTER_CRITERIA, TripPlanningArgs.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(FILTER_CRITERIA);
            if (!(parcelableExtra instanceof TripPlanningArgs)) {
                parcelableExtra = null;
            }
            parcelable = (TripPlanningArgs) parcelableExtra;
        }
        if (parcelable == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        TripPlanningArgs tripPlanningArgs = (TripPlanningArgs) parcelable;
        final String gaiaId = tripPlanningArgs.getGaiaId();
        final String startDate = tripPlanningArgs.getStartDate();
        final String endDate = tripPlanningArgs.getEndDate();
        final String tripName = tripPlanningArgs.getTripName();
        final String regionType = tripPlanningArgs.getRegionType();
        getTripPlanningFoldersToolbar().setToolbarTitle(tripName);
        tripPlanningFoldersViewModel.update(gaiaId, startDate, endDate, tripName, regionType);
        getTripPlanningFoldersActivityViewModel().trackTripPlanningFoldersPageLoad(gaiaId);
        getTripPlanningSwipeRefreshLayout().setEnabled(true);
        getTripPlanningSwipeRefreshLayout().setColorSchemeColors(getFetchResources().colorCompat(C18515R.color.accent__2));
        this.onRefreshListener = new SwipeRefreshLayout.InterfaceC4786j() { // from class: com.expedia.bookings.tripplanning.b
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC4786j
            public final void onRefresh() {
                tripPlanningFoldersViewModel.pullRefreshUpdate(gaiaId, startDate, endDate, tripName, regionType);
            }
        };
        getTripPlanningSwipeRefreshLayout().setOnRefreshListener(this.onRefreshListener);
        InterfaceC83962c interfaceC83962cSubscribe = tripPlanningFoldersViewModel.isInitialLoading().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersActivity.onCreate.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean loading) {
                Intrinsics.checkNotNullParameter(loading, "loading");
                TripPlanningFoldersActivity.this.getTripPlanningSwipeRefreshLayout().setEnabled(!loading.booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe2 = tripPlanningFoldersViewModel.getStopPullToRefreshLoading().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersActivity.onCreate.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TripPlanningFoldersActivity.this.getTripPlanningSwipeRefreshLayout().setRefreshing(false);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
        final TripPlanningFoldersAdapter tripPlanningFoldersAdapter = new TripPlanningFoldersAdapter(getImageLoader(), getAnimatorSource(), getLayoutInflater());
        RecyclerView tripPlanningRecyclerView = getTripPlanningRecyclerView();
        tripPlanningRecyclerView.setAdapter(tripPlanningFoldersAdapter);
        tripPlanningRecyclerView.setHasFixedSize(true);
        Resources resources = tripPlanningRecyclerView.getResources();
        if (resources == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        tripPlanningRecyclerView.addItemDecoration(new TripPlanningDecoration(resources));
        tripPlanningRecyclerView.setItemAnimator(null);
        InterfaceC83962c interfaceC83962cSubscribe3 = tripPlanningFoldersViewModel.getListItems().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersActivity.onCreate.6
            @Override // zs3.InterfaceC88517g
            public final void accept(List<LaunchDataItem> list) {
                tripPlanningFoldersAdapter.submitList(list);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, getCompositeDisposable());
        final View viewFindViewById = findViewById(C9869R.id.loading_overlay);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        InterfaceC83962c interfaceC83962cSubscribe4 = tripPlanningFoldersViewModel.isInitialLoading().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersActivity.onCreate.7
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                viewFindViewById.setVisibility(it.booleanValue() ? 0 : 8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, getCompositeDisposable());
        final View viewFindViewById2 = findViewById(C9869R.id.error_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((UDSButton) viewFindViewById2.findViewById(C9869R.id.error_go_back_button)).setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.tripplanning.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f49421d.onBackPressed();
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe5 = tripPlanningFoldersViewModel.isError().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersActivity.onCreate.9
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                viewFindViewById2.setVisibility(it.booleanValue() ? 0 : 8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, getCompositeDisposable());
    }

    @Override // com.expedia.bookings.tripplanning.Hilt_TripPlanningFoldersActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        getCompositeDisposable().dispose();
        this.onRefreshListener = null;
        getTripPlanningFoldersActivityViewModel().onDestroy();
        RecyclerView.AbstractC4670h adapter = getTripPlanningRecyclerView().getAdapter();
        Intrinsics.m123813h(adapter, "null cannot be cast to non-null type com.expedia.bookings.tripplanning.TripPlanningFoldersAdapter");
        ((TripPlanningFoldersAdapter) adapter).onDestroy();
        super.onDestroy();
    }

    public final void setAbTestEvaluator(@NotNull ABTestEvaluator aBTestEvaluator) {
        Intrinsics.checkNotNullParameter(aBTestEvaluator, "<set-?>");
        this.abTestEvaluator = aBTestEvaluator;
    }

    public final void setAnimatorSource(@NotNull AnimatorSource animatorSource) {
        Intrinsics.checkNotNullParameter(animatorSource, "<set-?>");
        this.animatorSource = animatorSource;
    }

    public final void setCompositeDisposable(@NotNull C83961b c83961b) {
        Intrinsics.checkNotNullParameter(c83961b, "<set-?>");
        this.compositeDisposable = c83961b;
    }

    public final void setFeatureSource(@NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(featureSource, "<set-?>");
        this.featureSource = featureSource;
    }

    public final void setFetchResources(@NotNull IFetchResources iFetchResources) {
        Intrinsics.checkNotNullParameter(iFetchResources, "<set-?>");
        this.fetchResources = iFetchResources;
    }

    public final void setGson(@NotNull C19427e c19427e) {
        Intrinsics.checkNotNullParameter(c19427e, "<set-?>");
        this.gson = c19427e;
    }

    public final void setImageLoader(@NotNull ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "<set-?>");
        this.imageLoader = imageLoader;
    }

    public final void setLayoutInflater(@NotNull EGLayoutInflater eGLayoutInflater) {
        Intrinsics.checkNotNullParameter(eGLayoutInflater, "<set-?>");
        this.layoutInflater = eGLayoutInflater;
    }

    public final void setOnRefreshListener(SwipeRefreshLayout.InterfaceC4786j interfaceC4786j) {
        this.onRefreshListener = interfaceC4786j;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }

    public final void setTripPlanningFoldersActivityViewModel(@NotNull TripPlanningFoldersActivityViewModel tripPlanningFoldersActivityViewModel) {
        Intrinsics.checkNotNullParameter(tripPlanningFoldersActivityViewModel, "<set-?>");
        this.tripPlanningFoldersActivityViewModel = tripPlanningFoldersActivityViewModel;
    }
}
