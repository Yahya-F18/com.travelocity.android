package p370k4;

import android.annotation.SuppressLint;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p397l3.C42826i;

/* compiled from: SpannableBuilder.java */
/* renamed from: k4.h */
/* loaded from: classes.dex */
public final class C38676h extends SpannableStringBuilder {

    /* renamed from: d */
    @NonNull
    public final Class<?> f149581d;

    /* renamed from: e */
    @NonNull
    public final List<a> f149582e;

    /* compiled from: SpannableBuilder.java */
    /* renamed from: k4.h$a */
    public static class a implements TextWatcher, SpanWatcher {

        /* renamed from: d */
        public final Object f149583d;

        /* renamed from: e */
        public final AtomicInteger f149584e = new AtomicInteger(0);

        public a(Object obj) {
            this.f149583d = obj;
        }

        /* renamed from: a */
        public final void m115621a() {
            this.f149584e.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.f149583d).afterTextChanged(editable);
        }

        /* renamed from: b */
        public final boolean m115622b(Object obj) {
            return obj instanceof AbstractC38673e;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
            ((TextWatcher) this.f149583d).beforeTextChanged(charSequence, i14, i15, i16);
        }

        /* renamed from: c */
        public final void m115623c() {
            this.f149584e.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i14, int i15) {
            if (this.f149584e.get() <= 0 || !m115622b(obj)) {
                ((SpanWatcher) this.f149583d).onSpanAdded(spannable, obj, i14, i15);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable spannable, Object obj, int i14, int i15, int i16, int i17) {
            if (this.f149584e.get() <= 0 || !m115622b(obj)) {
                ((SpanWatcher) this.f149583d).onSpanChanged(spannable, obj, i14, i15, i16, i17);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i14, int i15) {
            if (this.f149584e.get() <= 0 || !m115622b(obj)) {
                ((SpanWatcher) this.f149583d).onSpanRemoved(spannable, obj, i14, i15);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
            ((TextWatcher) this.f149583d).onTextChanged(charSequence, i14, i15, i16);
        }
    }

    public C38676h(@NonNull Class<?> cls, @NonNull CharSequence charSequence) {
        super(charSequence);
        this.f149582e = new ArrayList();
        C42826i.m135061h(cls, "watcherClass cannot be null");
        this.f149581d = cls;
    }

    @NonNull
    /* renamed from: c */
    public static C38676h m115612c(@NonNull Class<?> cls, @NonNull CharSequence charSequence) {
        return new C38676h(cls, charSequence);
    }

    /* renamed from: a */
    public void m115613a() {
        m115614b();
    }

    /* renamed from: b */
    public final void m115614b() {
        for (int i14 = 0; i14 < this.f149582e.size(); i14++) {
            this.f149582e.get(i14).m115621a();
        }
    }

    /* renamed from: d */
    public void m115615d() {
        m115620i();
        m115616e();
    }

    /* renamed from: e */
    public final void m115616e() {
        for (int i14 = 0; i14 < this.f149582e.size(); i14++) {
            this.f149582e.get(i14).onTextChanged(this, 0, length(), length());
        }
    }

    /* renamed from: f */
    public final a m115617f(Object obj) {
        for (int i14 = 0; i14 < this.f149582e.size(); i14++) {
            a aVar = this.f149582e.get(i14);
            if (aVar.f149583d == obj) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final boolean m115618g(@NonNull Class<?> cls) {
        return this.f149581d == cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(Object obj) {
        a aVarM115617f;
        if (m115619h(obj) && (aVarM115617f = m115617f(obj)) != null) {
            obj = aVarM115617f;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(Object obj) {
        a aVarM115617f;
        if (m115619h(obj) && (aVarM115617f = m115617f(obj)) != null) {
            obj = aVarM115617f;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(Object obj) {
        a aVarM115617f;
        if (m115619h(obj) && (aVarM115617f = m115617f(obj)) != null) {
            obj = aVarM115617f;
        }
        return super.getSpanStart(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    @SuppressLint({"UnknownNullness"})
    public <T> T[] getSpans(int i14, int i15, @NonNull Class<T> cls) {
        if (!m115618g(cls)) {
            return (T[]) super.getSpans(i14, i15, cls);
        }
        a[] aVarArr = (a[]) super.getSpans(i14, i15, a.class);
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, aVarArr.length));
        for (int i16 = 0; i16 < aVarArr.length; i16++) {
            tArr[i16] = aVarArr[i16].f149583d;
        }
        return tArr;
    }

    /* renamed from: h */
    public final boolean m115619h(Object obj) {
        return obj != null && m115618g(obj.getClass());
    }

    /* renamed from: i */
    public final void m115620i() {
        for (int i14 = 0; i14 < this.f149582e.size(); i14++) {
            this.f149582e.get(i14).m115623c();
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i14, int i15, Class cls) {
        if (cls == null || m115618g(cls)) {
            cls = a.class;
        }
        return super.nextSpanTransition(i14, i15, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(Object obj) {
        a aVarM115617f;
        if (m115619h(obj)) {
            aVarM115617f = m115617f(obj);
            if (aVarM115617f != null) {
                obj = aVarM115617f;
            }
        } else {
            aVarM115617f = null;
        }
        super.removeSpan(obj);
        if (aVarM115617f != null) {
            this.f149582e.remove(aVarM115617f);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i14, int i15, int i16) {
        if (m115619h(obj)) {
            a aVar = new a(obj);
            this.f149582e.add(aVar);
            obj = aVar;
        }
        super.setSpan(obj, i14, i15, i16);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    @SuppressLint({"UnknownNullness"})
    public CharSequence subSequence(int i14, int i15) {
        return new C38676h(this.f149581d, this, i14, i15);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder delete(int i14, int i15) {
        super.delete(i14, i15);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int i14, CharSequence charSequence) {
        super.insert(i14, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int i14, int i15, CharSequence charSequence) {
        m115614b();
        super.replace(i14, i15, charSequence);
        m115620i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int i14, CharSequence charSequence, int i15, int i16) {
        super.insert(i14, charSequence, i15, i16);
        return this;
    }

    public C38676h(@NonNull Class<?> cls, @NonNull CharSequence charSequence, int i14, int i15) {
        super(charSequence, i14, i15);
        this.f149582e = new ArrayList();
        C42826i.m135061h(cls, "watcherClass cannot be null");
        this.f149581d = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int i14, int i15, CharSequence charSequence, int i16, int i17) {
        m115614b();
        super.replace(i14, i15, charSequence, i16, i17);
        m115620i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public SpannableStringBuilder append(char c14) {
        super.append(c14);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i14, int i15) {
        super.append(charSequence, i14, i15);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i14) {
        super.append(charSequence, obj, i14);
        return this;
    }
}
