package com.salesforce.marketingcloud.storage;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.events.C20130h;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* renamed from: com.salesforce.marketingcloud.storage.m */
/* loaded from: classes11.dex */
public interface InterfaceC20340m {
    /* renamed from: a */
    void mo58908a(@NonNull C20130h c20130h) throws Exception;

    /* renamed from: b */
    int mo58909b(@NonNull C20130h c20130h);

    /* renamed from: b */
    int mo58910b(@NonNull Collection<String> collection);

    /* renamed from: b */
    C20130h mo58911b(@NonNull String str);

    @NonNull
    /* renamed from: g */
    List<C20130h> mo58912g(@NonNull String str);

    /* renamed from: k */
    void mo58913k();

    @NonNull
    /* renamed from: m */
    JSONArray mo58914m();
}
