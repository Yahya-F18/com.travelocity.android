package wo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import ge.CardinalTemplate;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import j10.EgdsSearchFormDatePickerField;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchFormElementFragment;
import l10.EGDSSubmitSearchFormActionFragment;
import md0.cl0;
import md0.kr2;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;
import q10.SearchFormClientSideAnalyticsFragment;
import z10.LodgingSearchFormFragment;
import z10.LodgingSearchFormInputIdsFragment;

/* compiled from: FallbackStateData.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u00101\u001a\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lwo2/l;", "", "Ln10/a;", "egdsSearchFormLocationField", "Lj10/f0;", "egdsSearchFormDatePickerField", "Lq10/k1;", "egdsSearchFormTravelersField", "<init>", "(Ln10/a;Lj10/f0;Lq10/k1;)V", "Lz10/q;", "e", "()Lz10/q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lz10/q$d;", "d", "()Lz10/q$d;", "", "Lz10/q$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "()Lz10/q$c;", "b", "i", "Lz10/q$e;", PhoneLaunchActivity.TAG, "()Lz10/q$e;", "Lz10/q$g;", "h", "()Lz10/q$g;", "Lz10/q$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lz10/q$b;", "Ln10/a;", "getEgdsSearchFormLocationField", "()Ln10/a;", "Lj10/f0;", "getEgdsSearchFormDatePickerField", "()Lj10/f0;", "Lq10/k1;", "getEgdsSearchFormTravelersField", "()Lq10/k1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo2.l, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FallbackStateData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsSearchFormLocationField egdsSearchFormLocationField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsSearchFormTravelersField egdsSearchFormTravelersField;

    public FallbackStateData(@NotNull EgdsSearchFormLocationField egdsSearchFormLocationField, @NotNull EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, @NotNull EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
        Intrinsics.checkNotNullParameter(egdsSearchFormDatePickerField, "egdsSearchFormDatePickerField");
        Intrinsics.checkNotNullParameter(egdsSearchFormTravelersField, "egdsSearchFormTravelersField");
        this.egdsSearchFormLocationField = egdsSearchFormLocationField;
        this.egdsSearchFormDatePickerField = egdsSearchFormDatePickerField;
        this.egdsSearchFormTravelersField = egdsSearchFormTravelersField;
    }

    /* renamed from: a */
    public final LodgingSearchFormFragment.Button m253101a() {
        return new LodgingSearchFormFragment.Button("", new EGDSSearchFormButtonFragment(null, null, false, null, new EGDSSearchFormButtonFragment.OnClick("", new EGDSSubmitSearchFormActionFragment(new EGDSSubmitSearchFormActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Search button clicked", "App.Hotels.Search.Button.Clicked", null)))), ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, cl0.f189242g));
    }

    /* renamed from: b */
    public final LodgingSearchFormFragment.Element m253102b() {
        return new LodgingSearchFormFragment.Element("", new EGDSSearchFormElementFragment("", null, this.egdsSearchFormDatePickerField, null));
    }

    /* renamed from: c */
    public final List<LodgingSearchFormFragment.Element> m253103c() {
        return C41063f.m123521h(m253107g(), m253102b(), m253109i());
    }

    /* renamed from: d */
    public final LodgingSearchFormFragment.ErrorSummary m253104d() {
        return new LodgingSearchFormFragment.ErrorSummary("", new EGDSErrorSummaryFragment("search_form_error_summary", null, null, "", new EGDSErrorSummaryFragment.HeadingTemplate("", new EgdsLocalizedText("", null, new EgdsCardinalLocalizedText(null, C41063f.m123527n(), C41063f.m123530q(new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194519i, "Please correct the error to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194521k, "Please correct the ${errorCount} errors to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194518h, "Please correct the ${errorCount} errors to continue"))), null, null, ""), null)), null, null));
    }

    @NotNull
    /* renamed from: e */
    public final LodgingSearchFormFragment m253105e() {
        return new LodgingSearchFormFragment(m253101a(), m253103c(), new LodgingSearchFormFragment.Playback("", new C80119k().m253100a()), m253108h(), m253104d(), m253106f(), null, null, null, null, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FallbackStateData)) {
            return false;
        }
        FallbackStateData fallbackStateData = (FallbackStateData) other;
        return Intrinsics.m123810e(this.egdsSearchFormLocationField, fallbackStateData.egdsSearchFormLocationField) && Intrinsics.m123810e(this.egdsSearchFormDatePickerField, fallbackStateData.egdsSearchFormDatePickerField) && Intrinsics.m123810e(this.egdsSearchFormTravelersField, fallbackStateData.egdsSearchFormTravelersField);
    }

    /* renamed from: f */
    public final LodgingSearchFormFragment.LodgingSearchFormInputIds m253106f() {
        return new LodgingSearchFormFragment.LodgingSearchFormInputIds("", new LodgingSearchFormInputIdsFragment("date_form_field", "destination_form_field", null, "traveler_selector_form_field"));
    }

    /* renamed from: g */
    public final LodgingSearchFormFragment.Element m253107g() {
        return new LodgingSearchFormFragment.Element("", new EGDSSearchFormElementFragment("", this.egdsSearchFormLocationField, null, null));
    }

    /* renamed from: h */
    public final LodgingSearchFormFragment.Search m253108h() {
        return new LodgingSearchFormFragment.Search("", new EGDSSearchFormButtonFragment(null, null, false, null, new EGDSSearchFormButtonFragment.OnClick("", new EGDSSubmitSearchFormActionFragment(new EGDSSubmitSearchFormActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Search button clicked", "App.Hotels.Search.Button.Clicked", null)))), ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, cl0.f189242g));
    }

    public int hashCode() {
        return (((this.egdsSearchFormLocationField.hashCode() * 31) + this.egdsSearchFormDatePickerField.hashCode()) * 31) + this.egdsSearchFormTravelersField.hashCode();
    }

    /* renamed from: i */
    public final LodgingSearchFormFragment.Element m253109i() {
        return new LodgingSearchFormFragment.Element("", new EGDSSearchFormElementFragment("", null, null, this.egdsSearchFormTravelersField));
    }

    @NotNull
    public String toString() {
        return "FallbackStateData(egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ", egdsSearchFormDatePickerField=" + this.egdsSearchFormDatePickerField + ", egdsSearchFormTravelersField=" + this.egdsSearchFormTravelersField + ")";
    }
}
