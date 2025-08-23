package com.onetrust.otpublishers.headless.p157UI.fragment;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.google.android.material.C18818R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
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
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.databinding.C19836a;
import com.onetrust.otpublishers.headless.p157UI.DataModels.BannerData;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19630b;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19663u;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19664v;
import com.onetrust.otpublishers.headless.p157UI.extensions.C19721g;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.p157UI.viewmodel.OTBannerViewModel;
import java.util.Objects;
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
import p308i3.C33545c;
import p692w4.AbstractC78835a;

@Metadata(m122959d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001}B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J)\u0010(\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J!\u0010.\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b0\u0010%J)\u00101\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b1\u0010)J\u0017\u00102\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b4\u0010%J)\u00105\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b5\u0010)J)\u00106\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b6\u0010)J\u0017\u00107\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b7\u00103J\u0017\u00108\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b8\u00103J\u0017\u00109\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b9\u00103J\u0017\u0010:\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b:\u00103J\u000f\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010\u0004J\u0017\u0010<\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b<\u00103J\u000f\u0010=\u001a\u00020\u0007H\u0003¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0007H\u0002¢\u0006\u0004\b>\u0010\u0004J\u001f\u0010A\u001a\u00020\u00072\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bC\u0010\u001fJ\u000f\u0010D\u001a\u00020\u0007H\u0002¢\u0006\u0004\bD\u0010\u0004J\u0017\u0010F\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bH\u00103J\u000f\u0010I\u001a\u00020\u0007H\u0002¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010\u0004J\u0015\u0010M\u001a\u00020\u00072\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\u0015\u0010Q\u001a\u00020\u00072\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u00072\u0006\u0010S\u001a\u00020EH\u0002¢\u0006\u0004\bT\u0010GJ\u001b\u0010X\u001a\u00020\u0007*\u00020U2\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YR\u001e\u0010[\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010mR\u0016\u0010o\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010r\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010u\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u001b\u0010|\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{¨\u0006~"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "", "interactionType", "allSDKViewDismissed", "(Ljava/lang/String;)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "bannerData", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;", "otBannerUIProperty", "configureBannerAdditionalDescription", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;)V", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "otGlobalUIProperty", "configureBannerButtons", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;)V", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/CloseButtonProperty;", "closeButtonProperty", "configureBannerCloseButton", "(Lcom/onetrust/otpublishers/headless/UI/UIProperty/CloseButtonProperty;)V", "configureBannerCloseButtonText", "(Lcom/onetrust/otpublishers/headless/UI/UIProperty/CloseButtonProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;)V", "configureBannerDescriptions", "configureBannerElements", "configureBannerLogo", "(Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;)V", "configureBannerTitles", "configureButtons", "configureCookiesButtons", "configureLayouts", "configureSmallBannerCloseButton", "configureSmallBannerElements", "configureSmallBannerTitle", "initializeFragments", "initializeOnClicks", "initializeViewModel", "onAcceptCookiesClicked", "", "saveDefaultState", "onCloseBannerClicked", "(ZLjava/lang/String;)V", "onCloseButtonClicked", "onCookiesSettingClicked", "", "onInteraction", "(I)V", "onPrivacyClicked", "onRejectClicked", "onShowVendorsClicked", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "setEventListener", "(Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;)V", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", ListElement.JSON_PROPERTY_ORIENTATION, "setupFullHeight", "Landroid/widget/ImageView;", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/LogoProperty;", "logoProperty", "showLogo", "(Landroid/widget/ImageView;Lcom/onetrust/otpublishers/headless/UI/UIProperty/LogoProperty;)V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behaviour", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", "binding$delegate", "Lcom/onetrust/otpublishers/headless/UI/Helper/b;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", "binding", "Landroid/widget/FrameLayout;", "bottomSheet", "Landroid/widget/FrameLayout;", "Lcom/google/android/material/bottomsheet/a;", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/a;", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPCFragment;", "preferenceCenterFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPCFragment;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "vendorsListFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel;", "viewModel", "Companion", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.fragment.q, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTBannerFragment extends C18874b implements InterfaceC19669a {

    /* renamed from: d */
    public OTPublishersHeadlessSDK f66085d;

    /* renamed from: e */
    @NotNull
    public final C19630b f66086e = C19573z.m55316b(this, b.f66096d);

    /* renamed from: f */
    @NotNull
    public final Lazy f66087f;

    /* renamed from: g */
    public C19541a f66088g;

    /* renamed from: h */
    public OTConfiguration f66089h;

    /* renamed from: i */
    public OTVendorListFragment f66090i;

    /* renamed from: j */
    public ViewOnClickListenerC19759j0 f66091j;

    /* renamed from: k */
    @NotNull
    public final C19638j f66092k;

    /* renamed from: l */
    public BottomSheetBehavior<View> f66093l;

    /* renamed from: m */
    public FrameLayout f66094m;

    /* renamed from: n */
    public DialogC18873a f66095n;

    /* renamed from: p */
    public static final /* synthetic */ KProperty<Object>[] f66084p = {Reflection.m123848l(new PropertyReference1Impl(OTBannerFragment.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", 0))};

    /* renamed from: o */
    @NotNull
    public static final a f66083o = new a();

    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment$Companion;", "", "<init>", "()V", "", "fragmentTag", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment;", "newInstance", "(Ljava/lang/String;Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment;", "", "INTERACTION_CLOSE_PC", "I", "INTERACTION_CLOSE_UCP_OPTIONS", "INTERACTION_CLOSE_UI", "INTERACTION_CLOSE_VL", "INTERACTION_REFRESH_PC", "TAG", "Ljava/lang/String;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.q$a */
    public static final class a {
    }

    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.q$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, C19836a> {

        /* renamed from: d */
        public static final b f66096d = new b();

        public b() {
            super(1, C19836a.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public C19836a invoke(View view) {
            View p04 = view;
            Intrinsics.checkNotNullParameter(p04, "p0");
            int i14 = C19617R.id.alert_notice_text;
            TextView textView = (TextView) p04.findViewById(i14);
            if (textView != null) {
                i14 = C19617R.id.banner_additional_desc_after_desc;
                TextView textView2 = (TextView) p04.findViewById(i14);
                if (textView2 != null) {
                    i14 = C19617R.id.banner_additional_desc_after_dpd;
                    TextView textView3 = (TextView) p04.findViewById(i14);
                    if (textView3 != null) {
                        i14 = C19617R.id.banner_additional_desc_after_title;
                        TextView textView4 = (TextView) p04.findViewById(i14);
                        if (textView4 != null) {
                            i14 = C19617R.id.banner_IAB_desc;
                            TextView textView5 = (TextView) p04.findViewById(i14);
                            if (textView5 != null) {
                                i14 = C19617R.id.banner_IAB_title;
                                TextView textView6 = (TextView) p04.findViewById(i14);
                                if (textView6 != null) {
                                    RelativeLayout relativeLayout = (RelativeLayout) p04;
                                    i14 = C19617R.id.banner_logo;
                                    ImageView imageView = (ImageView) p04.findViewById(i14);
                                    if (imageView != null) {
                                        i14 = C19617R.id.banner_title;
                                        TextView textView7 = (TextView) p04.findViewById(i14);
                                        if (textView7 != null) {
                                            i14 = C19617R.id.banner_top_layout;
                                            LinearLayout linearLayout = (LinearLayout) p04.findViewById(i14);
                                            if (linearLayout != null) {
                                                i14 = C19617R.id.btn_accept_cookies;
                                                Button button = (Button) p04.findViewById(i14);
                                                if (button != null) {
                                                    i14 = C19617R.id.btn_reject_cookies;
                                                    Button button2 = (Button) p04.findViewById(i14);
                                                    if (button2 != null) {
                                                        i14 = C19617R.id.button_layout;
                                                        LinearLayout linearLayout2 = (LinearLayout) p04.findViewById(i14);
                                                        if (linearLayout2 != null) {
                                                            i14 = C19617R.id.close_banner;
                                                            ImageView imageView2 = (ImageView) p04.findViewById(i14);
                                                            if (imageView2 != null) {
                                                                i14 = C19617R.id.close_banner_button;
                                                                Button button3 = (Button) p04.findViewById(i14);
                                                                if (button3 != null) {
                                                                    i14 = C19617R.id.close_banner_text;
                                                                    TextView textView8 = (TextView) p04.findViewById(i14);
                                                                    if (textView8 != null) {
                                                                        i14 = C19617R.id.cookie_policy_banner;
                                                                        TextView textView9 = (TextView) p04.findViewById(i14);
                                                                        if (textView9 != null) {
                                                                            i14 = C19617R.id.cookies_setting;
                                                                            TextView textView10 = (TextView) p04.findViewById(i14);
                                                                            if (textView10 != null) {
                                                                                i14 = C19617R.id.cookies_setting_button;
                                                                                Button button4 = (Button) p04.findViewById(i14);
                                                                                if (button4 != null) {
                                                                                    i14 = C19617R.id.cookies_text_layout;
                                                                                    ScrollView scrollView = (ScrollView) p04.findViewById(i14);
                                                                                    if (scrollView != null) {
                                                                                        i14 = C19617R.id.floating_button_layout;
                                                                                        LinearLayout linearLayout3 = (LinearLayout) p04.findViewById(i14);
                                                                                        if (linearLayout3 != null) {
                                                                                            i14 = C19617R.id.show_vendors_list;
                                                                                            TextView textView11 = (TextView) p04.findViewById(i14);
                                                                                            if (textView11 != null) {
                                                                                                i14 = C19617R.id.small_banner_close;
                                                                                                ImageView imageView3 = (ImageView) p04.findViewById(i14);
                                                                                                if (imageView3 != null) {
                                                                                                    i14 = C19617R.id.small_banner_title;
                                                                                                    TextView textView12 = (TextView) p04.findViewById(i14);
                                                                                                    if (textView12 != null) {
                                                                                                        i14 = C19617R.id.small_banner_top_layout;
                                                                                                        RelativeLayout relativeLayout2 = (RelativeLayout) p04.findViewById(i14);
                                                                                                        if (relativeLayout2 != null) {
                                                                                                            return new C19836a(relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, relativeLayout, imageView, textView7, linearLayout, button, button2, linearLayout2, imageView2, button3, textView8, textView9, textView10, button4, scrollView, linearLayout3, textView11, imageView3, textView12, relativeLayout2);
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
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(p04.getResources().getResourceName(i14)));
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.q$c */
    public static final class c extends Lambda implements Function0<Fragment> {

        /* renamed from: d */
        public final /* synthetic */ Fragment f66097d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f66097d = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public Fragment invoke() {
            return this.f66097d;
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/i1;", "invoke", "()Landroidx/lifecycle/i1;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.q$d */
    public static final class d extends Lambda implements Function0<InterfaceC4101i1> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f66098d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f66098d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC4101i1 invoke() {
            return (InterfaceC4101i1) this.f66098d.invoke();
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/h1;", "invoke", "()Landroidx/lifecycle/h1;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.q$e */
    public static final class e extends Lambda implements Function0<C4098h1> {

        /* renamed from: d */
        public final /* synthetic */ Lazy f66099d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Lazy lazy) {
            super(0);
            this.f66099d = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public C4098h1 invoke() {
            C4098h1 viewModelStore = C4030r0.m18441c(this.f66099d).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Lw4/a;", "invoke", "()Lw4/a;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.q$f */
    public static final class f extends Lambda implements Function0<AbstractC78835a> {

        /* renamed from: d */
        public final /* synthetic */ Lazy f66100d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, Lazy lazy) {
            super(0);
            this.f66100d = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public AbstractC78835a invoke() {
            InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(this.f66100d);
            InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
            AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
        }
    }

    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/lifecycle/g1$c;", "invoke", "()Landroidx/lifecycle/g1$c;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: com.onetrust.otpublishers.headless.UI.fragment.q$g */
    public static final class g extends Lambda implements Function0<C4095g1.c> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public C4095g1.c invoke() {
            Application application = OTBannerFragment.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "requireActivity().application");
            return new OTBannerViewModel.a(application, OTBannerFragment.this.f66085d);
        }
    }

    public OTBannerFragment() {
        g gVar = new g();
        Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new d(new c(this)));
        this.f66087f = C4030r0.m18440b(this, Reflection.m123839c(OTBannerViewModel.class), new e(lazyM122955a), new f(null, lazyM122955a), gVar);
        this.f66092k = new C19638j();
    }

    /* renamed from: B */
    public static final void m55958B(OTBannerFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55979v();
    }

    /* renamed from: F */
    public static final void m55959F(OTBannerFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55979v();
    }

    /* renamed from: N */
    public static final void m55960N(OTBannerFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OTVendorListFragment oTVendorListFragment = this$0.f66090i;
        OTVendorListFragment oTVendorListFragment2 = null;
        if (oTVendorListFragment == null) {
            Intrinsics.m123828w("vendorsListFragment");
            oTVendorListFragment = null;
        }
        if (oTVendorListFragment.isAdded() || this$0.getActivity() == null) {
            return;
        }
        OTVendorListFragment oTVendorListFragment3 = this$0.f66090i;
        if (oTVendorListFragment3 == null) {
            Intrinsics.m123828w("vendorsListFragment");
            oTVendorListFragment3 = null;
        }
        oTVendorListFragment3.setArguments(C33545c.m99648b(TuplesKt.m122991a("IS_FILTERED_VENDOR_LIST", Boolean.FALSE)));
        OTVendorListFragment oTVendorListFragment4 = this$0.f66090i;
        if (oTVendorListFragment4 == null) {
            Intrinsics.m123828w("vendorsListFragment");
        } else {
            oTVendorListFragment2 = oTVendorListFragment4;
        }
        oTVendorListFragment2.show(this$0.requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        this$0.f66092k.m55617v(new C19542b(12), this$0.f66088g);
    }

    /* renamed from: U */
    public static final void m55961U(OTBannerFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55976q().m56082p3(OTConsentInteractionType.BANNER_REJECT_ALL);
        this$0.f66092k.m55617v(new C19542b(4), this$0.f66088g);
        this$0.m55974n(OTConsentInteractionType.BANNER_REJECT_ALL);
    }

    /* renamed from: f */
    public static final void m55962f(final OTBannerFragment this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        this$0.f66095n = (DialogC18873a) dialogInterface;
        if (C19827c.m56039j(this$0.getContext(), "OT_BANNERonCreateDialog")) {
            this$0.m55977r(this$0.getResources().getConfiguration().orientation);
        }
        DialogC18873a dialogC18873a = this$0.f66095n;
        this$0.f66094m = dialogC18873a != null ? (FrameLayout) dialogC18873a.findViewById(C18818R.id.design_bottom_sheet) : null;
        DialogC18873a dialogC18873a2 = this$0.f66095n;
        if (dialogC18873a2 != null) {
            dialogC18873a2.setCancelable(false);
        }
        DialogC18873a dialogC18873a3 = this$0.f66095n;
        if (dialogC18873a3 != null) {
            dialogC18873a3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i14, KeyEvent keyEvent) {
                    return OTBannerFragment.m55966p(this.f65850d, dialogInterface2, i14, keyEvent);
                }
            });
        }
    }

    /* renamed from: g */
    public static final void m55963g(OTBannerFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55975o(true, OTConsentInteractionType.BANNER_CLOSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:284:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x054a A[PHI: r11
  0x054a: PHI (r11v33 java.lang.String) = (r11v32 java.lang.String), (r11v40 java.lang.String), (r11v41 java.lang.String) binds: [B:301:0x0514, B:319:0x053c, B:322:0x0548] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0694  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m55964h(com.onetrust.otpublishers.headless.p157UI.fragment.OTBannerFragment r23, com.onetrust.otpublishers.headless.p157UI.DataModels.BannerData r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2168
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.OTBannerFragment.m55964h(com.onetrust.otpublishers.headless.UI.fragment.q, com.onetrust.otpublishers.headless.UI.DataModels.a):void");
    }

    /* renamed from: m */
    public static final void m55965m(OTBannerFragment this$0, C19663u otBannerUIProperty, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(otBannerUIProperty, "$otBannerUIProperty");
        C19598b.m55451q(this$0.requireContext(), otBannerUIProperty.f65366l.f65326b);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m55966p(com.onetrust.otpublishers.headless.p157UI.fragment.OTBannerFragment r1, android.content.DialogInterface r2, int r3, android.view.KeyEvent r4) {
        /*
            java.lang.String r2 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            java.lang.String r2 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r2 = 4
            r0 = 0
            if (r3 != r2) goto L55
            int r2 = r4.getAction()
            r3 = 1
            if (r2 != r3) goto L55
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r1.f66089h
            java.lang.String r4 = "Banner - Back"
            if (r2 == 0) goto L45
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            boolean r2 = r2.isBannerBackButtonDisabled()
            if (r2 == 0) goto L25
            goto L45
        L25:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r1.f66089h
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            boolean r2 = r2.isBannerBackButtonDisMissUI()
            if (r2 == 0) goto L34
            r1.m55975o(r0, r4)
            return r3
        L34:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r1.f66089h
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            boolean r2 = r2.isBannerBackButtonCloseBanner()
            if (r2 == 0) goto L55
            java.lang.String r2 = "Banner - Close"
            r1.m55975o(r3, r2)
            return r3
        L45:
            com.onetrust.otpublishers.headless.Internal.Event.b r2 = new com.onetrust.otpublishers.headless.Internal.Event.b
            r3 = 18
            r2.<init>(r3)
            r2.f64779d = r4
            com.onetrust.otpublishers.headless.UI.Helper.j r3 = r1.f66092k
            com.onetrust.otpublishers.headless.Internal.Event.a r1 = r1.f66088g
            r3.m55617v(r2, r1)
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.OTBannerFragment.m55966p(com.onetrust.otpublishers.headless.UI.fragment.q, android.content.DialogInterface, int, android.view.KeyEvent):boolean");
    }

    /* renamed from: s */
    public static final void m55967s(OTBannerFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55975o(true, OTConsentInteractionType.BANNER_CLOSE);
    }

    /* renamed from: u */
    public static final void m55968u(OTBannerFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55975o(true, OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING);
    }

    /* renamed from: w */
    public static final void m55969w(OTBannerFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55975o(true, OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING);
    }

    /* renamed from: y */
    public static final void m55970y(OTBannerFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m55976q().m56082p3(OTConsentInteractionType.BANNER_ALLOW_ALL);
        this$0.f66092k.m55617v(new C19542b(3), this$0.f66088g);
        this$0.m55974n(OTConsentInteractionType.BANNER_ALLOW_ALL);
    }

    @Override // com.onetrust.otpublishers.headless.p157UI.InterfaceC19669a
    /* renamed from: a */
    public void mo55683a(int i14) {
        if (i14 == 1) {
            dismiss();
            return;
        }
        if (i14 == 2) {
            ViewOnClickListenerC19759j0 viewOnClickListenerC19759j0M55878e = ViewOnClickListenerC19759j0.m55878e(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, this.f66088g, this.f66089h);
            Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC19759j0M55878e, "newInstance(\n           …nfiguration\n            )");
            viewOnClickListenerC19759j0M55878e.f65933D = this;
            viewOnClickListenerC19759j0M55878e.f65930A = m55976q().f66331d;
            this.f66091j = viewOnClickListenerC19759j0M55878e;
            return;
        }
        if (i14 != 3) {
            return;
        }
        OTVendorListFragment oTVendorListFragmentM55942a = OTVendorListFragment.f65998q.m55942a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f66088g, this.f66089h);
        oTVendorListFragmentM55942a.m55932d(m55976q().f66331d);
        oTVendorListFragmentM55942a.f66005i = this;
        this.f66090i = oTVendorListFragmentM55942a;
    }

    /* renamed from: c */
    public final C19836a m55971c() {
        return (C19836a) this.f66086e.getValue(this, f66084p[0]);
    }

    /* renamed from: d */
    public final void m55972d(BannerData bannerData, C19663u c19663u, C19664v c19664v) {
        String str;
        String str2;
        String str3;
        String str4;
        C19663u c19663u2;
        C19648f c19648f;
        C19663u c19663u3;
        C19648f c19648f2;
        C19663u c19663u4;
        C19648f c19648f3;
        C19663u c19663u5;
        C19648f c19648f4;
        C19663u c19663u6;
        C19648f c19648f5;
        C19663u c19663u7;
        C19648f c19648f6;
        String str5;
        C19836a c19836aM55971c = m55971c();
        Button button = c19836aM55971c.f66382l;
        C19648f c19648f7 = c19663u.f65363i;
        Intrinsics.checkNotNullExpressionValue(c19648f7, "otBannerUIProperty.acceptAllButtonProperty");
        button.setText(bannerData.alertAllowCookiesText);
        Intrinsics.checkNotNullExpressionValue(button, "");
        button.setVisibility((!bannerData.showBannerAcceptButton || (str5 = bannerData.alertAllowCookiesText) == null || str5.length() == 0) ? 8 : 0);
        OTBannerViewModel oTBannerViewModelM55976q = m55976q();
        BannerData bannerDataM18665f = oTBannerViewModelM55976q.f66333f.m18665f();
        String str6 = (bannerDataM18665f == null || (c19663u7 = bannerDataM18665f.otBannerUIProperty) == null || (c19648f6 = c19663u7.f65363i) == null) ? null : c19648f6.f65299b;
        boolean z14 = true;
        if (str6 == null || str6.length() == 0) {
            str6 = null;
        }
        if (str6 != null) {
            str = str6;
        } else {
            BannerData bannerDataM18665f2 = oTBannerViewModelM55976q.f66333f.m18665f();
            if (bannerDataM18665f2 != null) {
                str6 = bannerDataM18665f2.buttonColor;
                str = str6;
            } else {
                str = null;
            }
        }
        OTBannerViewModel oTBannerViewModelM55976q2 = m55976q();
        BannerData bannerDataM18665f3 = oTBannerViewModelM55976q2.f66333f.m18665f();
        String strMo55576c = (bannerDataM18665f3 == null || (c19663u6 = bannerDataM18665f3.otBannerUIProperty) == null || (c19648f5 = c19663u6.f65363i) == null) ? null : c19648f5.mo55576c();
        if (strMo55576c == null || strMo55576c.length() == 0) {
            strMo55576c = null;
        }
        if (strMo55576c != null) {
            str2 = strMo55576c;
        } else {
            BannerData bannerDataM18665f4 = oTBannerViewModelM55976q2.f66333f.m18665f();
            if (bannerDataM18665f4 != null) {
                strMo55576c = bannerDataM18665f4.buttonTextColor;
                str2 = strMo55576c;
            } else {
                str2 = null;
            }
        }
        C19573z.m55327m(button, c19648f7, str, str2, c19648f7.f65301d, this.f66089h);
        Button button2 = c19836aM55971c.f66383m;
        C19648f c19648f8 = c19663u.f65364j;
        Intrinsics.checkNotNullExpressionValue(c19648f8, "otBannerUIProperty.rejectAllButtonProperty");
        Intrinsics.checkNotNullExpressionValue(button2, "");
        button2.setVisibility(bannerData.bannerShowRejectAllButton ? 0 : 8);
        button2.setText(bannerData.bannerRejectAllButtonText);
        OTBannerViewModel oTBannerViewModelM55976q3 = m55976q();
        BannerData bannerDataM18665f5 = oTBannerViewModelM55976q3.f66333f.m18665f();
        String str7 = (bannerDataM18665f5 == null || (c19663u5 = bannerDataM18665f5.otBannerUIProperty) == null || (c19648f4 = c19663u5.f65364j) == null) ? null : c19648f4.f65299b;
        if (str7 == null || str7.length() == 0) {
            str7 = null;
        }
        if (str7 != null) {
            str3 = str7;
        } else {
            BannerData bannerDataM18665f6 = oTBannerViewModelM55976q3.f66333f.m18665f();
            if (bannerDataM18665f6 != null) {
                str7 = bannerDataM18665f6.buttonColor;
                str3 = str7;
            } else {
                str3 = null;
            }
        }
        OTBannerViewModel oTBannerViewModelM55976q4 = m55976q();
        BannerData bannerDataM18665f7 = oTBannerViewModelM55976q4.f66333f.m18665f();
        String strMo55576c2 = (bannerDataM18665f7 == null || (c19663u4 = bannerDataM18665f7.otBannerUIProperty) == null || (c19648f3 = c19663u4.f65364j) == null) ? null : c19648f3.mo55576c();
        if (strMo55576c2 == null || strMo55576c2.length() == 0) {
            strMo55576c2 = null;
        }
        if (strMo55576c2 != null) {
            str4 = strMo55576c2;
        } else {
            BannerData bannerDataM18665f8 = oTBannerViewModelM55976q4.f66333f.m18665f();
            if (bannerDataM18665f8 != null) {
                strMo55576c2 = bannerDataM18665f8.buttonTextColor;
                str4 = strMo55576c2;
            } else {
                str4 = null;
            }
        }
        C19573z.m55327m(button2, c19648f8, str3, str4, c19648f8.f65301d, this.f66089h);
        C19836a c19836aM55971c2 = m55971c();
        C19648f buttonProperty = c19663u.f65365k;
        Intrinsics.checkNotNullExpressionValue(buttonProperty, "otBannerUIProperty.showPreferencesButtonProperty");
        Button button3 = c19836aM55971c2.f66390t;
        button3.setText(bannerData.alertMoreInfoText);
        Intrinsics.checkNotNullExpressionValue(button3, "");
        button3.setVisibility(bannerData.m55571c(1) ? 0 : 8);
        OTBannerViewModel oTBannerViewModelM55976q5 = m55976q();
        BannerData bannerDataM18665f9 = oTBannerViewModelM55976q5.f66333f.m18665f();
        String str8 = (bannerDataM18665f9 == null || (c19663u3 = bannerDataM18665f9.otBannerUIProperty) == null || (c19648f2 = c19663u3.f65365k) == null) ? null : c19648f2.f65299b;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 == null) {
            BannerData bannerDataM18665f10 = oTBannerViewModelM55976q5.f66333f.m18665f();
            str8 = bannerDataM18665f10 != null ? bannerDataM18665f10.bannerMPButtonColor : null;
        }
        String strM56084r3 = m55976q().m56084r3();
        OTBannerViewModel oTBannerViewModelM55976q6 = m55976q();
        BannerData bannerDataM18665f11 = oTBannerViewModelM55976q6.f66333f.m18665f();
        String str9 = (bannerDataM18665f11 == null || (c19663u2 = bannerDataM18665f11.otBannerUIProperty) == null || (c19648f = c19663u2.f65365k) == null) ? null : c19648f.f65301d;
        if (str9 != null && str9.length() != 0) {
            z14 = false;
        }
        if (z14) {
            str9 = null;
        }
        if (str9 == null) {
            BannerData bannerDataM18665f12 = oTBannerViewModelM55976q6.f66333f.m18665f();
            str9 = bannerDataM18665f12 != null ? bannerDataM18665f12.bannerMPButtonTextColor : null;
        }
        C19573z.m55327m(button3, buttonProperty, str8, strM56084r3, str9, this.f66089h);
        TextView textView = c19836aM55971c2.f66389s;
        textView.setText(bannerData.alertMoreInfoText);
        Intrinsics.checkNotNullExpressionValue(textView, "");
        textView.setVisibility(bannerData.m55571c(0) ? 0 : 8);
        String strM56084r32 = m55976q().m56084r3();
        OTConfiguration oTConfiguration = this.f66089h;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(buttonProperty, "buttonProperty");
        C19655m c19655m = buttonProperty.f65298a;
        Intrinsics.checkNotNullExpressionValue(c19655m, "buttonProperty.fontProperty");
        C19721g.m55796d(textView, c19655m, oTConfiguration);
        String str10 = c19655m.f65321b;
        if (str10 != null && str10.length() != 0) {
            String str11 = c19655m.f65321b;
            Intrinsics.m123812g(str11);
            textView.setTextSize(Float.parseFloat(str11));
        }
        if (strM56084r32 != null && strM56084r32.length() != 0) {
            textView.setTextColor(Color.parseColor(strM56084r32));
        }
        C19721g.m55798f(textView, c19664v);
    }

    /* renamed from: e */
    public final void m55973e(final C19663u c19663u) {
        C19836a c19836aM55971c = m55971c();
        c19836aM55971c.f66382l.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55970y(this.f65925d, view);
            }
        });
        c19836aM55971c.f66390t.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55958B(this.f65929d, view);
            }
        });
        c19836aM55971c.f66389s.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55959F(this.f65995d, view);
            }
        });
        c19836aM55971c.f66392v.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55960N(this.f66020d, view);
            }
        });
        c19836aM55971c.f66383m.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55961U(this.f66024d, view);
            }
        });
        c19836aM55971c.f66388r.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55965m(this.f66044d, c19663u, view);
            }
        });
        c19836aM55971c.f66393w.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55963g(this.f66074d, view);
            }
        });
        c19836aM55971c.f66385o.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55967s(this.f66079d, view);
            }
        });
        c19836aM55971c.f66387q.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55968u(this.f65826d, view);
            }
        });
        c19836aM55971c.f66386p.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTBannerFragment.m55969w(this.f65830d, view);
            }
        });
    }

    /* renamed from: n */
    public final void m55974n(String str) {
        C19542b c19542b = new C19542b(17);
        c19542b.f64779d = str;
        this.f66092k.m55617v(c19542b, this.f66088g);
        dismiss();
    }

    /* renamed from: o */
    public final void m55975o(boolean z14, String str) {
        if (z14) {
            m55976q().m56082p3(str);
        }
        this.f66092k.m55617v(new C19542b(2), this.f66088g);
        m55974n(str);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        OTLogger.m55341a(3, "OTSDKBanner", "onConfigurationChanged:");
        if (this.f66095n == null && getActivity() != null) {
            OTLogger.m55341a(3, "OTSDKBanner", "onConfigurationChanged: null instance found, recreating bottomSheetDialog");
            FragmentActivity activity = getActivity();
            Intrinsics.m123812g(activity);
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!C19598b.m55455u(string)) {
                str = string;
            }
            this.f66095n = str.equals(OTThemeConstants.OT_SDK_UI_THEME) ? new DialogC18873a(requireActivity(), C19617R.style.OTSDKTheme) : new DialogC18873a(requireActivity());
        }
        m55977r(newConfig.orientation);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        Context context = getContext();
        if (C19827c.m56039j(context, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (C19598b.m55455u(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.d
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                OTBannerFragment.m55962f(this.f65822a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewM55605c = this.f66092k.m55605c(requireContext(), inflater, container, C19617R.layout.fragment_ot_banner);
        Intrinsics.checkNotNullExpressionValue(viewM55605c, "uiUtils.getOTView(requir…ayout.fragment_ot_banner)");
        return viewM55605c;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f66088g = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m55978t();
        ViewOnClickListenerC19759j0 viewOnClickListenerC19759j0M55878e = ViewOnClickListenerC19759j0.m55878e(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, this.f66088g, this.f66089h);
        Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC19759j0M55878e, "newInstance(\n           …otConfiguration\n        )");
        viewOnClickListenerC19759j0M55878e.f65933D = this;
        viewOnClickListenerC19759j0M55878e.f65930A = m55976q().f66331d;
        this.f66091j = viewOnClickListenerC19759j0M55878e;
        OTVendorListFragment oTVendorListFragmentM55942a = OTVendorListFragment.f65998q.m55942a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f66088g, this.f66089h);
        oTVendorListFragmentM55942a.f66005i = this;
        oTVendorListFragmentM55942a.m55932d(m55976q().f66331d);
        this.f66090i = oTVendorListFragmentM55942a;
    }

    /* renamed from: q */
    public final OTBannerViewModel m55976q() {
        return (OTBannerViewModel) this.f66087f.getValue();
    }

    /* renamed from: r */
    public final void m55977r(int i14) {
        int height;
        C19663u c19663u;
        DialogC18873a dialogC18873a = this.f66095n;
        String str = null;
        FrameLayout frameLayout = dialogC18873a != null ? (FrameLayout) dialogC18873a.findViewById(C19617R.id.design_bottom_sheet) : null;
        this.f66094m = frameLayout;
        if (frameLayout != null) {
            this.f66093l = BottomSheetBehavior.m50089G(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "it.layoutParams");
            Context context = getContext();
            if (Build.VERSION.SDK_INT >= 30) {
                Objects.requireNonNull(context);
                WindowMetrics currentWindowMetrics = ((Activity) context).getWindowManager().getCurrentWindowMetrics();
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
                int i15 = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
                int i16 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
                Rect bounds = currentWindowMetrics.getBounds();
                height = new Size(bounds.width() - i15, bounds.height() - i16).getHeight();
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Objects.requireNonNull(context);
                ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                height = displayMetrics.heightPixels;
            }
            layoutParams.height = height;
            BannerData bannerDataM18665f = m55976q().f66333f.m18665f();
            if (bannerDataM18665f != null && (c19663u = bannerDataM18665f.otBannerUIProperty) != null) {
                str = c19663u.f65356b;
            }
            double d14 = 1.0d;
            if (str != null && str.length() != 0) {
                int iHashCode = str.hashCode();
                if (iHashCode != 288473524) {
                    if (iHashCode != 1945285198) {
                        if (iHashCode == 2002049644 && str.equals(OTBannerHeightRatio.ONE_HALF)) {
                            d14 = 0.5d;
                        }
                    } else if (str.equals(OTBannerHeightRatio.ONE_THIRD)) {
                        d14 = 0.33d;
                    }
                } else if (str.equals(OTBannerHeightRatio.TWO_THIRD)) {
                    d14 = 0.66d;
                }
            }
            if (2 != i14) {
                layoutParams.height = (int) (height * d14);
            }
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior<View> bottomSheetBehavior = this.f66093l;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m50140g0(height);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0398  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55978t() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.fragment.OTBannerFragment.m55978t():void");
    }

    /* renamed from: v */
    public final void m55979v() {
        ViewOnClickListenerC19759j0 viewOnClickListenerC19759j0 = this.f66091j;
        ViewOnClickListenerC19759j0 viewOnClickListenerC19759j02 = null;
        if (viewOnClickListenerC19759j0 == null) {
            Intrinsics.m123828w("preferenceCenterFragment");
            viewOnClickListenerC19759j0 = null;
        }
        if (viewOnClickListenerC19759j0.isAdded() || getActivity() == null) {
            return;
        }
        ViewOnClickListenerC19759j0 viewOnClickListenerC19759j03 = this.f66091j;
        if (viewOnClickListenerC19759j03 == null) {
            Intrinsics.m123828w("preferenceCenterFragment");
        } else {
            viewOnClickListenerC19759j02 = viewOnClickListenerC19759j03;
        }
        viewOnClickListenerC19759j02.show(requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
        C19542b c19542b = new C19542b(5);
        c19542b.f64781f = oTUIDisplayReason;
        this.f66092k.m55617v(c19542b, this.f66088g);
    }
}
