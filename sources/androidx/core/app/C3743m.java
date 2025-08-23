package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.core.C3728R;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p005a3.C0149a;

/* compiled from: NotificationCompat.java */
/* renamed from: androidx.core.app.m */
/* loaded from: classes.dex */
public class C3743m {

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.core.app.m$a */
    public static class a {

        /* renamed from: a */
        public final Bundle f21052a;

        /* renamed from: b */
        public IconCompat f21053b;

        /* renamed from: c */
        public final C3753w[] f21054c;

        /* renamed from: d */
        public final C3753w[] f21055d;

        /* renamed from: e */
        public boolean f21056e;

        /* renamed from: f */
        public boolean f21057f;

        /* renamed from: g */
        public final int f21058g;

        /* renamed from: h */
        public final boolean f21059h;

        /* renamed from: i */
        @Deprecated
        public int f21060i;

        /* renamed from: j */
        public CharSequence f21061j;

        /* renamed from: k */
        public PendingIntent f21062k;

        /* renamed from: l */
        public boolean f21063l;

        /* compiled from: NotificationCompat.java */
        /* renamed from: androidx.core.app.m$a$a, reason: collision with other inner class name */
        public static final class C89243a {

            /* renamed from: a */
            public final IconCompat f21064a;

            /* renamed from: b */
            public final CharSequence f21065b;

            /* renamed from: c */
            public final PendingIntent f21066c;

            /* renamed from: d */
            public boolean f21067d;

            /* renamed from: e */
            public final Bundle f21068e;

            /* renamed from: f */
            public ArrayList<C3753w> f21069f;

            /* renamed from: g */
            public int f21070g;

            /* renamed from: h */
            public boolean f21071h;

            /* renamed from: i */
            public boolean f21072i;

            /* renamed from: j */
            public boolean f21073j;

            public C89243a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            @NonNull
            /* renamed from: a */
            public a m16294a() {
                m16295b();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<C3753w> arrayList3 = this.f21069f;
                if (arrayList3 != null) {
                    Iterator<C3753w> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        C3753w next = it.next();
                        if (next.m16466j()) {
                            arrayList.add(next);
                        } else {
                            arrayList2.add(next);
                        }
                    }
                }
                return new a(this.f21064a, this.f21065b, this.f21066c, this.f21068e, arrayList2.isEmpty() ? null : (C3753w[]) arrayList2.toArray(new C3753w[arrayList2.size()]), arrayList.isEmpty() ? null : (C3753w[]) arrayList.toArray(new C3753w[arrayList.size()]), this.f21067d, this.f21070g, this.f21071h, this.f21072i, this.f21073j);
            }

            /* renamed from: b */
            public final void m16295b() {
                if (this.f21072i && this.f21066c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C89243a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, @NonNull Bundle bundle, C3753w[] c3753wArr, boolean z14, int i14, boolean z15, boolean z16, boolean z17) {
                this.f21067d = true;
                this.f21071h = true;
                this.f21064a = iconCompat;
                this.f21065b = e.m16309d(charSequence);
                this.f21066c = pendingIntent;
                this.f21068e = bundle;
                this.f21069f = c3753wArr == null ? null : new ArrayList<>(Arrays.asList(c3753wArr));
                this.f21067d = z14;
                this.f21070g = i14;
                this.f21071h = z15;
                this.f21072i = z16;
                this.f21073j = z17;
            }
        }

        public a(int i14, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i14 != 0 ? IconCompat.m16514i(null, "", i14) : null, charSequence, pendingIntent);
        }

        /* renamed from: a */
        public PendingIntent m16284a() {
            return this.f21062k;
        }

        /* renamed from: b */
        public boolean m16285b() {
            return this.f21056e;
        }

        @NonNull
        /* renamed from: c */
        public Bundle m16286c() {
            return this.f21052a;
        }

        /* renamed from: d */
        public IconCompat m16287d() {
            int i14;
            if (this.f21053b == null && (i14 = this.f21060i) != 0) {
                this.f21053b = IconCompat.m16514i(null, "", i14);
            }
            return this.f21053b;
        }

        /* renamed from: e */
        public C3753w[] m16288e() {
            return this.f21054c;
        }

        /* renamed from: f */
        public int m16289f() {
            return this.f21058g;
        }

        /* renamed from: g */
        public boolean m16290g() {
            return this.f21057f;
        }

