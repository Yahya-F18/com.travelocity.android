package com.salesforce.marketingcloud.util;

import com.salesforce.marketingcloud.sfmcsdk.components.encryption.EncryptionManager;

/* renamed from: com.salesforce.marketingcloud.util.h */
/* loaded from: classes11.dex */
public final class C20352h implements Crypto {

    /* renamed from: a */
    private final EncryptionManager f69687a;

    public C20352h(EncryptionManager encryptionManager) {
        this.f69687a = encryptionManager;
    }

    @Override // com.salesforce.marketingcloud.util.Crypto
    public String decString(String str) {
        EncryptionManager encryptionManager;
        if (str == null || (encryptionManager = this.f69687a) == null) {
            return null;
        }
        return encryptionManager.decrypt(str);
    }

    @Override // com.salesforce.marketingcloud.util.Crypto
    public String encString(String str) {
        EncryptionManager encryptionManager;
        if (str == null || (encryptionManager = this.f69687a) == null) {
            return null;
        }
        return encryptionManager.encrypt(str);
    }
}
