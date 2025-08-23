package tn2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsDialogToolbar;
import ge.EgdsGraphicText;
import ge.EgdsStandardBadge;
import ge.EgdsTextInputFieldFragment;
import j30.AnsweringTravellerQuestionsQuery;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import l30.Action;
import l30.PrimaryButton;
import l30.SearchButton;
import l30.Theme;
import l30.TravelerQAComponent;
import l30.TravellerSearchInput;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;

/* compiled from: TravelerQAPromtExtensions.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\n\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u0007J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u0007J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u001d\u0010\u0007J\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u0004\u0018\u00010!*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u0004\u0018\u00010$*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Ltn2/f;", "", "<init>", "()V", "Lj30/a$c;", "", PhoneLaunchActivity.TAG, "(Lj30/a$c;)Ljava/lang/String;", "e", "Ll30/h0;", "h", "(Lj30/a$c;)Ll30/h0;", "Lge/ca;", "g", "(Lj30/a$c;)Lge/ca;", "Lge/ca$a;", "k", "(Lj30/a$c;)Lge/ca$a;", "Lge/ca$b;", "m", "(Lj30/a$c;)Lge/ca$b;", "Ll30/c1$m;", "l", "(Lj30/a$c;)Ll30/c1$m;", "Lke/a;", "d", "(Lj30/a$c;)Lke/a;", "i", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll30/c1$f;", "b", "(Lj30/a$c;)Ll30/c1$f;", "Lge/r7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj30/a$c;)Lge/r7;", "Ll30/y0;", "n", "(Lj30/a$c;)Ll30/y0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tn2.f */
/* loaded from: classes2.dex */
public final class C73788f {

    /* renamed from: a */
    @NotNull
    public static final C73788f f298122a = new C73788f();

