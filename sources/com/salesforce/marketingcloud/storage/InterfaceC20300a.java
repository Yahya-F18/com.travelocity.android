package com.salesforce.marketingcloud.storage;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.List;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.a */
/* loaded from: classes11.dex */
public interface InterfaceC20300a {
    /* renamed from: a */
    int mo58717a();

    /* renamed from: a */
    int mo58718a(int i14);

    /* renamed from: a */
    int mo58719a(String[] strArr);

    /* renamed from: a */
    void mo58720a(C20075b c20075b, @NonNull Crypto crypto) throws Exception;

    /* renamed from: b */
    int mo58721b(int i14);

    /* renamed from: b */
    int mo58722b(C20075b c20075b, @NonNull Crypto crypto) throws Exception;

    @NonNull
    /* renamed from: b */
    List<C20075b> mo58723b(@NonNull Region region, @NonNull Crypto crypto);

    @NonNull
    /* renamed from: c */
    List<C20075b> mo58724c(@NonNull Crypto crypto);

    /* renamed from: c */
    boolean mo58725c(int i14);

    /* renamed from: d */
    int mo58726d();

    /* renamed from: e */
    int mo58727e();

    /* renamed from: g */
    int mo58728g(int i14);

    @NonNull
    /* renamed from: g */
    List<C20075b> mo58729g(@NonNull Crypto crypto);

    @NonNull
    /* renamed from: h */
    List<C20075b> mo58730h(@NonNull Crypto crypto);

    @NonNull
    /* renamed from: i */
    List<C20075b> mo58731i(@NonNull Crypto crypto);

    @NonNull
    /* renamed from: o */
    List<C20075b> mo58732o(@NonNull Crypto crypto);
}
