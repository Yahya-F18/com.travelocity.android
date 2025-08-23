package p377kb;

import android.app.Dialog;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.FragmentActivity;
import com.arkoselabs.sdk.C8777R;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;
import p316ib.C33975a;
import p316ib.C33976b;
import p316ib.C33977c;
import p316ib.C33981g;
import p430mb.C46543a;
import p617tb.AbstractC72052b;
import p668vb.AbstractC77524b;
import p668vb.C77523a;
import sb.C68140d;

/* renamed from: kb.p */
/* loaded from: classes12.dex */
public class C39035p extends DialogInterfaceOnCancelListenerC4017l {

    /* renamed from: G */
    public static final /* synthetic */ int f151326G = 0;

    /* renamed from: B */
    public C33976b f151328B;

    /* renamed from: D */
    public GLSurfaceView f151330D;

    /* renamed from: d */
    public View f151333d;

    /* renamed from: e */
    public FrameLayout f151334e;

    /* renamed from: f */
    public ConstraintLayout f151335f;

    /* renamed from: g */
    public WebView f151336g;

    /* renamed from: h */
    public LinearLayout f151337h;

    /* renamed from: i */
    public String f151338i;

    /* renamed from: j */
    public String f151339j;

    /* renamed from: k */
    public String f151340k;

    /* renamed from: l */
    public String f151341l;

    /* renamed from: m */
    public boolean f151342m;

    /* renamed from: n */
    public String f151343n;

    /* renamed from: o */
    public String f151344o;

    /* renamed from: p */
    public String f151345p;

    /* renamed from: q */
    public boolean f151346q;

    /* renamed from: r */
    public boolean f151347r;

    /* renamed from: t */
    public int f151349t;

    /* renamed from: u */
    public boolean f151350u;

    /* renamed from: v */
    public int f151351v;

    /* renamed from: w */
    public String f151352w;

    /* renamed from: z */
    public AbstractC39036q f151355z;

    /* renamed from: s */
    public boolean f151348s = false;

    /* renamed from: x */
    public final Handler f151353x = new Handler(Looper.getMainLooper());

    /* renamed from: y */
    public Integer f151354y = 0;

    /* renamed from: A */
    public boolean f151327A = false;

    /* renamed from: C */
    public int f151329C = 0;

    /* renamed from: E */
    public boolean f151331E = false;

    /* renamed from: F */
    public final C39025f f151332F = new C39025f(this);

