package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.C1533R;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import p423m3.C46023c1;

/* loaded from: classes.dex */
public class AlertController {

    /* renamed from: A */
    public NestedScrollView f7336A;

    /* renamed from: C */
    public Drawable f7338C;

    /* renamed from: D */
    public ImageView f7339D;

    /* renamed from: E */
    public TextView f7340E;

    /* renamed from: F */
    public TextView f7341F;

    /* renamed from: G */
    public View f7342G;

    /* renamed from: H */
    public ListAdapter f7343H;

    /* renamed from: J */
    public int f7345J;

    /* renamed from: K */
    public int f7346K;

    /* renamed from: L */
    public int f7347L;

    /* renamed from: M */
    public int f7348M;

    /* renamed from: N */
    public int f7349N;

    /* renamed from: O */
    public int f7350O;

    /* renamed from: P */
    public boolean f7351P;

    /* renamed from: R */
    public Handler f7353R;

    /* renamed from: a */
    public final Context f7355a;

    /* renamed from: b */
    public final DialogC1574p f7356b;

    /* renamed from: c */
    public final Window f7357c;

    /* renamed from: d */
    public final int f7358d;

    /* renamed from: e */
    public CharSequence f7359e;

    /* renamed from: f */
    public CharSequence f7360f;

    /* renamed from: g */
    public ListView f7361g;

    /* renamed from: h */
    public View f7362h;

    /* renamed from: i */
    public int f7363i;

    /* renamed from: j */
    public int f7364j;

    /* renamed from: k */
    public int f7365k;

    /* renamed from: l */
    public int f7366l;

    /* renamed from: m */
    public int f7367m;

    /* renamed from: o */
    public Button f7369o;

    /* renamed from: p */
    public CharSequence f7370p;

    /* renamed from: q */
    public Message f7371q;

    /* renamed from: r */
    public Drawable f7372r;

    /* renamed from: s */
    public Button f7373s;

    /* renamed from: t */
    public CharSequence f7374t;

    /* renamed from: u */
    public Message f7375u;

    /* renamed from: v */
    public Drawable f7376v;

    /* renamed from: w */
    public Button f7377w;

    /* renamed from: x */
    public CharSequence f7378x;

    /* renamed from: y */
    public Message f7379y;

    /* renamed from: z */
    public Drawable f7380z;

    /* renamed from: n */
    public boolean f7368n = false;

    /* renamed from: B */
    public int f7337B = 0;

    /* renamed from: I */
    public int f7344I = -1;

    /* renamed from: Q */
    public int f7352Q = 0;

    /* renamed from: S */
    public final View.OnClickListener f7354S = new ViewOnClickListenerC1534a();

    public static class RecycleListView extends ListView {

        /* renamed from: d */
        public final int f7381d;

