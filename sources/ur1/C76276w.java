package ur1;

import a03.C0083j;
import as1.AnalyticsUiState;
import bk0.ViewMetadata;
import java.util.Iterator;
import jg1.CommunicationCenterDeleteNotificationMutation;
import jg1.CommunicationCenterUpdateNotificationsStateMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63013v;
import qs1.AbstractC63015x;
import qs1.EnumC63016y;
import qs1.NotificationMenuItemModel;
import tr1.C74043a;
import uz2.AbstractC76863d;

/* compiled from: NotificationUtil.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001aM\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001aG\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a1\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001aE\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001aM\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lqs1/x;", "card", "Ltr1/a;", "tracking", "La03/j;", "mutationViewModel", "Lmd0/u40;", "context", "Lbk0/d;", "viewMetaData", "Lkotlin/Function1;", "Lqs1/y;", "", "onSuccess", "h", "(Lqs1/x;Ltr1/a;La03/j;Lmd0/u40;Lbk0/d;Lkotlin/jvm/functions/Function1;)V", "", "cardId", "reverseState", "g", "(Ljava/lang/String;Lqs1/y;La03/j;Lmd0/u40;Lbk0/d;)V", "Lkotlin/Function0;", "updateNotificationList", "e", "(Lqs1/x;Ltr1/a;La03/j;Lmd0/u40;Lbk0/d;Lkotlin/jvm/functions/Function0;)V", "d", "(Ljava/lang/String;La03/j;Lmd0/u40;Lbk0/d;)V", "l", "(Lqs1/x;La03/j;Lmd0/u40;Lbk0/d;Lkotlin/jvm/functions/Function1;)V", "j", "(Ljava/lang/String;La03/j;Lmd0/u40;Lqs1/y;Lbk0/d;Lkotlin/jvm/functions/Function1;)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ur1.w */
/* loaded from: classes18.dex */
public final class C76276w {
    /* renamed from: d */
    public static final void m238958d(String str, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata) {
        C0083j.m232r3(c0083j, new CommunicationCenterDeleteNotificationMutation(contextInput, str), null, viewMetadata, new Function1() { // from class: ur1.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C76276w.m238960f((AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: e */
    public static final void m238959e(@NotNull AbstractC63015x card, @NotNull C74043a tracking, @NotNull C0083j mutationViewModel, @NotNull ContextInput context, ViewMetadata viewMetadata, @NotNull Function0<Unit> updateNotificationList) {
        Object next;
        AnalyticsUiState clickAnalytics;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(mutationViewModel, "mutationViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updateNotificationList, "updateNotificationList");
        Iterator<T> it = card.getMenu().m196137c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((NotificationMenuItemModel) next).getType() instanceof AbstractC63013v.a) {
                    break;
                }
            }
        }
        NotificationMenuItemModel notificationMenuItemModel = (NotificationMenuItemModel) next;
        if (notificationMenuItemModel != null && (clickAnalytics = notificationMenuItemModel.getClickAnalytics()) != null) {
            tracking.m233478n(clickAnalytics);
        }
        m238958d(card.getCardId(), mutationViewModel, context, viewMetadata);
        updateNotificationList.invoke();
    }

    /* renamed from: f */
    public static final Unit m238960f(AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m238961g(String str, EnumC63016y enumC63016y, C0083j c0083j, ContextInput contextInput, ViewMetadata viewMetadata) {
        C0083j.m232r3(c0083j, new CommunicationCenterUpdateNotificationsStateMutation(contextInput, C41062e.m123518e(str), enumC63016y.m196155i()), null, viewMetadata, new Function1() { // from class: ur1.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C76276w.m238963i((AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: h */
    public static final void m238962h(@NotNull AbstractC63015x card, @NotNull C74043a tracking, @NotNull C0083j mutationViewModel, @NotNull ContextInput context, ViewMetadata viewMetadata, @NotNull Function1<? super EnumC63016y, Unit> onSuccess) {
        Object next;
        AnalyticsUiState clickAnalytics;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(mutationViewModel, "mutationViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        EnumC63016y enumC63016yM196154b = card.getState().m196154b();
        Iterator<T> it = card.getMenu().m196137c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            NotificationMenuItemModel notificationMenuItemModel = (NotificationMenuItemModel) next;
            if (enumC63016yM196154b == EnumC63016y.f251421d ? notificationMenuItemModel.getType() instanceof AbstractC63013v.b : notificationMenuItemModel.getType() instanceof AbstractC63013v.c) {
                break;
            }
        }
        NotificationMenuItemModel notificationMenuItemModel2 = (NotificationMenuItemModel) next;
        if (notificationMenuItemModel2 != null && (clickAnalytics = notificationMenuItemModel2.getClickAnalytics()) != null) {
            tracking.m233478n(clickAnalytics);
        }
        m238961g(card.getCardId(), enumC63016yM196154b, mutationViewModel, context, viewMetadata);
        onSuccess.invoke(enumC63016yM196154b);
    }

    /* renamed from: i */
    public static final Unit m238963i(AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m238964j(String str, C0083j c0083j, ContextInput contextInput, EnumC63016y enumC63016y, ViewMetadata viewMetadata, Function1<? super EnumC63016y, Unit> function1) {
        C0083j.m232r3(c0083j, new CommunicationCenterUpdateNotificationsStateMutation(contextInput, C41062e.m123518e(str), enumC63016y.m196155i()), null, viewMetadata, new Function1() { // from class: ur1.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C76276w.m238965k((AbstractC76863d) obj);
            }
        }, 2, null);
        function1.invoke(enumC63016y);
    }

    /* renamed from: k */
    public static final Unit m238965k(AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m238966l(@NotNull AbstractC63015x card, @NotNull C0083j mutationViewModel, @NotNull ContextInput context, ViewMetadata viewMetadata, @NotNull Function1<? super EnumC63016y, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(mutationViewModel, "mutationViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (card.getState() != EnumC63016y.f251421d) {
            m238964j(card.getCardId(), mutationViewModel, context, card.getState().m196154b(), viewMetadata, onSuccess);
        }
    }
}
