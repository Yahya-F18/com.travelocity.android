package com.expedia.hotels.infosite.details.toolbar;

import android.content.Context;
import androidx.view.AbstractC4088e0;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.trips.SaveTripItemKt;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.sdui.trips.SDUITripsSaveItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.CollectionUtils;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.utils.HotelsV2DataUtil;
import com.expedia.hotels.utils.IHotelFavoritesCache;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kb2.TripsSaveItemVM;
import kotlin.C36723b4;
import kotlin.EnumC36992z0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.mt0;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import p278h4.C31317a;
import p278h4.C31322f;
import p278h4.C31323g;
import pq2.C60876a;
import vb2.InterfaceC77553f;
import vt3.C78331a;
import vt3.C78332b;
import xb3.EnumC82438h;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelInfoToolbarViewModel.kt */
@Metadata(m122959d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 Ã\u00012\u00020\u0001:\u0002Ã\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJQ\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010 2\u001a\u0010$\u001a\u0016\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0#\u0018\u00010 H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J \u0010,\u001a\u00020%2\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020!H\u0082@¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020!2\u0006\u0010*\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b.\u0010/Ja\u00102\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u00101\u001a\u0002002\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010 2\u001c\b\u0002\u0010$\u001a\u0016\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0#\u0018\u00010 ¢\u0006\u0004\b2\u00103J1\u00102\u001a\u00020%2\u0006\u00104\u001a\u00020\u001e2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002002\n\b\u0002\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b2\u0010:J\r\u0010;\u001a\u000200¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020%¢\u0006\u0004\b=\u0010)J\r\u0010>\u001a\u00020\u001e¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u000200¢\u0006\u0004\b@\u0010<J\u0017\u0010B\u001a\u0002002\b\b\u0002\u0010A\u001a\u000200¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020%H\u0086@¢\u0006\u0004\bD\u0010EJ\u0015\u0010H\u001a\u00020%2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020%H\u0086@¢\u0006\u0004\bJ\u0010EJ\r\u0010K\u001a\u00020%¢\u0006\u0004\bK\u0010)J\r\u0010M\u001a\u00020L¢\u0006\u0004\bM\u0010NR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010U\u001a\u0004\bV\u0010WR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010^\u001a\u0004\b_\u0010`R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010a\u001a\u0004\bb\u0010cR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010d\u001a\u0004\be\u0010fR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010g\u001a\u0004\bh\u0010iR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010jR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010k\u001a\u0004\bl\u0010mR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010nR\"\u0010q\u001a\r\u0012\t\u0012\u000700¢\u0006\u0002\bp0o8\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR%\u0010w\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u00010\u001e0\u001e0u8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR0\u0010{\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u000105050u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010x\u001a\u0004\b|\u0010z\"\u0004\b}\u0010~R2\u0010\u007f\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u00010\u001e0\u001e0u8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010x\u001a\u0005\b\u0080\u0001\u0010z\"\u0005\b\u0081\u0001\u0010~R2\u0010\u0082\u0001\u001a\r\u0012\t\u0012\u000700¢\u0006\u0002\bp0o8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010r\u001a\u0005\b\u0083\u0001\u0010t\"\u0006\b\u0084\u0001\u0010\u0085\u0001R4\u0010\u0086\u0001\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u000100000u8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010x\u001a\u0005\b\u0087\u0001\u0010z\"\u0005\b\u0088\u0001\u0010~R?\u0010\u008a\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u001e0\u0089\u0001¢\u0006\u0002\bp0o8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u008a\u0001\u0010r\u001a\u0005\b\u008b\u0001\u0010t\"\u0006\b\u008c\u0001\u0010\u0085\u0001R7\u0010\u008e\u0001\u001a\u0012\u0012\u000e\u0012\f v*\u0005\u0018\u00010\u008d\u00010\u008d\u00010o8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u008e\u0001\u0010r\u001a\u0005\b\u008f\u0001\u0010t\"\u0006\b\u0090\u0001\u0010\u0085\u0001R5\u0010\u0091\u0001\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u00010%0%0o8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0091\u0001\u0010r\u001a\u0005\b\u0092\u0001\u0010t\"\u0006\b\u0093\u0001\u0010\u0085\u0001R5\u0010\u0094\u0001\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u000100000o8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0094\u0001\u0010r\u001a\u0005\b\u0095\u0001\u0010t\"\u0006\b\u0096\u0001\u0010\u0085\u0001R4\u0010\u0097\u0001\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u000100000u8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010x\u001a\u0005\b\u0098\u0001\u0010z\"\u0005\b\u0099\u0001\u0010~R+\u0010\u009d\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009c\u00010\u009b\u00010\u009a\u00018\u0006¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R(\u0010¡\u0001\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0005\b¡\u0001\u0010<\"\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¥\u0001\u001a\u00020\u001e8\u0006¢\u0006\u000f\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0005\b§\u0001\u0010?R\u001b\u0010¨\u0001\u001a\u00020\u001e8\u0006¢\u0006\u000f\n\u0006\b¨\u0001\u0010¦\u0001\u001a\u0005\b©\u0001\u0010?R*\u0010«\u0001\u001a\u00030ª\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R5\u0010±\u0001\u001a\u0010\u0012\f\u0012\n v*\u0004\u0018\u000100000o8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b±\u0001\u0010r\u001a\u0005\b²\u0001\u0010t\"\u0006\b³\u0001\u0010\u0085\u0001R1\u0010¶\u0001\u001a\n\u0012\u0005\u0012\u00030µ\u00010´\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R'\u0010½\u0001\u001a\u00030¼\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b½\u0001\u0010¾\u0001\u0012\u0005\bÁ\u0001\u0010)\u001a\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010Â\u0001¨\u0006Ä\u0001"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "hotelFavoritesCache", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "shareViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "newGrowthViewModel", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "affiliateTokenSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameProvider", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "<init>", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/hotels/utils/IHotelFavoritesCache;Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/platformfeatures/user/UserState;Lvb2/f;)V", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "offerResponse", "", "imageUrl", "", "", "multiRoomAdults", "", "multiRoomChildren", "", "updateShareViewModel", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "toggleFavoriteIcon", "()V", Element.JSON_PROPERTY_KEY, "value", "saveIntData", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readIntData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldShowShareIcon", "bind", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;ZLjava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "title", "", "hotelStarRating", "soldOut", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;", "saveTripItem", "(Ljava/lang/String;FZLcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;)V", "shouldShowCircleForRatings", "()Z", "onDestroy", "getBucketId", "()Ljava/lang/String;", "affiliateToolbarEnabled", "isReport", "isCustomShareSheetHotelPDPEnabled", "(Z)Z", "initializeCoachMarkCount", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "triggerBellIconProcess", "(Landroid/content/Context;)V", "onCoachMarkSeen", "refreshToolboxState", "Lxb3/h;", "getSocialShareButtonSize", "()Lxb3/h;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoProvider", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "getHotelFavoritesCache", "()Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "getShareViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "getNewGrowthViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getTripsNavigationEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "getAffiliateTokenSource", "()Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lvb2/f;", "Lvt3/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "hotelSoldOut", "Lvt3/a;", "getHotelSoldOut", "()Lvt3/a;", "Lvt3/b;", "kotlin.jvm.PlatformType", "titleObservable", "Lvt3/b;", "getTitleObservable", "()Lvt3/b;", "hotelRatingObservable", "getHotelRatingObservable", "setHotelRatingObservable", "(Lvt3/b;)V", "hotelRatingContentDescriptionObservable", "getHotelRatingContentDescriptionObservable", "setHotelRatingContentDescriptionObservable", "hotelRatingObservableVisibility", "getHotelRatingObservableVisibility", "setHotelRatingObservableVisibility", "(Lvt3/a;)V", "hotelFavoriteStateSubject", "getHotelFavoriteStateSubject", "setHotelFavoriteStateSubject", "Lkotlin/Pair;", "hotelFavoriteIconVisibilityObserver", "getHotelFavoriteIconVisibilityObserver", "setHotelFavoriteIconVisibilityObserver", "Lkb2/s1;", "tripsFavoriteIconVisibilityObserver", "getTripsFavoriteIconVisibilityObserver", "setTripsFavoriteIconVisibilityObserver", "favoriteClickObserver", "getFavoriteClickObserver", "setFavoriteClickObserver", "favoriteToggledObserver", "getFavoriteToggledObserver", "setFavoriteToggledObserver", "saveItemToTripFavouriteToggleSubject", "getSaveItemToTripFavouriteToggleSubject", "setSaveItemToTripFavouriteToggleSubject", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "navigateToTrips", "Landroidx/lifecycle/e0;", "getNavigateToTrips", "()Landroidx/lifecycle/e0;", "isPackage", "Z", "setPackage", "(Z)V", "brandName", "Ljava/lang/String;", "getBrandName", "countryCode", "getCountryCode", "Ljj1/b4;", "affiliateViewModel", "Ljj1/b4;", "getAffiliateViewModel", "()Ljj1/b4;", "setAffiliateViewModel", "(Ljj1/b4;)V", "addToCollectionObserver", "getAddToCollectionObserver", "setAddToCollectionObserver", "Le4/e;", "Lh4/d;", "dataStore", "Le4/e;", "getDataStore", "()Le4/e;", "setDataStore", "(Le4/e;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "getCompositeDisposable$annotations", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelInfoToolbarViewModel {

    @NotNull
    public static final String CREATOR_TOOLBOX_COACH_MARK_COUNT = "creatorToolbox coachMark count";

    @NotNull
    public static final String GET_LINK_COACH_MARK_COUNT = "getLink coachMark count";
    public static final int MAX_COACH_MARK_COUNT = 3;

    @NotNull
    private C78331a<Boolean> addToCollectionObserver;

    @NotNull
    private final AffiliateTokenSource affiliateTokenSource;

    @NotNull
    private C36723b4 affiliateViewModel;

    @NotNull
    private final String brandName;

    @NotNull
    private final BrandNameSource brandNameProvider;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final String countryCode;
    public InterfaceC23924e<AbstractC31320d> dataStore;

    @NotNull
    private C78331a<Unit> favoriteClickObserver;

    @NotNull
    private C78331a<Boolean> favoriteToggledObserver;

    @NotNull
    private C78331a<Pair<Boolean, String>> hotelFavoriteIconVisibilityObserver;

    @NotNull
    private C78332b<Boolean> hotelFavoriteStateSubject;

    @NotNull
    private final IHotelFavoritesCache hotelFavoritesCache;

    @NotNull
    private C78332b<String> hotelRatingContentDescriptionObservable;

    @NotNull
    private C78332b<Float> hotelRatingObservable;

    @NotNull
    private C78331a<Boolean> hotelRatingObservableVisibility;

    @NotNull
    private final C78331a<Boolean> hotelSoldOut;
    private boolean isPackage;

    @NotNull
    private final InterfaceC77553f lodgingPriceAlertsActionHandler;

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> navigateToTrips;

    @NotNull
    private final NewGrowthViewModel newGrowthViewModel;
    private HotelOffersResponse offerResponse;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private C78332b<Boolean> saveItemToTripFavouriteToggleSubject;

    @NotNull
    private final GrowthShareViewModel shareViewModel;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<String> titleObservable;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private C78331a<TripsSaveItemVM> tripsFavoriteIconVisibilityObserver;

    @NotNull
    private final TripsNavUtils tripsNavUtils;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final UserState userState;
    public static final int $stable = 8;

    /* compiled from: HotelInfoToolbarViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC36992z0.values().length];
            try {
                iArr[EnumC36992z0.f141961d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC36992z0.f141962e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC36992z0.f141967j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC36992z0.f141966i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: HotelInfoToolbarViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel", m123675f = "HotelInfoToolbarViewModel.kt", m123676l = {SuggestionResultType.REGION, 257}, m123677m = "initializeCoachMarkCount")
    /* renamed from: com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$initializeCoachMarkCount$1 */
    public static final class C154501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C154501(Continuation<? super C154501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotelInfoToolbarViewModel.this.initializeCoachMarkCount(this);
        }
    }

    /* compiled from: HotelInfoToolbarViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel", m123675f = "HotelInfoToolbarViewModel.kt", m123676l = {275, 275, 279, 279, 283, 286, 288, 293, 296, 298, Constants.LX_SHOW_DEFAULT_SEARCH_RESULT_CODE, 306, 311}, m123677m = "onCoachMarkSeen")
    /* renamed from: com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$onCoachMarkSeen$1 */
    public static final class C154511 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C154511(Continuation<? super C154511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotelInfoToolbarViewModel.this.onCoachMarkSeen(this);
        }
    }

    /* compiled from: HotelInfoToolbarViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel", m123675f = "HotelInfoToolbarViewModel.kt", m123676l = {270}, m123677m = "readIntData")
    /* renamed from: com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$readIntData$1 */
    public static final class C154521 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C154521(Continuation<? super C154521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HotelInfoToolbarViewModel.this.readIntData(null, this);
        }
    }

    /* compiled from: HotelInfoToolbarViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh4/a;", "it", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$saveIntData$2", m123675f = "HotelInfoToolbarViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$saveIntData$2 */
    public static final class C154532 extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ int $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C154532(String str, int i14, Continuation<? super C154532> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$value = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C154532 c154532 = new C154532(this.$key, this.$value, continuation);
            c154532.L$0 = obj;
            return c154532;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C31317a c31317a, Continuation<? super Unit> continuation) {
            return ((C154532) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((C31317a) this.L$0).m93317j(C31322f.m93332d(this.$key), Boxing.m123672d(this.$value));
            return Unit.f159932a;
        }
    }

    public HotelInfoToolbarViewModel(@NotNull IPOSInfoProvider posInfoProvider, @NotNull StringSource stringSource, @NotNull IHotelFavoritesCache hotelFavoritesCache, @NotNull GrowthShareViewModel shareViewModel, @NotNull NewGrowthViewModel newGrowthViewModel, @NotNull TripsNavUtils tripsNavUtils, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull TnLEvaluator tnLEvaluator, @NotNull AffiliateTokenSource affiliateTokenSource, @NotNull BrandNameSource brandNameProvider, @NotNull UserState userState, @NotNull InterfaceC77553f lodgingPriceAlertsActionHandler) {
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(hotelFavoritesCache, "hotelFavoritesCache");
        Intrinsics.checkNotNullParameter(shareViewModel, "shareViewModel");
        Intrinsics.checkNotNullParameter(newGrowthViewModel, "newGrowthViewModel");
        Intrinsics.checkNotNullParameter(tripsNavUtils, "tripsNavUtils");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "affiliateTokenSource");
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(lodgingPriceAlertsActionHandler, "lodgingPriceAlertsActionHandler");
        this.posInfoProvider = posInfoProvider;
        this.stringSource = stringSource;
        this.hotelFavoritesCache = hotelFavoritesCache;
        this.shareViewModel = shareViewModel;
        this.newGrowthViewModel = newGrowthViewModel;
        this.tripsNavUtils = tripsNavUtils;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.tnLEvaluator = tnLEvaluator;
        this.affiliateTokenSource = affiliateTokenSource;
        this.brandNameProvider = brandNameProvider;
        this.userState = userState;
        this.lodgingPriceAlertsActionHandler = lodgingPriceAlertsActionHandler;
        Boolean bool = Boolean.FALSE;
        C78331a<Boolean> c78331aM246047d = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.hotelSoldOut = c78331aM246047d;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.titleObservable = c78332bM246056c;
        C78332b<Float> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.hotelRatingObservable = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.hotelRatingContentDescriptionObservable = c78332bM246056c3;
        C78331a<Boolean> c78331aM246047d2 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d2, "createDefault(...)");
        this.hotelRatingObservableVisibility = c78331aM246047d2;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.hotelFavoriteStateSubject = c78332bM246056c4;
        C78331a<Pair<Boolean, String>> c78331aM246047d3 = C78331a.m246047d(new Pair(bool, ""));
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d3, "createDefault(...)");
        this.hotelFavoriteIconVisibilityObserver = c78331aM246047d3;
        C78331a<TripsSaveItemVM> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.tripsFavoriteIconVisibilityObserver = c78331aM246046c;
        C78331a<Unit> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.favoriteClickObserver = c78331aM246046c2;
        C78331a<Boolean> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.favoriteToggledObserver = c78331aM246046c3;
        C78332b<Boolean> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.saveItemToTripFavouriteToggleSubject = c78332bM246056c5;
        this.navigateToTrips = tripsNavigationEventProducer.getNavigateToTrips();
        this.brandName = brandNameProvider.getBrandConfigFlavor();
        this.countryCode = posInfoProvider.getTwoLetterCountryCode();
        this.affiliateViewModel = new C36723b4();
        C78331a<Boolean> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.addToCollectionObserver = c78331aM246046c4;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = this.favoriteClickObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelInfoToolbarViewModel.this.toggleFavoriteIcon();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = hotelFavoritesCache.getCacheChangedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$cacheChangedDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Set<String> favorites) {
                String str;
                Intrinsics.checkNotNullParameter(favorites, "favorites");
                HotelOffersResponse hotelOffersResponse = this.this$0.offerResponse;
                if (hotelOffersResponse == null || (str = hotelOffersResponse.hotelId) == null) {
                    return;
                }
                this.this$0.getHotelFavoriteStateSubject().onNext(Boolean.valueOf(favorites.contains(str)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        c83961b.mo25118a(interfaceC83962cSubscribe2);
    }

    public static /* synthetic */ void bind$default(HotelInfoToolbarViewModel hotelInfoToolbarViewModel, HotelOffersResponse hotelOffersResponse, boolean z14, String str, Map map, Map map2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        hotelInfoToolbarViewModel.bind(hotelOffersResponse, z14, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : map, (i14 & 16) != 0 ? null : map2);
    }

    public static /* synthetic */ boolean isCustomShareSheetHotelPDPEnabled$default(HotelInfoToolbarViewModel hotelInfoToolbarViewModel, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return hotelInfoToolbarViewModel.isCustomShareSheetHotelPDPEnabled(z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readIntData(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.Integer> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.C154521
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$readIntData$1 r0 = (com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.C154521) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$readIntData$1 r0 = new com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$readIntData$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.m122984b(r6)
            goto L4c
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.m122984b(r6)
            e4.e r4 = r4.getDataStore()
            aw3.i r4 = r4.getData()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = aw3.C5608k.m25655F(r4, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            h4.d r6 = (p278h4.AbstractC31320d) r6
            r4 = -1
            if (r6 != 0) goto L56
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r4)
            return r4
        L56:
            h4.d$a r5 = p278h4.C31322f.m93332d(r5)
            java.lang.Object r5 = r6.mo93311b(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L66
            int r4 = r5.intValue()
        L66:
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.readIntData(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveIntData(String str, int i14, Continuation<? super Unit> continuation) {
        Object objM93336a = C31323g.m93336a(getDataStore(), new C154532(str, i14, null), continuation);
        return objM93336a == C23268a.m68194g() ? objM93336a : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleFavoriteIcon() {
        HotelOffersResponse hotelOffersResponse = this.offerResponse;
        if (hotelOffersResponse == null) {
            return;
        }
        IHotelFavoritesCache iHotelFavoritesCache = this.hotelFavoritesCache;
        Intrinsics.m123812g(hotelOffersResponse != null ? hotelOffersResponse.hotelId : null);
        this.favoriteToggledObserver.onNext(Boolean.valueOf(!iHotelFavoritesCache.isFavoriteHotel(r0)));
    }

    private final void updateShareViewModel(HotelOffersResponse offerResponse, String imageUrl, Map<Integer, Integer> multiRoomAdults, Map<Integer, ? extends List<Integer>> multiRoomChildren) {
        this.shareViewModel.setImageUrlPath(StringsKt.m130280D0(imageUrl, BuildConfig.MEDIA_URL));
        GrowthShareViewModel growthShareViewModel = this.shareViewModel;
        String str = offerResponse.hotelName;
        if (str == null) {
            str = "";
        }
        growthShareViewModel.setShareTitle(str);
        GrowthShareViewModel growthShareViewModel2 = this.shareViewModel;
        String str2 = offerResponse.parentRegion;
        if (str2 == null && (str2 = offerResponse.hotelCity) == null) {
            str2 = "";
        }
        growthShareViewModel2.setShareMessage(str2);
        this.shareViewModel.setUrlParams(offerResponse.hotelId);
        this.shareViewModel.setMcicidParams(offerResponse.hotelId + ";Hotels.Infosite");
        Map<String, String> deepLinkParams = this.shareViewModel.getDeepLinkParams();
        String str3 = offerResponse.checkInDate;
        if (str3 == null) {
            str3 = "";
        }
        deepLinkParams.put("startDate", str3);
        Map<String, String> deepLinkParams2 = this.shareViewModel.getDeepLinkParams();
        String str4 = offerResponse.checkOutDate;
        if (str4 == null) {
            str4 = "";
        }
        deepLinkParams2.put("endDate", str4);
        C60876a.m190252d(this.shareViewModel.getDeepLinkParams(), multiRoomAdults, multiRoomChildren);
        C78332b<String> shareButtonDescriptionObservable = this.shareViewModel.getShareButtonDescriptionObservable();
        StringTemplate stringTemplateTemplate = this.stringSource.template(C15181R.string.hotel_share_action_cont_desc_TEMPLATE);
        String str5 = offerResponse.hotelName;
        shareButtonDescriptionObservable.onNext(stringTemplateTemplate.put("hotel_name", str5 != null ? str5 : "").format().toString());
        this.shareViewModel.setPropertyId(offerResponse.hotelId);
        this.shareViewModel.setEvaluatedBucketId(getBucketId());
    }

    public final boolean affiliateToolbarEnabled() {
        Log.m41490e("required token", String.valueOf(this.affiliateTokenSource.getToken()));
        String token = this.affiliateTokenSource.getToken();
        return token != null && token.length() != 0 && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.AFFILIATE_ANDROID, false, 2, null) && this.userState.isUserAuthenticated();
    }

    public final void bind(@NotNull HotelOffersResponse offerResponse, boolean shouldShowShareIcon, String imageUrl, Map<Integer, Integer> multiRoomAdults, Map<Integer, ? extends List<Integer>> multiRoomChildren) {
        Intrinsics.checkNotNullParameter(offerResponse, "offerResponse");
        boolean zIsEmpty = CollectionUtils.isEmpty(offerResponse.hotelRoomResponse);
        String str = offerResponse.hotelName;
        if (str == null && (str = offerResponse.hotelCity) == null) {
            str = "";
        }
        bind(str, (float) offerResponse.hotelStarRating, zIsEmpty, offerResponse.saveTripItem);
        this.offerResponse = offerResponse;
        C78332b<Boolean> c78332b = this.hotelFavoriteStateSubject;
        IHotelFavoritesCache iHotelFavoritesCache = this.hotelFavoritesCache;
        String hotelId = offerResponse.hotelId;
        Intrinsics.checkNotNullExpressionValue(hotelId, "hotelId");
        c78332b.onNext(Boolean.valueOf(iHotelFavoritesCache.isFavoriteHotel(hotelId)));
        boolean z14 = offerResponse.isPackage;
        this.isPackage = z14;
        if (!shouldShowShareIcon || z14) {
            return;
        }
        if (imageUrl == null) {
            imageUrl = "";
        }
        updateShareViewModel(offerResponse, imageUrl, multiRoomAdults, multiRoomChildren);
    }

    @NotNull
    public final C78331a<Boolean> getAddToCollectionObserver() {
        return this.addToCollectionObserver;
    }

    @NotNull
    public final AffiliateTokenSource getAffiliateTokenSource() {
        return this.affiliateTokenSource;
    }

    @NotNull
    public final C36723b4 getAffiliateViewModel() {
        return this.affiliateViewModel;
    }

    @NotNull
    public final String getBrandName() {
        return this.brandName;
    }

    @NotNull
    public final String getBucketId() {
        EvaluationData evaluationData;
        String str = this.brandName;
        int iHashCode = str.hashCode();
        if (iHashCode != -1309367916) {
            if (iHashCode != 3196953) {
                if (iHashCode != 3628041 || !str.equals("vrbo")) {
                    return "0";
                }
                evaluationData = this.tnLEvaluator.getEvaluationData(TnLMVTValue.VRBO_IN_APP_SHARING_OPTIMIZATION, true);
            } else {
                if (!str.equals("hcom")) {
                    return "0";
                }
                evaluationData = this.tnLEvaluator.getEvaluationData(TnLMVTValue.HCOM_IN_APP_SHARING_OPTIMIZATION, true);
            }
        } else {
            if (!str.equals("expedia")) {
                return "0";
            }
            evaluationData = this.tnLEvaluator.getEvaluationData(TnLMVTValue.BEX_ROW_IN_APP_SHARING_OPTIMIZATION_V2, true);
        }
        if (this.isPackage) {
            return evaluationData.getExperimentId() + "|" + evaluationData.getInstanceId() + "|" + evaluationData.getBucketValue();
        }
        EvaluationData evaluationData$default = TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, TnLMVTValue.CUSTOM_SHARE_SHEET_HOTEL_PDP, false, 2, null);
        return (evaluationData$default.getExperimentId() + "|" + evaluationData$default.getInstanceId() + "|" + evaluationData$default.getBucketValue()) + ":" + evaluationData.getExperimentId() + "|" + evaluationData.getInstanceId() + "|" + evaluationData.getBucketValue();
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final InterfaceC23924e<AbstractC31320d> getDataStore() {
        InterfaceC23924e<AbstractC31320d> interfaceC23924e = this.dataStore;
        if (interfaceC23924e != null) {
            return interfaceC23924e;
        }
        Intrinsics.m123828w("dataStore");
        return null;
    }

    @NotNull
    public final C78331a<Unit> getFavoriteClickObserver() {
        return this.favoriteClickObserver;
    }

    @NotNull
    public final C78331a<Boolean> getFavoriteToggledObserver() {
        return this.favoriteToggledObserver;
    }

    @NotNull
    public final C78331a<Pair<Boolean, String>> getHotelFavoriteIconVisibilityObserver() {
        return this.hotelFavoriteIconVisibilityObserver;
    }

    @NotNull
    public final C78332b<Boolean> getHotelFavoriteStateSubject() {
        return this.hotelFavoriteStateSubject;
    }

    @NotNull
    public final IHotelFavoritesCache getHotelFavoritesCache() {
        return this.hotelFavoritesCache;
    }

    @NotNull
    public final C78332b<String> getHotelRatingContentDescriptionObservable() {
        return this.hotelRatingContentDescriptionObservable;
    }

    @NotNull
    public final C78332b<Float> getHotelRatingObservable() {
        return this.hotelRatingObservable;
    }

    @NotNull
    public final C78331a<Boolean> getHotelRatingObservableVisibility() {
        return this.hotelRatingObservableVisibility;
    }

    @NotNull
    public final C78331a<Boolean> getHotelSoldOut() {
        return this.hotelSoldOut;
    }

    @NotNull
    public final AbstractC4088e0<Event<TripsAction>> getNavigateToTrips() {
        return this.navigateToTrips;
    }

    @NotNull
    public final NewGrowthViewModel getNewGrowthViewModel() {
        return this.newGrowthViewModel;
    }

    @NotNull
    public final IPOSInfoProvider getPosInfoProvider() {
        return this.posInfoProvider;
    }

    @NotNull
    public final C78332b<Boolean> getSaveItemToTripFavouriteToggleSubject() {
        return this.saveItemToTripFavouriteToggleSubject;
    }

    @NotNull
    public final GrowthShareViewModel getShareViewModel() {
        return this.shareViewModel;
    }

    @NotNull
    public final EnumC82438h getSocialShareButtonSize() {
        return Intrinsics.m123810e(this.brandNameProvider.getBrandConfigFlavor(), "hcom") ? EnumC82438h.f340258l : EnumC82438h.f340256j;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final C78332b<String> getTitleObservable() {
        return this.titleObservable;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @NotNull
    public final C78331a<TripsSaveItemVM> getTripsFavoriteIconVisibilityObserver() {
        return this.tripsFavoriteIconVisibilityObserver;
    }

    @NotNull
    public final TripsNavUtils getTripsNavUtils() {
        return this.tripsNavUtils;
    }

    @NotNull
    public final TripsNavigationEventProducer getTripsNavigationEventProducer() {
        return this.tripsNavigationEventProducer;
    }

    @NotNull
    public final UserState getUserState() {
        return this.userState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (r8 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initializeCoachMarkCount(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.C154501
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$initializeCoachMarkCount$1 r0 = (com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.C154501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$initializeCoachMarkCount$1 r0 = new com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel$initializeCoachMarkCount$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 1
            r6 = 2
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3a
            if (r2 != r6) goto L32
            java.lang.Object r7 = r0.L$0
            com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel r7 = (com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel) r7
            kotlin.ResultKt.m122984b(r8)
            goto L6d
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.Object r7 = r0.L$0
            com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel r7 = (com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel) r7
            kotlin.ResultKt.m122984b(r8)
            goto L52
        L42:
            kotlin.ResultKt.m122984b(r8)
            r0.L$0 = r7
            r0.label = r5
            java.lang.String r8 = "creatorToolbox coachMark count"
            java.lang.Object r8 = r7.readIntData(r8, r0)
            if (r8 != r1) goto L52
            goto L6c
        L52:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            int r8 = r8 / r6
            if (r8 <= r4) goto L60
            jj1.b4 r8 = r7.affiliateViewModel
            r8.m109806v4(r3)
        L60:
            r0.L$0 = r7
            r0.label = r6
            java.lang.String r8 = "getLink coachMark count"
            java.lang.Object r8 = r7.readIntData(r8, r0)
            if (r8 != r1) goto L6d
        L6c:
            return r1
        L6d:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            if (r8 <= r4) goto L7a
            jj1.b4 r7 = r7.affiliateViewModel
            r7.m109803t4(r3)
        L7a:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.initializeCoachMarkCount(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean isCustomShareSheetHotelPDPEnabled(boolean isReport) {
        return this.tnLEvaluator.isVariant(TnLMVTValue.CUSTOM_SHARE_SHEET_HOTEL_PDP, isReport);
    }

    /* renamed from: isPackage, reason: from getter */
    public final boolean getIsPackage() {
        return this.isPackage;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0105, code lost:
    
        if (r13.saveIntData(com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.GET_LINK_COACH_MARK_COUNT, 4, r0) == r1) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011a, code lost:
    
        if (r13.saveIntData(com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.CREATOR_TOOLBOX_COACH_MARK_COUNT, 7, r0) == r1) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0174, code lost:
    
        if (r13.saveIntData(com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.CREATOR_TOOLBOX_COACH_MARK_COUNT, 7, r0) == r1) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01b2, code lost:
    
        if (r13.saveIntData(com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.CREATOR_TOOLBOX_COACH_MARK_COUNT, r14, r0) != r1) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf A[PHI: r13 r14
  0x00cf: PHI (r13v7 'this' com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel) = 
  (r13v4 'this' com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel)
  (r13v9 'this' com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel)
 binds: [B:34:0x00cb, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]
  0x00cf: PHI (r14v8 java.lang.Object) = (r14v7 java.lang.Object), (r14v1 java.lang.Object) binds: [B:34:0x00cb, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0162 A[PHI: r13
  0x0162: PHI (r13v28 'this' com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel) = 
  (r13v22 'this' com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel)
  (r13v25 'this' com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel)
  (r13v31 'this' com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel)
 binds: [B:60:0x013b, B:65:0x015f, B:15:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onCoachMarkSeen(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel.onCoachMarkSeen(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onDestroy() {
        this.offerResponse = null;
        this.shareViewModel.cleanUp();
        this.newGrowthViewModel.clearShare();
        this.compositeDisposable.m264282e();
    }

    public final void refreshToolboxState() {
        if (this.tnLEvaluator.isVariant(TnLMVTValue.AFFILIATE_M2, true)) {
            if (this.affiliateViewModel.m109774Q3()) {
                this.affiliateViewModel.m109811y4(EnumC36992z0.f141961d);
            }
        } else if (this.affiliateViewModel.m109774Q3()) {
            this.affiliateViewModel.m109811y4(EnumC36992z0.f141961d);
        } else {
            this.affiliateViewModel.m109811y4(EnumC36992z0.f141967j);
        }
    }

    public final void setAddToCollectionObserver(@NotNull C78331a<Boolean> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.addToCollectionObserver = c78331a;
    }

    public final void setAffiliateViewModel(@NotNull C36723b4 c36723b4) {
        Intrinsics.checkNotNullParameter(c36723b4, "<set-?>");
        this.affiliateViewModel = c36723b4;
    }

    public final void setDataStore(@NotNull InterfaceC23924e<AbstractC31320d> interfaceC23924e) {
        Intrinsics.checkNotNullParameter(interfaceC23924e, "<set-?>");
        this.dataStore = interfaceC23924e;
    }

    public final void setFavoriteClickObserver(@NotNull C78331a<Unit> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.favoriteClickObserver = c78331a;
    }

    public final void setFavoriteToggledObserver(@NotNull C78331a<Boolean> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.favoriteToggledObserver = c78331a;
    }

    public final void setHotelFavoriteIconVisibilityObserver(@NotNull C78331a<Pair<Boolean, String>> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.hotelFavoriteIconVisibilityObserver = c78331a;
    }

    public final void setHotelFavoriteStateSubject(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.hotelFavoriteStateSubject = c78332b;
    }

    public final void setHotelRatingContentDescriptionObservable(@NotNull C78332b<String> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.hotelRatingContentDescriptionObservable = c78332b;
    }

    public final void setHotelRatingObservable(@NotNull C78332b<Float> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.hotelRatingObservable = c78332b;
    }

    public final void setHotelRatingObservableVisibility(@NotNull C78331a<Boolean> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.hotelRatingObservableVisibility = c78331a;
    }

    public final void setPackage(boolean z14) {
        this.isPackage = z14;
    }

    public final void setSaveItemToTripFavouriteToggleSubject(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.saveItemToTripFavouriteToggleSubject = c78332b;
    }

    public final void setTripsFavoriteIconVisibilityObserver(@NotNull C78331a<TripsSaveItemVM> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.tripsFavoriteIconVisibilityObserver = c78331a;
    }

    public final boolean shouldShowCircleForRatings() {
        return this.posInfoProvider.shouldShowCircleForRatings();
    }

    public final void triggerBellIconProcess(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC77553f.a.m243363a(this.lodgingPriceAlertsActionHandler, context, null, 2, null);
    }

    public static /* synthetic */ void bind$default(HotelInfoToolbarViewModel hotelInfoToolbarViewModel, String str, float f14, boolean z14, SDUITripsSaveItem sDUITripsSaveItem, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            sDUITripsSaveItem = null;
        }
        hotelInfoToolbarViewModel.bind(str, f14, z14, sDUITripsSaveItem);
    }

    public final void bind(@NotNull String title, float hotelStarRating, boolean soldOut, SDUITripsSaveItem saveTripItem) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.hotelSoldOut.onNext(Boolean.valueOf(soldOut));
        this.titleObservable.onNext(title);
        this.hotelRatingObservable.onNext(Float.valueOf(hotelStarRating));
        this.hotelRatingContentDescriptionObservable.onNext(HotelsV2DataUtil.INSTANCE.getHotelDetailRatingContentDescription(this.stringSource, hotelStarRating, this.posInfoProvider));
        this.hotelRatingObservableVisibility.onNext(Boolean.valueOf(hotelStarRating > 0.0f));
        if (saveTripItem != null) {
            if (saveTripItem.getInitialChecked()) {
                this.hotelFavoritesCache.saveFavoriteId(saveTripItem.getItemId());
            } else {
                this.hotelFavoritesCache.removeFavoriteId(saveTripItem.getItemId());
            }
            this.tripsFavoriteIconVisibilityObserver.onNext(SaveTripItemKt.toTripsSaveItemVM(saveTripItem, mt0.f195970l, Constants.PDP_SUBSCRIBER_ID));
        }
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
    }
}
