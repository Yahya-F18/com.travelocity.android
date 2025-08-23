package com.salesforce.marketingcloud.internal;

import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.internal.a */
/* loaded from: classes11.dex */
public final class C20152a {

    /* renamed from: a */
    @NotNull
    public static final a f68776a = new a(null);

    /* renamed from: com.salesforce.marketingcloud.internal.a$a */
    public static final class a {
        private a() {
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final String m58049a(@NotNull InAppMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.getActivityInstanceId();
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final JSONObject m58050b(@NotNull InAppMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return message.m280211toJson();
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final InAppMessage.CloseButton m58048a() {
            return InAppMessage.CloseButton.INSTANCE.m58419a();
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final String m58046a(@NotNull InAppMessage inAppMessage) {
        return f68776a.m58049a(inAppMessage);
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final JSONObject m58047b(@NotNull InAppMessage inAppMessage) {
        return f68776a.m58050b(inAppMessage);
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final InAppMessage.CloseButton m58045a() {
        return f68776a.m58048a();
    }
}