    /* renamed from: e */
    public static boolean m116561e(FragmentActivity fragmentActivity) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) fragmentActivity.getApplicationContext().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || (!networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(3))) ? false : true;
    }

    /* renamed from: a */
    public final void m116562a() throws JSONException, IOException {
        String strReplace;
        C77523a.f316094b.m243260b(4, "ChallengeFragment", "Creating view", new Throwable[0]);
        try {
            InputStream inputStreamOpen = getContext().getAssets().open("ArkoseLabsAPI.html");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            String strReplace2 = new String(bArr).replace("src=\"\"", "src=\"" + this.f151338i + AgentHeaderCreator.AGENT_DIVIDER + this.f151340k + AgentHeaderCreator.AGENT_DIVIDER + this.f151341l + "\"");
            String str = this.f151343n;
            if (str != null && !str.isEmpty()) {
                strReplace2 = strReplace2.replace("blob: \"\"", "blob: \"" + this.f151343n + "\"");
            }
            String str2 = this.f151344o;
            if (str2 != null && !str2.isEmpty()) {
                strReplace2 = strReplace2.replace("language: ''", "language: '" + this.f151344o + "'");
            }
            String strReplace3 = this.f151350u ? strReplace2.replace("noSuppress: false", "noSuppress: true") : strReplace2.replace("noSuppress: true", "noSuppress: false");
            if (TextUtils.isEmpty(this.f151352w)) {
                strReplace = strReplace3.replace("styleTheme: '',", "");
            } else {
                strReplace = strReplace3.replace("styleTheme: ''", "styleTheme: '" + this.f151352w + "'");
            }
            String str3 = this.f151340k;
            if (str3 == null || str3.isEmpty()) {
                m116564d("API_KEY cannot be a null or empty string");
            } else {
                m116567h(strReplace);
            }
        } catch (IOException e14) {
            m116564d("HTML file access error.");
            C77523a.f316094b.m243260b(6, "ChallengeFragment", e14.getMessage(), new Throwable[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0108 A[Catch: Exception -> 0x006b, TryCatch #0 {Exception -> 0x006b, blocks: (B:6:0x0054, B:8:0x0062, B:12:0x006f, B:14:0x0079, B:16:0x0087, B:18:0x0091, B:20:0x009b, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00cb, B:30:0x00d5, B:32:0x00df, B:34:0x00e9, B:36:0x00f3, B:45:0x010a, B:48:0x0112, B:65:0x014e, B:67:0x0154, B:74:0x0180, B:85:0x01ab, B:68:0x0160, B:70:0x0166, B:71:0x0172, B:73:0x0178, B:49:0x011e, B:51:0x0124, B:52:0x0130, B:54:0x0136, B:44:0x0108), top: B:92:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0154 A[Catch: Exception -> 0x006b, TryCatch #0 {Exception -> 0x006b, blocks: (B:6:0x0054, B:8:0x0062, B:12:0x006f, B:14:0x0079, B:16:0x0087, B:18:0x0091, B:20:0x009b, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00cb, B:30:0x00d5, B:32:0x00df, B:34:0x00e9, B:36:0x00f3, B:45:0x010a, B:48:0x0112, B:65:0x014e, B:67:0x0154, B:74:0x0180, B:85:0x01ab, B:68:0x0160, B:70:0x0166, B:71:0x0172, B:73:0x0178, B:49:0x011e, B:51:0x0124, B:52:0x0130, B:54:0x0136, B:44:0x0108), top: B:92:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0160 A[Catch: Exception -> 0x006b, TryCatch #0 {Exception -> 0x006b, blocks: (B:6:0x0054, B:8:0x0062, B:12:0x006f, B:14:0x0079, B:16:0x0087, B:18:0x0091, B:20:0x009b, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00cb, B:30:0x00d5, B:32:0x00df, B:34:0x00e9, B:36:0x00f3, B:45:0x010a, B:48:0x0112, B:65:0x014e, B:67:0x0154, B:74:0x0180, B:85:0x01ab, B:68:0x0160, B:70:0x0166, B:71:0x0172, B:73:0x0178, B:49:0x011e, B:51:0x0124, B:52:0x0130, B:54:0x0136, B:44:0x0108), top: B:92:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01aa  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewGroup.LayoutParams m116563c(p316ib.C33976b r20) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p377kb.C39035p.m116563c(ib.b):android.view.ViewGroup$LayoutParams");
    }

    /* renamed from: d */
    public final void m116564d(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.accumulate("error", str);
            m116566g(new C33976b(jSONObject, null));
        } catch (JSONException e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", "onError JSON Exception: " + e14.getMessage(), new Throwable[0]);
            e14.printStackTrace();
        }
    }

    /* renamed from: f */
    public final void m116565f() {
        if (this.f151327A || !isAdded()) {
            return;
        }
        this.f151327A = true;
        dismiss();
        this.f151329C = 0;
    }

    /* renamed from: g */
    public final void m116566g(C33976b c33976b) {
        if (!isAdded() || this.f151327A) {
            return;
        }
        C77523a.f316094b.m243260b(6, "ChallengeFragment", "Error : " + c33976b.m101110a().toString(), new Throwable[0]);
        m116565f();
        C39037r c39037rM116570a = C39037r.m116570a(((C33981g) this.f151355z).f128915d.f128877d);
        if (c39037rM116570a == null) {
            return;
        }
        for (C33975a.b bVar : c39037rM116570a.f151359c.values()) {
            if (bVar != null) {
                bVar.mo27233a(c33976b);
            }
        }
    }

    /* renamed from: h */
    public final void m116567h(String str) {
        try {
            this.f151336g.setBackgroundColor(0);
            this.f151336g.getSettings().setLoadsImagesAutomatically(true);
            this.f151336g.getSettings().setJavaScriptEnabled(true);
            this.f151336g.getSettings().setDomStorageEnabled(true);
            this.f151336g.getSettings().setUseWideViewPort(true);
            this.f151336g.setOverScrollMode(2);
            this.f151336g.setWebChromeClient(new WebChromeClient());
            this.f151336g.getSettings().setMediaPlaybackRequiresUserGesture(false);
            C77523a c77523a = C77523a.f316094b;
            c77523a.m243260b(4, "ChallengeFragment", this.f151336g.getSettings().getUserAgentString() + "", new Throwable[0]);
            this.f151336g.getSettings().setUserAgentString(this.f151345p);
            c77523a.m243260b(6, "ChallengeFragment", this.f151336g.getSettings().getUserAgentString() + "", new Throwable[0]);
            this.f151336g.setLayerType(2, null);
            this.f151336g.getSettings().setAllowContentAccess(false);
            this.f151336g.getSettings().setAllowFileAccess(false);
            this.f151336g.getSettings().setAllowFileAccessFromFileURLs(false);
            this.f151336g.getSettings().setAllowUniversalAccessFromFileURLs(false);
            this.f151336g.addJavascriptInterface(new C39032m(this, new C68140d(this.f151351v, new Handler())), "ARKOSE");
            FragmentActivity activity = getActivity();
            if (AbstractC77524b.f316096a == null) {
                AbstractC77524b.f316096a = activity.getSharedPreferences("ArkoseLabsSDK", 0);
            }
            Reflection.m123839c(AbstractC72052b.class).mo123794y();
            AbstractC72052b.m224856b(this.f151339j);
            this.f151336g.setWebViewClient(new C39030k(this));
            this.f151336g.setDownloadListener(new C39031l(this));
            if (m116561e(getActivity())) {
                this.f151336g.loadDataWithBaseURL(this.f151339j, str, "text/html", "UTF-8", null);
            } else {
                m116564d("No internet connection");
            }
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", e14.getMessage(), new Throwable[0]);
        }
    }

    /* renamed from: m */
    public final void m116568m() {
        try {
            String strM146648a = C46543a.m146647b().m146648a(getContext());
            AbstractC77524b.f316096a.edit().remove("gpuInfo").apply();
            String strReplace = strM146648a.replace("\"", "\\\"").replace("\\", "");
            C77523a c77523a = C77523a.f316094b;
            c77523a.m243260b(4, "ChallengeFragment", "Fingerprint Data: " + strReplace, new Throwable[0]);
            String strEncodeToString = Base64.encodeToString(strReplace.getBytes(), 2);
            c77523a.m243260b(4, "ChallengeFragment", "Encoded fingerprint data: " + strEncodeToString, new Throwable[0]);
            this.f151336g.evaluateJavascript("javascript: fingerprintData(\"" + strEncodeToString + "\")", null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: n */
    public final void m116569n() {
        if (!isAdded() || this.f151327A) {
            return;
        }
        C77523a.f316094b.m243260b(4, "ChallengeFragment", "Hide", new Throwable[0]);
        m116565f();
        C33975a c33975a = ((C33981g) this.f151355z).f128915d;
        C39037r c39037rM116570a = C39037r.m116570a(c33975a.f128877d);
        if (c39037rM116570a == null) {
            return;
        }
        for (C33975a.d dVar : c39037rM116570a.f151368l.values()) {
            if (dVar != null) {
                dVar.onHide();
            }
        }
        C39037r.m116571b(c33975a.f128877d);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 2) {
            this.f151336g.setLayoutParams(new ConstraintLayout.C3708b(-1, -1));
            return;
        }
        try {
            ViewGroup.LayoutParams layoutParamsM116563c = m116563c(this.f151328B);
            if (layoutParamsM116563c != null) {
                this.f151336g.setLayoutParams(layoutParamsM116563c);
            }
        } catch (Exception e14) {
            e14.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        if (getArguments() != null) {
            try {
                C33977c c33977c = (C33977c) getArguments().getSerializable("KEY_CONFIG");
                this.f151354y = (Integer) getArguments().getSerializable("KEY_INSTANCE_ID");
                this.f151355z = (AbstractC39036q) getArguments().getSerializable("KEY_LISTENER");
                this.f151341l = c33977c.m101112b();
                this.f151342m = c33977c.m101119i().booleanValue();
                this.f151346q = c33977c.m101117g().booleanValue();
                this.f151347r = c33977c.m101116f().booleanValue();
                this.f151349t = c33977c.m101123n();
                this.f151350u = c33977c.m101120j().booleanValue();
                this.f151351v = c33977c.m101115e();
                this.f151352w = c33977c.m101121l();
                String url = c33977c.m101111a();
                this.f151338i = url;
                Intrinsics.checkNotNullParameter(url, "url");
                Uri uri = Uri.parse(url);
                String host = uri.getHost();
                if (host != null) {
                    url = new Uri.Builder().scheme(uri.getScheme()).authority(host).build().toString();
                    Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
                }
                this.f151339j = url;
                this.f151340k = c33977c.m101113c();
                this.f151343n = c33977c.m101114d();
                this.f151344o = c33977c.m101118h();
                this.f151345p = c33977c.m101122m();
                C33975a.m101093o(this.f151354y.intValue(), this);
            } catch (Exception e14) {
                m116564d(e14.getMessage());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            View viewInflate = layoutInflater.inflate(C8777R.layout.activity_alsdk_webview, viewGroup, false);
            this.f151333d = viewInflate;
            this.f151334e = (FrameLayout) viewInflate.findViewById(C8777R.id.alsdk_root_layout);
            LinearLayout linearLayout = (LinearLayout) this.f151333d.findViewById(C8777R.id.alsdk_loadingContainer);
            this.f151337h = linearLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            } else {
                C77523a.f316094b.m243260b(6, "ChallengeFragment", "Unable to find unique loadingContainer ID", new Throwable[0]);
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) this.f151333d.findViewById(C8777R.id.alsdk_webViewFrame);
            this.f151335f = constraintLayout;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(4);
                this.f151335f.setBackgroundColor(0);
            } else {
                C77523a.f316094b.m243260b(6, "ChallengeFragment", "Unable to find unique webViewFrame ID", new Throwable[0]);
            }
            WebView webView = (WebView) this.f151333d.findViewById(C8777R.id.alsdk_webView);
            this.f151336g = webView;
            if (webView == null) {
                C77523a.f316094b.m243260b(6, "ChallengeFragment", "Unable to find unique webView ID", new Throwable[0]);
            }
            GLSurfaceView gLSurfaceView = new GLSurfaceView(getActivity());
            this.f151330D = gLSurfaceView;
            gLSurfaceView.setZOrderOnTop(true);
            this.f151330D.setEGLConfigChooser(8, 8, 8, 8, 16, 0);
            this.f151330D.getHolder().setFormat(1);
            this.f151330D.setRenderer(this.f151332F);
            this.f151334e.addView(this.f151330D);
            m116562a();
            return this.f151333d;
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", "Exception in onCreateView: ", e14);
            this.f151353x.post(new RunnableC39026g(this));
            return null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C33975a.m101092n(this.f151354y.intValue());
        this.f151330D = null;
        this.f151334e = null;
        WebView webView = this.f151336g;
        if (webView != null) {
            webView.setLayerType(0, null);
            this.f151336g.removeJavascriptInterface("ARKOSE");
            ((ViewGroup) this.f151333d).removeAllViews();
            this.f151336g.destroy();
            this.f151336g = null;
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        try {
            GLSurfaceView gLSurfaceView = this.f151330D;
            if (gLSurfaceView == null || this.f151331E) {
                return;
            }
            this.f151334e.removeView(gLSurfaceView);
            this.f151330D = null;
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", "onDestroyView " + e14, new Throwable[0]);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        try {
            GLSurfaceView gLSurfaceView = this.f151330D;
            if (gLSurfaceView != null) {
                gLSurfaceView.onPause();
            }
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", "onPause " + e14, new Throwable[0]);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        try {
            GLSurfaceView gLSurfaceView = this.f151330D;
            if (gLSurfaceView != null) {
                gLSurfaceView.onResume();
            }
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", "onResume " + e14, new Throwable[0]);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            C33976b c33976b = new C33976b(null, window);
            C39037r c39037rM116570a = C39037r.m116570a(((C33981g) this.f151355z).f128915d.f128877d);
            if (c39037rM116570a != null) {
                for (C33975a.k kVar : c39037rM116570a.f151362f.values()) {
                    if (kVar != null) {
                        kVar.mo101108a(c33976b);
                    }
                }
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.clearFlags(2);
            dialog.setCanceledOnTouchOutside(this.f151347r);
            dialog.setOnCancelListener(new DialogInterfaceOnCancelListenerC39027h(this));
            getActivity().runOnUiThread(new RunnableC39029j(this, dialog));
        }
    }
}
