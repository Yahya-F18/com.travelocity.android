package qi3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InstrumentUtility.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0017\u0010\u0015J#\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b!\u0010\"J+\u0010(\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lqi3/k;", "", "<init>", "()V", "", "e", "", "(Ljava/lang/Throwable;)Ljava/lang/String;", "h", "Ljava/lang/Thread;", "thread", "g", "(Ljava/lang/Thread;)Ljava/lang/String;", "", "i", "(Ljava/lang/Throwable;)Z", "j", "(Ljava/lang/Thread;)Z", "", "Ljava/io/File;", "k", "()[Ljava/io/File;", "m", "o", "filename", "deleteOnException", "Lorg/json/JSONObject;", "q", "(Ljava/lang/String;Z)Lorg/json/JSONObject;", "content", "", "s", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "(Ljava/lang/String;)Z", Element.JSON_PROPERTY_KEY, "Lorg/json/JSONArray;", "reports", "Lcom/facebook/GraphRequest$b;", "callback", "r", "(Ljava/lang/String;Lorg/json/JSONArray;Lcom/facebook/GraphRequest$b;)V", PhoneLaunchActivity.TAG, "()Ljava/io/File;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: qi3.k */
/* loaded from: classes8.dex */
public final class C62462k {

    /* renamed from: a */
    @NotNull
    public static final C62462k f248855a = new C62462k();

    @JvmStatic
    /* renamed from: d */
    public static final boolean m194570d(String filename) {
        File fileM194572f = m194572f();
        if (fileM194572f == null || filename == null) {
            return false;
        }
        return new File(fileM194572f, filename).delete();
    }

    @JvmStatic
    /* renamed from: e */
    public static final String m194571e(Throwable e14) {
        if (e14 == null) {
            return null;
        }
        return e14.getCause() == null ? e14.toString() : String.valueOf(e14.getCause());
    }

