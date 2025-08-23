package p377kb;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;
import p316ib.C33975a;
import p316ib.C33976b;
import p316ib.C33981g;
import p668vb.C77523a;
import sb.C68140d;

/* renamed from: kb.m */
/* loaded from: classes12.dex */
public final class C39032m {

    /* renamed from: a */
    public final /* synthetic */ C68140d f151322a;

    /* renamed from: b */
    public final /* synthetic */ C39035p f151323b;

    public C39032m(C39035p c39035p, C68140d c68140d) {
        this.f151323b = c39035p;
        this.f151322a = c68140d;
    }

    /* renamed from: a */
    public static JSONObject m116560a(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", e14.getMessage(), new Throwable[0]);
            return null;
        }
    }

    @JavascriptInterface
    public void onCompleted(String str) {
        C39035p c39035p = this.f151323b;
        C33976b c33976b = new C33976b(m116560a(str), null);
        if (!c39035p.isAdded() || c39035p.f151327A) {
            return;
        }
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "ChallengeFragment", "Completed : " + c33976b.m101110a().toString(), new Throwable[0]);
        if (c39035p.getDialog() != null) {
            c39035p.m116565f();
        }
        C33981g c33981g = (C33981g) c39035p.f151355z;
        c33981g.getClass();
        c77523a.m243260b(4, "ArkoseChallenge", "ArkoseChallenge.ChallengeFragment.onCompleted", new Throwable[0]);
        C33975a c33975a = c33981g.f128915d;
        C39037r c39037rM116570a = C39037r.m116570a(c33975a.f128877d);
        if (c39037rM116570a == null) {
            return;
        }
        for (C33975a.a aVar : c39037rM116570a.f151357a.values()) {
            if (aVar != null) {
                aVar.mo27231a(c33976b);
            }
        }
        C39037r.m116571b(c33975a.f128877d);
    }

    @JavascriptInterface
    public void onDataRequest(String str) {
        C39035p c39035p = this.f151323b;
        C33976b c33976b = new C33976b(m116560a(str), null);
        c39035p.getClass();
        C77523a.f316094b.m243260b(4, "ChallengeFragment", "Data", new Throwable[0]);
        if (c39035p.getActivity() != null) {
            c39035p.getActivity().runOnUiThread(new RunnableC39024e(c39035p, c33976b));
        }
    }

    @JavascriptInterface
    public void onError(String str) {
        try {
            if (!str.contains("Challenge load error.") && !str.contains("API_REQUEST_ERROR") && !str.contains("API_REQUEST_TIMEOUT")) {
                this.f151323b.m116566g(new C33976b(m116560a(str), null));
                return;
            }
            C39035p c39035p = this.f151323b;
            if (c39035p.f151329C >= c39035p.f151351v) {
                c39035p.m116566g(new C33976b(m116560a(str), null));
                return;
            }
            if (!C39035p.m116561e(c39035p.requireActivity())) {
                this.f151323b.m116564d("No internet connection");
                return;
            }
            C68140d c68140d = this.f151322a;
            C39035p c39035p2 = this.f151323b;
            WebView webView = c39035p2.f151336g;
            int i14 = c39035p2.f151329C;
            c39035p2.f151329C = i14 + 1;
            c68140d.m213840a(webView, i14);
        } catch (Exception e14) {
            throw new RuntimeException(e14);
        }
    }

    @JavascriptInterface
    public void onFailed(String str) {
        C39035p c39035p = this.f151323b;
        C33976b c33976b = new C33976b(m116560a(str), null);
        if (!c39035p.isAdded() || c39035p.f151327A) {
            return;
        }
        C77523a.f316094b.m243260b(4, "ChallengeFragment", "Failed : " + c33976b.m101110a().toString(), new Throwable[0]);
        c39035p.m116565f();
        C39037r c39037rM116570a = C39037r.m116570a(((C33981g) c39035p.f151355z).f128915d.f128877d);
        if (c39037rM116570a == null) {
            return;
        }
        for (C33975a.c cVar : c39037rM116570a.f151358b.values()) {
            if (cVar != null) {
                cVar.mo27232a(c33976b);
            }
        }
    }

    @JavascriptInterface
    public void onHide() {
        this.f151323b.m116569n();
    }

    @JavascriptInterface
    public void onReady() {
        C39035p c39035p = this.f151323b;
        c39035p.f151348s = true;
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "ChallengeFragment", "Ready", new Throwable[0]);
        C33981g c33981g = (C33981g) c39035p.f151355z;
        c33981g.getClass();
        c77523a.m243260b(4, "ArkoseChallenge", "ArkoseChallenge.ChallengeFragment.onReady", new Throwable[0]);
        C39037r c39037rM116570a = C39037r.m116570a(c33981g.f128915d.f128877d);
        if (c39037rM116570a == null) {
            return;
        }
        for (C33975a.e eVar : c39037rM116570a.f151363g.values()) {
            if (eVar != null) {
                eVar.onReady();
            }
        }
    }

    @JavascriptInterface
    public void onReset() {
        C39035p c39035p = this.f151323b;
        c39035p.getClass();
        C77523a.f316094b.m243260b(4, "ChallengeFragment", "Reset", new Throwable[0]);
        C39037r c39037rM116570a = C39037r.m116570a(((C33981g) c39035p.f151355z).f128915d.f128877d);
        if (c39037rM116570a == null) {
            return;
        }
        for (C33975a.f fVar : c39037rM116570a.f151366j.values()) {
            if (fVar != null) {
                fVar.onReset();
            }
        }
    }

    @JavascriptInterface
    public void onResize(String str) {
        C39035p c39035p = this.f151323b;
        C33976b c33976b = new C33976b(m116560a(str), null);
        c39035p.getClass();
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "ChallengeFragment", "Resize : " + c33976b.m101110a().toString(), new Throwable[0]);
        c39035p.f151328B = c33976b;
        C33981g c33981g = (C33981g) c39035p.f151355z;
        c33981g.getClass();
        c77523a.m243260b(4, "ArkoseChallenge", "ArkoseChallenge.ChallengeFragment.onResize", new Throwable[0]);
        C39037r c39037rM116570a = C39037r.m116570a(c33981g.f128915d.f128877d);
        if (c39037rM116570a != null) {
            for (C33975a.g gVar : c39037rM116570a.f151361e.values()) {
                if (gVar != null) {
                    gVar.mo101106a(c33976b);
                }
            }
        }
        if (c39035p.getActivity() != null) {
            c39035p.getActivity().runOnUiThread(new RunnableC39023d(c39035p, c33976b));
        }
    }

    @JavascriptInterface
    public void onShow() {
        C39035p c39035p = this.f151323b;
        c39035p.getClass();
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "ChallengeFragment", "Show", new Throwable[0]);
        C33981g c33981g = (C33981g) c39035p.f151355z;
        c33981g.getClass();
        c77523a.m243260b(4, "ArkoseChallenge", "ArkoseChallenge.ChallengeFragment.onShow", new Throwable[0]);
        C39037r c39037rM116570a = C39037r.m116570a(c33981g.f128915d.f128877d);
        if (c39037rM116570a == null) {
            return;
        }
        for (C33975a.h hVar : c39037rM116570a.f151364h.values()) {
            if (hVar != null) {
                hVar.onShow();
            }
        }
    }

    @JavascriptInterface
    public void onShown() {
        C39035p c39035p = this.f151323b;
        c39035p.getClass();
        C77523a c77523a = C77523a.f316094b;
        c77523a.m243260b(4, "ChallengeFragment", "Shown", new Throwable[0]);
        C33981g c33981g = (C33981g) c39035p.f151355z;
        c33981g.getClass();
        c77523a.m243260b(4, "ArkoseChallenge", "ArkoseChallenge.ChallengeFragment.onShown", new Throwable[0]);
        C39037r c39037rM116570a = C39037r.m116570a(c33981g.f128915d.f128877d);
        if (c39037rM116570a != null) {
            for (C33975a.i iVar : c39037rM116570a.f151365i.values()) {
                if (iVar != null) {
                    iVar.onShown();
                }
            }
        }
        if (c39035p.getActivity() != null) {
            c39035p.getActivity().runOnUiThread(new RunnableC39033n(c39035p));
        }
    }

    @JavascriptInterface
    public void onSuppress() {
        C39035p c39035p = this.f151323b;
        c39035p.getClass();
        C77523a.f316094b.m243260b(4, "ChallengeFragment", "Suppress", new Throwable[0]);
        C39037r c39037rM116570a = C39037r.m116570a(((C33981g) c39035p.f151355z).f128915d.f128877d);
        if (c39037rM116570a != null) {
            for (C33975a.j jVar : c39037rM116570a.f151367k.values()) {
                if (jVar != null) {
                    jVar.mo101107a();
                }
            }
        }
        if (c39035p.getActivity() != null) {
            c39035p.getActivity().runOnUiThread(new RunnableC39034o(c39035p));
        }
    }

    @JavascriptInterface
    public void onWarning(String str) {
        C39035p c39035p = this.f151323b;
        C33976b c33976b = new C33976b(m116560a(str), null);
        c39035p.getClass();
        C77523a.f316094b.m243260b(6, "ChallengeFragment", "Warning : " + c33976b.m101110a().toString(), new Throwable[0]);
        C39037r c39037rM116570a = C39037r.m116570a(((C33981g) c39035p.f151355z).f128915d.f128877d);
        if (c39037rM116570a == null) {
            return;
        }
        for (C33975a.l lVar : c39037rM116570a.f151360d.values()) {
            if (lVar != null) {
                lVar.m101109a(c33976b);
            }
        }
    }
}
