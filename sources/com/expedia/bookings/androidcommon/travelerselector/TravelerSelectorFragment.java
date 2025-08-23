package com.expedia.bookings.androidcommon.travelerselector;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.view.InterfaceC4139u;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.databinding.FragmentTravelerSelectorBinding;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.DoneButtonClickListener;
import com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorView;
import com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorViewModel;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorValidator;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.utils.CloneUtils;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;

/* compiled from: TravelerSelectorFragment.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 02\u00020\u0001:\u000210B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "bundle", "onSaveInstanceState", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;", "doneButtonListener", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;", "getDoneButtonListener$AndroidCommon_release", "()Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;", "setDoneButtonListener$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;)V", "Lcom/expedia/bookings/androidcommon/databinding/FragmentTravelerSelectorBinding;", "_binding", "Lcom/expedia/bookings/androidcommon/databinding/FragmentTravelerSelectorBinding;", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "config", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "info", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "tracker", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "getBinding", "()Lcom/expedia/bookings/androidcommon/databinding/FragmentTravelerSelectorBinding;", "binding", "Companion", "Builder", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TravelerSelectorFragment extends DialogInterfaceOnCancelListenerC4017l {

    @NotNull
    private static final String PRODUCT_FLAVOUR_FEATURE_CONFIG = "PRODUCT_FLAVOUR_FEATURE_CONFIG";

    @NotNull
    private static final String SET_UP_CONFIG = "SET_UP_CONFIG";

    @NotNull
    private static final String TRAVELERS_INFO = "TRAVELERS_INFO";

    @NotNull
    private static final String TRAVELER_TRACKER = "TRAVELER_TRACKER";
    private FragmentTravelerSelectorBinding _binding;
    private TravelerSelectorInputConfig config;
    private DoneButtonClickListener doneButtonListener;
    private TravelerSelectionInfo info;
    private ProductFlavourFeatureConfig productFlavourFeatureConfig;
    private TravelerSelectorTracker tracker;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment$Builder;", "", "<init>", "()V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;", "tracker", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "getTracker$AndroidCommon_release", "()Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "setTracker$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;)V", "config", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "getConfig$AndroidCommon_release", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "setConfig$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;)V", "info", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "getInfo$AndroidCommon_release", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "setInfo$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;)V", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "getProductFlavourFeatureConfig$AndroidCommon_release", "()Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "setProductFlavourFeatureConfig$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "setConfig", "setInfo", "setTracker", "setProductFlavourFeatureConfig", "setListener", "build", "Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        public TravelerSelectorInputConfig config;
        private TravelerSelectionInfo info;
        private DoneButtonClickListener listener;
        public ProductFlavourFeatureConfig productFlavourFeatureConfig;
        public TravelerSelectorTracker tracker;

        @NotNull
        public final TravelerSelectorFragment build() {
            if (this.info == null) {
                this.info = new TravelerSelectionInfo(null, false, false, 7, null);
            }
            Companion companion = TravelerSelectorFragment.Companion;
            DoneButtonClickListener doneButtonClickListener = this.listener;
            if (doneButtonClickListener == null) {
                Intrinsics.m123828w(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                doneButtonClickListener = null;
            }
            return companion.newInstance(this, new TravelerSelectorLifeCycleObserver(doneButtonClickListener));
        }

        @NotNull
        public final TravelerSelectorInputConfig getConfig$AndroidCommon_release() {
            TravelerSelectorInputConfig travelerSelectorInputConfig = this.config;
            if (travelerSelectorInputConfig != null) {
                return travelerSelectorInputConfig;
            }
            Intrinsics.m123828w("config");
            return null;
        }

        /* renamed from: getInfo$AndroidCommon_release, reason: from getter */
        public final TravelerSelectionInfo getInfo() {
            return this.info;
        }

        @NotNull
        public final ProductFlavourFeatureConfig getProductFlavourFeatureConfig$AndroidCommon_release() {
            ProductFlavourFeatureConfig productFlavourFeatureConfig = this.productFlavourFeatureConfig;
            if (productFlavourFeatureConfig != null) {
                return productFlavourFeatureConfig;
            }
            Intrinsics.m123828w("productFlavourFeatureConfig");
            return null;
        }

        @NotNull
        public final TravelerSelectorTracker getTracker$AndroidCommon_release() {
            TravelerSelectorTracker travelerSelectorTracker = this.tracker;
            if (travelerSelectorTracker != null) {
                return travelerSelectorTracker;
            }
            Intrinsics.m123828w("tracker");
            return null;
        }

        @NotNull
        public final Builder setConfig(@NotNull TravelerSelectorInputConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            setConfig$AndroidCommon_release(config);
            return this;
        }

        public final void setConfig$AndroidCommon_release(@NotNull TravelerSelectorInputConfig travelerSelectorInputConfig) {
            Intrinsics.checkNotNullParameter(travelerSelectorInputConfig, "<set-?>");
            this.config = travelerSelectorInputConfig;
        }

        @NotNull
        public final Builder setInfo(TravelerSelectionInfo info) {
            this.info = info;
            return this;
        }

        public final void setInfo$AndroidCommon_release(TravelerSelectionInfo travelerSelectionInfo) {
            this.info = travelerSelectionInfo;
        }

        @NotNull
        public final Builder setListener(@NotNull DoneButtonClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder setProductFlavourFeatureConfig(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
            Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
            setProductFlavourFeatureConfig$AndroidCommon_release(productFlavourFeatureConfig);
            return this;
        }

        public final void setProductFlavourFeatureConfig$AndroidCommon_release(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
            Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "<set-?>");
            this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        }

        @NotNull
        public final Builder setTracker(@NotNull TravelerSelectorTracker tracker) {
            Intrinsics.checkNotNullParameter(tracker, "tracker");
            setTracker$AndroidCommon_release(tracker);
            return this;
        }

        public final void setTracker$AndroidCommon_release(@NotNull TravelerSelectorTracker travelerSelectorTracker) {
            Intrinsics.checkNotNullParameter(travelerSelectorTracker, "<set-?>");
            this.tracker = travelerSelectorTracker;
        }
    }

    /* compiled from: TravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment$Companion;", "", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment$Builder;", UrlParamsAndKeys.optionsParam, "Landroidx/lifecycle/u;", "observer", "Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment;", "newInstance", "(Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment$Builder;Landroidx/lifecycle/u;)Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment;", "", TravelerSelectorFragment.SET_UP_CONFIG, "Ljava/lang/String;", TravelerSelectorFragment.TRAVELERS_INFO, TravelerSelectorFragment.TRAVELER_TRACKER, TravelerSelectorFragment.PRODUCT_FLAVOUR_FEATURE_CONFIG, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TravelerSelectorFragment newInstance(@NotNull Builder options, @NotNull InterfaceC4139u observer) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(observer, "observer");
            TravelerSelectorFragment travelerSelectorFragment = new TravelerSelectorFragment();
            travelerSelectorFragment.setArguments(C33545c.m99648b(TuplesKt.m122991a(TravelerSelectorFragment.SET_UP_CONFIG, options.getConfig$AndroidCommon_release()), TuplesKt.m122991a(TravelerSelectorFragment.TRAVELERS_INFO, options.getInfo()), TuplesKt.m122991a(TravelerSelectorFragment.TRAVELER_TRACKER, options.getTracker$AndroidCommon_release()), TuplesKt.m122991a(TravelerSelectorFragment.PRODUCT_FLAVOUR_FEATURE_CONFIG, options.getProductFlavourFeatureConfig$AndroidCommon_release())));
            travelerSelectorFragment.getLifecycle().mo18743a(observer);
            return travelerSelectorFragment;
        }

        private Companion() {
        }
    }

    private final FragmentTravelerSelectorBinding getBinding() {
        FragmentTravelerSelectorBinding fragmentTravelerSelectorBinding = this._binding;
        Intrinsics.m123812g(fragmentTravelerSelectorBinding);
        return fragmentTravelerSelectorBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(TravelerSelectorFragment travelerSelectorFragment, TravelerSelectionInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DoneButtonClickListener doneButtonClickListener = travelerSelectorFragment.doneButtonListener;
        if (doneButtonClickListener != null) {
            doneButtonClickListener.onDoneClick(it);
        }
        travelerSelectorFragment.dismiss();
    }

    /* renamed from: getDoneButtonListener$AndroidCommon_release, reason: from getter */
    public final DoneButtonClickListener getDoneButtonListener() {
        return this.doneButtonListener;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        TravelerSelectorInputConfig travelerSelectorInputConfig;
        Object obj;
        Object serializable;
        Object serializable2;
        Parcelable parcelable;
        super.onCreate(savedInstanceState);
        setStyle(2, C10001R.style.Theme_App_FullScreenDialog);
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        if (savedInstanceState != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) savedInstanceState.getParcelable(SET_UP_CONFIG, TravelerSelectorInputConfig.class);
            } else {
                Parcelable parcelable2 = savedInstanceState.getParcelable(SET_UP_CONFIG);
                if (!(parcelable2 instanceof TravelerSelectorInputConfig)) {
                    parcelable2 = null;
                }
                parcelable = (TravelerSelectorInputConfig) parcelable2;
            }
            travelerSelectorInputConfig = (TravelerSelectorInputConfig) parcelable;
        } else {
            travelerSelectorInputConfig = null;
        }
        Intrinsics.m123812g(travelerSelectorInputConfig);
        this.config = travelerSelectorInputConfig;
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33) {
            obj = (Parcelable) savedInstanceState.getParcelable(TRAVELERS_INFO, TravelerSelectionInfo.class);
        } else {
            Parcelable parcelable3 = savedInstanceState.getParcelable(TRAVELERS_INFO);
            if (!(parcelable3 instanceof TravelerSelectionInfo)) {
                parcelable3 = null;
            }
            obj = (TravelerSelectionInfo) parcelable3;
        }
        Intrinsics.m123812g(obj);
        this.info = (TravelerSelectionInfo) obj;
        if (i14 >= 33) {
            serializable = savedInstanceState.getSerializable(TRAVELER_TRACKER, TravelerSelectorTracker.class);
        } else {
            Object serializable3 = savedInstanceState.getSerializable(TRAVELER_TRACKER);
            if (!(serializable3 instanceof TravelerSelectorTracker)) {
                serializable3 = null;
            }
            serializable = (TravelerSelectorTracker) serializable3;
        }
        this.tracker = (TravelerSelectorTracker) serializable;
        if (i14 >= 33) {
            serializable2 = savedInstanceState.getSerializable(PRODUCT_FLAVOUR_FEATURE_CONFIG, ProductFlavourFeatureConfig.class);
        } else {
            Object serializable4 = savedInstanceState.getSerializable(PRODUCT_FLAVOUR_FEATURE_CONFIG);
            serializable2 = (ProductFlavourFeatureConfig) (serializable4 instanceof ProductFlavourFeatureConfig ? serializable4 : null);
        }
        this.productFlavourFeatureConfig = (ProductFlavourFeatureConfig) serializable2;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentTravelerSelectorBinding.inflate(inflater, container, false);
        LinearLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        TravelerSelectorInputConfig travelerSelectorInputConfig = this.config;
        TravelerSelectionInfo travelerSelectionInfo = null;
        if (travelerSelectorInputConfig == null) {
            Intrinsics.m123828w("config");
            travelerSelectorInputConfig = null;
        }
        bundle.putParcelable(SET_UP_CONFIG, travelerSelectorInputConfig);
        TravelerSelectionInfo travelerSelectionInfo2 = this.info;
        if (travelerSelectionInfo2 == null) {
            Intrinsics.m123828w("info");
        } else {
            travelerSelectionInfo = travelerSelectionInfo2;
        }
        bundle.putParcelable(TRAVELERS_INFO, travelerSelectionInfo);
        bundle.putSerializable(TRAVELER_TRACKER, this.tracker);
        bundle.putSerializable(PRODUCT_FLAVOUR_FEATURE_CONFIG, this.productFlavourFeatureConfig);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        TravelerSelectorInputConfig travelerSelectorInputConfig;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().udsToolbar.setToolbarTitle(getString(C10001R.string.travelers));
        getBinding().udsToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f48059d.dismiss();
            }
        });
        CloneUtils cloneUtils = CloneUtils.INSTANCE;
        TravelerSelectionInfo travelerSelectionInfo = this.info;
        if (travelerSelectionInfo == null) {
            Intrinsics.m123828w("info");
            travelerSelectionInfo = null;
        }
        TravelerSelectionInfo travelerSelectionInfo2 = (TravelerSelectionInfo) new C19427e().m53906l(new C19427e().m53917x(travelerSelectionInfo), TravelerSelectionInfo.class);
        TravelerSelectorView travelerSelectorView = getBinding().travelerSelector;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StringProvider stringProvider = new StringProvider(context);
        TravelerSelectorInputConfig travelerSelectorInputConfig2 = this.config;
        if (travelerSelectorInputConfig2 == null) {
            Intrinsics.m123828w("config");
            travelerSelectorInputConfig2 = null;
        }
        TravelerSelectorValidator travelerSelectorValidator = new TravelerSelectorValidator(stringProvider, travelerSelectorInputConfig2, travelerSelectionInfo2);
        TravelerSelectorInputConfig travelerSelectorInputConfig3 = this.config;
        if (travelerSelectorInputConfig3 == null) {
            Intrinsics.m123828w("config");
            travelerSelectorInputConfig = null;
        } else {
            travelerSelectorInputConfig = travelerSelectorInputConfig3;
        }
        travelerSelectorView.setViewmodel(new TravelerSelectorViewModel(travelerSelectorValidator, travelerSelectorInputConfig, travelerSelectionInfo2, this.tracker, this.productFlavourFeatureConfig, new DoneButtonClickListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.b
            @Override // com.expedia.bookings.androidcommon.travelerselector.eventListeners.DoneButtonClickListener
            public final void onDoneClick(TravelerSelectionInfo travelerSelectionInfo3) {
                TravelerSelectorFragment.onViewCreated$lambda$1(this.f48061d, travelerSelectionInfo3);
            }
        }));
    }

    public final void setDoneButtonListener$AndroidCommon_release(DoneButtonClickListener doneButtonClickListener) {
        this.doneButtonListener = doneButtonClickListener;
    }
}
