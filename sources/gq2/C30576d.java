package gq2;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import hq2.LodgingInputFormParams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import up2.C76130a;
import w12.EnumC78671a;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: LodgingSearchFormLogger.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001e\u001a\u00020\f2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$¨\u0006%"}, m122960d2 = {"Lgq2/d;", "", "Ltz2/o;", "experimentProvider", "Ltz2/u;", "telemetryProvider", "Lmd0/u40;", "contextInput", "", "viewModelSessionId", "<init>", "(Ltz2/o;Ltz2/u;Lmd0/u40;Ljava/lang/String;)V", "", PhoneLaunchActivity.TAG, "(Ltz2/u;)V", GrowthMobileProviderImpl.MESSAGE, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", Navigation.CAR_SEARCH_PARAMS, "e", "(Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)V", "Lhq2/f;", "input", "d", "(Lhq2/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "", "data", "", "throwable", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Ljava/lang/Throwable;)V", "Ltz2/o;", "b", "Ltz2/u;", "Lmd0/u40;", "Ljava/lang/String;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gq2.d */
/* loaded from: classes2.dex */
public final class C30576d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC74589u telemetryProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String viewModelSessionId;

    public C30576d(@NotNull AbstractC74583o experimentProvider, @NotNull InterfaceC74589u telemetryProvider, @NotNull ContextInput contextInput, @NotNull String viewModelSessionId) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(viewModelSessionId, "viewModelSessionId");
        this.experimentProvider = experimentProvider;
        this.telemetryProvider = telemetryProvider;
        this.contextInput = contextInput;
        this.viewModelSessionId = viewModelSessionId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m91261b(C30576d c30576d, Map map, Throwable th4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = C41077t.m123590j();
        }
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        c30576d.m91262a(map, th4);
    }

    /* renamed from: a */
    public final void m91262a(Map<String, String> data, Throwable throwable) {
        if (this.experimentProvider.resolveExperiment(EnumC78671a.f322446R.getId()).isControl()) {
            return;
        }
        InterfaceC74589u.a.m234666c(this.telemetryProvider, new SystemEvent("SearchFormToolsEvent", EnumC86408b.f356599d), C76130a.m238399a(data, this.contextInput, this.viewModelSessionId), null, throwable, 4, null);
    }

    /* renamed from: c */
    public final void m91263c() {
        m91261b(this, C41076s.m123584f(TuplesKt.m122991a("event", "logFallbackEvent")), null, 2, null);
    }

    /* renamed from: d */
    public final void m91264d(@NotNull LodgingInputFormParams input) {
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
        Intrinsics.checkNotNullParameter(input, "input");
        Pair pairM122991a = TuplesKt.m122991a("event", "logFormRender");
        Pair pairM122991a2 = TuplesKt.m122991a("features", input.m96964c().toString());
        Pair pairM122991a3 = TuplesKt.m122991a("toolbarTitle", input.getToolbarTitle());
        Pair pairM122991a4 = TuplesKt.m122991a("isFullScreen", String.valueOf(input.getIsFullScreen()));
        Pair pairM122991a5 = TuplesKt.m122991a("usePlayback", String.valueOf(input.getUsePlayback()));
        Pair pairM122991a6 = TuplesKt.m122991a("isTypeaheadAutoOpen", String.valueOf(input.getIsTypeaheadAutoOpen()));
        Pair pairM122991a7 = TuplesKt.m122991a("isSupportFallbackDateLess", String.valueOf(input.getLodgingSupportFallbackConfig().getIsSupportFallbackDateLess()));
        Pair pairM122991a8 = TuplesKt.m122991a("isSupportFallbackMultiRooms", String.valueOf(input.getLodgingSupportFallbackConfig().getIsSupportFallbackMultiRooms()));
        Pair pairM122991a9 = TuplesKt.m122991a("flexibilityDateEnabled", String.valueOf(input.getIsFlexibilityDateEnabled()));
        Pair pairM122991a10 = TuplesKt.m122991a("supportDataChangeCallback", String.valueOf(input.getSupportDataChangeCallback()));
        PropertySearchCriteriaInput propertySearchCriteriaInput = input.getPropertySearchCriteriaInput();
        Pair pairM122991a11 = TuplesKt.m122991a("primaryPropertySearchCriteriaInput", String.valueOf(propertySearchCriteriaInput != null ? propertySearchCriteriaInput.getPrimary() : null));
        PropertySearchCriteriaInput propertySearchCriteriaInput2 = input.getPropertySearchCriteriaInput();
        m91261b(this, C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, pairM122991a11, TuplesKt.m122991a("secondaryPropertySearchCriteriaInput", String.valueOf((propertySearchCriteriaInput2 == null || (abstractC46506w0M161537d = propertySearchCriteriaInput2.m161537d()) == null) ? null : abstractC46506w0M161537d.m146515a()))), null, 2, null);
    }

    /* renamed from: e */
    public final void m91265e(@NotNull String message, @NotNull LodgingSRPParams params) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            m91262a(C41077t.m123594n(TuplesKt.m122991a(GrowthMobileProviderImpl.MESSAGE, message), TuplesKt.m122991a("event", "logViewModelSnapshot"), TuplesKt.m122991a("destination", String.valueOf(params.getDestination())), TuplesKt.m122991a("checkIn", String.valueOf(params.getCheckIn())), TuplesKt.m122991a("checkOut", String.valueOf(params.getCheckOut())), TuplesKt.m122991a(ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, String.valueOf(params.getShopWithPoints())), TuplesKt.m122991a("multiRoomAdults", params.getMultiRoomChildren().toString()), TuplesKt.m122991a("multiRoomChildren", params.getMultiRoomChildren().toString()), TuplesKt.m122991a("isPetsChecked", String.valueOf(params.isPetsChecked())), TuplesKt.m122991a("flexibleDates", String.valueOf(params.getFlexibleDates()))), null);
        } catch (Exception e14) {
            m91262a(C41077t.m123594n(TuplesKt.m122991a(GrowthMobileProviderImpl.MESSAGE, message), TuplesKt.m122991a("event", "paramsSnapshotError")), e14);
        }
    }

    /* renamed from: f */
    public final void m91266f(@NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.telemetryProvider = telemetryProvider;
    }
}