    /* renamed from: a */
    public final EgdsStandardBadge m232670a(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.Badge badge;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (badge = travelerQAComponent.getBadge()) == null) {
            return null;
        }
        return badge.getEgdsStandardBadge();
    }

    /* renamed from: b */
    public final TravelerQAComponent.ErrorMessage m232671b(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null) {
            return null;
        }
        return travellerSearchDialog.getErrorMessage();
    }

    /* renamed from: c */
    public final String m232672c(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        TravelerQAComponent.ErrorMessage errorMessage;
        TravelerQAComponent.Body body;
        EgdsGraphicText egdsGraphicText;
        EgdsGraphicText.Graphic graphic;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        Icon icon;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null || (errorMessage = travellerSearchDialog.getErrorMessage()) == null || (body = errorMessage.getBody()) == null || (egdsGraphicText = body.getEgdsGraphicText()) == null || (graphic = egdsGraphicText.getGraphic()) == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) {
            return null;
        }
        return icon.getToken();
    }

    /* renamed from: d */
    public final ClickStreamEventFragment m232673d(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchInput1 travellerSearchInput;
        TravellerSearchInput travellerSearchInput2;
        TravellerSearchInput.SearchInputField searchInputField;
        TravellerSearchInput.InputAction inputAction;
        Action action;
        Action.ClickEvent clickEvent;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchInput = travelerQAComponent.getTravellerSearchInput()) == null || (travellerSearchInput2 = travellerSearchInput.getTravellerSearchInput()) == null || (searchInputField = travellerSearchInput2.getSearchInputField()) == null || (inputAction = searchInputField.getInputAction()) == null || (action = inputAction.getAction()) == null || (clickEvent = action.getClickEvent()) == null) {
            return null;
        }
        return clickEvent.getClickStreamEventFragment();
    }

    @NotNull
    /* renamed from: e */
    public final String m232674e(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        TravelerQAComponent.DialogToolbar dialogToolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        String closeText = (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null || (dialogToolbar = travellerSearchDialog.getDialogToolbar()) == null || (egdsDialogToolbar = dialogToolbar.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar.getCloseText();
        return closeText == null ? "" : closeText;
    }

    @NotNull
    /* renamed from: f */
    public final String m232675f(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        TravelerQAComponent.DialogToolbar dialogToolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        String title = (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null || (dialogToolbar = travellerSearchDialog.getDialogToolbar()) == null || (egdsDialogToolbar = dialogToolbar.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar.getTitle();
        return title == null ? "" : title;
    }

    /* renamed from: g */
    public final EgdsTextInputFieldFragment m232676g(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        TravelerQAComponent.TravellerSearchInput travellerSearchInput;
        TravellerSearchInput travellerSearchInput2;
        TravellerSearchInput.SearchInputField searchInputField;
        TravellerSearchInput.TextInput textInput;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null || (travellerSearchInput = travellerSearchDialog.getTravellerSearchInput()) == null || (travellerSearchInput2 = travellerSearchInput.getTravellerSearchInput()) == null || (searchInputField = travellerSearchInput2.getSearchInputField()) == null || (textInput = searchInputField.getTextInput()) == null) {
            return null;
        }
        return textInput.getEgdsTextInputFieldFragment();
    }

    /* renamed from: h */
    public final PrimaryButton m232677h(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        TravelerQAComponent.TravellerSearchInput travellerSearchInput;
        TravellerSearchInput travellerSearchInput2;
        TravellerSearchInput.SearchButton searchButton;
        SearchButton searchButton2;
        SearchButton.Button button;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null || (travellerSearchInput = travellerSearchDialog.getTravellerSearchInput()) == null || (travellerSearchInput2 = travellerSearchInput.getTravellerSearchInput()) == null || (searchButton = travellerSearchInput2.getSearchButton()) == null || (searchButton2 = searchButton.getSearchButton()) == null || (button = searchButton2.getButton()) == null) {
            return null;
        }
        return button.getPrimaryButton();
    }

    /* renamed from: i */
    public final String m232678i(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null) {
            return null;
        }
        return travelerQAComponent.getParagraph();
    }

    /* renamed from: j */
    public final String m232679j(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null) {
            return null;
        }
        return travelerQAComponent.getHeading();
    }

    /* renamed from: k */
    public final EgdsTextInputFieldFragment.LeftIcon m232680k(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchInput1 travellerSearchInput;
        TravellerSearchInput travellerSearchInput2;
        TravellerSearchInput.SearchInputField searchInputField;
        TravellerSearchInput.TextInput textInput;
        EgdsTextInputFieldFragment egdsTextInputFieldFragment;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchInput = travelerQAComponent.getTravellerSearchInput()) == null || (travellerSearchInput2 = travellerSearchInput.getTravellerSearchInput()) == null || (searchInputField = travellerSearchInput2.getSearchInputField()) == null || (textInput = searchInputField.getTextInput()) == null || (egdsTextInputFieldFragment = textInput.getEgdsTextInputFieldFragment()) == null) {
            return null;
        }
        return egdsTextInputFieldFragment.getLeftIcon();
    }

    /* renamed from: l */
    public final TravelerQAComponent.TravellerSearchInput m232681l(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchDialog = travelerQAComponent.getTravellerSearchDialog()) == null) {
            return null;
        }
        return travellerSearchDialog.getTravellerSearchInput();
    }

    /* renamed from: m */
    public final EgdsTextInputFieldFragment.RightIcon m232682m(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.TravellerSearchInput1 travellerSearchInput;
        TravellerSearchInput travellerSearchInput2;
        TravellerSearchInput.SearchInputField searchInputField;
        TravellerSearchInput.TextInput textInput;
        EgdsTextInputFieldFragment egdsTextInputFieldFragment;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (travellerSearchInput = travelerQAComponent.getTravellerSearchInput()) == null || (travellerSearchInput2 = travellerSearchInput.getTravellerSearchInput()) == null || (searchInputField = travellerSearchInput2.getSearchInputField()) == null || (textInput = searchInputField.getTextInput()) == null || (egdsTextInputFieldFragment = textInput.getEgdsTextInputFieldFragment()) == null) {
            return null;
        }
        return egdsTextInputFieldFragment.getRightIcon();
    }

    /* renamed from: n */
    public final Theme m232683n(AnsweringTravellerQuestionsQuery.Data data) {
        AnsweringTravellerQuestionsQuery.AnsweringTravellerQuestions answeringTravellerQuestions;
        TravelerQAComponent travelerQAComponent;
        TravelerQAComponent.Theme theme;
        if (data == null || (answeringTravellerQuestions = data.getAnsweringTravellerQuestions()) == null || (travelerQAComponent = answeringTravellerQuestions.getTravelerQAComponent()) == null || (theme = travelerQAComponent.getTheme()) == null) {
            return null;
        }
        return theme.getTheme();
    }
}
