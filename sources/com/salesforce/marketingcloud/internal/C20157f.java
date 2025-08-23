package com.salesforce.marketingcloud.internal;

import com.salesforce.marketingcloud.messages.Message;
import java.util.Date;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.internal.f */
/* loaded from: classes11.dex */
public final class C20157f {

    /* renamed from: a */
    @NotNull
    public static final a f68781a = new a(null);

    /* renamed from: com.salesforce.marketingcloud.internal.f$a */
    public static final class a {
        private a() {
        }

        @JvmStatic
        /* renamed from: a */
        public final Date m58089a(@NotNull Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.getLastShownDate();
        }

        @JvmStatic
        /* renamed from: b */
        public final Date m58092b(@NotNull Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.getNextAllowedShow();
        }

        @JvmStatic
        /* renamed from: c */
        public final int m58095c(@NotNull Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.getNotificationId();
        }

        @JvmStatic
        /* renamed from: d */
        public final int m58097d(@NotNull Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.getPeriodShowCount();
        }

        @JvmStatic
        /* renamed from: e */
        public final int m58098e(@NotNull Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.getShowCount();
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m58091a(@NotNull Message message, Date date) {
            Intrinsics.checkNotNullParameter(message, "message");
            message.m280161lastShownDate(date);
        }

        @JvmStatic
        /* renamed from: b */
        public final void m58094b(@NotNull Message message, Date date) {
            Intrinsics.checkNotNullParameter(message, "message");
            message.m280163nextAllowedShow(date);
        }

        @JvmStatic
        /* renamed from: c */
        public final void m58096c(@NotNull Message message, int i14) {
            Intrinsics.checkNotNullParameter(message, "message");
            message.m280169showCount(i14);
        }

        @JvmStatic
        /* renamed from: a */
        public final void m58090a(@NotNull Message message, int i14) {
            Intrinsics.checkNotNullParameter(message, "message");
            message.m280165notificationId(i14);
        }

        @JvmStatic
        /* renamed from: b */
        public final void m58093b(@NotNull Message message, int i14) {
            Intrinsics.checkNotNullParameter(message, "message");
            message.m280167periodShowCount(i14);
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final Date m58079a(@NotNull Message message) {
        return f68781a.m58089a(message);
    }

    @JvmStatic
    /* renamed from: b */
    public static final Date m58082b(@NotNull Message message) {
        return f68781a.m58092b(message);
    }

    @JvmStatic
    /* renamed from: c */
    public static final int m58085c(@NotNull Message message) {
        return f68781a.m58095c(message);
    }

    @JvmStatic
    /* renamed from: d */
    public static final int m58087d(@NotNull Message message) {
        return f68781a.m58097d(message);
    }

    @JvmStatic
    /* renamed from: e */
    public static final int m58088e(@NotNull Message message) {
        return f68781a.m58098e(message);
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m58081a(@NotNull Message message, Date date) {
        f68781a.m58091a(message, date);
    }

    @JvmStatic
    /* renamed from: b */
    public static final void m58084b(@NotNull Message message, Date date) {
        f68781a.m58094b(message, date);
    }

    @JvmStatic
    /* renamed from: c */
    public static final void m58086c(@NotNull Message message, int i14) {
        f68781a.m58096c(message, i14);
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m58080a(@NotNull Message message, int i14) {
        f68781a.m58090a(message, i14);
    }

    @JvmStatic
    /* renamed from: b */
    public static final void m58083b(@NotNull Message message, int i14) {
        f68781a.m58093b(message, i14);
    }
}
