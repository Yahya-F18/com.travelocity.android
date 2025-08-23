package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;
import androidx.emoji2.text.C3951f;
import java.util.Arrays;
import java.util.Set;
import p370k4.AbstractC38673e;
import p370k4.C38677i;
import p370k4.C38679k;

/* compiled from: EmojiProcessor.java */
/* renamed from: androidx.emoji2.text.d */
/* loaded from: classes.dex */
public final class C3949d {

    /* renamed from: a */
    @NonNull
    public final C3948c.j f21924a;

    /* renamed from: b */
    @NonNull
    public final C3951f f21925b;

    /* renamed from: c */
    @NonNull
    public C3948c.e f21926c;

    /* renamed from: d */
    public final boolean f21927d;

    /* renamed from: e */
    public final int[] f21928e;

    /* compiled from: EmojiProcessor.java */
    /* renamed from: androidx.emoji2.text.d$a */
    public static final class a {
        /* renamed from: a */
        public static int m17996a(CharSequence charSequence, int i14, int i15) {
            int length = charSequence.length();
            if (i14 < 0 || length < i14 || i15 < 0) {
                return -1;
            }
            while (true) {
                boolean z14 = false;
                while (i15 != 0) {
                    i14--;
                    if (i14 < 0) {
                        return z14 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i14);
                    if (z14) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i15--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i15--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z14 = true;
                    }
                }
                return i14;
            }
        }

