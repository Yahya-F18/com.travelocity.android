package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.C3743m;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: NotificationCompatBuilder.java */
/* renamed from: androidx.core.app.o */
/* loaded from: classes.dex */
public class C3745o implements InterfaceC3742l {

    /* renamed from: a */
    public final Context f21141a;

    /* renamed from: b */
    public final Notification.Builder f21142b;

    /* renamed from: c */
    public final C3743m.e f21143c;

    /* renamed from: d */
    public RemoteViews f21144d;

    /* renamed from: e */
    public RemoteViews f21145e;

    /* renamed from: f */
    public final List<Bundle> f21146f = new ArrayList();

    /* renamed from: g */
    public final Bundle f21147g = new Bundle();

    /* renamed from: h */
    public int f21148h;

    /* renamed from: i */
    public RemoteViews f21149i;

    /* compiled from: NotificationCompatBuilder.java */
    /* renamed from: androidx.core.app.o$a */
    public static class a {
        /* renamed from: a */
        public static Notification.Builder m16376a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        /* renamed from: b */
        public static Notification.Action.Builder m16377b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        /* renamed from: c */
        public static Notification.Action.Builder m16378c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        /* renamed from: d */
        public static Notification.Action m16379d(Notification.Action.Builder builder) {
            return builder.build();
        }

        /* renamed from: e */
        public static Notification.Action.Builder m16380e(int i14, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i14, charSequence, pendingIntent);
        }

        /* renamed from: f */
        public static String m16381f(Notification notification) {
            return notification.getGroup();
        }

        /* renamed from: g */
        public static Notification.Builder m16382g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        /* renamed from: h */
        public static Notification.Builder m16383h(Notification.Builder builder, boolean z14) {
            return builder.setGroupSummary(z14);
        }

        /* renamed from: i */
        public static Notification.Builder m16384i(Notification.Builder builder, boolean z14) {
            return builder.setLocalOnly(z14);
        }

        /* renamed from: j */
        public static Notification.Builder m16385j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* renamed from: androidx.core.app.o$b */
    public static class b {
        /* renamed from: a */
        public static Notification.Builder m16386a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        /* renamed from: b */
        public static Notification.Builder m16387b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        /* renamed from: c */
        public static Notification.Builder m16388c(Notification.Builder builder, int i14) {
            return builder.setColor(i14);
        }

