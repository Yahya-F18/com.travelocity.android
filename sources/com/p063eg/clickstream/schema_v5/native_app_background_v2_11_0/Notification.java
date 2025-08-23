package com.p063eg.clickstream.schema_v5.native_app_background_v2_11_0;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Notification.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0015"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification;", "", "notificationsPermissionBool", "", "<init>", "(Ljava/lang/Boolean;)V", "getNotificationsPermissionBool", "()Ljava/lang/Boolean;", "setNotificationsPermissionBool", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification;", "equals", "other", "hashCode", "", "toString", "", "Builder", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Notification {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("notifications_permission_bool")
    private Boolean notificationsPermissionBool;

    /* compiled from: Notification.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\n"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification$Builder;", "", "<init>", "()V", "notificationsPermissionBool", "", "Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification$Builder;", "build", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        private Boolean notificationsPermissionBool;

        @NotNull
        public final Notification build() {
            return new Notification(this.notificationsPermissionBool);
        }

        @NotNull
        public final Builder notificationsPermissionBool(Boolean notificationsPermissionBool) {
            this.notificationsPermissionBool = notificationsPermissionBool;
            return this;
        }
    }

    /* compiled from: Notification.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification$Builder;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Notification() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @JvmStatic
    @NotNull
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public static /* synthetic */ Notification copy$default(Notification notification, Boolean bool, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = notification.notificationsPermissionBool;
        }
        return notification.copy(bool);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getNotificationsPermissionBool() {
        return this.notificationsPermissionBool;
    }

    @NotNull
    public final Notification copy(Boolean notificationsPermissionBool) {
        return new Notification(notificationsPermissionBool);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Notification) && Intrinsics.m123810e(this.notificationsPermissionBool, ((Notification) other).notificationsPermissionBool);
    }

    public final Boolean getNotificationsPermissionBool() {
        return this.notificationsPermissionBool;
    }

    public int hashCode() {
        Boolean bool = this.notificationsPermissionBool;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final void setNotificationsPermissionBool(Boolean bool) {
        this.notificationsPermissionBool = bool;
    }

    @NotNull
    public String toString() {
        return "Notification(notificationsPermissionBool=" + this.notificationsPermissionBool + ")";
    }

    public Notification(Boolean bool) {
        this.notificationsPermissionBool = bool;
    }

    public /* synthetic */ Notification(Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bool);
    }
}
