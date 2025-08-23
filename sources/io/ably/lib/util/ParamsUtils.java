package io.ably.lib.util;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import io.ably.lib.types.ClientOptions;
import io.ably.lib.types.Param;

/* loaded from: classes11.dex */
public class ParamsUtils {
    public static Param[] enrichParams(Param[] paramArr, ClientOptions clientOptions) {
        if (clientOptions.pushFullWait) {
            paramArr = Param.push(paramArr, "fullWait", InterfaceC20301b.a.f69438p);
        }
        return clientOptions.addRequestIds ? Param.set(paramArr, Crypto.generateRandomRequestId()) : paramArr;
    }
}
