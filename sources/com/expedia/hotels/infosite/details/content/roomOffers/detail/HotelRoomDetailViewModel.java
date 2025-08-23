package com.expedia.hotels.infosite.details.content.roomOffers.detail;

import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.LoyaltyEarnInfoExtensionsKt;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate;
import com.expedia.bookings.data.UDSLinkAttrs;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.hotels.PriceSummary;
import com.expedia.bookings.data.hotels.PropertyBadge;
import com.expedia.bookings.data.payment.LoyaltyEarnInfo;
import com.expedia.bookings.data.payment.LoyaltyInformation;
import com.expedia.bookings.enums.UDSLinkStyle;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.utils.CollectionUtils;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.LoyaltyUtil;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.badges.HotelBadgeViewModel;
import com.expedia.hotels.data.HotelValueAdd;
import com.expedia.hotels.data.HotelValueAddMapping;
import com.expedia.hotels.extensions.HotelRateExtensionsKt;
import com.expedia.hotels.extensions.PriceDataModelsToSharedUIConvertExtensionsKt;
import com.expedia.hotels.infosite.details.HotelRoomAmenityErrorEvent;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.tracking.HotelTracking;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.o12;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: HotelRoomDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b)\u0010(J\u001b\u0010+\u001a\u0004\u0018\u00010\u00042\b\u0010*\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b1\u0010(J\u0011\u00102\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b2\u0010(J\u0011\u00103\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b3\u0010(J\u000f\u00104\u001a\u00020!H\u0002¢\u0006\u0004\b4\u0010#J\u0011\u00105\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b5\u0010(J\u0011\u00106\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b6\u0010(J\u000f\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u0010(J\u0011\u00108\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b8\u0010(J\u0011\u00109\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b9\u0010(J\u0011\u0010:\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b:\u0010(J\u000f\u0010;\u001a\u00020\u0004H\u0002¢\u0006\u0004\b;\u0010(J\u0011\u0010<\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b<\u0010(J\u0011\u0010=\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b=\u0010(J\u000f\u0010>\u001a\u00020\u0004H\u0002¢\u0006\u0004\b>\u0010(J\u000f\u0010?\u001a\u00020\u0004H\u0002¢\u0006\u0004\b?\u0010(J\u000f\u0010@\u001a\u00020!H\u0002¢\u0006\u0004\b@\u0010#J\u000f\u0010A\u001a\u00020!H\u0002¢\u0006\u0004\bA\u0010#J\r\u0010B\u001a\u00020!¢\u0006\u0004\bB\u0010#J\r\u0010D\u001a\u00020C¢\u0006\u0004\bD\u0010EJ\u0013\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020!¢\u0006\u0004\bJ\u0010#J\u000f\u0010K\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bK\u0010(J\u000f\u0010L\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bL\u0010(J\r\u0010M\u001a\u00020\u0004¢\u0006\u0004\bM\u0010(J\r\u0010N\u001a\u00020!¢\u0006\u0004\bN\u0010#J\r\u0010O\u001a\u00020\u0006¢\u0006\u0004\bO\u0010PJ\u0013\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0F¢\u0006\u0004\bR\u0010IJ\r\u0010S\u001a\u00020!¢\u0006\u0004\bS\u0010#J\r\u0010T\u001a\u00020!¢\u0006\u0004\bT\u0010#J\r\u0010U\u001a\u00020!¢\u0006\u0004\bU\u0010#J\r\u0010V\u001a\u00020\u0006¢\u0006\u0004\bV\u0010PJ\r\u0010W\u001a\u00020\u0006¢\u0006\u0004\bW\u0010PJ\r\u0010X\u001a\u00020!¢\u0006\u0004\bX\u0010#J\r\u0010Y\u001a\u00020!¢\u0006\u0004\bY\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010Z\u001a\u0004\b[\u0010\\R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010]\u001a\u0004\b^\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010_\u001a\u0004\b`\u0010PR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010_R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010b\u001a\u0004\bc\u0010dR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010fR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010gR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010k\u001a\u0004\bl\u0010mR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010q\u001a\u0004\br\u0010sR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010w\u001a\u0004\bx\u0010yR\u0017\u0010{\u001a\u00020z8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R+\u0010\u0081\u0001\u001a\u0011\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010C0C0\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R+\u0010\u0085\u0001\u001a\u0011\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010C0C0\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0082\u0001\u001a\u0006\b\u0086\u0001\u0010\u0084\u0001R+\u0010\u0087\u0001\u001a\u0011\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010\u00040\u00040\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0082\u0001\u001a\u0006\b\u0088\u0001\u0010\u0084\u0001R)\u0010\u008b\u0001\u001a\u000f\u0012\n\u0012\b0!¢\u0006\u0003\b\u008a\u00010\u0089\u00018\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u008f\u0001\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010_\u001a\u0005\b\u0090\u0001\u0010PR\"\u0010\u0092\u0001\u001a\r \u0080\u0001*\u0005\u0018\u00010\u0091\u00010\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001a\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001f\u0010\u0097\u0001\u001a\u000b \u0080\u0001*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010]R\u001f\u0010\u0098\u0001\u001a\u000b \u0080\u0001*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010]R\u001f\u0010\u0099\u0001\u001a\u000b \u0080\u0001*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010]R\u001b\u0010\u009a\u0001\u001a\u00020!8\u0006¢\u0006\u000f\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0005\b\u009a\u0001\u0010#R\"\u0010\u009d\u0001\u001a\r \u0080\u0001*\u0005\u0018\u00010\u009c\u00010\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0017\u0010\u009f\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009b\u0001R\u0017\u0010 \u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u009b\u0001R\u001b\u0010¡\u0001\u001a\u00020!8\u0006¢\u0006\u000f\n\u0006\b¡\u0001\u0010\u009b\u0001\u001a\u0005\b¢\u0001\u0010#R!\u0010¨\u0001\u001a\u00030£\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R\u001f\u0010«\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b©\u0001\u0010¥\u0001\u001a\u0005\bª\u0001\u0010(R\u001b\u0010¬\u0001\u001a\u00020!8\u0006¢\u0006\u000f\n\u0006\b¬\u0001\u0010\u009b\u0001\u001a\u0005\b\u00ad\u0001\u0010#R\u0013\u0010®\u0001\u001a\u00020!8F¢\u0006\u0007\u001a\u0005\b®\u0001\u0010#R\u0015\u0010°\u0001\u001a\u0004\u0018\u00010$8F¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010&R\u0015\u0010²\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b±\u0001\u0010(R\u0015\u0010´\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b³\u0001\u0010(R\u0015\u0010¶\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010(R\u0015\u0010¸\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b·\u0001\u0010(R\u0013\u0010º\u0001\u001a\u00020!8F¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010#R\u0015\u0010¼\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b»\u0001\u0010(R\u0013\u0010¾\u0001\u001a\u00020!8F¢\u0006\u0007\u001a\u0005\b½\u0001\u0010#R\u0013\u0010À\u0001\u001a\u00020!8F¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010#R\u0015\u0010Â\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010(R\u0015\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010(R\u0017\u0010È\u0001\u001a\u0005\u0018\u00010Å\u00018F¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u0013\u0010Ê\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010PR\u0013\u0010Ì\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\bË\u0001\u0010PR\u0013\u0010Î\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010PR)\u0010Ò\u0001\u001a\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040F\u0012\u0006\u0012\u0004\u0018\u00010\u00040Ï\u00018F¢\u0006\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R\u0013\u0010Ô\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010PR\u0013\u0010Ö\u0001\u001a\u00020!8F¢\u0006\u0007\u001a\u0005\bÕ\u0001\u0010#R\u0015\u0010Ø\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b×\u0001\u0010(R\u0015\u0010Ú\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010(R\u0013\u0010Ü\u0001\u001a\u00020!8F¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010#R\u0015\u0010Þ\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010(R\u0015\u0010à\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bß\u0001\u0010(R\u0015\u0010â\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bá\u0001\u0010(R\u0015\u0010ä\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bã\u0001\u0010(R\u0015\u0010æ\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bå\u0001\u0010(R\u0013\u0010è\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\bç\u0001\u0010(R\u0015\u0010ê\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bé\u0001\u0010(R\u0013\u0010ì\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\bë\u0001\u0010(R\u0013\u0010î\u0001\u001a\u00020!8F¢\u0006\u0007\u001a\u0005\bí\u0001\u0010#R\u0013\u0010ð\u0001\u001a\u00020!8F¢\u0006\u0007\u001a\u0005\bï\u0001\u0010#R\u0013\u0010ò\u0001\u001a\u00020!8F¢\u0006\u0007\u001a\u0005\bñ\u0001\u0010#¨\u0006ó\u0001"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailViewModel;", "", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "hotelRoomResponse", "", "hotelId", "", "rowIndex", "optionIndex", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/hotels/data/HotelValueAddMapping;", "valueAddMapping", "Lcom/expedia/bookings/utils/LoyaltyUtil;", "loyaltyUtil", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resourceSource", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/hotels/badges/HotelBadgeViewModel;", "secondaryBadgeViewModel", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "infoSiteWidgetManager", "<init>", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;Ljava/lang/String;IILcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/hotels/data/HotelValueAddMapping;Lcom/expedia/bookings/utils/LoyaltyUtil;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/hotels/badges/HotelBadgeViewModel;Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;)V", "", "shouldShowRoomPriceDetail", "()Z", "", "createOptionString", "()Ljava/lang/CharSequence;", "createCancellationString", "()Ljava/lang/String;", "createCancellationTimeString", "freeCancellationWindowDate", "formatFreeCancellationWindowDate", "(Ljava/lang/String;)Ljava/lang/String;", "Lmd0/o12;", "theme", "getCancellationInfoTheme", "(Lmd0/o12;)I", "createEarnMessageString", "getLoyaltyMessage", "createMandatoryFeeString", "createShowMemberOnlyDealTag", "createDiscountPercentageString", "createConfidenceMessageString", "createPropertyFees", "createPayLaterPriceString", "createStrikeThroughString", "createPriceString", "getLegacyPackagesPriceString", "createPayLaterAmountDueString", "createRoomLeftString", "getBookButtonContentDescription", "getBookButtonLabel", "isLargeTabletAndFeatureOn", "showPriceMessages", "inflateOptionDivider", "", "setBadge", "()V", "", "Lcom/expedia/hotels/data/HotelValueAdd;", "getValueAdds", "()Ljava/util/List;", "shouldShowPricePresentation", "getRoomPriceContentDescription", "getRoomTotalPriceMessage", "getRoomPriceInfo", "canShowHotelPriceInfo", "getLayoutResource", "()I", "Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;", "getPriceMessages", "shouldShowDealBadge", "shouldShowPerPersonPerNightLabel", "shouldShowPayLaterTotalPriceMessage", "getRoomTotalPriceMessageBottomMargin", "getInfoIconWidthHeight", "shouldShowRoomPriceString", "isPriceAvailable", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "getHotelRoomResponse", "()Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "Ljava/lang/String;", "getHotelId", "I", "getRowIndex", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/hotels/data/HotelValueAddMapping;", "Lcom/expedia/bookings/utils/LoyaltyUtil;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lcom/expedia/hotels/tracking/HotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "getNamedDrawableFinder", "()Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/hotels/badges/HotelBadgeViewModel;", "getSecondaryBadgeViewModel", "()Lcom/expedia/hotels/badges/HotelBadgeViewModel;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "getInfoSiteWidgetManager", "()Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "Lcom/expedia/bookings/data/UDSLinkAttrs;", "priceDetailsAttributes", "Lcom/expedia/bookings/data/UDSLinkAttrs;", "getPriceDetailsAttributes", "()Lcom/expedia/bookings/data/UDSLinkAttrs;", "Lvt3/b;", "kotlin.jvm.PlatformType", "hotelRoomPriceDetailClickSubject", "Lvt3/b;", "getHotelRoomPriceDetailClickSubject", "()Lvt3/b;", "hotelRoomRowClickedSubject", "getHotelRoomRowClickedSubject", "hotelStpInfoClickedSubject", "getHotelStpInfoClickedSubject", "Lvt3/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "roomSoldOut", "Lvt3/a;", "getRoomSoldOut", "()Lvt3/a;", "bookNowButtonTopMargin", "getBookNowButtonTopMargin", "Lcom/expedia/bookings/data/hotels/HotelRate;", "chargeableRateInfo", "Lcom/expedia/bookings/data/hotels/HotelRate;", "Lcom/expedia/bookings/data/payment/LoyaltyInformation;", "hotelLoyaltyInfo", "Lcom/expedia/bookings/data/payment/LoyaltyInformation;", "currencyCode", "currencyCodePOSu", "currencySymbol", "isPayLater", "Z", "Lcom/expedia/bookings/platformfeatures/Money;", "moneyToShowUser", "Lcom/expedia/bookings/platformfeatures/Money;", "isTotalPrice", "haveDepositTerm", "showPayLaterPerNightPerRoomText", "getShowPayLaterPerNightPerRoomText", "Lorg/joda/time/format/DateTimeFormatter;", "freeCancellationWindowDtf$delegate", "Lkotlin/Lazy;", "getFreeCancellationWindowDtf", "()Lorg/joda/time/format/DateTimeFormatter;", "freeCancellationWindowDtf", "priceDetailsContentDescription$delegate", "getPriceDetailsContentDescription", "priceDetailsContentDescription", "shouldShowUserFriendlyCancellation", "getShouldShowUserFriendlyCancellation", "isPackage", "getOptionString", "optionString", "getCancellationString", "cancellationString", "getCancellationTimeString", "cancellationTimeString", "getEarnMessageString", "earnMessageString", "getLoyaltyMessagingString", "loyaltyMessagingString", "getShowLoyaltyMessage", "showLoyaltyMessage", "getMandatoryFeeString", "mandatoryFeeString", "getShowMemberOnlyDealTag", "showMemberOnlyDealTag", "getShowGenericAttachImage", "showGenericAttachImage", "getDiscountPercentageString", "discountPercentageString", "getConfidenceMessageString", "confidenceMessageString", "Lcom/eg/shareduicomponents/pricesummary/c;", "getPriceSummary", "()Lcom/eg/shareduicomponents/pricesummary/c;", "priceSummary", "getDiscountPercentageBackground", "discountPercentageBackground", "getBadgeIconResource", "badgeIconResource", "getDiscountPercentageTextColor", "discountPercentageTextColor", "Lkotlin/Pair;", "getCancellationPopupInfo", "()Lkotlin/Pair;", "cancellationPopupInfo", "getFreeCancellationTextColor", "freeCancellationTextColor", "getShowDisclaimer", "showDisclaimer", "getPayLaterPriceString", "payLaterPriceString", "getStrikeThroughString", "strikeThroughString", "getShowDetailedRoomPriceType", "showDetailedRoomPriceType", "getPricePerPersonPerRoomString", "pricePerPersonPerRoomString", "getRoomTotalPriceString", "roomTotalPriceString", "getRoomTotalPayLaterPriceString", "roomTotalPayLaterPriceString", "getPriceString", "priceString", "getPayLaterAmountString", "payLaterAmountString", "getHotelRoomRowButtonString", "hotelRoomRowButtonString", "getRoomLeftString", "roomLeftString", "getBookButtonContentDescriptionString", "bookButtonContentDescriptionString", "getShowRoomPriceDetail", "showRoomPriceDetail", "getShouldShowCancellationContainer", "shouldShowCancellationContainer", "getShowPriceDetailChevron", "showPriceDetailChevron", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelRoomDetailViewModel {
    public static final int $stable = 8;
    private final int bookNowButtonTopMargin;
    private final HotelRate chargeableRateInfo;
    private final String currencyCode;
    private final String currencyCodePOSu;
    private final String currencySymbol;

    /* renamed from: freeCancellationWindowDtf$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy freeCancellationWindowDtf;
    private final boolean haveDepositTerm;

    @NotNull
    private final String hotelId;
    private final LoyaltyInformation hotelLoyaltyInfo;

    @NotNull
    private final C78332b<Unit> hotelRoomPriceDetailClickSubject;

    @NotNull
    private final HotelOffersResponse.HotelRoomResponse hotelRoomResponse;

    @NotNull
    private final C78332b<Unit> hotelRoomRowClickedSubject;

    @NotNull
    private final C78332b<String> hotelStpInfoClickedSubject;

    @NotNull
    private final HotelTracking hotelTracking;

    @NotNull
    private final InfoSiteWidgetManager infoSiteWidgetManager;
    private final boolean isPayLater;
    private final boolean isTotalPrice;

    @NotNull
    private final LoyaltyUtil loyaltyUtil;
    private final Money moneyToShowUser;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;
    private final int optionIndex;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final UDSLinkAttrs priceDetailsAttributes;

    /* renamed from: priceDetailsContentDescription$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy priceDetailsContentDescription;

    @NotNull
    private final IFetchResources resourceSource;

    @NotNull
    private final C78331a<Boolean> roomSoldOut;
    private final int rowIndex;

    @NotNull
    private final HotelBadgeViewModel secondaryBadgeViewModel;
    private final boolean shouldShowUserFriendlyCancellation;
    private final boolean showPayLaterPerNightPerRoomText;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    @NotNull
    private final HotelValueAddMapping valueAddMapping;

    /* compiled from: HotelRoomDetailViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[o12.values().length];
            try {
                iArr[o12.f196747i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o12.f196745g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o12.f196748j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HotelRoomDetailViewModel(@NotNull HotelOffersResponse.HotelRoomResponse hotelRoomResponse, @NotNull String hotelId, int i14, int i15, @NotNull IBaseUserStateManager userStateManager, @NotNull StringSource stringSource, @NotNull HotelValueAddMapping valueAddMapping, @NotNull LoyaltyUtil loyaltyUtil, @NotNull IFetchResources resourceSource, @NotNull HotelTracking hotelTracking, @NotNull SystemEventLogger systemEventLogger, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull HotelBadgeViewModel secondaryBadgeViewModel, @NotNull InfoSiteWidgetManager infoSiteWidgetManager) {
        Intrinsics.checkNotNullParameter(hotelRoomResponse, "hotelRoomResponse");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(valueAddMapping, "valueAddMapping");
        Intrinsics.checkNotNullParameter(loyaltyUtil, "loyaltyUtil");
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(secondaryBadgeViewModel, "secondaryBadgeViewModel");
        Intrinsics.checkNotNullParameter(infoSiteWidgetManager, "infoSiteWidgetManager");
        this.hotelRoomResponse = hotelRoomResponse;
        this.hotelId = hotelId;
        this.rowIndex = i14;
        this.optionIndex = i15;
        this.userStateManager = userStateManager;
        this.stringSource = stringSource;
        this.valueAddMapping = valueAddMapping;
        this.loyaltyUtil = loyaltyUtil;
        this.resourceSource = resourceSource;
        this.hotelTracking = hotelTracking;
        this.systemEventLogger = systemEventLogger;
        this.namedDrawableFinder = namedDrawableFinder;
        this.pointOfSaleSource = pointOfSaleSource;
        this.secondaryBadgeViewModel = secondaryBadgeViewModel;
        this.infoSiteWidgetManager = infoSiteWidgetManager;
        this.priceDetailsAttributes = UDSLinkStyle.INSTANCE.linkList300RightAttrs(Integer.valueOf(C18515R.drawable.icon__chevron_right), stringSource.fetch(C15181R.string.rate_price_details));
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.hotelRoomPriceDetailClickSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.hotelRoomRowClickedSubject = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.hotelStpInfoClickedSubject = c78332bM246056c3;
        C78331a<Boolean> c78331aM246047d = C78331a.m246047d(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.roomSoldOut = c78331aM246047d;
        this.bookNowButtonTopMargin = isPackage() ? resourceSource.dimenPixelSize(C18515R.dimen.spacing__1x) : resourceSource.dimenPixelSize(C18515R.dimen.spacing__0x);
        HotelRate hotelRate = hotelRoomResponse.rateInfo.chargeableRateInfo;
        this.chargeableRateInfo = hotelRate;
        this.hotelLoyaltyInfo = hotelRate.loyaltyInfo;
        this.currencyCode = hotelRate.currencyCode;
        this.currencyCodePOSu = hotelRate.currencyCodePOSu;
        this.currencySymbol = hotelRate.currencySymbol;
        boolean z14 = hotelRoomResponse.isPayLater;
        this.isPayLater = z14;
        boolean z15 = false;
        this.moneyToShowUser = hotelRate.getDisplayMoney(false, !isPackage());
        boolean z16 = hotelRate.getUserPriceType() == HotelRate.UserPriceType.RATE_FOR_WHOLE_STAY_WITH_TAXES;
        this.isTotalPrice = z16;
        List<String> list = hotelRoomResponse.depositPolicy;
        this.haveDepositTerm = (list == null || list.isEmpty()) ? false : true;
        if (!showPriceMessages() && z14 && !z16) {
            z15 = true;
        }
        this.showPayLaterPerNightPerRoomText = z15;
        this.freeCancellationWindowDtf = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelRoomDetailViewModel.freeCancellationWindowDtf_delegate$lambda$0();
            }
        });
        this.priceDetailsContentDescription = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.details.content.roomOffers.detail.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelRoomDetailViewModel.priceDetailsContentDescription_delegate$lambda$3(this.f52548d);
            }
        });
        this.shouldShowUserFriendlyCancellation = !isPackage();
    }

    private final String createCancellationString() {
        if (this.shouldShowUserFriendlyCancellation) {
            HotelOffersResponse.RoomCancellationInfo roomCancellationInfo = this.hotelRoomResponse.roomCancellationInfo;
            if (roomCancellationInfo != null) {
                return roomCancellationInfo.text;
            }
            return null;
        }
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse = this.hotelRoomResponse;
        if (hotelRoomResponse.hasFreeCancellation) {
            return this.stringSource.fetch(C15181R.string.free_cancellation);
        }
        if (hotelRoomResponse.isRefundableWithPenalty) {
            return null;
        }
        return this.stringSource.fetch(C15181R.string.non_refundable);
    }

    private final String createCancellationTimeString() {
        String freeCancellationWindowDate;
        if (this.shouldShowUserFriendlyCancellation) {
            HotelOffersResponse.RoomCancellationInfo roomCancellationInfo = this.hotelRoomResponse.roomCancellationInfo;
            if (roomCancellationInfo != null) {
                return roomCancellationInfo.subText;
            }
            return null;
        }
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse = this.hotelRoomResponse;
        if (!hotelRoomResponse.hasFreeCancellation || (freeCancellationWindowDate = formatFreeCancellationWindowDate(hotelRoomResponse.freeCancellationWindowDate)) == null) {
            return null;
        }
        return this.stringSource.fetchWithPhrase(C15181R.string.before_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("date", freeCancellationWindowDate)));
    }

    private final String createConfidenceMessageString() {
        return this.hotelRoomResponse.confidenceMessage;
    }

    private final String createDiscountPercentageString() {
        HotelRate hotelRate = this.chargeableRateInfo;
        if (hotelRate == null || hotelRate.discountPercent == 0.0f) {
            return null;
        }
        LoyaltyInformation loyaltyInformation = this.hotelLoyaltyInfo;
        boolean zIsBurnApplied = loyaltyInformation != null ? loyaltyInformation.isBurnApplied() : false;
        if (isPackage() || zIsBurnApplied) {
            return this.stringSource.fetch(C15181R.string.trip_savings);
        }
        float f14 = this.chargeableRateInfo.discountPercent;
        return this.stringSource.fetchWithPhrase(C10001R.string.discount__badge_label_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("discount", String.valueOf(((int) f14) * (f14 < 0.0f ? -1 : 1)))));
    }

    private final String createEarnMessageString() {
        LoyaltyEarnInfo loyaltyEarnInfo = this.hotelRoomResponse.getLoyaltyEarnInfo();
        String earnMessage = loyaltyEarnInfo != null ? LoyaltyEarnInfoExtensionsKt.getEarnMessage(loyaltyEarnInfo, this.stringSource, false) : null;
        if (this.loyaltyUtil.shouldShowEarnMessage(earnMessage)) {
            return earnMessage;
        }
        return null;
    }

    private final String createMandatoryFeeString() {
        if (!StringsKt.m130339n0(createPropertyFees())) {
            return null;
        }
        String str = this.currencyCodePOSu;
        Money money = new Money(this.chargeableRateInfo.dailyMandatoryFee, (str == null || StringsKt.m130339n0(str)) ? this.currencyCode : this.currencyCodePOSu, this.chargeableRateInfo.feeCurrencySymbol);
        if (money.isZero() || isPackage()) {
            return null;
        }
        return this.chargeableRateInfo.resortFeeInclusion ? this.stringSource.fetchWithPhrase(C15181R.string.includes_mandatory_fee_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("amount", money.getFormattedMoneyUsingCurrencySymbol(false)))) : this.stringSource.fetchWithPhrase(C15181R.string.excludes_mandatory_fee_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("amount", money.getFormattedMoneyUsingCurrencySymbol(false))));
    }

    private final CharSequence createOptionString() {
        int i14 = this.optionIndex;
        if (i14 < 0) {
            return null;
        }
        String strFetchWithPhrase = this.stringSource.fetchWithPhrase(C15181R.string.option_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("number", String.valueOf(i14 + 1))));
        int iDimenPixelSize = this.resourceSource.dimenPixelSize(C18515R.dimen.font__size__300);
        int iDimenPixelSize2 = this.resourceSource.dimenPixelSize(C18515R.dimen.font__size__100);
        String roomTypeDescriptionDetail = this.hotelRoomResponse.getRoomTypeDescriptionDetail();
        if (roomTypeDescriptionDetail == null || StringsKt.m130339n0(roomTypeDescriptionDetail)) {
            SpannableStringBuilderSource spannableStringBuilderSourceSpannableBuilder = this.stringSource.spannableBuilder(strFetchWithPhrase);
            spannableStringBuilderSourceSpannableBuilder.setSpan(new AbsoluteSizeSpan(iDimenPixelSize), 0, strFetchWithPhrase.length(), 18);
            spannableStringBuilderSourceSpannableBuilder.setSpan(new StyleSpan(1), 0, strFetchWithPhrase.length(), 18);
            return spannableStringBuilderSourceSpannableBuilder.build();
        }
        String str = "  (" + roomTypeDescriptionDetail + ")";
        SpannableStringBuilderSource spannableStringBuilderSourceSpannableBuilder2 = this.stringSource.spannableBuilder(strFetchWithPhrase + str);
        int iColor = this.resourceSource.color(C18515R.color.text__secondary__text_color);
        spannableStringBuilderSourceSpannableBuilder2.setSpan(new AbsoluteSizeSpan(iDimenPixelSize2), strFetchWithPhrase.length(), strFetchWithPhrase.length() + str.length(), 18);
        spannableStringBuilderSourceSpannableBuilder2.setSpan(new ForegroundColorSpan(iColor), strFetchWithPhrase.length(), strFetchWithPhrase.length() + str.length(), 18);
        return spannableStringBuilderSourceSpannableBuilder2.build();
    }

    private final String createPayLaterAmountDueString() {
        if (!this.isPayLater || this.haveDepositTerm) {
            return null;
        }
        String str = this.chargeableRateInfo.depositAmountToShowUsers;
        return this.stringSource.fetchWithPhrase(C15181R.string.room_rate_pay_later_due_now, C41076s.m123584f(TuplesKt.m122991a("amount", new Money(str != null ? Float.parseFloat(str) : 0.0f, this.currencyCode, this.currencySymbol).getFormattedMoneyUsingCurrencySymbol(false))));
    }

    private final String createPayLaterPriceString() {
        if (this.isPayLater) {
            return this.moneyToShowUser.getFormattedMoneyUsingCurrencySymbol(false);
        }
        return null;
    }

    private final String createPriceString() {
        if (this.isPayLater) {
            return null;
        }
        return (isPackage() && this.chargeableRateInfo.formattedPriceToShowUsers == null) ? getLegacyPackagesPriceString() : this.chargeableRateInfo.formattedPriceToShowUsers;
    }

    private final String createPropertyFees() {
        List<String> listN0;
        List<String> list = this.chargeableRateInfo.propertyFees;
        if (list == null) {
            return "";
        }
        StringBuilder sb4 = new StringBuilder("");
        if (list != null && (listN0 = CollectionsKt.m123345n0(list, 1)) != null) {
            for (String str : listN0) {
                Intrinsics.m123812g(str);
                if (!StringsKt.m130339n0(str)) {
                    sb4.append(str);
                    sb4.append("\n");
                }
            }
        }
        if (list != null && (!list.isEmpty())) {
            sb4.append((String) CollectionsKt.m123304G0(list));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String createRoomLeftString() {
        String currentAllotment = this.hotelRoomResponse.currentAllotment;
        Intrinsics.checkNotNullExpressionValue(currentAllotment, "currentAllotment");
        Integer intOrNull = StringsKt.toIntOrNull(currentAllotment);
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        if (1 > iIntValue || iIntValue >= 6) {
            return null;
        }
        return this.stringSource.fetchQuantityString(C15181R.plurals.num_rooms_left, iIntValue, Integer.valueOf(iIntValue));
    }

    private final boolean createShowMemberOnlyDealTag() {
        return !getShowGenericAttachImage() && this.hotelRoomResponse.isMemberDeal && this.userStateManager.isUserAuthenticated();
    }

    private final String createStrikeThroughString() {
        if (this.isPayLater || !this.infoSiteWidgetManager.showSTPPriceInRooms()) {
            return null;
        }
        return HotelRateExtensionsKt.formattedStrikethroughPrice(this.chargeableRateInfo);
    }

    private final String formatFreeCancellationWindowDate(String freeCancellationWindowDate) {
        if (freeCancellationWindowDate == null) {
            return null;
        }
        try {
            LocalDate localDate = LocalDate.parse(freeCancellationWindowDate, getFreeCancellationWindowDtf());
            Intrinsics.m123812g(localDate);
            return LocaleBasedDateFormatUtils.localDateToEEEMMMd(localDate);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeFormatter freeCancellationWindowDtf_delegate$lambda$0() {
        return DateTimeFormat.forPattern("yyyy-MM-dd HH:mm");
    }

    private final String getBookButtonContentDescription() {
        if (isPackage()) {
            StringSource stringSource = this.stringSource;
            int i14 = C15181R.string.book_room_button_with_options_content_description_TEMPLATE;
            String str = this.hotelRoomResponse.roomTypeDescription;
            if (str == null) {
                str = "";
            }
            Pair pairM122991a = TuplesKt.m122991a(PlaceTypes.ROOM, str);
            CharSequence optionString = getOptionString();
            return stringSource.fetchWithPhrase(i14, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("option", optionString != null ? optionString : "")));
        }
        StringSource stringSource2 = this.stringSource;
        int i15 = C15181R.string.reserve_room_button_with_options_content_description_TEMPLATE;
        String str2 = this.hotelRoomResponse.roomTypeDescription;
        if (str2 == null) {
            str2 = "";
        }
        Pair pairM122991a2 = TuplesKt.m122991a(PlaceTypes.ROOM, str2);
        CharSequence optionString2 = getOptionString();
        return stringSource2.fetchWithPhrase(i15, C41077t.m123594n(pairM122991a2, TuplesKt.m122991a("option", optionString2 != null ? optionString2 : "")));
    }

    private final String getBookButtonLabel() {
        return isPackage() ? this.stringSource.fetch(C15181R.string.book_room_button_text) : this.stringSource.fetch(C15181R.string.reserve);
    }

    private final int getCancellationInfoTheme(o12 theme) {
        int i14 = theme == null ? -1 : WhenMappings.$EnumSwitchMapping$0[theme.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? C18515R.color.text__secondary__text_color : C18515R.color.text__secondary__text_color : C18515R.color.accent__5 : C18515R.color.accent__4;
    }

    private final DateTimeFormatter getFreeCancellationWindowDtf() {
        Object value = this.freeCancellationWindowDtf.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    private final String getLegacyPackagesPriceString() {
        if (this.moneyToShowUser.amount.compareTo(BigDecimal.ZERO) >= 0) {
            return this.stringSource.fetchWithPhrase(C15181R.string.plus_price_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(AppsFlyerConstants.PRICE, this.moneyToShowUser.getFormattedMoneyUsingCurrencySymbol(false))));
        }
        String formattedMoneyUsingCurrencySymbol = this.moneyToShowUser.getFormattedMoneyUsingCurrencySymbol(false);
        Intrinsics.m123812g(formattedMoneyUsingCurrencySymbol);
        return formattedMoneyUsingCurrencySymbol;
    }

    private final String getLoyaltyMessage() {
        return this.hotelRoomResponse.earnMessage;
    }

    private final boolean isLargeTabletAndFeatureOn() {
        return this.resourceSource.isLargeTablet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String priceDetailsContentDescription_delegate$lambda$3(HotelRoomDetailViewModel hotelRoomDetailViewModel) {
        String str = hotelRoomDetailViewModel.hotelRoomResponse.roomTypeDescription;
        if (str == null || StringsKt.m130339n0(str)) {
            return hotelRoomDetailViewModel.stringSource.fetch(C15181R.string.rate_price_details);
        }
        StringTemplate stringTemplateTemplate = hotelRoomDetailViewModel.stringSource.template(C15181R.string.price_details_button_with_room_description_TEMPLATE);
        String roomTypeDescription = hotelRoomDetailViewModel.hotelRoomResponse.roomTypeDescription;
        Intrinsics.checkNotNullExpressionValue(roomTypeDescription, "roomTypeDescription");
        return stringTemplateTemplate.put("room_heading", roomTypeDescription).format().toString();
    }

    private final boolean shouldShowRoomPriceDetail() {
        return (this.hotelRoomResponse.rateInfo.chargeableRateInfo.hotelPriceBreakDown == null || isPackage()) ? false : true;
    }

    private final boolean showPriceMessages() {
        List<HotelRate.LodgingMessage> list = this.chargeableRateInfo.priceMessages;
        return !(list == null || list.isEmpty());
    }

    public final boolean canShowHotelPriceInfo() {
        String strikeThroughString = getStrikeThroughString();
        if (strikeThroughString == null || strikeThroughString.length() == 0) {
            return false;
        }
        String str = this.chargeableRateInfo.priceDisclaimer;
        if (str == null || StringsKt.m130339n0(str)) {
            return isPackage() && this.pointOfSaleSource.getPointOfSale().supportsStrikeThroughPriceDetails();
        }
        return true;
    }

    public final int getBadgeIconResource() {
        if (getShowMemberOnlyDealTag()) {
            return C10001R.drawable.ic_member_only_tag;
        }
        return -1;
    }

    @NotNull
    public final String getBookButtonContentDescriptionString() {
        return getBookButtonContentDescription();
    }

    public final int getBookNowButtonTopMargin() {
        return this.bookNowButtonTopMargin;
    }

    @NotNull
    public final Pair<List<String>, String> getCancellationPopupInfo() {
        List<String> listM123527n;
        HotelOffersResponse.RoomCancellationInfo roomCancellationInfo = this.hotelRoomResponse.roomCancellationInfo;
        if (roomCancellationInfo == null || (listM123527n = roomCancellationInfo.dialogContent) == null) {
            listM123527n = C41063f.m123527n();
        }
        HotelOffersResponse.RoomCancellationInfo roomCancellationInfo2 = this.hotelRoomResponse.roomCancellationInfo;
        return new Pair<>(listM123527n, roomCancellationInfo2 != null ? roomCancellationInfo2.dialogButtonText : null);
    }

    public final String getCancellationString() {
        return createCancellationString();
    }

    public final String getCancellationTimeString() {
        return createCancellationTimeString();
    }

    public final String getConfidenceMessageString() {
        return createConfidenceMessageString();
    }

    public final int getDiscountPercentageBackground() {
        return (getShowMemberOnlyDealTag() || getShowGenericAttachImage()) ? C15181R.drawable.member_only_badge_discount_percentage_background : C15181R.drawable.discount_percentage_badge_background;
    }

    public final String getDiscountPercentageString() {
        return createDiscountPercentageString();
    }

    public final int getDiscountPercentageTextColor() {
        return (getShowMemberOnlyDealTag() || getShowGenericAttachImage()) ? this.resourceSource.color(C18515R.color.badge__deal__member__text_color) : this.resourceSource.color(C18515R.color.badge__deal__generic__text_color);
    }

    public final String getEarnMessageString() {
        return createEarnMessageString();
    }

    public final int getFreeCancellationTextColor() {
        if (!this.shouldShowUserFriendlyCancellation) {
            return this.hotelRoomResponse.hasFreeCancellation ? C15181R.color.hotel_detail_discount_badge_text_color : C15181R.color.hotel_detail_non_refundable_text_color;
        }
        HotelOffersResponse.RoomCancellationInfo roomCancellationInfo = this.hotelRoomResponse.roomCancellationInfo;
        return getCancellationInfoTheme(roomCancellationInfo != null ? roomCancellationInfo.textTheme : null);
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final C78332b<Unit> getHotelRoomPriceDetailClickSubject() {
        return this.hotelRoomPriceDetailClickSubject;
    }

    @NotNull
    public final HotelOffersResponse.HotelRoomResponse getHotelRoomResponse() {
        return this.hotelRoomResponse;
    }

    @NotNull
    public final String getHotelRoomRowButtonString() {
        return getBookButtonLabel();
    }

    @NotNull
    public final C78332b<Unit> getHotelRoomRowClickedSubject() {
        return this.hotelRoomRowClickedSubject;
    }

    @NotNull
    public final C78332b<String> getHotelStpInfoClickedSubject() {
        return this.hotelStpInfoClickedSubject;
    }

    @NotNull
    public final HotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    public final int getInfoIconWidthHeight() {
        return this.resourceSource.dimenPixelSize(C10001R.dimen.dimen_14);
    }

    @NotNull
    public final InfoSiteWidgetManager getInfoSiteWidgetManager() {
        return this.infoSiteWidgetManager;
    }

    public final int getLayoutResource() {
        return isLargeTabletAndFeatureOn() ? C15181R.layout.tablet_hotel_room_detail_variant1 : C15181R.layout.hotel_room_detail_variant1;
    }

    public final String getLoyaltyMessagingString() {
        return getLoyaltyMessage();
    }

    public final String getMandatoryFeeString() {
        return createMandatoryFeeString();
    }

    @NotNull
    public final NamedDrawableFinder getNamedDrawableFinder() {
        return this.namedDrawableFinder;
    }

    public final CharSequence getOptionString() {
        return createOptionString();
    }

    public final String getPayLaterAmountString() {
        return createPayLaterAmountDueString();
    }

    public final String getPayLaterPriceString() {
        return createPayLaterPriceString();
    }

    @NotNull
    public final PointOfSaleSource getPointOfSaleSource() {
        return this.pointOfSaleSource;
    }

    @NotNull
    public final UDSLinkAttrs getPriceDetailsAttributes() {
        return this.priceDetailsAttributes;
    }

    @NotNull
    public final String getPriceDetailsContentDescription() {
        return (String) this.priceDetailsContentDescription.getValue();
    }

    @NotNull
    public final List<HotelRate.LodgingMessage> getPriceMessages() {
        if (!showPriceMessages()) {
            return C41063f.m123527n();
        }
        List<HotelRate.LodgingMessage> list = this.chargeableRateInfo.priceMessages;
        return list == null ? C41063f.m123527n() : list;
    }

    public final String getPricePerPersonPerRoomString() {
        if (shouldShowPerPersonPerNightLabel()) {
            return this.stringSource.fetch(C15181R.string.per_night_per_room);
        }
        return null;
    }

    public final String getPriceString() {
        return createPriceString();
    }

    public final PriceSummaryData getPriceSummary() {
        PriceSummary priceSummary = this.hotelRoomResponse.priceSummary;
        if (priceSummary != null) {
            return PriceDataModelsToSharedUIConvertExtensionsKt.toPriceSummaryData(priceSummary);
        }
        return null;
    }

    public final String getRoomLeftString() {
        return createRoomLeftString();
    }

    public final String getRoomPriceContentDescription() {
        String strFetchWithPhrase;
        if (isPackage()) {
            return getPriceString() + this.stringSource.fetch(C15181R.string.price_per_person);
        }
        String discountPercentageString = getDiscountPercentageString();
        if (discountPercentageString == null || StringsKt.m130339n0(discountPercentageString)) {
            strFetchWithPhrase = "";
        } else {
            StringSource stringSource = this.stringSource;
            int i14 = C15181R.string.hotel_price_discount_percent_cont_desc_TEMPLATE;
            String discountPercentageString2 = getDiscountPercentageString();
            if (discountPercentageString2 == null) {
                discountPercentageString2 = "";
            }
            strFetchWithPhrase = stringSource.fetchWithPhrase(i14, C41076s.m123584f(TuplesKt.m122991a("percentage", discountPercentageString2)));
        }
        String strikeThroughString = getStrikeThroughString();
        if (strikeThroughString == null || StringsKt.m130339n0(strikeThroughString)) {
            return getPriceString();
        }
        StringSource stringSource2 = this.stringSource;
        int i15 = C15181R.string.hotel_price_strike_through_cont_desc_TEMPLATE;
        String strikeThroughString2 = getStrikeThroughString();
        if (strikeThroughString2 == null) {
            strikeThroughString2 = "";
        }
        Pair pairM122991a = TuplesKt.m122991a("strikethroughprice", strikeThroughString2);
        String priceString = getPriceString();
        return stringSource2.fetchWithPhrase(i15, C41077t.m123594n(pairM122991a, TuplesKt.m122991a(AppsFlyerConstants.PRICE, priceString != null ? priceString : ""))) + strFetchWithPhrase;
    }

    @NotNull
    public final String getRoomPriceInfo() {
        if (isPackage()) {
            return this.stringSource.fetch(C15181R.string.package_strike_through_price_info_msg);
        }
        String str = this.chargeableRateInfo.priceDisclaimer;
        return str == null ? "" : str;
    }

    @NotNull
    public final C78331a<Boolean> getRoomSoldOut() {
        return this.roomSoldOut;
    }

    public final String getRoomTotalPayLaterPriceString() {
        if (shouldShowPayLaterTotalPriceMessage()) {
            return getRoomTotalPriceMessage();
        }
        return null;
    }

    public final String getRoomTotalPriceMessage() {
        return this.chargeableRateInfo.totalPriceMessage;
    }

    public final int getRoomTotalPriceMessageBottomMargin() {
        return this.resourceSource.dimenPixelSize(C18515R.dimen.spacing__2x);
    }

    public final String getRoomTotalPriceString() {
        if (shouldShowPerPersonPerNightLabel()) {
            return getRoomTotalPriceMessage();
        }
        return null;
    }

    public final int getRowIndex() {
        return this.rowIndex;
    }

    @NotNull
    public final HotelBadgeViewModel getSecondaryBadgeViewModel() {
        return this.secondaryBadgeViewModel;
    }

    public final boolean getShouldShowCancellationContainer() {
        String cancellationString = getCancellationString();
        return !(cancellationString == null || cancellationString.length() == 0);
    }

    public final boolean getShouldShowUserFriendlyCancellation() {
        return this.shouldShowUserFriendlyCancellation;
    }

    public final boolean getShowDetailedRoomPriceType() {
        return isPackage();
    }

    public final boolean getShowDisclaimer() {
        if (this.shouldShowUserFriendlyCancellation) {
            return true;
        }
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse = this.hotelRoomResponse;
        return (hotelRoomResponse.hasFreeCancellation || hotelRoomResponse.isRefundableWithPenalty) ? false : true;
    }

    public final boolean getShowGenericAttachImage() {
        HotelRate chargeableRateInfo = this.chargeableRateInfo;
        Intrinsics.checkNotNullExpressionValue(chargeableRateInfo, "chargeableRateInfo");
        return HotelRateExtensionsKt.isShowAirAttached(chargeableRateInfo);
    }

    public final boolean getShowLoyaltyMessage() {
        String loyaltyMessage = getLoyaltyMessage();
        return !(loyaltyMessage == null || loyaltyMessage.length() == 0);
    }

    public final boolean getShowMemberOnlyDealTag() {
        return createShowMemberOnlyDealTag();
    }

    public final boolean getShowPayLaterPerNightPerRoomText() {
        return this.showPayLaterPerNightPerRoomText;
    }

    public final boolean getShowPriceDetailChevron() {
        return shouldShowRoomPriceDetail();
    }

    public final boolean getShowRoomPriceDetail() {
        return shouldShowRoomPriceDetail();
    }

    public final String getStrikeThroughString() {
        return createStrikeThroughString();
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    @NotNull
    public final List<HotelValueAdd> getValueAdds() {
        ArrayList arrayList = new ArrayList();
        if (CollectionUtils.isNotEmpty(this.hotelRoomResponse.valueAdds)) {
            List<HotelOffersResponse.ValueAdds> list = this.hotelRoomResponse.valueAdds;
            Intrinsics.m123812g(list);
            for (HotelOffersResponse.ValueAdds valueAdds : list) {
                HotelValueAddMapping hotelValueAddMapping = this.valueAddMapping;
                Intrinsics.m123812g(valueAdds);
                HotelValueAdd hotelValueAdd = hotelValueAddMapping.getHotelValueAdd(valueAdds);
                if (hotelValueAdd != null) {
                    arrayList.add(hotelValueAdd);
                }
                if (!isPackage() && valueAdds.iconName == null) {
                    this.hotelTracking.trackAmenityIconNull();
                    SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new HotelRoomAmenityErrorEvent(), C41077t.m123594n(TuplesKt.m122991a(Constants.AMENITY_DESCRIPTION, valueAdds.description), TuplesKt.m122991a("hotelId", this.hotelId)), null, 4, null);
                }
            }
        }
        return arrayList;
    }

    public final boolean inflateOptionDivider() {
        return !isLargeTabletAndFeatureOn() || this.optionIndex > 0;
    }

    public final boolean isPackage() {
        return this.hotelRoomResponse.isPackage();
    }

    /* renamed from: isPayLater, reason: from getter */
    public final boolean getIsPayLater() {
        return this.isPayLater;
    }

    public final boolean isPriceAvailable() {
        PriceSummary priceSummary;
        if (!this.infoSiteWidgetManager.shouldShowPriceSummary() || (priceSummary = this.hotelRoomResponse.priceSummary) == null) {
            return false;
        }
        return priceSummary.isPriceAvailable();
    }

    public final void setBadge() {
        PropertyBadge propertyBadge = this.hotelRoomResponse.badge;
        if (propertyBadge != null) {
            this.secondaryBadgeViewModel.setDiscountInfo(propertyBadge);
        }
    }

    public final boolean shouldShowDealBadge() {
        if (!isPackage()) {
            return false;
        }
        if (getShowMemberOnlyDealTag() || getShowGenericAttachImage()) {
            return true;
        }
        String discountPercentageString = getDiscountPercentageString();
        return (discountPercentageString == null || StringsKt.m130339n0(discountPercentageString)) ? false : true;
    }

    public final boolean shouldShowPayLaterTotalPriceMessage() {
        return (showPriceMessages() || !this.isPayLater || this.isTotalPrice || getShowDetailedRoomPriceType()) ? false : true;
    }

    public final boolean shouldShowPerPersonPerNightLabel() {
        return (showPriceMessages() || this.isPayLater || this.isTotalPrice || getShowDetailedRoomPriceType()) ? false : true;
    }

    public final boolean shouldShowPricePresentation() {
        return (this.hotelRoomResponse.priceDetails == null || isPackage()) ? false : true;
    }

    public final boolean shouldShowRoomPriceString() {
        String roomTotalPriceString;
        return (showPriceMessages() || (roomTotalPriceString = getRoomTotalPriceString()) == null || roomTotalPriceString.length() == 0) ? false : true;
    }

    public /* synthetic */ HotelRoomDetailViewModel(HotelOffersResponse.HotelRoomResponse hotelRoomResponse, String str, int i14, int i15, IBaseUserStateManager iBaseUserStateManager, StringSource stringSource, HotelValueAddMapping hotelValueAddMapping, LoyaltyUtil loyaltyUtil, IFetchResources iFetchResources, HotelTracking hotelTracking, SystemEventLogger systemEventLogger, NamedDrawableFinder namedDrawableFinder, PointOfSaleSource pointOfSaleSource, HotelBadgeViewModel hotelBadgeViewModel, InfoSiteWidgetManager infoSiteWidgetManager, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        NamedDrawableFinder namedDrawableFinder2;
        HotelBadgeViewModel hotelBadgeViewModel2;
        if ((i16 & Segment.SIZE) != 0) {
            namedDrawableFinder2 = namedDrawableFinder;
            hotelBadgeViewModel2 = new HotelBadgeViewModel(namedDrawableFinder2);
        } else {
            namedDrawableFinder2 = namedDrawableFinder;
            hotelBadgeViewModel2 = hotelBadgeViewModel;
        }
        this(hotelRoomResponse, str, i14, i15, iBaseUserStateManager, stringSource, hotelValueAddMapping, loyaltyUtil, iFetchResources, hotelTracking, systemEventLogger, namedDrawableFinder2, pointOfSaleSource, hotelBadgeViewModel2, infoSiteWidgetManager);
    }
}
