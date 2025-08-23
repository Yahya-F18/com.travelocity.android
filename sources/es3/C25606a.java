package es3;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import io.branch.referral.C35122c;
import io.branch.referral.C35134i;
import io.branch.referral.EnumC35159v;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: DeepLinkRoutingValidator.java */
/* renamed from: es3.a */
/* loaded from: classes11.dex */
public class C25606a {

    /* renamed from: a */
    public static WeakReference<Activity> f92572a;

    /* compiled from: DeepLinkRoutingValidator.java */
    /* renamed from: es3.a$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ JSONObject f92573d;

        public a(JSONObject jSONObject) {
            this.f92573d = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C25606a.m76152f(C25606a.m76151e(this.f92573d, ""));
        }
    }

    /* compiled from: DeepLinkRoutingValidator.java */
    /* renamed from: es3.a$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ JSONObject f92574d;

        public c(JSONObject jSONObject) {
            this.f92574d = jSONObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i14) {
            C25606a.m76152f(C25606a.m76151e(this.f92574d, "r"));
        }
    }

    /* compiled from: DeepLinkRoutingValidator.java */
    /* renamed from: es3.a$d */
    public class d implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ JSONObject f92575d;

        public d(JSONObject jSONObject) {
            this.f92575d = jSONObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i14) {
            C25606a.m76152f(C25606a.m76151e(this.f92575d, "g"));
        }
    }

    /* renamed from: c */
    public static void m76149c() {
        if (f92572a.get() != null) {
            new AlertDialog.Builder(f92572a.get(), R.style.Theme.Material.Dialog.Alert).setTitle("Branch Deeplink Routing Support").setMessage("Bummer. It seems like +clicked_branch_link is false - we didn't deep link.  Double check that the link you're clicking has the same branch_key that is being used in your Manifest file. Return to Chrome when you're ready to test again.").setNeutralButton("Got it", new e()).setCancelable(false).setIcon(R.drawable.sym_def_app_icon).show();
        }
    }

    /* renamed from: d */
    public static String m76150d() {
        if (C35122c.m104877S() == null || C35122c.m104877S().m104921U() == null) {
            return "";
        }
        return C35122c.m104877S().m104921U().optString("~" + EnumC35159v.ReferringLink.m105251b());
    }

    /* renamed from: e */
    public static String m76151e(JSONObject jSONObject, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = "";
        try {
            str7 = jSONObject.getString("~" + EnumC35159v.ReferringLink.m105251b()).split("\\?")[0];
        } catch (Exception unused) {
            C35134i.m105076l("Failed to get referring link");
        }
        String string = str7 + "?validate=true";
        if (!TextUtils.isEmpty(str)) {
            try {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(string);
                if (jSONObject.getString("ct").equals("t1")) {
                    str2 = "&t1=" + str;
                } else {
                    str2 = "&t1=" + jSONObject.getString("t1");
                }
                sb4.append(str2);
                String string2 = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string2);
                if (jSONObject.getString("ct").equals("t2")) {
                    str3 = "&t2=" + str;
                } else {
                    str3 = "&t2=" + jSONObject.getString("t2");
                }
                sb5.append(str3);
                String string3 = sb5.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string3);
                if (jSONObject.getString("ct").equals("t3")) {
                    str4 = "&t3=" + str;
                } else {
                    str4 = "&t3=" + jSONObject.getString("t3");
                }
                sb6.append(str4);
                String string4 = sb6.toString();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string4);
                if (jSONObject.getString("ct").equals("t4")) {
                    str5 = "&t4=" + str;
                } else {
                    str5 = "&t4=" + jSONObject.getString("t4");
                }
                sb7.append(str5);
                String string5 = sb7.toString();
                StringBuilder sb8 = new StringBuilder();
                sb8.append(string5);
                if (jSONObject.getString("ct").equals("t5")) {
                    str6 = "&t5=" + str;
                } else {
                    str6 = "&t5=" + jSONObject.getString("t5");
                }
                sb8.append(str6);
                string = sb8.toString();
            } catch (Exception e14) {
                e14.printStackTrace();
            }
        }
        return string + "&os=android";
    }

    /* renamed from: f */
    public static void m76152f(String str) {
        if (f92572a.get() != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str).buildUpon().appendQueryParameter("$uri_redirect_mode", "2").build());
            intent.addFlags(268435456);
            intent.setPackage("com.android.chrome");
            f92572a.get().getPackageManager().queryIntentActivities(intent, 0);
            try {
                f92572a.get().startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                intent.setPackage(null);
                f92572a.get().startActivity(intent);
            }
        }
    }

    /* renamed from: g */
    public static void m76153g(WeakReference<Activity> weakReference) {
        f92572a = weakReference;
        if (TextUtils.isEmpty(m76150d()) || weakReference == null) {
            return;
        }
        JSONObject jSONObjectM104921U = C35122c.m104877S().m104921U();
        if (jSONObjectM104921U.optInt("_branch_validate") != 60514) {
            if (jSONObjectM104921U.optBoolean("bnc_validate")) {
                new Handler().postDelayed(new a(jSONObjectM104921U), 500L);
            }
        } else if (jSONObjectM104921U.optBoolean(EnumC35159v.Clicked_Branch_Link.m105251b())) {
            m76154h(jSONObjectM104921U);
        } else {
            m76149c();
        }
    }

    /* renamed from: h */
    public static void m76154h(JSONObject jSONObject) {
        if (f92572a.get() != null) {
            new AlertDialog.Builder(f92572a.get(), R.style.Theme.Material.Dialog.Alert).setTitle("Branch Deeplinking Routing").setMessage("Good news - we got link data. Now a question for you, astute developer: did the app deep link to the specific piece of content you expected to see?").setPositiveButton("Yes", new d(jSONObject)).setNegativeButton("No", new c(jSONObject)).setNeutralButton(R.string.cancel, new b()).setCancelable(false).setIcon(R.drawable.sym_def_app_icon).show();
        }
    }

    /* compiled from: DeepLinkRoutingValidator.java */
    /* renamed from: es3.a$b */
    public class b implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i14) {
        }
    }

    /* compiled from: DeepLinkRoutingValidator.java */
    /* renamed from: es3.a$e */
    public class e implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i14) {
        }
    }
}
