package ar3;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import zq3.C88413e;

/* renamed from: ar3.v */
/* loaded from: classes11.dex */
public class C5156v implements Callback<String> {

    /* renamed from: d */
    public final /* synthetic */ ViewOnKeyListenerC5160z f28094d;

    public C5156v(ViewOnKeyListenerC5160z viewOnKeyListenerC5160z) {
        this.f28094d = viewOnKeyListenerC5160z;
    }

    /* renamed from: b */
    public final void m24243b(Response response) {
        try {
            if (response.body() != null) {
                JSONObject jSONObjectM24253f = this.f28094d.m24253f(C88413e.m278164b(), new JSONObject((String) response.body()));
                ViewOnKeyListenerC5160z viewOnKeyListenerC5160z = this.f28094d;
                viewOnKeyListenerC5160z.f28098A.f354481d = jSONObjectM24253f;
                viewOnKeyListenerC5160z.f28105H = 1;
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "TV Vendor", "Error while fetching IAB Vendor Disclosure details:  " + e14.getMessage());
        }
    }

    @Override // retrofit2.Callback
    public void onFailure(@NonNull Call<String> call, @NonNull Throwable th4) {
        OTLogger.m55341a(6, "TV Vendor", "IAB Vendor Disclosure API Failed :  " + th4.getMessage());
    }

    @Override // retrofit2.Callback
    public void onResponse(@NonNull Call<String> call, @NonNull final Response<String> response) {
        OTLogger.m55341a(4, "TV Vendor", "IAB Vendor Disclosure API Success");
        new Thread(new Runnable() { // from class: ar3.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f28092d.m24243b(response);
            }
        }).start();
    }
}
