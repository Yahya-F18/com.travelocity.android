package com.salesforce.marketingcloud.storage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.util.C20351g;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.Locale;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.l */
/* loaded from: classes11.dex */
public abstract class AbstractC20339l {

    /* renamed from: f */
    protected static final String f69615f = C20144g.m57918a("Storage");

    /* renamed from: g */
    protected static final int f69616g = -1;

    /* renamed from: h */
    protected static final String f69617h = "create_date";

    /* renamed from: i */
    private static final String f69618i = "mcsdk_%s";

    /* renamed from: a */
    private final String f69619a;

    /* renamed from: b */
    private final String f69620b;

    /* renamed from: c */
    protected final String f69621c;

    /* renamed from: d */
    protected final Context f69622d;

    /* renamed from: e */
    protected final Crypto f69623e;

    public AbstractC20339l(@NonNull Context context, @NonNull Crypto crypto, @NonNull String str, @NonNull String str2) {
        this.f69619a = (String) C20351g.m59060a((String) C20351g.m59061a(str, "Application ID is null."), "Application ID is empty.");
        this.f69620b = (String) C20351g.m59060a((String) C20351g.m59061a(str2, "Access Token is null."), "Access Token is empty.");
        this.f69622d = context;
        this.f69623e = crypto;
        this.f69621c = str;
    }

    /* renamed from: a */
    public static String m58991a(String str) {
        return String.format(Locale.ENGLISH, f69618i, str);
    }

    /* renamed from: a */
    public abstract Context mo58972a();

    /* renamed from: a */
    public abstract boolean mo58974a(SharedPreferences sharedPreferences);

    /* renamed from: b */
    public abstract Crypto mo58975b();

    /* renamed from: c */
    public abstract InterfaceC20301b mo58976c();

    /* renamed from: d */
    public abstract SQLiteOpenHelper mo58977d();

    /* renamed from: e */
    public abstract SharedPreferences mo58978e();
}
