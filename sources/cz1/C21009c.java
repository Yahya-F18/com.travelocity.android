package cz1;

import bz1.DestinationTypeAheadField;
import bz1.Icon;
import bz1.SourceTypeAheadField;
import bz1.TCEButton;
import bz1.TCECalendarComponentData;
import bz1.TCECalendarContentData;
import bz1.TCECategoryPrice;
import bz1.TCECostEstimates;
import bz1.TCEEstimatedResult;
import bz1.TCEInputEstimatePayload;
import bz1.TCEMonth;
import bz1.TCEMoreInfoTrigger;
import bz1.TCESearchParams;
import bz1.TCEServerError;
import bz1.TCEStepIndicator;
import bz1.TCETextInputData;
import bz1.TCETextInputFieldData;
import bz1.TCETypeAheadData;
import bz1.TripCostEstimatorData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.CostEstimatorInput;
import md0.CostInsightCollectionInput;
import md0.CostInsightDataInput;
import md0.qr0;
import md0.uh1;
import md0.wh1;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import p183dn.CostEstimatesFragment;
import p183dn.CostInsightCollectionFragment;
import p183dn.CostInsightDataFragment;
import p183dn.EGDSMoreInfoTriggerAction;
import p183dn.EgdsBasicStepInputFragment;
import p183dn.EgdsMoreInfoTrigger;
import p183dn.EstimateDisplaySection;
import p183dn.EstimatorCTASection;
import p183dn.EstimatorPackagesButtonFragment;
import p183dn.EstimatorSheetFragment;
import p183dn.ExploreEstimatorBasicStepInputFragment;
import p183dn.ExploreEstimatorButtonFragment;
import p183dn.ExploreEstimatorTextInputFieldFragment;
import p183dn.ExploreEstimatorTypeAheadFragment;
import p183dn.TripCostEstimatorTypeAhead;
import p709wm.DestinationTripCostEstimatorQuery;
import re.EgdsTextInputField;
import re.IconFragment;
import re.UiActionFragment;
import re.UiLinkActionFragment;

