package com.expedia.trips.duetSurvey;

import android.content.Context;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.QualtricsSurvey;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import uv2.InterfaceC76627a;

/* compiled from: TripsQualtricsSurveyImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/trips/duetSurvey/TripsQualtricsSurveyImpl;", "Luv2/a;", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "survey", "<init>", "(Lcom/expedia/bookings/survey/QualtricsSurvey;)V", "", "Lkotlin/Pair;", "", "properties", "getProperties", "(Ljava/util/List;)Ljava/util/List;", "Landroid/content/Context;", "context", "interceptId", "", "showSurvey", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "getSurvey", "()Lcom/expedia/bookings/survey/QualtricsSurvey;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "setBuildConfigProvider", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "setUserState", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsQualtricsSurveyImpl implements InterfaceC76627a {
    public static final int $stable = 8;
    public BuildConfigProvider buildConfigProvider;

    @NotNull
    private final QualtricsSurvey survey;
    public UserState userState;

    public TripsQualtricsSurveyImpl(@NotNull QualtricsSurvey survey) {
        Intrinsics.checkNotNullParameter(survey, "survey");
        this.survey = survey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getProperties$default(TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            Pair pair = new Pair(QualtricsProperty.SURVEY.getKey(), C41405k.m130407J("to_itinbuilder_{brand}_us", "{brand}", tripsQualtricsSurveyImpl.getBuildConfigProvider().getFlavor(), false, 4, null));
            Pair pair2 = new Pair(QualtricsProperty.VIEW.getKey(), "trip_overview");
            Pair pair3 = new Pair(QualtricsProperty.LOB.getKey(), "trips");
            Pair pair4 = new Pair(QualtricsProperty.APP.getKey(), tripsQualtricsSurveyImpl.getBuildConfigProvider().getFlavor());
            Pair pair5 = new Pair(QualtricsProperty.PAGE.getKey(), TripsItineraryConstants.TRIPS_PAGE_ID);
            String key = QualtricsProperty.LOYALTY.getKey();
            String loyaltyTierName = tripsQualtricsSurveyImpl.getUserState().getLoyaltyTierName();
            if (loyaltyTierName == null) {
                loyaltyTierName = "";
            }
            list = C41063f.m123530q(pair, pair2, pair3, pair4, pair5, new Pair(key, loyaltyTierName));
        }
        return tripsQualtricsSurveyImpl.getProperties(list);
    }

    @NotNull
    public final BuildConfigProvider getBuildConfigProvider() {
        BuildConfigProvider buildConfigProvider = this.buildConfigProvider;
        if (buildConfigProvider != null) {
            return buildConfigProvider;
        }
        Intrinsics.m123828w("buildConfigProvider");
        return null;
    }

    @NotNull
    public final QualtricsSurvey getSurvey() {
        return this.survey;
    }

    @NotNull
    public final UserState getUserState() {
        UserState userState = this.userState;
        if (userState != null) {
            return userState;
        }
        Intrinsics.m123828w("userState");
        return null;
    }

    public final void setBuildConfigProvider(@NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "<set-?>");
        this.buildConfigProvider = buildConfigProvider;
    }

    public final void setUserState(@NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(userState, "<set-?>");
        this.userState = userState;
    }

    @Override // uv2.InterfaceC76627a
    public void showSurvey(@NotNull Context context, @NotNull String interceptId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interceptId, "interceptId");
        this.survey.addQualtricsProperties(context, getProperties$default(this, null, 1, null));
        this.survey.changeInitializationDelay(45000L);
        this.survey.showSurvey(context, interceptId);
    }

    private final List<Pair<String, String>> getProperties(List<Pair<String, String>> properties) {
        return properties;
    }
}