        /* renamed from: b */
        public static int m17997b(CharSequence charSequence, int i14, int i15) {
            int length = charSequence.length();
            if (i14 < 0 || length < i14 || i15 < 0) {
                return -1;
            }
            while (true) {
                boolean z14 = false;
                while (i15 != 0) {
                    if (i14 >= length) {
                        if (z14) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i14);
                    if (z14) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i15--;
                        i14++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i15--;
                        i14++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i14++;
                        z14 = true;
                    }
                }
                return i14;
            }
        }
    }

    /* compiled from: EmojiProcessor.java */
    /* renamed from: androidx.emoji2.text.d$b */
    public static class b implements c<C38679k> {

        /* renamed from: a */
        public C38679k f21929a;

        /* renamed from: b */
        public final C3948c.j f21930b;

        public b(C38679k c38679k, C3948c.j jVar) {
            this.f21929a = c38679k;
            this.f21930b = jVar;
        }

        @Override // androidx.emoji2.text.C3949d.c
        /* renamed from: a */
        public boolean mo17998a(@NonNull CharSequence charSequence, int i14, int i15, C38677i c38677i) {
            if (c38677i.m115634k()) {
                return true;
            }
            if (this.f21929a == null) {
                this.f21929a = new C38679k(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f21929a.setSpan(this.f21930b.mo17984a(c38677i), i14, i15, 33);
            return true;
        }

        @Override // androidx.emoji2.text.C3949d.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C38679k getResult() {
            return this.f21929a;
        }
    }

    /* compiled from: EmojiProcessor.java */
    /* renamed from: androidx.emoji2.text.d$c */
    public interface c<T> {
        /* renamed from: a */
        boolean mo17998a(@NonNull CharSequence charSequence, int i14, int i15, C38677i c38677i);

        T getResult();
    }

    /* compiled from: EmojiProcessor.java */
    /* renamed from: androidx.emoji2.text.d$f */
    public static final class f {

        /* renamed from: a */
        public int f21935a = 1;

        /* renamed from: b */
        public final C3951f.a f21936b;

        /* renamed from: c */
        public C3951f.a f21937c;

        /* renamed from: d */
        public C3951f.a f21938d;

        /* renamed from: e */
        public int f21939e;

        /* renamed from: f */
        public int f21940f;

        /* renamed from: g */
        public final boolean f21941g;

        /* renamed from: h */
        public final int[] f21942h;

        public f(C3951f.a aVar, boolean z14, int[] iArr) {
            this.f21936b = aVar;
            this.f21937c = aVar;
            this.f21941g = z14;
            this.f21942h = iArr;
        }

        /* renamed from: d */
        public static boolean m18002d(int i14) {
            return i14 == 65039;
        }

        /* renamed from: f */
        public static boolean m18003f(int i14) {
            return i14 == 65038;
        }

        /* renamed from: a */
        public int m18004a(int i14) {
            C3951f.a aVarM18027a = this.f21937c.m18027a(i14);
            int iM18008g = 2;
            if (this.f21935a != 2) {
                if (aVarM18027a == null) {
                    iM18008g = m18008g();
                } else {
                    this.f21935a = 2;
                    this.f21937c = aVarM18027a;
                    this.f21940f = 1;
                }
            } else if (aVarM18027a != null) {
                this.f21937c = aVarM18027a;
                this.f21940f++;
            } else if (m18003f(i14)) {
                iM18008g = m18008g();
            } else if (!m18002d(i14)) {
                if (this.f21937c.m18028b() != null) {
                    iM18008g = 3;
                    if (this.f21940f != 1 || m18009h()) {
                        this.f21938d = this.f21937c;
                        m18008g();
                    } else {
                        iM18008g = m18008g();
                    }
                } else {
                    iM18008g = m18008g();
                }
            }
            this.f21939e = i14;
            return iM18008g;
        }

        /* renamed from: b */
        public C38677i m18005b() {
            return this.f21937c.m18028b();
        }

        /* renamed from: c */
        public C38677i m18006c() {
            return this.f21938d.m18028b();
        }

        /* renamed from: e */
        public boolean m18007e() {
            if (this.f21935a != 2 || this.f21937c.m18028b() == null) {
                return false;
            }
            return this.f21940f > 1 || m18009h();
        }

        /* renamed from: g */
        public final int m18008g() {
            this.f21935a = 1;
            this.f21937c = this.f21936b;
            this.f21940f = 0;
            return 1;
        }

        /* renamed from: h */
        public final boolean m18009h() {
            if (this.f21937c.m18028b().m115633j() || m18002d(this.f21939e)) {
                return true;
            }
            if (this.f21941g) {
                if (this.f21942h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f21942h, this.f21937c.m18028b().m115625b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public C3949d(@NonNull C3951f c3951f, @NonNull C3948c.j jVar, @NonNull C3948c.e eVar, boolean z14, int[] iArr, @NonNull Set<int[]> set) {
        this.f21924a = jVar;
        this.f21925b = c3951f;
        this.f21926c = eVar;
        this.f21927d = z14;
        this.f21928e = iArr;
        m17993i(set);
    }

    /* renamed from: a */
    public static boolean m17985a(@NonNull Editable editable, @NonNull KeyEvent keyEvent, boolean z14) {
        AbstractC38673e[] abstractC38673eArr;
        if (m17989h(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!m17988g(selectionStart, selectionEnd) && (abstractC38673eArr = (AbstractC38673e[]) editable.getSpans(selectionStart, selectionEnd, AbstractC38673e.class)) != null && abstractC38673eArr.length > 0) {
            for (AbstractC38673e abstractC38673e : abstractC38673eArr) {
                int spanStart = editable.getSpanStart(abstractC38673e);
                int spanEnd = editable.getSpanEnd(abstractC38673e);
                if ((z14 && spanStart == selectionStart) || ((!z14 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m17986d(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i14, int i15, boolean z14) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i14 >= 0 && i15 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (m17988g(selectionStart, selectionEnd)) {
                return false;
            }
            if (z14) {
                iMax = a.m17996a(editable, selectionStart, Math.max(i14, 0));
                iMin = a.m17997b(editable, selectionEnd, Math.max(i15, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i14, 0);
                iMin = Math.min(selectionEnd + i15, editable.length());
            }
            AbstractC38673e[] abstractC38673eArr = (AbstractC38673e[]) editable.getSpans(iMax, iMin, AbstractC38673e.class);
            if (abstractC38673eArr != null && abstractC38673eArr.length > 0) {
                for (AbstractC38673e abstractC38673e : abstractC38673eArr) {
                    int spanStart = editable.getSpanStart(abstractC38673e);
                    int spanEnd = editable.getSpanEnd(abstractC38673e);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m17987e(@NonNull Editable editable, int i14, @NonNull KeyEvent keyEvent) {
        if (!(i14 != 67 ? i14 != 112 ? false : m17985a(editable, keyEvent, true) : m17985a(editable, keyEvent, false))) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    /* renamed from: g */
    public static boolean m17988g(int i14, int i15) {
        return i14 == -1 || i15 == -1 || i14 != i15;
    }

    /* renamed from: h */
    public static boolean m17989h(@NonNull KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* renamed from: b */
    public int m17990b(@NonNull CharSequence charSequence, int i14) {
        if (i14 < 0 || i14 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            AbstractC38673e[] abstractC38673eArr = (AbstractC38673e[]) spanned.getSpans(i14, i14 + 1, AbstractC38673e.class);
            if (abstractC38673eArr.length > 0) {
                return spanned.getSpanEnd(abstractC38673eArr[0]);
            }
        }
        return ((d) m17995k(charSequence, Math.max(0, i14 - 16), Math.min(charSequence.length(), i14 + 16), Integer.MAX_VALUE, true, new d(i14))).f21933c;
    }

    /* renamed from: c */
    public int m17991c(@NonNull CharSequence charSequence, int i14) {
        if (i14 < 0 || i14 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            AbstractC38673e[] abstractC38673eArr = (AbstractC38673e[]) spanned.getSpans(i14, i14 + 1, AbstractC38673e.class);
            if (abstractC38673eArr.length > 0) {
                return spanned.getSpanStart(abstractC38673eArr[0]);
            }
        }
        return ((d) m17995k(charSequence, Math.max(0, i14 - 16), Math.min(charSequence.length(), i14 + 16), Integer.MAX_VALUE, true, new d(i14))).f21932b;
    }

    /* renamed from: f */
    public final boolean m17992f(CharSequence charSequence, int i14, int i15, C38677i c38677i) {
        if (c38677i.m115627d() == 0) {
            c38677i.m115636m(this.f21926c.mo17951a(charSequence, i14, i15, c38677i.m115631h()));
        }
        return c38677i.m115627d() == 2;
    }

    /* renamed from: i */
    public final void m17993i(@NonNull Set<int[]> set) {
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr : set) {
            String str = new String(iArr, 0, iArr.length);
            m17995k(str, 0, str.length(), 1, true, new e(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[Catch: all -> 0x002a, TRY_ENTER, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:69:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:69:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[Catch: all -> 0x00b0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:35:0x0069, B:44:0x0085, B:19:0x0031), top: B:65:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.CharSequence m17994j(@androidx.annotation.NonNull java.lang.CharSequence r11, int r12, int r13, int r14, boolean r15) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r1 = r11 instanceof p370k4.C38676h
            if (r1 == 0) goto La
            r0 = r11
            k4.h r0 = (p370k4.C38676h) r0
            r0.m115613a()
        La:
            java.lang.Class<k4.e> r0 = p370k4.AbstractC38673e.class
            if (r1 != 0) goto L31
            boolean r2 = r11 instanceof android.text.Spannable     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L13
            goto L31
        L13:
            boolean r2 = r11 instanceof android.text.Spanned     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L2f
            r2 = r11
            android.text.Spanned r2 = (android.text.Spanned) r2     // Catch: java.lang.Throwable -> L2a
            int r3 = r12 + (-1)
            int r4 = r13 + 1
            int r2 = r2.nextSpanTransition(r3, r4, r0)     // Catch: java.lang.Throwable -> L2a
            if (r2 > r13) goto L2f
            k4.k r2 = new k4.k     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L2a
            goto L39
        L2a:
            r0 = move-exception
            r10 = r0
            r3 = r11
            goto Lb7
        L2f:
            r2 = 0
            goto L39
        L31:
            k4.k r2 = new k4.k     // Catch: java.lang.Throwable -> Lb0
            r3 = r11
            android.text.Spannable r3 = (android.text.Spannable) r3     // Catch: java.lang.Throwable -> Lb0
            r2.<init>(r3)     // Catch: java.lang.Throwable -> Lb0
        L39:
            r3 = 0
            if (r2 == 0) goto L65
            java.lang.Object[] r4 = r2.getSpans(r12, r13, r0)     // Catch: java.lang.Throwable -> L2a
            k4.e[] r4 = (p370k4.AbstractC38673e[]) r4     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L65
            int r5 = r4.length     // Catch: java.lang.Throwable -> L2a
            if (r5 <= 0) goto L65
            int r5 = r4.length     // Catch: java.lang.Throwable -> L2a
            r6 = r3
        L49:
            if (r6 >= r5) goto L65
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L2a
            int r8 = r2.getSpanStart(r7)     // Catch: java.lang.Throwable -> L2a
            int r9 = r2.getSpanEnd(r7)     // Catch: java.lang.Throwable -> L2a
            if (r8 == r13) goto L5a
            r2.removeSpan(r7)     // Catch: java.lang.Throwable -> L2a
        L5a:
            int r12 = java.lang.Math.min(r8, r12)     // Catch: java.lang.Throwable -> L2a
            int r13 = java.lang.Math.max(r9, r13)     // Catch: java.lang.Throwable -> L2a
            int r6 = r6 + 1
            goto L49
        L65:
            r4 = r12
            r5 = r13
            if (r4 == r5) goto L6f
            int r12 = r11.length()     // Catch: java.lang.Throwable -> Lb0
            if (r4 < r12) goto L71
        L6f:
            r3 = r11
            goto Lb3
        L71:
            r12 = 2147483647(0x7fffffff, float:NaN)
            if (r14 == r12) goto L84
            if (r2 == 0) goto L84
            int r12 = r2.length()     // Catch: java.lang.Throwable -> L2a
            java.lang.Object[] r12 = r2.getSpans(r3, r12, r0)     // Catch: java.lang.Throwable -> L2a
            k4.e[] r12 = (p370k4.AbstractC38673e[]) r12     // Catch: java.lang.Throwable -> L2a
            int r12 = r12.length     // Catch: java.lang.Throwable -> L2a
            int r14 = r14 - r12
        L84:
            r6 = r14
            androidx.emoji2.text.d$b r8 = new androidx.emoji2.text.d$b     // Catch: java.lang.Throwable -> Lb0
            androidx.emoji2.text.c$j r12 = r10.f21924a     // Catch: java.lang.Throwable -> Lb0
            r8.<init>(r2, r12)     // Catch: java.lang.Throwable -> Lb0
            r2 = r10
            r3 = r11
            r7 = r15
            java.lang.Object r10 = r2.m17995k(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> La4
            k4.k r10 = (p370k4.C38679k) r10     // Catch: java.lang.Throwable -> La4
            if (r10 == 0) goto La7
            android.text.Spannable r10 = r10.m115642b()     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto La3
            r11 = r3
            k4.h r11 = (p370k4.C38676h) r11
            r11.m115615d()
        La3:
            return r10
        La4:
            r0 = move-exception
        La5:
            r10 = r0
            goto Lb7
        La7:
            if (r1 == 0) goto Laf
        La9:
            r11 = r3
            k4.h r11 = (p370k4.C38676h) r11
            r11.m115615d()
        Laf:
            return r3
        Lb0:
            r0 = move-exception
            r3 = r11
            goto La5
        Lb3:
            if (r1 == 0) goto Lb6
            goto La9
        Lb6:
            return r3
        Lb7:
            if (r1 == 0) goto Lbf
            r11 = r3
            k4.h r11 = (p370k4.C38676h) r11
            r11.m115615d()
        Lbf:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.C3949d.m17994j(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }

    /* renamed from: k */
    public final <T> T m17995k(@NonNull CharSequence charSequence, int i14, int i15, int i16, boolean z14, c<T> cVar) {
        int iCharCount;
        f fVar = new f(this.f21925b.m18024f(), this.f21927d, this.f21928e);
        int i17 = 0;
        boolean zMo17998a = true;
        int iCodePointAt = Character.codePointAt(charSequence, i14);
        loop0: while (true) {
            iCharCount = i14;
            while (i14 < i15 && i17 < i16 && zMo17998a) {
                int iM18004a = fVar.m18004a(iCodePointAt);
                if (iM18004a == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i15) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i14 = iCharCount;
                } else if (iM18004a == 2) {
                    i14 += Character.charCount(iCodePointAt);
                    if (i14 < i15) {
                        iCodePointAt = Character.codePointAt(charSequence, i14);
                    }
                } else if (iM18004a == 3) {
                    if (z14 || !m17992f(charSequence, iCharCount, i14, fVar.m18006c())) {
                        zMo17998a = cVar.mo17998a(charSequence, iCharCount, i14, fVar.m18006c());
                        i17++;
                    }
                }
            }
            break loop0;
        }
        if (fVar.m18007e() && i17 < i16 && zMo17998a && (z14 || !m17992f(charSequence, iCharCount, i14, fVar.m18005b()))) {
            cVar.mo17998a(charSequence, iCharCount, i14, fVar.m18005b());
        }
        return cVar.getResult();
    }

    /* compiled from: EmojiProcessor.java */
    /* renamed from: androidx.emoji2.text.d$d */
    public static class d implements c<d> {

        /* renamed from: a */
        public final int f21931a;

        /* renamed from: b */
        public int f21932b = -1;

        /* renamed from: c */
        public int f21933c = -1;

        public d(int i14) {
            this.f21931a = i14;
        }

        @Override // androidx.emoji2.text.C3949d.c
        /* renamed from: a */
        public boolean mo17998a(@NonNull CharSequence charSequence, int i14, int i15, C38677i c38677i) {
            int i16 = this.f21931a;
            if (i14 > i16 || i16 >= i15) {
                return i15 <= i16;
            }
            this.f21932b = i14;
            this.f21933c = i15;
            return false;
        }

        @Override // androidx.emoji2.text.C3949d.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public d getResult() {
            return this;
        }
    }

    /* compiled from: EmojiProcessor.java */
    /* renamed from: androidx.emoji2.text.d$e */
    public static class e implements c<e> {

        /* renamed from: a */
        public final String f21934a;

        public e(String str) {
            this.f21934a = str;
        }

        @Override // androidx.emoji2.text.C3949d.c
        /* renamed from: a */
        public boolean mo17998a(@NonNull CharSequence charSequence, int i14, int i15, C38677i c38677i) {
            if (!TextUtils.equals(charSequence.subSequence(i14, i15), this.f21934a)) {
                return true;
            }
            c38677i.m115635l(true);
            return false;
        }

        @Override // androidx.emoji2.text.C3949d.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public e getResult() {
            return this;
        }
    }
}
