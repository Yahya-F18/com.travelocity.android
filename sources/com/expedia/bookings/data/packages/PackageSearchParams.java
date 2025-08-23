package com.expedia.bookings.data.packages;

import com.expedia.bookings.data.AbstractFlightSearchParams;
import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightLeg;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.packages.data.PackagesConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import ma.AbstractC46506w0;
import md0.ChildInput;
import md0.PropertyRoomInput;
import md0.RoomInput;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelerDetailsInput;
import md0.fp3;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.Days;
import org.joda.time.LocalDate;

/* compiled from: PackageSearchParams.kt */
@Metadata(m122959d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b:\b\u0016\u0018\u0000 Ä\u00012\u00020\u0001:\u0006Å\u0001Ä\u0001Æ\u0001Bó\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0014\u0012\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n0\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b \u0010!J!\u0010&\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J3\u0010)\u001a&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n0(H\u0002¢\u0006\u0004\b)\u0010*J\r\u0010,\u001a\u00020+¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\f¢\u0006\u0004\b3\u0010/J\r\u00104\u001a\u00020\f¢\u0006\u0004\b4\u0010/J\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010/J\r\u00106\u001a\u00020\b¢\u0006\u0004\b6\u00107J\u001d\u0010;\u001a\u00020:2\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\b¢\u0006\u0004\b;\u0010<J\u001d\u0010=\u001a\u00020:2\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\b¢\u0006\u0004\b=\u0010<J\u000f\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b?\u0010@J5\u0010C\u001a\u00020\f2\b\u0010A\u001a\u0004\u0018\u00010\u00022\b\u0010B\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u0004\u0018\u00010\u00002\u0006\u0010E\u001a\u00020>¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\b¢\u0006\u0004\bH\u00107J\u0013\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\n¢\u0006\u0004\bJ\u0010KJ\u0013\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\n¢\u0006\u0004\bM\u0010KJ\u0013\u0010O\u001a\b\u0012\u0004\u0012\u00020N0\n¢\u0006\u0004\bO\u0010KJÏ\u0002\u0010Z\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00142\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n0\u00142\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010P\u001a\u00020\f2\b\b\u0002\u0010Q\u001a\u00020\f2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010T\u001a\u00020S2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010W\u001a\u0004\u0018\u00010V2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bZ\u0010[R\"\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\\\u001a\u0004\b\u000e\u0010/\"\u0004\b]\u0010^R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\\\u001a\u0004\b\u000f\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010_\u001a\u0004\b`\u0010aR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010_\u001a\u0004\bb\u0010aR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010c\u001a\u0004\bd\u0010!R#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010e\u001a\u0004\bf\u0010gR)\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n0\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010e\u001a\u0004\bh\u0010gR\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\\\u001a\u0004\b\u0017\u0010/R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010i\u001a\u0004\bj\u0010kR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u001c\u0010c\u001a\u0004\bq\u0010!R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010r\u001a\u0004\bs\u0010KR$\u0010t\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010c\u001a\u0004\bu\u0010!\"\u0004\bv\u0010wR$\u0010x\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010c\u001a\u0004\by\u0010!\"\u0004\bz\u0010wR?\u0010\u0083\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120{2\u000e\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120{8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001RA\u0010\u0087\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120{2\u000e\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120{8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0084\u0001\u0010~\u001a\u0006\b\u0085\u0001\u0010\u0080\u0001\"\u0006\b\u0086\u0001\u0010\u0082\u0001R0\u0010\u0089\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0088\u0001\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0089\u0001\u0010r\u001a\u0005\b\u008a\u0001\u0010K\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010%\u001a\u0005\u0018\u00010\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b%\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R(\u0010\u0093\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u00107\"\u0006\b\u0096\u0001\u0010\u0097\u0001R(\u0010\u0098\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0098\u0001\u0010\u0094\u0001\u001a\u0005\b\u0099\u0001\u00107\"\u0006\b\u009a\u0001\u0010\u0097\u0001R'\u0010T\u001a\u00020S8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bT\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R&\u0010U\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bU\u0010c\u001a\u0005\b \u0001\u0010!\"\u0005\b¡\u0001\u0010wR)\u0010W\u001a\u0004\u0018\u00010V8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bW\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R&\u0010X\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bX\u0010c\u001a\u0005\b§\u0001\u0010!\"\u0005\b¨\u0001\u0010wR)\u0010R\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bR\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R)\u0010Q\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bQ\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R(\u0010P\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bP\u0010®\u0001\u001a\u0005\bP\u0010°\u0001\"\u0006\b³\u0001\u0010²\u0001R)\u0010Y\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bY\u0010®\u0001\u001a\u0006\b´\u0001\u0010°\u0001\"\u0006\bµ\u0001\u0010²\u0001R\u0016\u0010·\u0001\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u00107R\u0015\u0010¹\u0001\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010!R\u0015\u0010»\u0001\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0007\u001a\u0005\bº\u0001\u0010!R\u0015\u0010½\u0001\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010!R\u0015\u0010¿\u0001\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010!R\u0013\u0010Á\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010!R\u0016\u0010Ã\u0001\u001a\u0004\u0018\u00010\f8F¢\u0006\b\u001a\u0006\bÂ\u0001\u0010°\u0001¨\u0006Ç\u0001"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Lcom/expedia/bookings/data/AbstractFlightSearchParams;", "Lcom/expedia/bookings/data/SuggestionV4;", "origin", "destination", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "", "adults", "", "children", "", "infantSeatingInLap", "isFromDeepLink", "isSearchPossibleFromDeepLink", "hotelCheckInDate", "hotelCheckOutDate", "", "flightCabinClass", "", "multiRoomAdults", "multiRoomChildren", "isCrossSellParam", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "packageType", "Lmd0/ge3;", "filterCriteria", "misID", "hotelBrand", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ILjava/util/List;ZZZLorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;ZLcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;Lmd0/ge3;Ljava/lang/String;Ljava/util/List;)V", "getChildrenStringForMultipleRooms", "()Ljava/lang/String;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "builder", "Lcom/expedia/bookings/data/BaseHotelFilterOptions;", "filterOptions", "addPackageFilterParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;Lcom/expedia/bookings/data/BaseHotelFilterOptions;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "Lkotlin/Triple;", "getChildrenGroups", "()Lkotlin/Triple;", "Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "getHotelsSortOrder", "()Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "isMultiRoomSearch", "()Z", "", "resetPageIndex", "()V", "isOutboundSearch", "isChangePackageSearch", "isHotelFilterSearch", "getNumberOfSeatedChildren", "()I", "maxStay", "maxRange", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "convertToHotelSearchParamsLegacy", "(II)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "convertToHotelSearchParams", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "convertToFlightSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "originData", "destinationData", "areFlightSearchParamsValid", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Z", "flightSearchParams", "updateLocationsFromFlightSearchParams", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)Lcom/expedia/bookings/data/packages/PackageSearchParams;", "getNumberOfRoomsForMultiRoom", "Lmd0/dp3;", "getTravelerDetails", "()Ljava/util/List;", "Lmd0/y63;", "getRoomInput", "Lmd0/u23;", "getPropertyRoomInput", "isHotelPartialDatesEnabled", "driverCheckboxEnabled", "driverAge", "Lcom/expedia/bookings/data/packages/PackageSelectedOfferInfo;", "latestSelectedOfferInfo", "upsellPiid", "Ljava/math/BigDecimal;", "upsellTotalPrice", "fareFamilyCode", "freeCancel", "copy", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ILjava/util/List;ZZZLorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;ZLcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;Lmd0/ge3;Ljava/lang/String;ZZLjava/lang/Integer;Lcom/expedia/bookings/data/packages/PackageSelectedOfferInfo;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Z", "setFromDeepLink", "(Z)V", "Lorg/joda/time/LocalDate;", "getHotelCheckInDate", "()Lorg/joda/time/LocalDate;", "getHotelCheckOutDate", "Ljava/lang/String;", "getFlightCabinClass", "Ljava/util/Map;", "getMultiRoomAdults", "()Ljava/util/Map;", "getMultiRoomChildren", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "getPackageType", "()Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "Lmd0/ge3;", "getFilterCriteria", "()Lmd0/ge3;", "setFilterCriteria", "(Lmd0/ge3;)V", "getMisID", "Ljava/util/List;", "getHotelBrand", "pageType", "getPageType", "setPageType", "(Ljava/lang/String;)V", "selectedLegId", "getSelectedLegId", "setSelectedLegId", "", "<set-?>", "currentFlights$delegate", "Lkotlin/properties/ReadWriteProperty;", "getCurrentFlights", "()[Ljava/lang/String;", "setCurrentFlights", "([Ljava/lang/String;)V", "currentFlights", "defaultFlights$delegate", "getDefaultFlights", "setDefaultFlights", "defaultFlights", "Lcom/expedia/bookings/data/flights/FlightLeg;", "flightLegList", "getFlightLegList", "setFlightLegList", "(Ljava/util/List;)V", "Lcom/expedia/bookings/data/packages/PackageHotelFilterOptions;", "Lcom/expedia/bookings/data/packages/PackageHotelFilterOptions;", "getFilterOptions", "()Lcom/expedia/bookings/data/packages/PackageHotelFilterOptions;", "setFilterOptions", "(Lcom/expedia/bookings/data/packages/PackageHotelFilterOptions;)V", "pageIndex", "I", "getPageIndex", "setPageIndex", "(I)V", "pageSize", "getPageSize", "setPageSize", "Lcom/expedia/bookings/data/packages/PackageSelectedOfferInfo;", "getLatestSelectedOfferInfo", "()Lcom/expedia/bookings/data/packages/PackageSelectedOfferInfo;", "setLatestSelectedOfferInfo", "(Lcom/expedia/bookings/data/packages/PackageSelectedOfferInfo;)V", "getUpsellPiid", "setUpsellPiid", "Ljava/math/BigDecimal;", "getUpsellTotalPrice", "()Ljava/math/BigDecimal;", "setUpsellTotalPrice", "(Ljava/math/BigDecimal;)V", "getFareFamilyCode", "setFareFamilyCode", "Ljava/lang/Integer;", "getDriverAge", "()Ljava/lang/Integer;", "setDriverAge", "(Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "getDriverCheckboxEnabled", "()Ljava/lang/Boolean;", "setDriverCheckboxEnabled", "(Ljava/lang/Boolean;)V", "setHotelPartialDatesEnabled", "getFreeCancel", "setFreeCancel", "getGuests", "guests", "getOriginId", "originId", "getDestinationId", "destinationId", "getChildAges", "childAges", "getDestinationIdForHotelSearch", "destinationIdForHotelSearch", "getAdultsQueryParam", "adultsQueryParam", "getInfantsInSeats", "infantsInSeats", "Companion", "PackageType", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public class PackageSearchParams extends AbstractFlightSearchParams {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(PackageSearchParams.class, "currentFlights", "getCurrentFlights()[Ljava/lang/String;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(PackageSearchParams.class, "defaultFlights", "getDefaultFlights()[Ljava/lang/String;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Set<String> hotelResultsPackageTypes = C41081x.m123634j("FLIGHT_HOTEL", PackageType.FLIGHT_HOTEL.getPackageIdentifier(), WebViewConstants.HOTEL_CAR, PackageType.HOTEL_CAR.getPackageIdentifier(), WebViewConstants.FLIGHT_HOTEL_CAR, PackageType.FLIGHT_HOTEL_CAR.getPackageIdentifier());

    /* renamed from: currentFlights$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty currentFlights;

    /* renamed from: defaultFlights$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty defaultFlights;
    private Integer driverAge;
    private Boolean driverCheckboxEnabled;
    private String fareFamilyCode;
    private ShoppingSearchCriteriaInput filterCriteria;
    private PackageHotelFilterOptions filterOptions;
    private final String flightCabinClass;
    private List<? extends FlightLeg> flightLegList;
    private Boolean freeCancel;
    private final List<String> hotelBrand;
    private final LocalDate hotelCheckInDate;
    private final LocalDate hotelCheckOutDate;
    private final boolean isCrossSellParam;
    private boolean isFromDeepLink;
    private Boolean isHotelPartialDatesEnabled;
    private final boolean isSearchPossibleFromDeepLink;

    @NotNull
    private PackageSelectedOfferInfo latestSelectedOfferInfo;
    private final String misID;

    @NotNull
    private final Map<Integer, Integer> multiRoomAdults;

    @NotNull
    private final Map<Integer, List<Integer>> multiRoomChildren;

    @NotNull
    private final PackageType packageType;
    private int pageIndex;
    private int pageSize;
    private String pageType;
    private String selectedLegId;
    private String upsellPiid;
    private BigDecimal upsellTotalPrice;

    /* compiled from: PackageSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\bH\u0016J\u0006\u0010'\u001a\u00020\bJ\u0006\u0010(\u001a\u00020\bJ\u0006\u0010\"\u001a\u00020\bJ\b\u0010)\u001a\u00020\bH\u0016J\b\u0010*\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\rJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\bJ\u000e\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\bJ\u000e\u0010,\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\bJ\u0015\u0010-\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u001d\u001a\u00020\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001eJ \u0010\u001f\u001a\u00020\u00002\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00110\u001eJ\u0014\u0010\u0010\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0016\u00100\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003J\u000e\u00101\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\bJ\u001a\u00102\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u001b2\b\u00104\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010!\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\bJ\b\u00105\u001a\u000206H\u0002J\u0006\u00107\u001a\u00020\bJ\u0006\u00108\u001a\u00020\bJ\u0006\u00109\u001a\u00020\bJ\b\u0010:\u001a\u00020\bH\u0002J\u0006\u0010;\u001a\u00020\bJ\u0006\u0010<\u001a\u00020\bJ\u0006\u0010=\u001a\u00020%R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0012\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0016j\b\u0012\u0004\u0012\u00020\r`\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00110\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageSearchParams$Builder;", "Lcom/expedia/bookings/data/AbstractFlightSearchParams$Builder;", "maxStay", "", "maxRange", "<init>", "(II)V", "driverCheckboxEnabled", "", "Ljava/lang/Boolean;", "driverAge", "Ljava/lang/Integer;", "flightCabinClass", "", "packageType", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "starRatings", "", "vipOnly", "userSort", "Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "pageIndex", "pageSize", "hotelCheckInDate", "Lorg/joda/time/LocalDate;", "hotelCheckOutDate", "multiRoomAdults", "", "multiRoomChildren", "isHotelPartialDatesEnabled", "isCrossSellParam", "isFromDeepLink", "isSearchPossibleFromDeepLink", "build", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "areRequiredParamsFilled", "hasPartialDatesIfRequired", "isDriverCheckboxEnabled", "hasValidDateDuration", "isOriginSameAsDestination", "cabinClass", "setDriverCheckboxEnabled", "setDriverAge", "(Ljava/lang/Integer;)Lcom/expedia/bookings/data/packages/PackageSearchParams$Builder;", "setPackageType", "paging", "setHotelPartialDatesEnabled", "hotelPartialStayDates", "checkInDate", "checkOutDate", "buildFilterOptions", "Lcom/expedia/bookings/data/packages/PackageHotelFilterOptions;", "areRequiredParamsFilledForPackageFHC", "areRequiredParamsFilledForPackageFC", "areRequiredParamsFilledForPackageHC", "hasValidDriverAge", "hasValidAgeRange", "hasDriverAge", "getCurrentParamsForTabSwitch", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder extends AbstractFlightSearchParams.Builder {

        @NotNull
        private HashSet<String> amenities;
        private Integer driverAge;
        private Boolean driverCheckboxEnabled;
        private String flightCabinClass;
        private LocalDate hotelCheckInDate;
        private LocalDate hotelCheckOutDate;
        private boolean isCrossSellParam;
        private boolean isFromDeepLink;
        private boolean isHotelPartialDatesEnabled;
        private boolean isSearchPossibleFromDeepLink;

        @NotNull
        private Map<Integer, Integer> multiRoomAdults;

        @NotNull
        private Map<Integer, ? extends List<Integer>> multiRoomChildren;

        @NotNull
        private PackageType packageType;
        private int pageIndex;
        private int pageSize;

        @NotNull
        private List<Integer> starRatings;
        private BaseHotelFilterOptions.SortType userSort;
        private boolean vipOnly;

        public Builder(int i14, int i15) {
            super(i14, i15);
            this.driverCheckboxEnabled = Boolean.TRUE;
            this.packageType = PackageType.FLIGHT_HOTEL;
            this.starRatings = C41063f.m123527n();
            this.amenities = new HashSet<>();
            this.pageSize = 200;
            this.multiRoomAdults = C41077t.m123590j();
            this.multiRoomChildren = C41077t.m123590j();
            this.isSearchPossibleFromDeepLink = true;
        }

        private final PackageHotelFilterOptions buildFilterOptions() {
            PackageHotelFilterOptions packageHotelFilterOptions = new PackageHotelFilterOptions();
            packageHotelFilterOptions.setFilterStarRatings(this.starRatings);
            packageHotelFilterOptions.setFilterVipOnly(this.vipOnly);
            packageHotelFilterOptions.setUserSort(this.userSort);
            packageHotelFilterOptions.setAmenities(this.amenities);
            return packageHotelFilterOptions;
        }

        private final boolean hasValidDriverAge() {
            if (Intrinsics.m123810e(this.driverCheckboxEnabled, Boolean.TRUE)) {
                return true;
            }
            return Intrinsics.m123810e(this.driverCheckboxEnabled, Boolean.FALSE) && hasDriverAge() && hasValidAgeRange();
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean areRequiredParamsFilled() {
            return hasOriginAndDestination() && hasStartAndEndDates() && hasPartialDatesIfRequired();
        }

        public final boolean areRequiredParamsFilledForPackageFC() {
            return hasOriginAndDestination() && hasStartAndEndDates() && hasValidDriverAge();
        }

        public final boolean areRequiredParamsFilledForPackageFHC() {
            return hasOriginAndDestination() && hasStartAndEndDates() && hasPartialDatesIfRequired() && hasValidDriverAge();
        }

        public final boolean areRequiredParamsFilledForPackageHC() {
            return hasDestinationLocation() && hasStartAndEndDates() && hasValidDriverAge();
        }

        @NotNull
        public final Builder flightCabinClass(String cabinClass) {
            this.flightCabinClass = cabinClass;
            return this;
        }

        @NotNull
        public final PackageSearchParams getCurrentParamsForTabSwitch() {
            SuggestionV4 originLocation = getOriginLocation();
            SuggestionV4 destinationLocation = getDestinationLocation();
            LocalDate startDate = getStartDate();
            if (startDate == null) {
                startDate = LocalDate.now();
            }
            LocalDate localDate = startDate;
            LocalDate endDate = getEndDate();
            boolean z14 = this.isHotelPartialDatesEnabled;
            LocalDate localDate2 = z14 ? this.hotelCheckInDate : null;
            LocalDate localDate3 = z14 ? this.hotelCheckOutDate : null;
            Intrinsics.m123812g(localDate);
            PackageSearchParams packageSearchParams = new PackageSearchParams(originLocation, destinationLocation, localDate, endDate, getAdults(), getChildren(), getInfantSeatingInLap(), this.isFromDeepLink, this.isSearchPossibleFromDeepLink, localDate2, localDate3, this.flightCabinClass, this.multiRoomAdults, this.multiRoomChildren, this.isCrossSellParam, this.packageType, null, null, null, 458752, null);
            packageSearchParams.setFilterOptions(buildFilterOptions());
            packageSearchParams.setPageIndex(this.pageIndex);
            packageSearchParams.setPageSize(this.pageSize);
            packageSearchParams.setDriverCheckboxEnabled(this.driverCheckboxEnabled);
            packageSearchParams.setDriverAge(this.driverAge);
            packageSearchParams.setHotelPartialDatesEnabled(Boolean.valueOf(this.isHotelPartialDatesEnabled));
            return packageSearchParams;
        }

        public final boolean hasDriverAge() {
            return this.driverAge != null;
        }

        public final boolean hasPartialDatesIfRequired() {
            if (this.isHotelPartialDatesEnabled) {
                return (this.hotelCheckInDate == null || this.hotelCheckOutDate == null) ? false : true;
            }
            return true;
        }

        public final boolean hasValidAgeRange() {
            int iIntValue;
            Boolean bool = this.driverCheckboxEnabled;
            if (bool == null) {
                return false;
            }
            if (bool.booleanValue()) {
                return true;
            }
            Integer num = this.driverAge;
            return num != null && 18 <= (iIntValue = num.intValue()) && iIntValue < 100;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean hasValidDateDuration() {
            return Days.daysBetween(getStartDate(), getEndDate()).getDays() <= getMaxStay();
        }

        @NotNull
        public final Builder hotelPartialStayDates(LocalDate checkInDate, LocalDate checkOutDate) {
            this.hotelCheckInDate = checkInDate;
            this.hotelCheckOutDate = checkOutDate;
            return this;
        }

        @NotNull
        public final Builder isCrossSellParam(boolean isCrossSellParam) {
            this.isCrossSellParam = isCrossSellParam;
            return this;
        }

        public final boolean isDriverCheckboxEnabled() {
            return Intrinsics.m123810e(this.driverCheckboxEnabled, Boolean.TRUE);
        }

        /* renamed from: isFromDeepLink, reason: from getter */
        public final boolean getIsFromDeepLink() {
            return this.isFromDeepLink;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x004f A[PHI: r0 r3
  0x004f: PHI (r0v10 java.lang.String) = (r0v5 java.lang.String), (r0v14 java.lang.String) binds: [B:55:0x0074, B:36:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x004f: PHI (r3v6 java.lang.String) = (r3v4 java.lang.String), (r3v10 java.lang.String) binds: [B:55:0x0074, B:36:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0051  */
        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean isOriginSameAsDestination() {
            /*
                r3 = this;
                com.expedia.bookings.data.SuggestionV4 r0 = r3.getOriginLocation()
                r1 = 0
                if (r0 == 0) goto L12
                com.expedia.bookings.data.SuggestionV4$HierarchyInfo r0 = r0.hierarchyInfo
                if (r0 == 0) goto L12
                com.expedia.bookings.data.SuggestionV4$Airport r0 = r0.airport
                if (r0 == 0) goto L12
                java.lang.String r0 = r0.multicity
                goto L13
            L12:
                r0 = r1
            L13:
                java.lang.String r2 = ""
                if (r0 == 0) goto L51
                com.expedia.bookings.data.SuggestionV4 r0 = r3.getDestinationLocation()
                if (r0 == 0) goto L27
                com.expedia.bookings.data.SuggestionV4$HierarchyInfo r0 = r0.hierarchyInfo
                if (r0 == 0) goto L27
                com.expedia.bookings.data.SuggestionV4$Airport r0 = r0.airport
                if (r0 == 0) goto L27
                java.lang.String r1 = r0.multicity
            L27:
                if (r1 == 0) goto L51
                com.expedia.bookings.data.SuggestionV4 r0 = r3.getOriginLocation()
                if (r0 == 0) goto L3b
                com.expedia.bookings.data.SuggestionV4$HierarchyInfo r0 = r0.hierarchyInfo
                if (r0 == 0) goto L3b
                com.expedia.bookings.data.SuggestionV4$Airport r0 = r0.airport
                if (r0 == 0) goto L3b
                java.lang.String r0 = r0.multicity
                if (r0 != 0) goto L3c
            L3b:
                r0 = r2
            L3c:
                com.expedia.bookings.data.SuggestionV4 r3 = r3.getDestinationLocation()
                if (r3 == 0) goto L76
                com.expedia.bookings.data.SuggestionV4$HierarchyInfo r3 = r3.hierarchyInfo
                if (r3 == 0) goto L76
                com.expedia.bookings.data.SuggestionV4$Airport r3 = r3.airport
                if (r3 == 0) goto L76
                java.lang.String r3 = r3.multicity
                if (r3 != 0) goto L4f
                goto L76
            L4f:
                r2 = r3
                goto L76
            L51:
                com.expedia.bookings.data.SuggestionV4 r0 = r3.getOriginLocation()
                if (r0 == 0) goto L63
                com.expedia.bookings.data.SuggestionV4$HierarchyInfo r0 = r0.hierarchyInfo
                if (r0 == 0) goto L63
                com.expedia.bookings.data.SuggestionV4$Airport r0 = r0.airport
                if (r0 == 0) goto L63
                java.lang.String r0 = r0.airportCode
                if (r0 != 0) goto L64
            L63:
                r0 = r2
            L64:
                com.expedia.bookings.data.SuggestionV4 r3 = r3.getDestinationLocation()
                if (r3 == 0) goto L76
                com.expedia.bookings.data.SuggestionV4$HierarchyInfo r3 = r3.hierarchyInfo
                if (r3 == 0) goto L76
                com.expedia.bookings.data.SuggestionV4$Airport r3 = r3.airport
                if (r3 == 0) goto L76
                java.lang.String r3 = r3.airportCode
                if (r3 != 0) goto L4f
            L76:
                boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r2)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.packages.PackageSearchParams.Builder.isOriginSameAsDestination():boolean");
        }

        @NotNull
        public final Builder isSearchPossibleFromDeepLink(boolean isSearchPossibleFromDeepLink) {
            this.isSearchPossibleFromDeepLink = isSearchPossibleFromDeepLink;
            return this;
        }

        @NotNull
        public final Builder multiRoomAdults(@NotNull Map<Integer, Integer> multiRoomAdults) {
            Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
            this.multiRoomAdults = multiRoomAdults;
            return this;
        }

        @NotNull
        public final Builder multiRoomChildren(@NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren) {
            Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
            this.multiRoomChildren = multiRoomChildren;
            return this;
        }

        @NotNull
        public final Builder paging(int pageIndex, int pageSize) {
            this.pageIndex = pageIndex;
            this.pageSize = pageSize;
            return this;
        }

        @NotNull
        public final Builder setDriverAge(Integer driverAge) {
            this.driverAge = driverAge;
            return this;
        }

        @NotNull
        public final Builder setDriverCheckboxEnabled(boolean isDriverCheckboxEnabled) {
            this.driverCheckboxEnabled = Boolean.valueOf(isDriverCheckboxEnabled);
            return this;
        }

        @NotNull
        public final Builder setHotelPartialDatesEnabled(boolean isHotelPartialDatesEnabled) {
            this.isHotelPartialDatesEnabled = isHotelPartialDatesEnabled;
            return this;
        }

        @NotNull
        public final Builder setPackageType(@NotNull PackageType packageType) {
            Intrinsics.checkNotNullParameter(packageType, "packageType");
            this.packageType = packageType;
            return this;
        }

        @NotNull
        public final Builder starRatings(@NotNull List<Integer> starRatings) {
            Intrinsics.checkNotNullParameter(starRatings, "starRatings");
            this.starRatings = starRatings;
            return this;
        }

        @NotNull
        public final Builder userSort(BaseHotelFilterOptions.SortType userSort) {
            this.userSort = userSort;
            return this;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        @NotNull
        public PackageSearchParams build() {
            LocalDate localDate;
            SuggestionV4 suggestionV4;
            if (this.packageType != PackageType.HOTEL_CAR) {
                SuggestionV4 originLocation = getOriginLocation();
                if (originLocation == null) {
                    throw new IllegalArgumentException();
                }
                suggestionV4 = originLocation;
                localDate = null;
            } else {
                localDate = null;
                suggestionV4 = null;
            }
            SuggestionV4 destinationLocation = getDestinationLocation();
            if (destinationLocation == null) {
                throw new IllegalArgumentException();
            }
            LocalDate startDate = getStartDate();
            if (startDate == null) {
                throw new IllegalArgumentException();
            }
            LocalDate endDate = getEndDate();
            if (endDate == null) {
                throw new IllegalArgumentException();
            }
            boolean z14 = this.isHotelPartialDatesEnabled;
            LocalDate localDate2 = z14 ? this.hotelCheckInDate : localDate;
            if (z14) {
                localDate = this.hotelCheckOutDate;
            }
            PackageSearchParams packageSearchParams = new PackageSearchParams(suggestionV4, destinationLocation, startDate, endDate, getAdults(), getChildren(), getInfantSeatingInLap(), this.isFromDeepLink, this.isSearchPossibleFromDeepLink, localDate2, localDate, this.flightCabinClass, this.multiRoomAdults, this.multiRoomChildren, this.isCrossSellParam, this.packageType, null, null, null, 458752, null);
            packageSearchParams.setFilterOptions(buildFilterOptions());
            packageSearchParams.setPageIndex(this.pageIndex);
            packageSearchParams.setPageSize(this.pageSize);
            packageSearchParams.setDriverCheckboxEnabled(this.driverCheckboxEnabled);
            packageSearchParams.setHotelPartialDatesEnabled(Boolean.valueOf(this.isHotelPartialDatesEnabled));
            packageSearchParams.setDriverAge(this.driverAge);
            return packageSearchParams;
        }

        @NotNull
        public final Builder isFromDeepLink(boolean isFromDeepLink) {
            this.isFromDeepLink = isFromDeepLink;
            return this;
        }
    }

    /* compiled from: PackageSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageSearchParams$Companion;", "", "<init>", "()V", "hotelResultsPackageTypes", "", "", "getHotelResultsPackageTypes", "()Ljava/util/Set;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Set<String> getHotelResultsPackageTypes() {
            return PackageSearchParams.hotelResultsPackageTypes;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PackageSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "", "<init>", "(Ljava/lang/String;I)V", "FLIGHT_HOTEL", WebViewConstants.FLIGHT_CAR, WebViewConstants.HOTEL_CAR, WebViewConstants.FLIGHT_HOTEL_CAR, "getPackageIdentifier", "", "containsHotel", "", "containsCar", "containsFlight", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PackageType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PackageType[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final PackageType FLIGHT_HOTEL = new PackageType("FLIGHT_HOTEL", 0);
        public static final PackageType FLIGHT_CAR = new PackageType(WebViewConstants.FLIGHT_CAR, 1);
        public static final PackageType HOTEL_CAR = new PackageType(WebViewConstants.HOTEL_CAR, 2);
        public static final PackageType FLIGHT_HOTEL_CAR = new PackageType(WebViewConstants.FLIGHT_HOTEL_CAR, 3);

        /* compiled from: PackageSearchParams.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType$Companion;", "", "<init>", "()V", "getPackageTypeByIdentifier", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final PackageType getPackageTypeByIdentifier(@NotNull String identifier) {
                Intrinsics.checkNotNullParameter(identifier, "identifier");
                int iHashCode = identifier.hashCode();
                if (iHashCode != 2237) {
                    if (iHashCode != 2242) {
                        if (iHashCode != 2299) {
                            if (iHashCode == 69569 && identifier.equals("FHC")) {
                                return PackageType.FLIGHT_HOTEL_CAR;
                            }
                        } else if (identifier.equals(PackagesConstants.UDP_PAGE_ID)) {
                            return PackageType.HOTEL_CAR;
                        }
                    } else if (identifier.equals("FH")) {
                        return PackageType.FLIGHT_HOTEL;
                    }
                } else if (identifier.equals("FC")) {
                    return PackageType.FLIGHT_CAR;
                }
                return PackageType.FLIGHT_HOTEL;
            }

            private Companion() {
            }
        }

        /* compiled from: PackageSearchParams.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PackageType.values().length];
                try {
                    iArr[PackageType.FLIGHT_CAR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PackageType.FLIGHT_HOTEL_CAR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PackageType.HOTEL_CAR.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ PackageType[] $values() {
            return new PackageType[]{FLIGHT_HOTEL, FLIGHT_CAR, HOTEL_CAR, FLIGHT_HOTEL_CAR};
        }

        static {
            PackageType[] packageTypeArr$values = $values();
            $VALUES = packageTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(packageTypeArr$values);
            INSTANCE = new Companion(null);
        }

        private PackageType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<PackageType> getEntries() {
            return $ENTRIES;
        }

        public static PackageType valueOf(String str) {
            return (PackageType) Enum.valueOf(PackageType.class, str);
        }

        public static PackageType[] values() {
            return (PackageType[]) $VALUES.clone();
        }

        public final boolean containsCar() {
            return this == FLIGHT_CAR || this == FLIGHT_HOTEL_CAR || this == HOTEL_CAR;
        }

        public final boolean containsFlight() {
            return this == FLIGHT_HOTEL || this == FLIGHT_CAR || this == FLIGHT_HOTEL_CAR;
        }

        public final boolean containsHotel() {
            return this == FLIGHT_HOTEL || this == HOTEL_CAR || this == FLIGHT_HOTEL_CAR;
        }

        @NotNull
        public final String getPackageIdentifier() {
            int i14 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            return i14 != 1 ? i14 != 2 ? i14 != 3 ? "FH" : PackagesConstants.UDP_PAGE_ID : "FHC" : "FC";
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PackageSearchParams(com.expedia.bookings.data.SuggestionV4 r24, com.expedia.bookings.data.SuggestionV4 r25, org.joda.time.LocalDate r26, org.joda.time.LocalDate r27, int r28, java.util.List r29, boolean r30, boolean r31, boolean r32, org.joda.time.LocalDate r33, org.joda.time.LocalDate r34, java.lang.String r35, java.util.Map r36, java.util.Map r37, boolean r38, com.expedia.bookings.data.packages.PackageSearchParams.PackageType r39, md0.ShoppingSearchCriteriaInput r40, java.lang.String r41, java.util.List r42, int r43, kotlin.jvm.internal.DefaultConstructorMarker r44) {
        /*
            r23 = this;
            r0 = r43
            r1 = r0 & 128(0x80, float:1.794E-43)
            r2 = 0
            if (r1 == 0) goto L9
            r11 = r2
            goto Lb
        L9:
            r11 = r31
        Lb:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L12
            r1 = 1
            r12 = r1
            goto L14
        L12:
            r12 = r32
        L14:
            r1 = r0 & 512(0x200, float:7.175E-43)
            r3 = 0
            if (r1 == 0) goto L1b
            r13 = r3
            goto L1d
        L1b:
            r13 = r33
        L1d:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L23
            r14 = r3
            goto L25
        L23:
            r14 = r34
        L25:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L2b
            r15 = r3
            goto L2d
        L2b:
            r15 = r35
        L2d:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L38
            java.util.Map r1 = kotlin.collections.C41077t.m123590j()
            r16 = r1
            goto L3a
        L38:
            r16 = r36
        L3a:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L45
            java.util.Map r1 = kotlin.collections.C41077t.m123590j()
            r17 = r1
            goto L47
        L45:
            r17 = r37
        L47:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L4e
            r18 = r2
            goto L50
        L4e:
            r18 = r38
        L50:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L5b
            com.expedia.bookings.data.packages.PackageSearchParams$PackageType r1 = com.expedia.bookings.data.packages.PackageSearchParams.PackageType.FLIGHT_HOTEL
            r19 = r1
            goto L5d
        L5b:
            r19 = r39
        L5d:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L65
            r20 = r3
            goto L67
        L65:
            r20 = r40
        L67:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L6f
            r21 = r3
            goto L71
        L6f:
            r21 = r41
        L71:
            r1 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L89
            r22 = r3
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r10 = r30
            r3 = r23
            goto L9b
        L89:
            r22 = r42
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r10 = r30
        L9b:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.packages.PackageSearchParams.<init>(com.expedia.bookings.data.SuggestionV4, com.expedia.bookings.data.SuggestionV4, org.joda.time.LocalDate, org.joda.time.LocalDate, int, java.util.List, boolean, boolean, boolean, org.joda.time.LocalDate, org.joda.time.LocalDate, java.lang.String, java.util.Map, java.util.Map, boolean, com.expedia.bookings.data.packages.PackageSearchParams$PackageType, md0.ge3, java.lang.String, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private final HotelSearchParams.Builder addPackageFilterParams(HotelSearchParams.Builder builder, BaseHotelFilterOptions filterOptions) {
        if (filterOptions != null) {
            if (filterOptions.isEmpty()) {
                filterOptions = null;
            }
            if (filterOptions != null) {
                BaseHotelFilterOptions.SortType userSort = filterOptions.getUserSort();
                if (userSort != null) {
                    builder.userSortDeeplink(userSort);
                }
                builder.vipOnlyDeeplink(filterOptions.getFilterVipOnly());
                builder.starRatingsDeeplink(filterOptions.getFilterStarRatings());
                builder.amenitiesDeeplink(filterOptions.getAmenities());
            }
        }
        return builder;
    }

    public static /* synthetic */ PackageSearchParams copy$default(PackageSearchParams packageSearchParams, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, LocalDate localDate, LocalDate localDate2, int i14, List list, boolean z14, boolean z15, boolean z16, LocalDate localDate3, LocalDate localDate4, String str, Map map, Map map2, boolean z17, PackageType packageType, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, String str2, boolean z18, boolean z19, Integer num, PackageSelectedOfferInfo packageSelectedOfferInfo, String str3, BigDecimal bigDecimal, String str4, Boolean bool, int i15, Object obj) {
        LocalDate startDate;
        boolean z24;
        boolean zM123810e;
        boolean z25;
        boolean zM123810e2;
        Boolean bool2;
        String str5;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        SuggestionV4 origin = (i15 & 1) != 0 ? packageSearchParams.getOrigin() : suggestionV4;
        SuggestionV4 destination = (i15 & 2) != 0 ? packageSearchParams.getDestination() : suggestionV42;
        if ((i15 & 4) != 0) {
            startDate = packageSearchParams.getStartDate();
            if (startDate == null) {
                startDate = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(startDate, "now(...)");
            }
        } else {
            startDate = localDate;
        }
        LocalDate endDate = (i15 & 8) != 0 ? packageSearchParams.getEndDate() : localDate2;
        int adults = (i15 & 16) != 0 ? packageSearchParams.getAdults() : i14;
        List children = (i15 & 32) != 0 ? packageSearchParams.getChildren() : list;
        boolean infantSeatingInLap = (i15 & 64) != 0 ? packageSearchParams.getInfantSeatingInLap() : z14;
        boolean z26 = (i15 & 128) != 0 ? packageSearchParams.isFromDeepLink : z15;
        boolean z27 = (i15 & 256) != 0 ? packageSearchParams.isSearchPossibleFromDeepLink : z16;
        LocalDate localDate5 = (i15 & 512) != 0 ? packageSearchParams.hotelCheckInDate : localDate3;
        LocalDate localDate6 = (i15 & 1024) != 0 ? packageSearchParams.hotelCheckOutDate : localDate4;
        String str6 = (i15 & 2048) != 0 ? packageSearchParams.flightCabinClass : str;
        Map map3 = (i15 & 4096) != 0 ? packageSearchParams.multiRoomAdults : map;
        Map map4 = (i15 & Segment.SIZE) != 0 ? packageSearchParams.multiRoomChildren : map2;
        SuggestionV4 suggestionV43 = origin;
        boolean z28 = (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? packageSearchParams.isCrossSellParam : z17;
        PackageType packageType2 = (i15 & 32768) != 0 ? packageSearchParams.packageType : packageType;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = (i15 & 65536) != 0 ? packageSearchParams.filterCriteria : shoppingSearchCriteriaInput;
        String str7 = (i15 & 131072) != 0 ? packageSearchParams.misID : str2;
        if ((i15 & 262144) != 0) {
            z24 = z28;
            zM123810e = Intrinsics.m123810e(packageSearchParams.isHotelPartialDatesEnabled, Boolean.TRUE);
        } else {
            z24 = z28;
            zM123810e = z18;
        }
        if ((i15 & 524288) != 0) {
            z25 = zM123810e;
            zM123810e2 = Intrinsics.m123810e(packageSearchParams.driverCheckboxEnabled, Boolean.TRUE);
        } else {
            z25 = zM123810e;
            zM123810e2 = z19;
        }
        Integer num2 = (i15 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? packageSearchParams.driverAge : num;
        boolean z29 = zM123810e2;
        PackageSelectedOfferInfo packageSelectedOfferInfo2 = (i15 & 2097152) != 0 ? packageSearchParams.latestSelectedOfferInfo : packageSelectedOfferInfo;
        String str8 = (i15 & 4194304) != 0 ? packageSearchParams.upsellPiid : str3;
        BigDecimal bigDecimal2 = (i15 & 8388608) != 0 ? packageSearchParams.upsellTotalPrice : bigDecimal;
        String str9 = (i15 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? packageSearchParams.fareFamilyCode : str4;
        if ((i15 & 33554432) != 0) {
            str5 = str9;
            bool2 = packageSearchParams.freeCancel;
        } else {
            bool2 = bool;
            str5 = str9;
        }
        return packageSearchParams.copy(suggestionV43, destination, startDate, endDate, adults, children, infantSeatingInLap, z26, z27, localDate5, localDate6, str6, map3, map4, z24, packageType2, shoppingSearchCriteriaInput2, str7, z25, z29, num2, packageSelectedOfferInfo2, str8, bigDecimal2, str5, bool2);
    }

    private final Triple<List<Integer>, List<Integer>, List<Integer>> getChildrenGroups() {
        List<Integer> children;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (isMultiRoomSearch()) {
            Map<Integer, List<Integer>> map = this.multiRoomChildren;
            children = new ArrayList<>();
            Iterator<Map.Entry<Integer, List<Integer>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                C41068k.m123544E(children, it.next().getValue());
            }
        } else {
            children = getChildren();
        }
        Iterator<T> it4 = children.iterator();
        while (it4.hasNext()) {
            int iIntValue = ((Number) it4.next()).intValue();
            if (iIntValue < 2) {
                arrayList3.add(Integer.valueOf(iIntValue));
            } else if (iIntValue < 12) {
                arrayList2.add(Integer.valueOf(iIntValue));
            } else {
                arrayList.add(Integer.valueOf(iIntValue));
            }
        }
        return new Triple<>(arrayList3, arrayList2, arrayList);
    }

    private final String getChildrenStringForMultipleRooms() {
        if (this.multiRoomChildren.isEmpty()) {
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        for (int i14 = 1; i14 < 4; i14++) {
            List<Integer> list = this.multiRoomChildren.get(Integer.valueOf(i14));
            if (list != null && !list.isEmpty()) {
                sb4.append(CollectionsKt.m123302E0(list, ",", null, null, 0, null, null, 62, null));
            }
            if (i14 != 3) {
                sb4.append("_");
            }
        }
        return sb4.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getRoomInput$lambda$23(PackageSearchParams packageSearchParams, List list, Integer room, Integer adults) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(adults, "adults");
        ArrayList arrayList = new ArrayList();
        List<Integer> list2 = packageSearchParams.multiRoomChildren.get(room);
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new ChildInput(((Number) it.next()).intValue()));
            }
        }
        list.add(new RoomInput(adults.intValue(), AbstractC46506w0.INSTANCE.m146519c(arrayList)));
        return Unit.f159932a;
    }

    public final boolean areFlightSearchParamsValid(SuggestionV4 originData, SuggestionV4 destinationData, LocalDate startDate, LocalDate endDate) {
        return (originData == null || destinationData == null || startDate == null || endDate == null) ? false : true;
    }

    public final FlightSearchParams convertToFlightSearchParams() {
        int adults;
        List<Integer> children;
        if (isMultiRoomSearch()) {
            Map<Integer, Integer> map = this.multiRoomAdults;
            ArrayList arrayList = new ArrayList(map.size());
            Iterator<Map.Entry<Integer, Integer>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getValue().intValue()));
            }
            adults = CollectionsKt.m123334h1(arrayList);
        } else {
            adults = getAdults();
        }
        int i14 = adults;
        if (isMultiRoomSearch()) {
            Map<Integer, List<Integer>> map2 = this.multiRoomChildren;
            children = new ArrayList<>();
            Iterator<Map.Entry<Integer, List<Integer>>> it4 = map2.entrySet().iterator();
            while (it4.hasNext()) {
                C41068k.m123544E(children, it4.next().getValue());
            }
        } else {
            children = getChildren();
        }
        List<Integer> list = children;
        if (getOrigin() == null || getDestination() == null || getStartDate() == null) {
            return null;
        }
        return new FlightSearchParams(getOrigin(), getDestination(), getStartDate(), getEndDate(), i14, list, getInfantSeatingInLap(), this.flightCabinClass, null, null, null, null, null, getEndDate() != null ? FlightSearchParams.TripType.RETURN : FlightSearchParams.TripType.ONE_WAY);
    }

    @NotNull
    public final HotelSearchParams convertToHotelSearchParams(int maxStay, int maxRange) {
        int adults;
        List<Integer> children;
        if (isMultiRoomSearch()) {
            Map<Integer, Integer> map = this.multiRoomAdults;
            ArrayList arrayList = new ArrayList(map.size());
            Iterator<Map.Entry<Integer, Integer>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getValue().intValue()));
            }
            adults = CollectionsKt.m123334h1(arrayList);
        } else {
            adults = getAdults();
        }
        if (isMultiRoomSearch()) {
            Map<Integer, List<Integer>> map2 = this.multiRoomChildren;
            children = new ArrayList<>();
            Iterator<Map.Entry<Integer, List<Integer>>> it4 = map2.entrySet().iterator();
            while (it4.hasNext()) {
                C41068k.m123544E(children, it4.next().getValue());
            }
        } else {
            children = getChildren();
        }
        HotelSearchParams.Builder builderMultiRoomChildren = new HotelSearchParams.Builder(maxStay, maxRange).destination(getDestination()).multiRoomAdults(this.multiRoomAdults).multiRoomChildren(this.multiRoomChildren);
        LocalDate startDate = this.hotelCheckInDate;
        if (startDate == null) {
            startDate = getStartDate();
        }
        BaseSearchParams.Builder builderStartDate = builderMultiRoomChildren.startDate(startDate);
        LocalDate endDate = this.hotelCheckOutDate;
        if (endDate == null) {
            endDate = getEndDate();
        }
        BaseSearchParams.Builder builderChildren = builderStartDate.endDate(endDate).adults(adults).children(children);
        Intrinsics.m123813h(builderChildren, "null cannot be cast to non-null type com.expedia.bookings.data.hotels.HotelSearchParams.Builder");
        HotelSearchParams.Builder builder = (HotelSearchParams.Builder) builderChildren;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.filterCriteria;
        if (shoppingSearchCriteriaInput != null) {
            builder.filterCriteria(shoppingSearchCriteriaInput);
        }
        List<String> list = this.hotelBrand;
        if (list != null) {
            builder.hotelBrand(list);
        }
        return addPackageFilterParams(builder, this.filterOptions).forPackage(true).build();
    }

    @NotNull
    public final HotelSearchParams convertToHotelSearchParamsLegacy(int maxStay, int maxRange) {
        int adults;
        List<Integer> children;
        if (isMultiRoomSearch()) {
            Map<Integer, Integer> map = this.multiRoomAdults;
            ArrayList arrayList = new ArrayList(map.size());
            Iterator<Map.Entry<Integer, Integer>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getValue().intValue()));
            }
            adults = CollectionsKt.m123334h1(arrayList);
        } else {
            adults = getAdults();
        }
        if (isMultiRoomSearch()) {
            Map<Integer, List<Integer>> map2 = this.multiRoomChildren;
            children = new ArrayList<>();
            Iterator<Map.Entry<Integer, List<Integer>>> it4 = map2.entrySet().iterator();
            while (it4.hasNext()) {
                C41068k.m123544E(children, it4.next().getValue());
            }
        } else {
            children = getChildren();
        }
        HotelSearchParams.Builder builderDestination = new HotelSearchParams.Builder(maxStay, maxRange).destination(getDestination());
        LocalDate startDate = this.hotelCheckInDate;
        if (startDate == null) {
            startDate = getStartDate();
        }
        BaseSearchParams.Builder builderStartDate = builderDestination.startDate(startDate);
        LocalDate endDate = this.hotelCheckOutDate;
        if (endDate == null) {
            endDate = getEndDate();
        }
        BaseSearchParams.Builder builderChildren = builderStartDate.endDate(endDate).adults(adults).children(children);
        Intrinsics.m123813h(builderChildren, "null cannot be cast to non-null type com.expedia.bookings.data.hotels.HotelSearchParams.Builder");
        return addPackageFilterParams((HotelSearchParams.Builder) builderChildren, this.filterOptions).forPackage(true).build();
    }

    @NotNull
    public final PackageSearchParams copy(SuggestionV4 origin, SuggestionV4 destination, @NotNull LocalDate startDate, LocalDate endDate, int adults, @NotNull List<Integer> children, boolean infantSeatingInLap, boolean isFromDeepLink, boolean isSearchPossibleFromDeepLink, LocalDate hotelCheckInDate, LocalDate hotelCheckOutDate, String flightCabinClass, @NotNull Map<Integer, Integer> multiRoomAdults, @NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren, boolean isCrossSellParam, @NotNull PackageType packageType, ShoppingSearchCriteriaInput filterCriteria, String misID, boolean isHotelPartialDatesEnabled, boolean driverCheckboxEnabled, Integer driverAge, @NotNull PackageSelectedOfferInfo latestSelectedOfferInfo, String upsellPiid, BigDecimal upsellTotalPrice, String fareFamilyCode, Boolean freeCancel) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
        Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(latestSelectedOfferInfo, "latestSelectedOfferInfo");
        PackageSearchParams packageSearchParams = new PackageSearchParams(origin, destination, startDate, endDate, adults, children, infantSeatingInLap, isFromDeepLink, isSearchPossibleFromDeepLink, hotelCheckInDate, hotelCheckOutDate, flightCabinClass, multiRoomAdults, multiRoomChildren, isCrossSellParam, packageType, filterCriteria, misID, this.hotelBrand);
        packageSearchParams.isHotelPartialDatesEnabled = Boolean.valueOf(isHotelPartialDatesEnabled);
        packageSearchParams.driverCheckboxEnabled = Boolean.valueOf(driverCheckboxEnabled);
        packageSearchParams.driverAge = driverAge;
        packageSearchParams.latestSelectedOfferInfo = latestSelectedOfferInfo;
        packageSearchParams.upsellPiid = upsellPiid;
        packageSearchParams.upsellTotalPrice = upsellTotalPrice;
        packageSearchParams.fareFamilyCode = fareFamilyCode;
        packageSearchParams.freeCancel = freeCancel;
        return packageSearchParams;
    }

    @NotNull
    public final String getAdultsQueryParam() {
        return isMultiRoomSearch() ? CollectionsKt.m123302E0(this.multiRoomAdults.values(), ",", null, null, 0, null, null, 62, null) : String.valueOf(getAdults());
    }

    public final String getChildAges() {
        if (getChildren().isEmpty() && this.multiRoomChildren.isEmpty()) {
            return null;
        }
        return isMultiRoomSearch() ? getChildrenStringForMultipleRooms() : CollectionsKt.m123302E0(getChildren(), ",", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public final String[] getCurrentFlights() {
        return (String[]) this.currentFlights.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final String[] getDefaultFlights() {
        return (String[]) this.defaultFlights.getValue(this, $$delegatedProperties[1]);
    }

    public final String getDestinationId() {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        String str;
        SuggestionV4 destination = getDestination();
        if (destination != null && (str = destination.gaiaId) != null) {
            return str;
        }
        SuggestionV4 destination2 = getDestination();
        if (destination2 == null || (hierarchyInfo = destination2.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) {
            return null;
        }
        return airport.regionId;
    }

    public final String getDestinationIdForHotelSearch() {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        String str;
        if (!this.isCrossSellParam) {
            return getDestinationId();
        }
        SuggestionV4 destination = getDestination();
        return (destination == null || (hierarchyInfo = destination.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null || (str = airport.multicity) == null) ? getDestinationId() : str;
    }

    public final Integer getDriverAge() {
        return this.driverAge;
    }

    public final Boolean getDriverCheckboxEnabled() {
        return this.driverCheckboxEnabled;
    }

    public final String getFareFamilyCode() {
        return this.fareFamilyCode;
    }

    public final ShoppingSearchCriteriaInput getFilterCriteria() {
        return this.filterCriteria;
    }

    public final PackageHotelFilterOptions getFilterOptions() {
        return this.filterOptions;
    }

    public final String getFlightCabinClass() {
        return this.flightCabinClass;
    }

    public final List<FlightLeg> getFlightLegList() {
        return this.flightLegList;
    }

    public final Boolean getFreeCancel() {
        return this.freeCancel;
    }

    @Override // com.expedia.bookings.data.BaseSearchParams
    public int getGuests() {
        if (!isMultiRoomSearch()) {
            return super.getGuests();
        }
        Map<Integer, Integer> map = this.multiRoomAdults;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<Integer, Integer>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().getValue().intValue()));
        }
        int iH1 = CollectionsKt.m123334h1(arrayList);
        Map<Integer, List<Integer>> map2 = this.multiRoomChildren;
        ArrayList arrayList2 = new ArrayList(map2.size());
        Iterator<Map.Entry<Integer, List<Integer>>> it4 = map2.entrySet().iterator();
        while (it4.hasNext()) {
            arrayList2.add(Integer.valueOf(it4.next().getValue().size()));
        }
        return iH1 + CollectionsKt.m123334h1(arrayList2);
    }

    public final List<String> getHotelBrand() {
        return this.hotelBrand;
    }

    public final LocalDate getHotelCheckInDate() {
        return this.hotelCheckInDate;
    }

    public final LocalDate getHotelCheckOutDate() {
        return this.hotelCheckOutDate;
    }

    @NotNull
    public final BaseHotelFilterOptions.SortType getHotelsSortOrder() {
        PackageHotelFilterOptions packageHotelFilterOptions = this.filterOptions;
        if ((packageHotelFilterOptions != null ? packageHotelFilterOptions.getUserSort() : null) == null) {
            return BaseHotelFilterOptions.SortType.EXPERT_PICKS;
        }
        PackageHotelFilterOptions packageHotelFilterOptions2 = this.filterOptions;
        Intrinsics.m123812g(packageHotelFilterOptions2);
        BaseHotelFilterOptions.SortType userSort = packageHotelFilterOptions2.getUserSort();
        Intrinsics.m123812g(userSort);
        return userSort;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean getInfantsInSeats() {
        /*
            r3 = this;
            java.util.List r0 = r3.getChildren()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 2
            if (r1 == 0) goto L15
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L15
            goto L2c
        L15:
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 >= r2) goto L19
            goto L5e
        L2c:
            java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> r0 = r3.multiRoomChildren
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = kotlin.collections.C41064g.m123538A(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L48
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L48
            goto L69
        L48:
            java.util.Iterator r0 = r0.iterator()
        L4c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L69
            java.lang.Object r1 = r0.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 >= r2) goto L4c
        L5e:
            boolean r3 = r3.getInfantSeatingInLap()
            r3 = r3 ^ 1
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L69:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.packages.PackageSearchParams.getInfantsInSeats():java.lang.Boolean");
    }

    @NotNull
    public final PackageSelectedOfferInfo getLatestSelectedOfferInfo() {
        return this.latestSelectedOfferInfo;
    }

    public final String getMisID() {
        return this.misID;
    }

    @NotNull
    public final Map<Integer, Integer> getMultiRoomAdults() {
        return this.multiRoomAdults;
    }

    @NotNull
    public final Map<Integer, List<Integer>> getMultiRoomChildren() {
        return this.multiRoomChildren;
    }

    public final int getNumberOfRoomsForMultiRoom() {
        return this.multiRoomAdults.size();
    }

    public final int getNumberOfSeatedChildren() {
        Iterator<Integer> it = getChildren().iterator();
        int i14 = 0;
        while (it.hasNext()) {
            if (it.next().intValue() < 2 && getInfantSeatingInLap()) {
                i14++;
            }
        }
        return getChildren().size() - i14;
    }

    public final String getOriginId() {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        String str;
        SuggestionV4 origin = getOrigin();
        if (origin != null && (str = origin.gaiaId) != null) {
            return str;
        }
        SuggestionV4 origin2 = getOrigin();
        if (origin2 == null || (hierarchyInfo = origin2.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) {
            return null;
        }
        return airport.regionId;
    }

    @NotNull
    public final PackageType getPackageType() {
        return this.packageType;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final String getPageType() {
        return this.pageType;
    }

    @NotNull
    public final List<PropertyRoomInput> getPropertyRoomInput() {
        ArrayList arrayList = new ArrayList();
        if (!isMultiRoomSearch()) {
            arrayList.add(new PropertyRoomInput(getChildren(), getAdults(), null, 4, null));
            return arrayList;
        }
        for (Map.Entry<Integer, Integer> entry : this.multiRoomAdults.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            List<Integer> listM123527n = this.multiRoomChildren.get(Integer.valueOf(iIntValue));
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            arrayList.add(new PropertyRoomInput(listM123527n, iIntValue2, null, 4, null));
        }
        return arrayList;
    }

    @NotNull
    public final List<RoomInput> getRoomInput() {
        final ArrayList arrayList = new ArrayList();
        if (isMultiRoomSearch()) {
            Map<Integer, Integer> map = this.multiRoomAdults;
            final Function2 function2 = new Function2() { // from class: com.expedia.bookings.data.packages.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageSearchParams.getRoomInput$lambda$23(this.f48301d, arrayList, (Integer) obj, (Integer) obj2);
                }
            };
            map.forEach(new BiConsumer() { // from class: com.expedia.bookings.data.packages.b
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    function2.invoke(obj, obj2);
                }
            });
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = getChildren().iterator();
        while (it.hasNext()) {
            arrayList2.add(new ChildInput(((Number) it.next()).intValue()));
        }
        arrayList.add(new RoomInput(getAdults(), AbstractC46506w0.INSTANCE.m146519c(arrayList2)));
        return arrayList;
    }

    public final String getSelectedLegId() {
        return this.selectedLegId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<TravelerDetailsInput> getTravelerDetails() {
        int adults;
        ArrayList arrayList = new ArrayList();
        if (isMultiRoomSearch()) {
            Map<Integer, Integer> map = this.multiRoomAdults;
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator<Map.Entry<Integer, Integer>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(it.next().getValue().intValue()));
            }
            adults = CollectionsKt.m123334h1(arrayList2);
        } else {
            adults = getAdults();
        }
        Triple<List<Integer>, List<Integer>, List<Integer>> childrenGroups = getChildrenGroups();
        List<Integer> listM122985a = childrenGroups.m122985a();
        List<Integer> listM122986b = childrenGroups.m122986b();
        List<Integer> listM122987c = childrenGroups.m122987c();
        while (true) {
            arrayList.add(new TravelerDetailsInput(null, fp3.f191230g, 1, 0 == true ? 1 : 0));
            int i14 = adults - 1;
            if (adults <= 1) {
                break;
            }
            adults = i14;
        }
        Iterator<T> it4 = listM122985a.iterator();
        while (it4.hasNext()) {
            arrayList.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(Integer.valueOf(((Number) it4.next()).intValue())), getInfantSeatingInLap() ? fp3.f191232i : fp3.f191233j));
        }
        Iterator<T> it5 = listM122986b.iterator();
        while (it5.hasNext()) {
            arrayList.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(Integer.valueOf(((Number) it5.next()).intValue())), fp3.f191231h));
        }
        Iterator<T> it6 = listM122987c.iterator();
        while (it6.hasNext()) {
            arrayList.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(Integer.valueOf(((Number) it6.next()).intValue())), fp3.f191231h));
        }
        return arrayList;
    }

    public final String getUpsellPiid() {
        return this.upsellPiid;
    }

    public final BigDecimal getUpsellTotalPrice() {
        return this.upsellTotalPrice;
    }

    public final boolean isChangePackageSearch() {
        return Intrinsics.m123810e(this.pageType, Constants.PACKAGE_CHANGE_HOTEL) || Intrinsics.m123810e(this.pageType, Constants.PACKAGE_CHANGE_FLIGHT) || Intrinsics.m123810e(this.pageType, Constants.PACKAGE_CHANGE_INBOUND_FLIGHT);
    }

    /* renamed from: isCrossSellParam, reason: from getter */
    public final boolean getIsCrossSellParam() {
        return this.isCrossSellParam;
    }

    /* renamed from: isFromDeepLink, reason: from getter */
    public final boolean getIsFromDeepLink() {
        return this.isFromDeepLink;
    }

    public final boolean isHotelFilterSearch() {
        PackageHotelFilterOptions packageHotelFilterOptions = this.filterOptions;
        return packageHotelFilterOptions != null && packageHotelFilterOptions.isNotEmpty();
    }

    /* renamed from: isHotelPartialDatesEnabled, reason: from getter */
    public final Boolean getIsHotelPartialDatesEnabled() {
        return this.isHotelPartialDatesEnabled;
    }

    public final boolean isMultiRoomSearch() {
        return !this.multiRoomAdults.isEmpty();
    }

    public final boolean isOutboundSearch() {
        return this.selectedLegId == null;
    }

    /* renamed from: isSearchPossibleFromDeepLink, reason: from getter */
    public final boolean getIsSearchPossibleFromDeepLink() {
        return this.isSearchPossibleFromDeepLink;
    }

    public final void resetPageIndex() {
        this.pageIndex = 0;
    }

    public final void setCurrentFlights(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.currentFlights.setValue(this, $$delegatedProperties[0], strArr);
    }

    public final void setDefaultFlights(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.defaultFlights.setValue(this, $$delegatedProperties[1], strArr);
    }

    public final void setDriverAge(Integer num) {
        this.driverAge = num;
    }

    public final void setDriverCheckboxEnabled(Boolean bool) {
        this.driverCheckboxEnabled = bool;
    }

    public final void setFareFamilyCode(String str) {
        this.fareFamilyCode = str;
    }

    public final void setFilterCriteria(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        this.filterCriteria = shoppingSearchCriteriaInput;
    }

    public final void setFilterOptions(PackageHotelFilterOptions packageHotelFilterOptions) {
        this.filterOptions = packageHotelFilterOptions;
    }

    public final void setFlightLegList(List<? extends FlightLeg> list) {
        this.flightLegList = list;
    }

    public final void setFreeCancel(Boolean bool) {
        this.freeCancel = bool;
    }

    public final void setFromDeepLink(boolean z14) {
        this.isFromDeepLink = z14;
    }

    public final void setHotelPartialDatesEnabled(Boolean bool) {
        this.isHotelPartialDatesEnabled = bool;
    }

    public final void setLatestSelectedOfferInfo(@NotNull PackageSelectedOfferInfo packageSelectedOfferInfo) {
        Intrinsics.checkNotNullParameter(packageSelectedOfferInfo, "<set-?>");
        this.latestSelectedOfferInfo = packageSelectedOfferInfo;
    }

    public final void setPageIndex(int i14) {
        this.pageIndex = i14;
    }

    public final void setPageSize(int i14) {
        this.pageSize = i14;
    }

    public final void setPageType(String str) {
        this.pageType = str;
    }

    public final void setSelectedLegId(String str) {
        this.selectedLegId = str;
    }

    public final void setUpsellPiid(String str) {
        this.upsellPiid = str;
    }

    public final void setUpsellTotalPrice(BigDecimal bigDecimal) {
        this.upsellTotalPrice = bigDecimal;
    }

    public final PackageSearchParams updateLocationsFromFlightSearchParams(@NotNull FlightSearchParams flightSearchParams) {
        Intrinsics.checkNotNullParameter(flightSearchParams, "flightSearchParams");
        SuggestionV4 origin = flightSearchParams.getOrigin();
        SuggestionV4 destination = flightSearchParams.getDestination();
        if (!areFlightSearchParamsValid(origin, destination, flightSearchParams.getStartDate(), flightSearchParams.getEndDate())) {
            return null;
        }
        SuggestionV4 destination2 = getDestination();
        if (destination2 != null) {
            destination2.regionNames = destination != null ? destination.regionNames : null;
        }
        SuggestionV4 destination3 = getDestination();
        if (destination3 != null) {
            destination3.hierarchyInfo = destination != null ? destination.hierarchyInfo : null;
        }
        SuggestionV4 origin2 = getOrigin();
        if (origin2 != null) {
            origin2.regionNames = origin != null ? origin.regionNames : null;
        }
        SuggestionV4 origin3 = getOrigin();
        if (origin3 != null) {
            origin3.hierarchyInfo = origin != null ? origin.hierarchyInfo : null;
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PackageSearchParams(SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, @NotNull LocalDate startDate, LocalDate localDate, int i14, @NotNull List<Integer> children, boolean z14, boolean z15, boolean z16, LocalDate localDate2, LocalDate localDate3, String str, @NotNull Map<Integer, Integer> multiRoomAdults, @NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren, boolean z17, @NotNull PackageType packageType, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, String str2, List<String> list) {
        super(suggestionV4, suggestionV42, i14, children, startDate, localDate, z14);
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
        Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        this.isFromDeepLink = z15;
        this.isSearchPossibleFromDeepLink = z16;
        this.hotelCheckInDate = localDate2;
        this.hotelCheckOutDate = localDate3;
        this.flightCabinClass = str;
        this.multiRoomAdults = multiRoomAdults;
        this.multiRoomChildren = multiRoomChildren;
        this.isCrossSellParam = z17;
        this.packageType = packageType;
        this.filterCriteria = shoppingSearchCriteriaInput;
        this.misID = str2;
        this.hotelBrand = list;
        Delegates delegates = Delegates.f160366a;
        this.currentFlights = delegates.m123904a();
        this.defaultFlights = delegates.m123904a();
        this.pageSize = 200;
        this.latestSelectedOfferInfo = new PackageSelectedOfferInfo(null, null, null, null, null, null, null, false, false, null, null, null, 4095, null);
        this.driverCheckboxEnabled = Boolean.TRUE;
        this.isHotelPartialDatesEnabled = Boolean.FALSE;
    }
}
