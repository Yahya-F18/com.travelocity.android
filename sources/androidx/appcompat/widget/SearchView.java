package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.customview.view.AbsSavedState;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.WeakHashMap;
import p035b4.AbstractC5969a;
import p330j.InterfaceC35846c;
import p423m3.C46023c1;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC35846c {

    /* renamed from: M0 */
    public static final C1664o f8109M0 = null;

    /* renamed from: A */
    public final View f8110A;

    /* renamed from: A0 */
    public int f8111A0;

    /* renamed from: B */
    public C1665p f8112B;

    /* renamed from: B0 */
    public SearchableInfo f8113B0;

    /* renamed from: C */
    public Rect f8114C;

    /* renamed from: C0 */
    public Bundle f8115C0;

    /* renamed from: D */
    public Rect f8116D;

    /* renamed from: D0 */
    public final Runnable f8117D0;

    /* renamed from: E */
    public int[] f8118E;

    /* renamed from: E0 */
    public Runnable f8119E0;

    /* renamed from: F */
    public int[] f8120F;

    /* renamed from: F0 */
    public final WeakHashMap<String, Drawable.ConstantState> f8121F0;

    /* renamed from: G */
    public final ImageView f8122G;

    /* renamed from: G0 */
    public final View.OnClickListener f8123G0;

    /* renamed from: H */
    public final Drawable f8124H;

    /* renamed from: H0 */
    public View.OnKeyListener f8125H0;

    /* renamed from: I */
    public final int f8126I;

    /* renamed from: I0 */
    public final TextView.OnEditorActionListener f8127I0;

    /* renamed from: J */
    public final int f8128J;

    /* renamed from: J0 */
    public final AdapterView.OnItemClickListener f8129J0;

    /* renamed from: K */
    public final Intent f8130K;

    /* renamed from: K0 */
    public final AdapterView.OnItemSelectedListener f8131K0;

    /* renamed from: L */
    public final Intent f8132L;

    /* renamed from: L0 */
    public TextWatcher f8133L0;

    /* renamed from: M */
    public final CharSequence f8134M;

    /* renamed from: N */
    public InterfaceC1662m f8135N;

    /* renamed from: O */
    public InterfaceC1661l f8136O;

    /* renamed from: P */
    public View.OnFocusChangeListener f8137P;

    /* renamed from: Q */
    public View.OnClickListener f8138Q;

    /* renamed from: R */
    public boolean f8139R;

    /* renamed from: S */
    public boolean f8140S;

    /* renamed from: T */
    public AbstractC5969a f8141T;

    /* renamed from: U */
    public boolean f8142U;

    /* renamed from: V */
    public CharSequence f8143V;

    /* renamed from: W */
    public boolean f8144W;

    /* renamed from: s */
    public final SearchAutoComplete f8145s;

    /* renamed from: t */
    public final View f8146t;

    /* renamed from: u */
    public final View f8147u;

    /* renamed from: u0 */
    public boolean f8148u0;

    /* renamed from: v */
    public final View f8149v;

    /* renamed from: v0 */
    public int f8150v0;

    /* renamed from: w */
    public final ImageView f8151w;

    /* renamed from: w0 */
    public boolean f8152w0;

    /* renamed from: x */
    public final ImageView f8153x;

    /* renamed from: x0 */
    public CharSequence f8154x0;

    /* renamed from: y */
    public final ImageView f8155y;

    /* renamed from: y0 */
    public CharSequence f8156y0;

    /* renamed from: z */
    public final ImageView f8157z;

    /* renamed from: z0 */
    public boolean f8158z0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1648a();

        /* renamed from: f */
        public boolean f8159f;

        /* renamed from: androidx.appcompat.widget.SearchView$SavedState$a */
        public class C1648a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f8159f + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeValue(Boolean.valueOf(this.f8159f));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8159f = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: h */
        public int f8160h;

        /* renamed from: i */
        public SearchView f8161i;

        /* renamed from: j */
        public boolean f8162j;

        /* renamed from: k */
        public final Runnable f8163k;

        /* renamed from: androidx.appcompat.widget.SearchView$SearchAutoComplete$a */
        public class RunnableC1649a implements Runnable {
            public RunnableC1649a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.m5552d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C1533R.attr.autoCompleteTextViewStyle);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i14 = configuration.screenWidthDp;
            int i15 = configuration.screenHeightDp;
            if (i14 >= 960 && i15 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i14 < 600) {
                return (i14 < 640 || i15 < 480) ? 160 : 192;
            }
            return 192;
        }

        /* renamed from: b */
        public void m5550b() {
            C1660k.m5554b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        /* renamed from: c */
        public boolean m5551c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* renamed from: d */
        public void m5552d() {
            if (this.f8162j) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f8162j = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f8160h <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f8162j) {
                removeCallbacks(this.f8163k);
                post(this.f8163k);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z14, int i14, Rect rect) {
            super.onFocusChanged(z14, i14, rect);
            this.f8161i.m5533X();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i14, KeyEvent keyEvent) {
            if (i14 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f8161i.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i14, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z14) {
            super.onWindowFocusChanged(z14);
            if (z14 && this.f8161i.hasFocus() && getVisibility() == 0) {
                this.f8162j = true;
                if (SearchView.m5510K(getContext())) {
                    m5550b();
                }
            }
        }

        public void setImeVisibility(boolean z14) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z14) {
                this.f8162j = false;
                removeCallbacks(this.f8163k);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f8162j = true;
                    return;
                }
                this.f8162j = false;
                removeCallbacks(this.f8163k);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f8161i = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i14) {
            super.setThreshold(i14);
            this.f8160h = i14;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i14) {
            super(context, attributeSet, i14);
            this.f8163k = new RunnableC1649a();
            this.f8160h = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$b */
    public class RunnableC1651b implements Runnable {
        public RunnableC1651b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.m5539d0();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$c */
    public class RunnableC1652c implements Runnable {
        public RunnableC1652c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC5969a abstractC5969a = SearchView.this.f8141T;
            if (abstractC5969a instanceof ViewOnClickListenerC1717z) {
                abstractC5969a.mo5914a(null);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$d */
    public class ViewOnFocusChangeListenerC1653d implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC1653d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z14) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f8137P;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z14);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$e */
    public class ViewOnLayoutChangeListenerC1654e implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC1654e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
            SearchView.this.m5546z();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$f */
    public class ViewOnClickListenerC1655f implements View.OnClickListener {
        public ViewOnClickListenerC1655f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f8151w) {
                searchView.m5529T();
                return;
            }
            if (view == searchView.f8155y) {
                searchView.m5525P();
                return;
            }
            if (view == searchView.f8153x) {
                searchView.m5530U();
            } else if (view == searchView.f8157z) {
                searchView.m5534Y();
            } else if (view == searchView.f8145s) {
                searchView.m5516F();
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$g */
    public class ViewOnKeyListenerC1656g implements View.OnKeyListener {
        public ViewOnKeyListenerC1656g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i14, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f8113B0 == null) {
                return false;
            }
            if (searchView.f8145s.isPopupShowing() && SearchView.this.f8145s.getListSelection() != -1) {
                return SearchView.this.m5531V(view, i14, keyEvent);
            }
            if (SearchView.this.f8145s.m5551c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i14 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.m5523N(0, null, searchView2.f8145s.getText().toString());
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$h */
    public class C1657h implements TextView.OnEditorActionListener {
        public C1657h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i14, KeyEvent keyEvent) {
            SearchView.this.m5530U();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$i */
    public class C1658i implements AdapterView.OnItemClickListener {
        public C1658i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i14, long j14) {
            SearchView.this.m5526Q(i14, 0, null);
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$k */
    public static class C1660k {
        /* renamed from: a */
        public static void m5553a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        /* renamed from: b */
        public static void m5554b(SearchAutoComplete searchAutoComplete, int i14) {
            searchAutoComplete.setInputMethodMode(i14);
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$l */
    public interface InterfaceC1661l {
        /* renamed from: a */
        boolean mo5555a();
    }

    /* renamed from: androidx.appcompat.widget.SearchView$m */
    public interface InterfaceC1662m {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    /* renamed from: androidx.appcompat.widget.SearchView$n */
    public interface InterfaceC1663n {
    }

    /* renamed from: androidx.appcompat.widget.SearchView$o */
    public static class C1664o {
    }

    /* renamed from: androidx.appcompat.widget.SearchView$p */
    public static class C1665p extends TouchDelegate {

        /* renamed from: a */
        public final View f8175a;

        /* renamed from: b */
        public final Rect f8176b;

        /* renamed from: c */
        public final Rect f8177c;

        /* renamed from: d */
        public final Rect f8178d;

        /* renamed from: e */
        public final int f8179e;

        /* renamed from: f */
        public boolean f8180f;

        public C1665p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f8179e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f8176b = new Rect();
            this.f8178d = new Rect();
            this.f8177c = new Rect();
            m5556a(rect, rect2);
            this.f8175a = view;
        }

        /* renamed from: a */
        public void m5556a(Rect rect, Rect rect2) {
            this.f8176b.set(rect);
            this.f8178d.set(rect);
            Rect rect3 = this.f8178d;
            int i14 = this.f8179e;
            rect3.inset(-i14, -i14);
            this.f8177c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z14;
            boolean z15;
            int x14 = (int) motionEvent.getX();
            int y14 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z16 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z15 = this.f8180f;
                    if (z15 && !this.f8178d.contains(x14, y14)) {
                        z16 = z15;
                        z14 = false;
                    }
                } else {
                    if (action == 3) {
                        z15 = this.f8180f;
                        this.f8180f = false;
                    }
                    z14 = true;
                    z16 = false;
                }
                z16 = z15;
                z14 = true;
            } else if (this.f8176b.contains(x14, y14)) {
                this.f8180f = true;
                z14 = true;
            } else {
                z14 = true;
                z16 = false;
            }
            if (!z16) {
                return false;
            }
            if (!z14 || this.f8177c.contains(x14, y14)) {
                Rect rect = this.f8177c;
                motionEvent.setLocation(x14 - rect.left, y14 - rect.top);
            } else {
                motionEvent.setLocation(this.f8175a.getWidth() / 2, this.f8175a.getHeight() / 2);
            }
            return this.f8175a.dispatchTouchEvent(motionEvent);
        }
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.searchViewStyle);
    }

    /* renamed from: K */
    public static boolean m5510K(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(C1533R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(C1533R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        this.f8145s.setText(charSequence);
        this.f8145s.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* renamed from: A */
    public final Intent m5511A(String str, Uri uri, String str2, String str3, int i14, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f8156y0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f8115C0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i14 != 0) {
            intent.putExtra("action_key", i14);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f8113B0.getSearchActivity());
        return intent;
    }

    /* renamed from: B */
    public final Intent m5512B(Cursor cursor, int i14, String str) {
        int position;
        String strM5909q;
        try {
            String strM5909q2 = ViewOnClickListenerC1717z.m5909q(cursor, "suggest_intent_action");
            if (strM5909q2 == null) {
                strM5909q2 = this.f8113B0.getSuggestIntentAction();
            }
            if (strM5909q2 == null) {
                strM5909q2 = "android.intent.action.SEARCH";
            }
            String str2 = strM5909q2;
            String strM5909q3 = ViewOnClickListenerC1717z.m5909q(cursor, "suggest_intent_data");
            if (strM5909q3 == null) {
                strM5909q3 = this.f8113B0.getSuggestIntentData();
            }
            if (strM5909q3 != null && (strM5909q = ViewOnClickListenerC1717z.m5909q(cursor, "suggest_intent_data_id")) != null) {
                strM5909q3 = strM5909q3 + AgentHeaderCreator.AGENT_DIVIDER + Uri.encode(strM5909q);
            }
            return m5511A(str2, strM5909q3 == null ? null : Uri.parse(strM5909q3), ViewOnClickListenerC1717z.m5909q(cursor, "suggest_intent_extra_data"), ViewOnClickListenerC1717z.m5909q(cursor, "suggest_intent_query"), i14, str);
        } catch (RuntimeException e14) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e14);
            return null;
        }
    }

    /* renamed from: C */
    public final Intent m5513C(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f8115C0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* renamed from: D */
    public final Intent m5514D(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* renamed from: E */
    public final void m5515E() {
        this.f8145s.dismissDropDown();
    }

    /* renamed from: F */
    public void m5516F() {
        C1660k.m5553a(this.f8145s);
    }

    /* renamed from: G */
    public final void m5517G(View view, Rect rect) {
        view.getLocationInWindow(this.f8118E);
        getLocationInWindow(this.f8120F);
        int[] iArr = this.f8118E;
        int i14 = iArr[1];
        int[] iArr2 = this.f8120F;
        int i15 = i14 - iArr2[1];
        int i16 = iArr[0] - iArr2[0];
        rect.set(i16, i15, view.getWidth() + i16, view.getHeight() + i15);
    }

    /* renamed from: H */
    public final CharSequence m5518H(CharSequence charSequence) {
        if (!this.f8139R || this.f8124H == null) {
            return charSequence;
        }
        int textSize = (int) (this.f8145s.getTextSize() * 1.25d);
        this.f8124H.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f8124H), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* renamed from: I */
    public final boolean m5519I() {
        SearchableInfo searchableInfo = this.f8113B0;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = this.f8113B0.getVoiceSearchLaunchWebSearch() ? this.f8130K : this.f8113B0.getVoiceSearchLaunchRecognizer() ? this.f8132L : null;
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: J */
    public boolean m5520J() {
        return this.f8140S;
    }

    /* renamed from: L */
    public final boolean m5521L() {
        return (this.f8142U || this.f8152w0) && !m5520J();
    }

    /* renamed from: M */
    public final void m5522M(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e14) {
            Log.e("SearchView", "Failed launch activity: " + intent, e14);
        }
    }

    /* renamed from: N */
    public void m5523N(int i14, String str, String str2) {
        getContext().startActivity(m5511A("android.intent.action.SEARCH", null, null, str2, i14, str));
    }

    /* renamed from: O */
    public final boolean m5524O(int i14, int i15, String str) {
        Cursor cursorMo26718b = this.f8141T.mo26718b();
        if (cursorMo26718b == null || !cursorMo26718b.moveToPosition(i14)) {
            return false;
        }
        m5522M(m5512B(cursorMo26718b, i15, str));
        return true;
    }

    /* renamed from: P */
    public void m5525P() {
        if (!TextUtils.isEmpty(this.f8145s.getText())) {
            this.f8145s.setText("");
            this.f8145s.requestFocus();
            this.f8145s.setImeVisibility(true);
        } else if (this.f8139R) {
            InterfaceC1661l interfaceC1661l = this.f8136O;
            if (interfaceC1661l == null || !interfaceC1661l.mo5555a()) {
                clearFocus();
                m5544i0(true);
            }
        }
    }

    /* renamed from: Q */
    public boolean m5526Q(int i14, int i15, String str) {
        m5524O(i14, 0, null);
        this.f8145s.setImeVisibility(false);
        m5515E();
        return true;
    }

    /* renamed from: R */
    public boolean m5527R(int i14) {
        m5536a0(i14);
        return true;
    }

    /* renamed from: S */
    public void m5528S(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: T */
    public void m5529T() {
        m5544i0(false);
        this.f8145s.requestFocus();
        this.f8145s.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f8138Q;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* renamed from: U */
    public void m5530U() {
        Editable text = this.f8145s.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        InterfaceC1662m interfaceC1662m = this.f8135N;
        if (interfaceC1662m == null || !interfaceC1662m.onQueryTextSubmit(text.toString())) {
            if (this.f8113B0 != null) {
                m5523N(0, null, text.toString());
            }
            this.f8145s.setImeVisibility(false);
            m5515E();
        }
    }

    /* renamed from: V */
    public boolean m5531V(View view, int i14, KeyEvent keyEvent) {
        if (this.f8113B0 != null && this.f8141T != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i14 == 66 || i14 == 84 || i14 == 61) {
                return m5526Q(this.f8145s.getListSelection(), 0, null);
            }
            if (i14 == 21 || i14 == 22) {
                this.f8145s.setSelection(i14 == 21 ? 0 : this.f8145s.length());
                this.f8145s.setListSelection(0);
                this.f8145s.clearListSelection();
                this.f8145s.m5550b();
                return true;
            }
            if (i14 == 19) {
                this.f8145s.getListSelection();
                return false;
            }
        }
        return false;
    }

    /* renamed from: W */
    public void m5532W(CharSequence charSequence) {
        Editable text = this.f8145s.getText();
        this.f8156y0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        m5543h0(!zIsEmpty);
        m5545j0(zIsEmpty);
        m5538c0();
        m5542g0();
        if (this.f8135N != null && !TextUtils.equals(charSequence, this.f8154x0)) {
            this.f8135N.onQueryTextChange(charSequence.toString());
        }
        this.f8154x0 = charSequence.toString();
    }

    /* renamed from: X */
    public void m5533X() {
        m5544i0(m5520J());
        m5535Z();
        if (this.f8145s.hasFocus()) {
            m5516F();
        }
    }

    /* renamed from: Y */
    public void m5534Y() {
        SearchableInfo searchableInfo = this.f8113B0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(m5514D(this.f8130K, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(m5513C(this.f8132L, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    /* renamed from: Z */
    public final void m5535Z() {
        post(this.f8117D0);
    }

    /* renamed from: a0 */
    public final void m5536a0(int i14) {
        Editable text = this.f8145s.getText();
        Cursor cursorMo26718b = this.f8141T.mo26718b();
        if (cursorMo26718b == null) {
            return;
        }
        if (!cursorMo26718b.moveToPosition(i14)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceConvertToString = this.f8141T.convertToString(cursorMo26718b);
        if (charSequenceConvertToString != null) {
            setQuery(charSequenceConvertToString);
        } else {
            setQuery(text);
        }
    }

    /* renamed from: b0 */
    public void m5537b0(CharSequence charSequence, boolean z14) {
        this.f8145s.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f8145s;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f8156y0 = charSequence;
        }
        if (!z14 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m5530U();
    }

    /* renamed from: c0 */
    public final void m5538c0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f8145s.getText());
        this.f8155y.setVisibility(!zIsEmpty || (this.f8139R && !this.f8158z0) ? 0 : 8);
        Drawable drawable = this.f8155y.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f8148u0 = true;
        super.clearFocus();
        this.f8145s.clearFocus();
        this.f8145s.setImeVisibility(false);
        this.f8148u0 = false;
    }

    /* renamed from: d0 */
    public void m5539d0() {
        int[] iArr = this.f8145s.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f8147u.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f8149v.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* renamed from: e0 */
    public final void m5540e0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f8145s;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m5518H(queryHint));
    }

    /* renamed from: f0 */
    public final void m5541f0() {
        this.f8145s.setThreshold(this.f8113B0.getSuggestThreshold());
        this.f8145s.setImeOptions(this.f8113B0.getImeOptions());
        int inputType = this.f8113B0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f8113B0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f8145s.setInputType(inputType);
        AbstractC5969a abstractC5969a = this.f8141T;
        if (abstractC5969a != null) {
            abstractC5969a.mo5914a(null);
        }
        if (this.f8113B0.getSuggestAuthority() != null) {
            ViewOnClickListenerC1717z viewOnClickListenerC1717z = new ViewOnClickListenerC1717z(getContext(), this, this.f8113B0, this.f8121F0);
            this.f8141T = viewOnClickListenerC1717z;
            this.f8145s.setAdapter(viewOnClickListenerC1717z);
            ((ViewOnClickListenerC1717z) this.f8141T).m5910F(this.f8144W ? 2 : 1);
        }
    }

    /* renamed from: g0 */
    public final void m5542g0() {
        this.f8149v.setVisibility((m5521L() && (this.f8153x.getVisibility() == 0 || this.f8157z.getVisibility() == 0)) ? 0 : 8);
    }

    public int getImeOptions() {
        return this.f8145s.getImeOptions();
    }

    public int getInputType() {
        return this.f8145s.getInputType();
    }

    public int getMaxWidth() {
        return this.f8150v0;
    }

    public CharSequence getQuery() {
        return this.f8145s.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f8143V;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f8113B0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f8134M : getContext().getText(this.f8113B0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f8128J;
    }

    public int getSuggestionRowLayout() {
        return this.f8126I;
    }

    public AbstractC5969a getSuggestionsAdapter() {
        return this.f8141T;
    }

    /* renamed from: h0 */
    public final void m5543h0(boolean z14) {
        this.f8153x.setVisibility((this.f8142U && m5521L() && hasFocus() && (z14 || !this.f8152w0)) ? 0 : 8);
    }

    /* renamed from: i0 */
    public final void m5544i0(boolean z14) {
        this.f8140S = z14;
        int i14 = 8;
        int i15 = z14 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f8145s.getText());
        this.f8151w.setVisibility(i15);
        m5543h0(!zIsEmpty);
        this.f8146t.setVisibility(z14 ? 8 : 0);
        if (this.f8122G.getDrawable() != null && !this.f8139R) {
            i14 = 0;
        }
        this.f8122G.setVisibility(i14);
        m5538c0();
        m5545j0(zIsEmpty);
        m5542g0();
    }

    /* renamed from: j0 */
    public final void m5545j0(boolean z14) {
        int i14 = 8;
        if (this.f8152w0 && !m5520J() && z14) {
            this.f8153x.setVisibility(8);
            i14 = 0;
        }
        this.f8157z.setVisibility(i14);
    }

    @Override // p330j.InterfaceC35846c
    public void onActionViewCollapsed() {
        m5537b0("", false);
        clearFocus();
        m5544i0(true);
        this.f8145s.setImeOptions(this.f8111A0);
        this.f8158z0 = false;
    }

    @Override // p330j.InterfaceC35846c
    public void onActionViewExpanded() {
        if (this.f8158z0) {
            return;
        }
        this.f8158z0 = true;
        int imeOptions = this.f8145s.getImeOptions();
        this.f8111A0 = imeOptions;
        this.f8145s.setImeOptions(imeOptions | 33554432);
        this.f8145s.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f8117D0);
        post(this.f8119E0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        if (z14) {
            m5517G(this.f8145s, this.f8114C);
            Rect rect = this.f8116D;
            Rect rect2 = this.f8114C;
            rect.set(rect2.left, 0, rect2.right, i17 - i15);
            C1665p c1665p = this.f8112B;
            if (c1665p != null) {
                c1665p.m5556a(this.f8116D, this.f8114C);
                return;
            }
            C1665p c1665p2 = new C1665p(this.f8116D, this.f8114C, this.f8145s);
            this.f8112B = c1665p2;
            setTouchDelegate(c1665p2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i14, int i15) {
        int i16;
        if (m5520J()) {
            super.onMeasure(i14, i15);
            return;
        }
        int mode = View.MeasureSpec.getMode(i14);
        int size = View.MeasureSpec.getSize(i14);
        if (mode == Integer.MIN_VALUE) {
            int i17 = this.f8150v0;
            size = i17 > 0 ? Math.min(i17, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f8150v0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i16 = this.f8150v0) > 0) {
            size = Math.min(i16, size);
        }
        int mode2 = View.MeasureSpec.getMode(i15);
        int size2 = View.MeasureSpec.getSize(i15);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        m5544i0(savedState.f8159f);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f8159f = m5520J();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z14) {
        super.onWindowFocusChanged(z14);
        m5535Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i14, Rect rect) {
        if (this.f8148u0 || !isFocusable()) {
            return false;
        }
        if (m5520J()) {
            return super.requestFocus(i14, rect);
        }
        boolean zRequestFocus = this.f8145s.requestFocus(i14, rect);
        if (zRequestFocus) {
            m5544i0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f8115C0 = bundle;
    }

    public void setIconified(boolean z14) {
        if (z14) {
            m5525P();
        } else {
            m5529T();
        }
    }

    public void setIconifiedByDefault(boolean z14) {
        if (this.f8139R == z14) {
            return;
        }
        this.f8139R = z14;
        m5544i0(z14);
        m5540e0();
    }

    public void setImeOptions(int i14) {
        this.f8145s.setImeOptions(i14);
    }

    public void setInputType(int i14) {
        this.f8145s.setInputType(i14);
    }

    public void setMaxWidth(int i14) {
        this.f8150v0 = i14;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC1661l interfaceC1661l) {
        this.f8136O = interfaceC1661l;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f8137P = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC1662m interfaceC1662m) {
        this.f8135N = interfaceC1662m;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f8138Q = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f8143V = charSequence;
        m5540e0();
    }

    public void setQueryRefinementEnabled(boolean z14) {
        this.f8144W = z14;
        AbstractC5969a abstractC5969a = this.f8141T;
        if (abstractC5969a instanceof ViewOnClickListenerC1717z) {
            ((ViewOnClickListenerC1717z) abstractC5969a).m5910F(z14 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f8113B0 = searchableInfo;
        if (searchableInfo != null) {
            m5541f0();
            m5540e0();
        }
        boolean zM5519I = m5519I();
        this.f8152w0 = zM5519I;
        if (zM5519I) {
            this.f8145s.setPrivateImeOptions("nm");
        }
        m5544i0(m5520J());
    }

    public void setSubmitButtonEnabled(boolean z14) {
        this.f8142U = z14;
        m5544i0(m5520J());
    }

    public void setSuggestionsAdapter(AbstractC5969a abstractC5969a) {
        this.f8141T = abstractC5969a;
        this.f8145s.setAdapter(abstractC5969a);
    }

    /* renamed from: z */
    public void m5546z() {
        if (this.f8110A.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f8147u.getPaddingLeft();
            Rect rect = new Rect();
            boolean zM5752b = C1703m0.m5752b(this);
            int dimensionPixelSize = this.f8139R ? resources.getDimensionPixelSize(C1533R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(C1533R.dimen.abc_dropdownitem_text_padding_left) : 0;
            this.f8145s.getDropDownBackground().getPadding(rect);
            this.f8145s.setDropDownHorizontalOffset(zM5752b ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f8145s.setDropDownWidth((((this.f8110A.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f8114C = new Rect();
        this.f8116D = new Rect();
        this.f8118E = new int[2];
        this.f8120F = new int[2];
        this.f8117D0 = new RunnableC1651b();
        this.f8119E0 = new RunnableC1652c();
        this.f8121F0 = new WeakHashMap<>();
        ViewOnClickListenerC1655f viewOnClickListenerC1655f = new ViewOnClickListenerC1655f();
        this.f8123G0 = viewOnClickListenerC1655f;
        this.f8125H0 = new ViewOnKeyListenerC1656g();
        C1657h c1657h = new C1657h();
        this.f8127I0 = c1657h;
        C1658i c1658i = new C1658i();
        this.f8129J0 = c1658i;
        C1659j c1659j = new C1659j();
        this.f8131K0 = c1659j;
        this.f8133L0 = new C1650a();
        C1689f0 c1689f0M5657v = C1689f0.m5657v(context, attributeSet, C1533R.styleable.SearchView, i14, 0);
        C46023c1.m145017l0(this, context, C1533R.styleable.SearchView, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        LayoutInflater.from(context).inflate(c1689f0M5657v.m5671n(C1533R.styleable.SearchView_layout, C1533R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(C1533R.id.search_src_text);
        this.f8145s = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f8146t = findViewById(C1533R.id.search_edit_frame);
        View viewFindViewById = findViewById(C1533R.id.search_plate);
        this.f8147u = viewFindViewById;
        View viewFindViewById2 = findViewById(C1533R.id.submit_area);
        this.f8149v = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(C1533R.id.search_button);
        this.f8151w = imageView;
        ImageView imageView2 = (ImageView) findViewById(C1533R.id.search_go_btn);
        this.f8153x = imageView2;
        ImageView imageView3 = (ImageView) findViewById(C1533R.id.search_close_btn);
        this.f8155y = imageView3;
        ImageView imageView4 = (ImageView) findViewById(C1533R.id.search_voice_btn);
        this.f8157z = imageView4;
        ImageView imageView5 = (ImageView) findViewById(C1533R.id.search_mag_icon);
        this.f8122G = imageView5;
        C46023c1.m145029r0(viewFindViewById, c1689f0M5657v.m5664g(C1533R.styleable.SearchView_queryBackground));
        C46023c1.m145029r0(viewFindViewById2, c1689f0M5657v.m5664g(C1533R.styleable.SearchView_submitBackground));
        imageView.setImageDrawable(c1689f0M5657v.m5664g(C1533R.styleable.SearchView_searchIcon));
        imageView2.setImageDrawable(c1689f0M5657v.m5664g(C1533R.styleable.SearchView_goIcon));
        imageView3.setImageDrawable(c1689f0M5657v.m5664g(C1533R.styleable.SearchView_closeIcon));
        imageView4.setImageDrawable(c1689f0M5657v.m5664g(C1533R.styleable.SearchView_voiceIcon));
        imageView5.setImageDrawable(c1689f0M5657v.m5664g(C1533R.styleable.SearchView_searchIcon));
        this.f8124H = c1689f0M5657v.m5664g(C1533R.styleable.SearchView_searchHintIcon);
        C1699k0.m5742a(imageView, getResources().getString(C1533R.string.abc_searchview_description_search));
        this.f8126I = c1689f0M5657v.m5671n(C1533R.styleable.SearchView_suggestionRowLayout, C1533R.layout.abc_search_dropdown_item_icons_2line);
        this.f8128J = c1689f0M5657v.m5671n(C1533R.styleable.SearchView_commitIcon, 0);
        imageView.setOnClickListener(viewOnClickListenerC1655f);
        imageView3.setOnClickListener(viewOnClickListenerC1655f);
        imageView2.setOnClickListener(viewOnClickListenerC1655f);
        imageView4.setOnClickListener(viewOnClickListenerC1655f);
        searchAutoComplete.setOnClickListener(viewOnClickListenerC1655f);
        searchAutoComplete.addTextChangedListener(this.f8133L0);
        searchAutoComplete.setOnEditorActionListener(c1657h);
        searchAutoComplete.setOnItemClickListener(c1658i);
        searchAutoComplete.setOnItemSelectedListener(c1659j);
        searchAutoComplete.setOnKeyListener(this.f8125H0);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC1653d());
        setIconifiedByDefault(c1689f0M5657v.m5658a(C1533R.styleable.SearchView_iconifiedByDefault, true));
        int iM5663f = c1689f0M5657v.m5663f(C1533R.styleable.SearchView_android_maxWidth, -1);
        if (iM5663f != -1) {
            setMaxWidth(iM5663f);
        }
        this.f8134M = c1689f0M5657v.m5673p(C1533R.styleable.SearchView_defaultQueryHint);
        this.f8143V = c1689f0M5657v.m5673p(C1533R.styleable.SearchView_queryHint);
        int iM5668k = c1689f0M5657v.m5668k(C1533R.styleable.SearchView_android_imeOptions, -1);
        if (iM5668k != -1) {
            setImeOptions(iM5668k);
        }
        int iM5668k2 = c1689f0M5657v.m5668k(C1533R.styleable.SearchView_android_inputType, -1);
        if (iM5668k2 != -1) {
            setInputType(iM5668k2);
        }
        setFocusable(c1689f0M5657v.m5658a(C1533R.styleable.SearchView_android_focusable, true));
        c1689f0M5657v.m5678x();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f8130K = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f8132L = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f8110A = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC1654e());
        }
        m5544i0(this.f8139R);
        m5540e0();
    }

    /* renamed from: androidx.appcompat.widget.SearchView$a */
    public class C1650a implements TextWatcher {
        public C1650a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
            SearchView.this.m5532W(charSequence);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$j */
    public class C1659j implements AdapterView.OnItemSelectedListener {
        public C1659j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i14, long j14) {
            SearchView.this.m5527R(i14);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public void setOnSuggestionListener(InterfaceC1663n interfaceC1663n) {
    }
}
