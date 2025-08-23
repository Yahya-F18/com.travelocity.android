package com.expedia.hotels.infosite.details.toolbar;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4088e0;
import androidx.view.AbstractC4128r;
import androidx.view.C4151y;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareButton;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareButtonComposableKt;
import com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.duetSurvey.ToolbarDuetSurveyImpl;
import com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import dc2.C21613g;
import dc2.LodgingToolbarData;
import du3.C23268a;
import hk1.C32320r;
import hk1.ToolboxInputParams;
import java.util.Map;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C36723b4;
import kotlin.C36771f4;
import kotlin.C36789ga;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.AffiliatesJourneyContextInput;
import md0.AffiliatesToolboxMenuRequestInput;
import md0.ContextInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.n22;
import md0.p32;
import md0.r22;
import nd3.EnumC54969r;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p005a3.C0149a;
import p396l2.C42759h;
import p658v0.C76975c;
import p662v4.C77246a;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vb2.AlertMessageAnalytics;
import vb2.BellIconAnalytics;
import vb2.C77603y;
import vb2.LodgingPriceAlertsState;
import vb2.PriceAlertsAnalytics;
import vt3.C78331a;
import vt3.C78332b;
import wb2.InterfaceC79132l;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zk2.InterfaceC87968d;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailsLodgingToolbar.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u008e\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010&\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b*\u0010\u0013J\u001f\u0010-\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001dH\u0007¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0011H\u0007¢\u0006\u0004\b/\u0010\u001cJ\u000f\u00100\u001a\u00020\u0011H\u0007¢\u0006\u0004\b0\u0010\u001cJ\u000f\u00101\u001a\u00020\u0011H\u0007¢\u0006\u0004\b1\u0010\u001cJ\u0019\u00104\u001a\u00020\u00112\b\b\u0002\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J'\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001dH\u0007¢\u0006\u0004\b7\u00108J)\u0010=\u001a\u00020\u00112\u0006\u00109\u001a\u00020!2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010<\u001a\u0004\u0018\u00010:¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0011¢\u0006\u0004\b?\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0017\u0010Z\u001a\u00020Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R$\u0010_\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010f\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR(\u0010m\u001a\b\u0012\u0004\u0012\u00020\u001d0l8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR(\u0010t\u001a\b\u0012\u0004\u0012\u00020s0l8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010n\u001a\u0004\bu\u0010p\"\u0004\bv\u0010rR\u001d\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00140w8\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020\u000f0w8\u0006¢\u0006\f\n\u0004\b|\u0010y\u001a\u0004\b}\u0010{R)\u0010\u007f\u001a\u0004\u0018\u00010~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R5\u0010\u008d\u0001\u001a\u00030\u0085\u00012\b\u0010\u0086\u0001\u001a\u00030\u0085\u00018F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u0091\u0001²\u0006\u000e\u0010\u0090\u0001\u001a\u00030\u008f\u00018\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsLodgingToolbar;", "", "Landroid/content/Context;", "context", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "toolbarDuetSurveyImpl", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "baseHotelDetailViewModel", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Landroid/content/Context;Landroidx/compose/ui/platform/ComposeView;Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Ln0/d3;", "Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsLodgingToolbar$LodgingToolbarComponentsVisibility;", "state", "", "createMenuActions", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "Ldc2/b;", "toolbarData", "emitToolbarState", "(Ldc2/b;)V", "onPriceAlertIconClick", "()V", "onDestroy", "createToolbar", "(Landroidx/compose/runtime/a;I)V", "", "showCloseIconOnToolbar", "showCloseIconToolbarBtn", "(Z)V", "Lnd3/x;", "toolbarType", "Landroidx/compose/ui/graphics/Color;", "toolbarBackgroundColor-XeAY9LY$hotels_release", "(Lnd3/x;Landroidx/compose/runtime/a;I)J", "toolbarBackgroundColor", "isTransparentToolBar$hotels_release", "(Lnd3/x;)Z", "isTransparentToolBar", "ShareButtonToolBar", "shouldUseSocialShareButton", "isPackage", "ShareButtonComposable", "(ZZLandroidx/compose/runtime/a;I)V", "SocialShareButtonHotelDetails", "SocialShareButtonPackages", "SocialShareHotelPDPButton", "Lmd0/u40;", "contextInput", "AffiliatesCreatorToolbox", "(Lmd0/u40;Landroidx/compose/runtime/a;II)V", "isFavoriteEnabled", "addShareButtonToToolbar", "(ZZZ)V", "type", "Lorg/joda/time/LocalDate;", "checkInDate", "checkOutDate", "updateToolbarType", "(Lnd3/x;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "cleanupShareDataButton", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "Landroidx/compose/ui/platform/ComposeView;", "getComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "setComposeView", "(Landroidx/compose/ui/platform/ComposeView;)V", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "getToolbarDuetSurveyImpl", "()Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "setToolbarDuetSurveyImpl", "(Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;)V", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "getBaseHotelDetailViewModel", "()Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "setBaseHotelDetailViewModel", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "tripsFavouriteIcon", "Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "getTripsFavouriteIcon", "()Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "setTripsFavouriteIcon", "(Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;)V", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "shareButton", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "getShareButton", "()Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "setShareButton", "(Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;)V", "Lvt3/b;", "showLoaderSubject", "Lvt3/b;", "getShowLoaderSubject", "()Lvt3/b;", "setShowLoaderSubject", "(Lvt3/b;)V", "Lkb2/k2;", "showSnackBarSubject", "getShowSnackBarSubject", "setShowSnackBarSubject", "Law3/e0;", "toolbarState", "Law3/e0;", "getToolbarState", "()Law3/e0;", "favoriteIconState", "getFavoriteIconState", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "growthViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "getGrowthViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "setGrowthViewModel", "(Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;)V", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "<set-?>", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewmodel", "()Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "setViewmodel", "(Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;)V", "viewmodel", "LodgingToolbarComponentsVisibility", "", "hotelID", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailsLodgingToolbar {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(HotelDetailsLodgingToolbar.class, "viewmodel", "getViewmodel()Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private BaseHotelDetailViewModel baseHotelDetailViewModel;
    private ComposeView composeView;

    @NotNull
    private final C83961b compositeDisposable;
    private Context context;

    @NotNull
    private final InterfaceC5597e0<LodgingToolbarComponentsVisibility> favoriteIconState;
    private NewGrowthViewModel growthViewModel;
    private GrowthShareButton shareButton;

    @NotNull
    private C78332b<Boolean> showLoaderSubject;

    @NotNull
    private C78332b<TripsViewData> showSnackBarSubject;

    @NotNull
    private TnLEvaluator tnLEvaluator;

    @NotNull
    private ToolbarDuetSurveyImpl toolbarDuetSurveyImpl;

    @NotNull
    private final InterfaceC5597e0<LodgingToolbarData> toolbarState;
    private TripsFavouriteIcon tripsFavouriteIcon;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    /* compiled from: HotelDetailsLodgingToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$AffiliatesCreatorToolbox$3 */
    public static final class C154443 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ContextInput $contextInput;
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ AffiliatesCreateLinkRequestInput $request;
        final /* synthetic */ AffiliatesToolboxMenuRequestInput $requestInput;
        final /* synthetic */ ToolboxInputParams $toolBoxParams;

        public C154443(AffiliatesToolboxMenuRequestInput affiliatesToolboxMenuRequestInput, ToolboxInputParams c32321s, InterfaceC84103o0 interfaceC84103o0, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput) {
            this.$requestInput = affiliatesToolboxMenuRequestInput;
            this.$toolBoxParams = c32321s;
            this.$coroutineScope = interfaceC84103o0;
            this.$contextInput = contextInput;
            this.$request = affiliatesCreateLinkRequestInput;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar) {
            C84086k.m264625d(interfaceC84103o0, null, null, new HotelDetailsLodgingToolbar$AffiliatesCreatorToolbox$3$1$1$1$1(hotelDetailsLodgingToolbar, null), 3, null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(InterfaceC84103o0 interfaceC84103o0, HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar) {
            C84086k.m264625d(interfaceC84103o0, null, null, new HotelDetailsLodgingToolbar$AffiliatesCreatorToolbox$3$2$1$1$1(hotelDetailsLodgingToolbar, null), 3, null);
            return Unit.f159932a;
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
                C3049b.m12472S(-1611648722, i14, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.AffiliatesCreatorToolbox.<anonymous> (HotelDetailsLodgingToolbar.kt:419)");
            }
            if (TnLEvaluator.DefaultImpls.isVariant$default(HotelDetailsLodgingToolbar.this.getTnLEvaluator(), TnLMVTValue.AFFILIATE_CREATOR_TOOLING_V2, false, 2, null)) {
                interfaceC3048a.mo12271u(-1149732924);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, HotelDetailsLodgingToolbarKt.AFFILIATE_CREATOR_TOOLBOX_TAG_V2);
                AffiliatesToolboxMenuRequestInput affiliatesToolboxMenuRequestInput = this.$requestInput;
                ToolboxInputParams c32321s = this.$toolBoxParams;
                final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
                final HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = HotelDetailsLodgingToolbar.this;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                AffiliatesClientContextInput affiliatesClientContextInputM110173d = C36771f4.f141304a.m110173d();
                interfaceC3048a.mo12271u(-87350795);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(hotelDetailsLodgingToolbar);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.hotels.infosite.details.toolbar.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HotelDetailsLodgingToolbar.C154443.invoke$lambda$2$lambda$1$lambda$0(interfaceC84103o0, hotelDetailsLodgingToolbar);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C32320r.m95690b(null, affiliatesClientContextInputM110173d, affiliatesToolboxMenuRequestInput, null, null, null, false, null, null, null, c32321s, (Function0) objMo12199O, interfaceC3048a, 0, ToolboxInputParams.f121548e, 1017);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1149275612);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, HotelDetailsLodgingToolbarKt.AFFILIATE_CREATOR_TOOLBOX_TAG);
                final HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = HotelDetailsLodgingToolbar.this;
                ContextInput contextInput = this.$contextInput;
                AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput = this.$request;
                final InterfaceC84103o0 interfaceC84103o02 = this.$coroutineScope;
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                C36771f4 c36771f4 = C36771f4.f141304a;
                AffiliatesClientContextInput affiliatesClientContextInputM110173d2 = c36771f4.m110173d();
                AffiliatesClientContextInput affiliatesClientContextInputM110173d3 = c36771f4.m110173d();
                C36723b4 affiliateViewModel = hotelDetailsLodgingToolbar2.getViewmodel().getAffiliateViewModel();
                interfaceC3048a.mo12271u(-87330827);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC84103o02) | interfaceC3048a.mo12203Q(hotelDetailsLodgingToolbar2);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.hotels.infosite.details.toolbar.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HotelDetailsLodgingToolbar.C154443.invoke$lambda$5$lambda$4$lambda$3(interfaceC84103o02, hotelDetailsLodgingToolbar2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C36789ga.m110190b(contextInput, affiliatesClientContextInputM110173d3, null, null, null, false, null, null, null, affiliatesClientContextInputM110173d2, affiliatesCreateLinkRequestInput, affiliateViewModel, (Function0) objMo12199O2, interfaceC3048a, 0, C36723b4.f141033C << 3, 508);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: HotelDetailsLodgingToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsLodgingToolbar$LodgingToolbarComponentsVisibility;", "", "favoriteIconVisible", "", "shareIconVisible", "isPackage", "shouldUseSocialShareButton", "<init>", "(ZZZZ)V", "getFavoriteIconVisible", "()Z", "setFavoriteIconVisible", "(Z)V", "getShareIconVisible", "setShareIconVisible", "setPackage", "getShouldUseSocialShareButton", "setShouldUseSocialShareButton", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LodgingToolbarComponentsVisibility {
        public static final int $stable = 8;
        private boolean favoriteIconVisible;
        private boolean isPackage;
        private boolean shareIconVisible;
        private boolean shouldUseSocialShareButton;

        public LodgingToolbarComponentsVisibility() {
            this(false, false, false, false, 15, null);
        }

        public static /* synthetic */ LodgingToolbarComponentsVisibility copy$default(LodgingToolbarComponentsVisibility lodgingToolbarComponentsVisibility, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = lodgingToolbarComponentsVisibility.favoriteIconVisible;
            }
            if ((i14 & 2) != 0) {
                z15 = lodgingToolbarComponentsVisibility.shareIconVisible;
            }
            if ((i14 & 4) != 0) {
                z16 = lodgingToolbarComponentsVisibility.isPackage;
            }
            if ((i14 & 8) != 0) {
                z17 = lodgingToolbarComponentsVisibility.shouldUseSocialShareButton;
            }
            return lodgingToolbarComponentsVisibility.copy(z14, z15, z16, z17);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getFavoriteIconVisible() {
            return this.favoriteIconVisible;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getShareIconVisible() {
            return this.shareIconVisible;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsPackage() {
            return this.isPackage;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getShouldUseSocialShareButton() {
            return this.shouldUseSocialShareButton;
        }

        @NotNull
        public final LodgingToolbarComponentsVisibility copy(boolean favoriteIconVisible, boolean shareIconVisible, boolean isPackage, boolean shouldUseSocialShareButton) {
            return new LodgingToolbarComponentsVisibility(favoriteIconVisible, shareIconVisible, isPackage, shouldUseSocialShareButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LodgingToolbarComponentsVisibility)) {
                return false;
            }
            LodgingToolbarComponentsVisibility lodgingToolbarComponentsVisibility = (LodgingToolbarComponentsVisibility) other;
            return this.favoriteIconVisible == lodgingToolbarComponentsVisibility.favoriteIconVisible && this.shareIconVisible == lodgingToolbarComponentsVisibility.shareIconVisible && this.isPackage == lodgingToolbarComponentsVisibility.isPackage && this.shouldUseSocialShareButton == lodgingToolbarComponentsVisibility.shouldUseSocialShareButton;
        }

        public final boolean getFavoriteIconVisible() {
            return this.favoriteIconVisible;
        }

        public final boolean getShareIconVisible() {
            return this.shareIconVisible;
        }

        public final boolean getShouldUseSocialShareButton() {
            return this.shouldUseSocialShareButton;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.favoriteIconVisible) * 31) + Boolean.hashCode(this.shareIconVisible)) * 31) + Boolean.hashCode(this.isPackage)) * 31) + Boolean.hashCode(this.shouldUseSocialShareButton);
        }

        public final boolean isPackage() {
            return this.isPackage;
        }

        public final void setFavoriteIconVisible(boolean z14) {
            this.favoriteIconVisible = z14;
        }

        public final void setPackage(boolean z14) {
            this.isPackage = z14;
        }

        public final void setShareIconVisible(boolean z14) {
            this.shareIconVisible = z14;
        }

        public final void setShouldUseSocialShareButton(boolean z14) {
            this.shouldUseSocialShareButton = z14;
        }

        @NotNull
        public String toString() {
            return "LodgingToolbarComponentsVisibility(favoriteIconVisible=" + this.favoriteIconVisible + ", shareIconVisible=" + this.shareIconVisible + ", isPackage=" + this.isPackage + ", shouldUseSocialShareButton=" + this.shouldUseSocialShareButton + ")";
        }

        public LodgingToolbarComponentsVisibility(boolean z14, boolean z15, boolean z16, boolean z17) {
            this.favoriteIconVisible = z14;
            this.shareIconVisible = z15;
            this.isPackage = z16;
            this.shouldUseSocialShareButton = z17;
        }

        public /* synthetic */ LodgingToolbarComponentsVisibility(boolean z14, boolean z15, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? false : z17);
        }
    }

    /* compiled from: HotelDetailsLodgingToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$addShareButtonToToolbar$2", m123675f = "HotelDetailsLodgingToolbar.kt", m123676l = {470}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$addShareButtonToToolbar$2 */
    public static final class C154452 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isFavoriteEnabled;
        final /* synthetic */ boolean $isPackage;
        final /* synthetic */ boolean $shouldUseSocialShareButton;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C154452(boolean z14, boolean z15, boolean z16, Continuation<? super C154452> continuation) {
            super(2, continuation);
            this.$isFavoriteEnabled = z14;
            this.$isPackage = z15;
            this.$shouldUseSocialShareButton = z16;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HotelDetailsLodgingToolbar.this.new C154452(this.$isFavoriteEnabled, this.$isPackage, this.$shouldUseSocialShareButton, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<LodgingToolbarComponentsVisibility> favoriteIconState = HotelDetailsLodgingToolbar.this.getFavoriteIconState();
                LodgingToolbarComponentsVisibility lodgingToolbarComponentsVisibility = new LodgingToolbarComponentsVisibility(this.$isFavoriteEnabled, true, this.$isPackage, this.$shouldUseSocialShareButton);
                this.label = 1;
                if (favoriteIconState.emit(lodgingToolbarComponentsVisibility, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C154452) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HotelDetailsLodgingToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$createToolbar$1 */
    public static final class C154461 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C154461() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$2$lambda$1$lambda$0(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar) {
            Context context = hotelDetailsLodgingToolbar.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.onBackPressed();
            }
            return Unit.f159932a;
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
                C3049b.m12472S(-2113790919, i14, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.createToolbar.<anonymous> (HotelDetailsLodgingToolbar.kt:184)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c interfaceC3070cM12811n = companion.m12811n();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2042r0.m7555a(companion2, EnumC2048t0.Min), HotelDetailsLodgingToolbarKt.PDP_TOOLBAR_TAG);
            final HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = HotelDetailsLodgingToolbar.this;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12811n, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7569d = C2043r1.m7569d(companion2, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7422c(), companion.m12809l(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7569d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, companion2, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(hotelDetailsLodgingToolbar.getToolbarState(), null, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12271u(598646702);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(hotelDetailsLodgingToolbar);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.hotels.infosite.details.toolbar.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HotelDetailsLodgingToolbar.C154461.invoke$lambda$5$lambda$4$lambda$2$lambda$1$lambda$0(hotelDetailsLodgingToolbar);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C21613g.m63509f(interfaceC53426d3M167615b, (Function0) objMo12199O, C76975c.m241308e(-925505697, true, new Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$createToolbar$1$1$1$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC2035o1, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2035o1 LodgingToolbar, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(LodgingToolbar, "$this$LodgingToolbar");
                    if ((i15 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-925505697, i15, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.createToolbar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailsLodgingToolbar.kt:199)");
                    }
                    C2008g.e eVarM7422c = C2008g.f10113a.m7422c();
                    HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = hotelDetailsLodgingToolbar;
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(eVarM7422c, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, 6);
                    int iM167445a4 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, companion4);
                    InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a4 = companion5.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a4);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, companion5.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion5.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion5.m14358b();
                    if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                        interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                        interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion5.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    hotelDetailsLodgingToolbar2.createMenuActions(C53493s2.m167615b(hotelDetailsLodgingToolbar2.getFavoriteIconState(), null, interfaceC3048a2, 0, 1), interfaceC3048a2, 0);
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 384, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(1063247093);
            if (hotelDetailsLodgingToolbar.getViewmodel().affiliateToolbarEnabled()) {
                Modifier modifierM15206a2 = C3519q2.m15206a(C1882e.m6778d(companion2, hotelDetailsLodgingToolbar.m279994toolbarBackgroundColorXeAY9LY$hotels_release(((LodgingToolbarData) C53493s2.m167615b(hotelDetailsLodgingToolbar.getToolbarState(), null, interfaceC3048a, 0, 1).getValue()).getType(), interfaceC3048a, 0), null, 2, null), HotelDetailsLodgingToolbarKt.AFFILIATE_TOOLBOX_TAG);
                InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion.m12812o(), false);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
                Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h3, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                hotelDetailsLodgingToolbar.AffiliatesCreatorToolbox(null, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: HotelDetailsLodgingToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$emitToolbarState$1", m123675f = "HotelDetailsLodgingToolbar.kt", m123676l = {447}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$emitToolbarState$1 */
    public static final class C154471 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LodgingToolbarData $toolbarData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C154471(LodgingToolbarData lodgingToolbarData, Continuation<? super C154471> continuation) {
            super(2, continuation);
            this.$toolbarData = lodgingToolbarData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HotelDetailsLodgingToolbar.this.new C154471(this.$toolbarData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<LodgingToolbarData> toolbarState = HotelDetailsLodgingToolbar.this.getToolbarState();
                LodgingToolbarData lodgingToolbarData = this.$toolbarData;
                this.label = 1;
                if (toolbarState.emit(lodgingToolbarData, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C154471) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public HotelDetailsLodgingToolbar(Context context, ComposeView composeView, @NotNull ToolbarDuetSurveyImpl toolbarDuetSurveyImpl, @NotNull BaseHotelDetailViewModel baseHotelDetailViewModel, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyImpl, "toolbarDuetSurveyImpl");
        Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "baseHotelDetailViewModel");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.context = context;
        this.composeView = composeView;
        this.toolbarDuetSurveyImpl = toolbarDuetSurveyImpl;
        this.baseHotelDetailViewModel = baseHotelDetailViewModel;
        this.tnLEvaluator = tnLEvaluator;
        this.compositeDisposable = new C83961b();
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showLoaderSubject = c78332bM246056c;
        C78332b<TripsViewData> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showSnackBarSubject = c78332bM246056c2;
        EnumC54975x enumC54975x = EnumC54975x.f217496e;
        Context context2 = this.context;
        this.toolbarState = C5629u0.m25784a(new LodgingToolbarData(null, null, enumC54975x, null, context2 != null ? context2.getString(C9671R.string.toolbar_nav_icon_cont_desc) : null, 11, null));
        this.favoriteIconState = C5629u0.m25784a(new LodgingToolbarComponentsVisibility(false, false, false, false, 15, null));
        View viewInflate = LayoutInflater.from(this.context).inflate(C10001R.layout.growth_share_button, (ViewGroup) null);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.socialshare.GrowthShareButton");
        this.shareButton = (GrowthShareButton) viewInflate;
        View viewInflate2 = LayoutInflater.from(this.context).inflate(C10001R.layout.trips_favourite_icon, (ViewGroup) null);
        Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon");
        this.tripsFavouriteIcon = (TripsFavouriteIcon) viewInflate2;
        ComposeView composeView2 = this.composeView;
        if (composeView2 != null) {
            composeView2.setContent(C76975c.m241306c(-1639501155, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.1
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
                        C3049b.m12472S(-1639501155, i14, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.<anonymous> (HotelDetailsLodgingToolbar.kt:133)");
                    }
                    HotelDetailsLodgingToolbar.this.createToolbar(interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
        this.viewmodel = new NotNullObservableProperty<HotelInfoToolbarViewModel>() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(HotelInfoToolbarViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final HotelInfoToolbarViewModel hotelInfoToolbarViewModel = newValue;
                C78332b<String> titleObservable = hotelInfoToolbarViewModel.getTitleObservable();
                final HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = titleObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$viewmodel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = hotelDetailsLodgingToolbar;
                        hotelDetailsLodgingToolbar2.emitToolbarState(LodgingToolbarData.m63497b(hotelDetailsLodgingToolbar2.getToolbarState().getValue(), str, null, null, null, null, 30, null));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
                C78331a<TripsSaveItemVM> tripsFavoriteIconVisibilityObserver = hotelInfoToolbarViewModel.getTripsFavoriteIconVisibilityObserver();
                final HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = tripsFavoriteIconVisibilityObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$viewmodel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TripsSaveItemVM tripsSaveItemVM) {
                        TripsFavouriteIcon tripsFavouriteIcon = hotelDetailsLodgingToolbar2.getTripsFavouriteIcon();
                        if (tripsFavouriteIcon != null) {
                            final HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar3 = hotelDetailsLodgingToolbar2;
                            tripsFavouriteIcon.setPageName("LODGING_PDP");
                            tripsFavouriteIcon.setSaveItem(tripsSaveItemVM);
                            tripsFavouriteIcon.setVisibility(0);
                            tripsFavouriteIcon.setShowSnackBar(new Function1<TripsViewData, Unit>() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$viewmodel$2$2$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TripsViewData tripsViewData) {
                                    invoke2(tripsViewData);
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TripsViewData tripsViewData) {
                                    Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
                                    hotelDetailsLodgingToolbar3.getShowSnackBarSubject().onNext(tripsViewData);
                                }
                            });
                            tripsFavouriteIcon.setShowLoader(new Function1<Boolean, Unit>() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$viewmodel$2$2$1$2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    invoke(bool.booleanValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(boolean z14) {
                                    hotelDetailsLodgingToolbar3.getShowLoaderSubject().onNext(Boolean.valueOf(z14));
                                }
                            });
                            GrowthShareButton shareButton = hotelDetailsLodgingToolbar3.getShareButton();
                            if (shareButton != null) {
                                shareButton.setVisibility(0);
                            }
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.getCompositeDisposable());
                Object context3 = this.this$0.getContext();
                InterfaceC4149x interfaceC4149x = context3 instanceof InterfaceC4149x ? (InterfaceC4149x) context3 : null;
                if (interfaceC4149x != null) {
                    AbstractC4088e0<Event<TripsAction>> navigateToTrips = hotelInfoToolbarViewModel.getNavigateToTrips();
                    final HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar3 = this.this$0;
                    navigateToTrips.m18669j(interfaceC4149x, new InterfaceC4106k0() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar$viewmodel_delegate$lambda$3$lambda$2$$inlined$observeEvent$1
                        @Override // androidx.view.InterfaceC4106k0
                        public final void onChanged(Event<? extends T> event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            T contentIfNotHandled = event.getContentIfNotHandled();
                            if (contentIfNotHandled != null) {
                                TripsAction tripsAction = (TripsAction) contentIfNotHandled;
                                Context context4 = hotelDetailsLodgingToolbar3.getContext();
                                Activity activity = context4 instanceof Activity ? (Activity) context4 : null;
                                if (activity == null || Intrinsics.m123810e(tripsAction, TripsAction.ReturnToTripsHomeScreenAction.INSTANCE)) {
                                    return;
                                }
                                hotelInfoToolbarViewModel.getTripsNavUtils().launchTripsInModalScreen(activity, tripsAction);
                            }
                        }
                    });
                }
            }
        };
    }

    private static final String AffiliatesCreatorToolbox$lambda$26(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AffiliatesCreatorToolbox$lambda$31(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar, ContextInput contextInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelDetailsLodgingToolbar.AffiliatesCreatorToolbox(contextInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareButtonComposable$lambda$13(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar, boolean z14, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelDetailsLodgingToolbar.ShareButtonComposable(z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareButtonToolBar$lambda$11(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar, InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelDetailsLodgingToolbar.ShareButtonToolBar(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SocialShareButtonHotelDetails$lambda$16(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelDetailsLodgingToolbar.SocialShareButtonHotelDetails(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SocialShareButtonPackages$lambda$19(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelDetailsLodgingToolbar.SocialShareButtonPackages(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GrowthShareButton SocialShareHotelPDPButton$lambda$22$lambda$21$lambda$20(GrowthShareButton growthShareButton, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return growthShareButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SocialShareHotelPDPButton$lambda$23(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelDetailsLodgingToolbar.SocialShareHotelPDPButton(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createMenuActions(final InterfaceC53426d3<LodgingToolbarComponentsVisibility> interfaceC53426d3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        TripsFavouriteIcon tripsFavouriteIcon;
        CharSequence charSequence;
        PriceAlertsAnalytics analytics;
        Map<p32, BellIconAnalytics> mapM243401b;
        BellIconAnalytics bellIconAnalytics;
        ClientSideImpressionEventAnalytics impression;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(30493465);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(30493465, i15, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.createMenuActions (HotelDetailsLodgingToolbar.kt:252)");
            }
            final InterfaceC79132l lodgingPriceAlertsViewModel = this.baseHotelDetailViewModel.getLodgingPriceAlertsViewModel();
            final AbstractC76863d abstractC76863d = (AbstractC76863d) C77246a.m242495c(lodgingPriceAlertsViewModel.mo249442v2(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(lodgingPriceAlertsViewModel.mo249434M1(), null, null, null, null, interfaceC3048aMo12172C, 48, 14);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12271u(-154620282);
            if (abstractC76863d.mo240752a() == null || (charSequence = (CharSequence) interfaceC53426d3M242494b.getValue()) == null || charSequence.length() == 0 || !this.baseHotelDetailViewModel.shouldShowPriceAlertsComponents()) {
                i16 = i15;
            } else {
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a2.mo12231e(C66903q.m209722U())).getTracking();
                LodgingPriceAlertsState lodgingPriceAlertsState = (LodgingPriceAlertsState) abstractC76863d.mo240752a();
                final p32 subscriptionStatusType = lodgingPriceAlertsState != null ? lodgingPriceAlertsState.getSubscriptionStatusType() : null;
                LodgingPriceAlertsState lodgingPriceAlertsState2 = (LodgingPriceAlertsState) abstractC76863d.mo240752a();
                if (lodgingPriceAlertsState2 != null && (analytics = lodgingPriceAlertsState2.getAnalytics()) != null && (mapM243401b = analytics.m243401b()) != null && (bellIconAnalytics = mapM243401b.get(subscriptionStatusType)) != null && (impression = bellIconAnalytics.getImpression()) != null) {
                    C68042r.m213551n(tracking, impression);
                }
                InterfaceC87968d permissionRequesterHandler = this.baseHotelDetailViewModel.getPermissionRequesterHandler();
                interfaceC3048a2.mo12271u(-154599936);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(lodgingPriceAlertsViewModel) | interfaceC3048a2.mo12203Q(abstractC76863d) | interfaceC3048a2.mo12203Q(tracking) | interfaceC3048a2.mo12268t(subscriptionStatusType) | interfaceC3048a2.mo12203Q(this);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    i16 = i15;
                    Object obj = new Function0() { // from class: com.expedia.hotels.infosite.details.toolbar.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HotelDetailsLodgingToolbar.createMenuActions$lambda$9$lambda$8(lodgingPriceAlertsViewModel, tracking, abstractC76863d, subscriptionStatusType, this);
                        }
                    };
                    interfaceC3048a2.mo12187I(obj);
                    objMo12199O = obj;
                } else {
                    i16 = i15;
                }
                interfaceC3048a2.mo12262r();
                C77603y.m243452n(null, true, subscriptionStatusType, permissionRequesterHandler, (Function0) objMo12199O, interfaceC3048a2, 48, 1);
                interfaceC3048a2 = interfaceC3048a2;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-154579520);
            if (interfaceC53426d3.getValue().getShareIconVisible() && getViewmodel().getAffiliateViewModel().m109784a4()) {
                ShareButtonToolBar(interfaceC53426d3, interfaceC3048a2, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            }
            interfaceC3048a2.mo12262r();
            if (interfaceC53426d3.getValue().getFavoriteIconVisible() && getViewmodel().getAffiliateViewModel().m109784a4() && (tripsFavouriteIcon = this.tripsFavouriteIcon) != null) {
                tripsFavouriteIcon.Content(interfaceC3048a2, TripsFavouriteIcon.$stable);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.toolbar.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return HotelDetailsLodgingToolbar.createMenuActions$lambda$10(this.f52665d, interfaceC53426d3, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createMenuActions$lambda$10(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar, InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelDetailsLodgingToolbar.createMenuActions(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createMenuActions$lambda$9$lambda$8(InterfaceC79132l interfaceC79132l, final InterfaceC74590v interfaceC74590v, final AbstractC76863d abstractC76863d, p32 p32Var, HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar) {
        PriceAlertsAnalytics analytics;
        Map<p32, BellIconAnalytics> mapM243401b;
        BellIconAnalytics bellIconAnalytics;
        interfaceC79132l.mo249440X0(new Function2() { // from class: com.expedia.hotels.infosite.details.toolbar.i
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HotelDetailsLodgingToolbar.createMenuActions$lambda$9$lambda$8$lambda$7(abstractC76863d, interfaceC74590v, (r22) obj, (n22) obj2);
            }
        });
        LodgingPriceAlertsState lodgingPriceAlertsState = (LodgingPriceAlertsState) abstractC76863d.mo240752a();
        C68042r.m213549l(interfaceC74590v, (lodgingPriceAlertsState == null || (analytics = lodgingPriceAlertsState.getAnalytics()) == null || (mapM243401b = analytics.m243401b()) == null || (bellIconAnalytics = mapM243401b.get(p32Var)) == null) ? null : bellIconAnalytics.getInteraction());
        hotelDetailsLodgingToolbar.onPriceAlertIconClick();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createMenuActions$lambda$9$lambda$8$lambda$7(AbstractC76863d abstractC76863d, InterfaceC74590v interfaceC74590v, r22 subscriptionStatusType, n22 trackingToastType) {
        PriceAlertsAnalytics analytics;
        Map<r22, Map<n22, AlertMessageAnalytics>> mapM243400a;
        Map<n22, AlertMessageAnalytics> map;
        AlertMessageAnalytics alertMessageAnalytics;
        ClientSideImpressionEventAnalytics impression;
        Intrinsics.checkNotNullParameter(subscriptionStatusType, "subscriptionStatusType");
        Intrinsics.checkNotNullParameter(trackingToastType, "trackingToastType");
        LodgingPriceAlertsState lodgingPriceAlertsState = (LodgingPriceAlertsState) abstractC76863d.mo240752a();
        if (lodgingPriceAlertsState != null && (analytics = lodgingPriceAlertsState.getAnalytics()) != null && (mapM243400a = analytics.m243400a()) != null && (map = mapM243400a.get(subscriptionStatusType)) != null && (alertMessageAnalytics = map.get(trackingToastType)) != null && (impression = alertMessageAnalytics.getImpression()) != null) {
            C68042r.m213551n(interfaceC74590v, impression);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createToolbar$lambda$4(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelDetailsLodgingToolbar.createToolbar(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitToolbarState(LodgingToolbarData toolbarData) {
        AbstractC4128r abstractC4128rM18797a;
        if (Intrinsics.m123810e(this.toolbarState.getValue(), toolbarData)) {
            return;
        }
        Object obj = this.context;
        InterfaceC4149x interfaceC4149x = obj instanceof InterfaceC4149x ? (InterfaceC4149x) obj : null;
        if (interfaceC4149x == null || (abstractC4128rM18797a = C4151y.m18797a(interfaceC4149x)) == null) {
            return;
        }
        C84086k.m264625d(abstractC4128rM18797a, null, null, new C154471(toolbarData, null), 3, null);
    }

    private final void onPriceAlertIconClick() {
        Context context = this.context;
        if (context != null) {
            getViewmodel().triggerBellIconProcess(context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AffiliatesCreatorToolbox(md0.ContextInput r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.AffiliatesCreatorToolbox(md0.u40, androidx.compose.runtime.a, int, int):void");
    }

    public final void ShareButtonComposable(final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1482176438);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1482176438, i15, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.ShareButtonComposable (HotelDetailsLodgingToolbar.kt:297)");
            }
            if (this.growthViewModel != null) {
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-911769897);
                    SocialShareButtonHotelDetails(interfaceC3048aMo12172C, (i15 >> 6) & 14);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (z15) {
                    interfaceC3048aMo12172C.mo12271u(-911686693);
                    SocialShareButtonPackages(interfaceC3048aMo12172C, (i15 >> 6) & 14);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-911629994);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12271u(219074467);
                if (z15) {
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.toolbar.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailsLodgingToolbar.ShareButtonComposable$lambda$13(this.f52649d, z14, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void ShareButtonToolBar(@NotNull final InterfaceC53426d3<LodgingToolbarComponentsVisibility> state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(300680309);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(300680309, i15, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.ShareButtonToolBar (HotelDetailsLodgingToolbar.kt:290)");
            }
            if (state.getValue().getShouldUseSocialShareButton() || state.getValue().isPackage()) {
                interfaceC3048aMo12172C.mo12271u(-311736965);
                ShareButtonComposable(state.getValue().getShouldUseSocialShareButton(), state.getValue().isPackage(), interfaceC3048aMo12172C, (i15 << 3) & 896);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1949715114);
                SocialShareHotelPDPButton(interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.toolbar.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailsLodgingToolbar.ShareButtonToolBar$lambda$11(this.f52640d, state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void SocialShareButtonHotelDetails(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(473576498);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(473576498, i15, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.SocialShareButtonHotelDetails (HotelDetailsLodgingToolbar.kt:310)");
            }
            NewGrowthViewModel newGrowthViewModel = this.growthViewModel;
            if (newGrowthViewModel != null) {
                InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48354f2(interfaceC3048aMo12172C, C18518c.f60318b)), "SocialShareButtonHotelDetails");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                ShareButtonComposableKt.ShareButtonComposable(newGrowthViewModel, true, getViewmodel().getSocialShareButtonSize(), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.toolbar.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailsLodgingToolbar.SocialShareButtonHotelDetails$lambda$16(this.f52656d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void SocialShareButtonPackages(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1463666319);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1463666319, i15, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.SocialShareButtonPackages (HotelDetailsLodgingToolbar.kt:328)");
            }
            NewGrowthViewModel newGrowthViewModel = this.growthViewModel;
            if (newGrowthViewModel != null) {
                InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SocialShareButtonPackages");
                long jM47287V6 = C18516a.f60310a.m47287V6(interfaceC3048aMo12172C, C18516a.f60311b);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7557A = C2043r1.m7557A(C2043r1.m7574i(C1882e.m6777c(modifierM15206a, jM47287V6, C2329e.m8720d(c18518c.m48196L1(interfaceC3048aMo12172C, i16))), c18518c.m48266U(interfaceC3048aMo12172C, i16)), c18518c.m48266U(interfaceC3048aMo12172C, i16));
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7557A);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                ShareButtonComposableKt.ShareButtonComposable(newGrowthViewModel, false, getViewmodel().getSocialShareButtonSize(), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.toolbar.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailsLodgingToolbar.SocialShareButtonPackages$lambda$19(this.f52643d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void SocialShareHotelPDPButton(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-445792404);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-445792404, i15, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.SocialShareHotelPDPButton (HotelDetailsLodgingToolbar.kt:351)");
            }
            final GrowthShareButton growthShareButton = this.shareButton;
            if (growthShareButton != null) {
                interfaceC3048aMo12172C.mo12271u(1163355112);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(growthShareButton);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.toolbar.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HotelDetailsLodgingToolbar.SocialShareHotelPDPButton$lambda$22$lambda$21$lambda$20(growthShareButton, (Context) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C3593e.m15452a((Function1) objMo12199O, C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(48)), "sharedUiToolbarShareIcon"), null, interfaceC3048aMo12172C, 48, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.toolbar.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailsLodgingToolbar.SocialShareHotelPDPButton$lambda$23(this.f52654d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @SuppressLint({"InflateParams"})
    public final void addShareButtonToToolbar(boolean isFavoriteEnabled, boolean isPackage, boolean shouldUseSocialShareButton) {
        AbstractC4128r abstractC4128rM18797a;
        GrowthShareButton growthShareButton = this.shareButton;
        if (growthShareButton != null) {
            growthShareButton.setViewModel(getViewmodel().getShareViewModel());
            growthShareButton.subscribeShareButtonDescription(getViewmodel().getShareViewModel().getShareButtonDescriptionObservable());
            growthShareButton.setColorFilter(new PorterDuffColorFilter(C0149a.getColor(growthShareButton.getContext(), C18515R.color.toolbar__icon__fill_color), PorterDuff.Mode.SRC_IN));
        }
        Object obj = this.context;
        InterfaceC4149x interfaceC4149x = obj instanceof InterfaceC4149x ? (InterfaceC4149x) obj : null;
        if (interfaceC4149x == null || (abstractC4128rM18797a = C4151y.m18797a(interfaceC4149x)) == null) {
            return;
        }
        C84086k.m264625d(abstractC4128rM18797a, null, null, new C154452(isFavoriteEnabled, isPackage, shouldUseSocialShareButton, null), 3, null);
    }

    public final void cleanupShareDataButton() {
        GrowthShareViewModel viewModel;
        GrowthShareButton growthShareButton = this.shareButton;
        if (growthShareButton != null && (viewModel = growthShareButton.getViewModel()) != null) {
            viewModel.setPropertyId(null);
        }
        TripsFavouriteIcon tripsFavouriteIcon = this.tripsFavouriteIcon;
        if (tripsFavouriteIcon != null) {
            tripsFavouriteIcon.setSaveItem(null);
        }
        NewGrowthViewModel newGrowthViewModel = this.growthViewModel;
        if (newGrowthViewModel != null) {
            newGrowthViewModel.clearShare();
        }
    }

    public final void createToolbar(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(281472671);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(281472671, i15, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.createToolbar (HotelDetailsLodgingToolbar.kt:180)");
            }
            C53493s2.m167615b(this.favoriteIconState, null, interfaceC3048aMo12172C, 0, 1);
            kotlin.Function0.m31516e(C76975c.m241308e(-2113790919, true, new C154461(), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.toolbar.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailsLodgingToolbar.createToolbar$lambda$4(this.f52638d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final BaseHotelDetailViewModel getBaseHotelDetailViewModel() {
        return this.baseHotelDetailViewModel;
    }

    public final ComposeView getComposeView() {
        return this.composeView;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final InterfaceC5597e0<LodgingToolbarComponentsVisibility> getFavoriteIconState() {
        return this.favoriteIconState;
    }

    public final NewGrowthViewModel getGrowthViewModel() {
        return this.growthViewModel;
    }

    public final GrowthShareButton getShareButton() {
        return this.shareButton;
    }

    @NotNull
    public final C78332b<Boolean> getShowLoaderSubject() {
        return this.showLoaderSubject;
    }

    @NotNull
    public final C78332b<TripsViewData> getShowSnackBarSubject() {
        return this.showSnackBarSubject;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @NotNull
    public final ToolbarDuetSurveyImpl getToolbarDuetSurveyImpl() {
        return this.toolbarDuetSurveyImpl;
    }

    @NotNull
    public final InterfaceC5597e0<LodgingToolbarData> getToolbarState() {
        return this.toolbarState;
    }

    public final TripsFavouriteIcon getTripsFavouriteIcon() {
        return this.tripsFavouriteIcon;
    }

    @NotNull
    public final HotelInfoToolbarViewModel getViewmodel() {
        return (HotelInfoToolbarViewModel) this.viewmodel.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean isTransparentToolBar$hotels_release(@NotNull EnumC54975x toolbarType) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        return toolbarType == EnumC54975x.f217499h || toolbarType == EnumC54975x.f217500i;
    }

    public final void onDestroy() {
        this.context = null;
        this.composeView = null;
        this.shareButton = null;
        this.tripsFavouriteIcon = null;
        this.growthViewModel = null;
        getViewmodel().onDestroy();
    }

    public final void setBaseHotelDetailViewModel(@NotNull BaseHotelDetailViewModel baseHotelDetailViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "<set-?>");
        this.baseHotelDetailViewModel = baseHotelDetailViewModel;
    }

    public final void setComposeView(ComposeView composeView) {
        this.composeView = composeView;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setGrowthViewModel(NewGrowthViewModel newGrowthViewModel) {
        this.growthViewModel = newGrowthViewModel;
    }

    public final void setShareButton(GrowthShareButton growthShareButton) {
        this.shareButton = growthShareButton;
    }

    public final void setShowLoaderSubject(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.showLoaderSubject = c78332b;
    }

    public final void setShowSnackBarSubject(@NotNull C78332b<TripsViewData> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.showSnackBarSubject = c78332b;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setToolbarDuetSurveyImpl(@NotNull ToolbarDuetSurveyImpl toolbarDuetSurveyImpl) {
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyImpl, "<set-?>");
        this.toolbarDuetSurveyImpl = toolbarDuetSurveyImpl;
    }

    public final void setTripsFavouriteIcon(TripsFavouriteIcon tripsFavouriteIcon) {
        this.tripsFavouriteIcon = tripsFavouriteIcon;
    }

    public final void setViewmodel(@NotNull HotelInfoToolbarViewModel hotelInfoToolbarViewModel) {
        Intrinsics.checkNotNullParameter(hotelInfoToolbarViewModel, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[0], hotelInfoToolbarViewModel);
    }

    public final void showCloseIconToolbarBtn(boolean showCloseIconOnToolbar) {
        InterfaceC5597e0<LodgingToolbarData> interfaceC5597e0 = this.toolbarState;
        LodgingToolbarData value = interfaceC5597e0.getValue();
        EnumC54971t enumC54971t = showCloseIconOnToolbar ? EnumC54971t.f217476f : EnumC54971t.f217475e;
        String string = null;
        if (showCloseIconOnToolbar) {
            Context context = this.context;
            if (context != null) {
                string = context.getString(C9671R.string.toolbar_nav_icon_close_cont_desc);
            }
        } else {
            Context context2 = this.context;
            if (context2 != null) {
                string = context2.getString(C9671R.string.toolbar_nav_icon_cont_desc);
            }
        }
        interfaceC5597e0.setValue(LodgingToolbarData.m63497b(value, null, null, null, enumC54971t, string, 7, null));
    }

    /* renamed from: toolbarBackgroundColor-XeAY9LY$hotels_release, reason: not valid java name */
    public final long m279994toolbarBackgroundColorXeAY9LY$hotels_release(@NotNull EnumC54975x toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47149Po;
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(518486119);
        if (C3049b.m12463J()) {
            C3049b.m12472S(518486119, i14, -1, "com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar.toolbarBackgroundColor (HotelDetailsLodgingToolbar.kt:234)");
        }
        if (isTransparentToolBar$hotels_release(toolbarType)) {
            interfaceC3048a.mo12271u(2028521750);
            interfaceC3048a.mo12262r();
            jM47149Po = Color.INSTANCE.m13137g();
        } else {
            if (toolbarType.getElevationType() == EnumC54969r.f217465f) {
                interfaceC3048a.mo12271u(-1540231493);
                EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceMediumElevation()) : null;
                jM47149Po = colorM13116j == null ? C18516a.f60310a.m47175Qo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1540056250);
                EGDSColorTheme eGDSColorTheme2 = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                colorM13116j = eGDSColorTheme2 != null ? Color.m13116j(eGDSColorTheme2.getSurface()) : null;
                jM47149Po = colorM13116j == null ? C18516a.f60310a.m47149Po(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47149Po;
    }

    public final void updateToolbarType(@NotNull EnumC54975x type, LocalDate checkInDate, LocalDate checkOutDate) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (checkInDate != null && checkOutDate != null) {
            getViewmodel().getAffiliateViewModel().m109760E4(new AffiliatesJourneyContextInput(new DateRangeInput(new DateInput(checkOutDate.getDayOfMonth(), checkOutDate.getMonthOfYear(), checkOutDate.getYear()), new DateInput(checkInDate.getDayOfMonth(), checkInDate.getMonthOfYear(), checkInDate.getYear()))));
        }
        String propertyId = getViewmodel().getShareViewModel().getPropertyId();
        if (propertyId != null) {
            getViewmodel().getAffiliateViewModel().m109764G4(propertyId);
        }
        InterfaceC5597e0<LodgingToolbarData> interfaceC5597e0 = this.toolbarState;
        while (true) {
            LodgingToolbarData value = interfaceC5597e0.getValue();
            EnumC54975x enumC54975x = type;
            if (interfaceC5597e0.compareAndSet(value, LodgingToolbarData.m63497b(value, null, null, enumC54975x, null, null, 27, null))) {
                return;
            } else {
                type = enumC54975x;
            }
        }
    }

    public /* synthetic */ HotelDetailsLodgingToolbar(Context context, ComposeView composeView, ToolbarDuetSurveyImpl toolbarDuetSurveyImpl, BaseHotelDetailViewModel baseHotelDetailViewModel, TnLEvaluator tnLEvaluator, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : composeView, toolbarDuetSurveyImpl, baseHotelDetailViewModel, tnLEvaluator);
    }
}