        /* renamed from: h */
        public CharSequence m16291h() {
            return this.f21061j;
        }

        /* renamed from: i */
        public boolean m16292i() {
            return this.f21063l;
        }

        /* renamed from: j */
        public boolean m16293j() {
            return this.f21059h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, C3753w[] c3753wArr, C3753w[] c3753wArr2, boolean z14, int i14, boolean z15, boolean z16, boolean z17) {
            this.f21057f = true;
            this.f21053b = iconCompat;
            if (iconCompat != null && iconCompat.m16519m() == 2) {
                this.f21060i = iconCompat.m16517k();
            }
            this.f21061j = e.m16309d(charSequence);
            this.f21062k = pendingIntent;
            this.f21052a = bundle == null ? new Bundle() : bundle;
            this.f21054c = c3753wArr;
            this.f21055d = c3753wArr2;
            this.f21056e = z14;
            this.f21058g = i14;
            this.f21057f = z15;
            this.f21059h = z16;
            this.f21063l = z17;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.core.app.m$b */
    public static class b extends g {

        /* renamed from: e */
        public IconCompat f21074e;

        /* renamed from: f */
        public IconCompat f21075f;

        /* renamed from: g */
        public boolean f21076g;

        /* renamed from: h */
        public CharSequence f21077h;

        /* renamed from: i */
        public boolean f21078i;

        /* compiled from: NotificationCompat.java */
        /* renamed from: androidx.core.app.m$b$a */
        public static class a {
            /* renamed from: a */
            public static void m16301a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* compiled from: NotificationCompat.java */
        /* renamed from: androidx.core.app.m$b$b, reason: collision with other inner class name */
        public static class C89244b {
            /* renamed from: a */
            public static void m16302a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            /* renamed from: b */
            public static void m16303b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            /* renamed from: c */
            public static void m16304c(Notification.BigPictureStyle bigPictureStyle, boolean z14) {
                bigPictureStyle.showBigPictureWhenCollapsed(z14);
            }
        }

        @Override // androidx.core.app.C3743m.g
        /* renamed from: b */
        public void mo16296b(InterfaceC3742l interfaceC3742l) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(interfaceC3742l.mo16281a()).setBigContentTitle(this.f21138b);
            IconCompat iconCompat = this.f21074e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C89244b.m16302a(bigContentTitle, this.f21074e.m16525s(interfaceC3742l instanceof C3745o ? ((C3745o) interfaceC3742l).m16375e() : null));
                } else if (iconCompat.m16519m() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f21074e.m16516j());
                }
            }
            if (this.f21076g) {
                if (this.f21075f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.m16301a(bigContentTitle, this.f21075f.m16525s(interfaceC3742l instanceof C3745o ? ((C3745o) interfaceC3742l).m16375e() : null));
                }
            }
            if (this.f21140d) {
                bigContentTitle.setSummaryText(this.f21139c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C89244b.m16304c(bigContentTitle, this.f21078i);
                C89244b.m16303b(bigContentTitle, this.f21077h);
            }
        }

        @Override // androidx.core.app.C3743m.g
        @NonNull
        /* renamed from: c */
        public String mo16297c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        @NonNull
        /* renamed from: h */
        public b m16298h(Bitmap bitmap) {
            this.f21075f = bitmap == null ? null : IconCompat.m16510e(bitmap);
            this.f21076g = true;
            return this;
        }

        @NonNull
        /* renamed from: i */
        public b m16299i(Bitmap bitmap) {
            this.f21074e = bitmap == null ? null : IconCompat.m16510e(bitmap);
            return this;
        }

