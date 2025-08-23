package com.salesforce.marketingcloud.storage;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.messages.Message;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.List;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.i */
/* loaded from: classes11.dex */
public interface InterfaceC20336i {
    /* renamed from: a */
    int mo58862a(@NonNull String str);

    /* renamed from: a */
    int mo58863a(@NonNull String str, int i14);

    /* renamed from: a */
    Message mo58864a(@NonNull String str, @NonNull Crypto crypto);

    @NonNull
    /* renamed from: a */
    List<Message> mo58865a(@NonNull Crypto crypto);

    /* renamed from: a */
    void mo58866a(@NonNull Message message, @NonNull Crypto crypto) throws Exception;

    @NonNull
    /* renamed from: b */
    List<Message> mo58867b(@NonNull Crypto crypto);

    /* renamed from: e */
    int mo58868e(int i14);
}
