package com.expedia.hotels.infosite.details.content;

import ah2.C0938l3;
import ah2.LodgingMapConfigData;
import ah2.LodgingPropertySummaryConfigData;
import al2.C1343v;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.method.ScrollingMovementMethod;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import b22.C5883e;
import bh2.C6543a;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.android.design.component.datepicker.UDSDatePicker;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.animation.AlphaCalculator;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.travelerselector.TravelerSelectorFragment;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.LodgingType;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelFeeType;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLOfferExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.bookings.utils.ViewInflaterProvider;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.constants.HotelBatchingConstantsKt;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.content.HotelDetailContentView;
import com.expedia.hotels.infosite.details.content.roomOffers.detail.HotelRoomDetailView;
import com.expedia.hotels.infosite.details.content.roomOffers.detail.HotelRoomDetailViewModel;
import com.expedia.hotels.infosite.details.content.roomOffers.header.HotelRoomHeaderView;
import com.expedia.hotels.infosite.details.content.roomOffers.header.HotelRoomHeaderViewModel;
import com.expedia.hotels.infosite.details.gallery.grid.HotelGalleryGridActivity;
import com.expedia.hotels.infosite.details.roomoffers.HotelRoomCardView;
import com.expedia.hotels.infosite.etp.ETPBottomSheetFragment;
import com.expedia.hotels.infosite.gallery.data.HotelGalleryAnalyticsData;
import com.expedia.hotels.infosite.gallery.data.HotelGalleryConfig;
import com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivity;
import com.expedia.hotels.infosite.pricebreakdown.PriceDetailData;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.hotels.utils.LodgingContainerTNLKt;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.FigureElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import db3.C21585p;
import ec3.InterfaceC24583d;
import gh2.C29992e;
import gh2.C30079r4;
import gh2.C30108w3;
import hf2.AbstractC32026e;
import hf2.C32039r;
import hg2.C32086j;
import hz2.C33416e;
import in2.AbstractC35023u;
import in2.C34996g1;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import iz2.InterfaceC35840b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
import kb2.TripsViewData;
import kf2.C40402q0;
import kf2.InterfaceC40369a;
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
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.text.C41399e;
import kotlin.text.StringsKt;
import ks2.C41692c;
import ks2.EnumC41704o;
import ld3.C43635d;
import ld3.GridContext;
import ma.AbstractC46506w0;
import ma3.EnumC46542e;
import md0.ContextInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductIdentifierInput;
import md0.PropertyDateRangeInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyTravelAdTrackingInfoInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.SponsoredContentContextInput;
import md0.dc0;
import md0.i03;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p005a3.C0149a;
import p396l2.C42759h;
import p556qy.PropertySummaryQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import ph2.C60070w;
import pr2.EnumC60905a;
import qn2.C62678c;
import rf2.AbstractC65356c0;
import rf2.AbstractC65360e0;
import rz2.C66892f0;
import rz2.C66903q;
import s72.UISPrimePageIdentity;
import sl2.C69277r;
import sy.PropertyUnitCategorization;
import sy.RatePlan;
import tv2.C74239g0;
import ui2.AbstractC75743k0;
import ui2.C75768s1;
import ui2.EnumC75771t1;
import ut3.C76443a;
import vb2.InterfaceC77553f;
import vc2.PropertyGalleryAnalyticsData;
import vj0.InterfaceC77835d;
import vq1.C78233p;
import vs3.C78305b;
import vt3.C78331a;
import vt3.C78332b;
import vz2.AbstractC78634e;
import wb2.InterfaceC79132l;
import ws3.AbstractC80849q;
import xg2.C82907v2;
import xg2.C82915x2;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import yg2.AbstractC85395g0;
import yg2.C85399i0;
import yg2.C85403k0;
import yg2.LodgingPropertyOffersConfig;
import zb2.C87042g0;
import zg2.AbstractC87321w;
import zg2.C87286m2;
import zg2.C87294o2;
import zg2.C87307s;
import zk2.InterfaceC87968d;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: HotelDetailContentView.kt */
@Metadata(m122959d1 = {"\u0000ö\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 \u008c\u00032\u00020\u0001:\u0004\u008d\u0003\u008c\u0003B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u001b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J%\u0010'\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\u0015J9\u0010*\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010+J\u0097\u0001\u0010<\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010\"2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u000b2\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u0001042\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u000e062\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u000e062\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u000e062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\u0012J\u0017\u0010?\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0012J1\u0010E\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\b\b\u0002\u0010D\u001a\u00020BH\u0002¢\u0006\u0004\bE\u0010FJ7\u0010H\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010G\u001a\u00020B2\u0006\u0010D\u001a\u00020BH\u0003¢\u0006\u0004\bH\u0010IJC\u0010M\u001a\u00020\u000e2\b\b\u0002\u0010K\u001a\u00020J2\b\b\u0002\u0010L\u001a\u00020B2\u0006\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0006\u0010#\u001a\u00020\"2\u0006\u0010D\u001a\u00020BH\u0003¢\u0006\u0004\bM\u0010NJ%\u0010P\u001a\u00020\u000e2\u0014\b\u0002\u0010O\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u000e06H\u0002¢\u0006\u0004\bP\u0010QJ#\u0010S\u001a\u00020\u000e2\b\b\u0002\u0010G\u001a\u00020B2\b\b\u0002\u0010R\u001a\u00020BH\u0003¢\u0006\u0004\bS\u0010TJ#\u0010U\u001a\u00020\u000e2\b\b\u0002\u0010G\u001a\u00020B2\b\b\u0002\u0010R\u001a\u00020BH\u0003¢\u0006\u0004\bU\u0010TJ\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bV\u0010\u0012J\u0017\u0010W\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bW\u0010\u0012J\u0017\u0010X\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bX\u0010\u0012J\u0017\u0010Y\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bY\u0010\u0012J\u0017\u0010Z\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bZ\u0010\u0012J\u0017\u0010[\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b[\u0010\u0012J'\u0010]\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\u0006\u0010&\u001a\u00020%2\u0006\u0010\\\u001a\u00020BH\u0003¢\u0006\u0004\b]\u0010^J'\u0010_\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\u0006\u0010&\u001a\u00020%2\u0006\u0010\\\u001a\u00020BH\u0003¢\u0006\u0004\b_\u0010^J)\u0010`\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u00103\u001a\u000202H\u0003¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bb\u0010\u0012J\u0017\u0010c\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bc\u0010\u0012J\u0017\u0010f\u001a\u00020B2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bf\u0010gJ\u000f\u0010i\u001a\u00020hH\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020B2\u0006\u0010k\u001a\u00020dH\u0002¢\u0006\u0004\bl\u0010gJ\u0017\u0010m\u001a\u00020B2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bm\u0010gJ#\u0010p\u001a\u00020\u000e2\b\u0010n\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010o\u001a\u00020BH\u0002¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020\u000e2\u0006\u0010r\u001a\u00020hH\u0002¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u000eH\u0002¢\u0006\u0004\bu\u0010\u0015J\u0017\u0010w\u001a\u00020\u000e2\u0006\u0010v\u001a\u00020dH\u0002¢\u0006\u0004\bw\u0010xJ\u0017\u0010y\u001a\u00020\u000e2\u0006\u0010v\u001a\u00020dH\u0002¢\u0006\u0004\by\u0010xJ\u000f\u0010z\u001a\u00020\u000eH\u0002¢\u0006\u0004\bz\u0010\u0015J\u000f\u0010{\u001a\u00020BH\u0002¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020BH\u0002¢\u0006\u0004\b}\u0010|J\u0017\u0010~\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b~\u0010\u0012J\u001a\u0010\u0080\u0001\u001a\u00020\u000e2\u0006\u0010\u007f\u001a\u00020\"H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0083\u0001\u001a\u00020\u000e2\u0007\u0010\u0082\u0001\u001a\u00020-H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001b\u0010\u0086\u0001\u001a\u00020-2\u0007\u0010\u0085\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0088\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0015J\u001b\u0010\u008a\u0001\u001a\u00020\u000e2\u0007\u0010\u0089\u0001\u001a\u00020\"H\u0007¢\u0006\u0006\b\u008a\u0001\u0010\u0081\u0001J\u0017\u0010\u008b\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0005\b\u008b\u0001\u0010\u0012J\u000f\u0010\u008c\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u008c\u0001\u0010\u0015J\u001c\u0010\u0091\u0001\u001a\u00020\u000e2\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\"\u0010\u0092\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0019\u0010\u0094\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0005\b\u0094\u0001\u0010\u0012J\u0019\u0010\u0095\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0005\b\u0095\u0001\u0010\u0012J\u001c\u0010\u0098\u0001\u001a\u00020\u000e2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001JB\u0010\u009d\u0001\u001a\u00020\u000e2\u0007\u0010\u009a\u0001\u001a\u00020B2\u0007\u0010\u009b\u0001\u001a\u00020B2\r\u00108\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009c\u00012\r\u00109\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009c\u0001H\u0007¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J,\u0010¢\u0001\u001a\u00020\u000e2\b\u0010\u008e\u0001\u001a\u00030\u009f\u00012\u0006\u0010#\u001a\u00020\"2\b\u0010¡\u0001\u001a\u00030 \u0001¢\u0006\u0006\b¢\u0001\u0010£\u0001JZ\u0010ª\u0001\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010#\u001a\u00020\"2\u000b\b\u0002\u0010¤\u0001\u001a\u0004\u0018\u00010\"2'\b\u0002\u0010\u0089\u0001\u001a \u0012\u0016\u0012\u00140\"¢\u0006\u000f\b¥\u0001\u0012\n\b¦\u0001\u0012\u0005\b\b(§\u0001\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001c\u0010\u00ad\u0001\u001a\u00020\u000e2\b\u0010¬\u0001\u001a\u00030«\u0001H\u0007¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001c\u0010°\u0001\u001a\u00020\u000e2\b\u0010\u008e\u0001\u001a\u00030¯\u0001H\u0007¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001b\u0010³\u0001\u001a\u00020\u000e2\u0007\u0010²\u0001\u001a\u00020\"H\u0007¢\u0006\u0006\b³\u0001\u0010\u0081\u0001J\u000f\u0010´\u0001\u001a\u00020\u000e¢\u0006\u0005\b´\u0001\u0010\u0015J\u0018\u0010¶\u0001\u001a\u00020\u000e2\u0007\u0010µ\u0001\u001a\u00020d¢\u0006\u0005\b¶\u0001\u0010xJ \u0010·\u0001\u001a\u00020B2\u0006\u0010k\u001a\u00020d2\u0006\u0010e\u001a\u00020d¢\u0006\u0006\b·\u0001\u0010¸\u0001J*\u0010»\u0001\u001a\u00020B2\u0006\u0010k\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\b\u0010º\u0001\u001a\u00030¹\u0001¢\u0006\u0006\b»\u0001\u0010¼\u0001J \u0010½\u0001\u001a\u00020B2\u0006\u0010k\u001a\u00020d2\u0006\u0010e\u001a\u00020d¢\u0006\u0006\b½\u0001\u0010¸\u0001J\u0010\u0010¾\u0001\u001a\u00020-¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0010\u0010À\u0001\u001a\u00020-¢\u0006\u0006\bÀ\u0001\u0010¿\u0001J\u0010\u0010Á\u0001\u001a\u00020-¢\u0006\u0006\bÁ\u0001\u0010¿\u0001J\u0010\u0010Â\u0001\u001a\u00020-¢\u0006\u0006\bÂ\u0001\u0010¿\u0001J\u0019\u0010Ä\u0001\u001a\u00020\u000e2\u0007\u0010Ã\u0001\u001a\u00020-¢\u0006\u0006\bÄ\u0001\u0010\u0084\u0001J\u0019\u0010Æ\u0001\u001a\u00020\u000e2\u0007\u0010Å\u0001\u001a\u00020-¢\u0006\u0006\bÆ\u0001\u0010\u0084\u0001J\u000f\u0010Ç\u0001\u001a\u00020\u000e¢\u0006\u0005\bÇ\u0001\u0010\u0015J\u000f\u0010È\u0001\u001a\u00020\u000e¢\u0006\u0005\bÈ\u0001\u0010\u0015J#\u0010Ì\u0001\u001a\u00020\u000e2\u000f\u0010Ë\u0001\u001a\n\u0012\u0005\u0012\u00030Ê\u00010É\u0001H\u0007¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J&\u0010Ñ\u0001\u001a\u00030Ð\u00012\b\u0010Î\u0001\u001a\u00030Ê\u00012\u0007\u0010Ï\u0001\u001a\u00020-H\u0007¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J6\u0010Ö\u0001\u001a\u00030Õ\u00012\b\u0010Î\u0001\u001a\u00030Ê\u00012\u0007\u0010Ó\u0001\u001a\u00020-2\u0007\u0010Ï\u0001\u001a\u00020-2\u0007\u0010Ô\u0001\u001a\u00020B¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u0011\u0010Ø\u0001\u001a\u00020\u000eH\u0007¢\u0006\u0005\bØ\u0001\u0010\u0015R!\u0010Ý\u0001\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001R!\u0010â\u0001\u001a\u00030Þ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010Ú\u0001\u001a\u0006\bà\u0001\u0010á\u0001R!\u0010ç\u0001\u001a\u00030ã\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bä\u0001\u0010Ú\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R!\u0010ì\u0001\u001a\u00030è\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bé\u0001\u0010Ú\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R*\u0010í\u0001\u001a\u00030è\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ë\u0001\"\u0006\bð\u0001\u0010ñ\u0001R\u001e\u0010ó\u0001\u001a\t\u0012\u0004\u0012\u00020B0ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R!\u0010÷\u0001\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bõ\u0001\u0010Ú\u0001\u001a\u0006\bö\u0001\u0010Ü\u0001R!\u0010ú\u0001\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bø\u0001\u0010Ú\u0001\u001a\u0006\bù\u0001\u0010Ü\u0001R \u0010þ\u0001\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bû\u0001\u0010Ú\u0001\u001a\u0006\bü\u0001\u0010ý\u0001R\u0017\u0010ÿ\u0001\u001a\u00020-8\u0002X\u0082D¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u0017\u0010\u0081\u0002\u001a\u00020-8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0080\u0002R!\u0010\u0084\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0082\u0002\u0010Ú\u0001\u001a\u0006\b\u0083\u0002\u0010Ü\u0001R!\u0010\u0087\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0085\u0002\u0010Ú\u0001\u001a\u0006\b\u0086\u0002\u0010Ü\u0001R!\u0010\u008a\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0002\u0010Ú\u0001\u001a\u0006\b\u0089\u0002\u0010Ü\u0001R!\u0010\u008d\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0002\u0010Ú\u0001\u001a\u0006\b\u008c\u0002\u0010Ü\u0001R!\u0010\u0090\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0002\u0010Ú\u0001\u001a\u0006\b\u008f\u0002\u0010Ü\u0001R!\u0010\u0093\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0091\u0002\u0010Ú\u0001\u001a\u0006\b\u0092\u0002\u0010Ü\u0001R!\u0010\u0096\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0002\u0010Ú\u0001\u001a\u0006\b\u0095\u0002\u0010Ü\u0001R!\u0010\u0099\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0002\u0010Ú\u0001\u001a\u0006\b\u0098\u0002\u0010Ü\u0001R!\u0010\u009c\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009a\u0002\u0010Ú\u0001\u001a\u0006\b\u009b\u0002\u0010Ü\u0001R!\u0010\u009f\u0002\u001a\u00030¹\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0002\u0010Ú\u0001\u001a\u0006\b\u009e\u0002\u0010Ü\u0001R!\u0010¢\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b \u0002\u0010Ú\u0001\u001a\u0006\b¡\u0002\u0010Ü\u0001R!\u0010¥\u0002\u001a\u00030¹\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0002\u0010Ú\u0001\u001a\u0006\b¤\u0002\u0010Ü\u0001R!\u0010¨\u0002\u001a\u00030¹\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0002\u0010Ú\u0001\u001a\u0006\b§\u0002\u0010Ü\u0001R!\u0010«\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0002\u0010Ú\u0001\u001a\u0006\bª\u0002\u0010Ü\u0001R#\u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020B0ò\u00018\u0006¢\u0006\u0010\n\u0006\b¬\u0002\u0010ô\u0001\u001a\u0006\b\u00ad\u0002\u0010®\u0002R \u0010±\u0002\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0002\u0010Ú\u0001\u001a\u0006\b°\u0002\u0010ý\u0001R!\u0010´\u0002\u001a\u00030è\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b²\u0002\u0010Ú\u0001\u001a\u0006\b³\u0002\u0010ë\u0001R!\u0010¹\u0002\u001a\u00030µ\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¶\u0002\u0010Ú\u0001\u001a\u0006\b·\u0002\u0010¸\u0002R!\u0010¼\u0002\u001a\u00030µ\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0002\u0010Ú\u0001\u001a\u0006\b»\u0002\u0010¸\u0002R!\u0010¿\u0002\u001a\u00030¹\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b½\u0002\u0010Ú\u0001\u001a\u0006\b¾\u0002\u0010Ü\u0001R!\u0010Â\u0002\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÀ\u0002\u0010Ú\u0001\u001a\u0006\bÁ\u0002\u0010Ü\u0001R!\u0010Å\u0002\u001a\u00030è\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÃ\u0002\u0010Ú\u0001\u001a\u0006\bÄ\u0002\u0010ë\u0001R!\u0010Ê\u0002\u001a\u00030Æ\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÇ\u0002\u0010Ú\u0001\u001a\u0006\bÈ\u0002\u0010É\u0002R!\u0010Í\u0002\u001a\u00030è\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bË\u0002\u0010Ú\u0001\u001a\u0006\bÌ\u0002\u0010ë\u0001R \u0010Ð\u0002\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0002\u0010Ú\u0001\u001a\u0006\bÏ\u0002\u0010ý\u0001R!\u0010Ó\u0002\u001a\u00030è\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0002\u0010Ú\u0001\u001a\u0006\bÒ\u0002\u0010ë\u0001R \u0010Ö\u0002\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÔ\u0002\u0010Ú\u0001\u001a\u0006\bÕ\u0002\u0010ý\u0001R!\u0010Ù\u0002\u001a\u00030Æ\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b×\u0002\u0010Ú\u0001\u001a\u0006\bØ\u0002\u0010É\u0002R!\u0010Ü\u0002\u001a\u00030è\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÚ\u0002\u0010Ú\u0001\u001a\u0006\bÛ\u0002\u0010ë\u0001R!\u0010á\u0002\u001a\u00030Ý\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÞ\u0002\u0010Ú\u0001\u001a\u0006\bß\u0002\u0010à\u0002R!\u0010ä\u0002\u001a\u00030¹\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bâ\u0002\u0010Ú\u0001\u001a\u0006\bã\u0002\u0010Ü\u0001R!\u0010ç\u0002\u001a\u00030¹\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bå\u0002\u0010Ú\u0001\u001a\u0006\bæ\u0002\u0010Ü\u0001R\u001a\u0010é\u0002\u001a\u00030è\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0002\u0010ê\u0002R\u001a\u0010ë\u0002\u001a\u00030è\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0002\u0010ê\u0002R\u001a\u0010ì\u0002\u001a\u00030è\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0002\u0010ê\u0002R\u001a\u0010î\u0002\u001a\u00030í\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010ï\u0002R\u0018\u0010ñ\u0002\u001a\u00030ð\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0002\u0010ò\u0002R\u0018\u0010ô\u0002\u001a\u00030ó\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0002\u0010õ\u0002R\u001c\u0010÷\u0002\u001a\u0005\u0018\u00010ö\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0002\u0010ø\u0002R'\u0010ú\u0002\u001a\u00030ù\u00028\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bú\u0002\u0010û\u0002\u0012\u0005\bþ\u0002\u0010\u0015\u001a\u0006\bü\u0002\u0010ý\u0002R!\u0010\u0081\u0003\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÿ\u0002\u0010Ú\u0001\u001a\u0006\b\u0080\u0003\u0010Ü\u0001R!\u0010\u0084\u0003\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0082\u0003\u0010Ú\u0001\u001a\u0006\b\u0083\u0003\u0010Ü\u0001R2\u0010\u008b\u0003\u001a\u00020\b2\u0007\u0010\u0085\u0003\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\b\u0086\u0003\u0010\u0087\u0003\u001a\u0006\b\u0088\u0003\u0010\u0089\u0003\"\u0005\b\u008a\u0003\u0010\u0012¨\u0006\u0090\u0003²\u0006\u000f\u0010\u008e\u0003\u001a\u00020B8\n@\nX\u008a\u008e\u0002²\u0006\u0011\u0010\u008f\u0003\u001a\u0004\u0018\u00010\"8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/HotelDetailContentView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "vm", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$PropertySharedUiPublish;", "data", "", "showSharedUIComponent", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;Lkotlin/Pair;)V", "showHaveAQuestionSharedUIComponent", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "trackKeyboardVisibility", "showPropertyDetailsSignalComponent", "()V", "showPropertySummarySharedUIComponent", "showRangeIndicator", "setupCalendarComposeView", "Lvz2/e;", "getInfoBatching", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)Lvz2/e;", "getOffersBatching", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "feeType", "Lmd0/dc0;", "createDamageLiability", "(Lcom/expedia/bookings/data/hotels/HotelFeeType;)Lmd0/dc0;", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "showSimilarProperties", "(Ljava/lang/String;Lma/w0;)V", "addPriceSummaryDivider", "showPriceSummaryVRComponent", "(Lkotlin/Pair;Lma/w0;Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "referrer", "", ShoppingDeeplinkValues.PARAMS_MCTC, "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "searchOfferData", Navigation.CAR_SEARCH_PARAMS, "Lmd0/jx2;", "productIdentifier", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "multiItemSession", "Lkotlin/Function1;", "Lsy/np;", "onSuccess", "onFallback", "", "onError", "showPropertyOfferAbsSharedUIComponent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/expedia/bookings/data/hotels/SearchOfferData;Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lmd0/jx2;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "showContactHostExperience", "showContactHost", "Lmd0/lw2;", "primarySearchCriteria", "", "petsIncluded", "showInquiryViewDirectly", "loadContactHost", "(Ljava/lang/String;Lmd0/lw2;ZZ)V", "addSpacing", ProductDetailsIdentifiers.TEST_TAG_OFFERS_CONTACT_HOST, "(Ljava/lang/String;Lmd0/lw2;ZZZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "showHeader", "LoadOffersInquiry", "(Landroidx/compose/ui/Modifier;ZZLmd0/lw2;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "refreshContactHostComponent", "observeLoginChangesFromContactHostComponent", "(Lkotlin/jvm/functions/Function1;)V", "isTablet", "TopSpacerForTabletOrMobile", "(ZZLandroidx/compose/runtime/a;II)V", "BottomSpacerForTabletOrMobile", "showPropertyContent", "showAboutTheHost", "showAboutTheHostEmptyBox", "showDamageAndIncidental", "showRecentReviewsComponent", "showReviewsList", "isAppShellFeatureGateEnabled", "showReviewsOverview", "(Ljava/lang/String;Lmd0/w23;ZLandroidx/compose/runtime/a;I)V", "showReviewPropertyList", "showProductReviewsOverview", "(Ljava/lang/String;Lmd0/w23;Lmd0/jx2;Landroidx/compose/runtime/a;I)V", "showReportingContent", "showPartnerGalleryAdContent", "", "top", "isRoomContainerAbove", "(F)Z", "Landroid/view/View;", "getCurrentRoomContainer", "()Landroid/view/View;", "bottom", "isRoomContainerBelow", "isABSRoomContainerAbove", "roomInfo", "shouldShowThreePIInfo", "showDialog", "(Ljava/lang/String;Z)V", "roomView", "addViewToRoomContainer", "(Landroid/view/View;)V", "recycleRoomImageViews", FigureElement.JSON_PROPERTY_RATIO, "priceViewAlpha", "(F)V", "urgencyViewAlpha", "displayRoomRateHeader", "isTabletAndFeatureOn", "()Z", "isOneKeyPrenotificationEnabled", "showPropertyNavigationMenu", "componentTarget", "handleNavigationIntent", "(Ljava/lang/String;)V", "yPosition", "scrollToView", "(I)V", "componentId", "getPDPComponentAnchor", "(Ljava/lang/String;)I", "setPaddingForExpediaAndHotel", "launchUrl", "launchDeepLinkWebViewActivity", "setTravelAdvisoryBanner", "onDestroy", "Lrf2/c0;", "interaction", "handlePropertyInteraction$hotels_release", "(Lrf2/c0;)V", "handlePropertyInteraction", "showPropertyOffersSharedUIComponent", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$PropertySharedUiPublish;)V", "showPropertySpacesVrSharedUIComponent", "showPriceSummaryVrSharedUIComponent", "Lyg2/g0;", "type", "handlePropertyOffersExternalLaunch", "(Lyg2/g0;)V", "showContent", "shouldShowCategorizedListings", "Lkotlin/Function0;", "handlePropertyUnitCategorizationOnSuccess", "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lrf2/e0;", "Lvj0/d;", "signalProvider", "handlePropertyUnitCategorizationInteraction", "(Lrf2/e0;Ljava/lang/String;Lvj0/d;)V", "selectedReviewId", "Lkotlin/ParameterName;", "name", "url", "ReviewsOverlay$hotels_release", "(Lmd0/w23;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "ReviewsOverlay", "Ljs2/f;", "action", "onSponsoredContentPartnerGalleryAction", "(Ljs2/f;)V", "Ljs2/g;", "onSponsoredContentPartnerGalleryInteraction", "(Ljs2/g;)V", "priceInfoMsg", "showStpInfoAlertDialog", "resetViews", "toolbarOffset", "handleScrollWithOffset", "isRoomContainerInBounds", "(FF)Z", "Landroidx/compose/ui/platform/ComposeView;", "sharedUiView", "isSharedUIContainerInBounds", "(FFLandroidx/compose/ui/platform/ComposeView;)Z", "isABSRoomContainerInBounds", "getRoomContainerScrollPosition", "()I", "getAbsContainerScrollPosition", "getSelectRoomHeaderScrollPosition", "getPropertyPriceSummaryScrollPositionVR", "bottomMargin", "updateSpacer", "resortFeesId", "focusRoomsForAlly", "showChangeDatesDialog", "showTravelersSelector", "", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "roomList", "addNonCategorizedCards", "(Ljava/util/List;)V", "hotelRoomResponse", "roomCount", "Lcom/expedia/hotels/infosite/details/content/roomOffers/header/HotelRoomHeaderView;", "getRoomHeaderView", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;I)Lcom/expedia/hotels/infosite/details/content/roomOffers/header/HotelRoomHeaderView;", "rowIndex", "fromRoomDetails", "Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailView;", "getRoomDetailView", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;IIZ)Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailView;", "setHotelErrorMessagePadding", "propertySummaryComposeView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getPropertySummaryComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "propertySummaryComposeView", "Landroid/widget/FrameLayout;", "hotelMessagingContainer$delegate", "getHotelMessagingContainer", "()Landroid/widget/FrameLayout;", "hotelMessagingContainer", "Landroid/view/ViewStub;", "hotelDetailPromoContainerViewStub$delegate", "getHotelDetailPromoContainerViewStub", "()Landroid/view/ViewStub;", "hotelDetailPromoContainerViewStub", "Lcom/eg/android/ui/components/TextView;", "promoMessage$delegate", "getPromoMessage", "()Lcom/eg/android/ui/components/TextView;", "promoMessage", "discountPercentage", "Lcom/eg/android/ui/components/TextView;", "getDiscountPercentage", "setDiscountPercentage", "(Lcom/eg/android/ui/components/TextView;)V", "Ln0/i1;", "displayCalendar", "Ln0/i1;", "propertyOffersComposeView$delegate", "getPropertyOffersComposeView", "propertyOffersComposeView", "propertySpacesVrComposeView$delegate", "getPropertySpacesVrComposeView", "propertySpacesVrComposeView", "roomContainer$delegate", "getRoomContainer", "()Landroid/widget/LinearLayout;", "roomContainer", "callbacksInvokedPerEachOffersRequest", "I", "callbacksInvokedPerEachSummaryRequest", "recentReviewsComposeView$delegate", "getRecentReviewsComposeView", "recentReviewsComposeView", "travelerQAView$delegate", "getTravelerQAView", "travelerQAView", "propertyPriceTrackingView$delegate", "getPropertyPriceTrackingView", "propertyPriceTrackingView", "propertyContentComposeView$delegate", "getPropertyContentComposeView", "propertyContentComposeView", "aboutTheHostComposeView$delegate", "getAboutTheHostComposeView", "aboutTheHostComposeView", "damageIncidentalComposeView$delegate", "getDamageIncidentalComposeView", "damageIncidentalComposeView", "partnerGalleryAdComposeView$delegate", "getPartnerGalleryAdComposeView", "partnerGalleryAdComposeView", "propertyContactHostNewSectionComposeView$delegate", "getPropertyContactHostNewSectionComposeView", "propertyContactHostNewSectionComposeView", "propertyReviewsList$delegate", "getPropertyReviewsList", "propertyReviewsList", "fastTrackNavBar$delegate", "getFastTrackNavBar", "fastTrackNavBar", "propertyReportingComposeView$delegate", "getPropertyReportingComposeView", "propertyReportingComposeView", "propertyPriceSummaryDividerVrComposeView$delegate", "getPropertyPriceSummaryDividerVrComposeView", "propertyPriceSummaryDividerVrComposeView", "propertyPriceSummaryVrComposeView$delegate", "getPropertyPriceSummaryVrComposeView", "propertyPriceSummaryVrComposeView", "propertySignalComposeView$delegate", "getPropertySignalComposeView", "propertySignalComposeView", "externalLaunchAvailabilityDisplay", "getExternalLaunchAvailabilityDisplay", "()Ln0/i1;", "selectRoomLayout$delegate", "getSelectRoomLayout", "selectRoomLayout", "selectRoomHeading$delegate", "getSelectRoomHeading", "selectRoomHeading", "Lcom/eg/android/ui/components/input/UDSFormField;", "dateSelectorWidget$delegate", "getDateSelectorWidget", "()Lcom/eg/android/ui/components/input/UDSFormField;", "dateSelectorWidget", "travelerSelectorWidget$delegate", "getTravelerSelectorWidget", "travelerSelectorWidget", "calendarComposeView$delegate", "getCalendarComposeView", "calendarComposeView", "travelAdvisoryBanner$delegate", "getTravelAdvisoryBanner", "travelAdvisoryBanner", "regularLoyaltyMessage$delegate", "getRegularLoyaltyMessage", "regularLoyaltyMessage", "Landroid/view/ViewGroup;", "offerErrorMessageContainer$delegate", "getOfferErrorMessageContainer", "()Landroid/view/ViewGroup;", "offerErrorMessageContainer", "offerErrorMessageTextView$delegate", "getOfferErrorMessageTextView", "offerErrorMessageTextView", "roomRateHeader$delegate", "getRoomRateHeader", "roomRateHeader", "commonAmenityText$delegate", "getCommonAmenityText", "commonAmenityText", "roomRateRegularLoyaltyAppliedView$delegate", "getRoomRateRegularLoyaltyAppliedView", "roomRateRegularLoyaltyAppliedView", "payByPhoneContainer$delegate", "getPayByPhoneContainer", "payByPhoneContainer", "payByPhoneTextView$delegate", "getPayByPhoneTextView", "payByPhoneTextView", "Landroid/widget/Space;", "space$delegate", "getSpace", "()Landroid/widget/Space;", LayoutFlexElement.JSON_PROPERTY_SPACE, "rangeIndicator$delegate", "getRangeIndicator", "rangeIndicator", "rangeIndicatorSuvr$delegate", "getRangeIndicatorSuvr", "rangeIndicatorSuvr", "", "priceContainerLocation", "[I", "roomContainerPosition", "urgencyContainerLocation", "", "animationDurationRoomContainer", "J", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resourceSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "globalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "getCompositeDisposable$annotations", "absSharedUIView$delegate", "getAbsSharedUIView", "absSharedUIView", "similarPropertiesView$delegate", "getSimilarPropertiesView", "similarPropertiesView", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "setViewModel", "viewModel", "Companion", "RoomImageClickObserver", "showReviewsOverlay", "selectedId", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailContentView extends LinearLayout {

    /* renamed from: aboutTheHostComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty aboutTheHostComposeView;

    /* renamed from: absSharedUIView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty absSharedUIView;
    private long animationDurationRoomContainer;

    /* renamed from: calendarComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty calendarComposeView;
    private final int callbacksInvokedPerEachOffersRequest;
    private final int callbacksInvokedPerEachSummaryRequest;

    /* renamed from: commonAmenityText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty commonAmenityText;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: damageIncidentalComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty damageIncidentalComposeView;

    /* renamed from: dateSelectorWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dateSelectorWidget;
    public TextView discountPercentage;

    @NotNull
    private final InterfaceC53449i1<Boolean> displayCalendar;

    @NotNull
    private final InterfaceC53449i1<Boolean> externalLaunchAvailabilityDisplay;

    /* renamed from: fastTrackNavBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty fastTrackNavBar;
    private ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;

    /* renamed from: hotelDetailPromoContainerViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelDetailPromoContainerViewStub;

    /* renamed from: hotelMessagingContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelMessagingContainer;

    /* renamed from: offerErrorMessageContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty offerErrorMessageContainer;

    /* renamed from: offerErrorMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty offerErrorMessageTextView;

    /* renamed from: partnerGalleryAdComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty partnerGalleryAdComposeView;

    /* renamed from: payByPhoneContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payByPhoneContainer;

    /* renamed from: payByPhoneTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payByPhoneTextView;

    @NotNull
    private int[] priceContainerLocation;

    /* renamed from: promoMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty promoMessage;

    /* renamed from: propertyContactHostNewSectionComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertyContactHostNewSectionComposeView;

    /* renamed from: propertyContentComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertyContentComposeView;

    /* renamed from: propertyOffersComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertyOffersComposeView;

    /* renamed from: propertyPriceSummaryDividerVrComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertyPriceSummaryDividerVrComposeView;

    /* renamed from: propertyPriceSummaryVrComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertyPriceSummaryVrComposeView;

    /* renamed from: propertyPriceTrackingView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertyPriceTrackingView;

    /* renamed from: propertyReportingComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertyReportingComposeView;

    /* renamed from: propertyReviewsList$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertyReviewsList;

    /* renamed from: propertySignalComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertySignalComposeView;

    /* renamed from: propertySpacesVrComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertySpacesVrComposeView;

    /* renamed from: propertySummaryComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertySummaryComposeView;

    /* renamed from: rangeIndicator$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rangeIndicator;

    /* renamed from: rangeIndicatorSuvr$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rangeIndicatorSuvr;

    /* renamed from: recentReviewsComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recentReviewsComposeView;

    /* renamed from: regularLoyaltyMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty regularLoyaltyMessage;

    @NotNull
    private final IFetchResources resourceSource;

    /* renamed from: roomContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomContainer;

    @NotNull
    private int[] roomContainerPosition;

    /* renamed from: roomRateHeader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomRateHeader;

    /* renamed from: roomRateRegularLoyaltyAppliedView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty roomRateRegularLoyaltyAppliedView;

    /* renamed from: selectRoomHeading$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty selectRoomHeading;

    /* renamed from: selectRoomLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty selectRoomLayout;

    /* renamed from: similarPropertiesView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty similarPropertiesView;

    /* renamed from: space$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty space;

    @NotNull
    private final StringSource stringSource;

    /* renamed from: travelAdvisoryBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelAdvisoryBanner;

    /* renamed from: travelerQAView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelerQAView;

    /* renamed from: travelerSelectorWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelerSelectorWidget;

    @NotNull
    private int[] urgencyContainerLocation;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertySummaryComposeView", "getPropertySummaryComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "hotelMessagingContainer", "getHotelMessagingContainer()Landroid/widget/FrameLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "hotelDetailPromoContainerViewStub", "getHotelDetailPromoContainerViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "promoMessage", "getPromoMessage()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertyOffersComposeView", "getPropertyOffersComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertySpacesVrComposeView", "getPropertySpacesVrComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "roomContainer", "getRoomContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "recentReviewsComposeView", "getRecentReviewsComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "travelerQAView", "getTravelerQAView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertyPriceTrackingView", "getPropertyPriceTrackingView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertyContentComposeView", "getPropertyContentComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "aboutTheHostComposeView", "getAboutTheHostComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "damageIncidentalComposeView", "getDamageIncidentalComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "partnerGalleryAdComposeView", "getPartnerGalleryAdComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertyContactHostNewSectionComposeView", "getPropertyContactHostNewSectionComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertyReviewsList", "getPropertyReviewsList()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "fastTrackNavBar", "getFastTrackNavBar()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertyReportingComposeView", "getPropertyReportingComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertyPriceSummaryDividerVrComposeView", "getPropertyPriceSummaryDividerVrComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertyPriceSummaryVrComposeView", "getPropertyPriceSummaryVrComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "propertySignalComposeView", "getPropertySignalComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "selectRoomLayout", "getSelectRoomLayout()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "selectRoomHeading", "getSelectRoomHeading()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "dateSelectorWidget", "getDateSelectorWidget()Lcom/eg/android/ui/components/input/UDSFormField;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "travelerSelectorWidget", "getTravelerSelectorWidget()Lcom/eg/android/ui/components/input/UDSFormField;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "calendarComposeView", "getCalendarComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "travelAdvisoryBanner", "getTravelAdvisoryBanner()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "regularLoyaltyMessage", "getRegularLoyaltyMessage()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "offerErrorMessageContainer", "getOfferErrorMessageContainer()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "offerErrorMessageTextView", "getOfferErrorMessageTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "roomRateHeader", "getRoomRateHeader()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "commonAmenityText", "getCommonAmenityText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "roomRateRegularLoyaltyAppliedView", "getRoomRateRegularLoyaltyAppliedView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "payByPhoneContainer", "getPayByPhoneContainer()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "payByPhoneTextView", "getPayByPhoneTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, LayoutFlexElement.JSON_PROPERTY_SPACE, "getSpace()Landroid/widget/Space;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "rangeIndicator", "getRangeIndicator()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "rangeIndicatorSuvr", "getRangeIndicatorSuvr()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "absSharedUIView", "getAbsSharedUIView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelDetailContentView.class, "similarPropertiesView", "getSimilarPropertiesView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(HotelDetailContentView.class, "viewModel", "getViewModel()Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: HotelDetailContentView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/HotelDetailContentView$Companion;", "", "<init>", "()V", "Lui2/k0;", "action", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "viewModel", "", "propertyId", "", "handleOffersInquiryAction", "(Lui2/k0;Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;Ljava/lang/String;)V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleOffersInquiryAction$lambda$2(String str) {
            C33416e.f126056a.m99023f().publish(new C74239g0(new C74239g0.Payload(str, Constants.PDP_SUBSCRIBER_ID)));
            return Unit.f159932a;
        }

        public final void handleOffersInquiryAction(@NotNull AbstractC75743k0 action, @NotNull BaseHotelDetailViewModel viewModel, @NotNull final String propertyId) {
            DateInput end;
            DateInput start;
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(propertyId, "propertyId");
            if (!(action instanceof AbstractC75743k0.DatesChanged)) {
                if (action instanceof AbstractC75743k0.TravelersChanged) {
                    AbstractC75743k0.TravelersChanged travelersChanged = (AbstractC75743k0.TravelersChanged) action;
                    viewModel.changePriceSummaryTravelers(travelersChanged.getAdults(), travelersChanged.m237327b(), travelersChanged.getTravelingWithPets());
                    return;
                } else {
                    if (action instanceof AbstractC75743k0.PropertySaved) {
                        viewModel.getTripSaveItemSnackbarObservable().onNext(TripsViewData.m116738b(((AbstractC75743k0.PropertySaved) action).getTripsViewData(), null, null, null, new Function0() { // from class: com.expedia.hotels.infosite.details.content.y
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HotelDetailContentView.Companion.handleOffersInquiryAction$lambda$2(propertyId);
                            }
                        }, 7, null));
                        return;
                    }
                    return;
                }
            }
            AbstractC75743k0.DatesChanged datesChanged = (AbstractC75743k0.DatesChanged) action;
            DateRangeInput input = datesChanged.getInput();
            LocalDate localDate = null;
            LocalDate localDate2 = (input == null || (start = input.getStart()) == null) ? null : new LocalDate(start.getYear(), start.getMonth(), start.getDay());
            DateRangeInput input2 = datesChanged.getInput();
            if (input2 != null && (end = input2.getEnd()) != null) {
                localDate = new LocalDate(end.getYear(), end.getMonth(), end.getDay());
            }
            BaseHotelDetailViewModel.onNewCalendarDateChanged$default(viewModel, localDate2, localDate, false, 4, null);
        }

        private Companion() {
        }
    }

    /* compiled from: HotelDetailContentView.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/HotelDetailContentView$RoomImageClickObserver;", "Lio/reactivex/rxjava3/observers/c;", "", "", "roomCode", "<init>", "(Lcom/expedia/hotels/infosite/details/content/HotelDetailContentView;Ljava/lang/String;)V", "t", "onNext", "(Lkotlin/Unit;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "onComplete", "()V", "Ljava/lang/String;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class RoomImageClickObserver extends AbstractC35179c<Unit> {

        @NotNull
        private final String roomCode;
        final /* synthetic */ HotelDetailContentView this$0;

        public RoomImageClickObserver(@NotNull HotelDetailContentView hotelDetailContentView, String roomCode) {
            Intrinsics.checkNotNullParameter(roomCode, "roomCode");
            this.this$0 = hotelDetailContentView;
            this.roomCode = roomCode;
        }

        @Override // ws3.InterfaceC80856x
        public void onError(@NotNull Throwable e14) {
            Intrinsics.checkNotNullParameter(e14, "e");
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(@NotNull Unit t14) {
            Intrinsics.checkNotNullParameter(t14, "t");
            this.this$0.getViewModel().trackHotelDetailRoomGalleryClick();
            Intent intent = new Intent(this.this$0.getContext(), (Class<?>) HotelGalleryGridActivity.class);
            String strM246049e = this.this$0.getViewModel().getHotelNameObservable().m246049e();
            Intrinsics.m123812g(strM246049e);
            String str = strM246049e;
            Float fM246049e = this.this$0.getViewModel().getHotelRatingObservable().m246049e();
            Intrinsics.m123812g(fM246049e);
            intent.putExtra(HotelExtras.GALLERY_CONFIG, new HotelGalleryConfig(str, fM246049e.floatValue(), this.roomCode, 0, false));
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z14 = this.this$0.getViewModel().getHotelOffersResponse().isPackage;
            String hotelId = this.this$0.getViewModel().getHotelOffersResponse().hotelId;
            Intrinsics.checkNotNullExpressionValue(hotelId, "hotelId");
            intent.putExtra(HotelExtras.GALLERY_ANALYTICS_DATA, new HotelGalleryAnalyticsData(jCurrentTimeMillis, z14, hotelId, null, false));
            intent.putExtra(Codes.ARG_IS_FROM_PACKAGE, this.this$0.getViewModel().isPackageHotel());
            Context context = this.this$0.getContext();
            Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
            this.this$0.getContext().startActivity(intent, ActivityOptions.makeSceneTransitionAnimation((Activity) context, new Pair[0]).toBundle());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
        }
    }

    /* compiled from: HotelDetailContentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HotelFeeType.values().length];
            try {
                iArr[HotelFeeType.COF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HotelFeeType.RDD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: HotelDetailContentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showProductReviewsOverview$2 */
    public static final class C152852 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $propertyId;
        final /* synthetic */ PropertySearchCriteriaInput $searchCriteria;
        final /* synthetic */ InterfaceC53449i1<String> $selectedId$delegate;

        public C152852(PropertySearchCriteriaInput propertySearchCriteriaInput, String str, InterfaceC53449i1<String> interfaceC53449i1) {
            this.$searchCriteria = propertySearchCriteriaInput;
            this.$propertyId = str;
            this.$selectedId$delegate = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(HotelDetailContentView hotelDetailContentView, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            hotelDetailContentView.launchDeepLinkWebViewActivity(url);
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
                C3049b.m12472S(-938485505, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showProductReviewsOverview.<anonymous> (HotelDetailContentView.kt:1879)");
            }
            HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
            PropertySearchCriteriaInput propertySearchCriteriaInput = this.$searchCriteria;
            String str = this.$propertyId;
            String strShowProductReviewsOverview$lambda$34 = HotelDetailContentView.showProductReviewsOverview$lambda$34(this.$selectedId$delegate);
            interfaceC3048a.mo12271u(1795531601);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(HotelDetailContentView.this);
            final HotelDetailContentView hotelDetailContentView2 = HotelDetailContentView.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.content.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HotelDetailContentView.C152852.invoke$lambda$1$lambda$0(hotelDetailContentView2, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            hotelDetailContentView.ReviewsOverlay$hotels_release(propertySearchCriteriaInput, str, strShowProductReviewsOverview$lambda$34, (Function1) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailContentView(@NotNull final Context context, AttributeSet attributeSet) {
        Drawable drawableMutate;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.propertySummaryComposeView = KotterKnifeKt.bindView(this, C15181R.id.property_summary_compose_view);
        this.hotelMessagingContainer = KotterKnifeKt.bindView(this, C15181R.id.deal_banner_container);
        this.hotelDetailPromoContainerViewStub = KotterKnifeKt.bindView(this, C15181R.id.hotel_detail_promo_message_container);
        this.promoMessage = KotterKnifeKt.bindView(this, C15181R.id.promo_text);
        Boolean bool = Boolean.FALSE;
        this.displayCalendar = C53513x2.m167685f(bool, null, 2, null);
        this.propertyOffersComposeView = KotterKnifeKt.bindView(this, C15181R.id.property_offers_compose_view);
        this.propertySpacesVrComposeView = KotterKnifeKt.bindView(this, C15181R.id.property_spaces_vr_compose_view);
        this.roomContainer = KotterKnifeKt.bindView(this, C15181R.id.room_container);
        this.callbacksInvokedPerEachOffersRequest = 1;
        this.callbacksInvokedPerEachSummaryRequest = 1;
        this.recentReviewsComposeView = KotterKnifeKt.bindView(this, C15181R.id.recent_reviews_compose_view);
        this.travelerQAView = KotterKnifeKt.bindView(this, C15181R.id.traveler_qa_compose_view);
        this.propertyPriceTrackingView = KotterKnifeKt.bindView(this, C15181R.id.property_price_tracking_view);
        this.propertyContentComposeView = KotterKnifeKt.bindView(this, C15181R.id.property_content_compose_view);
        this.aboutTheHostComposeView = KotterKnifeKt.bindView(this, C15181R.id.about_the_host_compose_view);
        this.damageIncidentalComposeView = KotterKnifeKt.bindView(this, C15181R.id.damage_incidental_compose_view);
        this.partnerGalleryAdComposeView = KotterKnifeKt.bindView(this, C15181R.id.partner_gallery_ad_compose_view);
        this.propertyContactHostNewSectionComposeView = KotterKnifeKt.bindView(this, C15181R.id.contact_host_new_section_compose_view);
        this.propertyReviewsList = KotterKnifeKt.bindView(this, C15181R.id.property_reviews_list_compose_view);
        this.fastTrackNavBar = KotterKnifeKt.bindView(this, C15181R.id.fast_track_navigation_bar_compose_view);
        this.propertyReportingComposeView = KotterKnifeKt.bindView(this, C15181R.id.property_reporting_compose_view);
        this.propertyPriceSummaryDividerVrComposeView = KotterKnifeKt.bindView(this, C15181R.id.property_price_summary_divider_compose_view);
        this.propertyPriceSummaryVrComposeView = KotterKnifeKt.bindView(this, C15181R.id.property_price_summary_vr_compose_view);
        this.propertySignalComposeView = KotterKnifeKt.bindView(this, C15181R.id.property_signals_compose_view);
        this.externalLaunchAvailabilityDisplay = C53513x2.m167685f(bool, null, 2, null);
        this.selectRoomLayout = KotterKnifeKt.bindView(this, C15181R.id.ll_select_room);
        this.selectRoomHeading = KotterKnifeKt.bindView(this, C15181R.id.select_a_room_heading);
        this.dateSelectorWidget = KotterKnifeKt.bindView(this, C15181R.id.date_selector);
        this.travelerSelectorWidget = KotterKnifeKt.bindView(this, C15181R.id.traveler_selector);
        this.calendarComposeView = KotterKnifeKt.bindView(this, C15181R.id.property_calendar_compose_view);
        this.travelAdvisoryBanner = KotterKnifeKt.bindView(this, C15181R.id.travel_advisory_banner_pdp);
        this.regularLoyaltyMessage = KotterKnifeKt.bindView(this, C15181R.id.regular_loyalty_applied);
        this.offerErrorMessageContainer = KotterKnifeKt.bindView(this, C15181R.id.offer_error_message_widget);
        this.offerErrorMessageTextView = KotterKnifeKt.bindView(this, C15181R.id.offer_error_message_text_view);
        this.roomRateHeader = KotterKnifeKt.bindView(this, C15181R.id.room_rate_header);
        this.commonAmenityText = KotterKnifeKt.bindView(this, C15181R.id.common_amenities_text);
        this.roomRateRegularLoyaltyAppliedView = KotterKnifeKt.bindView(this, C15181R.id.room_rate_regular_loyalty_applied_container);
        this.payByPhoneContainer = KotterKnifeKt.bindView(this, C15181R.id.book_by_phone_container);
        this.payByPhoneTextView = KotterKnifeKt.bindView(this, C15181R.id.book_by_phone_text);
        this.space = KotterKnifeKt.bindView(this, C15181R.id.bottom_bar_spacer);
        this.rangeIndicator = KotterKnifeKt.bindView(this, C15181R.id.range_indicator_component);
        this.rangeIndicatorSuvr = KotterKnifeKt.bindView(this, C15181R.id.range_indicator_component_suvr);
        this.priceContainerLocation = new int[2];
        this.roomContainerPosition = new int[2];
        this.urgencyContainerLocation = new int[2];
        this.animationDurationRoomContainer = 250L;
        this.stringSource = new StringProvider(context);
        FetchResources fetchResources = new FetchResources(context);
        this.resourceSource = fetchResources;
        this.compositeDisposable = new C83961b();
        this.absSharedUIView = KotterKnifeKt.bindView(this, C15181R.id.abs_shared_ui_holder);
        this.similarPropertiesView = KotterKnifeKt.bindView(this, C15181R.id.similar_properties_compose_holder);
        setOrientation(1);
        new ViewInflaterProvider(context).inflate(C15181R.layout.hotel_detail_content_view, this);
        getRoomContainer().setVisibility(8);
        Drawable drawable = fetchResources.drawable(C15181R.drawable.detail_phone);
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            drawableMutate = null;
        } else {
            drawableMutate.setColorFilter(new PorterDuffColorFilter(fetchResources.color(C10637Ui.obtainThemeResID(context, C10001R.attr.primary_color)), PorterDuff.Mode.SRC_IN));
        }
        getPayByPhoneTextView().setCompoundDrawablesWithIntrinsicBounds(drawableMutate, (Drawable) null, (Drawable) null, (Drawable) null);
        this.viewModel = new NotNullObservableProperty<BaseHotelDetailViewModel>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(BaseHotelDetailViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final BaseHotelDetailViewModel baseHotelDetailViewModel = newValue;
                this.this$0.animationDurationRoomContainer = baseHotelDetailViewModel.isAutomation() ? 0L : 250L;
                this.this$0.getHotelDetailPromoContainerViewStub().inflate().findViewById(C15181R.id.hotel_detail_promo_message_container);
                C78331a<String> commonAmenityTextObservable = baseHotelDetailViewModel.getCommonAmenityTextObservable();
                final HotelDetailContentView hotelDetailContentView = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = commonAmenityTextObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        Intrinsics.m123812g(str);
                        if (str.length() > 0) {
                            hotelDetailContentView.displayRoomRateHeader();
                            hotelDetailContentView.getCommonAmenityText().setVisibility(0);
                            hotelDetailContentView.getCommonAmenityText().setText(HtmlCompat.INSTANCE.fromHtml(str));
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
                C78331a<List<HotelOffersResponse.HotelRoomResponse>> roomResponseListObservable = baseHotelDetailViewModel.getRoomResponseListObservable();
                final HotelDetailContentView hotelDetailContentView2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = roomResponseListObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<? extends HotelOffersResponse.HotelRoomResponse> list) {
                        HotelDetailContentView hotelDetailContentView3 = hotelDetailContentView2;
                        Intrinsics.m123812g(list);
                        hotelDetailContentView3.addNonCategorizedCards(list);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.getCompositeDisposable());
                AbstractC80849q<Boolean> abstractC80849qFilter = baseHotelDetailViewModel.getHasRegularLoyaltyPointsAppliedObservable().filter(new InterfaceC88527q() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$3
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(Boolean bool2) {
                        Intrinsics.m123812g(bool2);
                        return bool2.booleanValue();
                    }
                });
                final HotelDetailContentView hotelDetailContentView3 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe3 = abstractC80849qFilter.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool2) {
                        hotelDetailContentView3.displayRoomRateHeader();
                        hotelDetailContentView3.getRoomRateRegularLoyaltyAppliedView().setVisibility(0);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.getCompositeDisposable());
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(baseHotelDetailViewModel.getPayByPhoneContainerVisibility(), this.this$0.getPayByPhoneContainer()), this.this$0.getCompositeDisposable());
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(baseHotelDetailViewModel.getHasRegularLoyaltyPointsAppliedObservable(), this.this$0.getRegularLoyaltyMessage()), this.this$0.getCompositeDisposable());
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeText(baseHotelDetailViewModel.getPromoMessageObservable(), this.this$0.getPromoMessage()), this.this$0.getCompositeDisposable());
                InterfaceC83962c interfaceC83962cSubscribe4 = baseHotelDetailViewModel.getPriceSummaryDataObservable().withLatestFrom(baseHotelDetailViewModel.getParamsSubject(), new InterfaceC88513c() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$5
                    @Override // zs3.InterfaceC88513c
                    public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                        apply((PriceSummaryData) obj, (HotelSearchParams) obj2);
                        return Unit.f159932a;
                    }

                    public final void apply(PriceSummaryData priceSummaryData, HotelSearchParams hotelSearchParams) {
                        baseHotelDetailViewModel.getHotelTracking().trackPriceQuoteInitiated(String.valueOf(hotelSearchParams.getCheckIn()), String.valueOf(hotelSearchParams.getCheckOut()), hotelSearchParams.getAdults(), hotelSearchParams.getChildren().size());
                    }
                }).subscribe();
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.this$0.getCompositeDisposable());
                AbstractC80849q<R> map = baseHotelDetailViewModel.getHotelErrorMessage().map(new InterfaceC88525o() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$6
                    @Override // zs3.InterfaceC88525o
                    public final Boolean apply(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return Boolean.valueOf(!StringsKt.m130339n0(it));
                    }
                });
                final HotelDetailContentView hotelDetailContentView4 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe5 = map.subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean isNotBlank) {
                        Intrinsics.checkNotNullParameter(isNotBlank, "isNotBlank");
                        if (!isNotBlank.booleanValue()) {
                            hotelDetailContentView4.getOfferErrorMessageContainer().setVisibility(8);
                        } else {
                            hotelDetailContentView4.getOfferErrorMessageContainer().setVisibility(0);
                            hotelDetailContentView4.setHotelErrorMessagePadding();
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.this$0.getCompositeDisposable());
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeTextAndVisibility(baseHotelDetailViewModel.getHotelErrorMessage(), this.this$0.getOfferErrorMessageTextView()), this.this$0.getCompositeDisposable());
                InterfaceC83962c interfaceC83962cSubscribe6 = baseHotelDetailViewModel.getHotelErrorMessage().filter(new InterfaceC88527q() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$8
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        return !StringsKt.m130339n0(errorMessage);
                    }
                }).withLatestFrom(baseHotelDetailViewModel.getParamsSubject(), new InterfaceC88513c() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$9
                    @Override // zs3.InterfaceC88513c
                    public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                        apply((String) obj, (HotelSearchParams) obj2);
                        return Unit.f159932a;
                    }

                    public final void apply(String errorMessage, HotelSearchParams hotelSearchParams) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        baseHotelDetailViewModel.getHotelTracking().trackPriceQuoteError(String.valueOf(hotelSearchParams.getCheckIn()), String.valueOf(hotelSearchParams.getCheckOut()), hotelSearchParams.getAdults(), hotelSearchParams.getChildren().size(), errorMessage);
                    }
                }).subscribe();
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, this.this$0.getCompositeDisposable());
                ViewGroup payByPhoneContainer = this.this$0.getPayByPhoneContainer();
                final Context context2 = context;
                ViewOnClickExtensionsKt.subscribeOnClick(payByPhoneContainer, new Function1<View, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$10
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view) {
                        invoke2(view);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(View view) {
                        baseHotelDetailViewModel.makePhoneCall(context2);
                    }
                });
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(baseHotelDetailViewModel.getShowSelectRoomLayout(), this.this$0.getSelectRoomLayout()), this.this$0.getCompositeDisposable());
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(baseHotelDetailViewModel.getShowSelectRoomHeading(), this.this$0.getSelectRoomHeading()), this.this$0.getCompositeDisposable());
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(baseHotelDetailViewModel.getShowCommonAmenityText(), this.this$0.getCommonAmenityText()), this.this$0.getCompositeDisposable());
                if (baseHotelDetailViewModel.isChangeDatesEnabled()) {
                    C78331a<String> searchInfoObservable = baseHotelDetailViewModel.getSearchInfoObservable();
                    final HotelDetailContentView hotelDetailContentView5 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe7 = searchInfoObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$11
                        @Override // zs3.InterfaceC88517g
                        public final void accept(String str) {
                            hotelDetailContentView5.getDateSelectorWidget().setVisibility(0);
                            hotelDetailContentView5.getDateSelectorWidget().setText(str);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe7, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe7, this.this$0.getCompositeDisposable());
                    UDSFormField dateSelectorWidget = this.this$0.getDateSelectorWidget();
                    final HotelDetailContentView hotelDetailContentView6 = this.this$0;
                    dateSelectorWidget.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$12
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            hotelDetailContentView6.showChangeDatesDialog();
                            baseHotelDetailViewModel.getHotelTracking().trackInfositeChangeDateClick();
                        }
                    });
                    C78331a<String> searchInfoObservable2 = baseHotelDetailViewModel.getSearchInfoObservable();
                    final HotelDetailContentView hotelDetailContentView7 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe8 = searchInfoObservable2.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$13
                        @Override // zs3.InterfaceC88517g
                        public final void accept(String str) {
                            AccessibilityUtil.appendRoleContDesc(hotelDetailContentView7.getDateSelectorWidget(), str + ", " + hotelDetailContentView7.stringSource.fetch(C15181R.string.modify_date_cont_desc), C10001R.string.accessibility_cont_desc_role_button);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe8, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe8, this.this$0.getCompositeDisposable());
                }
                if (baseHotelDetailViewModel.shouldShowTravelerSelector()) {
                    C78332b<String> roomAndGuestStringSubject = baseHotelDetailViewModel.getRoomAndGuestStringSubject();
                    final HotelDetailContentView hotelDetailContentView8 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe9 = roomAndGuestStringSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$14
                        @Override // zs3.InterfaceC88517g
                        public final void accept(String str) {
                            if (hotelDetailContentView8.getViewModel().isPackageHotel()) {
                                return;
                            }
                            hotelDetailContentView8.getTravelerSelectorWidget().setVisibility(0);
                            hotelDetailContentView8.getTravelerSelectorWidget().setText(str);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe9, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe9, this.this$0.getCompositeDisposable());
                    if (!this.this$0.getViewModel().isPackageHotel()) {
                        UDSFormField travelerSelectorWidget = this.this$0.getTravelerSelectorWidget();
                        final HotelDetailContentView hotelDetailContentView9 = this.this$0;
                        travelerSelectorWidget.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$15
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                hotelDetailContentView9.showTravelersSelector();
                            }
                        });
                    }
                    C78332b<String> roomAndGuestStringSubject2 = baseHotelDetailViewModel.getRoomAndGuestStringSubject();
                    final HotelDetailContentView hotelDetailContentView10 = this.this$0;
                    InterfaceC83962c interfaceC83962cSubscribe10 = roomAndGuestStringSubject2.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$16
                        @Override // zs3.InterfaceC88517g
                        public final void accept(String str) {
                            AccessibilityUtil.appendRoleContDesc(hotelDetailContentView10.getTravelerSelectorWidget(), str + ", " + hotelDetailContentView10.stringSource.fetch(C15181R.string.modify_traveller_cont_desc), C10001R.string.accessibility_cont_desc_role_button);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe10, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe10, this.this$0.getCompositeDisposable());
                }
                C83961b compositeDisposable = this.this$0.getCompositeDisposable();
                C78332b<kotlin.Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> showETPBottomSheetSubject = baseHotelDetailViewModel.getShowETPBottomSheetSubject();
                final HotelDetailContentView hotelDetailContentView11 = this.this$0;
                final Context context3 = context;
                compositeDisposable.mo25118a(showETPBottomSheetSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$17
                    @Override // zs3.InterfaceC88517g
                    public final void accept(final kotlin.Pair<? extends HotelOffersResponse.HotelRoomResponse, Boolean> pair) {
                        final ETPBottomSheetFragment companion = ETPBottomSheetFragment.INSTANCE.getInstance();
                        C83961b compositeDisposable2 = hotelDetailContentView11.getCompositeDisposable();
                        C78332b<HotelOffersResponse.HotelRoomResponse> roomPriceOptionSelection = companion.getRoomPriceOptionSelection();
                        final HotelDetailContentView hotelDetailContentView12 = hotelDetailContentView11;
                        AbstractC80849q<HotelOffersResponse.HotelRoomResponse> abstractC80849qDoOnSubscribe = roomPriceOptionSelection.doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$17.1
                            @Override // zs3.InterfaceC88517g
                            public final void accept(InterfaceC83962c subscription) {
                                Intrinsics.checkNotNullParameter(subscription, "subscription");
                                hotelDetailContentView12.getCompositeDisposable().mo25118a(subscription);
                            }
                        });
                        final BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                        compositeDisposable2.mo25118a(abstractC80849qDoOnSubscribe.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$17.2
                            @Override // zs3.InterfaceC88517g
                            public final void accept(HotelOffersResponse.HotelRoomResponse hotelRoomResponse) {
                                companion.dismiss();
                                baseHotelDetailViewModel2.getRoomPriceOptionSelectedSubject().onNext(new kotlin.Pair<>(hotelRoomResponse, pair.m122971f()));
                            }
                        }));
                        HotelOffersResponse.HotelRoomResponse hotelRoomResponseM122970e = pair.m122970e();
                        Context context4 = context3;
                        Intrinsics.m123813h(context4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        FragmentManager supportFragmentManager = ((FragmentActivity) context4).getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        companion.show(hotelRoomResponseM122970e, supportFragmentManager);
                        hotelDetailContentView11.getViewModel().logShowBexEtpBottomSheetFromBottomBar();
                    }
                }));
                C83961b compositeDisposable2 = this.this$0.getCompositeDisposable();
                C78332b<PriceDetailData> showRoomPriceDetailsSubject = baseHotelDetailViewModel.getShowRoomPriceDetailsSubject();
                final Context context4 = context;
                compositeDisposable2.mo25118a(showRoomPriceDetailsSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$18
                    @Override // zs3.InterfaceC88517g
                    public final void accept(PriceDetailData priceDetailData) {
                        baseHotelDetailViewModel.setPriceDetailsDataForWebView(priceDetailData);
                        PriceBreakDownActivity.Companion companion = PriceBreakDownActivity.INSTANCE;
                        Context context5 = context4;
                        Intrinsics.m123812g(priceDetailData);
                        context4.startActivity(companion.createIntent(context5, priceDetailData));
                    }
                }));
                C78332b<Unit> vacationRentalChangeSearchHeadingUpdateSubject = baseHotelDetailViewModel.getVacationRentalChangeSearchHeadingUpdateSubject();
                final HotelDetailContentView hotelDetailContentView12 = this.this$0;
                final Context context5 = context;
                InterfaceC83962c interfaceC83962cSubscribe11 = vacationRentalChangeSearchHeadingUpdateSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$19
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        hotelDetailContentView12.getSelectRoomHeading().setText(context5.getString(C15181R.string.change_search_heading));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe11, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe11, this.this$0.getCompositeDisposable());
                C78332b<String> roomStpInfoClickedSubject = baseHotelDetailViewModel.getRoomStpInfoClickedSubject();
                final HotelDetailContentView hotelDetailContentView13 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe12 = roomStpInfoClickedSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$20
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        HotelDetailContentView hotelDetailContentView14 = hotelDetailContentView13;
                        Intrinsics.m123812g(str);
                        hotelDetailContentView14.showStpInfoAlertDialog(str);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe12, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe12, this.this$0.getCompositeDisposable());
                this.this$0.showPropertyNavigationMenu(baseHotelDetailViewModel);
                this.this$0.showPropertyDetailsSignalComponent();
                this.this$0.showPropertySummarySharedUIComponent(baseHotelDetailViewModel);
                this.this$0.showPropertySpacesVrSharedUIComponent(baseHotelDetailViewModel);
                if (baseHotelDetailViewModel.isPriceBlockRedesignEnabled(C87042g0.f359895a.m273244b(context))) {
                    this.this$0.addPriceSummaryDivider();
                }
                this.this$0.showPriceSummaryVrSharedUIComponent(baseHotelDetailViewModel);
                this.this$0.showHaveAQuestionSharedUIComponent(baseHotelDetailViewModel);
                this.this$0.showPropertyContent(baseHotelDetailViewModel);
                this.this$0.showContactHostExperience(baseHotelDetailViewModel);
                this.this$0.showDamageAndIncidental(baseHotelDetailViewModel);
                this.this$0.showReviewsList(baseHotelDetailViewModel);
                this.this$0.showReportingContent(baseHotelDetailViewModel);
                this.this$0.setupCalendarComposeView(baseHotelDetailViewModel);
                this.this$0.setPaddingForExpediaAndHotel();
                if (this.this$0.getViewModel().showSponsoredContentPartnerGalleryAd()) {
                    this.this$0.showPartnerGalleryAdContent(baseHotelDetailViewModel);
                }
                this.this$0.showRangeIndicator(baseHotelDetailViewModel);
                if (this.this$0.isOneKeyPrenotificationEnabled() || TnLEvaluator.DefaultImpls.isVariantOne$default(baseHotelDetailViewModel.getTnLEvaluator(), TnLMVTValue.SURFACE_AFTER_WIZARD_BANNER_NATIVE_TOGGLE, false, 2, null)) {
                    this.this$0.setTravelAdvisoryBanner(baseHotelDetailViewModel);
                }
                if (baseHotelDetailViewModel.isRecentReviewsVariant()) {
                    this.this$0.showRecentReviewsComponent(baseHotelDetailViewModel);
                }
                C78332b<kotlin.Pair<String, AbstractC46506w0<PropertySearchCriteriaInput>>> showSimilarProperties = baseHotelDetailViewModel.getShowSimilarProperties();
                final HotelDetailContentView hotelDetailContentView14 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe13 = showSimilarProperties.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$21
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<String, ? extends AbstractC46506w0<PropertySearchCriteriaInput>> pair) {
                        if (hotelDetailContentView14.getViewModel().shouldShowSimilarProperties()) {
                            hotelDetailContentView14.showSimilarProperties(pair.m122970e(), AbstractC46506w0.INSTANCE.m146519c(pair.m122971f().m146515a()));
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe13, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe13, this.this$0.getCompositeDisposable());
                C78332b<kotlin.Pair<HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish>> showSharedUIOfferComponentOnOneKeyToggleStateChange = baseHotelDetailViewModel.getShowSharedUIOfferComponentOnOneKeyToggleStateChange();
                final HotelDetailContentView hotelDetailContentView15 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe14 = showSharedUIOfferComponentOnOneKeyToggleStateChange.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$22
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        HotelDetailContentView hotelDetailContentView16 = hotelDetailContentView15;
                        BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                        Intrinsics.m123812g(pair);
                        hotelDetailContentView16.showSharedUIComponent(baseHotelDetailViewModel2, pair);
                    }
                }, new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$23
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Throwable error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Log.m40570w("SUIOfferComponent", "Error", error);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe14, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe14, this.this$0.getCompositeDisposable());
                C78332b<kotlin.Pair<HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish>> showSharedUIOfferComponent = baseHotelDetailViewModel.getShowSharedUIOfferComponent();
                final HotelDetailContentView hotelDetailContentView16 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe15 = showSharedUIOfferComponent.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$24
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        HotelDetailContentView hotelDetailContentView17 = hotelDetailContentView16;
                        BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                        Intrinsics.m123812g(pair);
                        hotelDetailContentView17.showSharedUIComponent(baseHotelDetailViewModel2, pair);
                    }
                }, new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$25
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Throwable error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Log.m40570w("SUIOfferComponent", "Error", error);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe15, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe15, this.this$0.getCompositeDisposable());
                C78332b<kotlin.Pair<HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish>> showVrbexSharedUIOfferComponentOnOneKeyToggleStateChange = baseHotelDetailViewModel.getShowVrbexSharedUIOfferComponentOnOneKeyToggleStateChange();
                final HotelDetailContentView hotelDetailContentView17 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe16 = showVrbexSharedUIOfferComponentOnOneKeyToggleStateChange.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$26
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        HotelDetailContentView hotelDetailContentView18 = hotelDetailContentView17;
                        BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                        Intrinsics.m123812g(pair);
                        hotelDetailContentView18.showSharedUIComponent(baseHotelDetailViewModel2, pair);
                    }
                }, new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$27
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Throwable error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Log.m40570w("SUIOfferComponent", "Error", error);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe16, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe16, this.this$0.getCompositeDisposable());
                C78332b<AbstractC85395g0> propertyOfferExternalLaunchSubject = baseHotelDetailViewModel.getPropertyOfferExternalLaunchSubject();
                final HotelDetailContentView hotelDetailContentView18 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe17 = propertyOfferExternalLaunchSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$28
                    @Override // zs3.InterfaceC88517g
                    public final void accept(AbstractC85395g0 abstractC85395g0) {
                        HotelDetailContentView hotelDetailContentView19 = hotelDetailContentView18;
                        Intrinsics.m123812g(abstractC85395g0);
                        hotelDetailContentView19.handlePropertyOffersExternalLaunch(abstractC85395g0);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe17, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe17, this.this$0.getCompositeDisposable());
                InterfaceC83962c interfaceC83962cSubscribe18 = baseHotelDetailViewModel.getAbsExternalLaunchSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$viewModel$2$29
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Triple<Boolean, RatePlan, ? extends List<String>> triple) {
                        baseHotelDetailViewModel.handleReserveButtonClickFromSharedUI(triple.m122988d().booleanValue(), triple.m122989e(), triple.m122990f());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe18, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe18, this.this$0.getCompositeDisposable());
            }
        };
    }

    private final void BottomSpacerForTabletOrMobile(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-66520427);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = false;
            }
            if (i18 != 0) {
                z15 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-66520427, i16, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.BottomSpacerForTabletOrMobile (HotelDetailContentView.kt:1560)");
            }
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(1133410976);
                if (getViewModel().isAppShellFeatureGateEnabled()) {
                    interfaceC3048aMo12172C.mo12271u(1133520189);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48256S5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1133631696);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1133737809);
                if (z14) {
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final boolean z16 = z14;
        final boolean z17 = z15;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.content.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailContentView.BottomSpacerForTabletOrMobile$lambda$23(this.f52497d, z16, z17, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSpacerForTabletOrMobile$lambda$23(HotelDetailContentView hotelDetailContentView, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelDetailContentView.BottomSpacerForTabletOrMobile(z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LoadOffersInquiry(androidx.compose.p019ui.Modifier r19, boolean r20, final boolean r21, final md0.PrimaryPropertyCriteriaInput r22, final java.lang.String r23, final boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.content.HotelDetailContentView.LoadOffersInquiry(androidx.compose.ui.Modifier, boolean, boolean, md0.lw2, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadOffersInquiry$lambda$19$lambda$18(HotelDetailContentView hotelDetailContentView, String str, AbstractC75743k0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        INSTANCE.handleOffersInquiryAction(action, hotelDetailContentView.getViewModel(), str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadOffersInquiry$lambda$20(HotelDetailContentView hotelDetailContentView, Modifier modifier, boolean z14, boolean z15, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, String str, boolean z16, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelDetailContentView.LoadOffersInquiry(modifier, z14, z15, primaryPropertyCriteriaInput, str, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void OffersContactHost(final String str, final PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, final boolean z14, final boolean z15, final boolean z16, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z17;
        float fM48461s5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(436832994);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(primaryPropertyCriteriaInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            z17 = z16;
            i15 |= interfaceC3048aMo12172C.mo12274v(z17) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z17 = z16;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(436832994, i16, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.OffersContactHost (HotelDetailContentView.kt:1450)");
            }
            boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(getViewModel().getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null);
            boolean z18 = ((float) ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp) > EnumC46542e.f187004e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-599244269);
            int i17 = i16 & 896;
            boolean zMo12203Q = ((i16 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(primaryPropertyCriteriaInput) | (i17 == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.hotels.infosite.details.content.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HotelDetailContentView.OffersContactHost$lambda$15$lambda$14(this.f52574d, str, primaryPropertyCriteriaInput, z14, (C75768s1) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C15262x7f93d645(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(coroutineScope, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            if (zIsVariant$default) {
                interfaceC3048aMo12172C.mo12271u(-599229781);
                fM48461s5 = C6543a.m28548a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(-599228329);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(modifierM7573h, fM48461s5, 0.0f, 2, null), ProductDetailsIdentifiers.TEST_TAG_OFFERS_CONTACT_HOST);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            boolean z19 = z18;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i18 = (i16 >> 9) & 910;
            TopSpacerForTabletOrMobile(z15, z19, interfaceC3048aMo12172C, i18, 0);
            int i19 = i16 << 3;
            LoadOffersInquiry(C1998d1.m7350m(companion2, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), false, z14, primaryPropertyCriteriaInput, str, z17, interfaceC3048aMo12172C, ((i16 << 6) & 7168) | i17 | ((i16 << 12) & 57344) | (458752 & i19) | (i19 & 3670016), 2);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            BottomSpacerForTabletOrMobile(z15, z19, interfaceC3048aMo12172C, i18, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.content.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailContentView.OffersContactHost$lambda$17(this.f52578d, str, primaryPropertyCriteriaInput, z14, z15, z16, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffersContactHost$lambda$15$lambda$14(final HotelDetailContentView hotelDetailContentView, final String str, final PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, final boolean z14, C75768s1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getTopic() == EnumC75771t1.f306873d) {
            hotelDetailContentView.observeLoginChangesFromContactHostComponent(new Function1() { // from class: com.expedia.hotels.infosite.details.content.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotelDetailContentView.OffersContactHost$lambda$15$lambda$14$lambda$13(this.f52482d, str, primaryPropertyCriteriaInput, z14, ((Boolean) obj).booleanValue());
                }
            });
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffersContactHost$lambda$15$lambda$14$lambda$13(HotelDetailContentView hotelDetailContentView, String str, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, boolean z14, boolean z15) {
        hotelDetailContentView.loadContactHost(str, primaryPropertyCriteriaInput, z14, z15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffersContactHost$lambda$17(HotelDetailContentView hotelDetailContentView, String str, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, boolean z14, boolean z15, boolean z16, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelDetailContentView.OffersContactHost(str, primaryPropertyCriteriaInput, z14, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewsOverlay$lambda$43$lambda$42(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewsOverlay$lambda$46$lambda$45$lambda$44(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewsOverlay$lambda$47(HotelDetailContentView hotelDetailContentView, PropertySearchCriteriaInput propertySearchCriteriaInput, String str, String str2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelDetailContentView.ReviewsOverlay$hotels_release(propertySearchCriteriaInput, str, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private final void TopSpacerForTabletOrMobile(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(19283491);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = false;
            }
            if (i18 != 0) {
                z15 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(19283491, i16, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.TopSpacerForTabletOrMobile (HotelDetailContentView.kt:1544)");
            }
            if (getViewModel().isAppShellFeatureGateEnabled()) {
                interfaceC3048aMo12172C.mo12271u(-2124109464);
                if (!z15) {
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2123972692);
                if (z14) {
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final boolean z16 = z14;
        final boolean z17 = z15;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.content.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelDetailContentView.TopSpacerForTabletOrMobile$lambda$22(this.f52491d, z16, z17, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopSpacerForTabletOrMobile$lambda$22(HotelDetailContentView hotelDetailContentView, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelDetailContentView.TopSpacerForTabletOrMobile(z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPriceSummaryDivider() {
        ViewExtensionsKt.setVisibility(getPropertyPriceSummaryDividerVrComposeView(), true);
        getPropertyPriceSummaryDividerVrComposeView().setContent(C76975c.m241306c(418301949, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.addPriceSummaryDivider.1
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
                    C3049b.m12472S(418301949, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.addPriceSummaryDivider.<anonymous> (HotelDetailContentView.kt:1089)");
                }
                final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                kotlin.Function0.m31516e(C76975c.m241308e(-2124157789, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.addPriceSummaryDivider.1.1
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
                            C3049b.m12472S(-2124157789, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.addPriceSummaryDivider.<anonymous>.<anonymous> (HotelDetailContentView.kt:1090)");
                        }
                        if (TnLEvaluator.DefaultImpls.isVariant$default(hotelDetailContentView.getViewModel().getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null)) {
                            interfaceC3048a2.mo12271u(164022991);
                            C2049t1.m7612a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48264T5(interfaceC3048a2, C18518c.f60318b), 1, null), interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                        } else {
                            interfaceC3048a2.mo12271u(164157996);
                            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                            C18518c c18518c = C18518c.f60317a;
                            int i16 = C18518c.f60318b;
                            C18452r.m46347a(C1998d1.m7351n(modifierM7573h, c18518c.m48112A5(interfaceC3048a2, i16), c18518c.m48152F5(interfaceC3048a2, i16), c18518c.m48112A5(interfaceC3048a2, i16), c18518c.m48128C5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                        }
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

    private final void addViewToRoomContainer(View roomView) {
        ViewParent parent = roomView.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(roomView);
        }
        getRoomContainer().addView(roomView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dc0 createDamageLiability(HotelFeeType feeType) {
        int i14 = feeType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[feeType.ordinal()];
        if (i14 == 1) {
            return dc0.f189743g;
        }
        if (i14 != 2) {
            return null;
        }
        return dc0.f189744h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayRoomRateHeader() {
        getRoomRateHeader().setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusRoomsForAlly$lambda$51$lambda$50(HotelDetailContentView hotelDetailContentView, int i14) {
        View childAt;
        if (hotelDetailContentView.getRoomContainer().getChildCount() < 0 || (childAt = hotelDetailContentView.getRoomContainer().getChildAt(0)) == null) {
            return;
        }
        View viewFindViewById = childAt.findViewById(C15181R.id.room_type_text_view);
        if (childAt.findViewById(i14) != null) {
            if (viewFindViewById != null) {
                viewFindViewById.setAccessibilityTraversalAfter(i14);
            }
        } else {
            if (viewFindViewById != null) {
                viewFindViewById.clearFocus();
            }
            if (viewFindViewById != null) {
                viewFindViewById.requestFocus();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getCalendarComposeView() {
        return (ComposeView) this.calendarComposeView.getValue(this, $$delegatedProperties[25]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getCommonAmenityText() {
        return (TextView) this.commonAmenityText.getValue(this, $$delegatedProperties[31]);
    }

    private final View getCurrentRoomContainer() {
        return getAbsSharedUIView().getVisibility() == 0 ? getAbsSharedUIView() : getRoomContainer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSFormField getDateSelectorWidget() {
        return (UDSFormField) this.dateSelectorWidget.getValue(this, $$delegatedProperties[23]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getFastTrackNavBar() {
        return (ComposeView) this.fastTrackNavBar.getValue(this, $$delegatedProperties[16]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewStub getHotelDetailPromoContainerViewStub() {
        return (ViewStub) this.hotelDetailPromoContainerViewStub.getValue(this, $$delegatedProperties[2]);
    }

    private final FrameLayout getHotelMessagingContainer() {
        return (FrameLayout) this.hotelMessagingContainer.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC78634e getInfoBatching(BaseHotelDetailViewModel vm4) {
        return vm4.isBatchingEnabled() ? new AbstractC78634e.Key(HotelBatchingConstantsKt.LODGING_INFO) : AbstractC78634e.b.f322201b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewGroup getOfferErrorMessageContainer() {
        return (ViewGroup) this.offerErrorMessageContainer.getValue(this, $$delegatedProperties[28]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getOfferErrorMessageTextView() {
        return (TextView) this.offerErrorMessageTextView.getValue(this, $$delegatedProperties[29]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC78634e getOffersBatching(BaseHotelDetailViewModel vm4) {
        return vm4.isBatchingEnabled() ? new AbstractC78634e.Key(HotelBatchingConstantsKt.LODGING_OFFERS) : AbstractC78634e.b.f322201b;
    }

    private final int getPDPComponentAnchor(String componentId) {
        switch (componentId.hashCode()) {
            case -1857640538:
                if (componentId.equals(OTUXParamsKeys.OT_UX_SUMMARY)) {
                    return getPropertySummaryComposeView().getBottom();
                }
                return 0;
            case -1552030942:
                if (componentId.equals("price-summary")) {
                    return getCurrentRoomContainer().getTop();
                }
                return 0;
            case -1339126929:
                if (componentId.equals("damage")) {
                    return getDamageIncidentalComposeView().getBottom();
                }
                return 0;
            case -1304940161:
                if (componentId.equals("range-indicator")) {
                    return getRangeIndicator().getBottom();
                }
                return 0;
            case -1019793001:
                if (componentId.equals("offers")) {
                    return getCurrentRoomContainer().getTop();
                }
                return 0;
            case -896192467:
                if (componentId.equals("spaces")) {
                    return getPropertySpacesVrComposeView().getTop();
                }
                return 0;
            case -319639466:
                if (componentId.equals("traveler-qa")) {
                    return getTravelerQAView().getBottom();
                }
                return 0;
            case -178324674:
                if (componentId.equals("calendar")) {
                    return getCalendarComposeView().getBottom();
                }
                return 0;
            case 96370:
                if (componentId.equals("abs")) {
                    return getAbsSharedUIView().getBottom();
                }
                return 0;
            case 40533480:
                if (componentId.equals("contactHost")) {
                    return getPropertyContactHostNewSectionComposeView().getBottom();
                }
                return 0;
            case 286823081:
                if (componentId.equals("recent-reviews")) {
                    return (getRecentReviewsComposeView().getBottom() + getRecentReviewsComposeView().getTop()) / 2;
                }
                return 0;
            case 951530617:
                if (componentId.equals("content")) {
                    return getPropertyContentComposeView().getTop() + ((getPropertyContentComposeView().getBottom() - getPropertyContentComposeView().getTop()) / 5);
                }
                return 0;
            case 1099953179:
                if (componentId.equals(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID)) {
                    return (getPropertyReviewsList().getBottom() + getPropertyReviewsList().getTop()) / 2;
                }
                return 0;
            case 1187102400:
                if (componentId.equals("advisory-banner")) {
                    return getTravelAdvisoryBanner().getBottom();
                }
                return 0;
            case 1419891285:
                if (componentId.equals("similar-properties")) {
                    return getSimilarPropertiesView().getBottom();
                }
                return 0;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewGroup getPayByPhoneContainer() {
        return (ViewGroup) this.payByPhoneContainer.getValue(this, $$delegatedProperties[33]);
    }

    private final TextView getPayByPhoneTextView() {
        return (TextView) this.payByPhoneTextView.getValue(this, $$delegatedProperties[34]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getPromoMessage() {
        return (TextView) this.promoMessage.getValue(this, $$delegatedProperties[3]);
    }

    private final ComposeView getPropertyPriceSummaryDividerVrComposeView() {
        return (ComposeView) this.propertyPriceSummaryDividerVrComposeView.getValue(this, $$delegatedProperties[18]);
    }

    private final ComposeView getPropertyPriceSummaryVrComposeView() {
        return (ComposeView) this.propertyPriceSummaryVrComposeView.getValue(this, $$delegatedProperties[19]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getRangeIndicator() {
        return (ComposeView) this.rangeIndicator.getValue(this, $$delegatedProperties[36]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getRangeIndicatorSuvr() {
        return (ComposeView) this.rangeIndicatorSuvr.getValue(this, $$delegatedProperties[37]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getRegularLoyaltyMessage() {
        return (TextView) this.regularLoyaltyMessage.getValue(this, $$delegatedProperties[27]);
    }

    private final LinearLayout getRoomRateHeader() {
        return (LinearLayout) this.roomRateHeader.getValue(this, $$delegatedProperties[30]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getRoomRateRegularLoyaltyAppliedView() {
        return (LinearLayout) this.roomRateRegularLoyaltyAppliedView.getValue(this, $$delegatedProperties[32]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getSelectRoomHeading() {
        return (TextView) this.selectRoomHeading.getValue(this, $$delegatedProperties[22]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getSelectRoomLayout() {
        return (LinearLayout) this.selectRoomLayout.getValue(this, $$delegatedProperties[21]);
    }

    private final Space getSpace() {
        return (Space) this.space.getValue(this, $$delegatedProperties[35]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSFormField getTravelerSelectorWidget() {
        return (UDSFormField) this.travelerSelectorWidget.getValue(this, $$delegatedProperties[24]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNavigationIntent(String componentTarget) {
        scrollToView(getPDPComponentAnchor(componentTarget));
    }

    private final boolean isABSRoomContainerAbove(float top) {
        getAbsSharedUIView().getLocationOnScreen(this.roomContainerPosition);
        return ((float) (this.roomContainerPosition[1] + getAbsSharedUIView().getHeight())) < top;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isOneKeyPrenotificationEnabled() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(getViewModel().getTnLEvaluator(), TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER, false, 2, null) || TnLEvaluator.DefaultImpls.isVariantOne$default(getViewModel().getTnLEvaluator(), TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER_WITH_DATES, false, 2, null);
    }

    private final boolean isRoomContainerAbove(float top) {
        View currentRoomContainer = getCurrentRoomContainer();
        currentRoomContainer.getLocationOnScreen(this.roomContainerPosition);
        return ((float) (this.roomContainerPosition[1] + currentRoomContainer.getHeight())) < top;
    }

    private final boolean isRoomContainerBelow(float bottom) {
        getCurrentRoomContainer().getLocationOnScreen(this.roomContainerPosition);
        return ((float) this.roomContainerPosition[1]) < bottom;
    }

    private final boolean isTabletAndFeatureOn() {
        return this.resourceSource.isLargeTablet();
    }

    private final void loadContactHost(final String propertyId, final PrimaryPropertyCriteriaInput primarySearchCriteria, final boolean petsIncluded, final boolean showInquiryViewDirectly) {
        final InterfaceC76973a interfaceC76973aM241306c = C76975c.m241306c(-214259522, true, new Function3<Boolean, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$loadContactHost$content$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(bool.booleanValue(), interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(final boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12274v(z14) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-214259522, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.loadContactHost.<anonymous> (HotelDetailContentView.kt:1433)");
                }
                final HotelDetailContentView hotelDetailContentView = this.this$0;
                final String str = propertyId;
                final PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput = primarySearchCriteria;
                final boolean z15 = petsIncluded;
                final boolean z16 = showInquiryViewDirectly;
                kotlin.Function0.m31516e(C76975c.m241308e(-646023464, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$loadContactHost$content$1.1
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
                            C3049b.m12472S(-646023464, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.loadContactHost.<anonymous>.<anonymous> (HotelDetailContentView.kt:1434)");
                        }
                        hotelDetailContentView.OffersContactHost(str, primaryPropertyCriteriaInput, z15, z14, z16, interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        });
        getPropertyContactHostNewSectionComposeView().setVisibility(0);
        getPropertyContactHostNewSectionComposeView().setContent(C76975c.m241306c(1736045257, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.loadContactHost.1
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
                    C3049b.m12472S(1736045257, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.loadContactHost.<anonymous> (HotelDetailContentView.kt:1439)");
                }
                interfaceC76973aM241306c.invoke(Boolean.TRUE, interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    public static /* synthetic */ void loadContactHost$default(HotelDetailContentView hotelDetailContentView, String str, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        hotelDetailContentView.loadContactHost(str, primaryPropertyCriteriaInput, z14, z15);
    }

    private final void observeLoginChangesFromContactHostComponent(final Function1<? super Boolean, Unit> refreshContactHostComponent) {
        final C83961b c83961b = new C83961b();
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getUserLoginStateChangeListener().getUserLoginStateChanged().subscribeOn(C76443a.m239500d()).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.observeLoginChangesFromContactHostComponent.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                refreshContactHostComponent.invoke(it);
                c83961b.dispose();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getUserLoginStateCloseListener().getClosed().subscribeOn(C76443a.m239500d()).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.observeLoginChangesFromContactHostComponent.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit it) {
                Intrinsics.checkNotNullParameter(it, "it");
                c83961b.dispose();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void observeLoginChangesFromContactHostComponent$default(HotelDetailContentView hotelDetailContentView, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = new Function1() { // from class: com.expedia.hotels.infosite.details.content.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return HotelDetailContentView.observeLoginChangesFromContactHostComponent$lambda$21(((Boolean) obj2).booleanValue());
                }
            };
        }
        hotelDetailContentView.observeLoginChangesFromContactHostComponent(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLoginChangesFromContactHostComponent$lambda$21(boolean z14) {
        return Unit.f159932a;
    }

    private final void priceViewAlpha(float ratio) {
        getRoomRateRegularLoyaltyAppliedView().setAlpha(ratio);
    }

    private final void recycleRoomImageViews() {
        int childCount = getRoomContainer().getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getRoomContainer().getChildAt(i14);
            HotelRoomHeaderView hotelRoomHeaderView = childAt instanceof HotelRoomHeaderView ? (HotelRoomHeaderView) childAt : null;
            if (hotelRoomHeaderView != null) {
                hotelRoomHeaderView.recycleImageView();
            }
        }
    }

    private final void scrollToView(int yPosition) {
        ViewParent parent = getParent().getParent();
        ScrollView scrollView = parent instanceof ScrollView ? (ScrollView) parent : null;
        if (scrollView != null) {
            scrollView.smoothScrollTo(0, yPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPaddingForExpediaAndHotel() {
        boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(getViewModel().getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null);
        LinearLayout linearLayout = (LinearLayout) findViewById(C15181R.id.ll_select_room);
        if (zIsVariant$default) {
            ((Space) findViewById(C15181R.id.space_top_select_room)).setVisibility(8);
        }
        int dimensionPixelSize = zIsVariant$default ? DeviceUtils.isTablet(getContext()) ? getResources().getDimensionPixelSize(C18515R.dimen.spacing__twelve) : getResources().getDimensionPixelSize(C18515R.dimen.spacing__six) : getResources().getDimensionPixelSize(C18515R.dimen.spacing__3x);
        linearLayout.setPaddingRelative(dimensionPixelSize, getResources().getDimensionPixelSize(C18515R.dimen.standard__spacing__extra_large), dimensionPixelSize, getResources().getDimensionPixelSize(C18515R.dimen.spacing__0x));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupCalendarComposeView(final BaseHotelDetailViewModel vm4) {
        InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUIOfferComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.setupCalendarComposeView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                ViewExtensionsKt.setVisibility(HotelDetailContentView.this.getCalendarComposeView(), true);
                ComposeView calendarComposeView = HotelDetailContentView.this.getCalendarComposeView();
                final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                calendarComposeView.setContent(C76975c.m241306c(-2033324562, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.setupCalendarComposeView.1.1

                    /* compiled from: HotelDetailContentView.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$setupCalendarComposeView$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894951 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ BaseHotelDetailViewModel.PropertySharedUiPublish $data;
                        final /* synthetic */ InterfaceC53449i1<Boolean> $showCalendar;
                        final /* synthetic */ BaseHotelDetailViewModel $vm;
                        final /* synthetic */ HotelDetailContentView this$0;

                        public C894951(BaseHotelDetailViewModel baseHotelDetailViewModel, BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish, HotelDetailContentView hotelDetailContentView, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                            this.$vm = baseHotelDetailViewModel;
                            this.$data = propertySharedUiPublish;
                            this.this$0 = hotelDetailContentView;
                            this.$showCalendar = interfaceC53449i1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(HotelDetailContentView hotelDetailContentView, InterfaceC53449i1 interfaceC53449i1, AbstractC32026e dateSelectorAction) {
                            Intrinsics.checkNotNullParameter(dateSelectorAction, "dateSelectorAction");
                            if (dateSelectorAction instanceof AbstractC32026e.OnDatesSubmitted) {
                                InterfaceC24583d selectionState = ((AbstractC32026e.OnDatesSubmitted) dateSelectorAction).getSelectionState();
                                BaseHotelDetailViewModel viewModel = hotelDetailContentView.getViewModel();
                                java.time.LocalDate localDate = (java.time.LocalDate) CollectionsKt.firstOrNull(selectionState.getSelection().m72622b());
                                LocalDate localDate2 = localDate != null ? new LocalDate(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth()) : null;
                                java.time.LocalDate localDate3 = (java.time.LocalDate) CollectionsKt.m123306I0(selectionState.getSelection().m72622b());
                                viewModel.onNewCalendarDateChanged(localDate2, localDate3 != null ? new LocalDate(localDate3.getYear(), localDate3.getMonthValue(), localDate3.getDayOfMonth()) : null, true);
                                Unit unit = Unit.f159932a;
                            } else if (dateSelectorAction instanceof AbstractC32026e.OnSelectedDates) {
                                AbstractC32026e.OnSelectedDates onSelectedDates = (AbstractC32026e.OnSelectedDates) dateSelectorAction;
                                new AbstractC32026e.OnSelectedDates(onSelectedDates.getOld(), onSelectedDates.getNew());
                            } else if (dateSelectorAction instanceof AbstractC32026e.d) {
                                interfaceC53449i1.setValue(Boolean.FALSE);
                                Unit unit2 = Unit.f159932a;
                            } else {
                                boolean z14 = dateSelectorAction instanceof AbstractC32026e.OnPlaybackClick;
                                Unit unit3 = Unit.f159932a;
                            }
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            float fM48461s5;
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1690445859, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.setupCalendarComposeView.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:936)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            if (TnLEvaluator.DefaultImpls.isVariant$default(this.$vm.getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null)) {
                                interfaceC3048a.mo12271u(-296532583);
                                fM48461s5 = C6543a.m28548a(interfaceC3048a, 0);
                                interfaceC3048a.mo12262r();
                            } else {
                                interfaceC3048a.mo12271u(-296528955);
                                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                                interfaceC3048a.mo12262r();
                            }
                            Modifier modifierM7350m = C1998d1.m7350m(companion, fM48461s5, 0.0f, 2, null);
                            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
                            String propertyId = this.$data.getPropertyId();
                            DateRangeInput checkInDateRange = this.this$0.getViewModel().getCheckInDateRange();
                            AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = this.$data.getSearchCriteria();
                            PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = searchCriteria != null ? searchCriteria.m146515a() : null;
                            interfaceC3048a.mo12271u(-296516562);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final HotelDetailContentView hotelDetailContentView = this.this$0;
                            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showCalendar;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.content.z
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HotelDetailContentView.C152741.AnonymousClass1.C894951.invoke$lambda$3$lambda$2(hotelDetailContentView, interfaceC53449i1, (AbstractC32026e) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C32039r.m94878q(contextInputM209675E, modifierM7350m, propertyId, checkInDateRange, propertySearchCriteriaInputM146515a, 0L, null, null, null, (Function1) objMo12199O, interfaceC3048a, 0, 480);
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
                            C3049b.m12472S(-2033324562, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.setupCalendarComposeView.<anonymous>.<anonymous> (HotelDetailContentView.kt:933)");
                        }
                        interfaceC3048a.mo12271u(1734796537);
                        HotelDetailContentView hotelDetailContentView2 = hotelDetailContentView;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = hotelDetailContentView2.displayCalendar;
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                        interfaceC3048a.mo12262r();
                        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                            kotlin.Function0.m31516e(C76975c.m241308e(1690445859, true, new C894951(baseHotelDetailViewModel, propertySharedUiPublishM122968b, hotelDetailContentView, interfaceC53449i1), interfaceC3048a, 54), interfaceC3048a, 6);
                        }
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

    private final void showAboutTheHost(final BaseHotelDetailViewModel vm4) {
        InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showAboutTheHost.1
            @Override // zs3.InterfaceC88517g
            public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                PropertySearchCriteriaInput propertySearchCriteriaInputM146515a;
                AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
                List<SelectedValueInput> listM146515a;
                final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = propertySharedUiPublishM122968b.getSearchCriteria();
                if (searchCriteria == null || (propertySearchCriteriaInputM146515a = searchCriteria.m146515a()) == null) {
                    return;
                }
                PrimaryPropertyCriteriaInput primary = propertySearchCriteriaInputM146515a.getPrimary();
                DestinationInput destination = propertySearchCriteriaInputM146515a.getPrimary().getDestination();
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                final PrimaryPropertyCriteriaInput primaryPropertyCriteriaInputM153513b = PrimaryPropertyCriteriaInput.m153513b(primary, null, DestinationInput.m147213b(destination, null, null, null, companion.m146518b(propertySharedUiPublishM122968b.getPropertyId()), companion.m146518b(C41063f.m123521h(propertySharedUiPublishM122968b.getPropertyId())), null, null, 103, null), null, null, 13, null);
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = propertySearchCriteriaInputM146515a.m161537d().m146515a();
                final boolean z14 = (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null || !listM146515a.contains(BaseHotelFilterOptions.Selections.HOUSE_RULES_GROUP_PETS_ALLOWED.getItem())) ? false : true;
                HotelDetailContentView.this.getAboutTheHostComposeView().setVisibility(0);
                ComposeView aboutTheHostComposeView = HotelDetailContentView.this.getAboutTheHostComposeView();
                final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                aboutTheHostComposeView.setContent(C76975c.m241306c(608432443, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showAboutTheHost.1.1

                    /* compiled from: HotelDetailContentView.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showAboutTheHost$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894961 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ BaseHotelDetailViewModel.PropertySharedUiPublish $data;
                        final /* synthetic */ boolean $petsIncluded;
                        final /* synthetic */ PrimaryPropertyCriteriaInput $primarySearchCriteria;
                        final /* synthetic */ BaseHotelDetailViewModel $vm;
                        final /* synthetic */ HotelDetailContentView this$0;

                        public C894961(BaseHotelDetailViewModel baseHotelDetailViewModel, BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish, HotelDetailContentView hotelDetailContentView, boolean z14, PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput) {
                            this.$vm = baseHotelDetailViewModel;
                            this.$data = propertySharedUiPublish;
                            this.this$0 = hotelDetailContentView;
                            this.$petsIncluded = z14;
                            this.$primarySearchCriteria = primaryPropertyCriteriaInput;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$1$lambda$0(BaseHotelDetailViewModel baseHotelDetailViewModel) {
                            baseHotelDetailViewModel.getTnLEvaluator().evaluateAndLog(TnLMVTValue.PDP_ABOUT_THE_HOST_NEW_SECTION.getExperimentId());
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3$lambda$2(HotelDetailContentView hotelDetailContentView, InterfaceC40369a it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (it instanceof InterfaceC40369a.OpenLink) {
                                InterfaceC40369a.OpenLink openLink = (InterfaceC40369a.OpenLink) it;
                                if (openLink.getExternal()) {
                                    hotelDetailContentView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(openLink.getUrl())));
                                } else {
                                    HotelLauncher hotelLauncher = hotelDetailContentView.getViewModel().getHotelLauncher();
                                    Context context = hotelDetailContentView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    HotelLauncher.DefaultImpls.startActivity$default(hotelLauncher, context, Uri.parse(openLink.getUrl()), false, false, false, true, 16, null);
                                }
                            }
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            float fM48112A5;
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1988853461, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showAboutTheHost.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1621)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                            if (TnLEvaluator.DefaultImpls.isVariant$default(this.$vm.getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null)) {
                                interfaceC3048a.mo12271u(-1509887386);
                                fM48112A5 = C6543a.m28548a(interfaceC3048a, 0);
                            } else {
                                interfaceC3048a.mo12271u(-1509885934);
                                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b);
                            }
                            interfaceC3048a.mo12262r();
                            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(modifierM7573h, fM48112A5, 0.0f, 2, null), ProductDetailsIdentifiers.TEST_TAG_ABOUT_THE_HOST);
                            final BaseHotelDetailViewModel baseHotelDetailViewModel = this.$vm;
                            final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = this.$data;
                            final HotelDetailContentView hotelDetailContentView = this.this$0;
                            final boolean z14 = this.$petsIncluded;
                            final PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput = this.$primarySearchCriteria;
                            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
                            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
                            interfaceC3048a.mo12271u(-1423716259);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(baseHotelDetailViewModel);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: com.expedia.hotels.infosite.details.content.a0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HotelDetailContentView.C152751.AnonymousClass1.C894961.invoke$lambda$4$lambda$1$lambda$0(baseHotelDetailViewModel);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            Modifier modifierM245735z = C78233p.m245735z(modifierM7573h2, ProductDetailsIdentifiers.TEST_TAG_ABOUT_THE_HOST, null, false, true, false, null, (Function0) objMo12199O, 54, null);
                            ProductIdentifierInput productIdentifierInput = baseHotelDetailViewModel.getProductIdentifierInput(propertySharedUiPublish);
                            interfaceC3048a.mo12271u(-1423695253);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(hotelDetailContentView);
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new Function1() { // from class: com.expedia.hotels.infosite.details.content.b0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HotelDetailContentView.C152751.AnonymousClass1.C894961.invoke$lambda$4$lambda$3$lambda$2(hotelDetailContentView, (InterfaceC40369a) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            interfaceC3048a.mo12262r();
                            C40402q0.m121306b(null, productIdentifierInput, null, null, null, false, null, null, null, null, modifierM245735z, (Function1) objMo12199O2, C76975c.m241308e(396061149, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showAboutTheHost$1$1$1$1$3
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
                                        C3049b.m12472S(396061149, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showAboutTheHost.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1670)");
                                    }
                                    hotelDetailContentView.LoadOffersInquiry(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), false, z14, primaryPropertyCriteriaInput, propertySharedUiPublish.getPropertyId(), false, interfaceC3048a2, 196662, 0);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a, 54), interfaceC3048a, 0, 384, 1021);
                            interfaceC3048a.mo12244l();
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
                            C3049b.m12472S(608432443, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showAboutTheHost.<anonymous>.<anonymous> (HotelDetailContentView.kt:1620)");
                        }
                        kotlin.Function0.m31516e(C76975c.m241308e(1988853461, true, new C894961(baseHotelDetailViewModel, propertySharedUiPublishM122968b, hotelDetailContentView, z14, primaryPropertyCriteriaInputM153513b), interfaceC3048a, 54), interfaceC3048a, 6);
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

    private final void showAboutTheHostEmptyBox(final BaseHotelDetailViewModel vm4) {
        getAboutTheHostComposeView().setVisibility(0);
        getAboutTheHostComposeView().setContent(C76975c.m241306c(674163865, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showAboutTheHostEmptyBox.1

            /* compiled from: HotelDetailContentView.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showAboutTheHostEmptyBox$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ BaseHotelDetailViewModel $vm;

                public AnonymousClass1(BaseHotelDetailViewModel baseHotelDetailViewModel) {
                    this.$vm = baseHotelDetailViewModel;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(BaseHotelDetailViewModel baseHotelDetailViewModel) {
                    baseHotelDetailViewModel.getTnLEvaluator().evaluateAndLog(TnLMVTValue.PDP_ABOUT_THE_HOST_NEW_SECTION.getExperimentId());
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
                        C3049b.m12472S(-917508673, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showAboutTheHostEmptyBox.<anonymous>.<anonymous> (HotelDetailContentView.kt:1695)");
                    }
                    Modifier modifierM7574i = C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(1));
                    String hotelId = this.$vm.getHotelId();
                    if (hotelId == null) {
                        hotelId = "";
                    }
                    String str = ProductDetailsIdentifiers.TEST_TAG_ABOUT_THE_HOST + hotelId.hashCode();
                    interfaceC3048a.mo12271u(354877638);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm);
                    final BaseHotelDetailViewModel baseHotelDetailViewModel = this.$vm;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: com.expedia.hotels.infosite.details.content.c0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HotelDetailContentView.C152761.AnonymousClass1.invoke$lambda$1$lambda$0(baseHotelDetailViewModel);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    BoxKt.m7200a(C3519q2.m15206a(C78233p.m245735z(modifierM7574i, str, null, false, true, false, null, (Function0) objMo12199O, 54, null), "AboutTheHostEmptyBox"), interfaceC3048a, 0);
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
                    C3049b.m12472S(674163865, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showAboutTheHostEmptyBox.<anonymous> (HotelDetailContentView.kt:1694)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(-917508673, true, new AnonymousClass1(vm4), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final void showContactHost(BaseHotelDetailViewModel vm4) {
        InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showContactHost.1
            @Override // zs3.InterfaceC88517g
            public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                PropertySearchCriteriaInput propertySearchCriteriaInputM146515a;
                AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
                List<SelectedValueInput> listM146515a;
                BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = propertySharedUiPublishM122968b.getSearchCriteria();
                if (searchCriteria == null || (propertySearchCriteriaInputM146515a = searchCriteria.m146515a()) == null) {
                    return;
                }
                HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                PrimaryPropertyCriteriaInput primary = propertySearchCriteriaInputM146515a.getPrimary();
                DestinationInput destination = primary.getDestination();
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                PrimaryPropertyCriteriaInput primaryPropertyCriteriaInputM153513b = PrimaryPropertyCriteriaInput.m153513b(primary, null, DestinationInput.m147213b(destination, null, null, null, companion.m146518b(propertySharedUiPublishM122968b.getPropertyId()), companion.m146518b(C41063f.m123521h(propertySharedUiPublishM122968b.getPropertyId())), null, null, 103, null), null, null, 13, null);
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = propertySearchCriteriaInputM146515a.m161537d().m146515a();
                HotelDetailContentView.loadContactHost$default(hotelDetailContentView, propertySharedUiPublishM122968b.getPropertyId(), primaryPropertyCriteriaInputM153513b, (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) ? false : listM146515a.contains(BaseHotelFilterOptions.Selections.HOUSE_RULES_GROUP_PETS_ALLOWED.getItem()), false, 8, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showContactHostExperience(BaseHotelDetailViewModel vm4) {
        if (vm4.isContactHostComponentEnabled()) {
            if (!TnLEvaluator.DefaultImpls.isControl$default(vm4.getTnLEvaluator(), TnLMVTValue.PDP_ABOUT_THE_HOST_NEW_SECTION, false, 2, null)) {
                showAboutTheHost(vm4);
            } else {
                showContactHost(vm4);
                showAboutTheHostEmptyBox(vm4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDamageAndIncidental(final BaseHotelDetailViewModel vm4) {
        if (vm4.isVrBrand()) {
            InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showDamageAndIncidental.1
                @Override // zs3.InterfaceC88517g
                public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                    final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                    if (propertySharedUiPublishM122968b.getSearchCriteria() == null) {
                        return;
                    }
                    HotelDetailContentView.this.getDamageIncidentalComposeView().setVisibility(0);
                    ComposeView damageIncidentalComposeView = HotelDetailContentView.this.getDamageIncidentalComposeView();
                    final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                    final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                    damageIncidentalComposeView.setContent(C76975c.m241306c(1800072870, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showDamageAndIncidental.1.1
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
                                C3049b.m12472S(1800072870, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showDamageAndIncidental.<anonymous>.<anonymous> (HotelDetailContentView.kt:1726)");
                            }
                            final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = propertySharedUiPublishM122968b;
                            final BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                            final HotelDetailContentView hotelDetailContentView2 = hotelDetailContentView;
                            kotlin.Function0.m31516e(C76975c.m241308e(-833634356, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showDamageAndIncidental.1.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                    invoke(interfaceC3048a2, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                    float fM48112A5;
                                    if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                        interfaceC3048a2.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-833634356, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showDamageAndIncidental.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1727)");
                                    }
                                    String propertyId = propertySharedUiPublish.getPropertyId();
                                    AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = propertySharedUiPublish.getSearchCriteria();
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    if (TnLEvaluator.DefaultImpls.isVariant$default(baseHotelDetailViewModel2.getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null)) {
                                        interfaceC3048a2.mo12271u(1714966143);
                                        fM48112A5 = C6543a.m28548a(interfaceC3048a2, 0);
                                        interfaceC3048a2.mo12262r();
                                    } else {
                                        interfaceC3048a2.mo12271u(1714969771);
                                        fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b);
                                        interfaceC3048a2.mo12262r();
                                    }
                                    C85399i0.m268377b(null, propertyId, searchCriteria, null, null, hotelDetailContentView2.getInfoBatching(baseHotelDetailViewModel2), false, null, null, null, null, C2043r1.m7573h(C1998d1.m7350m(companion, fM48112A5, 0.0f, 2, null), 0.0f, 1, null), interfaceC3048a2, AbstractC78634e.f322198a << 15, 0, 2009);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDialog(String roomInfo, boolean shouldShowThreePIInfo) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewInflate = new ViewInflaterProvider(context).inflate(C15181R.layout.hotel_details_information_icon_dialog, null);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
        TextView textView = (TextView) viewInflate;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context2);
        if (shouldShowThreePIInfo) {
            int i14 = (roomInfo == null || StringsKt.m130339n0(roomInfo)) ? C15181R.string.package_three_pi_info_with_no_info_TEMPLATE : C15181R.string.package_three_pi_info_TEMPLATE;
            StringSource stringSource = this.stringSource;
            String strFetch = stringSource.fetch(i14);
            Map<String, ? extends CharSequence> mapM123584f = C41076s.m123584f(TuplesKt.m122991a("brand", getViewModel().getBrandName()));
            if (roomInfo == null) {
                roomInfo = "";
            }
            textView.setText(HtmlCompat.INSTANCE.fromHtml(stringSource.formatWithPhrase(strFetch, mapM123584f, C41076s.m123584f(TuplesKt.m122991a("info", roomInfo))).toString()));
        } else {
            HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
            if (roomInfo == null) {
                roomInfo = "";
            }
            textView.setText(htmlCompat.fromHtml(roomInfo));
        }
        uDSAlertDialogBuilder.setTitle(C15181R.string.room_description_title);
        textView.setVerticalScrollBarEnabled(true);
        textView.setMovementMethod(new ScrollingMovementMethod());
        uDSAlertDialogBuilder.setView((View) textView);
        uDSAlertDialogBuilder.setCancelable(false);
        uDSAlertDialogBuilder.setPositiveButton((CharSequence) this.stringSource.fetch(C10001R.string.button_text_ok), new DialogInterface.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i15) {
                dialogInterface.dismiss();
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        dialogInterfaceC1561cCreate.show();
    }

    public static /* synthetic */ void showDialog$default(HotelDetailContentView hotelDetailContentView, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        hotelDetailContentView.showDialog(str, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showHaveAQuestionSharedUIComponent(final BaseHotelDetailViewModel vm4) {
        InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showHaveAQuestionSharedUIComponent.1
            @Override // zs3.InterfaceC88517g
            public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                HotelDetailContentView.this.trackKeyboardVisibility(vm4);
                HotelDetailContentView.this.getTravelerQAView().setVisibility(0);
                ComposeView travelerQAView = HotelDetailContentView.this.getTravelerQAView();
                final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                travelerQAView.setContent(C76975c.m241306c(7329524, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showHaveAQuestionSharedUIComponent.1.1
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
                            C3049b.m12472S(7329524, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showHaveAQuestionSharedUIComponent.<anonymous>.<anonymous> (HotelDetailContentView.kt:646)");
                        }
                        final BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                        final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = propertySharedUiPublishM122968b;
                        kotlin.Function0.m31516e(C76975c.m241308e(2135749134, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showHaveAQuestionSharedUIComponent.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                invoke(interfaceC3048a2, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                float fM48461s5;
                                float fM48461s52;
                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                    interfaceC3048a2.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(2135749134, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showHaveAQuestionSharedUIComponent.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:647)");
                                }
                                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                                if (baseHotelDetailViewModel2.isAppShellFeatureGateEnabled()) {
                                    interfaceC3048a2.mo12271u(80206431);
                                    fM48461s5 = C6543a.m28548a(interfaceC3048a2, 0);
                                    interfaceC3048a2.mo12262r();
                                } else {
                                    interfaceC3048a2.mo12271u(80210059);
                                    fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a2, C18518c.f60318b);
                                    interfaceC3048a2.mo12262r();
                                }
                                Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, fM48461s5, 0.0f, 2, null);
                                if (TnLEvaluator.DefaultImpls.isVariant$default(baseHotelDetailViewModel2.getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null)) {
                                    interfaceC3048a2.mo12271u(80218057);
                                    fM48461s52 = C18518c.f60317a.m48216N5(interfaceC3048a2, C18518c.f60318b);
                                    interfaceC3048a2.mo12262r();
                                } else {
                                    interfaceC3048a2.mo12271u(80221995);
                                    fM48461s52 = C18518c.f60317a.m48461s5(interfaceC3048a2, C18518c.f60318b);
                                    interfaceC3048a2.mo12262r();
                                }
                                C62678c.m195039b(null, null, null, null, false, null, null, null, null, C1998d1.m7352o(modifierM7350m, 0.0f, fM48461s52, 0.0f, 0.0f, 13, null), propertySharedUiPublish.getPropertyId(), interfaceC3048a2, 0, 0, 511);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPartnerGalleryAdContent(BaseHotelDetailViewModel vm4) {
        InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPartnerGalleryAdContent.1
            @Override // zs3.InterfaceC88517g
            public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                if (pair.m122968b().getSearchCriteria() == null) {
                    return;
                }
                HotelDetailContentView.this.getPartnerGalleryAdComposeView().setVisibility(0);
                ComposeView partnerGalleryAdComposeView = HotelDetailContentView.this.getPartnerGalleryAdComposeView();
                final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                partnerGalleryAdComposeView.setContent(C76975c.m241306c(682479739, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPartnerGalleryAdContent$1$1$1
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
                            C3049b.m12472S(682479739, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPartnerGalleryAdContent.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1951)");
                        }
                        final HotelDetailContentView hotelDetailContentView2 = hotelDetailContentView;
                        kotlin.Function0.m31516e(C76975c.m241308e(954346645, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPartnerGalleryAdContent$1$1$1.1

                            /* compiled from: HotelDetailContentView.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPartnerGalleryAdContent$1$1$1$1$1, reason: invalid class name */
                            public static final class AnonymousClass1 implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ HotelDetailContentView this$0;

                                public AnonymousClass1(HotelDetailContentView hotelDetailContentView) {
                                    this.this$0 = hotelDetailContentView;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(HotelDetailContentView hotelDetailContentView, AbstractC37959g interaction) {
                                    Intrinsics.checkNotNullParameter(interaction, "interaction");
                                    hotelDetailContentView.onSponsoredContentPartnerGalleryInteraction(interaction);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$3$lambda$2(HotelDetailContentView hotelDetailContentView, AbstractC37958f action) {
                                    Intrinsics.checkNotNullParameter(action, "action");
                                    hotelDetailContentView.onSponsoredContentPartnerGalleryAction(action);
                                    return Unit.f159932a;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
                                    invoke(bool.booleanValue(), interfaceC3048a, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
                                    int i15;
                                    if ((i14 & 6) == 0) {
                                        i15 = i14 | (interfaceC3048a.mo12274v(z14) ? 4 : 2);
                                    } else {
                                        i15 = i14;
                                    }
                                    if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                                        interfaceC3048a.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(1562189049, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPartnerGalleryAdContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1959)");
                                    }
                                    SponsoredContentContextInput sponsoredContentContextInput = new SponsoredContentContextInput(HotelDetailConstants.PDP_PAGE_IDENTITY_PAGE_IDENTIFIER_VALUE, Constants.PARTNER_GALLERY_SPONSORED_CONTENT_ID, null, null, 12, null);
                                    EnumC60905a enumC60905a = EnumC60905a.f242448e;
                                    interfaceC3048a.mo12271u(743375294);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                    final HotelDetailContentView hotelDetailContentView = this.this$0;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0068: CONSTRUCTOR (r6v1 'objMo12199O' java.lang.Object) = (r5v0 'hotelDetailContentView' com.expedia.hotels.infosite.details.content.HotelDetailContentView A[DONT_INLINE]) A[MD:(com.expedia.hotels.infosite.details.content.HotelDetailContentView):void (m)] (LINE:10) call: com.expedia.hotels.infosite.details.content.d0.<init>(com.expedia.hotels.infosite.details.content.HotelDetailContentView):void type: CONSTRUCTOR in method: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPartnerGalleryAdContent.1.1.1.1.1.invoke(boolean, androidx.compose.runtime.a, int):void, file: classes5.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.hotels.infosite.details.content.d0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 25 more
                                            */
                                        /*
                                            this = this;
                                            r0 = r20
                                            r1 = r22
                                            r2 = r23 & 6
                                            r11 = r21
                                            if (r2 != 0) goto L16
                                            boolean r2 = r1.mo12274v(r11)
                                            if (r2 == 0) goto L12
                                            r2 = 4
                                            goto L13
                                        L12:
                                            r2 = 2
                                        L13:
                                            r2 = r23 | r2
                                            goto L18
                                        L16:
                                            r2 = r23
                                        L18:
                                            r3 = r2 & 19
                                            r4 = 18
                                            if (r3 != r4) goto L29
                                            boolean r3 = r1.mo12229d()
                                            if (r3 != 0) goto L25
                                            goto L29
                                        L25:
                                            r1.mo12256p()
                                            return
                                        L29:
                                            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r3 == 0) goto L38
                                            r3 = -1
                                            java.lang.String r4 = "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPartnerGalleryAdContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1959)"
                                            r5 = 1562189049(0x5d1d1cf9, float:7.0757483E17)
                                            androidx.compose.runtime.C3049b.m12472S(r5, r2, r3, r4)
                                        L38:
                                            md0.sl3 r12 = new md0.sl3
                                            r17 = 12
                                            r18 = 0
                                            java.lang.String r13 = "App.Hotels.Infosite"
                                            java.lang.String r14 = "PG1"
                                            r15 = 0
                                            r16 = 0
                                            r12.<init>(r13, r14, r15, r16, r17, r18)
                                            pr2.a r3 = pr2.EnumC60905a.f242448e
                                            r4 = 743375294(0x2c4f01be, float:2.9417436E-12)
                                            r1.mo12271u(r4)
                                            com.expedia.hotels.infosite.details.content.HotelDetailContentView r4 = r0.this$0
                                            boolean r4 = r1.mo12203Q(r4)
                                            com.expedia.hotels.infosite.details.content.HotelDetailContentView r5 = r0.this$0
                                            java.lang.Object r6 = r1.mo12199O()
                                            if (r4 != 0) goto L66
                                            androidx.compose.runtime.a$a r4 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                            java.lang.Object r4 = r4.m12453a()
                                            if (r6 != r4) goto L6e
                                        L66:
                                            com.expedia.hotels.infosite.details.content.d0 r6 = new com.expedia.hotels.infosite.details.content.d0
                                            r6.<init>(r5)
                                            r1.mo12187I(r6)
                                        L6e:
                                            r13 = r6
                                            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
                                            r1.mo12262r()
                                            r4 = 743369199(0x2c4ee9ef, float:2.940422E-12)
                                            r1.mo12271u(r4)
                                            com.expedia.hotels.infosite.details.content.HotelDetailContentView r4 = r0.this$0
                                            boolean r4 = r1.mo12203Q(r4)
                                            com.expedia.hotels.infosite.details.content.HotelDetailContentView r0 = r0.this$0
                                            java.lang.Object r5 = r1.mo12199O()
                                            if (r4 != 0) goto L90
                                            androidx.compose.runtime.a$a r4 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                            java.lang.Object r4 = r4.m12453a()
                                            if (r5 != r4) goto L98
                                        L90:
                                            com.expedia.hotels.infosite.details.content.e0 r5 = new com.expedia.hotels.infosite.details.content.e0
                                            r5.<init>(r0)
                                            r1.mo12187I(r5)
                                        L98:
                                            r14 = r5
                                            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
                                            r1.mo12262r()
                                            int r0 = r2 << 3
                                            r0 = r0 & 112(0x70, float:1.57E-43)
                                            r2 = 196992(0x30180, float:2.76045E-40)
                                            r18 = r0 | r2
                                            r19 = 1533(0x5fd, float:2.148E-42)
                                            r0 = 0
                                            r2 = 0
                                            r1 = r12
                                            r12 = r3
                                            r3 = 0
                                            r4 = 0
                                            r5 = 0
                                            r6 = 0
                                            r7 = 0
                                            r8 = 0
                                            java.lang.String r9 = "SponsoredContentImageGalleryPdpContainer"
                                            r10 = 0
                                            java.lang.String r15 = "App.Hotels.Infosite"
                                            r17 = 805306368(0x30000000, float:4.656613E-10)
                                            r16 = r22
                                            hs2.C32941c.m97734b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
                                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r0 == 0) goto Lc8
                                            androidx.compose.runtime.C3049b.m12471R()
                                        Lc8:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPartnerGalleryAdContent$1$1$1.C152811.AnonymousClass1.invoke(boolean, androidx.compose.runtime.a, int):void");
                                    }
                                }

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
                                        C3049b.m12472S(954346645, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPartnerGalleryAdContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1954)");
                                    }
                                    C41692c.m131410c(1.5f, true, EnumC41704o.f165736e, C76975c.m241308e(1562189049, true, new AnonymousClass1(hotelDetailContentView2), interfaceC3048a2, 54), interfaceC3048a2, 3510, 0);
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

        /* JADX INFO: Access modifiers changed from: private */
        public final void showPriceSummaryVRComponent(final kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> data, final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, final BaseHotelDetailViewModel vm4) {
            ViewExtensionsKt.setVisibility(getPropertyPriceSummaryVrComposeView(), true);
            ViewExtensionsKt.setVisibility(getSelectRoomLayout(), false);
            getPropertyPriceSummaryVrComposeView().setContent(C76975c.m241306c(-601252405, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPriceSummaryVRComponent.1

                /* compiled from: HotelDetailContentView.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPriceSummaryVRComponent$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ kotlin.Pair<HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> $data;
                    final /* synthetic */ boolean $priceBlockRedesignEnabled;
                    final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> $searchCriteria;
                    final /* synthetic */ InterfaceC53449i1<Boolean> $showAvailabilityError;
                    final /* synthetic */ BaseHotelDetailViewModel $vm;
                    final /* synthetic */ HotelDetailContentView this$0;

                    /* compiled from: HotelDetailContentView.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPriceSummaryVRComponent$1$1$5, reason: invalid class name */
                    public static final class AnonymousClass5 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ kotlin.Pair<HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> $data;
                        final /* synthetic */ boolean $priceBlockRedesignEnabled;
                        final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> $searchCriteria;
                        final /* synthetic */ InterfaceC53449i1<Boolean> $showAvailabilityError;
                        final /* synthetic */ BaseHotelDetailViewModel $vm;

                        /* JADX WARN: Multi-variable type inference failed */
                        public AnonymousClass5(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair, BaseHotelDetailViewModel baseHotelDetailViewModel, boolean z14, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                            this.$data = pair;
                            this.$vm = baseHotelDetailViewModel;
                            this.$priceBlockRedesignEnabled = z14;
                            this.$searchCriteria = abstractC46506w0;
                            this.$showAvailabilityError = interfaceC53449i1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, BaseHotelDetailViewModel baseHotelDetailViewModel, AbstractC87321w action) {
                            Intrinsics.checkNotNullParameter(action, "action");
                            if (action instanceof AbstractC87321w.c) {
                                interfaceC53449i1.setValue(Boolean.TRUE);
                            } else if (action instanceof AbstractC87321w.DatesChanged) {
                                baseHotelDetailViewModel.handlePriceSummaryAction(action);
                            } else {
                                baseHotelDetailViewModel.handlePriceSummaryAction(action);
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
                                C3049b.m12472S(-1925461148, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPriceSummaryVRComponent.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1168)");
                            }
                            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                            String propertyId = this.$data.m122971f().getPropertyId();
                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                            AbstractC46506w0.Present presentM146518b = companion.m146518b(Boolean.FALSE);
                            Boolean bool = Boolean.TRUE;
                            AbstractC46506w0.Present presentM146518b2 = companion.m146518b(bool);
                            AbstractC46506w0.Present presentM146518b3 = companion.m146518b(bool);
                            AbstractC46506w0.Present presentM146518b4 = companion.m146518b(Boolean.valueOf(this.$vm.isOneKeyLoyaltyEnabled() && this.$priceBlockRedesignEnabled));
                            boolean zIsLoyaltyEnabled = this.$vm.isLoyaltyEnabled();
                            AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.$searchCriteria;
                            interfaceC3048a.mo12271u(293886052);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm);
                            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showAvailabilityError;
                            final BaseHotelDetailViewModel baseHotelDetailViewModel = this.$vm;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.content.i0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HotelDetailContentView.C152821.AnonymousClass1.AnonymousClass5.invoke$lambda$1$lambda$0(interfaceC53449i1, baseHotelDetailViewModel, (AbstractC87321w) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            final boolean z14 = this.$priceBlockRedesignEnabled;
                            final kotlin.Pair<HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair = this.$data;
                            final AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w02 = this.$searchCriteria;
                            C87294o2.m274180b(null, propertyId, abstractC46506w0, presentM146518b, presentM146518b2, presentM146518b3, presentM146518b4, null, null, null, false, null, null, null, null, modifierM7573h, zIsLoyaltyEnabled, true, (Function1) objMo12199O, C76975c.m241308e(-982996317, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPriceSummaryVRComponent.1.1.5.2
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
                                        C3049b.m12472S(-982996317, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPriceSummaryVRComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1190)");
                                    }
                                    interfaceC3048a2.mo12271u(664940267);
                                    if (z14) {
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                                        C18452r.m46347a(C1882e.m6778d(companion2, C18516a.f60310a.m47271Ug(interfaceC3048a2, C18516a.f60311b), null, 2, null), interfaceC3048a2, 0);
                                    }
                                    interfaceC3048a2.mo12262r();
                                    C1343v.m4313b(C66892f0.m209675E(interfaceC3048a2, 0), pair.m122971f().getPropertyId(), abstractC46506w02, null, null, null, false, null, null, null, false, interfaceC3048a2, 0, 6, 1016);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a, 54), interfaceC3048a, 0, 818085888, 32641);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(HotelDetailContentView hotelDetailContentView, BaseHotelDetailViewModel baseHotelDetailViewModel, kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
                        this.this$0 = hotelDetailContentView;
                        this.$vm = baseHotelDetailViewModel;
                        this.$data = pair;
                        this.$searchCriteria = abstractC46506w0;
                        this.$showAvailabilityError = interfaceC53449i1;
                        this.$priceBlockRedesignEnabled = z14;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1(InterfaceC53449i1 interfaceC53449i1) {
                        interfaceC53449i1.setValue(Boolean.FALSE);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3(InterfaceC53449i1 interfaceC53449i1) {
                        interfaceC53449i1.setValue(Boolean.FALSE);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$5(BaseHotelDetailViewModel baseHotelDetailViewModel, AbstractC87321w.DatesChanged it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        baseHotelDetailViewModel.handlePriceSummaryAction(it);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1085427045, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPriceSummaryVRComponent.<anonymous>.<anonymous> (HotelDetailContentView.kt:1147)");
                        }
                        interfaceC3048a.mo12271u(331631650);
                        if (this.this$0.getExternalLaunchAvailabilityDisplay().getValue().booleanValue()) {
                            ((InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L())).publish(new C87307s());
                            this.this$0.getExternalLaunchAvailabilityDisplay().setValue(Boolean.FALSE);
                        }
                        interfaceC3048a.mo12262r();
                        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.$vm.getShowPriceBlockBottomSheet(), null, interfaceC3048a, 0, 1);
                        String propertyId = this.$data.m122971f().getPropertyId();
                        String strM223057b = C71330i.m223057b(C15181R.string.availability_snack_bar_error_message, interfaceC3048a, 0);
                        String strM223057b2 = C71330i.m223057b(C15181R.string.availability_snack_bar_error_action, interfaceC3048a, 0);
                        BaseHotelDetailViewModel baseHotelDetailViewModel = this.$vm;
                        interfaceC3048a.mo12271u(331663393);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(baseHotelDetailViewModel);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new HotelDetailContentView$showPriceSummaryVRComponent$1$1$1$1(baseHotelDetailViewModel);
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        KFunction kFunction = (KFunction) objMo12199O;
                        interfaceC3048a.mo12262r();
                        AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.$searchCriteria;
                        InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showAvailabilityError;
                        interfaceC3048a.mo12271u(331655509);
                        final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$showAvailabilityError;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                        if (objMo12199O2 == companion.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.hotels.infosite.details.content.f0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HotelDetailContentView.C152821.AnonymousClass1.invoke$lambda$2$lambda$1(interfaceC53449i12);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        Function0 function0 = (Function0) objMo12199O2;
                        interfaceC3048a.mo12262r();
                        Function0 function02 = (Function0) kFunction;
                        interfaceC3048a.mo12271u(331659541);
                        final InterfaceC53449i1<Boolean> interfaceC53449i13 = this.$showAvailabilityError;
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        if (objMo12199O3 == companion.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: com.expedia.hotels.infosite.details.content.g0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HotelDetailContentView.C152821.AnonymousClass1.invoke$lambda$4$lambda$3(interfaceC53449i13);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O3);
                        }
                        Function0 function03 = (Function0) objMo12199O3;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(331665957);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.$vm);
                        final BaseHotelDetailViewModel baseHotelDetailViewModel2 = this.$vm;
                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: com.expedia.hotels.infosite.details.content.h0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HotelDetailContentView.C152821.AnonymousClass1.invoke$lambda$6$lambda$5(baseHotelDetailViewModel2, (AbstractC87321w.DatesChanged) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a.mo12262r();
                        C87286m2.m274140h(interfaceC53426d3M167615b, propertyId, abstractC46506w0, interfaceC53449i1, strM223057b, strM223057b2, function0, function02, function03, (Function1) objMo12199O4, C76975c.m241308e(-1925461148, true, new AnonymousClass5(this.$data, this.$vm, this.$priceBlockRedesignEnabled, this.$searchCriteria, this.$showAvailabilityError), interfaceC3048a, 54), interfaceC3048a, 102239232, 6);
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
                        C3049b.m12472S(-601252405, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPriceSummaryVRComponent.<anonymous> (HotelDetailContentView.kt:1136)");
                    }
                    interfaceC3048a.mo12271u(-1188191643);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                    C87042g0 c87042g0 = C87042g0.f359895a;
                    Context context = this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    kotlin.Function0.m31516e(C76975c.m241308e(1085427045, true, new AnonymousClass1(this, vm4, data, searchCriteria, interfaceC53449i1, baseHotelDetailViewModel.isPriceBlockRedesignEnabled(c87042g0.m273244b(context))), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showProductReviewsOverview(final String str, final PropertySearchCriteriaInput propertySearchCriteriaInput, final ProductIdentifierInput productIdentifierInput, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
            int i15;
            ProductIdentifierInput productIdentifierInput2;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1813179021);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput) ? 32 : 16;
            }
            if ((i14 & 384) == 0) {
                productIdentifierInput2 = productIdentifierInput;
                i15 |= interfaceC3048aMo12172C.mo12203Q(productIdentifierInput2) ? 256 : 128;
            } else {
                productIdentifierInput2 = productIdentifierInput;
            }
            if ((i14 & 3072) == 0) {
                i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
            }
            if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1813179021, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showProductReviewsOverview (HotelDetailContentView.kt:1849)");
                }
                interfaceC3048aMo12172C.mo12271u(-290065605);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-290062726);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(1795503159);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: com.expedia.hotels.infosite.details.content.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HotelDetailContentView.showProductReviewsOverview$lambda$38$lambda$37$lambda$36(this.f52533d, interfaceC53449i1, interfaceC53449i12, (AbstractC35023u) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C34996g1.m104653b(null, productIdentifierInput2, null, null, null, false, null, null, null, null, (Function1) objMo12199O3, interfaceC3048aMo12172C, (i15 >> 3) & 112, 0, 1021);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12244l();
                if (showProductReviewsOverview$lambda$31(interfaceC53449i1)) {
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-938485505, true, new C152852(propertySearchCriteriaInput, str, interfaceC53449i12), interfaceC3048aMo12172C, 54);
                    interfaceC3048aMo12172C.mo12271u(-290020031);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: com.expedia.hotels.infosite.details.content.r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HotelDetailContentView.showProductReviewsOverview$lambda$40$lambda$39(interfaceC53449i1, interfaceC53449i12);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C69277r.m216373d(null, null, interfaceC76973aM241308e, null, (Function0) objMo12199O4, interfaceC3048aMo12172C, 24960, 11);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.content.s
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HotelDetailContentView.showProductReviewsOverview$lambda$41(this.f52559d, str, propertySearchCriteriaInput, productIdentifierInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        private static final boolean showProductReviewsOverview$lambda$31(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        private static final void showProductReviewsOverview$lambda$32(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String showProductReviewsOverview$lambda$34(InterfaceC53449i1<String> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showProductReviewsOverview$lambda$38$lambda$37$lambda$36(HotelDetailContentView hotelDetailContentView, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AbstractC35023u it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC35023u.ReviewsOverviewShowAllProductReviewsEvent) {
                showProductReviewsOverview$lambda$32(interfaceC53449i1, true);
                interfaceC53449i12.setValue(((AbstractC35023u.ReviewsOverviewShowAllProductReviewsEvent) it).getId());
            } else if (it instanceof AbstractC35023u.PopupMoreInformationClicked) {
                hotelDetailContentView.launchDeepLinkWebViewActivity(((AbstractC35023u.PopupMoreInformationClicked) it).getUrl());
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showProductReviewsOverview$lambda$40$lambda$39(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            showProductReviewsOverview$lambda$32(interfaceC53449i1, false);
            interfaceC53449i12.setValue(null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showProductReviewsOverview$lambda$41(HotelDetailContentView hotelDetailContentView, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductIdentifierInput productIdentifierInput, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            hotelDetailContentView.showProductReviewsOverview(str, propertySearchCriteriaInput, productIdentifierInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showPropertyContent(final BaseHotelDetailViewModel vm4) {
            InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyContent.1
                @Override // zs3.InterfaceC88517g
                public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                    final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                    if (propertySharedUiPublishM122968b.getSearchCriteria() == null) {
                        return;
                    }
                    HotelDetailContentView.this.getPropertyContentComposeView().setVisibility(0);
                    ComposeView propertyContentComposeView = HotelDetailContentView.this.getPropertyContentComposeView();
                    final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                    final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                    propertyContentComposeView.setContent(C76975c.m241306c(162677445, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyContent.1.1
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
                                C3049b.m12472S(162677445, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyContent.<anonymous>.<anonymous> (HotelDetailContentView.kt:1579)");
                            }
                            final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = propertySharedUiPublishM122968b;
                            final BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                            final HotelDetailContentView hotelDetailContentView2 = hotelDetailContentView;
                            kotlin.Function0.m31516e(C76975c.m241308e(-26634517, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyContent.1.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                    invoke(interfaceC3048a2, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                    float fM48112A5;
                                    if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                        interfaceC3048a2.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-26634517, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyContent.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1580)");
                                    }
                                    String propertyId = propertySharedUiPublish.getPropertyId();
                                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                    MultiItemSessionInfo multiItemSession$hotels_release = propertySharedUiPublish.getMultiItemSession$hotels_release();
                                    AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(multiItemSession$hotels_release != null ? HotelGraphQLOfferExtensionsKt.toShoppingContextInput(multiItemSession$hotels_release) : null);
                                    AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = propertySharedUiPublish.getSearchCriteria();
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    if (baseHotelDetailViewModel2.isAppShellFeatureGateEnabled()) {
                                        interfaceC3048a2.mo12271u(-284829250);
                                        fM48112A5 = C6543a.m28548a(interfaceC3048a2, 0);
                                        interfaceC3048a2.mo12262r();
                                    } else {
                                        interfaceC3048a2.mo12271u(-284825622);
                                        fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b);
                                        interfaceC3048a2.mo12262r();
                                    }
                                    C82907v2.m261749b(null, propertyId, abstractC46506w0M146519c, searchCriteria, null, TnLEvaluator.DefaultImpls.isVariant$default(baseHotelDetailViewModel2.getTnLEvaluator(), TnLMVTValue.PDP_ABOUT_THE_HOST_NEW_SECTION, false, 2, null), null, null, hotelDetailContentView2.getInfoBatching(baseHotelDetailViewModel2), false, null, null, null, null, C2043r1.m7573h(C1998d1.m7350m(companion2, fM48112A5, 0.0f, 2, null), 0.0f, 1, null), interfaceC3048a2, AbstractC78634e.f322198a << 24, 0, 16081);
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

        /* JADX INFO: Access modifiers changed from: private */
        public final void showPropertyDetailsSignalComponent() {
            getPropertySignalComposeView().setContent(C76975c.m241306c(1129478599, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyDetailsSignalComponent.1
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
                        C3049b.m12472S(1129478599, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyDetailsSignalComponent.<anonymous> (HotelDetailContentView.kt:744)");
                    }
                    final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                    kotlin.Function0.m31516e(C76975c.m241308e(-1171794579, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyDetailsSignalComponent.1.1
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
                                C3049b.m12472S(-1171794579, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyDetailsSignalComponent.<anonymous>.<anonymous> (HotelDetailContentView.kt:745)");
                            }
                            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a2.mo12231e(C66903q.m209713L());
                            Unit unit = Unit.f159932a;
                            interfaceC3048a2.mo12271u(1954474260);
                            boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC77835d) | interfaceC3048a2.mo12203Q(hotelDetailContentView);
                            HotelDetailContentView hotelDetailContentView2 = hotelDetailContentView;
                            Object objMo12199O = interfaceC3048a2.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new C15288xc9f557e4(interfaceC77835d, hotelDetailContentView2, null);
                                interfaceC3048a2.mo12187I(objMo12199O);
                            }
                            interfaceC3048a2.mo12262r();
                            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a2, 6);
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
        public final void showPropertyNavigationMenu(BaseHotelDetailViewModel vm4) {
            if (vm4.showPropertyNavigationMenu()) {
                InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyNavigationMenu.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                        ComposeView fastTrackNavBar = HotelDetailContentView.this.getFastTrackNavBar();
                        final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                        fastTrackNavBar.setContent(C76975c.m241306c(-2034145577, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyNavigationMenu.1.1

                            /* compiled from: HotelDetailContentView.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPropertyNavigationMenu$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C895001 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ BaseHotelDetailViewModel.PropertySharedUiPublish $searchCriteria;
                                final /* synthetic */ PropertySearchCriteriaInput $searchCriteriaInput;
                                final /* synthetic */ HotelDetailContentView this$0;

                                public C895001(BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish, PropertySearchCriteriaInput propertySearchCriteriaInput, HotelDetailContentView hotelDetailContentView) {
                                    this.$searchCriteria = propertySharedUiPublish;
                                    this.$searchCriteriaInput = propertySearchCriteriaInput;
                                    this.this$0 = hotelDetailContentView;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(HotelDetailContentView hotelDetailContentView, String componentTarget) {
                                    Intrinsics.checkNotNullParameter(componentTarget, "componentTarget");
                                    hotelDetailContentView.handleNavigationIntent(componentTarget);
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
                                        C3049b.m12472S(1951415281, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyNavigationMenu.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:2404)");
                                    }
                                    String propertyId = this.$searchCriteria.getPropertyId();
                                    PropertySearchCriteriaInput propertySearchCriteriaInput = this.$searchCriteriaInput;
                                    interfaceC3048a.mo12271u(515741655);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                    final HotelDetailContentView hotelDetailContentView = this.this$0;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.content.l0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return HotelDetailContentView.C152891.AnonymousClass1.C895001.invoke$lambda$1$lambda$0(hotelDetailContentView, (String) obj);
                                            }
                                        };
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a.mo12262r();
                                    C5883e.m26533b(null, propertyId, propertySearchCriteriaInput, (Function1) objMo12199O, interfaceC3048a, 0, 1);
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
                                PropertySearchCriteriaInput propertySearchCriteriaInputM146515a;
                                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                    interfaceC3048a.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-2034145577, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyNavigationMenu.<anonymous>.<anonymous> (HotelDetailContentView.kt:2399)");
                                }
                                AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = propertySharedUiPublishM122968b.getSearchCriteria();
                                if (searchCriteria == null || (propertySearchCriteriaInputM146515a = searchCriteria.m146515a()) == null) {
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                } else {
                                    hotelDetailContentView.getFastTrackNavBar().setVisibility(0);
                                    kotlin.Function0.m31516e(C76975c.m241308e(1951415281, true, new C895001(propertySharedUiPublishM122968b, propertySearchCriteriaInputM146515a, hotelDetailContentView), interfaceC3048a, 54), interfaceC3048a, 6);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }
                        }));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void showPropertyOfferAbsSharedUIComponent(final java.lang.String r16, final java.lang.String r17, final java.lang.Integer r18, com.expedia.bookings.data.hotels.SearchOfferData r19, final com.expedia.bookings.data.hotels.HotelSearchParams r20, final md0.ProductIdentifierInput r21, final com.expedia.bookings.data.packages.MultiItemSessionInfo r22, final kotlin.jvm.functions.Function1<? super sy.PropertyUnitCategorization, kotlin.Unit> r23, final kotlin.jvm.functions.Function1<? super sy.PropertyUnitCategorization, kotlin.Unit> r24, final kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, final com.expedia.hotels.infosite.details.BaseHotelDetailViewModel r26) {
            /*
                r15 = this;
                if (r19 == 0) goto L45
                ma.w0$b r0 = ma.AbstractC46506w0.INSTANCE
                java.lang.String r1 = r19.getRoomTypeId()
                int r2 = r1.length()
                r3 = 0
                if (r2 <= 0) goto L10
                goto L11
            L10:
                r1 = r3
            L11:
                ma.w0 r8 = r0.m146519c(r1)
                java.lang.String r1 = r19.getRatePlanId()
                int r2 = r1.length()
                if (r2 <= 0) goto L20
                r3 = r1
            L20:
                ma.w0 r7 = r0.m146519c(r3)
                md0.t93 r1 = new md0.t93
                java.lang.String r2 = "selectedRoomBadgeType"
                java.lang.String r3 = "brandedDeal"
                r1.<init>(r2, r3)
                java.util.List r1 = kotlin.collections.C41062e.m123518e(r1)
                ma.w0$c r5 = r0.m146518b(r1)
                md0.t83 r4 = new md0.t83
                r9 = 2
                r10 = 0
                r6 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                ma.w0$c r0 = r0.m146518b(r4)
                if (r0 == 0) goto L45
            L43:
                r10 = r0
                goto L4c
            L45:
                ma.w0$b r0 = ma.AbstractC46506w0.INSTANCE
                ma.w0$a r0 = r0.m146517a()
                goto L43
            L4c:
                androidx.compose.ui.platform.ComposeView r0 = r15.getAbsSharedUIView()
                r14 = 1
                com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt.setVisibility(r0, r14)
                android.widget.LinearLayout r0 = r15.getRoomContainer()
                r0.removeAllViews()
                androidx.compose.ui.platform.ComposeView r0 = r15.getAbsSharedUIView()
                com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPropertyOfferAbsSharedUIComponent$1 r1 = new com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPropertyOfferAbsSharedUIComponent$1
                r7 = r15
                r9 = r16
                r3 = r17
                r2 = r18
                r4 = r20
                r5 = r21
                r6 = r22
                r11 = r23
                r12 = r24
                r13 = r25
                r8 = r26
                r1.<init>()
                r15 = 1876567205(0x6fda24a5, float:1.3502407E29)
                v0.a r15 = p658v0.C76975c.m241306c(r15, r14, r1)
                r0.setContent(r15)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyOfferAbsSharedUIComponent(java.lang.String, java.lang.String, java.lang.Integer, com.expedia.bookings.data.hotels.SearchOfferData, com.expedia.bookings.data.hotels.HotelSearchParams, md0.jx2, com.expedia.bookings.data.packages.MultiItemSessionInfo, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, com.expedia.hotels.infosite.details.BaseHotelDetailViewModel):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void showPropertySummarySharedUIComponent(final BaseHotelDetailViewModel vm4) {
            InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySummarySharedUIComponent.1
                @Override // zs3.InterfaceC88517g
                public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                    final HotelSearchParams hotelSearchParamsM122967a = pair.m122967a();
                    final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                    if (propertySharedUiPublishM122968b.getSearchCriteria() == null) {
                        return;
                    }
                    HotelDetailContentView.this.getViewModel().setPropertySummaryCallbackIteration(0);
                    HotelDetailContentView.this.getViewModel().logSharedUiPdpAATest();
                    ViewExtensionsKt.setVisibility(HotelDetailContentView.this.getPropertySummaryComposeView(), true);
                    final boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(vm4.getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null);
                    ComposeView propertySummaryComposeView = HotelDetailContentView.this.getPropertySummaryComposeView();
                    final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                    final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                    propertySummaryComposeView.setContent(C76975c.m241306c(750161090, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySummarySharedUIComponent.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            float fM48112A5;
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(750161090, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySummarySharedUIComponent.<anonymous>.<anonymous> (HotelDetailContentView.kt:768)");
                            }
                            if (zIsVariant$default) {
                                interfaceC3048a.mo12271u(2124028090);
                                fM48112A5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                            } else {
                                interfaceC3048a.mo12271u(2124028922);
                                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b);
                            }
                            interfaceC3048a.mo12262r();
                            final float f14 = fM48112A5;
                            final float fM134762p = C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp);
                            final BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                            final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = propertySharedUiPublishM122968b;
                            final HotelDetailContentView hotelDetailContentView2 = hotelDetailContentView;
                            final HotelSearchParams hotelSearchParams = hotelSearchParamsM122967a;
                            kotlin.Function0.m31516e(C76975c.m241308e(1756973404, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySummarySharedUIComponent.1.1.1

                                /* compiled from: HotelDetailContentView.kt */
                                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                                @SourceDebugExtension
                                /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showPropertySummarySharedUIComponent$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                public static final class C895041 implements Function2<InterfaceC3048a, Integer, Unit> {
                                    final /* synthetic */ BaseHotelDetailViewModel.PropertySharedUiPublish $data;
                                    final /* synthetic */ float $paddingValue;
                                    final /* synthetic */ HotelSearchParams $params;
                                    final /* synthetic */ InterfaceC53426d3<Hotel> $selectedState;
                                    final /* synthetic */ BaseHotelDetailViewModel $vm;
                                    final /* synthetic */ HotelDetailContentView this$0;

                                    public C895041(BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish, HotelDetailContentView hotelDetailContentView, BaseHotelDetailViewModel baseHotelDetailViewModel, HotelSearchParams hotelSearchParams, InterfaceC53426d3<Hotel> interfaceC53426d3, float f14) {
                                        this.$data = propertySharedUiPublish;
                                        this.this$0 = hotelDetailContentView;
                                        this.$vm = baseHotelDetailViewModel;
                                        this.$params = hotelSearchParams;
                                        this.$selectedState = interfaceC53426d3;
                                        this.$paddingValue = f14;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$2$lambda$1(HotelDetailContentView hotelDetailContentView, String str, PropertySummaryQuery.PropertyInfo propertyInfo) {
                                        Intrinsics.checkNotNullParameter(str, "<unused var>");
                                        Intrinsics.checkNotNullParameter(propertyInfo, "propertyInfo");
                                        if (hotelDetailContentView.getViewModel().getPropertySummaryCallbackIteration() < hotelDetailContentView.callbacksInvokedPerEachSummaryRequest) {
                                            hotelDetailContentView.getViewModel().onSharedUIPropertySummarySuccess(propertyInfo);
                                        }
                                        BaseHotelDetailViewModel viewModel = hotelDetailContentView.getViewModel();
                                        viewModel.setPropertySummaryCallbackIteration(viewModel.getPropertySummaryCallbackIteration() + 1);
                                        return Unit.f159932a;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$4$lambda$3(HotelDetailContentView hotelDetailContentView, AbstractC65356c0 it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        hotelDetailContentView.handlePropertyInteraction$hotels_release(it);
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
                                            C3049b.m12472S(-1996861924, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySummarySharedUIComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:780)");
                                        }
                                        String propertyId = this.$data.getPropertyId();
                                        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0DateRange = this.$data.dateRange();
                                        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(this.this$0.createDamageLiability(this.$vm.getHotelFeeType()));
                                        AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = this.$data.getSearchCriteria();
                                        MultiItemSessionInfo multiItemSession$hotels_release = this.$data.getMultiItemSession$hotels_release();
                                        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(multiItemSession$hotels_release != null ? HotelGraphQLOfferExtensionsKt.toShoppingContextInput(multiItemSession$hotels_release) : null);
                                        int iRelevantContentBucketValue = this.this$0.getViewModel().relevantContentBucketValue();
                                        boolean z14 = !this.$params.isDatelessSearch();
                                        Hotel value = this.$selectedState.getValue();
                                        String localizedName = value != null ? value.getLocalizedName() : null;
                                        boolean isSRPToPDPExperienceVariant = this.this$0.getViewModel().getIsSRPToPDPExperienceVariant();
                                        Hotel value2 = this.$selectedState.getValue();
                                        String badgeText = value2 != null ? value2.getBadgeText() : null;
                                        boolean zIsExpediaBrand = this.this$0.getViewModel().isExpediaBrand();
                                        BaseHotelDetailViewModel viewModel = this.this$0.getViewModel();
                                        LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData = new LodgingPropertySummaryConfigData(iRelevantContentBucketValue, true, true, z14, localizedName, badgeText, isSRPToPDPExperienceVariant, new LodgingMapConfigData(viewModel.getShouldShowShareIcon() && viewModel.isVrBrand(), viewModel.getPdpMapSettings().isCameraMovesAnimated(), false, 4, null), DeviceUtils.isTablet(this.this$0.getContext()), zIsExpediaBrand);
                                        Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null);
                                        float f14 = this.$paddingValue;
                                        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(modifierM6778d, f14, f14, f14, 0.0f, 8, null), 0.0f, 1, null), "HotelDetailPropertySummary");
                                        AbstractC78634e infoBatching = this.this$0.getInfoBatching(this.$vm);
                                        final HotelDetailContentView hotelDetailContentView = this.this$0;
                                        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1700620479, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySummarySharedUIComponent.1.1.1.1.2
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                                                invoke(th4, interfaceC3048a2, num.intValue());
                                                return Unit.f159932a;
                                            }

                                            public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                if (C3049b.m12463J()) {
                                                    C3049b.m12472S(-1700620479, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySummarySharedUIComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:813)");
                                                }
                                                if (hotelDetailContentView.getViewModel().getPropertySummaryCallbackIteration() < hotelDetailContentView.callbacksInvokedPerEachSummaryRequest) {
                                                    hotelDetailContentView.getViewModel().onSharedUIPropertySummaryError(it);
                                                }
                                                BaseHotelDetailViewModel viewModel2 = hotelDetailContentView.getViewModel();
                                                viewModel2.setPropertySummaryCallbackIteration(viewModel2.getPropertySummaryCallbackIteration() + 1);
                                                if (C3049b.m12463J()) {
                                                    C3049b.m12471R();
                                                }
                                            }
                                        }, interfaceC3048a, 54);
                                        interfaceC3048a.mo12271u(507349319);
                                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                        final HotelDetailContentView hotelDetailContentView2 = this.this$0;
                                        Object objMo12199O = interfaceC3048a.mo12199O();
                                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                            objMo12199O = new Function2() { // from class: com.expedia.hotels.infosite.details.content.q0
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return HotelDetailContentView.C152941.AnonymousClass1.C895031.C895041.invoke$lambda$2$lambda$1(hotelDetailContentView2, (String) obj, (PropertySummaryQuery.PropertyInfo) obj2);
                                                }
                                            };
                                            interfaceC3048a.mo12187I(objMo12199O);
                                        }
                                        Function2 function2 = (Function2) objMo12199O;
                                        interfaceC3048a.mo12262r();
                                        interfaceC3048a.mo12271u(507364592);
                                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                                        final HotelDetailContentView hotelDetailContentView3 = this.this$0;
                                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                            objMo12199O2 = new Function1() { // from class: com.expedia.hotels.infosite.details.content.r0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return HotelDetailContentView.C152941.AnonymousClass1.C895031.C895041.invoke$lambda$4$lambda$3(hotelDetailContentView3, (AbstractC65356c0) obj);
                                                }
                                            };
                                            interfaceC3048a.mo12187I(objMo12199O2);
                                        }
                                        interfaceC3048a.mo12262r();
                                        C0938l3.m2896b(null, propertyId, abstractC46506w0DateRange, abstractC46506w0M146519c, searchCriteria, abstractC46506w0M146519c2, null, null, infoBatching, false, interfaceC76973aM241308e, null, null, modifierM15206a, lodgingPropertySummaryConfigData, function2, (Function1) objMo12199O2, interfaceC3048a, AbstractC78634e.f322198a << 24, (LodgingPropertySummaryConfigData.f4783k << 12) | 6, 6849);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }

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
                                        C3049b.m12472S(1756973404, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySummarySharedUIComponent.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:772)");
                                    }
                                    C53482q.m167586b(new C53504v1[]{C21585p.m63428i().m167645d(new GridContext(3, 0, 0.0f, fM134762p, 6, null)), C21585p.m63427h().m167645d(C43635d.m137068a(interfaceC3048a2, 0))}, C76975c.m241308e(-1996861924, true, new C895041(propertySharedUiPublish, hotelDetailContentView2, baseHotelDetailViewModel2, hotelSearchParams, C53493s2.m167615b(baseHotelDetailViewModel2.getSelectedHotelState(), null, interfaceC3048a2, 0, 1), f14), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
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

        /* JADX INFO: Access modifiers changed from: private */
        public final void showRangeIndicator(final BaseHotelDetailViewModel vm4) {
            InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUIOfferComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showRangeIndicator.1
                @Override // zs3.InterfaceC88517g
                public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                    final PropertySearchCriteriaInput propertySearchCriteriaInputM146515a;
                    final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                    HotelDetailContentView.this.getRangeIndicator().setVisibility(8);
                    HotelDetailContentView.this.getRangeIndicatorSuvr().setVisibility(8);
                    AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = propertySharedUiPublishM122968b.getSearchCriteria();
                    if (searchCriteria == null || (propertySearchCriteriaInputM146515a = searchCriteria.m146515a()) == null) {
                        HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                        hotelDetailContentView.getRangeIndicator().setVisibility(8);
                        hotelDetailContentView.getRangeIndicatorSuvr().setVisibility(8);
                    } else {
                        final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                        final HotelDetailContentView hotelDetailContentView2 = HotelDetailContentView.this;
                        ComposeView rangeIndicatorSuvr = (baseHotelDetailViewModel.isVrBrand() && baseHotelDetailViewModel.isHotelOffersResponseInitialized() && baseHotelDetailViewModel.getHotelOffersResponse().getTemplateType() == LodgingType.SINGLE_UNIT_VR) ? hotelDetailContentView2.getRangeIndicatorSuvr() : hotelDetailContentView2.getRangeIndicator();
                        rangeIndicatorSuvr.setVisibility(baseHotelDetailViewModel.isPackageHotel() ? 8 : 0);
                        final InterfaceC79132l lodgingPriceAlertsViewModel = LodgingContainerTNLKt.shouldLaunchLegacyLodgingPriceAlerts(hotelDetailContentView2.getViewModel().getTnLEvaluator()) ? baseHotelDetailViewModel.getLodgingPriceAlertsViewModel() : null;
                        rangeIndicatorSuvr.setContent(C76975c.m241306c(1964518778, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showRangeIndicator$1$1$1

                            /* compiled from: HotelDetailContentView.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showRangeIndicator$1$1$1$1 */
                            public static final class C152961 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ BaseHotelDetailViewModel.PropertySharedUiPublish $data;
                                final /* synthetic */ InterfaceC79132l $lodgingPriceAlertsVM;
                                final /* synthetic */ PropertySearchCriteriaInput $searchCriteria;
                                final /* synthetic */ BaseHotelDetailViewModel $vm;
                                final /* synthetic */ HotelDetailContentView this$0;

                                public C152961(BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish, BaseHotelDetailViewModel baseHotelDetailViewModel, PropertySearchCriteriaInput propertySearchCriteriaInput, HotelDetailContentView hotelDetailContentView, InterfaceC79132l interfaceC79132l) {
                                    this.$data = propertySharedUiPublish;
                                    this.$vm = baseHotelDetailViewModel;
                                    this.$searchCriteria = propertySearchCriteriaInput;
                                    this.this$0 = hotelDetailContentView;
                                    this.$lodgingPriceAlertsVM = interfaceC79132l;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(BaseHotelDetailViewModel baseHotelDetailViewModel, HotelDetailContentView hotelDetailContentView) {
                                    InterfaceC77553f lodgingPriceAlertsActionHandler = baseHotelDetailViewModel.getLodgingPriceAlertsActionHandler();
                                    Context context = hotelDetailContentView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    InterfaceC77553f.a.m243363a(lodgingPriceAlertsActionHandler, context, null, 2, null);
                                    return Unit.f159932a;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                    invoke(interfaceC3048a, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                                    float fM48120B5;
                                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                        interfaceC3048a.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-619103072, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showRangeIndicator.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:900)");
                                    }
                                    ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
                                    String propertyId = this.$data.getPropertyId();
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    if (TnLEvaluator.DefaultImpls.isVariant$default(this.$vm.getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null)) {
                                        interfaceC3048a.mo12271u(-1450042261);
                                        fM48120B5 = C6543a.m28548a(interfaceC3048a, 0);
                                        interfaceC3048a.mo12262r();
                                    } else {
                                        interfaceC3048a.mo12271u(-1450038377);
                                        fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
                                        interfaceC3048a.mo12262r();
                                    }
                                    Modifier modifierM7344g = C1998d1.m7344g(C1998d1.m7350m(companion, fM48120B5, 0.0f, 2, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                                    InterfaceC87968d permissionRequesterHandler = this.$vm.getPermissionRequesterHandler();
                                    PropertySearchCriteriaInput propertySearchCriteriaInput = this.$searchCriteria;
                                    interfaceC3048a.mo12271u(-1450032737);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm) | interfaceC3048a.mo12203Q(this.this$0);
                                    final BaseHotelDetailViewModel baseHotelDetailViewModel = this.$vm;
                                    final HotelDetailContentView hotelDetailContentView = this.this$0;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00ad: CONSTRUCTOR (r9v1 'objMo12199O' java.lang.Object) = 
                                              (r7v3 'baseHotelDetailViewModel' com.expedia.hotels.infosite.details.BaseHotelDetailViewModel A[DONT_INLINE])
                                              (r8v1 'hotelDetailContentView' com.expedia.hotels.infosite.details.content.HotelDetailContentView A[DONT_INLINE])
                                             A[MD:(com.expedia.hotels.infosite.details.BaseHotelDetailViewModel, com.expedia.hotels.infosite.details.content.HotelDetailContentView):void (m)] (LINE:19) call: com.expedia.hotels.infosite.details.content.s0.<init>(com.expedia.hotels.infosite.details.BaseHotelDetailViewModel, com.expedia.hotels.infosite.details.content.HotelDetailContentView):void type: CONSTRUCTOR in method: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showRangeIndicator$1$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.hotels.infosite.details.content.s0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 25 more
                                            */
                                        /*
                                            this = this;
                                            r0 = r21
                                            r13 = r22
                                            r1 = r23
                                            r2 = r1 & 3
                                            r3 = 2
                                            if (r2 != r3) goto L16
                                            boolean r2 = r13.mo12229d()
                                            if (r2 != 0) goto L12
                                            goto L16
                                        L12:
                                            r13.mo12256p()
                                            return
                                        L16:
                                            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r2 == 0) goto L25
                                            r2 = -1
                                            java.lang.String r4 = "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showRangeIndicator.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:900)"
                                            r5 = -619103072(0xffffffffdb193ca0, float:-4.3132329E16)
                                            androidx.compose.runtime.C3049b.m12472S(r5, r1, r2, r4)
                                        L25:
                                            r1 = 0
                                            md0.u40 r2 = rz2.C66892f0.m209675E(r13, r1)
                                            com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$PropertySharedUiPublish r4 = r0.$data
                                            java.lang.String r4 = r4.getPropertyId()
                                            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
                                            com.expedia.hotels.infosite.details.BaseHotelDetailViewModel r6 = r0.$vm
                                            com.expedia.bookings.tnl.TnLEvaluator r6 = r6.getTnLEvaluator()
                                            com.expedia.bookings.data.tnl.TnLMVTValue r7 = com.expedia.bookings.data.tnl.TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE
                                            r8 = 0
                                            boolean r6 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariant$default(r6, r7, r1, r3, r8)
                                            if (r6 == 0) goto L4f
                                            r6 = -1450042261(0xffffffffa9921c6b, float:-6.488632E-14)
                                            r13.mo12271u(r6)
                                            float r1 = bh2.C6543a.m28548a(r13, r1)
                                            r13.mo12262r()
                                            goto L60
                                        L4f:
                                            r1 = -1450038377(0xffffffffa9922b97, float:-6.491264E-14)
                                            r13.mo12271u(r1)
                                            com.expediagroup.egds.tokens.c r1 = com.expediagroup.egds.tokens.C18518c.f60317a
                                            int r6 = com.expediagroup.egds.tokens.C18518c.f60318b
                                            float r1 = r1.m48120B5(r13, r6)
                                            r13.mo12262r()
                                        L60:
                                            r6 = 0
                                            androidx.compose.ui.Modifier r14 = androidx.compose.foundation.layout.C1998d1.m7350m(r5, r1, r6, r3, r8)
                                            com.expediagroup.egds.tokens.c r1 = com.expediagroup.egds.tokens.C18518c.f60317a
                                            int r3 = com.expediagroup.egds.tokens.C18518c.f60318b
                                            float r16 = r1.m48128C5(r13, r3)
                                            r19 = 13
                                            r20 = 0
                                            r15 = 0
                                            r17 = 0
                                            r18 = 0
                                            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.C1998d1.m7344g(r14, r15, r16, r17, r18, r19, r20)
                                            com.expedia.hotels.infosite.details.BaseHotelDetailViewModel r3 = r0.$vm
                                            zk2.d r3 = r3.getPermissionRequesterHandler()
                                            r5 = r1
                                            r1 = r2
                                            r2 = r4
                                            r4 = r3
                                            md0.w23 r3 = r0.$searchCriteria
                                            r6 = -1450032737(0xffffffffa992419f, float:-6.495086E-14)
                                            r13.mo12271u(r6)
                                            com.expedia.hotels.infosite.details.BaseHotelDetailViewModel r6 = r0.$vm
                                            boolean r6 = r13.mo12203Q(r6)
                                            com.expedia.hotels.infosite.details.content.HotelDetailContentView r7 = r0.this$0
                                            boolean r7 = r13.mo12203Q(r7)
                                            r6 = r6 | r7
                                            com.expedia.hotels.infosite.details.BaseHotelDetailViewModel r7 = r0.$vm
                                            com.expedia.hotels.infosite.details.content.HotelDetailContentView r8 = r0.this$0
                                            java.lang.Object r9 = r13.mo12199O()
                                            if (r6 != 0) goto Lab
                                            androidx.compose.runtime.a$a r6 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                            java.lang.Object r6 = r6.m12453a()
                                            if (r9 != r6) goto Lb3
                                        Lab:
                                            com.expedia.hotels.infosite.details.content.s0 r9 = new com.expedia.hotels.infosite.details.content.s0
                                            r9.<init>(r7, r8)
                                            r13.mo12187I(r9)
                                        Lb3:
                                            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
                                            r13.mo12262r()
                                            wb2.l r10 = r0.$lodgingPriceAlertsVM
                                            r15 = 0
                                            r16 = 6624(0x19e0, float:9.282E-42)
                                            r0 = r5
                                            r5 = 0
                                            r6 = 0
                                            r7 = 0
                                            r8 = 0
                                            r11 = 0
                                            r12 = 0
                                            r14 = 0
                                            eh2.C24774h0.m73513V(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                                            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                            if (r0 == 0) goto Ld1
                                            androidx.compose.runtime.C3049b.m12471R()
                                        Ld1:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showRangeIndicator$1$1$1.C152961.invoke(androidx.compose.runtime.a, int):void");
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
                                        C3049b.m12472S(1964518778, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showRangeIndicator.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:899)");
                                    }
                                    kotlin.Function0.m31516e(C76975c.m241308e(-619103072, true, new C152961(propertySharedUiPublishM122968b, baseHotelDetailViewModel, propertySearchCriteriaInputM146515a, hotelDetailContentView2, lodgingPriceAlertsViewModel), interfaceC3048a, 54), interfaceC3048a, 6);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }));
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void showRecentReviewsComponent(BaseHotelDetailViewModel vm4) {
                InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showRecentReviewsComponent.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                        AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = propertySharedUiPublishM122968b.getSearchCriteria();
                        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = searchCriteria != null ? searchCriteria.m146515a() : null;
                        HotelDetailContentView.this.getRecentReviewsComposeView().setVisibility(propertySearchCriteriaInputM146515a != null ? 0 : 8);
                        if (propertySearchCriteriaInputM146515a == null) {
                            return;
                        }
                        final PropertySearchCriteriaInput propertySearchCriteriaInput = new PropertySearchCriteriaInput(propertySearchCriteriaInputM146515a.getPrimary(), AbstractC46506w0.INSTANCE.m146519c(HotelDetailContentView.this.getViewModel().getRecentReviewsSecondarySearchCriteria()));
                        ComposeView recentReviewsComposeView = HotelDetailContentView.this.getRecentReviewsComposeView();
                        final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                        recentReviewsComposeView.setContent(C76975c.m241306c(645284204, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showRecentReviewsComponent.1.1

                            /* compiled from: HotelDetailContentView.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showRecentReviewsComponent$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C895051 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ BaseHotelDetailViewModel.PropertySharedUiPublish $data;
                                final /* synthetic */ PropertySearchCriteriaInput $newSearchCriteria;
                                final /* synthetic */ HotelDetailContentView this$0;

                                public C895051(BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish, PropertySearchCriteriaInput propertySearchCriteriaInput, HotelDetailContentView hotelDetailContentView) {
                                    this.$data = propertySharedUiPublish;
                                    this.$newSearchCriteria = propertySearchCriteriaInput;
                                    this.this$0 = hotelDetailContentView;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(HotelDetailContentView hotelDetailContentView, String url) {
                                    Intrinsics.checkNotNullParameter(url, "url");
                                    hotelDetailContentView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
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
                                        C3049b.m12472S(335877766, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showRecentReviewsComponent.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1758)");
                                    }
                                    ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
                                    String propertyId = this.$data.getPropertyId();
                                    AbstractC78634e.b bVar = AbstractC78634e.b.f322201b;
                                    PropertySearchCriteriaInput propertySearchCriteriaInput = this.$newSearchCriteria;
                                    interfaceC3048a.mo12271u(-1184793878);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                    final HotelDetailContentView hotelDetailContentView = this.this$0;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.content.t0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return HotelDetailContentView.C152971.AnonymousClass1.C895051.invoke$lambda$1$lambda$0(hotelDetailContentView, (String) obj);
                                            }
                                        };
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a.mo12262r();
                                    C29992e.m89551b(contextInputM209675E, propertyId, propertySearchCriteriaInput, null, null, bVar, false, null, null, null, (Function1) objMo12199O, interfaceC3048a, AbstractC78634e.b.f322202c << 15, 0, 984);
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
                                    C3049b.m12472S(645284204, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showRecentReviewsComponent.<anonymous>.<anonymous> (HotelDetailContentView.kt:1757)");
                                }
                                kotlin.Function0.m31516e(C76975c.m241308e(335877766, true, new C895051(propertySharedUiPublishM122968b, propertySearchCriteriaInput, hotelDetailContentView), interfaceC3048a, 54), interfaceC3048a, 6);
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
            public final void showReportingContent(final BaseHotelDetailViewModel vm4) {
                InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReportingContent.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                        if (propertySharedUiPublishM122968b.getSearchCriteria() == null) {
                            return;
                        }
                        HotelDetailContentView.this.getPropertyReportingComposeView().setVisibility(0);
                        ComposeView propertyReportingComposeView = HotelDetailContentView.this.getPropertyReportingComposeView();
                        final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                        final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                        propertyReportingComposeView.setContent(C76975c.m241306c(97915898, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReportingContent.1.1

                            /* compiled from: HotelDetailContentView.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showReportingContent$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C895061 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ BaseHotelDetailViewModel.PropertySharedUiPublish $data;
                                final /* synthetic */ BaseHotelDetailViewModel $vm;
                                final /* synthetic */ HotelDetailContentView this$0;

                                public C895061(BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish, HotelDetailContentView hotelDetailContentView, BaseHotelDetailViewModel baseHotelDetailViewModel) {
                                    this.$data = propertySharedUiPublish;
                                    this.this$0 = hotelDetailContentView;
                                    this.$vm = baseHotelDetailViewModel;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(HotelDetailContentView hotelDetailContentView, String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    hotelDetailContentView.launchDeepLinkWebViewActivity(it);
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
                                        C3049b.m12472S(-1475787628, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReportingContent.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1925)");
                                    }
                                    String propertyId = this.$data.getPropertyId();
                                    AbstractC46506w0.a aVarM146517a = AbstractC46506w0.INSTANCE.m146517a();
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    C18518c c18518c = C18518c.f60317a;
                                    int i15 = C18518c.f60318b;
                                    Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 8, null), 0.0f, 1, null);
                                    AbstractC78634e infoBatching = this.this$0.getInfoBatching(this.$vm);
                                    interfaceC3048a.mo12271u(-1169845843);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                    final HotelDetailContentView hotelDetailContentView = this.this$0;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.content.u0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return HotelDetailContentView.C152981.AnonymousClass1.C895061.invoke$lambda$1$lambda$0(hotelDetailContentView, (String) obj);
                                            }
                                        };
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a.mo12262r();
                                    C32086j.m94995b(null, propertyId, aVarM146517a, null, null, infoBatching, false, null, null, null, null, modifierM7573h, (Function1) objMo12199O, interfaceC3048a, AbstractC78634e.f322198a << 15, 0, 2009);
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
                                    C3049b.m12472S(97915898, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReportingContent.<anonymous>.<anonymous> (HotelDetailContentView.kt:1924)");
                                }
                                kotlin.Function0.m31516e(C76975c.m241308e(-1475787628, true, new C895061(propertySharedUiPublishM122968b, hotelDetailContentView, baseHotelDetailViewModel), interfaceC3048a, 54), interfaceC3048a, 6);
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
            public final void showReviewPropertyList(final String str, final PropertySearchCriteriaInput propertySearchCriteriaInput, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
                String str2;
                int i15;
                float fM48112A5;
                InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1396578497);
                if ((i14 & 6) == 0) {
                    str2 = str;
                    i15 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
                } else {
                    str2 = str;
                    i15 = i14;
                }
                if ((i14 & 48) == 0) {
                    i15 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput) ? 32 : 16;
                }
                if ((i14 & 384) == 0) {
                    i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
                }
                if ((i14 & 3072) == 0) {
                    i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
                }
                if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
                    interfaceC3048aMo12172C.mo12256p();
                } else {
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1396578497, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReviewPropertyList (HotelDetailContentView.kt:1823)");
                    }
                    int i16 = i15;
                    ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if (z14) {
                        interfaceC3048aMo12172C.mo12271u(-1000469688);
                        fM48112A5 = C6543a.m28548a(interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1000466828);
                        fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(companion, fM48112A5, 0.0f, 2, null), 0.0f, 1, null);
                    AbstractC78634e.b bVar = AbstractC78634e.b.f322201b;
                    interfaceC3048aMo12172C.mo12271u(-1000463977);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.content.k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HotelDetailContentView.showReviewPropertyList$lambda$28$lambda$27(this.f52507d, (String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C30108w3.m89723K0(contextInputM209675E, str2, propertySearchCriteriaInput, modifierM7573h, 0, null, bVar, (Function1) objMo12199O, interfaceC3048aMo12172C, ((i16 << 3) & 1008) | (AbstractC78634e.b.f322202c << 18), 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.content.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HotelDetailContentView.showReviewPropertyList$lambda$29(this.f52510d, str, propertySearchCriteriaInput, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit showReviewPropertyList$lambda$28$lambda$27(HotelDetailContentView hotelDetailContentView, String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                hotelDetailContentView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit showReviewPropertyList$lambda$29(HotelDetailContentView hotelDetailContentView, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
                hotelDetailContentView.showReviewPropertyList(str, propertySearchCriteriaInput, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void showReviewsList(final BaseHotelDetailViewModel vm4) {
                InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReviewsList.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        final HotelSearchParams hotelSearchParamsM122967a = pair.m122967a();
                        final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                        AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = propertySharedUiPublishM122968b.getSearchCriteria();
                        final PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = searchCriteria != null ? searchCriteria.m146515a() : null;
                        HotelDetailContentView.this.getPropertyReviewsList().setVisibility(propertySearchCriteriaInputM146515a != null ? 0 : 8);
                        if (propertySearchCriteriaInputM146515a == null) {
                            return;
                        }
                        ComposeView propertyReviewsList = HotelDetailContentView.this.getPropertyReviewsList();
                        final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                        final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                        propertyReviewsList.setContent(C76975c.m241306c(252880762, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReviewsList.1.1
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
                                    C3049b.m12472S(252880762, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReviewsList.<anonymous>.<anonymous> (HotelDetailContentView.kt:1779)");
                                }
                                final BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                                final HotelSearchParams hotelSearchParams = hotelSearchParamsM122967a;
                                final HotelDetailContentView hotelDetailContentView2 = hotelDetailContentView;
                                final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = propertySharedUiPublishM122968b;
                                final PropertySearchCriteriaInput propertySearchCriteriaInput = propertySearchCriteriaInputM146515a;
                                kotlin.Function0.m31516e(C76975c.m241308e(20315808, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReviewsList.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) throws Resources.NotFoundException {
                                        invoke(interfaceC3048a2, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) throws Resources.NotFoundException {
                                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                            interfaceC3048a2.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(20315808, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReviewsList.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1780)");
                                        }
                                        if (baseHotelDetailViewModel2.isVrBrand() && hotelSearchParams.isDatelessSearch()) {
                                            interfaceC3048a2.mo12271u(-1030618684);
                                            hotelDetailContentView2.showReviewPropertyList(propertySharedUiPublish.getPropertyId(), propertySearchCriteriaInput, baseHotelDetailViewModel2.isAppShellFeatureGateEnabled(), interfaceC3048a2, 0);
                                            interfaceC3048a2.mo12262r();
                                        } else {
                                            interfaceC3048a2.mo12271u(-1030469946);
                                            if (baseHotelDetailViewModel2.isReviewsOverviewFeatureGateEnabled()) {
                                                interfaceC3048a2.mo12271u(-1030407915);
                                                hotelDetailContentView2.showProductReviewsOverview(propertySharedUiPublish.getPropertyId(), propertySearchCriteriaInput, baseHotelDetailViewModel2.getProductIdentifierInput(propertySharedUiPublish), interfaceC3048a2, 0);
                                                interfaceC3048a2.mo12262r();
                                            } else {
                                                interfaceC3048a2.mo12271u(-1030252481);
                                                hotelDetailContentView2.showReviewsOverview(propertySharedUiPublish.getPropertyId(), propertySearchCriteriaInput, baseHotelDetailViewModel2.isAppShellFeatureGateEnabled(), interfaceC3048a2, 0);
                                                interfaceC3048a2.mo12262r();
                                            }
                                            interfaceC3048a2.mo12262r();
                                        }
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

            /* JADX INFO: Access modifiers changed from: private */
            public final void showReviewsOverview(String str, PropertySearchCriteriaInput propertySearchCriteriaInput, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
                int i15;
                float fM48461s5;
                PropertySearchCriteriaInput propertySearchCriteriaInput2;
                final String str2;
                InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1526090766);
                if ((i14 & 6) == 0) {
                    i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
                } else {
                    i15 = i14;
                }
                if ((i14 & 48) == 0) {
                    i15 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput) ? 32 : 16;
                }
                if ((i14 & 384) == 0) {
                    i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
                }
                if ((i14 & 3072) == 0) {
                    i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
                }
                if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
                    interfaceC3048aMo12172C.mo12256p();
                    propertySearchCriteriaInput2 = propertySearchCriteriaInput;
                    str2 = str;
                } else {
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1526090766, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showReviewsOverview (HotelDetailContentView.kt:1799)");
                    }
                    Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                    if (z14) {
                        interfaceC3048aMo12172C.mo12271u(-578675279);
                        fM48461s5 = C6543a.m28548a(interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-578672419);
                        fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, fM48461s5, 0.0f, 2, null);
                    ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12271u(-578668035);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.content.u
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HotelDetailContentView.showReviewsOverview$lambda$25$lambda$24(this.f52567d, (String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    propertySearchCriteriaInput2 = propertySearchCriteriaInput;
                    C30079r4.m89673j(modifierM7350m, contextInputM209675E, str, propertySearchCriteriaInput2, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 << 6) & 8064, 16);
                    str2 = str;
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final PropertySearchCriteriaInput propertySearchCriteriaInput3 = propertySearchCriteriaInput2;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.infosite.details.content.v
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HotelDetailContentView.showReviewsOverview$lambda$26(this.f52569d, str2, propertySearchCriteriaInput3, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit showReviewsOverview$lambda$25$lambda$24(HotelDetailContentView hotelDetailContentView, String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                hotelDetailContentView.launchDeepLinkWebViewActivity(url);
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit showReviewsOverview$lambda$26(HotelDetailContentView hotelDetailContentView, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                hotelDetailContentView.showReviewsOverview(str, propertySearchCriteriaInput, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void showSharedUIComponent(BaseHotelDetailViewModel vm4, kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> data) {
                boolean z14;
                HotelSearchParams hotelSearchParamsM122970e = data.m122970e();
                BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122971f = data.m122971f();
                showPropertyOffersSharedUIComponent(vm4, propertySharedUiPublishM122971f);
                if (vm4.isMuvrEnabled()) {
                    boolean z15 = (vm4.isVrBrand() || hotelSearchParamsM122970e.isDatelessSearch()) ? false : true;
                    boolean z16 = vm4.isVrBrand() && vm4.isMuvrEnabled() && vm4.isMuvrTemplate();
                    boolean z17 = vm4.isVrBrand() && vm4.getHotelOffersResponse().getTemplateType() == LodgingType.SINGLE_UNIT_VR;
                    boolean z18 = z17 && !hotelSearchParamsM122970e.isDatelessSearch();
                    z14 = z18 || (!z17 && (z15 || z16));
                    Log.m40569w("SUIOfferComponent", C41399e.m130387f("\n                    Should load: " + z14 + "\n                     |-isDateless: " + hotelSearchParamsM122970e.isDatelessSearch() + "\n                     |-isVrBrand: " + vm4.isVrBrand() + "\n                     |-isVrSingleUnit: " + z17 + "\n                     |-isMuvrEnabled: " + vm4.isMuvrEnabled() + "\n                     |-isMuvrTemplate: " + vm4.isMuvrTemplate() + " (" + vm4.templateNameOrNull$hotels_release() + ")\n                     |-shouldLoadForDatedSuvr: " + z18 + "\n                "));
                } else {
                    z14 = !hotelSearchParamsM122970e.isDatelessSearch();
                }
                if (!z14) {
                    ViewExtensionsKt.setVisibility(getAbsSharedUIView(), false);
                } else {
                    getViewModel().setPropertyOfferCallbackIteration(0);
                    showPropertyOfferAbsSharedUIComponent(propertySharedUiPublishM122971f.getPropertyId(), propertySharedUiPublishM122971f.getReferrerId(), propertySharedUiPublishM122971f.getMctc(), propertySharedUiPublishM122971f.getSearchOfferData(), hotelSearchParamsM122970e, vm4.getProductIdentifierInput(propertySharedUiPublishM122971f), propertySharedUiPublishM122971f.getMultiItemSession$hotels_release(), new Function1() { // from class: com.expedia.hotels.infosite.details.content.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HotelDetailContentView.showSharedUIComponent$lambda$2(this.f52487d, (PropertyUnitCategorization) obj);
                        }
                    }, new Function1() { // from class: com.expedia.hotels.infosite.details.content.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HotelDetailContentView.showSharedUIComponent$lambda$3(this.f52489d, (PropertyUnitCategorization) obj);
                        }
                    }, C76975c.m241306c(2135427747, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showSharedUIComponent.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(th4, interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(2135427747, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showSharedUIComponent.<anonymous> (HotelDetailContentView.kt:629)");
                            }
                            if (HotelDetailContentView.this.getViewModel().getPropertyOfferCallbackIteration() < HotelDetailContentView.this.callbacksInvokedPerEachOffersRequest) {
                                HotelDetailContentView.this.getViewModel().onAbsSharedUIPropertyOfferError(it);
                            }
                            BaseHotelDetailViewModel viewModel = HotelDetailContentView.this.getViewModel();
                            viewModel.setPropertyOfferCallbackIteration(viewModel.getPropertyOfferCallbackIteration() + 1);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }), vm4);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit showSharedUIComponent$lambda$2(HotelDetailContentView hotelDetailContentView, PropertyUnitCategorization propertyUnitCategorization) {
                Intrinsics.checkNotNullParameter(propertyUnitCategorization, "propertyUnitCategorization");
                if (hotelDetailContentView.getViewModel().getPropertyOfferCallbackIteration() < hotelDetailContentView.callbacksInvokedPerEachOffersRequest) {
                    hotelDetailContentView.getViewModel().onAbsSharedUICompleted(propertyUnitCategorization);
                }
                BaseHotelDetailViewModel viewModel = hotelDetailContentView.getViewModel();
                viewModel.setPropertyOfferCallbackIteration(viewModel.getPropertyOfferCallbackIteration() + 1);
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit showSharedUIComponent$lambda$3(HotelDetailContentView hotelDetailContentView, PropertyUnitCategorization propertyUnitCategorization) {
                Intrinsics.checkNotNullParameter(propertyUnitCategorization, "propertyUnitCategorization");
                if (hotelDetailContentView.getViewModel().getPropertyOfferCallbackIteration() < hotelDetailContentView.callbacksInvokedPerEachOffersRequest) {
                    hotelDetailContentView.getViewModel().onAbsSharedUIFallback(propertyUnitCategorization);
                }
                BaseHotelDetailViewModel viewModel = hotelDetailContentView.getViewModel();
                viewModel.setPropertyOfferCallbackIteration(viewModel.getPropertyOfferCallbackIteration() + 1);
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void showSimilarProperties(final String propertyId, final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria) {
                ViewExtensionsKt.setVisibility(getSimilarPropertiesView(), true);
                getSimilarPropertiesView().setContent(C76975c.m241306c(570546582, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showSimilarProperties.1

                    /* compiled from: HotelDetailContentView.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.hotels.infosite.details.content.HotelDetailContentView$showSimilarProperties$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ String $propertyId;
                        final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> $searchCriteria;

                        public AnonymousClass1(String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0) {
                            this.$propertyId = str;
                            this.$searchCriteria = abstractC46506w0;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(InterfaceC35840b it) {
                            Intrinsics.checkNotNullParameter(it, "it");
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
                                C3049b.m12472S(955179964, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showSimilarProperties.<anonymous>.<anonymous> (HotelDetailContentView.kt:1003)");
                            }
                            AbstractC78634e.b bVar = AbstractC78634e.b.f322201b;
                            String str = this.$propertyId;
                            AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.$searchCriteria;
                            interfaceC3048a.mo12271u(1986997663);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.content.v0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HotelDetailContentView.C153011.AnonymousClass1.invoke$lambda$1$lambda$0((InterfaceC35840b) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C60070w.m187599b(null, str, abstractC46506w0, null, null, bVar, false, null, null, null, (Function1) objMo12199O, interfaceC3048a, AbstractC78634e.b.f322202c << 15, 6, 985);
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
                            C3049b.m12472S(570546582, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showSimilarProperties.<anonymous> (HotelDetailContentView.kt:1002)");
                        }
                        kotlin.Function0.m31516e(C76975c.m241308e(955179964, true, new AnonymousClass1(propertyId, searchCriteria), interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void trackKeyboardVisibility(final BaseHotelDetailViewModel vm4) {
                this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.hotels.infosite.details.content.j
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        HotelDetailContentView.trackKeyboardVisibility$lambda$4(this.f52504d, vm4);
                    }
                };
                getTravelerQAView().getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void trackKeyboardVisibility$lambda$4(HotelDetailContentView hotelDetailContentView, BaseHotelDetailViewModel baseHotelDetailViewModel) {
                InputMethodManager inputMethodManager = (InputMethodManager) C0149a.getSystemService(hotelDetailContentView.getContext(), InputMethodManager.class);
                baseHotelDetailViewModel.getRefreshBottomButtonState().onNext(Boolean.valueOf(inputMethodManager != null ? inputMethodManager.isAcceptingText() : false));
            }

            private final void urgencyViewAlpha(float ratio) {
                getPromoMessage().setAlpha(ratio);
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x00bc  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x011a  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0125  */
            /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void ReviewsOverlay$hotels_release(final md0.PropertySearchCriteriaInput r16, @org.jetbrains.annotations.NotNull final java.lang.String r17, java.lang.String r18, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
                /*
                    Method dump skipped, instructions count: 310
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.content.HotelDetailContentView.ReviewsOverlay$hotels_release(md0.w23, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
            }

            public final void addNonCategorizedCards(@NotNull List<? extends HotelOffersResponse.HotelRoomResponse> roomList) {
                int i14;
                Intrinsics.checkNotNullParameter(roomList, "roomList");
                ViewExtensionsKt.setVisibility(getAbsSharedUIView(), false);
                Animation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(this.animationDurationRoomContainer);
                recycleRoomImageViews();
                getRoomContainer().removeAllViews();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = roomList.iterator();
                while (it.hasNext()) {
                    arrayList.add((HotelOffersResponse.HotelRoomResponse) it.next());
                }
                LinkedHashMap<String, ArrayList<HotelOffersResponse.HotelRoomResponse>> linkedHashMapGroupAndSortRoomList = getViewModel().groupAndSortRoomList(arrayList);
                ArrayList<HotelRoomDetailViewModel> arrayList2 = new ArrayList<>();
                boolean zIsTabletAndFeatureOn = isTabletAndFeatureOn();
                Iterator<Map.Entry<String, ArrayList<HotelOffersResponse.HotelRoomResponse>>> it4 = linkedHashMapGroupAndSortRoomList.entrySet().iterator();
                int i15 = 0;
                while (it4.hasNext()) {
                    final ArrayList<HotelOffersResponse.HotelRoomResponse> value = it4.next().getValue();
                    if (zIsTabletAndFeatureOn) {
                        i14 = C15181R.layout.tablet_hotel_room_card_view;
                        getRoomContainer().setOrientation(1);
                    } else {
                        i14 = C15181R.layout.hotel_room_card_view;
                    }
                    View viewInflate = LayoutInflater.from(getContext()).inflate(i14, (ViewGroup) getRoomContainer(), false);
                    Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.roomoffers.HotelRoomCardView");
                    HotelRoomCardView hotelRoomCardView = (HotelRoomCardView) viewInflate;
                    int i16 = value.size() > 1 ? 0 : -1;
                    HotelOffersResponse.HotelRoomResponse hotelRoomResponse = value.get(0);
                    Intrinsics.checkNotNullExpressionValue(hotelRoomResponse, "get(...)");
                    final HotelOffersResponse.HotelRoomResponse hotelRoomResponse2 = hotelRoomResponse;
                    HotelRoomHeaderView roomHeaderView = getRoomHeaderView(hotelRoomResponse2, i16);
                    InterfaceC83962c interfaceC83962cSubscribe = roomHeaderView.getRoomImageClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.addNonCategorizedCards.2
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Unit unit) {
                            HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                            String strRoomGroupingKey = hotelRoomResponse2.roomGroupingKey();
                            Intrinsics.checkNotNullExpressionValue(strRoomGroupingKey, "roomGroupingKey(...)");
                            new RoomImageClickObserver(hotelDetailContentView, strRoomGroupingKey);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
                    InterfaceC83962c interfaceC83962cSubscribe2 = roomHeaderView.getRoomViewDetailsClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.addNonCategorizedCards.3
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Unit unit) {
                            HotelDetailContentView.this.getViewModel().getRoomInformationStream().onNext(value);
                            HotelDetailContentView.this.getViewModel().trackHotelRoomDetailsClick();
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
                    hotelRoomCardView.addViewToContainer(roomHeaderView);
                    Iterator<HotelOffersResponse.HotelRoomResponse> it5 = value.iterator();
                    Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                    while (it5.hasNext()) {
                        HotelOffersResponse.HotelRoomResponse next = it5.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        HotelRoomDetailView roomDetailView = getRoomDetailView(next, i15, i16, false);
                        arrayList2.add(roomDetailView.getViewModel());
                        if (zIsTabletAndFeatureOn) {
                            hotelRoomCardView.addTabletViewToContainer(roomDetailView);
                        } else {
                            hotelRoomCardView.addViewToContainer(roomDetailView);
                        }
                        i15++;
                        i16++;
                    }
                    addViewToRoomContainer(hotelRoomCardView);
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    new ViewInflaterProvider(context).inflate(C15181R.layout.grey_divider_bar, getRoomContainer());
                }
                getRoomContainer().startAnimation(alphaAnimation);
                getViewModel().getHotelRoomDetailViewModelsObservable().onNext(arrayList2);
            }

            public final void focusRoomsForAlly(final int resortFeesId) {
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    new Handler(looperMyLooper).postDelayed(new Runnable() { // from class: com.expedia.hotels.infosite.details.content.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            HotelDetailContentView.focusRoomsForAlly$lambda$51$lambda$50(this.f52465d, resortFeesId);
                        }
                    }, 400L);
                }
            }

            @NotNull
            public final ComposeView getAboutTheHostComposeView() {
                return (ComposeView) this.aboutTheHostComposeView.getValue(this, $$delegatedProperties[11]);
            }

            public final int getAbsContainerScrollPosition() {
                getAbsSharedUIView().getLocationOnScreen(this.roomContainerPosition);
                return this.roomContainerPosition[1];
            }

            @NotNull
            public final ComposeView getAbsSharedUIView() {
                return (ComposeView) this.absSharedUIView.getValue(this, $$delegatedProperties[38]);
            }

            @NotNull
            public final C83961b getCompositeDisposable() {
                return this.compositeDisposable;
            }

            @NotNull
            public final ComposeView getDamageIncidentalComposeView() {
                return (ComposeView) this.damageIncidentalComposeView.getValue(this, $$delegatedProperties[12]);
            }

            @NotNull
            public final TextView getDiscountPercentage() {
                TextView textView = this.discountPercentage;
                if (textView != null) {
                    return textView;
                }
                Intrinsics.m123828w("discountPercentage");
                return null;
            }

            @NotNull
            public final InterfaceC53449i1<Boolean> getExternalLaunchAvailabilityDisplay() {
                return this.externalLaunchAvailabilityDisplay;
            }

            @NotNull
            public final ComposeView getPartnerGalleryAdComposeView() {
                return (ComposeView) this.partnerGalleryAdComposeView.getValue(this, $$delegatedProperties[13]);
            }

            @NotNull
            public final ComposeView getPropertyContactHostNewSectionComposeView() {
                return (ComposeView) this.propertyContactHostNewSectionComposeView.getValue(this, $$delegatedProperties[14]);
            }

            @NotNull
            public final ComposeView getPropertyContentComposeView() {
                return (ComposeView) this.propertyContentComposeView.getValue(this, $$delegatedProperties[10]);
            }

            @NotNull
            public final ComposeView getPropertyOffersComposeView() {
                return (ComposeView) this.propertyOffersComposeView.getValue(this, $$delegatedProperties[4]);
            }

            public final int getPropertyPriceSummaryScrollPositionVR() {
                getPropertyPriceSummaryVrComposeView().getLocationOnScreen(this.roomContainerPosition);
                return this.roomContainerPosition[1];
            }

            @NotNull
            public final ComposeView getPropertyPriceTrackingView() {
                return (ComposeView) this.propertyPriceTrackingView.getValue(this, $$delegatedProperties[9]);
            }

            @NotNull
            public final ComposeView getPropertyReportingComposeView() {
                return (ComposeView) this.propertyReportingComposeView.getValue(this, $$delegatedProperties[17]);
            }

            @NotNull
            public final ComposeView getPropertyReviewsList() {
                return (ComposeView) this.propertyReviewsList.getValue(this, $$delegatedProperties[15]);
            }

            @NotNull
            public final ComposeView getPropertySignalComposeView() {
                return (ComposeView) this.propertySignalComposeView.getValue(this, $$delegatedProperties[20]);
            }

            @NotNull
            public final ComposeView getPropertySpacesVrComposeView() {
                return (ComposeView) this.propertySpacesVrComposeView.getValue(this, $$delegatedProperties[5]);
            }

            @NotNull
            public final ComposeView getPropertySummaryComposeView() {
                return (ComposeView) this.propertySummaryComposeView.getValue(this, $$delegatedProperties[0]);
            }

            @NotNull
            public final ComposeView getRecentReviewsComposeView() {
                return (ComposeView) this.recentReviewsComposeView.getValue(this, $$delegatedProperties[7]);
            }

            @NotNull
            public final LinearLayout getRoomContainer() {
                return (LinearLayout) this.roomContainer.getValue(this, $$delegatedProperties[6]);
            }

            public final int getRoomContainerScrollPosition() {
                getRoomContainer().getLocationOnScreen(this.roomContainerPosition);
                int i14 = this.roomContainerPosition[1];
                if (getRoomRateHeader().getVisibility() != 0) {
                    return i14;
                }
                ViewGroup.LayoutParams layoutParams = getRoomRateHeader().getLayoutParams();
                Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                return i14 - ((getRoomRateHeader().getHeight() + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin);
            }

            @NotNull
            public final HotelRoomDetailView getRoomDetailView(@NotNull HotelOffersResponse.HotelRoomResponse hotelRoomResponse, int rowIndex, int roomCount, boolean fromRoomDetails) {
                Intrinsics.checkNotNullParameter(hotelRoomResponse, "hotelRoomResponse");
                HotelRoomDetailViewModel roomDetailViewModel = getViewModel().getRoomDetailViewModel(hotelRoomResponse, rowIndex, roomCount, fromRoomDetails);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new HotelRoomDetailView(context, roomDetailViewModel);
            }

            @NotNull
            public final HotelRoomHeaderView getRoomHeaderView(@NotNull final HotelOffersResponse.HotelRoomResponse hotelRoomResponse, int roomCount) {
                Intrinsics.checkNotNullParameter(hotelRoomResponse, "hotelRoomResponse");
                final HotelRoomHeaderViewModel hotelRoomHeaderViewModel = new HotelRoomHeaderViewModel(this.stringSource, hotelRoomResponse, getViewModel().shouldDisplayImprovedRoomSelection(), roomCount, this.resourceSource);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                HotelRoomHeaderView hotelRoomHeaderView = new HotelRoomHeaderView(context, new ViewInflaterProvider(context2), new PicassoHelper.Builder(getContext()), hotelRoomHeaderViewModel);
                InterfaceC83962c interfaceC83962cSubscribe = hotelRoomHeaderView.getRoomInfoClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.getRoomHeaderView.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        HotelDetailContentView.this.getViewModel().trackHotelRoomMoreInfoClick(hotelRoomResponse.isThreePI);
                        HotelDetailContentView.this.showDialog(hotelRoomHeaderViewModel.getRoomDescriptionString(), hotelRoomResponse.isPackage() && hotelRoomResponse.isThreePI);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
                return hotelRoomHeaderView;
            }

            public final int getSelectRoomHeaderScrollPosition() {
                getSelectRoomLayout().getLocationOnScreen(this.roomContainerPosition);
                return this.roomContainerPosition[1];
            }

            @NotNull
            public final ComposeView getSimilarPropertiesView() {
                return (ComposeView) this.similarPropertiesView.getValue(this, $$delegatedProperties[39]);
            }

            @NotNull
            public final ComposeView getTravelAdvisoryBanner() {
                return (ComposeView) this.travelAdvisoryBanner.getValue(this, $$delegatedProperties[26]);
            }

            @NotNull
            public final ComposeView getTravelerQAView() {
                return (ComposeView) this.travelerQAView.getValue(this, $$delegatedProperties[8]);
            }

            @NotNull
            public final BaseHotelDetailViewModel getViewModel() {
                return (BaseHotelDetailViewModel) this.viewModel.getValue(this, $$delegatedProperties[40]);
            }

            public final void handlePropertyInteraction$hotels_release(@NotNull AbstractC65356c0 interaction) {
                Intrinsics.checkNotNullParameter(interaction, "interaction");
                if (interaction instanceof AbstractC65356c0.PropertySummaryExternalLaunchUrlEvent) {
                    launchDeepLinkWebViewActivity(((AbstractC65356c0.PropertySummaryExternalLaunchUrlEvent) interaction).getUrl());
                    return;
                }
                if (interaction instanceof AbstractC65356c0.f) {
                    getViewModel().logExposureRelevantContent();
                    return;
                }
                if (interaction instanceof AbstractC65356c0.d) {
                    getViewModel().getHotelInfoToolbarViewModel().getShareViewModel().getShareButtonClickedObservable().onNext(Unit.f159932a);
                    return;
                }
                if (interaction instanceof AbstractC65356c0.c) {
                    getViewModel().trackHotelDetailMapPinClick();
                    return;
                }
                if (interaction instanceof AbstractC65356c0.PropertyMapLinkClicked) {
                    BaseHotelDetailViewModel viewModel = getViewModel();
                    String url = ((AbstractC65356c0.PropertyMapLinkClicked) interaction).getUrl();
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    viewModel.handlePropertyLink(url, context);
                    return;
                }
                if (interaction instanceof AbstractC65356c0.h) {
                    getViewModel().getScrollToRoomHeading().onNext(Unit.f159932a);
                    return;
                }
                if (interaction instanceof AbstractC65356c0.g) {
                    scrollToView(getPDPComponentAnchor("content"));
                } else if (interaction instanceof AbstractC65356c0.LinkClicked) {
                    EGWebViewLauncher egWebViewLauncher = getViewModel().getEgWebViewLauncher();
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(egWebViewLauncher, context2, getViewModel().getBrandName(), ((AbstractC65356c0.LinkClicked) interaction).getUrl(), null, false, false, false, false, false, false, 1008, null);
                }
            }

            public final void handlePropertyOffersExternalLaunch(@NotNull AbstractC85395g0 type) {
                Intrinsics.checkNotNullParameter(type, "type");
                if (type instanceof AbstractC85395g0.c) {
                    launchDeepLinkWebViewActivity(((AbstractC85395g0.c) type).getUrl());
                } else if (type instanceof AbstractC85395g0.a) {
                    getViewModel().getSignInSubject().onNext(Unit.f159932a);
                } else if (type instanceof AbstractC85395g0.b) {
                    getViewModel().getSignUpSubject().onNext(Unit.f159932a);
                }
            }

            public final void handlePropertyUnitCategorizationInteraction(@NotNull AbstractC65360e0 interaction, @NotNull String propertyId, @NotNull InterfaceC77835d signalProvider) {
                Intrinsics.checkNotNullParameter(interaction, "interaction");
                Intrinsics.checkNotNullParameter(propertyId, "propertyId");
                Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
                if (interaction instanceof AbstractC65360e0.n) {
                    PropertyGalleryAnalyticsData propertyGalleryAnalyticsData = ((AbstractC65360e0.n) interaction).getPropertyGalleryAnalyticsData();
                    String propertyId2 = propertyGalleryAnalyticsData.getPropertyId();
                    if (propertyId2 == null || StringsKt.toIntOrNull(propertyId2) == null) {
                        return;
                    }
                    getViewModel().logImageTrackingEvent(propertyGalleryAnalyticsData);
                    return;
                }
                if (interaction instanceof AbstractC65360e0.p) {
                    getViewModel().logImageTrackingEvent(PropertyGalleryAnalyticsData.m243504b(((AbstractC65360e0.p) interaction).getPropertyGalleryAnalyticsData(), null, propertyId, null, null, null, null, null, null, 253, null));
                    return;
                }
                if (interaction instanceof AbstractC65360e0.o) {
                    getViewModel().logImageTrackingEvent(PropertyGalleryAnalyticsData.m243504b(((AbstractC65360e0.o) interaction).getPropertyGalleryAnalyticsData(), null, propertyId, null, null, null, null, null, null, 253, null));
                    return;
                }
                if (interaction instanceof AbstractC65360e0.q) {
                    AbstractC65360e0.q qVar = (AbstractC65360e0.q) interaction;
                    getViewModel().getAbsExternalLaunchSubject().onNext(new Triple<>(Boolean.valueOf(qVar.getEtpSelected()), qVar.getRatePlan(), qVar.m204498c()));
                    return;
                }
                if (interaction instanceof AbstractC65360e0.l) {
                    getViewModel().onOneLoyaltyPointsToggle();
                    return;
                }
                if (interaction instanceof AbstractC65360e0.d) {
                    showChangeDatesDialog();
                    return;
                }
                if (interaction instanceof AbstractC65360e0.t) {
                    signalProvider.publish(new C87307s());
                } else {
                    if ((interaction instanceof AbstractC65360e0.c) || (interaction instanceof AbstractC65360e0.a) || !(interaction instanceof AbstractC65360e0.r)) {
                        return;
                    }
                    getViewModel().getScrollToRoom().onNext(Unit.f159932a);
                }
            }

            public final void handlePropertyUnitCategorizationOnSuccess(boolean showContent, boolean shouldShowCategorizedListings, @NotNull Function0<Unit> onSuccess, @NotNull Function0<Unit> onFallback) {
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onFallback, "onFallback");
                if (showContent || !shouldShowCategorizedListings) {
                    onSuccess.invoke();
                } else {
                    onFallback.invoke();
                }
            }

            public final void handleScrollWithOffset(float toolbarOffset) {
                AlphaCalculator.Companion companion = AlphaCalculator.INSTANCE;
                float f14 = toolbarOffset / 2;
                priceViewAlpha(companion.fadeOutAlpha(toolbarOffset, f14, this.priceContainerLocation[1]));
                getHotelMessagingContainer().getLocationOnScreen(this.urgencyContainerLocation);
                urgencyViewAlpha(companion.fadeOutAlpha(toolbarOffset, f14, this.urgencyContainerLocation[1]));
            }

            public final boolean isABSRoomContainerInBounds(float bottom, float top) {
                boolean zIsABSRoomContainerAbove = isABSRoomContainerAbove(top);
                getAbsSharedUIView().getLocationOnScreen(this.roomContainerPosition);
                return ((float) this.roomContainerPosition[1]) < bottom && !zIsABSRoomContainerAbove;
            }

            public final boolean isRoomContainerInBounds(float bottom, float top) {
                return isRoomContainerBelow(bottom) && !isRoomContainerAbove(top);
            }

            public final boolean isSharedUIContainerInBounds(float bottom, float top, @NotNull ComposeView sharedUiView) {
                Intrinsics.checkNotNullParameter(sharedUiView, "sharedUiView");
                int[] iArr = new int[2];
                sharedUiView.getLocationOnScreen(iArr);
                int i14 = iArr[1];
                return ((((float) i14) > bottom ? 1 : (((float) i14) == bottom ? 0 : -1)) < 0) && !((((float) (i14 + sharedUiView.getHeight())) > top ? 1 : (((float) (i14 + sharedUiView.getHeight())) == top ? 0 : -1)) < 0);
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
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.globalLayoutListener;
                if (onGlobalLayoutListener != null) {
                    getTravelerQAView().getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
                }
                getViewModel().onDestroy();
                this.compositeDisposable.dispose();
            }

            public final void onSponsoredContentPartnerGalleryAction(@NotNull AbstractC37958f action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof AbstractC37958f.BeaconCallback) {
                    getViewModel().fireRenderBeacon(((AbstractC37958f.BeaconCallback) action).getUrl());
                    return;
                }
                if (action instanceof AbstractC37958f.GamBeaconCallback) {
                    List<String> listM113779a = ((AbstractC37958f.GamBeaconCallback) action).m113779a();
                    BaseHotelDetailViewModel viewModel = getViewModel();
                    Iterator<T> it = listM113779a.iterator();
                    while (it.hasNext()) {
                        viewModel.fireRenderBeacon((String) it.next());
                    }
                }
            }

            public final void onSponsoredContentPartnerGalleryInteraction(@NotNull AbstractC37959g interaction) {
                Intrinsics.checkNotNullParameter(interaction, "interaction");
                if (!(interaction instanceof AbstractC37959g.LinkActionInteraction)) {
                    if (!(interaction instanceof AbstractC37959g.OnClick)) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    EGWebViewLauncher egWebViewLauncher = getViewModel().getEgWebViewLauncher();
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(egWebViewLauncher, context, getViewModel().getBrandName(), ((AbstractC37959g.LinkActionInteraction) interaction).getAction().getResource().getValue(), null, false, false, false, false, false, false, 1008, null);
                }
            }

            public final void resetViews() {
                priceViewAlpha(1.0f);
                urgencyViewAlpha(1.0f);
                getRoomRateHeader().setVisibility(8);
                getCommonAmenityText().setVisibility(8);
                getRoomRateRegularLoyaltyAppliedView().setVisibility(8);
                getPartnerGalleryAdComposeView().disposeComposition();
                getPropertySummaryComposeView().disposeComposition();
                getRoomContainer().removeAllViews();
                recycleRoomImageViews();
                getSelectRoomLayout().setVisibility(getViewModel().isVrBrand() ? 8 : 0);
                getSelectRoomHeading().setText(getContext().getString(C15181R.string.select_a_room_instruction));
                getViewModel().reset();
            }

            public final void setDiscountPercentage(@NotNull TextView textView) {
                Intrinsics.checkNotNullParameter(textView, "<set-?>");
                this.discountPercentage = textView;
            }

            public final void setHotelErrorMessagePadding() {
                boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(getViewModel().getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null);
                FrameLayout frameLayout = (FrameLayout) findViewById(C15181R.id.offer_error_message_widget);
                int dimensionPixelSize = (zIsVariant$default && DeviceUtils.isTablet(getContext())) ? getResources().getDimensionPixelSize(C18515R.dimen.standard__spacing__section_large) : zIsVariant$default ? getResources().getDimensionPixelSize(C18515R.dimen.standard__spacing__large) : getResources().getDimensionPixelSize(C18515R.dimen.spacing__3x);
                frameLayout.setPaddingRelative(dimensionPixelSize, getResources().getDimensionPixelSize(C18515R.dimen.spacing__0x), dimensionPixelSize, zIsVariant$default ? getResources().getDimensionPixelSize(C18515R.dimen.standard__spacing__medium) : getResources().getDimensionPixelSize(C18515R.dimen.spacing__3x));
            }

            public final void setTravelAdvisoryBanner(@NotNull final BaseHotelDetailViewModel vm4) {
                Intrinsics.checkNotNullParameter(vm4, "vm");
                getTravelAdvisoryBanner().setVisibility(0);
                final ComposeView travelAdvisoryBanner = getTravelAdvisoryBanner();
                if (travelAdvisoryBanner.isAttachedToWindow()) {
                    AppThemeKt.setAppContent(getTravelAdvisoryBanner(), C76975c.m241306c(-2114623679, true, new HotelDetailContentView$setTravelAdvisoryBanner$1$1(this, vm4)));
                } else {
                    travelAdvisoryBanner.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView$setTravelAdvisoryBanner$$inlined$doOnAttach$1
                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewAttachedToWindow(@NotNull View view) {
                            travelAdvisoryBanner.removeOnAttachStateChangeListener(this);
                            AppThemeKt.setAppContent(this.getTravelAdvisoryBanner(), C76975c.m241306c(-2114623679, true, new HotelDetailContentView$setTravelAdvisoryBanner$1$1(this, vm4)));
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewDetachedFromWindow(@NotNull View view) {
                        }
                    });
                }
                AccessibilityUtil.INSTANCE.setFocusForView(getTravelAdvisoryBanner());
            }

            public final void setViewModel(@NotNull BaseHotelDetailViewModel baseHotelDetailViewModel) {
                Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "<set-?>");
                this.viewModel.setValue(this, $$delegatedProperties[40], baseHotelDetailViewModel);
            }

            public final void showChangeDatesDialog() {
                if (getViewModel().isVrBrand()) {
                    this.externalLaunchAvailabilityDisplay.setValue(Boolean.TRUE);
                    return;
                }
                if (getViewModel().useAvailabilityCalendar()) {
                    this.displayCalendar.setValue(Boolean.TRUE);
                    return;
                }
                UDSDatePicker<? extends Object> newCalendar = getViewModel().getNewCalendar();
                Context context = getContext();
                Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                newCalendar.show(((FragmentActivity) context).getSupportFragmentManager(), Constants.TAG_CALENDAR_DIALOG);
            }

            public final void showPriceSummaryVrSharedUIComponent(@NotNull final BaseHotelDetailViewModel vm4) {
                Intrinsics.checkNotNullParameter(vm4, "vm");
                InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUIOfferComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPriceSummaryVrSharedUIComponent.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = pair.m122971f().getSearchCriteria();
                        if (searchCriteria == null || !vm4.isVrBrand()) {
                            return;
                        }
                        HotelDetailContentView hotelDetailContentView = this;
                        Intrinsics.m123812g(pair);
                        hotelDetailContentView.showPriceSummaryVRComponent(pair, searchCriteria, vm4);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
                InterfaceC83962c interfaceC83962cSubscribe2 = vm4.getShowVrbexSharedUIOfferComponentOnOneKeyToggleStateChange().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPriceSummaryVrSharedUIComponent.2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = pair.m122971f().getSearchCriteria();
                        if (searchCriteria == null || !vm4.isVrBrand()) {
                            return;
                        }
                        HotelDetailContentView hotelDetailContentView = this;
                        Intrinsics.m123812g(pair);
                        hotelDetailContentView.showPriceSummaryVRComponent(pair, searchCriteria, vm4);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
            }

            public final void showPropertyOffersSharedUIComponent(@NotNull final BaseHotelDetailViewModel vm4, @NotNull final BaseHotelDetailViewModel.PropertySharedUiPublish data) {
                Intrinsics.checkNotNullParameter(vm4, "vm");
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.getSearchCriteria() == null || vm4.shouldHideLodgingPropertyOffers()) {
                    return;
                }
                ViewExtensionsKt.setVisibility(getPropertyOffersComposeView(), true);
                getPropertyOffersComposeView().setContent(C76975c.m241306c(-753865148, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyOffersSharedUIComponent.1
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
                            C3049b.m12472S(-753865148, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyOffersSharedUIComponent.<anonymous> (HotelDetailContentView.kt:1020)");
                        }
                        final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = data;
                        final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                        final HotelDetailContentView hotelDetailContentView = this;
                        kotlin.Function0.m31516e(C76975c.m241308e(1458219870, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyOffersSharedUIComponent.1.1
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
                                    C3049b.m12472S(1458219870, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertyOffersSharedUIComponent.<anonymous>.<anonymous> (HotelDetailContentView.kt:1021)");
                                }
                                String propertyId = propertySharedUiPublish.getPropertyId();
                                AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria = propertySharedUiPublish.getSearchCriteria();
                                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                MultiItemSessionInfo multiItemSession$hotels_release = propertySharedUiPublish.getMultiItemSession$hotels_release();
                                AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(multiItemSession$hotels_release != null ? HotelGraphQLOfferExtensionsKt.toShoppingContextInput(multiItemSession$hotels_release) : null);
                                AbstractC46506w0<PropertyTravelAdTrackingInfoInput> abstractC46506w0TrackingInfo = propertySharedUiPublish.trackingInfo();
                                AbstractC46506w0.a aVarM146517a = companion.m146517a();
                                AbstractC46506w0<String> abstractC46506w0ReferrerId = propertySharedUiPublish.referrerId();
                                AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(new PropertyMarketingInfoInput(null, null, null, null, null, null, null, null, null, null, null, null, null, null, propertySharedUiPublish.mctc(), null, null, null, null, null, null, null, 4177919, null));
                                boolean zShouldShowUnitCardPriceDetails = baseHotelDetailViewModel.shouldShowUnitCardPriceDetails();
                                AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(Boolean.FALSE);
                                Modifier modifierM7350m = C1998d1.m7350m(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48168H5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), C6543a.m28548a(interfaceC3048a2, 0), 0.0f, 2, null);
                                AbstractC78634e offersBatching = hotelDetailContentView.getOffersBatching(baseHotelDetailViewModel);
                                LodgingPropertyOffersConfig lodgingPropertyOffersConfig = new LodgingPropertyOffersConfig(false, true, !baseHotelDetailViewModel.isVrBrand());
                                BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                                interfaceC3048a2.mo12271u(-435908779);
                                boolean zMo12203Q = interfaceC3048a2.mo12203Q(baseHotelDetailViewModel2);
                                Object objMo12199O = interfaceC3048a2.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new C15292x91610824(baseHotelDetailViewModel2);
                                    interfaceC3048a2.mo12187I(objMo12199O);
                                }
                                interfaceC3048a2.mo12262r();
                                C85403k0.m268383b(null, propertyId, null, searchCriteria, abstractC46506w0M146519c, abstractC46506w0TrackingInfo, aVarM146517a, abstractC46506w0ReferrerId, abstractC46506w0M146519c2, false, zShouldShowUnitCardPriceDetails, abstractC46506w0M146519c3, null, null, null, null, offersBatching, false, false, null, ComposableSingletons$HotelDetailContentViewKt.INSTANCE.m279993getLambda1$hotels_release(), null, null, modifierM7350m, lodgingPropertyOffersConfig, (Function1) ((Function0) ((KFunction) objMo12199O)).invoke(), new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.DETAILS.getValue(), UISConstants.UISPrimeProductType.HOTELS.getValue(), "App.Hotel.Product-Details"), interfaceC3048a2, 805306368, AbstractC78634e.f322198a << 18, (LodgingPropertyOffersConfig.f352371d << 12) | 6 | (UISPrimePageIdentity.f272094d << 18), 7270405);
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

            public final void showPropertySpacesVrSharedUIComponent(@NotNull final BaseHotelDetailViewModel vm4) {
                Intrinsics.checkNotNullParameter(vm4, "vm");
                InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowSharedUiInfoComponent().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySpacesVrSharedUIComponent.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(kotlin.Pair<? extends HotelSearchParams, BaseHotelDetailViewModel.PropertySharedUiPublish> pair) {
                        final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublishM122968b = pair.m122968b();
                        if (propertySharedUiPublishM122968b.getSearchCriteria() == null) {
                            return;
                        }
                        ViewExtensionsKt.setVisibility(HotelDetailContentView.this.getPropertySpacesVrComposeView(), true);
                        ComposeView propertySpacesVrComposeView = HotelDetailContentView.this.getPropertySpacesVrComposeView();
                        final BaseHotelDetailViewModel baseHotelDetailViewModel = vm4;
                        final HotelDetailContentView hotelDetailContentView = HotelDetailContentView.this;
                        propertySpacesVrComposeView.setContent(C76975c.m241306c(2110262599, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySpacesVrSharedUIComponent.1.1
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
                                    C3049b.m12472S(2110262599, i14, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySpacesVrSharedUIComponent.<anonymous>.<anonymous> (HotelDetailContentView.kt:1065)");
                                }
                                final BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                                final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = propertySharedUiPublishM122968b;
                                final HotelDetailContentView hotelDetailContentView2 = hotelDetailContentView;
                                kotlin.Function0.m31516e(C76975c.m241308e(-1038294035, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySpacesVrSharedUIComponent.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                        invoke(interfaceC3048a2, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                        float fM48112A5;
                                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                            interfaceC3048a2.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(-1038294035, i15, -1, "com.expedia.hotels.infosite.details.content.HotelDetailContentView.showPropertySpacesVrSharedUIComponent.<anonymous>.<anonymous>.<anonymous> (HotelDetailContentView.kt:1066)");
                                        }
                                        Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048a2, C18516a.f60311b), null, 2, null);
                                        if (TnLEvaluator.DefaultImpls.isVariant$default(baseHotelDetailViewModel2.getTnLEvaluator(), TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, false, 2, null)) {
                                            interfaceC3048a2.mo12271u(-850808608);
                                            fM48112A5 = C6543a.m28548a(interfaceC3048a2, 0);
                                            interfaceC3048a2.mo12262r();
                                        } else {
                                            interfaceC3048a2.mo12271u(-850804980);
                                            fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b);
                                            interfaceC3048a2.mo12262r();
                                        }
                                        C82915x2.m261755b(null, i03.f192652i, propertySharedUiPublish.getPropertyId(), null, null, hotelDetailContentView2.getInfoBatching(baseHotelDetailViewModel2), false, null, null, null, null, C2043r1.m7573h(C1998d1.m7352o(C1998d1.m7350m(modifierM6778d, fM48112A5, 0.0f, 2, null), 0.0f, C18518c.f60317a.m48168H5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), interfaceC3048a2, (AbstractC78634e.f322198a << 15) | 48, 0, 2009);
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

            public final void showStpInfoAlertDialog(@NotNull String priceInfoMsg) {
                Intrinsics.checkNotNullParameter(priceInfoMsg, "priceInfoMsg");
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
                uDSAlertDialogBuilder.setMessage((CharSequence) priceInfoMsg);
                uDSAlertDialogBuilder.setCancelable(true);
                uDSAlertDialogBuilder.setNegativeButton(C15181R.string.f52444OK, new DialogInterface.OnClickListener() { // from class: com.expedia.hotels.infosite.details.content.l
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i14) {
                        dialogInterface.dismiss();
                    }
                });
                uDSAlertDialogBuilder.create().show();
            }

            public final void showTravelersSelector() {
                TravelerSelectorFragment travelersSelector = getViewModel().getTravelersSelector();
                Context context = getContext();
                Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                travelersSelector.show(((FragmentActivity) context).getSupportFragmentManager(), Constants.TAG_TRAVELER_SELECTOR);
            }

            public final void updateSpacer(int bottomMargin) {
                ViewGroup.LayoutParams layoutParams = getSpace().getLayoutParams();
                layoutParams.height = bottomMargin;
                getSpace().setLayoutParams(layoutParams);
            }

            public static /* synthetic */ void getCompositeDisposable$annotations() {
            }
        }