        /* renamed from: d */
        public static Notification.Builder m16389d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        /* renamed from: e */
        public static Notification.Builder m16390e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        /* renamed from: f */
        public static Notification.Builder m16391f(Notification.Builder builder, int i14) {
            return builder.setVisibility(i14);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* renamed from: androidx.core.app.o$c */
    public static class c {
        /* renamed from: a */
        public static Notification.Action.Builder m16392a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        /* renamed from: b */
        public static Notification.Builder m16393b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        /* renamed from: c */
        public static Notification.Builder m16394c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* renamed from: androidx.core.app.o$d */
    public static class d {
        /* renamed from: a */
        public static Notification.Action.Builder m16395a(Notification.Action.Builder builder, boolean z14) {
            return builder.setAllowGeneratedReplies(z14);
        }

        /* renamed from: b */
        public static Notification.Builder m16396b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        /* renamed from: c */
        public static Notification.Builder m16397c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        /* renamed from: d */
        public static Notification.Builder m16398d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        /* renamed from: e */
        public static Notification.Builder m16399e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* renamed from: androidx.core.app.o$e */
    public static class e {
        /* renamed from: a */
        public static Notification.Builder m16400a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        /* renamed from: b */
        public static Notification.Builder m16401b(Notification.Builder builder, int i14) {
            return builder.setBadgeIconType(i14);
        }

        /* renamed from: c */
        public static Notification.Builder m16402c(Notification.Builder builder, boolean z14) {
            return builder.setColorized(z14);
        }

        /* renamed from: d */
        public static Notification.Builder m16403d(Notification.Builder builder, int i14) {
            return builder.setGroupAlertBehavior(i14);
        }

        /* renamed from: e */
        public static Notification.Builder m16404e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        /* renamed from: f */
        public static Notification.Builder m16405f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        /* renamed from: g */
        public static Notification.Builder m16406g(Notification.Builder builder, long j14) {
            return builder.setTimeoutAfter(j14);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* renamed from: androidx.core.app.o$f */
    public static class f {
        /* renamed from: a */
        public static Notification.Builder m16407a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        /* renamed from: b */
        public static Notification.Action.Builder m16408b(Notification.Action.Builder builder, int i14) {
            return builder.setSemanticAction(i14);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* renamed from: androidx.core.app.o$g */
    public static class g {
        /* renamed from: a */
        public static Notification.Builder m16409a(Notification.Builder builder, boolean z14) {
            return builder.setAllowSystemGeneratedContextualActions(z14);
        }

        /* renamed from: b */
        public static Notification.Builder m16410b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        /* renamed from: c */
        public static Notification.Action.Builder m16411c(Notification.Action.Builder builder, boolean z14) {
            return builder.setContextual(z14);
        }

        /* renamed from: d */
        public static Notification.Builder m16412d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* compiled from: NotificationCompatBuilder.java */
    /* renamed from: androidx.core.app.o$h */
    public static class h {
        /* renamed from: a */
        public static Notification.Action.Builder m16413a(Notification.Action.Builder builder, boolean z14) {
            return builder.setAuthenticationRequired(z14);
        }

        /* renamed from: b */
        public static Notification.Builder m16414b(Notification.Builder builder, int i14) {
            return builder.setForegroundServiceBehavior(i14);
        }
    }

    public C3745o(C3743m.e eVar) {
        int i14;
        this.f21143c = eVar;
        Context context = eVar.f21101a;
        this.f21141a = context;
        Notification.Builder builderM16400a = e.m16400a(context, eVar.f21090K);
        this.f21142b = builderM16400a;
        Notification notification = eVar.f21097R;
        builderM16400a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f21109i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f21105e).setContentText(eVar.f21106f).setContentInfo(eVar.f21111k).setContentIntent(eVar.f21107g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f21108h, (notification.flags & 128) != 0).setNumber(eVar.f21112l).setProgress(eVar.f21120t, eVar.f21121u, eVar.f21122v);
        IconCompat iconCompat = eVar.f21110j;
        c.m16393b(builderM16400a, iconCompat == null ? null : iconCompat.m16525s(context));
        builderM16400a.setSubText(eVar.f21117q).setUsesChronometer(eVar.f21115o).setPriority(eVar.f21113m);
        C3743m.g gVar = eVar.f21116p;
        if (gVar instanceof C3743m.f) {
            Iterator<C3743m.a> it = ((C3743m.f) gVar).m16345h().iterator();
            while (it.hasNext()) {
                m16372b(it.next());
            }
        } else {
            Iterator<C3743m.a> it4 = eVar.f21102b.iterator();
            while (it4.hasNext()) {
                m16372b(it4.next());
            }
        }
        Bundle bundle = eVar.f21083D;
        if (bundle != null) {
            this.f21147g.putAll(bundle);
        }
        this.f21144d = eVar.f21087H;
        this.f21145e = eVar.f21088I;
        this.f21142b.setShowWhen(eVar.f21114n);
        a.m16384i(this.f21142b, eVar.f21126z);
        a.m16382g(this.f21142b, eVar.f21123w);
        a.m16385j(this.f21142b, eVar.f21125y);
        a.m16383h(this.f21142b, eVar.f21124x);
        this.f21148h = eVar.f21094O;
        b.m16387b(this.f21142b, eVar.f21082C);
        b.m16388c(this.f21142b, eVar.f21084E);
        b.m16391f(this.f21142b, eVar.f21085F);
        b.m16389d(this.f21142b, eVar.f21086G);
        b.m16390e(this.f21142b, notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList = eVar.f21100U;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<String> it5 = arrayList.iterator();
            while (it5.hasNext()) {
                b.m16386a(this.f21142b, it5.next());
            }
        }
        this.f21149i = eVar.f21089J;
        if (eVar.f21104d.size() > 0) {
            Bundle bundle2 = eVar.m16317c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i15 = 0; i15 < eVar.f21104d.size(); i15++) {
                bundle4.putBundle(Integer.toString(i15), C3746p.m16415a(eVar.f21104d.get(i15)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.m16317c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f21147g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        Object obj = eVar.f21099T;
        if (obj != null) {
            c.m16394c(this.f21142b, obj);
        }
        this.f21142b.setExtras(eVar.f21083D);
        d.m16399e(this.f21142b, eVar.f21119s);
        RemoteViews remoteViews = eVar.f21087H;
        if (remoteViews != null) {
            d.m16397c(this.f21142b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.f21088I;
        if (remoteViews2 != null) {
            d.m16396b(this.f21142b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.f21089J;
        if (remoteViews3 != null) {
            d.m16398d(this.f21142b, remoteViews3);
        }
        e.m16401b(this.f21142b, eVar.f21091L);
        e.m16404e(this.f21142b, eVar.f21118r);
        e.m16405f(this.f21142b, eVar.f21092M);
        e.m16406g(this.f21142b, eVar.f21093N);
        e.m16403d(this.f21142b, eVar.f21094O);
        if (eVar.f21081B) {
            e.m16402c(this.f21142b, eVar.f21080A);
        }
        if (!TextUtils.isEmpty(eVar.f21090K)) {
            this.f21142b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator<C3751u> it6 = eVar.f21103c.iterator();
        while (it6.hasNext()) {
            f.m16407a(this.f21142b, it6.next().m16446g());
        }
        int i16 = Build.VERSION.SDK_INT;
        g.m16409a(this.f21142b, eVar.f21096Q);
        g.m16410b(this.f21142b, C3743m.d.m16308a(null));
        if (i16 >= 31 && (i14 = eVar.f21095P) != 0) {
            h.m16414b(this.f21142b, i14);
        }
        if (eVar.f21098S) {
            if (this.f21143c.f21124x) {
                this.f21148h = 2;
            } else {
                this.f21148h = 1;
            }
            this.f21142b.setVibrate(null);
            this.f21142b.setSound(null);
            int i17 = notification.defaults & (-4);
            notification.defaults = i17;
            this.f21142b.setDefaults(i17);
            if (TextUtils.isEmpty(this.f21143c.f21123w)) {
                a.m16382g(this.f21142b, "silent");
            }
            e.m16403d(this.f21142b, this.f21148h);
        }
    }

    @Override // androidx.core.app.InterfaceC3742l
    /* renamed from: a */
    public Notification.Builder mo16281a() {
        return this.f21142b;
    }

    /* renamed from: b */
    public final void m16372b(C3743m.a aVar) {
        IconCompat iconCompatM16287d = aVar.m16287d();
        Notification.Action.Builder builderM16392a = c.m16392a(iconCompatM16287d != null ? iconCompatM16287d.m16524r() : null, aVar.m16291h(), aVar.m16284a());
        if (aVar.m16288e() != null) {
            for (RemoteInput remoteInput : C3753w.m16458b(aVar.m16288e())) {
                a.m16378c(builderM16392a, remoteInput);
            }
        }
        Bundle bundle = aVar.m16286c() != null ? new Bundle(aVar.m16286c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.m16285b());
        int i14 = Build.VERSION.SDK_INT;
        d.m16395a(builderM16392a, aVar.m16285b());
        bundle.putInt("android.support.action.semanticAction", aVar.m16289f());
        f.m16408b(builderM16392a, aVar.m16289f());
        g.m16411c(builderM16392a, aVar.m16293j());
        if (i14 >= 31) {
            h.m16413a(builderM16392a, aVar.m16292i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.m16290g());
        a.m16377b(builderM16392a, bundle);
        a.m16376a(this.f21142b, a.m16379d(builderM16392a));
    }

    /* renamed from: c */
    public Notification m16373c() {
        Bundle bundleM16282a;
        RemoteViews remoteViewsM16369f;
        RemoteViews remoteViewsM16367d;
        C3743m.g gVar = this.f21143c.f21116p;
        if (gVar != null) {
            gVar.mo16296b(this);
        }
        RemoteViews remoteViewsM16368e = gVar != null ? gVar.m16368e(this) : null;
        Notification notificationM16374d = m16374d();
        if (remoteViewsM16368e != null) {
            notificationM16374d.contentView = remoteViewsM16368e;
        } else {
            RemoteViews remoteViews = this.f21143c.f21087H;
            if (remoteViews != null) {
                notificationM16374d.contentView = remoteViews;
            }
        }
        if (gVar != null && (remoteViewsM16367d = gVar.m16367d(this)) != null) {
            notificationM16374d.bigContentView = remoteViewsM16367d;
        }
        if (gVar != null && (remoteViewsM16369f = this.f21143c.f21116p.m16369f(this)) != null) {
            notificationM16374d.headsUpContentView = remoteViewsM16369f;
        }
        if (gVar != null && (bundleM16282a = C3743m.m16282a(notificationM16374d)) != null) {
            gVar.mo16305a(bundleM16282a);
        }
        return notificationM16374d;
    }

    /* renamed from: d */
    public Notification m16374d() {
        return this.f21142b.build();
    }

    /* renamed from: e */
    public Context m16375e() {
        return this.f21141a;
    }
}
