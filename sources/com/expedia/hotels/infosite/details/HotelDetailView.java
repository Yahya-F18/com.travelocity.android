package com.expedia.hotels.infosite.details;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import b12.C5856a;
import bc2.C6358c;
import bc2.LodgingStatusBarUiState;
import com.egcomponents.stepIndicator.price.StepIndicatorWithPriceWidget;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupport;
import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLOfferExtensionsKt;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.HotelDetailView;
import com.expedia.hotels.infosite.details.content.HotelDetailContentView;
import com.expedia.hotels.infosite.details.duetSurvey.ToolbarDuetSurveyImpl;
import com.expedia.hotels.infosite.details.gallery.HotelDetailGalleryActivity;
import com.expedia.hotels.infosite.details.gallery.grid.HotelGalleryGridActivity;
import com.expedia.hotels.infosite.details.resortfee.ResortFeeWidget;
import com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar;
import com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel;
import com.expedia.hotels.infosite.gallery.content.HotelDetailGalleryView;
import com.expedia.hotels.infosite.gallery.data.HotelGalleryAnalyticsData;
import com.expedia.hotels.infosite.gallery.data.HotelGalleryConfig;
import com.expedia.hotels.infosite.gallery.data.ImageDownloadStatus;
import com.expedia.hotels.utils.HotelPDPBannerHelperImpl;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.egsharesheet.C9220a;
import db3.C21585p;
import du3.C23268a;
import fm2.C27616w1;
import fm2.ProductCarouselConfigState;
import gb2.C29262r0;
import gh2.C30104w;
import gk0.C30307c;
import gm2.GallerySeeAllReviewsButtonCLickData;
import gm2.GallerySeeAllReviewsButtonCLickSignal;
import hz2.C33416e;
import ik1.C34850i;
import it2.C35549b;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import ju3.C38171b;
import kb2.TripsSaveCohesionSheetViewData;
import kb2.TripsViewData;
import kotlin.AbstractC53500u1;
import kotlin.C36723b4;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ld3.C43635d;
import lf2.AbstractC43754b;
import lf2.BottomBarInputConfig;
import lf2.C43759c1;
import lk1.C44156b;
import lk1.InterfaceC44157c;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.ShareDestinationContextInput;
import md0.UserSelectedFiltersInput;
import md0.g33;
import md0.sk3;
import md0.xx1;
import md0.xz3;
import nd3.EnumC54975x;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p396l2.C42759h;
import p396l2.C42769r;
import p421m1.C45869m0;
import p43.StepIndicatorData;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p662v4.C77246a;
import rq2.C65876c;
import rz2.C66892f0;
import rz2.C66903q;
import s30.TripsChangeSaveItemState;
import s30.TripsView;
import sb3.EnumC68193r;
import tv2.C74237f0;
import uz2.AbstractC76863d;
import vb2.LodgingPriceAlertsState;
import vj0.InterfaceC77835d;
import vt3.AbstractC78335e;
import vt3.C78331a;
import vt3.C78332b;
import vx3.C78546a;
import wb2.C79125e;
import ws3.AbstractC80849q;
import xb2.StringResInt;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yl2.C85702b;
import yn2.C85777a;
import yn2.C85779c;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailView.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u001f\u0010\u0018\u001a\u00020\u000b2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\rJ1\u0010)\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010\rJ\u000f\u0010.\u001a\u00020#H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020%H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000bH\u0002¢\u0006\u0004\b2\u0010\rJ\u0017\u00103\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000bH\u0002¢\u0006\u0004\b5\u0010\rJI\u0010A\u001a\u00020\u000b2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000208062\u0006\u0010;\u001a\u00020:2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<2\u0006\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020'H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u000bH\u0002¢\u0006\u0004\bC\u0010\rJ\u000f\u0010D\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010\rJ\u0017\u0010E\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bE\u00104J/\u0010K\u001a\u00020\u000b*\u00020F2\u0006\u0010G\u001a\u00020#2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\u000b0HH\u0003¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u000bH\u0002¢\u0006\u0004\bM\u0010\rJ\u0017\u0010O\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020'H\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020\u000bH\u0001¢\u0006\u0004\bQ\u0010\rJ\u0017\u0010V\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020%H\u0001¢\u0006\u0004\bT\u0010UJ\u0017\u0010Y\u001a\u00020\u000b2\b\u0010X\u001a\u0004\u0018\u00010W¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b[\u00104J\r\u0010\\\u001a\u00020\u000b¢\u0006\u0004\b\\\u0010\rJ\u001f\u0010_\u001a\u00020\u000b2\b\u0010]\u001a\u0004\u0018\u00010#2\u0006\u0010^\u001a\u00020'¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020\u000bH\u0001¢\u0006\u0004\ba\u0010\rJ\r\u0010c\u001a\u00020\u000b¢\u0006\u0004\bc\u0010\rJ\r\u0010d\u001a\u00020\u000b¢\u0006\u0004\bd\u0010\rJ\r\u0010e\u001a\u00020\u000b¢\u0006\u0004\be\u0010\rJ'\u0010g\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020#2\u0006\u0010f\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\bg\u0010hJ'\u0010i\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020#2\u0006\u0010f\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\bi\u0010hJ\u0019\u0010l\u001a\u00020\u000b2\b\b\u0002\u0010j\u001a\u00020'H\u0001¢\u0006\u0004\bk\u0010PJ\u000f\u0010n\u001a\u00020\u000bH\u0001¢\u0006\u0004\bm\u0010\rJ\u000f\u0010p\u001a\u00020\u000bH\u0001¢\u0006\u0004\bo\u0010\rJ\u000f\u0010r\u001a\u00020'H\u0001¢\u0006\u0004\bq\u0010,J\u000f\u0010t\u001a\u00020'H\u0001¢\u0006\u0004\bs\u0010,J\u000f\u0010v\u001a\u00020'H\u0001¢\u0006\u0004\bu\u0010,J\u000f\u0010x\u001a\u00020\u000bH\u0001¢\u0006\u0004\bw\u0010\rJN\u0010\u0086\u0001\u001a\u00020\u000b2\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{2\u0006\u0010~\u001a\u00020}2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0085\u0001\u001a\u00020\u001c¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001c\u0010\u008c\u0001\u001a\u00020\u000b2\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008d\u0001\u001a\u00020\u000b¢\u0006\u0005\b\u008d\u0001\u0010\rJ\u0011\u0010\u008f\u0001\u001a\u00030\u008e\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001b\u0010\u0092\u0001\u001a\u00020\u000b2\u0007\u0010\u0091\u0001\u001a\u00020#H\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001c\u0010\u0098\u0001\u001a\u00020\u000b2\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u000f\u0010\u0099\u0001\u001a\u00020\u000b¢\u0006\u0005\b\u0099\u0001\u0010\rR\u0018\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009c\u0001R\u0019\u0010\u009e\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0019\u0010 \u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u009f\u0001R+\u0010§\u0001\u001a\r ¢\u0001*\u0005\u0018\u00010¡\u00010¡\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R'\u0010¨\u0001\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0005\bª\u0001\u0010,\"\u0005\b«\u0001\u0010PR\u0017\u0010z\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bz\u0010¬\u0001R\u0017\u0010|\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b|\u0010\u00ad\u0001R'\u0010³\u0001\u001a\u00020\u000e8FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\b®\u0001\u0010¯\u0001\u0012\u0005\b²\u0001\u0010\r\u001a\u0006\b°\u0001\u0010±\u0001R \u0010¶\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b´\u0001\u0010¯\u0001\u001a\u0006\bµ\u0001\u0010±\u0001R!\u0010»\u0001\u001a\u00030·\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0001\u0010¯\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R \u0010¾\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¼\u0001\u0010¯\u0001\u001a\u0006\b½\u0001\u0010±\u0001R \u0010Á\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¿\u0001\u0010¯\u0001\u001a\u0006\bÀ\u0001\u0010±\u0001R \u0010Ä\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0001\u0010¯\u0001\u001a\u0006\bÃ\u0001\u0010±\u0001R \u0010Ç\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÅ\u0001\u0010¯\u0001\u001a\u0006\bÆ\u0001\u0010±\u0001R \u0010Ê\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÈ\u0001\u0010¯\u0001\u001a\u0006\bÉ\u0001\u0010±\u0001R\u001c\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R'\u0010Ñ\u0001\u001a\u00020\u000e8FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\bÎ\u0001\u0010¯\u0001\u0012\u0005\bÐ\u0001\u0010\r\u001a\u0006\bÏ\u0001\u0010±\u0001R!\u0010Ö\u0001\u001a\u00030Ò\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÓ\u0001\u0010¯\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001R!\u0010Û\u0001\u001a\u00030×\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bØ\u0001\u0010¯\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001R!\u0010à\u0001\u001a\u00030Ü\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÝ\u0001\u0010¯\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R!\u0010å\u0001\u001a\u00030á\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bâ\u0001\u0010¯\u0001\u001a\u0006\bã\u0001\u0010ä\u0001R(\u0010ë\u0001\u001a\u00030æ\u00018FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\bç\u0001\u0010¯\u0001\u0012\u0005\bê\u0001\u0010\r\u001a\u0006\bè\u0001\u0010é\u0001R!\u0010ð\u0001\u001a\u00030ì\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bí\u0001\u0010¯\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R(\u0010ö\u0001\u001a\u00030ñ\u00018FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\bò\u0001\u0010¯\u0001\u0012\u0005\bõ\u0001\u0010\r\u001a\u0006\bó\u0001\u0010ô\u0001R \u0010ù\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b÷\u0001\u0010¯\u0001\u001a\u0006\bø\u0001\u0010±\u0001R \u0010ü\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bú\u0001\u0010¯\u0001\u001a\u0006\bû\u0001\u0010±\u0001R!\u0010\u0081\u0002\u001a\u00030ý\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bþ\u0001\u0010¯\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002R'\u0010\u0085\u0002\u001a\u00020\u000e8FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\b\u0082\u0002\u0010¯\u0001\u0012\u0005\b\u0084\u0002\u0010\r\u001a\u0006\b\u0083\u0002\u0010±\u0001R'\u0010\u0089\u0002\u001a\u00020\u000e8FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\b\u0086\u0002\u0010¯\u0001\u0012\u0005\b\u0088\u0002\u0010\r\u001a\u0006\b\u0087\u0002\u0010±\u0001R\u0019\u0010\u008a\u0002\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u009f\u0001R5\u0010\u0093\u0002\u001a\u00030\u008b\u00022\b\u0010\u008c\u0002\u001a\u00030\u008b\u00028B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\b\u008d\u0002\u0010\u008e\u0002\u001a\u0006\b\u008f\u0002\u0010\u0090\u0002\"\u0006\b\u0091\u0002\u0010\u0092\u0002R5\u0010\u0097\u0002\u001a\u00030\u008b\u00022\b\u0010\u008c\u0002\u001a\u00030\u008b\u00028B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\b\u0094\u0002\u0010\u008e\u0002\u001a\u0006\b\u0095\u0002\u0010\u0090\u0002\"\u0006\b\u0096\u0002\u0010\u0092\u0002R\u001c\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u008b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u001c\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u008b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u0099\u0002R\u0018\u0010\u009c\u0002\u001a\u00030\u009b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R.\u0010\u009e\u0002\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0006\b\u009e\u0002\u0010\u009f\u0001\u0012\u0005\b¡\u0002\u0010\r\u001a\u0005\b\u009f\u0002\u00101\"\u0005\b \u0002\u0010UR\u0017\u0010~\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b~\u0010¢\u0002R\u0019\u0010\u0080\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010£\u0002R\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010¤\u0002R\u001a\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010¥\u0002R \u0010¨\u0002\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0002\u0010¯\u0001\u001a\u0006\b§\u0002\u0010±\u0001R \u0010«\u0002\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0002\u0010¯\u0001\u001a\u0006\bª\u0002\u0010±\u0001R2\u0010\u0085\u0001\u001a\u00020\u001c2\u0007\u0010\u008c\u0002\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b¬\u0002\u0010\u008e\u0002\u001a\u0006\b\u00ad\u0002\u0010®\u0002\"\u0005\b¯\u0002\u00104R\u0018\u0010±\u0002\u001a\u00030°\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010²\u0002R\u0018\u0010´\u0002\u001a\u00030³\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002R\u001a\u0010·\u0002\u001a\u00030¶\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0002\u0010¸\u0002R0\u0010¾\u0002\u001a\u0005\u0018\u00010Ë\u00012\n\u0010¹\u0002\u001a\u0005\u0018\u00010Ë\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bº\u0002\u0010»\u0002\"\u0006\b¼\u0002\u0010½\u0002¨\u0006É\u0002²\u0006\u0010\u0010À\u0002\u001a\u0005\u0018\u00010¿\u00028\nX\u008a\u0084\u0002²\u0006\r\u0010Á\u0002\u001a\u00020'8\nX\u008a\u0084\u0002²\u0006\u000e\u0010Ã\u0002\u001a\u00030Â\u00028\nX\u008a\u0084\u0002²\u0006\u0010\u0010À\u0002\u001a\u0005\u0018\u00010¿\u00028\nX\u008a\u0084\u0002²\u0006\u000f\u0010Ä\u0002\u001a\u00020'8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010Æ\u0002\u001a\u00030Å\u00028\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010È\u0002\u001a\u00030Ç\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/HotelDetailView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "toolbarHeightOffset", "()F", "", "setUpTripsCoachMark", "()V", "Landroidx/compose/ui/platform/ComposeView;", "shareBanner", "Lkotlin/Function0;", "content", "launchShareBanner", "(Landroidx/compose/ui/platform/ComposeView;Lkotlin/jvm/functions/Function2;)V", "setUpBottomSheet", "Luz2/d;", "Lvb2/k1;", "queryResult", "showPriceAlertsBottomSheet", "(Luz2/d;)V", "Lp43/c;", "stepIndicatorData", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "vm", "addStepIndicator", "(Lp43/c;Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "refreshBanners", "Landroid/content/Intent;", CancelUrlParams.intent, "", "roomCode", "", "currentDepth", "", "fromRoomDetails", "addGalleryExtrasAndStart", "(Landroid/content/Intent;Ljava/lang/String;IZ)V", "shouldShowResortView", "()Z", "hideResortAndSelectRoom", "getInterceptId", "()Ljava/lang/String;", "getStickyRoomSizeMinusShadow", "()I", "resortAnimation", "setupBottomBar", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "setupSnackbarAboveBottomBar", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$PropertySharedUiPublish;", "data", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "spacerUpdater", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "hotelId", "loyaltyEnabled", "showBottomBar", "(Lkotlin/Pair;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;Lma/w0;Ljava/lang/String;Z)V", "setupToolbarLayout", "setupDummyBackgroundView", "setupProductCarousel", "Lvj0/d;", "propertyId", "Lkotlin/Function1;", "Lgm2/b;", "callback", "SubscribeMainGallerySeeAllReviewButtonCLickSignal", "(Lvj0/d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "subscribeToSignals", "show", "toggleStandoutStaysRibbonVisibility", "(Z)V", "setBottomBarAnimators$hotels_release", "setBottomBarAnimators", "testValue", "testOnlySetBottomContainerHeight$hotels_release", "(I)V", "testOnlySetBottomContainerHeight", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareBannerParams", "showBannerTopOrBottom", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "getRegionIdAndSetUpSocialShareSheetAction", "setupPriceAlertBottomSheet", "regionId", "shouldShowShareSheet", "setupShareSheetAction", "(Ljava/lang/String;Z)V", "setUpAddCollectionContainer$hotels_release", "setUpAddCollectionContainer", "onDestroy", "resetViews", "refresh", "startIndex", "openGalleryGrid", "(Ljava/lang/String;IZ)V", "openFullscreenGallery", "animate", "scrollToRoom$hotels_release", "scrollToRoom", "scrollToRoomHeading$hotels_release", "scrollToRoomHeading", "setFullWidthButtonVisibilities$hotels_release", "setFullWidthButtonVisibilities", "areRoomsVisible$hotels_release", "areRoomsVisible", "areABsRoomsVisible$hotels_release", "areABsRoomsVisible", "isAboutThisPropertyVisible$hotels_release", "isAboutThisPropertyVisible", "shouldTriggerDUETSurvey$hotels_release", "shouldTriggerDUETSurvey", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "toolbarDuetSurveyImpl", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtrics", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "viewmodel", "setUp", "(Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/survey/QualtricsSurvey;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "Llf2/b;", "action", "handleBottomBarExternalLaunch$hotels_release", "(Llf2/b;)V", "handleBottomBarExternalLaunch", "setToolbarSubscriptions", "Landroid/view/ViewGroup;", "getSnackbarAnchorView", "()Landroid/view/ViewGroup;", "launchUrl", "launchDeepLinkWebViewActivity", "(Ljava/lang/String;)V", "Lnd3/x;", "toolbarType", "updateDummyViewBackground$hotels_release", "(Lnd3/x;)V", "updateDummyViewBackground", "setPriceAlertsToasts", "", "animationDuration", "J", "selectRoomAnimation", "resortViewHeight", "I", "bottomButtonContainerHeight", "Landroid/graphics/Point;", "kotlin.jvm.PlatformType", "screenSize$delegate", "Lkotlin/Lazy;", "getScreenSize", "()Landroid/graphics/Point;", "screenSize", "duetSurveyTriggered", "Z", "getDuetSurveyTriggered$hotels_release", "setDuetSurveyTriggered$hotels_release", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "pdpToolbarComposeView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getPdpToolbarComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "getPdpToolbarComposeView$annotations", "pdpToolbarComposeView", "pdpTripsCoachMarkComposeView$delegate", "getPdpTripsCoachMarkComposeView", "pdpTripsCoachMarkComposeView", "Landroid/view/View;", "dummyBackgroundView$delegate", "getDummyBackgroundView", "()Landroid/view/View;", "dummyBackgroundView", "egShareSheet$delegate", "getEgShareSheet", "egShareSheet", "descriptiveBottomSheet$delegate", "getDescriptiveBottomSheet", "descriptiveBottomSheet", "shareSheetAction$delegate", "getShareSheetAction", "shareSheetAction", "priceAlertSheet$delegate", "getPriceAlertSheet", "priceAlertSheet", "addCollectionContainer$delegate", "getAddCollectionContainer", "addCollectionContainer", "Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsLodgingToolbar;", "_hotelDetailsLodgingToolbar", "Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsLodgingToolbar;", "productCarousel$delegate", "getProductCarousel", "getProductCarousel$annotations", "productCarousel", "Lcom/expedia/android/design/component/UDSFloatingLoader;", "hotelDetailsLoader$delegate", "getHotelDetailsLoader", "()Lcom/expedia/android/design/component/UDSFloatingLoader;", "hotelDetailsLoader", "Landroid/widget/LinearLayout;", "travelBannersParentLayout$delegate", "getTravelBannersParentLayout", "()Landroid/widget/LinearLayout;", "travelBannersParentLayout", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", "prohibitionMessagingView$delegate", "getProhibitionMessagingView", "()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", "prohibitionMessagingView", "Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", "galleryView$delegate", "getGalleryView", "()Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", "galleryView", "Lcom/expedia/hotels/infosite/details/content/HotelDetailContentView;", "contentView$delegate", "getContentView", "()Lcom/expedia/hotels/infosite/details/content/HotelDetailContentView;", "getContentView$annotations", "contentView", "Lcom/expedia/hotels/infosite/details/resortfee/ResortFeeWidget;", "resortFeeWidget$delegate", "getResortFeeWidget", "()Lcom/expedia/hotels/infosite/details/resortfee/ResortFeeWidget;", "resortFeeWidget", "Landroid/widget/ScrollView;", "detailContainer$delegate", "getDetailContainer", "()Landroid/widget/ScrollView;", "getDetailContainer$annotations", "detailContainer", "snackbarAboveBottomBarComposeView$delegate", "getSnackbarAboveBottomBarComposeView", "snackbarAboveBottomBarComposeView", "bottomPriceBarComposeView$delegate", "getBottomPriceBarComposeView", "bottomPriceBarComposeView", "Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", "stepIndicator$delegate", "getStepIndicator", "()Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", "stepIndicator", "shareBannerTop$delegate", "getShareBannerTop", "getShareBannerTop$annotations", "shareBannerTop", "shareBannerBottom$delegate", "getShareBannerBottom", "getShareBannerBottom$annotations", "shareBannerBottom", "statusBarHeight", "Landroid/animation/ObjectAnimator;", "<set-?>", "resortInAnimator$delegate", "Lkotlin/properties/ReadWriteProperty;", "getResortInAnimator", "()Landroid/animation/ObjectAnimator;", "setResortInAnimator", "(Landroid/animation/ObjectAnimator;)V", "resortInAnimator", "resortOutAnimator$delegate", "getResortOutAnimator", "setResortOutAnimator", "resortOutAnimator", "bottomButtonInAnimator", "Landroid/animation/ObjectAnimator;", "bottomButtonOutAnimator", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "deepestImageScrollDepth", "getDeepestImageScrollDepth", "setDeepestImageScrollDepth", "getDeepestImageScrollDepth$annotations", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "hotelDetailSignalsComposeView$delegate", "getHotelDetailSignalsComposeView", "hotelDetailSignalsComposeView", "standoutStaysRibbon$delegate", "getStandoutStaysRibbon", "standoutStaysRibbon", "viewmodel$delegate", "getViewmodel", "()Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "setViewmodel", "Landroid/view/View$OnScrollChangeListener;", "scrollListener", "Landroid/view/View$OnScrollChangeListener;", "Landroidx/compose/material/h3;", "snackbarAboveBottomBarState", "Landroidx/compose/material/h3;", "Lxv3/o0;", "snackbarScope", "Lxv3/o0;", "value", "getHotelDetailsLodgingToolbar", "()Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsLodgingToolbar;", "setHotelDetailsLodgingToolbar", "(Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsLodgingToolbar;)V", "hotelDetailsLodgingToolbar", "Lcom/expedia/bookings/data/hotels/Hotel;", "selectedHotel", "showShareSheet", "Lbc2/d;", "statusBarUiState", "showDialog", "Landroidx/compose/ui/Modifier;", "saveModifier", "Ll2/h;", "sheetHeight", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailView extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "pdpToolbarComposeView", "getPdpToolbarComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "pdpTripsCoachMarkComposeView", "getPdpTripsCoachMarkComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "dummyBackgroundView", "getDummyBackgroundView()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "egShareSheet", "getEgShareSheet()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "descriptiveBottomSheet", "getDescriptiveBottomSheet()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "shareSheetAction", "getShareSheetAction()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "priceAlertSheet", "getPriceAlertSheet()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "addCollectionContainer", "getAddCollectionContainer()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "productCarousel", "getProductCarousel()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "hotelDetailsLoader", "getHotelDetailsLoader()Lcom/expedia/android/design/component/UDSFloatingLoader;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "travelBannersParentLayout", "getTravelBannersParentLayout()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "prohibitionMessagingView", "getProhibitionMessagingView()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupport;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "galleryView", "getGalleryView()Lcom/expedia/hotels/infosite/gallery/content/HotelDetailGalleryView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "contentView", "getContentView()Lcom/expedia/hotels/infosite/details/content/HotelDetailContentView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "resortFeeWidget", "getResortFeeWidget()Lcom/expedia/hotels/infosite/details/resortfee/ResortFeeWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "detailContainer", "getDetailContainer()Landroid/widget/ScrollView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "snackbarAboveBottomBarComposeView", "getSnackbarAboveBottomBarComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "bottomPriceBarComposeView", "getBottomPriceBarComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "stepIndicator", "getStepIndicator()Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "shareBannerTop", "getShareBannerTop()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "shareBannerBottom", "getShareBannerBottom()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(HotelDetailView.class, "resortInAnimator", "getResortInAnimator()Landroid/animation/ObjectAnimator;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(HotelDetailView.class, "resortOutAnimator", "getResortOutAnimator()Landroid/animation/ObjectAnimator;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "hotelDetailSignalsComposeView", "getHotelDetailSignalsComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailView.class, "standoutStaysRibbon", "getStandoutStaysRibbon()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(HotelDetailView.class, "viewmodel", "getViewmodel()Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", 0))};
    public static final int $stable = 8;
    private HotelDetailsLodgingToolbar _hotelDetailsLodgingToolbar;

    /* renamed from: addCollectionContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty addCollectionContainer;
    private final long animationDuration;
    private int bottomButtonContainerHeight;
    private ObjectAnimator bottomButtonInAnimator;
    private ObjectAnimator bottomButtonOutAnimator;

    /* renamed from: bottomPriceBarComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bottomPriceBarComposeView;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: contentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty contentView;
    private int deepestImageScrollDepth;

    /* renamed from: descriptiveBottomSheet$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty descriptiveBottomSheet;

    /* renamed from: detailContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty detailContainer;
    private boolean duetSurveyTriggered;

    /* renamed from: dummyBackgroundView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dummyBackgroundView;

    /* renamed from: egShareSheet$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty egShareSheet;

    /* renamed from: galleryView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty galleryView;

    /* renamed from: hotelDetailSignalsComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelDetailSignalsComposeView;

    /* renamed from: hotelDetailsLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelDetailsLoader;
    private HotelLauncher hotelLauncher;

    /* renamed from: pdpToolbarComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pdpToolbarComposeView;

    /* renamed from: pdpTripsCoachMarkComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pdpTripsCoachMarkComposeView;

    /* renamed from: priceAlertSheet$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceAlertSheet;

    /* renamed from: productCarousel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty productCarousel;

    /* renamed from: prohibitionMessagingView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty prohibitionMessagingView;
    private QualtricsSurvey qualtrics;

    /* renamed from: resortFeeWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty resortFeeWidget;

    /* renamed from: resortInAnimator$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty resortInAnimator;

    /* renamed from: resortOutAnimator$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty resortOutAnimator;
    private int resortViewHeight;

    /* renamed from: screenSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy screenSize;

    @NotNull
    private final View.OnScrollChangeListener scrollListener;
    private final long selectRoomAnimation;

    /* renamed from: shareBannerBottom$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty shareBannerBottom;

    /* renamed from: shareBannerTop$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty shareBannerTop;

    /* renamed from: shareSheetAction$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty shareSheetAction;

    /* renamed from: snackbarAboveBottomBarComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty snackbarAboveBottomBarComposeView;

    @NotNull
    private final C2749h3 snackbarAboveBottomBarState;
    private InterfaceC84103o0 snackbarScope;

    /* renamed from: standoutStaysRibbon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty standoutStaysRibbon;
    private int statusBarHeight;

    /* renamed from: stepIndicator$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stepIndicator;
    private TnLEvaluator tnLEvaluator;
    private ToolbarDuetSurveyImpl toolbarDuetSurveyImpl;

    /* renamed from: travelBannersParentLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelBannersParentLayout;
    private TripsViewDataHandler tripsViewDataHandler;
    private UserState userState;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    /* compiled from: HotelDetailView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.HotelDetailView$launchShareBanner$1", m123675f = "HotelDetailView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$launchShareBanner$1 */
    public static final class C152371 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> $content;
        final /* synthetic */ ComposeView $shareBanner;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C152371(ComposeView composeView, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Continuation<? super C152371> continuation) {
            super(2, continuation);
            this.$shareBanner = composeView;
            this.$content = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C152371(this.$shareBanner, this.$content, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.$shareBanner.setContent(this.$content);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C152371) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HotelDetailView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.HotelDetailView$setPriceAlertsToasts$1", m123675f = "HotelDetailView.kt", m123676l = {1298}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$setPriceAlertsToasts$1 */
    public static final class C152381 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C152381(Continuation<? super C152381> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HotelDetailView.this.new C152381(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<StringResInt> interfaceC5625s0Mo249436R0 = HotelDetailView.this.getViewmodel().getLodgingPriceAlertsViewModel().mo249436R0();
                final HotelDetailView hotelDetailView = HotelDetailView.this;
                InterfaceC5606j<? super StringResInt> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setPriceAlertsToasts.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((StringResInt) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(StringResInt stringResInt, Continuation<? super Unit> continuation) {
                        if (stringResInt != null) {
                            HotelDetailView hotelDetailView2 = hotelDetailView;
                            hotelDetailView2.getViewmodel().getShowSnackbarAboveBottomBar().onNext(hotelDetailView2.getContext().getString(stringResInt.getValue()));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0Mo249436R0.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C152381) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HotelDetailView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.HotelDetailView$setupPriceAlertBottomSheet$1", m123675f = "HotelDetailView.kt", m123676l = {583}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$setupPriceAlertBottomSheet$1 */
    public static final class C152451 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C152451(Continuation<? super C152451> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HotelDetailView.this.new C152451(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC76863d<LodgingPriceAlertsState>> interfaceC5625s0Mo249442v2 = HotelDetailView.this.getViewmodel().getLodgingPriceAlertsViewModel().mo249442v2();
                final HotelDetailView hotelDetailView = HotelDetailView.this;
                InterfaceC5606j<? super AbstractC76863d<LodgingPriceAlertsState>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setupPriceAlertBottomSheet.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AbstractC76863d<LodgingPriceAlertsState>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AbstractC76863d<LodgingPriceAlertsState> abstractC76863d, Continuation<? super Unit> continuation) {
                        hotelDetailView.showPriceAlertsBottomSheet(abstractC76863d);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0Mo249442v2.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C152451) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailView(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.animationDuration = 200L;
        this.selectRoomAnimation = 300L;
        this.screenSize = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.details.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10637Ui.getScreenSize(context);
            }
        });
        this.pdpToolbarComposeView = KotterKnifeKt.bindView(this, C15181R.id.pdp_compose_toolbar);
        this.pdpTripsCoachMarkComposeView = KotterKnifeKt.bindView(this, C15181R.id.pdp_compose_trips_coachmark);
        this.dummyBackgroundView = KotterKnifeKt.bindView(this, C15181R.id.dummy_background_view);
        this.egShareSheet = KotterKnifeKt.bindView(this, C15181R.id.share_sheet);
        this.descriptiveBottomSheet = KotterKnifeKt.bindView(this, C15181R.id.descriptive_sheet);
        this.shareSheetAction = KotterKnifeKt.bindView(this, C15181R.id.share_sheet_action);
        this.priceAlertSheet = KotterKnifeKt.bindView(this, C15181R.id.price_alert_sheet);
        this.addCollectionContainer = KotterKnifeKt.bindView(this, C15181R.id.add_collection_container);
        this.productCarousel = KotterKnifeKt.bindView(this, C15181R.id.product_carousel);
        this.hotelDetailsLoader = KotterKnifeKt.bindView(this, C15181R.id.hotel_details_progress_view);
        this.travelBannersParentLayout = KotterKnifeKt.bindView(this, C15181R.id.detail_travel_advisory_container);
        this.prohibitionMessagingView = KotterKnifeKt.bindView(this, C15181R.id.detail_hawaii_messaging_banner);
        this.galleryView = KotterKnifeKt.bindView(this, C15181R.id.detail_hotel_gallery);
        this.contentView = KotterKnifeKt.bindView(this, C15181R.id.hotel_detail_content_view);
        this.resortFeeWidget = KotterKnifeKt.bindView(this, C15181R.id.resort_fee_widget);
        this.detailContainer = KotterKnifeKt.bindView(this, C15181R.id.detail_container);
        this.snackbarAboveBottomBarComposeView = KotterKnifeKt.bindView(this, C15181R.id.snackbar_above_bottom_bar_compose_view);
        this.bottomPriceBarComposeView = KotterKnifeKt.bindView(this, C15181R.id.bottom_price_bar_compose_view);
        this.stepIndicator = KotterKnifeKt.bindView(this, C15181R.id.pHISStepIndicator);
        this.shareBannerTop = KotterKnifeKt.bindView(this, C15181R.id.share_banner_container_pdp_top);
        this.shareBannerBottom = KotterKnifeKt.bindView(this, C15181R.id.share_banner_container_pdp_bottom);
        Delegates delegates = Delegates.f160366a;
        this.resortInAnimator = delegates.m123904a();
        this.resortOutAnimator = delegates.m123904a();
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this.deepestImageScrollDepth = Integer.MIN_VALUE;
        this.hotelDetailSignalsComposeView = KotterKnifeKt.bindView(this, C15181R.id.hotel_detail_signals_compose_view);
        this.standoutStaysRibbon = KotterKnifeKt.bindView(this, C15181R.id.standout_stays_ribbon);
        this.viewmodel = new NotNullObservableProperty<BaseHotelDetailViewModel>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(BaseHotelDetailViewModel newValue) {
                HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar;
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final BaseHotelDetailViewModel baseHotelDetailViewModel = newValue;
                C78332b<Unit> signInSubject = baseHotelDetailViewModel.getSignInSubject();
                final HotelDetailView hotelDetailView = this.this$0;
                final Context context2 = context;
                InterfaceC83962c interfaceC83962cSubscribe = signInSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        HotelLauncher hotelLauncher = hotelDetailView.hotelLauncher;
                        if (hotelLauncher == null) {
                            Intrinsics.m123828w("hotelLauncher");
                            hotelLauncher = null;
                        }
                        HotelLauncher.DefaultImpls.showAccountSignIn$default(hotelLauncher, context2, null, 2, null);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.compositeDisposable);
                C78332b<Unit> signUpSubject = baseHotelDetailViewModel.getSignUpSubject();
                final HotelDetailView hotelDetailView2 = this.this$0;
                final Context context3 = context;
                InterfaceC83962c interfaceC83962cSubscribe2 = signUpSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        HotelLauncher hotelLauncher = hotelDetailView2.hotelLauncher;
                        if (hotelLauncher == null) {
                            Intrinsics.m123828w("hotelLauncher");
                            hotelLauncher = null;
                        }
                        hotelLauncher.showCreateAccount(context3);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.compositeDisposable);
                HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = this.this$0.getHotelDetailsLodgingToolbar();
                Intrinsics.m123812g(hotelDetailsLodgingToolbar2);
                hotelDetailsLodgingToolbar2.setViewmodel(baseHotelDetailViewModel.getHotelInfoToolbarViewModel());
                HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar3 = this.this$0.getHotelDetailsLodgingToolbar();
                Intrinsics.m123812g(hotelDetailsLodgingToolbar3);
                if (hotelDetailsLodgingToolbar3.getViewmodel().affiliateToolbarEnabled()) {
                    HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar4 = this.this$0.getHotelDetailsLodgingToolbar();
                    Intrinsics.m123812g(hotelDetailsLodgingToolbar4);
                    ComposeView composeView = hotelDetailsLodgingToolbar4.getComposeView();
                    if (composeView != null) {
                        ViewGroup.LayoutParams layoutParams = composeView.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        }
                        ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) layoutParams;
                        ((ViewGroup.MarginLayoutParams) c3708b).height = -2;
                        composeView.setLayoutParams(c3708b);
                    }
                }
                HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar5 = this.this$0.getHotelDetailsLodgingToolbar();
                Intrinsics.m123812g(hotelDetailsLodgingToolbar5);
                hotelDetailsLodgingToolbar5.setGrowthViewModel(this.this$0.getViewmodel().getGrowthViewModel());
                this.this$0.getResortFeeWidget().getFeeDescriptionText().setText(baseHotelDetailViewModel.getResortFeeText());
                this.this$0.getResortFeeWidget().getFeesIncludedNotIncluded().setVisibility(baseHotelDetailViewModel.showFeesIncludedNotIncluded() ? 0 : 8);
                this.this$0.getResortFeeWidget().getFeeType().setVisibility(baseHotelDetailViewModel.showFeeType() ? 0 : 8);
                this.this$0.getResortFeeWidget().getFeeType().setText(baseHotelDetailViewModel.getFeeTypeText());
                InterfaceC83962c interfaceC83962cSubscribe3 = baseHotelDetailViewModel.getHotelSelectedObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Hotel hotel) {
                        baseHotelDetailViewModel.getHotelInfoToolbarViewModel().getTitleObservable().onNext(hotel.getLocalizedName());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.compositeDisposable);
                C78332b<ArrayList<HotelMedia>> galleryObservable = baseHotelDetailViewModel.getGalleryObservable();
                final HotelDetailView hotelDetailView3 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe4 = galleryObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ArrayList<HotelMedia> arrayList) {
                        hotelDetailView3.getGalleryView().setGalleryItems(new ArrayList<>(arrayList), true);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.this$0.compositeDisposable);
                AbstractC78335e<ImageDownloadStatus> imageDownloadStatusSubject = this.this$0.getGalleryView().getImageDownloadStatusSubject();
                final HotelDetailView hotelDetailView4 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe5 = imageDownloadStatusSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ImageDownloadStatus it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        hotelDetailView4.getViewmodel().trackImageLoadLatency(it);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.this$0.compositeDisposable);
                C78332b<Unit> scrollToRoom = baseHotelDetailViewModel.getScrollToRoom();
                final HotelDetailView hotelDetailView5 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe6 = scrollToRoom.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        hotelDetailView5.scrollToRoom$hotels_release(true);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, this.this$0.compositeDisposable);
                C78332b<Unit> scrollToRoomHeading = baseHotelDetailViewModel.getScrollToRoomHeading();
                final HotelDetailView hotelDetailView6 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe7 = scrollToRoomHeading.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        hotelDetailView6.scrollToRoomHeading$hotels_release();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe7, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe7, this.this$0.compositeDisposable);
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeText(baseHotelDetailViewModel.getHotelResortFeeObservable(), this.this$0.getResortFeeWidget().getResortFeeText()), this.this$0.compositeDisposable);
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeText(baseHotelDetailViewModel.getHotelResortFeeIncludedTextObservable(), this.this$0.getResortFeeWidget().getFeesIncludedNotIncluded()), this.this$0.compositeDisposable);
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(baseHotelDetailViewModel.getHotelResortFeeIconVisibilityStream(), this.this$0.getResortFeeWidget().getFeeIcon()), this.this$0.compositeDisposable);
                AbstractC80849q<Boolean> payByPhoneContainerVisibility = baseHotelDetailViewModel.getPayByPhoneContainerVisibility();
                final HotelDetailView hotelDetailView7 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe8 = payByPhoneContainerVisibility.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$9
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        hotelDetailView7.getContentView().updateSpacer(hotelDetailView7.getStickyRoomSizeMinusShadow());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe8, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe8, this.this$0.compositeDisposable);
                this.this$0.getResortFeeWidget().setOnClickListener(null);
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getResortFeeWidget().getFeeIcon(), baseHotelDetailViewModel.getResortFeeContainerClickObserver());
                this.this$0.getContentView().setViewModel(baseHotelDetailViewModel);
                this.this$0.getRegionIdAndSetUpSocialShareSheetAction(baseHotelDetailViewModel);
                this.this$0.setUpBottomSheet();
                this.this$0.setUpAddCollectionContainer$hotels_release();
                this.this$0.setUpTripsCoachMark();
                this.this$0.getContentView().setPadding(0, this.this$0.getViewmodel().isAppShellFeatureGateEnabled() ? this.this$0.getResources().getDimensionPixelSize(C18515R.dimen.standard__spacing__section_medium) : this.this$0.getResources().getDimensionPixelSize(C18515R.dimen.spacing__3x), 0, 0);
                if (baseHotelDetailViewModel.getShouldShowShareIcon() && !baseHotelDetailViewModel.getIsPreBundlePackage() && (hotelDetailsLodgingToolbar = this.this$0.getHotelDetailsLodgingToolbar()) != null) {
                    hotelDetailsLodgingToolbar.addShareButtonToToolbar(baseHotelDetailViewModel.showHotelFavoriteIcon(), baseHotelDetailViewModel.getIsPackage(), baseHotelDetailViewModel.getShouldUseSocialShareButton());
                }
                C78331a<HotelOffersResponse> hotelOffersSubject = baseHotelDetailViewModel.getHotelOffersSubject();
                final HotelDetailView hotelDetailView8 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe9 = hotelOffersSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(HotelOffersResponse hotelOffersResponse) {
                        hotelDetailView8.getContentView().getRoomContainer().setVisibility(baseHotelDetailViewModel.shouldShowRoomContainer() ? 0 : 8);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe9, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe9, this.this$0.compositeDisposable);
                AbstractC80849q abstractC80849qZip = AbstractC80849q.zip(baseHotelDetailViewModel.getStepIndicatorDataObservable(), baseHotelDetailViewModel.getHotelOffersSubject(), new InterfaceC88513c() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$11
                    @Override // zs3.InterfaceC88513c
                    public final StepIndicatorData apply(StepIndicatorData stepIndicatorData, HotelOffersResponse hotelOffersResponse) {
                        return stepIndicatorData;
                    }
                });
                final HotelDetailView hotelDetailView9 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe10 = abstractC80849qZip.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(StepIndicatorData stepIndicatorData) {
                        HotelDetailView hotelDetailView10 = hotelDetailView9;
                        Intrinsics.m123812g(stepIndicatorData);
                        hotelDetailView10.addStepIndicator(stepIndicatorData, baseHotelDetailViewModel);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe10, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe10, this.this$0.compositeDisposable);
                AbstractC80849q<EnumC54975x> detailsToolbarType = baseHotelDetailViewModel.getDetailsToolbarType();
                final HotelDetailView hotelDetailView10 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe11 = detailsToolbarType.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$13
                    @Override // zs3.InterfaceC88517g
                    public final void accept(EnumC54975x it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar6 = hotelDetailView10.getHotelDetailsLodgingToolbar();
                        if (hotelDetailsLodgingToolbar6 != null) {
                            hotelDetailsLodgingToolbar6.updateToolbarType(it, baseHotelDetailViewModel.getCheckInDate(), baseHotelDetailViewModel.getCheckOutDate());
                        }
                        hotelDetailView10.updateDummyViewBackground$hotels_release(it);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe11, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe11, this.this$0.compositeDisposable);
                AbstractC80849q<Hotel> abstractC80849qTake = baseHotelDetailViewModel.getHotelSelectedObservable().take(1L);
                final HotelDetailView hotelDetailView11 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe12 = abstractC80849qTake.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$14
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Hotel hotel) {
                        hotelDetailView11.setToolbarSubscriptions();
                        hotelDetailView11.setupToolbarLayout();
                        hotelDetailView11.setupDummyBackgroundView();
                        hotelDetailView11.setupProductCarousel(baseHotelDetailViewModel);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe12, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe12, this.this$0.compositeDisposable);
                AbstractC80849q<Unit> fullScreenGalleryObservable = baseHotelDetailViewModel.getFullScreenGalleryObservable();
                final HotelDetailView hotelDetailView12 = this.this$0;
                final Context context4 = context;
                InterfaceC83962c interfaceC83962cSubscribe13 = fullScreenGalleryObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$15
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        HotelLauncher hotelLauncher = hotelDetailView12.hotelLauncher;
                        if (hotelLauncher == null) {
                            Intrinsics.m123828w("hotelLauncher");
                            hotelLauncher = null;
                        }
                        hotelLauncher.openFullScreenGallery(context4);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe13, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe13, this.this$0.compositeDisposable);
                C78332b<TripsViewData> tripSaveItemSnackbarObservable = baseHotelDetailViewModel.getTripSaveItemSnackbarObservable();
                final HotelDetailView hotelDetailView13 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe14 = tripSaveItemSnackbarObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$16
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TripsViewData tripsViewData) {
                        View rootView = hotelDetailView13.getRootView();
                        if (rootView != null) {
                            HotelDetailView hotelDetailView14 = hotelDetailView13;
                            TripsViewDataHandler tripsViewDataHandler = hotelDetailView14.tripsViewDataHandler;
                            if (tripsViewDataHandler == null) {
                                Intrinsics.m123828w("tripsViewDataHandler");
                                tripsViewDataHandler = null;
                            }
                            Intrinsics.m123812g(tripsViewData);
                            tripsViewDataHandler.handle(rootView, hotelDetailView14.getSnackbarAnchorView(), tripsViewData);
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe14, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe14, this.this$0.compositeDisposable);
                if (baseHotelDetailViewModel.getHotelPDPBannerHelper().isEnableScreenshotSharingHotelDetails() || baseHotelDetailViewModel.getHotelPDPBannerHelper().isEnableScreenShotSharingBannerPDP()) {
                    baseHotelDetailViewModel.startDetectingScreenshot(context);
                    C84086k.m264625d(baseHotelDetailViewModel.getCoroutineScope(), null, null, new HotelDetailView$viewmodel$2$17(baseHotelDetailViewModel, this.this$0, context, null), 3, null);
                }
                this.this$0.setupSnackbarAboveBottomBar();
                this.this$0.setupBottomBar(baseHotelDetailViewModel);
                this.this$0.setupPriceAlertBottomSheet();
                this.this$0.setPriceAlertsToasts();
                final ComposeView bottomPriceBarComposeView = this.this$0.getBottomPriceBarComposeView();
                ViewTreeObserver viewTreeObserver = bottomPriceBarComposeView.getViewTreeObserver();
                final HotelDetailView hotelDetailView14 = this.this$0;
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel_delegate$lambda$3$$inlined$afterSizeMeasured$1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        if (bottomPriceBarComposeView.getHeight() == 0 || bottomPriceBarComposeView.getWidth() == 0) {
                            return;
                        }
                        bottomPriceBarComposeView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        HotelDetailView hotelDetailView15 = hotelDetailView14;
                        hotelDetailView15.bottomButtonContainerHeight = hotelDetailView15.getBottomPriceBarComposeView().getHeight();
                        hotelDetailView14.setBottomBarAnimators$hotels_release();
                        hotelDetailView14.getContentView().updateSpacer(hotelDetailView14.getStickyRoomSizeMinusShadow());
                    }
                });
                this.this$0.subscribeToSignals();
            }
        };
        this.scrollListener = new View.OnScrollChangeListener() { // from class: com.expedia.hotels.infosite.details.x
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i14, int i15, int i16, int i17) {
                HotelDetailView.scrollListener$lambda$4(this.f52683a, context, view, i14, i15, i16, i17);
            }
        };
        View.inflate(getContext(), C15181R.layout.hotel_detail_view, this);
        this.statusBarHeight = C10637Ui.getStatusBarHeight(getContext());
        InterfaceC83962c interfaceC83962cSubscribe = getGalleryView().getGalleryImageClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelDetailView hotelDetailView = HotelDetailView.this;
                HotelDetailView.openFullscreenGallery$default(hotelDetailView, null, hotelDetailView.getGalleryView().getCurrentIndex(), false, 1, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = getGalleryView().getSeeAllOverlayClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelDetailView hotelDetailView = HotelDetailView.this;
                HotelDetailView.openGalleryGrid$default(hotelDetailView, null, hotelDetailView.getGalleryView().getCurrentIndex(), false, 1, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
        getResortFeeWidget().measure(-1, -2);
        this.resortViewHeight = getResortFeeWidget().getMeasuredHeight();
        setResortInAnimator(ObjectAnimator.ofFloat(getResortFeeWidget(), "translationY", this.resortViewHeight, 0.0f).setDuration(200L));
        setResortOutAnimator(ObjectAnimator.ofFloat(getResortFeeWidget(), "translationY", 0.0f, this.resortViewHeight).setDuration(200L));
        hideResortAndSelectRoom();
        this.snackbarAboveBottomBarState = new C2749h3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SubscribeMainGallerySeeAllReviewButtonCLickSignal(final InterfaceC77835d interfaceC77835d, final String str, final Function1<? super GallerySeeAllReviewsButtonCLickData, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1121322463);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1121322463, i15, -1, "com.expedia.hotels.infosite.details.HotelDetailView.SubscribeMainGallerySeeAllReviewButtonCLickSignal (HotelDetailView.kt:1259)");
            }
            interfaceC3048aMo12172C.mo12271u(239238804);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HotelDetailView.m43665x16b4dc28(function1, (GallerySeeAllReviewsButtonCLickSignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 & WebSocketProtocol.PAYLOAD_SHORT;
            interfaceC3048aMo12172C.mo12197N(-780939221);
            int i17 = i15;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | ((((i17 & 14) ^ 6) > 4 && interfaceC3048aMo12172C.mo12203Q(interfaceC77835d)) || (i17 & 6) == 4) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function12);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                C15233xdb11249c c15233xdb11249c = new C15233xdb11249c(interfaceC77835d, abstractC84089k2M264496c, null, function12, null);
                interfaceC3048aMo12172C.mo12187I(c15233xdb11249c);
                objMo12199O2 = c15233xdb11249c;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(str, (Function2) objMo12199O2, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailView.SubscribeMainGallerySeeAllReviewButtonCLickSignal$lambda$19(this.f52460d, interfaceC77835d, str, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: SubscribeMainGallerySeeAllReviewButtonCLickSignal$lambda$18$lambda$17 */
    public static final Unit m43665x16b4dc28(Function1 function1, GallerySeeAllReviewsButtonCLickSignal mainGalleryData) {
        Intrinsics.checkNotNullParameter(mainGalleryData, "mainGalleryData");
        GallerySeeAllReviewsButtonCLickData payload = mainGalleryData.getPayload();
        if (payload != null) {
            function1.invoke(payload);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscribeMainGallerySeeAllReviewButtonCLickSignal$lambda$19(HotelDetailView hotelDetailView, InterfaceC77835d interfaceC77835d, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelDetailView.SubscribeMainGallerySeeAllReviewButtonCLickSignal(interfaceC77835d, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void addGalleryExtrasAndStart(Intent intent, String roomCode, int currentDepth, boolean fromRoomDetails) {
        Integer numValueOf;
        if (currentDepth > this.deepestImageScrollDepth) {
            this.deepestImageScrollDepth = currentDepth;
            numValueOf = Integer.valueOf(currentDepth);
        } else {
            numValueOf = null;
        }
        Integer num = numValueOf;
        String strM246049e = getViewmodel().getHotelNameObservable().m246049e();
        Intrinsics.m123812g(strM246049e);
        Float fM246049e = getViewmodel().getHotelRatingObservable().m246049e();
        Intrinsics.m123812g(fM246049e);
        intent.putExtra(HotelExtras.GALLERY_CONFIG, new HotelGalleryConfig(strM246049e, fM246049e.floatValue(), roomCode, currentDepth, true));
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z14 = getViewmodel().getHotelOffersResponse().isPackage;
        String hotelId = getViewmodel().getHotelOffersResponse().hotelId;
        Intrinsics.checkNotNullExpressionValue(hotelId, "hotelId");
        intent.putExtra(HotelExtras.GALLERY_ANALYTICS_DATA, new HotelGalleryAnalyticsData(jCurrentTimeMillis, z14, hotelId, num, fromRoomDetails));
        intent.putExtra(Codes.ARG_IS_FROM_PACKAGE, getViewmodel().isPackageHotel());
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        getContext().startActivity(intent, ActivityOptions.makeSceneTransitionAnimation((Activity) context, new Pair[0]).toBundle());
    }

    public static /* synthetic */ void addGalleryExtrasAndStart$default(HotelDetailView hotelDetailView, Intent intent, String str, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            str = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
        }
        hotelDetailView.addGalleryExtrasAndStart(intent, str, i14, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addStepIndicator(StepIndicatorData stepIndicatorData, BaseHotelDetailViewModel vm4) {
        getStepIndicator().setStepIndicatorWidgetVM(vm4.stepIndicatorViewModel(stepIndicatorData));
        getStepIndicator().setVisibility(0);
    }

    private final ComposeView getHotelDetailSignalsComposeView() {
        return (ComposeView) this.hotelDetailSignalsComposeView.getValue(this, $$delegatedProperties[23]);
    }

    private final String getInterceptId() {
        return getViewmodel().isBrandHCOM() ? Constants.SURVEY_INTERCEPT_ID_PDP_HCOM : getViewmodel().isVrBrand() ? Constants.SURVEY_INTERCEPT_ID_PDP_VRBO : Constants.SURVEY_INTERCEPT_ID_PDP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResortFeeWidget getResortFeeWidget() {
        return (ResortFeeWidget) this.resortFeeWidget.getValue(this, $$delegatedProperties[14]);
    }

    private final ObjectAnimator getResortInAnimator() {
        return (ObjectAnimator) this.resortInAnimator.getValue(this, $$delegatedProperties[21]);
    }

    private final ObjectAnimator getResortOutAnimator() {
        return (ObjectAnimator) this.resortOutAnimator.getValue(this, $$delegatedProperties[22]);
    }

    private final Point getScreenSize() {
        return (Point) this.screenSize.getValue();
    }

    private final ComposeView getStandoutStaysRibbon() {
        return (ComposeView) this.standoutStaysRibbon.getValue(this, $$delegatedProperties[24]);
    }

    private final StepIndicatorWithPriceWidget getStepIndicator() {
        return (StepIndicatorWithPriceWidget) this.stepIndicator.getValue(this, $$delegatedProperties[18]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getStickyRoomSizeMinusShadow() {
        return getBottomPriceBarComposeView().getMeasuredHeight();
    }

    private final void hideResortAndSelectRoom() {
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        if (((Activity) context).getIntent().hasExtra(Constants.PACKAGE_LOAD_HOTEL_ROOM)) {
            getResortFeeWidget().setTranslationY(this.resortViewHeight);
        } else {
            getResortFeeWidget().animate().translationY(this.resortViewHeight).setInterpolator(new LinearInterpolator()).setDuration(this.animationDuration).start();
        }
    }

    private final void launchShareBanner(ComposeView shareBanner, Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        C84086k.m264625d(getViewmodel().getCoroutineScope(), C84060e1.m264496c(), null, new C152371(shareBanner, content, null), 2, null);
    }

    public static /* synthetic */ void openFullscreenGallery$default(HotelDetailView hotelDetailView, String str, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
        }
        hotelDetailView.openFullscreenGallery(str, i14, z14);
    }

    public static /* synthetic */ void openGalleryGrid$default(HotelDetailView hotelDetailView, String str, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
        }
        hotelDetailView.openGalleryGrid(str, i14, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refresh$lambda$8(HotelDetailView hotelDetailView) {
        hotelDetailView.getDetailContainer().scrollTo(0, 0);
        BaseHotelDetailViewModel viewmodel = hotelDetailView.getViewmodel();
        Context context = hotelDetailView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewmodel.onDetailsViewScrollPositionChanged(0, UtilsExtensionsKt.isDarkModeOn(context));
    }

    private final void refreshBanners() {
        UDSBannerWidgetViewModel prohibitionMessagingViewModel = getViewmodel().getProhibitionMessagingViewModel();
        if (prohibitionMessagingViewModel != null) {
            getTravelBannersParentLayout().setVisibility(0);
            getProhibitionMessagingView().setVisibility(0);
            getProhibitionMessagingView().setViewModel(prohibitionMessagingViewModel);
        }
    }

    private final void resortAnimation() {
        boolean zShouldShowResortView = shouldShowResortView();
        if (zShouldShowResortView && !getResortInAnimator().isRunning() && getResortFeeWidget().getTranslationY() != 0.0f) {
            getResortFeeWidget().setVisibility(0);
            getResortInAnimator().start();
            AccessibilityUtil.delayedFocusToView(getResortFeeWidget(), 500L);
            getContentView().focusRoomsForAlly(C15181R.id.resort_fee_widget);
            return;
        }
        if (zShouldShowResortView || getResortOutAnimator().isRunning() || getResortFeeWidget().getTranslationY() == this.resortViewHeight) {
            return;
        }
        getResortOutAnimator().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollListener$lambda$4(HotelDetailView hotelDetailView, Context context, View view, int i14, int i15, int i16, int i17) {
        hotelDetailView.shouldTriggerDUETSurvey$hotels_release();
        hotelDetailView.getViewmodel().onDetailsViewScrollPositionChanged(i15, UtilsExtensionsKt.isDarkModeOn(context));
        hotelDetailView.setFullWidthButtonVisibilities$hotels_release();
        if (i15 > 0) {
            C35549b.m106122d("LODGING_PDP", C33416e.f126056a.m99023f());
        }
    }

    public static /* synthetic */ void scrollToRoom$hotels_release$default(HotelDetailView hotelDetailView, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        hotelDetailView.scrollToRoom$hotels_release(z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToRoom$lambda$10(HotelDetailView hotelDetailView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.m123813h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        hotelDetailView.getDetailContainer().scrollTo(0, ((Integer) animatedValue).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToRoomHeading$lambda$12$lambda$11(HotelDetailView hotelDetailView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ScrollView detailContainer = hotelDetailView.getDetailContainer();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.m123813h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        detailContainer.scrollTo(0, ((Integer) animatedValue).intValue());
    }

    private static final boolean setFullWidthButtonVisibilities$roomsUiVisible(boolean z14, boolean z15) {
        return z14 || z15;
    }

    private final void setResortInAnimator(ObjectAnimator objectAnimator) {
        this.resortInAnimator.setValue(this, $$delegatedProperties[21], objectAnimator);
    }

    private final void setResortOutAnimator(ObjectAnimator objectAnimator) {
        this.resortOutAnimator.setValue(this, $$delegatedProperties[22], objectAnimator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpBottomSheet() {
        HotelInfoToolbarViewModel viewmodel;
        GrowthShareViewModel shareViewModel;
        C78332b<ShareParams> shareParamsObservable;
        InterfaceC83962c interfaceC83962cSubscribe;
        final InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(null, null, 2, null);
        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = getHotelDetailsLodgingToolbar();
        if (hotelDetailsLodgingToolbar == null || (viewmodel = hotelDetailsLodgingToolbar.getViewmodel()) == null || (shareViewModel = viewmodel.getShareViewModel()) == null || (shareParamsObservable = shareViewModel.getShareParamsObservable()) == null || (interfaceC83962cSubscribe = shareParamsObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setUpBottomSheet.1
            @Override // zs3.InterfaceC88517g
            public final void accept(ShareParams shareParams) {
                Intent growthShareIntent$default;
                Boolean saveOnShareEnabled;
                IShareUtils shareUtil;
                HotelInfoToolbarViewModel viewmodel2;
                HotelInfoToolbarViewModel viewmodel3;
                HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = HotelDetailView.this.getHotelDetailsLodgingToolbar();
                if (hotelDetailsLodgingToolbar2 != null && (viewmodel3 = hotelDetailsLodgingToolbar2.getViewmodel()) != null && viewmodel3.isCustomShareSheetHotelPDPEnabled(true)) {
                    interfaceC53449i1M167685f.setValue(new C5856a.a(shareParams.getTitle(), shareParams.getShareText()).m26479g(HotelDetailView.this.getViewmodel().getFirstHotelImage()).m26473a());
                    HotelDetailView.this.getEgShareSheet().setVisibility(0);
                    ComposeView egShareSheet = HotelDetailView.this.getEgShareSheet();
                    final HotelDetailView hotelDetailView = HotelDetailView.this;
                    final InterfaceC53449i1<C5856a> interfaceC53449i1 = interfaceC53449i1M167685f;
                    egShareSheet.setContent(C76975c.m241306c(934495154, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setUpBottomSheet.1.1

                        /* compiled from: HotelDetailView.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$setUpBottomSheet$1$1$1, reason: invalid class name and collision with other inner class name */
                        public static final class C894931 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ InterfaceC53449i1<C5856a> $productDataState;
                            final /* synthetic */ InterfaceC53426d3<Hotel> $selectedHotel$delegate;
                            final /* synthetic */ HotelDetailView this$0;

                            public C894931(InterfaceC53449i1<C5856a> interfaceC53449i1, HotelDetailView hotelDetailView, InterfaceC53426d3<Hotel> interfaceC53426d3) {
                                this.$productDataState = interfaceC53449i1;
                                this.this$0 = hotelDetailView;
                                this.$selectedHotel$delegate = interfaceC53426d3;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2$lambda$1(HotelDetailView hotelDetailView, InterfaceC53426d3 interfaceC53426d3) {
                                C78331a<String> shareSheetCloseSubject = hotelDetailView.getViewmodel().getShareSheetCloseSubject();
                                Hotel hotelInvoke$lambda$0 = AnonymousClass1.invoke$lambda$0(interfaceC53426d3);
                                String hotelId = hotelInvoke$lambda$0 != null ? hotelInvoke$lambda$0.getHotelId() : null;
                                if (hotelId == null) {
                                    hotelId = "";
                                }
                                shareSheetCloseSubject.onNext(hotelId);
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
                                    C3049b.m12472S(1735608012, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setUpBottomSheet.<anonymous>.<anonymous>.<anonymous> (HotelDetailView.kt:533)");
                                }
                                C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, true, interfaceC3048a, 3078, 6);
                                C5856a value = this.$productDataState.getValue();
                                interfaceC3048a.mo12271u(-778145462);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(c2738f2M10779j);
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new HotelDetailView$setUpBottomSheet$1$1$1$1$1(c2738f2M10779j, null);
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                interfaceC3048a.mo12262r();
                                int i15 = C5856a.f30961f;
                                C90423g0.m167427g(value, (Function2) objMo12199O, interfaceC3048a, i15);
                                C5856a value2 = this.$productDataState.getValue();
                                if (value2 != null) {
                                    final HotelDetailView hotelDetailView = this.this$0;
                                    final InterfaceC53426d3<Hotel> interfaceC53426d3 = this.$selectedHotel$delegate;
                                    interfaceC3048a.mo12271u(1773468061);
                                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(hotelDetailView) | interfaceC3048a.mo12268t(interfaceC53426d3);
                                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O2 = new Function0() { // from class: com.expedia.hotels.infosite.details.e0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return HotelDetailView.C152421.AnonymousClass1.C894931.invoke$lambda$3$lambda$2$lambda$1(hotelDetailView, interfaceC53426d3);
                                            }
                                        };
                                        interfaceC3048a.mo12187I(objMo12199O2);
                                    }
                                    interfaceC3048a.mo12262r();
                                    C9220a.m36241f(value2, c2738f2M10779j, (Function0) objMo12199O2, interfaceC3048a, i15 | (C2738f2.f14586e << 3), 0);
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Hotel invoke$lambda$0(InterfaceC53426d3<Hotel> interfaceC53426d3) {
                            return interfaceC53426d3.getValue();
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
                                C3049b.m12472S(934495154, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setUpBottomSheet.<anonymous>.<anonymous> (HotelDetailView.kt:531)");
                            }
                            kotlin.Function0.m31516e(C76975c.m241308e(1735608012, true, new C894931(interfaceC53449i1, hotelDetailView, C53493s2.m167615b(hotelDetailView.getViewmodel().getSelectedHotelState(), null, interfaceC3048a, 0, 1)), interfaceC3048a, 54), interfaceC3048a, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }));
                    return;
                }
                HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar3 = HotelDetailView.this.getHotelDetailsLodgingToolbar();
                GrowthShareViewModel shareViewModel2 = (hotelDetailsLodgingToolbar3 == null || (viewmodel2 = hotelDetailsLodgingToolbar3.getViewmodel()) == null) ? null : viewmodel2.getShareViewModel();
                if (shareViewModel2 == null || (shareUtil = shareViewModel2.getShareUtil()) == null) {
                    growthShareIntent$default = null;
                } else {
                    Context context = HotelDetailView.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Intrinsics.m123812g(shareParams);
                    growthShareIntent$default = IShareUtils.DefaultImpls.getGrowthShareIntent$default(shareUtil, context, shareParams, null, 4, null);
                }
                if (shareViewModel2 != null && (saveOnShareEnabled = shareViewModel2.getSaveOnShareEnabled()) != null) {
                    if (!saveOnShareEnabled.booleanValue()) {
                        saveOnShareEnabled = null;
                    }
                    if (saveOnShareEnabled != null) {
                        HotelDetailView hotelDetailView2 = HotelDetailView.this;
                        Context context2 = hotelDetailView2.getContext();
                        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                        if (activity != null) {
                            activity.startActivityForResult(growthShareIntent$default, 110);
                            return;
                        } else {
                            hotelDetailView2.getContext().startActivity(growthShareIntent$default);
                            return;
                        }
                    }
                }
                HotelDetailView.this.getContext().startActivity(growthShareIntent$default);
            }
        })) == null) {
            return;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpTripsCoachMark() {
        getPdpTripsCoachMarkComposeView().setContent(ComposableSingletons$HotelDetailViewKt.INSTANCE.m279991getLambda2$hotels_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.hotels.infosite.details.HotelDetailView$setupBottomBar$spacerUpdater$1] */
    public final void setupBottomBar(final BaseHotelDetailViewModel vm4) {
        final ?? r04 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$setupBottomBar$spacerUpdater$1
            private int lastHeight = -1;

            public final int getLastHeight() {
                return this.lastHeight;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int height = this.this$0.getBottomPriceBarComposeView().getHeight();
                if (this.lastHeight < height || height == 0) {
                    this.lastHeight = this.this$0.getBottomPriceBarComposeView().getHeight();
                    this.this$0.getContentView().updateSpacer(this.this$0.getBottomPriceBarComposeView().getHeight());
                } else {
                    this.this$0.bottomButtonContainerHeight = height;
                    this.this$0.getBottomPriceBarComposeView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }

            public final void setLastHeight(int i14) {
                this.lastHeight = i14;
            }
        };
        InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUIOfferComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setupBottomBar.1
            @Override // zs3.InterfaceC88517g
            public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                String hotelId;
                AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = pair.m122971f().getSearchCriteria();
                if (searchCriteria == null || (hotelId = HotelDetailView.this.getViewmodel().getHotelId()) == null) {
                    return;
                }
                HotelDetailView hotelDetailView = HotelDetailView.this;
                Intrinsics.m123812g(pair);
                hotelDetailView.showBottomBar(pair, r04, searchCriteria, hotelId, vm4.isLoyaltyEnabled());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = vm4.getShowVrbexSharedUIOfferComponentOnOneKeyToggleStateChange().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setupBottomBar.2
            @Override // zs3.InterfaceC88517g
            public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                String hotelId;
                AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = pair.m122971f().getSearchCriteria();
                if (searchCriteria == null || (hotelId = HotelDetailView.this.getViewmodel().getHotelId()) == null) {
                    return;
                }
                HotelDetailView hotelDetailView = HotelDetailView.this;
                Intrinsics.m123812g(pair);
                hotelDetailView.showBottomBar(pair, r04, searchCriteria, hotelId, vm4.isLoyaltyEnabled());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupDummyBackgroundView() {
        View dummyBackgroundView = getDummyBackgroundView();
        dummyBackgroundView.setVisibility(0);
        dummyBackgroundView.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.details.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HotelDetailView.setupDummyBackgroundView$lambda$15$lambda$14(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupProductCarousel(final BaseHotelDetailViewModel vm4) {
        InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setupProductCarousel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(final kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                final PropertySearchCriteriaInput propertySearchCriteriaInputM146515a;
                vm4.setRegionId(pair.m122970e().getSuggestion().gaiaId);
                AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = pair.m122971f().getSearchCriteria();
                if (searchCriteria == null || (propertySearchCriteriaInputM146515a = searchCriteria.m146515a()) == null) {
                    return;
                }
                ComposeView productCarousel = this.getProductCarousel();
                final HotelDetailView hotelDetailView = this;
                final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                productCarousel.setContent(C76975c.m241306c(-792837913, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setupProductCarousel.1.1

                    /* compiled from: HotelDetailView.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$setupProductCarousel$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894941 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ kotlin.Pair<HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> $data;
                        final /* synthetic */ PropertySearchCriteriaInput $searchCriteria;
                        final /* synthetic */ BaseHotelDetailViewModel $vm;
                        final /* synthetic */ HotelDetailView this$0;

                        /* compiled from: HotelDetailView.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$setupProductCarousel$1$1$1$5, reason: invalid class name */
                        public static final class AnonymousClass5 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ C85777a $carouselViewModel;
                            final /* synthetic */ kotlin.Pair<HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> $data;
                            final /* synthetic */ InterfaceC53426d3<Hotel> $selectedHotel$delegate;
                            final /* synthetic */ BaseHotelDetailViewModel $vm;
                            final /* synthetic */ HotelDetailView this$0;

                            /* JADX WARN: Multi-variable type inference failed */
                            public AnonymousClass5(HotelDetailView hotelDetailView, BaseHotelDetailViewModel baseHotelDetailViewModel, kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair, C85777a c85777a, InterfaceC53426d3<Hotel> interfaceC53426d3) {
                                this.this$0 = hotelDetailView;
                                this.$vm = baseHotelDetailViewModel;
                                this.$data = pair;
                                this.$carouselViewModel = c85777a;
                                this.$selectedHotel$delegate = interfaceC53426d3;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(HotelDetailView hotelDetailView, InterfaceC3348w it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                hotelDetailView.getViewmodel().onGalleryCarouselHeightChanged(C42769r.m134845f(it.mo14052b()));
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
                                    C3049b.m12472S(2046195137, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setupProductCarousel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailView.kt:1240)");
                                }
                                InterfaceC5625s0<ProductCarouselConfigState> productCarouselUiConfigState = this.this$0.getViewmodel().getProductCarouselUiConfigState();
                                Hotel hotelInvoke$lambda$1 = C894941.invoke$lambda$1(this.$selectedHotel$delegate);
                                String hotelId = hotelInvoke$lambda$1 != null ? hotelInvoke$lambda$1.getHotelId() : null;
                                if (hotelId == null) {
                                    hotelId = "";
                                }
                                String str = hotelId;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                interfaceC3048a.mo12271u(1591863015);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                final HotelDetailView hotelDetailView = this.this$0;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.i0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HotelDetailView.C152461.AnonymousClass1.C894941.AnonymousClass5.invoke$lambda$1$lambda$0(hotelDetailView, (InterfaceC3348w) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                interfaceC3048a.mo12262r();
                                C27616w1.m82120b(null, this.$vm.getProductIdentifierInput(this.$data.m122971f()), null, null, null, false, null, null, null, null, C3343t0.m14150a(companion, (Function1) objMo12199O), str, this.$carouselViewModel, productCarouselUiConfigState, interfaceC3048a, 0, C85777a.f353784n << 6, 1021);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public C894941(HotelDetailView hotelDetailView, PropertySearchCriteriaInput propertySearchCriteriaInput, BaseHotelDetailViewModel baseHotelDetailViewModel, kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                            this.this$0 = hotelDetailView;
                            this.$searchCriteria = propertySearchCriteriaInput;
                            this.$vm = baseHotelDetailViewModel;
                            this.$data = pair;
                        }

                        private static final LodgingStatusBarUiState invoke$lambda$0(InterfaceC53426d3<LodgingStatusBarUiState> interfaceC53426d3) {
                            return interfaceC53426d3.getValue();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Hotel invoke$lambda$1(InterfaceC53426d3<Hotel> interfaceC53426d3) {
                            return interfaceC53426d3.getValue();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3(HotelDetailView hotelDetailView, String url) {
                            Intrinsics.checkNotNullParameter(url, "url");
                            hotelDetailView.launchDeepLinkWebViewActivity(url);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$6$lambda$5(InterfaceC53449i1 interfaceC53449i1) {
                            interfaceC53449i1.setValue(Boolean.FALSE);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$8$lambda$7(InterfaceC53449i1 interfaceC53449i1, GallerySeeAllReviewsButtonCLickData it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            interfaceC53449i1.setValue(Boolean.TRUE);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            final InterfaceC53449i1 interfaceC53449i1;
                            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(685760769, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setupProductCarousel.<anonymous>.<anonymous>.<anonymous> (HotelDetailView.kt:1202)");
                            }
                            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.this$0.getViewmodel().getLodgingStatusBarUiState(), null, interfaceC3048a2, 0, 1);
                            InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(this.this$0.getViewmodel().getSelectedHotelState(), null, interfaceC3048a2, 0, 1);
                            C6358c.m27715c(invoke$lambda$0(interfaceC53426d3M167615b), interfaceC3048a2, LodgingStatusBarUiState.f33155b);
                            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a2.mo12231e(C66903q.m209713L());
                            interfaceC3048a2.mo12271u(-1975136578);
                            Object objMo12199O = interfaceC3048a2.mo12199O();
                            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                            if (objMo12199O == companion.m12453a()) {
                                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                                interfaceC3048a2.mo12187I(objMo12199O);
                            }
                            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
                            interfaceC3048a2.mo12262r();
                            interfaceC3048a2.mo12271u(-1975132779);
                            if (((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
                                ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a2, 0);
                                Hotel hotelInvoke$lambda$1 = invoke$lambda$1(interfaceC53426d3M167615b2);
                                String hotelId = hotelInvoke$lambda$1 != null ? hotelInvoke$lambda$1.getHotelId() : null;
                                if (hotelId == null) {
                                    hotelId = "";
                                }
                                AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(this.$searchCriteria);
                                interfaceC3048a2.mo12271u(-1975122227);
                                boolean zMo12203Q = interfaceC3048a2.mo12203Q(this.this$0);
                                final HotelDetailView hotelDetailView = this.this$0;
                                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                                    objMo12199O2 = new Function1() { // from class: com.expedia.hotels.infosite.details.f0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HotelDetailView.C152461.AnonymousClass1.C894941.invoke$lambda$4$lambda$3(hotelDetailView, (String) obj);
                                        }
                                    };
                                    interfaceC3048a2.mo12187I(objMo12199O2);
                                }
                                Function1 function1 = (Function1) objMo12199O2;
                                interfaceC3048a2.mo12262r();
                                interfaceC3048a2.mo12271u(-1975116773);
                                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                                if (objMo12199O3 == companion.m12453a()) {
                                    objMo12199O3 = new Function0() { // from class: com.expedia.hotels.infosite.details.g0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return HotelDetailView.C152461.AnonymousClass1.C894941.invoke$lambda$6$lambda$5(interfaceC53449i12);
                                        }
                                    };
                                    interfaceC3048a2.mo12187I(objMo12199O3);
                                }
                                interfaceC3048a2.mo12262r();
                                interfaceC53449i1 = interfaceC53449i12;
                                C30104w.m89686c(contextInputM209675E, hotelId, function1, presentM146518b, (Function0) objMo12199O3, null, interfaceC3048a, 24576, 32);
                                interfaceC3048a2 = interfaceC3048a;
                            } else {
                                interfaceC53449i1 = interfaceC53449i12;
                            }
                            interfaceC3048a2.mo12262r();
                            HotelDetailView hotelDetailView2 = this.this$0;
                            Hotel hotelInvoke$lambda$12 = invoke$lambda$1(interfaceC53426d3M167615b2);
                            String hotelId2 = hotelInvoke$lambda$12 != null ? hotelInvoke$lambda$12.getHotelId() : null;
                            String str = hotelId2 == null ? "" : hotelId2;
                            interfaceC3048a2.mo12271u(-1975105494);
                            Object objMo12199O4 = interfaceC3048a2.mo12199O();
                            if (objMo12199O4 == companion.m12453a()) {
                                objMo12199O4 = new Function1() { // from class: com.expedia.hotels.infosite.details.h0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HotelDetailView.C152461.AnonymousClass1.C894941.invoke$lambda$8$lambda$7(interfaceC53449i1, (GallerySeeAllReviewsButtonCLickData) obj);
                                    }
                                };
                                interfaceC3048a2.mo12187I(objMo12199O4);
                            }
                            interfaceC3048a2.mo12262r();
                            hotelDetailView2.SubscribeMainGallerySeeAllReviewButtonCLickSignal(interfaceC77835d, str, (Function1) objMo12199O4, interfaceC3048a2, 384);
                            InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                            C85777a c85777aM269345b = C85779c.m269345b(null, interfaceC3048a3, 0, 1);
                            InterfaceC53426d3 interfaceC53426d3M167615b3 = C53493s2.m167615b(c85777aM269345b.m269336s3(), null, interfaceC3048a3, 0, 1);
                            Object value = interfaceC53426d3M167615b3.getValue();
                            interfaceC3048a3.mo12271u(-1975094139);
                            boolean zMo12268t = interfaceC3048a3.mo12268t(interfaceC53426d3M167615b3) | interfaceC3048a3.mo12203Q(this.this$0);
                            HotelDetailView hotelDetailView3 = this.this$0;
                            Object objMo12199O5 = interfaceC3048a3.mo12199O();
                            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                                objMo12199O5 = new HotelDetailView$setupProductCarousel$1$1$1$4$1(interfaceC53426d3M167615b3, hotelDetailView3, null);
                                interfaceC3048a3.mo12187I(objMo12199O5);
                            }
                            interfaceC3048a3.mo12262r();
                            C90423g0.m167427g(value, (Function2) objMo12199O5, interfaceC3048a3, 0);
                            C53482q.m167585a(C21585p.m63427h().m167645d(C43635d.m137068a(interfaceC3048a3, 0)), C76975c.m241308e(2046195137, true, new AnonymousClass5(this.this$0, this.$vm, this.$data, c85777aM269345b, interfaceC53426d3M167615b2), interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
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
                            C3049b.m12472S(-792837913, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setupProductCarousel.<anonymous>.<anonymous> (HotelDetailView.kt:1201)");
                        }
                        kotlin.Function0.m31516e(C76975c.m241308e(685760769, true, new C894941(hotelDetailView, propertySearchCriteriaInputM146515a, baseHotelDetailViewModel, pair), interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupSnackbarAboveBottomBar() {
        InterfaceC83962c interfaceC83962cSubscribe = getViewmodel().getShowSnackbarAboveBottomBar().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setupSnackbarAboveBottomBar.1

            /* compiled from: HotelDetailView.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.HotelDetailView$setupSnackbarAboveBottomBar$1$1", m123675f = "HotelDetailView.kt", m123676l = {1057}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$setupSnackbarAboveBottomBar$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $it;
                int label;
                final /* synthetic */ HotelDetailView this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(HotelDetailView hotelDetailView, String str, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = hotelDetailView;
                    this.$it = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$it, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2749h3 c2749h3 = this.this$0.snackbarAboveBottomBarState;
                        String str = this.$it;
                        this.label = 1;
                        if (C2749h3.m10859e(c2749h3, str, null, null, this, 6, null) == objM68194g) {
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
                    return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                InterfaceC84103o0 interfaceC84103o0;
                if (str == null || str.length() == 0) {
                    return;
                }
                InterfaceC84103o0 interfaceC84103o02 = HotelDetailView.this.snackbarScope;
                if (interfaceC84103o02 == null) {
                    Intrinsics.m123828w("snackbarScope");
                    interfaceC84103o0 = null;
                } else {
                    interfaceC84103o0 = interfaceC84103o02;
                }
                C84086k.m264625d(interfaceC84103o0, null, null, new AnonymousClass1(HotelDetailView.this, str, null), 3, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        getSnackbarAboveBottomBarComposeView().setContent(C76975c.m241306c(-966015202, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setupSnackbarAboveBottomBar.2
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
                    C3049b.m12472S(-966015202, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setupSnackbarAboveBottomBar.<anonymous> (HotelDetailView.kt:1060)");
                }
                final HotelDetailView hotelDetailView = HotelDetailView.this;
                kotlin.Function0.m31516e(C76975c.m241308e(1180756408, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setupSnackbarAboveBottomBar.2.1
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
                            C3049b.m12472S(1180756408, i15, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setupSnackbarAboveBottomBar.<anonymous>.<anonymous> (HotelDetailView.kt:1061)");
                        }
                        HotelDetailView hotelDetailView2 = hotelDetailView;
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a2));
                            interfaceC3048a2.mo12187I(c53498u);
                            objMo12199O = c53498u;
                        }
                        hotelDetailView2.snackbarScope = ((C53498u) objMo12199O).getCoroutineScope();
                        C18467w0.m46480b(null, hotelDetailView.snackbarAboveBottomBarState, EnumC68193r.f272842d, interfaceC3048a2, 384, 1);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupToolbarLayout() {
        ViewGroup.LayoutParams layoutParams = getPdpToolbarComposeView().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C38171b.m114355d(C42759h.m134762p(this.statusBarHeight));
        getPdpToolbarComposeView().setVisibility(0);
    }

    private final boolean shouldShowResortView() {
        String strM246049e = getViewmodel().getHotelResortFeeObservable().m246049e();
        return (strM246049e == null || StringsKt.m130339n0(strM246049e) || !getContentView().isRoomContainerInBounds((float) (getScreenSize().y / 2), toolbarHeightOffset())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBannerTopOrBottom$lambda$5(HotelDetailView hotelDetailView, Function2 function2) {
        if (hotelDetailView.getViewmodel().getHotelPDPBannerHelper().isVariantOne()) {
            hotelDetailView.getShareBannerTop().setContent(function2);
            return;
        }
        if (hotelDetailView.getViewmodel().getHotelPDPBannerHelper().isVariantTwo() && hotelDetailView.getViewmodel().isVrBrand()) {
            hotelDetailView.getShareBannerBottom().setContent(function2);
        } else {
            if (!hotelDetailView.getViewmodel().getHotelPDPBannerHelper().isVariantTwo() || hotelDetailView.getViewmodel().isVrBrand()) {
                return;
            }
            hotelDetailView.getShareBannerBottom().setContent(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBottomBar(final kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> data, ViewTreeObserver.OnGlobalLayoutListener spacerUpdater, final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, final String hotelId, final boolean loyaltyEnabled) {
        getBottomPriceBarComposeView().getViewTreeObserver().removeOnGlobalLayoutListener(spacerUpdater);
        getBottomPriceBarComposeView().getViewTreeObserver().addOnGlobalLayoutListener(spacerUpdater);
        getBottomPriceBarComposeView().setContent(C76975c.m241306c(-2129570773, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.showBottomBar.1

            /* compiled from: HotelDetailView.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$showBottomBar$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ kotlin.Pair<HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> $data;
                final /* synthetic */ String $hotelId;
                final /* synthetic */ boolean $loyaltyEnabled;
                final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> $searchCriteria;
                final /* synthetic */ HotelDetailView this$0;

                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass1(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair, HotelDetailView hotelDetailView, boolean z14, String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0) {
                    this.$data = pair;
                    this.this$0 = hotelDetailView;
                    this.$loyaltyEnabled = z14;
                    this.$hotelId = str;
                    this.$searchCriteria = abstractC46506w0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1(HotelDetailView hotelDetailView, AbstractC43754b it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    hotelDetailView.handleBottomBarExternalLaunch$hotels_release(it);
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
                        C3049b.m12472S(-893670959, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.showBottomBar.<anonymous>.<anonymous> (HotelDetailView.kt:1082)");
                    }
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    MultiItemSessionInfo multiItemSession$hotels_release = this.$data.m122971f().getMultiItemSession$hotels_release();
                    AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(multiItemSession$hotels_release != null ? HotelGraphQLOfferExtensionsKt.toShoppingContextInput(multiItemSession$hotels_release) : null);
                    boolean z14 = !BaseHotelDetailViewModel.isInLegacyFallbackDeprecatedExperiment$default(this.this$0.getViewmodel(), false, 1, null);
                    BottomBarInputConfig bottomBarInputConfig = new BottomBarInputConfig(false, false, this.$loyaltyEnabled, false, false, 19, null);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Unit unit = Unit.f159932a;
                    interfaceC3048a.mo12271u(294406057);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion3.m12453a()) {
                        objMo12199O = new HotelDetailView$showBottomBar$1$1$1$1(null);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM144485d = C45869m0.m144485d(companion2, unit, (Function2) objMo12199O);
                    String str = this.$hotelId;
                    AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.$searchCriteria;
                    interfaceC3048a.mo12271u(294409745);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                    final HotelDetailView hotelDetailView = this.this$0;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion3.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.hotels.infosite.details.m0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HotelDetailView.C152501.AnonymousClass1.invoke$lambda$2$lambda$1(hotelDetailView, (AbstractC43754b) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C43759c1.m137578b(null, str, abstractC46506w0, abstractC46506w0M146519c, null, true, true, null, z14, null, null, null, false, null, null, null, null, modifierM144485d, true, bottomBarInputConfig, (Function1) objMo12199O2, interfaceC3048a, 1769472, (BottomBarInputConfig.f175377f << 27) | 100663296, 0, 130705);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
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
                    C3049b.m12472S(-2129570773, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.showBottomBar.<anonymous> (HotelDetailView.kt:1081)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(-893670959, true, new AnonymousClass1(data, this, loyaltyEnabled, hotelId, searchCriteria), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPriceAlertsBottomSheet(AbstractC76863d<LodgingPriceAlertsState> queryResult) {
        LodgingPriceAlertsState lodgingPriceAlertsStateMo240752a = queryResult.mo240752a();
        if (lodgingPriceAlertsStateMo240752a == null || !lodgingPriceAlertsStateMo240752a.getShowBottomSheet()) {
            getPriceAlertSheet().setVisibility(8);
        } else {
            getPriceAlertSheet().setVisibility(0);
            getPriceAlertSheet().setContent(C76975c.m241306c(-1118384292, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.showPriceAlertsBottomSheet.1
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
                        C3049b.m12472S(-1118384292, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.showPriceAlertsBottomSheet.<anonymous> (HotelDetailView.kt:593)");
                    }
                    InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(HotelDetailView.this.getViewmodel().getLodgingPriceAlertsViewModel().mo249442v2(), null, null, null, interfaceC3048a, 0, 7);
                    LodgingPriceAlertsState lodgingPriceAlertsState = (LodgingPriceAlertsState) ((AbstractC76863d) interfaceC53426d3M242495c.getValue()).mo240752a();
                    Boolean boolValueOf = lodgingPriceAlertsState != null ? Boolean.valueOf(lodgingPriceAlertsState.getShowBottomSheet()) : null;
                    interfaceC3048a.mo12271u(-248300533);
                    boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M242495c) | interfaceC3048a.mo12203Q(HotelDetailView.this);
                    HotelDetailView hotelDetailView = HotelDetailView.this;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new HotelDetailView$showPriceAlertsBottomSheet$1$1$1(interfaceC53426d3M242495c, hotelDetailView, null);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C90423g0.m167427g(boolValueOf, (Function2) objMo12199O, interfaceC3048a, 0);
                    final HotelDetailView hotelDetailView2 = HotelDetailView.this;
                    kotlin.Function0.m31516e(C76975c.m241308e(634123266, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.showPriceAlertsBottomSheet.1.2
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
                                C3049b.m12472S(634123266, i15, -1, "com.expedia.hotels.infosite.details.HotelDetailView.showPriceAlertsBottomSheet.<anonymous>.<anonymous> (HotelDetailView.kt:603)");
                            }
                            C79125e.m249414e(hotelDetailView2.getViewmodel().getLodgingPriceAlertsViewModel(), interfaceC3048a2, 0);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void subscribeToSignals() {
        getHotelDetailSignalsComposeView().setContent(C76975c.m241306c(-328701237, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.subscribeToSignals.1

            /* compiled from: HotelDetailView.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$subscribeToSignals$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ HotelDetailView this$0;

                public AnonymousClass1(HotelDetailView hotelDetailView) {
                    this.this$0 = hotelDetailView;
                }

                private static final boolean invoke$lambda$1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                    return interfaceC53449i1.getValue().booleanValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
                    interfaceC53449i1.setValue(Boolean.valueOf(z14));
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$20$lambda$11$lambda$10(InterfaceC53449i1 interfaceC53449i1) {
                    invoke$lambda$2(interfaceC53449i1, false);
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$20$lambda$13$lambda$12(HotelDetailView hotelDetailView, TripsViewData tripsViewData) {
                    C78332b<TripsViewData> showSnackBarSubject;
                    C78332b<Boolean> showLoaderSubject;
                    Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
                    HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = hotelDetailView.getHotelDetailsLodgingToolbar();
                    if (hotelDetailsLodgingToolbar != null && (showLoaderSubject = hotelDetailsLodgingToolbar.getShowLoaderSubject()) != null) {
                        showLoaderSubject.onNext(Boolean.FALSE);
                    }
                    HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = hotelDetailView.getHotelDetailsLodgingToolbar();
                    if (hotelDetailsLodgingToolbar2 != null && (showSnackBarSubject = hotelDetailsLodgingToolbar2.getShowSnackBarSubject()) != null) {
                        showSnackBarSubject.onNext(tripsViewData);
                    }
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$20$lambda$15$lambda$14(HotelDetailView hotelDetailView) {
                    C78332b<Boolean> showLoaderSubject;
                    HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = hotelDetailView.getHotelDetailsLodgingToolbar();
                    if (hotelDetailsLodgingToolbar != null && (showLoaderSubject = hotelDetailsLodgingToolbar.getShowLoaderSubject()) != null) {
                        showLoaderSubject.onNext(Boolean.TRUE);
                    }
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$20$lambda$17$lambda$16(float f14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
                    interfaceC53449i12.setValue(C2043r1.m7574i(C2066z0.m7644e(Modifier.INSTANCE, invoke$lambda$7(interfaceC53449i1), 0.0f, 2, null), f14));
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$20$lambda$19$lambda$18(Modifier modifier, InterfaceC53449i1 interfaceC53449i1) {
                    interfaceC53449i1.setValue(modifier);
                    return Unit.f159932a;
                }

                private static final float invoke$lambda$7(InterfaceC53449i1<C42759h> interfaceC53449i1) {
                    return interfaceC53449i1.getValue().m134769v();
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
                        C3049b.m12472S(223810289, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.subscribeToSignals.<anonymous>.<anonymous> (HotelDetailView.kt:1309)");
                    }
                    InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
                    final Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                    interfaceC3048a.mo12271u(1633247047);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion.m12453a()) {
                        objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1633249642);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = C53513x2.m167685f(modifierM7573h, null, 2, null);
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1633251974);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
                    interfaceC3048a.mo12262r();
                    final float fM48516z4 = C18518c.f60317a.m48516z4(interfaceC3048a, C18518c.f60318b);
                    Unit unit = Unit.f159932a;
                    interfaceC3048a.mo12271u(1633257532);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC77835d) | interfaceC3048a.mo12203Q(this.this$0);
                    HotelDetailView hotelDetailView = this.this$0;
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new HotelDetailView$subscribeToSignals$1$1$1$1(interfaceC77835d, hotelDetailView, interfaceC53449i1, null);
                        interfaceC3048a.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a.mo12262r();
                    C90423g0.m167427g(unit, (Function2) objMo12199O4, interfaceC3048a, 6);
                    if (invoke$lambda$1(interfaceC53449i1)) {
                        this.this$0.getDescriptiveBottomSheet().setVisibility(0);
                        C74237f0.Payload saveSheetData = this.this$0.getViewmodel().getSaveSheetData();
                        if (saveSheetData != null) {
                            final HotelDetailView hotelDetailView2 = this.this$0;
                            String itemId = saveSheetData.getItemId();
                            TripsSaveCohesionSheetViewData viewData = saveSheetData.getViewData();
                            boolean zInvoke$lambda$1 = invoke$lambda$1(interfaceC53449i1);
                            interfaceC3048a.mo12271u(316157786);
                            Object objMo12199O5 = interfaceC3048a.mo12199O();
                            if (objMo12199O5 == companion.m12453a()) {
                                objMo12199O5 = new Function0() { // from class: com.expedia.hotels.infosite.details.o0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HotelDetailView.C152531.AnonymousClass1.invoke$lambda$20$lambda$11$lambda$10(interfaceC53449i1);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O5);
                            }
                            Function0 function0 = (Function0) objMo12199O5;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(316160024);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(hotelDetailView2);
                            Object objMo12199O6 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                                objMo12199O6 = new Function1() { // from class: com.expedia.hotels.infosite.details.p0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HotelDetailView.C152531.AnonymousClass1.invoke$lambda$20$lambda$13$lambda$12(hotelDetailView2, (TripsViewData) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O6);
                            }
                            Function1 function1 = (Function1) objMo12199O6;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(316168415);
                            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(hotelDetailView2);
                            Object objMo12199O7 = interfaceC3048a.mo12199O();
                            if (zMo12203Q3 || objMo12199O7 == companion.m12453a()) {
                                objMo12199O7 = new Function0() { // from class: com.expedia.hotels.infosite.details.q0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HotelDetailView.C152531.AnonymousClass1.invoke$lambda$20$lambda$15$lambda$14(hotelDetailView2);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O7);
                            }
                            Function0 function02 = (Function0) objMo12199O7;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(316174074);
                            boolean zMo12277w = interfaceC3048a.mo12277w(fM48516z4);
                            Object objMo12199O8 = interfaceC3048a.mo12199O();
                            if (zMo12277w || objMo12199O8 == companion.m12453a()) {
                                objMo12199O8 = new Function0() { // from class: com.expedia.hotels.infosite.details.r0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HotelDetailView.C152531.AnonymousClass1.invoke$lambda$20$lambda$17$lambda$16(fM48516z4, interfaceC53449i13, interfaceC53449i12);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O8);
                            }
                            Function0 function03 = (Function0) objMo12199O8;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(316182523);
                            Object objMo12199O9 = interfaceC3048a.mo12199O();
                            if (objMo12199O9 == companion.m12453a()) {
                                objMo12199O9 = new Function0() { // from class: com.expedia.hotels.infosite.details.s0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HotelDetailView.C152531.AnonymousClass1.invoke$lambda$20$lambda$19$lambda$18(modifierM7573h, interfaceC53449i12);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O9);
                            }
                            interfaceC3048a.mo12262r();
                            C29262r0.m87062r0(null, itemId, viewData, zInvoke$lambda$1, function0, function1, function02, null, function03, (Function0) objMo12199O9, interfaceC3048a, (TripsSaveCohesionSheetViewData.f151584i << 6) | 805330944, 129);
                        }
                    } else {
                        this.this$0.getDescriptiveBottomSheet().setVisibility(8);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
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
                    C3049b.m12472S(-328701237, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.subscribeToSignals.<anonymous> (HotelDetailView.kt:1308)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(223810289, true, new AnonymousClass1(HotelDetailView.this), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleStandoutStaysRibbonVisibility(boolean show) {
        C30307c.m90562a(getStandoutStaysRibbon(), show);
        if (show) {
            getStandoutStaysRibbon().setContent(C76975c.m241306c(352518295, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.toggleStandoutStaysRibbonVisibility.1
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
                        C3049b.m12472S(352518295, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.toggleStandoutStaysRibbonVisibility.<anonymous> (HotelDetailView.kt:1371)");
                    }
                    HotelDetailView hotelDetailView = HotelDetailView.this;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    Modifier modifierM7574i = C2043r1.m7574i(modifierM7573h, c18518c.m48517z5(interfaceC3048a, i15));
                    C18516a c18516a = C18516a.f60310a;
                    int i16 = C18516a.f60311b;
                    BoxKt.m7200a(C1882e.m6778d(modifierM7574i, c18516a.m47308W1(interfaceC3048a, i16), null, 2, null), interfaceC3048a, 0);
                    interfaceC3048a.mo12271u(-1408059613);
                    if (hotelDetailView.getViewmodel().getIsPackage()) {
                        BoxKt.m7200a(C1882e.m6778d(C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48112A5(interfaceC3048a, i15)), c18516a.m46865F0(interfaceC3048a, i16), null, 2, null), interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    private final float toolbarHeightOffset() {
        return this.statusBarHeight + getPdpToolbarComposeView().getHeight();
    }

    public final boolean areABsRoomsVisible$hotels_release() {
        return getContentView().isABSRoomContainerInBounds(getScreenSize().y / 2, toolbarHeightOffset());
    }

    public final boolean areRoomsVisible$hotels_release() {
        return getContentView().isRoomContainerInBounds(getScreenSize().y / 2, toolbarHeightOffset());
    }

    @NotNull
    public final ComposeView getAddCollectionContainer() {
        return (ComposeView) this.addCollectionContainer.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final ComposeView getBottomPriceBarComposeView() {
        return (ComposeView) this.bottomPriceBarComposeView.getValue(this, $$delegatedProperties[17]);
    }

    @NotNull
    public final HotelDetailContentView getContentView() {
        return (HotelDetailContentView) this.contentView.getValue(this, $$delegatedProperties[13]);
    }

    public final int getDeepestImageScrollDepth() {
        return this.deepestImageScrollDepth;
    }

    @NotNull
    public final ComposeView getDescriptiveBottomSheet() {
        return (ComposeView) this.descriptiveBottomSheet.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final ScrollView getDetailContainer() {
        return (ScrollView) this.detailContainer.getValue(this, $$delegatedProperties[15]);
    }

    /* renamed from: getDuetSurveyTriggered$hotels_release, reason: from getter */
    public final boolean getDuetSurveyTriggered() {
        return this.duetSurveyTriggered;
    }

    @NotNull
    public final View getDummyBackgroundView() {
        return (View) this.dummyBackgroundView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final ComposeView getEgShareSheet() {
        return (ComposeView) this.egShareSheet.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final HotelDetailGalleryView getGalleryView() {
        return (HotelDetailGalleryView) this.galleryView.getValue(this, $$delegatedProperties[12]);
    }

    @NotNull
    public final UDSFloatingLoader getHotelDetailsLoader() {
        return (UDSFloatingLoader) this.hotelDetailsLoader.getValue(this, $$delegatedProperties[9]);
    }

    public final HotelDetailsLodgingToolbar getHotelDetailsLodgingToolbar() {
        if (this._hotelDetailsLodgingToolbar == null && this.toolbarDuetSurveyImpl != null) {
            Context context = getContext();
            ComposeView pdpToolbarComposeView = getPdpToolbarComposeView();
            ToolbarDuetSurveyImpl toolbarDuetSurveyImpl = this.toolbarDuetSurveyImpl;
            if (toolbarDuetSurveyImpl == null) {
                Intrinsics.m123828w("toolbarDuetSurveyImpl");
                toolbarDuetSurveyImpl = null;
            }
            BaseHotelDetailViewModel viewmodel = getViewmodel();
            TnLEvaluator tnLEvaluator = this.tnLEvaluator;
            if (tnLEvaluator == null) {
                Intrinsics.m123828w("tnLEvaluator");
                tnLEvaluator = null;
            }
            this._hotelDetailsLodgingToolbar = new HotelDetailsLodgingToolbar(context, pdpToolbarComposeView, toolbarDuetSurveyImpl, viewmodel, tnLEvaluator);
        }
        return this._hotelDetailsLodgingToolbar;
    }

    @NotNull
    public final ComposeView getPdpToolbarComposeView() {
        return (ComposeView) this.pdpToolbarComposeView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ComposeView getPdpTripsCoachMarkComposeView() {
        return (ComposeView) this.pdpTripsCoachMarkComposeView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final ComposeView getPriceAlertSheet() {
        return (ComposeView) this.priceAlertSheet.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final ComposeView getProductCarousel() {
        return (ComposeView) this.productCarousel.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final UDSBannerWidgetWithChromeTabsSupport getProhibitionMessagingView() {
        return (UDSBannerWidgetWithChromeTabsSupport) this.prohibitionMessagingView.getValue(this, $$delegatedProperties[11]);
    }

    public final void getRegionIdAndSetUpSocialShareSheetAction(@NotNull BaseHotelDetailViewModel vm4) {
        HotelInfoToolbarViewModel viewmodel;
        GrowthShareViewModel shareViewModel;
        C78332b<Boolean> showShareSheet;
        Intrinsics.checkNotNullParameter(vm4, "vm");
        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = getHotelDetailsLodgingToolbar();
        if (hotelDetailsLodgingToolbar == null || (viewmodel = hotelDetailsLodgingToolbar.getViewmodel()) == null || (shareViewModel = viewmodel.getShareViewModel()) == null || (showShareSheet = shareViewModel.getShowShareSheet()) == null) {
            return;
        }
        AbstractC80849q<kotlin.Pair<String, Boolean>> upShareSheetActionObserver = vm4.setUpShareSheetActionObserver(showShareSheet);
        InterfaceC83962c interfaceC83962cSubscribe = upShareSheetActionObserver != null ? upShareSheetActionObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$getRegionIdAndSetUpSocialShareSheetAction$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(kotlin.Pair<String, Boolean> pairResult) {
                Intrinsics.checkNotNullParameter(pairResult, "pairResult");
                this.this$0.setupShareSheetAction(pairResult.m122970e(), BoolExtensionsKt.orFalse(pairResult.m122971f()));
            }
        }) : null;
        if (interfaceC83962cSubscribe != null) {
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        }
    }

    @NotNull
    public final ComposeView getShareBannerBottom() {
        return (ComposeView) this.shareBannerBottom.getValue(this, $$delegatedProperties[20]);
    }

    @NotNull
    public final ComposeView getShareBannerTop() {
        return (ComposeView) this.shareBannerTop.getValue(this, $$delegatedProperties[19]);
    }

    @NotNull
    public final ComposeView getShareSheetAction() {
        return (ComposeView) this.shareSheetAction.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final ComposeView getSnackbarAboveBottomBarComposeView() {
        return (ComposeView) this.snackbarAboveBottomBarComposeView.getValue(this, $$delegatedProperties[16]);
    }

    @NotNull
    public final ViewGroup getSnackbarAnchorView() {
        return getBottomPriceBarComposeView().getVisibility() == 0 ? getBottomPriceBarComposeView() : getHotelDetailsLoader();
    }

    @NotNull
    public final LinearLayout getTravelBannersParentLayout() {
        return (LinearLayout) this.travelBannersParentLayout.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final BaseHotelDetailViewModel getViewmodel() {
        return (BaseHotelDetailViewModel) this.viewmodel.getValue(this, $$delegatedProperties[25]);
    }

    public final void handleBottomBarExternalLaunch$hotels_release(@NotNull AbstractC43754b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC43754b.CheckAvailabilityButtonHandler) {
            getContentView().showChangeDatesDialog();
            return;
        }
        if (action instanceof AbstractC43754b.b) {
            getViewmodel().handleReserveButtonClickFromCategorizedListings(((AbstractC43754b.b) action).getRatePlan());
            return;
        }
        if (action instanceof AbstractC43754b.i) {
            scrollToRoom$hotels_release(true);
            getViewmodel().trackHotelDetailSelectRoomClick();
            return;
        }
        if (!(action instanceof AbstractC43754b.h)) {
            if (action instanceof AbstractC43754b.f) {
                getViewmodel().showPriceSummaryBottomSheet((AbstractC43754b.f) action);
                return;
            } else {
                if (action instanceof AbstractC43754b.NavigateToLodgingCheckoutAction) {
                    throw new IllegalStateException("Invalid BottomBarExternalLaunch action in HotelDetailView. NavigateToLodgingCheckoutAction is unsupported in HotelDetailView since BottomBarInputConfig.requestLodgingPrepareCheckoutFromSharedUi is false. BottomBarExternalLaunch.CheckoutButtonHandler event should be sent instead.");
                }
                return;
            }
        }
        C78546a.b bVarM246645k = C78546a.INSTANCE.m246645k("VRDIFF-1428");
        AbstractC43754b.h hVar = (AbstractC43754b.h) action;
        g33 targetRef = hVar.getTargetRef();
        String rawValue = targetRef != null ? targetRef.getRawValue() : null;
        bVarM246645k.mo246641g("Bottom Bar unknown action with Ref:" + rawValue + " and rateplan:" + hVar.getRatePlan(), new Object[0]);
    }

    public final boolean isAboutThisPropertyVisible$hotels_release() {
        return getContentView().isSharedUIContainerInBounds(getScreenSize().y - C10637Ui.getStatusBarHeight(getContext()), toolbarHeightOffset(), getContentView().getPropertyContentComposeView());
    }

    public final void launchDeepLinkWebViewActivity(@NotNull String launchUrl) {
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        Intent intent = new Intent();
        intent.setClassName(getContext(), "com.expedia.bookings.activity.DeepLinkWebViewActivity");
        intent.putExtra(Constants.ARG_USE_WEB_VIEW_TITLE, true);
        intent.putExtra(Constants.ARG_URL, launchUrl);
        C0149a.startActivity(getContext(), intent, null);
    }

    public final void onDestroy() {
        resetViews();
        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = getHotelDetailsLodgingToolbar();
        if (hotelDetailsLodgingToolbar != null) {
            hotelDetailsLodgingToolbar.onDestroy();
            setHotelDetailsLodgingToolbar(null);
        }
        ViewOnClickExtensionsKt.clearOnClickListener(getResortFeeWidget().getFeeIcon());
        this.compositeDisposable.dispose();
        getContentView().onDestroy();
        getViewmodel().onDestroy();
    }

    public final void openFullscreenGallery(@NotNull String roomCode, int startIndex, boolean fromRoomDetails) {
        Intrinsics.checkNotNullParameter(roomCode, "roomCode");
        addGalleryExtrasAndStart(new Intent(getContext(), (Class<?>) HotelDetailGalleryActivity.class), roomCode, startIndex, fromRoomDetails);
    }

    public final void openGalleryGrid(@NotNull String roomCode, int startIndex, boolean fromRoomDetails) {
        Intrinsics.checkNotNullParameter(roomCode, "roomCode");
        addGalleryExtrasAndStart(new Intent(getContext(), (Class<?>) HotelGalleryGridActivity.class), roomCode, startIndex, fromRoomDetails);
        getViewmodel().trackHotelDetailGalleryClick(fromRoomDetails);
    }

    public final void refresh() {
        getDetailContainer().setOnScrollChangeListener(this.scrollListener);
        getBottomPriceBarComposeView().setTranslationY(0.0f);
        getDetailContainer().post(new Runnable() { // from class: com.expedia.hotels.infosite.details.z
            @Override // java.lang.Runnable
            public final void run() {
                HotelDetailView.refresh$lambda$8(this.f52687d);
            }
        });
        refreshBanners();
    }

    public final void resetViews() {
        HotelInfoToolbarViewModel viewmodel;
        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar;
        NewGrowthViewModel growthViewModel = getViewmodel().getGrowthViewModel();
        if (growthViewModel != null) {
            growthViewModel.clearShare();
        }
        getDetailContainer().setOnScrollChangeListener(null);
        getResortFeeWidget().setVisibility(8);
        getContentView().resetViews();
        getContentView().updateSpacer(getStickyRoomSizeMinusShadow());
        hideResortAndSelectRoom();
        getGalleryView().setGalleryItems(new ArrayList<>(), true);
        this.deepestImageScrollDepth = Integer.MIN_VALUE;
        getViewmodel().updateLodgingStatusBar(false);
        getProhibitionMessagingView().setVisibility(8);
        getTravelBannersParentLayout().setVisibility(8);
        if (getViewmodel().getIsSRPToPDPExperienceVariant() && (hotelDetailsLodgingToolbar = getHotelDetailsLodgingToolbar()) != null) {
            hotelDetailsLodgingToolbar.cleanupShareDataButton();
        }
        if (getViewmodel().getIsPdpDuetSurveyVariant() && getViewmodel().isEnableQualtricsSdkVariant()) {
            this.duetSurveyTriggered = false;
        }
        getViewmodel().setOffersReady(false);
        getViewmodel().setDuetSurveyIsLogged(false);
        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = getHotelDetailsLodgingToolbar();
        if (hotelDetailsLodgingToolbar2 == null || (viewmodel = hotelDetailsLodgingToolbar2.getViewmodel()) == null) {
            return;
        }
        viewmodel.refreshToolboxState();
    }

    public final void scrollToRoom$hotels_release(boolean animate) {
        float absContainerScrollPosition;
        float f14;
        if (getContentView().getRoomContainerScrollPosition() - toolbarHeightOffset() <= 0.0f || getContentView().getAbsContainerScrollPosition() - toolbarHeightOffset() > 0.0f) {
            absContainerScrollPosition = getContentView().getAbsContainerScrollPosition();
            f14 = toolbarHeightOffset();
        } else {
            absContainerScrollPosition = getContentView().getRoomContainerScrollPosition();
            f14 = toolbarHeightOffset();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getDetailContainer().getScrollY(), (int) ((absContainerScrollPosition - f14) + getDetailContainer().getScrollY()));
        valueAnimatorOfInt.setDuration(animate ? this.selectRoomAnimation : 0L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.expedia.hotels.infosite.details.d0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HotelDetailView.scrollToRoom$lambda$10(this.f52588d, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
        AccessibilityUtil.delayedFocusToView(getResortFeeWidget(), 500L);
        getContentView().focusRoomsForAlly(C15181R.id.resort_fee_widget);
    }

    public final void scrollToRoomHeading$hotels_release() {
        int selectRoomHeaderScrollPosition;
        boolean zIsVrBrand = getViewmodel().isVrBrand();
        if (zIsVrBrand) {
            selectRoomHeaderScrollPosition = getContentView().getPropertyPriceSummaryScrollPositionVR();
        } else {
            if (zIsVrBrand) {
                throw new NoWhenBranchMatchedException();
            }
            selectRoomHeaderScrollPosition = getContentView().getSelectRoomHeaderScrollPosition();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getDetailContainer().getScrollY(), (int) ((selectRoomHeaderScrollPosition - toolbarHeightOffset()) + getDetailContainer().getScrollY()));
        valueAnimatorOfInt.setDuration(this.selectRoomAnimation);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.expedia.hotels.infosite.details.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HotelDetailView.scrollToRoomHeading$lambda$12$lambda$11(this.f52675d, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    public final void setBottomBarAnimators$hotels_release() {
        this.bottomButtonInAnimator = ObjectAnimator.ofFloat(getBottomPriceBarComposeView(), "translationY", this.bottomButtonContainerHeight * 1.5f, 0.0f).setDuration(this.animationDuration);
        this.bottomButtonOutAnimator = ObjectAnimator.ofFloat(getBottomPriceBarComposeView(), "translationY", 0.0f, this.bottomButtonContainerHeight * 1.5f).setDuration(this.animationDuration);
    }

    public final void setDeepestImageScrollDepth(int i14) {
        this.deepestImageScrollDepth = i14;
    }

    public final void setDuetSurveyTriggered$hotels_release(boolean z14) {
        this.duetSurveyTriggered = z14;
    }

    public final void setFullWidthButtonVisibilities$hotels_release() {
        ObjectAnimator objectAnimator;
        getContentView().handleScrollWithOffset(toolbarHeightOffset());
        if (getViewmodel().isHotelOffersResponseInitialized() && !getViewmodel().getHotelOffersResponse().isPackage) {
            resortAnimation();
        }
        boolean z14 = false;
        boolean z15 = getViewmodel().isHotelOffersResponseInitialized() && getViewmodel().isSuvrTemplate();
        boolean z16 = getViewmodel().isVrBrand() && !getViewmodel().isMuvrTemplate();
        if (z15 || z16) {
            ObjectAnimator objectAnimator2 = this.bottomButtonInAnimator;
            if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.bottomButtonInAnimator) != null) {
                objectAnimator.cancel();
            }
            getBottomPriceBarComposeView().setTranslationY(0.0f);
            return;
        }
        float translationY = getBottomPriceBarComposeView().getTranslationY();
        int height = getBottomPriceBarComposeView().getHeight();
        boolean z17 = translationY == 0.0f;
        int i14 = this.bottomButtonContainerHeight;
        boolean z18 = (translationY >= ((float) i14) / ((float) 2) && i14 > 0) || translationY >= ((float) height);
        boolean z19 = getContentView().getAbsSharedUIView().getVisibility() == 0 && areABsRoomsVisible$hotels_release();
        if (getContentView().getAbsSharedUIView().getVisibility() != 0 && areRoomsVisible$hotels_release()) {
            z14 = true;
        }
        ObjectAnimator objectAnimator3 = this.bottomButtonInAnimator;
        ObjectAnimator objectAnimator4 = this.bottomButtonOutAnimator;
        if (objectAnimator3 == null || objectAnimator4 == null) {
            return;
        }
        if (getViewmodel().isVrBrand() && getViewmodel().isMuvrTemplate()) {
            if (!objectAnimator3.isRunning() && !z17 && !z19) {
                objectAnimator3.start();
                return;
            } else {
                if (objectAnimator4.isRunning() || z18 || !z19) {
                    return;
                }
                objectAnimator4.start();
                return;
            }
        }
        if (!objectAnimator3.isRunning() && !z17 && !setFullWidthButtonVisibilities$roomsUiVisible(z19, z14) && !Intrinsics.m123810e(getViewmodel().isDatelessObservable().m246049e(), Boolean.TRUE)) {
            objectAnimator3.start();
            return;
        }
        if (objectAnimator4.isRunning() || z18 || !setFullWidthButtonVisibilities$roomsUiVisible(z19, z14)) {
            return;
        }
        Boolean boolM246049e = getViewmodel().getAllRoomsSoldOut().m246049e();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.m123810e(boolM246049e, bool) || Intrinsics.m123810e(getViewmodel().isDatelessObservable().m246049e(), bool) || !getViewmodel().isHotelOffersResponseInitialized() || getViewmodel().getHotelOffersResponse().singleUnitOffer != null) {
            return;
        }
        objectAnimator4.start();
    }

    public final void setHotelDetailsLodgingToolbar(HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar) {
        this._hotelDetailsLodgingToolbar = hotelDetailsLodgingToolbar;
    }

    public final void setPriceAlertsToasts() {
        if (getViewmodel().shouldShowPriceAlertsComponents()) {
            C84086k.m264625d(getViewmodel().getCoroutineScope(), C84060e1.m264496c(), null, new C152381(null), 2, null);
        }
    }

    public final void setToolbarSubscriptions() {
        C78332b<TripsViewData> showSnackBarSubject;
        InterfaceC83962c interfaceC83962cSubscribe;
        C78332b<Boolean> showLoaderSubject;
        InterfaceC83962c interfaceC83962cSubscribe2;
        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = getHotelDetailsLodgingToolbar();
        if (hotelDetailsLodgingToolbar != null && (showLoaderSubject = hotelDetailsLodgingToolbar.getShowLoaderSubject()) != null && (interfaceC83962cSubscribe2 = showLoaderSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setToolbarSubscriptions.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                HotelDetailView.this.getHotelDetailsLoader().setVisibility(bool.booleanValue() ? 0 : 8);
            }
        })) != null) {
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        }
        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = getHotelDetailsLodgingToolbar();
        if (hotelDetailsLodgingToolbar2 == null || (showSnackBarSubject = hotelDetailsLodgingToolbar2.getShowSnackBarSubject()) == null || (interfaceC83962cSubscribe = showSnackBarSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setToolbarSubscriptions.2
            @Override // zs3.InterfaceC88517g
            public final void accept(TripsViewData tripsViewData) {
                TripsView.TripsSideEffect tripsSideEffect;
                TripsChangeSaveItemState tripsChangeSaveItemState;
                if (tripsViewData.getStatus() == xz3.f206464h) {
                    List<TripsView.TripsSideEffect> listM116741d = tripsViewData.m116741d();
                    if (listM116741d != null && (tripsSideEffect = (TripsView.TripsSideEffect) CollectionsKt.firstOrNull(listM116741d)) != null && (tripsChangeSaveItemState = tripsSideEffect.getTripsChangeSaveItemState()) != null && tripsChangeSaveItemState.getSaveItemId() != null) {
                        HotelDetailView.this.getViewmodel().refreshProperty();
                    }
                    HotelDetailView.this.getViewmodel().getTripsViewDataObservable().onNext(tripsViewData);
                }
                TripsViewDataHandler tripsViewDataHandler = HotelDetailView.this.tripsViewDataHandler;
                if (tripsViewDataHandler == null) {
                    Intrinsics.m123828w("tripsViewDataHandler");
                    tripsViewDataHandler = null;
                }
                View rootView = HotelDetailView.this.getRootView();
                Intrinsics.m123812g(rootView);
                Intrinsics.m123812g(tripsViewData);
                tripsViewDataHandler.handle(rootView, HotelDetailView.this.getSnackbarAnchorView(), tripsViewData);
            }
        })) == null) {
            return;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    public final void setUp(@NotNull ToolbarDuetSurveyImpl toolbarDuetSurveyImpl, @NotNull TnLEvaluator tnLEvaluator, @NotNull HotelLauncher hotelLauncher, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull QualtricsSurvey qualtrics, @NotNull UserState userState, @NotNull BaseHotelDetailViewModel viewmodel) {
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyImpl, "toolbarDuetSurveyImpl");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(qualtrics, "qualtrics");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(viewmodel, "viewmodel");
        this.toolbarDuetSurveyImpl = toolbarDuetSurveyImpl;
        this.tnLEvaluator = tnLEvaluator;
        this.hotelLauncher = hotelLauncher;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.qualtrics = qualtrics;
        this.userState = userState;
        setViewmodel(viewmodel);
    }

    public final void setUpAddCollectionContainer$hotels_release() {
        InterfaceC83962c interfaceC83962cSubscribe = getViewmodel().getHotelInfoToolbarViewModel().getAddToCollectionObserver().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$setUpAddCollectionContainer$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (!bool.booleanValue()) {
                    this.this$0.getAddCollectionContainer().setVisibility(8);
                    return;
                }
                final C36723b4 affiliateViewModel = this.this$0.getViewmodel().getHotelInfoToolbarViewModel().getAffiliateViewModel();
                this.this$0.getAddCollectionContainer().setVisibility(0);
                ComposeView addCollectionContainer = this.this$0.getAddCollectionContainer();
                final HotelDetailView hotelDetailView = this.this$0;
                addCollectionContainer.setContent(C76975c.m241306c(-1616593653, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$setUpAddCollectionContainer$1.1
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
                            C3049b.m12472S(-1616593653, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setUpAddCollectionContainer.<anonymous>.<anonymous> (HotelDetailView.kt:658)");
                        }
                        final HotelDetailView hotelDetailView2 = hotelDetailView;
                        final C36723b4 c36723b4 = affiliateViewModel;
                        kotlin.Function0.m31516e(C76975c.m241308e(595491365, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setUpAddCollectionContainer.1.1.1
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
                                    C3049b.m12472S(595491365, i15, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setUpAddCollectionContainer.<anonymous>.<anonymous>.<anonymous> (HotelDetailView.kt:659)");
                                }
                                AbstractC53500u1<InterfaceC44157c> abstractC53500u1M138993c = C44156b.m138993c();
                                ToolbarDuetSurveyImpl toolbarDuetSurveyImpl = hotelDetailView2.toolbarDuetSurveyImpl;
                                if (toolbarDuetSurveyImpl == null) {
                                    Intrinsics.m123828w("toolbarDuetSurveyImpl");
                                    toolbarDuetSurveyImpl = null;
                                }
                                C53504v1<InterfaceC44157c> c53504v1M167645d = abstractC53500u1M138993c.m167645d(toolbarDuetSurveyImpl);
                                final C36723b4 c36723b42 = c36723b4;
                                C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-1164087579, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setUpAddCollectionContainer.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                        invoke(interfaceC3048a3, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                        if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                            interfaceC3048a3.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(-1164087579, i16, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setUpAddCollectionContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailView.kt:662)");
                                        }
                                        C34850i.m104231o(c36723b42, interfaceC3048a3, C36723b4.f141033C);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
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
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    public final void setViewmodel(@NotNull BaseHotelDetailViewModel baseHotelDetailViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[25], baseHotelDetailViewModel);
    }

    public final void setupPriceAlertBottomSheet() {
        if (getViewmodel().shouldShowPriceAlertsComponents()) {
            C84086k.m264625d(getViewmodel().getCoroutineScope(), C84060e1.m264496c(), null, new C152451(null), 2, null);
        }
    }

    public final void setupShareSheetAction(final String regionId, final boolean shouldShowShareSheet) {
        if (shouldShowShareSheet) {
            getShareSheetAction().setVisibility(0);
        }
        getShareSheetAction().setContent(C76975c.m241306c(-319002409, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.HotelDetailView.setupShareSheetAction.1

            /* compiled from: HotelDetailView.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$setupShareSheetAction$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ String $regionId;
                final /* synthetic */ boolean $shouldShowShareSheet;
                final /* synthetic */ HotelDetailView this$0;

                public AnonymousClass1(boolean z14, HotelDetailView hotelDetailView, String str) {
                    this.$shouldShowShareSheet = z14;
                    this.this$0 = hotelDetailView;
                    this.$regionId = str;
                }

                private static final boolean invoke$lambda$0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
                    return interfaceC53426d3.getValue().booleanValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1(HotelDetailView hotelDetailView) {
                    HotelInfoToolbarViewModel viewmodel;
                    GrowthShareViewModel shareViewModel;
                    HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = hotelDetailView.getHotelDetailsLodgingToolbar();
                    if (hotelDetailsLodgingToolbar != null && (viewmodel = hotelDetailsLodgingToolbar.getViewmodel()) != null && (shareViewModel = viewmodel.getShareViewModel()) != null) {
                        shareViewModel.setValueToShowShareSheet(false);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    HotelInfoToolbarViewModel viewmodel;
                    GrowthShareViewModel shareViewModel;
                    HotelInfoToolbarViewModel viewmodel2;
                    GrowthShareViewModel shareViewModel2;
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-270904975, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setupShareSheetAction.<anonymous>.<anonymous> (HotelDetailView.kt:618)");
                    }
                    InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(Boolean.valueOf(this.$shouldShowShareSheet), interfaceC3048a, 0);
                    interfaceC3048a.mo12271u(1236854483);
                    final HotelDetailView hotelDetailView = this.this$0;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion.m12453a()) {
                        objMo12199O = new Function0() { // from class: com.expedia.hotels.infosite.details.j0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HotelDetailView.C152471.AnonymousClass1.invoke$lambda$2$lambda$1(hotelDetailView);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function0 function0 = (Function0) objMo12199O;
                    interfaceC3048a.mo12262r();
                    if (invoke$lambda$0(interfaceC53426d3M167631r)) {
                        xx1 xx1Var = xx1.f206408l;
                        sk3 sk3Var = sk3.f200869l;
                        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                        AbstractC46506w0.Present presentM146518b = companion2.m146518b(Constants.OPTIONAL_PAGE_ID_HOTEL_PDP);
                        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = this.this$0.getHotelDetailsLodgingToolbar();
                        List<UserSelectedFiltersInput> filters = null;
                        AbstractC46506w0.Present presentM146518b2 = companion2.m146518b((hotelDetailsLodgingToolbar == null || (viewmodel2 = hotelDetailsLodgingToolbar.getViewmodel()) == null || (shareViewModel2 = viewmodel2.getShareViewModel()) == null) ? null : shareViewModel2.getPropertyId());
                        AbstractC46506w0.Present presentM146518b3 = companion2.m146518b(this.$regionId);
                        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar2 = this.this$0.getHotelDetailsLodgingToolbar();
                        if (hotelDetailsLodgingToolbar2 != null && (viewmodel = hotelDetailsLodgingToolbar2.getViewmodel()) != null && (shareViewModel = viewmodel.getShareViewModel()) != null) {
                            filters = shareViewModel.getFilters();
                        }
                        ShareDestinationContextInput shareDestinationContextInput = new ShareDestinationContextInput(null, null, companion2.m146518b(filters), presentM146518b2, presentM146518b3, null, 35, null);
                        interfaceC3048a.mo12271u(1236895826);
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (objMo12199O2 == companion.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.hotels.infosite.details.k0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.f159932a;
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C65876c.m206783b(xx1Var, shareDestinationContextInput, null, sk3Var, presentM146518b, null, null, null, null, null, false, null, null, null, null, (Function0) objMo12199O2, function0, interfaceC3048a, 3078, 1794048, 16356);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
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
                    C3049b.m12472S(-319002409, i14, -1, "com.expedia.hotels.infosite.details.HotelDetailView.setupShareSheetAction.<anonymous> (HotelDetailView.kt:617)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(-270904975, true, new AnonymousClass1(shouldShowShareSheet, this, regionId), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    public final void shouldTriggerDUETSurvey$hotels_release() {
        if (isAboutThisPropertyVisible$hotels_release() && !this.duetSurveyTriggered && getViewmodel().getOffersReady()) {
            if (!getViewmodel().getIsPdpDuetSurveyVariant() || !getViewmodel().isEnableQualtricsSdkVariant()) {
                if (getViewmodel().getDuetSurveyIsLogged()) {
                    return;
                }
                getViewmodel().logPdpDuetSurvey();
                getViewmodel().setDuetSurveyIsLogged(true);
                return;
            }
            getViewmodel().logPdpDuetSurvey();
            getViewmodel().setDuetSurveyIsLogged(true);
            this.duetSurveyTriggered = true;
            QualtricsSurvey qualtricsSurvey = this.qualtrics;
            QualtricsSurvey qualtricsSurvey2 = null;
            if (qualtricsSurvey == null) {
                Intrinsics.m123828w("qualtrics");
                qualtricsSurvey = null;
            }
            qualtricsSurvey.changeInitializationDelay(0L);
            QualtricsSurvey qualtricsSurvey3 = this.qualtrics;
            if (qualtricsSurvey3 == null) {
                Intrinsics.m123828w("qualtrics");
                qualtricsSurvey3 = null;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            kotlin.Pair pairM122991a = TuplesKt.m122991a(QualtricsProperty.VIEW.getKey(), getViewmodel().getIsPackage() ? Constants.LODGING_PDP_PACKAGE_VIEW : Constants.LODGING_PDP_VIEW);
            String key = QualtricsProperty.SURVEY.getKey();
            String brandName = getViewmodel().getBrandName();
            Locale locale = Locale.ROOT;
            String lowerCase = brandName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            kotlin.Pair pairM122991a2 = TuplesKt.m122991a(key, C41405k.m130407J(Constants.LODGING_PDP_SURVEY, "{brand}", lowerCase, false, 4, null));
            kotlin.Pair pairM122991a3 = TuplesKt.m122991a(QualtricsProperty.LOCALE.getKey(), getViewmodel().getLocale().getLanguage() + "_" + getViewmodel().getLocale().getCountry());
            kotlin.Pair pairM122991a4 = TuplesKt.m122991a(QualtricsProperty.LOB.getKey(), getViewmodel().getIsPackage() ? Constants.PACKAGES_LOB_SURVEY : Constants.LODGING_LOB_SURVEY);
            String key2 = QualtricsProperty.APP.getKey();
            String lowerCase2 = getViewmodel().getBrandName().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            kotlin.Pair pairM122991a5 = TuplesKt.m122991a(key2, lowerCase2);
            String key3 = QualtricsProperty.LOYALTY.getKey();
            UserState userState = this.userState;
            if (userState == null) {
                Intrinsics.m123828w("userState");
                userState = null;
            }
            qualtricsSurvey3.addQualtricsProperties(context, C41063f.m123530q(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, TuplesKt.m122991a(key3, C85702b.m269157a(userState.getLoyaltyTierName(), ""))));
            QualtricsSurvey qualtricsSurvey4 = this.qualtrics;
            if (qualtricsSurvey4 == null) {
                Intrinsics.m123828w("qualtrics");
            } else {
                qualtricsSurvey2 = qualtricsSurvey4;
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            qualtricsSurvey2.showSurvey(context2, getViewmodel().isVrBrand() ? Constants.SURVEY_ID_PDP_VRBO : "SV_2fo2DmHV2phVPOS", getInterceptId());
        }
    }

    public final void showBannerTopOrBottom(ShareParams shareBannerParams) {
        getViewmodel().getShareBannerProvider().getShareBannerViewModel().setShowValue(true);
        String str = getViewmodel().getIsPackage() ? Constants.PAGE_NAME_PACKAGE_PDP : Constants.PAGE_NAME_HOTEL_PDP;
        String str2 = getViewmodel().getHotelPDPBannerHelper().isVariantOne() ? HotelPDPBannerHelperImpl.TOP_BANNER : HotelPDPBannerHelperImpl.BOTTOM_BANNER;
        ShareBannerViewModel.DefaultImpls.trackImpressionEvent$default(getViewmodel().getShareBannerProvider().getShareBannerViewModel(), str, null, str2, 2, null);
        final InterfaceC76973a interfaceC76973aM241306c = C76975c.m241306c(-510686631, true, new HotelDetailView$showBannerTopOrBottom$content$1(this, str, getViewmodel().getGrowthViewModel().getSocialShareButtonForScreenshotBannerData(Constants.OPTIONAL_PAGE_ID_HOTEL_PDP), str2, shareBannerParams));
        if (!getViewmodel().getHotelPDPBannerHelper().isCrasherFixControl()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.expedia.hotels.infosite.details.y
                @Override // java.lang.Runnable
                public final void run() {
                    HotelDetailView.showBannerTopOrBottom$lambda$5(this.f52685d, interfaceC76973aM241306c);
                }
            });
            return;
        }
        if (getViewmodel().getHotelPDPBannerHelper().isVariantOne()) {
            launchShareBanner(getShareBannerTop(), interfaceC76973aM241306c);
            return;
        }
        if (getViewmodel().getHotelPDPBannerHelper().isVariantTwo() && getViewmodel().isVrBrand()) {
            launchShareBanner(getShareBannerBottom(), interfaceC76973aM241306c);
        } else {
            if (!getViewmodel().getHotelPDPBannerHelper().isVariantTwo() || getViewmodel().isVrBrand()) {
                return;
            }
            launchShareBanner(getShareBannerBottom(), interfaceC76973aM241306c);
        }
    }

    public final void testOnlySetBottomContainerHeight$hotels_release(int testValue) {
        this.bottomButtonContainerHeight = testValue;
    }

    public final void updateDummyViewBackground$hotels_release(@NotNull EnumC54975x toolbarType) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        getDummyBackgroundView().setBackgroundColor(getContext().getResources().getColor((toolbarType == EnumC54975x.f217496e || toolbarType == EnumC54975x.f217497f) ? C18515R.color.toolbar__background_color : C10001R.color.transparent, getContext().getTheme()));
    }

    public static /* synthetic */ void getContentView$annotations() {
    }

    public static /* synthetic */ void getDeepestImageScrollDepth$annotations() {
    }

    public static /* synthetic */ void getDetailContainer$annotations() {
    }

    public static /* synthetic */ void getPdpToolbarComposeView$annotations() {
    }

    public static /* synthetic */ void getProductCarousel$annotations() {
    }

    public static /* synthetic */ void getShareBannerBottom$annotations() {
    }

    public static /* synthetic */ void getShareBannerTop$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupDummyBackgroundView$lambda$15$lambda$14(View view) {
    }
}
