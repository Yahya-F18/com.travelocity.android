package com.expedia.bookings.tripplanning;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.AnimatorSource;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.google.gson.C19427e;
import mr3.InterfaceC53110b;
import xs3.C83961b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class TripPlanningFoldersActivity_MembersInjector implements InterfaceC53110b<TripPlanningFoldersActivity> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AnimatorSource> animatorSourceProvider;
    private final InterfaceC83974a<C83961b> compositeDisposableProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<ImageLoader> imageLoaderProvider;
    private final InterfaceC83974a<EGLayoutInflater> layoutInflaterProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningFoldersActivityViewModel> tripPlanningFoldersActivityViewModelProvider;

    public TripPlanningFoldersActivity_MembersInjector(InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<TripPlanningFoldersActivityViewModel> interfaceC83974a2, InterfaceC83974a<C83961b> interfaceC83974a3, InterfaceC83974a<ImageLoader> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<IFetchResources> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8, InterfaceC83974a<AnimatorSource> interfaceC83974a9, InterfaceC83974a<EGLayoutInflater> interfaceC83974a10) {
        this.gsonProvider = interfaceC83974a;
        this.tripPlanningFoldersActivityViewModelProvider = interfaceC83974a2;
        this.compositeDisposableProvider = interfaceC83974a3;
        this.imageLoaderProvider = interfaceC83974a4;
        this.abTestEvaluatorProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
        this.fetchResourcesProvider = interfaceC83974a7;
        this.featureSourceProvider = interfaceC83974a8;
        this.animatorSourceProvider = interfaceC83974a9;
        this.layoutInflaterProvider = interfaceC83974a10;
    }

    public static InterfaceC53110b<TripPlanningFoldersActivity> create(InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<TripPlanningFoldersActivityViewModel> interfaceC83974a2, InterfaceC83974a<C83961b> interfaceC83974a3, InterfaceC83974a<ImageLoader> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<IFetchResources> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8, InterfaceC83974a<AnimatorSource> interfaceC83974a9, InterfaceC83974a<EGLayoutInflater> interfaceC83974a10) {
        return new TripPlanningFoldersActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static void injectAbTestEvaluator(TripPlanningFoldersActivity tripPlanningFoldersActivity, ABTestEvaluator aBTestEvaluator) {
        tripPlanningFoldersActivity.abTestEvaluator = aBTestEvaluator;
    }

    public static void injectAnimatorSource(TripPlanningFoldersActivity tripPlanningFoldersActivity, AnimatorSource animatorSource) {
        tripPlanningFoldersActivity.animatorSource = animatorSource;
    }

    public static void injectCompositeDisposable(TripPlanningFoldersActivity tripPlanningFoldersActivity, C83961b c83961b) {
        tripPlanningFoldersActivity.compositeDisposable = c83961b;
    }

    public static void injectFeatureSource(TripPlanningFoldersActivity tripPlanningFoldersActivity, FeatureSource featureSource) {
        tripPlanningFoldersActivity.featureSource = featureSource;
    }

    public static void injectFetchResources(TripPlanningFoldersActivity tripPlanningFoldersActivity, IFetchResources iFetchResources) {
        tripPlanningFoldersActivity.fetchResources = iFetchResources;
    }

    public static void injectGson(TripPlanningFoldersActivity tripPlanningFoldersActivity, C19427e c19427e) {
        tripPlanningFoldersActivity.gson = c19427e;
    }

    public static void injectImageLoader(TripPlanningFoldersActivity tripPlanningFoldersActivity, ImageLoader imageLoader) {
        tripPlanningFoldersActivity.imageLoader = imageLoader;
    }

    public static void injectLayoutInflater(TripPlanningFoldersActivity tripPlanningFoldersActivity, EGLayoutInflater eGLayoutInflater) {
        tripPlanningFoldersActivity.layoutInflater = eGLayoutInflater;
    }

    public static void injectStringSource(TripPlanningFoldersActivity tripPlanningFoldersActivity, StringSource stringSource) {
        tripPlanningFoldersActivity.stringSource = stringSource;
    }

    public static void injectTripPlanningFoldersActivityViewModel(TripPlanningFoldersActivity tripPlanningFoldersActivity, TripPlanningFoldersActivityViewModel tripPlanningFoldersActivityViewModel) {
        tripPlanningFoldersActivity.tripPlanningFoldersActivityViewModel = tripPlanningFoldersActivityViewModel;
    }

    public void injectMembers(TripPlanningFoldersActivity tripPlanningFoldersActivity) {
        injectGson(tripPlanningFoldersActivity, this.gsonProvider.get());
        injectTripPlanningFoldersActivityViewModel(tripPlanningFoldersActivity, this.tripPlanningFoldersActivityViewModelProvider.get());
        injectCompositeDisposable(tripPlanningFoldersActivity, this.compositeDisposableProvider.get());
        injectImageLoader(tripPlanningFoldersActivity, this.imageLoaderProvider.get());
        injectAbTestEvaluator(tripPlanningFoldersActivity, this.abTestEvaluatorProvider.get());
        injectStringSource(tripPlanningFoldersActivity, this.stringSourceProvider.get());
        injectFetchResources(tripPlanningFoldersActivity, this.fetchResourcesProvider.get());
        injectFeatureSource(tripPlanningFoldersActivity, this.featureSourceProvider.get());
        injectAnimatorSource(tripPlanningFoldersActivity, this.animatorSourceProvider.get());
        injectLayoutInflater(tripPlanningFoldersActivity, this.layoutInflaterProvider.get());
    }
}
