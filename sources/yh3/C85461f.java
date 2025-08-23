package yh3;

import android.content.Context;
import android.util.Log;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import yh3.C85451a;
import yh3.C85457d;

/* compiled from: AppEventDiskStore.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lyh3/f;", "", "<init>", "()V", "Lyh3/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyh3/d0;", "eventsToPersist", "", "b", "(Lyh3/d0;)V", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.f */
/* loaded from: classes7.dex */
public final class C85461f {

    /* renamed from: a */
    @NotNull
    public static final C85461f f352762a = new C85461f();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C85461f.class.getName();

    /* compiled from: AppEventDiskStore.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lyh3/f$a;", "Ljava/io/ObjectInputStream;", "Ljava/io/InputStream;", "inputStream", "<init>", "(Ljava/io/InputStream;)V", "Ljava/io/ObjectStreamClass;", "readClassDescriptor", "()Ljava/io/ObjectStreamClass;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: yh3.f$a */
    public static final class a extends ObjectInputStream {
        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        @NotNull
        public ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
            ObjectStreamClass resultClassDescriptor = super.readClassDescriptor();
            if (Intrinsics.m123810e(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                resultClassDescriptor = ObjectStreamClass.lookup(C85451a.b.class);
            } else if (Intrinsics.m123810e(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2")) {
                resultClassDescriptor = ObjectStreamClass.lookup(C85457d.b.class);
            }
            Intrinsics.checkNotNullExpressionValue(resultClassDescriptor, "resultClassDescriptor");
            return resultClassDescriptor;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x009f A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:10:0x0028, B:11:0x002b, B:48:0x009f, B:16:0x0039, B:36:0x0074, B:37:0x0077, B:41:0x0089, B:40:0x0082, B:30:0x005e, B:31:0x0061, B:34:0x006c, B:35:0x0070, B:42:0x008a, B:43:0x008d, B:46:0x0098), top: B:57:0x0003, inners: #1, #4, #5, #10 }] */
    @kotlin.jvm.JvmStatic
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized yh3.C85458d0 m268533a() {
        /*
            java.lang.Class<yh3.f> r0 = yh3.C85461f.class
            monitor-enter(r0)
            gi3.C30160g.m90010b()     // Catch: java.lang.Throwable -> L35
            android.content.Context r1 = com.facebook.C18749v.m49442l()     // Catch: java.lang.Throwable -> L35
            r2 = 0
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.FileInputStream r3 = r1.openFileInput(r3)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52 java.io.FileNotFoundException -> L55
            java.lang.String r4 = "context.openFileInput(PERSISTED_EVENTS_FILENAME)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52 java.io.FileNotFoundException -> L55
            yh3.f$a r4 = new yh3.f$a     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52 java.io.FileNotFoundException -> L55
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52 java.io.FileNotFoundException -> L55
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52 java.io.FileNotFoundException -> L55
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52 java.io.FileNotFoundException -> L55
            java.lang.Object r3 = r4.readObject()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44 java.io.FileNotFoundException -> L8a
            if (r3 == 0) goto L46
            yh3.d0 r3 = (yh3.C85458d0) r3     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44 java.io.FileNotFoundException -> L8a
            oi3.C57569k0.m179936j(r4)     // Catch: java.lang.Throwable -> L35
            java.lang.String r2 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r2)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L38
            r1.delete()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L38
            goto L40
        L35:
            r1 = move-exception
            goto La6
        L38:
            r1 = move-exception
            java.lang.String r2 = yh3.C85461f.TAG     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            android.util.Log.w(r2, r4, r1)     // Catch: java.lang.Throwable -> L35
        L40:
            r2 = r3
            goto L9d
        L42:
            r2 = move-exception
            goto L74
        L44:
            r3 = move-exception
            goto L57
        L46:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44 java.io.FileNotFoundException -> L8a
            java.lang.String r5 = "null cannot be cast to non-null type com.facebook.appevents.PersistedEvents"
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44 java.io.FileNotFoundException -> L8a
            throw r3     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44 java.io.FileNotFoundException -> L8a
        L4e:
            r3 = move-exception
            r4 = r2
            r2 = r3
            goto L74
        L52:
            r3 = move-exception
            r4 = r2
            goto L57
        L55:
            r4 = r2
            goto L8a
        L57:
            java.lang.String r5 = yh3.C85461f.TAG     // Catch: java.lang.Throwable -> L42
            java.lang.String r6 = "Got unexpected exception while reading events: "
            android.util.Log.w(r5, r6, r3)     // Catch: java.lang.Throwable -> L42
            oi3.C57569k0.m179936j(r4)     // Catch: java.lang.Throwable -> L35
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L6b
            r1.delete()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L6b
            goto L9d
        L6b:
            r1 = move-exception
            java.lang.String r3 = yh3.C85461f.TAG     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = "Got unexpected exception when removing events file: "
        L70:
            android.util.Log.w(r3, r4, r1)     // Catch: java.lang.Throwable -> L35
            goto L9d
        L74:
            oi3.C57569k0.m179936j(r4)     // Catch: java.lang.Throwable -> L35
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L81
            r1.delete()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L81
            goto L89
        L81:
            r1 = move-exception
            java.lang.String r3 = yh3.C85461f.TAG     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            android.util.Log.w(r3, r4, r1)     // Catch: java.lang.Throwable -> L35
        L89:
            throw r2     // Catch: java.lang.Throwable -> L35
        L8a:
            oi3.C57569k0.m179936j(r4)     // Catch: java.lang.Throwable -> L35
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            r1.delete()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            goto L9d
        L97:
            r1 = move-exception
            java.lang.String r3 = yh3.C85461f.TAG     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            goto L70
        L9d:
            if (r2 != 0) goto La4
            yh3.d0 r2 = new yh3.d0     // Catch: java.lang.Throwable -> L35
            r2.<init>()     // Catch: java.lang.Throwable -> L35
        La4:
            monitor-exit(r0)
            return r2
        La6:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yh3.C85461f.m268533a():yh3.d0");
    }

    @JvmStatic
    /* renamed from: b */
    public static final void m268534b(C85458d0 eventsToPersist) throws IOException {
        ObjectOutputStream objectOutputStream;
        Context contextM49442l = C18749v.m49442l();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(contextM49442l.openFileOutput("AppEventsLogger.persistedevents", 0)));
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            objectOutputStream.writeObject(eventsToPersist);
            C57569k0.m179936j(objectOutputStream);
        } catch (Throwable th5) {
            th = th5;
            objectOutputStream2 = objectOutputStream;
            try {
                Log.w(TAG, "Got unexpected exception while persisting events: ", th);
                try {
                    contextM49442l.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception unused) {
                }
            } finally {
                C57569k0.m179936j(objectOutputStream2);
            }
        }
    }
}