    @JvmStatic
    /* renamed from: f */
    public static final File m194572f() {
        File file = new File(C18749v.m49442l().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @JvmStatic
    /* renamed from: g */
    public static final String m194573g(@NotNull Thread thread) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        StackTraceElement[] stackTrace = thread.getStackTrace();
        JSONArray jSONArray = new JSONArray();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        int length = stackTrace.length;
        int i14 = 0;
        while (i14 < length) {
            StackTraceElement stackTraceElement = stackTrace[i14];
            i14++;
            jSONArray.put(stackTraceElement.toString());
        }
        return jSONArray.toString();
    }

    @JvmStatic
    /* renamed from: h */
    public static final String m194574h(Throwable e14) {
        Throwable th4 = null;
        if (e14 == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        while (e14 != null && e14 != th4) {
            StackTraceElement[] stackTrace = e14.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "t.stackTrace");
            int length = stackTrace.length;
            int i14 = 0;
            while (i14 < length) {
                StackTraceElement stackTraceElement = stackTrace[i14];
                i14++;
                jSONArray.put(stackTraceElement.toString());
            }
            th4 = e14;
            e14 = e14.getCause();
        }
        return jSONArray.toString();
    }

    @JvmStatic
    /* renamed from: i */
    public static final boolean m194575i(Throwable e14) {
        if (e14 == null) {
            return false;
        }
        Throwable th4 = null;
        while (e14 != null && e14 != th4) {
            StackTraceElement[] stackTrace = e14.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "t.stackTrace");
            int length = stackTrace.length;
            int i14 = 0;
            while (i14 < length) {
                StackTraceElement stackTraceElement = stackTrace[i14];
                i14++;
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "element.className");
                if (C41405k.m130413P(className, "com.facebook", false, 2, null)) {
                    return true;
                }
            }
            th4 = e14;
            e14 = e14.getCause();
        }
        return false;
    }

    @JvmStatic
    /* renamed from: j */
    public static final boolean m194576j(Thread thread) {
        StackTraceElement[] stackTrace;
        if (thread != null && (stackTrace = thread.getStackTrace()) != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "element.className");
                if (C41405k.m130413P(className, "com.facebook", false, 2, null)) {
                    String className2 = stackTraceElement.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className2, "element.className");
                    if (!C41405k.m130413P(className2, "com.facebook.appevents.codeless", false, 2, null)) {
                        String className3 = stackTraceElement.getClassName();
                        Intrinsics.checkNotNullExpressionValue(className3, "element.className");
                        if (!C41405k.m130413P(className3, "com.facebook.appevents.suggestedevents", false, 2, null)) {
                            return true;
                        }
                    }
                    String methodName = stackTraceElement.getMethodName();
                    Intrinsics.checkNotNullExpressionValue(methodName, "element.methodName");
                    if (C41405k.m130413P(methodName, "onClick", false, 2, null)) {
                        continue;
                    } else {
                        String methodName2 = stackTraceElement.getMethodName();
                        Intrinsics.checkNotNullExpressionValue(methodName2, "element.methodName");
                        if (C41405k.m130413P(methodName2, "onItemClick", false, 2, null)) {
                            continue;
                        } else {
                            String methodName3 = stackTraceElement.getMethodName();
                            Intrinsics.checkNotNullExpressionValue(methodName3, "element.methodName");
                            if (!C41405k.m130413P(methodName3, "onTouch", false, 2, null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    @NotNull
    /* renamed from: k */
    public static final File[] m194577k() {
        File fileM194572f = m194572f();
        if (fileM194572f == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileM194572f.listFiles(new FilenameFilter() { // from class: qi3.i
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return C62462k.m194578l(file, str);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    /* renamed from: l */
    public static final boolean m194578l(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return new Regex(str).m130253h(name);
    }

    @JvmStatic
    @NotNull
    /* renamed from: m */
    public static final File[] m194579m() {
        File fileM194572f = m194572f();
        if (fileM194572f == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileM194572f.listFiles(new FilenameFilter() { // from class: qi3.j
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return C62462k.m194580n(file, str);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    /* renamed from: n */
    public static final boolean m194580n(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return new Regex(str).m130253h(name);
    }

    @JvmStatic
    @NotNull
    /* renamed from: o */
    public static final File[] m194581o() {
        File fileM194572f = m194572f();
        if (fileM194572f == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileM194572f.listFiles(new FilenameFilter() { // from class: qi3.h
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return C62462k.m194582p(file, str);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    /* renamed from: p */
    public static final boolean m194582p(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return new Regex(str).m130253h(name);
    }

    @JvmStatic
    /* renamed from: q */
    public static final JSONObject m194583q(String filename, boolean deleteOnException) {
        File fileM194572f = m194572f();
        if (fileM194572f != null && filename != null) {
            try {
                return new JSONObject(C57569k0.m179944n0(new FileInputStream(new File(fileM194572f, filename))));
            } catch (Exception unused) {
                if (deleteOnException) {
                    m194570d(filename);
                }
            }
        }
        return null;
    }

    @JvmStatic
    /* renamed from: r */
    public static final void m194584r(String key, @NotNull JSONArray reports, GraphRequest.InterfaceC18579b callback) {
        Intrinsics.checkNotNullParameter(reports, "reports");
        if (reports.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(key, reports.toString());
            JSONObject jSONObjectM179898A = C57569k0.m179898A();
            if (jSONObjectM179898A != null) {
                Iterator<String> itKeys = jSONObjectM179898A.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectM179898A.get(next));
                }
            }
            GraphRequest.Companion companion = GraphRequest.INSTANCE;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format("%s/instruments", Arrays.copyOf(new Object[]{C18749v.m49443m()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            companion.m48755A(null, str, jSONObject, callback).m48726l();
        } catch (JSONException unused) {
        }
    }

    @JvmStatic
    /* renamed from: s */
    public static final void m194585s(String filename, String content) throws IOException {
        File fileM194572f = m194572f();
        if (fileM194572f == null || filename == null || content == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileM194572f, filename));
            byte[] bytes = content.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }
}
