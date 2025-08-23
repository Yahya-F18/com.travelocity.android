package com.expedia.bookings.launch.referral.invite;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.InterfaceC4106k0;
import androidx.view.result.ActivityResult;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.data.referral.ReferralCodeResponse;
import com.expedia.bookings.data.referral.ReferralConfigResponse;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.referral.invite.receiver.ShareReferralCodeBroadCastReceiver;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.NetworkError;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.profile.communicationpref.BottomToastKt;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import java.util.Map;
import jr3.C37921a;
import kotlin.C53513x2;
import kotlin.Deprecated;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28658m;
import p658v0.C76975c;
import zs3.InterfaceC88517g;

/* compiled from: InviteFriendActivity.kt */
@Metadata(m122959d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 º\u00012\u00020\u0001:\u0004»\u0001º\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J+\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010 J\u000f\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010\u0003J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u000103H\u0014¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u00020\u00042\n\b\u0002\u00107\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b8\u0010 J\r\u00109\u001a\u00020\u0004¢\u0006\u0004\b9\u0010\u0003J\r\u0010:\u001a\u00020\u0004¢\u0006\u0004\b:\u0010\u0003J#\u0010=\u001a\u00020\u00042\b\u0010<\u001a\u0004\u0018\u00010;2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b=\u0010>J9\u0010@\u001a\u0004\u0018\u00010?2\b\u0010<\u001a\u0004\u0018\u00010;2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0004H\u0017¢\u0006\u0004\bB\u0010\u0003R\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010L\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010KR\u001b\u0010O\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010E\u001a\u0004\bN\u0010KR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010E\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010E\u001a\u0004\bW\u0010XR\u001b\u0010\\\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010E\u001a\u0004\b[\u0010KR\u001b\u0010_\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010E\u001a\u0004\b^\u0010KR\u001b\u0010b\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010E\u001a\u0004\ba\u0010KR\u001b\u0010e\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010E\u001a\u0004\bd\u0010KR\u001b\u0010h\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010E\u001a\u0004\bg\u0010KR\u001b\u0010k\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010E\u001a\u0004\bj\u0010KR\u001b\u0010o\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010E\u001a\u0004\bm\u0010nR\u001b\u0010r\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010E\u001a\u0004\bq\u0010nR\u001b\u0010w\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010E\u001a\u0004\bu\u0010vR\u0016\u0010x\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010yR)\u0010{\u001a\b\u0012\u0004\u0012\u00020?0z8\u0006@\u0006X\u0086.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R*\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R(\u0010\u0096\u0001\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0005\b\u009a\u0001\u0010 R(\u0010\u009b\u0001\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u0097\u0001\u001a\u0006\b\u009c\u0001\u0010\u0099\u0001\"\u0005\b\u009d\u0001\u0010 R*\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R*\u0010¦\u0001\u001a\u00030¥\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R*\u0010\u00ad\u0001\u001a\u00030¬\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R\u0019\u0010³\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R#\u0010¶\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040µ\u00018\u0006¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001¨\u0006¼\u0001"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/invite/InviteFriendActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "shareTextLauncherResults", "setUpToolBar", "Lcom/expedia/bookings/data/referral/ReferralConfigResponse;", "it", "", "", "", "stringsMap", "setUpFieldValues", "(Lcom/expedia/bookings/data/referral/ReferralConfigResponse;Ljava/util/Map;)V", "", "isShow", "showTnc", "(Z)V", "config", "setTncText", "(Lcom/expedia/bookings/data/referral/ReferralConfigResponse;)V", "setTermsConditions", "handleTncAlignment", "Lcom/eg/android/ui/components/TextView;", "textView", "Lcom/expedia/android/design/component/UDSButton;", "udsButton", "alignTncAboveInviteBtn", "(Lcom/eg/android/ui/components/TextView;Lcom/expedia/android/design/component/UDSButton;)V", "url", "openTnCInBrowser", "(Ljava/lang/String;)V", "hideProgressBar", "showProgressBar", "Lcom/expedia/bookings/utils/NetworkError;", "error", "handleNetworkError", "(Lcom/expedia/bookings/utils/NetworkError;)V", GrowthMobileProviderImpl.MESSAGE, "showApiErrorDialog", "showSnackBarError", "setClick", "inviteFriend", "trackSignInButtonClick", "doLogin", "handleBackPressed", "Lcom/expedia/bookings/launch/referral/invite/InviteFriendViewModel;", "viewModel", "setViewModel", "(Lcom/expedia/bookings/launch/referral/invite/InviteFriendViewModel;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "pageLocation", "bindViewModel", "showUI", "getReferralCode", "Lcom/expedia/bookings/data/referral/ReferralCodeResponse;", "referralCode", "shareDialog", "(Lcom/expedia/bookings/data/referral/ReferralCodeResponse;Ljava/lang/String;)V", "Landroid/content/Intent;", "getShareIntent", "(Lcom/expedia/bookings/data/referral/ReferralCodeResponse;Ljava/util/Map;Ljava/lang/String;)Landroid/content/Intent;", "onBackPressed", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "tvTnc$delegate", "getTvTnc", "()Lcom/eg/android/ui/components/TextView;", "tvTnc", "tvTncFooter$delegate", "getTvTncFooter", "tvTncFooter", "Landroid/widget/ProgressBar;", "pbLoader$delegate", "getPbLoader", "()Landroid/widget/ProgressBar;", "pbLoader", "Landroid/widget/LinearLayout;", "viewContainer$delegate", "getViewContainer", "()Landroid/widget/LinearLayout;", "viewContainer", "tvHeading$delegate", "getTvHeading", "tvHeading", "tvYouSaveHeading$delegate", "getTvYouSaveHeading", "tvYouSaveHeading", "tvBookHotelText$delegate", "getTvBookHotelText", "tvBookHotelText", "tvYouSaveTxt$delegate", "getTvYouSaveTxt", "tvYouSaveTxt", "tvHowItWorksTxt2$delegate", "getTvHowItWorksTxt2", "tvHowItWorksTxt2", "tvTermsConditionFooter$delegate", "getTvTermsConditionFooter", "tvTermsConditionFooter", "btnInvite$delegate", "getBtnInvite", "()Lcom/expedia/android/design/component/UDSButton;", "btnInvite", "btnInviteFooter$delegate", "getBtnInviteFooter", "btnInviteFooter", "Landroidx/compose/ui/platform/ComposeView;", "snackBar$delegate", "getSnackBar", "()Landroidx/compose/ui/platform/ComposeView;", "snackBar", "inviteFriendViewModel", "Lcom/expedia/bookings/launch/referral/invite/InviteFriendViewModel;", "Lf/b;", "shareTextLauncher", "Lf/b;", "getShareTextLauncher", "()Lf/b;", "setShareTextLauncher", "(Lf/b;)V", "Lcom/expedia/bookings/launch/referral/invite/InviteFriendActivity$TEMPLATE;", "templateType", "Lcom/expedia/bookings/launch/referral/invite/InviteFriendActivity$TEMPLATE;", "getTemplateType", "()Lcom/expedia/bookings/launch/referral/invite/InviteFriendActivity$TEMPLATE;", "setTemplateType", "(Lcom/expedia/bookings/launch/referral/invite/InviteFriendActivity$TEMPLATE;)V", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "setSignInLauncher", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "getFeatureSource", "()Lcom/expedia/bookings/features/FeatureSource;", "setFeatureSource", "(Lcom/expedia/bookings/features/FeatureSource;)V", "termsAndConditionUrl", "Ljava/lang/String;", "getTermsAndConditionUrl", "()Ljava/lang/String;", "setTermsAndConditionUrl", "couponDiscount", "getCouponDiscount", "setCouponDiscount", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "setPointOfSaleSource", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "hasLaunchedFromRaf", "Z", "Lkotlin/Function0;", "cancelFun", "Lkotlin/jvm/functions/Function0;", "getCancelFun", "()Lkotlin/jvm/functions/Function0;", "Companion", "TEMPLATE", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class InviteFriendActivity extends AbstractAppCompatActivity {

    @NotNull
    public static final String ERROR_GENERATING_RAF_LINK = "ERROR_GENERATING_RAF_LINK";

    @NotNull
    public static final String HAS_LAUNCHED_FROM_RAF = "HAS_LAUNCHED_FROM_RAF";

    @NotNull
    public static final String RAF_PAGE_LOCATION = "RAF_PAGE_LOCATION";
    public String couponDiscount;
    public FeatureSource featureSource;
    private boolean hasLaunchedFromRaf;
    private InviteFriendViewModel inviteFriendViewModel;
    public PointOfSaleSource pointOfSaleSource;
    public AbstractC26144b<Intent> shareTextLauncher;
    public SharedPreferences sharedPreferences;
    public SignInLauncher signInLauncher;
    public String termsAndConditionUrl;
    public TnLEvaluator tnLEvaluator;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "tvTnc", "getTvTnc()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "tvTncFooter", "getTvTncFooter()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "pbLoader", "getPbLoader()Landroid/widget/ProgressBar;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "viewContainer", "getViewContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "tvHeading", "getTvHeading()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "tvYouSaveHeading", "getTvYouSaveHeading()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "tvBookHotelText", "getTvBookHotelText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "tvYouSaveTxt", "getTvYouSaveTxt()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "tvHowItWorksTxt2", "getTvHowItWorksTxt2()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "tvTermsConditionFooter", "getTvTermsConditionFooter()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "btnInvite", "getBtnInvite()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "btnInviteFooter", "getBtnInviteFooter()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(InviteFriendActivity.class, "snackBar", "getSnackBar()Landroidx/compose/ui/platform/ComposeView;", 0))};
    public static final int $stable = 8;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar = KotterKnifeKt.bindView(this, C9869R.id.invite_friend_toolbar);

    /* renamed from: tvTnc$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tvTnc = KotterKnifeKt.bindView(this, C9869R.id.tv_t_n_c);

    /* renamed from: tvTncFooter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tvTncFooter = KotterKnifeKt.bindView(this, C9869R.id.tv_t_n_c_footer);

    /* renamed from: pbLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pbLoader = KotterKnifeKt.bindView(this, C9869R.id.pb_invite_friend_loading);

    /* renamed from: viewContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewContainer = KotterKnifeKt.bindView(this, C9869R.id.ll_container);

    /* renamed from: tvHeading$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tvHeading = KotterKnifeKt.bindView(this, C9869R.id.tv_save_on_hotel_when_invite);

    /* renamed from: tvYouSaveHeading$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tvYouSaveHeading = KotterKnifeKt.bindView(this, C9869R.id.tv_you_save);

    /* renamed from: tvBookHotelText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tvBookHotelText = KotterKnifeKt.bindView(this, C9869R.id.tv_book_hotel_text);

    /* renamed from: tvYouSaveTxt$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tvYouSaveTxt = KotterKnifeKt.bindView(this, C9869R.id.tv_you_save_text);

    /* renamed from: tvHowItWorksTxt2$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tvHowItWorksTxt2 = KotterKnifeKt.bindView(this, C9869R.id.tv_book_hotel_heading);

    /* renamed from: tvTermsConditionFooter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tvTermsConditionFooter = KotterKnifeKt.bindView(this, C9869R.id.tv_terms_conditions_footer);

    /* renamed from: btnInvite$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty btnInvite = KotterKnifeKt.bindView(this, C9869R.id.btn_invite);

    /* renamed from: btnInviteFooter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty btnInviteFooter = KotterKnifeKt.bindView(this, C9869R.id.btn_invite_footer);

    /* renamed from: snackBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty snackBar = KotterKnifeKt.bindView(this, C9869R.id.bottom_snack_bar);

    @NotNull
    private TEMPLATE templateType = TEMPLATE.PERCENT;

    @NotNull
    private final Function0<Unit> cancelFun = new Function0() { // from class: com.expedia.bookings.launch.referral.invite.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InviteFriendActivity.cancelFun$lambda$12(this.f48746d);
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InviteFriendActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/invite/InviteFriendActivity$TEMPLATE;", "", "<init>", "(Ljava/lang/String;I)V", "AMOUNT", "PERCENT", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TEMPLATE {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TEMPLATE[] $VALUES;
        public static final TEMPLATE AMOUNT = new TEMPLATE("AMOUNT", 0);
        public static final TEMPLATE PERCENT = new TEMPLATE("PERCENT", 1);

        private static final /* synthetic */ TEMPLATE[] $values() {
            return new TEMPLATE[]{AMOUNT, PERCENT};
        }

        static {
            TEMPLATE[] templateArr$values = $values();
            $VALUES = templateArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(templateArr$values);
        }

        private TEMPLATE(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<TEMPLATE> getEntries() {
            return $ENTRIES;
        }

        public static TEMPLATE valueOf(String str) {
            return (TEMPLATE) Enum.valueOf(TEMPLATE.class, str);
        }

        public static TEMPLATE[] values() {
            return (TEMPLATE[]) $VALUES.clone();
        }
    }

    private final void alignTncAboveInviteBtn(TextView textView, UDSButton udsButton) {
        if ((textView.getLayoutParams() instanceof RelativeLayout.LayoutParams) && (udsButton.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.removeRule(3);
            int i14 = layoutParams2.topMargin;
            ViewGroup.LayoutParams layoutParams3 = udsButton.getLayoutParams();
            Intrinsics.m123813h(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
            layoutParams4.addRule(3, textView.getId());
            layoutParams2.topMargin = layoutParams4.topMargin;
            layoutParams4.topMargin = i14;
        }
    }

    public static /* synthetic */ void bindViewModel$default(InviteFriendActivity inviteFriendActivity, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        inviteFriendActivity.bindViewModel(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViewModel$lambda$2(InviteFriendActivity inviteFriendActivity, Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        inviteFriendActivity.doLogin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViewModel$lambda$3(InviteFriendActivity inviteFriendActivity, Boolean bool) {
        if (bool.booleanValue()) {
            inviteFriendActivity.inviteFriend();
        } else {
            inviteFriendActivity.trackSignInButtonClick();
            inviteFriendActivity.doLogin();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViewModel$lambda$4(InviteFriendActivity inviteFriendActivity, Boolean bool) {
        Intrinsics.m123812g(bool);
        inviteFriendActivity.showTnc(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViewModel$lambda$5(InviteFriendActivity inviteFriendActivity, String str) {
        inviteFriendActivity.getBtnInvite().setText(str);
        inviteFriendActivity.getBtnInviteFooter().setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cancelFun$lambda$12(InviteFriendActivity inviteFriendActivity) {
        inviteFriendActivity.handleBackPressed();
        return Unit.f159932a;
    }

    private final void doLogin() {
        getSignInLauncher().goToSignIn(this, new SignInOptions(false, false, null, false, null, null, 54, null));
    }

    private final ProgressBar getPbLoader() {
        return (ProgressBar) this.pbLoader.getValue(this, $$delegatedProperties[3]);
    }

    public static /* synthetic */ Intent getShareIntent$default(InviteFriendActivity inviteFriendActivity, ReferralCodeResponse referralCodeResponse, Map map, String str, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = null;
        }
        return inviteFriendActivity.getShareIntent(referralCodeResponse, map, str);
    }

    private final ComposeView getSnackBar() {
        return (ComposeView) this.snackBar.getValue(this, $$delegatedProperties[13]);
    }

    private final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getTvBookHotelText() {
        return (TextView) this.tvBookHotelText.getValue(this, $$delegatedProperties[7]);
    }

    private final TextView getTvHeading() {
        return (TextView) this.tvHeading.getValue(this, $$delegatedProperties[5]);
    }

    private final TextView getTvHowItWorksTxt2() {
        return (TextView) this.tvHowItWorksTxt2.getValue(this, $$delegatedProperties[9]);
    }

    private final TextView getTvTermsConditionFooter() {
        return (TextView) this.tvTermsConditionFooter.getValue(this, $$delegatedProperties[10]);
    }

    private final TextView getTvYouSaveHeading() {
        return (TextView) this.tvYouSaveHeading.getValue(this, $$delegatedProperties[6]);
    }

    private final TextView getTvYouSaveTxt() {
        return (TextView) this.tvYouSaveTxt.getValue(this, $$delegatedProperties[8]);
    }

    private final LinearLayout getViewContainer() {
        return (LinearLayout) this.viewContainer.getValue(this, $$delegatedProperties[4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBackPressed() {
        if (this.hasLaunchedFromRaf) {
            NavUtils.goToLaunchScreen(this);
        } else {
            getOnBackPressedDispatcher().m4808l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNetworkError(NetworkError error) {
        String string = C37921a.m113651c(this, C10001R.string.error_server_TEMPLATE).m113664n("brand", getString(C9869R.string.brand_name)).m113657b().toString();
        if (error instanceof NetworkError.NoInternet) {
            showApiErrorDialog(string);
            return;
        }
        if (error instanceof NetworkError.Timeout) {
            showApiErrorDialog(string);
            return;
        }
        if (!(error instanceof NetworkError.Unknown)) {
            showApiErrorDialog(string);
            return;
        }
        NetworkError.Unknown unknown = (NetworkError.Unknown) error;
        if (Intrinsics.m123810e(unknown != null ? unknown.getSubGroup() : null, ERROR_GENERATING_RAF_LINK)) {
            showSnackBarError();
        } else {
            showApiErrorDialog(string);
        }
    }

    private final void handleTncAlignment() {
        InviteFriendViewModel inviteFriendViewModel = this.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        if (inviteFriendViewModel.shouldShowTncWithConsentCopy()) {
            alignTncAboveInviteBtn(getTvTnc(), getBtnInvite());
            alignTncAboveInviteBtn(getTvTncFooter(), getBtnInviteFooter());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideProgressBar() {
        getPbLoader().setVisibility(8);
    }

    private final void inviteFriend() {
        InviteFriendViewModel inviteFriendViewModel = this.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        inviteFriendViewModel.trackInviteButtonClicked();
        getReferralCode();
    }

    private final void openTnCInBrowser(String url) {
        ChromeTabsHelper chromeTabsHelper;
        if (url != null) {
            try {
                chromeTabsHelper = new ChromeTabsHelper(url);
            } catch (Exception unused) {
                Toast.makeText(this, getString(C9869R.string.no_browser_found), 0).show();
                return;
            }
        } else {
            chromeTabsHelper = null;
        }
        if (chromeTabsHelper != null) {
            chromeTabsHelper.showInfoInChromeTab(this);
        }
    }

    private final void setClick() {
        getBtnInvite().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.launch.referral.invite.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteFriendActivity.setClick$lambda$13(this.f48738d, view);
            }
        });
        getBtnInviteFooter().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.launch.referral.invite.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteFriendActivity.setClick$lambda$14(this.f48742d, view);
            }
        });
        getTvTnc().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.launch.referral.invite.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteFriendActivity.setClick$lambda$15(this.f48743d, view);
            }
        });
        getTvTncFooter().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.launch.referral.invite.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteFriendActivity.setClick$lambda$16(this.f48744d, view);
            }
        });
        getTvTermsConditionFooter().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.launch.referral.invite.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteFriendActivity.setClick$lambda$17(this.f48745d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClick$lambda$13(InviteFriendActivity inviteFriendActivity, View view) {
        InviteFriendViewModel inviteFriendViewModel = inviteFriendActivity.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        inviteFriendViewModel.onClickInviteButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClick$lambda$14(InviteFriendActivity inviteFriendActivity, View view) {
        InviteFriendViewModel inviteFriendViewModel = inviteFriendActivity.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        inviteFriendViewModel.onClickInviteButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClick$lambda$15(InviteFriendActivity inviteFriendActivity, View view) {
        InviteFriendViewModel inviteFriendViewModel = inviteFriendActivity.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        inviteFriendViewModel.trackTnCClicked();
        inviteFriendActivity.openTnCInBrowser(inviteFriendActivity.getTermsAndConditionUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClick$lambda$16(InviteFriendActivity inviteFriendActivity, View view) {
        InviteFriendViewModel inviteFriendViewModel = inviteFriendActivity.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        inviteFriendViewModel.trackTnCClicked();
        inviteFriendActivity.openTnCInBrowser(inviteFriendActivity.getTermsAndConditionUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClick$lambda$17(InviteFriendActivity inviteFriendActivity, View view) {
        InviteFriendViewModel inviteFriendViewModel = inviteFriendActivity.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        inviteFriendViewModel.trackTnCClicked();
        inviteFriendActivity.openTnCInBrowser(inviteFriendActivity.getTermsAndConditionUrl());
    }

    private final void setTermsConditions(ReferralConfigResponse config) {
        InviteFriendViewModel inviteFriendViewModel = this.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        getTvTermsConditionFooter().setText(inviteFriendViewModel.getSpannableText(config.getTermsAndConditionsUrl(), true));
    }

    private final void setTncText(ReferralConfigResponse config) {
        InviteFriendViewModel inviteFriendViewModel = this.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        SpannableStringBuilder spannableText$default = InviteFriendViewModel.getSpannableText$default(inviteFriendViewModel, config.getTermsAndConditionsUrl(), false, 2, null);
        getTvTnc().setText(spannableText$default);
        getTvTncFooter().setText(spannableText$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpFieldValues(ReferralConfigResponse it, Map<String, Integer> stringsMap) {
        String string = getString(C9869R.string.brand_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = (getPointOfSaleSource().getPointOfSale().getPointOfSaleId() == PointOfSaleId.UNITED_STATES || getTnLEvaluator().isVariant(TnLMVTValue.RAF_ONE_KEY_TXT_UK_POS, true)) ? getString(C10001R.string.one_key) : getString(C9869R.string.brand_name);
        Intrinsics.m123812g(string2);
        TextView tvHeading = getTvHeading();
        Integer num = stringsMap.get(IdentifiersLandingPage.HEADING_TEMPLATE);
        TextViewExtensionsKt.setTextAndVisibility(tvHeading, num != null ? C37921a.m113651c(getApplicationContext(), num.intValue()).m113664n("brand", string).m113664n("coupon_discount", getCouponDiscount()).m113657b().toString() : null);
        TextView tvYouSaveHeading = getTvYouSaveHeading();
        Integer num2 = stringsMap.get("you_save_template");
        TextViewExtensionsKt.setTextAndVisibility(tvYouSaveHeading, num2 != null ? C37921a.m113651c(getApplicationContext(), num2.intValue()).m113664n("coupon_discount", getCouponDiscount()).m113657b().toString() : null);
        TextView tvBookHotelText = getTvBookHotelText();
        Integer num3 = stringsMap.get("once_your_template");
        TextViewExtensionsKt.setTextAndVisibility(tvBookHotelText, num3 != null ? C37921a.m113651c(getApplicationContext(), num3.intValue()).m113664n("brand", string2).m113664n("coupon_discount", getCouponDiscount()).m113657b().toString() : null);
        if (!getFeatureSource().isFeatureEnabled(Features.INSTANCE.getAll().getShowTextForEuropeanPOS()) || TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.RAF_ONE_KEY_TXT_UK_POS, false, 2, null)) {
            TextView tvYouSaveTxt = getTvYouSaveTxt();
            C37921a c37921aM113664n = C37921a.m113651c(getApplicationContext(), C9869R.string.book_and_apply_the_code_TEMPLATE).m113664n("coupon_discount", getCouponDiscount()).m113664n("brand", getString(C9869R.string.brand_name));
            InviteFriendViewModel inviteFriendViewModel = this.inviteFriendViewModel;
            if (inviteFriendViewModel == null) {
                Intrinsics.m123828w("inviteFriendViewModel");
                inviteFriendViewModel = null;
            }
            tvYouSaveTxt.setText(c37921aM113664n.m113664n("minimum_spend", inviteFriendViewModel.getMinimumSpent(getPointOfSaleSource().getPointOfSale().getTpid())).m113657b().toString());
        } else {
            TextView tvYouSaveTxt2 = getTvYouSaveTxt();
            C37921a c37921aM113664n2 = C37921a.m113651c(getApplicationContext(), C9869R.string.book_and_apply_the_code_with_ammount_TEMPLATE).m113664n("coupon_discount", getCouponDiscount());
            InviteFriendViewModel inviteFriendViewModel2 = this.inviteFriendViewModel;
            if (inviteFriendViewModel2 == null) {
                Intrinsics.m123828w("inviteFriendViewModel");
                inviteFriendViewModel2 = null;
            }
            tvYouSaveTxt2.setText(c37921aM113664n2.m113664n("minimum_spend", inviteFriendViewModel2.getMinimumSpent(getPointOfSaleSource().getPointOfSale().getTpid())).m113657b().toString());
        }
        Integer num4 = stringsMap.get("book_hotel_template");
        String string3 = num4 != null ? C37921a.m113651c(getApplicationContext(), num4.intValue()).m113664n("coupon_discount", getCouponDiscount()).m113657b().toString() : null;
        if (string3 != null) {
            getTvHowItWorksTxt2().setText(string3);
        }
        setTncText(it);
        setTermsConditions(it);
        handleTncAlignment();
        showUI();
    }

    private final void setUpToolBar() {
        getToolbar().setNavIcon(getDrawable(C18515R.drawable.icon__arrow_back));
        getToolbar().setNavigationContentDescription(C9869R.string.toolbar_nav_icon_cont_desc);
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.launch.referral.invite.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f48748d.handleBackPressed();
            }
        });
        getToolbar().setToolbarTitle(C37921a.m113651c(getApplicationContext(), C9869R.string.invite_friend_screen_title).m113664n("brand", getString(C9869R.string.brand_name)).m113657b().toString());
    }

    public static /* synthetic */ void shareDialog$default(InviteFriendActivity inviteFriendActivity, ReferralCodeResponse referralCodeResponse, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        inviteFriendActivity.shareDialog(referralCodeResponse, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareDialog$lambda$19(InviteFriendActivity inviteFriendActivity) {
        inviteFriendActivity.showSnackBarError();
        return Unit.f159932a;
    }

    private final void shareTextLauncherResults() {
        setShareTextLauncher(registerForActivityResult(new C28658m(), new InterfaceC26143a() { // from class: com.expedia.bookings.launch.referral.invite.j
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                InviteFriendActivity.shareTextLauncherResults$lambda$0(this.f48747a, (ActivityResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shareTextLauncherResults$lambda$0(InviteFriendActivity inviteFriendActivity, ActivityResult activityResult) {
        if (activityResult.m4785b() == -1) {
            String string = inviteFriendActivity.getSharedPreferences().getString(Constants.RAF_INVITE_OPTION, "");
            String str = string != null ? string : "";
            InviteFriendViewModel inviteFriendViewModel = inviteFriendActivity.inviteFriendViewModel;
            if (inviteFriendViewModel == null) {
                Intrinsics.m123828w("inviteFriendViewModel");
                inviteFriendViewModel = null;
            }
            inviteFriendViewModel.trackInviteButtonClickedSuccess(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showApiErrorDialog(String message) {
        DialogFactory.Companion companion = DialogFactory.INSTANCE;
        Function0<Unit> function0 = this.cancelFun;
        String string = getString(C9869R.string.f46949OK);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DialogInterfaceC1561c dialogInterfaceC1561cCreateAlertDialog$default = DialogFactory.Companion.createAlertDialog$default(companion, this, null, message, string, function0, null, null, 96, null);
        if (dialogInterfaceC1561cCreateAlertDialog$default != null) {
            dialogInterfaceC1561cCreateAlertDialog$default.show();
        }
    }

    private final void showProgressBar() {
        getPbLoader().setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSnackBarError() {
        final InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(getString(C10001R.string.error_generating_referral_link), null, 2, null);
        getSnackBar().setVisibility(0);
        getSnackBar().setContent(C76975c.m241306c(330086058, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendActivity.showSnackBarError.1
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
                    C3049b.m12472S(330086058, i14, -1, "com.expedia.bookings.launch.referral.invite.InviteFriendActivity.showSnackBarError.<anonymous> (InviteFriendActivity.kt:395)");
                }
                final InterfaceC53449i1<String> interfaceC53449i1 = interfaceC53449i1M167685f;
                kotlin.Function0.m31514c(C76975c.m241308e(1586592863, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendActivity.showSnackBarError.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1586592863, i15, -1, "com.expedia.bookings.launch.referral.invite.InviteFriendActivity.showSnackBarError.<anonymous>.<anonymous> (InviteFriendActivity.kt:396)");
                        }
                        BottomToastKt.BottomToast(interfaceC53449i1, interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final void showTnc(boolean isShow) {
        ViewExtensionsKt.setVisibility(getTvTnc(), isShow);
        ViewExtensionsKt.setVisibility(getTvTncFooter(), isShow);
    }

    private final void trackSignInButtonClick() {
        InviteFriendViewModel inviteFriendViewModel = this.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        inviteFriendViewModel.trackSignInButtonClicked();
    }

    public final void bindViewModel(final String pageLocation) {
        InviteFriendViewModel inviteFriendViewModel = this.inviteFriendViewModel;
        InviteFriendViewModel inviteFriendViewModel2 = null;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        inviteFriendViewModel.getReferralConfigSuccessHandler().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendActivity.bindViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(ReferralConfigResponse referralConfigResponse) {
                InviteFriendActivity.this.setTermsAndConditionUrl(referralConfigResponse.getTermsAndConditionsUrl());
                String discountPlaceholderString = referralConfigResponse.getDiscountPlaceholderString();
                if (discountPlaceholderString == null || StringsKt.m130339n0(discountPlaceholderString)) {
                    InviteFriendActivity.this.setTemplateType(TEMPLATE.PERCENT);
                    InviteFriendActivity.this.setCouponDiscount(String.valueOf(referralConfigResponse.getCouponDiscount()));
                    InviteFriendActivity inviteFriendActivity = InviteFriendActivity.this;
                    Intrinsics.m123812g(referralConfigResponse);
                    inviteFriendActivity.setUpFieldValues(referralConfigResponse, InviteFriendStringsIdentifierHelper.INSTANCE.getInviteFriendStringsForPercent());
                } else {
                    InviteFriendActivity.this.setTemplateType(TEMPLATE.AMOUNT);
                    InviteFriendActivity.this.setCouponDiscount(String.valueOf(referralConfigResponse.getDiscountPlaceholderString()));
                    InviteFriendActivity inviteFriendActivity2 = InviteFriendActivity.this;
                    Intrinsics.m123812g(referralConfigResponse);
                    inviteFriendActivity2.setUpFieldValues(referralConfigResponse, InviteFriendStringsIdentifierHelper.INSTANCE.getInviteFriendStringsForAmount());
                }
                InviteFriendViewModel inviteFriendViewModel3 = InviteFriendActivity.this.inviteFriendViewModel;
                if (inviteFriendViewModel3 == null) {
                    Intrinsics.m123828w("inviteFriendViewModel");
                    inviteFriendViewModel3 = null;
                }
                inviteFriendViewModel3.trackInvitePageLoad();
            }
        });
        InviteFriendViewModel inviteFriendViewModel3 = this.inviteFriendViewModel;
        if (inviteFriendViewModel3 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel3 = null;
        }
        inviteFriendViewModel3.getReferralCodeSuccessHandler().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendActivity.bindViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(ReferralCodeResponse referralCodeResponse) {
                String referralURL;
                InviteFriendActivity.this.hideProgressBar();
                if (referralCodeResponse == null || (referralURL = referralCodeResponse.getReferralURL()) == null || referralURL.length() == 0) {
                    InviteFriendActivity.this.showSnackBarError();
                } else {
                    InviteFriendActivity.this.shareDialog(referralCodeResponse, pageLocation);
                }
            }
        });
        InviteFriendViewModel inviteFriendViewModel4 = this.inviteFriendViewModel;
        if (inviteFriendViewModel4 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel4 = null;
        }
        inviteFriendViewModel4.getReferralConfigErrorHandler().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendActivity.bindViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(NetworkError networkError) {
                InviteFriendActivity.this.hideProgressBar();
                InviteFriendActivity inviteFriendActivity = InviteFriendActivity.this;
                Intrinsics.m123812g(networkError);
                inviteFriendActivity.handleNetworkError(networkError);
            }
        });
        InviteFriendViewModel inviteFriendViewModel5 = this.inviteFriendViewModel;
        if (inviteFriendViewModel5 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel5 = null;
        }
        inviteFriendViewModel5.getApiErrorHandler().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendActivity.bindViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                InviteFriendActivity.this.hideProgressBar();
                InviteFriendActivity inviteFriendActivity = InviteFriendActivity.this;
                String string = inviteFriendActivity.getString(C9869R.string.server_error_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                inviteFriendActivity.showApiErrorDialog(string);
            }
        });
        InviteFriendViewModel inviteFriendViewModel6 = this.inviteFriendViewModel;
        if (inviteFriendViewModel6 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel6 = null;
        }
        inviteFriendViewModel6.getReferralCodeErrorHandler().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendActivity.bindViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(NetworkError networkError) {
                InviteFriendActivity.this.hideProgressBar();
                InviteFriendActivity inviteFriendActivity = InviteFriendActivity.this;
                Intrinsics.m123812g(networkError);
                inviteFriendActivity.handleNetworkError(networkError);
            }
        });
        InviteFriendViewModel inviteFriendViewModel7 = this.inviteFriendViewModel;
        if (inviteFriendViewModel7 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel7 = null;
        }
        inviteFriendViewModel7.getReferralCodeApiErrorHandler().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendActivity.bindViewModel.6
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                InviteFriendActivity.this.hideProgressBar();
                InviteFriendActivity inviteFriendActivity = InviteFriendActivity.this;
                String string = inviteFriendActivity.getString(C9869R.string.server_error_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                inviteFriendActivity.showApiErrorDialog(string);
            }
        });
        InviteFriendViewModel inviteFriendViewModel8 = this.inviteFriendViewModel;
        if (inviteFriendViewModel8 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel8 = null;
        }
        inviteFriendViewModel8.isLoginLiveData().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.launch.referral.invite.m
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                InviteFriendActivity.bindViewModel$lambda$2(this.f48750d, (Boolean) obj);
            }
        });
        InviteFriendViewModel inviteFriendViewModel9 = this.inviteFriendViewModel;
        if (inviteFriendViewModel9 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel9 = null;
        }
        inviteFriendViewModel9.getOnClickInviteLiveData().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.launch.referral.invite.b
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                InviteFriendActivity.bindViewModel$lambda$3(this.f48739d, (Boolean) obj);
            }
        });
        InviteFriendViewModel inviteFriendViewModel10 = this.inviteFriendViewModel;
        if (inviteFriendViewModel10 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel10 = null;
        }
        inviteFriendViewModel10.getTncLiveData().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.launch.referral.invite.c
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                InviteFriendActivity.bindViewModel$lambda$4(this.f48740d, (Boolean) obj);
            }
        });
        InviteFriendViewModel inviteFriendViewModel11 = this.inviteFriendViewModel;
        if (inviteFriendViewModel11 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
        } else {
            inviteFriendViewModel2 = inviteFriendViewModel11;
        }
        inviteFriendViewModel2.getBtnInviteStringLiveData().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.launch.referral.invite.d
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                InviteFriendActivity.bindViewModel$lambda$5(this.f48741d, (String) obj);
            }
        });
    }

    @NotNull
    public final UDSButton getBtnInvite() {
        return (UDSButton) this.btnInvite.getValue(this, $$delegatedProperties[11]);
    }

    @NotNull
    public final UDSButton getBtnInviteFooter() {
        return (UDSButton) this.btnInviteFooter.getValue(this, $$delegatedProperties[12]);
    }

    @NotNull
    public final Function0<Unit> getCancelFun() {
        return this.cancelFun;
    }

    @NotNull
    public final String getCouponDiscount() {
        String str = this.couponDiscount;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("couponDiscount");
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
    public final PointOfSaleSource getPointOfSaleSource() {
        PointOfSaleSource pointOfSaleSource = this.pointOfSaleSource;
        if (pointOfSaleSource != null) {
            return pointOfSaleSource;
        }
        Intrinsics.m123828w("pointOfSaleSource");
        return null;
    }

    public final void getReferralCode() {
        showProgressBar();
        InviteFriendViewModel inviteFriendViewModel = this.inviteFriendViewModel;
        if (inviteFriendViewModel == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel = null;
        }
        inviteFriendViewModel.getReferralCode();
    }

    public final Intent getShareIntent(ReferralCodeResponse referralCode, @NotNull Map<String, Integer> stringsMap, String pageLocation) {
        String referralURL;
        Intrinsics.checkNotNullParameter(stringsMap, "stringsMap");
        if (getTnLEvaluator().isVariant(TnLMVTValue.RAF_BRANCH_LINKS, true)) {
            InviteFriendViewModel inviteFriendViewModel = this.inviteFriendViewModel;
            if (inviteFriendViewModel == null) {
                Intrinsics.m123828w("inviteFriendViewModel");
                inviteFriendViewModel = null;
            }
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            referralURL = inviteFriendViewModel.getReferralURL(applicationContext, referralCode != null ? referralCode.getReferralURL() : null, pageLocation);
        } else if (referralCode == null || (referralURL = referralCode.getReferralURL()) == null) {
            referralURL = "";
        }
        if (referralURL == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        String string = getString(C9869R.string.brand_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Integer num = stringsMap.get("share_message_template");
        String string2 = num != null ? C37921a.m113651c(getApplicationContext(), num.intValue()).m113664n("brand", string).m113664n("coupon_discount", getCouponDiscount()).m113664n("referral_url", referralURL).m113657b().toString() : null;
        Integer num2 = stringsMap.get("share_message_subject_template");
        intent.putExtra("android.intent.extra.SUBJECT", num2 != null ? C37921a.m113651c(getApplicationContext(), num2.intValue()).m113664n("brand", string).m113664n("coupon_discount", getCouponDiscount()).m113657b().toString() : null);
        intent.putExtra("android.intent.extra.TEXT", string2);
        return intent;
    }

    @NotNull
    public final AbstractC26144b<Intent> getShareTextLauncher() {
        AbstractC26144b<Intent> abstractC26144b = this.shareTextLauncher;
        if (abstractC26144b != null) {
            return abstractC26144b;
        }
        Intrinsics.m123828w("shareTextLauncher");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.m123828w("sharedPreferences");
        return null;
    }

    @NotNull
    public final SignInLauncher getSignInLauncher() {
        SignInLauncher signInLauncher = this.signInLauncher;
        if (signInLauncher != null) {
            return signInLauncher;
        }
        Intrinsics.m123828w("signInLauncher");
        return null;
    }

    @NotNull
    public final TEMPLATE getTemplateType() {
        return this.templateType;
    }

    @NotNull
    public final String getTermsAndConditionUrl() {
        String str = this.termsAndConditionUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("termsAndConditionUrl");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public final TextView getTvTnc() {
        return (TextView) this.tvTnc.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getTvTncFooter() {
        return (TextView) this.tvTncFooter.getValue(this, $$delegatedProperties[2]);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        handleBackPressed();
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        InviteFriendViewModel inviteFriendViewModel = null;
        String string = extras != null ? extras.getString("RAF_PAGE_LOCATION") : null;
        Bundle extras2 = getIntent().getExtras();
        this.hasLaunchedFromRaf = extras2 != null ? extras2.getBoolean(HAS_LAUNCHED_FROM_RAF, false) : false;
        setContentView(C9869R.layout.activity_invite_friend);
        setUpToolBar();
        setClick();
        bindViewModel(string);
        InviteFriendViewModel inviteFriendViewModel2 = this.inviteFriendViewModel;
        if (inviteFriendViewModel2 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel2 = null;
        }
        inviteFriendViewModel2.getReferralConfig();
        InviteFriendViewModel inviteFriendViewModel3 = this.inviteFriendViewModel;
        if (inviteFriendViewModel3 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel3 = null;
        }
        inviteFriendViewModel3.inviteButtonText();
        InviteFriendViewModel inviteFriendViewModel4 = this.inviteFriendViewModel;
        if (inviteFriendViewModel4 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
            inviteFriendViewModel4 = null;
        }
        inviteFriendViewModel4.shouldShowTnC();
        InviteFriendViewModel inviteFriendViewModel5 = this.inviteFriendViewModel;
        if (inviteFriendViewModel5 == null) {
            Intrinsics.m123828w("inviteFriendViewModel");
        } else {
            inviteFriendViewModel = inviteFriendViewModel5;
        }
        inviteFriendViewModel.shouldOpenSignInScreen();
        shareTextLauncherResults();
    }

    public final void setCouponDiscount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.couponDiscount = str;
    }

    public final void setFeatureSource(@NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(featureSource, "<set-?>");
        this.featureSource = featureSource;
    }

    public final void setPointOfSaleSource(@NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "<set-?>");
        this.pointOfSaleSource = pointOfSaleSource;
    }

    public final void setShareTextLauncher(@NotNull AbstractC26144b<Intent> abstractC26144b) {
        Intrinsics.checkNotNullParameter(abstractC26144b, "<set-?>");
        this.shareTextLauncher = abstractC26144b;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setSignInLauncher(@NotNull SignInLauncher signInLauncher) {
        Intrinsics.checkNotNullParameter(signInLauncher, "<set-?>");
        this.signInLauncher = signInLauncher;
    }

    public final void setTemplateType(@NotNull TEMPLATE template) {
        Intrinsics.checkNotNullParameter(template, "<set-?>");
        this.templateType = template;
    }

    public final void setTermsAndConditionUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.termsAndConditionUrl = str;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setViewModel(@NotNull InviteFriendViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.inviteFriendViewModel = viewModel;
    }

    public final void shareDialog(ReferralCodeResponse referralCode, String pageLocation) {
        Intent shareIntent = this.templateType == TEMPLATE.PERCENT ? getShareIntent(referralCode, InviteFriendStringsIdentifierHelper.INSTANCE.getInviteFriendStringsForPercent(), pageLocation) : getShareIntent(referralCode, InviteFriendStringsIdentifierHelper.INSTANCE.getInviteFriendStringsForAmount(), pageLocation);
        if (shareIntent != null) {
            getShareTextLauncher().m77483a(Intent.createChooser(shareIntent, shareIntent.getStringExtra("android.intent.extra.TEXT"), PendingIntent.getBroadcast(this, 0, new Intent(this, (Class<?>) ShareReferralCodeBroadCastReceiver.class), 33554432).getIntentSender()));
        } else {
            new Function0() { // from class: com.expedia.bookings.launch.referral.invite.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InviteFriendActivity.shareDialog$lambda$19(this.f48749d);
                }
            };
        }
    }

    public final void showUI() {
        getPbLoader().setVisibility(8);
        getViewContainer().setVisibility(0);
    }
}
