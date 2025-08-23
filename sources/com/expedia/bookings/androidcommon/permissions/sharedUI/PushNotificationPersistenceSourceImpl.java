package com.expedia.bookings.androidcommon.permissions.sharedUI;

import com.expedia.bookings.androidcommon.communicationCenter.PushNotificationPermissionState;
import com.expedia.bookings.androidcommon.communicationCenter.PushPromptTriggerLocation;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.utils.DateTimeSource;
import java.time.Duration;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;

/* compiled from: PushNotificationPersistenceSource.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSourceImpl;", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/expedia/bookings/utils/DateTimeSource;)V", "Lsz2/a$a;", "source", "Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation;", "convertPushSourceToPushPromptTriggerLocation", "(Lsz2/a$a;)Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation;", "", "shouldShowBanner", "()Z", "", "onDismissPushOptIn", "()V", "setPushPromptSource", "(Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation;)V", "(Lsz2/a$a;)V", "getPushPromptSource", "()Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation;", "clearPushPromptSource", "getPushNotificationsPermissionAskedBefore", "value", "setPushNotificationsPermissionAskedBefore", "(Z)V", "Lcom/expedia/bookings/androidcommon/communicationCenter/PushNotificationPermissionState;", "getPushNotificationPermissionState", "()Lcom/expedia/bookings/androidcommon/communicationCenter/PushNotificationPermissionState;", "state", "setPushNotificationPermissionState", "(Lcom/expedia/bookings/androidcommon/communicationCenter/PushNotificationPermissionState;)V", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "getPersistenceProvider", "()Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lcom/expedia/bookings/utils/DateTimeSource;", "getDateTimeSource", "()Lcom/expedia/bookings/utils/DateTimeSource;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PushNotificationPersistenceSourceImpl implements PushNotificationPersistenceSource {

    @NotNull
    public static final String PUSH_NOT_PERMISSION_ASKED_BEFORE = "PUSH_NOT_PERMISSION_ASKED_BEFORE";

    @NotNull
    public static final String PUSH_NOT_PERMISSION_STATE = "PUSH_NOT_PERMISSION_STATE";

    @NotNull
    public static final String PUSH_OPT_IN = "NOTIFICATION_CENTER_PUSH_OPT_IN_EPOCH";
    public static final int PUSH_OPT_IN_TTL = 90;

    @NotNull
    public static final String PUSH_PROMPT_SOURCE = "NOTIFICATION_CENTER_PUSH_PROMPT_SOURCE";

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final PersistenceProvider persistenceProvider;
    public static final int $stable = 8;

    /* compiled from: PushNotificationPersistenceSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InterfaceC71247a.a.values().length];
            try {
                iArr[InterfaceC71247a.a.f285451d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC71247a.a.f285452e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC71247a.a.f285453f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PushNotificationPersistenceSourceImpl(@NotNull PersistenceProvider persistenceProvider, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.persistenceProvider = persistenceProvider;
        this.dateTimeSource = dateTimeSource;
    }

    private final PushPromptTriggerLocation convertPushSourceToPushPromptTriggerLocation(InterfaceC71247a.a source) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? PushPromptTriggerLocation.UNKNOWN : PushPromptTriggerLocation.COMMUNICATION_CENTER_POPULATED_STATE_BANNER : PushPromptTriggerLocation.MESSAGES_TAB_EMPTY_STATE : PushPromptTriggerLocation.COMMUNICATION_CENTER_EMPTY_STATE;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    public void clearPushPromptSource() {
        this.persistenceProvider.putString(PUSH_PROMPT_SOURCE, "");
    }

    @NotNull
    public final DateTimeSource getDateTimeSource() {
        return this.dateTimeSource;
    }

    @NotNull
    public final PersistenceProvider getPersistenceProvider() {
        return this.persistenceProvider;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    @NotNull
    public PushNotificationPermissionState getPushNotificationPermissionState() {
        return PushNotificationPermissionState.INSTANCE.getStateFrom(PersistenceProvider.DefaultImpls.getString$default(this.persistenceProvider, PUSH_NOT_PERMISSION_STATE, null, 2, null));
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    public boolean getPushNotificationsPermissionAskedBefore() {
        return this.persistenceProvider.getBoolean(PUSH_NOT_PERMISSION_ASKED_BEFORE, false);
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    @NotNull
    public PushPromptTriggerLocation getPushPromptSource() {
        return PushPromptTriggerLocation.INSTANCE.getTriggerFrom(PersistenceProvider.DefaultImpls.getString$default(this.persistenceProvider, PUSH_PROMPT_SOURCE, null, 2, null));
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    public void onDismissPushOptIn() {
        this.persistenceProvider.putLong(PUSH_OPT_IN, this.dateTimeSource.instant().getEpochSecond());
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    public void setPushNotificationPermissionState(@NotNull PushNotificationPermissionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.persistenceProvider.putString(PUSH_NOT_PERMISSION_STATE, state.name());
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    public void setPushNotificationsPermissionAskedBefore(boolean value) {
        this.persistenceProvider.putBoolean(PUSH_NOT_PERMISSION_ASKED_BEFORE, value);
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    public void setPushPromptSource(@NotNull PushPromptTriggerLocation source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.persistenceProvider.putString(PUSH_PROMPT_SOURCE, source.name());
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    public boolean shouldShowBanner() {
        return Duration.between(Instant.ofEpochSecond(this.persistenceProvider.getLong(PUSH_OPT_IN, 0L)), this.dateTimeSource.instant()).toDays() > 90;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource
    public void setPushPromptSource(@NotNull InterfaceC71247a.a source) {
        Intrinsics.checkNotNullParameter(source, "source");
        setPushPromptSource(convertPushSourceToPushPromptTriggerLocation(source));
    }
}
