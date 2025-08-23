package hz1;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import gz1.C31117d;
import gz1.C31118e;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.TypeaheadData;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ly1.C45622e0;
import ly1.ExternalDestinationAnalyticsData;
import md0.vr0;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p484on.WishlistWizardTypeaheadQuery;
import p545qn.TypeaheadSearchFormFragment;
import tz2.InterfaceC74590v;

/* compiled from: WishlistComponentViewModel.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0003J\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0003J\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u0003J\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u0003J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u0003J\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\u0003J\u001d\u0010(\u001a\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b.\u0010\u0015R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0018\u0010>\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001f\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0/8\u0006¢\u0006\f\n\u0004\bE\u00101\u001a\u0004\bF\u0010GR$\u0010N\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\u0015R(\u0010S\u001a\b\u0012\u0004\u0012\u00020\t0/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u00101\u001a\u0004\bP\u0010G\"\u0004\bQ\u0010RR(\u0010X\u001a\b\u0012\u0004\u0012\u00020T0/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u00101\u001a\u0004\bV\u0010G\"\u0004\bW\u0010RR(\u0010\\\u001a\b\u0012\u0004\u0012\u00020T0/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u00101\u001a\u0004\bZ\u0010G\"\u0004\b[\u0010RR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020T0/8\u0006¢\u0006\f\n\u0004\b]\u00101\u001a\u0004\b^\u0010GR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020T0/8\u0006¢\u0006\f\n\u0004\b`\u00101\u001a\u0004\ba\u0010G¨\u0006c"}, m122960d2 = {"Lhz1/a;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lon/a$c;", "data", "", "v3", "(Lon/a$c;)V", "", "expUserId", "guid", "", "siteId", C20314k.a.f69542n, "Lfp2/m2;", "r3", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lfp2/m2;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestionV4", "z3", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", "A3", "placeID", "B3", "(Ljava/lang/String;)V", "Ltz2/v;", "tracking", "C3", "(Ltz2/v;)V", "E3", "G3", "F3", "D3", "u3", "y3", "clear", "", "Lqn/a$a;", "elements", "p3", "(Ljava/util/List;)V", "Ln10/a;", "location", "t3", "(Ln10/a;)V", "H3", "Ln0/i1;", "d", "Ln0/i1;", "emptyTypeAheadField", "Ln10/n$b;", "e", "Ln10/n$b;", "typeAheadInfo", "Ldn/k2;", PhoneLaunchActivity.TAG, "Ldn/k2;", "typeAheadFieldAnalytics", "g", "typeAheadCloseAnalytics", "h", "typeAheadChangeAnalytics", "i", "Ltz2/v;", "Lly1/f0;", "j", "Lly1/f0;", "externalAnalytics", "k", "s3", "()Ln0/i1;", "typeAheadField", "l", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "getDestination", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "setDestination", "destination", "m", "o3", "setDestinationParameter", "(Ln0/i1;)V", "destinationParameter", "", "n", "k3", "setShowErrorDialog", "showErrorDialog", "o", "q3", "setShouldShowTypeaheadComponent", "shouldShowTypeaheadComponent", "p", "x3", "isTypeaheadSelected", "q", "w3", "isButtonEnabled", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hz1.a */
/* loaded from: classes18.dex */
public final class C33410a extends AbstractC4086d1 {

    /* renamed from: e, reason: from kotlin metadata */
    public OpenTypeaheadActionFragment.Info typeAheadInfo;

    /* renamed from: f, reason: from kotlin metadata */
    public DestinationRecommendationAnalytics typeAheadFieldAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    public DestinationRecommendationAnalytics typeAheadCloseAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    public DestinationRecommendationAnalytics typeAheadChangeAnalytics;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC74590v tracking;

    /* renamed from: l, reason: from kotlin metadata */
    public SuggestionV4 destination;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Boolean> showErrorDialog;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Boolean> shouldShowTypeaheadComponent;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isTypeaheadSelected;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isButtonEnabled;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsSearchFormLocationField> emptyTypeAheadField = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ExternalDestinationAnalyticsData externalAnalytics = C31117d.f116557a.m92787b();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EgdsSearchFormLocationField> typeAheadField = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<String> destinationParameter = C53513x2.m167685f("", null, 2, null);

