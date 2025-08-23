package yp2;

import androidx.compose.material.C2711a4;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Airport;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Country;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.HierarchyInfo;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import p724x1.C81400d;
import p724x1.C81427q0;
import p724x1.C81429r0;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: CommonUtils.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001aQ\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u000f\u001a\u00020\u000b*\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0011\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u001b\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010#\u001a\u00020\"*\u0004\u0018\u00010\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"", "g", "(Ljava/lang/Integer;)I", "", "value", "gaiaId", "type", "airportCode", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "coordinates", PSRSortAndFilterViewModel.PSRFilterConstants.HOTEL_ID_FILTER, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;Ljava/lang/String;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "Ln10/a;", "i", "(Ln10/a;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "iconToken", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/Integer;", "fallbackIconToken", "Lh1/c;", "d", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)Lh1/c;", "Ld1/i;", "", "density", "h", "(Ld1/i;F)Ld1/i;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/o0;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Lx1/o0;", "other", "", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yp2.a */
/* loaded from: classes2.dex */
public final class C85872a {
    @NotNull
    /* renamed from: a */
    public static final SuggestionV4 m269593a(@NotNull String value, String str, @NotNull String type, String str2, Coordinates coordinates, String str3) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        return new SuggestionV4(str, null, type, null, new RegionNames(null, value, null, null, value, null), null, coordinates, new HierarchyInfo(new Airport(str2 == null ? "" : str2, "", null, ""), new Country("", "", "")), Boolean.FALSE, str3, null, null, null, null, null, null, null, 122888, null);
    }

    /* renamed from: b */
    public static /* synthetic */ SuggestionV4 m269594b(String str, String str2, String str3, String str4, Coordinates coordinates, String str5, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "";
        }
        if ((i14 & 4) != 0) {
            str3 = "";
        }
        if ((i14 & 8) != 0) {
            str4 = null;
        }
        if ((i14 & 16) != 0) {
            coordinates = null;
        }
        if ((i14 & 32) != 0) {
            str5 = null;
        }
        return m269593a(str, str2, str3, str4, coordinates, str5);
    }

    /* renamed from: c */
    public static final Integer m269595c(@NotNull String iconToken) throws NoSuchFieldException {
        Intrinsics.checkNotNullParameter(iconToken, "iconToken");
        try {
            Field field = C18515R.drawable.class.getField("icon__" + iconToken);
            return Integer.valueOf(field.getInt(field));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static final AbstractC31158c m269596d(String str, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        Integer numM269595c;
        interfaceC3048a.mo12271u(-9987027);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-9987027, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.utils.getIconPainter (CommonUtils.kt:97)");
        }
        if (str == null || (numM269595c = m269595c(str)) == null) {
            numM269595c = str2 != null ? m269595c(str2) : null;
        }
        AbstractC31158c abstractC31158cM223049c = numM269595c != null ? C71326e.m223049c(numM269595c.intValue(), interfaceC3048a, 0) : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC31158cM223049c;
    }

    /* renamed from: e */
    public static final boolean m269597e(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || !Intrinsics.m123810e(str, str2)) ? false : true;
    }

    @NotNull
    /* renamed from: f */
    public static final TextLayoutResult m269598f(@NotNull String text, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(text, "text");
        interfaceC3048a.mo12271u(1806881205);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1806881205, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.utils.measureTextLayoutResult (CommonUtils.kt:136)");
        }
        TextLayoutResult textLayoutResultM257742d = C81427q0.m257742d(C81429r0.m257750a(0, interfaceC3048a, 0, 1), new C81400d(text, null, null, 6, null), (TextStyle) interfaceC3048a.mo12231e(C2711a4.m10606e()), 0, false, 0, null, 0L, null, null, null, false, 2044, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textLayoutResultM257742d;
    }

    /* renamed from: g */
    public static final int m269599g(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @NotNull
    /* renamed from: h */
    public static final C21063i m269600h(@NotNull C21063i c21063i, float f14) {
        Intrinsics.checkNotNullParameter(c21063i, "<this>");
        return f14 > 0.0f ? new C21063i(c21063i.m61930o() / f14, c21063i.m61933r() / f14, c21063i.m61931p() / f14, c21063i.m61924i() / f14) : c21063i;
    }

    @NotNull
    /* renamed from: i */
    public static final SuggestionV4 m269601i(EgdsSearchFormLocationField egdsSearchFormLocationField) {
        p813zj.Coordinates coordinates;
        if (egdsSearchFormLocationField == null) {
            return m269594b("", null, null, null, null, null, 62, null);
        }
        String value = egdsSearchFormLocationField.getValue();
        if (value == null) {
            value = "";
        }
        String str = value;
        String regionId = egdsSearchFormLocationField.getRegionId();
        String airportCode = egdsSearchFormLocationField.getAirportCode();
        EgdsSearchFormLocationField.Coordinates coordinates2 = egdsSearchFormLocationField.getCoordinates();
        return m269594b(str, regionId, null, airportCode, (coordinates2 == null || (coordinates = coordinates2.getCoordinates()) == null) ? null : new Coordinates(String.valueOf(coordinates.getLatitude()), String.valueOf(coordinates.getLongitude())), egdsSearchFormLocationField.getPinnedPropertyId(), 4, null);
    }
}
