package xo2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.CardinalTemplate;
import ge.EgdsBasicLocalizedText;
import ge.EgdsButton;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import ge.TemplateModel;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSInputValidationFragment;
import l10.EGDSMaxLengthInputValidationFragment;
import l10.EGDSMinLengthInputValidationFragment;
import l10.EGDSRangeInputValidationFragment;
import l10.EGDSRequiredInputValidationFragment;
import l10.EGDSSameValueInputValidationFragment;
import l10.EGDSTravelersInputValidationFragment;
import l10.SearchToolsCompositeLocalizedTextModel;
import l10.SearchToolsEgdsCompositeLocalizedText;
import l10.SearchToolsEgdsLocalizedText;
import md0.kr2;
import md0.nr0;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerSelectorRoomFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EgdsSearchFormTravelersField;

/* compiled from: FallbackTravelersFieldData.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0013H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010\u001cJ\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020#0\u0013H\u0002¢\u0006\u0004\b-\u0010%J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000201H\u0002¢\u0006\u0004\b:\u00103J\u000f\u0010;\u001a\u000204H\u0002¢\u0006\u0004\b;\u00106J\u000f\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u0013H\u0002¢\u0006\u0004\b@\u0010%J\u000f\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u0013H\u0002¢\u0006\u0004\bE\u0010%JW\u0010R\u001a\u00020?2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010PH\u0002¢\u0006\u0004\bR\u0010SJ\u0015\u0010U\u001a\b\u0012\u0004\u0012\u00020T0\u0013H\u0002¢\u0006\u0004\bU\u0010%J\u000f\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020VH\u0002¢\u0006\u0004\b\\\u0010XJ\u000f\u0010]\u001a\u00020YH\u0002¢\u0006\u0004\b]\u0010[J\u0015\u0010^\u001a\b\u0012\u0004\u0012\u00020D0\u0013H\u0002¢\u0006\u0004\b^\u0010%J\u0015\u0010_\u001a\b\u0012\u0004\u0012\u00020D0\u0013H\u0002¢\u0006\u0004\b_\u0010%J#\u0010a\u001a\u00020`2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\ba\u0010bJ\u0015\u0010d\u001a\u00020c2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\bd\u0010eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u0010f\u001a\u0004\bg\u0010h¨\u0006i"}, m122960d2 = {"Lxo2/b;", "", "Lxo2/c;", "analytics", "<init>", "(Lxo2/c;)V", "Lq10/i;", "travelerFragment", "", "useInfants", "Lq10/k1$a;", "B", "(Lq10/i;Z)Lq10/k1$a;", "Lq10/o$b;", "A", "(Lq10/i;Z)Lq10/o$b;", "Lq10/k1$b;", "t", "()Lq10/k1$b;", "", "Lq10/s$d;", Defaults.ABLY_VERSION_PARAM, "(Z)Ljava/util/List;", "Lq10/n0$d;", "o", "()Lq10/n0$d;", "Lq10/i0$c;", "r", "()Lq10/i0$c;", "Lq10/n0$c;", "n", "()Lq10/n0$c;", "Lq10/z;", "p", "()Lq10/z;", "Lq10/z$b;", "s", "()Ljava/util/List;", "q", "Lq10/n0$g;", "z", "()Lq10/n0$g;", "Lq10/n0$b;", "b", "()Lq10/n0$b;", "u", "Lq10/d0$c;", "d", "()Lq10/d0$c;", "Lq10/w0$b;", "e", "()Lq10/w0$b;", "Lq10/w0$d;", PhoneLaunchActivity.TAG, "()Lq10/w0$d;", "Lq10/n0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lq10/n0$a;", "g", "m", "Lq10/s$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/s$b;", "Lq10/s$e;", "I", "Ll10/n1$a;", "k", "()Ll10/n1$a;", "Lge/t1$d;", "l", "Ll10/s;", "eGDSMinLengthInputValidationFragment", "Ll10/q;", "eGDSMaxLengthInputValidationFragment", "Ll10/n1;", "eGDSTravelersInputValidationFragment", "Ll10/y;", "eGDSRequiredInputValidationFragment", "Ll10/a0;", "eGDSSameValueInputValidationFragment", "Ll10/w;", "eGDSRangeInputValidationFragment", "C", "(Ll10/s;Ll10/q;Ll10/n1;Ll10/y;Ll10/a0;Ll10/w;)Lq10/s$e;", "Ll10/c2$a;", "F", "Ll10/y1;", "G", "()Ll10/y1;", "Lge/t1;", "w", "()Lge/t1;", "E", "y", "x", "H", "Lq10/k1;", "i", "(Lq10/i;Z)Lq10/k1;", "Lq10/s;", "h", "(Z)Lq10/s;", "Lxo2/c;", "getAnalytics", "()Lxo2/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xo2.b */
/* loaded from: classes2.dex */
public final class C83557b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC83558c analytics;

    public C83557b(@NotNull AbstractC83558c analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.analytics = analytics;
    }

    /* renamed from: D */
    public static /* synthetic */ EGDSRoomsTravelerSelectorFragment.Validation m263313D(C83557b c83557b, EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragment, EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragment, EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment, EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragment, EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragment, EGDSRangeInputValidationFragment eGDSRangeInputValidationFragment, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSMinLengthInputValidationFragment = null;
        }
        if ((i14 & 2) != 0) {
            eGDSMaxLengthInputValidationFragment = null;
        }
        if ((i14 & 4) != 0) {
            eGDSTravelersInputValidationFragment = null;
        }
        if ((i14 & 8) != 0) {
            eGDSRequiredInputValidationFragment = null;
        }
        if ((i14 & 16) != 0) {
            eGDSSameValueInputValidationFragment = null;
        }
        if ((i14 & 32) != 0) {
            eGDSRangeInputValidationFragment = null;
        }
        return c83557b.m263317C(eGDSMinLengthInputValidationFragment, eGDSMaxLengthInputValidationFragment, eGDSTravelersInputValidationFragment, eGDSRequiredInputValidationFragment, eGDSSameValueInputValidationFragment, eGDSRangeInputValidationFragment);
    }

    /* renamed from: j */
    public static /* synthetic */ EgdsSearchFormTravelersField m263314j(C83557b c83557b, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSBasicTravelerSelectorFragment = null;
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return c83557b.m263331i(eGDSBasicTravelerSelectorFragment, z14);
    }

    /* renamed from: A */
    public final EGDSOpenTravelerSelectorActionFragment.TravelerSelector m263315A(EGDSBasicTravelerSelectorFragment travelerFragment, boolean useInfants) {
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragmentM263330h = m263330h(useInfants);
        if (travelerFragment != null) {
            eGDSRoomsTravelerSelectorFragmentM263330h = null;
        }
        return new EGDSOpenTravelerSelectorActionFragment.TravelerSelector("", eGDSRoomsTravelerSelectorFragmentM263330h, travelerFragment);
    }

    /* renamed from: B */
    public final EgdsSearchFormTravelersField.Action m263316B(EGDSBasicTravelerSelectorFragment travelerFragment, boolean useInfants) {
        return new EgdsSearchFormTravelersField.Action("", new EGDSOpenTravelerSelectorActionFragment(new EGDSOpenTravelerSelectorActionFragment.Analytics("", this.analytics.getActionFragment()), m263315A(travelerFragment, useInfants)));
    }

    /* renamed from: C */
    public final EGDSRoomsTravelerSelectorFragment.Validation m263317C(EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragment, EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragment, EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment, EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragment, EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragment, EGDSRangeInputValidationFragment eGDSRangeInputValidationFragment) {
        return new EGDSRoomsTravelerSelectorFragment.Validation("", new EGDSInputValidationFragment("", eGDSMinLengthInputValidationFragment, eGDSMaxLengthInputValidationFragment, eGDSTravelersInputValidationFragment, eGDSRequiredInputValidationFragment, eGDSSameValueInputValidationFragment, eGDSRangeInputValidationFragment));
    }

    /* renamed from: E */
    public final SearchToolsCompositeLocalizedTextModel m263318E() {
        return new SearchToolsCompositeLocalizedTextModel("travelers", new SearchToolsCompositeLocalizedTextModel.LocalizedFragment("", null, m263346y()), new SearchToolsCompositeLocalizedTextModel.Models("", null, m263346y()));
    }

    /* renamed from: F */
    public final List<SearchToolsEgdsCompositeLocalizedText.Model> m263319F() {
        return C41063f.m123521h(new SearchToolsEgdsCompositeLocalizedText.Model("", m263320G()), new SearchToolsEgdsCompositeLocalizedText.Model("", m263318E()));
    }

    /* renamed from: G */
    public final SearchToolsCompositeLocalizedTextModel m263320G() {
        return new SearchToolsCompositeLocalizedTextModel(ShareLogConstants.ROOMS, new SearchToolsCompositeLocalizedTextModel.LocalizedFragment("", null, m263344w()), new SearchToolsCompositeLocalizedTextModel.Models("", null, m263344w()));
    }

    /* renamed from: H */
    public final List<EgdsCardinalLocalizedText.Template> m263321H() {
        return C41063f.m123521h(new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194519i, "${travelerCount} traveler")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194518h, "${travelerCount} travelers")));
    }

    /* renamed from: I */
    public final List<EGDSRoomsTravelerSelectorFragment.Validation> m263322I() {
        return C41063f.m123521h(m263313D(this, null, null, new EGDSTravelersInputValidationFragment(nr0.f196547g, null, "Please select age.", m263332k(), null, null), null, null, null, 59, null), m263313D(this, null, null, new EGDSTravelersInputValidationFragment(nr0.f196550j, 10, "We allow only 10 travelers per booking", m263332k(), null, null), null, null, null, 59, null), m263313D(this, null, null, new EGDSTravelersInputValidationFragment(nr0.f196548h, null, "There must be at least 1 traveler (age 12+) for every 2 infants in a seat.", null, 2, 12), null, null, null, 59, null), m263313D(this, null, null, new EGDSTravelersInputValidationFragment(nr0.f196549i, null, "There must be at least 1 traveler (age 12+) for each infant in a lap.", null, 2, 12), null, null, null, 59, null));
    }

    /* renamed from: a */
    public final EGDSTravelerSelectorRoomFragment.Adults m263323a() {
        return new EGDSTravelerSelectorRoomFragment.Adults("", new EGDSTravelerStepInputFragment(new EGDSTravelerStepInputFragment.DecreaseAnalytics("", this.analytics.getAdultTravelerRemoved()), "Decrease the number of adults", m263329g(), "traveler_selector_adult_step_input", new EGDSTravelerStepInputFragment.IncreaseAnalytics("", this.analytics.getAdultTravelerAdded()), "Increase the number of adults", m263334m(), null, "Adults", 14, 1, 1, null, 2));
    }

    /* renamed from: b */
    public final EGDSTravelerSelectorRoomFragment.Children m263324b() {
        return new EGDSTravelerSelectorRoomFragment.Children("", new EGDSTravelerChildrenFragment(new EGDSTravelerChildrenFragment.AgeTemplate("", new EGDSTravelerChildAgeSelectFragment(false, null, "Select age", m263342u(), new EGDSTravelerChildAgeSelectFragment.LabelTemplate("", new EgdsBasicLocalizedText("traveler_selector_children_template", C41063f.m123521h(new EgdsBasicLocalizedText.Model("", new TemplateModel("childNumber", "childNumber"))), "Child ${childNumber} age", "Child 1 age")))), C41063f.m123527n(), m263326d()));
    }

    /* renamed from: c */
    public final EGDSRoomsTravelerSelectorFragment.CloseButton m263325c() {
        return new EGDSRoomsTravelerSelectorFragment.CloseButton("", new EgdsButton("", "Close travelers dialog", false, new EgdsButton.Icon("", new Icon("close", "close", null, "icon__close", null, null, null)), null, new EgdsButton.Analytics("", this.analytics.getCloseButton())));
    }

    /* renamed from: d */
    public final EGDSTravelerChildrenFragment.Count m263326d() {
        return new EGDSTravelerChildrenFragment.Count("", new EGDSTravelerStepInputFragment(new EGDSTravelerStepInputFragment.DecreaseAnalytics("", this.analytics.getChildRemoved()), "Decrease the number of children", m263327e(), "traveler_selector_children_step_input", new EGDSTravelerStepInputFragment.IncreaseAnalytics("", this.analytics.getChildAdded()), "Increase the number of children", m263328f(), null, "Children", 6, 0, 1, "Ages 0 to 17", 0));
    }

    /* renamed from: e */
    public final EGDSTravelerStepInputFragment.DecreaseTextTemplate m263327e() {
        return new EGDSTravelerStepInputFragment.DecreaseTextTemplate("", new EgdsLocalizedText("", new EgdsBasicLocalizedText("traveler_selector_children_step_input", C41063f.m123521h(new EgdsBasicLocalizedText.Model("", new TemplateModel("roomNumber", "roomNumber"))), "Decrease the number of children in room ${roomNumber}", "Decrease the number of children in room 1"), null, null));
    }

    /* renamed from: f */
    public final EGDSTravelerStepInputFragment.IncreaseTextTemplate m263328f() {
        return new EGDSTravelerStepInputFragment.IncreaseTextTemplate("", new EgdsLocalizedText("", new EgdsBasicLocalizedText("traveler_selector_children_step_input", C41063f.m123521h(new EgdsBasicLocalizedText.Model("", new TemplateModel("roomNumber", "roomNumber"))), "Increase the number of children in room ${roomNumber}", "ncrease the number of children in room 1"), null, null));
    }

    /* renamed from: g */
    public final EGDSTravelerStepInputFragment.DecreaseTextTemplate m263329g() {
        return new EGDSTravelerStepInputFragment.DecreaseTextTemplate("", new EgdsLocalizedText("", new EgdsBasicLocalizedText("traveler_selector_adult_step_input", C41063f.m123521h(new EgdsBasicLocalizedText.Model("", new TemplateModel("roomNumber", "roomNumber"))), "Decrease the number of adults in room ${roomNumber}", "Decrease the number of adults in room 1"), null, null));
    }

    @NotNull
    /* renamed from: h */
    public final EGDSRoomsTravelerSelectorFragment m263330h(boolean useInfants) {
        return new EGDSRoomsTravelerSelectorFragment("Travelers", new EGDSRoomsTravelerSelectorFragment.DoneButton("", new EgdsButton("", null, false, null, "Done", new EgdsButton.Analytics("", this.analytics.getDoneButton()))), m263325c(), new EGDSRoomsTravelerSelectorFragment.AddAnotherRoomButton("", new EgdsButton("", null, false, null, "Add another room", new EgdsButton.Analytics("", this.analytics.getAddRoom()))), "rooms_traveler_selector", 8, m263343v(useInfants), m263322I());
    }

    @NotNull
    /* renamed from: i */
    public final EgdsSearchFormTravelersField m263331i(EGDSBasicTravelerSelectorFragment travelerFragment, boolean useInfants) {
        return new EgdsSearchFormTravelersField(m263316B(travelerFragment, useInfants), "traveler_selector_form_field", null, null, "Travelers", m263341t(), new EgdsSearchFormTravelersField.LeftIcon("", new Icon("person", "person", null, "icon__person", null, null, null)), "Travelers", Boolean.FALSE, false, null, null, null);
    }

    /* renamed from: k */
    public final EGDSTravelersInputValidationFragment.ErrorSummary m263332k() {
        return new EGDSTravelersInputValidationFragment.ErrorSummary("", new EGDSErrorSummaryFragment(null, null, null, "", new EGDSErrorSummaryFragment.HeadingTemplate("", new EgdsLocalizedText("", null, new EgdsCardinalLocalizedText(null, C41063f.m123521h(new EgdsCardinalLocalizedText.Model("", new TemplateModel("roomCount", "roomCount"))), m263333l(), null, null, ""), null)), null, new EGDSErrorSummaryFragment.ImpressionAnalytics("", this.analytics.getErrorSummary())));
    }

    /* renamed from: l */
    public final List<EgdsCardinalLocalizedText.Template> m263333l() {
        return C41063f.m123521h(new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194522l, "Please correct the ${errorCount} errors to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194519i, "Please correct the error to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194521k, "Please correct the ${errorCount} errors to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194517g, "Please correct the ${errorCount} errors to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194518h, "Please correct the ${errorCount} errors to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194520j, "Please correct the ${errorCount} errors to continue")));
    }

    /* renamed from: m */
    public final EGDSTravelerStepInputFragment.IncreaseTextTemplate m263334m() {
        return new EGDSTravelerStepInputFragment.IncreaseTextTemplate("", new EgdsLocalizedText("", new EgdsBasicLocalizedText("traveler_selector_adult_step_input", C41063f.m123521h(new EgdsBasicLocalizedText.Model("", new TemplateModel("roomNumber", "roomNumber"))), "Increase the number of adults in room ${roomNumber}", "Increase the number of adults in room 1"), null, null));
    }

    /* renamed from: n */
    public final EGDSTravelerSelectorRoomFragment.InfantsInSeat m263335n() {
        EGDSTravelerInfantFragment.Count countM263338q = m263338q();
        return new EGDSTravelerSelectorRoomFragment.InfantsInSeat("EGDSTravelerInfant", new EGDSTravelerInfantFragment(new EGDSTravelerInfantFragment.AgeTemplate("", m263337p()), C41063f.m123527n(), countM263338q));
    }

    /* renamed from: o */
    public final EGDSTravelerSelectorRoomFragment.InfantsOnLap m263336o() {
        EGDSTravelerInfantFragment.Count countM263339r = m263339r();
        return new EGDSTravelerSelectorRoomFragment.InfantsOnLap("EGDSTravelerInfant", new EGDSTravelerInfantFragment(new EGDSTravelerInfantFragment.AgeTemplate("", m263337p()), C41063f.m123527n(), countM263339r));
    }

    /* renamed from: p */
    public final EGDSTravelerChildAgeSelectFragment m263337p() {
        return new EGDSTravelerChildAgeSelectFragment(false, null, "", m263340s(), new EGDSTravelerChildAgeSelectFragment.LabelTemplate("", new EgdsBasicLocalizedText("traveler_selector_infant_age_selector", C41063f.m123521h(new EgdsBasicLocalizedText.Model("TemplateModel", new TemplateModel("infantNumber", "infantNumber"))), "Infant ${infantNumber} age", "Infant 1 age")));
    }

    /* renamed from: q */
    public final EGDSTravelerInfantFragment.Count m263338q() {
        return new EGDSTravelerInfantFragment.Count("EGDSTravelerStepInput", new EGDSTravelerStepInputFragment(new EGDSTravelerStepInputFragment.DecreaseAnalytics("ClientSideAnalytics", this.analytics.getInfantInSeatRemoved()), "Decrease the number of infants in this room", null, "traveler_selector_infants_in_seat_step_input", new EGDSTravelerStepInputFragment.IncreaseAnalytics("ClientSideAnalytics", this.analytics.getInfantInSeatAdded()), "Increase the number of infants in this room", null, null, "Infants in seat", 4, 0, 1, "Younger than 2", 0));
    }

    /* renamed from: r */
    public final EGDSTravelerInfantFragment.Count m263339r() {
        return new EGDSTravelerInfantFragment.Count("EGDSTravelerStepInput", new EGDSTravelerStepInputFragment(new EGDSTravelerStepInputFragment.DecreaseAnalytics("ClientSideAnalytics", this.analytics.getInfantOnLapRemoved()), "Decrease the number of infants in this room", null, "traveler_selector_infants_in_seat_step_input", new EGDSTravelerStepInputFragment.IncreaseAnalytics("ClientSideAnalytics", this.analytics.getInfantOnLapAdded()), "Increase the number of infants in this room", null, null, "Infants on lap", 3, 0, 1, "Younger than 2", 0));
    }

    /* renamed from: s */
    public final List<EGDSTravelerChildAgeSelectFragment.Option> m263340s() {
        Boolean bool = Boolean.FALSE;
        return C41063f.m123521h(new EGDSTravelerChildAgeSelectFragment.Option("EGDSBasicOption", new EGDSBasicOptionFragment("Under 1", bool, "0", null)), new EGDSTravelerChildAgeSelectFragment.Option("EGDSBasicOption", new EGDSBasicOptionFragment("1", bool, "1", null)));
    }

    /* renamed from: t */
    public final EgdsSearchFormTravelersField.LabelTemplate m263341t() {
        return new EgdsSearchFormTravelersField.LabelTemplate("", new SearchToolsEgdsLocalizedText("", null, null, new SearchToolsEgdsCompositeLocalizedText("traveler_selector_room_template", m263319F(), "${travelers}, ${rooms}", "2 travelers, 1 room")));
    }

    /* renamed from: u */
    public final List<EGDSTravelerChildAgeSelectFragment.Option> m263342u() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new EGDSTravelerChildAgeSelectFragment.Option("", new EGDSBasicOptionFragment("Under 1", Boolean.FALSE, "0", null)));
        for (int i14 = 1; i14 < 18; i14++) {
            arrayList.add(new EGDSTravelerChildAgeSelectFragment.Option("", new EGDSBasicOptionFragment(String.valueOf(i14), Boolean.FALSE, String.valueOf(i14), null)));
        }
        return arrayList;
    }

    /* renamed from: v */
    public final List<EGDSRoomsTravelerSelectorFragment.Room> m263343v(boolean useInfants) {
        return C41063f.m123521h(new EGDSRoomsTravelerSelectorFragment.Room("", new EGDSTravelerSelectorRoomFragment(m263323a(), m263324b(), useInfants ? m263335n() : null, useInfants ? m263336o() : null, new EGDSTravelerSelectorRoomFragment.Label("", new EgdsLocalizedText("", new EgdsBasicLocalizedText("traveler_selector_room_template", C41063f.m123521h(new EgdsBasicLocalizedText.Model("", new TemplateModel("roomNumber", "roomNumber"))), "Room ${roomNumber}", "Room 1"), null, null)), new EGDSTravelerSelectorRoomFragment.RemoveRoomButton("", new EgdsButton("", null, false, null, "Remove room", new EgdsButton.Analytics("", this.analytics.getRemoveRoom()))), m263347z())));
    }

    /* renamed from: w */
    public final EgdsCardinalLocalizedText m263344w() {
        return new EgdsCardinalLocalizedText(null, C41063f.m123521h(new EgdsCardinalLocalizedText.Model("", new TemplateModel("roomCount", "roomCount"))), m263345x(), null, null, "");
    }

    /* renamed from: x */
    public final List<EgdsCardinalLocalizedText.Template> m263345x() {
        return C41063f.m123521h(new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194519i, "${roomCount} room")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194518h, "${roomCount} rooms")));
    }

    /* renamed from: y */
    public final EgdsCardinalLocalizedText m263346y() {
        return new EgdsCardinalLocalizedText(null, C41063f.m123521h(new EgdsCardinalLocalizedText.Model("", new TemplateModel(AppsFlyerConstants.TRAVELER_COUNT, AppsFlyerConstants.TRAVELER_COUNT))), m263321H(), null, null, "");
    }

    /* renamed from: z */
    public final EGDSTravelerSelectorRoomFragment.TravelerNote m263347z() {
        return new EGDSTravelerSelectorRoomFragment.TravelerNote("", new EgdsLocalizedText("", null, new EgdsCardinalLocalizedText(null, C41063f.m123527n(), C41063f.m123530q(new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194519i, "Get the most accurate pricing by letting us know the exact age of your child.")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194520j, "Get the most accurate pricing by letting us know the exact age of your children."))), C41063f.m123527n(), null, ""), null));
    }

    public /* synthetic */ C83557b(AbstractC83558c abstractC83558c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C83559d() : abstractC83558c);
    }
}