    public C33410a() {
        Boolean bool = Boolean.FALSE;
        this.showErrorDialog = C53513x2.m167685f(bool, null, 2, null);
        this.shouldShowTypeaheadComponent = C53513x2.m167685f(bool, null, 2, null);
        this.isTypeaheadSelected = C53513x2.m167685f(bool, null, 2, null);
        this.isButtonEnabled = C53513x2.m167685f(bool, null, 2, null);
    }

    /* renamed from: A3 */
    public final void m98983A3() {
        InterfaceC53449i1<Boolean> interfaceC53449i1 = this.isTypeaheadSelected;
        EgdsSearchFormLocationField value = this.typeAheadField.getValue();
        String value2 = value != null ? value.getValue() : null;
        interfaceC53449i1.setValue(Boolean.valueOf(!(value2 == null || value2.length() == 0)));
        InterfaceC53449i1<Boolean> interfaceC53449i12 = this.isButtonEnabled;
        EgdsSearchFormLocationField value3 = this.typeAheadField.getValue();
        String value4 = value3 != null ? value3.getValue() : null;
        interfaceC53449i12.setValue(Boolean.valueOf(!(value4 == null || value4.length() == 0)));
        this.shouldShowTypeaheadComponent.setValue(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B3 */
    public final void m98984B3(@NotNull String placeID) {
        Intrinsics.checkNotNullParameter(placeID, "placeID");
        this.destinationParameter.setValue(CollectionsKt.m123304G0(StringsKt.split$default(placeID, new String[]{AgentHeaderCreator.AGENT_DIVIDER}, false, 0, 6, null)));
    }

    /* renamed from: C3 */
    public final void m98985C3(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* renamed from: D3 */
    public final void m98986D3() {
        if (this.isTypeaheadSelected.getValue().booleanValue()) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            if (interfaceC74590v != null) {
                C45622e0.m143640A1(interfaceC74590v, new DestinationRecommendationAnalytics("", "App.Wishlist.Wizard." + ((Object) this.destinationParameter.getValue()) + ".Search.CTA.Clicked", vr0.f205000g, C41063f.m123527n()), C31117d.f116557a.m92787b());
                return;
            }
            return;
        }
        InterfaceC74590v interfaceC74590v2 = this.tracking;
        if (interfaceC74590v2 != null) {
            C45622e0.m143640A1(interfaceC74590v2, new DestinationRecommendationAnalytics("", "App.Wishlist.Wizard." + ((Object) this.destinationParameter.getValue()) + ".PopularDestinations.CTA.Clicked", vr0.f205000g, C41063f.m123527n()), C31117d.f116557a.m92787b());
        }
    }

    /* renamed from: E3 */
    public final void m98987E3() {
        InterfaceC74590v interfaceC74590v;
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = this.typeAheadFieldAnalytics;
        if (destinationRecommendationAnalytics == null || (interfaceC74590v = this.tracking) == null) {
            return;
        }
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, this.externalAnalytics);
    }

    /* renamed from: F3 */
    public final void m98988F3() {
        InterfaceC74590v interfaceC74590v;
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = this.typeAheadChangeAnalytics;
        if (destinationRecommendationAnalytics == null || (interfaceC74590v = this.tracking) == null) {
            return;
        }
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, this.externalAnalytics);
    }

