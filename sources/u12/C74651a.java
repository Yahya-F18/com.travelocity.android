package u12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f12.Button;
import f12.Option;
import f12.TriviaQuestion;
import f12.TriviaQuestionAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import md0.EnumC50719tl;
import org.jetbrains.annotations.NotNull;
import p353jl.TriviaStartMutation;
import p410ll.AppGrowthButton;
import p410ll.AppGrowthNavigationFragment;
import p410ll.AppGrowthTextIconLinkListItem;
import p410ll.AppGrowthUIAction;
import re.IconFragment;

/* compiled from: TriviaExtensions.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0006*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013*\b\u0012\u0004\u0012\u00020\u00100\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0006*\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0012\u001a\u001b\u0010\u0018\u001a\u00020\t*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"", "Ljl/i$j;", "Lf12/b;", "d", "(Ljava/util/List;)Ljava/util/List;", "Ljl/i$b;", "Lke/l;", "b", "(Ljl/i$b;)Lke/l;", "", "e", "(Ljl/i$b;)Ljava/lang/String;", "Lll/a;", "Lf12/a;", "h", "(Lll/a;)Lf12/a;", "Ljl/i$l;", "g", "(Ljl/i$l;)Lke/l;", "Lkotlin/sequences/Sequence;", "Lf12/d;", "i", "(Ljava/util/List;)Lkotlin/sequences/Sequence;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Ljava/lang/String;", "Ljl/i$m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljl/i$m;)Z", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u12.a */
/* loaded from: classes19.dex */
public final class C74651a {
    /* renamed from: a */
    public static final boolean m234799a(TriviaStartMutation.Result result) {
        String lowerCase;
        IconFragment iconFragment;
        String token;
        AppGrowthTextIconLinkListItem.Icon icon = result.getAppGrowthTextIconLinkListItem().getIcon();
        if (icon == null || (iconFragment = icon.getIconFragment()) == null || (token = iconFragment.getToken()) == null) {
            lowerCase = null;
        } else {
            lowerCase = token.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return Intrinsics.m123810e(lowerCase, "icon__check_circle");
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m234800b(TriviaStartMutation.Answer answer) {
        AppGrowthUIAction appGrowthUIAction;
        AppGrowthUIAction.ClientSideAnalytics clientSideAnalytics;
        AppGrowthTextIconLinkListItem.UiAction uiAction = answer.getAppGrowthTextIconLinkListItem().getUiAction();
        if (uiAction == null || (appGrowthUIAction = uiAction.getAppGrowthUIAction()) == null || (clientSideAnalytics = appGrowthUIAction.getClientSideAnalytics()) == null) {
            return null;
        }
        return clientSideAnalytics.getClientSideAnalytics();
    }

    /* renamed from: c */
    public static final String m234801c(List<TriviaStartMutation.PossibleAnswer> list) {
        TriviaStartMutation.PossibleAnswer possibleAnswer;
        List<TriviaStartMutation.Result> listM110805c;
        String egdsElementId = "";
        if (list != null && (possibleAnswer = (TriviaStartMutation.PossibleAnswer) CollectionsKt.m123361v0(list)) != null && (listM110805c = possibleAnswer.m110805c()) != null) {
            int i14 = 0;
            for (Object obj : listM110805c) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                TriviaStartMutation.Result result = (TriviaStartMutation.Result) obj;
                if (m234799a(result)) {
                    egdsElementId = result.getAppGrowthTextIconLinkListItem().getEgdsElementId();
                }
                i14 = i15;
            }
        }
        return egdsElementId;
    }

    @NotNull
    /* renamed from: d */
    public static final List<Option> m234802d(@NotNull List<TriviaStartMutation.PossibleAnswer> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<TriviaStartMutation.PossibleAnswer> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (TriviaStartMutation.PossibleAnswer possibleAnswer : list2) {
            String id4 = possibleAnswer.getId();
            if (id4 == null) {
                id4 = "";
            }
            arrayList.add(new Option(id4, m234803e(possibleAnswer.getAnswer()), false, true, null, m234800b(possibleAnswer.getAnswer())));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: e */
    public static final String m234803e(@NotNull TriviaStartMutation.Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "<this>");
        return answer.getAppGrowthTextIconLinkListItem().getText();
    }

    /* renamed from: f */
    public static final ClientSideAnalytics m234804f(TriviaStartMutation.Question question) {
        AppGrowthButton appGrowthButton;
        AppGrowthButton.Analytics analytics;
        TriviaStartMutation.PrimaryButton primaryButton = question.getPrimaryButton();
        if (primaryButton == null || (appGrowthButton = primaryButton.getAppGrowthButton()) == null || (analytics = appGrowthButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: g */
    public static final ClientSideAnalytics m234805g(TriviaStartMutation.Question question) {
        AppGrowthNavigationFragment appGrowthNavigationFragment;
        AppGrowthNavigationFragment.ClientSideAnalytics clientSideAnalytics;
        TriviaStartMutation.Navigation navigation = question.getNavigation();
        if (navigation == null || (appGrowthNavigationFragment = navigation.getAppGrowthNavigationFragment()) == null || (clientSideAnalytics = appGrowthNavigationFragment.getClientSideAnalytics()) == null) {
            return null;
        }
        return clientSideAnalytics.getClientSideAnalytics();
    }

    /* renamed from: h */
    public static final Button m234806h(AppGrowthButton appGrowthButton) {
        EnumC50719tl uiActionType;
        AppGrowthButton.UiAction uiAction;
        AppGrowthUIAction appGrowthUIAction;
        String primary = appGrowthButton != null ? appGrowthButton.getPrimary() : null;
        if (primary == null) {
            primary = "";
        }
        if (appGrowthButton == null || (uiAction = appGrowthButton.getUiAction()) == null || (appGrowthUIAction = uiAction.getAppGrowthUIAction()) == null || (uiActionType = appGrowthUIAction.getUiActionType()) == null) {
            uiActionType = EnumC50719tl.f201615r;
        }
        return new Button(primary, false, uiActionType, 2, null);
    }

    @NotNull
    /* renamed from: i */
    public static final Sequence<TriviaQuestion> m234807i(@NotNull List<TriviaStartMutation.Question> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<TriviaStartMutation.Question> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (TriviaStartMutation.Question question : list2) {
            String id4 = question.getId();
            String str = id4 == null ? "" : id4;
            String heading = question.getHeading();
            String str2 = heading == null ? "" : heading;
            String text = question.getText();
            String str3 = text == null ? "" : text;
            List<TriviaStartMutation.PossibleAnswer> listM110812e = question.m110812e();
            if (listM110812e == null) {
                listM110812e = C41063f.m123527n();
            }
            List<Option> listM234802d = m234802d(listM110812e);
            TriviaStartMutation.PrimaryButton primaryButton = question.getPrimaryButton();
            arrayList.add(new TriviaQuestion(str, str3, str2, listM234802d, m234806h(primaryButton != null ? primaryButton.getAppGrowthButton() : null), m234801c(question.m110812e()), new TriviaQuestionAnalytics(m234805g(question), m234804f(question))));
        }
        return CollectionsKt.m123333h0(arrayList);
    }
}
