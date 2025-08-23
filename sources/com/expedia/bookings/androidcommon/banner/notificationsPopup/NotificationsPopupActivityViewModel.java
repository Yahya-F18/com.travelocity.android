package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import om.CustomerNotification;
import om.CustomerNotificationPhrase;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: NotificationsPopupActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012,\u0010\b\u001a(\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R:\u0010\b\u001a(\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivityViewModel;", "Landroidx/lifecycle/d1;", "Lom/a;", "notificationParts", "Lkotlin/Function5;", "", "Lom/r$a;", "Lcom/expedia/bookings/androidcommon/banner/travelAlerts/TravelAlertViewModel;", "travelAlertViewModelFactory", "<init>", "(Lom/a;Lkotlin/jvm/functions/Function5;)V", "Lom/a$a;", "body", "getTravelAlertViewModel", "(Lom/a$a;)Lcom/expedia/bookings/androidcommon/banner/travelAlerts/TravelAlertViewModel;", "", "bind", "()V", "onCleared", "Lom/a;", "Lkotlin/jvm/functions/Function5;", "Lvt3/b;", "travelAlertViewModelSubject", "Lvt3/b;", "getTravelAlertViewModelSubject", "()Lvt3/b;", "addDividerSubject", "getAddDividerSubject", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class NotificationsPopupActivityViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> addDividerSubject;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final CustomerNotification notificationParts;

    @NotNull
    private final Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel> travelAlertViewModelFactory;

    @NotNull
    private final C78332b<TravelAlertViewModel> travelAlertViewModelSubject;

    public NotificationsPopupActivityViewModel(@NotNull CustomerNotification notificationParts, @NotNull Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel> travelAlertViewModelFactory) {
        Intrinsics.checkNotNullParameter(notificationParts, "notificationParts");
        Intrinsics.checkNotNullParameter(travelAlertViewModelFactory, "travelAlertViewModelFactory");
        this.notificationParts = notificationParts;
        this.travelAlertViewModelFactory = travelAlertViewModelFactory;
        C78332b<TravelAlertViewModel> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.travelAlertViewModelSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.addDividerSubject = c78332bM246056c2;
        this.compositeDisposable = new C83961b();
    }

    private final TravelAlertViewModel getTravelAlertViewModel(CustomerNotification.Body body) {
        CustomerNotificationPhrase.OnCustomerNotificationPhraseLinkNode onCustomerNotificationPhraseLinkNode;
        CustomerNotificationPhrase.Action action;
        int i14 = 0;
        String text = "";
        String text2 = text;
        String str = text2;
        String str2 = str;
        CustomerNotificationPhrase.Action action2 = null;
        for (Object obj : body.getCustomerNotificationPhrase().m181225b()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            CustomerNotificationPhrase.Item item = (CustomerNotificationPhrase.Item) obj;
            if (i14 == 0) {
                text = item.getText();
            } else if (i14 == 1) {
                text2 = item.getText();
            } else if (i14 == 2 && (onCustomerNotificationPhraseLinkNode = item.getOnCustomerNotificationPhraseLinkNode()) != null) {
                String text3 = item.getText();
                String url = onCustomerNotificationPhraseLinkNode.getUrl();
                if (url != null) {
                    str2 = url;
                }
                List<CustomerNotificationPhrase.Action> listM181232a = onCustomerNotificationPhraseLinkNode.m181232a();
                if (listM181232a != null && (action = (CustomerNotificationPhrase.Action) CollectionsKt.firstOrNull(listM181232a)) != null) {
                    action2 = action;
                }
                str = text3;
            }
            i14 = i15;
        }
        return this.travelAlertViewModelFactory.invoke(text, text2, str, str2, action2);
    }

    public final void bind() {
        List<CustomerNotification.Body> listM181154a = this.notificationParts.m181154a();
        if (listM181154a != null) {
            int i14 = 0;
            for (Object obj : listM181154a) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                this.travelAlertViewModelSubject.onNext(getTravelAlertViewModel((CustomerNotification.Body) obj));
                if (i14 < listM181154a.size() - 1) {
                    this.addDividerSubject.onNext(Unit.f159932a);
                }
                i14 = i15;
            }
        }
    }

    @NotNull
    public final C78332b<Unit> getAddDividerSubject() {
        return this.addDividerSubject;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78332b<TravelAlertViewModel> getTravelAlertViewModelSubject() {
        return this.travelAlertViewModelSubject;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
    }
}