    /* renamed from: G3 */
    public final void m98989G3() {
        InterfaceC74590v interfaceC74590v;
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = this.typeAheadCloseAnalytics;
        if (destinationRecommendationAnalytics == null || (interfaceC74590v = this.tracking) == null) {
            return;
        }
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, this.externalAnalytics);
    }

    /* renamed from: H3 */
    public final void m98990H3(SuggestionV4 suggestionV4) {
        String primaryDisplayName;
        this.destination = suggestionV4;
        this.isButtonEnabled.setValue(Boolean.TRUE);
        if (suggestionV4 == null) {
            return;
        }
        SuggestionV4 suggestionV42 = this.destination;
        EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b = null;
        String type = suggestionV42 != null ? suggestionV42.getType() : null;
        if (type == null || type.length() == 0) {
            SuggestionV4 suggestionV43 = this.destination;
            this.destination = suggestionV43 != null ? SuggestionV4.copy$default(suggestionV43, null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131067, null) : null;
        }
        InterfaceC53449i1<EgdsSearchFormLocationField> interfaceC53449i1 = this.typeAheadField;
        EgdsSearchFormLocationField value = interfaceC53449i1.getValue();
        if (value != null) {
            RegionNames regionNames = suggestionV4.getRegionNames();
            if (regionNames == null || (primaryDisplayName = regionNames.getPrimaryDisplayName()) == null) {
                primaryDisplayName = "";
            }
            egdsSearchFormLocationFieldM167774b = EgdsSearchFormLocationField.m167774b(value, null, null, null, null, null, null, null, null, null, null, null, null, null, suggestionV4.getGaiaId(), primaryDisplayName, null, null, null, null, null, 1023999, null);
        }
        interfaceC53449i1.setValue(egdsSearchFormLocationFieldM167774b);
    }

    public final void clear() {
        this.typeAheadField.setValue(this.emptyTypeAheadField.getValue());
        m98997t3(this.typeAheadField.getValue());
        InterfaceC53449i1<Boolean> interfaceC53449i1 = this.isButtonEnabled;
        Boolean bool = Boolean.FALSE;
        interfaceC53449i1.setValue(bool);
        this.isTypeaheadSelected.setValue(bool);
        this.destinationParameter.setValue("");
    }

    @NotNull
    /* renamed from: k3 */
    public final InterfaceC53449i1<Boolean> m98991k3() {
        return this.showErrorDialog;
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC53449i1<String> m98992o3() {
        return this.destinationParameter;
    }

    /* renamed from: p3 */
    public final void m98993p3(List<TypeaheadSearchFormFragment.Element> elements) {
        EgdsSearchFormLocationField egdsSearchFormLocationField = null;
        for (TypeaheadSearchFormFragment.Element element : elements) {
            EgdsSearchFormLocationField egdsSearchFormLocationFieldM92791d = C31118e.m92791d(element);
            if (egdsSearchFormLocationFieldM92791d != null) {
                this.typeAheadFieldAnalytics = C31118e.m92788a(element);
                this.typeAheadCloseAnalytics = C31118e.m92790c(element);
                this.typeAheadChangeAnalytics = C31118e.m92789b(element);
                egdsSearchFormLocationField = egdsSearchFormLocationFieldM92791d;
            }
        }
        this.typeAheadField.setValue(egdsSearchFormLocationField);
        this.emptyTypeAheadField.setValue(egdsSearchFormLocationField);
        m98997t3(egdsSearchFormLocationField);
        this.typeAheadInfo = egdsSearchFormLocationField != null ? C31118e.m92792e(egdsSearchFormLocationField) : null;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC53449i1<Boolean> m98994q3() {
        return this.shouldShowTypeaheadComponent;
    }

    @NotNull
    /* renamed from: r3 */
    public final TypeaheadData m98995r3(@NotNull String expUserId, @NotNull String guid, int siteId, @NotNull String locale) {
        RegionNames regionNames;
        TypeaheadInfoFragment typeaheadInfoFragment;
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(locale, "locale");
        EgdsSearchFormLocationField value = this.typeAheadField.getValue();
        String placeholder = value != null ? value.getPlaceholder() : null;
        String str = placeholder == null ? "" : placeholder;
        OpenTypeaheadActionFragment.Info info = this.typeAheadInfo;
        TypeaheadInfoFragment typeaheadInfoFragmentM167834b = (info == null || (typeaheadInfoFragment = info.getTypeaheadInfoFragment()) == null) ? null : TypeaheadInfoFragment.m167834b(typeaheadInfoFragment, null, false, null, null, null, false, 286, null, null, null, 959, null);
        SuggestionV4 suggestionV4 = this.destination;
        String primaryDisplayName = (suggestionV4 == null || (regionNames = suggestionV4.getRegionNames()) == null) ? null : regionNames.getPrimaryDisplayName();
        String str2 = primaryDisplayName == null ? "" : primaryDisplayName;
        SuggestionV4 suggestionV42 = this.destination;
        return new TypeaheadData(expUserId, guid, siteId, locale, str, str2, null, null, null, typeaheadInfoFragmentM167834b, null, null, false, null, false, false, null, null, null, null, false, false, null, suggestionV42 != null ? suggestionV42.getCoordinates() : null, null, false, false, false, false, null, 1065352640, null);
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC53449i1<EgdsSearchFormLocationField> m98996s3() {
        return this.typeAheadField;
    }

    /* renamed from: t3 */
    public final void m98997t3(EgdsSearchFormLocationField location) {
        String regionId = location != null ? location.getRegionId() : null;
        String value = location != null ? location.getValue() : null;
        String str = value == null ? "" : value;
        String value2 = location != null ? location.getValue() : null;
        String str2 = value2 == null ? "" : value2;
        String value3 = location != null ? location.getValue() : null;
        this.destination = new SuggestionV4(regionId, null, "", null, new RegionNames(str, str2, null, null, value3 == null ? "" : value3, null), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, 122888, null);
    }

    /* renamed from: u3 */
    public final void m98998u3() {
        InterfaceC53449i1<Boolean> interfaceC53449i1 = this.isTypeaheadSelected;
        Boolean bool = Boolean.FALSE;
        interfaceC53449i1.setValue(bool);
        this.destinationParameter.setValue("");
        this.isButtonEnabled.setValue(bool);
    }

    /* renamed from: v3 */
    public final void m98999v3(WishlistWizardTypeaheadQuery.Data data) {
        WishlistWizardTypeaheadQuery.SearchForm searchForm;
        WishlistWizardTypeaheadQuery.Activity activity;
        TypeaheadSearchFormFragment typeaheadSearchFormFragment;
        List<TypeaheadSearchFormFragment.Element> listM194995a = (data == null || (searchForm = data.getSearchForm()) == null || (activity = searchForm.getActivity()) == null || (typeaheadSearchFormFragment = activity.getTypeaheadSearchFormFragment()) == null) ? null : typeaheadSearchFormFragment.m194995a();
        if (listM194995a != null) {
            m98993p3(listM194995a);
        }
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC53449i1<Boolean> m99000w3() {
        return this.isButtonEnabled;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC53449i1<Boolean> m99001x3() {
        return this.isTypeaheadSelected;
    }

    /* renamed from: y3 */
    public final void m99002y3() {
        InterfaceC53449i1<Boolean> interfaceC53449i1 = this.isTypeaheadSelected;
        Boolean bool = Boolean.TRUE;
        interfaceC53449i1.setValue(bool);
        this.shouldShowTypeaheadComponent.setValue(bool);
    }

    /* renamed from: z3 */
    public final void m99003z3(SuggestionV4 suggestionV4) {
        m98990H3(suggestionV4);
        if ((suggestionV4 != null ? suggestionV4.getGaiaId() : null) == null) {
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.shouldShowTypeaheadComponent;
            Boolean bool = Boolean.FALSE;
            interfaceC53449i1.setValue(bool);
            this.isTypeaheadSelected.setValue(bool);
            this.showErrorDialog.setValue(Boolean.TRUE);
            return;
        }
        InterfaceC53449i1<String> interfaceC53449i12 = this.destinationParameter;
        String gaiaId = suggestionV4.getGaiaId();
        if (gaiaId == null) {
            gaiaId = "";
        }
        interfaceC53449i12.setValue(gaiaId);
        this.shouldShowTypeaheadComponent.setValue(Boolean.FALSE);
    }
}
