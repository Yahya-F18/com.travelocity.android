package androidx.media.session;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import java.util.List;
import p005a3.C0149a;
import p169d5.C21264b;
import p169d5.C21265c;

/* loaded from: classes.dex */
public class MediaButtonReceiver extends BroadcastReceiver {
    private static final String TAG = "MediaButtonReceiver";

    /* renamed from: androidx.media.session.MediaButtonReceiver$a */
    public static final class C4158a {
        /* renamed from: a */
        public static ForegroundServiceStartNotAllowedException m18824a(IllegalStateException illegalStateException) {
            return C21264b.m62440a(illegalStateException);
        }

        /* renamed from: b */
        public static boolean m18825b(IllegalStateException illegalStateException) {
            return C21265c.m62441a(illegalStateException);
        }
    }

    /* renamed from: androidx.media.session.MediaButtonReceiver$b */
    public static class C4159b extends MediaBrowserCompat.C1454c {

        /* renamed from: c */
        public final Context f22684c;

        /* renamed from: d */
        public final Intent f22685d;

        /* renamed from: e */
        public final BroadcastReceiver.PendingResult f22686e;

        /* renamed from: f */
        public MediaBrowserCompat f22687f;

        public C4159b(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.f22684c = context;
            this.f22685d = intent;
            this.f22686e = pendingResult;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C1454c
        /* renamed from: a */
        public void mo4606a() {
            new MediaControllerCompat(this.f22684c, this.f22687f.m4597c()).m4666a((KeyEvent) this.f22685d.getParcelableExtra("android.intent.extra.KEY_EVENT"));
            m18826e();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C1454c
        /* renamed from: b */
        public void mo4607b() {
            m18826e();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C1454c
        /* renamed from: c */
        public void mo4608c() {
            m18826e();
        }

        /* renamed from: e */
        public final void m18826e() {
            this.f22687f.m4596b();
            this.f22686e.finish();
        }

        /* renamed from: f */
        public void m18827f(MediaBrowserCompat mediaBrowserCompat) {
            this.f22687f = mediaBrowserCompat;
        }
    }

    public static PendingIntent buildMediaButtonPendingIntent(Context context, long j14) {
        ComponentName mediaButtonReceiverComponent = getMediaButtonReceiverComponent(context);
        if (mediaButtonReceiverComponent != null) {
            return buildMediaButtonPendingIntent(context, mediaButtonReceiverComponent, j14);
        }
        Log.w(TAG, "A unique media button receiver could not be found in the given context, so couldn't build a pending intent.");
        return null;
    }

    public static ComponentName getMediaButtonReceiverComponent(Context context) {
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            return new ComponentName(activityInfo.packageName, activityInfo.name);
        }
        if (listQueryBroadcastReceivers.size() <= 1) {
            return null;
        }
        Log.w(TAG, "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
        return null;
    }

    private static ComponentName getServiceComponentByAction(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices.size() == 1) {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            return new ComponentName(serviceInfo.packageName, serviceInfo.name);
        }
        if (listQueryIntentServices.isEmpty()) {
            return null;
        }
        throw new IllegalStateException("Expected 1 service that handles " + str + ", found " + listQueryIntentServices.size());
    }

    public static KeyEvent handleIntent(MediaSessionCompat mediaSessionCompat, Intent intent) {
        if (mediaSessionCompat == null || intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            return null;
        }
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        mediaSessionCompat.m4694b().m4666a(keyEvent);
        return keyEvent;
    }

    public void onForegroundServiceStartNotAllowedException(@NonNull Intent intent, @NonNull ForegroundServiceStartNotAllowedException foregroundServiceStartNotAllowedException) {
        Log.e(TAG, "caught exception when trying to start a foreground service from the background: " + foregroundServiceStartNotAllowedException.getMessage());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Log.d(TAG, "Ignore unsupported intent: " + intent);
            return;
        }
        ComponentName serviceComponentByAction = getServiceComponentByAction(context, "android.intent.action.MEDIA_BUTTON");
        if (serviceComponentByAction != null) {
            intent.setComponent(serviceComponentByAction);
            try {
                C0149a.startForegroundService(context, intent);
                return;
            } catch (IllegalStateException e14) {
                if (Build.VERSION.SDK_INT < 31 || !C4158a.m18825b(e14)) {
                    throw e14;
                }
                onForegroundServiceStartNotAllowedException(intent, C4158a.m18824a(e14));
                return;
            }
        }
        ComponentName serviceComponentByAction2 = getServiceComponentByAction(context, "android.media.browse.MediaBrowserService");
        if (serviceComponentByAction2 == null) {
            throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        Context applicationContext = context.getApplicationContext();
        C4159b c4159b = new C4159b(applicationContext, intent, pendingResultGoAsync);
        MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, serviceComponentByAction2, c4159b, null);
        c4159b.m18827f(mediaBrowserCompat);
        mediaBrowserCompat.m4595a();
    }

    public static PendingIntent buildMediaButtonPendingIntent(Context context, ComponentName componentName, long j14) {
        if (componentName == null) {
            Log.w(TAG, "The component name of media button receiver should be provided.");
            return null;
        }
        int iM4715b = PlaybackStateCompat.m4715b(j14);
        if (iM4715b == 0) {
            Log.w(TAG, "Cannot build a media button pending intent with the given action: " + j14);
            return null;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, iM4715b));
        int i14 = Build.VERSION.SDK_INT;
        intent.addFlags(268435456);
        return PendingIntent.getBroadcast(context, iM4715b, intent, i14 >= 31 ? 33554432 : 0);
    }
}
