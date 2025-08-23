package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.C1533R;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4121o;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.databinding.C19838c;
import com.onetrust.otpublishers.headless.databinding.C19843h;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorListData;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19630b;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19639a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19667y;
import com.onetrust.otpublishers.headless.p157UI.adapter.OTVendorAdapter;
import com.onetrust.otpublishers.headless.p157UI.adapter.OTVendorGeneralAdapter;
import com.onetrust.otpublishers.headless.p157UI.adapter.OTVendorGoogleAdapter;
import com.onetrust.otpublishers.headless.p157UI.extensions.C19721g;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19771m0;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19802u;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19821y2;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.viewmodel.OTVendorListViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p308i3.C33545c;
import p499p.C59133d;
import p692w4.AbstractC78835a;

@Metadata(m122959d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0082\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b'\u0010%J\u001f\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010#J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b*\u0010%J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010%J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b,\u0010%J/\u00101\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0003J'\u00107\u001a\u00020\u00062\u0006\u00105\u001a\u0002042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00106\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u0002042\u0006\u00106\u001a\u000204H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b<\u0010%J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b=\u0010%J\u000f\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010\u0003J#\u0010A\u001a\u00020\u00062\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002040?H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bC\u0010%J\u0017\u0010E\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u001cH\u0003¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bG\u0010\u0003J\u000f\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0003J\u0015\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bN\u0010%J\u0017\u0010O\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bO\u0010%J\u0017\u0010P\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bP\u0010%J\u0017\u0010S\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bS\u0010TJ\u0015\u0010W\u001a\u00020\u00062\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0006H\u0002¢\u0006\u0004\bY\u0010\u0003R\u001b\u0010_\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010j\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010t\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010z\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroyView", "", "isChecked", "allowAllOnClick", "(Z)V", "closeSearchView", "", "interactionCloseUi", "closeViews", "(I)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "configureAllConsentToggleColor", "(ZLcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;)V", "configureAllowAllConsentTitle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;)V", "configureButtons", "configureFilterIcon", "isOn", "configureFilterIconColor", "configureLayouts", "configurePageHeader", "configureSearchViewColors", "Landroid/widget/Button;", "enabledButton", "disabledButtonOne", "disabledButtonTwo", "configureTabLayoutSelectedItem", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;)V", "configureTabLayoutVisibility", "", "id", "vendorMode", "handleItemToggleCheckedChange", "(Ljava/lang/String;ZLjava/lang/String;)V", "vendorId", "handleOnItemClicked", "(Ljava/lang/String;Ljava/lang/String;)V", "initAdapters", "initializeClickListeners", "initializeFragments", "", "selectedFilterMapGV", "initializePurposeListFragment", "(Ljava/util/Map;)V", "initializeSearchView", "themeMode", "initializeViewModel", "(I)Z", "onBackButtonClicked", "onFilterVendorsClicked", "onVendorsConfirmChoicesButtonClicked", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "setEventListener", "(Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;)V", "setGeneralVendorAdapter", "setGoogleAdapter", "setIabAdapter", "Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setInteractionListener", "(Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;)V", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "setSearchQuery", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", "binding$delegate", "Lcom/onetrust/otpublishers/headless/UI/Helper/b;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", "binding", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter;", "generalVendorAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter;", "googleVendorAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter;", "iabVendorAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter;", "interactionListener", "Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPurposeListFragment;", "purposeListFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPurposeListFragment;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorsDetailsFragment;", "vendorsDetailsFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorsDetailsFragment;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTGeneralVendorsDetailsFragment;", "vendorsGeneralDetailsFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTGeneralVendorsDetailsFragment;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel;", "viewModel", "Companion", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.k2, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTVendorListFragment extends C18874b {

    /* renamed from: d */
    @NotNull
    public final C19630b f66000d = C19573z.m55316b(this, b.f66013d);

    /* renamed from: e */
    @NotNull
    public final Lazy f66001e;

    /* renamed from: f */
    public C19541a f66002f;

    /* renamed from: g */
    public OTConfiguration f66003g;

    /* renamed from: h */
    @NotNull
    public final C19638j f66004h;

    /* renamed from: i */
    public InterfaceC19669a f66005i;

    /* renamed from: j */
    public OTPublishersHeadlessSDK f66006j;

    /* renamed from: k */
    public ViewOnClickListenerC19771m0 f66007k;

    /* renamed from: l */
    public ViewOnClickListenerC19821y2 f66008l;

    /* renamed from: m */
    public ViewOnClickListenerC19802u f66009m;

    /* renamed from: n */
    public OTVendorAdapter f66010n;

    /* renamed from: o */
    public OTVendorGoogleAdapter f66011o;

    /* renamed from: p */
    public OTVendorGeneralAdapter f66012p;

    /* renamed from: r */
    public static final /* synthetic */ KProperty<Object>[] f65999r = {Reflection.m123848l(new PropertyReference1Impl(OTVendorListFragment.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0))};

    /* renamed from: q */
    @NotNull
    public static final a f65998q = new a();

    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment$Companion;", "", "<init>", "()V", "", "fragmentTag", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "newInstance", "(Ljava/lang/String;Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "LOG_TAG", "Ljava/lang/String;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.k2$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public final OTVendorListFragment m55942a(@NotNull String fragmentTag, C19541a c19541a, OTConfiguration oTConfiguration) {
            Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
            Bundle bundleM99648b = C33545c.m99648b(TuplesKt.m122991a(OTFragmentTags.FRAGMENT_TAG, fragmentTag));
            OTVendorListFragment oTVendorListFragment = new OTVendorListFragment();
            oTVendorListFragment.setArguments(bundleM99648b);
            oTVendorListFragment.f66002f = c19541a;
            oTVendorListFragment.f66003g = oTConfiguration;
            return oTVendorListFragment;
        }
    }

    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.k2$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, C19838c> {

        /* renamed from: d */
        public static final b f66013d = new b();

        public b() {
            super(1, C19838c.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public C19838c invoke(View view) {
            View viewFindViewById;
            View p04 = view;
            Intrinsics.checkNotNullParameter(p04, "p0");
            int i14 = C19617R.id.main_layout;
            View viewFindViewById2 = p04.findViewById(i14);
            if (viewFindViewById2 == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(p04.getResources().getResourceName(i14)));
            }
            int i15 = C19617R.id.VL_page_title;
            TextView textView = (TextView) viewFindViewById2.findViewById(i15);
            if (textView != null) {
                i15 = C19617R.id.all_consent_toggle;
                SwitchCompat switchCompat = (SwitchCompat) viewFindViewById2.findViewById(i15);
                if (switchCompat != null) {
                    i15 = C19617R.id.all_leg_int_toggle;
                    SwitchCompat switchCompat2 = (SwitchCompat) viewFindViewById2.findViewById(i15);
                    if (switchCompat2 != null) {
                        i15 = C19617R.id.allow_all_toggle;
                        SwitchCompat switchCompat3 = (SwitchCompat) viewFindViewById2.findViewById(i15);
                        if (switchCompat3 != null) {
                            i15 = C19617R.id.back_from_vendorlist;
                            ImageView imageView = (ImageView) viewFindViewById2.findViewById(i15);
                            if (imageView != null) {
                                i15 = C19617R.id.button_general_vendors;
                                AppCompatButton appCompatButton = (AppCompatButton) viewFindViewById2.findViewById(i15);
                                if (appCompatButton != null) {
                                    i15 = C19617R.id.button_google_vendors;
                                    AppCompatButton appCompatButton2 = (AppCompatButton) viewFindViewById2.findViewById(i15);
                                    if (appCompatButton2 != null) {
                                        i15 = C19617R.id.button_iab_vendors;
                                        AppCompatButton appCompatButton3 = (AppCompatButton) viewFindViewById2.findViewById(i15);
                                        if (appCompatButton3 != null) {
                                            i15 = C19617R.id.consent_text;
                                            TextView textView2 = (TextView) viewFindViewById2.findViewById(i15);
                                            if (textView2 != null) {
                                                i15 = C19617R.id.filter_vendors;
                                                ImageView imageView2 = (ImageView) viewFindViewById2.findViewById(i15);
                                                if (imageView2 != null) {
                                                    i15 = C19617R.id.footer_layout;
                                                    RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById2.findViewById(i15);
                                                    if (relativeLayout != null) {
                                                        i15 = C19617R.id.leg_int_text;
                                                        TextView textView3 = (TextView) viewFindViewById2.findViewById(i15);
                                                        if (textView3 != null) {
                                                            i15 = C19617R.id.rv_vendors_list;
                                                            RecyclerView recyclerView = (RecyclerView) viewFindViewById2.findViewById(i15);
                                                            if (recyclerView != null) {
                                                                i15 = C19617R.id.search_bar_layout;
                                                                LinearLayout linearLayout = (LinearLayout) viewFindViewById2.findViewById(i15);
                                                                if (linearLayout != null) {
                                                                    i15 = C19617R.id.search_vendor;
                                                                    SearchView searchView = (SearchView) viewFindViewById2.findViewById(i15);
                                                                    if (searchView != null) {
                                                                        i15 = C19617R.id.tab_layout;
                                                                        CardView cardView = (CardView) viewFindViewById2.findViewById(i15);
                                                                        if (cardView != null) {
                                                                            i15 = C19617R.id.vendor_allow_all_title;
                                                                            TextView textView4 = (TextView) viewFindViewById2.findViewById(i15);
                                                                            if (textView4 != null) {
                                                                                i15 = C19617R.id.vendors_confirm_choices_btn;
                                                                                Button button = (Button) viewFindViewById2.findViewById(i15);
                                                                                if (button != null) {
                                                                                    RelativeLayout relativeLayout2 = (RelativeLayout) viewFindViewById2;
                                                                                    i15 = C19617R.id.view2;
                                                                                    View viewFindViewById3 = viewFindViewById2.findViewById(i15);
                                                                                    if (viewFindViewById3 != null && (viewFindViewById = viewFindViewById2.findViewById((i15 = C19617R.id.view3))) != null) {
                                                                                        return new C19838c((CoordinatorLayout) p04, new C19843h(relativeLayout2, textView, switchCompat, switchCompat2, switchCompat3, imageView, appCompatButton, appCompatButton2, appCompatButton3, textView2, imageView2, relativeLayout, textView3, recyclerView, linearLayout, searchView, cardView, textView4, button, relativeLayout2, viewFindViewById3, viewFindViewById));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById2.getResources().getResourceName(i15)));
        }
    }

    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m122960d2 = {"com/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment$initializeSearchView$1$1", "Landroidx/appcompat/widget/SearchView$m;", "", "query", "", "onQueryTextSubmit", "(Ljava/lang/String;)Z", "newText", "onQueryTextChange", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.k2$c */
    public static final class c implements SearchView.InterfaceC1662m {
        public c() {
        }

        @Override // androidx.appcompat.widget.SearchView.InterfaceC1662m
        public boolean onQueryTextChange(@NotNull String newText) {
            Intrinsics.checkNotNullParameter(newText, "newText");
            if (newText.length() == 0) {
                OTVendorListFragment oTVendorListFragment = OTVendorListFragment.this;
                a aVar = OTVendorListFragment.f65998q;
                oTVendorListFragment.m55928N().m56099u3("");
                return false;
            }
            OTVendorListFragment oTVendorListFragment2 = OTVendorListFragment.this;
            a aVar2 = OTVendorListFragment.f65998q;
            oTVendorListFragment2.m55928N().m56099u3(newText);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.InterfaceC1662m
        public boolean onQueryTextSubmit(@NotNull String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            OTVendorListFragment oTVendorListFragment = OTVendorListFragment.this;
            a aVar = OTVendorListFragment.f65998q;
            oTVendorListFragment.m55928N().m56099u3(query);
            return false;
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.k2$d */
    public static final class d extends Lambda implements Function0<Fragment> {

        /* renamed from: d */
        public final /* synthetic */ Fragment f66015d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.f66015d = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public Fragment invoke() {
            return this.f66015d;
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/i1;", "invoke", "()Landroidx/lifecycle/i1;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.k2$e */
    public static final class e extends Lambda implements Function0<InterfaceC4101i1> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f66016d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.f66016d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public InterfaceC4101i1 invoke() {
            return (InterfaceC4101i1) this.f66016d.invoke();
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/h1;", "invoke", "()Landroidx/lifecycle/h1;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.k2$f */
    public static final class f extends Lambda implements Function0<C4098h1> {

        /* renamed from: d */
        public final /* synthetic */ Lazy f66017d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Lazy lazy) {
            super(0);
            this.f66017d = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public C4098h1 invoke() {
            C4098h1 viewModelStore = C4030r0.m18441c(this.f66017d).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Lw4/a;", "invoke", "()Lw4/a;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.k2$g */
    public static final class g extends Lambda implements Function0<AbstractC78835a> {

        /* renamed from: d */
        public final /* synthetic */ Lazy f66018d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0 function0, Lazy lazy) {
            super(0);
            this.f66018d = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public AbstractC78835a invoke() {
            InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(this.f66018d);
            InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
            AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
        }
    }

    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/lifecycle/g1$c;", "invoke", "()Landroidx/lifecycle/g1$c;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.k2$h */
    public static final class h extends Lambda implements Function0<C4095g1.c> {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public C4095g1.c invoke() {
            Application application = OTVendorListFragment.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "requireActivity().application");
            return new OTVendorListViewModel.a(application);
        }
    }

    public OTVendorListFragment() {
        h hVar = new h();
        Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new e(new d(this)));
        this.f66001e = C4030r0.m18440b(this, Reflection.m123839c(OTVendorListViewModel.class), new f(lazyM122955a), new g(null, lazyM122955a), hVar);
        this.f66004h = new C19638j();
    }

    /* renamed from: A0 */
    public static final void m55902A0(OTVendorListFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55931c().f66400b.f66444k.m5537b0(this$0.m55928N().f66359f, true);
    }

    /* renamed from: F */
    public static final boolean m55903F(OTVendorListFragment this$0, DialogInterface dialogInterface, int i14, KeyEvent event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (i14 != 4 || event.getAction() != 1) {
            return false;
        }
        this$0.f66004h.m55617v(new C19542b(13), this$0.f66002f);
        this$0.m55930a(3);
        return true;
    }

    /* renamed from: Z */
    public static final void m55904Z(OTVendorListFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55928N().m56093A3();
    }

    /* renamed from: g */
    public static final void m55905g(OTVendorListFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55928N().m56093A3();
    }

    /* renamed from: h */
    public static final void m55906h(final OTVendorListFragment this$0, DialogInterface dialogInterface) {
        C19667y c19667y;
        C19643c c19643c;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        DialogC18873a dialogC18873a = (DialogC18873a) dialogInterface;
        this$0.f66004h.m55613n(this$0.requireActivity(), dialogC18873a);
        dialogC18873a.setCancelable(false);
        dialogC18873a.setCanceledOnTouchOutside(false);
        VendorListData vendorListDataM18665f = this$0.m55928N().f66362i.m18665f();
        if (vendorListDataM18665f != null && (c19667y = vendorListDataM18665f.vlPageHeaderTitle) != null && (c19643c = c19667y.f65426a) != null) {
            dialogC18873a.setTitle(c19643c.f65264e);
        }
        dialogC18873a.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.r1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                return OTVendorListFragment.m55903F(this.f66107d, dialogInterface2, i14, keyEvent);
            }
        });
    }

    /* renamed from: l0 */
    public static final void m55907l0(OTVendorListFragment this$0, View view) throws JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OTVendorListViewModel oTVendorListViewModelM55928N = this$0.m55928N();
        oTVendorListViewModelM55928N.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.VENDOR_LIST_CONFIRM, OTVendorUtils.CONSENT_TYPE);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTVendorListViewModelM55928N.f66360g;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        }
        this$0.f66004h.m55617v(new C19542b(14), this$0.f66002f);
        C19542b c19542b = new C19542b(17);
        c19542b.f64779d = OTConsentInteractionType.VENDOR_LIST_CONFIRM;
        this$0.f66004h.m55617v(c19542b, this$0.f66002f);
        this$0.m55930a(1);
    }

    /* renamed from: m */
    public static final void m55908m(OTVendorListFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f66004h.m55617v(new C19542b(13), this$0.f66002f);
        this$0.m55930a(3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0052  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m55909n(com.onetrust.otpublishers.headless.p157UI.fragment.OTVendorListFragment r11, com.onetrust.otpublishers.headless.p157UI.DataModels.VendorListData r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.OTVendorListFragment.m55909n(com.onetrust.otpublishers.headless.UI.fragment.k2, com.onetrust.otpublishers.headless.UI.DataModels.k):void");
    }

    /* renamed from: o */
    public static final void m55910o(OTVendorListFragment this$0, VendorListData vendorListData, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(vendorListData, "$vendorListData");
        this$0.m55927C0(vendorListData);
    }

    /* renamed from: o0 */
    public static final void m55911o0(OTVendorListFragment this$0, VendorListData vendorListData, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(vendorListData, "$vendorListData");
        this$0.m55926B0(vendorListData);
    }

    /* renamed from: p */
    public static final void m55912p(OTVendorListFragment this$0, VendorListData vendorListData, CompoundButton compoundButton, boolean z14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(vendorListData, "$vendorListData");
        OTLogger.m55341a(3, "OneTrust", "onCreateViewSetOnCheckedChangeListener " + z14);
        this$0.m55925B(z14, vendorListData);
    }

    /* renamed from: p0 */
    public static final void m55913p0(OTVendorListFragment this$0, List list) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OTVendorGoogleAdapter oTVendorGoogleAdapter = this$0.f66011o;
        if (oTVendorGoogleAdapter == null) {
            Intrinsics.m123828w("googleVendorAdapter");
            oTVendorGoogleAdapter = null;
        }
        oTVendorGoogleAdapter.submitList(list);
    }

    /* renamed from: q */
    public static final void m55914q(OTVendorListFragment this$0, C19843h this_with, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        boolean zIsChecked = this_with.f66436c.isChecked();
        OTVendorListViewModel oTVendorListViewModelM55928N = this$0.m55928N();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTVendorListViewModelM55928N.f66360g;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateAllVendorsConsentLocal((String) C19573z.m55317c(oTVendorListViewModelM55928N.f66363j), zIsChecked);
        }
        oTVendorListViewModelM55928N.m56093A3();
    }

    /* renamed from: q0 */
    public static final void m55915q0(OTVendorListViewModel this_with, OTVendorListFragment this$0, Map it) {
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this_with.m56103y3()) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.m55940y(it);
    }

    /* renamed from: r */
    public static final void m55916r(OTVendorListFragment this$0, Boolean it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SwitchCompat switchCompat = this$0.m55931c().f66400b.f66436c;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        switchCompat.setChecked(it.booleanValue());
    }

    /* renamed from: s */
    public static final void m55917s(OTVendorListFragment oTVendorListFragment, String id4, boolean z14, String mode) throws Resources.NotFoundException {
        OTVendorListViewModel oTVendorListViewModelM55928N = oTVendorListFragment.m55928N();
        oTVendorListViewModelM55928N.getClass();
        Intrinsics.checkNotNullParameter(mode, "vendorMode");
        Intrinsics.checkNotNullParameter(id4, "id");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTVendorListViewModelM55928N.f66360g;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateVendorConsent(mode, id4, z14);
        }
        oTVendorListViewModelM55928N.m56096r3(mode, id4, z14);
        C19542b c19542b = new C19542b(15);
        c19542b.f64777b = id4;
        c19542b.f64778c = z14 ? 1 : 0;
        c19542b.f64780e = mode;
        oTVendorListFragment.f66004h.m55617v(c19542b, oTVendorListFragment.f66002f);
        oTVendorListFragment.f66004h.m55617v(c19542b, oTVendorListFragment.f66002f);
        if (!z14) {
            OTVendorListViewModel oTVendorListViewModelM55928N2 = oTVendorListFragment.m55928N();
            oTVendorListViewModelM55928N2.getClass();
            Intrinsics.checkNotNullParameter(mode, "mode");
            if (Intrinsics.m123810e(mode, OTVendorListMode.IAB) ? oTVendorListViewModelM55928N2.m56103y3() : Intrinsics.m123810e(mode, OTVendorListMode.GOOGLE) ? oTVendorListViewModelM55928N2.m56102x3() : oTVendorListViewModelM55928N2.m56100v3()) {
                oTVendorListFragment.m55931c().f66400b.f66436c.setChecked(z14);
                return;
            }
            return;
        }
        OTVendorListViewModel oTVendorListViewModelM55928N3 = oTVendorListFragment.m55928N();
        oTVendorListViewModelM55928N3.getClass();
        Intrinsics.checkNotNullParameter(mode, "mode");
        OTVendorUtils oTVendorUtils = oTVendorListViewModelM55928N3.f66361h;
        if (oTVendorUtils != null) {
            oTVendorUtils.updateSelectAllButtonStatus(mode);
        }
    }

    /* renamed from: t */
    public static final void m55918t(OTVendorListFragment this$0, List list) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OTVendorAdapter oTVendorAdapter = this$0.f66010n;
        if (oTVendorAdapter == null) {
            Intrinsics.m123828w("iabVendorAdapter");
            oTVendorAdapter = null;
        }
        oTVendorAdapter.submitList(list);
    }

    /* renamed from: u */
    public static final void m55919u(OTVendorListFragment this$0, Map selectedMap) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(selectedMap, "selectedMap");
        this$0.m55928N().m56097s3(selectedMap);
        this$0.m55935r0(!selectedMap.isEmpty(), (VendorListData) C19573z.m55317c(this$0.m55928N().f66362i));
    }

    /* renamed from: v */
    public static final void m55920v(OTVendorListViewModel this_with, OTVendorListFragment this$0, Map it) {
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this_with.m56103y3()) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            this$0.m55940y(it);
        }
    }

    /* renamed from: v0 */
    public static final void m55921v0(OTVendorListFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewOnClickListenerC19771m0 viewOnClickListenerC19771m0 = this$0.f66007k;
        ViewOnClickListenerC19771m0 viewOnClickListenerC19771m02 = null;
        if (viewOnClickListenerC19771m0 == null) {
            Intrinsics.m123828w("purposeListFragment");
            viewOnClickListenerC19771m0 = null;
        }
        if (viewOnClickListenerC19771m0.isAdded()) {
            return;
        }
        viewOnClickListenerC19771m0.f66041t = (String) C19573z.m55317c(this$0.m55928N().f66363j);
        ViewOnClickListenerC19771m0 viewOnClickListenerC19771m03 = this$0.f66007k;
        if (viewOnClickListenerC19771m03 == null) {
            Intrinsics.m123828w("purposeListFragment");
        } else {
            viewOnClickListenerC19771m02 = viewOnClickListenerC19771m03;
        }
        viewOnClickListenerC19771m02.show(this$0.getParentFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    /* renamed from: w0 */
    public static final void m55922w0(OTVendorListFragment this$0, VendorListData vendorListData, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(vendorListData, "$vendorListData");
        this$0.m55941z0(vendorListData);
    }

    /* renamed from: x0 */
    public static final void m55923x0(OTVendorListFragment this$0, List list) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OTVendorGeneralAdapter oTVendorGeneralAdapter = this$0.f66012p;
        if (oTVendorGeneralAdapter == null) {
            Intrinsics.m123828w("generalVendorAdapter");
            oTVendorGeneralAdapter = null;
        }
        oTVendorGeneralAdapter.submitList(list);
    }

    /* renamed from: y0 */
    public static final boolean m55924y0(OTVendorListFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55928N().m56099u3("");
        return false;
    }

    /* renamed from: B */
    public final void m55925B(boolean z14, VendorListData vendorListData) {
        C19638j c19638j;
        Context contextRequireContext;
        SwitchCompat switchCompat;
        String str;
        String str2;
        C19843h c19843h = m55931c().f66400b;
        if (z14) {
            c19638j = this.f66004h;
            contextRequireContext = requireContext();
            switchCompat = c19843h.f66436c;
            str = vendorListData.toggleTrackColor;
            str2 = vendorListData.toggleThumbOnColor;
        } else {
            c19638j = this.f66004h;
            contextRequireContext = requireContext();
            switchCompat = c19843h.f66436c;
            str = vendorListData.toggleTrackColor;
            str2 = vendorListData.toggleThumbOffColor;
        }
        c19638j.m55612m(contextRequireContext, switchCompat, str, str2);
    }

    /* renamed from: B0 */
    public final void m55926B0(VendorListData vendorListData) {
        C19843h c19843h = m55931c().f66400b;
        m55928N().m56101w3(OTVendorListMode.GOOGLE);
        m55928N().m56093A3();
        ImageView filterVendors = c19843h.f66441h;
        Intrinsics.checkNotNullExpressionValue(filterVendors, "filterVendors");
        filterVendors.setVisibility(8);
        SearchView searchVendor = c19843h.f66444k;
        Intrinsics.checkNotNullExpressionValue(searchVendor, "searchVendor");
        searchVendor.setVisibility(0);
        SwitchCompat allConsentToggle = c19843h.f66436c;
        Intrinsics.checkNotNullExpressionValue(allConsentToggle, "allConsentToggle");
        allConsentToggle.setVisibility(0);
        TextView vendorAllowAllTitle = c19843h.f66446m;
        Intrinsics.checkNotNullExpressionValue(vendorAllowAllTitle, "vendorAllowAllTitle");
        vendorAllowAllTitle.setVisibility(0);
        View view3 = c19843h.f66449p;
        Intrinsics.checkNotNullExpressionValue(view3, "view3");
        view3.setVisibility(0);
        RecyclerView recyclerView = c19843h.f66443j;
        OTVendorGoogleAdapter oTVendorGoogleAdapter = this.f66011o;
        if (oTVendorGoogleAdapter == null) {
            Intrinsics.m123828w("googleVendorAdapter");
            oTVendorGoogleAdapter = null;
        }
        recyclerView.setAdapter(oTVendorGoogleAdapter);
        AppCompatButton buttonGoogleVendors = c19843h.f66439f;
        Intrinsics.checkNotNullExpressionValue(buttonGoogleVendors, "buttonGoogleVendors");
        AppCompatButton buttonIabVendors = c19843h.f66440g;
        Intrinsics.checkNotNullExpressionValue(buttonIabVendors, "buttonIabVendors");
        AppCompatButton buttonGeneralVendors = c19843h.f66438e;
        Intrinsics.checkNotNullExpressionValue(buttonGeneralVendors, "buttonGeneralVendors");
        m55934f(vendorListData, buttonGoogleVendors, buttonIabVendors, buttonGeneralVendors);
    }

    /* renamed from: C0 */
    public final void m55927C0(VendorListData vendorListData) {
        C19843h c19843h = m55931c().f66400b;
        m55928N().m56101w3(OTVendorListMode.IAB);
        m55928N().m56093A3();
        ImageView filterVendors = c19843h.f66441h;
        Intrinsics.checkNotNullExpressionValue(filterVendors, "filterVendors");
        filterVendors.setVisibility(0);
        SearchView searchVendor = c19843h.f66444k;
        Intrinsics.checkNotNullExpressionValue(searchVendor, "searchVendor");
        searchVendor.setVisibility(0);
        SwitchCompat allConsentToggle = c19843h.f66436c;
        Intrinsics.checkNotNullExpressionValue(allConsentToggle, "allConsentToggle");
        allConsentToggle.setVisibility(0);
        TextView vendorAllowAllTitle = c19843h.f66446m;
        Intrinsics.checkNotNullExpressionValue(vendorAllowAllTitle, "vendorAllowAllTitle");
        vendorAllowAllTitle.setVisibility(0);
        View view3 = c19843h.f66449p;
        Intrinsics.checkNotNullExpressionValue(view3, "view3");
        view3.setVisibility(0);
        RecyclerView recyclerView = c19843h.f66443j;
        OTVendorAdapter oTVendorAdapter = this.f66010n;
        if (oTVendorAdapter == null) {
            Intrinsics.m123828w("iabVendorAdapter");
            oTVendorAdapter = null;
        }
        recyclerView.setAdapter(oTVendorAdapter);
        AppCompatButton buttonIabVendors = c19843h.f66440g;
        Intrinsics.checkNotNullExpressionValue(buttonIabVendors, "buttonIabVendors");
        AppCompatButton buttonGeneralVendors = c19843h.f66438e;
        Intrinsics.checkNotNullExpressionValue(buttonGeneralVendors, "buttonGeneralVendors");
        AppCompatButton buttonGoogleVendors = c19843h.f66439f;
        Intrinsics.checkNotNullExpressionValue(buttonGoogleVendors, "buttonGoogleVendors");
        m55934f(vendorListData, buttonIabVendors, buttonGeneralVendors, buttonGoogleVendors);
        m55935r0(m55928N().m56104z3(), vendorListData);
    }

    /* renamed from: N */
    public final OTVendorListViewModel m55928N() {
        return (OTVendorListViewModel) this.f66001e.getValue();
    }

    /* renamed from: U */
    public final void m55929U(final VendorListData vendorListData) {
        final C19843h c19843h = m55931c().f66400b;
        c19843h.f66436c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.t1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                OTVendorListFragment.m55912p(this.f66115a, vendorListData, compoundButton, z14);
            }
        });
        c19843h.f66437d.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTVendorListFragment.m55908m(this.f66148d, view);
            }
        });
        c19843h.f66447n.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                OTVendorListFragment.m55907l0(this.f66152d, view);
            }
        });
        c19843h.f66436c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTVendorListFragment.m55914q(this.f66156d, c19843h, view);
            }
        });
        c19843h.f66441h.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTVendorListFragment.m55921v0(this.f66178d, view);
            }
        });
        c19843h.f66440g.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTVendorListFragment.m55910o(this.f66184d, vendorListData, view);
            }
        });
        c19843h.f66439f.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTVendorListFragment.m55911o0(this.f65797d, vendorListData, view);
            }
        });
        c19843h.f66438e.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTVendorListFragment.m55922w0(this.f65802d, vendorListData, view);
            }
        });
    }

    /* renamed from: a */
    public final void m55930a(int i14) {
        dismiss();
        InterfaceC19669a interfaceC19669a = this.f66005i;
        if (interfaceC19669a != null) {
            interfaceC19669a.mo55683a(i14);
        }
        ((Map) C19573z.m55317c(m55928N().f66365l)).clear();
    }

    /* renamed from: c */
    public final C19838c m55931c() {
        return (C19838c) this.f66000d.getValue(this, f65999r[0]);
    }

    /* renamed from: d */
    public final void m55932d(@NotNull OTPublishersHeadlessSDK otPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        this.f66006j = otPublishersHeadlessSDK;
    }

    /* renamed from: e */
    public final void m55933e(VendorListData vendorListData) {
        SearchView searchView = m55931c().f66400b.f66444k;
        C19639a c19639a = vendorListData.searchBarProperty;
        String str = c19639a.f65243i;
        Intrinsics.checkNotNullExpressionValue(str, "searchBarProperty.placeHolderText");
        if (str.length() > 0) {
            searchView.setQueryHint(c19639a.f65243i);
        }
        String str2 = c19639a.f65236b;
        if (str2 != null && str2.length() != 0) {
            ((EditText) searchView.findViewById(C1533R.id.search_src_text)).setTextColor(Color.parseColor(c19639a.f65236b));
        }
        String str3 = c19639a.f65237c;
        if (str3 != null && str3.length() != 0) {
            ((EditText) searchView.findViewById(C1533R.id.search_src_text)).setHintTextColor(Color.parseColor(c19639a.f65237c));
        }
        View viewFindViewById = searchView.findViewById(C1533R.id.search_src_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<EditText>(a…pat.R.id.search_src_text)");
        C19721g.m55793a((TextView) viewFindViewById);
        View viewFindViewById2 = searchView.findViewById(C1533R.id.search_src_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById<EditText>(a…pat.R.id.search_src_text)");
        C19655m c19655m = c19639a.f65244j.f65260a;
        Intrinsics.checkNotNullExpressionValue(c19655m, "searchBarProperty.searchTextProperty.fontProperty");
        C19721g.m55796d((TextView) viewFindViewById2, c19655m, this.f66003g);
        String str4 = c19639a.f65238d;
        if (str4 != null && str4.length() != 0) {
            ((ImageView) searchView.findViewById(C1533R.id.search_mag_icon)).setColorFilter(Color.parseColor(c19639a.f65238d), PorterDuff.Mode.SRC_IN);
        }
        String str5 = c19639a.f65240f;
        if (str5 != null && str5.length() != 0) {
            ((ImageView) searchView.findViewById(C1533R.id.search_close_btn)).setColorFilter(Color.parseColor(c19639a.f65240f), PorterDuff.Mode.SRC_IN);
        }
        searchView.findViewById(C1533R.id.search_edit_frame).setBackgroundResource(C19617R.drawable.ot_search_border);
        String str6 = c19639a.f65241g;
        String str7 = c19639a.f65239e;
        String str8 = c19639a.f65235a;
        String str9 = c19639a.f65242h;
        GradientDrawable gradientDrawable = new GradientDrawable();
        Intrinsics.m123812g(str6);
        gradientDrawable.setStroke(Integer.parseInt(str6), Color.parseColor(str7));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(str8));
        Intrinsics.m123812g(str9);
        gradientDrawable.setCornerRadius(Float.parseFloat(str9));
        searchView.findViewById(C1533R.id.search_edit_frame).setBackground(gradientDrawable);
    }

    /* renamed from: f */
    public final void m55934f(VendorListData vendorListData, Button button, Button button2, Button button3) {
        C19843h c19843h = m55931c().f66400b;
        String str = vendorListData.confirmMyChoiceProperty.f65299b;
        OTVendorListViewModel oTVendorListViewModelM55928N = m55928N();
        String strMo55576c = ((VendorListData) C19573z.m55317c(oTVendorListViewModelM55928N.f66362i)).confirmMyChoiceProperty.mo55576c();
        boolean z14 = true;
        if (strMo55576c == null || strMo55576c.length() == 0) {
            strMo55576c = null;
        }
        if (strMo55576c == null) {
            strMo55576c = ((VendorListData) C19573z.m55317c(oTVendorListViewModelM55928N.f66362i)).pcButtonTextColor;
        }
        OTVendorListViewModel oTVendorListViewModelM55928N2 = m55928N();
        String str2 = ((VendorListData) C19573z.m55317c(oTVendorListViewModelM55928N2.f66362i)).vlTitleTextProperty.f65262c;
        if (str2 != null && str2.length() != 0) {
            z14 = false;
        }
        String str3 = z14 ? null : str2;
        if (str3 == null) {
            str3 = ((VendorListData) C19573z.m55317c(oTVendorListViewModelM55928N2.f66362i)).pcTextColor;
        }
        C19573z.m55329o(button, strMo55576c);
        Intrinsics.checkNotNullParameter(button, "<this>");
        if (str != null && str.length() != 0) {
            button.setBackgroundColor(Color.parseColor(str));
        }
        C19573z.m55329o(button2, str3);
        button2.setBackgroundColor(0);
        C19573z.m55329o(button3, str3);
        button3.setBackgroundColor(0);
        c19843h.f66445l.setCardBackgroundColor(0);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        OTVendorListViewModel oTVendorListViewModelM55928N = m55928N();
        Bundle arguments = getArguments();
        oTVendorListViewModelM55928N.getClass();
        if (arguments != null) {
            oTVendorListViewModelM55928N.m56101w3((arguments.containsKey("generalVendors") && arguments.getBoolean("generalVendors")) ? OTVendorListMode.GENERAL : OTVendorListMode.IAB);
            String string = arguments.getString("PURPOSE_MAP");
            Map<String, String> mapM18665f = (oTVendorListViewModelM55928N.m56103y3() ? oTVendorListViewModelM55928N.f66365l : oTVendorListViewModelM55928N.f66366m).m18665f();
            if (mapM18665f == null || mapM18665f.isEmpty()) {
                Map<String, String> mapM56095p3 = oTVendorListViewModelM55928N.m56095p3(string);
                if (mapM56095p3 == null) {
                    mapM56095p3 = new LinkedHashMap<>();
                }
                oTVendorListViewModelM55928N.m56097s3(mapM56095p3);
            }
        }
        FragmentActivity activity = getActivity();
        if (C19827c.m56039j(activity, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string2 = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (C19598b.m55455u(string2)) {
                string2 = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string2.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string3 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!C19598b.m55455u(string3)) {
                    str = string3;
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                OTVendorListFragment.m55906h(this.f65924a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewM55605c = this.f66004h.m55605c(requireContext(), inflater, container, C19617R.layout.fragment_ot_vendors_list);
        Intrinsics.checkNotNullExpressionValue(viewM55605c, "uiUtils.getOTView(requir…fragment_ot_vendors_list)");
        return viewM55605c;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        OTVendorUtils oTVendorUtils = m55928N().f66361h;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(null);
        }
        this.f66002f = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (!m55936s0(C19638j.m55593b(requireContext(), this.f66003g))) {
            dismiss();
            return;
        }
        C19827c.m56036g("VendorsList", getContext(), view);
        OTConfiguration oTConfiguration = this.f66003g;
        ViewOnClickListenerC19821y2 viewOnClickListenerC19821y2 = new ViewOnClickListenerC19821y2();
        Bundle bundle = new Bundle();
        bundle.putString("string", OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        viewOnClickListenerC19821y2.setArguments(bundle);
        viewOnClickListenerC19821y2.f66236w0 = oTConfiguration;
        Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC19821y2, "newInstance(\n           …otConfiguration\n        )");
        this.f66008l = viewOnClickListenerC19821y2;
        OTConfiguration oTConfiguration2 = this.f66003g;
        ViewOnClickListenerC19802u viewOnClickListenerC19802u = new ViewOnClickListenerC19802u();
        Bundle bundle2 = new Bundle();
        bundle2.putString("string", OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
        viewOnClickListenerC19802u.setArguments(bundle2);
        viewOnClickListenerC19802u.f66146z = oTConfiguration2;
        Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC19802u, "newInstance(\n           …otConfiguration\n        )");
        this.f66009m = viewOnClickListenerC19802u;
        m55937t0();
    }

    /* renamed from: r0 */
    public final void m55935r0(boolean z14, VendorListData vendorListData) {
        C19843h c19843h = m55931c().f66400b;
        String str = z14 ? vendorListData.filterOnColor : vendorListData.filterOffColor;
        if (str == null) {
            return;
        }
        c19843h.f66441h.getDrawable().setTint(Color.parseColor(str));
    }

    /* renamed from: s0 */
    public final boolean m55936s0(int i14) {
        final OTVendorListViewModel oTVendorListViewModelM55928N = m55928N();
        if (this.f66006j == null) {
            Context context = getContext();
            Intrinsics.m123812g(context);
            this.f66006j = new OTPublishersHeadlessSDK(context);
        }
        OTPublishersHeadlessSDK otPublishersHeadlessSDK = this.f66006j;
        Intrinsics.m123812g(otPublishersHeadlessSDK);
        oTVendorListViewModelM55928N.getClass();
        Intrinsics.checkNotNullParameter(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        oTVendorListViewModelM55928N.f66360g = otPublishersHeadlessSDK;
        oTVendorListViewModelM55928N.f66361h = otPublishersHeadlessSDK.getOtVendorUtils();
        if (!oTVendorListViewModelM55928N.m56098t3(i14)) {
            return false;
        }
        oTVendorListViewModelM55928N.f66365l.m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.onetrust.otpublishers.headless.UI.fragment.o1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                OTVendorListFragment.m55920v(oTVendorListViewModelM55928N, this, (Map) obj);
            }
        });
        oTVendorListViewModelM55928N.f66366m.m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.onetrust.otpublishers.headless.UI.fragment.z1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                OTVendorListFragment.m55915q0(oTVendorListViewModelM55928N, this, (Map) obj);
            }
        });
        oTVendorListViewModelM55928N.f66362i.m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.onetrust.otpublishers.headless.UI.fragment.c2
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                OTVendorListFragment.m55909n(this.f65821d, (VendorListData) obj);
            }
        });
        oTVendorListViewModelM55928N.f66367n.m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.onetrust.otpublishers.headless.UI.fragment.d2
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                OTVendorListFragment.m55918t(this.f65825d, (List) obj);
            }
        });
        oTVendorListViewModelM55928N.f66368o.m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.onetrust.otpublishers.headless.UI.fragment.e2
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                OTVendorListFragment.m55913p0(this.f65829d, (List) obj);
            }
        });
        oTVendorListViewModelM55928N.f66369p.m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.onetrust.otpublishers.headless.UI.fragment.f2
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                OTVendorListFragment.m55923x0(this.f65849d, (List) obj);
            }
        });
        oTVendorListViewModelM55928N.f66364k.m18669j(getViewLifecycleOwner(), new InterfaceC4106k0() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g2
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                OTVendorListFragment.m55916r(this.f65920d, (Boolean) obj);
            }
        });
        return true;
    }

    /* renamed from: t0 */
    public final void m55937t0() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.fragment.i2
            @Override // java.lang.Runnable
            public final void run() {
                OTVendorListFragment.m55902A0(this.f65928d);
            }
        });
    }

    /* renamed from: u0 */
    public final void m55938u0(VendorListData vendorListData) {
        SearchView searchView = m55931c().f66400b.f66444k;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new c());
        searchView.setOnCloseListener(new SearchView.InterfaceC1661l() { // from class: com.onetrust.otpublishers.headless.UI.fragment.q1
            @Override // androidx.appcompat.widget.SearchView.InterfaceC1661l
            /* renamed from: a */
            public final boolean mo5555a() {
                return OTVendorListFragment.m55924y0(this.f66103a);
            }
        });
        m55933e(vendorListData);
    }

    /* renamed from: w */
    public final void m55939w(String str, String str2) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        if (Intrinsics.m123810e(str2, OTVendorListMode.IAB)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = m55928N().f66360g;
            if ((oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getVendorDetails(str2, str) : null) == null && (oTPublishersHeadlessSDK = m55928N().f66360g) != null) {
                oTPublishersHeadlessSDK.reInitVendorArray();
            }
        }
        if (Intrinsics.m123810e(str2, OTVendorListMode.IAB)) {
            ViewOnClickListenerC19821y2 viewOnClickListenerC19821y2 = this.f66008l;
            if (viewOnClickListenerC19821y2 == null) {
                Intrinsics.m123828w("vendorsDetailsFragment");
                viewOnClickListenerC19821y2 = null;
            }
            if (viewOnClickListenerC19821y2.isAdded() || getActivity() == null) {
                return;
            }
            ViewOnClickListenerC19821y2 viewOnClickListenerC19821y22 = this.f66008l;
            if (viewOnClickListenerC19821y22 == null) {
                Intrinsics.m123828w("vendorsDetailsFragment");
                viewOnClickListenerC19821y22 = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = m55928N().f66360g;
            if (oTPublishersHeadlessSDK3 != null) {
                viewOnClickListenerC19821y22.f66191D = oTPublishersHeadlessSDK3;
            }
            viewOnClickListenerC19821y22.f66242z0 = this.f66002f;
            viewOnClickListenerC19821y22.setArguments(C33545c.m99648b(TuplesKt.m122991a("vendorId", str)));
            viewOnClickListenerC19821y22.f66207T = new ViewOnClickListenerC19821y2.b() { // from class: com.onetrust.otpublishers.headless.UI.fragment.j2
                @Override // com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19821y2.b
                /* renamed from: a */
                public final void mo55901a() {
                    OTVendorListFragment.m55905g(this.f65994a);
                }
            };
            viewOnClickListenerC19821y22.show(getParentFragmentManager(), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        }
        if (Intrinsics.m123810e(str2, OTVendorListMode.GENERAL)) {
            ViewOnClickListenerC19802u viewOnClickListenerC19802u = this.f66009m;
            if (viewOnClickListenerC19802u == null) {
                Intrinsics.m123828w("vendorsGeneralDetailsFragment");
                viewOnClickListenerC19802u = null;
            }
            if (viewOnClickListenerC19802u.isAdded() || getActivity() == null) {
                return;
            }
            ViewOnClickListenerC19802u viewOnClickListenerC19802u2 = this.f66009m;
            if (viewOnClickListenerC19802u2 == null) {
                Intrinsics.m123828w("vendorsGeneralDetailsFragment");
                viewOnClickListenerC19802u2 = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = m55928N().f66360g;
            if (oTPublishersHeadlessSDK4 != null) {
                viewOnClickListenerC19802u2.f66132l = oTPublishersHeadlessSDK4;
            }
            viewOnClickListenerC19802u2.f66122E = this.f66002f;
            viewOnClickListenerC19802u2.setArguments(C33545c.m99648b(TuplesKt.m122991a("vendorId", str)));
            viewOnClickListenerC19802u2.f66139s = new ViewOnClickListenerC19802u.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.p1
                @Override // com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19802u.a
                /* renamed from: a */
                public final void mo55957a() {
                    OTVendorListFragment.m55904Z(this.f66081a);
                }
            };
            viewOnClickListenerC19802u2.show(getParentFragmentManager(), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
        }
        if (Intrinsics.m123810e(str2, OTVendorListMode.GOOGLE)) {
            C59133d c59133dM185043b = new C59133d.b().m185043b();
            Intrinsics.checkNotNullExpressionValue(c59133dM185043b, "builder.build()");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = m55928N().f66360g;
            JSONObject vendorDetails = oTPublishersHeadlessSDK5 != null ? oTPublishersHeadlessSDK5.getVendorDetails(str2, str) : null;
            String strM55311D = vendorDetails != null ? C19573z.m55311D(vendorDetails, "policyUrl") : null;
            if (strM55311D == null || strM55311D.length() == 0) {
                return;
            }
            Uri uri = Uri.parse(strM55311D);
            Context context = getContext();
            if (context != null) {
                c59133dM185043b.m185040a(context, uri);
            }
        }
    }

    /* renamed from: y */
    public final void m55940y(Map<String, String> map) {
        OTConfiguration oTConfiguration = this.f66003g;
        String str = (String) C19573z.m55317c(m55928N().f66363j);
        ViewOnClickListenerC19771m0 viewOnClickListenerC19771m0 = new ViewOnClickListenerC19771m0();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        viewOnClickListenerC19771m0.setArguments(bundle);
        viewOnClickListenerC19771m0.f66036o = map;
        viewOnClickListenerC19771m0.f66035n = map;
        viewOnClickListenerC19771m0.f66038q = oTConfiguration;
        viewOnClickListenerC19771m0.f66041t = str;
        Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC19771m0, "newInstance(\n           …ireValue(),\n            )");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = m55928N().f66360g;
        if (oTPublishersHeadlessSDK != null) {
            viewOnClickListenerC19771m0.f66033l = oTPublishersHeadlessSDK;
        }
        viewOnClickListenerC19771m0.f66034m = new ViewOnClickListenerC19771m0.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.s1
            @Override // com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19771m0.a
            /* renamed from: a */
            public final void mo55947a(Map map2) {
                OTVendorListFragment.m55919u(this.f66111a, map2);
            }
        };
        this.f66007k = viewOnClickListenerC19771m0;
    }

    /* renamed from: z0 */
    public final void m55941z0(VendorListData vendorListData) {
        C19843h c19843h = m55931c().f66400b;
        m55928N().m56101w3(OTVendorListMode.GENERAL);
        m55928N().m56093A3();
        ImageView filterVendors = c19843h.f66441h;
        Intrinsics.checkNotNullExpressionValue(filterVendors, "filterVendors");
        filterVendors.setVisibility(0);
        SearchView searchVendor = c19843h.f66444k;
        Intrinsics.checkNotNullExpressionValue(searchVendor, "searchVendor");
        searchVendor.setVisibility(0);
        RecyclerView recyclerView = c19843h.f66443j;
        OTVendorGeneralAdapter oTVendorGeneralAdapter = this.f66012p;
        if (oTVendorGeneralAdapter == null) {
            Intrinsics.m123828w("generalVendorAdapter");
            oTVendorGeneralAdapter = null;
        }
        recyclerView.setAdapter(oTVendorGeneralAdapter);
        boolean z14 = vendorListData.isGeneralVendorToggleEnabled;
        SwitchCompat allConsentToggle = c19843h.f66436c;
        Intrinsics.checkNotNullExpressionValue(allConsentToggle, "allConsentToggle");
        allConsentToggle.setVisibility(z14 ? 0 : 8);
        TextView vendorAllowAllTitle = c19843h.f66446m;
        Intrinsics.checkNotNullExpressionValue(vendorAllowAllTitle, "vendorAllowAllTitle");
        vendorAllowAllTitle.setVisibility(z14 ? 0 : 8);
        View view3 = c19843h.f66449p;
        Intrinsics.checkNotNullExpressionValue(view3, "view3");
        view3.setVisibility(z14 ? 0 : 8);
        AppCompatButton buttonGeneralVendors = c19843h.f66438e;
        Intrinsics.checkNotNullExpressionValue(buttonGeneralVendors, "buttonGeneralVendors");
        AppCompatButton buttonIabVendors = c19843h.f66440g;
        Intrinsics.checkNotNullExpressionValue(buttonIabVendors, "buttonIabVendors");
        AppCompatButton buttonGoogleVendors = c19843h.f66439f;
        Intrinsics.checkNotNullExpressionValue(buttonGoogleVendors, "buttonGoogleVendors");
        m55934f(vendorListData, buttonGeneralVendors, buttonIabVendors, buttonGoogleVendors);
        m55935r0(!((Map) C19573z.m55317c(m55928N().f66366m)).isEmpty(), vendorListData);
    }
}
