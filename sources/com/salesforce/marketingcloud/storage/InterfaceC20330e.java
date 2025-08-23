package com.salesforce.marketingcloud.storage;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import com.salesforce.marketingcloud.util.Crypto;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* renamed from: com.salesforce.marketingcloud.storage.e */
/* loaded from: classes11.dex */
public interface InterfaceC20330e {

    /* renamed from: a */
    public static final int f69588a = 1;

    /* renamed from: b */
    public static final int f69589b = 2;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.salesforce.marketingcloud.storage.e$a */
    public @interface a {
    }

    /* renamed from: a */
    int mo58817a(@NonNull InAppMessage inAppMessage, @NonNull Crypto crypto) throws Exception;

    /* renamed from: a */
    int mo58818a(@NonNull Collection<String> collection);

    /* renamed from: a */
    InAppMessage mo58819a(@NonNull String str, @NonNull Crypto crypto);

    /* renamed from: a */
    InAppMessage mo58820a(@NonNull Collection<String> collection, @NonNull Crypto crypto);

    /* renamed from: a */
    void mo58821a(@NonNull InAppMessage inAppMessage);

    /* renamed from: b */
    void mo58822b(@NonNull String str, int i14);

    @NonNull
    /* renamed from: d */
    JSONArray mo58823d(@NonNull Crypto crypto);

    @NonNull
    /* renamed from: e */
    List<String> mo58824e(@NonNull Crypto crypto);
}
