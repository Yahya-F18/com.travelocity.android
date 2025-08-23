package com.expedia.bookings.packages.dependency;

import android.content.SharedPreferences;
import android.location.Location;
import bg.InlineNotification;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.AdImpressionTracking;
import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.utils.PackageConfig;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AnimationAnimatorSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.packages.dagger.PackageViewInjector;
import com.expedia.bookings.packages.tracking.PackagesTracking;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.services.urgency.BaggageInfoServiceSource;
import com.expedia.bookings.utils.DateFormatSource;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.hotels.map.HomeAwayMapCircleOptions;
import com.expedia.hotels.utils.CameraUpdateSource;
import com.expedia.legacy.search.data.PackageRecentSearchDAO;
import com.expedia.p148vm.WebViewConfirmationUtils;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: PackageDependencySource.kt */
@Metadata(m122959d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b_\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b]\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0003\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010:\u001a\u000209\u0012\b\b\u0001\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010@\u001a\u00020?\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010D\u001a\u00020C\u0012\u0006\u0010F\u001a\u00020E\u0012\u0006\u0010H\u001a\u00020G\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u0010L\u001a\u00020K\u0012\u0006\u0010N\u001a\u00020M\u0012\u0006\u0010P\u001a\u00020O\u0012\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020S0Q\u0012\u0006\u0010V\u001a\u00020U\u0012\u0006\u0010X\u001a\u00020W\u0012\u0006\u0010Z\u001a\u00020Y\u0012\u0006\u0010\\\u001a\u00020[\u0012\u0006\u0010^\u001a\u00020]¢\u0006\u0004\b_\u0010`J\u0010\u0010a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\ba\u0010bJ\u0010\u0010c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bc\u0010dJ\u0010\u0010e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020\bHÆ\u0003¢\u0006\u0004\bg\u0010hJ\u0016\u0010i\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\bi\u0010jJ\u0010\u0010k\u001a\u00020\rHÆ\u0003¢\u0006\u0004\bk\u0010lJ\u0010\u0010m\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\bm\u0010nJ\u0010\u0010o\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\bo\u0010pJ\u0010\u0010q\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\bq\u0010rJ\u0010\u0010s\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\bs\u0010tJ\u0010\u0010u\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\bu\u0010vJ\u0010\u0010w\u001a\u00020\u0019HÆ\u0003¢\u0006\u0004\bw\u0010xJ\u0010\u0010y\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\by\u0010zJ\u0010\u0010{\u001a\u00020\u001dHÆ\u0003¢\u0006\u0004\b{\u0010|J\u0010\u0010}\u001a\u00020\u001fHÆ\u0003¢\u0006\u0004\b}\u0010~J\u0011\u0010\u007f\u001a\u00020!HÆ\u0003¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0013\u0010\u0081\u0001\u001a\u00020#HÆ\u0003¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0013\u0010\u0083\u0001\u001a\u00020%HÆ\u0003¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0013\u0010\u0085\u0001\u001a\u00020'HÆ\u0003¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0013\u0010\u0087\u0001\u001a\u00020)HÆ\u0003¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0013\u0010\u0089\u0001\u001a\u00020+HÆ\u0003¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008b\u0001\u001a\u00020-HÆ\u0003¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0013\u0010\u008d\u0001\u001a\u00020/HÆ\u0003¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0013\u0010\u008f\u0001\u001a\u000201HÆ\u0003¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0013\u0010\u0091\u0001\u001a\u000203HÆ\u0003¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0013\u0010\u0093\u0001\u001a\u000205HÆ\u0003¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0013\u0010\u0095\u0001\u001a\u000207HÆ\u0003¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0013\u0010\u0097\u0001\u001a\u000209HÆ\u0003¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0013\u0010\u0099\u0001\u001a\u00020;HÆ\u0003¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0013\u0010\u009b\u0001\u001a\u00020=HÆ\u0003¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0013\u0010\u009d\u0001\u001a\u00020?HÆ\u0003¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0013\u0010\u009f\u0001\u001a\u00020AHÆ\u0003¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0013\u0010¡\u0001\u001a\u00020CHÆ\u0003¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0013\u0010£\u0001\u001a\u00020EHÆ\u0003¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0013\u0010¥\u0001\u001a\u00020GHÆ\u0003¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0013\u0010§\u0001\u001a\u00020IHÆ\u0003¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0013\u0010©\u0001\u001a\u00020KHÆ\u0003¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0013\u0010«\u0001\u001a\u00020MHÆ\u0003¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0013\u0010\u00ad\u0001\u001a\u00020OHÆ\u0003¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001f\u0010¯\u0001\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020S0QHÆ\u0003¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0013\u0010±\u0001\u001a\u00020UHÆ\u0003¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0013\u0010³\u0001\u001a\u00020WHÆ\u0003¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0013\u0010µ\u0001\u001a\u00020YHÆ\u0003¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0013\u0010·\u0001\u001a\u00020[HÆ\u0003¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u0013\u0010¹\u0001\u001a\u00020]HÆ\u0003¢\u0006\u0006\b¹\u0001\u0010º\u0001Jç\u0003\u0010»\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00108\u001a\u0002072\b\b\u0002\u0010:\u001a\u0002092\b\b\u0003\u0010<\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020?2\b\b\u0002\u0010B\u001a\u00020A2\b\b\u0002\u0010D\u001a\u00020C2\b\b\u0002\u0010F\u001a\u00020E2\b\b\u0002\u0010H\u001a\u00020G2\b\b\u0002\u0010J\u001a\u00020I2\b\b\u0002\u0010L\u001a\u00020K2\b\b\u0002\u0010N\u001a\u00020M2\b\b\u0002\u0010P\u001a\u00020O2\u0014\b\u0002\u0010T\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020S0Q2\b\b\u0002\u0010V\u001a\u00020U2\b\b\u0002\u0010X\u001a\u00020W2\b\b\u0002\u0010Z\u001a\u00020Y2\b\b\u0002\u0010\\\u001a\u00020[2\b\b\u0002\u0010^\u001a\u00020]HÆ\u0001¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u0014\u0010¾\u0001\u001a\u00030½\u0001HÖ\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0014\u0010Á\u0001\u001a\u00030À\u0001HÖ\u0001¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u001f\u0010Å\u0001\u001a\u00030Ä\u00012\t\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0003\u0010Ç\u0001\u001a\u0005\bÈ\u0001\u0010bR\u0019\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010É\u0001\u001a\u0005\bÊ\u0001\u0010dR\u0019\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010Ë\u0001\u001a\u0005\bÌ\u0001\u0010fR\u0019\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000e\n\u0005\b\t\u0010Í\u0001\u001a\u0005\bÎ\u0001\u0010hR\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\u000e\n\u0005\b\f\u0010Ï\u0001\u001a\u0005\bÐ\u0001\u0010jR\u0019\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u000e\u0010Ñ\u0001\u001a\u0005\bÒ\u0001\u0010lR\u0019\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0010\u0010Ó\u0001\u001a\u0005\bÔ\u0001\u0010nR\u0019\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\u000e\n\u0005\b\u0012\u0010Õ\u0001\u001a\u0005\bÖ\u0001\u0010pR\u0019\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u0014\u0010×\u0001\u001a\u0005\bØ\u0001\u0010rR\u0019\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\u000e\n\u0005\b\u0016\u0010Ù\u0001\u001a\u0005\bÚ\u0001\u0010tR\u0019\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\u000e\n\u0005\b\u0018\u0010Û\u0001\u001a\u0005\bÜ\u0001\u0010vR\u0019\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010Ý\u0001\u001a\u0005\bÞ\u0001\u0010xR\u0019\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\u000e\n\u0005\b\u001c\u0010ß\u0001\u001a\u0005\bà\u0001\u0010zR\u0019\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\u000e\n\u0005\b\u001e\u0010á\u0001\u001a\u0005\bâ\u0001\u0010|R\u0019\u0010 \u001a\u00020\u001f8\u0006¢\u0006\u000e\n\u0005\b \u0010ã\u0001\u001a\u0005\bä\u0001\u0010~R\u001a\u0010\"\u001a\u00020!8\u0006¢\u0006\u000f\n\u0005\b\"\u0010å\u0001\u001a\u0006\bæ\u0001\u0010\u0080\u0001R\u001a\u0010$\u001a\u00020#8\u0006¢\u0006\u000f\n\u0005\b$\u0010ç\u0001\u001a\u0006\bè\u0001\u0010\u0082\u0001R\u001a\u0010&\u001a\u00020%8\u0006¢\u0006\u000f\n\u0005\b&\u0010é\u0001\u001a\u0006\bê\u0001\u0010\u0084\u0001R\u001a\u0010(\u001a\u00020'8\u0006¢\u0006\u000f\n\u0005\b(\u0010ë\u0001\u001a\u0006\bì\u0001\u0010\u0086\u0001R\u001a\u0010*\u001a\u00020)8\u0006¢\u0006\u000f\n\u0005\b*\u0010í\u0001\u001a\u0006\bî\u0001\u0010\u0088\u0001R\u001a\u0010,\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\b,\u0010ï\u0001\u001a\u0006\bð\u0001\u0010\u008a\u0001R\u001a\u0010.\u001a\u00020-8\u0006¢\u0006\u000f\n\u0005\b.\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010\u008c\u0001R\u001a\u00100\u001a\u00020/8\u0006¢\u0006\u000f\n\u0005\b0\u0010ó\u0001\u001a\u0006\bô\u0001\u0010\u008e\u0001R\u001a\u00102\u001a\u0002018\u0006¢\u0006\u000f\n\u0005\b2\u0010õ\u0001\u001a\u0006\bö\u0001\u0010\u0090\u0001R\u001a\u00104\u001a\u0002038\u0006¢\u0006\u000f\n\u0005\b4\u0010÷\u0001\u001a\u0006\bø\u0001\u0010\u0092\u0001R\u001a\u00106\u001a\u0002058\u0006¢\u0006\u000f\n\u0005\b6\u0010ù\u0001\u001a\u0006\bú\u0001\u0010\u0094\u0001R\u001a\u00108\u001a\u0002078\u0006¢\u0006\u000f\n\u0005\b8\u0010û\u0001\u001a\u0006\bü\u0001\u0010\u0096\u0001R\u001a\u0010:\u001a\u0002098\u0006¢\u0006\u000f\n\u0005\b:\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010\u0098\u0001R\u001a\u0010<\u001a\u00020;8\u0006¢\u0006\u000f\n\u0005\b<\u0010ÿ\u0001\u001a\u0006\b\u0080\u0002\u0010\u009a\u0001R\u001a\u0010>\u001a\u00020=8\u0006¢\u0006\u000f\n\u0005\b>\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u009c\u0001R\u001a\u0010@\u001a\u00020?8\u0006¢\u0006\u000f\n\u0005\b@\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u009e\u0001R\u001a\u0010B\u001a\u00020A8\u0006¢\u0006\u000f\n\u0005\bB\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010 \u0001R\u001a\u0010D\u001a\u00020C8\u0006¢\u0006\u000f\n\u0005\bD\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010¢\u0001R\u001a\u0010F\u001a\u00020E8\u0006¢\u0006\u000f\n\u0005\bF\u0010\u0089\u0002\u001a\u0006\b\u008a\u0002\u0010¤\u0001R\u001a\u0010H\u001a\u00020G8\u0006¢\u0006\u000f\n\u0005\bH\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010¦\u0001R\u001a\u0010J\u001a\u00020I8\u0006¢\u0006\u000f\n\u0005\bJ\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010¨\u0001R\u001a\u0010L\u001a\u00020K8\u0006¢\u0006\u000f\n\u0005\bL\u0010\u008f\u0002\u001a\u0006\b\u0090\u0002\u0010ª\u0001R\u001a\u0010N\u001a\u00020M8\u0006¢\u0006\u000f\n\u0005\bN\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010¬\u0001R\u001a\u0010P\u001a\u00020O8\u0006¢\u0006\u000f\n\u0005\bP\u0010\u0093\u0002\u001a\u0006\b\u0094\u0002\u0010®\u0001R&\u0010T\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020S0Q8\u0006¢\u0006\u000f\n\u0005\bT\u0010\u0095\u0002\u001a\u0006\b\u0096\u0002\u0010°\u0001R\u001a\u0010V\u001a\u00020U8\u0006¢\u0006\u000f\n\u0005\bV\u0010\u0097\u0002\u001a\u0006\b\u0098\u0002\u0010²\u0001R\u001a\u0010X\u001a\u00020W8\u0006¢\u0006\u000f\n\u0005\bX\u0010\u0099\u0002\u001a\u0006\b\u009a\u0002\u0010´\u0001R\u001a\u0010Z\u001a\u00020Y8\u0006¢\u0006\u000f\n\u0005\bZ\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010¶\u0001R\u001a\u0010\\\u001a\u00020[8\u0006¢\u0006\u000f\n\u0005\b\\\u0010\u009d\u0002\u001a\u0006\b\u009e\u0002\u0010¸\u0001R\u001a\u0010^\u001a\u00020]8\u0006¢\u0006\u000f\n\u0005\b^\u0010\u009f\u0002\u001a\u0006\b \u0002\u0010º\u0001¨\u0006¡\u0002"}, m122960d2 = {"Lcom/expedia/bookings/packages/dependency/PackageDependencySource;", "", "Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "dao", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "suggestionUtils", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionServices", "Lws3/q;", "Landroid/location/Location;", "locationObservable", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resourceSource", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoSource", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "e3EndpointProviderInterface", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "carnivalTracking", "Lcom/expedia/bookings/features/FeatureSource;", "featureProvider", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "fontProvider", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "noOpAccountRefresher", "Lcom/expedia/analytics/legacy/LoggingProvider;", "loggingProvider", "Lcom/expedia/bookings/services/urgency/BaggageInfoServiceSource;", "baggageInfoServiceSource", "Lcom/expedia/analytics/legacy/AdImpressionTracking;", "adImpressionTracking", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "Lcom/expedia/hotels/utils/CameraUpdateSource;", "cameraUpdateSource", "Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;", "homeAwayMapCircleOptions", "Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "vectorToBitmapDescriptorSource", "Lcom/expedia/bookings/utils/DateFormatSource;", "dateFormatSource", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/packages/tracking/PackagesTracking;", "packageTracking", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "searchSuggestionRepository", "Lcom/expedia/bookings/features/Features;", "features", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistanceProvider", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/vm/WebViewConfirmationUtils;", "webViewConfirmationUtils", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "currencyCodeProvider", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/androidcommon/utils/AnimationAnimatorSource;", "animationAnimatorSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "serverXDebugTraceController", "Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "packageNavUtils", "Lcom/expedia/bookings/packages/dagger/PackageViewInjector;", "customViewInjector", "Lkotlin/Function1;", "Lbg/a;", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "udsBannerWidgetViewModelFactory", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "udsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "travelerSelectorFactory", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig;", "packageConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "travelerSelectorTracker", "<init>", "(Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lcom/expedia/bookings/services/ISuggestionV4Services;Lws3/q;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Landroid/content/SharedPreferences;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/analytics/legacy/LoggingProvider;Lcom/expedia/bookings/services/urgency/BaggageInfoServiceSource;Lcom/expedia/analytics/legacy/AdImpressionTracking;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;Lcom/expedia/hotels/utils/CameraUpdateSource;Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;Lcom/expedia/bookings/utils/DateFormatSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/packages/tracking/PackagesTracking;Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;Lcom/expedia/bookings/features/Features;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/google/gson/e;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/vm/WebViewConfirmationUtils;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/androidcommon/utils/AnimationAnimatorSource;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;Lcom/expedia/bookings/utils/navigation/PackageNavUtils;Lcom/expedia/bookings/packages/dagger/PackageViewInjector;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig;Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;)V", "component1", "()Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "component2", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "component3", "()Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "component4", "()Lcom/expedia/bookings/services/ISuggestionV4Services;", "component5", "()Lws3/q;", "component6", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "component7", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "component8", "()Landroid/content/SharedPreferences;", "component9", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "component10", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "component11", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "component12", "()Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "component13", "()Lcom/expedia/bookings/features/FeatureSource;", "component14", "()Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "component15", "()Lcom/expedia/account/user/IUserStateManager;", "component16", "()Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "component17", "()Lcom/expedia/analytics/legacy/LoggingProvider;", "component18", "()Lcom/expedia/bookings/services/urgency/BaggageInfoServiceSource;", "component19", "()Lcom/expedia/analytics/legacy/AdImpressionTracking;", "component20", "()Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "component21", "()Lcom/expedia/hotels/utils/CameraUpdateSource;", "component22", "()Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;", "component23", "()Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "component24", "()Lcom/expedia/bookings/utils/DateFormatSource;", "component25", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "component26", "()Lcom/expedia/bookings/packages/tracking/PackagesTracking;", "component27", "()Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "component28", "()Lcom/expedia/bookings/features/Features;", "component29", "()Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "component30", "()Lcom/google/gson/e;", "component31", "()Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "component32", "()Lcom/expedia/vm/WebViewConfirmationUtils;", "component33", "()Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "component34", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "component35", "()Lcom/expedia/bookings/androidcommon/utils/AnimationAnimatorSource;", "component36", "()Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "component37", "()Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "component38", "()Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "component39", "()Lcom/expedia/bookings/packages/dagger/PackageViewInjector;", "component40", "()Lkotlin/jvm/functions/Function1;", "component41", "()Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "component42", "()Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "component43", "()Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "component44", "()Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig;", "component45", "()Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "copy", "(Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lcom/expedia/bookings/services/ISuggestionV4Services;Lws3/q;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Landroid/content/SharedPreferences;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/analytics/legacy/LoggingProvider;Lcom/expedia/bookings/services/urgency/BaggageInfoServiceSource;Lcom/expedia/analytics/legacy/AdImpressionTracking;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;Lcom/expedia/hotels/utils/CameraUpdateSource;Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;Lcom/expedia/bookings/utils/DateFormatSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/packages/tracking/PackagesTracking;Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;Lcom/expedia/bookings/features/Features;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/google/gson/e;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/vm/WebViewConfirmationUtils;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/androidcommon/utils/AnimationAnimatorSource;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;Lcom/expedia/bookings/utils/navigation/PackageNavUtils;Lcom/expedia/bookings/packages/dagger/PackageViewInjector;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig;Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;)Lcom/expedia/bookings/packages/dependency/PackageDependencySource;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "getDao", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "getSuggestionUtils", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "getSuggestionServices", "Lws3/q;", "getLocationObservable", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getResourceSource", "Landroid/content/SharedPreferences;", "getSharedPreferences", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSaleSource", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoSource", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getE3EndpointProviderInterface", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "getCarnivalTracking", "Lcom/expedia/bookings/features/FeatureSource;", "getFeatureProvider", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "getFontProvider", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "getNoOpAccountRefresher", "Lcom/expedia/analytics/legacy/LoggingProvider;", "getLoggingProvider", "Lcom/expedia/bookings/services/urgency/BaggageInfoServiceSource;", "getBaggageInfoServiceSource", "Lcom/expedia/analytics/legacy/AdImpressionTracking;", "getAdImpressionTracking", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "getPermissionsCheckSource", "Lcom/expedia/hotels/utils/CameraUpdateSource;", "getCameraUpdateSource", "Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;", "getHomeAwayMapCircleOptions", "Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "getVectorToBitmapDescriptorSource", "Lcom/expedia/bookings/utils/DateFormatSource;", "getDateFormatSource", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "getSystemEventLogger", "Lcom/expedia/bookings/packages/tracking/PackagesTracking;", "getPackageTracking", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "getSearchSuggestionRepository", "Lcom/expedia/bookings/features/Features;", "getFeatures", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "getPersistanceProvider", "Lcom/google/gson/e;", "getGson", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "getBrandNameSource", "Lcom/expedia/vm/WebViewConfirmationUtils;", "getWebViewConfirmationUtils", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "getCurrencyCodeProvider", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "Lcom/expedia/bookings/androidcommon/utils/AnimationAnimatorSource;", "getAnimationAnimatorSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "getAppTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "getServerXDebugTraceController", "Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "getPackageNavUtils", "Lcom/expedia/bookings/packages/dagger/PackageViewInjector;", "getCustomViewInjector", "Lkotlin/jvm/functions/Function1;", "getUdsBannerWidgetViewModelFactory", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "getUdsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "getCalendarTracking", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "getTravelerSelectorFactory", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig;", "getPackageConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "getTravelerSelectorTracker", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
/* loaded from: classes4.dex */
public final /* data */ class PackageDependencySource {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final AdImpressionTracking adImpressionTracking;

    @NotNull
    private final AnimationAnimatorSource animationAnimatorSource;

    @NotNull
    private final AppTestingStateSource appTestingStateSource;

    @NotNull
    private final BaggageInfoServiceSource baggageInfoServiceSource;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final CalendarTracking calendarTracking;

    @NotNull
    private final CameraUpdateSource cameraUpdateSource;

    @NotNull
    private final CarnivalTracking carnivalTracking;

    @NotNull
    private final CurrencyCodeProvider currencyCodeProvider;

    @NotNull
    private final PackageViewInjector customViewInjector;

    @NotNull
    private final PackageRecentSearchDAO dao;

    @NotNull
    private final DateFormatSource dateFormatSource;

    @NotNull
    private final EndpointProviderInterface e3EndpointProviderInterface;

    @NotNull
    private final FeatureSource featureProvider;

    @NotNull
    private final Features features;

    @NotNull
    private final FontProvider fontProvider;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final HomeAwayMapCircleOptions homeAwayMapCircleOptions;

    @NotNull
    private final AbstractC80849q<Location> locationObservable;

    @NotNull
    private final LoggingProvider loggingProvider;

    @NotNull
    private final INoOpAccountRefresher noOpAccountRefresher;

    @NotNull
    private final PackageConfig packageConfig;

    @NotNull
    private final PackageNavUtils packageNavUtils;

    @NotNull
    private final PackagesTracking packageTracking;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    @NotNull
    private final PersistenceProvider persistanceProvider;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final IPOSInfoProvider posInfoSource;

    @NotNull
    private final IFetchResources resourceSource;

    @NotNull
    private final SearchSuggestionRepository searchSuggestionRepository;

    @NotNull
    private final ServerXDebugTraceController serverXDebugTraceController;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final ISuggestionV4Services suggestionServices;

    @NotNull
    private final ISuggestionV4Utils suggestionUtils;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TravelerSelectorFactory travelerSelectorFactory;

    @NotNull
    private final TravelerSelectorTracker travelerSelectorTracker;

    @NotNull
    private final Function1<InlineNotification, UDSBannerWidgetViewModel> udsBannerWidgetViewModelFactory;

    @NotNull
    private final UDSDatePickerFactory udsDatePickerFactory;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource;

    @NotNull
    private final WebViewConfirmationUtils webViewConfirmationUtils;

    public PackageDependencySource(@NotNull PackageRecentSearchDAO dao, @NotNull ABTestEvaluator abTestEvaluator, @NotNull ISuggestionV4Utils suggestionUtils, @NotNull ISuggestionV4Services suggestionServices, @NotNull AbstractC80849q<Location> locationObservable, @NotNull StringSource stringSource, @NotNull IFetchResources resourceSource, @NotNull SharedPreferences sharedPreferences, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull IPOSInfoProvider posInfoSource, @NotNull EndpointProviderInterface e3EndpointProviderInterface, @NotNull CarnivalTracking carnivalTracking, @NotNull FeatureSource featureProvider, @NotNull FontProvider fontProvider, @NotNull IUserStateManager userStateManager, @NotNull INoOpAccountRefresher noOpAccountRefresher, @NotNull LoggingProvider loggingProvider, @NotNull BaggageInfoServiceSource baggageInfoServiceSource, @NotNull AdImpressionTracking adImpressionTracking, @NotNull PermissionsCheckSource permissionsCheckSource, @NotNull CameraUpdateSource cameraUpdateSource, @NotNull HomeAwayMapCircleOptions homeAwayMapCircleOptions, @NotNull VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource, @NotNull DateFormatSource dateFormatSource, @NotNull SystemEventLogger systemEventLogger, @NotNull PackagesTracking packageTracking, @NotNull SearchSuggestionRepository searchSuggestionRepository, @NotNull Features features, @NotNull PersistenceProvider persistanceProvider, @NotNull C19427e gson, @NotNull BrandNameSource brandNameSource, @NotNull WebViewConfirmationUtils webViewConfirmationUtils, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull AnimationAnimatorSource animationAnimatorSource, @NotNull AppTestingStateSource appTestingStateSource, @NotNull ServerXDebugTraceController serverXDebugTraceController, @NotNull PackageNavUtils packageNavUtils, @NotNull PackageViewInjector customViewInjector, @NotNull Function1<InlineNotification, UDSBannerWidgetViewModel> udsBannerWidgetViewModelFactory, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking, @NotNull TravelerSelectorFactory travelerSelectorFactory, @NotNull PackageConfig packageConfig, @NotNull TravelerSelectorTracker travelerSelectorTracker) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(suggestionUtils, "suggestionUtils");
        Intrinsics.checkNotNullParameter(suggestionServices, "suggestionServices");
        Intrinsics.checkNotNullParameter(locationObservable, "locationObservable");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(posInfoSource, "posInfoSource");
        Intrinsics.checkNotNullParameter(e3EndpointProviderInterface, "e3EndpointProviderInterface");
        Intrinsics.checkNotNullParameter(carnivalTracking, "carnivalTracking");
        Intrinsics.checkNotNullParameter(featureProvider, "featureProvider");
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(noOpAccountRefresher, "noOpAccountRefresher");
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        Intrinsics.checkNotNullParameter(baggageInfoServiceSource, "baggageInfoServiceSource");
        Intrinsics.checkNotNullParameter(adImpressionTracking, "adImpressionTracking");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        Intrinsics.checkNotNullParameter(cameraUpdateSource, "cameraUpdateSource");
        Intrinsics.checkNotNullParameter(homeAwayMapCircleOptions, "homeAwayMapCircleOptions");
        Intrinsics.checkNotNullParameter(vectorToBitmapDescriptorSource, "vectorToBitmapDescriptorSource");
        Intrinsics.checkNotNullParameter(dateFormatSource, "dateFormatSource");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(packageTracking, "packageTracking");
        Intrinsics.checkNotNullParameter(searchSuggestionRepository, "searchSuggestionRepository");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(persistanceProvider, "persistanceProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(animationAnimatorSource, "animationAnimatorSource");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(serverXDebugTraceController, "serverXDebugTraceController");
        Intrinsics.checkNotNullParameter(packageNavUtils, "packageNavUtils");
        Intrinsics.checkNotNullParameter(customViewInjector, "customViewInjector");
        Intrinsics.checkNotNullParameter(udsBannerWidgetViewModelFactory, "udsBannerWidgetViewModelFactory");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(travelerSelectorFactory, "travelerSelectorFactory");
        Intrinsics.checkNotNullParameter(packageConfig, "packageConfig");
        Intrinsics.checkNotNullParameter(travelerSelectorTracker, "travelerSelectorTracker");
        this.dao = dao;
        this.abTestEvaluator = abTestEvaluator;
        this.suggestionUtils = suggestionUtils;
        this.suggestionServices = suggestionServices;
        this.locationObservable = locationObservable;
        this.stringSource = stringSource;
        this.resourceSource = resourceSource;
        this.sharedPreferences = sharedPreferences;
        this.pointOfSaleSource = pointOfSaleSource;
        this.posInfoSource = posInfoSource;
        this.e3EndpointProviderInterface = e3EndpointProviderInterface;
        this.carnivalTracking = carnivalTracking;
        this.featureProvider = featureProvider;
        this.fontProvider = fontProvider;
        this.userStateManager = userStateManager;
        this.noOpAccountRefresher = noOpAccountRefresher;
        this.loggingProvider = loggingProvider;
        this.baggageInfoServiceSource = baggageInfoServiceSource;
        this.adImpressionTracking = adImpressionTracking;
        this.permissionsCheckSource = permissionsCheckSource;
        this.cameraUpdateSource = cameraUpdateSource;
        this.homeAwayMapCircleOptions = homeAwayMapCircleOptions;
        this.vectorToBitmapDescriptorSource = vectorToBitmapDescriptorSource;
        this.dateFormatSource = dateFormatSource;
        this.systemEventLogger = systemEventLogger;
        this.packageTracking = packageTracking;
        this.searchSuggestionRepository = searchSuggestionRepository;
        this.features = features;
        this.persistanceProvider = persistanceProvider;
        this.gson = gson;
        this.brandNameSource = brandNameSource;
        this.webViewConfirmationUtils = webViewConfirmationUtils;
        this.currencyCodeProvider = currencyCodeProvider;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.animationAnimatorSource = animationAnimatorSource;
        this.appTestingStateSource = appTestingStateSource;
        this.serverXDebugTraceController = serverXDebugTraceController;
        this.packageNavUtils = packageNavUtils;
        this.customViewInjector = customViewInjector;
        this.udsBannerWidgetViewModelFactory = udsBannerWidgetViewModelFactory;
        this.udsDatePickerFactory = udsDatePickerFactory;
        this.calendarTracking = calendarTracking;
        this.travelerSelectorFactory = travelerSelectorFactory;
        this.packageConfig = packageConfig;
        this.travelerSelectorTracker = travelerSelectorTracker;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final PackageRecentSearchDAO getDao() {
        return this.dao;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final IPOSInfoProvider getPosInfoSource() {
        return this.posInfoSource;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final EndpointProviderInterface getE3EndpointProviderInterface() {
        return this.e3EndpointProviderInterface;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final CarnivalTracking getCarnivalTracking() {
        return this.carnivalTracking;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final FeatureSource getFeatureProvider() {
        return this.featureProvider;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final FontProvider getFontProvider() {
        return this.fontProvider;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final IUserStateManager getUserStateManager() {
        return this.userStateManager;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final INoOpAccountRefresher getNoOpAccountRefresher() {
        return this.noOpAccountRefresher;
    }

    @NotNull
    /* renamed from: component17, reason: from getter */
    public final LoggingProvider getLoggingProvider() {
        return this.loggingProvider;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final BaggageInfoServiceSource getBaggageInfoServiceSource() {
        return this.baggageInfoServiceSource;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final AdImpressionTracking getAdImpressionTracking() {
        return this.adImpressionTracking;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    /* renamed from: component20, reason: from getter */
    public final PermissionsCheckSource getPermissionsCheckSource() {
        return this.permissionsCheckSource;
    }

    @NotNull
    /* renamed from: component21, reason: from getter */
    public final CameraUpdateSource getCameraUpdateSource() {
        return this.cameraUpdateSource;
    }

    @NotNull
    /* renamed from: component22, reason: from getter */
    public final HomeAwayMapCircleOptions getHomeAwayMapCircleOptions() {
        return this.homeAwayMapCircleOptions;
    }

    @NotNull
    /* renamed from: component23, reason: from getter */
    public final VectorToBitmapDescriptorSource getVectorToBitmapDescriptorSource() {
        return this.vectorToBitmapDescriptorSource;
    }

    @NotNull
    /* renamed from: component24, reason: from getter */
    public final DateFormatSource getDateFormatSource() {
        return this.dateFormatSource;
    }

    @NotNull
    /* renamed from: component25, reason: from getter */
    public final SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    @NotNull
    /* renamed from: component26, reason: from getter */
    public final PackagesTracking getPackageTracking() {
        return this.packageTracking;
    }

    @NotNull
    /* renamed from: component27, reason: from getter */
    public final SearchSuggestionRepository getSearchSuggestionRepository() {
        return this.searchSuggestionRepository;
    }

    @NotNull
    /* renamed from: component28, reason: from getter */
    public final Features getFeatures() {
        return this.features;
    }

    @NotNull
    /* renamed from: component29, reason: from getter */
    public final PersistenceProvider getPersistanceProvider() {
        return this.persistanceProvider;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ISuggestionV4Utils getSuggestionUtils() {
        return this.suggestionUtils;
    }

    @NotNull
    /* renamed from: component30, reason: from getter */
    public final C19427e getGson() {
        return this.gson;
    }

    @NotNull
    /* renamed from: component31, reason: from getter */
    public final BrandNameSource getBrandNameSource() {
        return this.brandNameSource;
    }

    @NotNull
    /* renamed from: component32, reason: from getter */
    public final WebViewConfirmationUtils getWebViewConfirmationUtils() {
        return this.webViewConfirmationUtils;
    }

    @NotNull
    /* renamed from: component33, reason: from getter */
    public final CurrencyCodeProvider getCurrencyCodeProvider() {
        return this.currencyCodeProvider;
    }

    @NotNull
    /* renamed from: component34, reason: from getter */
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        return this.userLoginStateChangeListener;
    }

    @NotNull
    /* renamed from: component35, reason: from getter */
    public final AnimationAnimatorSource getAnimationAnimatorSource() {
        return this.animationAnimatorSource;
    }

    @NotNull
    /* renamed from: component36, reason: from getter */
    public final AppTestingStateSource getAppTestingStateSource() {
        return this.appTestingStateSource;
    }

    @NotNull
    /* renamed from: component37, reason: from getter */
    public final ServerXDebugTraceController getServerXDebugTraceController() {
        return this.serverXDebugTraceController;
    }

    @NotNull
    /* renamed from: component38, reason: from getter */
    public final PackageNavUtils getPackageNavUtils() {
        return this.packageNavUtils;
    }

    @NotNull
    /* renamed from: component39, reason: from getter */
    public final PackageViewInjector getCustomViewInjector() {
        return this.customViewInjector;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final ISuggestionV4Services getSuggestionServices() {
        return this.suggestionServices;
    }

    @NotNull
    public final Function1<InlineNotification, UDSBannerWidgetViewModel> component40() {
        return this.udsBannerWidgetViewModelFactory;
    }

    @NotNull
    /* renamed from: component41, reason: from getter */
    public final UDSDatePickerFactory getUdsDatePickerFactory() {
        return this.udsDatePickerFactory;
    }

    @NotNull
    /* renamed from: component42, reason: from getter */
    public final CalendarTracking getCalendarTracking() {
        return this.calendarTracking;
    }

    @NotNull
    /* renamed from: component43, reason: from getter */
    public final TravelerSelectorFactory getTravelerSelectorFactory() {
        return this.travelerSelectorFactory;
    }

    @NotNull
    /* renamed from: component44, reason: from getter */
    public final PackageConfig getPackageConfig() {
        return this.packageConfig;
    }

    @NotNull
    /* renamed from: component45, reason: from getter */
    public final TravelerSelectorTracker getTravelerSelectorTracker() {
        return this.travelerSelectorTracker;
    }

    @NotNull
    public final AbstractC80849q<Location> component5() {
        return this.locationObservable;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final IFetchResources getResourceSource() {
        return this.resourceSource;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final PointOfSaleSource getPointOfSaleSource() {
        return this.pointOfSaleSource;
    }

    @NotNull
    public final PackageDependencySource copy(@NotNull PackageRecentSearchDAO dao, @NotNull ABTestEvaluator abTestEvaluator, @NotNull ISuggestionV4Utils suggestionUtils, @NotNull ISuggestionV4Services suggestionServices, @NotNull AbstractC80849q<Location> locationObservable, @NotNull StringSource stringSource, @NotNull IFetchResources resourceSource, @NotNull SharedPreferences sharedPreferences, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull IPOSInfoProvider posInfoSource, @NotNull EndpointProviderInterface e3EndpointProviderInterface, @NotNull CarnivalTracking carnivalTracking, @NotNull FeatureSource featureProvider, @NotNull FontProvider fontProvider, @NotNull IUserStateManager userStateManager, @NotNull INoOpAccountRefresher noOpAccountRefresher, @NotNull LoggingProvider loggingProvider, @NotNull BaggageInfoServiceSource baggageInfoServiceSource, @NotNull AdImpressionTracking adImpressionTracking, @NotNull PermissionsCheckSource permissionsCheckSource, @NotNull CameraUpdateSource cameraUpdateSource, @NotNull HomeAwayMapCircleOptions homeAwayMapCircleOptions, @NotNull VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource, @NotNull DateFormatSource dateFormatSource, @NotNull SystemEventLogger systemEventLogger, @NotNull PackagesTracking packageTracking, @NotNull SearchSuggestionRepository searchSuggestionRepository, @NotNull Features features, @NotNull PersistenceProvider persistanceProvider, @NotNull C19427e gson, @NotNull BrandNameSource brandNameSource, @NotNull WebViewConfirmationUtils webViewConfirmationUtils, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull AnimationAnimatorSource animationAnimatorSource, @NotNull AppTestingStateSource appTestingStateSource, @NotNull ServerXDebugTraceController serverXDebugTraceController, @NotNull PackageNavUtils packageNavUtils, @NotNull PackageViewInjector customViewInjector, @NotNull Function1<InlineNotification, UDSBannerWidgetViewModel> udsBannerWidgetViewModelFactory, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking, @NotNull TravelerSelectorFactory travelerSelectorFactory, @NotNull PackageConfig packageConfig, @NotNull TravelerSelectorTracker travelerSelectorTracker) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(suggestionUtils, "suggestionUtils");
        Intrinsics.checkNotNullParameter(suggestionServices, "suggestionServices");
        Intrinsics.checkNotNullParameter(locationObservable, "locationObservable");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(posInfoSource, "posInfoSource");
        Intrinsics.checkNotNullParameter(e3EndpointProviderInterface, "e3EndpointProviderInterface");
        Intrinsics.checkNotNullParameter(carnivalTracking, "carnivalTracking");
        Intrinsics.checkNotNullParameter(featureProvider, "featureProvider");
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(noOpAccountRefresher, "noOpAccountRefresher");
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        Intrinsics.checkNotNullParameter(baggageInfoServiceSource, "baggageInfoServiceSource");
        Intrinsics.checkNotNullParameter(adImpressionTracking, "adImpressionTracking");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        Intrinsics.checkNotNullParameter(cameraUpdateSource, "cameraUpdateSource");
        Intrinsics.checkNotNullParameter(homeAwayMapCircleOptions, "homeAwayMapCircleOptions");
        Intrinsics.checkNotNullParameter(vectorToBitmapDescriptorSource, "vectorToBitmapDescriptorSource");
        Intrinsics.checkNotNullParameter(dateFormatSource, "dateFormatSource");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(packageTracking, "packageTracking");
        Intrinsics.checkNotNullParameter(searchSuggestionRepository, "searchSuggestionRepository");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(persistanceProvider, "persistanceProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(animationAnimatorSource, "animationAnimatorSource");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(serverXDebugTraceController, "serverXDebugTraceController");
        Intrinsics.checkNotNullParameter(packageNavUtils, "packageNavUtils");
        Intrinsics.checkNotNullParameter(customViewInjector, "customViewInjector");
        Intrinsics.checkNotNullParameter(udsBannerWidgetViewModelFactory, "udsBannerWidgetViewModelFactory");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(travelerSelectorFactory, "travelerSelectorFactory");
        Intrinsics.checkNotNullParameter(packageConfig, "packageConfig");
        Intrinsics.checkNotNullParameter(travelerSelectorTracker, "travelerSelectorTracker");
        return new PackageDependencySource(dao, abTestEvaluator, suggestionUtils, suggestionServices, locationObservable, stringSource, resourceSource, sharedPreferences, pointOfSaleSource, posInfoSource, e3EndpointProviderInterface, carnivalTracking, featureProvider, fontProvider, userStateManager, noOpAccountRefresher, loggingProvider, baggageInfoServiceSource, adImpressionTracking, permissionsCheckSource, cameraUpdateSource, homeAwayMapCircleOptions, vectorToBitmapDescriptorSource, dateFormatSource, systemEventLogger, packageTracking, searchSuggestionRepository, features, persistanceProvider, gson, brandNameSource, webViewConfirmationUtils, currencyCodeProvider, userLoginStateChangeListener, animationAnimatorSource, appTestingStateSource, serverXDebugTraceController, packageNavUtils, customViewInjector, udsBannerWidgetViewModelFactory, udsDatePickerFactory, calendarTracking, travelerSelectorFactory, packageConfig, travelerSelectorTracker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageDependencySource)) {
            return false;
        }
        PackageDependencySource packageDependencySource = (PackageDependencySource) other;
        return Intrinsics.m123810e(this.dao, packageDependencySource.dao) && Intrinsics.m123810e(this.abTestEvaluator, packageDependencySource.abTestEvaluator) && Intrinsics.m123810e(this.suggestionUtils, packageDependencySource.suggestionUtils) && Intrinsics.m123810e(this.suggestionServices, packageDependencySource.suggestionServices) && Intrinsics.m123810e(this.locationObservable, packageDependencySource.locationObservable) && Intrinsics.m123810e(this.stringSource, packageDependencySource.stringSource) && Intrinsics.m123810e(this.resourceSource, packageDependencySource.resourceSource) && Intrinsics.m123810e(this.sharedPreferences, packageDependencySource.sharedPreferences) && Intrinsics.m123810e(this.pointOfSaleSource, packageDependencySource.pointOfSaleSource) && Intrinsics.m123810e(this.posInfoSource, packageDependencySource.posInfoSource) && Intrinsics.m123810e(this.e3EndpointProviderInterface, packageDependencySource.e3EndpointProviderInterface) && Intrinsics.m123810e(this.carnivalTracking, packageDependencySource.carnivalTracking) && Intrinsics.m123810e(this.featureProvider, packageDependencySource.featureProvider) && Intrinsics.m123810e(this.fontProvider, packageDependencySource.fontProvider) && Intrinsics.m123810e(this.userStateManager, packageDependencySource.userStateManager) && Intrinsics.m123810e(this.noOpAccountRefresher, packageDependencySource.noOpAccountRefresher) && Intrinsics.m123810e(this.loggingProvider, packageDependencySource.loggingProvider) && Intrinsics.m123810e(this.baggageInfoServiceSource, packageDependencySource.baggageInfoServiceSource) && Intrinsics.m123810e(this.adImpressionTracking, packageDependencySource.adImpressionTracking) && Intrinsics.m123810e(this.permissionsCheckSource, packageDependencySource.permissionsCheckSource) && Intrinsics.m123810e(this.cameraUpdateSource, packageDependencySource.cameraUpdateSource) && Intrinsics.m123810e(this.homeAwayMapCircleOptions, packageDependencySource.homeAwayMapCircleOptions) && Intrinsics.m123810e(this.vectorToBitmapDescriptorSource, packageDependencySource.vectorToBitmapDescriptorSource) && Intrinsics.m123810e(this.dateFormatSource, packageDependencySource.dateFormatSource) && Intrinsics.m123810e(this.systemEventLogger, packageDependencySource.systemEventLogger) && Intrinsics.m123810e(this.packageTracking, packageDependencySource.packageTracking) && Intrinsics.m123810e(this.searchSuggestionRepository, packageDependencySource.searchSuggestionRepository) && Intrinsics.m123810e(this.features, packageDependencySource.features) && Intrinsics.m123810e(this.persistanceProvider, packageDependencySource.persistanceProvider) && Intrinsics.m123810e(this.gson, packageDependencySource.gson) && Intrinsics.m123810e(this.brandNameSource, packageDependencySource.brandNameSource) && Intrinsics.m123810e(this.webViewConfirmationUtils, packageDependencySource.webViewConfirmationUtils) && Intrinsics.m123810e(this.currencyCodeProvider, packageDependencySource.currencyCodeProvider) && Intrinsics.m123810e(this.userLoginStateChangeListener, packageDependencySource.userLoginStateChangeListener) && Intrinsics.m123810e(this.animationAnimatorSource, packageDependencySource.animationAnimatorSource) && Intrinsics.m123810e(this.appTestingStateSource, packageDependencySource.appTestingStateSource) && Intrinsics.m123810e(this.serverXDebugTraceController, packageDependencySource.serverXDebugTraceController) && Intrinsics.m123810e(this.packageNavUtils, packageDependencySource.packageNavUtils) && Intrinsics.m123810e(this.customViewInjector, packageDependencySource.customViewInjector) && Intrinsics.m123810e(this.udsBannerWidgetViewModelFactory, packageDependencySource.udsBannerWidgetViewModelFactory) && Intrinsics.m123810e(this.udsDatePickerFactory, packageDependencySource.udsDatePickerFactory) && Intrinsics.m123810e(this.calendarTracking, packageDependencySource.calendarTracking) && Intrinsics.m123810e(this.travelerSelectorFactory, packageDependencySource.travelerSelectorFactory) && Intrinsics.m123810e(this.packageConfig, packageDependencySource.packageConfig) && Intrinsics.m123810e(this.travelerSelectorTracker, packageDependencySource.travelerSelectorTracker);
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    public final AdImpressionTracking getAdImpressionTracking() {
        return this.adImpressionTracking;
    }

    @NotNull
    public final AnimationAnimatorSource getAnimationAnimatorSource() {
        return this.animationAnimatorSource;
    }

    @NotNull
    public final AppTestingStateSource getAppTestingStateSource() {
        return this.appTestingStateSource;
    }

    @NotNull
    public final BaggageInfoServiceSource getBaggageInfoServiceSource() {
        return this.baggageInfoServiceSource;
    }

    @NotNull
    public final BrandNameSource getBrandNameSource() {
        return this.brandNameSource;
    }

    @NotNull
    public final CalendarTracking getCalendarTracking() {
        return this.calendarTracking;
    }

    @NotNull
    public final CameraUpdateSource getCameraUpdateSource() {
        return this.cameraUpdateSource;
    }

    @NotNull
    public final CarnivalTracking getCarnivalTracking() {
        return this.carnivalTracking;
    }

    @NotNull
    public final CurrencyCodeProvider getCurrencyCodeProvider() {
        return this.currencyCodeProvider;
    }

    @NotNull
    public final PackageViewInjector getCustomViewInjector() {
        return this.customViewInjector;
    }

    @NotNull
    public final PackageRecentSearchDAO getDao() {
        return this.dao;
    }

    @NotNull
    public final DateFormatSource getDateFormatSource() {
        return this.dateFormatSource;
    }

    @NotNull
    public final EndpointProviderInterface getE3EndpointProviderInterface() {
        return this.e3EndpointProviderInterface;
    }

    @NotNull
    public final FeatureSource getFeatureProvider() {
        return this.featureProvider;
    }

    @NotNull
    public final Features getFeatures() {
        return this.features;
    }

    @NotNull
    public final FontProvider getFontProvider() {
        return this.fontProvider;
    }

    @NotNull
    public final C19427e getGson() {
        return this.gson;
    }

    @NotNull
    public final HomeAwayMapCircleOptions getHomeAwayMapCircleOptions() {
        return this.homeAwayMapCircleOptions;
    }

    @NotNull
    public final AbstractC80849q<Location> getLocationObservable() {
        return this.locationObservable;
    }

    @NotNull
    public final LoggingProvider getLoggingProvider() {
        return this.loggingProvider;
    }

    @NotNull
    public final INoOpAccountRefresher getNoOpAccountRefresher() {
        return this.noOpAccountRefresher;
    }

    @NotNull
    public final PackageConfig getPackageConfig() {
        return this.packageConfig;
    }

    @NotNull
    public final PackageNavUtils getPackageNavUtils() {
        return this.packageNavUtils;
    }

    @NotNull
    public final PackagesTracking getPackageTracking() {
        return this.packageTracking;
    }

    @NotNull
    public final PermissionsCheckSource getPermissionsCheckSource() {
        return this.permissionsCheckSource;
    }

    @NotNull
    public final PersistenceProvider getPersistanceProvider() {
        return this.persistanceProvider;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSaleSource() {
        return this.pointOfSaleSource;
    }

    @NotNull
    public final IPOSInfoProvider getPosInfoSource() {
        return this.posInfoSource;
    }

    @NotNull
    public final IFetchResources getResourceSource() {
        return this.resourceSource;
    }

    @NotNull
    public final SearchSuggestionRepository getSearchSuggestionRepository() {
        return this.searchSuggestionRepository;
    }

    @NotNull
    public final ServerXDebugTraceController getServerXDebugTraceController() {
        return this.serverXDebugTraceController;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final ISuggestionV4Services getSuggestionServices() {
        return this.suggestionServices;
    }

    @NotNull
    public final ISuggestionV4Utils getSuggestionUtils() {
        return this.suggestionUtils;
    }

    @NotNull
    public final SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    @NotNull
    public final TravelerSelectorFactory getTravelerSelectorFactory() {
        return this.travelerSelectorFactory;
    }

    @NotNull
    public final TravelerSelectorTracker getTravelerSelectorTracker() {
        return this.travelerSelectorTracker;
    }

    @NotNull
    public final Function1<InlineNotification, UDSBannerWidgetViewModel> getUdsBannerWidgetViewModelFactory() {
        return this.udsBannerWidgetViewModelFactory;
    }

    @NotNull
    public final UDSDatePickerFactory getUdsDatePickerFactory() {
        return this.udsDatePickerFactory;
    }

    @NotNull
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        return this.userLoginStateChangeListener;
    }

    @NotNull
    public final IUserStateManager getUserStateManager() {
        return this.userStateManager;
    }

    @NotNull
    public final VectorToBitmapDescriptorSource getVectorToBitmapDescriptorSource() {
        return this.vectorToBitmapDescriptorSource;
    }

    @NotNull
    public final WebViewConfirmationUtils getWebViewConfirmationUtils() {
        return this.webViewConfirmationUtils;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.dao.hashCode() * 31) + this.abTestEvaluator.hashCode()) * 31) + this.suggestionUtils.hashCode()) * 31) + this.suggestionServices.hashCode()) * 31) + this.locationObservable.hashCode()) * 31) + this.stringSource.hashCode()) * 31) + this.resourceSource.hashCode()) * 31) + this.sharedPreferences.hashCode()) * 31) + this.pointOfSaleSource.hashCode()) * 31) + this.posInfoSource.hashCode()) * 31) + this.e3EndpointProviderInterface.hashCode()) * 31) + this.carnivalTracking.hashCode()) * 31) + this.featureProvider.hashCode()) * 31) + this.fontProvider.hashCode()) * 31) + this.userStateManager.hashCode()) * 31) + this.noOpAccountRefresher.hashCode()) * 31) + this.loggingProvider.hashCode()) * 31) + this.baggageInfoServiceSource.hashCode()) * 31) + this.adImpressionTracking.hashCode()) * 31) + this.permissionsCheckSource.hashCode()) * 31) + this.cameraUpdateSource.hashCode()) * 31) + this.homeAwayMapCircleOptions.hashCode()) * 31) + this.vectorToBitmapDescriptorSource.hashCode()) * 31) + this.dateFormatSource.hashCode()) * 31) + this.systemEventLogger.hashCode()) * 31) + this.packageTracking.hashCode()) * 31) + this.searchSuggestionRepository.hashCode()) * 31) + this.features.hashCode()) * 31) + this.persistanceProvider.hashCode()) * 31) + this.gson.hashCode()) * 31) + this.brandNameSource.hashCode()) * 31) + this.webViewConfirmationUtils.hashCode()) * 31) + this.currencyCodeProvider.hashCode()) * 31) + this.userLoginStateChangeListener.hashCode()) * 31) + this.animationAnimatorSource.hashCode()) * 31) + this.appTestingStateSource.hashCode()) * 31) + this.serverXDebugTraceController.hashCode()) * 31) + this.packageNavUtils.hashCode()) * 31) + this.customViewInjector.hashCode()) * 31) + this.udsBannerWidgetViewModelFactory.hashCode()) * 31) + this.udsDatePickerFactory.hashCode()) * 31) + this.calendarTracking.hashCode()) * 31) + this.travelerSelectorFactory.hashCode()) * 31) + this.packageConfig.hashCode()) * 31) + this.travelerSelectorTracker.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackageDependencySource(dao=" + this.dao + ", abTestEvaluator=" + this.abTestEvaluator + ", suggestionUtils=" + this.suggestionUtils + ", suggestionServices=" + this.suggestionServices + ", locationObservable=" + this.locationObservable + ", stringSource=" + this.stringSource + ", resourceSource=" + this.resourceSource + ", sharedPreferences=" + this.sharedPreferences + ", pointOfSaleSource=" + this.pointOfSaleSource + ", posInfoSource=" + this.posInfoSource + ", e3EndpointProviderInterface=" + this.e3EndpointProviderInterface + ", carnivalTracking=" + this.carnivalTracking + ", featureProvider=" + this.featureProvider + ", fontProvider=" + this.fontProvider + ", userStateManager=" + this.userStateManager + ", noOpAccountRefresher=" + this.noOpAccountRefresher + ", loggingProvider=" + this.loggingProvider + ", baggageInfoServiceSource=" + this.baggageInfoServiceSource + ", adImpressionTracking=" + this.adImpressionTracking + ", permissionsCheckSource=" + this.permissionsCheckSource + ", cameraUpdateSource=" + this.cameraUpdateSource + ", homeAwayMapCircleOptions=" + this.homeAwayMapCircleOptions + ", vectorToBitmapDescriptorSource=" + this.vectorToBitmapDescriptorSource + ", dateFormatSource=" + this.dateFormatSource + ", systemEventLogger=" + this.systemEventLogger + ", packageTracking=" + this.packageTracking + ", searchSuggestionRepository=" + this.searchSuggestionRepository + ", features=" + this.features + ", persistanceProvider=" + this.persistanceProvider + ", gson=" + this.gson + ", brandNameSource=" + this.brandNameSource + ", webViewConfirmationUtils=" + this.webViewConfirmationUtils + ", currencyCodeProvider=" + this.currencyCodeProvider + ", userLoginStateChangeListener=" + this.userLoginStateChangeListener + ", animationAnimatorSource=" + this.animationAnimatorSource + ", appTestingStateSource=" + this.appTestingStateSource + ", serverXDebugTraceController=" + this.serverXDebugTraceController + ", packageNavUtils=" + this.packageNavUtils + ", customViewInjector=" + this.customViewInjector + ", udsBannerWidgetViewModelFactory=" + this.udsBannerWidgetViewModelFactory + ", udsDatePickerFactory=" + this.udsDatePickerFactory + ", calendarTracking=" + this.calendarTracking + ", travelerSelectorFactory=" + this.travelerSelectorFactory + ", packageConfig=" + this.packageConfig + ", travelerSelectorTracker=" + this.travelerSelectorTracker + ")";
    }
}
