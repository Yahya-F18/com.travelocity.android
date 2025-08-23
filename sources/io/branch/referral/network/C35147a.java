package io.branch.referral.network;

import androidx.annotation.NonNull;
import io.branch.referral.C35121b0;
import io.branch.referral.C35122c;
import io.branch.referral.C35134i;
import io.branch.referral.network.BranchRemoteInterface;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* compiled from: BranchRemoteInterfaceUrlConnection.java */
/* renamed from: io.branch.referral.network.a */
/* loaded from: classes11.dex */
public class C35147a extends BranchRemoteInterface {

    /* renamed from: a */
    @NonNull
    public final C35122c f133848a;

    /* renamed from: b */
    public int f133849b = -1;

    /* renamed from: c */
    public String f133850c = "";

    /* renamed from: d */
    public String f133851d = "";

    /* renamed from: e */
    public C35121b0 f133852e;

    /* renamed from: f */
    public int f133853f;

    public C35147a(@NonNull C35122c c35122c) {
        this.f133848a = c35122c;
        C35121b0 c35121b0M104788z = C35121b0.m104788z(c35122c.m104913J());
        this.f133852e = c35121b0M104788z;
        this.f133853f = c35121b0M104788z.m104816P();
    }

    @Override // io.branch.referral.network.BranchRemoteInterface
    /* renamed from: c */
    public BranchRemoteInterface.C35146a mo105167c(String str) throws BranchRemoteInterface.BranchRemoteException {
        return m105176h(str, 0);
    }

    @Override // io.branch.referral.network.BranchRemoteInterface
    /* renamed from: d */
    public BranchRemoteInterface.C35146a mo105168d(String str, JSONObject jSONObject) throws BranchRemoteInterface.BranchRemoteException {
        return m105177i(str, jSONObject, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7 A[Catch: all -> 0x0081, IOException -> 0x0085, InterruptedIOException -> 0x0089, SocketTimeoutException -> 0x008e, SocketException -> 0x0093, FileNotFoundException -> 0x00c5, TRY_LEAVE, TryCatch #4 {FileNotFoundException -> 0x00c5, blocks: (B:40:0x00b1, B:42:0x00b7, B:45:0x00c7), top: B:86:0x00b1 }] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.branch.referral.network.BranchRemoteInterface.C35146a m105176h(java.lang.String r9, int r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.branch.referral.network.C35147a.m105176h(java.lang.String, int):io.branch.referral.network.BranchRemoteInterface$a");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017f A[Catch: all -> 0x008e, Exception -> 0x0092, IOException -> 0x0096, InterruptedIOException -> 0x009c, SocketTimeoutException -> 0x00a2, FileNotFoundException -> 0x017a, TryCatch #8 {FileNotFoundException -> 0x017a, blocks: (B:40:0x0129, B:42:0x012f, B:45:0x017f, B:47:0x0189), top: B:126:0x0129 }] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.branch.referral.network.BranchRemoteInterface.C35146a m105177i(java.lang.String r18, org.json.JSONObject r19, int r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.branch.referral.network.C35147a.m105177i(java.lang.String, org.json.JSONObject, int):io.branch.referral.network.BranchRemoteInterface$a");
    }

    /* renamed from: j */
    public String m105178j(Exception exc, String str, int i14) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Branch Networking Error: \nURL: ");
        sb4.append(str);
        sb4.append("\nResponse Code: ");
        sb4.append(this.f133849b);
        sb4.append("\nResponse Message: ");
        sb4.append(this.f133850c);
        sb4.append("\nCaught exception type: ");
        sb4.append(exc.getClass().getCanonicalName());
        sb4.append("\nRetry number: ");
        sb4.append(i14);
        sb4.append("\nrequestId: ");
        sb4.append(this.f133851d);
        sb4.append("\nFinal attempt: ");
        sb4.append(i14 >= this.f133853f);
        sb4.append("\nObject: ");
        sb4.append(this);
        sb4.append("\nException Message: ");
        sb4.append(exc.getMessage());
        sb4.append("\nStacktrace: ");
        sb4.append(C35134i.m105075j(exc));
        return sb4.toString();
    }

    /* renamed from: k */
    public final String m105179k(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            StringBuilder sb4 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb4.toString();
                }
                sb4.append(line);
            }
        } catch (IOException e14) {
            C35134i.m105067a(e14.getMessage());
            return null;
        }
    }

    /* renamed from: l */
    public final void m105180l() {
        this.f133851d = "";
        this.f133849b = -1;
        this.f133850c = "";
    }
}