        /* renamed from: e */
        public final int f7382e;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1533R.styleable.RecycleListView);
            this.f7382e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1533R.styleable.RecycleListView_paddingBottomNoButtons, -1);
            this.f7381d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1533R.styleable.RecycleListView_paddingTopNoTitle, -1);
        }

        /* renamed from: a */
        public void m4863a(boolean z14, boolean z15) {
            if (z15 && z14) {
                return;
            }
            setPadding(getPaddingLeft(), z14 ? getPaddingTop() : this.f7381d, getPaddingRight(), z15 ? getPaddingBottom() : this.f7382e);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$a */
    public class ViewOnClickListenerC1534a implements View.OnClickListener {
        public ViewOnClickListenerC1534a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            Message messageObtain = (view != alertController.f7369o || (message3 = alertController.f7371q) == null) ? (view != alertController.f7373s || (message2 = alertController.f7375u) == null) ? (view != alertController.f7377w || (message = alertController.f7379y) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f7353R.obtainMessage(1, alertController2.f7356b).sendToTarget();
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$b */
    public static class C1535b {

        /* renamed from: A */
        public int f7384A;

        /* renamed from: B */
        public int f7385B;

        /* renamed from: C */
        public int f7386C;

        /* renamed from: D */
        public int f7387D;

        /* renamed from: F */
        public boolean[] f7389F;

        /* renamed from: G */
        public boolean f7390G;

        /* renamed from: H */
        public boolean f7391H;

        /* renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f7393J;

        /* renamed from: K */
        public Cursor f7394K;

        /* renamed from: L */
        public String f7395L;

        /* renamed from: M */
        public String f7396M;

        /* renamed from: N */
        public boolean f7397N;

        /* renamed from: O */
        public AdapterView.OnItemSelectedListener f7398O;

        /* renamed from: a */
        public final Context f7400a;

        /* renamed from: b */
        public final LayoutInflater f7401b;

        /* renamed from: d */
        public Drawable f7403d;

        /* renamed from: f */
        public CharSequence f7405f;

        /* renamed from: g */
        public View f7406g;

        /* renamed from: h */
        public CharSequence f7407h;

        /* renamed from: i */
        public CharSequence f7408i;

        /* renamed from: j */
        public Drawable f7409j;

        /* renamed from: k */
        public DialogInterface.OnClickListener f7410k;

        /* renamed from: l */
        public CharSequence f7411l;

        /* renamed from: m */
        public Drawable f7412m;

        /* renamed from: n */
        public DialogInterface.OnClickListener f7413n;

        /* renamed from: o */
        public CharSequence f7414o;

        /* renamed from: p */
        public Drawable f7415p;

        /* renamed from: q */
        public DialogInterface.OnClickListener f7416q;

        /* renamed from: s */
        public DialogInterface.OnCancelListener f7418s;

        /* renamed from: t */
        public DialogInterface.OnDismissListener f7419t;

        /* renamed from: u */
        public DialogInterface.OnKeyListener f7420u;

        /* renamed from: v */
        public CharSequence[] f7421v;

        /* renamed from: w */
        public ListAdapter f7422w;

        /* renamed from: x */
        public DialogInterface.OnClickListener f7423x;

        /* renamed from: y */
        public int f7424y;

        /* renamed from: z */
        public View f7425z;

        /* renamed from: c */
        public int f7402c = 0;

        /* renamed from: e */
        public int f7404e = 0;

        /* renamed from: E */
        public boolean f7388E = false;

        /* renamed from: I */
        public int f7392I = -1;

        /* renamed from: P */
        public boolean f7399P = true;

        /* renamed from: r */
        public boolean f7417r = true;

        /* renamed from: androidx.appcompat.app.AlertController$b$a */
        public class a extends ArrayAdapter<CharSequence> {

            /* renamed from: d */
            public final /* synthetic */ RecycleListView f7426d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, int i14, int i15, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i14, i15, charSequenceArr);
                this.f7426d = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i14, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i14, view, viewGroup);
                boolean[] zArr = C1535b.this.f7389F;
                if (zArr != null && zArr[i14]) {
                    this.f7426d.setItemChecked(i14, true);
                }
                return view2;
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$b$b */
        public class b extends CursorAdapter {

            /* renamed from: d */
            public final int f7428d;

            /* renamed from: e */
            public final int f7429e;

            /* renamed from: f */
            public final /* synthetic */ RecycleListView f7430f;

            /* renamed from: g */
            public final /* synthetic */ AlertController f7431g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, Cursor cursor, boolean z14, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z14);
                this.f7430f = recycleListView;
                this.f7431g = alertController;
                Cursor cursor2 = getCursor();
                this.f7428d = cursor2.getColumnIndexOrThrow(C1535b.this.f7395L);
                this.f7429e = cursor2.getColumnIndexOrThrow(C1535b.this.f7396M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f7428d));
                this.f7430f.setItemChecked(cursor.getPosition(), cursor.getInt(this.f7429e) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return C1535b.this.f7401b.inflate(this.f7431g.f7348M, viewGroup, false);
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$b$c */
        public class c implements AdapterView.OnItemClickListener {

            /* renamed from: d */
            public final /* synthetic */ AlertController f7433d;

            public c(AlertController alertController) {
                this.f7433d = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i14, long j14) {
                C1535b.this.f7423x.onClick(this.f7433d.f7356b, i14);
                if (C1535b.this.f7391H) {
                    return;
                }
                this.f7433d.f7356b.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$b$d */
        public class d implements AdapterView.OnItemClickListener {

            /* renamed from: d */
            public final /* synthetic */ RecycleListView f7435d;

            /* renamed from: e */
            public final /* synthetic */ AlertController f7436e;

            public d(RecycleListView recycleListView, AlertController alertController) {
                this.f7435d = recycleListView;
                this.f7436e = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i14, long j14) {
                boolean[] zArr = C1535b.this.f7389F;
                if (zArr != null) {
                    zArr[i14] = this.f7435d.isItemChecked(i14);
                }
                C1535b.this.f7393J.onClick(this.f7436e.f7356b, i14, this.f7435d.isItemChecked(i14));
            }
        }

        public C1535b(Context context) {
            this.f7400a = context;
            this.f7401b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* renamed from: a */
        public void m4864a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f7406g;
            if (view != null) {
                alertController.m4849l(view);
            } else {
                CharSequence charSequence = this.f7405f;
                if (charSequence != null) {
                    alertController.m4854q(charSequence);
                }
                Drawable drawable = this.f7403d;
                if (drawable != null) {
                    alertController.m4851n(drawable);
                }
                int i14 = this.f7402c;
                if (i14 != 0) {
                    alertController.m4850m(i14);
                }
                int i15 = this.f7404e;
                if (i15 != 0) {
                    alertController.m4850m(alertController.m4841d(i15));
                }
            }
            CharSequence charSequence2 = this.f7407h;
            if (charSequence2 != null) {
                alertController.m4852o(charSequence2);
            }
            CharSequence charSequence3 = this.f7408i;
            if (charSequence3 == null && this.f7409j == null) {
                alertController2 = alertController;
            } else {
                alertController.m4848k(-1, charSequence3, this.f7410k, null, this.f7409j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f7411l;
            if (charSequence4 != null || this.f7412m != null) {
                alertController2.m4848k(-2, charSequence4, this.f7413n, null, this.f7412m);
            }
            CharSequence charSequence5 = this.f7414o;
            if (charSequence5 != null || this.f7415p != null) {
                alertController2.m4848k(-3, charSequence5, this.f7416q, null, this.f7415p);
            }
            if (this.f7421v != null || this.f7394K != null || this.f7422w != null) {
                m4865b(alertController2);
            }
            View view2 = this.f7425z;
            if (view2 != null) {
                if (this.f7388E) {
                    alertController2.m4857t(view2, this.f7384A, this.f7385B, this.f7386C, this.f7387D);
                    return;
                } else {
                    alertController2.m4856s(view2);
                    return;
                }
            }
            int i16 = this.f7424y;
            if (i16 != 0) {
                alertController2.m4855r(i16);
            }
        }

        /* renamed from: b */
        public final void m4865b(AlertController alertController) {
            C1535b c1535b;
            AlertController alertController2;
            ListAdapter c1537d;
            RecycleListView recycleListView = (RecycleListView) this.f7401b.inflate(alertController.f7347L, (ViewGroup) null);
            if (!this.f7390G) {
                c1535b = this;
                alertController2 = alertController;
                int i14 = c1535b.f7391H ? alertController2.f7349N : alertController2.f7350O;
                if (c1535b.f7394K != null) {
                    c1537d = new SimpleCursorAdapter(c1535b.f7400a, i14, c1535b.f7394K, new String[]{c1535b.f7395L}, new int[]{R.id.text1});
                } else {
                    c1537d = c1535b.f7422w;
                    if (c1537d == null) {
                        c1537d = new C1537d(c1535b.f7400a, i14, R.id.text1, c1535b.f7421v);
                    }
                }
            } else if (this.f7394K == null) {
                c1535b = this;
                c1537d = c1535b.new a(this.f7400a, alertController.f7348M, R.id.text1, this.f7421v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                c1535b = this;
                alertController2 = alertController;
                c1537d = c1535b.new b(c1535b.f7400a, c1535b.f7394K, false, recycleListView, alertController2);
            }
            alertController2.f7343H = c1537d;
            alertController2.f7344I = c1535b.f7392I;
            if (c1535b.f7423x != null) {
                recycleListView.setOnItemClickListener(c1535b.new c(alertController2));
            } else if (c1535b.f7393J != null) {
                recycleListView.setOnItemClickListener(c1535b.new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = c1535b.f7398O;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (c1535b.f7391H) {
                recycleListView.setChoiceMode(1);
            } else if (c1535b.f7390G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f7361g = recycleListView;
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$c */
    public static final class HandlerC1536c extends Handler {

        /* renamed from: a */
        public WeakReference<DialogInterface> f7438a;

        public HandlerC1536c(DialogInterface dialogInterface) {
            this.f7438a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i14 = message.what;
            if (i14 == -3 || i14 == -2 || i14 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f7438a.get(), message.what);
            } else {
                if (i14 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$d */
    public static class C1537d extends ArrayAdapter<CharSequence> {
        public C1537d(Context context, int i14, int i15, CharSequence[] charSequenceArr) {
            super(context, i14, i15, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i14) {
            return i14;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, DialogC1574p dialogC1574p, Window window) {
        this.f7355a = context;
        this.f7356b = dialogC1574p;
        this.f7357c = window;
        this.f7353R = new HandlerC1536c(dialogC1574p);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C1533R.styleable.AlertDialog, C1533R.attr.alertDialogStyle, 0);
        this.f7345J = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.AlertDialog_android_layout, 0);
        this.f7346K = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.f7347L = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.AlertDialog_listLayout, 0);
        this.f7348M = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.f7349N = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.f7350O = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.AlertDialog_listItemLayout, 0);
        this.f7351P = typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.AlertDialog_showTitle, true);
        this.f7358d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1533R.styleable.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogC1574p.supportRequestWindowFeature(1);
    }

    /* renamed from: a */
    public static boolean m4837a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m4837a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z */
    public static boolean m4838z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C1533R.attr.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    /* renamed from: b */
    public final void m4839b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    public Button m4840c(int i14) {
        if (i14 == -3) {
            return this.f7377w;
        }
        if (i14 == -2) {
            return this.f7373s;
        }
        if (i14 != -1) {
            return null;
        }
        return this.f7369o;
    }

    /* renamed from: d */
    public int m4841d(int i14) {
        TypedValue typedValue = new TypedValue();
        this.f7355a.getTheme().resolveAttribute(i14, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: e */
    public ListView m4842e() {
        return this.f7361g;
    }

    /* renamed from: f */
    public void m4843f() {
        this.f7356b.setContentView(m4847j());
        m4862y();
    }

    /* renamed from: g */
    public boolean m4844g(int i14, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f7336A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    /* renamed from: h */
    public boolean m4845h(int i14, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f7336A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    /* renamed from: i */
    public final ViewGroup m4846i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: j */
    public final int m4847j() {
        int i14 = this.f7346K;
        return i14 == 0 ? this.f7345J : this.f7352Q == 1 ? i14 : this.f7345J;
    }

    /* renamed from: k */
    public void m4848k(int i14, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f7353R.obtainMessage(i14, onClickListener);
        }
        if (i14 == -3) {
            this.f7378x = charSequence;
            this.f7379y = message;
            this.f7380z = drawable;
        } else if (i14 == -2) {
            this.f7374t = charSequence;
            this.f7375u = message;
            this.f7376v = drawable;
        } else {
            if (i14 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f7370p = charSequence;
            this.f7371q = message;
            this.f7372r = drawable;
        }
    }

    /* renamed from: l */
    public void m4849l(View view) {
        this.f7342G = view;
    }

    /* renamed from: m */
    public void m4850m(int i14) {
        this.f7338C = null;
        this.f7337B = i14;
        ImageView imageView = this.f7339D;
        if (imageView != null) {
            if (i14 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f7339D.setImageResource(this.f7337B);
            }
        }
    }

    /* renamed from: n */
    public void m4851n(Drawable drawable) {
        this.f7338C = drawable;
        this.f7337B = 0;
        ImageView imageView = this.f7339D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f7339D.setImageDrawable(drawable);
            }
        }
    }

    /* renamed from: o */
    public void m4852o(CharSequence charSequence) {
        this.f7360f = charSequence;
        TextView textView = this.f7341F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: p */
    public final void m4853p(ViewGroup viewGroup, View view, int i14, int i15) {
        View viewFindViewById = this.f7357c.findViewById(C1533R.id.scrollIndicatorUp);
        View viewFindViewById2 = this.f7357c.findViewById(C1533R.id.scrollIndicatorDown);
        C46023c1.m144966F0(view, i14, i15);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    /* renamed from: q */
    public void m4854q(CharSequence charSequence) {
        this.f7359e = charSequence;
        TextView textView = this.f7340E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: r */
    public void m4855r(int i14) {
        this.f7362h = null;
        this.f7363i = i14;
        this.f7368n = false;
    }

    /* renamed from: s */
    public void m4856s(View view) {
        this.f7362h = view;
        this.f7363i = 0;
        this.f7368n = false;
    }

    /* renamed from: t */
    public void m4857t(View view, int i14, int i15, int i16, int i17) {
        this.f7362h = view;
        this.f7363i = 0;
        this.f7368n = true;
        this.f7364j = i14;
        this.f7365k = i15;
        this.f7366l = i16;
        this.f7367m = i17;
    }

    /* renamed from: u */
    public final void m4858u(ViewGroup viewGroup) {
        int i14;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f7369o = button;
        button.setOnClickListener(this.f7354S);
        if (TextUtils.isEmpty(this.f7370p) && this.f7372r == null) {
            this.f7369o.setVisibility(8);
            i14 = 0;
        } else {
            this.f7369o.setText(this.f7370p);
            Drawable drawable = this.f7372r;
            if (drawable != null) {
                int i15 = this.f7358d;
                drawable.setBounds(0, 0, i15, i15);
                this.f7369o.setCompoundDrawables(this.f7372r, null, null, null);
            }
            this.f7369o.setVisibility(0);
            i14 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f7373s = button2;
        button2.setOnClickListener(this.f7354S);
        if (TextUtils.isEmpty(this.f7374t) && this.f7376v == null) {
            this.f7373s.setVisibility(8);
        } else {
            this.f7373s.setText(this.f7374t);
            Drawable drawable2 = this.f7376v;
            if (drawable2 != null) {
                int i16 = this.f7358d;
                drawable2.setBounds(0, 0, i16, i16);
                this.f7373s.setCompoundDrawables(this.f7376v, null, null, null);
            }
            this.f7373s.setVisibility(0);
            i14 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f7377w = button3;
        button3.setOnClickListener(this.f7354S);
        if (TextUtils.isEmpty(this.f7378x) && this.f7380z == null) {
            this.f7377w.setVisibility(8);
        } else {
            this.f7377w.setText(this.f7378x);
            Drawable drawable3 = this.f7380z;
            if (drawable3 != null) {
                int i17 = this.f7358d;
                drawable3.setBounds(0, 0, i17, i17);
                this.f7377w.setCompoundDrawables(this.f7380z, null, null, null);
            }
            this.f7377w.setVisibility(0);
            i14 |= 4;
        }
        if (m4838z(this.f7355a)) {
            if (i14 == 1) {
                m4839b(this.f7369o);
            } else if (i14 == 2) {
                m4839b(this.f7373s);
            } else if (i14 == 4) {
                m4839b(this.f7377w);
            }
        }
        if (i14 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* renamed from: v */
    public final void m4859v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f7357c.findViewById(C1533R.id.scrollView);
        this.f7336A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f7336A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f7341F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f7360f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f7336A.removeView(this.f7341F);
        if (this.f7361g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f7336A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f7336A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f7361g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* renamed from: w */
    public final void m4860w(ViewGroup viewGroup) {
        View viewInflate = this.f7362h;
        if (viewInflate == null) {
            viewInflate = this.f7363i != 0 ? LayoutInflater.from(this.f7355a).inflate(this.f7363i, viewGroup, false) : null;
        }
        boolean z14 = viewInflate != null;
        if (!z14 || !m4837a(viewInflate)) {
            this.f7357c.setFlags(131072, 131072);
        }
        if (!z14) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f7357c.findViewById(C1533R.id.custom);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f7368n) {
            frameLayout.setPadding(this.f7364j, this.f7365k, this.f7366l, this.f7367m);
        }
        if (this.f7361g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.C1642a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* renamed from: x */
    public final void m4861x(ViewGroup viewGroup) {
        if (this.f7342G != null) {
            viewGroup.addView(this.f7342G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f7357c.findViewById(C1533R.id.title_template).setVisibility(8);
            return;
        }
        this.f7339D = (ImageView) this.f7357c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f7359e) || !this.f7351P) {
            this.f7357c.findViewById(C1533R.id.title_template).setVisibility(8);
            this.f7339D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f7357c.findViewById(C1533R.id.alertTitle);
        this.f7340E = textView;
        textView.setText(this.f7359e);
        int i14 = this.f7337B;
        if (i14 != 0) {
            this.f7339D.setImageResource(i14);
            return;
        }
        Drawable drawable = this.f7338C;
        if (drawable != null) {
            this.f7339D.setImageDrawable(drawable);
        } else {
            this.f7340E.setPadding(this.f7339D.getPaddingLeft(), this.f7339D.getPaddingTop(), this.f7339D.getPaddingRight(), this.f7339D.getPaddingBottom());
            this.f7339D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    public final void m4862y() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f7357c.findViewById(C1533R.id.parentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(C1533R.id.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(C1533R.id.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(C1533R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(C1533R.id.customPanel);
        m4860w(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(C1533R.id.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(C1533R.id.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(C1533R.id.buttonPanel);
        ViewGroup viewGroupM4846i = m4846i(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM4846i2 = m4846i(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupM4846i3 = m4846i(viewFindViewById9, viewFindViewById6);
        m4859v(viewGroupM4846i2);
        m4858u(viewGroupM4846i3);
        m4861x(viewGroupM4846i);
        boolean z14 = viewGroup.getVisibility() != 8;
        boolean z15 = (viewGroupM4846i == null || viewGroupM4846i.getVisibility() == 8) ? 0 : 1;
        boolean z16 = (viewGroupM4846i3 == null || viewGroupM4846i3.getVisibility() == 8) ? false : true;
        if (!z16 && viewGroupM4846i2 != null && (viewFindViewById2 = viewGroupM4846i2.findViewById(C1533R.id.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z15 != 0) {
            NestedScrollView nestedScrollView = this.f7336A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f7360f == null && this.f7361g == null) ? null : viewGroupM4846i.findViewById(C1533R.id.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupM4846i2 != null && (viewFindViewById = viewGroupM4846i2.findViewById(C1533R.id.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f7361g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m4863a(z15, z16);
        }
        if (!z14) {
            View view = this.f7361g;
            if (view == null) {
                view = this.f7336A;
            }
            if (view != null) {
                m4853p(viewGroupM4846i2, view, z15 | (z16 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f7361g;
        if (listView2 == null || (listAdapter = this.f7343H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i14 = this.f7344I;
        if (i14 > -1) {
            listView2.setItemChecked(i14, true);
            listView2.setSelection(i14);
        }
    }
}
