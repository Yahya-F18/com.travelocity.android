package jm3;

import io.ably.lib.http.HttpConstants;
import java.util.Arrays;
import java.util.logging.Logger;

/* compiled from: HttpTransport.java */
/* renamed from: jm3.g */
/* loaded from: classes10.dex */
public abstract class AbstractC37324g {

    /* renamed from: a */
    public static final Logger f143336a = Logger.getLogger(AbstractC37324g.class.getName());

    /* renamed from: b */
    public static final String[] f143337b;

    static {
        String[] strArr = {HttpConstants.Methods.DELETE, "GET", "POST", "PUT"};
        f143337b = strArr;
        Arrays.sort(strArr);
    }

    /* renamed from: a */
    public final C37321d m111564a(InterfaceC37322e interfaceC37322e) {
        return new C37321d(this, interfaceC37322e);
    }
}
