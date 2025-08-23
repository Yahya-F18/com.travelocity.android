package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.C1533R;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import p005a3.C0149a;
import p035b4.AbstractC5971c;

/* compiled from: SuggestionsAdapter.java */
/* renamed from: androidx.appcompat.widget.z */
/* loaded from: classes.dex */
public class ViewOnClickListenerC1717z extends AbstractC5971c implements View.OnClickListener {

    /* renamed from: A */
    public int f8446A;

    /* renamed from: B */
    public int f8447B;

    /* renamed from: o */
    public final SearchView f8448o;

    /* renamed from: p */
    public final SearchableInfo f8449p;

    /* renamed from: q */
    public final Context f8450q;

    /* renamed from: r */
    public final WeakHashMap<String, Drawable.ConstantState> f8451r;

    /* renamed from: s */
    public final int f8452s;

    /* renamed from: t */
    public boolean f8453t;

    /* renamed from: u */
    public int f8454u;

    /* renamed from: v */
    public ColorStateList f8455v;

    /* renamed from: w */
    public int f8456w;

    /* renamed from: x */
    public int f8457x;

    /* renamed from: y */
    public int f8458y;

    /* renamed from: z */
    public int f8459z;

    /* compiled from: SuggestionsAdapter.java */
    /* renamed from: androidx.appcompat.widget.z$a */
    public static final class a {

        /* renamed from: a */
        public final TextView f8460a;

        /* renamed from: b */
        public final TextView f8461b;

        /* renamed from: c */
        public final ImageView f8462c;

        /* renamed from: d */
        public final ImageView f8463d;

        /* renamed from: e */
        public final ImageView f8464e;

        public a(View view) {
            this.f8460a = (TextView) view.findViewById(R.id.text1);
            this.f8461b = (TextView) view.findViewById(R.id.text2);
            this.f8462c = (ImageView) view.findViewById(R.id.icon1);
            this.f8463d = (ImageView) view.findViewById(R.id.icon2);
            this.f8464e = (ImageView) view.findViewById(C1533R.id.edit_query);
        }
    }

    public ViewOnClickListenerC1717z(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f8453t = false;
        this.f8454u = 1;
        this.f8456w = -1;
        this.f8457x = -1;
        this.f8458y = -1;
        this.f8459z = -1;
        this.f8446A = -1;
        this.f8447B = -1;
        this.f8448o = searchView;
        this.f8449p = searchableInfo;
        this.f8452s = searchView.getSuggestionCommitIconResId();
        this.f8450q = context;
        this.f8451r = weakHashMap;
    }

