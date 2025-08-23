package androidx.media3.p022ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nm3.AbstractC55507l0;
import p200e5.C24000c0;
import p200e5.C24002d0;
import p200e5.C24006f0;

/* loaded from: classes12.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: d */
    public final int f25352d;

    /* renamed from: e */
    public final LayoutInflater f25353e;

    /* renamed from: f */
    public final CheckedTextView f25354f;

    /* renamed from: g */
    public final CheckedTextView f25355g;

    /* renamed from: h */
    public final ViewOnClickListenerC4551b f25356h;

    /* renamed from: i */
    public final List<C24006f0.a> f25357i;

    /* renamed from: j */
    public final Map<C24000c0, C24002d0> f25358j;

    /* renamed from: k */
    public boolean f25359k;

    /* renamed from: l */
    public boolean f25360l;

    /* renamed from: m */
    public InterfaceC4578l0 f25361m;

    /* renamed from: n */
    public CheckedTextView[][] f25362n;

    /* renamed from: o */
    public boolean f25363o;

    /* renamed from: p */
    public Comparator<C4552c> f25364p;

    /* renamed from: androidx.media3.ui.TrackSelectionView$b */
    public class ViewOnClickListenerC4551b implements View.OnClickListener {
        public ViewOnClickListenerC4551b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m21867c(view);
        }
    }

    /* renamed from: androidx.media3.ui.TrackSelectionView$c */
    public static final class C4552c {

        /* renamed from: a */
        public final C24006f0.a f25366a;

        /* renamed from: b */
        public final int f25367b;

        public C4552c(C24006f0.a aVar, int i14) {
            this.f25366a = aVar;
            this.f25367b = i14;
        }

        /* renamed from: a */
        public C4165a m21875a() {
            return this.f25366a.m70606b(this.f25367b);
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public static Map<C24000c0, C24002d0> m21866b(Map<C24000c0, C24002d0> map, List<C24006f0.a> list, boolean z14) {
        HashMap map2 = new HashMap();
        for (int i14 = 0; i14 < list.size(); i14++) {
            C24002d0 c24002d0 = map.get(list.get(i14).m70605a());
            if (c24002d0 != null && (z14 || map2.isEmpty())) {
                map2.put(c24002d0.f84372a, c24002d0);
            }
        }
        return map2;
    }

    /* renamed from: c */
    public final void m21867c(View view) {
        if (view == this.f25354f) {
            m21869e();
        } else if (view == this.f25355g) {
            m21868d();
        } else {
            m21870f(view);
        }
        m21873i();
    }

    /* renamed from: d */
    public final void m21868d() {
        this.f25363o = false;
        this.f25358j.clear();
    }

    /* renamed from: e */
    public final void m21869e() {
        this.f25363o = true;
        this.f25358j.clear();
    }

    /* renamed from: f */
    public final void m21870f(View view) {
        this.f25363o = false;
        C4552c c4552c = (C4552c) C4176a.m19074e(view.getTag());
        C24000c0 c24000c0M70605a = c4552c.f25366a.m70605a();
        int i14 = c4552c.f25367b;
        C24002d0 c24002d0 = this.f25358j.get(c24000c0M70605a);
        if (c24002d0 == null) {
            if (!this.f25360l && this.f25358j.size() > 0) {
                this.f25358j.clear();
            }
            this.f25358j.put(c24000c0M70605a, new C24002d0(c24000c0M70605a, AbstractC55507l0.m172889B(Integer.valueOf(i14))));
            return;
        }
        ArrayList arrayList = new ArrayList(c24002d0.f84373b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zM21871g = m21871g(c4552c.f25366a);
        boolean z14 = zM21871g || m21872h();
        if (zIsChecked && z14) {
            arrayList.remove(Integer.valueOf(i14));
            if (arrayList.isEmpty()) {
                this.f25358j.remove(c24000c0M70605a);
                return;
            } else {
                this.f25358j.put(c24000c0M70605a, new C24002d0(c24000c0M70605a, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zM21871g) {
            this.f25358j.put(c24000c0M70605a, new C24002d0(c24000c0M70605a, AbstractC55507l0.m172889B(Integer.valueOf(i14))));
        } else {
            arrayList.add(Integer.valueOf(i14));
            this.f25358j.put(c24000c0M70605a, new C24002d0(c24000c0M70605a, arrayList));
        }
    }

    /* renamed from: g */
    public final boolean m21871g(C24006f0.a aVar) {
        return this.f25359k && aVar.m70608d();
    }

    public boolean getIsDisabled() {
        return this.f25363o;
    }

    public Map<C24000c0, C24002d0> getOverrides() {
        return this.f25358j;
    }

    /* renamed from: h */
    public final boolean m21872h() {
        return this.f25360l && this.f25357i.size() > 1;
    }

    /* renamed from: i */
    public final void m21873i() {
        this.f25354f.setChecked(this.f25363o);
        this.f25355g.setChecked(!this.f25363o && this.f25358j.size() == 0);
        for (int i14 = 0; i14 < this.f25362n.length; i14++) {
            C24002d0 c24002d0 = this.f25358j.get(this.f25357i.get(i14).m70605a());
            int i15 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f25362n[i14];
                if (i15 < checkedTextViewArr.length) {
                    if (c24002d0 != null) {
                        this.f25362n[i14][i15].setChecked(c24002d0.f84373b.contains(Integer.valueOf(((C4552c) C4176a.m19074e(checkedTextViewArr[i15].getTag())).f25367b)));
                    } else {
                        checkedTextViewArr[i15].setChecked(false);
                    }
                    i15++;
                }
            }
        }
    }

    /* renamed from: j */
    public final void m21874j() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f25357i.isEmpty()) {
            this.f25354f.setEnabled(false);
            this.f25355g.setEnabled(false);
            return;
        }
        this.f25354f.setEnabled(true);
        this.f25355g.setEnabled(true);
        this.f25362n = new CheckedTextView[this.f25357i.size()][];
        boolean zM21872h = m21872h();
        for (int i14 = 0; i14 < this.f25357i.size(); i14++) {
            C24006f0.a aVar = this.f25357i.get(i14);
            boolean zM21871g = m21871g(aVar);
            CheckedTextView[][] checkedTextViewArr = this.f25362n;
            int i15 = aVar.f84485a;
            checkedTextViewArr[i14] = new CheckedTextView[i15];
            C4552c[] c4552cArr = new C4552c[i15];
            for (int i16 = 0; i16 < aVar.f84485a; i16++) {
                c4552cArr[i16] = new C4552c(aVar, i16);
            }
            Comparator<C4552c> comparator = this.f25364p;
            if (comparator != null) {
                Arrays.sort(c4552cArr, comparator);
            }
            for (int i17 = 0; i17 < i15; i17++) {
                if (i17 == 0) {
                    addView(this.f25353e.inflate(C4548R.layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f25353e.inflate((zM21871g || zM21872h) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f25352d);
                checkedTextView.setText(this.f25361m.mo21942a(c4552cArr[i17].m21875a()));
                checkedTextView.setTag(c4552cArr[i17]);
                if (aVar.m70612h(i17)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f25356h);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f25362n[i14][i17] = checkedTextView;
                addView(checkedTextView);
            }
        }
        m21873i();
    }

    public void setAllowAdaptiveSelections(boolean z14) {
        if (this.f25359k != z14) {
            this.f25359k = z14;
            m21874j();
        }
    }

    public void setAllowMultipleOverrides(boolean z14) {
        if (this.f25360l != z14) {
            this.f25360l = z14;
            if (!z14 && this.f25358j.size() > 1) {
                Map<C24000c0, C24002d0> mapM21866b = m21866b(this.f25358j, this.f25357i, false);
                this.f25358j.clear();
                this.f25358j.putAll(mapM21866b);
            }
            m21874j();
        }
    }

    public void setShowDisableOption(boolean z14) {
        this.f25354f.setVisibility(z14 ? 0 : 8);
    }

    public void setTrackNameProvider(InterfaceC4578l0 interfaceC4578l0) {
        this.f25361m = (InterfaceC4578l0) C4176a.m19074e(interfaceC4578l0);
        m21874j();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f25352d = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f25353e = layoutInflaterFrom;
        ViewOnClickListenerC4551b viewOnClickListenerC4551b = new ViewOnClickListenerC4551b();
        this.f25356h = viewOnClickListenerC4551b;
        this.f25361m = new C4561d(getResources());
        this.f25357i = new ArrayList();
        this.f25358j = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f25354f = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(C4548R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(viewOnClickListenerC4551b);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(C4548R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f25355g = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(C4548R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(viewOnClickListenerC4551b);
        addView(checkedTextView2);
    }
}
