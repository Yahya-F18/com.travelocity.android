package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import android.webkit.CookieManager;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import tz2.InterfaceC74571c;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: TypeAheadRepository.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JÂ\u0001\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0086@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%¨\u0006'"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadRepository;", "", "Ltz2/c;", "clientInfoProvider", "Lokhttp3/OkHttpClient;", "okHttpClient", "<init>", "(Ltz2/c;Lokhttp3/OkHttpClient;)V", "", "query", "client", "", "suggestionResultType", "", Navigation.NAV_IS_DEST_KEY, "expuserId", "features", CarConstants.KEY_LINE_OF_BUSINESS, "maxResults", "guid", "regionId", "siteId", "device", C20314k.a.f69542n, "format", "lsLatLong", "alternate", "personalize", "trending", "popularFilter", "Lretrofit2/Response;", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadResponse;", "getTypeAheadData", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ltz2/c;", "Lokhttp3/OkHttpClient;", "cookie", "Ljava/lang/String;", "userAgent", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class TypeAheadRepository {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC74571c clientInfoProvider;
    private final String cookie;

    @NotNull
    private final OkHttpClient okHttpClient;
    private final String userAgent;

    /* compiled from: TypeAheadRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lretrofit2/Response;", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/TypeAheadResponse;", "<anonymous>", "(Lxv3/o0;)Lretrofit2/Response;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.typeahead.typeaheadservice.TypeAheadRepository$getTypeAheadData$2", m123675f = "TypeAheadRepository.kt", m123676l = {51}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.common.typeahead.typeaheadservice.TypeAheadRepository$getTypeAheadData$2 */
    public static final class C91162 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Response<TypeAheadResponse>>, Object> {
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
        final /* synthetic */ boolean $personalize;
        final /* synthetic */ boolean $popularFilter;
        final /* synthetic */ String $query;
        final /* synthetic */ String $regionId;
        final /* synthetic */ int $siteId;
        final /* synthetic */ int $suggestionResultType;
        final /* synthetic */ boolean $trending;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C91162(String str, String str2, int i14, boolean z14, String str3, String str4, String str5, int i15, String str6, String str7, String str8, String str9, String str10, int i16, String str11, boolean z15, boolean z16, boolean z17, boolean z18, Continuation<? super C91162> continuation) {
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
            this.$regionId = str8;
            this.$locale = str9;
            this.$format = str10;
            this.$siteId = i16;
            this.$lsLatLong = str11;
            this.$alternate = z15;
            this.$personalize = z16;
            this.$trending = z17;
            this.$popularFilter = z18;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TypeAheadRepository.this.new C91162(this.$query, this.$client, this.$suggestionResultType, this.$isDest, this.$expuserId, this.$features, this.$lineOfBusiness, this.$maxResults, this.$device, this.$guid, this.$regionId, this.$locale, this.$format, this.$siteId, this.$lsLatLong, this.$alternate, this.$personalize, this.$trending, this.$popularFilter, continuation);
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
            TypeAheadDataSource apiService = TypeAheadAPI.INSTANCE.getApiService(TypeAheadRepository.this.clientInfoProvider, TypeAheadRepository.this.okHttpClient);
            String str = TypeAheadRepository.this.userAgent;
            String str2 = TypeAheadRepository.this.cookie;
            String str3 = this.$query;
            String str4 = this.$client;
            int i15 = this.$suggestionResultType;
            boolean z14 = this.$isDest;
            String str5 = this.$expuserId;
            String str6 = this.$features;
            String str7 = this.$lineOfBusiness;
            Integer numM123672d = Boxing.m123672d(this.$maxResults);
            String str8 = this.$device;
            String str9 = this.$guid;
            String str10 = this.$regionId;
            String str11 = this.$locale;
            String str12 = this.$format;
            int i16 = this.$siteId;
            String str13 = this.$lsLatLong;
            boolean z15 = this.$alternate;
            boolean z16 = this.$personalize;
            boolean z17 = this.$trending;
            boolean z18 = this.$popularFilter;
            this.label = 1;
            Object typeAhead = apiService.getTypeAhead(str3, str, str2, str4, i15, z14, str5, str6, str7, numM123672d, str8, str9, str10, str11, str12, i16, str13, z15, z16, z17, z18, this);
            return typeAhead == objM68194g ? objM68194g : typeAhead;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Response<TypeAheadResponse>> continuation) {
            return ((C91162) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TypeAheadRepository(@NotNull InterfaceC74571c clientInfoProvider, @NotNull OkHttpClient okHttpClient) {
        String cookie;
        String property;
        Intrinsics.checkNotNullParameter(clientInfoProvider, "clientInfoProvider");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        this.clientInfoProvider = clientInfoProvider;
        this.okHttpClient = okHttpClient;
        try {
            cookie = CookieManager.getInstance().getCookie(clientInfoProvider.getPointOfSaleUrl());
        } catch (Exception unused) {
            cookie = null;
        }
        this.cookie = cookie;
        try {
            property = System.getProperty(com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository.OS_AGENT_KEY);
        } catch (Exception unused2) {
            property = Util.userAgent;
        }
        this.userAgent = property;
    }

    public final Object getTypeAheadData(@NotNull String str, @NotNull String str2, int i14, boolean z14, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i15, @NotNull String str6, String str7, int i16, @NotNull String str8, @NotNull String str9, @NotNull String str10, String str11, boolean z15, boolean z16, boolean z17, boolean z18, @NotNull Continuation<? super Response<TypeAheadResponse>> continuation) {
        return C84078i.m264606g(C84060e1.m264495b(), new C91162(str, str2, i14, z14, str3, str4, str5, i15, str8, str6, str7, str9, str10, i16, str11, z15, z16, z17, z18, null), continuation);
    }
}
