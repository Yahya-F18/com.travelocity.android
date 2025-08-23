package com.expedia.communications.util;

import android.content.Context;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.OptionalContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: OptionalContextInputSource.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/communications/util/OptionalContextInputProvider;", "Lcom/expedia/communications/util/OptionalContextInputSource;", "Lcom/expedia/communications/util/PushNotificationsEnableChecker;", "pushNotificationsEnableChecker", "Landroid/content/Context;", "context", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "bucketingUtil", "<init>", "(Lcom/expedia/communications/util/PushNotificationsEnableChecker;Landroid/content/Context;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;)V", "Lmd0/cj2;", "provideOptionalContextInput", "()Lmd0/cj2;", "Lcom/expedia/communications/util/PushNotificationsEnableChecker;", "Landroid/content/Context;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OptionalContextInputProvider implements OptionalContextInputSource {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final Context context;

    @NotNull
    private final PushNotificationsEnableChecker pushNotificationsEnableChecker;

    public OptionalContextInputProvider(@NotNull PushNotificationsEnableChecker pushNotificationsEnableChecker, @NotNull Context context, @NotNull CommunicationCenterBucketingUtil bucketingUtil) {
        Intrinsics.checkNotNullParameter(pushNotificationsEnableChecker, "pushNotificationsEnableChecker");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        this.pushNotificationsEnableChecker = pushNotificationsEnableChecker;
        this.context = context;
        this.bucketingUtil = bucketingUtil;
    }

    @Override // com.expedia.communications.util.OptionalContextInputSource
    @NotNull
    public OptionalContextInput provideOptionalContextInput() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new OptionalContextInput(null, companion.m146518b(Boolean.valueOf(UtilsExtensionsKt.isDarkModeOn(this.context))), companion.m146518b(Boolean.valueOf(this.bucketingUtil.shouldShowInboxTab())), companion.m146518b(Boolean.valueOf(this.pushNotificationsEnableChecker.arePushNotificationsEnabled())), null, 17, null);
    }
}
