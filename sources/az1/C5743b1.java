package az1;

import androidx.view.AbstractC4086d1;
import bz1.TCEInputEstimatePayload;
import bz1.TCEMonth;
import bz1.TCESearchParams;
import bz1.TCEServerError;
import bz1.TCETypeAheadData;
import bz1.TripCostEstimatorData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import cz1.C21009c;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.TypeaheadData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import n10.TypeaheadInfoFragment;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCostEstimatorViewModel.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J(\u0010\u001d\u001a\u00020\u00062\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\b\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\"\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0003J=\u00100\u001a\u00020/2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020'2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020\u001302¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0006¢\u0006\u0004\b5\u0010\u0003J\r\u00106\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\u0003J\u0017\u00107\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b7\u0010\u0011J\u0017\u0010:\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u00020+¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u00062\u0006\u0010?\u001a\u00020+¢\u0006\u0004\b@\u0010>J\u0015\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020+¢\u0006\u0004\bB\u0010>J\r\u0010C\u001a\u00020\u0006¢\u0006\u0004\bC\u0010\u0003R\u001f\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004028\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u00104R\u0018\u0010J\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u0013028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010ER\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f028\u0006¢\u0006\f\n\u0004\bM\u0010E\u001a\u0004\bN\u00104R\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001f028\u0006¢\u0006\f\n\u0004\bO\u0010E\u001a\u0004\bP\u00104R\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u0013028\u0006¢\u0006\f\n\u0004\bR\u0010E\u001a\u0004\bS\u00104R\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\u0013028\u0006¢\u0006\f\n\u0004\bU\u0010E\u001a\u0004\bV\u00104¨\u0006X"}, m122960d2 = {"Laz1/b1;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lbz1/i0;", "data", "", "L3", "(Lbz1/i0;)V", "Lbz1/d0;", "error", "z3", "(Lbz1/d0;)V", "B3", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestionV4", "U3", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", "Q3", "", "isLoading", "C3", "(Z)V", "I3", "A3", "Lkotlin/Function1;", "Lbz1/c0;", "Lkotlin/ExtensionFunctionType;", "update", "T3", "(Lkotlin/jvm/functions/Function1;)V", "Lbz1/z;", "payload", "temporal", "Y3", "(ZLbz1/z;Lbz1/z;)Z", "K3", "(Lbz1/i0;Z)V", "H3", "", PillElement.JSON_PROPERTY_LABEL, "expUserId", "guid", "", "siteId", C20314k.a.f69542n, "Lbz1/h0;", "Lfp2/m2;", "v3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lbz1/h0;)Lfp2/m2;", "Ln0/i1;", "w3", "()Ln0/i1;", "J3", "F3", "G3", "Lbz1/a0;", "month", "O3", "(Lbz1/a0;)V", "numberOfDays", "M3", "(I)V", "numberOfRooms", "R3", "numberOfTravelers", "W3", "t3", "d", "Ln0/i1;", "x3", "tceData", "e", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "sourceSuggestionV4", PhoneLaunchActivity.TAG, "showSourceTypeAhead", "g", "u3", "h", "y3", "temporalPayload", "i", "D3", "isLoadingResult", "j", "E3", "isRefreshingResult", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: az1.b1 */
/* loaded from: classes18.dex */
public final class C5743b1 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<TripCostEstimatorData> tceData = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: e, reason: from kotlin metadata */
    public SuggestionV4 sourceSuggestionV4;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> showSourceTypeAhead;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<TCEInputEstimatePayload> payload;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<TCEInputEstimatePayload> temporalPayload;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isLoadingResult;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isRefreshingResult;

    public C5743b1() {
        Boolean bool = Boolean.FALSE;
        this.showSourceTypeAhead = C53513x2.m167685f(bool, null, 2, null);
        this.payload = C53513x2.m167685f(new TCEInputEstimatePayload(false, null, null, null, null, null, null, 127, null), null, 2, null);
        this.temporalPayload = C53513x2.m167685f(new TCEInputEstimatePayload(false, null, null, null, null, null, null, 127, null), null, 2, null);
        this.isLoadingResult = C53513x2.m167685f(bool, null, 2, null);
        this.isRefreshingResult = C53513x2.m167685f(bool, null, 2, null);
    }

    /* renamed from: N3 */
    public static final TCESearchParams m26084N3(int i14, TCESearchParams updateSearchParams) {
        Intrinsics.checkNotNullParameter(updateSearchParams, "$this$updateSearchParams");
        return TCESearchParams.m30570b(updateSearchParams, null, null, null, i14, 0, 0, 55, null);
    }

    /* renamed from: P3 */
    public static final TCESearchParams m26085P3(TCEMonth tCEMonth, TCESearchParams updateSearchParams) {
        Intrinsics.checkNotNullParameter(updateSearchParams, "$this$updateSearchParams");
        return TCESearchParams.m30570b(updateSearchParams, null, null, tCEMonth, 0, 0, 0, 59, null);
    }

    /* renamed from: S3 */
    public static final TCESearchParams m26086S3(int i14, TCESearchParams updateSearchParams) {
        Intrinsics.checkNotNullParameter(updateSearchParams, "$this$updateSearchParams");
        return TCESearchParams.m30570b(updateSearchParams, null, null, null, 0, i14, 0, 47, null);
    }

    /* renamed from: V3 */
    public static final TCESearchParams m26087V3(SuggestionV4 suggestionV4, TCESearchParams updateSearchParams) {
        Intrinsics.checkNotNullParameter(updateSearchParams, "$this$updateSearchParams");
        return TCESearchParams.m30570b(updateSearchParams, suggestionV4.getGaiaId(), null, null, 0, 0, 0, 62, null);
    }

    /* renamed from: X3 */
    public static final TCESearchParams m26088X3(int i14, TCESearchParams updateSearchParams) {
        Intrinsics.checkNotNullParameter(updateSearchParams, "$this$updateSearchParams");
        return TCESearchParams.m30570b(updateSearchParams, null, null, null, 0, 0, i14, 31, null);
    }

    /* renamed from: A3 */
    public final void m26094A3() {
        InterfaceC53449i1<Boolean> interfaceC53449i1 = this.isLoadingResult;
        Boolean bool = Boolean.FALSE;
        interfaceC53449i1.setValue(bool);
        this.isRefreshingResult.setValue(bool);
    }

    /* renamed from: B3 */
    public final void m26095B3() {
        this.showSourceTypeAhead.setValue(Boolean.FALSE);
    }

    /* renamed from: C3 */
    public final void m26096C3(boolean isLoading) {
        if (isLoading) {
            m26102I3();
        } else {
            m26094A3();
        }
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC53449i1<Boolean> m26097D3() {
        return this.isLoadingResult;
    }

    @NotNull
    /* renamed from: E3 */
    public final InterfaceC53449i1<Boolean> m26098E3() {
        return this.isRefreshingResult;
    }

    /* renamed from: F3 */
    public final void m26099F3() {
        m26095B3();
    }

    /* renamed from: G3 */
    public final void m26100G3(SuggestionV4 suggestionV4) {
        m26111U3(suggestionV4);
        if ((suggestionV4 != null ? suggestionV4.getGaiaId() : null) == null) {
            m26095B3();
        } else {
            m26095B3();
        }
    }

    /* renamed from: H3 */
    public final void m26101H3() {
        this.payload.setValue(new TCEInputEstimatePayload(false, null, null, null, null, null, null, 127, null));
        InterfaceC53449i1<TripCostEstimatorData> interfaceC53449i1 = this.tceData;
        TripCostEstimatorData value = interfaceC53449i1.getValue();
        interfaceC53449i1.setValue(value != null ? TripCostEstimatorData.m30611b(value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Settings.DEFAULT_INITIAL_WINDOW_SIZE, null) : null);
    }

    /* renamed from: I3 */
    public final void m26102I3() {
        TripCostEstimatorData value = this.tceData.getValue();
        if (value == null || value.getEstimatedResult() == null) {
            this.isLoadingResult.setValue(Boolean.TRUE);
        } else {
            this.isRefreshingResult.setValue(Boolean.TRUE);
        }
    }

    /* renamed from: J3 */
    public final void m26103J3() {
        this.showSourceTypeAhead.setValue(Boolean.TRUE);
    }

    /* renamed from: K3 */
    public final void m26104K3(@NotNull TripCostEstimatorData data, boolean isLoading) {
        Intrinsics.checkNotNullParameter(data, "data");
        m26096C3(isLoading);
        if (isLoading) {
            return;
        }
        m26105L3(data);
    }

    /* renamed from: L3 */
    public final void m26105L3(TripCostEstimatorData data) {
        TCEServerError serverError = data.getServerError();
        if (serverError != null) {
            m26120z3(serverError);
        } else {
            this.tceData.setValue(data);
            this.temporalPayload.setValue(C21009c.m61579m(data));
        }
    }

    /* renamed from: M3 */
    public final void m26106M3(final int numberOfDays) {
        m26110T3(new Function1() { // from class: az1.x0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5743b1.m26084N3(numberOfDays, (TCESearchParams) obj);
            }
        });
    }

    /* renamed from: O3 */
    public final void m26107O3(final TCEMonth month) {
        m26110T3(new Function1() { // from class: az1.a1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5743b1.m26085P3(month, (TCESearchParams) obj);
            }
        });
    }

    /* renamed from: Q3 */
    public final void m26108Q3() {
        this.payload.setValue(this.temporalPayload.getValue());
    }

    /* renamed from: R3 */
    public final void m26109R3(final int numberOfRooms) {
        m26110T3(new Function1() { // from class: az1.z0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5743b1.m26086S3(numberOfRooms, (TCESearchParams) obj);
            }
        });
    }

    /* renamed from: T3 */
    public final void m26110T3(Function1<? super TCESearchParams, TCESearchParams> update) {
        TCEInputEstimatePayload value = this.temporalPayload.getValue();
        this.temporalPayload.setValue(TCEInputEstimatePayload.m30678b(value, false, null, null, update.invoke(value.getSearchParams()), null, null, null, 119, null));
    }

    /* renamed from: U3 */
    public final void m26111U3(final SuggestionV4 suggestionV4) {
        this.sourceSuggestionV4 = suggestionV4;
        if (suggestionV4 == null) {
            return;
        }
        String type = suggestionV4 != null ? suggestionV4.getType() : null;
        if (type == null || type.length() == 0) {
            SuggestionV4 suggestionV42 = this.sourceSuggestionV4;
            this.sourceSuggestionV4 = suggestionV42 != null ? SuggestionV4.copy$default(suggestionV42, null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131067, null) : null;
        }
        InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i1 = this.temporalPayload;
        TCEInputEstimatePayload value = interfaceC53449i1.getValue();
        RegionNames regionNames = suggestionV4.getRegionNames();
        String primaryDisplayName = regionNames != null ? regionNames.getPrimaryDisplayName() : null;
        if (primaryDisplayName == null) {
            primaryDisplayName = "";
        }
        interfaceC53449i1.setValue(TCEInputEstimatePayload.m30678b(value, false, primaryDisplayName, null, null, null, null, null, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, null));
        m26110T3(new Function1() { // from class: az1.w0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5743b1.m26087V3(suggestionV4, (TCESearchParams) obj);
            }
        });
    }

    /* renamed from: W3 */
    public final void m26112W3(final int numberOfTravelers) {
        m26110T3(new Function1() { // from class: az1.y0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5743b1.m26088X3(numberOfTravelers, (TCESearchParams) obj);
            }
        });
    }

    /* renamed from: Y3 */
    public final boolean m26113Y3(boolean isLoading, @NotNull TCEInputEstimatePayload payload, @NotNull TCEInputEstimatePayload temporal) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(temporal, "temporal");
        return (isLoading || temporal.getSearchParams().getMonth() == null || temporal.getSearchParams().getSourceId() == null || temporal.getSearchParams().getDestinationId() == null || Intrinsics.m123810e(temporal.getSearchParams().getSourceId(), temporal.getSearchParams().getDestinationId()) || Intrinsics.m123810e(temporal.getSearchParams(), payload.getSearchParams())) ? false : true;
    }

    /* renamed from: t3 */
    public final void m26114t3() {
        m26108Q3();
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC53449i1<TCEInputEstimatePayload> m26115u3() {
        return this.payload;
    }

    @NotNull
    /* renamed from: v3 */
    public final TypeaheadData m26116v3(@NotNull String label, @NotNull String expUserId, @NotNull String guid, int siteId, @NotNull String locale, @NotNull TCETypeAheadData data) {
        String sourceLabel;
        Coordinates coordinates;
        Coordinates coordinates2;
        RegionNames regionNames;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(data, "data");
        TypeaheadInfoFragment typeaheadInfoFragment = new TypeaheadInfoFragment(data.getTypeAheadFieldData().getClient(), data.getTypeAheadFieldData().getIsDestination(), data.getTypeAheadFieldData().getLineOfBusiness(), data.getTypeAheadFieldData().getMaxNumberOfResults(), null, data.getTypeAheadFieldData().getPersonalize(), data.getTypeAheadFieldData().getRegionType(), data.getTypeAheadFieldData().getRegionId(), data.getTypeAheadFieldData().getTypeaheadFeatures(), data.getTypeAheadFieldData().getEmptyResultsPlaceholder());
        SuggestionV4 suggestionV4 = this.sourceSuggestionV4;
        if (suggestionV4 == null || (regionNames = suggestionV4.getRegionNames()) == null || (sourceLabel = regionNames.getPrimaryDisplayName()) == null) {
            sourceLabel = this.temporalPayload.getValue().getSourceLabel();
        }
        String str = sourceLabel;
        SuggestionV4 suggestionV42 = this.sourceSuggestionV4;
        String str2 = null;
        String lat = (suggestionV42 == null || (coordinates2 = suggestionV42.getCoordinates()) == null) ? null : coordinates2.getLat();
        if (lat == null) {
            lat = "";
        }
        SuggestionV4 suggestionV43 = this.sourceSuggestionV4;
        if (suggestionV43 != null && (coordinates = suggestionV43.getCoordinates()) != null) {
            str2 = coordinates.getLong();
        }
        return new TypeaheadData(expUserId, guid, siteId, locale, label, str, null, null, null, typeaheadInfoFragment, null, null, false, null, false, false, null, null, null, null, false, false, null, new Coordinates(lat, str2 != null ? str2 : ""), null, false, false, false, false, null, 1065352640, null);
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC53449i1<Boolean> m26117w3() {
        return this.showSourceTypeAhead;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC53449i1<TripCostEstimatorData> m26118x3() {
        return this.tceData;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC53449i1<TCEInputEstimatePayload> m26119y3() {
        return this.temporalPayload;
    }

    /* renamed from: z3 */
    public final void m26120z3(TCEServerError error) {
        InterfaceC53449i1<TripCostEstimatorData> interfaceC53449i1 = this.tceData;
        TripCostEstimatorData value = interfaceC53449i1.getValue();
        interfaceC53449i1.setValue(value != null ? TripCostEstimatorData.m30611b(value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, error, 43007, null) : null);
        InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i12 = this.temporalPayload;
        interfaceC53449i12.setValue(TCEInputEstimatePayload.m30678b(interfaceC53449i12.getValue(), false, null, null, null, null, null, null, 15, null));
    }
}
