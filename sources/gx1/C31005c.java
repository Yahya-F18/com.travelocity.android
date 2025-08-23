package gx1;

import android.webkit.CookieManager;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadDataSource;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadResponse;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository;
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
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import tz2.InterfaceC74571c;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: DealsTypeAheadRepository.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J¾\u0001\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0086@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%¨\u0006)"}, m122960d2 = {"Lgx1/c;", "", "Ltz2/c;", "clientInfoProvider", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadDataSource;", "dataSource", "<init>", "(Ltz2/c;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadDataSource;)V", "", "query", "client", "", "suggestionResultType", "", Navigation.NAV_IS_DEST_KEY, "expuserId", "features", CarConstants.KEY_LINE_OF_BUSINESS, "maxResults", "guid", "siteId", "device", C20314k.a.f69542n, "format", "lsLatLong", "alternate", "personalize", "trending", "drivable", "popularFilter", "Lretrofit2/Response;", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadResponse;", "d", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadDataSource;", "b", "Ljava/lang/String;", "cookie", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "userAgent", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gx1.c */
/* loaded from: classes18.dex */
public final class C31005c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DealsTypeaheadDataSource dataSource;

    /* renamed from: b, reason: from kotlin metadata */
    public final String cookie;

    /* renamed from: c, reason: from kotlin metadata */
    public final String userAgent;

    /* compiled from: DealsTypeAheadRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lretrofit2/Response;", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadResponse;", "<anonymous>", "(Lxv3/o0;)Lretrofit2/Response;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.data.DealsTypeAheadRepository$getTypeAheadData$2", m123675f = "DealsTypeAheadRepository.kt", m123676l = {52}, m123677m = "invokeSuspend")
    /* renamed from: gx1.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Response<DealsTypeaheadResponse>>, Object> {

        /* renamed from: d */
        public int f116012d;

        /* renamed from: f */
        public final /* synthetic */ String f116014f;

        /* renamed from: g */
        public final /* synthetic */ String f116015g;

        /* renamed from: h */
        public final /* synthetic */ int f116016h;

        /* renamed from: i */
        public final /* synthetic */ boolean f116017i;

        /* renamed from: j */
        public final /* synthetic */ String f116018j;

        /* renamed from: k */
        public final /* synthetic */ String f116019k;

        /* renamed from: l */
        public final /* synthetic */ String f116020l;

        /* renamed from: m */
        public final /* synthetic */ int f116021m;

        /* renamed from: n */
        public final /* synthetic */ String f116022n;

        /* renamed from: o */
        public final /* synthetic */ String f116023o;

        /* renamed from: p */
        public final /* synthetic */ String f116024p;

        /* renamed from: q */
        public final /* synthetic */ String f116025q;

        /* renamed from: r */
        public final /* synthetic */ int f116026r;

        /* renamed from: s */
        public final /* synthetic */ String f116027s;

        /* renamed from: t */
        public final /* synthetic */ boolean f116028t;

        /* renamed from: u */
        public final /* synthetic */ boolean f116029u;

        /* renamed from: v */
        public final /* synthetic */ boolean f116030v;

        /* renamed from: w */
        public final /* synthetic */ boolean f116031w;

        /* renamed from: x */
        public final /* synthetic */ boolean f116032x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, int i14, boolean z14, String str3, String str4, String str5, int i15, String str6, String str7, String str8, String str9, int i16, String str10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f116014f = str;
            this.f116015g = str2;
            this.f116016h = i14;
            this.f116017i = z14;
            this.f116018j = str3;
            this.f116019k = str4;
            this.f116020l = str5;
            this.f116021m = i15;
            this.f116022n = str6;
            this.f116023o = str7;
            this.f116024p = str8;
            this.f116025q = str9;
            this.f116026r = i16;
            this.f116027s = str10;
            this.f116028t = z15;
            this.f116029u = z16;
            this.f116030v = z17;
            this.f116031w = z18;
            this.f116032x = z19;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C31005c.this.new a(this.f116014f, this.f116015g, this.f116016h, this.f116017i, this.f116018j, this.f116019k, this.f116020l, this.f116021m, this.f116022n, this.f116023o, this.f116024p, this.f116025q, this.f116026r, this.f116027s, this.f116028t, this.f116029u, this.f116030v, this.f116031w, this.f116032x, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f116012d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            DealsTypeaheadDataSource dealsTypeaheadDataSource = C31005c.this.dataSource;
            String str = this.f116014f;
            String str2 = C31005c.this.userAgent;
            String str3 = C31005c.this.cookie;
            String str4 = this.f116015g;
            int i15 = this.f116016h;
            boolean z14 = this.f116017i;
            String str5 = this.f116018j;
            String str6 = this.f116019k;
            String str7 = this.f116020l;
            Integer numM123672d = Boxing.m123672d(this.f116021m);
            String str8 = this.f116022n;
            String str9 = this.f116023o;
            String str10 = this.f116024p;
            String str11 = this.f116025q;
            int i16 = this.f116026r;
            String str12 = this.f116027s;
            boolean z15 = this.f116028t;
            boolean z16 = this.f116029u;
            boolean z17 = this.f116030v;
            boolean z18 = this.f116031w;
            boolean z19 = this.f116032x;
            this.f116012d = 1;
            Object typeAhead = dealsTypeaheadDataSource.getTypeAhead(str, str2, str3, str4, i15, z14, str5, str6, str7, numM123672d, str8, str9, str10, str11, i16, str12, z15, z16, z17, z18, z19, this);
            return typeAhead == objM68194g ? objM68194g : typeAhead;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Response<DealsTypeaheadResponse>> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C31005c(@NotNull InterfaceC74571c clientInfoProvider, @NotNull DealsTypeaheadDataSource dataSource) {
        String cookie;
        String property;
        Intrinsics.checkNotNullParameter(clientInfoProvider, "clientInfoProvider");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
        try {
            cookie = CookieManager.getInstance().getCookie(clientInfoProvider.getPointOfSaleUrl());
        } catch (Exception unused) {
            cookie = null;
        }
        this.cookie = cookie;
        try {
            property = System.getProperty(TypeAheadRepository.OS_AGENT_KEY);
        } catch (Exception unused2) {
            property = Util.userAgent;
        }
        this.userAgent = property;
    }

    /* renamed from: d */
    public final Object m92429d(@NotNull String str, @NotNull String str2, int i14, boolean z14, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i15, @NotNull String str6, int i16, @NotNull String str7, @NotNull String str8, @NotNull String str9, String str10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, @NotNull Continuation<? super Response<DealsTypeaheadResponse>> continuation) {
        return C84078i.m264606g(C84060e1.m264495b(), new a(str, str2, i14, z14, str3, str4, str5, i15, str7, str6, str8, str9, i16, str10, z15, z16, z17, z18, z19, null), continuation);
    }
}
