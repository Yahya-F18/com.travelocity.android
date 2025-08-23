package p424m4;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;
import p397l3.C42826i;

/* compiled from: EmojiTextViewHelper.java */
/* renamed from: m4.f */
/* loaded from: classes.dex */
public final class C46160f {

    /* renamed from: a */
    public final b f185336a;

    /* compiled from: EmojiTextViewHelper.java */
    /* renamed from: m4.f$a */
    public static class a extends b {

        /* renamed from: a */
        public final TextView f185337a;

        /* renamed from: b */
        public final C46158d f185338b;

        /* renamed from: c */
        public boolean f185339c = true;

        public a(TextView textView) {
            this.f185337a = textView;
            this.f185338b = new C46158d(textView);
        }

        @Override // p424m4.C46160f.b
        @NonNull
        /* renamed from: a */
        public InputFilter[] mo145576a(@NonNull InputFilter[] inputFilterArr) {
            return !this.f185339c ? m145583h(inputFilterArr) : m145581f(inputFilterArr);
        }

        @Override // p424m4.C46160f.b
        /* renamed from: b */
        public boolean mo145577b() {
            return this.f185339c;
        }

        @Override // p424m4.C46160f.b
        /* renamed from: c */
        public void mo145578c(boolean z14) {
            if (z14) {
                m145587l();
            }
        }

        @Override // p424m4.C46160f.b
        /* renamed from: d */
        public void mo145579d(boolean z14) {
            this.f185339c = z14;
            m145587l();
            m145586k();
        }

        @Override // p424m4.C46160f.b
        /* renamed from: e */
        public TransformationMethod mo145580e(TransformationMethod transformationMethod) {
            return this.f185339c ? m145588m(transformationMethod) : m145585j(transformationMethod);
        }

        @NonNull
        /* renamed from: f */
        public final InputFilter[] m145581f(@NonNull InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f185338b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f185338b;
            return inputFilterArr2;
        }

        /* renamed from: g */
        public final SparseArray<InputFilter> m145582g(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i14 = 0; i14 < inputFilterArr.length; i14++) {
                InputFilter inputFilter = inputFilterArr[i14];
                if (inputFilter instanceof C46158d) {
                    sparseArray.put(i14, inputFilter);
                }
            }
            return sparseArray;
        }

        @NonNull
        /* renamed from: h */
        public final InputFilter[] m145583h(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArrayM145582g = m145582g(inputFilterArr);
            if (sparseArrayM145582g.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayM145582g.size()];
            int i14 = 0;
            for (int i15 = 0; i15 < length; i15++) {
                if (sparseArrayM145582g.indexOfKey(i15) < 0) {
                    inputFilterArr2[i14] = inputFilterArr[i15];
                    i14++;
                }
            }
            return inputFilterArr2;
        }

        /* renamed from: i */
        public void m145584i(boolean z14) {
            this.f185339c = z14;
        }

        /* renamed from: j */
        public final TransformationMethod m145585j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof C46162h ? ((C46162h) transformationMethod).m145595a() : transformationMethod;
        }

        /* renamed from: k */
        public final void m145586k() {
            this.f185337a.setFilters(mo145576a(this.f185337a.getFilters()));
        }

        /* renamed from: l */
        public void m145587l() {
            this.f185337a.setTransformationMethod(mo145580e(this.f185337a.getTransformationMethod()));
        }

        @NonNull
        /* renamed from: m */
        public final TransformationMethod m145588m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof C46162h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C46162h(transformationMethod);
        }
    }

    /* compiled from: EmojiTextViewHelper.java */
    /* renamed from: m4.f$b */
    public static class b {
        @NonNull
        /* renamed from: a */
        public InputFilter[] mo145576a(@NonNull InputFilter[] inputFilterArr) {
            throw null;
        }

        /* renamed from: b */
        public boolean mo145577b() {
            throw null;
        }

        /* renamed from: c */
        public void mo145578c(boolean z14) {
            throw null;
        }

        /* renamed from: d */
        public void mo145579d(boolean z14) {
            throw null;
        }

        /* renamed from: e */
        public TransformationMethod mo145580e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    /* compiled from: EmojiTextViewHelper.java */
    /* renamed from: m4.f$c */
    public static class c extends b {

        /* renamed from: a */
        public final a f185340a;

        public c(TextView textView) {
            this.f185340a = new a(textView);
        }

        @Override // p424m4.C46160f.b
        @NonNull
        /* renamed from: a */
        public InputFilter[] mo145576a(@NonNull InputFilter[] inputFilterArr) {
            return m145589f() ? inputFilterArr : this.f185340a.mo145576a(inputFilterArr);
        }

        @Override // p424m4.C46160f.b
        /* renamed from: b */
        public boolean mo145577b() {
            return this.f185340a.mo145577b();
        }

        @Override // p424m4.C46160f.b
        /* renamed from: c */
        public void mo145578c(boolean z14) {
            if (m145589f()) {
                return;
            }
            this.f185340a.mo145578c(z14);
        }

        @Override // p424m4.C46160f.b
        /* renamed from: d */
        public void mo145579d(boolean z14) {
            if (m145589f()) {
                this.f185340a.m145584i(z14);
            } else {
                this.f185340a.mo145579d(z14);
            }
        }

        @Override // p424m4.C46160f.b
        /* renamed from: e */
        public TransformationMethod mo145580e(TransformationMethod transformationMethod) {
            return m145589f() ? transformationMethod : this.f185340a.mo145580e(transformationMethod);
        }

        /* renamed from: f */
        public final boolean m145589f() {
            return !C3948c.m17958k();
        }
    }

    public C46160f(@NonNull TextView textView, boolean z14) {
        C42826i.m135061h(textView, "textView cannot be null");
        if (z14) {
            this.f185336a = new a(textView);
        } else {
            this.f185336a = new c(textView);
        }
    }

    @NonNull
    /* renamed from: a */
    public InputFilter[] m145571a(@NonNull InputFilter[] inputFilterArr) {
        return this.f185336a.mo145576a(inputFilterArr);
    }

    /* renamed from: b */
    public boolean m145572b() {
        return this.f185336a.mo145577b();
    }

    /* renamed from: c */
    public void m145573c(boolean z14) {
        this.f185336a.mo145578c(z14);
    }

    /* renamed from: d */
    public void m145574d(boolean z14) {
        this.f185336a.mo145579d(z14);
    }

    /* renamed from: e */
    public TransformationMethod m145575e(TransformationMethod transformationMethod) {
        return this.f185336a.mo145580e(transformationMethod);
    }
}