/* compiled from: TripCostMapper.kt */
@Metadata(m122959d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b*\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u0001*\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0017\u001a\u00020\u0016*\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0011\u0010\"\u001a\u00020\u001d*\u00020!¢\u0006\u0004\b\"\u0010#\u001a\u0015\u0010&\u001a\u00020%*\u0004\u0018\u00010$H\u0000¢\u0006\u0004\b&\u0010'\u001a\u0015\u0010*\u001a\u00020)*\u0004\u0018\u00010(H\u0000¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010.\u001a\u0004\u0018\u00010-*\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b.\u0010/\u001a\u0017\u00102\u001a\u0004\u0018\u000101*\u0004\u0018\u000100H\u0000¢\u0006\u0004\b2\u00103\u001a\u0011\u00106\u001a\u000205*\u000204¢\u0006\u0004\b6\u00107\u001a\u0011\u00109\u001a\u000208*\u00020\u001e¢\u0006\u0004\b9\u0010:\u001a\u0013\u0010=\u001a\u00020<*\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>\u001a\u0011\u0010A\u001a\u00020@*\u00020?¢\u0006\u0004\bA\u0010B\u001a\u0011\u0010E\u001a\u00020D*\u00020C¢\u0006\u0004\bE\u0010F\u001a\u0013\u0010I\u001a\u00020H*\u0004\u0018\u00010G¢\u0006\u0004\bI\u0010J\u001a\u0015\u0010M\u001a\u0004\u0018\u00010L*\u0004\u0018\u00010K¢\u0006\u0004\bM\u0010N\u001a\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000P\"\u0004\b\u0000\u0010O*\u00028\u0000¢\u0006\u0004\bQ\u0010R¨\u0006S"}, m122960d2 = {"Lre/tu;", "Lbz1/f0;", "k", "(Lre/tu;)Lbz1/f0;", "Ldn/x5;", "", "monthId", "Lbz1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldn/x5;Ljava/lang/String;)Lbz1/f;", "Ldn/x5$a;", "", "Lbz1/a0;", "b", "(Ldn/x5$a;)Ljava/util/List;", "Ldn/c9;", "Ln10/e0;", "h", "(Ldn/c9;)Ln10/e0;", "s", "(Ldn/c9;)Lbz1/f0;", "Ldn/q6;", "Lbz1/h0;", "u", "(Ldn/q6;)Lbz1/h0;", "Ldn/n6;", "Lbz1/g0;", "t", "(Ldn/n6;)Lbz1/g0;", "Lbz1/i0;", "Lbz1/z;", "m", "(Lbz1/i0;)Lbz1/z;", "Lwm/j$d;", "d", "(Lwm/j$d;)Lbz1/i0;", "Lwm/j$e;", "Lbz1/a;", "i", "(Lwm/j$e;)Lbz1/a;", "Lwm/j$n;", "Lbz1/c;", "j", "(Lwm/j$n;)Lbz1/c;", "Ldn/h6;", "Lbz1/e0;", "r", "(Ldn/h6;)Lbz1/e0;", "Ldn/k6;", "Lbz1/d;", "n", "(Ldn/k6;)Lbz1/d;", "Ldn/i5;", "Lbz1/y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldn/i5;)Lbz1/y;", "Lmd0/q50;", "e", "(Lbz1/z;)Lmd0/q50;", "Lwm/j$c;", "Lbz1/x;", "o", "(Lwm/j$c;)Lbz1/x;", "Ldn/g1;", "Lmd0/s50;", PhoneLaunchActivity.TAG, "(Ldn/g1;)Lmd0/s50;", "Ldn/j1;", "Lmd0/u50;", "g", "(Ldn/j1;)Lmd0/u50;", "Ldn/i5$c;", "Lbz1/b0;", "p", "(Ldn/i5$c;)Lbz1/b0;", "Lwm/j$m;", "Lbz1/d0;", "q", "(Lwm/j$m;)Lbz1/d0;", "T", "Lma/w0;", "l", "(Ljava/lang/Object;)Lma/w0;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cz1.c */
/* loaded from: classes18.dex */
public final class C21009c {
    /* renamed from: a */
    public static final TCECalendarContentData m61567a(EstimatorSheetFragment c22741x5, String str) {
        Object next;
        ExploreEstimatorButtonFragment c22601k6M66652a;
        TCEButton tCEButtonM61580n = null;
        if (c22741x5 == null) {
            return null;
        }
        EstimatorSheetFragment.MonthsToggleButtonGroup aVarM66642a = c22741x5.getMonthsToggleButtonGroup();
        String strM66647a = aVarM66642a != null ? aVarM66642a.getMonthSelectionTitle() : null;
        if (strM66647a == null) {
            strM66647a = "";
        }
        List<TCEMonth> listM61568b = m61568b(c22741x5.getMonthsToggleButtonGroup());
        if (listM61568b == null) {
            listM61568b = C41063f.m123527n();
        }
        List<TCEMonth> listM61568b2 = m61568b(c22741x5.getMonthsToggleButtonGroup());
        if (listM61568b2 == null) {
            listM61568b2 = C41063f.m123527n();
        }
        Iterator<T> it = listM61568b2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((TCEMonth) next).getId(), str)) {
                break;
            }
        }
        TCEMonth tCEMonth = (TCEMonth) next;
        EstimatorSheetFragment.SheetDoneButton cVarM66644c = c22741x5.getSheetDoneButton();
        if (cVarM66644c != null && (c22601k6M66652a = cVarM66644c.getExploreEstimatorButtonFragment()) != null) {
            tCEButtonM61580n = m61580n(c22601k6M66652a);
        }
        return new TCECalendarContentData(strM66647a, listM61568b, tCEMonth, tCEButtonM61580n);
    }

    /* renamed from: b */
    public static final List<TCEMonth> m61568b(EstimatorSheetFragment.MonthsToggleButtonGroup aVar) {
        String str;
        String str2;
        String str3;
        String str4;
        if (aVar == null) {
            return null;
        }
        List<EstimatorSheetFragment.Option> listM66648b = aVar.m66648b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM66648b, 10));
        for (EstimatorSheetFragment.Option bVar : listM66648b) {
            String egdsElementId = bVar.getToggleButton().getTripCostEstimatorToggleButton().getEgdsElementId();
            if (egdsElementId == null) {
                egdsElementId = "";
            }
            String name = bVar.getToggleButton().getTripCostEstimatorToggleButton().getName();
            if (name == null) {
                name = "";
            }
            String primary = bVar.getToggleButton().getTripCostEstimatorToggleButton().getPrimary();
            if (primary == null) {
                primary = "";
            }
            String strM66649a = bVar.getSelectedAnalytics();
            if (strM66649a == null) {
                strM66649a = "";
            }
            String strM66651c = bVar.getUnSelectedAnalytics();
            if (strM66651c == null) {
                String str5 = strM66649a;
                str4 = "";
                str = name;
                str2 = primary;
                str3 = str5;
            } else {
                str = name;
                str2 = primary;
                str3 = strM66649a;
                str4 = strM66651c;
            }
            arrayList.add(new TCEMonth(egdsElementId, str, str2, str3, str4));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public static final TCEEstimatedResult m61569c(@NotNull EstimateDisplaySection c22578i5) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(c22578i5, "<this>");
        String strM66044a = c22578i5.getAnalyticsPayload();
        String str = strM66044a == null ? "" : strM66044a;
        String strM66048e = c22578i5.getTotalTripEstimate();
        String str2 = strM66048e == null ? "" : strM66048e;
        String strM66047d = c22578i5.getPerTravelerEstimate();
        String str3 = strM66047d == null ? "" : strM66047d;
        List<EstimateDisplaySection.EstimatePerCategory> listM66045b = c22578i5.m66045b();
        if (listM66045b != null) {
            List<EstimateDisplaySection.EstimatePerCategory> list = listM66045b;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (EstimateDisplaySection.EstimatePerCategory aVar : list) {
                listM123527n.add(new TCECategoryPrice(aVar.getCostEstimatePerCategoryFragment().getIcon().getIcon().getToken(), aVar.getCostEstimatePerCategoryFragment().getEstimate()));
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new TCEEstimatedResult(str, str2, str3, listM123527n, m61582p(c22578i5.getMoreInfoTrigger()));
    }

    @NotNull
    /* renamed from: d */
    public static final TripCostEstimatorData m61570d(@NotNull DestinationTripCostEstimatorQuery.Data dVar) {
        String str;
        EstimatorSheetFragment c22741x5;
        String str2;
        String str3;
        EstimateDisplaySection c22578i5M252601a;
        CostEstimatesFragment c22497b1M252594a;
        EstimatorSheetFragment c22741x5M252605a;
        EstimatorSheetFragment.Toolbar fVarM66646e;
        EstimatorSheetFragment.Title dVarM66657a;
        EstimatorSheetFragment c22741x5M252605a2;
        EstimatorCTASection c22633n5M252603a;
        EstimatorCTASection.ViewPackagesSuggestion cVarM66222c;
        EstimatorPackagesButtonFragment c22688s5M66227a;
        EstimatorPackagesButtonFragment.PackagesButton bVarM66436g;
        EstimatorCTASection c22633n5M252603a2;
        EstimatorCTASection.ViewHotelsSuggestion bVarM66221b;
        EstimatorCTASection c22633n5M252603a3;
        EstimatorCTASection.GetEstimateButton aVarM66220a;
        ExploreEstimatorBasicStepInputFragment c22568h6M252609a;
        ExploreEstimatorBasicStepInputFragment c22568h6M252607a;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        String strM252619a = dVar.getTripCostEstimator().getAnalyticsPayload();
        String str4 = strM252619a == null ? "" : strM252619a;
        String strM252626h = dVar.getTripCostEstimator().getHeading();
        String str5 = strM252626h == null ? "" : strM252626h;
        String strM252632n = dVar.getTripCostEstimator().getSubHeading();
        String str6 = strM252632n == null ? "" : strM252632n;
        DestinationTypeAheadField c7245aM61575i = m61575i(dVar.getTripCostEstimator().getDestinationTypeahead());
        SourceTypeAheadField c7249cM61576j = m61576j(dVar.getTripCostEstimator().getSourceTypeahead());
        DestinationTripCostEstimatorQuery.SourceTypeahead nVarM252631m = dVar.getTripCostEstimator().getSourceTypeahead();
        TCETypeAheadData c7260h0M61587u = m61587u(nVarM252631m != null ? nVarM252631m.getExploreEstimatorTypeAheadFragment() : null);
        DestinationTripCostEstimatorQuery.DestinationTypeahead eVarM252621c = dVar.getTripCostEstimator().getDestinationTypeahead();
        TCETypeAheadData c7260h0M61587u2 = m61587u(eVarM252621c != null ? eVarM252621c.getExploreEstimatorTypeAheadFragment() : null);
        DestinationTripCostEstimatorQuery.NumDaysStepInput jVarM252627i = dVar.getTripCostEstimator().getNumDaysStepInput();
        TCEStepIndicator tCEStepIndicatorM61584r = (jVarM252627i == null || (c22568h6M252607a = jVarM252627i.getExploreEstimatorBasicStepInputFragment()) == null) ? null : m61584r(c22568h6M252607a);
        DestinationTripCostEstimatorQuery.NumRoomsStepInput kVarM252628j = dVar.getTripCostEstimator().getNumRoomsStepInput();
        TCEStepIndicator tCEStepIndicatorM61584r2 = (kVarM252628j == null || (c22568h6M252609a = kVarM252628j.getExploreEstimatorBasicStepInputFragment()) == null) ? null : m61584r(c22568h6M252609a);
        DestinationTripCostEstimatorQuery.NumTravelersStepInput lVarM252629k = dVar.getTripCostEstimator().getNumTravelersStepInput();
        TCEStepIndicator tCEStepIndicatorM61584r3 = m61584r(lVarM252629k != null ? lVarM252629k.getExploreEstimatorBasicStepInputFragment() : null);
        DestinationTripCostEstimatorQuery.EstimatorCTASection hVarM252624f = dVar.getTripCostEstimator().getEstimatorCTASection();
        TCEButton tCEButtonM61580n = m61580n((hVarM252624f == null || (c22633n5M252603a3 = hVarM252624f.getEstimatorCTASection()) == null || (aVarM66220a = c22633n5M252603a3.getGetEstimateButton()) == null) ? null : aVarM66220a.getExploreEstimatorButtonFragment());
        DestinationTripCostEstimatorQuery.EstimatorCTASection hVarM252624f2 = dVar.getTripCostEstimator().getEstimatorCTASection();
        TCEButton tCEButtonM61580n2 = m61580n((hVarM252624f2 == null || (c22633n5M252603a2 = hVarM252624f2.getEstimatorCTASection()) == null || (bVarM66221b = c22633n5M252603a2.getViewHotelsSuggestion()) == null) ? null : bVarM66221b.getExploreEstimatorButtonFragment());
        DestinationTripCostEstimatorQuery.EstimatorCTASection hVarM252624f3 = dVar.getTripCostEstimator().getEstimatorCTASection();
        TCEButton tCEButtonM61580n3 = m61580n((hVarM252624f3 == null || (c22633n5M252603a = hVarM252624f3.getEstimatorCTASection()) == null || (cVarM66222c = c22633n5M252603a.getViewPackagesSuggestion()) == null || (c22688s5M66227a = cVarM66222c.getEstimatorPackagesButtonFragment()) == null || (bVarM66436g = c22688s5M66227a.getPackagesButton()) == null) ? null : bVarM66436g.getExploreEstimatorButtonFragment());
        DestinationTripCostEstimatorQuery.EstimatorSheet iVarM252625g = dVar.getTripCostEstimator().getEstimatorSheet();
        String strM66643b = (iVarM252625g == null || (c22741x5M252605a2 = iVarM252625g.getEstimatorSheetFragment()) == null) ? null : c22741x5M252605a2.getSheetCloseAnalyticsPayload();
        String str7 = strM66643b == null ? "" : strM66643b;
        DestinationTripCostEstimatorQuery.EstimatorSheet iVarM252625g2 = dVar.getTripCostEstimator().getEstimatorSheet();
        String strM66654a = (iVarM252625g2 == null || (c22741x5M252605a = iVarM252625g2.getEstimatorSheetFragment()) == null || (fVarM66646e = c22741x5M252605a.getToolbar()) == null || (dVarM66657a = fVarM66646e.getTitle()) == null) ? null : dVarM66657a.getPrimary();
        String str8 = strM66654a != null ? strM66654a : "";
        DestinationTripCostEstimatorQuery.DurationTextInput fVarM252622d = dVar.getTripCostEstimator().getDurationTextInput();
        TCETextInputFieldData tCETextInputFieldDataM61586t = m61586t(fVarM252622d != null ? fVarM252622d.getExploreEstimatorTextInputFieldFragment() : null);
        DestinationTripCostEstimatorQuery.EstimatorSheet iVarM252625g3 = dVar.getTripCostEstimator().getEstimatorSheet();
        if (iVarM252625g3 != null) {
            EstimatorSheetFragment c22741x5M252605a3 = iVarM252625g3.getEstimatorSheetFragment();
            str = str4;
            c22741x5 = c22741x5M252605a3;
        } else {
            str = str4;
            c22741x5 = null;
        }
        DestinationTripCostEstimatorQuery.CostEstimates cVarM252620b = dVar.getTripCostEstimator().getCostEstimates();
        if (cVarM252620b == null || (c22497b1M252594a = cVarM252620b.getCostEstimatesFragment()) == null) {
            str2 = str5;
            str3 = null;
        } else {
            String strM65751c = c22497b1M252594a.getMonth();
            str2 = str5;
            str3 = strM65751c;
        }
        TCECalendarComponentData c7253e = new TCECalendarComponentData(str7, str8, tCETextInputFieldDataM61586t, m61567a(c22741x5, str3));
        DestinationTripCostEstimatorQuery.EstimateDisplaySection gVarM252623e = dVar.getTripCostEstimator().getEstimateDisplaySection();
        return new TripCostEstimatorData(str, str2, str6, c7245aM61575i, c7249cM61576j, c7260h0M61587u, c7260h0M61587u2, tCEStepIndicatorM61584r, tCEStepIndicatorM61584r2, tCEStepIndicatorM61584r3, tCEButtonM61580n, tCEButtonM61580n3, tCEButtonM61580n2, c7253e, (gVarM252623e == null || (c22578i5M252601a = gVarM252623e.getEstimateDisplaySection()) == null) ? null : m61569c(c22578i5M252601a), m61581o(dVar.getTripCostEstimator().getCostEstimates()), m61583q(dVar.getTripCostEstimator().getServerSideErrorDialog()));
    }

    @NotNull
    /* renamed from: e */
    public static final CostEstimatorInput m61571e(@NotNull TCEInputEstimatePayload tCEInputEstimatePayload) {
        Intrinsics.checkNotNullParameter(tCEInputEstimatePayload, "<this>");
        boolean isNewLocationIdentified = tCEInputEstimatePayload.getIsNewLocationIdentified();
        AbstractC46506w0 abstractC46506w0M61578l = m61578l(tCEInputEstimatePayload.getSearchParams().getSourceId());
        AbstractC46506w0 abstractC46506w0M61578l2 = m61578l(tCEInputEstimatePayload.getSearchParams().getDestinationId());
        TCEMonth month = tCEInputEstimatePayload.getSearchParams().getMonth();
        String id4 = month != null ? month.getId() : null;
        if (id4 == null) {
            id4 = "";
        }
        return new CostEstimatorInput(abstractC46506w0M61578l2, m61578l(tCEInputEstimatePayload.m30681d()), m61578l(tCEInputEstimatePayload.getFoodInsight()), isNewLocationIdentified, m61578l(id4), tCEInputEstimatePayload.getSearchParams().getDays(), tCEInputEstimatePayload.getSearchParams().getRooms(), tCEInputEstimatePayload.getSearchParams().getTravelers(), abstractC46506w0M61578l, m61578l(tCEInputEstimatePayload.m30685h()));
    }

    @NotNull
    /* renamed from: f */
    public static final CostInsightCollectionInput m61572f(@NotNull CostInsightCollectionFragment c22552g1) {
        Intrinsics.checkNotNullParameter(c22552g1, "<this>");
        return new CostInsightCollectionInput(c22552g1.getKey(), m61573g(c22552g1.getValue().getCostInsightDataFragment()));
    }

    @NotNull
    /* renamed from: g */
    public static final CostInsightDataInput m61573g(@NotNull CostInsightDataFragment costInsightDataFragment) {
        Intrinsics.checkNotNullParameter(costInsightDataFragment, "<this>");
        return new CostInsightDataInput(m61578l(costInsightDataFragment.getAvgCost()), m61578l(costInsightDataFragment.getMaxCost()), m61578l(costInsightDataFragment.getMinCost()));
    }

    @NotNull
    /* renamed from: h */
    public static final TypeaheadInfoFragment m61574h(TripCostEstimatorTypeAhead c22516c9) {
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f2;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f3;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f4;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f5;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f6;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f7;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f8;
        String strM65817i = null;
        String strM65809a = (c22516c9 == null || (bVarM65804f8 = c22516c9.getTypeaheadInfo()) == null) ? null : bVarM65804f8.getClient();
        boolean zM65813e = false;
        boolean zM65818j = (c22516c9 == null || (bVarM65804f7 = c22516c9.getTypeaheadInfo()) == null) ? false : bVarM65804f7.getIsDestination();
        String strM65811c = (c22516c9 == null || (bVarM65804f6 = c22516c9.getTypeaheadInfo()) == null) ? null : bVarM65804f6.getLineOfBusiness();
        Integer numM65812d = (c22516c9 == null || (bVarM65804f5 = c22516c9.getTypeaheadInfo()) == null) ? null : bVarM65804f5.getMaxNumberOfResults();
        if (c22516c9 != null && (bVarM65804f4 = c22516c9.getTypeaheadInfo()) != null) {
            zM65813e = bVarM65804f4.getPersonalize();
        }
        Integer numM65815g = (c22516c9 == null || (bVarM65804f3 = c22516c9.getTypeaheadInfo()) == null) ? null : bVarM65804f3.getRegionType();
        String strM65814f = (c22516c9 == null || (bVarM65804f2 = c22516c9.getTypeaheadInfo()) == null) ? null : bVarM65804f2.getRegionId();
        if (c22516c9 != null && (bVarM65804f = c22516c9.getTypeaheadInfo()) != null) {
            strM65817i = bVarM65804f.getTypeaheadFeatures();
        }
        return new TypeaheadInfoFragment(strM65809a, zM65818j, strM65811c, numM65812d, null, zM65813e, numM65815g, strM65814f, strM65817i, null);
    }

    @NotNull
    /* renamed from: i */
    public static final DestinationTypeAheadField m61575i(DestinationTripCostEstimatorQuery.DestinationTypeahead eVar) {
        String str;
        uh1 uh1VarM65806b;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b;
        TripCostEstimatorTypeAhead c22516c9M66380a;
        TripCostEstimatorTypeAhead.LeftIcon aVarM65800b;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a2;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b2;
        TripCostEstimatorTypeAhead c22516c9M66380a2;
        TripCostEstimatorTypeAhead.LeftIcon aVarM65800b2;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a3;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b3;
        TripCostEstimatorTypeAhead c22516c9M66380a3;
        TripCostEstimatorTypeAhead.LeftIcon aVarM65800b3;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a4;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b4;
        TripCostEstimatorTypeAhead c22516c9M66380a4;
        TripCostEstimatorTypeAhead.LeftIcon aVarM65800b4;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a5;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b5;
        TripCostEstimatorTypeAhead c22516c9M66380a5;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a6;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b6;
        TripCostEstimatorTypeAhead c22516c9M66380a6;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a7;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b7;
        TripCostEstimatorTypeAhead c22516c9M66380a7;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f2;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a8;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b8;
        TripCostEstimatorTypeAhead c22516c9M66380a8;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f3;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a9;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b9;
        TripCostEstimatorTypeAhead c22516c9M66380a9;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f4;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a10;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b10;
        TripCostEstimatorTypeAhead c22516c9M66380a10;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f5;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a11;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b11;
        TripCostEstimatorTypeAhead c22516c9M66380a11;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f6;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a12;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b12;
        TripCostEstimatorTypeAhead c22516c9M66380a12;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f7;
        ExploreEstimatorTypeAheadFragment c22667q6M252597a13;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b13;
        TripCostEstimatorTypeAhead c22516c9M66380a13;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f8;
        wh1 wh1VarM65807c = null;
        String strM65809a = (eVar == null || (c22667q6M252597a13 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b13 = c22667q6M252597a13.getTypeahead()) == null || (c22516c9M66380a13 = aVarM66379b13.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f8 = c22516c9M66380a13.getTypeaheadInfo()) == null) ? null : bVarM65804f8.getClient();
        boolean zM65813e = false;
        boolean zM65818j = (eVar == null || (c22667q6M252597a12 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b12 = c22667q6M252597a12.getTypeahead()) == null || (c22516c9M66380a12 = aVarM66379b12.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f7 = c22516c9M66380a12.getTypeaheadInfo()) == null) ? false : bVarM65804f7.getIsDestination();
        String strM65811c = (eVar == null || (c22667q6M252597a11 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b11 = c22667q6M252597a11.getTypeahead()) == null || (c22516c9M66380a11 = aVarM66379b11.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f6 = c22516c9M66380a11.getTypeaheadInfo()) == null) ? null : bVarM65804f6.getLineOfBusiness();
        Integer numM65812d = (eVar == null || (c22667q6M252597a10 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b10 = c22667q6M252597a10.getTypeahead()) == null || (c22516c9M66380a10 = aVarM66379b10.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f5 = c22516c9M66380a10.getTypeaheadInfo()) == null) ? null : bVarM65804f5.getMaxNumberOfResults();
        if (eVar != null && (c22667q6M252597a9 = eVar.getExploreEstimatorTypeAheadFragment()) != null && (aVarM66379b9 = c22667q6M252597a9.getTypeahead()) != null && (c22516c9M66380a9 = aVarM66379b9.getTripCostEstimatorTypeAhead()) != null && (bVarM65804f4 = c22516c9M66380a9.getTypeaheadInfo()) != null) {
            zM65813e = bVarM65804f4.getPersonalize();
        }
        TypeaheadInfoFragment typeaheadInfoFragment = new TypeaheadInfoFragment(strM65809a, zM65818j, strM65811c, numM65812d, null, zM65813e, (eVar == null || (c22667q6M252597a8 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b8 = c22667q6M252597a8.getTypeahead()) == null || (c22516c9M66380a8 = aVarM66379b8.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f3 = c22516c9M66380a8.getTypeaheadInfo()) == null) ? null : bVarM65804f3.getRegionType(), (eVar == null || (c22667q6M252597a7 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b7 = c22667q6M252597a7.getTypeahead()) == null || (c22516c9M66380a7 = aVarM66379b7.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f2 = c22516c9M66380a7.getTypeaheadInfo()) == null) ? null : bVarM65804f2.getRegionId(), (eVar == null || (c22667q6M252597a6 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b6 = c22667q6M252597a6.getTypeahead()) == null || (c22516c9M66380a6 = aVarM66379b6.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f = c22516c9M66380a6.getTypeaheadInfo()) == null) ? null : bVarM65804f.getTypeaheadFeatures(), null);
        String strM65801c = (eVar == null || (c22667q6M252597a5 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b5 = c22667q6M252597a5.getTypeahead()) == null || (c22516c9M66380a5 = aVarM66379b5.getTripCostEstimatorTypeAhead()) == null) ? null : c22516c9M66380a5.getPlaceholder();
        if (strM65801c == null) {
            strM65801c = "";
            str = strM65801c;
        } else {
            str = "";
        }
        qr0 qr0Var = qr0.f198567g;
        String strM65808d = (eVar == null || (c22667q6M252597a4 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b4 = c22667q6M252597a4.getTypeahead()) == null || (c22516c9M66380a4 = aVarM66379b4.getTripCostEstimatorTypeAhead()) == null || (aVarM65800b4 = c22516c9M66380a4.getLeftIcon()) == null) ? null : aVarM65800b4.getToken();
        if (strM65808d == null) {
            strM65808d = str;
        }
        String strM65805a = (eVar == null || (c22667q6M252597a3 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b3 = c22667q6M252597a3.getTypeahead()) == null || (c22516c9M66380a3 = aVarM66379b3.getTripCostEstimatorTypeAhead()) == null || (aVarM65800b3 = c22516c9M66380a3.getLeftIcon()) == null) ? null : aVarM65800b3.getId();
        if (strM65805a != null) {
            str = strM65805a;
        }
        if (eVar == null || (c22667q6M252597a2 = eVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b2 = c22667q6M252597a2.getTypeahead()) == null || (c22516c9M66380a2 = aVarM66379b2.getTripCostEstimatorTypeAhead()) == null || (aVarM65800b2 = c22516c9M66380a2.getLeftIcon()) == null || (uh1VarM65806b = aVarM65800b2.getSize()) == null) {
            uh1VarM65806b = uh1.SMALL;
        }
        if (eVar != null && (c22667q6M252597a = eVar.getExploreEstimatorTypeAheadFragment()) != null && (aVarM66379b = c22667q6M252597a.getTypeahead()) != null && (c22516c9M66380a = aVarM66379b.getTripCostEstimatorTypeAhead()) != null && (aVarM65800b = c22516c9M66380a.getLeftIcon()) != null) {
            wh1VarM65807c = aVarM65800b.getTheme();
        }
        return new DestinationTypeAheadField(typeaheadInfoFragment, strM65801c, qr0Var, false, new Icon(strM65808d, str, uh1VarM65806b, wh1VarM65807c));
    }

    @NotNull
    /* renamed from: j */
    public static final SourceTypeAheadField m61576j(DestinationTripCostEstimatorQuery.SourceTypeahead nVar) {
        uh1 uh1VarM65806b;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b;
        TripCostEstimatorTypeAhead c22516c9M66380a;
        TripCostEstimatorTypeAhead.LeftIcon aVarM65800b;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a2;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b2;
        TripCostEstimatorTypeAhead c22516c9M66380a2;
        TripCostEstimatorTypeAhead.LeftIcon aVarM65800b2;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a3;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b3;
        TripCostEstimatorTypeAhead c22516c9M66380a3;
        TripCostEstimatorTypeAhead.LeftIcon aVarM65800b3;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a4;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b4;
        TripCostEstimatorTypeAhead c22516c9M66380a4;
        TripCostEstimatorTypeAhead.LeftIcon aVarM65800b4;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a5;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b5;
        TripCostEstimatorTypeAhead c22516c9M66380a5;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a6;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b6;
        TripCostEstimatorTypeAhead c22516c9M66380a6;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a7;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b7;
        TripCostEstimatorTypeAhead c22516c9M66380a7;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f2;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a8;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b8;
        TripCostEstimatorTypeAhead c22516c9M66380a8;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f3;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a9;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b9;
        TripCostEstimatorTypeAhead c22516c9M66380a9;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f4;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a10;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b10;
        TripCostEstimatorTypeAhead c22516c9M66380a10;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f5;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a11;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b11;
        TripCostEstimatorTypeAhead c22516c9M66380a11;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f6;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a12;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b12;
        TripCostEstimatorTypeAhead c22516c9M66380a12;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f7;
        ExploreEstimatorTypeAheadFragment c22667q6M252617a13;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b13;
        TripCostEstimatorTypeAhead c22516c9M66380a13;
        TripCostEstimatorTypeAhead.TypeaheadInfo bVarM65804f8;
        wh1 wh1VarM65807c = null;
        String strM65809a = (nVar == null || (c22667q6M252617a13 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b13 = c22667q6M252617a13.getTypeahead()) == null || (c22516c9M66380a13 = aVarM66379b13.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f8 = c22516c9M66380a13.getTypeaheadInfo()) == null) ? null : bVarM65804f8.getClient();
        boolean zM65813e = false;
        boolean zM65818j = (nVar == null || (c22667q6M252617a12 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b12 = c22667q6M252617a12.getTypeahead()) == null || (c22516c9M66380a12 = aVarM66379b12.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f7 = c22516c9M66380a12.getTypeaheadInfo()) == null) ? false : bVarM65804f7.getIsDestination();
        String strM65811c = (nVar == null || (c22667q6M252617a11 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b11 = c22667q6M252617a11.getTypeahead()) == null || (c22516c9M66380a11 = aVarM66379b11.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f6 = c22516c9M66380a11.getTypeaheadInfo()) == null) ? null : bVarM65804f6.getLineOfBusiness();
        Integer numM65812d = (nVar == null || (c22667q6M252617a10 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b10 = c22667q6M252617a10.getTypeahead()) == null || (c22516c9M66380a10 = aVarM66379b10.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f5 = c22516c9M66380a10.getTypeaheadInfo()) == null) ? null : bVarM65804f5.getMaxNumberOfResults();
        if (nVar != null && (c22667q6M252617a9 = nVar.getExploreEstimatorTypeAheadFragment()) != null && (aVarM66379b9 = c22667q6M252617a9.getTypeahead()) != null && (c22516c9M66380a9 = aVarM66379b9.getTripCostEstimatorTypeAhead()) != null && (bVarM65804f4 = c22516c9M66380a9.getTypeaheadInfo()) != null) {
            zM65813e = bVarM65804f4.getPersonalize();
        }
        TypeaheadInfoFragment typeaheadInfoFragment = new TypeaheadInfoFragment(strM65809a, zM65818j, strM65811c, numM65812d, null, zM65813e, (nVar == null || (c22667q6M252617a8 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b8 = c22667q6M252617a8.getTypeahead()) == null || (c22516c9M66380a8 = aVarM66379b8.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f3 = c22516c9M66380a8.getTypeaheadInfo()) == null) ? null : bVarM65804f3.getRegionType(), (nVar == null || (c22667q6M252617a7 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b7 = c22667q6M252617a7.getTypeahead()) == null || (c22516c9M66380a7 = aVarM66379b7.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f2 = c22516c9M66380a7.getTypeaheadInfo()) == null) ? null : bVarM65804f2.getRegionId(), (nVar == null || (c22667q6M252617a6 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b6 = c22667q6M252617a6.getTypeahead()) == null || (c22516c9M66380a6 = aVarM66379b6.getTripCostEstimatorTypeAhead()) == null || (bVarM65804f = c22516c9M66380a6.getTypeaheadInfo()) == null) ? null : bVarM65804f.getTypeaheadFeatures(), null);
        String strM65801c = (nVar == null || (c22667q6M252617a5 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b5 = c22667q6M252617a5.getTypeahead()) == null || (c22516c9M66380a5 = aVarM66379b5.getTripCostEstimatorTypeAhead()) == null) ? null : c22516c9M66380a5.getPlaceholder();
        if (strM65801c == null) {
            strM65801c = "";
        }
        qr0 qr0Var = qr0.f198567g;
        String strM65808d = (nVar == null || (c22667q6M252617a4 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b4 = c22667q6M252617a4.getTypeahead()) == null || (c22516c9M66380a4 = aVarM66379b4.getTripCostEstimatorTypeAhead()) == null || (aVarM65800b4 = c22516c9M66380a4.getLeftIcon()) == null) ? null : aVarM65800b4.getToken();
        if (strM65808d == null) {
            strM65808d = "";
        }
        String strM65805a = (nVar == null || (c22667q6M252617a3 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b3 = c22667q6M252617a3.getTypeahead()) == null || (c22516c9M66380a3 = aVarM66379b3.getTripCostEstimatorTypeAhead()) == null || (aVarM65800b3 = c22516c9M66380a3.getLeftIcon()) == null) ? null : aVarM65800b3.getId();
        String str = strM65805a != null ? strM65805a : "";
        if (nVar == null || (c22667q6M252617a2 = nVar.getExploreEstimatorTypeAheadFragment()) == null || (aVarM66379b2 = c22667q6M252617a2.getTypeahead()) == null || (c22516c9M66380a2 = aVarM66379b2.getTripCostEstimatorTypeAhead()) == null || (aVarM65800b2 = c22516c9M66380a2.getLeftIcon()) == null || (uh1VarM65806b = aVarM65800b2.getSize()) == null) {
            uh1VarM65806b = uh1.SMALL;
        }
        if (nVar != null && (c22667q6M252617a = nVar.getExploreEstimatorTypeAheadFragment()) != null && (aVarM66379b = c22667q6M252617a.getTypeahead()) != null && (c22516c9M66380a = aVarM66379b.getTripCostEstimatorTypeAhead()) != null && (aVarM65800b = c22516c9M66380a.getLeftIcon()) != null) {
            wh1VarM65807c = aVarM65800b.getTheme();
        }
        return new SourceTypeAheadField(typeaheadInfoFragment, strM65801c, null, null, qr0Var, false, new Icon(strM65808d, str, uh1VarM65806b, wh1VarM65807c));
    }

    @NotNull
    /* renamed from: k */
    public static final TCETextInputData m61577k(@NotNull EgdsTextInputField c65012tu) {
        IconFragment iconFragmentM203102a;
        Intrinsics.checkNotNullParameter(c65012tu, "<this>");
        boolean zM203097h = c65012tu.getReadOnly();
        String strM203094e = c65012tu.getLabel();
        EgdsTextInputField.LeftIcon aVarM203095f = c65012tu.getLeftIcon();
        String id4 = (aVarM203095f == null || (iconFragmentM203102a = aVarM203095f.getIconFragment()) == null) ? null : iconFragmentM203102a.getId();
        if (id4 == null) {
            id4 = "";
        }
        String strM203101l = c65012tu.getValue();
        return new TCETextInputData(zM203097h, strM203094e, id4, strM203101l != null ? strM203101l : "");
    }

    @NotNull
    /* renamed from: l */
    public static final <T> AbstractC46506w0<T> m61578l(T t14) {
        return new AbstractC46506w0.Present(t14);
    }

    @NotNull
    /* renamed from: m */
    public static final TCEInputEstimatePayload m61579m(@NotNull TripCostEstimatorData c7262i0) {
        TCECalendarContentData c7255fM30587b;
        Intrinsics.checkNotNullParameter(c7262i0, "<this>");
        String regionId = c7262i0.getSrcTypeAhead().getTypeAheadFieldData().getRegionId();
        String regionId2 = c7262i0.getDestTypeAhead().getTypeAheadFieldData().getRegionId();
        TCECalendarComponentData c7253eM30614d = c7262i0.getCalendarComponentData();
        TCEMonth tCEMonthM30601d = (c7253eM30614d == null || (c7255fM30587b = c7253eM30614d.getContentData()) == null) ? null : c7255fM30587b.getSelectedMonth();
        TCEStepIndicator tCEStepIndicatorM30616f = c7262i0.getDaysStepIndicator();
        int value = tCEStepIndicatorM30616f != null ? tCEStepIndicatorM30616f.getValue() : 0;
        TCEStepIndicator tCEStepIndicatorM30620j = c7262i0.getRoomsStepIndicator();
        int value2 = tCEStepIndicatorM30620j != null ? tCEStepIndicatorM30620j.getValue() : 0;
        TCEStepIndicator tCEStepIndicatorM30624n = c7262i0.getTravelersStepIndicator();
        TCESearchParams tCESearchParams = new TCESearchParams(regionId, regionId2, tCEMonthM30601d, value, value2, tCEStepIndicatorM30624n != null ? tCEStepIndicatorM30624n.getValue() : 0);
        TCETextInputData tCETextInputDataM30609b = c7262i0.getSrcTypeAhead().getTextInput();
        String value3 = tCETextInputDataM30609b != null ? tCETextInputDataM30609b.getValue() : null;
        String str = value3 == null ? "" : value3;
        TCETextInputData tCETextInputDataM30609b2 = c7262i0.getDestTypeAhead().getTextInput();
        String value4 = tCETextInputDataM30609b2 != null ? tCETextInputDataM30609b2.getValue() : null;
        String str2 = value4 == null ? "" : value4;
        TCECostEstimates c7277xM30615e = c7262i0.getCostEstimates();
        CostInsightDataInput u50VarM30671b = c7277xM30615e != null ? c7277xM30615e.getFoodInsight() : null;
        TCECostEstimates c7277xM30615e2 = c7262i0.getCostEstimates();
        List<CostInsightCollectionInput> listM30672c = c7277xM30615e2 != null ? c7277xM30615e2.m30672c() : null;
        TCECostEstimates c7277xM30615e3 = c7262i0.getCostEstimates();
        return new TCEInputEstimatePayload(false, str, str2, tCESearchParams, u50VarM30671b, listM30672c, c7277xM30615e3 != null ? c7277xM30615e3.m30670a() : null, 1, null);
    }

    /* renamed from: n */
    public static final TCEButton m61580n(ExploreEstimatorButtonFragment c22601k6) {
        UiActionFragment pe0VarM66113a;
        UiActionFragment.OnUILinkAction c64821aM202307a;
        UiLinkActionFragment ve0VarM202309a;
        UiActionFragment pe0VarM66113a2;
        UiActionFragment.OnUILinkAction c64821aM202307a2;
        UiLinkActionFragment ve0VarM202309a2;
        UiLinkActionFragment.Resource c65082aM203437b;
        String strM203436a = null;
        if (c22601k6 == null) {
            return null;
        }
        String strM66110a = c22601k6.getAnalyticsPayload();
        if (strM66110a == null) {
            strM66110a = "";
        }
        String strM66111b = c22601k6.getTitle();
        if (strM66111b == null) {
            strM66111b = "";
        }
        ExploreEstimatorButtonFragment.UiAction aVarM66112c = c22601k6.getUiAction();
        String strM203440a = (aVarM66112c == null || (pe0VarM66113a2 = aVarM66112c.getUiActionFragment()) == null || (c64821aM202307a2 = pe0VarM66113a2.getOnUILinkAction()) == null || (ve0VarM202309a2 = c64821aM202307a2.getUiLinkActionFragment()) == null || (c65082aM203437b = ve0VarM202309a2.getResource()) == null) ? null : c65082aM203437b.getValue();
        if (strM203440a == null) {
            strM203440a = "";
        }
        ExploreEstimatorButtonFragment.UiAction aVarM66112c2 = c22601k6.getUiAction();
        if (aVarM66112c2 != null && (pe0VarM66113a = aVarM66112c2.getUiActionFragment()) != null && (c64821aM202307a = pe0VarM66113a.getOnUILinkAction()) != null && (ve0VarM202309a = c64821aM202307a.getUiLinkActionFragment()) != null) {
            strM203436a = ve0VarM202309a.getAccessibility();
        }
        return new TCEButton(strM66110a, strM66111b, strM203436a != null ? strM203436a : "", strM203440a);
    }

    @NotNull
    /* renamed from: o */
    public static final TCECostEstimates m61581o(DestinationTripCostEstimatorQuery.CostEstimates cVar) {
        ArrayList arrayList;
        CostEstimatesFragment c22497b1M252594a;
        List<CostEstimatesFragment.FlightInsight> listM65749a;
        CostEstimatesFragment c22497b1M252594a2;
        CostEstimatesFragment.FoodInsight bVarM65750b;
        CostInsightDataFragment costInsightDataFragmentM65755a;
        CostEstimatesFragment c22497b1M252594a3;
        List<CostEstimatesFragment.FlightInsight> listM65749a2;
        CostEstimatesFragment c22497b1M252594a4;
        ArrayList arrayList2 = null;
        String strM65751c = (cVar == null || (c22497b1M252594a4 = cVar.getCostEstimatesFragment()) == null) ? null : c22497b1M252594a4.getMonth();
        if (strM65751c == null) {
            strM65751c = "";
        }
        if (cVar == null || (c22497b1M252594a3 = cVar.getCostEstimatesFragment()) == null || (listM65749a2 = c22497b1M252594a3.m65749a()) == null) {
            arrayList = null;
        } else {
            List<CostEstimatesFragment.FlightInsight> list = listM65749a2;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m61572f(((CostEstimatesFragment.FlightInsight) it.next()).getCostInsightCollectionFragment()));
            }
        }
        CostInsightDataInput u50VarM61573g = (cVar == null || (c22497b1M252594a2 = cVar.getCostEstimatesFragment()) == null || (bVarM65750b = c22497b1M252594a2.getFoodInsight()) == null || (costInsightDataFragmentM65755a = bVarM65750b.getCostInsightDataFragment()) == null) ? null : m61573g(costInsightDataFragmentM65755a);
        if (cVar != null && (c22497b1M252594a = cVar.getCostEstimatesFragment()) != null && (listM65749a = c22497b1M252594a.m65749a()) != null) {
            List<CostEstimatesFragment.FlightInsight> list2 = listM65749a;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(m61572f(((CostEstimatesFragment.FlightInsight) it4.next()).getCostInsightCollectionFragment()));
            }
        }
        return new TCECostEstimates(strM65751c, arrayList, u50VarM61573g, arrayList2);
    }

    @NotNull
    /* renamed from: p */
    public static final TCEMoreInfoTrigger m61582p(EstimateDisplaySection.MoreInfoTrigger cVar) {
        EstimateDisplaySection.MoreInfo bVarM66053a;
        EgdsMoreInfoTrigger c22545f5M66051a;
        EgdsMoreInfoTrigger.TriggerAction aVarM65904c;
        EGDSMoreInfoTriggerAction eGDSMoreInfoTriggerActionM65905a;
        EGDSMoreInfoTriggerAction.Sheet sheet;
        EstimateDisplaySection.MoreInfo bVarM66053a2;
        EgdsMoreInfoTrigger c22545f5M66051a2;
        EgdsMoreInfoTrigger.TriggerAction aVarM65904c2;
        EGDSMoreInfoTriggerAction eGDSMoreInfoTriggerActionM65905a2;
        EstimateDisplaySection.MoreInfo bVarM66053a3;
        EgdsMoreInfoTrigger c22545f5M66051a3;
        String closeText = null;
        String strM66054b = cVar != null ? cVar.getMoreInfoAnalytics() : null;
        String str = strM66054b == null ? "" : strM66054b;
        String strM66055c = cVar != null ? cVar.getMoreInfoTriggerActionAnalytics() : null;
        String str2 = strM66055c == null ? "" : strM66055c;
        String strM65903b = (cVar == null || (bVarM66053a3 = cVar.getMoreInfo()) == null || (c22545f5M66051a3 = bVarM66053a3.getEgdsMoreInfoTrigger()) == null) ? null : c22545f5M66051a3.getText();
        String str3 = strM65903b == null ? "" : strM65903b;
        String text = (cVar == null || (bVarM66053a2 = cVar.getMoreInfo()) == null || (c22545f5M66051a2 = bVarM66053a2.getEgdsMoreInfoTrigger()) == null || (aVarM65904c2 = c22545f5M66051a2.getTriggerAction()) == null || (eGDSMoreInfoTriggerActionM65905a2 = aVarM65904c2.getEGDSMoreInfoTriggerAction()) == null) ? null : eGDSMoreInfoTriggerActionM65905a2.getText();
        String str4 = text == null ? "" : text;
        if (cVar != null && (bVarM66053a = cVar.getMoreInfo()) != null && (c22545f5M66051a = bVarM66053a.getEgdsMoreInfoTrigger()) != null && (aVarM65904c = c22545f5M66051a.getTriggerAction()) != null && (eGDSMoreInfoTriggerActionM65905a = aVarM65904c.getEGDSMoreInfoTriggerAction()) != null && (sheet = eGDSMoreInfoTriggerActionM65905a.getSheet()) != null) {
            closeText = sheet.getCloseText();
        }
        return new TCEMoreInfoTrigger(str, str2, str3, str4, closeText == null ? "" : closeText, "");
    }

    /* renamed from: q */
    public static final TCEServerError m61583q(DestinationTripCostEstimatorQuery.ServerSideErrorDialog mVar) {
        if (mVar == null) {
            return null;
        }
        String strM252613a = mVar.getAnalyticsPayload();
        if (strM252613a == null) {
            strM252613a = "";
        }
        String strM252616d = mVar.getTitle();
        if (strM252616d == null) {
            strM252616d = "";
        }
        String strM252615c = mVar.getMessage();
        String str = strM252615c != null ? strM252615c : "";
        DestinationTripCostEstimatorQuery.Button aVarM252614b = mVar.getButton();
        return new TCEServerError(strM252613a, strM252616d, str, m61580n(aVarM252614b != null ? aVarM252614b.getExploreEstimatorButtonFragment() : null));
    }

    /* renamed from: r */
    public static final TCEStepIndicator m61584r(ExploreEstimatorBasicStepInputFragment c22568h6) {
        String str;
        EgdsBasicStepInputFragment egdsBasicStepInputFragmentM65991a;
        EgdsBasicStepInputFragment egdsBasicStepInputFragmentM65991a2;
        EgdsBasicStepInputFragment egdsBasicStepInputFragmentM65991a3;
        Integer min;
        EgdsBasicStepInputFragment egdsBasicStepInputFragmentM65991a4;
        Integer max;
        EgdsBasicStepInputFragment egdsBasicStepInputFragmentM65991a5;
        EgdsBasicStepInputFragment egdsBasicStepInputFragmentM65991a6;
        EgdsBasicStepInputFragment egdsBasicStepInputFragmentM65991a7;
        String label = null;
        if (c22568h6 == null) {
            return null;
        }
        String strM65989b = c22568h6.getDecreaseAnalytics();
        ExploreEstimatorBasicStepInputFragment.BasicStepInput aVarM65988a = c22568h6.getBasicStepInput();
        String decreaseText = (aVarM65988a == null || (egdsBasicStepInputFragmentM65991a7 = aVarM65988a.getEgdsBasicStepInputFragment()) == null) ? null : egdsBasicStepInputFragmentM65991a7.getDecreaseText();
        if (decreaseText == null) {
            decreaseText = "";
            str = decreaseText;
        } else {
            str = "";
        }
        String strM65990c = c22568h6.getIncreaseAnalytics();
        ExploreEstimatorBasicStepInputFragment.BasicStepInput aVarM65988a2 = c22568h6.getBasicStepInput();
        String increaseText = (aVarM65988a2 == null || (egdsBasicStepInputFragmentM65991a6 = aVarM65988a2.getEgdsBasicStepInputFragment()) == null) ? null : egdsBasicStepInputFragmentM65991a6.getIncreaseText();
        if (increaseText == null) {
            increaseText = str;
        }
        ExploreEstimatorBasicStepInputFragment.BasicStepInput aVarM65988a3 = c22568h6.getBasicStepInput();
        if (aVarM65988a3 != null && (egdsBasicStepInputFragmentM65991a5 = aVarM65988a3.getEgdsBasicStepInputFragment()) != null) {
            label = egdsBasicStepInputFragmentM65991a5.getLabel();
        }
        if (label == null) {
            label = str;
        }
        ExploreEstimatorBasicStepInputFragment.BasicStepInput aVarM65988a4 = c22568h6.getBasicStepInput();
        int value = 0;
        int iIntValue = (aVarM65988a4 == null || (egdsBasicStepInputFragmentM65991a4 = aVarM65988a4.getEgdsBasicStepInputFragment()) == null || (max = egdsBasicStepInputFragmentM65991a4.getMax()) == null) ? 0 : max.intValue();
        ExploreEstimatorBasicStepInputFragment.BasicStepInput aVarM65988a5 = c22568h6.getBasicStepInput();
        int iIntValue2 = (aVarM65988a5 == null || (egdsBasicStepInputFragmentM65991a3 = aVarM65988a5.getEgdsBasicStepInputFragment()) == null || (min = egdsBasicStepInputFragmentM65991a3.getMin()) == null) ? 0 : min.intValue();
        ExploreEstimatorBasicStepInputFragment.BasicStepInput aVarM65988a6 = c22568h6.getBasicStepInput();
        int step = (aVarM65988a6 == null || (egdsBasicStepInputFragmentM65991a2 = aVarM65988a6.getEgdsBasicStepInputFragment()) == null) ? 0 : egdsBasicStepInputFragmentM65991a2.getStep();
        ExploreEstimatorBasicStepInputFragment.BasicStepInput aVarM65988a7 = c22568h6.getBasicStepInput();
        if (aVarM65988a7 != null && (egdsBasicStepInputFragmentM65991a = aVarM65988a7.getEgdsBasicStepInputFragment()) != null) {
            value = egdsBasicStepInputFragmentM65991a.getValue();
        }
        return new TCEStepIndicator(strM65989b, decreaseText, strM65990c, increaseText, label, iIntValue, iIntValue2, step, value);
    }

    @NotNull
    /* renamed from: s */
    public static final TCETextInputData m61585s(TripCostEstimatorTypeAhead c22516c9) {
        TripCostEstimatorTypeAhead.LeftIcon aVarM65800b;
        boolean zM65802d = c22516c9 != null ? c22516c9.getReadOnly() : false;
        String strM65805a = null;
        String strM65801c = c22516c9 != null ? c22516c9.getPlaceholder() : null;
        if (strM65801c == null) {
            strM65801c = "";
        }
        String strM65799a = c22516c9 != null ? c22516c9.getLabel() : null;
        if (strM65799a == null) {
            strM65799a = "";
        }
        if (c22516c9 != null && (aVarM65800b = c22516c9.getLeftIcon()) != null) {
            strM65805a = aVarM65800b.getId();
        }
        return new TCETextInputData(zM65802d, strM65801c, strM65805a != null ? strM65805a : "", strM65799a);
    }

    /* renamed from: t */
    public static final TCETextInputFieldData m61586t(ExploreEstimatorTextInputFieldFragment c22634n6) {
        EgdsTextInputField c65012tuM66231a;
        TCETextInputData tCETextInputDataM61577k = null;
        if (c22634n6 == null) {
            return null;
        }
        String strM66229a = c22634n6.getAnalyticsPayload();
        if (strM66229a == null) {
            strM66229a = "";
        }
        ExploreEstimatorTextInputFieldFragment.TextInputField aVarM66230b = c22634n6.getTextInputField();
        if (aVarM66230b != null && (c65012tuM66231a = aVarM66230b.getEgdsTextInputField()) != null) {
            tCETextInputDataM61577k = m61577k(c65012tuM66231a);
        }
        return new TCETextInputFieldData(strM66229a, tCETextInputDataM61577k);
    }

    @NotNull
    /* renamed from: u */
    public static final TCETypeAheadData m61587u(ExploreEstimatorTypeAheadFragment c22667q6) {
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b;
        TripCostEstimatorTypeAhead c22516c9M66380a;
        ExploreEstimatorTypeAheadFragment.Typeahead aVarM66379b2;
        TCETextInputData tCETextInputDataM61585s = null;
        String strM66378a = c22667q6 != null ? c22667q6.getAnalyticsPayload() : null;
        if (strM66378a == null) {
            strM66378a = "";
        }
        TypeaheadInfoFragment typeaheadInfoFragmentM61574h = m61574h((c22667q6 == null || (aVarM66379b2 = c22667q6.getTypeahead()) == null) ? null : aVarM66379b2.getTripCostEstimatorTypeAhead());
        if (c22667q6 != null && (aVarM66379b = c22667q6.getTypeahead()) != null && (c22516c9M66380a = aVarM66379b.getTripCostEstimatorTypeAhead()) != null) {
            tCETextInputDataM61585s = m61585s(c22516c9M66380a);
        }
        return new TCETypeAheadData(strM66378a, typeaheadInfoFragmentM61574h, tCETextInputDataM61585s);
    }
}
