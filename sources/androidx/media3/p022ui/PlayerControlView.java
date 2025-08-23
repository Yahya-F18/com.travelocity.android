package androidx.media3.p022ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4213z;
import androidx.media3.p022ui.InterfaceC4576k0;
import androidx.media3.p022ui.PlayerControlView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import nm3.AbstractC55507l0;
import p034b3.C5939h;
import p200e5.AbstractC23998b0;
import p200e5.C24000c0;
import p200e5.C24002d0;
import p200e5.C24004e0;
import p200e5.C24006f0;
import p200e5.C24024u;
import p200e5.InterfaceC24027x;

/* loaded from: classes12.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: V0 */
    public static final float[] f25217V0;

    /* renamed from: A */
    public final ImageView f25218A;

    /* renamed from: A0 */
    public final Drawable f25219A0;

    /* renamed from: B */
    public final ImageView f25220B;

    /* renamed from: B0 */
    public final Drawable f25221B0;

    /* renamed from: C */
    public final View f25222C;

    /* renamed from: C0 */
    public final String f25223C0;

    /* renamed from: D */
    public final View f25224D;

    /* renamed from: D0 */
    public final String f25225D0;

    /* renamed from: E */
    public final View f25226E;

    /* renamed from: E0 */
    public InterfaceC24027x f25227E0;

    /* renamed from: F */
    public final TextView f25228F;

    /* renamed from: F0 */
    public InterfaceC4532d f25229F0;

    /* renamed from: G */
    public final TextView f25230G;

    /* renamed from: G0 */
    public boolean f25231G0;

    /* renamed from: H */
    public final InterfaceC4576k0 f25232H;

    /* renamed from: H0 */
    public boolean f25233H0;

    /* renamed from: I */
    public final StringBuilder f25234I;

    /* renamed from: I0 */
    public boolean f25235I0;

    /* renamed from: J */
    public final Formatter f25236J;

    /* renamed from: J0 */
    public boolean f25237J0;

    /* renamed from: K */
    public final AbstractC23998b0.b f25238K;

    /* renamed from: K0 */
    public boolean f25239K0;

    /* renamed from: L */
    public final AbstractC23998b0.c f25240L;

    /* renamed from: L0 */
    public boolean f25241L0;

    /* renamed from: M */
    public final Runnable f25242M;

    /* renamed from: M0 */
    public int f25243M0;

    /* renamed from: N */
    public final Drawable f25244N;

    /* renamed from: N0 */
    public int f25245N0;

    /* renamed from: O */
    public final Drawable f25246O;

    /* renamed from: O0 */
    public int f25247O0;

    /* renamed from: P */
    public final Drawable f25248P;

    /* renamed from: P0 */
    public long[] f25249P0;

    /* renamed from: Q */
    public final String f25250Q;

    /* renamed from: Q0 */
    public boolean[] f25251Q0;

    /* renamed from: R */
    public final String f25252R;

    /* renamed from: R0 */
    public long[] f25253R0;

    /* renamed from: S */
    public final String f25254S;

    /* renamed from: S0 */
    public boolean[] f25255S0;

    /* renamed from: T */
    public final Drawable f25256T;

    /* renamed from: T0 */
    public long f25257T0;

    /* renamed from: U */
    public final Drawable f25258U;

    /* renamed from: U0 */
    public boolean f25259U0;

    /* renamed from: V */
    public final float f25260V;

    /* renamed from: W */
    public final float f25261W;

    /* renamed from: d */
    public final C4558b0 f25262d;

    /* renamed from: e */
    public final Resources f25263e;

    /* renamed from: f */
    public final ViewOnClickListenerC4531c f25264f;

    /* renamed from: g */
    public final CopyOnWriteArrayList<InterfaceC4541m> f25265g;

    /* renamed from: h */
    public final RecyclerView f25266h;

    /* renamed from: i */
    public final C4536h f25267i;

    /* renamed from: j */
    public final C4533e f25268j;

    /* renamed from: k */
    public final C4538j f25269k;

    /* renamed from: l */
    public final C4530b f25270l;

    /* renamed from: m */
    public final InterfaceC4578l0 f25271m;

    /* renamed from: n */
    public final PopupWindow f25272n;

    /* renamed from: o */
    public final int f25273o;

    /* renamed from: p */
    public final View f25274p;

    /* renamed from: q */
    public final View f25275q;

    /* renamed from: r */
    public final View f25276r;

    /* renamed from: s */
    public final View f25277s;

    /* renamed from: t */
    public final View f25278t;

    /* renamed from: u */
    public final TextView f25279u;

    /* renamed from: u0 */
    public final String f25280u0;

    /* renamed from: v */
    public final TextView f25281v;

    /* renamed from: v0 */
    public final String f25282v0;

    /* renamed from: w */
    public final ImageView f25283w;

    /* renamed from: w0 */
    public final Drawable f25284w0;

    /* renamed from: x */
    public final ImageView f25285x;

    /* renamed from: x0 */
    public final Drawable f25286x0;

    /* renamed from: y */
    public final View f25287y;

    /* renamed from: y0 */
    public final String f25288y0;

    /* renamed from: z */
    public final ImageView f25289z;

    /* renamed from: z0 */
    public final String f25290z0;

    /* renamed from: androidx.media3.ui.PlayerControlView$b */
    public final class C4530b extends AbstractC4540l {
        public C4530b() {
            super();
        }

        /* renamed from: g */
        public static /* synthetic */ void m21779g(C4530b c4530b, View view) {
            if (PlayerControlView.this.f25227E0 == null || !PlayerControlView.this.f25227E0.mo70634s(29)) {
                return;
            }
            ((InterfaceC24027x) C4197k0.m19260i(PlayerControlView.this.f25227E0)).mo20989m(PlayerControlView.this.f25227E0.mo21005u().mo70556a().mo70590D(1).mo70597K(1, false).mo70589C());
            PlayerControlView.this.f25267i.m21800d(1, PlayerControlView.this.getResources().getString(C4548R.string.exo_track_selection_auto));
            PlayerControlView.this.f25272n.dismiss();
        }

        @Override // androidx.media3.p022ui.PlayerControlView.AbstractC4540l
        /* renamed from: d */
        public void mo21780d(C4537i c4537i) {
            c4537i.f25305d.setText(C4548R.string.exo_track_selection_auto);
            c4537i.f25306e.setVisibility(m21782h(((InterfaceC24027x) C4176a.m19074e(PlayerControlView.this.f25227E0)).mo21005u()) ? 4 : 0);
            c4537i.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.C4530b.m21779g(this.f25479d, view);
                }
            });
        }

        @Override // androidx.media3.p022ui.PlayerControlView.AbstractC4540l
        /* renamed from: f */
        public void mo21781f(String str) {
            PlayerControlView.this.f25267i.m21800d(1, str);
        }

        /* renamed from: h */
        public final boolean m21782h(C24004e0 c24004e0) {
            for (int i14 = 0; i14 < this.f25311d.size(); i14++) {
                if (c24004e0.f84408A.containsKey(this.f25311d.get(i14).f25308a.m70605a())) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: i */
        public void m21783i(List<C4539k> list) {
            this.f25311d = list;
            C24004e0 c24004e0Mo21005u = ((InterfaceC24027x) C4176a.m19074e(PlayerControlView.this.f25227E0)).mo21005u();
            if (list.isEmpty()) {
                PlayerControlView.this.f25267i.m21800d(1, PlayerControlView.this.getResources().getString(C4548R.string.exo_track_selection_none));
                return;
            }
            if (!m21782h(c24004e0Mo21005u)) {
                PlayerControlView.this.f25267i.m21800d(1, PlayerControlView.this.getResources().getString(C4548R.string.exo_track_selection_auto));
                return;
            }
            for (int i14 = 0; i14 < list.size(); i14++) {
                C4539k c4539k = list.get(i14);
                if (c4539k.m21805a()) {
                    PlayerControlView.this.f25267i.m21800d(1, c4539k.f25310c);
                    return;
                }
            }
        }
    }

    /* renamed from: androidx.media3.ui.PlayerControlView$c */
    public final class ViewOnClickListenerC4531c implements InterfaceC24027x.d, InterfaceC4576k0.a, View.OnClickListener, PopupWindow.OnDismissListener {
        public ViewOnClickListenerC4531c() {
        }

        @Override // androidx.media3.p022ui.InterfaceC4576k0.a
        /* renamed from: F */
        public void mo21784F(InterfaceC4576k0 interfaceC4576k0, long j14) {
            if (PlayerControlView.this.f25230G != null) {
                PlayerControlView.this.f25230G.setText(C4197k0.m19285q0(PlayerControlView.this.f25234I, PlayerControlView.this.f25236J, j14));
            }
        }

        @Override // androidx.media3.p022ui.InterfaceC4576k0.a
        /* renamed from: l0 */
        public void mo21785l0(InterfaceC4576k0 interfaceC4576k0, long j14, boolean z14) {
            PlayerControlView.this.f25241L0 = false;
            if (!z14 && PlayerControlView.this.f25227E0 != null) {
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.m21765l0(playerControlView.f25227E0, j14);
            }
            PlayerControlView.this.f25262d.m21930S();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC24027x interfaceC24027x = PlayerControlView.this.f25227E0;
            if (interfaceC24027x == null) {
                return;
            }
            PlayerControlView.this.f25262d.m21930S();
            if (PlayerControlView.this.f25275q == view) {
                if (interfaceC24027x.mo70634s(9)) {
                    interfaceC24027x.mo70622W();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f25274p == view) {
                if (interfaceC24027x.mo70634s(7)) {
                    interfaceC24027x.mo70620O();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f25277s == view) {
                if (interfaceC24027x.mo20974g0() == 4 || !interfaceC24027x.mo70634s(12)) {
                    return;
                }
                interfaceC24027x.mo70616I();
                return;
            }
            if (PlayerControlView.this.f25278t == view) {
                if (interfaceC24027x.mo70634s(11)) {
                    interfaceC24027x.mo70628l0();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f25276r == view) {
                C4197k0.m19312z0(interfaceC24027x, PlayerControlView.this.f25237J0);
                return;
            }
            if (PlayerControlView.this.f25283w == view) {
                if (interfaceC24027x.mo70634s(15)) {
                    interfaceC24027x.mo20980i0(C4213z.m19430a(interfaceC24027x.mo20934G(), PlayerControlView.this.f25247O0));
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f25285x == view) {
                if (interfaceC24027x.mo70634s(14)) {
                    interfaceC24027x.mo21009w(!interfaceC24027x.mo20985k0());
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f25222C == view) {
                PlayerControlView.this.f25262d.m21929R();
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.m21752V(playerControlView.f25267i, PlayerControlView.this.f25222C);
                return;
            }
            if (PlayerControlView.this.f25224D == view) {
                PlayerControlView.this.f25262d.m21929R();
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.m21752V(playerControlView2.f25268j, PlayerControlView.this.f25224D);
            } else if (PlayerControlView.this.f25226E == view) {
                PlayerControlView.this.f25262d.m21929R();
                PlayerControlView playerControlView3 = PlayerControlView.this;
                playerControlView3.m21752V(playerControlView3.f25270l, PlayerControlView.this.f25226E);
            } else if (PlayerControlView.this.f25289z == view) {
                PlayerControlView.this.f25262d.m21929R();
                PlayerControlView playerControlView4 = PlayerControlView.this;
                playerControlView4.m21752V(playerControlView4.f25269k, PlayerControlView.this.f25289z);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (PlayerControlView.this.f25259U0) {
                PlayerControlView.this.f25262d.m21930S();
            }
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onEvents(InterfaceC24027x interfaceC24027x, InterfaceC24027x.c cVar) {
            if (cVar.m70778a(4, 5, 13)) {
                PlayerControlView.this.m21773u0();
            }
            if (cVar.m70778a(4, 5, 7, 13)) {
                PlayerControlView.this.m21775w0();
            }
            if (cVar.m70778a(8, 13)) {
                PlayerControlView.this.m21776x0();
            }
            if (cVar.m70778a(9, 13)) {
                PlayerControlView.this.m21747B0();
            }
            if (cVar.m70778a(8, 9, 11, 0, 16, 17, 13)) {
                PlayerControlView.this.m21772t0();
            }
            if (cVar.m70778a(11, 0, 13)) {
                PlayerControlView.this.m21748C0();
            }
            if (cVar.m70778a(12, 13)) {
                PlayerControlView.this.m21774v0();
            }
            if (cVar.m70778a(2, 13)) {
                PlayerControlView.this.m21749D0();
            }
        }

        @Override // androidx.media3.p022ui.InterfaceC4576k0.a
        /* renamed from: y */
        public void mo21786y(InterfaceC4576k0 interfaceC4576k0, long j14) {
            PlayerControlView.this.f25241L0 = true;
            if (PlayerControlView.this.f25230G != null) {
                PlayerControlView.this.f25230G.setText(C4197k0.m19285q0(PlayerControlView.this.f25234I, PlayerControlView.this.f25236J, j14));
            }
            PlayerControlView.this.f25262d.m21929R();
        }
    }

    @Deprecated
    /* renamed from: androidx.media3.ui.PlayerControlView$d */
    public interface InterfaceC4532d {
        /* renamed from: y */
        void mo21787y(boolean z14);
    }

    /* renamed from: androidx.media3.ui.PlayerControlView$e */
    public final class C4533e extends RecyclerView.AbstractC4670h<C4537i> {

        /* renamed from: d */
        public final String[] f25293d;

        /* renamed from: e */
        public final float[] f25294e;

        /* renamed from: f */
        public int f25295f;

        public C4533e(String[] strArr, float[] fArr) {
            this.f25293d = strArr;
            this.f25294e = fArr;
        }

        /* renamed from: a */
        public static /* synthetic */ void m21788a(C4533e c4533e, int i14, View view) {
            if (i14 != c4533e.f25295f) {
                PlayerControlView.this.setPlaybackSpeed(c4533e.f25294e[i14]);
            }
            PlayerControlView.this.f25272n.dismiss();
        }

        /* renamed from: b */
        public String m21789b() {
            return this.f25293d[this.f25295f];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(C4537i c4537i, final int i14) {
            String[] strArr = this.f25293d;
            if (i14 < strArr.length) {
                c4537i.f25305d.setText(strArr[i14]);
            }
            if (i14 == this.f25295f) {
                c4537i.itemView.setSelected(true);
                c4537i.f25306e.setVisibility(0);
            } else {
                c4537i.itemView.setSelected(false);
                c4537i.f25306e.setVisibility(4);
            }
            c4537i.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.C4533e.m21788a(this.f25480d, i14, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C4537i onCreateViewHolder(ViewGroup viewGroup, int i14) {
            return new C4537i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(C4548R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        /* renamed from: e */
        public void m21792e(float f14) {
            int i14 = 0;
            float f15 = Float.MAX_VALUE;
            int i15 = 0;
            while (true) {
                float[] fArr = this.f25294e;
                if (i14 >= fArr.length) {
                    this.f25295f = i15;
                    return;
                }
                float fAbs = Math.abs(f14 - fArr[i14]);
                if (fAbs < f15) {
                    i15 = i14;
                    f15 = fAbs;
                }
                i14++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        public int getItemCount() {
            return this.f25293d.length;
        }
    }

    /* renamed from: androidx.media3.ui.PlayerControlView$f */
    public interface InterfaceC4534f {
    }

    /* renamed from: androidx.media3.ui.PlayerControlView$g */
    public final class C4535g extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f25297d;

        /* renamed from: e */
        public final TextView f25298e;

        /* renamed from: f */
        public final ImageView f25299f;

        public C4535g(View view) {
            super(view);
            if (C4197k0.f23020a < 26) {
                view.setFocusable(true);
            }
            this.f25297d = (TextView) view.findViewById(C4548R.id.exo_main_text);
            this.f25298e = (TextView) view.findViewById(C4548R.id.exo_sub_text);
            this.f25299f = (ImageView) view.findViewById(C4548R.id.exo_icon);
            view.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PlayerControlView.C4535g c4535g = this.f25482d;
                    PlayerControlView.this.m21762i0(c4535g.getBindingAdapterPosition());
                }
            });
        }
    }

    /* renamed from: androidx.media3.ui.PlayerControlView$h */
    public class C4536h extends RecyclerView.AbstractC4670h<C4535g> {

        /* renamed from: d */
        public final String[] f25301d;

        /* renamed from: e */
        public final String[] f25302e;

        /* renamed from: f */
        public final Drawable[] f25303f;

        public C4536h(String[] strArr, Drawable[] drawableArr) {
            this.f25301d = strArr;
            this.f25302e = new String[strArr.length];
            this.f25303f = drawableArr;
        }

        /* renamed from: a */
        public boolean m21797a() {
            return m21801e(1) || m21801e(0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(C4535g c4535g, int i14) {
            if (m21801e(i14)) {
                c4535g.itemView.setLayoutParams(new RecyclerView.C4679q(-1, -2));
            } else {
                c4535g.itemView.setLayoutParams(new RecyclerView.C4679q(0, 0));
            }
            c4535g.f25297d.setText(this.f25301d[i14]);
            if (this.f25302e[i14] == null) {
                c4535g.f25298e.setVisibility(8);
            } else {
                c4535g.f25298e.setText(this.f25302e[i14]);
            }
            if (this.f25303f[i14] == null) {
                c4535g.f25299f.setVisibility(8);
            } else {
                c4535g.f25299f.setImageDrawable(this.f25303f[i14]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C4535g onCreateViewHolder(ViewGroup viewGroup, int i14) {
            return PlayerControlView.this.new C4535g(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(C4548R.layout.exo_styled_settings_list_item, viewGroup, false));
        }

        /* renamed from: d */
        public void m21800d(int i14, String str) {
            this.f25302e[i14] = str;
        }

        /* renamed from: e */
        public final boolean m21801e(int i14) {
            if (PlayerControlView.this.f25227E0 == null) {
                return false;
            }
            if (i14 == 0) {
                return PlayerControlView.this.f25227E0.mo70634s(13);
            }
            if (i14 != 1) {
                return true;
            }
            return PlayerControlView.this.f25227E0.mo70634s(30) && PlayerControlView.this.f25227E0.mo70634s(29);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        public int getItemCount() {
            return this.f25301d.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        public long getItemId(int i14) {
            return i14;
        }
    }

    /* renamed from: androidx.media3.ui.PlayerControlView$i */
    public static class C4537i extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f25305d;

        /* renamed from: e */
        public final View f25306e;

        public C4537i(View view) {
            super(view);
            if (C4197k0.f23020a < 26) {
                view.setFocusable(true);
            }
            this.f25305d = (TextView) view.findViewById(C4548R.id.exo_text);
            this.f25306e = view.findViewById(C4548R.id.exo_check);
        }
    }

    /* renamed from: androidx.media3.ui.PlayerControlView$k */
    public static final class C4539k {

        /* renamed from: a */
        public final C24006f0.a f25308a;

        /* renamed from: b */
        public final int f25309b;

        /* renamed from: c */
        public final String f25310c;

        public C4539k(C24006f0 c24006f0, int i14, int i15, String str) {
            this.f25308a = c24006f0.m70600a().get(i14);
            this.f25309b = i15;
            this.f25310c = str;
        }

        /* renamed from: a */
        public boolean m21805a() {
            return this.f25308a.m70611g(this.f25309b);
        }
    }

    /* renamed from: androidx.media3.ui.PlayerControlView$l */
    public abstract class AbstractC4540l extends RecyclerView.AbstractC4670h<C4537i> {

        /* renamed from: d */
        public List<C4539k> f25311d = new ArrayList();

        public AbstractC4540l() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m21806a(AbstractC4540l abstractC4540l, InterfaceC24027x interfaceC24027x, C24000c0 c24000c0, C4539k c4539k, View view) {
            abstractC4540l.getClass();
            if (interfaceC24027x.mo70634s(29)) {
                interfaceC24027x.mo20989m(interfaceC24027x.mo21005u().mo70556a().mo70594H(new C24002d0(c24000c0, AbstractC55507l0.m172889B(Integer.valueOf(c4539k.f25309b)))).mo70597K(c4539k.f25308a.m70607c(), false).mo70589C());
                abstractC4540l.mo21781f(c4539k.f25310c);
                PlayerControlView.this.f25272n.dismiss();
            }
        }

        /* renamed from: b */
        public void m21807b() {
            this.f25311d = Collections.EMPTY_LIST;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        /* renamed from: c */
        public void onBindViewHolder(C4537i c4537i, int i14) {
            final InterfaceC24027x interfaceC24027x = PlayerControlView.this.f25227E0;
            if (interfaceC24027x == null) {
                return;
            }
            if (i14 == 0) {
                mo21780d(c4537i);
                return;
            }
            final C4539k c4539k = this.f25311d.get(i14 - 1);
            final C24000c0 c24000c0M70605a = c4539k.f25308a.m70605a();
            boolean z14 = interfaceC24027x.mo21005u().f84408A.get(c24000c0M70605a) != null && c4539k.m21805a();
            c4537i.f25305d.setText(c4539k.f25310c);
            c4537i.f25306e.setVisibility(z14 ? 0 : 4);
            c4537i.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.AbstractC4540l.m21806a(this.f25484d, interfaceC24027x, c24000c0M70605a, c4539k, view);
                }
            });
        }

        /* renamed from: d */
        public abstract void mo21780d(C4537i c4537i);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C4537i onCreateViewHolder(ViewGroup viewGroup, int i14) {
            return new C4537i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(C4548R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        /* renamed from: f */
        public abstract void mo21781f(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        public int getItemCount() {
            if (this.f25311d.isEmpty()) {
                return 0;
            }
            return this.f25311d.size() + 1;
        }
    }

    @Deprecated
    /* renamed from: androidx.media3.ui.PlayerControlView$m */
    public interface InterfaceC4541m {
        /* renamed from: F */
        void mo21809F(int i14);
    }

    static {
        C24024u.m70747a("media3.ui");
        f25217V0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i14, AttributeSet attributeSet2) throws Resources.NotFoundException {
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z24;
        boolean z25;
        ViewOnClickListenerC4531c viewOnClickListenerC4531c;
        boolean z26;
        ImageView imageView;
        TextView textView;
        Context context2;
        boolean z27;
        super(context, attributeSet, i14);
        int resourceId = C4548R.layout.exo_player_control_view;
        this.f25237J0 = true;
        this.f25243M0 = 5000;
        this.f25247O0 = 0;
        this.f25245N0 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4548R.styleable.PlayerControlView, i14, 0);
            try {
                resourceId = typedArrayObtainStyledAttributes.getResourceId(C4548R.styleable.PlayerControlView_controller_layout_id, resourceId);
                this.f25243M0 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.PlayerControlView_show_timeout, this.f25243M0);
                this.f25247O0 = m21716X(typedArrayObtainStyledAttributes, this.f25247O0);
                boolean z28 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerControlView_show_rewind_button, true);
                boolean z29 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerControlView_show_fastforward_button, true);
                boolean z34 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerControlView_show_previous_button, true);
                boolean z35 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerControlView_show_next_button, true);
                boolean z36 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerControlView_show_shuffle_button, false);
                boolean z37 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerControlView_show_subtitle_button, false);
                boolean z38 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerControlView_show_vr_button, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(C4548R.styleable.PlayerControlView_time_bar_min_update_interval, this.f25245N0));
                boolean z39 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerControlView_animation_enabled, true);
                typedArrayObtainStyledAttributes.recycle();
                z24 = z37;
                z25 = z38;
                z14 = z39;
                z17 = z34;
                z18 = z35;
                z19 = z36;
                z15 = z28;
                z16 = z29;
            } catch (Throwable th4) {
                typedArrayObtainStyledAttributes.recycle();
                throw th4;
            }
        } else {
            z14 = true;
            z15 = true;
            z16 = true;
            z17 = true;
            z18 = true;
            z19 = false;
            z24 = false;
            z25 = false;
        }
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        ViewOnClickListenerC4531c viewOnClickListenerC4531c2 = new ViewOnClickListenerC4531c();
        this.f25264f = viewOnClickListenerC4531c2;
        this.f25265g = new CopyOnWriteArrayList<>();
        this.f25238K = new AbstractC23998b0.b();
        this.f25240L = new AbstractC23998b0.c();
        StringBuilder sb4 = new StringBuilder();
        this.f25234I = sb4;
        this.f25236J = new Formatter(sb4, Locale.getDefault());
        this.f25249P0 = new long[0];
        this.f25251Q0 = new boolean[0];
        this.f25253R0 = new long[0];
        this.f25255S0 = new boolean[0];
        this.f25242M = new Runnable() { // from class: androidx.media3.ui.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f25440d.m21775w0();
            }
        };
        this.f25228F = (TextView) findViewById(C4548R.id.exo_duration);
        this.f25230G = (TextView) findViewById(C4548R.id.exo_position);
        ImageView imageView2 = (ImageView) findViewById(C4548R.id.exo_subtitle);
        this.f25289z = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(viewOnClickListenerC4531c2);
        }
        ImageView imageView3 = (ImageView) findViewById(C4548R.id.exo_fullscreen);
        this.f25218A = imageView3;
        m21719b0(imageView3, new View.OnClickListener() { // from class: androidx.media3.ui.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f25441d.m21760g0(view);
            }
        });
        ImageView imageView4 = (ImageView) findViewById(C4548R.id.exo_minimal_fullscreen);
        this.f25220B = imageView4;
        m21719b0(imageView4, new View.OnClickListener() { // from class: androidx.media3.ui.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f25441d.m21760g0(view);
            }
        });
        View viewFindViewById = findViewById(C4548R.id.exo_settings);
        this.f25222C = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(viewOnClickListenerC4531c2);
        }
        View viewFindViewById2 = findViewById(C4548R.id.exo_playback_speed);
        this.f25224D = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(viewOnClickListenerC4531c2);
        }
        View viewFindViewById3 = findViewById(C4548R.id.exo_audio_track);
        this.f25226E = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(viewOnClickListenerC4531c2);
        }
        InterfaceC4576k0 interfaceC4576k0 = (InterfaceC4576k0) findViewById(C4548R.id.exo_progress);
        View viewFindViewById4 = findViewById(C4548R.id.exo_progress_placeholder);
        if (interfaceC4576k0 != null) {
            this.f25232H = interfaceC4576k0;
            viewOnClickListenerC4531c = viewOnClickListenerC4531c2;
            z26 = z14;
            imageView = imageView2;
            textView = null;
            context2 = context;
        } else if (viewFindViewById4 != null) {
            z26 = z14;
            viewOnClickListenerC4531c = viewOnClickListenerC4531c2;
            imageView = imageView2;
            textView = null;
            context2 = context;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context2, null, 0, attributeSet2, C4548R.style.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(C4548R.id.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.f25232H = defaultTimeBar;
        } else {
            viewOnClickListenerC4531c = viewOnClickListenerC4531c2;
            z26 = z14;
            imageView = imageView2;
            textView = null;
            context2 = context;
            this.f25232H = null;
        }
        InterfaceC4576k0 interfaceC4576k02 = this.f25232H;
        if (interfaceC4576k02 != null) {
            interfaceC4576k02.mo21679b(viewOnClickListenerC4531c);
        }
        View viewFindViewById5 = findViewById(C4548R.id.exo_play_pause);
        this.f25276r = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(viewOnClickListenerC4531c);
        }
        View viewFindViewById6 = findViewById(C4548R.id.exo_prev);
        this.f25274p = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(viewOnClickListenerC4531c);
        }
        View viewFindViewById7 = findViewById(C4548R.id.exo_next);
        this.f25275q = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(viewOnClickListenerC4531c);
        }
        Typeface typefaceM26625g = C5939h.m26625g(context2, C4548R.font.roboto_medium_numbers);
        View viewFindViewById8 = findViewById(C4548R.id.exo_rew);
        TextView textView2 = viewFindViewById8 == null ? (TextView) findViewById(C4548R.id.exo_rew_with_amount) : textView;
        this.f25281v = textView2;
        if (textView2 != null) {
            textView2.setTypeface(typefaceM26625g);
        }
        viewFindViewById8 = viewFindViewById8 == null ? textView2 : viewFindViewById8;
        this.f25278t = viewFindViewById8;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(viewOnClickListenerC4531c);
        }
        View viewFindViewById9 = findViewById(C4548R.id.exo_ffwd);
        TextView textView3 = viewFindViewById9 == null ? (TextView) findViewById(C4548R.id.exo_ffwd_with_amount) : null;
        this.f25279u = textView3;
        if (textView3 != null) {
            textView3.setTypeface(typefaceM26625g);
        }
        viewFindViewById9 = viewFindViewById9 == null ? textView3 : viewFindViewById9;
        this.f25277s = viewFindViewById9;
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(viewOnClickListenerC4531c);
        }
        ImageView imageView5 = (ImageView) findViewById(C4548R.id.exo_repeat_toggle);
        this.f25283w = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(viewOnClickListenerC4531c);
        }
        ImageView imageView6 = (ImageView) findViewById(C4548R.id.exo_shuffle);
        this.f25285x = imageView6;
        if (imageView6 != null) {
            imageView6.setOnClickListener(viewOnClickListenerC4531c);
        }
        Resources resources = context2.getResources();
        this.f25263e = resources;
        boolean z44 = z25;
        this.f25260V = resources.getInteger(C4548R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f25261W = resources.getInteger(C4548R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        View viewFindViewById10 = findViewById(C4548R.id.exo_vr);
        this.f25287y = viewFindViewById10;
        boolean z45 = z24;
        if (viewFindViewById10 != null) {
            m21769p0(false, viewFindViewById10);
        }
        C4558b0 c4558b0 = new C4558b0(this);
        this.f25262d = c4558b0;
        c4558b0.m21931T(z26);
        boolean z46 = z19;
        C4536h c4536h = new C4536h(new String[]{resources.getString(C4548R.string.exo_controls_playback_speed), resources.getString(C4548R.string.exo_track_selection_title_audio)}, new Drawable[]{C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_speed), C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_audiotrack)});
        this.f25267i = c4536h;
        this.f25273o = resources.getDimensionPixelSize(C4548R.dimen.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context2).inflate(C4548R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.f25266h = recyclerView;
        recyclerView.setAdapter(c4536h);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        this.f25272n = popupWindow;
        if (C4197k0.f23020a < 23) {
            z27 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z27 = false;
        }
        popupWindow.setOnDismissListener(viewOnClickListenerC4531c);
        this.f25259U0 = true;
        this.f25271m = new C4561d(getResources());
        this.f25284w0 = C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_subtitle_on);
        this.f25286x0 = C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_subtitle_off);
        this.f25288y0 = resources.getString(C4548R.string.exo_controls_cc_enabled_description);
        this.f25290z0 = resources.getString(C4548R.string.exo_controls_cc_disabled_description);
        this.f25269k = new C4538j();
        this.f25270l = new C4530b();
        this.f25268j = new C4533e(resources.getStringArray(C4548R.array.exo_controls_playback_speeds), f25217V0);
        this.f25219A0 = C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_fullscreen_exit);
        this.f25221B0 = C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_fullscreen_enter);
        this.f25244N = C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_repeat_off);
        this.f25246O = C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_repeat_one);
        this.f25248P = C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_repeat_all);
        this.f25256T = C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_shuffle_on);
        this.f25258U = C4197k0.m19237a0(context2, resources, C4548R.drawable.exo_styled_controls_shuffle_off);
        this.f25223C0 = resources.getString(C4548R.string.exo_controls_fullscreen_exit_description);
        this.f25225D0 = resources.getString(C4548R.string.exo_controls_fullscreen_enter_description);
        this.f25250Q = resources.getString(C4548R.string.exo_controls_repeat_off_description);
        this.f25252R = resources.getString(C4548R.string.exo_controls_repeat_one_description);
        this.f25254S = resources.getString(C4548R.string.exo_controls_repeat_all_description);
        this.f25280u0 = resources.getString(C4548R.string.exo_controls_shuffle_on_description);
        this.f25282v0 = resources.getString(C4548R.string.exo_controls_shuffle_off_description);
        c4558b0.m21932U((ViewGroup) findViewById(C4548R.id.exo_bottom_bar), true);
        c4558b0.m21932U(viewFindViewById9, z16);
        c4558b0.m21932U(viewFindViewById8, z15);
        c4558b0.m21932U(viewFindViewById6, z17);
        c4558b0.m21932U(viewFindViewById7, z18);
        c4558b0.m21932U(imageView6, z46);
        c4558b0.m21932U(imageView, z45);
        c4558b0.m21932U(viewFindViewById10, z44);
        c4558b0.m21932U(imageView5, this.f25247O0 != 0 ? true : z27);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.h
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i15, int i16, int i17, int i18, int i19, int i24, int i25, int i26) {
                this.f25478d.m21761h0(view, i15, i16, i17, i18, i19, i24, i25, i26);
            }
        });
    }

    /* renamed from: T */
    public static boolean m21715T(InterfaceC24027x interfaceC24027x, AbstractC23998b0.c cVar) {
        AbstractC23998b0 abstractC23998b0Mo20952U;
        int iMo20394p;
        if (!interfaceC24027x.mo70634s(17) || (iMo20394p = (abstractC23998b0Mo20952U = interfaceC24027x.mo20952U()).mo20394p()) <= 1 || iMo20394p > 100) {
            return false;
        }
        for (int i14 = 0; i14 < iMo20394p; i14++) {
            if (abstractC23998b0Mo20952U.m70500n(i14, cVar).f84306n == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: X */
    public static int m21716X(TypedArray typedArray, int i14) {
        return typedArray.getInt(C4548R.styleable.PlayerControlView_repeat_toggle_modes, i14);
    }

    /* renamed from: b0 */
    public static void m21719b0(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: d0 */
    public static boolean m21722d0(int i14) {
        return i14 == 90 || i14 == 89 || i14 == 85 || i14 == 79 || i14 == 126 || i14 == 127 || i14 == 87 || i14 == 88;
    }

    /* renamed from: s0 */
    public static void m21738s0(View view, boolean z14) {
        if (view == null) {
            return;
        }
        if (z14) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f14) {
        InterfaceC24027x interfaceC24027x = this.f25227E0;
        if (interfaceC24027x == null || !interfaceC24027x.mo70634s(13)) {
            return;
        }
        InterfaceC24027x interfaceC24027x2 = this.f25227E0;
        interfaceC24027x2.mo20967d(interfaceC24027x2.mo20969e().m70770b(f14));
    }

    /* renamed from: A0 */
    public final void m21746A0() {
        this.f25266h.measure(0, 0);
        this.f25272n.setWidth(Math.min(this.f25266h.getMeasuredWidth(), getWidth() - (this.f25273o * 2)));
        this.f25272n.setHeight(Math.min(getHeight() - (this.f25273o * 2), this.f25266h.getMeasuredHeight()));
    }

    /* renamed from: B0 */
    public final void m21747B0() {
        ImageView imageView;
        if (m21758e0() && this.f25233H0 && (imageView = this.f25285x) != null) {
            InterfaceC24027x interfaceC24027x = this.f25227E0;
            if (!this.f25262d.m21914A(imageView)) {
                m21769p0(false, this.f25285x);
                return;
            }
            if (interfaceC24027x == null || !interfaceC24027x.mo70634s(14)) {
                m21769p0(false, this.f25285x);
                this.f25285x.setImageDrawable(this.f25258U);
                this.f25285x.setContentDescription(this.f25282v0);
            } else {
                m21769p0(true, this.f25285x);
                this.f25285x.setImageDrawable(interfaceC24027x.mo20985k0() ? this.f25256T : this.f25258U);
                this.f25285x.setContentDescription(interfaceC24027x.mo20985k0() ? this.f25280u0 : this.f25282v0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0116  */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m21748C0() {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.p022ui.PlayerControlView.m21748C0():void");
    }

    /* renamed from: D0 */
    public final void m21749D0() {
        m21756a0();
        m21769p0(this.f25269k.getItemCount() > 0, this.f25289z);
        m21778z0();
    }

    @Deprecated
    /* renamed from: S */
    public void m21750S(InterfaceC4541m interfaceC4541m) {
        C4176a.m19074e(interfaceC4541m);
        this.f25265g.add(interfaceC4541m);
    }

    /* renamed from: U */
    public boolean m21751U(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        InterfaceC24027x interfaceC24027x = this.f25227E0;
        if (interfaceC24027x == null || !m21722d0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (interfaceC24027x.mo20974g0() == 4 || !interfaceC24027x.mo70634s(12)) {
                return true;
            }
            interfaceC24027x.mo70616I();
            return true;
        }
        if (keyCode == 89 && interfaceC24027x.mo70634s(11)) {
            interfaceC24027x.mo70628l0();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            C4197k0.m19312z0(interfaceC24027x, this.f25237J0);
            return true;
        }
        if (keyCode == 87) {
            if (!interfaceC24027x.mo70634s(9)) {
                return true;
            }
            interfaceC24027x.mo70622W();
            return true;
        }
        if (keyCode == 88) {
            if (!interfaceC24027x.mo70634s(7)) {
                return true;
            }
            interfaceC24027x.mo70620O();
            return true;
        }
        if (keyCode == 126) {
            C4197k0.m19309y0(interfaceC24027x);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        C4197k0.m19306x0(interfaceC24027x);
        return true;
    }

    /* renamed from: V */
    public final void m21752V(RecyclerView.AbstractC4670h<?> abstractC4670h, View view) {
        this.f25266h.setAdapter(abstractC4670h);
        m21746A0();
        this.f25259U0 = false;
        this.f25272n.dismiss();
        this.f25259U0 = true;
        this.f25272n.showAsDropDown(view, (getWidth() - this.f25272n.getWidth()) - this.f25273o, (-this.f25272n.getHeight()) - this.f25273o);
    }

    /* renamed from: W */
    public final AbstractC55507l0<C4539k> m21753W(C24006f0 c24006f0, int i14) {
        AbstractC55507l0.a aVar = new AbstractC55507l0.a();
        AbstractC55507l0<C24006f0.a> abstractC55507l0M70600a = c24006f0.m70600a();
        for (int i15 = 0; i15 < abstractC55507l0M70600a.size(); i15++) {
            C24006f0.a aVar2 = abstractC55507l0M70600a.get(i15);
            if (aVar2.m70607c() == i14) {
                for (int i16 = 0; i16 < aVar2.f84485a; i16++) {
                    if (aVar2.m70612h(i16)) {
                        C4165a c4165aM70606b = aVar2.m70606b(i16);
                        if ((c4165aM70606b.f22768d & 2) == 0) {
                            aVar.mo172869a(new C4539k(c24006f0, i15, i16, this.f25271m.mo21942a(c4165aM70606b)));
                        }
                    }
                }
            }
        }
        return aVar.m172910k();
    }

    /* renamed from: Y */
    public void m21754Y() {
        this.f25262d.m21915C();
    }

    /* renamed from: Z */
    public void m21755Z() {
        this.f25262d.m21918F();
    }

    /* renamed from: a0 */
    public final void m21756a0() {
        this.f25269k.m21807b();
        this.f25270l.m21807b();
        InterfaceC24027x interfaceC24027x = this.f25227E0;
        if (interfaceC24027x != null && interfaceC24027x.mo70634s(30) && this.f25227E0.mo70634s(29)) {
            C24006f0 c24006f0Mo20997p = this.f25227E0.mo20997p();
            this.f25270l.m21783i(m21753W(c24006f0Mo20997p, 1));
            if (this.f25262d.m21914A(this.f25289z)) {
                this.f25269k.m21804h(m21753W(c24006f0Mo20997p, 3));
            } else {
                this.f25269k.m21804h(AbstractC55507l0.m172888A());
            }
        }
    }

    /* renamed from: c0 */
    public boolean m21757c0() {
        return this.f25262d.m21921I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m21751U(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: e0 */
    public boolean m21758e0() {
        return getVisibility() == 0;
    }

    /* renamed from: f0 */
    public void m21759f0() {
        Iterator<InterfaceC4541m> it = this.f25265g.iterator();
        while (it.hasNext()) {
            it.next().mo21809F(getVisibility());
        }
    }

    /* renamed from: g0 */
    public final void m21760g0(View view) {
        if (this.f25229F0 == null) {
            return;
        }
        boolean z14 = !this.f25231G0;
        this.f25231G0 = z14;
        m21771r0(this.f25218A, z14);
        m21771r0(this.f25220B, this.f25231G0);
        InterfaceC4532d interfaceC4532d = this.f25229F0;
        if (interfaceC4532d != null) {
            interfaceC4532d.mo21787y(this.f25231G0);
        }
    }

    public InterfaceC24027x getPlayer() {
        return this.f25227E0;
    }

    public int getRepeatToggleModes() {
        return this.f25247O0;
    }

    public boolean getShowShuffleButton() {
        return this.f25262d.m21914A(this.f25285x);
    }

    public boolean getShowSubtitleButton() {
        return this.f25262d.m21914A(this.f25289z);
    }

    public int getShowTimeoutMs() {
        return this.f25243M0;
    }

    public boolean getShowVrButton() {
        return this.f25262d.m21914A(this.f25287y);
    }

    /* renamed from: h0 */
    public final void m21761h0(View view, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
        int i26 = i17 - i15;
        int i27 = i25 - i19;
        if (!(i16 - i14 == i24 - i18 && i26 == i27) && this.f25272n.isShowing()) {
            m21746A0();
            this.f25272n.update(view, (getWidth() - this.f25272n.getWidth()) - this.f25273o, (-this.f25272n.getHeight()) - this.f25273o, -1, -1);
        }
    }

    /* renamed from: i0 */
    public final void m21762i0(int i14) {
        if (i14 == 0) {
            m21752V(this.f25268j, (View) C4176a.m19074e(this.f25222C));
        } else if (i14 == 1) {
            m21752V(this.f25270l, (View) C4176a.m19074e(this.f25222C));
        } else {
            this.f25272n.dismiss();
        }
    }

    @Deprecated
    /* renamed from: j0 */
    public void m21763j0(InterfaceC4541m interfaceC4541m) {
        this.f25265g.remove(interfaceC4541m);
    }

    /* renamed from: k0 */
    public void m21764k0() {
        View view = this.f25276r;
        if (view != null) {
            view.requestFocus();
        }
    }

    /* renamed from: l0 */
    public final void m21765l0(InterfaceC24027x interfaceC24027x, long j14) {
        if (this.f25239K0) {
            if (interfaceC24027x.mo70634s(17) && interfaceC24027x.mo70634s(10)) {
                AbstractC23998b0 abstractC23998b0Mo20952U = interfaceC24027x.mo20952U();
                int iMo20394p = abstractC23998b0Mo20952U.mo20394p();
                int i14 = 0;
                while (true) {
                    long jM70526d = abstractC23998b0Mo20952U.m70500n(i14, this.f25240L).m70526d();
                    if (j14 < jM70526d) {
                        break;
                    }
                    if (i14 == iMo20394p - 1) {
                        j14 = jM70526d;
                        break;
                    } else {
                        j14 -= jM70526d;
                        i14++;
                    }
                }
                interfaceC24027x.mo70623Y(i14, j14);
            }
        } else if (interfaceC24027x.mo70634s(5)) {
            interfaceC24027x.mo70626d0(j14);
        }
        m21775w0();
    }

    /* renamed from: m0 */
    public final boolean m21766m0() {
        InterfaceC24027x interfaceC24027x = this.f25227E0;
        if (interfaceC24027x == null || !interfaceC24027x.mo70634s(1)) {
            return false;
        }
        return (this.f25227E0.mo70634s(17) && this.f25227E0.mo20952U().m70501q()) ? false : true;
    }

    /* renamed from: n0 */
    public void m21767n0() {
        this.f25262d.m21935X();
    }

    /* renamed from: o0 */
    public void m21768o0() {
        m21773u0();
        m21772t0();
        m21776x0();
        m21747B0();
        m21749D0();
        m21774v0();
        m21748C0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25262d.m21922K();
        this.f25233H0 = true;
        if (m21757c0()) {
            this.f25262d.m21930S();
        }
        m21768o0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25262d.m21923L();
        this.f25233H0 = false;
        removeCallbacks(this.f25242M);
        this.f25262d.m21929R();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        this.f25262d.m21924M(z14, i14, i15, i16, i17);
    }

    /* renamed from: p0 */
    public final void m21769p0(boolean z14, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z14);
        view.setAlpha(z14 ? this.f25260V : this.f25261W);
    }

    /* renamed from: q0 */
    public final void m21770q0() {
        InterfaceC24027x interfaceC24027x = this.f25227E0;
        int iMo20930D = (int) ((interfaceC24027x != null ? interfaceC24027x.mo20930D() : 15000L) / 1000);
        TextView textView = this.f25279u;
        if (textView != null) {
            textView.setText(String.valueOf(iMo20930D));
        }
        View view = this.f25277s;
        if (view != null) {
            view.setContentDescription(this.f25263e.getQuantityString(C4548R.plurals.exo_controls_fastforward_by_amount_description, iMo20930D, Integer.valueOf(iMo20930D)));
        }
    }

    /* renamed from: r0 */
    public final void m21771r0(ImageView imageView, boolean z14) {
        if (imageView == null) {
            return;
        }
        if (z14) {
            imageView.setImageDrawable(this.f25219A0);
            imageView.setContentDescription(this.f25223C0);
        } else {
            imageView.setImageDrawable(this.f25221B0);
            imageView.setContentDescription(this.f25225D0);
        }
    }

    public void setAnimationEnabled(boolean z14) {
        this.f25262d.m21931T(z14);
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(InterfaceC4532d interfaceC4532d) {
        this.f25229F0 = interfaceC4532d;
        m21738s0(this.f25218A, interfaceC4532d != null);
        m21738s0(this.f25220B, interfaceC4532d != null);
    }

    public void setPlayer(InterfaceC24027x interfaceC24027x) {
        C4176a.m19076g(Looper.myLooper() == Looper.getMainLooper());
        C4176a.m19070a(interfaceC24027x == null || interfaceC24027x.mo20953V() == Looper.getMainLooper());
        InterfaceC24027x interfaceC24027x2 = this.f25227E0;
        if (interfaceC24027x2 == interfaceC24027x) {
            return;
        }
        if (interfaceC24027x2 != null) {
            interfaceC24027x2.mo20995o(this.f25264f);
        }
        this.f25227E0 = interfaceC24027x;
        if (interfaceC24027x != null) {
            interfaceC24027x.mo20928C(this.f25264f);
        }
        m21768o0();
    }

    public void setRepeatToggleModes(int i14) {
        this.f25247O0 = i14;
        InterfaceC24027x interfaceC24027x = this.f25227E0;
        if (interfaceC24027x != null && interfaceC24027x.mo70634s(15)) {
            int iMo20934G = this.f25227E0.mo20934G();
            if (i14 == 0 && iMo20934G != 0) {
                this.f25227E0.mo20980i0(0);
            } else if (i14 == 1 && iMo20934G == 2) {
                this.f25227E0.mo20980i0(1);
            } else if (i14 == 2 && iMo20934G == 1) {
                this.f25227E0.mo20980i0(2);
            }
        }
        this.f25262d.m21932U(this.f25283w, i14 != 0);
        m21776x0();
    }

    public void setShowFastForwardButton(boolean z14) {
        this.f25262d.m21932U(this.f25277s, z14);
        m21772t0();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z14) {
        this.f25235I0 = z14;
        m21748C0();
    }

    public void setShowNextButton(boolean z14) {
        this.f25262d.m21932U(this.f25275q, z14);
        m21772t0();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z14) {
        this.f25237J0 = z14;
        m21773u0();
    }

    public void setShowPreviousButton(boolean z14) {
        this.f25262d.m21932U(this.f25274p, z14);
        m21772t0();
    }

    public void setShowRewindButton(boolean z14) {
        this.f25262d.m21932U(this.f25278t, z14);
        m21772t0();
    }

    public void setShowShuffleButton(boolean z14) {
        this.f25262d.m21932U(this.f25285x, z14);
        m21747B0();
    }

    public void setShowSubtitleButton(boolean z14) {
        this.f25262d.m21932U(this.f25289z, z14);
    }

    public void setShowTimeoutMs(int i14) {
        this.f25243M0 = i14;
        if (m21757c0()) {
            this.f25262d.m21930S();
        }
    }

    public void setShowVrButton(boolean z14) {
        this.f25262d.m21932U(this.f25287y, z14);
    }

    public void setTimeBarMinUpdateInterval(int i14) {
        this.f25245N0 = C4197k0.m19281p(i14, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f25287y;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m21769p0(onClickListener != null, this.f25287y);
        }
    }

    /* renamed from: t0 */
    public final void m21772t0() {
        boolean zMo70634s;
        boolean zMo70634s2;
        boolean zMo70634s3;
        boolean zMo70634s4;
        boolean zMo70634s5;
        if (m21758e0() && this.f25233H0) {
            InterfaceC24027x interfaceC24027x = this.f25227E0;
            if (interfaceC24027x != null) {
                zMo70634s = (this.f25235I0 && m21715T(interfaceC24027x, this.f25240L)) ? interfaceC24027x.mo70634s(10) : interfaceC24027x.mo70634s(5);
                zMo70634s3 = interfaceC24027x.mo70634s(7);
                zMo70634s4 = interfaceC24027x.mo70634s(11);
                zMo70634s5 = interfaceC24027x.mo70634s(12);
                zMo70634s2 = interfaceC24027x.mo70634s(9);
            } else {
                zMo70634s = false;
                zMo70634s2 = false;
                zMo70634s3 = false;
                zMo70634s4 = false;
                zMo70634s5 = false;
            }
            if (zMo70634s4) {
                m21777y0();
            }
            if (zMo70634s5) {
                m21770q0();
            }
            m21769p0(zMo70634s3, this.f25274p);
            m21769p0(zMo70634s4, this.f25278t);
            m21769p0(zMo70634s5, this.f25277s);
            m21769p0(zMo70634s2, this.f25275q);
            InterfaceC4576k0 interfaceC4576k0 = this.f25232H;
            if (interfaceC4576k0 != null) {
                interfaceC4576k0.setEnabled(zMo70634s);
            }
        }
    }

    /* renamed from: u0 */
    public final void m21773u0() {
        if (m21758e0() && this.f25233H0 && this.f25276r != null) {
            boolean zM19262i1 = C4197k0.m19262i1(this.f25227E0, this.f25237J0);
            int i14 = zM19262i1 ? C4548R.drawable.exo_styled_controls_play : C4548R.drawable.exo_styled_controls_pause;
            int i15 = zM19262i1 ? C4548R.string.exo_controls_play_description : C4548R.string.exo_controls_pause_description;
            ((ImageView) this.f25276r).setImageDrawable(C4197k0.m19237a0(getContext(), this.f25263e, i14));
            this.f25276r.setContentDescription(this.f25263e.getString(i15));
            m21769p0(m21766m0(), this.f25276r);
        }
    }

    /* renamed from: v0 */
    public final void m21774v0() {
        InterfaceC24027x interfaceC24027x = this.f25227E0;
        if (interfaceC24027x == null) {
            return;
        }
        this.f25268j.m21792e(interfaceC24027x.mo20969e().f84716a);
        this.f25267i.m21800d(0, this.f25268j.m21789b());
        m21778z0();
    }

    /* renamed from: w0 */
    public final void m21775w0() {
        long jMo20971f0;
        long jMo20936H;
        if (m21758e0() && this.f25233H0) {
            InterfaceC24027x interfaceC24027x = this.f25227E0;
            if (interfaceC24027x == null || !interfaceC24027x.mo70634s(16)) {
                jMo20971f0 = 0;
                jMo20936H = 0;
            } else {
                jMo20971f0 = this.f25257T0 + interfaceC24027x.mo20971f0();
                jMo20936H = this.f25257T0 + interfaceC24027x.mo20936H();
            }
            TextView textView = this.f25230G;
            if (textView != null && !this.f25241L0) {
                textView.setText(C4197k0.m19285q0(this.f25234I, this.f25236J, jMo20971f0));
            }
            InterfaceC4576k0 interfaceC4576k0 = this.f25232H;
            if (interfaceC4576k0 != null) {
                interfaceC4576k0.setPosition(jMo20971f0);
                this.f25232H.setBufferedPosition(jMo20936H);
            }
            removeCallbacks(this.f25242M);
            int iMo20974g0 = interfaceC24027x == null ? 1 : interfaceC24027x.mo20974g0();
            if (interfaceC24027x == null || !interfaceC24027x.mo70615F()) {
                if (iMo20974g0 == 4 || iMo20974g0 == 1) {
                    return;
                }
                postDelayed(this.f25242M, 1000L);
                return;
            }
            InterfaceC4576k0 interfaceC4576k02 = this.f25232H;
            long jMin = Math.min(interfaceC4576k02 != null ? interfaceC4576k02.getPreferredUpdateDelay() : 1000L, 1000 - (jMo20971f0 % 1000));
            float f14 = interfaceC24027x.mo20969e().f84716a;
            postDelayed(this.f25242M, C4197k0.m19284q(f14 > 0.0f ? (long) (jMin / f14) : 1000L, this.f25245N0, 1000L));
        }
    }

    /* renamed from: x0 */
    public final void m21776x0() {
        ImageView imageView;
        if (m21758e0() && this.f25233H0 && (imageView = this.f25283w) != null) {
            if (this.f25247O0 == 0) {
                m21769p0(false, imageView);
                return;
            }
            InterfaceC24027x interfaceC24027x = this.f25227E0;
            if (interfaceC24027x == null || !interfaceC24027x.mo70634s(15)) {
                m21769p0(false, this.f25283w);
                this.f25283w.setImageDrawable(this.f25244N);
                this.f25283w.setContentDescription(this.f25250Q);
                return;
            }
            m21769p0(true, this.f25283w);
            int iMo20934G = interfaceC24027x.mo20934G();
            if (iMo20934G == 0) {
                this.f25283w.setImageDrawable(this.f25244N);
                this.f25283w.setContentDescription(this.f25250Q);
            } else if (iMo20934G == 1) {
                this.f25283w.setImageDrawable(this.f25246O);
                this.f25283w.setContentDescription(this.f25252R);
            } else {
                if (iMo20934G != 2) {
                    return;
                }
                this.f25283w.setImageDrawable(this.f25248P);
                this.f25283w.setContentDescription(this.f25254S);
            }
        }
    }

    /* renamed from: y0 */
    public final void m21777y0() {
        InterfaceC24027x interfaceC24027x = this.f25227E0;
        int iMo20993n0 = (int) ((interfaceC24027x != null ? interfaceC24027x.mo20993n0() : 5000L) / 1000);
        TextView textView = this.f25281v;
        if (textView != null) {
            textView.setText(String.valueOf(iMo20993n0));
        }
        View view = this.f25278t;
        if (view != null) {
            view.setContentDescription(this.f25263e.getQuantityString(C4548R.plurals.exo_controls_rewind_by_amount_description, iMo20993n0, Integer.valueOf(iMo20993n0)));
        }
    }

    /* renamed from: z0 */
    public final void m21778z0() {
        m21769p0(this.f25267i.m21797a(), this.f25222C);
    }

    /* renamed from: androidx.media3.ui.PlayerControlView$j */
    public final class C4538j extends AbstractC4540l {
        public C4538j() {
            super();
        }

        /* renamed from: g */
        public static /* synthetic */ void m21802g(C4538j c4538j, View view) {
            if (PlayerControlView.this.f25227E0 == null || !PlayerControlView.this.f25227E0.mo70634s(29)) {
                return;
            }
            PlayerControlView.this.f25227E0.mo20989m(PlayerControlView.this.f25227E0.mo21005u().mo70556a().mo70590D(3).mo70593G(-3).mo70589C());
            PlayerControlView.this.f25272n.dismiss();
        }

        @Override // androidx.media3.p022ui.PlayerControlView.AbstractC4540l, androidx.recyclerview.widget.RecyclerView.AbstractC4670h
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(C4537i c4537i, int i14) {
            super.onBindViewHolder(c4537i, i14);
            if (i14 > 0) {
                c4537i.f25306e.setVisibility(this.f25311d.get(i14 + (-1)).m21805a() ? 0 : 4);
            }
        }

        @Override // androidx.media3.p022ui.PlayerControlView.AbstractC4540l
        /* renamed from: d */
        public void mo21780d(C4537i c4537i) {
            boolean z14;
            c4537i.f25305d.setText(C4548R.string.exo_track_selection_none);
            int i14 = 0;
            while (true) {
                if (i14 >= this.f25311d.size()) {
                    z14 = true;
                    break;
                } else {
                    if (this.f25311d.get(i14).m21805a()) {
                        z14 = false;
                        break;
                    }
                    i14++;
                }
            }
            c4537i.f25306e.setVisibility(z14 ? 0 : 4);
            c4537i.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.C4538j.m21802g(this.f25483d, view);
                }
            });
        }

        /* renamed from: h */
        public void m21804h(List<C4539k> list) {
            boolean z14 = false;
            int i14 = 0;
            while (true) {
                if (i14 >= list.size()) {
                    break;
                }
                if (list.get(i14).m21805a()) {
                    z14 = true;
                    break;
                }
                i14++;
            }
            if (PlayerControlView.this.f25289z != null) {
                ImageView imageView = PlayerControlView.this.f25289z;
                PlayerControlView playerControlView = PlayerControlView.this;
                imageView.setImageDrawable(z14 ? playerControlView.f25284w0 : playerControlView.f25286x0);
                PlayerControlView.this.f25289z.setContentDescription(z14 ? PlayerControlView.this.f25288y0 : PlayerControlView.this.f25290z0);
            }
            this.f25311d = list;
        }

        @Override // androidx.media3.p022ui.PlayerControlView.AbstractC4540l
        /* renamed from: f */
        public void mo21781f(String str) {
        }
    }

    public void setProgressUpdateListener(InterfaceC4534f interfaceC4534f) {
    }
}
