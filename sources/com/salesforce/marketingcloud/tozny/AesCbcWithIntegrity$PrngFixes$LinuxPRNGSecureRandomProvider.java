package com.salesforce.marketingcloud.tozny;

import java.security.Provider;

/* loaded from: classes11.dex */
class AesCbcWithIntegrity$PrngFixes$LinuxPRNGSecureRandomProvider extends Provider {
    public AesCbcWithIntegrity$PrngFixes$LinuxPRNGSecureRandomProvider() {
        super("LinuxPRNG", 1.0d, "A Linux-specific random number provider that uses /dev/urandom");
        put("SecureRandom.SHA1PRNG", AesCbcWithIntegrity$PrngFixes$LinuxPRNGSecureRandom.class.getName());
        put("SecureRandom.SHA1PRNG ImplementedIn", "Software");
    }
}
