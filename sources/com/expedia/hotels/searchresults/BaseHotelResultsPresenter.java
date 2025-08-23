package com.expedia.hotels.searchresults;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import androidx.compose.p019ui.platform.ComposeView;
import com.egcomponents.stepIndicator.price.StepIndicatorWithPriceWidget;
import com.expedia.account.user.IUserStateManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelSearchResponse;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.graphics.ArrowXDrawable;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.searchresults.packages.PackagesHotelResultsConfig;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler;
import com.expedia.hotels.utils.HotelEventsUtil;
import com.expedia.hotels.utils.HotelExposureInputs;
import com.expedia.hotels.utils.HotelUiUtil;
import com.expedia.hotels.widget.HotelResultsInfoWebView;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import hz2.C33416e;
import jr3.C37921a;
import kb2.TripsViewData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import mr1.C53098g;
import org.jetbrains.annotations.NotNull;
import p423m3.C46023c1;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: BaseHotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\n*\bõ\u0001ý\u0001\u0080\u0002\u0090\u0002\b'\u0018\u00002\u00020\u0001:\u0006\u0096\u0002\u0097\u0002\u0098\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u0016J\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\u0016J\r\u0010 \u001a\u00020\n¢\u0006\u0004\b \u0010\u0016J\u0017\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\"\u0010\u001eJ\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\u0016J\u000f\u0010%\u001a\u00020\nH\u0017¢\u0006\u0004\b%\u0010\u0016J\u000f\u0010&\u001a\u00020\nH\u0014¢\u0006\u0004\b&\u0010\u0016J\r\u0010'\u001a\u00020\n¢\u0006\u0004\b'\u0010\u0016J\u0015\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0018¢\u0006\u0004\b)\u0010\u001eJ\u000f\u0010*\u001a\u00020\nH\u0017¢\u0006\u0004\b*\u0010\u0016J\r\u0010+\u001a\u00020\u0011¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\n¢\u0006\u0004\b-\u0010\u0016J\u001d\u00100\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0018¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\n¢\u0006\u0004\b2\u0010\u0016J\u0015\u00105\u001a\u00020\n2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\nH&¢\u0006\u0004\b7\u0010\u0016JÕ\u0001\u0010g\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R2\u0006\u0010U\u001a\u00020T2\u0006\u0010W\u001a\u00020V2\u0006\u0010Y\u001a\u00020X2\u0006\u0010[\u001a\u00020Z2\u0006\u0010]\u001a\u00020\\2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`2\b\u0010c\u001a\u0004\u0018\u00010b2\b\b\u0002\u0010e\u001a\u00020d2\b\b\u0002\u0010f\u001a\u00020\u0018H&¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\nH&¢\u0006\u0004\bi\u0010\u0016J\u000f\u0010j\u001a\u00020\nH&¢\u0006\u0004\bj\u0010\u0016J\u000f\u0010k\u001a\u00020\nH&¢\u0006\u0004\bk\u0010\u0016J\u000f\u0010l\u001a\u00020\nH&¢\u0006\u0004\bl\u0010\u0016J\u000f\u0010m\u001a\u00020\nH&¢\u0006\u0004\bm\u0010\u0016J\u000f\u0010o\u001a\u00020nH&¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\nH&¢\u0006\u0004\bq\u0010\u0016R\u001b\u0010w\u001a\u00020r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u001b\u0010|\u001a\u00020x8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\by\u0010t\u001a\u0004\bz\u0010{R\u001b\u0010\u007f\u001a\u00020x8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b}\u0010t\u001a\u0004\b~\u0010{R\u001e\u0010\u0082\u0001\u001a\u00020x8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010t\u001a\u0005\b\u0081\u0001\u0010{R \u0010\u0087\u0001\u001a\u00030\u0083\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010t\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u008a\u0001\u001a\u00020x8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010t\u001a\u0005\b\u0089\u0001\u0010{R'\u0010\u008b\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010\u001a\"\u0005\b\u008e\u0001\u0010\u001eR'\u0010\u008f\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u008f\u0001\u0010\u008c\u0001\u001a\u0005\b\u008f\u0001\u0010\u001a\"\u0005\b\u0090\u0001\u0010\u001eR+\u0010\u0091\u0001\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001b\u0010\u0097\u0001\u001a\u00020\u00118\u0006¢\u0006\u000f\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0005\b\u0099\u0001\u0010,R\u001e\u0010\u009c\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010t\u001a\u0005\b\u009b\u0001\u0010\u0010R \u0010¡\u0001\u001a\u00030\u009d\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u009e\u0001\u0010t\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001e\u0010¤\u0001\u001a\u00020x8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¢\u0001\u0010t\u001a\u0005\b£\u0001\u0010{R!\u0010ª\u0001\u001a\u00030¥\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R2\u0010¬\u0001\u001a\u000b\u0012\u0004\u0012\u00020\n\u0018\u00010«\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R(\u0010²\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0005\b¶\u0001\u0010\fR'\u0010·\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b·\u0001\u0010\u0098\u0001\u001a\u0005\b¸\u0001\u0010,\"\u0005\b¹\u0001\u0010\u0014R'\u0010º\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bº\u0001\u0010\u008c\u0001\u001a\u0005\b»\u0001\u0010\u001a\"\u0005\b¼\u0001\u0010\u001eR'\u0010½\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b½\u0001\u0010\u008c\u0001\u001a\u0005\b¾\u0001\u0010\u001a\"\u0005\b¿\u0001\u0010\u001eR4\u0010Â\u0001\u001a\r Á\u0001*\u0005\u0018\u00010À\u00010À\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R.\u0010Ê\u0001\u001a\u0014\u0012\u000f\u0012\r Á\u0001*\u0005\u0018\u00010É\u00010É\u00010È\u00018\u0006¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R,\u0010Î\u0001\u001a\u0012\u0012\r\u0012\u000b Á\u0001*\u0004\u0018\u00010\u00180\u00180È\u00018\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010Ë\u0001\u001a\u0006\bÏ\u0001\u0010Í\u0001R,\u0010Ð\u0001\u001a\u0012\u0012\r\u0012\u000b Á\u0001*\u0004\u0018\u00010\n0\n0È\u00018\u0006¢\u0006\u0010\n\u0006\bÐ\u0001\u0010Ë\u0001\u001a\u0006\bÑ\u0001\u0010Í\u0001R.\u0010Ò\u0001\u001a\u0014\u0012\u000f\u0012\r Á\u0001*\u0005\u0018\u00010É\u00010É\u00010È\u00018\u0006¢\u0006\u0010\n\u0006\bÒ\u0001\u0010Ë\u0001\u001a\u0006\bÓ\u0001\u0010Í\u0001R.\u0010Õ\u0001\u001a\u0014\u0012\u000f\u0012\r Á\u0001*\u0005\u0018\u00010Ô\u00010Ô\u00010È\u00018\u0006¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Ë\u0001\u001a\u0006\bÖ\u0001\u0010Í\u0001R.\u0010Ø\u0001\u001a\u0014\u0012\u000f\u0012\r Á\u0001*\u0005\u0018\u00010×\u00010×\u00010È\u00018\u0006¢\u0006\u0010\n\u0006\bØ\u0001\u0010Ë\u0001\u001a\u0006\bÙ\u0001\u0010Í\u0001R(\u0010Ú\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÚ\u0001\u0010³\u0001\u001a\u0006\bÛ\u0001\u0010µ\u0001\"\u0005\bÜ\u0001\u0010\fR*\u0010Þ\u0001\u001a\u00030Ý\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R\u001d\u0010å\u0001\u001a\u00030ä\u00018\u0006¢\u0006\u0010\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R'\u0010é\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bé\u0001\u0010\u008c\u0001\u001a\u0005\bê\u0001\u0010\u001a\"\u0005\bë\u0001\u0010\u001eR5\u0010ô\u0001\u001a\u00030ì\u00012\b\u0010í\u0001\u001a\u00030ì\u00018F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R\u0018\u0010ö\u0001\u001a\u00030õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u001d\u0010ù\u0001\u001a\u00030ø\u00018\u0006¢\u0006\u0010\n\u0006\bù\u0001\u0010ú\u0001\u001a\u0006\bû\u0001\u0010ü\u0001R\u0018\u0010þ\u0001\u001a\u00030ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u0018\u0010\u0081\u0002\u001a\u00030\u0080\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R'\u0010\u0083\u0002\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0083\u0002\u0010\u008c\u0001\u001a\u0005\b\u0083\u0002\u0010\u001a\"\u0005\b\u0084\u0002\u0010\u001eR'\u0010\u0085\u0002\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0085\u0002\u0010\u008c\u0001\u001a\u0005\b\u0085\u0002\u0010\u001a\"\u0005\b\u0086\u0002\u0010\u001eR(\u0010\u0087\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0087\u0002\u0010³\u0001\u001a\u0006\b\u0088\u0002\u0010µ\u0001\"\u0005\b\u0089\u0002\u0010\fR'\u0010\u008b\u0002\u001a\u00030\u008a\u00028\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u008b\u0002\u0010\u008c\u0002\u0012\u0005\b\u008f\u0002\u0010\u0016\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0018\u0010\u0091\u0002\u001a\u00030\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R\u0013\u0010\u0093\u0002\u001a\u00020\u00188F¢\u0006\u0007\u001a\u0005\b\u0093\u0002\u0010\u001aR\u0016\u0010\u0095\u0002\u001a\u00020\u00188 X \u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0002\u0010\u001a¨\u0006\u0099\u0002"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "hotelListSize", "", "doAccessibilityForFilters", "(I)V", "announceNumberFilteredResults", "Landroid/view/View;", "getFilterPillView", "()Landroid/view/View;", "", "newTranslationY", "animateFab", "(F)V", "onHotelResults", "()V", "showUnfilteredResults", "", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "()Z", "setUpBase", "showMapView", "switchViews", "(Z)V", "translatePillViewToBottom", "translatePillViewToMapCardTop", "isMapView", "setStepIndicatorVisibility$hotels_release", "setStepIndicatorVisibility", "setupToolbar", "onDestroy", "onFinishInflate", "showDefault", "obscured", "onMapObscurityChanged", "showLoading", "compareSheetOffset", "()F", "animationStart", PhoneLaunchActivity.TAG, "forward", "animationUpdate", "(FZ)V", "animationFinalize", "", "newState", "showWithTracking", "(Ljava/lang/Object;)V", "inflate", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "webCheckoutCookieManager", "Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "viewModel", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "hotelExposureInputs", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "recentActivitiesAnalyticsHandler", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "webViewHeaderProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posProvider", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lcom/expedia/hotels/utils/HotelEventsUtil;", "hotelEventUtil", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "Lcom/expedia/hotels/searchresults/packages/PackagesHotelResultsConfig;", "packagesHotelResultsConfig", "appOpenedFromDeepLink", "setUp", "(Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;Lcom/expedia/hotels/searchresults/HotelResultsViewModel;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/hotels/utils/HotelExposureInputs;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/SearchFormLogHelper;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/hotels/utils/HotelEventsUtil;Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/hotels/searchresults/packages/PackagesHotelResultsConfig;Z)V", "trackMapLoad", "trackMapLoadFromPill", "trackMapLoadFromSwipe", "trackMapLoadFromWidget", "trackMapToList", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLineOfBusiness", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "setUpInfoWebViewModel", "Landroid/widget/LinearLayout;", "hotelResultsView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getHotelResultsView", "()Landroid/widget/LinearLayout;", "hotelResultsView", "Landroidx/compose/ui/platform/ComposeView;", "srpToolbarComposeView$delegate", "getSrpToolbarComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "srpToolbarComposeView", "srpComposeView$delegate", "getSrpComposeView", "srpComposeView", "srpMapComposeView$delegate", "getSrpMapComposeView", "srpMapComposeView", "Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", "stepIndicator$delegate", "getStepIndicator", "()Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", "stepIndicator", "loadingOverlay$delegate", "getLoadingOverlay", "loadingOverlay", "srpLoading", "Z", "getSrpLoading", "setSrpLoading", "isDetailToResultTransition", "setDetailToResultTransition", "lastVisibleMapCardHeight", "Ljava/lang/Integer;", "getLastVisibleMapCardHeight", "()Ljava/lang/Integer;", "setLastVisibleMapCardHeight", "(Ljava/lang/Integer;)V", "sharedUIMapCardBottomPadding", "F", "getSharedUIMapCardBottomPadding", "recyclerTempBackground$delegate", "getRecyclerTempBackground", "recyclerTempBackground", "Lcom/expedia/bookings/androidcommon/filters/pill/SortFilterFloatingActionPill;", "floatingPill$delegate", "getFloatingPill", "()Lcom/expedia/bookings/androidcommon/filters/pill/SortFilterFloatingActionPill;", "floatingPill", "snackbarHost$delegate", "getSnackbarHost", "snackbarHost", "Lcom/expedia/hotels/widget/HotelResultsInfoWebView;", "infoWebView$delegate", "Lkotlin/Lazy;", "getInfoWebView", "()Lcom/expedia/hotels/widget/HotelResultsInfoWebView;", "infoWebView", "Lkotlin/Function0;", "onWebViewClosed", "Lkotlin/jvm/functions/Function0;", "getOnWebViewClosed", "()Lkotlin/jvm/functions/Function0;", "setOnWebViewClosed", "(Lkotlin/jvm/functions/Function0;)V", "screenHeight", "I", "getScreenHeight", "()I", "setScreenHeight", "screenWidth", "getScreenWidth", "setScreenWidth", "transitionRunning", "getTransitionRunning", "setTransitionRunning", "previousWasList", "getPreviousWasList", "setPreviousWasList", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "kotlin.jvm.PlatformType", "navIcon", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "getNavIcon", "()Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "setNavIcon", "(Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;)V", "Lvt3/b;", "Lcom/expedia/bookings/data/hotels/Hotel;", "hotelSelectedSubject", "Lvt3/b;", "getHotelSelectedSubject", "()Lvt3/b;", "comparableDetailSubject", "getComparableDetailSubject", "reDrawComparableDialog", "getReDrawComparableDialog", "cardFooterSelectedSubject", "getCardFooterSelectedSubject", "", "pricingHeaderSelectedSubject", "getPricingHeaderSelectedSubject", "Lkb2/k2;", "tripsViewDataObservable", "getTripsViewDataObservable", "snapToFullScreenMapThreshold", "getSnapToFullScreenMapThreshold", "setSnapToFullScreenMapThreshold", "", "fullScreenMapThresholdSplitValue", "D", "getFullScreenMapThresholdSplitValue", "()D", "setFullScreenMapThresholdSplitValue", "(D)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "bottomSheetHasOneProperty", "getBottomSheetHasOneProperty", "setBottomSheetHasOneProperty", "Lcom/expedia/hotels/searchresults/BaseHotelResultsViewModel;", "<set-?>", "baseViewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getBaseViewModel", "()Lcom/expedia/hotels/searchresults/BaseHotelResultsViewModel;", "setBaseViewModel", "(Lcom/expedia/hotels/searchresults/BaseHotelResultsViewModel;)V", "baseViewModel", "com/expedia/hotels/searchresults/BaseHotelResultsPresenter$defaultTransition$1", "defaultTransition", "Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter$defaultTransition$1;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "resultsViewListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "getResultsViewListener", "()Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "com/expedia/hotels/searchresults/BaseHotelResultsPresenter$mapToResultsTransition$1", "mapToResultsTransition", "Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter$mapToResultsTransition$1;", "com/expedia/hotels/searchresults/BaseHotelResultsPresenter$carouselTransition$1", "carouselTransition", "Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter$carouselTransition$1;", "isCompareSheetDisplayed", "setCompareSheetDisplayed", "isCompareSheetCollapsed", "setCompareSheetCollapsed", "m2SheetHeight", "getM2SheetHeight", "setM2SheetHeight", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "listTransition", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "getListTransition", "()Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "getListTransition$annotations", "com/expedia/hotels/searchresults/BaseHotelResultsPresenter$sortFaqWebViewTransition$1", "sortFaqWebViewTransition", "Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter$sortFaqWebViewTransition$1;", "isMapVisible", "isSplitViewEnabled$hotels_release", "isSplitViewEnabled", "ResultsList", "ResultsMap", "ResultsSortFaqWebView", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class BaseHotelResultsPresenter extends Presenter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(BaseHotelResultsPresenter.class, "hotelResultsView", "getHotelResultsView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseHotelResultsPresenter.class, "srpToolbarComposeView", "getSrpToolbarComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseHotelResultsPresenter.class, "srpComposeView", "getSrpComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseHotelResultsPresenter.class, "srpMapComposeView", "getSrpMapComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseHotelResultsPresenter.class, "stepIndicator", "getStepIndicator()Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseHotelResultsPresenter.class, "loadingOverlay", "getLoadingOverlay()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseHotelResultsPresenter.class, "recyclerTempBackground", "getRecyclerTempBackground()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseHotelResultsPresenter.class, "floatingPill", "getFloatingPill()Lcom/expedia/bookings/androidcommon/filters/pill/SortFilterFloatingActionPill;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseHotelResultsPresenter.class, "snackbarHost", "getSnackbarHost()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(BaseHotelResultsPresenter.class, "baseViewModel", "getBaseViewModel()Lcom/expedia/hotels/searchresults/BaseHotelResultsViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: baseViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty baseViewModel;
    private boolean bottomSheetHasOneProperty;

    @NotNull
    private final C78332b<Hotel> cardFooterSelectedSubject;

    @NotNull
    private final BaseHotelResultsPresenter$carouselTransition$1 carouselTransition;

    @NotNull
    private final C78332b<Boolean> comparableDetailSubject;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final BaseHotelResultsPresenter$defaultTransition$1 defaultTransition;

    /* renamed from: floatingPill$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty floatingPill;
    private double fullScreenMapThresholdSplitValue;

    /* renamed from: hotelResultsView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelResultsView;

    @NotNull
    private final C78332b<Hotel> hotelSelectedSubject;

    /* renamed from: infoWebView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy infoWebView;
    private boolean isCompareSheetCollapsed;
    private boolean isCompareSheetDisplayed;
    private boolean isDetailToResultTransition;
    private Integer lastVisibleMapCardHeight;

    @NotNull
    private final Presenter.Transition listTransition;

    /* renamed from: loadingOverlay$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingOverlay;
    private int m2SheetHeight;

    @NotNull
    private final BaseHotelResultsPresenter$mapToResultsTransition$1 mapToResultsTransition;
    private ArrowXDrawable navIcon;
    private Function0<Unit> onWebViewClosed;
    private boolean previousWasList;

    @NotNull
    private final C78332b<String> pricingHeaderSelectedSubject;

    @NotNull
    private final C78332b<Unit> reDrawComparableDialog;

    /* renamed from: recyclerTempBackground$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recyclerTempBackground;

    @NotNull
    private final ViewTreeObserver.OnGlobalLayoutListener resultsViewListener;
    private int screenHeight;
    private float screenWidth;
    private final float sharedUIMapCardBottomPadding;

    /* renamed from: snackbarHost$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty snackbarHost;
    private int snapToFullScreenMapThreshold;

    @NotNull
    private final BaseHotelResultsPresenter$sortFaqWebViewTransition$1 sortFaqWebViewTransition;

    /* renamed from: srpComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty srpComposeView;
    private boolean srpLoading;

    /* renamed from: srpMapComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty srpMapComposeView;

    /* renamed from: srpToolbarComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty srpToolbarComposeView;

    /* renamed from: stepIndicator$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stepIndicator;
    private boolean transitionRunning;

    @NotNull
    private final C78332b<TripsViewData> tripsViewDataObservable;

    /* compiled from: BaseHotelResultsPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter$ResultsList;", "", "<init>", "()V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ResultsList {
        public static final int $stable = 0;
    }

    /* compiled from: BaseHotelResultsPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter$ResultsMap;", "", "<init>", "()V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ResultsMap {
        public static final int $stable = 0;
    }

    /* compiled from: BaseHotelResultsPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter$ResultsSortFaqWebView;", "", "<init>", "()V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ResultsSortFaqWebView {
        public static final int $stable = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.expedia.hotels.searchresults.BaseHotelResultsPresenter$carouselTransition$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.expedia.hotels.searchresults.BaseHotelResultsPresenter$defaultTransition$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.expedia.hotels.searchresults.BaseHotelResultsPresenter$mapToResultsTransition$1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.expedia.hotels.searchresults.BaseHotelResultsPresenter$sortFaqWebViewTransition$1] */
    public BaseHotelResultsPresenter(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.hotelResultsView = KotterKnifeKt.bindView(this, C15181R.id.hotel_results);
        this.srpToolbarComposeView = KotterKnifeKt.bindView(this, C15181R.id.srp_compose_toolbar);
        this.srpComposeView = KotterKnifeKt.bindView(this, C15181R.id.srp_compose_view);
        this.srpMapComposeView = KotterKnifeKt.bindView(this, C15181R.id.srp_map_compose_view);
        this.stepIndicator = KotterKnifeKt.bindView(this, C15181R.id.shared_ui_header_step_indicator);
        this.loadingOverlay = KotterKnifeKt.bindView(this, C15181R.id.map_loading_overlay);
        this.sharedUIMapCardBottomPadding = context.getResources().getDimension(C15181R.dimen.srp_lodging_shared_ui_map_bottom_padding);
        this.recyclerTempBackground = KotterKnifeKt.bindView(this, C15181R.id.recycler_view_temp_background);
        this.floatingPill = KotterKnifeKt.bindView(this, C15181R.id.hotel_results_floating_pill);
        this.snackbarHost = KotterKnifeKt.bindView(this, C10001R.id.snackbar_host_container);
        this.infoWebView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseHotelResultsPresenter.infoWebView_delegate$lambda$1(this.f52734d);
            }
        });
        this.previousWasList = true;
        this.navIcon = ArrowXDrawableUtil.getNavigationIconDrawable(getContext(), ArrowXDrawableUtil.ArrowDrawableType.BACK);
        C78332b<Hotel> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.hotelSelectedSubject = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.comparableDetailSubject = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.reDrawComparableDialog = c78332bM246056c3;
        C78332b<Hotel> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.cardFooterSelectedSubject = c78332bM246056c4;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.pricingHeaderSelectedSubject = c78332bM246056c5;
        C78332b<TripsViewData> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.tripsViewDataObservable = c78332bM246056c6;
        this.fullScreenMapThresholdSplitValue = 2.2d;
        this.compositeDisposable = new C83961b();
        this.bottomSheetHasOneProperty = true;
        this.baseViewModel = new NotNullObservableProperty<BaseHotelResultsViewModel>() { // from class: com.expedia.hotels.searchresults.BaseHotelResultsPresenter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(BaseHotelResultsViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final BaseHotelResultsViewModel baseHotelResultsViewModel = newValue;
                this.this$0.setUpInfoWebViewModel();
                C78332b<HotelSearchResponse> filterResultsObservable = baseHotelResultsViewModel.getFilterResultsObservable();
                final BaseHotelResultsPresenter baseHotelResultsPresenter = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = filterResultsObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.BaseHotelResultsPresenter$baseViewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(HotelSearchResponse hotelSearchResponse) {
                        BaseHotelResultsViewModel.hideMapLoadingOverlay$default(baseHotelResultsViewModel, false, 1, null);
                        BaseHotelResultsPresenter baseHotelResultsPresenter2 = baseHotelResultsPresenter;
                        BaseHotelResultsViewModel baseHotelResultsViewModel2 = baseHotelResultsViewModel;
                        Intrinsics.m123812g(hotelSearchResponse);
                        baseHotelResultsPresenter2.doAccessibilityForFilters(baseHotelResultsViewModel2.getAvailableResultsCount(hotelSearchResponse));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
            }
        };
        inflate();
        final Class<ResultsList> cls = ResultsList.class;
        final String name = ResultsList.class.getName();
        this.defaultTransition = new Presenter.DefaultTransition(name) { // from class: com.expedia.hotels.searchresults.BaseHotelResultsPresenter$defaultTransition$1
            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getNavIcon().setParameter(ArrowXDrawableUtil.ArrowDrawableType.BACK.getType());
                this.this$0.getSrpComposeView().setVisibility(0);
                this.this$0.onMapObscurityChanged(true);
                this.this$0.animationFinalize();
                BaseHotelResultsViewModel.hideMapLoadingOverlay$default(this.this$0.getBaseViewModel(), false, 1, null);
                this.this$0.getInfoWebView().setVisibility(8);
            }
        };
        this.resultsViewListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.hotels.searchresults.BaseHotelResultsPresenter$resultsViewListener$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (this.this$0.getHeight() == 0) {
                    return;
                }
                this.this$0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                BaseHotelResultsPresenter baseHotelResultsPresenter = this.this$0;
                baseHotelResultsPresenter.setScreenHeight(baseHotelResultsPresenter.getHeight());
                this.this$0.setScreenWidth(r0.getWidth());
                this.this$0.setSnapToFullScreenMapThreshold((int) (r0.getHeight() / this.this$0.getFullScreenMapThresholdSplitValue()));
            }
        };
        final LinearInterpolator linearInterpolator = new LinearInterpolator();
        final Class<ResultsMap> cls2 = ResultsMap.class;
        final Class<ResultsList> cls3 = ResultsList.class;
        this.mapToResultsTransition = new Presenter.Transition(cls2, cls3, linearInterpolator) { // from class: com.expedia.hotels.searchresults.BaseHotelResultsPresenter$mapToResultsTransition$1
            private float firstStepTransitionTime = 0.33f;
            private Presenter.Transition firstTransition;
            private Presenter.Transition secondTransition;
            private boolean secondTransitionStarted;

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                View mapToggle;
                HotelSearchResponse searchResponse;
                String regionName;
                super.endTransition(forward);
                Presenter.Transition transition = this.secondTransition;
                if (transition != null) {
                    transition.endTransition(forward);
                }
                this.this$0.setTransitionRunning(false);
                if (this.this$0.isMapVisible() && (searchResponse = this.this$0.getBaseViewModel().getHotelSearchManager().getSearchResponse()) != null && (regionName = searchResponse.getRegionName()) != null) {
                    Context context2 = context;
                    this.this$0.getSrpMapComposeView().announceForAccessibility(C37921a.m113653e(context2.getResources().getString(C15181R.string.hotel_srp_map_content_description_TEMPLATE)).m113662l("destination", regionName).m113657b());
                }
                if (forward) {
                    AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
                    boolean showLegacyPill = this.this$0.getFloatingPill().getShowLegacyPill();
                    if (showLegacyPill) {
                        mapToggle = this.this$0.getFloatingPill().getToggleContainer();
                    } else {
                        if (showLegacyPill) {
                            throw new NoWhenBranchMatchedException();
                        }
                        mapToggle = this.this$0.getFloatingPill().getMapToggle();
                    }
                    accessibilityUtil.setFocusForView(mapToggle);
                }
            }

            public final float getFirstStepTransitionTime() {
                return this.firstStepTransitionTime;
            }

            public final Presenter.Transition getFirstTransition() {
                return this.firstTransition;
            }

            public final Presenter.Transition getSecondTransition() {
                return this.secondTransition;
            }

            public final boolean getSecondTransitionStarted() {
                return this.secondTransitionStarted;
            }

            public final void setFirstStepTransitionTime(float f14) {
                this.firstStepTransitionTime = f14;
            }

            public final void setFirstTransition(Presenter.Transition transition) {
                this.firstTransition = transition;
            }

            public final void setSecondTransition(Presenter.Transition transition) {
                this.secondTransition = transition;
            }

            public final void setSecondTransitionStarted(boolean z14) {
                this.secondTransitionStarted = z14;
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                super.startTransition(forward);
                this.this$0.setTransitionRunning(true);
                this.secondTransitionStarted = false;
                this.this$0.onMapObscurityChanged(forward);
                if (forward) {
                    this.firstStepTransitionTime = 0.33f;
                    this.firstTransition = this.this$0.carouselTransition;
                    this.secondTransition = this.this$0.getListTransition();
                    this.this$0.getSrpComposeView().setVisibility(0);
                    this.this$0.setPreviousWasList(true);
                } else {
                    this.firstStepTransitionTime = 0.66f;
                    this.firstTransition = this.this$0.getListTransition();
                    this.secondTransition = this.this$0.carouselTransition;
                    this.this$0.getSrpMapComposeView().setVisibility(0);
                    this.this$0.setPreviousWasList(false);
                }
                Presenter.Transition transition = this.firstTransition;
                if (transition != null) {
                    transition.startTransition(forward);
                }
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float f14, boolean forward) {
                Interpolator interpolator;
                super.updateTransition(f14, forward);
                float f15 = this.firstStepTransitionTime;
                if (f14 < f15) {
                    float f16 = f14 / f15;
                    Presenter.Transition transition = this.firstTransition;
                    if (transition != null) {
                        Float fValueOf = (transition == null || (interpolator = transition.interpolator) == null) ? null : Float.valueOf(interpolator.getInterpolation(f16));
                        Intrinsics.m123812g(fValueOf);
                        transition.updateTransition(fValueOf.floatValue(), forward);
                        return;
                    }
                    return;
                }
                if (!this.secondTransitionStarted) {
                    Presenter.Transition transition2 = this.firstTransition;
                    if (transition2 != null) {
                        transition2.endTransition(forward);
                    }
                    Presenter.Transition transition3 = this.secondTransition;
                    if (transition3 != null) {
                        transition3.startTransition(forward);
                    }
                    this.secondTransitionStarted = true;
                }
                float f17 = this.firstStepTransitionTime;
                float f18 = (f14 - f17) / (1 - f17);
                Presenter.Transition transition4 = this.secondTransition;
                if (transition4 != null) {
                    Intrinsics.m123812g(transition4);
                    transition4.updateTransition(transition4.interpolator.getInterpolation(f18), forward);
                }
            }
        };
        final DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(2.0f);
        final Class<ResultsMap> cls4 = ResultsMap.class;
        this.carouselTransition = new Presenter.Transition(cls4, cls, decelerateInterpolator) { // from class: com.expedia.hotels.searchresults.BaseHotelResultsPresenter$carouselTransition$1
            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                this.this$0.setTransitionRunning(false);
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                this.this$0.setTransitionRunning(true);
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float f14, boolean forward) {
            }
        };
        final DecelerateInterpolator decelerateInterpolator2 = new DecelerateInterpolator(2.0f);
        this.listTransition = new Presenter.Transition(cls4, cls, decelerateInterpolator2) { // from class: com.expedia.hotels.searchresults.BaseHotelResultsPresenter$listTransition$1
            private boolean fabShouldVisiblyMove = true;
            private float finalFabTranslation;
            private int initialListTranslation;
            private float startingFabTranslation;

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                this.this$0.setTransitionRunning(false);
                this.this$0.getNavIcon().setParameter((forward ? ArrowXDrawableUtil.ArrowDrawableType.BACK : ArrowXDrawableUtil.ArrowDrawableType.CLOSE).getType());
                SortFilterFloatingActionPill.setToggleState$default(this.this$0.getFloatingPill(), forward, false, 2, null);
                if (!forward) {
                    this.this$0.getSrpComposeView().setTranslationY(this.this$0.getScreenHeight());
                    this.this$0.getSrpComposeView().setVisibility(4);
                    return;
                }
                if (this.this$0.getIsCompareSheetCollapsed()) {
                    this.this$0.getFloatingPill().setTranslationY(0 - this.this$0.getM2SheetHeight());
                } else if (this.this$0.getIsCompareSheetDisplayed()) {
                    this.this$0.getFloatingPill().setTranslationY(this.finalFabTranslation - (this.this$0.getBottomSheetHasOneProperty() ? this.this$0.getM2SheetHeight() : this.this$0.getM2SheetHeight() + this.this$0.getFloatingPill().getHeight()));
                } else {
                    this.this$0.getFloatingPill().setTranslationY(this.finalFabTranslation);
                }
                if (!this.this$0.isSplitViewEnabled$hotels_release()) {
                    this.this$0.getFloatingPill().setVisibility(0);
                }
                this.this$0.getSrpComposeView().setTranslationY(0.0f);
                this.this$0.getSrpMapComposeView().setVisibility(4);
            }

            public final boolean getFabShouldVisiblyMove() {
                return this.fabShouldVisiblyMove;
            }

            public final float getFinalFabTranslation() {
                return this.finalFabTranslation;
            }

            public final int getInitialListTranslation() {
                return this.initialListTranslation;
            }

            public final float getStartingFabTranslation() {
                return this.startingFabTranslation;
            }

            public final void setFabShouldVisiblyMove(boolean z14) {
                this.fabShouldVisiblyMove = z14;
            }

            public final void setFinalFabTranslation(float f14) {
                this.finalFabTranslation = f14;
            }

            public final void setInitialListTranslation(int i14) {
                this.initialListTranslation = i14;
            }

            public final void setStartingFabTranslation(float f14) {
                this.startingFabTranslation = f14;
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forwardToList) {
                super.startTransition(forwardToList);
                this.this$0.setTransitionRunning(true);
                this.this$0.getSrpComposeView().setVisibility(0);
                if (!forwardToList) {
                    this.this$0.setDetailToResultTransition(false);
                    if (this.this$0.getLastVisibleMapCardHeight() != null) {
                        BaseHotelResultsPresenter baseHotelResultsPresenter = this.this$0;
                        baseHotelResultsPresenter.getFilterPillView().animate().translationY(-(r3.intValue() + baseHotelResultsPresenter.getSharedUIMapCardBottomPadding())).setInterpolator(new DecelerateInterpolator()).start();
                    }
                } else if (!this.this$0.getIsCompareSheetDisplayed()) {
                    this.this$0.getFilterPillView().animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator()).start();
                }
                this.fabShouldVisiblyMove = forwardToList || this.this$0.getFloatingPill().getVisibility() == 0;
                this.initialListTranslation = 0;
                if (forwardToList) {
                    this.this$0.setPreviousWasList(true);
                } else {
                    this.this$0.setPreviousWasList(false);
                }
                this.startingFabTranslation = this.this$0.getFloatingPill().getTranslationY();
                if (forwardToList) {
                    this.finalFabTranslation = this.this$0.getIsCompareSheetDisplayed() ? -this.this$0.compareSheetOffset() : 0.0f;
                }
                if (this.this$0.getIsCompareSheetDisplayed()) {
                    this.startingFabTranslation = this.finalFabTranslation;
                    this.this$0.getFloatingPill().setTranslationY(0.0f);
                    if (forwardToList) {
                        this.this$0.getFloatingPill().setVisibility(8);
                    }
                }
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float f14, boolean forward) {
                this.this$0.getSrpComposeView().setTranslationY(forward ? this.this$0.getScreenHeight() * (1 - f14) : (this.this$0.getScreenHeight() - this.initialListTranslation) * f14);
                this.this$0.getNavIcon().setParameter(forward ? Math.abs(1 - f14) : f14);
                if (f14 > 0.5d) {
                    SortFilterFloatingActionPill.setToggleState$default(this.this$0.getFloatingPill(), forward, false, 2, null);
                }
            }
        };
        final LinearLayout hotelResultsView = getHotelResultsView();
        final HotelResultsInfoWebView infoWebView = getInfoWebView();
        final Class<ResultsList> cls5 = ResultsList.class;
        final Class<ResultsSortFaqWebView> cls6 = ResultsSortFaqWebView.class;
        this.sortFaqWebViewTransition = new ScaleTransition(hotelResultsView, infoWebView, cls5, cls6) { // from class: com.expedia.hotels.searchresults.BaseHotelResultsPresenter$sortFaqWebViewTransition$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.setTransitionRunning(false);
                if (forward) {
                    this.this$0.getSrpToolbarComposeView().setVisibility(8);
                    AccessibilityUtil.setFocusToToolbarNavigationIcon(this.this$0.getInfoWebView().getToolbar());
                }
            }

            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                super.startTransition(forward);
                this.this$0.setPreviousWasList(true);
                this.this$0.setTransitionRunning(true);
                if (forward) {
                    return;
                }
                this.this$0.getSrpToolbarComposeView().setVisibility(0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void announceNumberFilteredResults(int hotelListSize) {
        getFloatingPill().getFilterButton().announceForAccessibility(C37921a.m113653e(getContext().getResources().getQuantityString(C10001R.plurals.number_filtered_results_announcement_text_TEMPLATE, hotelListSize)).m113661k("result_count", hotelListSize).m113657b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doAccessibilityForFilters(final int hotelListSize) {
        ViewExtensionsKt.setFocusForView(getFloatingPill().getFilterButton());
        postDelayed(new Runnable() { // from class: com.expedia.hotels.searchresults.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f52740d.announceNumberFilteredResults(hotelListSize);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelResultsInfoWebView infoWebView_delegate$lambda$1(final BaseHotelResultsPresenter baseHotelResultsPresenter) {
        HotelResultsInfoWebView hotelResultsInfoWebView = (HotelResultsInfoWebView) baseHotelResultsPresenter.findViewById(C15181R.id.sort_faq_web_view);
        hotelResultsInfoWebView.setExitButtonOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.searchresults.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52723d.back();
            }
        });
        return hotelResultsInfoWebView;
    }

    public static /* synthetic */ void setUp$default(BaseHotelResultsPresenter baseHotelResultsPresenter, RemoteLogger remoteLogger, WebCheckoutCookieManager webCheckoutCookieManager, HotelResultsViewModel hotelResultsViewModel, ABTestEvaluator aBTestEvaluator, TnLEvaluator tnLEvaluator, BexApiContextInputProvider bexApiContextInputProvider, HotelExposureInputs hotelExposureInputs, HotelLauncher hotelLauncher, IUserStateManager iUserStateManager, EGWebViewLauncher eGWebViewLauncher, RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, EGMapMemoryLogger eGMapMemoryLogger, BuildConfigProvider buildConfigProvider, SearchFormHelper searchFormHelper, SearchFormLogHelper searchFormLogHelper, WebViewHeaderProvider webViewHeaderProvider, IPOSInfoProvider iPOSInfoProvider, NonFatalLogger nonFatalLogger, ProductFlavourFeatureConfig productFlavourFeatureConfig, HotelEventsUtil hotelEventsUtil, HotelSearchParams hotelSearchParams, PackagesHotelResultsConfig packagesHotelResultsConfig, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setUp");
        }
        baseHotelResultsPresenter.setUp(remoteLogger, webCheckoutCookieManager, hotelResultsViewModel, aBTestEvaluator, tnLEvaluator, bexApiContextInputProvider, hotelExposureInputs, hotelLauncher, iUserStateManager, eGWebViewLauncher, recentActivitiesAnalyticsHandler, firebaseCrashlyticsLogger, eGMapMemoryLogger, buildConfigProvider, searchFormHelper, searchFormLogHelper, webViewHeaderProvider, iPOSInfoProvider, nonFatalLogger, productFlavourFeatureConfig, hotelEventsUtil, hotelSearchParams, (i14 & 4194304) != 0 ? new PackagesHotelResultsConfig(false, false, false, null, 15, null) : packagesHotelResultsConfig, (i14 & 8388608) != 0 ? false : z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpBase$lambda$3(BaseHotelResultsPresenter baseHotelResultsPresenter) {
        baseHotelResultsPresenter.switchViews(baseHotelResultsPresenter.getFloatingPill().getShowMap());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpBase$lambda$4(BaseHotelResultsPresenter baseHotelResultsPresenter, View view) {
        baseHotelResultsPresenter.switchViews(baseHotelResultsPresenter.getFloatingPill().getShowMap());
        return Unit.f159932a;
    }

    public final void animateFab(float newTranslationY) {
        getFilterPillView().animate().translationY(newTranslationY).setInterpolator(new DecelerateInterpolator()).start();
    }

    public final void animationFinalize() {
        getRecyclerTempBackground().setVisibility(8);
        this.navIcon.setParameter(ArrowXDrawableUtil.ArrowDrawableType.BACK.getType());
    }

    public final void animationStart() {
        getRecyclerTempBackground().setVisibility(0);
    }

    public final void animationUpdate(float f14, boolean forward) {
        if (!forward) {
            f14 = Math.abs(1 - f14);
        }
        this.navIcon.setParameter(f14);
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        Function0<Unit> function0;
        new ResultsMap();
        if (Intrinsics.m123810e(ResultsMap.class.getName(), getCurrentState())) {
            trackMapToList();
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (AccessibilityUtil.isTalkBackEnabled(context) && (function0 = this.onWebViewClosed) != null) {
            function0.invoke();
        }
        return super.back();
    }

    public final float compareSheetOffset() {
        float f14 = getResources().getDisplayMetrics().density;
        int i14 = this.screenHeight;
        float f15 = 16 * f14;
        float f16 = (i14 / 4.55f) + f15;
        float f17 = (i14 / 7.0f) + f15;
        boolean z14 = this.isCompareSheetDisplayed;
        if (!z14) {
            return getFloatingPill().getHeight() * 1.2f;
        }
        if (z14) {
            return this.bottomSheetHasOneProperty ? f16 : f17;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final BaseHotelResultsViewModel getBaseViewModel() {
        return (BaseHotelResultsViewModel) this.baseViewModel.getValue(this, $$delegatedProperties[9]);
    }

    public final boolean getBottomSheetHasOneProperty() {
        return this.bottomSheetHasOneProperty;
    }

    @NotNull
    public final C78332b<Hotel> getCardFooterSelectedSubject() {
        return this.cardFooterSelectedSubject;
    }

    @NotNull
    public final C78332b<Boolean> getComparableDetailSubject() {
        return this.comparableDetailSubject;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public View getFilterPillView() {
        return getFloatingPill();
    }

    @NotNull
    public final SortFilterFloatingActionPill getFloatingPill() {
        return (SortFilterFloatingActionPill) this.floatingPill.getValue(this, $$delegatedProperties[7]);
    }

    public final double getFullScreenMapThresholdSplitValue() {
        return this.fullScreenMapThresholdSplitValue;
    }

    @NotNull
    public final LinearLayout getHotelResultsView() {
        return (LinearLayout) this.hotelResultsView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C78332b<Hotel> getHotelSelectedSubject() {
        return this.hotelSelectedSubject;
    }

    @NotNull
    public final HotelResultsInfoWebView getInfoWebView() {
        Object value = this.infoWebView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HotelResultsInfoWebView) value;
    }

    public final Integer getLastVisibleMapCardHeight() {
        return this.lastVisibleMapCardHeight;
    }

    @NotNull
    public abstract LineOfBusiness getLineOfBusiness();

    @NotNull
    public final Presenter.Transition getListTransition() {
        return this.listTransition;
    }

    @NotNull
    public final ComposeView getLoadingOverlay() {
        return (ComposeView) this.loadingOverlay.getValue(this, $$delegatedProperties[5]);
    }

    public final int getM2SheetHeight() {
        return this.m2SheetHeight;
    }

    public final ArrowXDrawable getNavIcon() {
        return this.navIcon;
    }

    public final Function0<Unit> getOnWebViewClosed() {
        return this.onWebViewClosed;
    }

    public final boolean getPreviousWasList() {
        return this.previousWasList;
    }

    @NotNull
    public final C78332b<String> getPricingHeaderSelectedSubject() {
        return this.pricingHeaderSelectedSubject;
    }

    @NotNull
    public final C78332b<Unit> getReDrawComparableDialog() {
        return this.reDrawComparableDialog;
    }

    @NotNull
    public final View getRecyclerTempBackground() {
        return (View) this.recyclerTempBackground.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final ViewTreeObserver.OnGlobalLayoutListener getResultsViewListener() {
        return this.resultsViewListener;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final float getScreenWidth() {
        return this.screenWidth;
    }

    public final float getSharedUIMapCardBottomPadding() {
        return this.sharedUIMapCardBottomPadding;
    }

    @NotNull
    public final ComposeView getSnackbarHost() {
        return (ComposeView) this.snackbarHost.getValue(this, $$delegatedProperties[8]);
    }

    public final int getSnapToFullScreenMapThreshold() {
        return this.snapToFullScreenMapThreshold;
    }

    @NotNull
    public final ComposeView getSrpComposeView() {
        return (ComposeView) this.srpComposeView.getValue(this, $$delegatedProperties[2]);
    }

    public final boolean getSrpLoading() {
        return this.srpLoading;
    }

    @NotNull
    public final ComposeView getSrpMapComposeView() {
        return (ComposeView) this.srpMapComposeView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ComposeView getSrpToolbarComposeView() {
        return (ComposeView) this.srpToolbarComposeView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final StepIndicatorWithPriceWidget getStepIndicator() {
        return (StepIndicatorWithPriceWidget) this.stepIndicator.getValue(this, $$delegatedProperties[4]);
    }

    public final boolean getTransitionRunning() {
        return this.transitionRunning;
    }

    @NotNull
    public final C78332b<TripsViewData> getTripsViewDataObservable() {
        return this.tripsViewDataObservable;
    }

    public abstract void inflate();

    /* renamed from: isCompareSheetCollapsed, reason: from getter */
    public final boolean getIsCompareSheetCollapsed() {
        return this.isCompareSheetCollapsed;
    }

    /* renamed from: isCompareSheetDisplayed, reason: from getter */
    public final boolean getIsCompareSheetDisplayed() {
        return this.isCompareSheetDisplayed;
    }

    /* renamed from: isDetailToResultTransition, reason: from getter */
    public final boolean getIsDetailToResultTransition() {
        return this.isDetailToResultTransition;
    }

    public final boolean isMapVisible() {
        return !getFloatingPill().getShowMap();
    }

    public abstract boolean isSplitViewEnabled$hotels_release();

    public void onDestroy() {
        this.compositeDisposable.dispose();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.resultsViewListener);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        C46023c1.m145037v0(getLoadingOverlay(), getContext().getResources().getDimension(C18515R.dimen.elevation__6));
        addDefaultTransition(this.defaultTransition);
        addTransition(this.mapToResultsTransition);
        addTransition(this.sortFaqWebViewTransition);
        getFloatingPill().setVisibility(8);
    }

    public final void onHotelResults() {
        BaseHotelResultsViewModel.hideMapLoadingOverlay$default(getBaseViewModel(), false, 1, null);
    }

    public final void onMapObscurityChanged(boolean obscured) {
        getSrpMapComposeView().setImportantForAccessibility(obscured ? 4 : 1);
    }

    public final void setBaseViewModel(@NotNull BaseHotelResultsViewModel baseHotelResultsViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelResultsViewModel, "<set-?>");
        this.baseViewModel.setValue(this, $$delegatedProperties[9], baseHotelResultsViewModel);
    }

    public final void setBottomSheetHasOneProperty(boolean z14) {
        this.bottomSheetHasOneProperty = z14;
    }

    public final void setCompareSheetCollapsed(boolean z14) {
        this.isCompareSheetCollapsed = z14;
    }

    public final void setCompareSheetDisplayed(boolean z14) {
        this.isCompareSheetDisplayed = z14;
    }

    public final void setDetailToResultTransition(boolean z14) {
        this.isDetailToResultTransition = z14;
    }

    public final void setFullScreenMapThresholdSplitValue(double d14) {
        this.fullScreenMapThresholdSplitValue = d14;
    }

    public final void setLastVisibleMapCardHeight(Integer num) {
        this.lastVisibleMapCardHeight = num;
    }

    public final void setM2SheetHeight(int i14) {
        this.m2SheetHeight = i14;
    }

    public final void setNavIcon(ArrowXDrawable arrowXDrawable) {
        this.navIcon = arrowXDrawable;
    }

    public final void setOnWebViewClosed(Function0<Unit> function0) {
        this.onWebViewClosed = function0;
    }

    public final void setPreviousWasList(boolean z14) {
        this.previousWasList = z14;
    }

    public final void setScreenHeight(int i14) {
        this.screenHeight = i14;
    }

    public final void setScreenWidth(float f14) {
        this.screenWidth = f14;
    }

    public final void setSnapToFullScreenMapThreshold(int i14) {
        this.snapToFullScreenMapThreshold = i14;
    }

    public final void setSrpLoading(boolean z14) {
        this.srpLoading = z14;
    }

    public final void setStepIndicatorVisibility$hotels_release(boolean isMapView) {
        if (getBaseViewModel().getFromPackages()) {
            if (isMapView) {
                getStepIndicator().setVisibility(8);
            } else {
                getStepIndicator().setVisibility(0);
            }
        }
    }

    public final void setTransitionRunning(boolean z14) {
        this.transitionRunning = z14;
    }

    public abstract void setUp(@NotNull RemoteLogger remoteLogger, @NotNull WebCheckoutCookieManager webCheckoutCookieManager, @NotNull HotelResultsViewModel viewModel, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnlEvaluator, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull HotelExposureInputs hotelExposureInputs, @NotNull HotelLauncher hotelLauncher, @NotNull IUserStateManager userStateManager, @NotNull EGWebViewLauncher egWebViewLauncher, @NotNull RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler, @NotNull FirebaseCrashlyticsLogger logger, @NotNull EGMapMemoryLogger egMapMemoryLogger, @NotNull BuildConfigProvider buildConfigProvider, @NotNull SearchFormHelper searchFormHelper, @NotNull SearchFormLogHelper searchFormLogHelper, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull IPOSInfoProvider posProvider, @NotNull NonFatalLogger nonFatalLogger, @NotNull ProductFlavourFeatureConfig featureConfig, @NotNull HotelEventsUtil hotelEventUtil, HotelSearchParams hotelSearchParams, @NotNull PackagesHotelResultsConfig packagesHotelResultsConfig, boolean appOpenedFromDeepLink);

    public final void setUpBase() {
        InterfaceC83962c interfaceC83962cSubscribe = this.pricingHeaderSelectedSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.BaseHotelResultsPresenter.setUpBase.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                if (BaseHotelResultsPresenter.this.getTransitionRunning()) {
                    return;
                }
                HotelResultsInfoWebView infoWebView = BaseHotelResultsPresenter.this.getInfoWebView();
                Intrinsics.m123812g(str);
                String string = BaseHotelResultsPresenter.this.getContext().getString(C15181R.string.how_we_determine_sort_order);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                infoWebView.loadUrl(str, string);
                BaseHotelResultsPresenter.this.show(new ResultsSortFaqWebView());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        getFloatingPill().setOnToggle(new Function0() { // from class: com.expedia.hotels.searchresults.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseHotelResultsPresenter.setUpBase$lambda$3(this.f52750d);
            }
        });
        ViewOnClickExtensionsKt.setOnClickListenerWithDebounce(getFloatingPill().getToggleContainer(), new Function1() { // from class: com.expedia.hotels.searchresults.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseHotelResultsPresenter.setUpBase$lambda$4(this.f52752d, (View) obj);
            }
        });
    }

    public abstract void setUpInfoWebViewModel();

    public final void setupToolbar() {
        Context context = getContext();
        ComposeView srpToolbarComposeView = getSrpToolbarComposeView();
        HotelUiUtil hotelUiUtil = HotelUiUtil.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        addView(C10637Ui.setUpStatusBar(context, srpToolbarComposeView, null, hotelUiUtil.lodgingToolbarHeight(UtilsExtensionsKt.isDarkModeOn(context2))), 0);
        ViewExtensionsKt.setVisibility(getSrpToolbarComposeView(), true);
    }

    public final void showDefault() {
        show(new ResultsList());
    }

    public void showLoading() {
        getFloatingPill().setVisibility(8);
    }

    public final void showUnfilteredResults() {
        getBaseViewModel().clearCachedParamsFilterOptions();
        HotelSearchParams searchParams = getBaseViewModel().getSearchParams();
        HotelSearchResponse searchResponse = getBaseViewModel().getHotelSearchManager().getSearchResponse();
        if (searchResponse != null) {
            getBaseViewModel().getHotelResultsObservable().onNext(searchResponse);
        } else if (searchParams != null) {
            getBaseViewModel().getParamsSubject().onNext(searchParams);
        }
    }

    public final void showWithTracking(@NotNull Object newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (this.transitionRunning) {
            return;
        }
        if (newState instanceof ResultsMap) {
            trackMapLoad();
        }
        show(newState);
    }

    public final void switchViews(boolean showMapView) {
        if (!this.transitionRunning) {
            if (showMapView) {
                trackMapLoadFromPill();
                showWithTracking(new ResultsMap());
                setStepIndicatorVisibility$hotels_release(true);
            } else {
                translatePillViewToMapCardTop();
                show(new ResultsList(), 32768);
                trackMapToList();
                setStepIndicatorVisibility$hotels_release(false);
            }
        }
        C33416e.f126056a.m99023f().publish(new C53098g(showMapView));
    }

    public abstract void trackMapLoad();

    public abstract void trackMapLoadFromPill();

    public abstract void trackMapLoadFromSwipe();

    public abstract void trackMapLoadFromWidget();

    public abstract void trackMapToList();

    public final void translatePillViewToBottom() {
        getFilterPillView().animate().translationY(-this.sharedUIMapCardBottomPadding).setInterpolator(new DecelerateInterpolator()).start();
    }

    public final void translatePillViewToMapCardTop() {
        if (this.lastVisibleMapCardHeight != null) {
            getFilterPillView().animate().translationY(-(r0.intValue() + this.sharedUIMapCardBottomPadding)).setInterpolator(new DecelerateInterpolator()).start();
        }
    }

    public static /* synthetic */ void getListTransition$annotations() {
    }
}
