package com.expedia.wallet.p149di;

import com.expedia.wallet.domain.utils.Base64Encoder;
import com.expedia.wallet.utils.Base64Utils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UtilsModule.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/wallet/di/UtilsModule;", "", "<init>", "()V", "provideBase64Encoder", "Lcom/expedia/wallet/domain/utils/Base64Encoder;", "provideBase64Encoder$wallet_release", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UtilsModule {

    @NotNull
    public static final UtilsModule INSTANCE = new UtilsModule();

    private UtilsModule() {
    }

    @NotNull
    public final Base64Encoder provideBase64Encoder$wallet_release() {
        return new Base64Utils();
    }
}
