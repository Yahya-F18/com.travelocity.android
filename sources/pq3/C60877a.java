package pq3;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;

/* renamed from: pq3.a */
/* loaded from: classes11.dex */
public class C60877a implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "79ed9d";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        if (context.checkCallingOrSelfPermission("android.permission.GET_ACCOUNTS") == 0) {
            Account[] accounts = AccountManager.get(context).getAccounts();
            int length = accounts.length;
            String str = "";
            int i14 = 0;
            String str2 = "";
            while (i14 < length) {
                Account account = accounts[i14];
                str = str + str2 + account.type + ":" + C60887k.m190260c(account.name.getBytes());
                i14++;
                str2 = ", ";
            }
            c60886j.f242406a.put("AACT", str);
        }
    }
}
