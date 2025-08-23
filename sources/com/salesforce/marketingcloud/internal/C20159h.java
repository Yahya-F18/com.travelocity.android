package com.salesforce.marketingcloud.internal;

import com.salesforce.marketingcloud.messages.Message;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.internal.h */
/* loaded from: classes11.dex */
public final class C20159h {

    /* renamed from: a */
    @NotNull
    public static final a f68783a = new a(null);

    /* renamed from: com.salesforce.marketingcloud.internal.h$a */
    public static final class a {
        private a() {
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final NotificationMessage m58102a(@NotNull Message message, @NotNull Region region) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(region, "region");
            return NotificationMessage.INSTANCE.m58571a(message, region);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final NotificationMessage m58103a(@NotNull Map<String, String> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return NotificationMessage.INSTANCE.m58572a(data);
        }

        @JvmStatic
        /* renamed from: a */
        public final void m58104a(@NotNull NotificationMessage message, int i14) {
            Intrinsics.checkNotNullParameter(message, "message");
            message.setNotificationId$sdk_release(i14);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final NotificationMessage m58099a(@NotNull Message message, @NotNull Region region) {
        return f68783a.m58102a(message, region);
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final NotificationMessage m58100a(@NotNull Map<String, String> map) {
        return f68783a.m58103a(map);
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m58101a(@NotNull NotificationMessage notificationMessage, int i14) {
        f68783a.m58104a(notificationMessage, i14);
    }
}
