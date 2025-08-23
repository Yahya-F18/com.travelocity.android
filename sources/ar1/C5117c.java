package ar1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.common.C9064R;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadData;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.IdentityInput;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import rz2.C66892f0;

/* compiled from: CustomPlacesDefaults.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0091\u0001\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010!\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b \u0010\u0019R\u0018\u0010%\u001a\u00020\u0004*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0018\u0010'\u001a\u00020\u0004*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0018\u0010)\u001a\u00020\u0004*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010$R\u0018\u0010+\u001a\u00020\u0004*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010$R\u0018\u0010-\u001a\u00020\u0004*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010$R\u0014\u0010/\u001a\u00020\u00048CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0019R\u0014\u00101\u001a\u00020\u00048CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0019¨\u00062"}, m122960d2 = {"Lar1/c;", "", "<init>", "()V", "", "placeholder", "", "showLoadingSkeleton", "client", "isDestination", "", "maxResults", "personalize", "regionType", "regionId", "typeAheadFeatures", "emptyResultsPlaceholder", "Lkotlin/Function0;", "", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "selections", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "l", "(Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/Integer;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Ljava/lang/String;", "ButtonLabel", "b", "()I", "ButtonIcon", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ButtonContentDescription", "k", "SelectedItemsTitle", "Landroid/content/Context;", "i", "(Landroid/content/Context;)Ljava/lang/String;", "outOfViewMessage", "h", "outOfViewCTAText", "e", "errorMessage", "d", "errorCTAText", PhoneLaunchActivity.TAG, "getPlaceAddedToMapMessage", "j", "PlaceholderLabel", "g", "NoResultsMessage", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ar1.c */
/* loaded from: classes18.dex */
public final class C5117c {

    /* renamed from: a */
    @NotNull
    public static final C5117c f27778a = new C5117c();

    /* renamed from: b */
    public static final int f27779b = 0;

    @JvmName
    @NotNull
    /* renamed from: a */
    public final String m24110a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(115487126);
        if (C3049b.m12463J()) {
            C3049b.m12472S(115487126, i14, -1, "com.eg.shareduicomponents.common.map.customplaces.util.CustomPlacesDefaults.<get-ButtonContentDescription> (CustomPlacesDefaults.kt:133)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.label_add_a_place, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* renamed from: b */
    public final int m24111b() {
        return C18515R.drawable.icon__add_circle_outline;
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public final String m24112c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1805199612);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1805199612, i14, -1, "com.eg.shareduicomponents.common.map.customplaces.util.CustomPlacesDefaults.<get-ButtonLabel> (CustomPlacesDefaults.kt:121)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.label_add_a_place, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    @NotNull
    /* renamed from: d */
    public final String m24113d(@NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = context.getResources().getString(C9064R.string.add_a_place_error_action);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    /* renamed from: e */
    public final String m24114e(@NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = context.getResources().getString(C9064R.string.add_a_place_error_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    /* renamed from: f */
    public final String m24115f(@NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = context.getResources().getString(C9064R.string.added_place_to_map_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmName
    /* renamed from: g */
    public final String m24116g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1462294500);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1462294500, i14, -1, "com.eg.shareduicomponents.common.map.customplaces.util.CustomPlacesDefaults.<get-NoResultsMessage> (CustomPlacesDefaults.kt:115)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.message_no_results, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    @NotNull
    /* renamed from: h */
    public final String m24117h(@NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = context.getResources().getString(C9064R.string.add_a_place_out_of_view_action);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    /* renamed from: i */
    public final String m24118i(@NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = context.getResources().getString(C9064R.string.add_a_place_out_of_view_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmName
    /* renamed from: j */
    public final String m24119j(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1968117566);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1968117566, i14, -1, "com.eg.shareduicomponents.common.map.customplaces.util.CustomPlacesDefaults.<get-PlaceholderLabel> (CustomPlacesDefaults.kt:109)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.label_add_a_place_or_address, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    @JvmName
    @NotNull
    /* renamed from: k */
    public final String m24120k(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(376732570);
        if (C3049b.m12463J()) {
            C3049b.m12472S(376732570, i14, -1, "com.eg.shareduicomponents.common.map.customplaces.util.CustomPlacesDefaults.<get-SelectedItemsTitle> (CustomPlacesDefaults.kt:139)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.add_a_place_selected_destinations, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    @NotNull
    /* renamed from: l */
    public final TypeaheadData m24121l(String str, boolean z14, String str2, boolean z15, Integer num, boolean z16, int i14, String str3, String str4, String str5, @NotNull Function0<? extends List<SuggestionV4>> selections, InterfaceC3048a interfaceC3048a, int i15, int i16, int i17) {
        AbstractC46506w0<String> abstractC46506w0M148364c;
        Intrinsics.checkNotNullParameter(selections, "selections");
        interfaceC3048a.mo12271u(-1281103604);
        String strM24119j = (i17 & 1) != 0 ? m24119j(interfaceC3048a, (i16 >> 3) & 14) : str;
        boolean z17 = (i17 & 2) != 0 ? true : z14;
        String str6 = (i17 & 4) != 0 ? "shared-ui.eg-maps" : str2;
        boolean z18 = (i17 & 8) == 0 ? z15 : true;
        Integer num2 = (i17 & 16) != 0 ? 10 : num;
        boolean z19 = (i17 & 32) != 0 ? false : z16;
        int i18 = (i17 & 64) != 0 ? 1595 : i14;
        String str7 = (i17 & 128) != 0 ? null : str3;
        String str8 = (i17 & 256) != 0 ? "consistent_display|google" : str4;
        String strM24116g = (i17 & 512) != 0 ? m24116g(interfaceC3048a, (i16 >> 3) & 14) : str5;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1281103604, i15, i16, "com.eg.shareduicomponents.common.map.customplaces.util.CustomPlacesDefaults.typeAheadProperties (CustomPlacesDefaults.kt:42)");
        }
        IdentityInput identityInputM146515a = C66892f0.m209675E(interfaceC3048a, 0).m158964h().m146515a();
        String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
        if (strM146515a == null) {
            strM146515a = "";
        }
        IdentityInput identityInputM146515a2 = C66892f0.m209675E(interfaceC3048a, 0).m158964h().m146515a();
        String duaid = identityInputM146515a2 != null ? identityInputM146515a2.getDuaid() : null;
        TypeaheadData typeaheadData = new TypeaheadData(strM146515a, duaid != null ? duaid : "", C66892f0.m209675E(interfaceC3048a, 0).getSiteId(), C66892f0.m209675E(interfaceC3048a, 0).getLocale(), strM24119j, null, null, null, new TypeaheadInfoFragment(str6, z18, "HOTEL", num2, null, z19, Integer.valueOf(i18), str7, str8, strM24116g), 0L, true, null, false, m24120k(interfaceC3048a, (i16 >> 3) & 14), null, null, null, null, null, false, false, z17, 10, selections.invoke(), false, false, false, false, true, false, false, true, true, 790616800, 0, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return typeaheadData;
    }
}
