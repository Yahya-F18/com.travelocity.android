package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import android.webkit.CookieManager;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kq2.C41554d;
import md0.ak2;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import tz2.InterfaceC74571c;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: TypeAheadRepository.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JÂ\u0001\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 JX\u0010$\u001a\u00020#2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!2\u0006\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0016\u0010'\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006,"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;", "", "Ltz2/c;", "clientInfoProvider", "<init>", "(Ltz2/c;)V", "", "query", "client", "", "suggestionResultType", "", Navigation.NAV_IS_DEST_KEY, "expuserId", "features", CarConstants.KEY_LINE_OF_BUSINESS, "maxResults", "guid", "siteId", "device", C20314k.a.f69542n, "format", "lsLatLong", "alternate", "personalize", "trending", "popularFilter", "Lmd0/ak2;", "packageType", "Lretrofit2/Response;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadResponse;", "getTypeAheadData", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLmd0/ak2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "gaiaIds", "", "deleteRecentSearches", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ltz2/c;", "cookie", "Ljava/lang/String;", "osAgent", "userAgent", "Companion", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class TypeAheadRepository {

    @NotNull
    public static final String OS_AGENT_KEY = "http.agent";

    @NotNull
    private final InterfaceC74571c clientInfoProvider;
    private final String cookie;
    private final String osAgent;

    @NotNull
    private final String userAgent;
    public static final int $stable = 8;

    /* compiled from: TypeAheadRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lretrofit2/Response;", "Ljava/lang/Void;", "<anonymous>", "(Lxv3/o0;)Lretrofit2/Response;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository$deleteRecentSearches$2", m123675f = "TypeAheadRepository.kt", m123676l = {92}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository$deleteRecentSearches$2 */
    public static final class C94652 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Response<Void>>, Object> {
        final /* synthetic */ String $expuserId;
        final /* synthetic */ List<String> $gaiaIds;
        final /* synthetic */ String $guid;
        final /* synthetic */ boolean $isDest;
        final /* synthetic */ String $lineOfBusiness;
        final /* synthetic */ String $locale;
        final /* synthetic */ int $siteId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C94652(List<String> list, String str, String str2, String str3, String str4, int i14, boolean z14, Continuation<? super C94652> continuation) {
            super(2, continuation);
            this.$gaiaIds = list;
            this.$lineOfBusiness = str;
            this.$locale = str2;
            this.$guid = str3;
            this.$expuserId = str4;
            this.$siteId = i14;
            this.$isDest = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TypeAheadRepository.this.new C94652(this.$gaiaIds, this.$lineOfBusiness, this.$locale, this.$guid, this.$expuserId, this.$siteId, this.$isDest, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            TypeAheadDataSource apiService = TypeAheadAPI.INSTANCE.getApiService(TypeAheadRepository.this.clientInfoProvider);
            GaiaIdsList gaiaIdsList = new GaiaIdsList(this.$gaiaIds);
            String str = this.$lineOfBusiness;
            String str2 = this.$locale;
            String str3 = this.$guid;
            String str4 = this.$expuserId;
            int i15 = this.$siteId;
            boolean z14 = this.$isDest;
            this.label = 1;
            Object objDeleteRecentSearches = apiService.deleteRecentSearches(gaiaIdsList, str, str2, str3, str4, i15, z14, this);
            return objDeleteRecentSearches == objM68194g ? objM68194g : objDeleteRecentSearches;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Response<Void>> continuation) {
            return ((C94652) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TypeAheadRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lretrofit2/Response;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadResponse;", "<anonymous>", "(Lxv3/o0;)Lretrofit2/Response;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository$getTypeAheadData$2", m123675f = "TypeAheadRepository.kt", m123676l = {50}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository$getTypeAheadData$2 */
    public static final class C94662 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Response<TypeAheadResponse>>, Object> {
        final /* synthetic */ boolean $alternate;
        final /* synthetic */ String $client;
        final /* synthetic */ String $device;
        final /* synthetic */ String $expuserId;
        final /* synthetic */ String $features;
        final /* synthetic */ String $format;
        final /* synthetic */ String $guid;
        final /* synthetic */ boolean $isDest;
        final /* synthetic */ String $lineOfBusiness;
        final /* synthetic */ String $locale;
        final /* synthetic */ String $lsLatLong;
        final /* synthetic */ int $maxResults;
        final /* synthetic */ ak2 $packageType;
        final /* synthetic */ boolean $personalize;
        final /* synthetic */ boolean $popularFilter;
        final /* synthetic */ String $query;
        final /* synthetic */ int $siteId;
        final /* synthetic */ int $suggestionResultType;
        final /* synthetic */ boolean $trending;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C94662(String str, String str2, int i14, boolean z14, String str3, String str4, String str5, int i15, String str6, String str7, String str8, String str9, int i16, String str10, boolean z15, boolean z16, boolean z17, boolean z18, ak2 ak2Var, Continuation<? super C94662> continuation) {
            super(2, continuation);
            this.$query = str;
            this.$client = str2;
            this.$suggestionResultType = i14;
            this.$isDest = z14;
            this.$expuserId = str3;
            this.$features = str4;
            this.$lineOfBusiness = str5;
            this.$maxResults = i15;
            this.$device = str6;
            this.$guid = str7;
            this.$locale = str8;
            this.$format = str9;
            this.$siteId = i16;
            this.$lsLatLong = str10;
            this.$alternate = z15;
            this.$personalize = z16;
            this.$trending = z17;
            this.$popularFilter = z18;
            this.$packageType = ak2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TypeAheadRepository.this.new C94662(this.$query, this.$client, this.$suggestionResultType, this.$isDest, this.$expuserId, this.$features, this.$lineOfBusiness, this.$maxResults, this.$device, this.$guid, this.$locale, this.$format, this.$siteId, this.$lsLatLong, this.$alternate, this.$personalize, this.$trending, this.$popularFilter, this.$packageType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            TypeAheadDataSource apiService = TypeAheadAPI.INSTANCE.getApiService(TypeAheadRepository.this.clientInfoProvider);
            String str = this.$query;
            String str2 = TypeAheadRepository.this.userAgent;
            String str3 = TypeAheadRepository.this.cookie;
            TypeAheadRepositoryHelper typeAheadRepositoryHelper = TypeAheadRepositoryHelper.INSTANCE;
            String bexClient = typeAheadRepositoryHelper.getBexClient();
            String hcomClient = typeAheadRepositoryHelper.getHcomClient();
            String appVersion = typeAheadRepositoryHelper.getAppVersion();
            String vrboClient = typeAheadRepositoryHelper.getVrboClient();
            String appName = typeAheadRepositoryHelper.getAppName();
            String appVersion2 = typeAheadRepositoryHelper.getAppVersion();
            String str4 = this.$client;
            int i15 = this.$suggestionResultType;
            boolean z14 = this.$isDest;
            String str5 = this.$expuserId;
            String str6 = this.$features;
            String str7 = this.$lineOfBusiness;
            Integer numM123672d = Boxing.m123672d(this.$maxResults);
            String str8 = this.$device;
            String str9 = this.$guid;
            String str10 = this.$locale;
            String str11 = this.$format;
            int i16 = this.$siteId;
            String str12 = this.$lsLatLong;
            boolean z15 = this.$alternate;
            boolean z16 = this.$personalize;
            boolean z17 = this.$trending;
            boolean z18 = this.$popularFilter;
            ak2 ak2Var = this.$packageType;
            String strM130950a = ak2Var != null ? C41554d.m130950a(ak2Var) : null;
            this.label = 1;
            Object typeAhead = apiService.getTypeAhead(str, str2, str3, bexClient, hcomClient, appVersion, vrboClient, appName, appVersion2, str4, i15, z14, str5, str6, str7, numM123672d, str8, str9, str10, str11, i16, str12, z15, z16, z17, z18, strM130950a, this);
            return typeAhead == objM68194g ? objM68194g : typeAhead;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Response<TypeAheadResponse>> continuation) {
            return ((C94662) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TypeAheadRepository(@NotNull InterfaceC74571c clientInfoProvider) {
        String cookie;
        String property;
        Intrinsics.checkNotNullParameter(clientInfoProvider, "clientInfoProvider");
        this.clientInfoProvider = clientInfoProvider;
        try {
            cookie = CookieManager.getInstance().getCookie(clientInfoProvider.getPointOfSaleUrl());
        } catch (Exception unused) {
            cookie = null;
        }
        this.cookie = cookie;
        try {
            property = System.getProperty(OS_AGENT_KEY);
        } catch (Exception unused2) {
            property = Util.userAgent;
        }
        this.osAgent = property;
        this.userAgent = TypeAheadRepositoryHelper.INSTANCE.getAppAgent() + property;
    }

    public static /* synthetic */ Object deleteRecentSearches$default(TypeAheadRepository typeAheadRepository, List list, String str, String str2, String str3, String str4, int i14, boolean z14, Continuation continuation, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            str2 = "en_US";
        }
        String str5 = str2;
        if ((i15 & 8) != 0) {
            str3 = "";
        }
        String str6 = str3;
        if ((i15 & 16) != 0) {
            str4 = "-1";
        }
        return typeAheadRepository.deleteRecentSearches(list, str, str5, str6, str4, (i15 & 32) != 0 ? 1 : i14, (i15 & 64) != 0 ? true : z14, continuation);
    }

    public final Object deleteRecentSearches(@NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i14, boolean z14, @NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(C84060e1.m264495b(), new C94652(list, str, str2, str3, str4, i14, z14, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    public final Object getTypeAheadData(@NotNull String str, @NotNull String str2, int i14, boolean z14, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i15, @NotNull String str6, int i16, @NotNull String str7, @NotNull String str8, @NotNull String str9, String str10, boolean z15, boolean z16, boolean z17, boolean z18, ak2 ak2Var, @NotNull Continuation<? super Response<TypeAheadResponse>> continuation) {
        return C84078i.m264606g(C84060e1.m264495b(), new C94662(str, str2, i14, z14, str3, str4, str5, i15, str7, str6, str8, str9, i16, str10, z15, z16, z17, z18, ak2Var, null), continuation);
    }
}