    /* renamed from: B */
    public static String m5908B(Cursor cursor, int i14) {
        if (i14 == -1) {
            return null;
        }
        try {
            return cursor.getString(i14);
        } catch (Exception e14) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e14);
            return null;
        }
    }

    /* renamed from: q */
    public static String m5909q(Cursor cursor, String str) {
        return m5908B(cursor, cursor.getColumnIndex(str));
    }

    /* renamed from: F */
    public void m5910F(int i14) {
        this.f8454u = i14;
    }

    /* renamed from: N */
    public final void m5911N(ImageView imageView, Drawable drawable, int i14) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i14);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    /* renamed from: U */
    public final void m5912U(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* renamed from: Z */
    public final void m5913Z(String str, Drawable drawable) {
        if (drawable != null) {
            this.f8451r.put(str, drawable.getConstantState());
        }
    }

    @Override // p035b4.AbstractC5969a, p035b4.C5970b.a
    /* renamed from: a */
    public void mo5914a(Cursor cursor) {
        if (this.f8453t) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo5914a(cursor);
            if (cursor != null) {
                this.f8456w = cursor.getColumnIndex("suggest_text_1");
                this.f8457x = cursor.getColumnIndex("suggest_text_2");
                this.f8458y = cursor.getColumnIndex("suggest_text_2_url");
                this.f8459z = cursor.getColumnIndex("suggest_icon_1");
                this.f8446A = cursor.getColumnIndex("suggest_icon_2");
                this.f8447B = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e14) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e14);
        }
    }

    @Override // p035b4.C5970b.a
    /* renamed from: c */
    public Cursor mo5915c(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f8448o.getVisibility() == 0 && this.f8448o.getWindowVisibility() == 0) {
            try {
                Cursor cursorM5929y = m5929y(this.f8449p, string, 50);
                if (cursorM5929y != null) {
                    cursorM5929y.getCount();
                    return cursorM5929y;
                }
            } catch (RuntimeException e14) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e14);
            }
        }
        return null;
    }

    @Override // p035b4.AbstractC5969a, p035b4.C5970b.a
    public CharSequence convertToString(Cursor cursor) {
        String strM5909q;
        String strM5909q2;
        if (cursor == null) {
            return null;
        }
        String strM5909q3 = m5909q(cursor, "suggest_intent_query");
        if (strM5909q3 != null) {
            return strM5909q3;
        }
        if (this.f8449p.shouldRewriteQueryFromData() && (strM5909q2 = m5909q(cursor, "suggest_intent_data")) != null) {
            return strM5909q2;
        }
        if (!this.f8449p.shouldRewriteQueryFromText() || (strM5909q = m5909q(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strM5909q;
    }

    @Override // p035b4.AbstractC5969a
    /* renamed from: d */
    public void mo5916d(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i14 = this.f8447B;
        int i15 = i14 != -1 ? cursor.getInt(i14) : 0;
        if (aVar.f8460a != null) {
            m5912U(aVar.f8460a, m5908B(cursor, this.f8456w));
        }
        if (aVar.f8461b != null) {
            String strM5908B = m5908B(cursor, this.f8458y);
            CharSequence charSequenceM5920n = strM5908B != null ? m5920n(strM5908B) : m5908B(cursor, this.f8457x);
            if (TextUtils.isEmpty(charSequenceM5920n)) {
                TextView textView = aVar.f8460a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f8460a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f8460a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f8460a.setMaxLines(1);
                }
            }
            m5912U(aVar.f8461b, charSequenceM5920n);
        }
        ImageView imageView = aVar.f8462c;
        if (imageView != null) {
            m5911N(imageView, m5927v(cursor), 4);
        }
        ImageView imageView2 = aVar.f8463d;
        if (imageView2 != null) {
            m5911N(imageView2, m5928w(cursor), 8);
        }
        int i16 = this.f8454u;
        if (i16 != 2 && (i16 != 1 || (i15 & 1) == 0)) {
            aVar.f8464e.setVisibility(8);
            return;
        }
        aVar.f8464e.setVisibility(0);
        aVar.f8464e.setTag(aVar.f8460a.getText());
        aVar.f8464e.setOnClickListener(this);
    }

    @Override // p035b4.AbstractC5971c, p035b4.AbstractC5969a
    /* renamed from: g */
    public View mo5917g(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewMo5917g = super.mo5917g(context, cursor, viewGroup);
        viewMo5917g.setTag(new a(viewMo5917g));
        ((ImageView) viewMo5917g.findViewById(C1533R.id.edit_query)).setImageResource(this.f8452s);
        return viewMo5917g;
    }

    @Override // p035b4.AbstractC5969a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i14, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i14, view, viewGroup);
        } catch (RuntimeException e14) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e14);
            View viewMo26720f = this.mo26720f(this.f8450q, this.mo26718b(), viewGroup);
            if (viewMo26720f != null) {
                ((a) viewMo26720f.getTag()).f8460a.setText(e14.toString());
            }
            return viewMo26720f;
        }
    }

    @Override // p035b4.AbstractC5969a, android.widget.Adapter
    public View getView(int i14, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i14, view, viewGroup);
        } catch (RuntimeException e14) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e14);
            View viewMo5917g = this.mo5917g(this.f8450q, this.mo26718b(), viewGroup);
            if (viewMo5917g != null) {
                ((a) viewMo5917g.getTag()).f8460a.setText(e14.toString());
            }
            return viewMo5917g;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    /* renamed from: l0 */
    public final void m5918l0(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    /* renamed from: m */
    public final Drawable m5919m(String str) {
        Drawable.ConstantState constantState = this.f8451r.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* renamed from: n */
    public final CharSequence m5920n(CharSequence charSequence) {
        if (this.f8455v == null) {
            TypedValue typedValue = new TypedValue();
            this.f8450q.getTheme().resolveAttribute(C1533R.attr.textColorSearchUrl, typedValue, true);
            this.f8455v = this.f8450q.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f8455v, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m5918l0(mo26718b());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m5918l0(mo26718b());
    }

    /* renamed from: o */
    public final Drawable m5921o(ComponentName componentName) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = this.f8450q.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e14) {
            Log.w("SuggestionsAdapter", e14.toString());
            return null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f8448o.m5528S((CharSequence) tag);
        }
    }

    /* renamed from: p */
    public final Drawable m5922p(ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f8451r.containsKey(strFlattenToShortString)) {
            Drawable drawableM5921o = m5921o(componentName);
            this.f8451r.put(strFlattenToShortString, drawableM5921o != null ? drawableM5921o.getConstantState() : null);
            return drawableM5921o;
        }
        Drawable.ConstantState constantState = this.f8451r.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f8450q.getResources());
    }

    /* renamed from: r */
    public final Drawable m5923r() throws PackageManager.NameNotFoundException {
        Drawable drawableM5922p = m5922p(this.f8449p.getSearchActivity());
        return drawableM5922p != null ? drawableM5922p : this.f8450q.getPackageManager().getDefaultActivityIcon();
    }

    /* renamed from: s */
    public final Drawable m5924s(Uri uri) throws IOException {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m5925t(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f8450q.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    return drawableCreateFromStream;
                } catch (IOException e14) {
                    return drawableCreateFromStream;
                }
            } finally {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e142) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e142);
                }
            }
        } catch (FileNotFoundException e15) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e15.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e15.getMessage());
        return null;
    }

    /* renamed from: t */
    public Drawable m5925t(Uri uri) throws PackageManager.NameNotFoundException, NumberFormatException, FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f8450q.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* renamed from: u */
    public final Drawable m5926u(String str) throws NumberFormatException, IOException {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i14 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f8450q.getPackageName() + AgentHeaderCreator.AGENT_DIVIDER + i14;
            Drawable drawableM5919m = m5919m(str2);
            if (drawableM5919m != null) {
                return drawableM5919m;
            }
            Drawable drawable = C0149a.getDrawable(this.f8450q, i14);
            m5913Z(str2, drawable);
            return drawable;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableM5919m2 = m5919m(str);
            if (drawableM5919m2 != null) {
                return drawableM5919m2;
            }
            Drawable drawableM5924s = m5924s(Uri.parse(str));
            m5913Z(str, drawableM5924s);
            return drawableM5924s;
        }
    }

    /* renamed from: v */
    public final Drawable m5927v(Cursor cursor) throws NumberFormatException, IOException {
        int i14 = this.f8459z;
        if (i14 == -1) {
            return null;
        }
        Drawable drawableM5926u = m5926u(cursor.getString(i14));
        return drawableM5926u != null ? drawableM5926u : m5923r();
    }

    /* renamed from: w */
    public final Drawable m5928w(Cursor cursor) {
        int i14 = this.f8446A;
        if (i14 == -1) {
            return null;
        }
        return m5926u(cursor.getString(i14));
    }

    /* renamed from: y */
    public Cursor m5929y(SearchableInfo searchableInfo, String str, int i14) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i14 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i14));
        }
        return this.f8450q.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }
}