        @NonNull
        /* renamed from: j */
        public b m16300j(CharSequence charSequence) {
            this.f21139c = e.m16309d(charSequence);
            this.f21140d = true;
            return this;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.core.app.m$c */
    public static class c extends g {

        /* renamed from: e */
        public CharSequence f21079e;

        @Override // androidx.core.app.C3743m.g
        /* renamed from: a */
        public void mo16305a(@NonNull Bundle bundle) {
            super.mo16305a(bundle);
        }

        @Override // androidx.core.app.C3743m.g
        /* renamed from: b */
        public void mo16296b(InterfaceC3742l interfaceC3742l) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(interfaceC3742l.mo16281a()).setBigContentTitle(this.f21138b).bigText(this.f21079e);
            if (this.f21140d) {
                bigTextStyleBigText.setSummaryText(this.f21139c);
            }
        }

        @Override // androidx.core.app.C3743m.g
        @NonNull
        /* renamed from: c */
        public String mo16297c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        @NonNull
        /* renamed from: h */
        public c m16306h(CharSequence charSequence) {
            this.f21079e = e.m16309d(charSequence);
            return this;
        }

        @NonNull
        /* renamed from: i */
        public c m16307i(CharSequence charSequence) {
            this.f21138b = e.m16309d(charSequence);
            return this;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.core.app.m$d */
    public static final class d {
        /* renamed from: a */
        public static Notification.BubbleMetadata m16308a(d dVar) {
            return null;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.core.app.m$g */
    public static abstract class g {

        /* renamed from: a */
        public e f21137a;

        /* renamed from: b */
        public CharSequence f21138b;

        /* renamed from: c */
        public CharSequence f21139c;

        /* renamed from: d */
        public boolean f21140d = false;

        /* renamed from: a */
        public void mo16305a(@NonNull Bundle bundle) {
            if (this.f21140d) {
                bundle.putCharSequence("android.summaryText", this.f21139c);
            }
            CharSequence charSequence = this.f21138b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strMo16297c = mo16297c();
            if (strMo16297c != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strMo16297c);
            }
        }

        /* renamed from: b */
        public abstract void mo16296b(InterfaceC3742l interfaceC3742l);

        /* renamed from: c */
        public abstract String mo16297c();

        /* renamed from: d */
        public RemoteViews m16367d(InterfaceC3742l interfaceC3742l) {
            return null;
        }

        /* renamed from: e */
        public RemoteViews m16368e(InterfaceC3742l interfaceC3742l) {
            return null;
        }

        /* renamed from: f */
        public RemoteViews m16369f(InterfaceC3742l interfaceC3742l) {
            return null;
        }

        /* renamed from: g */
        public void m16370g(e eVar) {
            if (this.f21137a != eVar) {
                this.f21137a = eVar;
                if (eVar != null) {
                    eVar.m16310A(this);
                }
            }
        }
    }

    /* renamed from: a */
    public static Bundle m16282a(@NonNull Notification notification) {
        return notification.extras;
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.core.app.m$e */
    public static class e {

        /* renamed from: A */
        public boolean f21080A;

        /* renamed from: B */
        public boolean f21081B;

        /* renamed from: C */
        public String f21082C;

        /* renamed from: D */
        public Bundle f21083D;

        /* renamed from: E */
        public int f21084E;

        /* renamed from: F */
        public int f21085F;

        /* renamed from: G */
        public Notification f21086G;

        /* renamed from: H */
        public RemoteViews f21087H;

        /* renamed from: I */
        public RemoteViews f21088I;

        /* renamed from: J */
        public RemoteViews f21089J;

        /* renamed from: K */
        public String f21090K;

        /* renamed from: L */
        public int f21091L;

        /* renamed from: M */
        public String f21092M;

        /* renamed from: N */
        public long f21093N;

        /* renamed from: O */
        public int f21094O;

        /* renamed from: P */
        public int f21095P;

        /* renamed from: Q */
        public boolean f21096Q;

        /* renamed from: R */
        public Notification f21097R;

        /* renamed from: S */
        public boolean f21098S;

        /* renamed from: T */
        public Object f21099T;

        /* renamed from: U */
        @Deprecated
        public ArrayList<String> f21100U;

        /* renamed from: a */
        public Context f21101a;

        /* renamed from: b */
        public ArrayList<a> f21102b;

        /* renamed from: c */
        @NonNull
        public ArrayList<C3751u> f21103c;

        /* renamed from: d */
        public ArrayList<a> f21104d;

        /* renamed from: e */
        public CharSequence f21105e;

        /* renamed from: f */
        public CharSequence f21106f;

        /* renamed from: g */
        public PendingIntent f21107g;

        /* renamed from: h */
        public PendingIntent f21108h;

        /* renamed from: i */
        public RemoteViews f21109i;

        /* renamed from: j */
        public IconCompat f21110j;

        /* renamed from: k */
        public CharSequence f21111k;

        /* renamed from: l */
        public int f21112l;

        /* renamed from: m */
        public int f21113m;

        /* renamed from: n */
        public boolean f21114n;

        /* renamed from: o */
        public boolean f21115o;

        /* renamed from: p */
        public g f21116p;

        /* renamed from: q */
        public CharSequence f21117q;

        /* renamed from: r */
        public CharSequence f21118r;

        /* renamed from: s */
        public CharSequence[] f21119s;

        /* renamed from: t */
        public int f21120t;

        /* renamed from: u */
        public int f21121u;

        /* renamed from: v */
        public boolean f21122v;

        /* renamed from: w */
        public String f21123w;

        /* renamed from: x */
        public boolean f21124x;

        /* renamed from: y */
        public String f21125y;

        /* renamed from: z */
        public boolean f21126z;

        /* compiled from: NotificationCompat.java */
        /* renamed from: androidx.core.app.m$e$a */
        public static class a {
            /* renamed from: a */
            public static AudioAttributes m16340a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            /* renamed from: b */
            public static AudioAttributes.Builder m16341b() {
                return new AudioAttributes.Builder();
            }

            /* renamed from: c */
            public static AudioAttributes.Builder m16342c(AudioAttributes.Builder builder, int i14) {
                return builder.setContentType(i14);
            }

            /* renamed from: d */
            public static AudioAttributes.Builder m16343d(AudioAttributes.Builder builder, int i14) {
                return builder.setLegacyStreamType(i14);
            }

            /* renamed from: e */
            public static AudioAttributes.Builder m16344e(AudioAttributes.Builder builder, int i14) {
                return builder.setUsage(i14);
            }
        }

        public e(@NonNull Context context, @NonNull String str) {
            this.f21102b = new ArrayList<>();
            this.f21103c = new ArrayList<>();
            this.f21104d = new ArrayList<>();
            this.f21114n = true;
            this.f21126z = false;
            this.f21084E = 0;
            this.f21085F = 0;
            this.f21091L = 0;
            this.f21094O = 0;
            this.f21095P = 0;
            Notification notification = new Notification();
            this.f21097R = notification;
            this.f21101a = context;
            this.f21090K = str;
            notification.when = System.currentTimeMillis();
            this.f21097R.audioStreamType = -1;
            this.f21113m = 0;
            this.f21100U = new ArrayList<>();
            this.f21096Q = true;
        }

        /* renamed from: d */
        public static CharSequence m16309d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        @NonNull
        /* renamed from: A */
        public e m16310A(g gVar) {
            if (this.f21116p != gVar) {
                this.f21116p = gVar;
                if (gVar != null) {
                    gVar.m16370g(this);
                }
            }
            return this;
        }

        @NonNull
        /* renamed from: B */
        public e m16311B(CharSequence charSequence) {
            this.f21097R.tickerText = m16309d(charSequence);
            return this;
        }

        @NonNull
        /* renamed from: C */
        public e m16312C(long[] jArr) {
            this.f21097R.vibrate = jArr;
            return this;
        }

        @NonNull
        /* renamed from: D */
        public e m16313D(int i14) {
            this.f21085F = i14;
            return this;
        }

        @NonNull
        /* renamed from: E */
        public e m16314E(long j14) {
            this.f21097R.when = j14;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public e m16315a(int i14, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f21102b.add(new a(i14, charSequence, pendingIntent));
            return this;
        }

        @NonNull
        /* renamed from: b */
        public Notification m16316b() {
            return new C3745o(this).m16373c();
        }

        @NonNull
        /* renamed from: c */
        public Bundle m16317c() {
            if (this.f21083D == null) {
                this.f21083D = new Bundle();
            }
            return this.f21083D;
        }

        @NonNull
        /* renamed from: e */
        public e m16318e(boolean z14) {
            m16328o(16, z14);
            return this;
        }

        @NonNull
        /* renamed from: f */
        public e m16319f(int i14) {
            this.f21091L = i14;
            return this;
        }

        @NonNull
        /* renamed from: g */
        public e m16320g(@NonNull String str) {
            this.f21090K = str;
            return this;
        }

        @NonNull
        /* renamed from: h */
        public e m16321h(int i14) {
            this.f21084E = i14;
            return this;
        }

        @NonNull
        /* renamed from: i */
        public e m16322i(boolean z14) {
            this.f21080A = z14;
            this.f21081B = true;
            return this;
        }

        @NonNull
        /* renamed from: j */
        public e m16323j(PendingIntent pendingIntent) {
            this.f21107g = pendingIntent;
            return this;
        }

        @NonNull
        /* renamed from: k */
        public e m16324k(CharSequence charSequence) {
            this.f21106f = m16309d(charSequence);
            return this;
        }

        @NonNull
        /* renamed from: l */
        public e m16325l(CharSequence charSequence) {
            this.f21105e = m16309d(charSequence);
            return this;
        }

        @NonNull
        /* renamed from: m */
        public e m16326m(int i14) {
            Notification notification = this.f21097R;
            notification.defaults = i14;
            if ((i14 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        @NonNull
        /* renamed from: n */
        public e m16327n(PendingIntent pendingIntent) {
            this.f21097R.deleteIntent = pendingIntent;
            return this;
        }

        /* renamed from: o */
        public final void m16328o(int i14, boolean z14) {
            if (z14) {
                Notification notification = this.f21097R;
                notification.flags = i14 | notification.flags;
            } else {
                Notification notification2 = this.f21097R;
                notification2.flags = (~i14) & notification2.flags;
            }
        }

        @NonNull
        /* renamed from: p */
        public e m16329p(String str) {
            this.f21123w = str;
            return this;
        }

        @NonNull
        /* renamed from: q */
        public e m16330q(Bitmap bitmap) {
            this.f21110j = bitmap == null ? null : IconCompat.m16510e(C3743m.m16283b(this.f21101a, bitmap));
            return this;
        }

        @NonNull
        /* renamed from: r */
        public e m16331r(int i14, int i15, int i16) {
            Notification notification = this.f21097R;
            notification.ledARGB = i14;
            notification.ledOnMS = i15;
            notification.ledOffMS = i16;
            notification.flags = ((i15 == 0 || i16 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        @NonNull
        /* renamed from: s */
        public e m16332s(boolean z14) {
            this.f21126z = z14;
            return this;
        }

        @NonNull
        /* renamed from: t */
        public e m16333t(int i14) {
            this.f21112l = i14;
            return this;
        }

        @NonNull
        /* renamed from: u */
        public e m16334u(boolean z14) {
            m16328o(2, z14);
            return this;
        }

        @NonNull
        /* renamed from: v */
        public e m16335v(int i14) {
            this.f21113m = i14;
            return this;
        }

        @NonNull
        /* renamed from: w */
        public e m16336w(boolean z14) {
            this.f21114n = z14;
            return this;
        }

        @NonNull
        /* renamed from: x */
        public e m16337x(boolean z14) {
            this.f21098S = z14;
            return this;
        }

        @NonNull
        /* renamed from: y */
        public e m16338y(int i14) {
            this.f21097R.icon = i14;
            return this;
        }

        @NonNull
        /* renamed from: z */
        public e m16339z(Uri uri) {
            Notification notification = this.f21097R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderM16344e = a.m16344e(a.m16342c(a.m16341b(), 4), 5);
            this.f21097R.audioAttributes = a.m16340a(builderM16344e);
            return this;
        }

        @Deprecated
        public e(@NonNull Context context) {
            this(context, null);
        }
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.core.app.m$f */
    public static class f extends g {

        /* renamed from: e */
        public int f21127e;

        /* renamed from: f */
        public C3751u f21128f;

        /* renamed from: g */
        public PendingIntent f21129g;

        /* renamed from: h */
        public PendingIntent f21130h;

        /* renamed from: i */
        public PendingIntent f21131i;

        /* renamed from: j */
        public boolean f21132j;

        /* renamed from: k */
        public Integer f21133k;

        /* renamed from: l */
        public Integer f21134l;

        /* renamed from: m */
        public IconCompat f21135m;

        /* renamed from: n */
        public CharSequence f21136n;

        /* compiled from: NotificationCompat.java */
        /* renamed from: androidx.core.app.m$f$a */
        public static class a {
            /* renamed from: a */
            public static Notification.Builder m16351a(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            /* renamed from: b */
            public static Notification.Builder m16352b(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        /* compiled from: NotificationCompat.java */
        /* renamed from: androidx.core.app.m$f$d */
        public static class d {
            /* renamed from: a */
            public static Notification.CallStyle m16358a(@NonNull Person person, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            /* renamed from: b */
            public static Notification.CallStyle m16359b(@NonNull Person person, @NonNull PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            /* renamed from: c */
            public static Notification.CallStyle m16360c(@NonNull Person person, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            /* renamed from: d */
            public static Notification.CallStyle m16361d(Notification.CallStyle callStyle, int i14) {
                return callStyle.setAnswerButtonColorHint(i14);
            }

            /* renamed from: e */
            public static Notification.Action.Builder m16362e(Notification.Action.Builder builder, boolean z14) {
                return builder.setAuthenticationRequired(z14);
            }

            /* renamed from: f */
            public static Notification.CallStyle m16363f(Notification.CallStyle callStyle, int i14) {
                return callStyle.setDeclineButtonColorHint(i14);
            }

            /* renamed from: g */
            public static Notification.CallStyle m16364g(Notification.CallStyle callStyle, boolean z14) {
                return callStyle.setIsVideo(z14);
            }

            /* renamed from: h */
            public static Notification.CallStyle m16365h(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            /* renamed from: i */
            public static Notification.CallStyle m16366i(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        @Override // androidx.core.app.C3743m.g
        /* renamed from: a */
        public void mo16305a(@NonNull Bundle bundle) {
            super.mo16305a(bundle);
            bundle.putInt("android.callType", this.f21127e);
            bundle.putBoolean("android.callIsVideo", this.f21132j);
            C3751u c3751u = this.f21128f;
            if (c3751u != null) {
                bundle.putParcelable("android.callPerson", c.m16357b(c3751u.m16446g()));
            }
            IconCompat iconCompat = this.f21135m;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", b.m16353a(iconCompat.m16525s(this.f21137a.f21101a)));
            }
            bundle.putCharSequence("android.verificationText", this.f21136n);
            bundle.putParcelable("android.answerIntent", this.f21129g);
            bundle.putParcelable("android.declineIntent", this.f21130h);
            bundle.putParcelable("android.hangUpIntent", this.f21131i);
            Integer num = this.f21133k;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f21134l;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // androidx.core.app.C3743m.g
        /* renamed from: b */
        public void mo16296b(InterfaceC3742l interfaceC3742l) {
            CharSequence charSequenceM16346i = null;
            callStyleM16358a = null;
            Notification.CallStyle callStyleM16358a = null;
            charSequenceM16346i = null;
            if (Build.VERSION.SDK_INT < 31) {
                Notification.Builder builderMo16281a = interfaceC3742l.mo16281a();
                C3751u c3751u = this.f21128f;
                builderMo16281a.setContentTitle(c3751u != null ? c3751u.m16442c() : null);
                Bundle bundle = this.f21137a.f21083D;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceM16346i = this.f21137a.f21083D.getCharSequence("android.text");
                }
                if (charSequenceM16346i == null) {
                    charSequenceM16346i = m16346i();
                }
                builderMo16281a.setContentText(charSequenceM16346i);
                C3751u c3751u2 = this.f21128f;
                if (c3751u2 != null) {
                    if (c3751u2.m16440a() != null) {
                        b.m16355c(builderMo16281a, this.f21128f.m16440a().m16525s(this.f21137a.f21101a));
                    }
                    c.m16356a(builderMo16281a, this.f21128f.m16446g());
                }
                a.m16352b(builderMo16281a, "call");
                return;
            }
            int i14 = this.f21127e;
            if (i14 == 1) {
                callStyleM16358a = d.m16358a(this.f21128f.m16446g(), this.f21130h, this.f21129g);
            } else if (i14 == 2) {
                callStyleM16358a = d.m16359b(this.f21128f.m16446g(), this.f21131i);
            } else if (i14 == 3) {
                callStyleM16358a = d.m16360c(this.f21128f.m16446g(), this.f21131i, this.f21129g);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f21127e));
            }
            if (callStyleM16358a != null) {
                callStyleM16358a.setBuilder(interfaceC3742l.mo16281a());
                Integer num = this.f21133k;
                if (num != null) {
                    d.m16361d(callStyleM16358a, num.intValue());
                }
                Integer num2 = this.f21134l;
                if (num2 != null) {
                    d.m16363f(callStyleM16358a, num2.intValue());
                }
                d.m16366i(callStyleM16358a, this.f21136n);
                IconCompat iconCompat = this.f21135m;
                if (iconCompat != null) {
                    d.m16365h(callStyleM16358a, iconCompat.m16525s(this.f21137a.f21101a));
                }
                d.m16364g(callStyleM16358a, this.f21132j);
            }
        }

        @Override // androidx.core.app.C3743m.g
        @NonNull
        /* renamed from: c */
        public String mo16297c() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        @NonNull
        /* renamed from: h */
        public ArrayList<a> m16345h() {
            a aVarM16350m = m16350m();
            a aVarM16349l = m16349l();
            ArrayList<a> arrayList = new ArrayList<>(3);
            arrayList.add(aVarM16350m);
            ArrayList<a> arrayList2 = this.f21137a.f21102b;
            int i14 = 2;
            if (arrayList2 != null) {
                for (a aVar : arrayList2) {
                    if (aVar.m16293j()) {
                        arrayList.add(aVar);
                    } else if (!m16347j(aVar) && i14 > 1) {
                        arrayList.add(aVar);
                        i14--;
                    }
                    if (aVarM16349l != null && i14 == 1) {
                        arrayList.add(aVarM16349l);
                        i14--;
                    }
                }
            }
            if (aVarM16349l != null && i14 >= 1) {
                arrayList.add(aVarM16349l);
            }
            return arrayList;
        }

        /* renamed from: i */
        public final String m16346i() {
            int i14 = this.f21127e;
            if (i14 == 1) {
                return this.f21137a.f21101a.getResources().getString(C3728R.string.call_notification_incoming_text);
            }
            if (i14 == 2) {
                return this.f21137a.f21101a.getResources().getString(C3728R.string.call_notification_ongoing_text);
            }
            if (i14 != 3) {
                return null;
            }
            return this.f21137a.f21101a.getResources().getString(C3728R.string.call_notification_screening_text);
        }

        /* renamed from: j */
        public final boolean m16347j(a aVar) {
            return aVar != null && aVar.m16286c().getBoolean("key_action_priority");
        }

        @NonNull
        /* renamed from: k */
        public final a m16348k(int i14, int i15, Integer num, int i16, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(C0149a.getColor(this.f21137a.f21101a, i16));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f21137a.f21101a.getResources().getString(i15));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            a aVarM16294a = new a.C89243a(IconCompat.m16513h(this.f21137a.f21101a, i14), spannableStringBuilder, pendingIntent).m16294a();
            aVarM16294a.m16286c().putBoolean("key_action_priority", true);
            return aVarM16294a;
        }

        /* renamed from: l */
        public final a m16349l() {
            int i14 = C3728R.drawable.ic_call_answer_video;
            int i15 = C3728R.drawable.ic_call_answer;
            PendingIntent pendingIntent = this.f21129g;
            if (pendingIntent == null) {
                return null;
            }
            boolean z14 = this.f21132j;
            return m16348k(z14 ? i14 : i15, z14 ? C3728R.string.call_notification_answer_video_action : C3728R.string.call_notification_answer_action, this.f21133k, C3728R.color.call_notification_answer_color, pendingIntent);
        }

        @NonNull
        /* renamed from: m */
        public final a m16350m() {
            int i14 = C3728R.drawable.ic_call_decline;
            PendingIntent pendingIntent = this.f21130h;
            return pendingIntent == null ? m16348k(i14, C3728R.string.call_notification_hang_up_action, this.f21134l, C3728R.color.call_notification_decline_color, this.f21131i) : m16348k(i14, C3728R.string.call_notification_decline_action, this.f21134l, C3728R.color.call_notification_decline_color, pendingIntent);
        }

        /* compiled from: NotificationCompat.java */
        /* renamed from: androidx.core.app.m$f$b */
        public static class b {
            /* renamed from: b */
            public static Notification.Action.Builder m16354b(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }

            /* renamed from: c */
            public static void m16355c(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }

            /* renamed from: a */
            public static Parcelable m16353a(Icon icon) {
                return icon;
            }
        }

        /* compiled from: NotificationCompat.java */
        /* renamed from: androidx.core.app.m$f$c */
        public static class c {
            /* renamed from: a */
            public static Notification.Builder m16356a(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            /* renamed from: b */
            public static Parcelable m16357b(Person person) {
                return person;
            }
        }
    }

    /* renamed from: b */
    public static Bitmap m16283b(@NonNull Context context, Bitmap bitmap) {
        return bitmap;
    }
}
