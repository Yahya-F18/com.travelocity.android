package com.salesforce.marketingcloud.storage;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.messages.inbox.InboxMessage;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.Date;
import java.util.List;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.f */
/* loaded from: classes11.dex */
public interface InterfaceC20333f {

    /* renamed from: com.salesforce.marketingcloud.storage.f$a */
    public enum a {
        UNREAD,
        READ,
        DELETED,
        NOT_DELETED
    }

    /* renamed from: com.salesforce.marketingcloud.storage.f$b */
    public static class b {

        /* renamed from: a */
        @NonNull
        public final String f69595a;

        /* renamed from: b */
        public final String f69596b;

        /* renamed from: c */
        public final Date f69597c;

        /* renamed from: d */
        public final boolean f69598d;

        /* renamed from: e */
        public final boolean f69599e;

        /* renamed from: f */
        public final boolean f69600f;

        public b(@NonNull String str, String str2, Date date, boolean z14, boolean z15, boolean z16) {
            this.f69595a = str;
            this.f69596b = str2;
            this.f69597c = date;
            this.f69598d = z14;
            this.f69599e = z15;
            this.f69600f = z16;
        }
    }

    /* renamed from: a */
    int mo58833a(@NonNull a aVar);

    /* renamed from: a */
    int mo58834a(@NonNull List<String> list);

    /* renamed from: a */
    InboxMessage mo58835a(@NonNull String str, @NonNull Crypto crypto);

    @NonNull
    /* renamed from: a */
    List<InboxMessage> mo58836a(@NonNull Crypto crypto, a aVar);

    /* renamed from: a */
    void mo58837a(@NonNull InboxMessage inboxMessage, @NonNull Crypto crypto);

    /* renamed from: b */
    void mo58838b();

    /* renamed from: b */
    void mo58839b(@NonNull String[] strArr);

    /* renamed from: c */
    void mo58840c(@NonNull String str);

    /* renamed from: d */
    void mo58841d(@NonNull String str);

    /* renamed from: e */
    boolean mo58842e(@NonNull String str);

    /* renamed from: f */
    b mo58843f(@NonNull String str);

    /* renamed from: h */
    int mo58844h();

    @NonNull
    /* renamed from: i */
    List<b> mo58845i();

    /* renamed from: j */
    void mo58846j();

    /* renamed from: n */
    List<InboxMessage> mo58847n(@NonNull Crypto crypto);
}
