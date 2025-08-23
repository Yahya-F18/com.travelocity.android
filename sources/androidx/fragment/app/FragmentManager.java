package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.app.C3740j;
import androidx.core.app.C3752v;
import androidx.core.app.InterfaceC3748r;
import androidx.core.app.InterfaceC3749s;
import androidx.fragment.C3954R;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC1524s;
import androidx.view.AbstractC4126q;
import androidx.view.C1502b;
import androidx.view.C1525t;
import androidx.view.C4098h1;
import androidx.view.InterfaceC1528w;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import androidx.view.result.ActivityResult;
import androidx.view.result.IntentSenderRequest;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p005a3.InterfaceC0150b;
import p005a3.InterfaceC0151c;
import p224f.AbstractC26144b;
import p224f.AbstractC26145c;
import p224f.InterfaceC26143a;
import p224f.InterfaceC26146d;
import p255g.AbstractC28646a;
import p255g.C28656k;
import p255g.C28658m;
import p397l3.InterfaceC42819b;
import p423m3.InterfaceC46022c0;
import p423m3.InterfaceC46103x;
import p464o4.C56963b;
import p695w7.C78942c;
import p695w7.InterfaceC78944e;

/* loaded from: classes.dex */
public abstract class FragmentManager {

    /* renamed from: U */
    public static boolean f22023U = false;

    /* renamed from: V */
    public static boolean f22024V = true;

    /* renamed from: A */
    public Fragment f22025A;

    /* renamed from: F */
    public AbstractC26144b<Intent> f22030F;

    /* renamed from: G */
    public AbstractC26144b<IntentSenderRequest> f22031G;

    /* renamed from: H */
    public AbstractC26144b<String[]> f22032H;

    /* renamed from: J */
    public boolean f22034J;

    /* renamed from: K */
    public boolean f22035K;

    /* renamed from: L */
    public boolean f22036L;

    /* renamed from: M */
    public boolean f22037M;

    /* renamed from: N */
    public boolean f22038N;

    /* renamed from: O */
    public ArrayList<C3995a> f22039O;

    /* renamed from: P */
    public ArrayList<Boolean> f22040P;

    /* renamed from: Q */
    public ArrayList<Fragment> f22041Q;

    /* renamed from: R */
    public C4010h0 f22042R;

    /* renamed from: S */
    public C56963b.c f22043S;

    /* renamed from: b */
    public boolean f22046b;

    /* renamed from: e */
    public ArrayList<Fragment> f22049e;

    /* renamed from: g */
    public C1525t f22051g;

    /* renamed from: x */
    public AbstractC4037v<?> f22068x;

    /* renamed from: y */
    public AbstractC4031s f22069y;

    /* renamed from: z */
    public Fragment f22070z;

    /* renamed from: a */
    public final ArrayList<InterfaceC3987o> f22045a = new ArrayList<>();

    /* renamed from: c */
    public final C4018l0 f22047c = new C4018l0();

    /* renamed from: d */
    public ArrayList<C3995a> f22048d = new ArrayList<>();

    /* renamed from: f */
    public final LayoutInflaterFactory2C4043y f22050f = new LayoutInflaterFactory2C4043y(this);

    /* renamed from: h */
    public C3995a f22052h = null;

    /* renamed from: i */
    public boolean f22053i = false;

    /* renamed from: j */
    public final AbstractC1524s f22054j = new C3974b(false);

    /* renamed from: k */
    public final AtomicInteger f22055k = new AtomicInteger();

    /* renamed from: l */
    public final Map<String, BackStackState> f22056l = Collections.synchronizedMap(new HashMap());

    /* renamed from: m */
    public final Map<String, Bundle> f22057m = Collections.synchronizedMap(new HashMap());

    /* renamed from: n */
    public final Map<String, C3985m> f22058n = Collections.synchronizedMap(new HashMap());

    /* renamed from: o */
    public ArrayList<InterfaceC3986n> f22059o = new ArrayList<>();

    /* renamed from: p */
    public final C4045z f22060p = new C4045z(this);

    /* renamed from: q */
    public final CopyOnWriteArrayList<InterfaceC4012i0> f22061q = new CopyOnWriteArrayList<>();

    /* renamed from: r */
    public final InterfaceC42819b<Configuration> f22062r = new InterfaceC42819b() { // from class: androidx.fragment.app.a0
        @Override // p397l3.InterfaceC42819b
        public final void accept(Object obj) {
            FragmentManager.m18070f(this.f22127a, (Configuration) obj);
        }
    };

    /* renamed from: s */
    public final InterfaceC42819b<Integer> f22063s = new InterfaceC42819b() { // from class: androidx.fragment.app.b0
        @Override // p397l3.InterfaceC42819b
        public final void accept(Object obj) {
            FragmentManager.m18065a(this.f22130a, (Integer) obj);
        }
    };

    /* renamed from: t */
    public final InterfaceC42819b<C3740j> f22064t = new InterfaceC42819b() { // from class: androidx.fragment.app.c0
        @Override // p397l3.InterfaceC42819b
        public final void accept(Object obj) {
            FragmentManager.m18069e(this.f22134a, (C3740j) obj);
        }
    };

    /* renamed from: u */
    public final InterfaceC42819b<C3752v> f22065u = new InterfaceC42819b() { // from class: androidx.fragment.app.d0
        @Override // p397l3.InterfaceC42819b
        public final void accept(Object obj) {
            FragmentManager.m18068d(this.f22181a, (C3752v) obj);
        }
    };

    /* renamed from: v */
    public final InterfaceC46022c0 f22066v = new C3975c();

    /* renamed from: w */
    public int f22067w = -1;

    /* renamed from: B */
    public C4035u f22026B = null;

    /* renamed from: C */
    public C4035u f22027C = new C3976d();

    /* renamed from: D */
    public InterfaceC4040w0 f22028D = null;

    /* renamed from: E */
    public InterfaceC4040w0 f22029E = new C3977e();

    /* renamed from: I */
    public ArrayDeque<LaunchedFragmentInfo> f22033I = new ArrayDeque<>();

    /* renamed from: T */
    public Runnable f22044T = new RunnableC3978f();

    /* renamed from: androidx.fragment.app.FragmentManager$a */
    public class C3973a implements InterfaceC26143a<Map<String, Boolean>> {
        public C3973a() {
        }

