package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.core.app.C3743m;
import com.activeandroid.util.Log;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.marketing.salesforce.SalesforceContentIntentBuilder;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.utils.LodgingContainerTNLKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.google.gson.C19427e;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.squareup.picasso.C20383s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: PriceAlertsNotificationStrategy.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001:\u000201B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u001a\u0010*\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/PriceAlertsNotificationStrategy;", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/NotificationStrategy;", "Lcom/expedia/bookings/marketing/salesforce/SalesforceContentIntentBuilder;", "contentIntentBuilder", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/BaseNotificationBuilderProvider;", "baseNotificationBuilderProvider", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/NotificationManagerWrapper;", "notificationManagerWrapper", "Lcom/squareup/picasso/s;", "picasso", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/marketing/salesforce/SalesforceContentIntentBuilder;Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/BaseNotificationBuilderProvider;Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/NotificationManagerWrapper;Lcom/squareup/picasso/s;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "customizationJson", "", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/PriceAlertsNotificationStrategy$PushNotificationAction;", "getPushActionsFromCustomPayload", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/salesforce/marketingcloud/notifications/NotificationMessage;", "notificationMessage", "", "canHandle", "(Lcom/salesforce/marketingcloud/notifications/NotificationMessage;)Z", "Landroid/content/Context;", "context", "Landroidx/core/app/m$e;", "getNotificationBuilder", "(Landroid/content/Context;Lcom/salesforce/marketingcloud/notifications/NotificationMessage;)Landroidx/core/app/m$e;", "actionId", "Landroid/app/PendingIntent;", "targetPendingIntent", "", "requestCode", "createActionPendingIntent", "(Landroid/content/Context;Ljava/lang/String;Landroid/app/PendingIntent;I)Landroid/app/PendingIntent;", "Lcom/expedia/bookings/marketing/salesforce/SalesforceContentIntentBuilder;", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/BaseNotificationBuilderProvider;", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/NotificationManagerWrapper;", "Lcom/squareup/picasso/s;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "category", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "customizationCustomKey", "getCustomizationCustomKey", "PushNotificationAction", "NotificationActionTrackingReceiver", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PriceAlertsNotificationStrategy implements NotificationStrategy {
    public static final int $stable = 8;

    @NotNull
    private final BaseNotificationBuilderProvider baseNotificationBuilderProvider;

    @NotNull
    private final String category;

    @NotNull
    private final SalesforceContentIntentBuilder contentIntentBuilder;

    @NotNull
    private final String customizationCustomKey;

    @NotNull
    private final NotificationManagerWrapper notificationManagerWrapper;

    @NotNull
    private final C20383s picasso;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: PriceAlertsNotificationStrategy.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/PriceAlertsNotificationStrategy$NotificationActionTrackingReceiver;", "Lcom/expedia/bookings/androidcommon/receiver/BaseReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", CancelUrlParams.intent, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Ltz2/v;", "tracking", "Ltz2/v;", "getTracking", "()Ltz2/v;", "setTracking", "(Ltz2/v;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class NotificationActionTrackingReceiver extends AbstractC11993x8097f1be {
        public static final int $stable = 8;
        public InterfaceC74590v tracking;

        @NotNull
        public final InterfaceC74590v getTracking() {
            InterfaceC74590v interfaceC74590v = this.tracking;
            if (interfaceC74590v != null) {
                return interfaceC74590v;
            }
            Intrinsics.m123828w("tracking");
            return null;
        }

        @Override // com.expedia.bookings.marketing.salesforce.notificationStrategies.AbstractC11993x8097f1be, com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) throws PendingIntent.CanceledException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            super.onReceive(context, intent);
            String stringExtra = intent.getStringExtra("ACTION_ID");
            PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("TARGET_PENDING_INTENT");
            if (Intrinsics.m123810e(stringExtra, PushNotificationAction.PRICE_TRACKING_ALERT_BOOK_ACTION.getId())) {
                InterfaceC74590v.a.m234672f(getTracking(), "App.PRICE_TRACKING_ALERT.PRICE_TRACKING_ALERT_BOOK_ACTION.Click", "lodgingalertpdp_pricealertpush_action_book.selected", "Click", null, 8, null);
            } else if (Intrinsics.m123810e(stringExtra, PushNotificationAction.PRICE_TRACKING_ALERT_TURN_OFF.getId())) {
                InterfaceC74590v.a.m234672f(getTracking(), "App.PRICE_TRACKING_ALERT.PRICE_TRACKING_ALERT_TURN_OFF.Click", "lodgingalertpdp_pricealertpush_action_turnoff.selected", "Click", null, 8, null);
            }
            if (pendingIntent != null) {
                try {
                    pendingIntent.send();
                } catch (PendingIntent.CanceledException e14) {
                    Log.m34671e(e14.getClass().getName(), e14);
                }
            }
        }

        public final void setTracking(@NotNull InterfaceC74590v interfaceC74590v) {
            Intrinsics.checkNotNullParameter(interfaceC74590v, "<set-?>");
            this.tracking = interfaceC74590v;
        }
    }

    public PriceAlertsNotificationStrategy(@NotNull SalesforceContentIntentBuilder contentIntentBuilder, @NotNull BaseNotificationBuilderProvider baseNotificationBuilderProvider, @NotNull NotificationManagerWrapper notificationManagerWrapper, @NotNull C20383s picasso, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(contentIntentBuilder, "contentIntentBuilder");
        Intrinsics.checkNotNullParameter(baseNotificationBuilderProvider, "baseNotificationBuilderProvider");
        Intrinsics.checkNotNullParameter(notificationManagerWrapper, "notificationManagerWrapper");
        Intrinsics.checkNotNullParameter(picasso, "picasso");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.contentIntentBuilder = contentIntentBuilder;
        this.baseNotificationBuilderProvider = baseNotificationBuilderProvider;
        this.notificationManagerWrapper = notificationManagerWrapper;
        this.picasso = picasso;
        this.tnLEvaluator = tnLEvaluator;
        this.category = "PRICE_TRACKING_ALERT";
        this.customizationCustomKey = "customization";
    }

    private final List<PushNotificationAction> getPushActionsFromCustomPayload(String customizationJson) {
        PushNotificationCustomization pushNotificationCustomization = (PushNotificationCustomization) new C19427e().m53906l(customizationJson, PushNotificationCustomization.class);
        ArrayList arrayList = null;
        List<PushAction> list = (List) new C19427e().m53907m(pushNotificationCustomization != null ? pushNotificationCustomization.getActions() : null, new PushActions().getType());
        if (list != null) {
            arrayList = new ArrayList();
            for (PushAction pushAction : list) {
                PushNotificationAction pushNotificationAction = PushNotificationAction.INSTANCE.getPushNotificationAction(pushAction.getActionId(), pushAction.getUrl());
                if (pushNotificationAction != null) {
                    arrayList.add(pushNotificationAction);
                }
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.marketing.salesforce.notificationStrategies.NotificationStrategy
    public boolean canHandle(@NotNull NotificationMessage notificationMessage) {
        Intrinsics.checkNotNullParameter(notificationMessage, "notificationMessage");
        Map<String, String> mapPayload = notificationMessage.payload();
        boolean zM123810e = Intrinsics.m123810e(mapPayload != null ? mapPayload.get("category") : null, this.category);
        String str = notificationMessage.customKeys().get(this.customizationCustomKey);
        List<PushNotificationAction> pushActionsFromCustomPayload = str != null ? getPushActionsFromCustomPayload(str) : null;
        if (LodgingContainerTNLKt.isPriceAlertsTnLEnabled(this.tnLEvaluator) && zM123810e) {
            return BoolExtensionsKt.orFalse(pushActionsFromCustomPayload != null ? Boolean.valueOf(pushActionsFromCustomPayload.isEmpty() ^ true) : null);
        }
        return false;
    }

    @NotNull
    public final PendingIntent createActionPendingIntent(@NotNull Context context, @NotNull String actionId, @NotNull PendingIntent targetPendingIntent, int requestCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(targetPendingIntent, "targetPendingIntent");
        Intent intent = new Intent(context, (Class<?>) NotificationActionTrackingReceiver.class);
        intent.putExtra("ACTION_ID", actionId);
        intent.putExtra("TARGET_PENDING_INTENT", targetPendingIntent);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, requestCode, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final String getCustomizationCustomKey() {
        return this.customizationCustomKey;
    }

    @Override // com.expedia.bookings.marketing.salesforce.notificationStrategies.NotificationStrategy
    @NotNull
    public C3743m.e getNotificationBuilder(@NotNull Context context, @NotNull NotificationMessage notificationMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationMessage, "notificationMessage");
        C3743m.e notificationBuilder = this.baseNotificationBuilderProvider.getNotificationBuilder(context, notificationMessage, false);
        if (notificationMessage.mediaUrl() != null) {
            try {
                Bitmap bitmapM59275e = this.picasso.m59242p(notificationMessage.mediaUrl()).m59275e();
                Intrinsics.checkNotNullExpressionValue(bitmapM59275e, "get(...)");
                notificationBuilder.m16324k(notificationMessage.mediaAltText());
                notificationBuilder.m16330q(bitmapM59275e);
                notificationBuilder.m16310A(new C3743m.b().m16299i(bitmapM59275e));
            } catch (Exception unused) {
                notificationBuilder.m16310A(new C3743m.c().m16306h(notificationMessage.subtitle()));
            }
        } else {
            notificationBuilder.m16310A(new C3743m.c().m16306h(notificationMessage.subtitle()));
        }
        String str = notificationMessage.customKeys().get(this.customizationCustomKey);
        List<PushNotificationAction> pushActionsFromCustomPayload = str != null ? getPushActionsFromCustomPayload(str) : null;
        if (pushActionsFromCustomPayload != null) {
            for (PushNotificationAction pushNotificationAction : pushActionsFromCustomPayload) {
                int iHashCode = pushNotificationAction.getId().hashCode();
                notificationBuilder.m16315a(pushNotificationAction.getIcon(), context.getString(pushNotificationAction.getStringResource()), this.notificationManagerWrapper.redirectIntentForAnalytics(context, createActionPendingIntent(context, pushNotificationAction.getId(), this.contentIntentBuilder.getNotificationPendingIntent(context, pushNotificationAction.getUrl(), null, iHashCode), iHashCode + 1), notificationMessage, true));
            }
        }
        return notificationBuilder;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PriceAlertsNotificationStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rj\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/PriceAlertsNotificationStrategy$PushNotificationAction;", "", "id", "", "stringResource", "", "url", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getStringResource", "()I", "getUrl", "setUrl", "(Ljava/lang/String;)V", "getIcon", "PRICE_TRACKING_ALERT_BOOK_ACTION", "PRICE_TRACKING_ALERT_TURN_OFF", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PushNotificationAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PushNotificationAction[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final PushNotificationAction PRICE_TRACKING_ALERT_BOOK_ACTION = new PushNotificationAction("PRICE_TRACKING_ALERT_BOOK_ACTION", 0, "PRICE_TRACKING_ALERT_BOOK_ACTION", C9869R.string.price_alerts_book_action, null, 0, 12, null);
        public static final PushNotificationAction PRICE_TRACKING_ALERT_TURN_OFF = new PushNotificationAction("PRICE_TRACKING_ALERT_TURN_OFF", 1, "PRICE_TRACKING_ALERT_TURN_OFF", C9869R.string.price_alerts_turn_off_action, null, 0, 12, null);
        private final int icon;

        @NotNull
        private final String id;
        private final int stringResource;
        private String url;

        /* compiled from: PriceAlertsNotificationStrategy.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/PriceAlertsNotificationStrategy$PushNotificationAction$Companion;", "", "<init>", "()V", "getPushNotificationAction", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/PriceAlertsNotificationStrategy$PushNotificationAction;", "actionId", "", "url", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ PushNotificationAction getPushNotificationAction$default(Companion companion, String str, String str2, int i14, Object obj) {
                if ((i14 & 2) != 0) {
                    str2 = null;
                }
                return companion.getPushNotificationAction(str, str2);
            }

            public final PushNotificationAction getPushNotificationAction(@NotNull String actionId, String url) {
                PushNotificationAction next;
                Intrinsics.checkNotNullParameter(actionId, "actionId");
                Iterator<PushNotificationAction> it = PushNotificationAction.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.m123810e(next.getId(), actionId)) {
                        break;
                    }
                }
                PushNotificationAction pushNotificationAction = next;
                if (pushNotificationAction != null) {
                    pushNotificationAction.setUrl(url);
                }
                return pushNotificationAction;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ PushNotificationAction[] $values() {
            return new PushNotificationAction[]{PRICE_TRACKING_ALERT_BOOK_ACTION, PRICE_TRACKING_ALERT_TURN_OFF};
        }

        static {
            PushNotificationAction[] pushNotificationActionArr$values = $values();
            $VALUES = pushNotificationActionArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(pushNotificationActionArr$values);
            INSTANCE = new Companion(null);
        }

        private PushNotificationAction(String str, int i14, String str2, int i15, String str3, int i16) {
            this.id = str2;
            this.stringResource = i15;
            this.url = str3;
            this.icon = i16;
        }

        @NotNull
        public static EnumEntries<PushNotificationAction> getEntries() {
            return $ENTRIES;
        }

        public static PushNotificationAction valueOf(String str) {
            return (PushNotificationAction) Enum.valueOf(PushNotificationAction.class, str);
        }

        public static PushNotificationAction[] values() {
            return (PushNotificationAction[]) $VALUES.clone();
        }

        public final int getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final int getStringResource() {
            return this.stringResource;
        }

        public final String getUrl() {
            return this.url;
        }

        public final void setUrl(String str) {
            this.url = str;
        }

        public /* synthetic */ PushNotificationAction(String str, int i14, String str2, int i15, String str3, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i14, str2, i15, (i17 & 4) != 0 ? null : str3, (i17 & 8) != 0 ? C9869R.drawable.ic_transparent : i16);
        }
    }
}
