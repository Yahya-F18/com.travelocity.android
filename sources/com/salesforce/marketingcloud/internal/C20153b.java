package com.salesforce.marketingcloud.internal;

import com.salesforce.marketingcloud.messages.inbox.InboxMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.internal.b */
/* loaded from: classes11.dex */
public final class C20153b {

    /* renamed from: a */
    @NotNull
    public static final a f68777a = new a(null);

    /* renamed from: com.salesforce.marketingcloud.internal.b$a */
    public static final class a {
        private a() {
        }

        @JvmStatic
        /* renamed from: a */
        public final String m58057a(@NotNull InboxMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.getMessageHash();
        }

        @JvmStatic
        /* renamed from: b */
        public final String m58059b(@NotNull InboxMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.getRequestId();
        }

        @JvmStatic
        /* renamed from: c */
        public final void m58062c(@NotNull InboxMessage message, boolean z14) {
            Intrinsics.checkNotNullParameter(message, "message");
            message.m280256read(z14);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m58058a(@NotNull InboxMessage message, boolean z14) {
            Intrinsics.checkNotNullParameter(message, "message");
            message.m280238deleted(z14);
        }

        @JvmStatic
        /* renamed from: b */
        public final void m58060b(@NotNull InboxMessage message, boolean z14) {
            Intrinsics.checkNotNullParameter(message, "message");
            message.m280253dirty(z14);
        }

        @JvmStatic
        /* renamed from: c */
        public final int m58061c(@NotNull InboxMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.getViewCount();
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final String m58051a(@NotNull InboxMessage inboxMessage) {
        return f68777a.m58057a(inboxMessage);
    }

    @JvmStatic
    /* renamed from: b */
    public static final String m58053b(@NotNull InboxMessage inboxMessage) {
        return f68777a.m58059b(inboxMessage);
    }

    @JvmStatic
    /* renamed from: c */
    public static final void m58056c(@NotNull InboxMessage inboxMessage, boolean z14) {
        f68777a.m58062c(inboxMessage, z14);
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m58052a(@NotNull InboxMessage inboxMessage, boolean z14) {
        f68777a.m58058a(inboxMessage, z14);
    }

    @JvmStatic
    /* renamed from: b */
    public static final void m58054b(@NotNull InboxMessage inboxMessage, boolean z14) {
        f68777a.m58060b(inboxMessage, z14);
    }

    @JvmStatic
    /* renamed from: c */
    public static final int m58055c(@NotNull InboxMessage inboxMessage) {
        return f68777a.m58061c(inboxMessage);
    }
}
