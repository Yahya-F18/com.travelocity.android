package com.expedia.flights.detailsAndFares.p114vm;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.flights.detailsAndFares.data.FareInsuranceCriteriaStatus;
import com.expedia.flights.detailsAndFares.utils.DetailsAndFaresExtensionsKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import e52.AbstractC24049c;
import h52.C31383i;
import h52.FlightsDetailsAndFaresData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import org.jetbrains.annotations.NotNull;
import p415lq.InsuranceCriteriaFragment;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsStandardOffer;

/* compiled from: DetailsAndFaresViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ]\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u000e\u001a\u00060\fj\u0002`\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0004¢\u0006\u0004\b\u001a\u0010\u000bJ'\u0010 \u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020#H&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)R@\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00062\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00068\u0006@DX\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b1\u0010\u0003\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0016028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\f028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\"\u00106\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010<\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010\u0014\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010=\u001a\u0004\bB\u0010?\"\u0004\bC\u0010AR.\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020E0D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010Q\u001a\u0004\u0018\u00010\u001e2\b\u0010*\u001a\u0004\u0018\u00010\u001e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\"\u0010U\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bU\u00107\u001a\u0004\bV\u00109\"\u0004\bW\u0010;R\u0019\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160X8F¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020\f0X8F¢\u0006\u0006\u001a\u0004\b\\\u0010Z¨\u0006^"}, m122960d2 = {"Lcom/expedia/flights/detailsAndFares/vm/DetailsAndFaresViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lwr/k6;", "data", "", "Lwr/cf$b;", "airline", "", "setPresentationData", "(Lwr/k6;Ljava/util/List;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "", "bargainFare", "fareScrollIndex", "Lmd0/c81;", "selectedTokensInput", "isFromSponsoredContent", "(Lwr/k6;IZILmd0/c81;Ljava/util/List;Z)V", "Lh52/h;", "detail", "setDetailAndPresentation", "(Lh52/h;)V", "setDetailAndFareWithoutCodeShare", "toggledOn", "Llq/bg;", "action", "", "jcidOrToken", "onPriceMatchPromiseToggled", "(ZLlq/bg;Ljava/lang/String;)V", "resetUserUpdatedInsuranceCriteria", "Le52/c;", "onSelectedFare", "(Le52/c;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "value", "detailsAndFaresPresentations", "Ljava/util/List;", "getDetailsAndFaresPresentations", "()Ljava/util/List;", "setDetailsAndFaresPresentations", "(Ljava/util/List;)V", "getDetailsAndFaresPresentations$annotations", "Law3/e0;", "_presentationData", "Law3/e0;", "_pageScrollIndex", "currentLegNumber", "I", "getCurrentLegNumber$flights_release", "()I", "setCurrentLegNumber$flights_release", "(I)V", "isBargainFare", "Z", "isBargainFare$flights_release", "()Z", "setBargainFare$flights_release", "(Z)V", "isFromSponsoredContent$flights_release", "setFromSponsoredContent$flights_release", "", "Lcom/expedia/flights/detailsAndFares/data/FareInsuranceCriteriaStatus;", "mapOfUserUpdatedInsuranceCriteria", "Ljava/util/Map;", "getMapOfUserUpdatedInsuranceCriteria$flights_release", "()Ljava/util/Map;", "setMapOfUserUpdatedInsuranceCriteria$flights_release", "(Ljava/util/Map;)V", "Lmd0/c81;", "getSelectedTokensInput$flights_release", "()Lmd0/c81;", "setSelectedTokensInput$flights_release", "(Lmd0/c81;)V", "dialogId", "Ljava/lang/String;", "getDialogId", "()Ljava/lang/String;", "selectedCodeShareIndex", "getSelectedCodeShareIndex", "setSelectedCodeShareIndex", "Law3/s0;", "getPresentationData", "()Law3/s0;", "presentationData", "getPageScrollIndex", "pageScrollIndex", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class DetailsAndFaresViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;
    private int currentLegNumber;
    private List<FlightsDetailsAndFaresData> detailsAndFaresPresentations;
    private String dialogId;
    private boolean isBargainFare;
    private boolean isFromSponsoredContent;
    private int selectedCodeShareIndex;
    private FlightsOneClickFareLastSelectedTokensInput selectedTokensInput;

    @NotNull
    private final InterfaceC5597e0<FlightsDetailsAndFaresData> _presentationData = C5629u0.m25784a(null);

    @NotNull
    private final InterfaceC5597e0<Integer> _pageScrollIndex = C5629u0.m25784a(0);

    @NotNull
    private Map<String, FareInsuranceCriteriaStatus> mapOfUserUpdatedInsuranceCriteria = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setPresentationData$default(DetailsAndFaresViewModel detailsAndFaresViewModel, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, int i14, boolean z14, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, List list, boolean z15, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPresentationData");
        }
        if ((i16 & 4) != 0) {
            z14 = false;
        }
        if ((i16 & 8) != 0) {
            i15 = 0;
        }
        if ((i16 & 16) != 0) {
            flightsOneClickFareLastSelectedTokensInput = null;
        }
        if ((i16 & 32) != 0) {
            list = null;
        }
        if ((i16 & 64) != 0) {
            z15 = false;
        }
        detailsAndFaresViewModel.setPresentationData(flightsDetailsAndFaresPresentation, i14, z14, i15, flightsOneClickFareLastSelectedTokensInput, list, z15);
    }

    /* renamed from: getCurrentLegNumber$flights_release, reason: from getter */
    public final int getCurrentLegNumber() {
        return this.currentLegNumber;
    }

    public final List<FlightsDetailsAndFaresData> getDetailsAndFaresPresentations() {
        return this.detailsAndFaresPresentations;
    }

    public final String getDialogId() {
        return this.dialogId;
    }

    @NotNull
    public final Map<String, FareInsuranceCriteriaStatus> getMapOfUserUpdatedInsuranceCriteria$flights_release() {
        return this.mapOfUserUpdatedInsuranceCriteria;
    }

    @NotNull
    public final InterfaceC5625s0<Integer> getPageScrollIndex() {
        return C5608k.m25678b(this._pageScrollIndex);
    }

    @NotNull
    public final InterfaceC5625s0<FlightsDetailsAndFaresData> getPresentationData() {
        return C5608k.m25678b(this._presentationData);
    }

    public final int getSelectedCodeShareIndex() {
        return this.selectedCodeShareIndex;
    }

    /* renamed from: getSelectedTokensInput$flights_release, reason: from getter */
    public final FlightsOneClickFareLastSelectedTokensInput getSelectedTokensInput() {
        return this.selectedTokensInput;
    }

    /* renamed from: isBargainFare$flights_release, reason: from getter */
    public final boolean getIsBargainFare() {
        return this.isBargainFare;
    }

    /* renamed from: isFromSponsoredContent$flights_release, reason: from getter */
    public final boolean getIsFromSponsoredContent() {
        return this.isFromSponsoredContent;
    }

    public final void onPriceMatchPromiseToggled(boolean toggledOn, @NotNull InsuranceCriteriaFragment action, String jcidOrToken) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (jcidOrToken != null) {
            this.mapOfUserUpdatedInsuranceCriteria.put(jcidOrToken, new FareInsuranceCriteriaStatus(action.getInsuranceCriteria(), toggledOn, action.getJcidWithoutInsurance()));
        }
    }

    public abstract void onSelectedFare(@NotNull AbstractC24049c action);

    public final void resetUserUpdatedInsuranceCriteria() {
        this.mapOfUserUpdatedInsuranceCriteria.clear();
    }

    public final void setBargainFare$flights_release(boolean z14) {
        this.isBargainFare = z14;
    }

    public final void setCurrentLegNumber$flights_release(int i14) {
        this.currentLegNumber = i14;
    }

    public final void setDetailAndFareWithoutCodeShare(@NotNull FlightsDetailsAndFaresPresentation data, List<FlightsStandardOffer.Airline> airline) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.selectedCodeShareIndex = 0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C31383i.m93494c(data, airline, this.selectedCodeShareIndex, false));
        this.detailsAndFaresPresentations = arrayList;
        setDetailAndPresentation(FlightsDetailsAndFaresData.m93481b(C31383i.m93495d(data, airline, 0, false, 2, null), null, null, null, null, null, null, null, null, this.selectedCodeShareIndex, SuggestionResultType.REGION, null));
    }

    public final void setDetailAndPresentation(@NotNull FlightsDetailsAndFaresData detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        this._presentationData.setValue(detail);
    }

    public final void setDetailsAndFaresPresentations(List<FlightsDetailsAndFaresData> list) {
        this.detailsAndFaresPresentations = list;
    }

    public final void setFromSponsoredContent$flights_release(boolean z14) {
        this.isFromSponsoredContent = z14;
    }

    public final void setMapOfUserUpdatedInsuranceCriteria$flights_release(@NotNull Map<String, FareInsuranceCriteriaStatus> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mapOfUserUpdatedInsuranceCriteria = map;
    }

    public abstract void setNavigationSource(@NotNull FlightsNavigationSource navigationSource);

    public final void setPresentationData(@NotNull FlightsDetailsAndFaresPresentation data, int legNumber, boolean bargainFare, int fareScrollIndex, FlightsOneClickFareLastSelectedTokensInput selectedTokensInput, List<FlightsStandardOffer.Airline> airline, boolean isFromSponsoredContent) {
        Intrinsics.checkNotNullParameter(data, "data");
        setPresentationData(data, airline);
        this.currentLegNumber = legNumber;
        this.isBargainFare = bargainFare;
        this._pageScrollIndex.setValue(Integer.valueOf(fareScrollIndex));
        this.dialogId = DetailsAndFaresExtensionsKt.getDialogIdString$default(data, false, 1, null);
        this.selectedTokensInput = selectedTokensInput;
        this.isFromSponsoredContent = isFromSponsoredContent;
    }

    public final void setSelectedCodeShareIndex(int i14) {
        this.selectedCodeShareIndex = i14;
    }

    public final void setSelectedTokensInput$flights_release(FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput) {
        this.selectedTokensInput = flightsOneClickFareLastSelectedTokensInput;
    }

    private final void setPresentationData(FlightsDetailsAndFaresPresentation data, List<FlightsStandardOffer.Airline> airline) {
        boolean z14;
        int codeShareOfferCount = DetailsAndFaresExtensionsKt.getCodeShareOfferCount(data);
        if (codeShareOfferCount > 1) {
            List<FlightsDetailsAndFaresData> list = this.detailsAndFaresPresentations;
            if (list == null) {
                z14 = true;
                break;
            }
            List<FlightsDetailsAndFaresData> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((FlightsDetailsAndFaresData) it.next()).getFlightsDetailsAndFares() == null) {
                        z14 = true;
                        break;
                    }
                }
            }
            z14 = false;
            List<FlightsDetailsAndFaresData> list3 = this.detailsAndFaresPresentations;
            if (list3 != null && !list3.isEmpty() && !z14) {
                List<FlightsDetailsAndFaresData> list4 = this.detailsAndFaresPresentations;
                if (list4 == null || list4.size() != 1) {
                    return;
                }
                setDetailAndFareWithoutCodeShare(data, airline);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(C31383i.m93495d(data, airline, this.selectedCodeShareIndex, false, 4, null));
            int i14 = codeShareOfferCount - 1;
            for (int i15 = 0; i15 < i14; i15++) {
                arrayList.add(DetailsAndFaresExtensionsKt.toCodeShareLoadingDetailsAndFaresData(data, this.selectedCodeShareIndex));
            }
            this.detailsAndFaresPresentations = arrayList;
            FlightsDetailsAndFaresData flightsDetailsAndFaresDataM93495d = (FlightsDetailsAndFaresData) CollectionsKt.m123365x0(arrayList, this.selectedCodeShareIndex);
            if (flightsDetailsAndFaresDataM93495d == null) {
                flightsDetailsAndFaresDataM93495d = C31383i.m93495d(data, airline, 0, false, 2, null);
            }
            setDetailAndPresentation(flightsDetailsAndFaresDataM93495d);
            return;
        }
        setDetailAndFareWithoutCodeShare(data, airline);
    }

    public static /* synthetic */ void getDetailsAndFaresPresentations$annotations() {
    }
}
