package com.expedia.bookings.affiliate.affiliateshop;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.QualtricsSurvey;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import lk1.InterfaceC44157c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShopQualtricsSurveyImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ=\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b0\n2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/affiliate/affiliateshop/ShopQualtricsSurveyImpl;", "Llk1/c;", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "survey", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "<init>", "(Lcom/expedia/bookings/survey/QualtricsSurvey;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "", "Lkotlin/Pair;", "", "properties", "getProperties$project_travelocityRelease", "(Ljava/util/List;)Ljava/util/List;", "getProperties", "Landroid/content/Context;", "context", "surveyId", "interceptId", "", "showSurvey", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ShopQualtricsSurveyImpl implements InterfaceC44157c {
    public static final int $stable = 8;

    @NotNull
    private BuildConfigProvider buildConfigProvider;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final QualtricsSurvey survey;

    public ShopQualtricsSurveyImpl(@NotNull QualtricsSurvey survey, @NotNull BuildConfigProvider buildConfigProvider, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(survey, "survey");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.survey = survey;
        this.buildConfigProvider = buildConfigProvider;
        this.pointOfSaleSource = pointOfSaleSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getProperties$project_travelocityRelease$default(ShopQualtricsSurveyImpl shopQualtricsSurveyImpl, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            String key = QualtricsProperty.SURVEY.getKey();
            String strM130407J = C41405k.m130407J("travel_shops_{brand}_{pos}", "{brand}", shopQualtricsSurveyImpl.buildConfigProvider.getFlavor(), false, 4, null);
            String twoLetterCountryCode = shopQualtricsSurveyImpl.pointOfSaleSource.getPointOfSale().getTwoLetterCountryCode();
            Intrinsics.checkNotNullExpressionValue(twoLetterCountryCode, "getTwoLetterCountryCode(...)");
            list = C41063f.m123530q(new Pair(key, C41405k.m130407J(strM130407J, "{pos}", twoLetterCountryCode, false, 4, null)), new Pair(QualtricsProperty.VIEW.getKey(), "travel_shops"), new Pair(QualtricsProperty.LOB.getKey(), "travel_shops"), new Pair(QualtricsProperty.APP.getKey(), shopQualtricsSurveyImpl.buildConfigProvider.getFlavor()), new Pair(QualtricsProperty.PAGE.getKey(), "travel_ship_survey"));
        }
        return shopQualtricsSurveyImpl.getProperties$project_travelocityRelease(list);
    }

    @NotNull
    public final List<Pair<String, String>> getProperties$project_travelocityRelease(@NotNull List<Pair<String, String>> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        return properties;
    }

    @Override // lk1.InterfaceC44157c
    public void showSurvey(@NotNull Context context, @NotNull String surveyId, @NotNull String interceptId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(surveyId, "surveyId");
        Intrinsics.checkNotNullParameter(interceptId, "interceptId");
        this.survey.addQualtricsProperties(context, getProperties$project_travelocityRelease$default(this, null, 1, null));
        this.survey.changeInitializationDelay(0L);
        this.survey.showSurvey(context, surveyId, interceptId);
    }
}
