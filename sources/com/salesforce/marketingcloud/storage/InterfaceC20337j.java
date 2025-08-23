package com.salesforce.marketingcloud.storage;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.List;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.j */
/* loaded from: classes11.dex */
public interface InterfaceC20337j {
    /* renamed from: a */
    Region mo58878a(String str, @NonNull Crypto crypto);

    @NonNull
    /* renamed from: a */
    List<Region> mo58879a(int i14, Crypto crypto);

    /* renamed from: a */
    void mo58880a(@NonNull Region region, @NonNull Crypto crypto) throws Exception;

    /* renamed from: a */
    void mo58881a(@NonNull String str, boolean z14);

    @NonNull
    /* renamed from: c */
    List<String> mo58882c(@NonNull String str, int i14);

    @NonNull
    /* renamed from: d */
    List<String> mo58883d(int i14);

    /* renamed from: f */
    int mo58884f(int i14);

    /* renamed from: l */
    void mo58885l();

    /* renamed from: m */
    Region mo58886m(@NonNull Crypto crypto);
}
