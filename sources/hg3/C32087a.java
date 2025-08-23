package hg3;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AIAgentHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010¨\u0006\u0019"}, m122960d2 = {"Lhg3/a;", "", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/tnl/TnLEvaluator;", "b", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "d", "()Z", "showAiAgentFab", PhoneLaunchActivity.TAG, "isEnglishLocale", "aiAgentEntryIsShownOnHcomHomePage", "aiAgentEntryIsShownOnExpediaHomePage", "e", "showAiAgentHcomFab", "showAiAgentExpediaFab", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hg3.a */
/* loaded from: classes6.dex */
public final class C32087a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnLEvaluator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PointOfSaleSource pointOfSaleSource;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean showAiAgentFab;

    public C32087a(@NotNull TnLEvaluator tnLEvaluator, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.tnLEvaluator = tnLEvaluator;
        this.pointOfSaleSource = pointOfSaleSource;
        this.showAiAgentFab = m95004e() || m95002c();
    }

    /* renamed from: a */
    public final boolean m95000a() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.AI_AGENT_HOME_FAB_EXPEDIA;
        return (tnLEvaluator.isVariantOne(tnLMVTValue, true) || this.tnLEvaluator.isVariantTwo(tnLMVTValue, true)) && m95005f();
    }

    /* renamed from: b */
    public final boolean m95001b() {
        this.tnLEvaluator.evaluateAndLog(TnLMVTValue.AI_AGENT_AA_TEST.getExperimentId());
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.AI_AGENT_HOME_FAB_HCOM;
        return (tnLEvaluator.isVariantOne(tnLMVTValue, true) || this.tnLEvaluator.isVariantTwo(tnLMVTValue, true)) && m95005f();
    }

    /* renamed from: c */
    public final boolean m95002c() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.AI_AGENT_HOME_FAB_EXPEDIA;
        return (tnLEvaluator.isVariantOne(tnLMVTValue, true) || this.tnLEvaluator.isVariantNth(tnLMVTValue, 3, true)) && m95005f();
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShowAiAgentFab() {
        return this.showAiAgentFab;
    }

    /* renamed from: e */
    public final boolean m95004e() {
        this.tnLEvaluator.evaluateAndLog(TnLMVTValue.AI_AGENT_AA_TEST.getExperimentId());
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.AI_AGENT_HOME_FAB_HCOM;
        return (tnLEvaluator.isVariantOne(tnLMVTValue, true) || this.tnLEvaluator.isVariantNth(tnLMVTValue, 3, true)) && m95005f();
    }

    /* renamed from: f */
    public final boolean m95005f() {
        String localeIdentifier = this.pointOfSaleSource.getPointOfSale().getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        return StringsKt.m130301U(localeIdentifier, "en", false, 2, null);
    }
}
