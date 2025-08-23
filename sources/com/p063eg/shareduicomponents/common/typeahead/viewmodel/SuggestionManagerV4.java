package com.p063eg.shareduicomponents.common.typeahead.viewmodel;

import android.content.res.Resources;
import com.expedia.android.maps.api.Bounds;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.C9064R;
import com.p063eg.shareduicomponents.common.typeahead.TypeAheadUtilsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadData;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadIcons;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRepository;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.FilterCategory;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.FilterCategoryValue;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.FilterRefinement;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.FilterValue;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.ListingProps;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SearchDetail;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4Category;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.TypeAheadRepository;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import od3.EGDSTypeaheadList;
import od3.EGDSTypeaheadListItem;
import od3.InterfaceC57374c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SuggestionManagerV4.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ7\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0 *\b\u0012\u0004\u0012\u00020\u000b0 2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J/\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0 2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b'\u0010(J3\u0010-\u001a\u0004\u0018\u00010\b2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010.J/\u00101\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0 0/2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0 H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b3\u00104J?\u0010:\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\b2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010<\u001a\u000207H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010?\u001a\u000207H\u0002¢\u0006\u0004\b@\u0010>J\u001f\u0010A\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\bA\u0010>J'\u0010B\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bD\u00104J\u0017\u0010E\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bE\u00104J\u0019\u0010G\u001a\u0002072\b\u0010F\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bG\u0010HJ%\u0010I\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\bM\u0010NJ\u0095\u0001\u0010b\u001a\u00020`2\u0006\u0010O\u001a\u00020\b2\u0006\u0010Q\u001a\u00020P2\u0012\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0 0R2\u0006\u0010U\u001a\u00020T2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\r0R2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0W2\u0006\u0010Z\u001a\u00020\r2\b\b\u0002\u0010[\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010]2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_¢\u0006\u0004\bb\u0010cJK\u0010h\u001a\b\u0012\u0004\u0012\u00020\"0 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0 2\u0006\u0010d\u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\bf\u0010gR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010iR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010jR\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR.\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000b0 8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bn\u0010o\u0012\u0004\bt\u0010u\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0018\u0010v\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010w¨\u0006x"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/viewmodel/SuggestionManagerV4;", "", "Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadConfigurationV4;", "config", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadRepository;", "suggestionRepo", "<init>", "(Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadConfigurationV4;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadRepository;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "subText", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "suggestion", "", "isListingPropsConditionMet", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;)Z", "primaryText", "secondaryText", "isSimpleConditionMet", "dateFormat", "Landroid/content/res/Resources;", "resources", "isHistorySearchesConditionMet", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;Ljava/lang/String;Landroid/content/res/Resources;)Z", "Lod3/c;", "typeaheadItem", "isPopularFilterConditionMet", "(Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;Lod3/c;)Z", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", "coordinates", "getLsLatLong", "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;)Ljava/lang/String;", "", "showRecentSearches", "Lod3/d;", "mapUserHistorySuggestions", "(Ljava/util/List;ZLjava/lang/String;Landroid/content/res/Resources;)Ljava/util/List;", "suggestions", "title", "mapSuggestionsWithoutSearchDetailsV4", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/RegionNames;", "regionNames", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SearchDetail;", "searchDetail", "composeHistoryTypeaheadListItemSubtext", "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/RegionNames;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SearchDetail;Ljava/lang/String;Landroid/content/res/Resources;)Ljava/lang/String;", "", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4Category;", "groupSuggestionsByCategoryV4", "(Ljava/util/List;)Ljava/util/Map;", "getHistorySearchSuggestionTitle", "(Landroid/content/res/Resources;)Ljava/lang/String;", "startDate", "endDate", "", "nights", "withoutRoom", "composeHistoryItemSubtextWhenCorrectDates", "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SearchDetail;Ljava/lang/String;Ljava/lang/String;IZLandroid/content/res/Resources;)Ljava/lang/String;", "travelers", "getTravelersStr", "(Landroid/content/res/Resources;I)Ljava/lang/String;", ShareLogConstants.ROOMS, "getRoomsStr", "getNightsStr", "composeBasicSubtext", "(Landroid/content/res/Resources;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getPopularDestinationsTitle", "getAlternativeDestinationTitle", "name", "getDrawableIdByName", "(Ljava/lang/String;)I", "findSelectedSuggestionsV4", "(Lod3/c;Ljava/lang/String;Landroid/content/res/Resources;)Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "suggestionV4", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/FilterValue;", "findPopularFilter", "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;Lod3/c;)Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/FilterValue;", "query", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "typeaheadData", "Ln0/i1;", "defaultItems", "Lxv3/o0;", "scope", "isGoogle", "Lkotlin/Lazy;", "Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRepository;", "googlePlacesRepository", "supportPlayback", "firstCall", "regionId", "Lcom/expedia/android/maps/api/Bounds;", "visibleBounds", "Lkotlin/Function0;", "", "onDone", "getSuggestionsV4", "(Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;Ln0/i1;Lxv3/o0;Ln0/i1;Lkotlin/Lazy;ZZLandroid/content/res/Resources;Ljava/lang/String;Lcom/expedia/android/maps/api/Bounds;Lkotlin/jvm/functions/Function0;)V", "categorize", "showAlternatives", "mapSuggestionsToEGDSTypeaheadListsV4$common_productionRelease", "(Ljava/util/List;ZZZLjava/lang/String;Landroid/content/res/Resources;)Ljava/util/List;", "mapSuggestionsToEGDSTypeaheadListsV4", "Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadConfigurationV4;", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadRepository;", "Lxv3/b2;", "job", "Lxv3/b2;", "lastSuggestionsV4", "Ljava/util/List;", "getLastSuggestionsV4$common_productionRelease", "()Ljava/util/List;", "setLastSuggestionsV4$common_productionRelease", "(Ljava/util/List;)V", "getLastSuggestionsV4$common_productionRelease$annotations", "()V", "rid", "Ljava/lang/String;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
public final class SuggestionManagerV4 {
    public static final int $stable = 8;

    @NotNull
    private final TypeaheadConfigurationV4 config;
    private InterfaceC84046b2 job;

    @NotNull
    private List<SuggestionV4> lastSuggestionsV4;
    private String rid;

    @NotNull
    private final TypeAheadRepository suggestionRepo;

    /* compiled from: SuggestionManagerV4.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.typeahead.viewmodel.SuggestionManagerV4$getSuggestionsV4$1", m123675f = "SuggestionManagerV4.kt", m123676l = {183, 189, 223}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.common.typeahead.viewmodel.SuggestionManagerV4$getSuggestionsV4$1 */
    public static final class C91171 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC53449i1<List<EGDSTypeaheadList>> $defaultItems;
        final /* synthetic */ boolean $firstCall;
        final /* synthetic */ Lazy<GooglePlacesRepository> $googlePlacesRepository;
        final /* synthetic */ InterfaceC53449i1<Boolean> $isGoogle;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ String $query;
        final /* synthetic */ String $regionId;
        final /* synthetic */ Resources $resources;
        final /* synthetic */ boolean $supportPlayback;
        final /* synthetic */ TypeaheadData $typeaheadData;
        final /* synthetic */ Bounds $visibleBounds;
        int I$0;
        int I$1;
        Object L$0;
        boolean Z$0;
        int label;
        final /* synthetic */ SuggestionManagerV4 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C91171(boolean z14, boolean z15, TypeaheadData typeaheadData, SuggestionManagerV4 suggestionManagerV4, String str, String str2, Lazy<GooglePlacesRepository> lazy, Bounds bounds, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0, Resources resources, InterfaceC53449i1<List<EGDSTypeaheadList>> interfaceC53449i12, Continuation<? super C91171> continuation) {
            super(2, continuation);
            this.$firstCall = z14;
            this.$supportPlayback = z15;
            this.$typeaheadData = typeaheadData;
            this.this$0 = suggestionManagerV4;
            this.$query = str;
            this.$regionId = str2;
            this.$googlePlacesRepository = lazy;
            this.$visibleBounds = bounds;
            this.$isGoogle = interfaceC53449i1;
            this.$onDone = function0;
            this.$resources = resources;
            this.$defaultItems = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C91171(this.$firstCall, this.$supportPlayback, this.$typeaheadData, this.this$0, this.$query, this.$regionId, this.$googlePlacesRepository, this.$visibleBounds, this.$isGoogle, this.$onDone, this.$resources, this.$defaultItems, continuation);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(35:0|2|176|(1:(1:(1:(9:7|8|9|142|143|(8:146|(1:148)(1:149)|150|(1:152)(1:153)|154|(1:156)|(1:158)(4:159|(2:162|160)|180|163)|164)|165|171|172)(2:13|14))(6:15|16|17|177|124|(2:134|(6:144|143|(0)|165|171|172)(3:138|(7:141|142|143|(0)|165|171|172)|140))(3:133|127|128)))(2:18|19))(13:21|(1:30)(1:29)|31|(1:36)(1:35)|37|38|(1:44)|(1:46)|47|(0)(5:49|(1:51)(1:52)|53|(1:55)|140)|165|171|172)|56|(1:58)|59|(1:63)|64|(1:70)|71|(1:79)(1:75)|80|(1:82)(1:83)|84|(1:90)|(1:92)(1:93)|94|(1:102)(1:98)|103|(1:105)(1:107)|106|108|(1:110)(1:112)|111|(1:114)(1:116)|115|117|118|178|119|120|(6:123|177|124|(1:126)(9:131|134|(1:136)|144|143|(0)|165|171|172)|127|128)|140|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:166:0x034e, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:167:0x034f, code lost:
        
            r3 = r27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:168:0x0352, code lost:
        
            r3 = r27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:173:0x0366, code lost:
        
            r3.$onDone.invoke();
         */
        /* JADX WARN: Code restructure failed: missing block: B:174:0x036b, code lost:
        
            throw r0;
         */
        /* JADX WARN: Removed duplicated region for block: B:146:0x02c4 A[Catch: all -> 0x0246, IOException -> 0x0354, TryCatch #0 {all -> 0x0246, blocks: (B:142:0x029a, B:146:0x02c4, B:150:0x02d7, B:154:0x02e6, B:156:0x02f4, B:164:0x033e, B:159:0x02fa, B:160:0x030b, B:162:0x0311, B:169:0x0354, B:124:0x0236, B:126:0x023e, B:131:0x0249, B:133:0x0251, B:134:0x0254, B:136:0x026d, B:138:0x0279, B:144:0x02b4), top: B:176:0x000f }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 876
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.typeahead.viewmodel.SuggestionManagerV4.C91171.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C91171) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public SuggestionManagerV4(@NotNull TypeaheadConfigurationV4 config, @NotNull TypeAheadRepository suggestionRepo) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(suggestionRepo, "suggestionRepo");
        this.config = config;
        this.suggestionRepo = suggestionRepo;
        this.lastSuggestionsV4 = C41063f.m123527n();
    }

    private final String composeBasicSubtext(Resources resources, String startDate, String endDate) throws Resources.NotFoundException {
        String string = resources.getString(C9064R.string.search_suggestion_subtext_basic_TEMPL);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return TypeAheadUtilsKt.composeString(string, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate)));
    }

    private final String composeHistoryItemSubtextWhenCorrectDates(SearchDetail searchDetail, String startDate, String endDate, int nights, boolean withoutRoom, Resources resources) throws Resources.NotFoundException {
        if (searchDetail.getTotalTravelerCount() == null || !withoutRoom) {
            if (searchDetail.getTotalTravelerCount() == null || searchDetail.getRoomCount() == null) {
                return composeBasicSubtext(resources, startDate, endDate);
            }
            String nightsStr = getNightsStr(resources, nights);
            String travelersStr = getTravelersStr(resources, searchDetail.getTotalTravelerCount().intValue());
            String roomsStr = getRoomsStr(resources, searchDetail.getRoomCount().intValue());
            String string = resources.getString(C9064R.string.search_suggestion_subtext_multirooms_TEMPL);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return TypeAheadUtilsKt.composeString(string, C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("nights", nightsStr), TuplesKt.m122991a("travelers", travelersStr), TuplesKt.m122991a(ShareLogConstants.ROOMS, roomsStr)));
        }
        return composeBasicSubtext(resources, startDate, endDate) + " | " + getNightsStr(resources, nights) + " | " + getTravelersStr(resources, searchDetail.getTotalTravelerCount().intValue());
    }

    private final String composeHistoryTypeaheadListItemSubtext(RegionNames regionNames, SearchDetail searchDetail, String dateFormat, Resources resources) throws Resources.NotFoundException {
        if (searchDetail == null) {
            String secondaryDisplayName = regionNames.getSecondaryDisplayName();
            if (secondaryDisplayName == null || secondaryDisplayName.length() == 0) {
                return null;
            }
            return secondaryDisplayName;
        }
        Triple<String, String, Integer> formattedStartEndDateWithDiff = TypeAheadUtilsKt.getFormattedStartEndDateWithDiff(searchDetail.getStartDate(), searchDetail.getEndDate(), dateFormat);
        String strM122985a = formattedStartEndDateWithDiff.m122985a();
        String strM122986b = formattedStartEndDateWithDiff.m122986b();
        int iIntValue = formattedStartEndDateWithDiff.m122987c().intValue();
        Integer roomCount = searchDetail.getRoomCount();
        int iIntValue2 = roomCount != null ? roomCount.intValue() : 0;
        boolean z14 = this.config.isBasicTravelerSelector() || iIntValue2 == 0;
        if (strM122985a != null && strM122986b != null) {
            return composeHistoryItemSubtextWhenCorrectDates(searchDetail, strM122985a, strM122986b, iIntValue, z14, resources);
        }
        if (searchDetail.getTotalTravelerCount() != null && z14) {
            return getTravelersStr(resources, searchDetail.getTotalTravelerCount().intValue());
        }
        if (searchDetail.getTotalTravelerCount() == null || iIntValue2 <= 0) {
            return null;
        }
        String travelersStr = getTravelersStr(resources, searchDetail.getTotalTravelerCount().intValue());
        String roomsStr = getRoomsStr(resources, iIntValue2);
        String string = resources.getString(C9064R.string.search_suggestion_subtext_multirooms_dateless_TEMPL);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return TypeAheadUtilsKt.composeString(string, C41077t.m123594n(TuplesKt.m122991a("travelers", travelersStr), TuplesKt.m122991a(ShareLogConstants.ROOMS, roomsStr)));
    }

    private final String getAlternativeDestinationTitle(Resources resources) throws Resources.NotFoundException {
        String string = resources.getString(C9064R.string.search_suggestion_title_people_also_searched);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final int getDrawableIdByName(String name) {
        EnumEntries<TypeaheadIcons> entries;
        if (name != null && ((entries = TypeaheadIcons.getEntries()) == null || !entries.isEmpty())) {
            Iterator<TypeaheadIcons> it = entries.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m123810e(it.next().name(), name)) {
                    return TypeaheadIcons.valueOf(name).getId();
                }
            }
        }
        return TypeaheadIcons.CITY.getId();
    }

    private final String getHistorySearchSuggestionTitle(Resources resources) throws Resources.NotFoundException {
        String string = resources.getString(C9064R.string.search_suggestion_title_recent_searches);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLsLatLong(Coordinates coordinates) {
        if (coordinates == null) {
            return null;
        }
        return coordinates.getLat() + "," + coordinates.getLong();
    }

    private final String getNightsStr(Resources resources, int nights) throws Resources.NotFoundException {
        String quantityString = resources.getQuantityString(C9064R.plurals.number_of_nights_TEMPL, nights, Integer.valueOf(nights));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    private final String getPopularDestinationsTitle(Resources resources) throws Resources.NotFoundException {
        String string = resources.getString(C9064R.string.search_suggestion_title_popular_destinations);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final String getRoomsStr(Resources resources, int rooms) throws Resources.NotFoundException {
        String quantityString = resources.getQuantityString(C9064R.plurals.number_of_rooms_TEMPL, rooms, Integer.valueOf(rooms));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static /* synthetic */ void getSuggestionsV4$default(SuggestionManagerV4 suggestionManagerV4, String str, TypeaheadData typeaheadData, InterfaceC53449i1 interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i12, Lazy lazy, boolean z14, boolean z15, Resources resources, String str2, Bounds bounds, Function0 function0, int i14, Object obj) {
        Bounds bounds2;
        SuggestionManagerV4 suggestionManagerV42;
        String str3;
        TypeaheadData typeaheadData2;
        InterfaceC53449i1 interfaceC53449i13;
        InterfaceC84103o0 interfaceC84103o02;
        InterfaceC53449i1 interfaceC53449i14;
        Lazy lazy2;
        boolean z16;
        Resources resources2;
        Function0 function02;
        boolean z17 = (i14 & 128) != 0 ? false : z15;
        String str4 = (i14 & 512) != 0 ? null : str2;
        if ((i14 & 1024) != 0) {
            bounds2 = null;
            str3 = str;
            typeaheadData2 = typeaheadData;
            interfaceC53449i13 = interfaceC53449i1;
            interfaceC84103o02 = interfaceC84103o0;
            interfaceC53449i14 = interfaceC53449i12;
            lazy2 = lazy;
            z16 = z14;
            resources2 = resources;
            function02 = function0;
            suggestionManagerV42 = suggestionManagerV4;
        } else {
            bounds2 = bounds;
            suggestionManagerV42 = suggestionManagerV4;
            str3 = str;
            typeaheadData2 = typeaheadData;
            interfaceC53449i13 = interfaceC53449i1;
            interfaceC84103o02 = interfaceC84103o0;
            interfaceC53449i14 = interfaceC53449i12;
            lazy2 = lazy;
            z16 = z14;
            resources2 = resources;
            function02 = function0;
        }
        suggestionManagerV42.getSuggestionsV4(str3, typeaheadData2, interfaceC53449i13, interfaceC84103o02, interfaceC53449i14, lazy2, z16, z17, resources2, str4, bounds2, function02);
    }

    private final String getTravelersStr(Resources resources, int travelers) throws Resources.NotFoundException {
        String quantityString = resources.getQuantityString(C9064R.plurals.number_of_travelers_TEMPL, travelers, Integer.valueOf(travelers));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    private final Map<SuggestionV4Category, List<SuggestionV4>> groupSuggestionsByCategoryV4(List<SuggestionV4> suggestions) {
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

    private final boolean isHistorySearchesConditionMet(String primaryText, String secondaryText, SuggestionV4 suggestion, String dateFormat, Resources resources) {
        RegionNames regionNames = suggestion.getRegionNames();
        if (Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null)) {
            return Intrinsics.m123810e(secondaryText, suggestion.getRegionNames().getSecondaryDisplayName()) || Intrinsics.m123810e(secondaryText, composeHistoryTypeaheadListItemSubtext(suggestion.getRegionNames(), suggestion.getSearchDetail(), dateFormat, resources));
        }
        return false;
    }

    private final boolean isListingPropsConditionMet(String text, String subText, SuggestionV4 suggestion) {
        ListingProps listingProps = suggestion.getListingProps();
        return Intrinsics.m123810e(text, listingProps != null ? listingProps.getHeadline() : null) && Intrinsics.m123810e(subText, suggestion.getListingProps().getBaseLocation());
    }

    private final boolean isPopularFilterConditionMet(String primaryText, SuggestionV4 suggestion, InterfaceC57374c typeaheadItem) {
        FilterValue filterValueFindPopularFilter = findPopularFilter(suggestion, typeaheadItem);
        RegionNames regionNames = suggestion.getRegionNames();
        return Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null) && filterValueFindPopularFilter != null;
    }

    private final boolean isSimpleConditionMet(String primaryText, String secondaryText, SuggestionV4 suggestion) {
        RegionNames regionNames = suggestion.getRegionNames();
        return Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null) && Intrinsics.m123810e(secondaryText, suggestion.getRegionNames().getSecondaryDisplayName());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<od3.EGDSTypeaheadList> mapSuggestionsWithoutSearchDetailsV4(java.util.List<com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4> r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.typeahead.viewmodel.SuggestionManagerV4.mapSuggestionsWithoutSearchDetailsV4(java.util.List, java.lang.String):java.util.List");
    }

    public static /* synthetic */ List mapSuggestionsWithoutSearchDetailsV4$default(SuggestionManagerV4 suggestionManagerV4, List list, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        return suggestionManagerV4.mapSuggestionsWithoutSearchDetailsV4(list, str);
    }

    private final List<EGDSTypeaheadList> mapUserHistorySuggestions(List<SuggestionV4> list, boolean z14, String str, Resources resources) {
        if (!z14) {
            return C41063f.m123527n();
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
        List list2 = (List) pair.m122967a();
        List list3 = (List) pair.m122968b();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = list2.iterator();
        while (true) {
            EGDSTypeaheadListItem eGDSTypeaheadListItem = null;
            if (!it.hasNext()) {
                break;
            }
            SuggestionV4 suggestionV4 = (SuggestionV4) it.next();
            RegionNames regionNames = suggestionV4.getRegionNames();
            if ((regionNames != null ? regionNames.getPrimaryDisplayName() : null) != null) {
                eGDSTypeaheadListItem = new EGDSTypeaheadListItem(suggestionV4.getRegionNames().getPrimaryDisplayName(), composeHistoryTypeaheadListItemSubtext(suggestionV4.getRegionNames(), suggestionV4.getSearchDetail(), str, resources), null, 4, null);
            }
            if (eGDSTypeaheadListItem != null) {
                arrayList4.add(eGDSTypeaheadListItem);
            }
        }
        if (!arrayList4.isEmpty()) {
            arrayList3.add(new EGDSTypeaheadList(getHistorySearchSuggestionTitle(resources), arrayList4, C18515R.drawable.icon__history, null, "", 8, null));
        }
        arrayList3.addAll(mapSuggestionsWithoutSearchDetailsV4$default(this, list3, null, 2, null));
        return arrayList3;
    }

    public final FilterValue findPopularFilter(@NotNull SuggestionV4 suggestionV4, @NotNull InterfaceC57374c typeaheadItem) {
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
                FilterCategory category = ((FilterRefinement) next).getCategory();
                if (Intrinsics.m123810e(category != null ? category.getExternalId() : null, FilterCategoryValue.POPULAR_FILTER.getId())) {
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
    public final SuggestionV4 findSelectedSuggestionsV4(@NotNull InterfaceC57374c typeaheadItem, @NotNull String dateFormat, @NotNull Resources resources) {
        SuggestionV4 suggestionV4Copy;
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
            suggestionV4Copy = null;
            if (!it.hasNext()) {
                str = str2;
                next = null;
                break;
            }
            next = it.next();
            SuggestionV4 suggestionV4 = (SuggestionV4) next;
            if (isSimpleConditionMet(text, str2, suggestionV4)) {
                str = str2;
                break;
            }
            String str3 = text;
            str = str2;
            text = str3;
            if (isHistorySearchesConditionMet(str3, str, suggestionV4, dateFormat2, resources2) || isPopularFilterConditionMet(text, suggestionV4, typeaheadItem)) {
                break;
            }
            dateFormat2 = dateFormat;
            resources2 = resources;
            str2 = str;
        }
        SuggestionV4 suggestionV42 = (SuggestionV4) next;
        if (suggestionV42 == null) {
            Iterator<T> it4 = this.lastSuggestionsV4.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                if (isListingPropsConditionMet(text, str, (SuggestionV4) next2)) {
                    break;
                }
            }
            SuggestionV4 suggestionV43 = (SuggestionV4) next2;
            if (suggestionV43 != null) {
                ListingProps listingProps = suggestionV43.getListingProps();
                String str4 = str;
                RegionNames regionNames = new RegionNames(text, listingProps != null ? listingProps.getListingId() : null, null, null, text, str4);
                str = str4;
                ListingProps listingProps2 = suggestionV43.getListingProps();
                suggestionV4Copy = suggestionV43.copy((63487 & 1) != 0 ? suggestionV43.gaiaId : null, (63487 & 2) != 0 ? suggestionV43.category : null, (63487 & 4) != 0 ? suggestionV43.type : null, (63487 & 8) != 0 ? suggestionV43.imageUrl : null, (63487 & 16) != 0 ? suggestionV43.regionNames : regionNames, (63487 & 32) != 0 ? suggestionV43.essId : null, (63487 & 64) != 0 ? suggestionV43.coordinates : null, (63487 & 128) != 0 ? suggestionV43.hierarchyInfo : null, (63487 & 256) != 0 ? suggestionV43.isMinorAirport : null, (63487 & 512) != 0 ? suggestionV43.hotelId : listingProps2 != null ? listingProps2.getExpediaId() : null, (63487 & 1024) != 0 ? suggestionV43.cityId : null, (63487 & 2048) != 0 ? suggestionV43.searchDetail : null, (63487 & 4096) != 0 ? suggestionV43.filterRefinements : null, (63487 & Segment.SIZE) != 0 ? suggestionV43.listingProps : null, (63487 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? suggestionV43.googlePrediction : null, (63487 & 32768) != 0 ? suggestionV43.filterValue : null);
            }
            suggestionV42 = suggestionV4Copy;
        }
        return suggestionV42 == null ? new SuggestionV4("", null, "", null, new RegionNames(text, text, text, null, text, str), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, 57352, null) : suggestionV42;
    }

    @NotNull
    public final List<SuggestionV4> getLastSuggestionsV4$common_productionRelease() {
        return this.lastSuggestionsV4;
    }

    public final void getSuggestionsV4(@NotNull String query, @NotNull TypeaheadData typeaheadData, @NotNull InterfaceC53449i1<List<EGDSTypeaheadList>> defaultItems, @NotNull InterfaceC84103o0 scope, @NotNull InterfaceC53449i1<Boolean> isGoogle, @NotNull Lazy<GooglePlacesRepository> googlePlacesRepository, boolean supportPlayback, boolean firstCall, @NotNull Resources resources, String regionId, Bounds visibleBounds, @NotNull Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(defaultItems, "defaultItems");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(isGoogle, "isGoogle");
        Intrinsics.checkNotNullParameter(googlePlacesRepository, "googlePlacesRepository");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(scope, null, null, new C91171(firstCall, supportPlayback, typeaheadData, this, query, regionId, googlePlacesRepository, visibleBounds, isGoogle, onDone, resources, defaultItems, null), 3, null);
    }

    @NotNull
    public final List<EGDSTypeaheadList> mapSuggestionsToEGDSTypeaheadListsV4$common_productionRelease(@NotNull List<SuggestionV4> suggestions, boolean categorize, boolean showRecentSearches, boolean showAlternatives, @NotNull String dateFormat, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (suggestions.isEmpty()) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        if (!categorize) {
            arrayList.addAll(mapSuggestionsWithoutSearchDetailsV4$default(this, suggestions, null, 2, null));
            return arrayList;
        }
        Map<SuggestionV4Category, List<SuggestionV4>> mapGroupSuggestionsByCategoryV4 = groupSuggestionsByCategoryV4(suggestions);
        List<SuggestionV4> list = mapGroupSuggestionsByCategoryV4.get(SuggestionV4Category.UNKNOWN);
        if (list != null) {
            arrayList.addAll(mapSuggestionsWithoutSearchDetailsV4$default(this, list, null, 2, null));
        }
        List<SuggestionV4> list2 = mapGroupSuggestionsByCategoryV4.get(SuggestionV4Category.POPULAR);
        if (list2 != null) {
            arrayList.addAll(mapSuggestionsWithoutSearchDetailsV4(list2, getPopularDestinationsTitle(resources)));
        }
        List<SuggestionV4> list3 = mapGroupSuggestionsByCategoryV4.get(SuggestionV4Category.ALTERNATE);
        if (list3 != null) {
            arrayList.addAll(showAlternatives ? mapSuggestionsWithoutSearchDetailsV4(list3, getAlternativeDestinationTitle(resources)) : C41063f.m123527n());
        }
        List<SuggestionV4> list4 = mapGroupSuggestionsByCategoryV4.get(SuggestionV4Category.USER_HISTORY);
        if (list4 != null) {
            arrayList.addAll(mapUserHistorySuggestions(list4, showRecentSearches, dateFormat, resources));
        }
        return arrayList;
    }

    public final void setLastSuggestionsV4$common_productionRelease(@NotNull List<SuggestionV4> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.lastSuggestionsV4 = list;
    }

    public static /* synthetic */ void getLastSuggestionsV4$common_productionRelease$annotations() {
    }
}
