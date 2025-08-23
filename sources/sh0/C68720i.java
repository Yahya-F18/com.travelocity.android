package sh0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemoryVitalReader.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\tB\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lsh0/i;", "Lsh0/o;", "Ljava/io/File;", "statusFile", "Lbf0/a;", "internalLogger", "<init>", "(Ljava/io/File;Lbf0/a;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Double;", "Ljava/io/File;", "getStatusFile$dd_sdk_android_rum_release", "()Ljava/io/File;", "b", "Lbf0/a;", "getInternalLogger$dd_sdk_android_rum_release", "()Lbf0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sh0.i */
/* loaded from: classes17.dex */
public final class C68720i implements InterfaceC68726o {

    /* renamed from: d */
    @NotNull
    public static final File f275434d = new File("/proc/self/status");

    /* renamed from: e */
    @NotNull
    public static final Regex f275435e = new Regex("VmRSS:\\s+(\\d+) kB");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File statusFile;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    public C68720i(@NotNull File statusFile, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(statusFile, "statusFile");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.statusFile = statusFile;
        this.internalLogger = internalLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    @Override // sh0.InterfaceC68726o
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Double mo214795a() {
        /*
            r5 = this;
            java.io.File r0 = r5.statusFile
            bf0.a r1 = r5.internalLogger
            boolean r0 = wf0.C79365b.m250177d(r0, r1)
            r1 = 0
            if (r0 == 0) goto L72
            java.io.File r0 = r5.statusFile
            bf0.a r2 = r5.internalLogger
            boolean r0 = wf0.C79365b.m250174a(r0, r2)
            if (r0 != 0) goto L16
            goto L72
        L16:
            java.io.File r0 = r5.statusFile
            bf0.a r5 = r5.internalLogger
            r2 = 1
            java.util.List r5 = wf0.C79365b.m250184k(r0, r1, r5, r2, r1)
            if (r5 == 0) goto L61
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L2c:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L54
            java.lang.Object r3 = r5.next()
            java.lang.String r3 = (java.lang.String) r3
            kotlin.text.Regex r4 = sh0.C68720i.f275435e
            kotlin.text.MatchResult r3 = r4.m130252g(r3)
            if (r3 == 0) goto L4d
            java.util.List r3 = r3.mo130233c()
            if (r3 == 0) goto L4d
            java.lang.Object r3 = kotlin.collections.CollectionsKt.m123365x0(r3, r2)
            java.lang.String r3 = (java.lang.String) r3
            goto L4e
        L4d:
            r3 = r1
        L4e:
            if (r3 == 0) goto L2c
            r0.add(r3)
            goto L2c
        L54:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L61
            java.lang.Double r5 = kotlin.text.C41404j.m130396m(r5)
            goto L62
        L61:
            r5 = r1
        L62:
            if (r5 != 0) goto L65
            return r1
        L65:
            double r0 = r5.doubleValue()
            r5 = 1000(0x3e8, float:1.401E-42)
            double r2 = (double) r5
            double r0 = r0 * r2
            java.lang.Double r5 = java.lang.Double.valueOf(r0)
            return r5
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sh0.C68720i.mo214795a():java.lang.Double");
    }

    public /* synthetic */ C68720i(File file, InterfaceC6448a interfaceC6448a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? f275434d : file, interfaceC6448a);
    }
}
