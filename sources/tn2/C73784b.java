package tn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import j30.AnsweringTravellerQuestionsQuery;
import j30.TravellerSearchQuery;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import l30.Action;
import l30.SearchButton;
import l30.TravelerQAComponent;
import l30.TravellerSearchDialogCTAFragment;
import l30.TravellerSearchInput;

/* compiled from: TravelerQAAnalyticsExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lj30/a$c;", "Lke/a;", PhoneLaunchActivity.TAG, "(Lj30/a$c;)Lke/a;", "d", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lj30/b$d;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj30/b$d;)Lke/l;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tn2.b */
/* loaded from: classes2.dex */
public final class C73784b {
    /* renamed from: a */
    public static final ClientSideAnalytics m232629a(TravellerSearchQuery.Data data) {
        TravellerSearchQuery.TravellerSearch travellerSearch;
        TravellerSearchQuery.CallToAction callToAction;
        TravellerSearchDialogCTAFragment travellerSearchDialogCTAFragment;
        TravellerSearchDialogCTAFragment.Button button;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        if (data == null || (travellerSearch = data.getTravellerSearch()) == null || (callToAction = travellerSearch.getCallToAction()) == null || (travellerSearchDialogCTAFragment = callToAction.getTravellerSearchDialogCTAFragment()) == null || (button = travellerSearchDialogCTAFragment.getButton()) == null || (egdsButton = button.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: b */
    public static final ClickStreamEventFragment m232630b(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        TravelerQAComponent.CloseAction closeAction;
        Action action;
        Action.ClickEvent clickEvent;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null || (closeAction = travellerSearchDialog.getCloseAction()) == null || (action = closeAction.getAction()) == null || (clickEvent = action.getClickEvent()) == null) {
            return null;
        }
        return clickEvent.getClickStreamEventFragment();
    }

    /* renamed from: c */
    public static final ClickStreamEventFragment m232631c(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.ImpressionAnalytics impressionAnalytics;
        Action action;
        Action.ClickEvent clickEvent;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (impressionAnalytics = travelerQAComponent.getImpressionAnalytics()) == null || (action = impressionAnalytics.getAction()) == null || (clickEvent = action.getClickEvent()) == null) {
            return null;
        }
        return clickEvent.getClickStreamEventFragment();
    }

    /* renamed from: d */
    public static final ClickStreamEventFragment m232632d(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchInput1 travellerSearchInput;
        TravellerSearchInput travellerSearchInput2;
        TravellerSearchInput.SearchButton searchButton;
        SearchButton searchButton2;
        SearchButton.SearchAction searchAction;
        Action action;
        Action.ClickEvent clickEvent;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchInput = travelerQAComponent.getTravellerSearchInput()) == null || (travellerSearchInput2 = travellerSearchInput.getTravellerSearchInput()) == null || (searchButton = travellerSearchInput2.getSearchButton()) == null || (searchButton2 = searchButton.getSearchButton()) == null || (searchAction = searchButton2.getSearchAction()) == null || (action = searchAction.getAction()) == null || (clickEvent = action.getClickEvent()) == null) {
            return null;
        }
        return clickEvent.getClickStreamEventFragment();
    }

    /* renamed from: e */
    public static final ClickStreamEventFragment m232633e(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        TravelerQAComponent.TravellerSearchInput travellerSearchInput;
        TravellerSearchInput travellerSearchInput2;
        TravellerSearchInput.SearchInputField searchInputField;
        TravellerSearchInput.InputAction inputAction;
        Action action;
        Action.ClickEvent clickEvent;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null || (travellerSearchInput = travellerSearchDialog.getTravellerSearchInput()) == null || (travellerSearchInput2 = travellerSearchInput.getTravellerSearchInput()) == null || (searchInputField = travellerSearchInput2.getSearchInputField()) == null || (inputAction = searchInputField.getInputAction()) == null || (action = inputAction.getAction()) == null || (clickEvent = action.getClickEvent()) == null) {
            return null;
        }
        return clickEvent.getClickStreamEventFragment();
    }

    /* renamed from: f */
    public static final ClickStreamEventFragment m232634f(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        TravelerQAComponent.TravellerSearchInput travellerSearchInput;
        TravellerSearchInput travellerSearchInput2;
        TravellerSearchInput.SearchButton searchButton;
        SearchButton searchButton2;
        SearchButton.SearchAction searchAction;
        Action action;
        Action.ClickEvent clickEvent;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null || (travellerSearchInput = travellerSearchDialog.getTravellerSearchInput()) == null || (travellerSearchInput2 = travellerSearchInput.getTravellerSearchInput()) == null || (searchButton = travellerSearchInput2.getSearchButton()) == null || (searchButton2 = searchButton.getSearchButton()) == null || (searchAction = searchButton2.getSearchAction()) == null || (action = searchAction.getAction()) == null || (clickEvent = action.getClickEvent()) == null) {
            return null;
        }
        return clickEvent.getClickStreamEventFragment();
    }
}
