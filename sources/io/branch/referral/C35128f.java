package io.branch.referral;

/* compiled from: BranchError.java */
/* renamed from: io.branch.referral.f */
/* loaded from: classes11.dex */
public class C35128f {

    /* renamed from: a */
    public String f133761a;

    /* renamed from: b */
    public int f133762b = -122;

    public C35128f(String str, int i14) {
        this.f133761a = "";
        this.f133761a = str + m105032c(i14);
    }

    /* renamed from: a */
    public int m105030a() {
        return this.f133762b;
    }

    /* renamed from: b */
    public String m105031b() {
        return this.f133761a;
    }

    /* renamed from: c */
    public final String m105032c(int i14) {
        if (i14 == -113) {
            this.f133762b = -113;
            return " Check network connectivity or DNS settings.";
        }
        if (i14 == -114) {
            this.f133762b = -114;
            return " Branch API Error: Please enter your branch_key in your project's manifest file first.";
        }
        if (i14 == -104) {
            this.f133762b = -104;
            return " Did you forget to call init? Make sure you init the session before making Branch calls.";
        }
        if (i14 == -101) {
            this.f133762b = -101;
            return " Unable to initialize Branch. Check network connectivity or that your branch key is valid.";
        }
        if (i14 == -102) {
            this.f133762b = -102;
            return " Please add 'android.permission.INTERNET' in your applications manifest file.";
        }
        if (i14 == -105) {
            this.f133762b = -105;
            return " Unable to create a URL with that alias. If you want to reuse the alias, make sure to submit the same properties for all arguments and that the user is the same owner.";
        }
        if (i14 == -108) {
            this.f133762b = -108;
            return "BranchApp class can be used only with API level 14 or above. Please make sure your minimum API level supported is 14. If you wish to use API level below 14 consider calling getInstance(Context) instead.";
        }
        if (i14 == -109) {
            this.f133762b = -109;
            return "Branch instance is not created. Make  sure your Application class is an instance of BranchLikedApp.";
        }
        if (i14 == -110) {
            this.f133762b = -110;
            return " Unable create share options. Couldn't find applications on device to share the link.";
        }
        if (i14 == -111) {
            this.f133762b = -111;
            return " Request to Branch server timed out. Please check your internet connectivity";
        }
        if (i14 == -117) {
            this.f133762b = -117;
            return " Tracking is disabled. Requested operation cannot be completed when tracking is disabled";
        }
        if (i14 == -118) {
            this.f133762b = -118;
            return " Session initialization already happened. To force a new session, set intent extra, \"branch_force_new_session\", to true.";
        }
        if (i14 >= 500 || i14 == -112) {
            this.f133762b = -112;
            return " Unable to reach the Branch servers, please try again shortly.";
        }
        if (i14 == 409 || i14 == -115) {
            this.f133762b = -115;
            return " A resource with this identifier already exists.";
        }
        if (i14 >= 400 || i14 == -116) {
            this.f133762b = -116;
            return " The request was invalid.";
        }
        if (i14 == -119) {
            this.f133762b = -119;
            return "Intra-app linking (i.e. session reinitialization) requires an intent flag, \"branch_force_new_session\".";
        }
        if (i14 == -120) {
            this.f133762b = -120;
            return " Task exceeded timeout.";
        }
        this.f133762b = -122;
        return " See exception message or logs for more details. ";
    }

    public String toString() {
        return m105031b();
    }
}
