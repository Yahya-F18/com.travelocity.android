package com.expedia.bookings.growth.p077vm;

import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.growth.ShareLogHelper;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthShareLogData;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.growth.utils.ShareUtils;
import com.expedia.bookings.itin.tripstore.extensions.EnumExtensionsKt;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.GrowthShareInterface;
import com.expedia.bookings.utils.Constants;
import com.expedia.util.AppShareableLink;
import com.expedia.util.SaveOnShareHelper;
import com.expedia.util.SocialShareSheetActionHelper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.config.C20116a;
import io.branch.referral.C35122c;
import io.branch.referral.C35128f;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.UserSelectedFiltersInput;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: GrowthShareViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020%2\u0006\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010(\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010-J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020%H\u0016¢\u0006\u0004\b4\u0010'J\u0017\u00105\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020%2\u0006\u00107\u001a\u00020.H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020%H\u0016¢\u0006\u0004\b:\u0010'J\u0015\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;H\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010?R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010BR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010IR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010JR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010KR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010LR$\u0010M\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010?\u001a\u0004\bN\u0010#\"\u0004\bO\u0010*R\"\u0010P\u001a\u00020\u00048\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bP\u0010?\u001a\u0004\bQ\u0010#\"\u0004\bR\u0010*R\"\u0010S\u001a\u00020\u00048\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bS\u0010?\u001a\u0004\bT\u0010#\"\u0004\bU\u0010*R$\u0010V\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010?\u001a\u0004\bW\u0010#\"\u0004\bX\u0010*R$\u0010Y\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010?\u001a\u0004\bZ\u0010#\"\u0004\b[\u0010*R&\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R$\u0010b\u001a\u0004\u0018\u00010a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR \u0010i\u001a\b\u0012\u0004\u0012\u00020%0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR \u0010m\u001a\b\u0012\u0004\u0012\u00020.0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010j\u001a\u0004\bn\u0010lR \u0010o\u001a\b\u0012\u0004\u0012\u00020.0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010j\u001a\u0004\bp\u0010lR \u0010q\u001a\b\u0012\u0004\u0012\u00020%0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010j\u001a\u0004\br\u0010lR \u0010t\u001a\b\u0012\u0004\u0012\u00020s0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010j\u001a\u0004\bu\u0010lR \u0010v\u001a\b\u0012\u0004\u0012\u00020.0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bv\u0010j\u001a\u0004\bw\u0010lR \u0010x\u001a\b\u0012\u0004\u0012\u00020s0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bx\u0010j\u001a\u0004\by\u0010lR \u0010z\u001a\b\u0012\u0004\u0012\u00020s0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bz\u0010j\u001a\u0004\b{\u0010lR \u0010|\u001a\b\u0012\u0004\u0012\u00020s0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b|\u0010j\u001a\u0004\b}\u0010lR)\u0010\u007f\u001a\u0010\u0012\f\u0012\n ~*\u0004\u0018\u00010\u00040\u00040h8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b\u007f\u0010j\u001a\u0005\b\u0080\u0001\u0010lR(\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010?\u001a\u0005\b\u0082\u0001\u0010#\"\u0005\b\u0083\u0001\u0010*R(\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010?\u001a\u0005\b\u0085\u0001\u0010#\"\u0005\b\u0086\u0001\u0010*R\"\u0010\u008b\u0001\u001a\u0004\u0018\u00010.8VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R \u0010\u008c\u0001\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u000f\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u0012\u0005\b\u008e\u0001\u0010'R\u001a\u0010\u008f\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010?\u001a\u0005\b\u0090\u0001\u0010#R\u0016\u0010\u0091\u0001\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010?R\u0016\u0010\u0092\u0001\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010?R\u001a\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R-\u0010\u0096\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0096\u0001\u0010?\u0012\u0005\b\u0099\u0001\u0010'\u001a\u0005\b\u0097\u0001\u0010#\"\u0005\b\u0098\u0001\u0010*R\u0016\u0010\u009a\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010?R.\u0010\u009b\u0001\u001a\u00020.8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u0012\u0005\b\u009f\u0001\u0010'\u001a\u0005\b\u009d\u0001\u00100\"\u0005\b\u009e\u0001\u00109R\u0019\u0010 \u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R'\u0010£\u0001\u001a\u00030¢\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b£\u0001\u0010¤\u0001\u0012\u0005\b§\u0001\u0010'\u001a\u0006\b¥\u0001\u0010¦\u0001¨\u0006¨\u0001"}, m122960d2 = {"Lcom/expedia/bookings/growth/vm/GrowthShareViewModelImpl;", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "", "localeIdentifier", "siteId", "pos", "Lcom/expedia/bookings/services/GrowthShareInterface;", "shareService", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;", "screenState", "Lcom/expedia/analytics/tracking/GrowthTracking;", "growthTracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "screenshotUtil", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtil", "Lcom/expedia/util/AppShareableLink;", "appShareableLink", "Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "shareLogHelper", "Lcom/expedia/util/SaveOnShareHelper;", "saveOnShareHelper", "Lcom/expedia/util/SocialShareSheetActionHelper;", "socialShareSheetActionHelper", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/services/GrowthShareInterface;Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;Lcom/expedia/analytics/tracking/GrowthTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;Lcom/expedia/util/AppShareableLink;Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;Lcom/expedia/util/SaveOnShareHelper;Lcom/expedia/util/SocialShareSheetActionHelper;)V", "Lio/reactivex/rxjava3/observers/c;", "Lcom/expedia/bookings/data/ShareResponse;", "getObserverHandler", "()Lio/reactivex/rxjava3/observers/c;", "getImageUrlString", "()Ljava/lang/String;", "getMessageWithParams", "", "processResponse", "()V", "shareText", "processShareParams", "(Ljava/lang/String;)V", GrowthMobileProviderImpl.MESSAGE, "deeplinkURL", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "shouldAddPropertyExpediaPropertyId", "()Z", "Lcom/expedia/bookings/androidcommon/socialshare/data/GrowthShareLogData;", "setGrowthShareLogData", "()Lcom/expedia/bookings/androidcommon/socialshare/data/GrowthShareLogData;", "setupSubscribe", "updateScreenState", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;)V", "value", "setValueToShowShareSheet", "(Z)V", "cleanUp", "", "Lmd0/uz4;", "getFilters", "()Ljava/util/List;", "Ljava/lang/String;", "Lcom/expedia/bookings/services/GrowthShareInterface;", "Lcom/expedia/analytics/tracking/GrowthTracking;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "getScreenshotUtil", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "getShareUtil", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "Lcom/expedia/util/AppShareableLink;", "Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "Lcom/expedia/util/SaveOnShareHelper;", "Lcom/expedia/util/SocialShareSheetActionHelper;", "imageUrlPath", "getImageUrlPath", "setImageUrlPath", "shareTitle", "getShareTitle", "setShareTitle", "shareMessage", "getShareMessage", "setShareMessage", "urlParams", "getUrlParams", "setUrlParams", "mcicidParams", "getMcicidParams", "setMcicidParams", "", "deepLinkParams", "Ljava/util/Map;", "getDeepLinkParams", "()Ljava/util/Map;", "Ljava/io/File;", "screenshotFile", "Ljava/io/File;", "getScreenshotFile", "()Ljava/io/File;", "setScreenshotFile", "(Ljava/io/File;)V", "Lvt3/b;", "shareButtonClickedObservable", "Lvt3/b;", "getShareButtonClickedObservable", "()Lvt3/b;", "showErrorDialogObservable", "getShowErrorDialogObservable", "showProgressDialogObservable", "getShowProgressDialogObservable", "takeScreenshotObservable", "getTakeScreenshotObservable", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareParamsObservable", "getShareParamsObservable", "showShareSheet", "getShowShareSheet", "showScreenshotDialogObservable", "getShowScreenshotDialogObservable", "screenshotShareClicked", "getScreenshotShareClicked", "notNowClicked", "getNotNowClicked", "kotlin.jvm.PlatformType", "shareButtonDescriptionObservable", "getShareButtonDescriptionObservable", "propertyId", "getPropertyId", "setPropertyId", "evaluatedBucketId", "getEvaluatedBucketId", "setEvaluatedBucketId", "saveOnShareEnabled$delegate", "Lkotlin/Lazy;", "getSaveOnShareEnabled", "()Ljava/lang/Boolean;", "saveOnShareEnabled", "_screenState", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;", "get_screenState$annotations", "brand", "getBrand", "platformString", "paramExpediaPropertyId", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "lobString", "getLobString", "setLobString", "getLobString$annotations", C20116a.f68531i, "growthScreenshotSharingEnabled", "Z", "getGrowthScreenshotSharingEnabled", "setGrowthScreenshotSharingEnabled", "getGrowthScreenshotSharingEnabled$annotations", "shareResponse", "Lcom/expedia/bookings/data/ShareResponse;", "Lio/branch/referral/c$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lio/branch/referral/c$d;", "getListener", "()Lio/branch/referral/c$d;", "getListener$annotations", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class GrowthShareViewModelImpl implements GrowthShareViewModel {
    public static final int $stable = 8;

    @NotNull
    private ShareScreenState _screenState;

    @NotNull
    private final AppShareableLink appShareableLink;

    @NotNull
    private final String brand;

    @NotNull
    private C83961b compositeDisposable;

    @NotNull
    private final Map<String, String> deepLinkParams;

    @NotNull
    private final String endpoint;
    private String evaluatedBucketId;
    private boolean growthScreenshotSharingEnabled;

    @NotNull
    private final GrowthTracking growthTracking;
    private String imageUrlPath;

    @NotNull
    private final C35122c.d listener;

    @NotNull
    private String lobString;

    @NotNull
    private final String localeIdentifier;
    private String mcicidParams;

    @NotNull
    private final C78332b<ShareParams> notNowClicked;

    @NotNull
    private final String paramExpediaPropertyId;

    @NotNull
    private final String platformString;

    @NotNull
    private final String pos;
    private String propertyId;

    /* renamed from: saveOnShareEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy saveOnShareEnabled;

    @NotNull
    private final SaveOnShareHelper saveOnShareHelper;
    private File screenshotFile;

    @NotNull
    private final C78332b<ShareParams> screenshotShareClicked;

    @NotNull
    private final IScreenshotUtil screenshotUtil;

    @NotNull
    private final C78332b<Unit> shareButtonClickedObservable;

    @NotNull
    private final C78332b<String> shareButtonDescriptionObservable;

    @NotNull
    private final ShareLogHelper shareLogHelper;
    public String shareMessage;

    @NotNull
    private final C78332b<ShareParams> shareParamsObservable;
    private ShareResponse shareResponse;

    @NotNull
    private final GrowthShareInterface shareService;
    public String shareTitle;

    @NotNull
    private final IShareUtils shareUtil;

    @NotNull
    private final C78332b<Boolean> showErrorDialogObservable;

    @NotNull
    private final C78332b<Boolean> showProgressDialogObservable;

    @NotNull
    private final C78332b<ShareParams> showScreenshotDialogObservable;

    @NotNull
    private final C78332b<Boolean> showShareSheet;

    @NotNull
    private final String siteId;

    @NotNull
    private final SocialShareSheetActionHelper socialShareSheetActionHelper;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<Unit> takeScreenshotObservable;
    private String urlParams;

    public GrowthShareViewModelImpl(@NotNull EndpointProviderInterface endpointProvider, @NotNull String localeIdentifier, @NotNull String siteId, @NotNull String pos, @NotNull GrowthShareInterface shareService, @NotNull ShareScreenState screenState, @NotNull GrowthTracking growthTracking, @NotNull StringSource stringSource, @NotNull IScreenshotUtil screenshotUtil, @NotNull IShareUtils shareUtil, @NotNull AppShareableLink appShareableLink, @NotNull ShareLogHelper shareLogHelper, @NotNull SaveOnShareHelper saveOnShareHelper, @NotNull SocialShareSheetActionHelper socialShareSheetActionHelper) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(localeIdentifier, "localeIdentifier");
        Intrinsics.checkNotNullParameter(siteId, "siteId");
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(shareService, "shareService");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(growthTracking, "growthTracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(screenshotUtil, "screenshotUtil");
        Intrinsics.checkNotNullParameter(shareUtil, "shareUtil");
        Intrinsics.checkNotNullParameter(appShareableLink, "appShareableLink");
        Intrinsics.checkNotNullParameter(shareLogHelper, "shareLogHelper");
        Intrinsics.checkNotNullParameter(saveOnShareHelper, "saveOnShareHelper");
        Intrinsics.checkNotNullParameter(socialShareSheetActionHelper, "socialShareSheetActionHelper");
        this.localeIdentifier = localeIdentifier;
        this.siteId = siteId;
        this.pos = pos;
        this.shareService = shareService;
        this.growthTracking = growthTracking;
        this.stringSource = stringSource;
        this.screenshotUtil = screenshotUtil;
        this.shareUtil = shareUtil;
        this.appShareableLink = appShareableLink;
        this.shareLogHelper = shareLogHelper;
        this.saveOnShareHelper = saveOnShareHelper;
        this.socialShareSheetActionHelper = socialShareSheetActionHelper;
        this.deepLinkParams = new LinkedHashMap();
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.shareButtonClickedObservable = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showErrorDialogObservable = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.showProgressDialogObservable = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.takeScreenshotObservable = c78332bM246056c4;
        C78332b<ShareParams> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.shareParamsObservable = c78332bM246056c5;
        C78332b<Boolean> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.showShareSheet = c78332bM246056c6;
        C78332b<ShareParams> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.showScreenshotDialogObservable = c78332bM246056c7;
        C78332b<ShareParams> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.screenshotShareClicked = c78332bM246056c8;
        C78332b<ShareParams> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.notNowClicked = c78332bM246056c9;
        C78332b<String> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.shareButtonDescriptionObservable = c78332bM246056c10;
        this.saveOnShareEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.growth.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(GrowthShareViewModelImpl.saveOnShareEnabled_delegate$lambda$0(this.f48414d));
            }
        });
        this._screenState = screenState;
        this.brand = stringSource.fetch(C9869R.string.growth_share_service_brand);
        this.platformString = "Android";
        this.paramExpediaPropertyId = "expediaPropertyId";
        this.compositeDisposable = new C83961b();
        this.lobString = EnumExtensionsKt.getCapitalizedName(this._screenState.getLob());
        this.endpoint = endpointProvider.getE3EndpointUrl();
        this.listener = new C35122c.d() { // from class: com.expedia.bookings.growth.vm.b
            @Override // io.branch.referral.C35122c.d
            /* renamed from: a */
            public final void mo41029a(String str, C35128f c35128f) {
                GrowthShareViewModelImpl.listener$lambda$1(this.f48415a, str, c35128f);
            }
        };
        setupSubscribe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getImageUrlString() {
        String imageUrlPath = getImageUrlPath();
        if (imageUrlPath == null) {
            return "";
        }
        String str = BuildConfig.MEDIA_URL + imageUrlPath;
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMessageWithParams() {
        String strFetch = this.stringSource.fetch(C9869R.string.growth_share_service_brand_text);
        if (!StringsKt.m130301U(strFetch, ".com", false, 2, null)) {
            return getShareMessage() + ";" + strFetch + ";" + getShareTitle();
        }
        String strM130407J = C41405k.m130407J(strFetch, TypeaheadConstants.DOT_VALUE, "\u200b.", false, 4, null);
        return getShareMessage() + ";" + strM130407J + ";" + getShareTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC35179c<ShareResponse> getObserverHandler() {
        return new AbstractC35179c<ShareResponse>() { // from class: com.expedia.bookings.growth.vm.GrowthShareViewModelImpl.getObserverHandler.1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                GrowthShareViewModelImpl.this.getShowProgressDialogObservable().onNext(Boolean.FALSE);
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                ShareLogHelper shareLogHelper = GrowthShareViewModelImpl.this.shareLogHelper;
                GrowthShareLogData growthShareLogData = GrowthShareViewModelImpl.this.setGrowthShareLogData();
                String message = e14.getMessage();
                if (message == null) {
                    message = "";
                }
                shareLogHelper.logShareRequestGrowthVM(growthShareLogData, message);
                GrowthShareViewModelImpl.this.getShowProgressDialogObservable().onNext(Boolean.FALSE);
                GrowthShareViewModelImpl.this.getShowErrorDialogObservable().onNext(Boolean.TRUE);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(ShareResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                GrowthShareViewModelImpl.this.getShowProgressDialogObservable().onNext(Boolean.FALSE);
                GrowthShareViewModelImpl.this.shareResponse = response;
                GrowthShareViewModelImpl.this.processResponse();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listener$lambda$1(GrowthShareViewModelImpl growthShareViewModelImpl, String str, C35128f c35128f) {
        String strShareText;
        ShareResponse shareResponse = null;
        if (c35128f != null || str == null || str.length() == 0) {
            ShareLogHelper shareLogHelper = growthShareViewModelImpl.shareLogHelper;
            String strM105031b = c35128f != null ? c35128f.m105031b() : null;
            if (strM105031b == null) {
                strM105031b = "";
            }
            String string = c35128f != null ? Integer.valueOf(c35128f.m105030a()).toString() : null;
            shareLogHelper.logBranchError(strM105031b, string != null ? string : "");
            ShareResponse shareResponse2 = growthShareViewModelImpl.shareResponse;
            if (shareResponse2 == null) {
                Intrinsics.m123828w("shareResponse");
                shareResponse2 = null;
            }
            String message = shareResponse2.getMessage();
            ShareResponse shareResponse3 = growthShareViewModelImpl.shareResponse;
            if (shareResponse3 == null) {
                Intrinsics.m123828w("shareResponse");
            } else {
                shareResponse = shareResponse3;
            }
            strShareText = growthShareViewModelImpl.shareText(message, shareResponse.getAbsoluteDeeplinkURL());
        } else {
            AppShareableLink appShareableLink = growthShareViewModelImpl.appShareableLink;
            ShareResponse shareResponse4 = growthShareViewModelImpl.shareResponse;
            if (shareResponse4 == null) {
                Intrinsics.m123828w("shareResponse");
                shareResponse4 = null;
            }
            if (appShareableLink.shouldReturnDeeplinkUrl(str, shareResponse4.getDeeplinkURL())) {
                ShareResponse shareResponse5 = growthShareViewModelImpl.shareResponse;
                if (shareResponse5 == null) {
                    Intrinsics.m123828w("shareResponse");
                    shareResponse5 = null;
                }
                String message2 = shareResponse5.getMessage();
                ShareResponse shareResponse6 = growthShareViewModelImpl.shareResponse;
                if (shareResponse6 == null) {
                    Intrinsics.m123828w("shareResponse");
                } else {
                    shareResponse = shareResponse6;
                }
                strShareText = growthShareViewModelImpl.shareText(message2, shareResponse.getDeeplinkURL());
            } else {
                ShareResponse shareResponse7 = growthShareViewModelImpl.shareResponse;
                if (shareResponse7 == null) {
                    Intrinsics.m123828w("shareResponse");
                } else {
                    shareResponse = shareResponse7;
                }
                strShareText = growthShareViewModelImpl.shareText(shareResponse.getMessage(), str);
            }
        }
        growthShareViewModelImpl.processShareParams(strShareText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processResponse() {
        AppShareableLink appShareableLink = this.appShareableLink;
        ShareResponse shareResponse = this.shareResponse;
        ShareResponse shareResponse2 = null;
        if (shareResponse == null) {
            Intrinsics.m123828w("shareResponse");
            shareResponse = null;
        }
        if (appShareableLink.isShareableLink(shareResponse, this.listener)) {
            return;
        }
        ShareResponse shareResponse3 = this.shareResponse;
        if (shareResponse3 == null) {
            Intrinsics.m123828w("shareResponse");
            shareResponse3 = null;
        }
        String message = shareResponse3.getMessage();
        ShareResponse shareResponse4 = this.shareResponse;
        if (shareResponse4 == null) {
            Intrinsics.m123828w("shareResponse");
        } else {
            shareResponse2 = shareResponse4;
        }
        processShareParams(shareText(message, shareResponse2.getDeeplinkURL()));
    }

    private final void processShareParams(String shareText) {
        ShareResponse shareResponse = this.shareResponse;
        ShareResponse shareResponse2 = null;
        if (shareResponse == null) {
            Intrinsics.m123828w("shareResponse");
            shareResponse = null;
        }
        String deeplinkURL = shareResponse.getDeeplinkURL();
        ShareResponse shareResponse3 = this.shareResponse;
        if (shareResponse3 == null) {
            Intrinsics.m123828w("shareResponse");
        } else {
            shareResponse2 = shareResponse3;
        }
        ShareParams shareParams = new ShareParams(deeplinkURL, shareResponse2.getTitle(), this._screenState.getProductString(), shareText, getScreenshotFile());
        if (getScreenshotFile() != null) {
            getShowScreenshotDialogObservable().onNext(shareParams);
        } else {
            getShareParamsObservable().onNext(shareParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean saveOnShareEnabled_delegate$lambda$0(GrowthShareViewModelImpl growthShareViewModelImpl) {
        return growthShareViewModelImpl.saveOnShareHelper.evaluateAndLogSaveOnShare(growthShareViewModelImpl._screenState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GrowthShareLogData setGrowthShareLogData() {
        return new GrowthShareLogData(this.endpoint, this._screenState.name(), this.localeIdentifier, getShareTitle(), this.brand, getMessageWithParams(), getImageUrlString(), getUrlParams(), getMcicidParams(), getDeepLinkParams(), this.growthScreenshotSharingEnabled, this.lobString, this.platformString, this.siteId, this.pos, getEvaluatedBucketId());
    }

    private final String shareText(String message, String deeplinkURL) {
        return this.stringSource.template(C9869R.string.growth_share_message_TEMPLATE).put(GrowthMobileProviderImpl.MESSAGE, message).put(GrowthMobileProviderImpl.DEEP_LINK_URL, deeplinkURL).format().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldAddPropertyExpediaPropertyId() {
        if (this._screenState != ShareScreenState.HOTEL_INFO) {
            return false;
        }
        Iterator it = C41063f.m123530q("vrbo", Constants.BOOKABACH_FLAVOR, Constants.ABRITEL_FLAVOR, Constants.FEWO_FLAVOR, Constants.STAYZ_FLAVOR).iterator();
        while (it.hasNext()) {
            if (StringsKt.m130301U(this.endpoint, (String) it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void cleanUp() {
        this.compositeDisposable.m264282e();
    }

    @NotNull
    public final String getBrand() {
        return this.brand;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public Map<String, String> getDeepLinkParams() {
        return this.deepLinkParams;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public String getEvaluatedBucketId() {
        return this.evaluatedBucketId;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public List<UserSelectedFiltersInput> getFilters() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : getDeepLinkParams().entrySet()) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            arrayList.add(new UserSelectedFiltersInput(companion.m146518b(entry.getKey()), companion.m146518b(entry.getValue())));
        }
        return arrayList;
    }

    public final boolean getGrowthScreenshotSharingEnabled() {
        return this.growthScreenshotSharingEnabled;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public String getImageUrlPath() {
        return this.imageUrlPath;
    }

    @NotNull
    public final C35122c.d getListener() {
        return this.listener;
    }

    @NotNull
    public final String getLobString() {
        return this.lobString;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public String getMcicidParams() {
        return this.mcicidParams;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<ShareParams> getNotNowClicked() {
        return this.notNowClicked;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public String getPropertyId() {
        return this.propertyId;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public Boolean getSaveOnShareEnabled() {
        return (Boolean) this.saveOnShareEnabled.getValue();
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public File getScreenshotFile() {
        return this.screenshotFile;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<ShareParams> getScreenshotShareClicked() {
        return this.screenshotShareClicked;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public IScreenshotUtil getScreenshotUtil() {
        return this.screenshotUtil;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<Unit> getShareButtonClickedObservable() {
        return this.shareButtonClickedObservable;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<String> getShareButtonDescriptionObservable() {
        return this.shareButtonDescriptionObservable;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public String getShareMessage() {
        String str = this.shareMessage;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("shareMessage");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<ShareParams> getShareParamsObservable() {
        return this.shareParamsObservable;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public String getShareTitle() {
        String str = this.shareTitle;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("shareTitle");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public IShareUtils getShareUtil() {
        return this.shareUtil;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<Boolean> getShowErrorDialogObservable() {
        return this.showErrorDialogObservable;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<Boolean> getShowProgressDialogObservable() {
        return this.showProgressDialogObservable;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<ShareParams> getShowScreenshotDialogObservable() {
        return this.showScreenshotDialogObservable;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<Boolean> getShowShareSheet() {
        return this.showShareSheet;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    @NotNull
    public C78332b<Unit> getTakeScreenshotObservable() {
        return this.takeScreenshotObservable;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public String getUrlParams() {
        return this.urlParams;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setEvaluatedBucketId(String str) {
        this.evaluatedBucketId = str;
    }

    public final void setGrowthScreenshotSharingEnabled(boolean z14) {
        this.growthScreenshotSharingEnabled = z14;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setImageUrlPath(String str) {
        this.imageUrlPath = str;
    }

    public final void setLobString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lobString = str;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setMcicidParams(String str) {
        this.mcicidParams = str;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setPropertyId(String str) {
        this.propertyId = str;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setScreenshotFile(File file) {
        this.screenshotFile = file;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setShareMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shareMessage = str;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setShareTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shareTitle = str;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setUrlParams(String str) {
        this.urlParams = str;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setValueToShowShareSheet(boolean value) {
        getShowShareSheet().onNext(Boolean.valueOf(value));
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void setupSubscribe() {
        InterfaceC83962c interfaceC83962cSubscribe = getScreenshotShareClicked().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.growth.vm.GrowthShareViewModelImpl.setupSubscribe.1
            @Override // zs3.InterfaceC88517g
            public final void accept(ShareParams shareParams) {
                GrowthShareViewModelImpl.this.getShareParamsObservable().onNext(shareParams);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getShareButtonClickedObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.growth.vm.GrowthShareViewModelImpl.setupSubscribe.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                if (GrowthShareViewModelImpl.this._screenState == ShareScreenState.HOTEL_INFO && GrowthShareViewModelImpl.this.getPropertyId() == null) {
                    return;
                }
                if (GrowthShareViewModelImpl.this.socialShareSheetActionHelper.shouldUseShareSheetAction(GrowthShareViewModelImpl.this._screenState)) {
                    GrowthShareViewModelImpl.this.getShowShareSheet().onNext(Boolean.TRUE);
                    return;
                }
                if (GrowthShareViewModelImpl.this.getGrowthScreenshotSharingEnabled()) {
                    GrowthShareViewModelImpl.this.getTakeScreenshotObservable().onNext(Unit.f159932a);
                    GrowthShareViewModelImpl.this.growthTracking.trackScreenshotShareStartedClicked(GrowthShareViewModelImpl.this._screenState.getProductString(), GrowthShareViewModelImpl.this._screenState.getTrackingLinkName());
                } else {
                    GrowthShareViewModelImpl.this.growthTracking.trackGrowthShareClicked(GrowthShareViewModelImpl.this._screenState.getProductString());
                }
                if (GrowthShareViewModelImpl.this.shouldAddPropertyExpediaPropertyId()) {
                    Map<String, String> deepLinkParams = GrowthShareViewModelImpl.this.getDeepLinkParams();
                    String str = GrowthShareViewModelImpl.this.paramExpediaPropertyId;
                    String urlParams = GrowthShareViewModelImpl.this.getUrlParams();
                    if (urlParams == null) {
                        urlParams = "";
                    }
                    deepLinkParams.put(str, urlParams);
                }
                GrowthShareViewModelImpl.this.getShowProgressDialogObservable().onNext(Boolean.TRUE);
                GrowthShareViewModelImpl.this.shareService.share(GrowthShareViewModelImpl.this.endpoint, GrowthShareViewModelImpl.this._screenState.name(), GrowthShareViewModelImpl.this.localeIdentifier, GrowthShareViewModelImpl.this.getShareTitle(), GrowthShareViewModelImpl.this.getBrand(), GrowthShareViewModelImpl.this.getMessageWithParams(), GrowthShareViewModelImpl.this.getImageUrlString(), GrowthShareViewModelImpl.this.getUrlParams(), GrowthShareViewModelImpl.this.getMcicidParams(), GrowthShareViewModelImpl.this.getDeepLinkParams(), GrowthShareViewModelImpl.this.getGrowthScreenshotSharingEnabled(), GrowthShareViewModelImpl.this.getLobString(), GrowthShareViewModelImpl.this.platformString, GrowthShareViewModelImpl.this.siteId, GrowthShareViewModelImpl.this.pos, GrowthShareViewModelImpl.this.getEvaluatedBucketId(), GrowthShareViewModelImpl.this.getObserverHandler());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        if (this.growthScreenshotSharingEnabled) {
            InterfaceC83962c interfaceC83962cSubscribe3 = getScreenshotShareClicked().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.growth.vm.GrowthShareViewModelImpl.setupSubscribe.3
                @Override // zs3.InterfaceC88517g
                public final void accept(ShareParams shareParams) {
                    GrowthShareViewModelImpl.this.growthTracking.trackScreenshotShareClicked(GrowthShareViewModelImpl.this._screenState.getProductString(), GrowthShareViewModelImpl.this._screenState.getTrackingLinkName());
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
            InterfaceC83962c interfaceC83962cSubscribe4 = getNotNowClicked().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.growth.vm.GrowthShareViewModelImpl.setupSubscribe.4
                @Override // zs3.InterfaceC88517g
                public final void accept(ShareParams shareParams) {
                    GrowthShareViewModelImpl.this.growthTracking.trackNotNowClicked(GrowthShareViewModelImpl.this._screenState.getProductString(), GrowthShareViewModelImpl.this._screenState.getTrackingLinkName());
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.compositeDisposable);
        }
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel
    public void updateScreenState(@NotNull ShareScreenState screenState) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this._screenState = screenState;
        this.lobString = EnumExtensionsKt.getCapitalizedName(screenState.getLob());
    }

    public static /* synthetic */ void getGrowthScreenshotSharingEnabled$annotations() {
    }

    public static /* synthetic */ void getListener$annotations() {
    }

    public static /* synthetic */ void getLobString$annotations() {
    }

    private static /* synthetic */ void get_screenState$annotations() {
    }

    public /* synthetic */ GrowthShareViewModelImpl(EndpointProviderInterface endpointProviderInterface, String str, String str2, String str3, GrowthShareInterface growthShareInterface, ShareScreenState shareScreenState, GrowthTracking growthTracking, StringSource stringSource, IScreenshotUtil iScreenshotUtil, IShareUtils iShareUtils, AppShareableLink appShareableLink, ShareLogHelper shareLogHelper, SaveOnShareHelper saveOnShareHelper, SocialShareSheetActionHelper socialShareSheetActionHelper, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(endpointProviderInterface, str, str2, str3, growthShareInterface, shareScreenState, growthTracking, stringSource, iScreenshotUtil, (i14 & 512) != 0 ? new ShareUtils() : iShareUtils, appShareableLink, shareLogHelper, saveOnShareHelper, socialShareSheetActionHelper);
    }
}