        @Override // p224f.InterfaceC26143a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo18211a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                iArr[i14] = ((Boolean) arrayList.get(i14)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.f22033I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = launchedFragmentInfoPollFirst.f22071d;
            int i15 = launchedFragmentInfoPollFirst.f22072e;
            Fragment fragmentM18361i = FragmentManager.this.f22047c.m18361i(str);
            if (fragmentM18361i != null) {
                fragmentM18361i.onRequestPermissionsResult(i15, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$b */
    public class C3974b extends AbstractC1524s {
        public C3974b(boolean z14) {
            super(z14);
        }

        @Override // androidx.view.AbstractC1524s
        public void handleOnBackCancelled() {
            if (FragmentManager.m18064R0(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + FragmentManager.f22024V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.f22024V) {
                FragmentManager.this.m18186s();
                FragmentManager.this.f22052h = null;
            }
        }

        @Override // androidx.view.AbstractC1524s
        public void handleOnBackPressed() {
            if (FragmentManager.m18064R0(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + FragmentManager.f22024V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager.this.m18119N0();
        }

        @Override // androidx.view.AbstractC1524s
        public void handleOnBackProgressed(@NonNull C1502b c1502b) {
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + FragmentManager.f22024V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.f22052h != null) {
                Iterator<AbstractC4038v0> it = fragmentManager.m18206z(new ArrayList<>(Collections.singletonList(FragmentManager.this.f22052h)), 0, 1).iterator();
                while (it.hasNext()) {
                    it.next().m18491y(c1502b);
                }
                Iterator<InterfaceC3986n> it4 = FragmentManager.this.f22059o.iterator();
                while (it4.hasNext()) {
                    it4.next().m18229c(c1502b);
                }
            }
        }

        @Override // androidx.view.AbstractC1524s
        public void handleOnBackStarted(@NonNull C1502b c1502b) {
            if (FragmentManager.m18064R0(3)) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + FragmentManager.f22024V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.f22024V) {
                FragmentManager.this.m18150c0();
                FragmentManager.this.m18178o1();
            }
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$c */
    public class C3975c implements InterfaceC46022c0 {
        public C3975c() {
        }

        @Override // p423m3.InterfaceC46022c0
        /* renamed from: a */
        public void mo18213a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
            FragmentManager.this.m18101H(menu, menuInflater);
        }

        @Override // p423m3.InterfaceC46022c0
        /* renamed from: b */
        public void mo18214b(@NonNull Menu menu) {
            FragmentManager.this.m18124P(menu);
        }

        @Override // p423m3.InterfaceC46022c0
        /* renamed from: c */
        public void mo18215c(@NonNull Menu menu) {
            FragmentManager.this.m18132T(menu);
        }

        @Override // p423m3.InterfaceC46022c0
        /* renamed from: d */
        public boolean mo18216d(@NonNull MenuItem menuItem) {
            return FragmentManager.this.m18121O(menuItem);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$d */
    public class C3976d extends C4035u {
        public C3976d() {
        }

        @Override // androidx.fragment.app.C4035u
        @NonNull
        public Fragment instantiate(@NonNull ClassLoader classLoader, @NonNull String str) {
            return FragmentManager.this.m18093E0().m18442b(FragmentManager.this.m18093E0().getContext(), str, null);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$e */
    public class C3977e implements InterfaceC4040w0 {
        public C3977e() {
        }

        @Override // androidx.fragment.app.InterfaceC4040w0
        @NonNull
        /* renamed from: a */
        public AbstractC4038v0 mo18217a(@NonNull ViewGroup viewGroup) {
            return new C4001d(viewGroup);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$f */
    public class RunnableC3978f implements Runnable {
        public RunnableC3978f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.m18156f0(true);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$g */
    public class C3979g implements InterfaceC4139u {

        /* renamed from: d */
        public final /* synthetic */ String f22079d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4014j0 f22080e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC4126q f22081f;

        public C3979g(String str, InterfaceC4014j0 interfaceC4014j0, AbstractC4126q abstractC4126q) {
            this.f22079d = str;
            this.f22080e = interfaceC4014j0;
            this.f22081f = abstractC4126q;
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            Bundle bundle;
            if (aVar == AbstractC4126q.a.ON_START && (bundle = (Bundle) FragmentManager.this.f22057m.get(this.f22079d)) != null) {
                this.f22080e.mo18224a(this.f22079d, bundle);
                FragmentManager.this.m18201x(this.f22079d);
            }
            if (aVar == AbstractC4126q.a.ON_DESTROY) {
                this.f22081f.mo18746d(this);
                FragmentManager.this.f22058n.remove(this.f22079d);
            }
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$h */
    public class C3980h implements InterfaceC4012i0 {

        /* renamed from: d */
        public final /* synthetic */ Fragment f22083d;

        public C3980h(Fragment fragment) {
            this.f22083d = fragment;
        }

        @Override // androidx.fragment.app.InterfaceC4012i0
        /* renamed from: a */
        public void mo18053a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            this.f22083d.onAttachFragment(fragment);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$i */
    public class C3981i implements InterfaceC26143a<ActivityResult> {
        public C3981i() {
        }

        @Override // p224f.InterfaceC26143a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo18211a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollLast = FragmentManager.this.f22033I.pollLast();
            if (launchedFragmentInfoPollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = launchedFragmentInfoPollLast.f22071d;
            int i14 = launchedFragmentInfoPollLast.f22072e;
            Fragment fragmentM18361i = FragmentManager.this.f22047c.m18361i(str);
            if (fragmentM18361i != null) {
                fragmentM18361i.onActivityResult(i14, activityResult.m4785b(), activityResult.m4784a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$j */
    public class C3982j implements InterfaceC26143a<ActivityResult> {
        public C3982j() {
        }

        @Override // p224f.InterfaceC26143a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo18211a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.f22033I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = launchedFragmentInfoPollFirst.f22071d;
            int i14 = launchedFragmentInfoPollFirst.f22072e;
            Fragment fragmentM18361i = FragmentManager.this.f22047c.m18361i(str);
            if (fragmentM18361i != null) {
                fragmentM18361i.onActivityResult(i14, activityResult.m4785b(), activityResult.m4784a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$k */
    public static class C3983k extends AbstractC28646a<IntentSenderRequest, ActivityResult> {
        @Override // p255g.AbstractC28646a
        @NonNull
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent mo18220a(@NonNull Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = intentSenderRequest.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.C1521a(intentSenderRequest.getIntentSender()).m4793b(null).m4794c(intentSenderRequest.getFlagsValues(), intentSenderRequest.getFlagsMask()).m4792a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p255g.AbstractC28646a
        @NonNull
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult mo18221c(int i14, Intent intent) {
            return new ActivityResult(i14, intent);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$m */
    public static class C3985m implements InterfaceC4014j0 {

        /* renamed from: a */
        public final AbstractC4126q f22087a;

        /* renamed from: b */
        public final InterfaceC4014j0 f22088b;

        /* renamed from: c */
        public final InterfaceC4139u f22089c;

        public C3985m(@NonNull AbstractC4126q abstractC4126q, @NonNull InterfaceC4014j0 interfaceC4014j0, @NonNull InterfaceC4139u interfaceC4139u) {
            this.f22087a = abstractC4126q;
            this.f22088b = interfaceC4014j0;
            this.f22089c = interfaceC4139u;
        }

        @Override // androidx.fragment.app.InterfaceC4014j0
        /* renamed from: a */
        public void mo18224a(@NonNull String str, @NonNull Bundle bundle) {
            this.f22088b.mo18224a(str, bundle);
        }

        /* renamed from: b */
        public boolean m18225b(AbstractC4126q.b bVar) {
            return this.f22087a.getState().m18755b(bVar);
        }

        /* renamed from: c */
        public void m18226c() {
            this.f22087a.mo18746d(this.f22089c);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$o */
    public interface InterfaceC3987o {
        /* renamed from: a */
        boolean mo18231a(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2);
    }

    /* renamed from: androidx.fragment.app.FragmentManager$p */
    public class C3988p implements InterfaceC3987o {

        /* renamed from: a */
        public final String f22090a;

        /* renamed from: b */
        public final int f22091b;

        /* renamed from: c */
        public final int f22092c;

        public C3988p(String str, int i14, int i15) {
            this.f22090a = str;
            this.f22091b = i14;
            this.f22092c = i15;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC3987o
        /* renamed from: a */
        public boolean mo18231a(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.f22025A;
            if (fragment == null || this.f22091b >= 0 || this.f22090a != null || !fragment.getChildFragmentManager().m18164j1()) {
                return FragmentManager.this.m18172m1(arrayList, arrayList2, this.f22090a, this.f22091b, this.f22092c);
            }
            return false;
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$q */
    public class C3989q implements InterfaceC3987o {
        public C3989q() {
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC3987o
        /* renamed from: a */
        public boolean mo18231a(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            boolean zM18175n1 = FragmentManager.this.m18175n1(arrayList, arrayList2);
            FragmentManager fragmentManager = FragmentManager.this;
            fragmentManager.f22053i = true;
            if (!fragmentManager.f22059o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<C3995a> it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.this.m18190t0(it.next()));
                }
                Iterator<InterfaceC3986n> it4 = FragmentManager.this.f22059o.iterator();
                while (it4.hasNext()) {
                    InterfaceC3986n next = it4.next();
                    Iterator it5 = linkedHashSet.iterator();
                    while (it5.hasNext()) {
                        next.m18227a((Fragment) it5.next(), zBooleanValue);
                    }
                }
            }
            return zM18175n1;
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$r */
    public class C3990r implements InterfaceC3987o {

        /* renamed from: a */
        public final String f22095a;

        public C3990r(@NonNull String str) {
            this.f22095a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC3987o
        /* renamed from: a */
        public boolean mo18231a(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.m18200w1(arrayList, arrayList2, this.f22095a);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$s */
    public class C3991s implements InterfaceC3987o {

        /* renamed from: a */
        public final String f22097a;

        public C3991s(@NonNull String str) {
            this.f22097a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC3987o
        /* renamed from: a */
        public boolean mo18231a(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.m18085B1(arrayList, arrayList2, this.f22097a);
        }
    }

    /* renamed from: L0 */
    public static Fragment m18063L0(@NonNull View view) {
        Object tag = view.getTag(C3954R.id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* renamed from: R0 */
    public static boolean m18064R0(int i14) {
        return f22023U || Log.isLoggable("FragmentManager", i14);
    }

    /* renamed from: a */
    public static /* synthetic */ void m18065a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.m18133T0() && num.intValue() == 80) {
            fragmentManager.m18110K(false);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m18067c(FragmentManager fragmentManager) {
        Iterator<InterfaceC3986n> it = fragmentManager.f22059o.iterator();
        while (it.hasNext()) {
            it.next().m18228b();
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m18068d(FragmentManager fragmentManager, C3752v c3752v) {
        if (fragmentManager.m18133T0()) {
            fragmentManager.m18130S(c3752v.getIsInPictureInPictureMode(), false);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m18069e(FragmentManager fragmentManager, C3740j c3740j) {
        if (fragmentManager.m18133T0()) {
            fragmentManager.m18113L(c3740j.getIsInMultiWindowMode(), false);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m18070f(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.m18133T0()) {
            fragmentManager.m18092E(configuration, false);
        }
    }

    /* renamed from: h0 */
    public static void m18073h0(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i14, int i15) {
        while (i14 < i15) {
            C3995a c3995a = arrayList.get(i14);
            if (arrayList2.get(i14).booleanValue()) {
                c3995a.m18239A(-1);
                c3995a.m18245G();
            } else {
                c3995a.m18239A(1);
                c3995a.m18244F();
            }
            i14++;
        }
    }

    @NonNull
    /* renamed from: m0 */
    public static <F extends Fragment> F m18076m0(@NonNull View view) {
        F f14 = (F) m18078r0(view);
        if (f14 != null) {
            return f14;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    @NonNull
    /* renamed from: q0 */
    public static FragmentManager m18077q0(@NonNull View view) {
        FragmentActivity fragmentActivity;
        Fragment fragmentM18078r0 = m18078r0(view);
        if (fragmentM18078r0 != null) {
            if (fragmentM18078r0.isAdded()) {
                return fragmentM18078r0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentM18078r0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* renamed from: r0 */
    public static Fragment m18078r0(@NonNull View view) {
        while (view != null) {
            Fragment fragmentM18063L0 = m18063L0(view);
            if (fragmentM18063L0 != null) {
                return fragmentM18063L0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* renamed from: y1 */
    public static int m18079y1(int i14) {
        if (i14 == 4097) {
            return 8194;
        }
        if (i14 == 8194) {
            return 4097;
        }
        if (i14 == 8197) {
            return 4100;
        }
        if (i14 != 4099) {
            return i14 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    @NonNull
    /* renamed from: A */
    public C4016k0 m18080A(@NonNull Fragment fragment) {
        C4016k0 c4016k0M18366n = this.f22047c.m18366n(fragment.mWho);
        if (c4016k0M18366n != null) {
            return c4016k0M18366n;
        }
        C4016k0 c4016k0 = new C4016k0(this.f22060p, this.f22047c, fragment);
        c4016k0.m18342o(this.f22068x.getContext().getClassLoader());
        c4016k0.m18347t(this.f22067w);
        return c4016k0;
    }

    /* renamed from: A0 */
    public final ViewGroup m18081A0(@NonNull Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f22069y.mo18046d()) {
            View viewMo18045c = this.f22069y.mo18045c(fragment.mContainerId);
            if (viewMo18045c instanceof ViewGroup) {
                return (ViewGroup) viewMo18045c;
            }
        }
        return null;
    }

    /* renamed from: A1 */
    public void m18082A1(@NonNull String str) {
        m18152d0(new C3991s(str), false);
    }

    /* renamed from: B */
    public void m18083B(@NonNull Fragment fragment) {
        if (m18064R0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (m18064R0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f22047c.m18373u(fragment);
            if (m18131S0(fragment)) {
                this.f22034J = true;
            }
            m18112K1(fragment);
        }
    }

    @NonNull
    /* renamed from: B0 */
    public C4035u m18084B0() {
        C4035u c4035u = this.f22026B;
        if (c4035u != null) {
            return c4035u;
        }
        Fragment fragment = this.f22070z;
        return fragment != null ? fragment.mFragmentManager.m18084B0() : this.f22027C;
    }

    /* renamed from: B1 */
    public boolean m18085B1(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        int i14;
        int iM18169l0 = m18169l0(str, -1, true);
        if (iM18169l0 < 0) {
            return false;
        }
        for (int i15 = iM18169l0; i15 < this.f22048d.size(); i15++) {
            C3995a c3995a = this.f22048d.get(i15);
            if (!c3995a.f22242r) {
                m18120N1(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + c3995a + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i16 = iM18169l0; i16 < this.f22048d.size(); i16++) {
            C3995a c3995a2 = this.f22048d.get(i16);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            Iterator<AbstractC4020m0.a> it = c3995a2.f22227c.iterator();
            while (it.hasNext()) {
                AbstractC4020m0.a next = it.next();
                Fragment fragment = next.f22245b;
                if (fragment != null) {
                    if (!next.f22246c || (i14 = next.f22244a) == 1 || i14 == 2 || i14 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i17 = next.f22244a;
                    if (i17 == 1 || i17 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("saveBackStack(\"");
                sb4.append(str);
                sb4.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                sb4.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                sb4.append(" in ");
                sb4.append(c3995a2);
                sb4.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                m18120N1(new IllegalArgumentException(sb4.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append("saveBackStack(\"");
                sb5.append(str);
                sb5.append("\") must not contain retained fragments. Found ");
                sb5.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb5.append("fragment ");
                sb5.append(fragment2);
                m18120N1(new IllegalArgumentException(sb5.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.m18196v0()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = hashSet.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((Fragment) it4.next()).mWho);
        }
        ArrayList arrayList4 = new ArrayList(this.f22048d.size() - iM18169l0);
        for (int i18 = iM18169l0; i18 < this.f22048d.size(); i18++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        for (int size = this.f22048d.size() - 1; size >= iM18169l0; size--) {
            C3995a c3995aRemove = this.f22048d.remove(size);
            C3995a c3995a3 = new C3995a(c3995aRemove);
            c3995a3.m18240B();
            arrayList4.set(size - iM18169l0, new BackStackRecordState(c3995a3));
            c3995aRemove.f22126w = true;
            arrayList.add(c3995aRemove);
            arrayList2.add(Boolean.TRUE);
        }
        this.f22056l.put(str, backStackState);
        return true;
    }

    /* renamed from: C */
    public void m18086C() {
        this.f22035K = false;
        this.f22036L = false;
        this.f22042R.m18327z3(false);
        m18140X(4);
    }

    @NonNull
    /* renamed from: C0 */
    public C4018l0 m18087C0() {
        return this.f22047c;
    }

    /* renamed from: C1 */
    public Fragment.SavedState m18088C1(@NonNull Fragment fragment) {
        C4016k0 c4016k0M18366n = this.f22047c.m18366n(fragment.mWho);
        if (c4016k0M18366n == null || !c4016k0M18366n.m18338k().equals(fragment)) {
            m18120N1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return c4016k0M18366n.m18344q();
    }

    /* renamed from: D */
    public void m18089D() {
        this.f22035K = false;
        this.f22036L = false;
        this.f22042R.m18327z3(false);
        m18140X(0);
    }

    @NonNull
    /* renamed from: D0 */
    public List<Fragment> m18090D0() {
        return this.f22047c.m18367o();
    }

    /* renamed from: D1 */
    public void m18091D1() {
        synchronized (this.f22045a) {
            try {
                if (this.f22045a.size() == 1) {
                    this.f22068x.getHandler().removeCallbacks(this.f22044T);
                    this.f22068x.getHandler().post(this.f22044T);
                    m18126P1();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: E */
    public void m18092E(@NonNull Configuration configuration, boolean z14) {
        if (z14 && (this.f22068x instanceof InterfaceC0150b)) {
            m18120N1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z14) {
                    fragment.mChildFragmentManager.m18092E(configuration, true);
                }
            }
        }
    }

    @NonNull
    /* renamed from: E0 */
    public AbstractC4037v<?> m18093E0() {
        return this.f22068x;
    }

    /* renamed from: E1 */
    public void m18094E1(@NonNull Fragment fragment, boolean z14) {
        ViewGroup viewGroupM18081A0 = m18081A0(fragment);
        if (viewGroupM18081A0 == null || !(viewGroupM18081A0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM18081A0).setDrawDisappearingViewsLast(!z14);
    }

    /* renamed from: F */
    public boolean m18095F(@NonNull MenuItem menuItem) {
        if (this.f22067w < 1) {
            return false;
        }
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    /* renamed from: F0 */
    public LayoutInflater.Factory2 m18096F0() {
        return this.f22050f;
    }

    /* renamed from: F1 */
    public void m18097F1(@NonNull C4035u c4035u) {
        this.f22026B = c4035u;
    }

    /* renamed from: G */
    public void m18098G() {
        this.f22035K = false;
        this.f22036L = false;
        this.f22042R.m18327z3(false);
        m18140X(1);
    }

    @NonNull
    /* renamed from: G0 */
    public C4045z m18099G0() {
        return this.f22060p;
    }

    /* renamed from: G1 */
    public final void m18100G1(@NonNull String str, @NonNull Bundle bundle) {
        C3985m c3985m = this.f22058n.get(str);
        if (c3985m == null || !c3985m.m18225b(AbstractC4126q.b.STARTED)) {
            this.f22057m.put(str, bundle);
        } else {
            c3985m.mo18224a(str, bundle);
        }
        if (m18064R0(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    /* renamed from: H */
    public boolean m18101H(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f22067w < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z14 = false;
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null && m18137V0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z14 = true;
            }
        }
        if (this.f22049e != null) {
            for (int i14 = 0; i14 < this.f22049e.size(); i14++) {
                Fragment fragment2 = this.f22049e.get(i14);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f22049e = arrayList;
        return z14;
    }

    /* renamed from: H0 */
    public Fragment m18102H0() {
        return this.f22070z;
    }

    /* renamed from: H1 */
    public final void m18103H1(@NonNull String str, @NonNull InterfaceC4149x interfaceC4149x, @NonNull InterfaceC4014j0 interfaceC4014j0) {
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        if (lifecycle.getState() == AbstractC4126q.b.DESTROYED) {
            return;
        }
        C3979g c3979g = new C3979g(str, interfaceC4014j0, lifecycle);
        C3985m c3985mPut = this.f22058n.put(str, new C3985m(lifecycle, interfaceC4014j0, c3979g));
        if (c3985mPut != null) {
            c3985mPut.m18226c();
        }
        if (m18064R0(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + interfaceC4014j0);
        }
        lifecycle.mo18743a(c3979g);
    }

    /* renamed from: I */
    public void m18104I() {
        this.f22037M = true;
        m18156f0(true);
        m18150c0();
        m18198w();
        m18140X(-1);
        Object obj = this.f22068x;
        if (obj instanceof InterfaceC0151c) {
            ((InterfaceC0151c) obj).removeOnTrimMemoryListener(this.f22063s);
        }
        Object obj2 = this.f22068x;
        if (obj2 instanceof InterfaceC0150b) {
            ((InterfaceC0150b) obj2).removeOnConfigurationChangedListener(this.f22062r);
        }
        Object obj3 = this.f22068x;
        if (obj3 instanceof InterfaceC3748r) {
            ((InterfaceC3748r) obj3).removeOnMultiWindowModeChangedListener(this.f22064t);
        }
        Object obj4 = this.f22068x;
        if (obj4 instanceof InterfaceC3749s) {
            ((InterfaceC3749s) obj4).removeOnPictureInPictureModeChangedListener(this.f22065u);
        }
        Object obj5 = this.f22068x;
        if ((obj5 instanceof InterfaceC46103x) && this.f22070z == null) {
            ((InterfaceC46103x) obj5).removeMenuProvider(this.f22066v);
        }
        this.f22068x = null;
        this.f22069y = null;
        this.f22070z = null;
        if (this.f22051g != null) {
            this.f22054j.remove();
            this.f22051g = null;
        }
        AbstractC26144b<Intent> abstractC26144b = this.f22030F;
        if (abstractC26144b != null) {
            abstractC26144b.mo18043c();
            this.f22031G.mo18043c();
            this.f22032H.mo18043c();
        }
    }

    /* renamed from: I0 */
    public Fragment m18105I0() {
        return this.f22025A;
    }

    /* renamed from: I1 */
    public void m18106I1(@NonNull Fragment fragment, @NonNull AbstractC4126q.b bVar) {
        if (fragment.equals(m18166k0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: J */
    public void m18107J() {
        m18140X(1);
    }

    @NonNull
    /* renamed from: J0 */
    public InterfaceC4040w0 m18108J0() {
        InterfaceC4040w0 interfaceC4040w0 = this.f22028D;
        if (interfaceC4040w0 != null) {
            return interfaceC4040w0;
        }
        Fragment fragment = this.f22070z;
        return fragment != null ? fragment.mFragmentManager.m18108J0() : this.f22029E;
    }

    /* renamed from: J1 */
    public void m18109J1(Fragment fragment) {
        if (fragment == null || (fragment.equals(m18166k0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f22025A;
            this.f22025A = fragment;
            m18127Q(fragment2);
            m18127Q(this.f22025A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: K */
    public void m18110K(boolean z14) {
        if (z14 && (this.f22068x instanceof InterfaceC0151c)) {
            m18120N1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z14) {
                    fragment.mChildFragmentManager.m18110K(true);
                }
            }
        }
    }

    /* renamed from: K0 */
    public C56963b.c m18111K0() {
        return this.f22043S;
    }

    /* renamed from: K1 */
    public final void m18112K1(@NonNull Fragment fragment) {
        ViewGroup viewGroupM18081A0 = m18081A0(fragment);
        if (viewGroupM18081A0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupM18081A0.getTag(C3954R.id.visible_removing_fragment_view_tag) == null) {
            viewGroupM18081A0.setTag(C3954R.id.visible_removing_fragment_view_tag, fragment);
        }
        ((Fragment) viewGroupM18081A0.getTag(C3954R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
    }

    /* renamed from: L */
    public void m18113L(boolean z14, boolean z15) {
        if (z15 && (this.f22068x instanceof InterfaceC3748r)) {
            m18120N1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z14);
                if (z15) {
                    fragment.mChildFragmentManager.m18113L(z14, true);
                }
            }
        }
    }

    /* renamed from: L1 */
    public void m18114L1(@NonNull Fragment fragment) {
        if (m18064R0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* renamed from: M */
    public void m18115M(@NonNull Fragment fragment) {
        Iterator<InterfaceC4012i0> it = this.f22061q.iterator();
        while (it.hasNext()) {
            it.next().mo18053a(this, fragment);
        }
    }

    @NonNull
    /* renamed from: M0 */
    public C4098h1 m18116M0(@NonNull Fragment fragment) {
        return this.f22042R.m18324w3(fragment);
    }

    /* renamed from: M1 */
    public final void m18117M1() {
        Iterator<C4016k0> it = this.f22047c.m18363k().iterator();
        while (it.hasNext()) {
            m18157f1(it.next());
        }
    }

    /* renamed from: N */
    public void m18118N() {
        for (Fragment fragment : this.f22047c.m18364l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.m18118N();
            }
        }
    }

    /* renamed from: N0 */
    public void m18119N0() {
        m18156f0(true);
        if (!f22024V || this.f22052h == null) {
            if (this.f22054j.getIsEnabled()) {
                if (m18064R0(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                m18164j1();
                return;
            } else {
                if (m18064R0(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                this.f22051g.m4808l();
                return;
            }
        }
        if (!this.f22059o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(m18190t0(this.f22052h));
            Iterator<InterfaceC3986n> it = this.f22059o.iterator();
            while (it.hasNext()) {
                InterfaceC3986n next = it.next();
                Iterator it4 = linkedHashSet.iterator();
                while (it4.hasNext()) {
                    next.m18230d((Fragment) it4.next(), true);
                }
            }
        }
        Iterator<AbstractC4020m0.a> it5 = this.f22052h.f22227c.iterator();
        while (it5.hasNext()) {
            Fragment fragment = it5.next().f22245b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator<AbstractC4038v0> it6 = m18206z(new ArrayList<>(Collections.singletonList(this.f22052h)), 0, 1).iterator();
        while (it6.hasNext()) {
            it6.next().m18476f();
        }
        Iterator<AbstractC4020m0.a> it7 = this.f22052h.f22227c.iterator();
        while (it7.hasNext()) {
            Fragment fragment2 = it7.next().f22245b;
            if (fragment2 != null && fragment2.mContainer == null) {
                m18080A(fragment2).m18340m();
            }
        }
        this.f22052h = null;
        m18126P1();
        if (m18064R0(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + this.f22054j.getIsEnabled() + " for  FragmentManager " + this);
        }
    }

    /* renamed from: N1 */
    public final void m18120N1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C4032s0("FragmentManager"));
        AbstractC4037v<?> abstractC4037v = this.f22068x;
        if (abstractC4037v != null) {
            try {
                abstractC4037v.mo18054i("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e14) {
                Log.e("FragmentManager", "Failed dumping state", e14);
                throw runtimeException;
            }
        }
        try {
            m18148b0("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e15) {
            Log.e("FragmentManager", "Failed dumping state", e15);
            throw runtimeException;
        }
    }

    /* renamed from: O */
    public boolean m18121O(@NonNull MenuItem menuItem) {
        if (this.f22067w < 1) {
            return false;
        }
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O0 */
    public void m18122O0(@NonNull Fragment fragment) {
        if (m18064R0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        m18112K1(fragment);
    }

    /* renamed from: O1 */
    public void m18123O1(@NonNull AbstractC3984l abstractC3984l) {
        this.f22060p.m18541p(abstractC3984l);
    }

    /* renamed from: P */
    public void m18124P(@NonNull Menu menu) {
        if (this.f22067w < 1) {
            return;
        }
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    /* renamed from: P0 */
    public void m18125P0(@NonNull Fragment fragment) {
        if (fragment.mAdded && m18131S0(fragment)) {
            this.f22034J = true;
        }
    }

    /* renamed from: P1 */
    public final void m18126P1() {
        synchronized (this.f22045a) {
            try {
                if (!this.f22045a.isEmpty()) {
                    this.f22054j.setEnabled(true);
                    if (m18064R0(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z14 = m18199w0() > 0 && m18139W0(this.f22070z);
                if (m18064R0(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z14);
                }
                this.f22054j.setEnabled(z14);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: Q */
    public final void m18127Q(Fragment fragment) {
        if (fragment == null || !fragment.equals(m18166k0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    /* renamed from: Q0 */
    public boolean m18128Q0() {
        return this.f22037M;
    }

    /* renamed from: R */
    public void m18129R() {
        m18140X(5);
    }

    /* renamed from: S */
    public void m18130S(boolean z14, boolean z15) {
        if (z15 && (this.f22068x instanceof InterfaceC3749s)) {
            m18120N1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z14);
                if (z15) {
                    fragment.mChildFragmentManager.m18130S(z14, true);
                }
            }
        }
    }

    /* renamed from: S0 */
    public final boolean m18131S0(@NonNull Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.m18189t();
    }

    /* renamed from: T */
    public boolean m18132T(@NonNull Menu menu) {
        boolean z14 = false;
        if (this.f22067w < 1) {
            return false;
        }
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null && m18137V0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z14 = true;
            }
        }
        return z14;
    }

    /* renamed from: T0 */
    public final boolean m18133T0() {
        Fragment fragment = this.f22070z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f22070z.getParentFragmentManager().m18133T0();
    }

    /* renamed from: U */
    public void m18134U() {
        m18126P1();
        m18127Q(this.f22025A);
    }

    /* renamed from: U0 */
    public boolean m18135U0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    /* renamed from: V */
    public void m18136V() {
        this.f22035K = false;
        this.f22036L = false;
        this.f22042R.m18327z3(false);
        m18140X(7);
    }

    /* renamed from: V0 */
    public boolean m18137V0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    /* renamed from: W */
    public void m18138W() {
        this.f22035K = false;
        this.f22036L = false;
        this.f22042R.m18327z3(false);
        m18140X(5);
    }

    /* renamed from: W0 */
    public boolean m18139W0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.m18105I0()) && m18139W0(fragmentManager.f22070z);
    }

    /* renamed from: X */
    public final void m18140X(int i14) {
        try {
            this.f22046b = true;
            this.f22047c.m18356d(i14);
            m18151c1(i14, false);
            Iterator<AbstractC4038v0> it = m18204y().iterator();
            while (it.hasNext()) {
                it.next().m18485q();
            }
            this.f22046b = false;
            m18156f0(true);
        } catch (Throwable th4) {
            this.f22046b = false;
            throw th4;
        }
    }

    /* renamed from: X0 */
    public boolean m18141X0(int i14) {
        return this.f22067w >= i14;
    }

    /* renamed from: Y */
    public void m18142Y() {
        this.f22036L = true;
        this.f22042R.m18327z3(true);
        m18140X(4);
    }

    /* renamed from: Y0 */
    public boolean m18143Y0() {
        return this.f22035K || this.f22036L;
    }

    /* renamed from: Z */
    public void m18144Z() {
        m18140X(2);
    }

    /* renamed from: Z0 */
    public void m18145Z0(@NonNull Fragment fragment, @NonNull String[] strArr, int i14) {
        if (this.f22032H == null) {
            this.f22068x.m18463l(fragment, strArr, i14);
            return;
        }
        this.f22033I.addLast(new LaunchedFragmentInfo(fragment.mWho, i14));
        this.f22032H.m77483a(strArr);
    }

    /* renamed from: a0 */
    public final void m18146a0() {
        if (this.f22038N) {
            this.f22038N = false;
            m18117M1();
        }
    }

    /* renamed from: a1 */
    public void m18147a1(@NonNull Fragment fragment, @NonNull Intent intent, int i14, Bundle bundle) {
        if (this.f22030F == null) {
            this.f22068x.m18464n(fragment, intent, i14, bundle);
            return;
        }
        this.f22033I.addLast(new LaunchedFragmentInfo(fragment.mWho, i14));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f22030F.m77483a(intent);
    }

    /* renamed from: b0 */
    public void m18148b0(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f22047c.m18357e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f22049e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i14 = 0; i14 < size; i14++) {
                Fragment fragment = this.f22049e.get(i14);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i14);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f22048d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i15 = 0; i15 < size2; i15++) {
                C3995a c3995a = this.f22048d.get(i15);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i15);
                printWriter.print(": ");
                printWriter.println(c3995a.toString());
                c3995a.m18242D(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f22055k.get());
        synchronized (this.f22045a) {
            try {
                int size3 = this.f22045a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i16 = 0; i16 < size3; i16++) {
                        InterfaceC3987o interfaceC3987o = this.f22045a.get(i16);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i16);
                        printWriter.print(": ");
                        printWriter.println(interfaceC3987o);
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f22068x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f22069y);
        if (this.f22070z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f22070z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f22067w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f22035K);
        printWriter.print(" mStopped=");
        printWriter.print(this.f22036L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f22037M);
        if (this.f22034J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f22034J);
        }
    }

    /* renamed from: b1 */
    public void m18149b1(@NonNull Fragment fragment, @NonNull IntentSender intentSender, int i14, Intent intent, int i15, int i16, int i17, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.f22031G == null) {
            this.f22068x.m18465o(fragment, intentSender, i14, intent, i15, i16, i17, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (m18064R0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        IntentSenderRequest intentSenderRequestM4792a = new IntentSenderRequest.C1521a(intentSender).m4793b(intent).m4794c(i16, i15).m4792a();
        this.f22033I.addLast(new LaunchedFragmentInfo(fragment.mWho, i14));
        if (m18064R0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.f22031G.m77483a(intentSenderRequestM4792a);
    }

    /* renamed from: c0 */
    public final void m18150c0() {
        Iterator<AbstractC4038v0> it = m18204y().iterator();
        while (it.hasNext()) {
            it.next().m18485q();
        }
    }

    /* renamed from: c1 */
    public void m18151c1(int i14, boolean z14) {
        AbstractC4037v<?> abstractC4037v;
        if (this.f22068x == null && i14 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z14 || i14 != this.f22067w) {
            this.f22067w = i14;
            this.f22047c.m18372t();
            m18117M1();
            if (this.f22034J && (abstractC4037v = this.f22068x) != null && this.f22067w == 7) {
                abstractC4037v.mo18058p();
                this.f22034J = false;
            }
        }
    }

    /* renamed from: d0 */
    public void m18152d0(@NonNull InterfaceC3987o interfaceC3987o, boolean z14) {
        if (!z14) {
            if (this.f22068x == null) {
                if (!this.f22037M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m18192u();
        }
        synchronized (this.f22045a) {
            try {
                if (this.f22068x == null) {
                    if (!z14) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f22045a.add(interfaceC3987o);
                    m18091D1();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: d1 */
    public void m18153d1() {
        if (this.f22068x == null) {
            return;
        }
        this.f22035K = false;
        this.f22036L = false;
        this.f22042R.m18327z3(false);
        for (Fragment fragment : this.f22047c.m18367o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* renamed from: e0 */
    public final void m18154e0(boolean z14) {
        if (this.f22046b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f22068x == null) {
            if (!this.f22037M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f22068x.getHandler().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z14) {
            m18192u();
        }
        if (this.f22039O == null) {
            this.f22039O = new ArrayList<>();
            this.f22040P = new ArrayList<>();
        }
    }

    /* renamed from: e1 */
    public final void m18155e1(@NonNull FragmentContainerView fragmentContainerView) {
        View view;
        for (C4016k0 c4016k0 : this.f22047c.m18363k()) {
            Fragment fragmentM18338k = c4016k0.m18338k();
            if (fragmentM18338k.mContainerId == fragmentContainerView.getId() && (view = fragmentM18338k.mView) != null && view.getParent() == null) {
                fragmentM18338k.mContainer = fragmentContainerView;
                c4016k0.m18329b();
                c4016k0.m18340m();
            }
        }
    }

    /* renamed from: f0 */
    public boolean m18156f0(boolean z14) {
        m18154e0(z14);
        boolean z15 = false;
        while (m18193u0(this.f22039O, this.f22040P)) {
            z15 = true;
            this.f22046b = true;
            try {
                m18188s1(this.f22039O, this.f22040P);
            } finally {
                m18195v();
            }
        }
        m18126P1();
        m18146a0();
        this.f22047c.m18354b();
        return z15;
    }

    /* renamed from: f1 */
    public void m18157f1(@NonNull C4016k0 c4016k0) {
        Fragment fragmentM18338k = c4016k0.m18338k();
        if (fragmentM18338k.mDeferStart) {
            if (this.f22046b) {
                this.f22038N = true;
            } else {
                fragmentM18338k.mDeferStart = false;
                c4016k0.m18340m();
            }
        }
    }

    /* renamed from: g0 */
    public void m18158g0(@NonNull InterfaceC3987o interfaceC3987o, boolean z14) {
        if (z14 && (this.f22068x == null || this.f22037M)) {
            return;
        }
        m18154e0(z14);
        if (interfaceC3987o.mo18231a(this.f22039O, this.f22040P)) {
            this.f22046b = true;
            try {
                m18188s1(this.f22039O, this.f22040P);
            } finally {
                m18195v();
            }
        }
        m18126P1();
        m18146a0();
        this.f22047c.m18354b();
    }

    /* renamed from: g1 */
    public void m18159g1() {
        m18152d0(new C3988p(null, -1, 0), false);
    }

    /* renamed from: h1 */
    public void m18160h1(int i14, int i15, boolean z14) {
        if (i14 >= 0) {
            m18152d0(new C3988p(null, i14, i15), z14);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i14);
    }

    /* renamed from: i0 */
    public final void m18161i0(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i14, int i15) {
        boolean z14 = arrayList.get(i14).f22242r;
        ArrayList<Fragment> arrayList3 = this.f22041Q;
        if (arrayList3 == null) {
            this.f22041Q = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f22041Q.addAll(this.f22047c.m18367o());
        Fragment fragmentM18105I0 = m18105I0();
        boolean z15 = false;
        for (int i16 = i14; i16 < i15; i16++) {
            C3995a c3995a = arrayList.get(i16);
            fragmentM18105I0 = !arrayList2.get(i16).booleanValue() ? c3995a.m18246H(this.f22041Q, fragmentM18105I0) : c3995a.m18249K(this.f22041Q, fragmentM18105I0);
            z15 = z15 || c3995a.f22233i;
        }
        this.f22041Q.clear();
        if (!z14 && this.f22067w >= 1) {
            for (int i17 = i14; i17 < i15; i17++) {
                Iterator<AbstractC4020m0.a> it = arrayList.get(i17).f22227c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f22245b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f22047c.m18370r(m18080A(fragment));
                    }
                }
            }
        }
        m18073h0(arrayList, arrayList2, i14, i15);
        boolean zBooleanValue = arrayList2.get(i15 - 1).booleanValue();
        if (z15 && !this.f22059o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<C3995a> it4 = arrayList.iterator();
            while (it4.hasNext()) {
                linkedHashSet.addAll(m18190t0(it4.next()));
            }
            if (this.f22052h == null) {
                Iterator<InterfaceC3986n> it5 = this.f22059o.iterator();
                while (it5.hasNext()) {
                    InterfaceC3986n next = it5.next();
                    Iterator it6 = linkedHashSet.iterator();
                    while (it6.hasNext()) {
                        next.m18227a((Fragment) it6.next(), zBooleanValue);
                    }
                }
                Iterator<InterfaceC3986n> it7 = this.f22059o.iterator();
                while (it7.hasNext()) {
                    InterfaceC3986n next2 = it7.next();
                    Iterator it8 = linkedHashSet.iterator();
                    while (it8.hasNext()) {
                        next2.m18230d((Fragment) it8.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i18 = i14; i18 < i15; i18++) {
            C3995a c3995a2 = arrayList.get(i18);
            if (zBooleanValue) {
                for (int size = c3995a2.f22227c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = c3995a2.f22227c.get(size).f22245b;
                    if (fragment2 != null) {
                        m18080A(fragment2).m18340m();
                    }
                }
            } else {
                Iterator<AbstractC4020m0.a> it9 = c3995a2.f22227c.iterator();
                while (it9.hasNext()) {
                    Fragment fragment3 = it9.next().f22245b;
                    if (fragment3 != null) {
                        m18080A(fragment3).m18340m();
                    }
                }
            }
        }
        m18151c1(this.f22067w, true);
        for (AbstractC4038v0 abstractC4038v0 : m18206z(arrayList, i14, i15)) {
            abstractC4038v0.m18473B(zBooleanValue);
            abstractC4038v0.m18490x();
            abstractC4038v0.m18482n();
        }
        while (i14 < i15) {
            C3995a c3995a3 = arrayList.get(i14);
            if (arrayList2.get(i14).booleanValue() && c3995a3.f22125v >= 0) {
                c3995a3.f22125v = -1;
            }
            c3995a3.m18248J();
            i14++;
        }
        if (z15) {
            m18194u1();
        }
    }

    /* renamed from: i1 */
    public void m18162i1(String str, int i14) {
        m18152d0(new C3988p(str, -1, i14), false);
    }

    /* renamed from: j0 */
    public boolean m18163j0() {
        boolean zM18156f0 = m18156f0(true);
        m18187s0();
        return zM18156f0;
    }

    /* renamed from: j1 */
    public boolean m18164j1() {
        return m18170l1(null, -1, 0);
    }

    /* renamed from: k */
    public void m18165k(C3995a c3995a) {
        this.f22048d.add(c3995a);
    }

    /* renamed from: k0 */
    public Fragment m18166k0(@NonNull String str) {
        return this.f22047c.m18358f(str);
    }

    /* renamed from: k1 */
    public boolean m18167k1(int i14, int i15) {
        if (i14 >= 0) {
            return m18170l1(null, i14, i15);
        }
        throw new IllegalArgumentException("Bad id: " + i14);
    }

    /* renamed from: l */
    public C4016k0 m18168l(@NonNull Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            C56963b.m177594f(fragment, str);
        }
        if (m18064R0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        C4016k0 c4016k0M18080A = m18080A(fragment);
        fragment.mFragmentManager = this;
        this.f22047c.m18370r(c4016k0M18080A);
        if (!fragment.mDetached) {
            this.f22047c.m18353a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (m18131S0(fragment)) {
                this.f22034J = true;
            }
        }
        return c4016k0M18080A;
    }

    /* renamed from: l0 */
    public final int m18169l0(String str, int i14, boolean z14) {
        if (this.f22048d.isEmpty()) {
            return -1;
        }
        if (str == null && i14 < 0) {
            if (z14) {
                return 0;
            }
            return this.f22048d.size() - 1;
        }
        int size = this.f22048d.size() - 1;
        while (size >= 0) {
            C3995a c3995a = this.f22048d.get(size);
            if ((str != null && str.equals(c3995a.m18247I())) || (i14 >= 0 && i14 == c3995a.f22125v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z14) {
            if (size == this.f22048d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C3995a c3995a2 = this.f22048d.get(size - 1);
            if ((str == null || !str.equals(c3995a2.m18247I())) && (i14 < 0 || i14 != c3995a2.f22125v)) {
                break;
            }
            size--;
        }
        return size;
    }

    /* renamed from: l1 */
    public final boolean m18170l1(String str, int i14, int i15) {
        m18156f0(false);
        m18154e0(true);
        Fragment fragment = this.f22025A;
        if (fragment != null && i14 < 0 && str == null && fragment.getChildFragmentManager().m18164j1()) {
            return true;
        }
        boolean zM18172m1 = m18172m1(this.f22039O, this.f22040P, str, i14, i15);
        if (zM18172m1) {
            this.f22046b = true;
            try {
                m18188s1(this.f22039O, this.f22040P);
            } finally {
                m18195v();
            }
        }
        m18126P1();
        m18146a0();
        this.f22047c.m18354b();
        return zM18172m1;
    }

    /* renamed from: m */
    public void m18171m(@NonNull InterfaceC4012i0 interfaceC4012i0) {
        this.f22061q.add(interfaceC4012i0);
    }

    /* renamed from: m1 */
    public boolean m18172m1(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2, String str, int i14, int i15) {
        int iM18169l0 = m18169l0(str, i14, (i15 & 1) != 0);
        if (iM18169l0 < 0) {
            return false;
        }
        for (int size = this.f22048d.size() - 1; size >= iM18169l0; size--) {
            arrayList.add(this.f22048d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* renamed from: n */
    public void m18173n(@NonNull Fragment fragment) {
        this.f22042R.m18317o3(fragment);
    }

    /* renamed from: n0 */
    public Fragment m18174n0(int i14) {
        return this.f22047c.m18359g(i14);
    }

    /* renamed from: n1 */
    public boolean m18175n1(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (m18064R0(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + this.f22045a);
        }
        if (this.f22048d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            return false;
        }
        ArrayList<C3995a> arrayList3 = this.f22048d;
        C3995a c3995a = arrayList3.get(arrayList3.size() - 1);
        this.f22052h = c3995a;
        Iterator<AbstractC4020m0.a> it = c3995a.f22227c.iterator();
        while (it.hasNext()) {
            Fragment fragment = it.next().f22245b;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return m18172m1(arrayList, arrayList2, null, -1, 0);
    }

    /* renamed from: o */
    public int m18176o() {
        return this.f22055k.getAndIncrement();
    }

    /* renamed from: o0 */
    public Fragment m18177o0(String str) {
        return this.f22047c.m18360h(str);
    }

    /* renamed from: o1 */
    public void m18178o1() {
        m18152d0(new C3989q(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public void m18179p(@NonNull AbstractC4037v<?> abstractC4037v, @NonNull AbstractC4031s abstractC4031s, Fragment fragment) {
        String str;
        if (this.f22068x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f22068x = abstractC4037v;
        this.f22069y = abstractC4031s;
        this.f22070z = fragment;
        if (fragment != null) {
            m18171m(new C3980h(fragment));
        } else if (abstractC4037v instanceof InterfaceC4012i0) {
            m18171m((InterfaceC4012i0) abstractC4037v);
        }
        if (this.f22070z != null) {
            m18126P1();
        }
        if (abstractC4037v instanceof InterfaceC1528w) {
            InterfaceC1528w interfaceC1528w = (InterfaceC1528w) abstractC4037v;
            C1525t onBackPressedDispatcher = interfaceC1528w.getOnBackPressedDispatcher();
            this.f22051g = onBackPressedDispatcher;
            InterfaceC4149x interfaceC4149x = interfaceC1528w;
            if (fragment != null) {
                interfaceC4149x = fragment;
            }
            onBackPressedDispatcher.m4805i(interfaceC4149x, this.f22054j);
        }
        if (fragment != null) {
            this.f22042R = fragment.mFragmentManager.m18202x0(fragment);
        } else if (abstractC4037v instanceof InterfaceC4101i1) {
            this.f22042R = C4010h0.m18315u3(((InterfaceC4101i1) abstractC4037v).getViewModelStore());
        } else {
            this.f22042R = new C4010h0(false);
        }
        this.f22042R.m18327z3(m18143Y0());
        this.f22047c.m18351A(this.f22042R);
        Object obj = this.f22068x;
        if ((obj instanceof InterfaceC78944e) && fragment == null) {
            C78942c savedStateRegistry = ((InterfaceC78944e) obj).getSavedStateRegistry();
            savedStateRegistry.m247837h("android:support:fragments", new C78942c.c() { // from class: androidx.fragment.app.e0
                @Override // p695w7.C78942c.c
                public final Bundle saveState() {
                    return this.f22183a.m18208z1();
                }
            });
            Bundle bundleM247832b = savedStateRegistry.m247832b("android:support:fragments");
            if (bundleM247832b != null) {
                m18203x1(bundleM247832b);
            }
        }
        Object obj2 = this.f22068x;
        if (obj2 instanceof InterfaceC26146d) {
            AbstractC26145c activityResultRegistry = ((InterfaceC26146d) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f22030F = activityResultRegistry.m77492j(str2 + "StartActivityForResult", new C28658m(), new C3981i());
            this.f22031G = activityResultRegistry.m77492j(str2 + "StartIntentSenderForResult", new C3983k(), new C3982j());
            this.f22032H = activityResultRegistry.m77492j(str2 + "RequestPermissions", new C28656k(), new C3973a());
        }
        Object obj3 = this.f22068x;
        if (obj3 instanceof InterfaceC0150b) {
            ((InterfaceC0150b) obj3).addOnConfigurationChangedListener(this.f22062r);
        }
        Object obj4 = this.f22068x;
        if (obj4 instanceof InterfaceC0151c) {
            ((InterfaceC0151c) obj4).addOnTrimMemoryListener(this.f22063s);
        }
        Object obj5 = this.f22068x;
        if (obj5 instanceof InterfaceC3748r) {
            ((InterfaceC3748r) obj5).addOnMultiWindowModeChangedListener(this.f22064t);
        }
        Object obj6 = this.f22068x;
        if (obj6 instanceof InterfaceC3749s) {
            ((InterfaceC3749s) obj6).addOnPictureInPictureModeChangedListener(this.f22065u);
        }
        Object obj7 = this.f22068x;
        if ((obj7 instanceof InterfaceC46103x) && fragment == null) {
            ((InterfaceC46103x) obj7).addMenuProvider(this.f22066v);
        }
    }

    /* renamed from: p0 */
    public Fragment m18180p0(@NonNull String str) {
        return this.f22047c.m18361i(str);
    }

    /* renamed from: p1 */
    public void m18181p1(@NonNull Bundle bundle, @NonNull String str, @NonNull Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            m18120N1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    /* renamed from: q */
    public void m18182q(@NonNull Fragment fragment) {
        if (m18064R0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f22047c.m18353a(fragment);
            if (m18064R0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (m18131S0(fragment)) {
                this.f22034J = true;
            }
        }
    }

    /* renamed from: q1 */
    public void m18183q1(@NonNull AbstractC3984l abstractC3984l, boolean z14) {
        this.f22060p.m18540o(abstractC3984l, z14);
    }

    @NonNull
    /* renamed from: r */
    public AbstractC4020m0 m18184r() {
        return new C3995a(this);
    }

    /* renamed from: r1 */
    public void m18185r1(@NonNull Fragment fragment) {
        if (m18064R0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f22047c.m18373u(fragment);
        if (m18131S0(fragment)) {
            this.f22034J = true;
        }
        fragment.mRemoving = true;
        m18112K1(fragment);
    }

    /* renamed from: s */
    public void m18186s() {
        C3995a c3995a = this.f22052h;
        if (c3995a != null) {
            c3995a.f22124u = false;
            c3995a.m18389t(true, new Runnable() { // from class: androidx.fragment.app.f0
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentManager.m18067c(this.f22186d);
                }
            });
            this.f22052h.mo18250i();
            m18163j0();
        }
    }

    /* renamed from: s0 */
    public final void m18187s0() {
        Iterator<AbstractC4038v0> it = m18204y().iterator();
        while (it.hasNext()) {
            it.next().m18486r();
        }
    }

    /* renamed from: s1 */
    public final void m18188s1(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i14 = 0;
        int i15 = 0;
        while (i14 < size) {
            if (!arrayList.get(i14).f22242r) {
                if (i15 != i14) {
                    m18161i0(arrayList, arrayList2, i15, i14);
                }
                i15 = i14 + 1;
                if (arrayList2.get(i14).booleanValue()) {
                    while (i15 < size && arrayList2.get(i15).booleanValue() && !arrayList.get(i15).f22242r) {
                        i15++;
                    }
                }
                m18161i0(arrayList, arrayList2, i14, i15);
                i14 = i15 - 1;
            }
            i14++;
        }
        if (i15 != size) {
            m18161i0(arrayList, arrayList2, i15, size);
        }
    }

    /* renamed from: t */
    public boolean m18189t() {
        boolean zM18131S0 = false;
        for (Fragment fragment : this.f22047c.m18364l()) {
            if (fragment != null) {
                zM18131S0 = m18131S0(fragment);
            }
            if (zM18131S0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t0 */
    public Set<Fragment> m18190t0(@NonNull C3995a c3995a) {
        HashSet hashSet = new HashSet();
        for (int i14 = 0; i14 < c3995a.f22227c.size(); i14++) {
            Fragment fragment = c3995a.f22227c.get(i14).f22245b;
            if (fragment != null && c3995a.f22233i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    /* renamed from: t1 */
    public void m18191t1(@NonNull Fragment fragment) {
        this.f22042R.m18326y3(fragment);
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder(128);
        sb4.append("FragmentManager{");
        sb4.append(Integer.toHexString(System.identityHashCode(this)));
        sb4.append(" in ");
        Fragment fragment = this.f22070z;
        if (fragment != null) {
            sb4.append(fragment.getClass().getSimpleName());
            sb4.append("{");
            sb4.append(Integer.toHexString(System.identityHashCode(this.f22070z)));
            sb4.append("}");
        } else {
            AbstractC4037v<?> abstractC4037v = this.f22068x;
            if (abstractC4037v != null) {
                sb4.append(abstractC4037v.getClass().getSimpleName());
                sb4.append("{");
                sb4.append(Integer.toHexString(System.identityHashCode(this.f22068x)));
                sb4.append("}");
            } else {
                sb4.append("null");
            }
        }
        sb4.append("}}");
        return sb4.toString();
    }

    /* renamed from: u */
    public final void m18192u() {
        if (m18143Y0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* renamed from: u0 */
    public final boolean m18193u0(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        synchronized (this.f22045a) {
            if (this.f22045a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f22045a.size();
                boolean zMo18231a = false;
                for (int i14 = 0; i14 < size; i14++) {
                    zMo18231a |= this.f22045a.get(i14).mo18231a(arrayList, arrayList2);
                }
                return zMo18231a;
            } finally {
                this.f22045a.clear();
                this.f22068x.getHandler().removeCallbacks(this.f22044T);
            }
        }
    }

    /* renamed from: u1 */
    public final void m18194u1() {
        for (int i14 = 0; i14 < this.f22059o.size(); i14++) {
            this.f22059o.get(i14).onBackStackChanged();
        }
    }

    /* renamed from: v */
    public final void m18195v() {
        this.f22046b = false;
        this.f22040P.clear();
        this.f22039O.clear();
    }

    @NonNull
    /* renamed from: v0 */
    public List<Fragment> m18196v0() {
        return this.f22047c.m18364l();
    }

    /* renamed from: v1 */
    public void m18197v1(@NonNull String str) {
        m18152d0(new C3990r(str), false);
    }

    /* renamed from: w */
    public final void m18198w() {
        AbstractC4037v<?> abstractC4037v = this.f22068x;
        if (abstractC4037v instanceof InterfaceC4101i1 ? this.f22047c.m18368p().m18325x3() : abstractC4037v.getContext() instanceof Activity ? !((Activity) this.f22068x.getContext()).isChangingConfigurations() : true) {
            Iterator<BackStackState> it = this.f22056l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it4 = it.next().f21974d.iterator();
                while (it4.hasNext()) {
                    this.f22047c.m18368p().m18319q3(it4.next(), false);
                }
            }
        }
    }

    /* renamed from: w0 */
    public int m18199w0() {
        return this.f22048d.size() + (this.f22052h != null ? 1 : 0);
    }

    /* renamed from: w1 */
    public boolean m18200w1(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        BackStackState backStackStateRemove = this.f22056l.remove(str);
        if (backStackStateRemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        Iterator<C3995a> it = arrayList.iterator();
        while (it.hasNext()) {
            C3995a next = it.next();
            if (next.f22126w) {
                Iterator<AbstractC4020m0.a> it4 = next.f22227c.iterator();
                while (it4.hasNext()) {
                    Fragment fragment = it4.next().f22245b;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator<C3995a> it5 = backStackStateRemove.m18035a(this, map).iterator();
        while (true) {
            boolean z14 = false;
            while (it5.hasNext()) {
                if (it5.next().mo18231a(arrayList, arrayList2) || z14) {
                    z14 = true;
                }
            }
            return z14;
        }
    }

    /* renamed from: x */
    public final void m18201x(@NonNull String str) {
        this.f22057m.remove(str);
        if (m18064R0(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    @NonNull
    /* renamed from: x0 */
    public final C4010h0 m18202x0(@NonNull Fragment fragment) {
        return this.f22042R.m18322t3(fragment);
    }

    /* renamed from: x1 */
    public void m18203x1(Parcelable parcelable) {
        C4016k0 c4016k0;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f22068x.getContext().getClassLoader());
                this.f22057m.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f22068x.getContext().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f22047c.m18376x(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.f22047c.m18374v();
        Iterator<String> it = fragmentManagerState.f22099d.iterator();
        while (it.hasNext()) {
            Bundle bundleM18352B = this.f22047c.m18352B(it.next(), null);
            if (bundleM18352B != null) {
                Fragment fragmentM18321s3 = this.f22042R.m18321s3(((FragmentState) bundleM18352B.getParcelable("state")).f22108e);
                if (fragmentM18321s3 != null) {
                    if (m18064R0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentM18321s3);
                    }
                    c4016k0 = new C4016k0(this.f22060p, this.f22047c, fragmentM18321s3, bundleM18352B);
                } else {
                    c4016k0 = new C4016k0(this.f22060p, this.f22047c, this.f22068x.getContext().getClassLoader(), m18084B0(), bundleM18352B);
                }
                Fragment fragmentM18338k = c4016k0.m18338k();
                fragmentM18338k.mSavedFragmentState = bundleM18352B;
                fragmentM18338k.mFragmentManager = this;
                if (m18064R0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentM18338k.mWho + "): " + fragmentM18338k);
                }
                c4016k0.m18342o(this.f22068x.getContext().getClassLoader());
                this.f22047c.m18370r(c4016k0);
                c4016k0.m18347t(this.f22067w);
            }
        }
        for (Fragment fragment : this.f22042R.m18323v3()) {
            if (!this.f22047c.m18355c(fragment.mWho)) {
                if (m18064R0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f22099d);
                }
                this.f22042R.m18326y3(fragment);
                fragment.mFragmentManager = this;
                C4016k0 c4016k02 = new C4016k0(this.f22060p, this.f22047c, fragment);
                c4016k02.m18347t(1);
                c4016k02.m18340m();
                fragment.mRemoving = true;
                c4016k02.m18340m();
            }
        }
        this.f22047c.m18375w(fragmentManagerState.f22100e);
        if (fragmentManagerState.f22101f != null) {
            this.f22048d = new ArrayList<>(fragmentManagerState.f22101f.length);
            int i14 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f22101f;
                if (i14 >= backStackRecordStateArr.length) {
                    break;
                }
                C3995a c3995aM18031b = backStackRecordStateArr[i14].m18031b(this);
                if (m18064R0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i14 + " (index " + c3995aM18031b.f22125v + "): " + c3995aM18031b);
                    PrintWriter printWriter = new PrintWriter(new C4032s0("FragmentManager"));
                    c3995aM18031b.m18243E("  ", printWriter, false);
                    printWriter.close();
                }
                this.f22048d.add(c3995aM18031b);
                i14++;
            }
        } else {
            this.f22048d = new ArrayList<>();
        }
        this.f22055k.set(fragmentManagerState.f22102g);
        String str3 = fragmentManagerState.f22103h;
        if (str3 != null) {
            Fragment fragmentM18166k0 = m18166k0(str3);
            this.f22025A = fragmentM18166k0;
            m18127Q(fragmentM18166k0);
        }
        ArrayList<String> arrayList = fragmentManagerState.f22104i;
        if (arrayList != null) {
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                this.f22056l.put(arrayList.get(i15), fragmentManagerState.f22105j.get(i15));
            }
        }
        this.f22033I = new ArrayDeque<>(fragmentManagerState.f22106k);
    }

    /* renamed from: y */
    public final Set<AbstractC4038v0> m18204y() {
        HashSet hashSet = new HashSet();
        Iterator<C4016k0> it = this.f22047c.m18363k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().m18338k().mContainer;
            if (viewGroup != null) {
                hashSet.add(AbstractC4038v0.m18471v(viewGroup, m18108J0()));
            }
        }
        return hashSet;
    }

    @NonNull
    /* renamed from: y0 */
    public AbstractC4031s m18205y0() {
        return this.f22069y;
    }

    /* renamed from: z */
    public Set<AbstractC4038v0> m18206z(@NonNull ArrayList<C3995a> arrayList, int i14, int i15) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i14 < i15) {
            Iterator<AbstractC4020m0.a> it = arrayList.get(i14).f22227c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f22245b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(AbstractC4038v0.m18470u(viewGroup, this));
                }
            }
            i14++;
        }
        return hashSet;
    }

    /* renamed from: z0 */
    public Fragment m18207z0(@NonNull Bundle bundle, @NonNull String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentM18166k0 = m18166k0(string);
        if (fragmentM18166k0 == null) {
            m18120N1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentM18166k0;
    }

    @NonNull
    /* renamed from: z1 */
    public Bundle m18208z1() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        m18187s0();
        m18150c0();
        m18156f0(true);
        this.f22035K = true;
        this.f22042R.m18327z3(true);
        ArrayList<String> arrayListM18377y = this.f22047c.m18377y();
        HashMap<String, Bundle> mapM18365m = this.f22047c.m18365m();
        if (!mapM18365m.isEmpty()) {
            ArrayList<String> arrayListM18378z = this.f22047c.m18378z();
            int size = this.f22048d.size();
            if (size > 0) {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i14 = 0; i14 < size; i14++) {
                    backStackRecordStateArr[i14] = new BackStackRecordState(this.f22048d.get(i14));
                    if (m18064R0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i14 + ": " + this.f22048d.get(i14));
                    }
                }
            } else {
                backStackRecordStateArr = null;
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f22099d = arrayListM18377y;
            fragmentManagerState.f22100e = arrayListM18378z;
            fragmentManagerState.f22101f = backStackRecordStateArr;
            fragmentManagerState.f22102g = this.f22055k.get();
            Fragment fragment = this.f22025A;
            if (fragment != null) {
                fragmentManagerState.f22103h = fragment.mWho;
            }
            fragmentManagerState.f22104i.addAll(this.f22056l.keySet());
            fragmentManagerState.f22105j.addAll(this.f22056l.values());
            fragmentManagerState.f22106k = new ArrayList<>(this.f22033I);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.f22057m.keySet()) {
                bundle.putBundle("result_" + str, this.f22057m.get(str));
            }
            for (String str2 : mapM18365m.keySet()) {
                bundle.putBundle("fragment_" + str2, mapM18365m.get(str2));
            }
        } else if (m18064R0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new C3972a();

        /* renamed from: d */
        public String f22071d;

        /* renamed from: e */
        public int f22072e;

        /* renamed from: androidx.fragment.app.FragmentManager$LaunchedFragmentInfo$a */
        public class C3972a implements Parcelable.Creator<LaunchedFragmentInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i14) {
                return new LaunchedFragmentInfo[i14];
            }
        }

        public LaunchedFragmentInfo(@NonNull String str, int i14) {
            this.f22071d = str;
            this.f22072e = i14;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeString(this.f22071d);
            parcel.writeInt(this.f22072e);
        }

        public LaunchedFragmentInfo(@NonNull Parcel parcel) {
            this.f22071d = parcel.readString();
            this.f22072e = parcel.readInt();
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$n */
    public interface InterfaceC3986n {
        void onBackStackChanged();

        /* renamed from: b */
        default void m18228b() {
        }

        /* renamed from: c */
        default void m18229c(@NonNull C1502b c1502b) {
        }

        /* renamed from: a */
        default void m18227a(@NonNull Fragment fragment, boolean z14) {
        }

        /* renamed from: d */
        default void m18230d(@NonNull Fragment fragment, boolean z14) {
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$l */
    public static abstract class AbstractC3984l {
        public void onFragmentDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentDetached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentPaused(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentResumed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentStarted(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentStopped(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentViewDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        @Deprecated
        public void onFragmentActivityCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, Bundle bundle) {
        }

        public void onFragmentAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, Bundle bundle) {
        }

        public void onFragmentPreAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentPreCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, Bundle bundle) {
        }

        public void onFragmentSaveInstanceState(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void onFragmentViewCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, Bundle bundle) {
        }
    }
}
