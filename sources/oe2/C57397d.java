package oe2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.RoomInput;
import md0.UserSelectedFiltersInput;
import org.jetbrains.annotations.NotNull;
import pq2.C60876a;
import s30.TripsButton;
import s30.TripsButtonFields;
import s30.TripsInlineActionToast;
import s30.TripsStackedActionToast;
import s30.TripsToast;
import sb3.EnumC68193r;
import td2.LodgingPropertiesInputState;

/* compiled from: QuickPreviewUiState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\f\u001a\u00020\u000b*\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ltd2/b;", "", "propertyId", "", "Lmd0/uz4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltd2/b;Ljava/lang/String;)Ljava/util/List;", "Ls30/zn;", "Lkotlin/Function0;", "", "handler", "Loe2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/zn;Lkotlin/jvm/functions/Function0;)Loe2/i;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oe2.d */
/* loaded from: classes19.dex */
public final class C57397d {
    @NotNull
    /* renamed from: a */
    public static final List<UserSelectedFiltersInput> m179244a(@NotNull LodgingPropertiesInputState lodgingPropertiesInputState, @NotNull String propertyId) {
        List<RoomInput> listM123527n;
        PrimaryPropertyCriteriaInput primary;
        PrimaryPropertyCriteriaInput primary2;
        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c;
        PropertyDateRangeInput propertyDateRangeInputM146515a;
        Intrinsics.checkNotNullParameter(lodgingPropertiesInputState, "<this>");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        ArrayList arrayList = new ArrayList();
        PropertySearchCriteriaInput propertySearchCriteria = lodgingPropertiesInputState.getPropertySearchCriteria();
        if (propertySearchCriteria != null && (primary2 = propertySearchCriteria.getPrimary()) != null && (abstractC46506w0M153515c = primary2.m153515c()) != null && (propertyDateRangeInputM146515a = abstractC46506w0M153515c.m146515a()) != null) {
            m179245b(arrayList, "chkin", propertyDateRangeInputM146515a.getCheckInDate());
            m179245b(arrayList, "chkout", propertyDateRangeInputM146515a.getCheckOutDate());
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            arrayList.add(new UserSelectedFiltersInput(companion.m146518b("expediaPropertyId"), companion.m146518b(propertyId)));
        }
        PropertySearchCriteriaInput propertySearchCriteria2 = lodgingPropertiesInputState.getPropertySearchCriteria();
        if (propertySearchCriteria2 == null || (primary = propertySearchCriteria2.getPrimary()) == null || (listM123527n = primary.m153518f()) == null) {
            listM123527n = C41063f.m123527n();
        }
        C60876a.m190250b(arrayList, listM123527n);
        return arrayList;
    }

    /* renamed from: b */
    public static final void m179245b(List<UserSelectedFiltersInput> list, String str, DateInput dateInput) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(str);
        String str2 = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(dateInput.getYear()), Integer.valueOf(dateInput.getMonth()), Integer.valueOf(dateInput.getDay())}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        list.add(new UserSelectedFiltersInput(presentM146518b, companion.m146518b(str2)));
    }

    @NotNull
    /* renamed from: c */
    public static final SaveTripToastForQuickPreview m179246c(@NotNull TripsToast tripsToast, Function0<Unit> function0) {
        String primary;
        TripsStackedActionToast.Button button;
        TripsButton tripsButton;
        TripsButtonFields tripsButtonFields;
        TripsInlineActionToast.Button button2;
        TripsButton tripsButton2;
        TripsButtonFields tripsButtonFields2;
        Intrinsics.checkNotNullParameter(tripsToast, "<this>");
        EnumC68193r enumC68193r = tripsToast.getTripsInlineActionToast() != null ? EnumC68193r.f272843e : tripsToast.getTripsStackedActionToast() != null ? EnumC68193r.f272844f : EnumC68193r.f272842d;
        String primary2 = tripsToast.getPrimary();
        TripsInlineActionToast tripsInlineActionToast = tripsToast.getTripsInlineActionToast();
        if (tripsInlineActionToast == null || (button2 = tripsInlineActionToast.getButton()) == null || (tripsButton2 = button2.getTripsButton()) == null || (tripsButtonFields2 = tripsButton2.getTripsButtonFields()) == null || (primary = tripsButtonFields2.getPrimary()) == null) {
            TripsStackedActionToast tripsStackedActionToast = tripsToast.getTripsStackedActionToast();
            primary = (tripsStackedActionToast == null || (button = tripsStackedActionToast.getButton()) == null || (tripsButton = button.getTripsButton()) == null || (tripsButtonFields = tripsButton.getTripsButtonFields()) == null) ? null : tripsButtonFields.getPrimary();
        }
        return new SaveTripToastForQuickPreview(enumC68193r, primary2, primary, function0);
    }
}
