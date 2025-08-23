package xo2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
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
import l10.SearchToolsEgdsLocalizedText;
import md0.kl0;
import md0.kr2;
import md0.nr0;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicOptionFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import q10.EgdsSearchFormTravelersField;

/* compiled from: FallbackBasicTravelersFieldData.kt */
@Metadata(m122959d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0018H\u0002¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00122\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u0014J#\u0010)\u001a\u00020(2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010*J#\u0010,\u001a\u00020+2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\u00020.2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020.2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u00100J\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\b\u0012\u0004\u0012\u0002050\u0018H\u0002¢\u0006\u0004\b6\u0010\u001bJW\u0010C\u001a\u00020\u00192\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010F\u001a\u00020E2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\bF\u0010GJ%\u0010J\u001a\u00020I2\n\b\u0003\u0010H\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010L\u001a\b\u0012\u0004\u0012\u0002050\u00182\n\b\u0003\u0010H\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bL\u0010MJ%\u0010O\u001a\u00020N2\n\b\u0003\u0010H\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\bO\u0010PJ+\u0010S\u001a\u00020R2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010Q\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\bS\u0010TJ\u001f\u0010V\u001a\u00020U2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\bV\u0010WR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010X\u001a\u0004\bY\u0010Z¨\u0006["}, m122960d2 = {"Lxo2/a;", "", "Lxo2/c;", "analytics", "<init>", "(Lxo2/c;)V", "Lq10/k1$b;", "q", "()Lq10/k1$b;", "", "isFlight", "disableTravelersStepInputs", "Lq10/k1$a;", "u", "(ZZ)Lq10/k1$a;", "Lq10/o$b;", "t", "(ZZ)Lq10/o$b;", "Lq10/i$c;", "x", "(Z)Lq10/i$c;", "Lq10/c1$f;", "s", "()Lq10/c1$f;", "", "Lq10/i$d;", "z", "()Ljava/util/List;", "Ll10/n1$a;", "h", "()Ll10/n1$a;", "i", "Lge/t1$d;", "j", "Lq10/i$a;", "d", "()Lq10/i$a;", "y", "", "count", "Lq10/c1$c;", "l", "(IZ)Lq10/c1$c;", "Lq10/c1$d;", "n", "(IZ)Lq10/c1$d;", "Lq10/i0$c;", "m", "(IZ)Lq10/i0$c;", "o", "Lq10/z;", "k", "()Lq10/z;", "Lq10/z$b;", "p", "Ll10/s;", "eGDSMinLengthInputValidationFragment", "Ll10/q;", "eGDSMaxLengthInputValidationFragment", "Ll10/n1;", "eGDSTravelersInputValidationFragment", "Ll10/y;", "eGDSRequiredInputValidationFragment", "Ll10/a0;", "eGDSSameValueInputValidationFragment", "Ll10/w;", "eGDSRangeInputValidationFragment", Defaults.ABLY_VERSION_PARAM, "(Ll10/s;Ll10/q;Ll10/n1;Ll10/y;Ll10/a0;Ll10/w;)Lq10/i$d;", "Lq10/c1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Lq10/c1$a;", "childStartAge", "Lq10/c1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Integer;Z)Lq10/c1$b;", "r", "(Ljava/lang/Integer;)Ljava/util/List;", "Lq10/d0$c;", "e", "(Ljava/lang/Integer;Z)Lq10/d0$c;", "readOnly", "Lq10/k1;", PhoneLaunchActivity.TAG, "(ZZZ)Lq10/k1;", "Lq10/i;", "b", "(ZZ)Lq10/i;", "Lxo2/c;", "getAnalytics", "()Lxo2/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xo2.a */
/* loaded from: classes2.dex */
public final class C83556a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC83558c analytics;

    public C83556a(@NotNull AbstractC83558c analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.analytics = analytics;
    }

    /* renamed from: g */
    public static /* synthetic */ EgdsSearchFormTravelersField m263287g(C83556a c83556a, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = false;
        }
        if ((i14 & 4) != 0) {
            z16 = false;
        }
        return c83556a.m263294f(z14, z15, z16);
    }

    /* renamed from: w */
    public static /* synthetic */ EGDSBasicTravelerSelectorFragment.Validation m263288w(C83556a c83556a, EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragment, EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragment, EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment, EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragment, EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragment, EGDSRangeInputValidationFragment eGDSRangeInputValidationFragment, int i14, Object obj) {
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
        return c83556a.m263309v(eGDSMinLengthInputValidationFragment, eGDSMaxLengthInputValidationFragment, eGDSTravelersInputValidationFragment, eGDSRequiredInputValidationFragment, eGDSSameValueInputValidationFragment, eGDSRangeInputValidationFragment);
    }

    /* renamed from: a */
    public final EGDSTravelersFragment.Adults m263289a(boolean disableTravelersStepInputs) {
        return new EGDSTravelersFragment.Adults("", new EGDSTravelerStepInputFragment(new EGDSTravelerStepInputFragment.DecreaseAnalytics("", this.analytics.getAdultTravelerRemoved()), "Decrease the number of adults", null, "traveler_selector_adult_step_input", new EGDSTravelerStepInputFragment.IncreaseAnalytics("", this.analytics.getAdultTravelerAdded()), "Increase the number of adults", null, null, "Adults", Integer.valueOf(disableTravelersStepInputs ? 1 : 99), 1, 1, null, 1));
    }

    @NotNull
    /* renamed from: b */
    public final EGDSBasicTravelerSelectorFragment m263290b(boolean isFlight, boolean disableTravelersStepInputs) {
        return new EGDSBasicTravelerSelectorFragment(new EGDSBasicTravelerSelectorFragment.DoneButton("", new EgdsButton(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, null, false, null, "Done", new EgdsButton.Analytics("", this.analytics.getDoneButton()))), m263292d(), "Travelers", C41063f.m123527n(), isFlight ? m263311y(disableTravelersStepInputs) : m263310x(disableTravelersStepInputs), "rooms_traveler_selector", m263312z());
    }

    /* renamed from: c */
    public final EGDSTravelersFragment.Children m263291c(Integer childStartAge, boolean disableTravelersStepInputs) {
        return new EGDSTravelersFragment.Children("", new EGDSTravelerChildrenFragment(new EGDSTravelerChildrenFragment.AgeTemplate("", new EGDSTravelerChildAgeSelectFragment(disableTravelersStepInputs, null, "Select age", m263305r(childStartAge), new EGDSTravelerChildAgeSelectFragment.LabelTemplate("", new EgdsBasicLocalizedText("traveler_selector_children_template", C41063f.m123521h(new EgdsBasicLocalizedText.Model("", new TemplateModel("childNumber", "childNumber"))), "Child ${childNumber} age", "Child 1 age")))), C41063f.m123527n(), m263293e(childStartAge, disableTravelersStepInputs)));
    }

    /* renamed from: d */
    public final EGDSBasicTravelerSelectorFragment.CloseButton m263292d() {
        return new EGDSBasicTravelerSelectorFragment.CloseButton("", new EgdsButton(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "Close travelers dialog", false, new EgdsButton.Icon("", new Icon("close", "close", null, "icon__close", null, null, null)), null, new EgdsButton.Analytics("ClientSideAnalytics", this.analytics.getCloseButton())));
    }

    /* renamed from: e */
    public final EGDSTravelerChildrenFragment.Count m263293e(Integer childStartAge, boolean disableTravelersStepInputs) {
        return new EGDSTravelerChildrenFragment.Count("", new EGDSTravelerStepInputFragment(new EGDSTravelerStepInputFragment.DecreaseAnalytics("", this.analytics.getChildRemoved()), "Decrease the number of children", null, "traveler_selector_children_step_input", new EGDSTravelerStepInputFragment.IncreaseAnalytics("", this.analytics.getChildAdded()), "Increase the number of children", null, null, "Children", Integer.valueOf(disableTravelersStepInputs ? 0 : 99), 0, 1, "Ages " + (childStartAge != null ? childStartAge.intValue() : 0) + " to 17", 0));
    }

    @NotNull
    /* renamed from: f */
    public final EgdsSearchFormTravelersField m263294f(boolean isFlight, boolean readOnly, boolean disableTravelersStepInputs) {
        return new EgdsSearchFormTravelersField(m263308u(isFlight, disableTravelersStepInputs), "traveler_selector_form_field", null, null, "Travelers", m263304q(), new EgdsSearchFormTravelersField.LeftIcon("", new Icon("person", "person", null, "icon__person", null, null, null)), "Travelers", Boolean.FALSE, readOnly, null, null, null);
    }

    /* renamed from: h */
    public final EGDSTravelersInputValidationFragment.ErrorSummary m263295h() {
        return new EGDSTravelersInputValidationFragment.ErrorSummary("", new EGDSErrorSummaryFragment("", null, null, "", null, null, new EGDSErrorSummaryFragment.ImpressionAnalytics("", this.analytics.getErrorSummary())));
    }

    /* renamed from: i */
    public final EGDSTravelersInputValidationFragment.ErrorSummary m263296i() {
        return new EGDSTravelersInputValidationFragment.ErrorSummary("", new EGDSErrorSummaryFragment("traveler_selector_error_summary", null, null, "We allow up to 198 travelers per booking.", new EGDSErrorSummaryFragment.HeadingTemplate("EGDSCardinalLocalizedText", new EgdsLocalizedText("", null, new EgdsCardinalLocalizedText(null, C41063f.m123521h(new EgdsCardinalLocalizedText.Model("", new TemplateModel("errorCount", "errorCount"))), m263297j(), null, null, ""), null)), null, new EGDSErrorSummaryFragment.ImpressionAnalytics("", this.analytics.getErrorSummary())));
    }

    /* renamed from: j */
    public final List<EgdsCardinalLocalizedText.Template> m263297j() {
        return C41063f.m123521h(new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194519i, "Please correct the error to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194518h, "Please correct the ${errorCount} errors")));
    }

    /* renamed from: k */
    public final EGDSTravelerChildAgeSelectFragment m263298k() {
        return new EGDSTravelerChildAgeSelectFragment(false, "", "Select age", m263303p(), new EGDSTravelerChildAgeSelectFragment.LabelTemplate("", new EgdsBasicLocalizedText("traveler_selector_infant_age_selector", C41063f.m123527n(), "Infant ${infantNumber} age", "Child 1 age")));
    }

    /* renamed from: l */
    public final EGDSTravelersFragment.InfantsInSeat m263299l(int count, boolean disableTravelersStepInputs) {
        EGDSTravelerInfantFragment.Count countM263300m = m263300m(count, disableTravelersStepInputs);
        return new EGDSTravelersFragment.InfantsInSeat("EGDSTravelerInfant", new EGDSTravelerInfantFragment(new EGDSTravelerInfantFragment.AgeTemplate("", m263298k()), C41063f.m123527n(), countM263300m));
    }

    /* renamed from: m */
    public final EGDSTravelerInfantFragment.Count m263300m(int count, boolean disableTravelersStepInputs) {
        return new EGDSTravelerInfantFragment.Count("EGDSTravelerStepInput", new EGDSTravelerStepInputFragment(new EGDSTravelerStepInputFragment.DecreaseAnalytics("ClientSideAnalytics", this.analytics.getInfantInSeatRemoved()), "Decrease the number of infants in seat", null, "traveler_selector_infants_in_seat_step_input", new EGDSTravelerStepInputFragment.IncreaseAnalytics("ClientSideAnalytics", this.analytics.getInfantInSeatAdded()), "Increase the number of infants in seat", null, "Hello", "Infants in seat", Integer.valueOf(disableTravelersStepInputs ? count : 4), Integer.valueOf(disableTravelersStepInputs ? count : 0), 1, "Younger than 2", count));
    }

    /* renamed from: n */
    public final EGDSTravelersFragment.InfantsOnLap m263301n(int count, boolean disableTravelersStepInputs) {
        EGDSTravelerInfantFragment.Count countM263302o = m263302o(count, disableTravelersStepInputs);
        return new EGDSTravelersFragment.InfantsOnLap("EGDSTravelerInfant", new EGDSTravelerInfantFragment(new EGDSTravelerInfantFragment.AgeTemplate("", m263298k()), C41063f.m123527n(), countM263302o));
    }

    /* renamed from: o */
    public final EGDSTravelerInfantFragment.Count m263302o(int count, boolean disableTravelersStepInputs) {
        return new EGDSTravelerInfantFragment.Count("EGDSTravelerStepInput", new EGDSTravelerStepInputFragment(new EGDSTravelerStepInputFragment.DecreaseAnalytics("ClientSideAnalytics", this.analytics.getInfantOnLapRemoved()), "Decrease the number of infants on lap", null, "traveler_selector_infants_on_lap_step_input", new EGDSTravelerStepInputFragment.IncreaseAnalytics("ClientSideAnalytics", this.analytics.getInfantOnLapAdded()), "Increase the number of infants on lap", null, "Hello", "Infants on lap", Integer.valueOf(disableTravelersStepInputs ? count : 3), Integer.valueOf(disableTravelersStepInputs ? count : 0), 1, "Younger than 2", count));
    }

    /* renamed from: p */
    public final List<EGDSTravelerChildAgeSelectFragment.Option> m263303p() {
        Boolean bool = Boolean.FALSE;
        return C41063f.m123521h(new EGDSTravelerChildAgeSelectFragment.Option("EGDSBasicOption", new EGDSBasicOptionFragment("Under 1", bool, "0", null)), new EGDSTravelerChildAgeSelectFragment.Option("EGDSBasicOption", new EGDSBasicOptionFragment("1", bool, "1", null)));
    }

    /* renamed from: q */
    public final EgdsSearchFormTravelersField.LabelTemplate m263304q() {
        ArrayList arrayListM123521h = C41063f.m123521h(new EgdsCardinalLocalizedText.Model("", new TemplateModel(AppsFlyerConstants.TRAVELER_COUNT, AppsFlyerConstants.TRAVELER_COUNT)));
        kr2 kr2Var = kr2.f194519i;
        EgdsCardinalLocalizedText.Template template = new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2Var, "${travelerCount} traveler"));
        kr2 kr2Var2 = kr2.f194518h;
        return new EgdsSearchFormTravelersField.LabelTemplate("", new SearchToolsEgdsLocalizedText("", null, new EgdsCardinalLocalizedText("", arrayListM123521h, C41063f.m123521h(template, new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2Var2, "${travelerCount} travelers"))), C41063f.m123521h(new EgdsCardinalLocalizedText.SecondaryTemplate("", new CardinalTemplate(kr2Var, "${travelerCount} traveler with pets")), new EgdsCardinalLocalizedText.SecondaryTemplate("", new CardinalTemplate(kr2Var2, "${travelerCount} travelers with pets"))), null, "1 traveler"), null));
    }

    /* renamed from: r */
    public final List<EGDSTravelerChildAgeSelectFragment.Option> m263305r(Integer childStartAge) {
        ArrayList arrayList = new ArrayList();
        if (childStartAge == null) {
            arrayList.add(new EGDSTravelerChildAgeSelectFragment.Option("", new EGDSBasicOptionFragment("Under 1", Boolean.FALSE, "0", null)));
        }
        for (int iIntValue = childStartAge != null ? childStartAge.intValue() : 1; iIntValue < 18; iIntValue++) {
            arrayList.add(new EGDSTravelerChildAgeSelectFragment.Option("", new EGDSBasicOptionFragment(String.valueOf(iIntValue), Boolean.FALSE, String.valueOf(iIntValue), null)));
        }
        return arrayList;
    }

    /* renamed from: s */
    public final EGDSTravelersFragment.TravelerNote m263306s() {
        return new EGDSTravelersFragment.TravelerNote("", new EgdsLocalizedText("", null, new EgdsCardinalLocalizedText(null, C41063f.m123527n(), C41063f.m123530q(new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194519i, "Get the most accurate pricing by letting us know the exact age of your child.")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194520j, "Get the most accurate pricing by letting us know the exact age of your children."))), C41063f.m123527n(), null, ""), null));
    }

    /* renamed from: t */
    public final EGDSOpenTravelerSelectorActionFragment.TravelerSelector m263307t(boolean isFlight, boolean disableTravelersStepInputs) {
        return new EGDSOpenTravelerSelectorActionFragment.TravelerSelector("", null, m263290b(isFlight, disableTravelersStepInputs));
    }

    /* renamed from: u */
    public final EgdsSearchFormTravelersField.Action m263308u(boolean isFlight, boolean disableTravelersStepInputs) {
        return new EgdsSearchFormTravelersField.Action("", new EGDSOpenTravelerSelectorActionFragment(new EGDSOpenTravelerSelectorActionFragment.Analytics("ClientSideAnalytics", this.analytics.getActionFragment()), m263307t(isFlight, disableTravelersStepInputs)));
    }

    /* renamed from: v */
    public final EGDSBasicTravelerSelectorFragment.Validation m263309v(EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragment, EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragment, EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment, EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragment, EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragment, EGDSRangeInputValidationFragment eGDSRangeInputValidationFragment) {
        return new EGDSBasicTravelerSelectorFragment.Validation("", new EGDSInputValidationFragment("", eGDSMinLengthInputValidationFragment, eGDSMaxLengthInputValidationFragment, eGDSTravelersInputValidationFragment, eGDSRequiredInputValidationFragment, eGDSSameValueInputValidationFragment, eGDSRangeInputValidationFragment));
    }

    /* renamed from: x */
    public final EGDSBasicTravelerSelectorFragment.Travelers m263310x(boolean disableTravelersStepInputs) {
        return new EGDSBasicTravelerSelectorFragment.Travelers("", new EGDSTravelersFragment(m263289a(disableTravelersStepInputs), m263291c(null, disableTravelersStepInputs), null, null, new EGDSTravelersFragment.Pets("", new EGDSBasicCheckBoxFragment("If checked, only properties that allow pets will be shown", true, null, "pets", kl0.f194394i, false, new EGDSBasicCheckBoxFragment.Label("I am traveling with pets"), new EGDSBasicCheckBoxFragment.CheckedAnalytics("ClientSideAnalytics", this.analytics.getPetsSelected()), new EGDSBasicCheckBoxFragment.UncheckedAnalytics("ClientSideAnalytics", this.analytics.getPetsDeselected()))), m263306s()));
    }

    /* renamed from: y */
    public final EGDSBasicTravelerSelectorFragment.Travelers m263311y(boolean disableTravelersStepInputs) {
        return new EGDSBasicTravelerSelectorFragment.Travelers("", new EGDSTravelersFragment(m263289a(disableTravelersStepInputs), m263291c(2, disableTravelersStepInputs), m263299l(0, disableTravelersStepInputs), m263301n(0, disableTravelersStepInputs), null, m263306s()));
    }

    /* renamed from: z */
    public final List<EGDSBasicTravelerSelectorFragment.Validation> m263312z() {
        return C41063f.m123521h(m263288w(this, null, null, new EGDSTravelersInputValidationFragment(nr0.f196550j, 6, "We allow up to 6 travelers per booking.", m263295h(), null, null), null, null, null, 59, null), m263288w(this, null, null, new EGDSTravelersInputValidationFragment(nr0.f196547g, null, "Provide the age of the child.", m263296i(), null, null), null, null, null, 59, null), m263288w(this, null, null, new EGDSTravelersInputValidationFragment(nr0.f196548h, null, "There must be at least 1 traveler (age 12+) for every 2 infants in a seat.", null, 2, 12), null, null, null, 59, null), m263288w(this, null, null, new EGDSTravelersInputValidationFragment(nr0.f196549i, null, "There must be at least 1 traveler (age 12+) for each infant in a lap.", null, 2, 12), null, null, null, 59, null));
    }

    public /* synthetic */ C83556a(AbstractC83558c abstractC83558c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C83559d() : abstractC83558c);
    }
}
