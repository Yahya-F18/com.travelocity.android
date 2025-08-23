package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.C1533R;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.databinding.C19837b;
import com.onetrust.otpublishers.headless.databinding.C19841f;
import com.onetrust.otpublishers.headless.p157UI.DataModels.SDKItem;
import com.onetrust.otpublishers.headless.p157UI.DataModels.SDKListData;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19639a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19654l;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.adapter.InterfaceC19708t;
import com.onetrust.otpublishers.headless.p157UI.adapter.OTSDKAdapter;
import com.onetrust.otpublishers.headless.p157UI.extensions.C19721g;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19744f1;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.viewmodel.OTSDKListViewModel;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import p692w4.AbstractC78835a;

@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001hB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\bJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010 J\u001b\u0010,\u001a\u00020\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u001dH\u0002¢\u0006\u0004\b/\u0010 J\u0017\u00100\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b0\u0010&J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\u0003J\u0017\u00102\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b2\u0010&J\u0017\u00103\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b3\u0010&J\u0017\u00104\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b4\u0010&J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0003J\u001d\u00109\u001a\u00020\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020706H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010\u0003J\u0017\u0010>\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020<H\u0003¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0003R\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020J8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010VR\u0016\u0010X\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010f¨\u0006i"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "outState", "onSaveInstanceState", "", "isChecked", "allowAllOnClick", "(Z)V", "closeSearchView", "closeViews", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "configureAllowAllToggle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;)V", "configureAllowAllToggleColor", "(ZLcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;)V", "configureAllowAllVisibility", "isVisible", "isEmptySelected", "configureFilterButton", "(Ljava/lang/Boolean;)V", "isOn", "configureFilterButtonColor", "configureHeaderElements", "configureSearchBar", "configureSearchbarColors", "configureUIElements", "initializeAdapter", "initializeClickListeners", "", "", "currentSelectedCategories", "initializeOtSdkListFilterFragment", "(Ljava/util/List;)V", "initializeRecyclerview", "", "themeMode", "initializeViewModel", "(I)Z", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setSdkClickListener", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;)V", "setSearchQuery", "showOTSdkListFilterFragment", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "_binding", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "binding", "Lcom/google/android/material/bottomsheet/a;", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/a;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSdkListFilterFragment;", "otSdkListFilterFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSdkListFilterFragment;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "sdkAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "sdkListener", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "viewModel", "Companion", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.a1, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTSDKListFragment extends C18874b {

    /* renamed from: m */
    @NotNull
    public static final a f65781m = new a();

    /* renamed from: d */
    public C19837b f65782d;

    /* renamed from: e */
    @NotNull
    public final Lazy f65783e;

    /* renamed from: f */
    public OTPublishersHeadlessSDK f65784f;

    /* renamed from: g */
    public OTConfiguration f65785g;

    /* renamed from: h */
    @NotNull
    public final C19638j f65786h;

    /* renamed from: i */
    public InterfaceC19708t f65787i;

    /* renamed from: j */
    public OTSDKAdapter f65788j;

    /* renamed from: k */
    public DialogC18873a f65789k;

    /* renamed from: l */
    public ViewOnClickListenerC19744f1 f65790l;

    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment$Companion;", "", "<init>", "()V", "", "fragmentTag", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "newInstance", "(Ljava/lang/String;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "LOG_TAG", "Ljava/lang/String;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.a1$a */
    public static final class a {
    }

    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m122960d2 = {"com/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment$configureSearchBar$1$1", "Landroidx/appcompat/widget/SearchView$m;", "", "query", "", "onQueryTextSubmit", "(Ljava/lang/String;)Z", "newText", "onQueryTextChange", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.a1$b */
    public static final class b implements SearchView.InterfaceC1662m {
        public b() {
        }

        @Override // androidx.appcompat.widget.SearchView.InterfaceC1662m
        public boolean onQueryTextChange(@NotNull String newText) {
            Intrinsics.checkNotNullParameter(newText, "newText");
            if (newText.length() == 0) {
                OTSDKListFragment.this.m55816Z().m56087p3("");
                return false;
            }
            OTSDKListFragment.this.m55816Z().m56087p3(newText);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.InterfaceC1662m
        public boolean onQueryTextSubmit(@NotNull String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            OTSDKListFragment.this.m55816Z().m56087p3(query);
            return false;
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.a1$c */
    public static final class c extends Lambda implements Function0<Fragment> {

        /* renamed from: d */
        public final /* synthetic */ Fragment f65792d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f65792d = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public Fragment invoke() {
            return this.f65792d;
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/i1;", "invoke", "()Landroidx/lifecycle/i1;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.a1$d */
    public static final class d extends Lambda implements Function0<InterfaceC4101i1> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f65793d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f65793d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public InterfaceC4101i1 invoke() {
            return (InterfaceC4101i1) this.f65793d.invoke();
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/h1;", "invoke", "()Landroidx/lifecycle/h1;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.a1$e */
    public static final class e extends Lambda implements Function0<C4098h1> {

        /* renamed from: d */
        public final /* synthetic */ Lazy f65794d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Lazy lazy) {
            super(0);
            this.f65794d = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public C4098h1 invoke() {
            C4098h1 viewModelStore = C4030r0.m18441c(this.f65794d).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Lw4/a;", "invoke", "()Lw4/a;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.a1$f */
    public static final class f extends Lambda implements Function0<AbstractC78835a> {

        /* renamed from: d */
        public final /* synthetic */ Lazy f65795d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, Lazy lazy) {
            super(0);
            this.f65795d = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public AbstractC78835a invoke() {
            InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(this.f65795d);
            InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
            AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
        }
    }

    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/lifecycle/g1$c;", "invoke", "()Landroidx/lifecycle/g1$c;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.a1$g */
    public static final class g extends Lambda implements Function0<C4095g1.c> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public C4095g1.c invoke() {
            Application application = OTSDKListFragment.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "requireActivity().application");
            return new OTSDKListViewModel.a(application);
        }
    }

    public OTSDKListFragment() {
        g gVar = new g();
        Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new d(new c(this)));
        this.f65783e = C4030r0.m18440b(this, Reflection.m123839c(OTSDKListViewModel.class), new e(lazyM122955a), new f(null, lazyM122955a), gVar);
        this.f65786h = new C19638j();
    }

    /* renamed from: B */
    public static final void m55802B(OTSDKListFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C19837b c19837b = this$0.f65782d;
        Intrinsics.m123812g(c19837b);
        c19837b.f66397b.f66425j.m5537b0(this$0.m55816Z().f66345l, true);
    }

    /* renamed from: F */
    public static final void m55803F(OTSDKListFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewOnClickListenerC19744f1 viewOnClickListenerC19744f1 = this$0.f65790l;
        ViewOnClickListenerC19744f1 viewOnClickListenerC19744f12 = null;
        if (viewOnClickListenerC19744f1 == null) {
            Intrinsics.m123828w("otSdkListFilterFragment");
            viewOnClickListenerC19744f1 = null;
        }
        if (viewOnClickListenerC19744f1.isAdded()) {
            return;
        }
        ViewOnClickListenerC19744f1 viewOnClickListenerC19744f13 = this$0.f65790l;
        if (viewOnClickListenerC19744f13 == null) {
            Intrinsics.m123828w("otSdkListFilterFragment");
        } else {
            viewOnClickListenerC19744f12 = viewOnClickListenerC19744f13;
        }
        viewOnClickListenerC19744f12.show(this$0.requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
    }

    /* renamed from: N */
    public static final void m55804N(OTSDKListFragment this$0, List list) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OTSDKAdapter oTSDKAdapter = this$0.f65788j;
        if (oTSDKAdapter != null) {
            oTSDKAdapter.submitList(list);
        }
    }

    /* renamed from: d */
    public static final void m55805d(final OTSDKListFragment this$0, DialogInterface dialogInterface) {
        DialogC18873a dialogC18873a;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        this$0.f65789k = (DialogC18873a) dialogInterface;
        this$0.f65786h.m55613n(this$0.getActivity(), this$0.f65789k);
        DialogC18873a dialogC18873a2 = this$0.f65789k;
        if (dialogC18873a2 != null) {
            dialogC18873a2.setCancelable(false);
        }
        DialogC18873a dialogC18873a3 = this$0.f65789k;
        if (dialogC18873a3 != null) {
            dialogC18873a3.setCanceledOnTouchOutside(false);
        }
        if (this$0.requireArguments().containsKey("SDK_LIST_VIEW_TITLE") && (dialogC18873a = this$0.f65789k) != null) {
            dialogC18873a.setTitle(this$0.requireArguments().getString("SDK_LIST_VIEW_TITLE"));
        }
        DialogC18873a dialogC18873a4 = this$0.f65789k;
        if (dialogC18873a4 != null) {
            dialogC18873a4.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.p0
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                    return OTSDKListFragment.m55814v(this.f66080d, dialogInterface2, i14, keyEvent);
                }
            });
        }
    }

    /* renamed from: e */
    public static final void m55806e(OTSDKListFragment this$0, View view) throws JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55817a();
    }

    /* renamed from: f */
    public static final void m55807f(OTSDKListFragment this$0, SDKListData it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.f65788j = new OTSDKAdapter(it, this$0.f65785g, this$0.m55816Z().f66340g, this$0.m55816Z().f66341h, this$0.m55816Z().f66342i, new C19728b1(this$0), new C19732c1(this$0));
        C19837b c19837b = this$0.f65782d;
        Intrinsics.m123812g(c19837b);
        c19837b.f66397b.f66419d.setAdapter(this$0.f65788j);
        C19837b c19837b2 = this$0.f65782d;
        Intrinsics.m123812g(c19837b2);
        c19837b2.f66397b.f66419d.setItemAnimator(null);
        this$0.m55818c(it);
        C19837b c19837b3 = this$0.f65782d;
        Intrinsics.m123812g(c19837b3);
        CoordinatorLayout parentSdkList = c19837b3.f66398c;
        Intrinsics.checkNotNullExpressionValue(parentSdkList, "parentSdkList");
        C19573z.m55326l(parentSdkList, it.backgroundColor);
        RelativeLayout relativeLayout = c19837b3.f66397b.f66423h;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "mainLayout.sdkParentLayout");
        C19573z.m55326l(relativeLayout, it.backgroundColor);
        TextView textView = c19837b3.f66397b.f66420e;
        Intrinsics.checkNotNullExpressionValue(textView, "mainLayout.sdkAllowAllTitle");
        C19721g.m55794b(textView, it.allowAllToggleTextProperty, null, null, true, 6);
        TextView textView2 = c19837b3.f66397b.f66420e;
        Intrinsics.checkNotNullExpressionValue(textView2, "mainLayout.sdkAllowAllTitle");
        C19655m c19655m = it.summaryTitle.f65260a;
        Intrinsics.checkNotNullExpressionValue(c19655m, "sdkListData.summaryTitle.fontProperty");
        C19721g.m55796d(textView2, c19655m, this$0.f65785g);
        this$0.m55824s(c19837b3.f66397b.f66421f.isChecked(), it);
        OTSDKListViewModel oTSDKListViewModelM55816Z = this$0.m55816Z();
        boolean z14 = false;
        if (Boolean.parseBoolean(oTSDKListViewModelM55816Z.f66340g) && (!OTSDKListViewModel.m56085q3(oTSDKListViewModelM55816Z, null, 1) || oTSDKListViewModelM55816Z.m56090t3())) {
            z14 = true;
        }
        this$0.m55823r(z14);
        C19837b c19837b4 = this$0.f65782d;
        Intrinsics.m123812g(c19837b4);
        C19841f c19841f = c19837b4.f66397b;
        c19841f.f66424i.setBackgroundColor(Color.parseColor(it.backgroundColor));
        c19841f.f66422g.setTextColor(Color.parseColor(it.summaryTitle.f65262c));
        TextView sdkListPageTitle = c19841f.f66422g;
        Intrinsics.checkNotNullExpressionValue(sdkListPageTitle, "sdkListPageTitle");
        C19573z.m55326l(sdkListPageTitle, it.backgroundColor);
        c19841f.f66417b.setContentDescription(it.otSdkListUIProperty.f65440n.m55662a());
        ImageView backFromSdklist = c19841f.f66417b;
        Intrinsics.checkNotNullExpressionValue(backFromSdklist, "backFromSdklist");
        C19573z.m55330p(backFromSdklist, it.backButtonColor);
        this$0.m55821p(null);
        this$0.m55826w();
        this$0.m55827y(it);
    }

    /* renamed from: g */
    public static final void m55808g(OTSDKListFragment this$0, SDKListData sdkListData, CompoundButton compoundButton, boolean z14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(sdkListData, "$sdkListData");
        this$0.m55824s(z14, sdkListData);
    }

    /* renamed from: h */
    public static final void m55809h(OTSDKListFragment this$0, C19841f this_with, View view) throws JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        boolean zIsChecked = this_with.f66421f.isChecked();
        OTSDKListViewModel oTSDKListViewModelM55816Z = this$0.m55816Z();
        oTSDKListViewModelM55816Z.f66348o.clear();
        oTSDKListViewModelM55816Z.f66349p.clear();
        Object objM55317c = C19573z.m55317c(oTSDKListViewModelM55816Z.f66352s);
        Intrinsics.checkNotNullExpressionValue(objM55317c, "_sdkItems.requireValue()");
        for (SDKItem sDKItem : (Iterable) objM55317c) {
            oTSDKListViewModelM55816Z.f66348o.add(sDKItem.id);
            String groupId = oTSDKListViewModelM55816Z.f66346m.m55091c(sDKItem.id);
            if (groupId != null) {
                Map<String, List<String>> map = oTSDKListViewModelM55816Z.f66349p;
                Intrinsics.checkNotNullExpressionValue(groupId, "groupId");
                map.put(groupId, oTSDKListViewModelM55816Z.f66348o);
            }
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTSDKListViewModelM55816Z.f66338e;
        if (oTPublishersHeadlessSDK != null) {
            List<String> list = oTSDKListViewModelM55816Z.f66348o;
            Intrinsics.checkNotNullParameter(list, "<this>");
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            oTPublishersHeadlessSDK.updateAllSDKConsentStatus(jSONArray, zIsChecked);
        }
        oTSDKListViewModelM55816Z.m56088r3();
    }

    /* renamed from: m */
    public static final void m55810m(OTSDKListFragment this$0, Boolean it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C19837b c19837b = this$0.f65782d;
        Intrinsics.m123812g(c19837b);
        SwitchCompat switchCompat = c19837b.f66397b.f66421f;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        switchCompat.setChecked(it.booleanValue());
    }

    /* renamed from: n */
    public static final void m55811n(OTSDKListFragment this$0, List it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.m55822q(it);
    }

    /* renamed from: o */
    public static final void m55812o(OTSDKListFragment this$0, List selectedList, boolean z14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(selectedList, "selectedCategories");
        OTSDKListViewModel oTSDKListViewModelM55816Z = this$0.m55816Z();
        oTSDKListViewModelM55816Z.getClass();
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        oTSDKListViewModelM55816Z.f66351r.mo18675p(selectedList);
        this$0.m55816Z().f66343j = z14;
        this$0.m55816Z().m56088r3();
        this$0.m55821p(Boolean.valueOf(z14));
        boolean zM56090t3 = this$0.m55816Z().m56090t3();
        if (Boolean.parseBoolean(this$0.m55816Z().f66340g)) {
            this$0.m55823r(zM56090t3);
        } else {
            this$0.m55823r(false);
        }
    }

    /* renamed from: u */
    public static final boolean m55813u(OTSDKListFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55816Z().m56087p3("");
        return false;
    }

    /* renamed from: v */
    public static final boolean m55814v(OTSDKListFragment this$0, DialogInterface dialogInterface, int i14, KeyEvent event) throws JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (i14 != 4 || event.getAction() != 1) {
            return false;
        }
        this$0.m55817a();
        return true;
    }

    /* renamed from: U */
    public final void m55815U(boolean z14) {
        C19837b c19837b = this.f65782d;
        Intrinsics.m123812g(c19837b);
        ImageView imageView = c19837b.f66397b.f66418c;
        if (m55816Z().f66353t.m18665f() == null) {
            return;
        }
        String str = z14 ? ((SDKListData) C19573z.m55317c(m55816Z().f66353t)).filterOnColor : ((SDKListData) C19573z.m55317c(m55816Z().f66353t)).filterOffColor;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        C19573z.m55330p(imageView, str);
    }

    /* renamed from: Z */
    public final OTSDKListViewModel m55816Z() {
        return (OTSDKListViewModel) this.f65783e.getValue();
    }

    /* renamed from: a */
    public final void m55817a() throws JSONException {
        dismiss();
        m55816Z().m56086o3();
        OTSDKListViewModel oTSDKListViewModelM55816Z = m55816Z();
        for (String str : oTSDKListViewModelM55816Z.f66349p.keySet()) {
            JSONArray it = oTSDKListViewModelM55816Z.f66346m.m55094f(str);
            Intrinsics.checkNotNullExpressionValue(it, "it");
            int length = it.length();
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                String string = it.get(i16).toString();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTSDKListViewModelM55816Z.f66338e;
                if (oTPublishersHeadlessSDK == null || oTPublishersHeadlessSDK.getConsentStatusForSDKId(string) != 0) {
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = oTSDKListViewModelM55816Z.f66338e;
                    if (oTPublishersHeadlessSDK2 != null && 1 == oTPublishersHeadlessSDK2.getConsentStatusForSDKId(string) && (i15 = i15 + 1) == it.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = oTSDKListViewModelM55816Z.f66338e;
                        if (oTPublishersHeadlessSDK3 != null) {
                            oTPublishersHeadlessSDK3.updatePurposeConsent(str, true, true);
                        }
                        i15 = 0;
                    }
                } else {
                    i14++;
                    if (i14 == it.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = oTSDKListViewModelM55816Z.f66338e;
                        if (oTPublishersHeadlessSDK4 != null) {
                            oTPublishersHeadlessSDK4.updatePurposeConsent(str, false, true);
                        }
                        i14 = 0;
                    }
                }
            }
        }
        InterfaceC19708t interfaceC19708t = this.f65787i;
        if (interfaceC19708t != null) {
            interfaceC19708t.mo55773a();
        }
    }

    /* renamed from: c */
    public final void m55818c(final SDKListData sDKListData) {
        C19837b c19837b = this.f65782d;
        Intrinsics.m123812g(c19837b);
        SwitchCompat switchCompat = c19837b.f66397b.f66421f;
        switchCompat.setContentDescription(sDKListData.consentLabel);
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.z0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                OTSDKListFragment.m55808g(this.f66245a, sDKListData, compoundButton, z14);
            }
        });
    }

    /* renamed from: l0 */
    public final void m55819l0() {
        C19837b c19837b = this.f65782d;
        Intrinsics.m123812g(c19837b);
        final C19841f c19841f = c19837b.f66397b;
        c19841f.f66417b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                OTSDKListFragment.m55806e(this.f66155d, view);
            }
        });
        c19841f.f66418c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTSDKListFragment.m55803F(this.f66177d, view);
            }
        });
        c19841f.f66421f.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                OTSDKListFragment.m55809h(this.f66182d, c19841f, view);
            }
        });
    }

    /* renamed from: o0 */
    public final void m55820o0() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.fragment.v0
            @Override // java.lang.Runnable
            public final void run() {
                OTSDKListFragment.m55802B(this.f66151d);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        this.f65786h.m55613n(requireActivity(), this.f65789k);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        OTSDKListViewModel oTSDKListViewModelM55816Z = m55816Z();
        Bundle arguments = getArguments();
        oTSDKListViewModelM55816Z.getClass();
        if (arguments != null) {
            oTSDKListViewModelM55816Z.f66341h = arguments.getString("ALWAYS_ACTIVE_TEXT", "Always Active");
            oTSDKListViewModelM55816Z.f66342i = arguments.getString("ALWAYS_ACTIVE_TEXT_COLOR");
            oTSDKListViewModelM55816Z.f66340g = arguments.getString("sdkLevelOptOutShow");
            oTSDKListViewModelM55816Z.m56089s3(arguments.getString("OT_GROUP_ID_LIST"));
        }
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (C19598b.m55455u(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!C19598b.m55455u(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.m55341a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, C19617R.style.OTSDKTheme);
        }
    }

    @Override // com.google.android.material.bottomsheet.C18874b, androidx.appcompat.app.C1575q, androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NotNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                OTSDKListFragment.m55805d(this.f66147a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewFindViewById;
        View viewFindViewById2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewM55605c = this.f65786h.m55605c(requireContext(), inflater, container, C19617R.layout.fragment_ot_sdk_list);
        int i14 = C19617R.id.main_layout;
        View viewFindViewById3 = viewM55605c.findViewById(i14);
        if (viewFindViewById3 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewM55605c.getResources().getResourceName(i14)));
        }
        int i15 = C19617R.id.back_from_sdklist;
        ImageView imageView = (ImageView) viewFindViewById3.findViewById(i15);
        if (imageView != null) {
            i15 = C19617R.id.filter_sdk;
            ImageView imageView2 = (ImageView) viewFindViewById3.findViewById(i15);
            if (imageView2 != null) {
                i15 = C19617R.id.rv_sdk_list;
                RecyclerView recyclerView = (RecyclerView) viewFindViewById3.findViewById(i15);
                if (recyclerView != null) {
                    i15 = C19617R.id.sdk_allow_all_title;
                    TextView textView = (TextView) viewFindViewById3.findViewById(i15);
                    if (textView != null) {
                        i15 = C19617R.id.sdk_allow_all_toggle;
                        SwitchCompat switchCompat = (SwitchCompat) viewFindViewById3.findViewById(i15);
                        if (switchCompat != null) {
                            i15 = C19617R.id.sdk_list_page_title;
                            TextView textView2 = (TextView) viewFindViewById3.findViewById(i15);
                            if (textView2 != null) {
                                RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById3;
                                i15 = C19617R.id.sdk_title;
                                TextView textView3 = (TextView) viewFindViewById3.findViewById(i15);
                                if (textView3 != null) {
                                    i15 = C19617R.id.search_sdk;
                                    SearchView searchView = (SearchView) viewFindViewById3.findViewById(i15);
                                    if (searchView != null && (viewFindViewById = viewFindViewById3.findViewById((i15 = C19617R.id.view2))) != null && (viewFindViewById2 = viewFindViewById3.findViewById((i15 = C19617R.id.view3))) != null) {
                                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewM55605c;
                                        C19837b c19837b = new C19837b(coordinatorLayout, new C19841f(relativeLayout, imageView, imageView2, recyclerView, textView, switchCompat, textView2, relativeLayout, textView3, searchView, viewFindViewById, viewFindViewById2), coordinatorLayout);
                                        this.f65782d = c19837b;
                                        Intrinsics.m123812g(c19837b);
                                        CoordinatorLayout coordinatorLayout2 = c19837b.f66396a;
                                        Intrinsics.checkNotNullExpressionValue(coordinatorLayout2, "binding.root");
                                        return coordinatorLayout2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById3.getResources().getResourceName(i15)));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f65782d = null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putInt("NAV_FROM_PCDETAILS", !m55816Z().f66343j ? 1 : 0);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (savedInstanceState != null && savedInstanceState.containsKey("NAV_FROM_PCDETAILS")) {
            int i14 = savedInstanceState.getInt("NAV_FROM_PCDETAILS");
            m55816Z().f66339f = i14 == 1;
            savedInstanceState.remove("NAV_FROM_PCDETAILS");
        }
        int iM55593b = C19638j.m55593b(requireContext(), this.f65785g);
        C19827c.m56036g("OTSDKListFragment", getContext(), view);
        if (!m55825t(iM55593b)) {
            dismiss();
            return;
        }
        m55819l0();
        C19837b c19837b = this.f65782d;
        Intrinsics.m123812g(c19837b);
        c19837b.f66397b.f66419d.setLayoutManager(new LinearLayoutManager(requireContext()));
        m55820o0();
    }

    /* renamed from: p */
    public final void m55821p(Boolean bool) {
        C19837b c19837b = this.f65782d;
        Intrinsics.m123812g(c19837b);
        C19841f c19841f = c19837b.f66397b;
        C19654l c19654l = ((SDKListData) C19573z.m55317c(m55816Z().f66353t)).otSdkListUIProperty.f65441o;
        Intrinsics.checkNotNullExpressionValue(c19654l, "viewModel.sdkListData.re…operty.filterIconProperty");
        if (bool != null) {
            m55815U(bool.booleanValue());
            String strM55661c = bool.booleanValue() ? c19654l.m55661c() : c19654l.m55660b();
            Intrinsics.checkNotNullExpressionValue(strM55661c, "if (isEmptySelected) {\n …LabelStatus\n            }");
            c19841f.f66418c.setContentDescription(strM55661c + c19654l.m55659a());
            return;
        }
        m55815U(m55816Z().f66339f);
        String strM55660b = m55816Z().f66339f ? c19654l.m55660b() : c19654l.m55661c();
        Intrinsics.checkNotNullExpressionValue(strM55660b, "if (viewModel.isFiltered…ARIALabelStatus\n        }");
        c19841f.f66418c.setContentDescription(strM55660b + c19654l.m55659a());
    }

    /* renamed from: q */
    public final void m55822q(List<String> list) {
        OTConfiguration oTConfiguration = this.f65785g;
        ViewOnClickListenerC19744f1 viewOnClickListenerC19744f1 = new ViewOnClickListenerC19744f1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        viewOnClickListenerC19744f1.setArguments(bundle);
        viewOnClickListenerC19744f1.f65843n = Collections.unmodifiableList(list);
        viewOnClickListenerC19744f1.f65844o = Collections.unmodifiableList(list);
        viewOnClickListenerC19744f1.f65847r = oTConfiguration;
        Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC19744f1, "newInstance(\n           …figuration,\n            )");
        this.f65790l = viewOnClickListenerC19744f1;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = m55816Z().f66338e;
        ViewOnClickListenerC19744f1 viewOnClickListenerC19744f12 = null;
        if (oTPublishersHeadlessSDK != null) {
            ViewOnClickListenerC19744f1 viewOnClickListenerC19744f13 = this.f65790l;
            if (viewOnClickListenerC19744f13 == null) {
                Intrinsics.m123828w("otSdkListFilterFragment");
                viewOnClickListenerC19744f13 = null;
            }
            viewOnClickListenerC19744f13.f65841l = oTPublishersHeadlessSDK;
        }
        ViewOnClickListenerC19744f1 viewOnClickListenerC19744f14 = this.f65790l;
        if (viewOnClickListenerC19744f14 == null) {
            Intrinsics.m123828w("otSdkListFilterFragment");
        } else {
            viewOnClickListenerC19744f12 = viewOnClickListenerC19744f14;
        }
        viewOnClickListenerC19744f12.f65842m = new ViewOnClickListenerC19744f1.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.q0
            @Override // com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19744f1.a
            /* renamed from: a */
            public final void mo55839a(List list2, boolean z14) {
                OTSDKListFragment.m55812o(this.f66102a, list2, z14);
            }
        };
    }

    /* renamed from: r */
    public final void m55823r(boolean z14) {
        C19837b c19837b = this.f65782d;
        Intrinsics.m123812g(c19837b);
        C19841f c19841f = c19837b.f66397b;
        SwitchCompat sdkAllowAllToggle = c19841f.f66421f;
        Intrinsics.checkNotNullExpressionValue(sdkAllowAllToggle, "sdkAllowAllToggle");
        sdkAllowAllToggle.setVisibility(z14 ? 0 : 8);
        TextView sdkAllowAllTitle = c19841f.f66420e;
        Intrinsics.checkNotNullExpressionValue(sdkAllowAllTitle, "sdkAllowAllTitle");
        sdkAllowAllTitle.setVisibility(z14 ? 0 : 8);
    }

    /* renamed from: s */
    public final void m55824s(boolean z14, SDKListData sDKListData) {
        C19638j c19638j;
        Context contextRequireContext;
        SwitchCompat switchCompat;
        String str;
        String str2;
        C19837b c19837b = this.f65782d;
        Intrinsics.m123812g(c19837b);
        C19841f c19841f = c19837b.f66397b;
        if (z14) {
            c19638j = this.f65786h;
            contextRequireContext = requireContext();
            switchCompat = c19841f.f66421f;
            str = sDKListData.toggleTrackColor;
            str2 = sDKListData.toggleThumbColorOn;
        } else {
            c19638j = this.f65786h;
            contextRequireContext = requireContext();
            switchCompat = c19841f.f66421f;
            str = sDKListData.toggleTrackColor;
            str2 = sDKListData.toggleThumbColorOff;
        }
        c19638j.m55612m(contextRequireContext, switchCompat, str, str2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v0 com.onetrust.otpublishers.headless.UI.DataModels.h, still in use, count: 2, list:
          (r12v0 com.onetrust.otpublishers.headless.UI.DataModels.h) from 0x00f2: MOVE (r26v1 com.onetrust.otpublishers.headless.UI.DataModels.h) = (r12v0 com.onetrust.otpublishers.headless.UI.DataModels.h) (LINE:243)
          (r12v0 com.onetrust.otpublishers.headless.UI.DataModels.h) from 0x00fc: MOVE (r26v3 com.onetrust.otpublishers.headless.UI.DataModels.h) = (r12v0 com.onetrust.otpublishers.headless.UI.DataModels.h) (LINE:253)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    /* renamed from: t */
    public final boolean m55825t(int r26) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.OTSDKListFragment.m55825t(int):boolean");
    }

    /* renamed from: w */
    public final void m55826w() {
        C19837b c19837b = this.f65782d;
        Intrinsics.m123812g(c19837b);
        SearchView searchView = c19837b.f66397b.f66425j;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new b());
        searchView.setOnCloseListener(new SearchView.InterfaceC1661l() { // from class: com.onetrust.otpublishers.headless.UI.fragment.o0
            @Override // androidx.appcompat.widget.SearchView.InterfaceC1661l
            /* renamed from: a */
            public final boolean mo5555a() {
                return OTSDKListFragment.m55813u(this.f66075a);
            }
        });
    }

    /* renamed from: y */
    public final void m55827y(SDKListData sDKListData) {
        C19837b c19837b = this.f65782d;
        Intrinsics.m123812g(c19837b);
        SearchView searchView = c19837b.f66397b.f66425j;
        String str = sDKListData.searchBarProperty.f65243i;
        Intrinsics.checkNotNullExpressionValue(str, "sdkListData.searchBarProperty.placeHolderText");
        if (str.length() > 0) {
            searchView.setQueryHint(sDKListData.searchBarProperty.f65243i);
        }
        EditText editText = (EditText) searchView.findViewById(C1533R.id.search_src_text);
        String str2 = sDKListData.searchBarProperty.f65236b;
        if (str2 != null && str2.length() != 0) {
            editText.setTextColor(Color.parseColor(sDKListData.searchBarProperty.f65236b));
        }
        String str3 = sDKListData.searchBarProperty.f65237c;
        if (str3 != null && str3.length() != 0) {
            editText.setHintTextColor(Color.parseColor(sDKListData.searchBarProperty.f65237c));
        }
        OTLogger.m55341a(3, "OTSDKListFragment", "font " + sDKListData.searchBarProperty.f65244j);
        Intrinsics.checkNotNullExpressionValue(editText, "");
        C19655m c19655m = sDKListData.searchBarProperty.f65244j.f65260a;
        Intrinsics.checkNotNullExpressionValue(c19655m, "sdkListData.searchBarPro…TextProperty.fontProperty");
        C19721g.m55796d(editText, c19655m, this.f65785g);
        C19721g.m55793a(editText);
        String str4 = sDKListData.searchBarProperty.f65238d;
        if (str4 != null && str4.length() != 0) {
            ((ImageView) searchView.findViewById(C1533R.id.search_mag_icon)).setColorFilter(Color.parseColor(sDKListData.searchBarProperty.f65238d), PorterDuff.Mode.SRC_IN);
        }
        String str5 = sDKListData.searchBarProperty.f65240f;
        if (str5 != null && str5.length() != 0) {
            ((ImageView) searchView.findViewById(C1533R.id.search_close_btn)).setColorFilter(Color.parseColor(sDKListData.searchBarProperty.f65240f), PorterDuff.Mode.SRC_IN);
        }
        View viewFindViewById = searchView.findViewById(C1533R.id.search_edit_frame);
        viewFindViewById.setBackgroundResource(C19617R.drawable.ot_search_border);
        C19639a c19639a = sDKListData.searchBarProperty;
        String str6 = c19639a.f65241g;
        boolean z14 = true;
        if (str6 == null || str6.length() == 0) {
            str6 = null;
        }
        if (str6 == null) {
            str6 = "0";
        }
        Intrinsics.checkNotNullExpressionValue(str6, "searchBarProperty.border….isNullOrEmpty() } ?: \"0\"");
        String str7 = c19639a.f65239e;
        if (str7 == null || str7.length() == 0) {
            str7 = null;
        }
        if (str7 == null) {
            str7 = sDKListData.backgroundColor;
        }
        String str8 = c19639a.f65235a;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 == null) {
            str8 = "#2D6B6767";
        }
        Intrinsics.checkNotNullExpressionValue(str8, "searchBarProperty.backGr…nstants.TRANSPARENT_COLOR");
        String str9 = c19639a.f65242h;
        if (str9 != null && str9.length() != 0) {
            z14 = false;
        }
        String str10 = z14 ? null : str9;
        if (str10 == null) {
            str10 = "20";
        }
        Intrinsics.checkNotNullExpressionValue(str10, "searchBarProperty.border…isNullOrEmpty() } ?: \"20\"");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(Integer.parseInt(str6), Color.parseColor(str7));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(str8));
        gradientDrawable.setCornerRadius(Float.parseFloat(str10));
        viewFindViewById.setBackground(gradientDrawable);
    }
}
