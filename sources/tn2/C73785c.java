package tn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j30.TravellerSearchQuery;
import java.util.ArrayList;
import java.util.List;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l30.InlineLink;
import l30.SubmitDisplay;
import l30.TravellerSearchFeedback;
import l30.TravellerSearchSummary;
import ma.AbstractC46506w0;
import md0.DirectFeedbackValuesInput;
import md0.GraphQLPairInput;
import org.jetbrains.annotations.NotNull;
import tc3.EnumC72105i;
import un2.TravelerQAFeedbackRequestModel;
import un2.TravelerQAFeedbackRequestOptionModel;

/* compiled from: TravelerQAFeedbackRequestExtensions.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\n\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0007*\b\u0012\u0004\u0012\u00020\f0\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\t*\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\u0013*\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0015\u001a\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\fH\u0002¢\u0006\u0004\b \u0010!\u001a\u0013\u0010#\u001a\u00020\"*\u00020\u0010H\u0000¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lj30/b$d;", "Ll30/l2$h;", "k", "(Lj30/b$d;)Ll30/l2$h;", "Lun2/b;", "l", "(Ll30/l2$h;)Lun2/b;", "", "Ll30/v1$f;", "Lmd0/dh0;", "e", "(Ljava/util/List;)Lmd0/dh0;", "Ll30/l2$i;", "Lun2/c;", "j", "(Ljava/util/List;)Ljava/util/List;", "Ll30/s;", "h", "(Ll30/l2$i;)Ll30/s;", "", "g", "(Ll30/l2$i;)Ljava/lang/String;", PhoneLaunchActivity.TAG, "(Ll30/l2$i;)Lmd0/dh0;", "i", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll30/l2$i;)Lke/l;", "Lke/a;", "d", "(Ll30/l2$i;)Lke/a;", "Ll30/v1$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll30/l2$i;)Ll30/v1$g;", "Ltc3/i;", "b", "(Ll30/s;)Ltc3/i;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tn2.c */
/* loaded from: classes2.dex */
public final class C73785c {
    /* renamed from: a */
    public static final TravellerSearchFeedback.DirectFeedbackCallToAction m232635a(TravellerSearchSummary.TravellerSearchFeedbackAction travellerSearchFeedbackAction) {
        return travellerSearchFeedbackAction.getTravellerSearchFeedback().getDirectFeedbackCallToAction();
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC72105i m232636b(@NotNull InlineLink inlineLink) {
        Intrinsics.checkNotNullParameter(inlineLink, "<this>");
        try {
            return EnumC72105i.valueOf(inlineLink.getLinkTextSize().getRawValue());
        } catch (Exception unused) {
            return EnumC72105i.f289076g;
        }
    }

    /* renamed from: c */
    public static final ClientSideAnalytics m232637c(TravellerSearchSummary.TravellerSearchFeedbackAction travellerSearchFeedbackAction) {
        TravellerSearchFeedback.ClickAnalytics clickAnalytics;
        TravellerSearchFeedback.ClickAction clickAction = travellerSearchFeedbackAction.getTravellerSearchFeedback().getClickAction();
        if (clickAction == null || (clickAnalytics = clickAction.getClickAnalytics()) == null) {
            return null;
        }
        return clickAnalytics.getClientSideAnalytics();
    }

    /* renamed from: d */
    public static final ClickStreamEventFragment m232638d(TravellerSearchSummary.TravellerSearchFeedbackAction travellerSearchFeedbackAction) {
        TravellerSearchFeedback.ClickEvent1 clickEvent;
        TravellerSearchFeedback.ClickAction clickAction = travellerSearchFeedbackAction.getTravellerSearchFeedback().getClickAction();
        if (clickAction == null || (clickEvent = clickAction.getClickEvent()) == null) {
            return null;
        }
        return clickEvent.getClickStreamEventFragment();
    }

    /* renamed from: e */
    public static final DirectFeedbackValuesInput m232639e(List<TravellerSearchFeedback.ContextValue> list) {
        List listM123527n = C41063f.m123527n();
        List<TravellerSearchFeedback.ContextValue> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (TravellerSearchFeedback.ContextValue contextValue : list2) {
            arrayList.add(new GraphQLPairInput(contextValue.getKey(), contextValue.getValue()));
        }
        return new DirectFeedbackValuesInput(AbstractC46506w0.INSTANCE.m146517a(), arrayList, listM123527n);
    }

    /* renamed from: f */
    public static final DirectFeedbackValuesInput m232640f(TravellerSearchSummary.TravellerSearchFeedbackAction travellerSearchFeedbackAction) {
        List<TravellerSearchFeedback.ContextValue> listM135394b;
        TravellerSearchFeedback.DirectFeedbackCallToAction directFeedbackCallToAction = travellerSearchFeedbackAction.getTravellerSearchFeedback().getDirectFeedbackCallToAction();
        if (directFeedbackCallToAction == null || (listM135394b = directFeedbackCallToAction.m135394b()) == null) {
            return null;
        }
        return m232639e(listM135394b);
    }

    /* renamed from: g */
    public static final String m232641g(TravellerSearchSummary.TravellerSearchFeedbackAction travellerSearchFeedbackAction) {
        TravellerSearchFeedback.DirectFeedbackCallToAction directFeedbackCallToAction = travellerSearchFeedbackAction.getTravellerSearchFeedback().getDirectFeedbackCallToAction();
        if (directFeedbackCallToAction != null) {
            return directFeedbackCallToAction.getPromptId();
        }
        return null;
    }

    /* renamed from: h */
    public static final InlineLink m232642h(TravellerSearchSummary.TravellerSearchFeedbackAction travellerSearchFeedbackAction) {
        TravellerSearchFeedback.CallToAction callToAction;
        TravellerSearchFeedback.DirectFeedbackCallToAction directFeedbackCallToActionM232635a = m232635a(travellerSearchFeedbackAction);
        if (directFeedbackCallToActionM232635a == null || (callToAction = directFeedbackCallToActionM232635a.getCallToAction()) == null) {
            return null;
        }
        return callToAction.getInlineLink();
    }

    /* renamed from: i */
    public static final String m232643i(TravellerSearchSummary.TravellerSearchFeedbackAction travellerSearchFeedbackAction) {
        TravellerSearchFeedback.PostSubmitDisplay postSubmitDisplay;
        SubmitDisplay submitDisplay;
        TravellerSearchFeedback.DirectFeedbackCallToAction directFeedbackCallToActionM232635a = m232635a(travellerSearchFeedbackAction);
        String text = (directFeedbackCallToActionM232635a == null || (postSubmitDisplay = directFeedbackCallToActionM232635a.getPostSubmitDisplay()) == null || (submitDisplay = postSubmitDisplay.getSubmitDisplay()) == null) ? null : submitDisplay.getText();
        return text == null ? "" : text;
    }

    /* renamed from: j */
    public static final List<TravelerQAFeedbackRequestOptionModel> m232644j(List<TravellerSearchSummary.TravellerSearchFeedbackAction> list) {
        ArrayList arrayList = new ArrayList();
        for (TravellerSearchSummary.TravellerSearchFeedbackAction travellerSearchFeedbackAction : list) {
            String strM232641g = m232641g(travellerSearchFeedbackAction);
            if (strM232641g == null) {
                strM232641g = "";
            }
            arrayList.add(new TravelerQAFeedbackRequestOptionModel(m232642h(travellerSearchFeedbackAction), m232643i(travellerSearchFeedbackAction), strM232641g, m232640f(travellerSearchFeedbackAction), m232637c(travellerSearchFeedbackAction), m232638d(travellerSearchFeedbackAction)));
        }
        return arrayList;
    }

    /* renamed from: k */
    public static final TravellerSearchSummary.TravellerSearchFeedback m232645k(TravellerSearchQuery.Data data) {
        TravellerSearchSummary travellerSearchSummary;
        TravellerSearchQuery.Review reviewM232665i = C73787e.m232665i(data);
        if (reviewM232665i == null || (travellerSearchSummary = reviewM232665i.getTravellerSearchSummary()) == null) {
            return null;
        }
        return travellerSearchSummary.getTravellerSearchFeedback();
    }

    @NotNull
    /* renamed from: l */
    public static final TravelerQAFeedbackRequestModel m232646l(@NotNull TravellerSearchSummary.TravellerSearchFeedback travellerSearchFeedback) {
        List<TravelerQAFeedbackRequestOptionModel> listM123527n;
        Intrinsics.checkNotNullParameter(travellerSearchFeedback, "<this>");
        String title = travellerSearchFeedback.getTitle();
        if (title == null) {
            title = "";
        }
        List<TravellerSearchSummary.TravellerSearchFeedbackAction> listM135261b = travellerSearchFeedback.m135261b();
        if (listM135261b == null || (listM123527n = m232644j(listM135261b)) == null) {
            listM123527n = C41063f.m123527n();
        }
        return new TravelerQAFeedbackRequestModel(title, listM123527n);
    }
}
