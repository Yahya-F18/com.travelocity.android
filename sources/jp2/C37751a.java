package jp2;

import android.content.res.Resources;
import ap2.C5052g;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.searchtools.C9454R;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterCategoryValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterRefinement;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.ListingProps;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SearchDetail;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4Category;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import ef3.EGDSTeamTypeaheadCustomList;
import ef3.EGDSTeamTypeaheadCustomListItem;
import ef3.InterfaceC24699c;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C27805x1;
import kotlin.C27808y1;
import kotlin.C73823s;
import kotlin.EnumC27775n2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import n10.SearchLocationAnalyticsFragment;
import n10.SearchLocationFragment;
import n10.TypeaheadInfoFragment;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;
import qp2.C62891e;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: SuggestionManagerV4.kt */
@Metadata(m122959d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J7\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010,\u001a\u00020+2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010-J\u001b\u00100\u001a\u0004\u0018\u00010\u000e2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J?\u00106\u001a\b\u0012\u0004\u0012\u00020502*\b\u0012\u0004\u0012\u00020\u0011022\u0006\u00103\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b6\u00107JE\u0010;\u001a\b\u0012\u0004\u0012\u000205022\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0011022\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010:\u001a\u00020\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b;\u0010<J3\u0010A\u001a\u0004\u0018\u00010\u000e2\u0006\u0010>\u001a\u00020=2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bA\u0010BJ?\u0010C\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bC\u0010DJ/\u0010G\u001a\u0014\u0012\u0004\u0012\u00020F\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0011020E2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001102H\u0002¢\u0006\u0004\bG\u0010HJ?\u0010M\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020?2\u0006\u0010I\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020%2\u0006\u0010L\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bM\u0010NJ/\u0010O\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020?2\u0006\u0010I\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010R\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010Q\u001a\u00020%H\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010U\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020%H\u0002¢\u0006\u0004\bU\u0010SJ\u001f\u0010V\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020%H\u0002¢\u0006\u0004\bV\u0010SJ'\u0010W\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u000eH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b[\u0010ZJ\u0017\u0010]\u001a\u00020%2\u0006\u0010\\\u001a\u00020\u000eH\u0002¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\u00020+2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001102H\u0002¢\u0006\u0004\b_\u0010`J3\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010%0a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bb\u0010cJ\u001f\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010d\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\bf\u0010gJ}\u0010x\u001a\u00020+2\u0006\u0010h\u001a\u00020\u000e2\u0006\u0010j\u001a\u00020i2\u0012\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000205020k2\u0006\u0010n\u001a\u00020m2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00130k2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020q0p2\u0006\u0010s\u001a\u00020\u00132\b\b\u0002\u0010t\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020v0u¢\u0006\u0004\bx\u0010yJ+\u0010{\u001a\u00020+2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020\u000e022\u0006\u0010j\u001a\u00020i2\u0006\u0010n\u001a\u00020m¢\u0006\u0004\b{\u0010|JR\u0010\u007f\u001a\b\u0012\u0004\u0012\u000205022\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0011022\u0006\u0010}\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00132\u0006\u0010~\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0017\u0010\u0081\u0001\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0005\b\u0081\u0001\u0010ZJ#\u0010\u0083\u0001\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u00112\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010%¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001b\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bW\u0010\u0094\u0001R-\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u0011028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bM\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0005\b\u0099\u0001\u0010`R\u001a\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bO\u0010\u009b\u0001R\u0017\u0010\u009f\u0001\u001a\u00030\u009d\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010\u009e\u0001¨\u0006 \u0001"}, m122960d2 = {"Ljp2/a;", "", "Ljp2/b;", "config", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;", "suggestionRepo", "Lfp2/y1;", "stringComposer", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetryProvider", "<init>", "(Ljp2/b;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;Lfp2/y1;Ltz2/v;Ltz2/u;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "subText", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestion", "", "z", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)Z", "primaryText", "secondaryText", "B", "dateFormat", "Landroid/content/res/Resources;", "resources", "y", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/String;Landroid/content/res/Resources;)Z", "Lod3/c;", "typeaheadItem", "A", "(Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lod3/c;)Z", "", "requestDuration", "queryStr", "", "siteId", CarConstants.KEY_LINE_OF_BUSINESS, "responseCode", "responseMessage", "responseErrorBody", "", "J", "(JLjava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "coordinates", "r", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;)Ljava/lang/String;", "", "showFullDetailsRecentSearches", "showDeleteRecentSearches", "Lef3/d;", "F", "(Ljava/util/List;ZZLjava/lang/String;Landroid/content/res/Resources;)Ljava/util/List;", "suggestions", "title", "hasDeleteButton", "D", "(Ljava/util/List;Ljava/lang/String;ZLandroid/content/res/Resources;)Ljava/util/List;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;", "regionNames", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "searchDetail", "k", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Ljava/lang/String;Landroid/content/res/Resources;)Ljava/lang/String;", "j", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Ljava/lang/String;Landroid/content/res/Resources;)Ljava/lang/String;", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4Category;", "x", "(Ljava/util/List;)Ljava/util/Map;", "startDate", "endDate", "nights", "withoutRoom", "h", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Ljava/lang/String;Ljava/lang/String;IZLandroid/content/res/Resources;)Ljava/lang/String;", "i", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Ljava/lang/String;Ljava/lang/String;Landroid/content/res/Resources;)Ljava/lang/String;", "travelers", "w", "(Landroid/content/res/Resources;I)Ljava/lang/String;", ShareLogConstants.ROOMS, "u", "s", "g", "(Landroid/content/res/Resources;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "t", "(Landroid/content/res/Resources;)Ljava/lang/String;", "o", "name", "p", "(Ljava/lang/String;)I", "I", "(Ljava/util/List;)V", "Lkotlin/Pair;", "n", "(Lod3/c;Ljava/lang/String;Landroid/content/res/Resources;)Lkotlin/Pair;", "suggestionV4", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "m", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lod3/c;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "query", "Lfp2/m2;", "typeaheadData", "Ln0/i1;", "defaultItems", "Lxv3/o0;", "scope", "isGoogle", "Lkotlin/Lazy;", "Lqp2/e;", "googlePlacesRepository", "supportPlayback", "firstCall", "", "Lef3/c;", "removedItems", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Lfp2/m2;Ln0/i1;Lxv3/o0;Ln0/i1;Lkotlin/Lazy;ZZLandroid/content/res/Resources;Ljava/util/List;)V", "gaiIds", "l", "(Ljava/util/List;Lfp2/m2;Lxv3/o0;)V", "categorize", "showAlternatives", "C", "(Ljava/util/List;ZZZZLjava/lang/String;Landroid/content/res/Resources;)Ljava/util/List;", "q", "position", "H", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljp2/b;", "b", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfp2/y1;", "d", "Ltz2/v;", "e", "Ltz2/u;", "Lap2/g;", PhoneLaunchActivity.TAG, "Lap2/g;", "dateUtils", "Lxv3/b2;", "Lxv3/b2;", "job", "Ljava/util/List;", "getLastSuggestionsV4", "()Ljava/util/List;", "G", "lastSuggestionsV4", "Ljava/lang/String;", "rid", "Lfp2/x1;", "Lfp2/x1;", "tracker", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jp2.a */
/* loaded from: classes2.dex */
public final class C37751a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TypeaheadConfigurationV4 config;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TypeAheadRepository suggestionRepo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C27808y1 stringComposer;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC84046b2 job;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<SuggestionV4> lastSuggestionsV4;

    /* renamed from: i, reason: from kotlin metadata */
    public String rid;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C27805x1 tracker;

    /* compiled from: SuggestionManagerV4.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.viewmodel.SuggestionManagerV4$deleteRecentSearches$1", m123675f = "SuggestionManagerV4.kt", m123676l = {342}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: jp2.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f144941d;

        /* renamed from: f */
        public final /* synthetic */ List<String> f144943f;

        /* renamed from: g */
        public final /* synthetic */ TypeaheadData f144944g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<String> list, TypeaheadData typeaheadData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f144943f = list;
            this.f144944g = typeaheadData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C37751a.this.new a(this.f144943f, this.f144944g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String lineOfBusiness;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f144941d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TypeAheadRepository typeAheadRepository = C37751a.this.suggestionRepo;
                List<String> list = this.f144943f;
                TypeaheadInfoFragment typeaheadInfoFragment = this.f144944g.getTypeaheadInfoFragment();
                if ((typeaheadInfoFragment == null || (lineOfBusiness = typeaheadInfoFragment.getLineOfBusiness()) == null) && (lineOfBusiness = C37751a.this.config.getTypeaheadInfoFragment().getLineOfBusiness()) == null) {
                    lineOfBusiness = "";
                }
                String str = lineOfBusiness;
                String locale = this.f144944g.getLocale();
                String guid = this.f144944g.getGuid();
                String expUserId = this.f144944g.getExpUserId();
                if (expUserId.length() == 0) {
                    expUserId = "-1";
                }
                String str2 = expUserId;
                int siteId = this.f144944g.getSiteId();
                TypeaheadInfoFragment typeaheadInfoFragment2 = this.f144944g.getTypeaheadInfoFragment();
                boolean isDestination = typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getIsDestination() : C37751a.this.config.getTypeaheadInfoFragment().getIsDestination();
                this.f144941d = 1;
                if (typeAheadRepository.deleteRecentSearches(list, str, locale, guid, str2, siteId, isDestination, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SuggestionManagerV4.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.viewmodel.SuggestionManagerV4$getSuggestionsV4$1", m123675f = "SuggestionManagerV4.kt", m123676l = {221, 228, 271}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: jp2.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f144945d;

        /* renamed from: e */
        public int f144946e;

        /* renamed from: f */
        public boolean f144947f;

        /* renamed from: g */
        public Object f144948g;

        /* renamed from: h */
        public Object f144949h;

        /* renamed from: i */
        public long f144950i;

        /* renamed from: j */
        public int f144951j;

        /* renamed from: k */
        public final /* synthetic */ boolean f144952k;

        /* renamed from: l */
        public final /* synthetic */ boolean f144953l;

        /* renamed from: m */
        public final /* synthetic */ TypeaheadData f144954m;

        /* renamed from: n */
        public final /* synthetic */ C37751a f144955n;

        /* renamed from: o */
        public final /* synthetic */ String f144956o;

        /* renamed from: p */
        public final /* synthetic */ Lazy<C62891e> f144957p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f144958q;

        /* renamed from: r */
        public final /* synthetic */ Resources f144959r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53449i1<List<EGDSTeamTypeaheadCustomList>> f144960s;

        /* renamed from: t */
        public final /* synthetic */ List<InterfaceC24699c> f144961t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, boolean z15, TypeaheadData typeaheadData, C37751a c37751a, String str, Lazy<C62891e> lazy, InterfaceC53449i1<Boolean> interfaceC53449i1, Resources resources, InterfaceC53449i1<List<EGDSTeamTypeaheadCustomList>> interfaceC53449i12, List<InterfaceC24699c> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f144952k = z14;
            this.f144953l = z15;
            this.f144954m = typeaheadData;
            this.f144955n = c37751a;
            this.f144956o = str;
            this.f144957p = lazy;
            this.f144958q = interfaceC53449i1;
            this.f144959r = resources;
            this.f144960s = interfaceC53449i12;
            this.f144961t = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f144952k, this.f144953l, this.f144954m, this.f144955n, this.f144956o, this.f144957p, this.f144958q, this.f144959r, this.f144960s, this.f144961t, continuation);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(32:0|2|195|(1:(1:(1:(9:7|8|9|147|148|(1:151)|(11:153|(1:155)(1:156)|157|(1:159)(1:160)|161|(1:163)|164|(4:169|(2:172|170)|205|173)(1:168)|174|(1:176)(4:177|(5:180|(4:183|(3:201|185|204)(1:203)|202|181)|200|186|178)|199|187)|188)|192|193)(2:11|12))(10:13|14|15|196|124|(1:126)(1:127)|(1:129)|130|(2:138|(6:149|148|(0)|(0)|192|193)(8:144|(1:206)|147|148|(0)|(0)|192|193))|137))(2:16|17))(10:19|(1:28)(1:27)|29|(1:34)(1:33)|35|36|(1:44)|(1:46)|47|(4:49|(1:54)(1:53)|55|(2:57|146)))|58|(1:60)|61|(1:67)|68|(1:74)|75|(1:83)(1:79)|84|(1:86)(1:87)|88|(1:94)|95|(1:104)(1:99)|100|105|(1:107)(1:109)|108|110|(1:112)(1:113)|(1:115)(1:116)|117|118|197|119|120|(1:207)(7:123|196|124|(0)(0)|(0)|130|(2:132|133)(9:134|138|(2:140|142)|149|148|(0)|(0)|192|193))|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:190:0x0432, code lost:
        
            r3 = r31;
         */
        /* JADX WARN: Removed duplicated region for block: B:126:0x0295 A[Catch: IOException -> 0x0434, TryCatch #1 {IOException -> 0x0434, blocks: (B:147:0x0302, B:151:0x032b, B:153:0x0334, B:157:0x0349, B:161:0x0358, B:163:0x036e, B:166:0x0375, B:174:0x03c6, B:176:0x03cf, B:188:0x042f, B:177:0x03d7, B:178:0x03ea, B:180:0x03f0, B:181:0x0406, B:183:0x040c, B:185:0x0419, B:186:0x041d, B:187:0x042c, B:169:0x0380, B:170:0x038f, B:172:0x0395, B:124:0x0272, B:126:0x0295, B:130:0x029f, B:132:0x02a8, B:134:0x02ab, B:136:0x02b3, B:138:0x02b6, B:140:0x02cf, B:142:0x02db, B:144:0x02e7, B:149:0x031b), top: B:196:0x0272 }] */
        /* JADX WARN: Removed duplicated region for block: B:127:0x029a  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x029d  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x032b A[Catch: IOException -> 0x0434, TryCatch #1 {IOException -> 0x0434, blocks: (B:147:0x0302, B:151:0x032b, B:153:0x0334, B:157:0x0349, B:161:0x0358, B:163:0x036e, B:166:0x0375, B:174:0x03c6, B:176:0x03cf, B:188:0x042f, B:177:0x03d7, B:178:0x03ea, B:180:0x03f0, B:181:0x0406, B:183:0x040c, B:185:0x0419, B:186:0x041d, B:187:0x042c, B:169:0x0380, B:170:0x038f, B:172:0x0395, B:124:0x0272, B:126:0x0295, B:130:0x029f, B:132:0x02a8, B:134:0x02ab, B:136:0x02b3, B:138:0x02b6, B:140:0x02cf, B:142:0x02db, B:144:0x02e7, B:149:0x031b), top: B:196:0x0272 }] */
        /* JADX WARN: Removed duplicated region for block: B:153:0x0334 A[Catch: IOException -> 0x0434, TryCatch #1 {IOException -> 0x0434, blocks: (B:147:0x0302, B:151:0x032b, B:153:0x0334, B:157:0x0349, B:161:0x0358, B:163:0x036e, B:166:0x0375, B:174:0x03c6, B:176:0x03cf, B:188:0x042f, B:177:0x03d7, B:178:0x03ea, B:180:0x03f0, B:181:0x0406, B:183:0x040c, B:185:0x0419, B:186:0x041d, B:187:0x042c, B:169:0x0380, B:170:0x038f, B:172:0x0395, B:124:0x0272, B:126:0x0295, B:130:0x029f, B:132:0x02a8, B:134:0x02ab, B:136:0x02b3, B:138:0x02b6, B:140:0x02cf, B:142:0x02db, B:144:0x02e7, B:149:0x031b), top: B:196:0x0272 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r32) {
            /*
                Method dump skipped, instructions count: 1093
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: jp2.C37751a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C37751a(@NotNull TypeaheadConfigurationV4 config, @NotNull TypeAheadRepository suggestionRepo, @NotNull C27808y1 stringComposer, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(suggestionRepo, "suggestionRepo");
        Intrinsics.checkNotNullParameter(stringComposer, "stringComposer");
        this.config = config;
        this.suggestionRepo = suggestionRepo;
        this.stringComposer = stringComposer;
        this.tracking = interfaceC74590v;
        this.telemetryProvider = interfaceC74589u;
        this.dateUtils = new C5052g();
        this.lastSuggestionsV4 = C41063f.m123527n();
        this.tracker = new C27805x1(interfaceC74590v);
    }

    /* renamed from: E */
    public static /* synthetic */ List m113003E(C37751a c37751a, List list, String str, boolean z14, Resources resources, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        if ((i14 & 8) != 0) {
            resources = null;
        }
        return c37751a.m113013D(list, str, z14, resources);
    }

    /* renamed from: A */
    public final boolean m113010A(String primaryText, SuggestionV4 suggestion, InterfaceC57374c typeaheadItem) {
        FilterValue filterValueM113025m = m113025m(suggestion, typeaheadItem);
        RegionNames regionNames = suggestion.getRegionNames();
        return Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null) && filterValueM113025m != null;
    }

    /* renamed from: B */
    public final boolean m113011B(String primaryText, String secondaryText, SuggestionV4 suggestion) {
        RegionNames regionNames = suggestion.getRegionNames();
        return Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null) && Intrinsics.m123810e(secondaryText, suggestion.getRegionNames().getSecondaryDisplayName());
    }

    @NotNull
    /* renamed from: C */
    public final List<EGDSTeamTypeaheadCustomList> m113012C(@NotNull List<SuggestionV4> suggestions, boolean categorize, boolean showFullDetailsRecentSearches, boolean showAlternatives, boolean showDeleteRecentSearches, @NotNull String dateFormat, @NotNull Resources resources) {
        C37751a c37751a;
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (suggestions.isEmpty()) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        if (!categorize) {
            arrayList.addAll(m113003E(this, suggestions, null, false, null, 14, null));
            return arrayList;
        }
        Map<SuggestionV4Category, List<SuggestionV4>> mapM113036x = m113036x(suggestions);
        List<SuggestionV4> list = mapM113036x.get(SuggestionV4Category.UNKNOWN);
        if (list != null) {
            c37751a = this;
            arrayList.addAll(m113003E(c37751a, list, null, false, null, 14, null));
        } else {
            c37751a = this;
        }
        List<SuggestionV4> list2 = mapM113036x.get(SuggestionV4Category.POPULAR);
        if (list2 != null) {
            arrayList.addAll(m113003E(c37751a, list2, c37751a.m113032t(resources), false, null, 12, null));
        }
        List<SuggestionV4> list3 = mapM113036x.get(SuggestionV4Category.ALTERNATE);
        if (list3 != null) {
            arrayList.addAll(showAlternatives ? m113003E(c37751a, list3, c37751a.m113027o(resources), false, null, 12, null) : C41063f.m123527n());
        }
        List<SuggestionV4> list4 = mapM113036x.get(SuggestionV4Category.USER_HISTORY);
        if (list4 != null) {
            arrayList.addAll(c37751a.m113014F(list4, showFullDetailsRecentSearches, showDeleteRecentSearches, dateFormat, resources));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f0  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<ef3.EGDSTeamTypeaheadCustomList> m113013D(java.util.List<com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4> r28, java.lang.String r29, boolean r30, android.content.res.Resources r31) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jp2.C37751a.m113013D(java.util.List, java.lang.String, boolean, android.content.res.Resources):java.util.List");
    }

    /* renamed from: F */
    public final List<EGDSTeamTypeaheadCustomList> m113014F(List<SuggestionV4> list, boolean z14, boolean z15, String str, Resources resources) throws Resources.NotFoundException {
        Resources resources2;
        String str2 = str;
        Resources resources3 = resources;
        if (!z14) {
            return m113003E(this, list, null, z15, resources, 2, null);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((SuggestionV4) obj).getSearchDetail() != null) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List<SuggestionV4> list2 = (List) pair.m122967a();
        List list3 = (List) pair.m122968b();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (SuggestionV4 suggestionV4 : list2) {
            RegionNames regionNames = suggestionV4.getRegionNames();
            EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem = null;
            if ((regionNames != null ? regionNames.getPrimaryDisplayName() : null) == null) {
                resources2 = resources3;
            } else {
                String primaryDisplayName = suggestionV4.getRegionNames().getPrimaryDisplayName();
                String strM113023k = m113023k(suggestionV4.getRegionNames(), suggestionV4.getSearchDetail(), str2, resources3);
                String strM113022j = m113022j(suggestionV4.getRegionNames().getPrimaryDisplayName(), m113023k(suggestionV4.getRegionNames(), suggestionV4.getSearchDetail(), str2, resources3), suggestionV4.getSearchDetail(), str2, resources3);
                resources2 = resources3;
                eGDSTeamTypeaheadCustomListItem = new EGDSTeamTypeaheadCustomListItem(primaryDisplayName, strM113023k, z15, resources2.getString(C9454R.string.typeahead_delete_from_recent_searches), null, strM113022j, null, null, null, null, 976, null);
            }
            if (eGDSTeamTypeaheadCustomListItem != null) {
                arrayList4.add(eGDSTeamTypeaheadCustomListItem);
            }
            resources3 = resources2;
            str2 = str;
        }
        Resources resources4 = resources3;
        if (!arrayList4.isEmpty()) {
            arrayList3.add(new EGDSTeamTypeaheadCustomList(m113029q(resources4), arrayList4, C18515R.drawable.icon__history, null, "", 8, null));
        }
        arrayList3.addAll(m113003E(this, list3, null, z15, resources4, 2, null));
        return arrayList3;
    }

    /* renamed from: G */
    public final void m113015G(@NotNull List<SuggestionV4> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.lastSuggestionsV4 = list;
    }

    /* renamed from: H */
    public final void m113016H(@NotNull SuggestionV4 suggestion, Integer position) {
        SearchLocationFragment.Analytics analytics;
        SearchLocationAnalyticsFragment searchLocationAnalyticsFragment;
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        if (Intrinsics.m123810e(suggestion.getCategory(), SuggestionV4Category.ALTERNATE.getCategory()) || Intrinsics.m123810e(suggestion.getCategory(), SuggestionV4Category.POPULAR.getCategory())) {
            C27805x1 c27805x1 = this.tracker;
            String strValueOf = String.valueOf(this.config.getTypeaheadInfoFragment().getClient());
            SearchLocationFragment searchLocation = this.config.getSearchLocation();
            c27805x1.m82904c(strValueOf, (searchLocation == null || (analytics = searchLocation.getAnalytics()) == null || (searchLocationAnalyticsFragment = analytics.getSearchLocationAnalyticsFragment()) == null) ? null : searchLocationAnalyticsFragment.getRecommendationSelected(), this.rid, suggestion, position);
        }
    }

    /* renamed from: I */
    public final void m113017I(List<SuggestionV4> suggestions) {
        SearchLocationFragment.Analytics analytics;
        SearchLocationAnalyticsFragment searchLocationAnalyticsFragment;
        ArrayList arrayList = new ArrayList();
        for (Object obj : suggestions) {
            SuggestionV4 suggestionV4 = (SuggestionV4) obj;
            if (Intrinsics.m123810e(suggestionV4.getCategory(), SuggestionV4Category.ALTERNATE.getCategory()) || Intrinsics.m123810e(suggestionV4.getCategory(), SuggestionV4Category.POPULAR.getCategory())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C27805x1 c27805x1 = this.tracker;
        String strValueOf = String.valueOf(this.config.getTypeaheadInfoFragment().getClient());
        SearchLocationFragment searchLocation = this.config.getSearchLocation();
        c27805x1.m82905d(strValueOf, (searchLocation == null || (analytics = searchLocation.getAnalytics()) == null || (searchLocationAnalyticsFragment = analytics.getSearchLocationAnalyticsFragment()) == null) ? null : searchLocationAnalyticsFragment.getRecommendationsPresented(), this.rid, arrayList);
    }

    /* renamed from: J */
    public final void m113018J(long requestDuration, String queryStr, int siteId, String lineOfBusiness, int responseCode, String responseMessage, String responseErrorBody) {
        Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a("lob", lineOfBusiness), TuplesKt.m122991a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, String.valueOf(requestDuration)), TuplesKt.m122991a("searchTerm", String.valueOf(queryStr.length() > 0)), TuplesKt.m122991a("siteId", String.valueOf(siteId)), TuplesKt.m122991a("responseCode", String.valueOf(responseCode)), TuplesKt.m122991a("responseMessage", responseMessage), TuplesKt.m122991a("responseErrorBody", responseErrorBody));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapM123594n.entrySet()) {
            if (((String) entry.getValue()).length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        if (interfaceC74589u != null) {
            InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("ANDROID_SEARCH_LOCATION_TYPEAHEAD_DURATION", EnumC86408b.f356600e), linkedHashMap, null, null, 12, null);
        }
    }

    /* renamed from: g */
    public final String m113019g(Resources resources, String startDate, String endDate) throws Resources.NotFoundException {
        C27808y1 c27808y1 = this.stringComposer;
        String string = resources.getString(C9454R.string.search_suggestion_subtext_basic_TEMPL);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return c27808y1.m82910a(string, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate)));
    }

    /* renamed from: h */
    public final String m113020h(SearchDetail searchDetail, String startDate, String endDate, int nights, boolean withoutRoom, Resources resources) throws Resources.NotFoundException {
        if (searchDetail.getTotalTravelerCount() == null || !withoutRoom) {
            if (searchDetail.getTotalTravelerCount() == null || searchDetail.getRoomCount() == null) {
                return m113019g(resources, startDate, endDate);
            }
            String strM113031s = m113031s(resources, nights);
            String strM113035w = m113035w(resources, searchDetail.getTotalTravelerCount().intValue());
            String strM113033u = m113033u(resources, searchDetail.getRoomCount().intValue());
            C27808y1 c27808y1 = this.stringComposer;
            String string = resources.getString(C9454R.string.search_suggestion_subtext_multirooms_TEMPL);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return c27808y1.m82910a(string, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("nights", strM113031s), TuplesKt.m122991a("travelers", strM113035w), TuplesKt.m122991a(ShareLogConstants.ROOMS, strM113033u)));
        }
        return m113019g(resources, startDate, endDate) + " | " + m113031s(resources, nights) + " | " + m113035w(resources, searchDetail.getTotalTravelerCount().intValue());
    }

    /* renamed from: i */
    public final String m113021i(SearchDetail searchDetail, String startDate, String endDate, Resources resources) throws Resources.NotFoundException {
        Integer totalTravelerCount = searchDetail.getTotalTravelerCount();
        String strM113035w = totalTravelerCount != null ? m113035w(resources, totalTravelerCount.intValue()) : null;
        Integer roomCount = searchDetail.getRoomCount();
        String strM113033u = roomCount != null ? m113033u(resources, roomCount.intValue()) : null;
        if (strM113035w != null && strM113035w.length() != 0 && strM113033u != null && strM113033u.length() != 0) {
            C27808y1 c27808y1 = this.stringComposer;
            String string = resources.getString(C9454R.string.search_suggestion_subtext_date_travelers_rooms_TEMPL);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return c27808y1.m82910a(string, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("travelers", strM113035w.toString()), TuplesKt.m122991a(ShareLogConstants.ROOMS, strM113033u.toString())));
        }
        if (strM113035w == null || strM113035w.length() == 0) {
            C27808y1 c27808y12 = this.stringComposer;
            String string2 = resources.getString(C9454R.string.search_suggestion_subtext_date_TEMPL);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return c27808y12.m82910a(string2, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate)));
        }
        C27808y1 c27808y13 = this.stringComposer;
        String string3 = resources.getString(C9454R.string.search_suggestion_subtext_date_travelers_TEMPL);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return c27808y13.m82910a(string3, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("travelers", strM113035w.toString())));
    }

    /* renamed from: j */
    public final String m113022j(String primaryText, String subText, SearchDetail searchDetail, String dateFormat, Resources resources) {
        String strM232862a;
        if (primaryText != null && primaryText.length() != 0 && subText != null && subText.length() != 0) {
            Triple<String, String, Integer> tripleM23925d = this.dateUtils.m23925d(searchDetail != null ? searchDetail.getStartDate() : null, searchDetail != null ? searchDetail.getEndDate() : null, dateFormat);
            String strM122985a = tripleM23925d.m122985a();
            String strM122986b = tripleM23925d.m122986b();
            if (strM122985a != null && strM122985a.length() != 0 && strM122986b != null && strM122986b.length() != 0 && (strM232862a = C73823s.f298277a.m232862a(resources, strM122985a, strM122986b)) != null) {
                return primaryText + " " + C41405k.m130407J(subText, m113019g(resources, strM122985a, strM122986b), strM232862a, false, 4, null);
            }
        }
        return null;
    }

    /* renamed from: k */
    public final String m113023k(RegionNames regionNames, SearchDetail searchDetail, String dateFormat, Resources resources) throws Resources.NotFoundException {
        if (searchDetail == null) {
            String secondaryDisplayName = regionNames.getSecondaryDisplayName();
            if (secondaryDisplayName == null || secondaryDisplayName.length() == 0) {
                return null;
            }
            return secondaryDisplayName;
        }
        Triple<String, String, Integer> tripleM23925d = this.dateUtils.m23925d(searchDetail.getStartDate(), searchDetail.getEndDate(), dateFormat);
        String strM122985a = tripleM23925d.m122985a();
        String strM122986b = tripleM23925d.m122986b();
        int iIntValue = tripleM23925d.m122987c().intValue();
        Integer roomCount = searchDetail.getRoomCount();
        int iIntValue2 = roomCount != null ? roomCount.intValue() : 0;
        boolean z14 = this.config.getIsBasicTravelerSelector() || iIntValue2 == 0;
        if (strM122985a != null && strM122986b != null) {
            return this.config.getIsFullDetailsRecentSearchesReformatOn() ? m113021i(searchDetail, strM122985a, strM122986b, resources) : m113020h(searchDetail, strM122985a, strM122986b, iIntValue, z14, resources);
        }
        if (searchDetail.getTotalTravelerCount() != null && z14) {
            return m113035w(resources, searchDetail.getTotalTravelerCount().intValue());
        }
        if (searchDetail.getTotalTravelerCount() == null || iIntValue2 <= 0) {
            return null;
        }
        String strM113035w = m113035w(resources, searchDetail.getTotalTravelerCount().intValue());
        String strM113033u = m113033u(resources, iIntValue2);
        C27808y1 c27808y1 = this.stringComposer;
        String string = resources.getString(C9454R.string.search_suggestion_subtext_multirooms_dateless_TEMPL);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return c27808y1.m82910a(string, C41077t.m123594n(TuplesKt.m122991a("travelers", strM113035w), TuplesKt.m122991a(ShareLogConstants.ROOMS, strM113033u)));
    }

    /* renamed from: l */
    public final void m113024l(@NotNull List<String> gaiIds, @NotNull TypeaheadData typeaheadData, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(gaiIds, "gaiIds");
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(scope, "scope");
        C84086k.m264625d(scope, null, null, new a(gaiIds, typeaheadData, null), 3, null);
    }

    /* renamed from: m */
    public final FilterValue m113025m(@NotNull SuggestionV4 suggestionV4, @NotNull InterfaceC57374c typeaheadItem) {
        FilterRefinement filterRefinement;
        List<FilterValue> arrayOfValues;
        Object next;
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        List<FilterRefinement> filterRefinements = suggestionV4.getFilterRefinements();
        Object obj = null;
        if (filterRefinements != null) {
            Iterator<T> it = filterRefinements.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((FilterRefinement) next).getCategory().getExternalId(), FilterCategoryValue.POPULAR_FILTER.getId())) {
                    break;
                }
            }
            filterRefinement = (FilterRefinement) next;
        } else {
            filterRefinement = null;
        }
        if (filterRefinement == null || (arrayOfValues = filterRefinement.getArrayOfValues()) == null) {
            return null;
        }
        Iterator<T> it4 = arrayOfValues.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            if (Intrinsics.m123810e(((FilterValue) next2).getDisplayName(), typeaheadItem.getSubtext())) {
                obj = next2;
                break;
            }
        }
        return (FilterValue) obj;
    }

    @NotNull
    /* renamed from: n */
    public final Pair<SuggestionV4, Integer> m113026n(@NotNull InterfaceC57374c typeaheadItem, @NotNull String dateFormat, @NotNull Resources resources) {
        SuggestionV4 suggestionV4Copy$default;
        String str;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        String dateFormat2 = dateFormat;
        Intrinsics.checkNotNullParameter(dateFormat2, "dateFormat");
        Resources resources2 = resources;
        Intrinsics.checkNotNullParameter(resources2, "resources");
        String text = typeaheadItem.getText();
        String subtext = typeaheadItem.getSubtext();
        if (subtext == null) {
            subtext = "";
        }
        String str2 = subtext;
        Iterator<T> it = this.lastSuggestionsV4.iterator();
        while (true) {
            suggestionV4Copy$default = null;
            if (!it.hasNext()) {
                str = str2;
                next = null;
                break;
            }
            next = it.next();
            SuggestionV4 suggestionV4 = (SuggestionV4) next;
            if (m113011B(text, str2, suggestionV4)) {
                str = str2;
                break;
            }
            String str3 = text;
            str = str2;
            text = str3;
            if (m113037y(str3, str, suggestionV4, dateFormat2, resources2) || m113010A(text, suggestionV4, typeaheadItem)) {
                break;
            }
            dateFormat2 = dateFormat;
            resources2 = resources;
            str2 = str;
        }
        SuggestionV4 suggestionV42 = (SuggestionV4) next;
        Integer numValueOf = suggestionV42 != null ? Integer.valueOf(this.lastSuggestionsV4.indexOf(suggestionV42)) : null;
        if (suggestionV42 == null) {
            Iterator<T> it4 = this.lastSuggestionsV4.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                if (m113038z(text, str, (SuggestionV4) next2)) {
                    break;
                }
            }
            SuggestionV4 suggestionV43 = (SuggestionV4) next2;
            if (suggestionV43 != null) {
                numValueOf = Integer.valueOf(this.lastSuggestionsV4.indexOf(suggestionV43));
            }
            if (suggestionV43 != null) {
                ListingProps listingProps = suggestionV43.getListingProps();
                String str4 = str;
                RegionNames regionNames = new RegionNames(text, listingProps != null ? listingProps.getListingId() : null, null, null, text, str4);
                str = str4;
                ListingProps listingProps2 = suggestionV43.getListingProps();
                suggestionV4Copy$default = SuggestionV4.copy$default(suggestionV43, null, null, null, null, regionNames, null, null, null, null, listingProps2 != null ? listingProps2.getExpediaId() : null, null, null, null, null, null, null, null, 130543, null);
            }
            suggestionV42 = suggestionV4Copy$default;
        }
        if (suggestionV42 == null) {
            suggestionV42 = new SuggestionV4("", null, "", null, new RegionNames(text, text, text, null, text, str), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, 122888, null);
        }
        return new Pair<>(suggestionV42, numValueOf);
    }

    /* renamed from: o */
    public final String m113027o(Resources resources) throws Resources.NotFoundException {
        String string = resources.getString(C9454R.string.search_suggestion_title_people_also_searched);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* renamed from: p */
    public final int m113028p(String name) {
        EnumEntries<EnumC27775n2> enumEntriesM82747b = EnumC27775n2.m82747b();
        if (enumEntriesM82747b == null || !enumEntriesM82747b.isEmpty()) {
            Iterator<EnumC27775n2> it = enumEntriesM82747b.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m123810e(it.next().name(), name)) {
                    return EnumC27775n2.valueOf(name).getId();
                }
            }
        }
        return EnumC27775n2.f102705f.getId();
    }

    @NotNull
    /* renamed from: q */
    public final String m113029q(@NotNull Resources resources) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(resources, "resources");
        String string = resources.getString(C9454R.string.search_suggestion_title_recent_searches);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* renamed from: r */
    public final String m113030r(Coordinates coordinates) {
        if (coordinates == null) {
            return null;
        }
        return coordinates.getLat() + "," + coordinates.getLong();
    }

    /* renamed from: s */
    public final String m113031s(Resources resources, int nights) throws Resources.NotFoundException {
        String quantityString = resources.getQuantityString(C9454R.plurals.number_of_nights_TEMPL, nights, Integer.valueOf(nights));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    /* renamed from: t */
    public final String m113032t(Resources resources) throws Resources.NotFoundException {
        String string = resources.getString(C9454R.string.search_suggestion_title_popular_destinations);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* renamed from: u */
    public final String m113033u(Resources resources, int rooms) throws Resources.NotFoundException {
        String quantityString = resources.getQuantityString(C9454R.plurals.number_of_rooms_TEMPL, rooms, Integer.valueOf(rooms));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    /* renamed from: v */
    public final void m113034v(@NotNull String query, @NotNull TypeaheadData typeaheadData, @NotNull InterfaceC53449i1<List<EGDSTeamTypeaheadCustomList>> defaultItems, @NotNull InterfaceC84103o0 scope, @NotNull InterfaceC53449i1<Boolean> isGoogle, @NotNull Lazy<C62891e> googlePlacesRepository, boolean supportPlayback, boolean firstCall, @NotNull Resources resources, @NotNull List<InterfaceC24699c> removedItems) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(defaultItems, "defaultItems");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(isGoogle, "isGoogle");
        Intrinsics.checkNotNullParameter(googlePlacesRepository, "googlePlacesRepository");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(removedItems, "removedItems");
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(scope, null, null, new b(firstCall, supportPlayback, typeaheadData, this, query, googlePlacesRepository, isGoogle, resources, defaultItems, removedItems, null), 3, null);
    }

    /* renamed from: w */
    public final String m113035w(Resources resources, int travelers) throws Resources.NotFoundException {
        String quantityString = resources.getQuantityString(C9454R.plurals.number_of_travelers_TEMPL, travelers, Integer.valueOf(travelers));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    /* renamed from: x */
    public final Map<SuggestionV4Category, List<SuggestionV4>> m113036x(List<SuggestionV4> suggestions) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : suggestions) {
            SuggestionV4Category suggestionCategory = SuggestionV4Category.INSTANCE.toSuggestionCategory(((SuggestionV4) obj).getCategory());
            Object arrayList = linkedHashMap.get(suggestionCategory);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(suggestionCategory, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    /* renamed from: y */
    public final boolean m113037y(String primaryText, String secondaryText, SuggestionV4 suggestion, String dateFormat, Resources resources) {
        RegionNames regionNames = suggestion.getRegionNames();
        if (Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null)) {
            return Intrinsics.m123810e(secondaryText, suggestion.getRegionNames().getSecondaryDisplayName()) || Intrinsics.m123810e(secondaryText, m113023k(suggestion.getRegionNames(), suggestion.getSearchDetail(), dateFormat, resources));
        }
        return false;
    }

    /* renamed from: z */
    public final boolean m113038z(String text, String subText, SuggestionV4 suggestion) {
        ListingProps listingProps = suggestion.getListingProps();
        return Intrinsics.m123810e(text, listingProps != null ? listingProps.getHeadline() : null) && Intrinsics.m123810e(subText, suggestion.getListingProps().getBaseLocation());
    }
}
